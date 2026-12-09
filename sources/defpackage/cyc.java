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
public final class cyc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cyc(c cVar, boolean[] zArr, c8 c8Var, cyc cycVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = cycVar;
    }

    @Override
    public final void run() {
        e4d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((ozc) this.c).G0((LinearLayout) this.d, (c) this.b, (wz5) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                cyc cycVar = (cyc) this.e;
                b73 b73Var = ((c) this.b).h;
                if (b73Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(b73Var.i());
                    cycVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((zkc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (zkc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (dlc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (zkc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                q4d q4dVar = (q4d) this.c;
                co5 co5Var = (co5) this.b;
                p4d p4dVar = (p4d) this.e;
                ConcurrentHashMap concurrentHashMap = s4d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = s4d.c();
                } else {
                    String a = co5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = s4d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = s4d.g(s4d.b(co5Var));
                    }
                }
                bm.f3(new o4d(q4dVar, g, p4dVar));
                return;
            case 7:
                q4d q4dVar2 = (q4d) this.c;
                TLObject tLObject = (TLObject) this.d;
                p4d p4dVar2 = (p4d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    p4dVar2.e = document;
                    p4dVar2.f = tL_wallPaper;
                    q4dVar2.c(p4dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = p4dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(q4dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(k10.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                q4dVar2.a(p4dVar2, null);
                return;
            default:
                t7d t7dVar = (t7d) this.c;
                ((ArrayDeque) t7dVar.a).addLast(new s7d((nv2) this.d, (u59) this.b, (RequestTimeDelegate) this.e));
                t7dVar.q();
                return;
        }
    }

    public cyc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
