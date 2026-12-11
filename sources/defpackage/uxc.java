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
public final class uxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uxc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        u3d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                p0b p0bVar = (p0b) this.e;
                z63 z63Var = ((c) this.b).h;
                if (z63Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(z63Var.i());
                    p0bVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$signMessage$13((qkc) this.c, (String) this.d, (String) this.e);
                return;
            case 2:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (qkc) this.e);
                return;
            case 3:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (ukc) this.e);
                return;
            case 4:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (qkc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 5:
                g4d g4dVar = (g4d) this.b;
                bo5 bo5Var = (bo5) this.d;
                f4d f4dVar = (f4d) this.e;
                ConcurrentHashMap concurrentHashMap = i4d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.c)) {
                    g = i4d.c();
                } else {
                    String a = bo5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = i4d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = i4d.g(i4d.b(bo5Var));
                    }
                }
                am.f3(new e4d(g4dVar, g, f4dVar));
                return;
            case 6:
                g4d g4dVar2 = (g4d) this.b;
                TLObject tLObject = (TLObject) this.c;
                f4d f4dVar2 = (f4d) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    f4dVar2.e = document;
                    f4dVar2.f = tL_wallPaper;
                    g4dVar2.c(f4dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = f4dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(g4dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(j10.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                g4dVar2.a(f4dVar2, null);
                return;
            default:
                k7d k7dVar = (k7d) this.b;
                ((ArrayDeque) k7dVar.a).addLast(new j7d((lv2) this.c, (k59) this.d, (RequestTimeDelegate) this.e));
                k7dVar.p();
                return;
        }
    }
}
