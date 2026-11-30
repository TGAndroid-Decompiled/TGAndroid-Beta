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
public final class csc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public csc(c cVar, boolean[] zArr, a8 a8Var, csc cscVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = a8Var;
        this.e = cscVar;
    }

    @Override
    public final void run() {
        vxc g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((otc) this.c).D0((LinearLayout) this.d, (c) this.b, (gv5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                csc cscVar = (csc) this.e;
                b53 b53Var = ((c) this.b).h;
                if (b53Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(b53Var.i());
                    cscVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((zec) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (zec) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (dfc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (zec) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                gyc gycVar = (gyc) this.c;
                oj5 oj5Var = (oj5) this.b;
                fyc fycVar = (fyc) this.e;
                ConcurrentHashMap concurrentHashMap = iyc.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = iyc.c();
                } else {
                    String a = oj5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = iyc.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = iyc.g(iyc.b(oj5Var));
                    }
                }
                gl.d3(new eyc(gycVar, g, fycVar));
                return;
            case 7:
                gyc gycVar2 = (gyc) this.c;
                TLObject tLObject = (TLObject) this.d;
                fyc fycVar2 = (fyc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    fycVar2.e = document;
                    fycVar2.f = tL_wallPaper;
                    gycVar2.c(fycVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = fycVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(gycVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(b00.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                gycVar2.a(fycVar2, null);
                return;
            default:
                i1d i1dVar = (i1d) this.c;
                ((ArrayDeque) i1dVar.b).addLast(new h1d((qt2) this.d, (pz8) this.b, (RequestTimeDelegate) this.e));
                i1dVar.L();
                return;
        }
    }

    public csc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
