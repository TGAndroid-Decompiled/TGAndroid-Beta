package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class u6d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        jgd g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TL_phone.exportGroupCallInvite) this.e);
                return;
            case 1:
                ((vbd) this.b).O0((LinearLayout) this.c, (c) this.d, (y56) this.e);
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                u6d u6dVar = (u6d) this.e;
                q83 q83Var = ((c) this.b).h;
                if (q83Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(q83Var.i());
                    u6dVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                ((WalletEngine2) this.b).lambda$signMessage$13((rvc) this.c, (String) this.d, (String) this.e);
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (rvc) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (vvc) this.e);
                return;
            case 6:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (rvc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 7:
                vgd vgdVar = (vgd) this.b;
                tt5 tt5Var = (tt5) this.d;
                ugd ugdVar = (ugd) this.e;
                ConcurrentHashMap concurrentHashMap = xgd.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.c)) {
                    g = xgd.c();
                } else {
                    String a = tt5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = xgd.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = xgd.g(xgd.b(tt5Var));
                    }
                }
                cm.f3(new tgd(vgdVar, g, ugdVar));
                return;
            case 8:
                vgd vgdVar2 = (vgd) this.b;
                TLObject tLObject = (TLObject) this.c;
                ugd ugdVar2 = (ugd) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    ugdVar2.e = document;
                    ugdVar2.f = tL_wallPaper;
                    vgdVar2.c(ugdVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = ugdVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(vgdVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(y40.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                vgdVar2.a(ugdVar2, null);
                return;
            default:
                zjd zjdVar = (zjd) this.b;
                ((ArrayDeque) zjdVar.b).addLast(new yjd((wf1) this.c, (jd9) this.d, (RequestTimeDelegate) this.e));
                zjdVar.n();
                return;
        }
    }
}
