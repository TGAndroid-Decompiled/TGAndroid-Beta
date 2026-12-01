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
public final class puc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public puc(c cVar, boolean[] zArr, a8 a8Var, puc pucVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = a8Var;
        this.e = pucVar;
    }

    @Override
    public final void run() {
        q0d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((cwc) this.c).F0((LinearLayout) this.d, (c) this.b, (ix5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                puc pucVar = (puc) this.e;
                y53 y53Var = ((c) this.b).h;
                if (y53Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(y53Var.i());
                    pucVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((lhc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (lhc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (phc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (lhc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                b1d b1dVar = (b1d) this.c;
                ql5 ql5Var = (ql5) this.b;
                a1d a1dVar = (a1d) this.e;
                ConcurrentHashMap concurrentHashMap = d1d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = d1d.c();
                } else {
                    String a = ql5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = d1d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = d1d.g(d1d.b(ql5Var));
                    }
                }
                gl.d3(new z0d(b1dVar, g, a1dVar));
                return;
            case 7:
                b1d b1dVar2 = (b1d) this.c;
                TLObject tLObject = (TLObject) this.d;
                a1d a1dVar2 = (a1d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    a1dVar2.e = document;
                    a1dVar2.f = tL_wallPaper;
                    b1dVar2.c(a1dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = a1dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(b1dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(m00.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                b1dVar2.a(a1dVar2, null);
                return;
            default:
                d4d d4dVar = (d4d) this.c;
                ((ArrayDeque) d4dVar.b).addLast(new c4d((ku2) this.d, (b29) this.b, (RequestTimeDelegate) this.e));
                d4dVar.L();
                return;
        }
    }

    public puc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
