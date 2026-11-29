package defpackage;

import android.content.Context;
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
public final class msc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public msc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        fyc g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                gwa gwaVar = (gwa) this.e;
                z53 z53Var = ((c) this.b).h;
                if (z53Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(z53Var.i());
                    gwaVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$signMessage$13((kfc) this.c, (String) this.d, (String) this.e);
                return;
            case 2:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (kfc) this.e);
                return;
            case 3:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (ofc) this.e);
                return;
            case 4:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (kfc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 5:
                qyc qycVar = (qyc) this.b;
                jk5 jk5Var = (jk5) this.d;
                pyc pycVar = (pyc) this.e;
                ConcurrentHashMap concurrentHashMap = syc.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.c)) {
                    g = syc.c();
                } else {
                    String a = jk5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = syc.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = syc.g(syc.b(jk5Var));
                    }
                }
                hm.c3(new oyc(qycVar, g, pycVar));
                return;
            case 6:
                qyc qycVar2 = (qyc) this.b;
                TLObject tLObject = (TLObject) this.c;
                pyc pycVar2 = (pyc) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    pycVar2.e = document;
                    pycVar2.f = tL_wallPaper;
                    qycVar2.c(pycVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = pycVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(qycVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(b10.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                qycVar2.a(pycVar2, null);
                return;
            default:
                t1d t1dVar = (t1d) this.b;
                ((ArrayDeque) t1dVar.b).addLast(new s1d((uh2) this.c, (yz8) this.d, (RequestTimeDelegate) this.e));
                t1dVar.L();
                return;
        }
    }
}
