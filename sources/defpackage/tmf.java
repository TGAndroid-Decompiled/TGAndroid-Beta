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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class tmf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tmf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    @Override
    public final void run() {
        kwf g;
        Object putIfAbsent;
        String str;
        q4d q4dVar;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (j5) this.e, (TLRPC.TL_error) this.c);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
                return;
            case 2:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (iae) this.e);
                return;
            case 3:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.d, (olc) this.e, (uae) this.c);
                return;
            case 4:
                ((wrf) this.b).O0((LinearLayout) this.d, (c) this.e, (h16) this.c);
                return;
            case 5:
                boolean[] zArr = (boolean[]) this.d;
                a8 a8Var = (a8) this.e;
                tmf tmfVar = (tmf) this.c;
                q63 q63Var = ((c) this.b).h;
                if (q63Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(q63Var.i());
                    tmfVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$signMessage$13((nbf) this.d, (String) this.e, (String) this.c);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.e, (nbf) this.c);
                return;
            case 8:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.e, (rbf) this.c);
                return;
            case 9:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (nbf) this.d, (TL_wallet.walletTransaction) this.e, (String) this.c);
                return;
            case 10:
                wwf wwfVar = (wwf) this.b;
                ep5 ep5Var = (ep5) this.e;
                vwf vwfVar = (vwf) this.c;
                ConcurrentHashMap concurrentHashMap = zwf.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = zwf.c();
                } else {
                    String a = ep5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = zwf.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = zwf.g(zwf.b(ep5Var));
                    }
                }
                nm.h3(new uwf(wwfVar, g, vwfVar));
                return;
            case 11:
                wwf wwfVar2 = (wwf) this.b;
                TLObject tLObject = (TLObject) this.d;
                vwf vwfVar2 = (vwf) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if ((tLObject instanceof q4d) && (document = (q4dVar = (q4d) tLObject).document) != null) {
                    vwfVar2.e = document;
                    vwfVar2.f = q4dVar;
                    wwfVar2.c(vwfVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = vwfVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(wwfVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(h50.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                wwfVar2.a(vwfVar2, null);
                return;
            default:
                zzf zzfVar = (zzf) this.b;
                ((ArrayDeque) zzfVar.b).addLast(new yzf((ao2) this.d, (r79) this.e, (RequestTimeDelegate) this.c));
                zzfVar.z();
                return;
        }
    }

    public tmf(VoIPService voIPService, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }
}
