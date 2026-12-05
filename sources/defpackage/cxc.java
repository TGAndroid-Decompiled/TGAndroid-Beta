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
public final class cxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cxc(c cVar, boolean[] zArr, b8 b8Var, cxc cxcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = b8Var;
        this.e = cxcVar;
    }

    @Override
    public final void run() {
        c3d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((pyc) this.c).G0((LinearLayout) this.d, (c) this.b, (ny5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                b8 b8Var = (b8) this.d;
                cxc cxcVar = (cxc) this.e;
                r63 r63Var = ((c) this.b).h;
                if (r63Var.f() != null && !zArr[0]) {
                    b8Var.setSubtext(r63Var.i());
                    cxcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((yjc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (yjc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (ckc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (yjc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                o3d o3dVar = (o3d) this.c;
                sm5 sm5Var = (sm5) this.b;
                n3d n3dVar = (n3d) this.e;
                ConcurrentHashMap concurrentHashMap = q3d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = q3d.c();
                } else {
                    String a = sm5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = q3d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = q3d.g(q3d.b(sm5Var));
                    }
                }
                pl.e3(new m3d(o3dVar, g, n3dVar));
                return;
            case 7:
                o3d o3dVar2 = (o3d) this.c;
                TLObject tLObject = (TLObject) this.d;
                n3d n3dVar2 = (n3d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    n3dVar2.e = document;
                    n3dVar2.f = tL_wallPaper;
                    o3dVar2.c(n3dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = n3dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(o3dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(a10.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                o3dVar2.a(n3dVar2, null);
                return;
            default:
                s6d s6dVar = (s6d) this.c;
                ((ArrayDeque) s6dVar.b).addLast(new r6d((dv2) this.d, (b49) this.b, (RequestTimeDelegate) this.e));
                s6dVar.L();
                return;
        }
    }

    public cxc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
