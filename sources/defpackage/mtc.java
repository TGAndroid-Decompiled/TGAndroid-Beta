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
public final class mtc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mtc(c cVar, boolean[] zArr, a8 a8Var, mtc mtcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = a8Var;
        this.e = mtcVar;
    }

    @Override
    public final void run() {
        nzc g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((zuc) this.c).F0((LinearLayout) this.d, (c) this.b, (jw5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                mtc mtcVar = (mtc) this.e;
                d53 d53Var = ((c) this.b).h;
                if (d53Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(d53Var.i());
                    mtcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((ggc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (ggc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (kgc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (ggc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                yzc yzcVar = (yzc) this.c;
                sk5 sk5Var = (sk5) this.b;
                xzc xzcVar = (xzc) this.e;
                ConcurrentHashMap concurrentHashMap = a0d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = a0d.c();
                } else {
                    String a = sk5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = a0d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = a0d.g(a0d.b(sk5Var));
                    }
                }
                hl.d3(new wzc(yzcVar, g, xzcVar));
                return;
            case 7:
                yzc yzcVar2 = (yzc) this.c;
                TLObject tLObject = (TLObject) this.d;
                xzc xzcVar2 = (xzc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    xzcVar2.e = document;
                    xzcVar2.f = tL_wallPaper;
                    yzcVar2.c(xzcVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = xzcVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(yzcVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(b00.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                yzcVar2.a(xzcVar2, null);
                return;
            default:
                a3d a3dVar = (a3d) this.c;
                ((ArrayDeque) a3dVar.b).addLast(new z2d((ce1) this.d, (y09) this.b, (RequestTimeDelegate) this.e));
                a3dVar.L();
                return;
        }
    }

    public mtc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
