package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class jxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jxc(c cVar, boolean[] zArr, c8 c8Var, jxc jxcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = jxcVar;
    }

    @Override
    public final void run() {
        j3d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((wyc) this.c).G0((LinearLayout) this.d, (c) this.b, (sy5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                jxc jxcVar = (jxc) this.e;
                v63 v63Var = ((c) this.b).h;
                if (v63Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(v63Var.i());
                    jxcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((fkc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (fkc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (jkc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (fkc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                v3d v3dVar = (v3d) this.c;
                ym5 ym5Var = (ym5) this.b;
                u3d u3dVar = (u3d) this.e;
                ConcurrentHashMap concurrentHashMap = x3d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = x3d.c();
                } else {
                    String a = ym5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = x3d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = x3d.g(x3d.b(ym5Var));
                    }
                }
                ul.e3(new t3d(v3dVar, g, u3dVar));
                return;
            case 7:
                v3d v3dVar2 = (v3d) this.c;
                TLObject tLObject = (TLObject) this.d;
                u3d u3dVar2 = (u3d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    u3dVar2.e = document;
                    u3dVar2.f = tL_wallPaper;
                    v3dVar2.c(u3dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = u3dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(v3dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(f10.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                v3dVar2.a(u3dVar2, null);
                return;
            default:
                z6d z6dVar = (z6d) this.c;
                ((ArrayDeque) z6dVar.b).addLast(new y6d((gf1) this.d, (k49) this.b, (RequestTimeDelegate) this.e));
                z6dVar.L();
                return;
        }
    }

    public jxc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
