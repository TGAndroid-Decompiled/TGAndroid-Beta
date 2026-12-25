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
import org.telegram.tlgen.TLMethod_phone_checkGroupCall;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class u7d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u7d(aid aidVar, TLObject tLObject, zhd zhdVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 10;
        this.b = aidVar;
        this.c = tLObject;
        this.e = zhdVar;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        ohd g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TLMethod_phone_exportGroupCallInvite) this.e);
                return;
            case 2:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.d, (TLObject) this.c, (TLMethod_phone_checkGroupCall) this.e);
                return;
            case 3:
                ((ycd) this.b).O0((LinearLayout) this.d, (c) this.c, (d76) this.e);
                return;
            case 4:
                boolean[] zArr = (boolean[]) this.d;
                c8 c8Var = (c8) this.c;
                u7d u7dVar = (u7d) this.e;
                s93 s93Var = ((c) this.b).h;
                if (s93Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(s93Var.i());
                    u7dVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$signMessage$13((vwc) this.d, (String) this.c, (String) this.e);
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.e, (vwc) this.c);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.e, (String) this.d, (zwc) this.c);
                return;
            case 8:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (vwc) this.d, (TL_wallet.walletTransaction) this.c, (String) this.e);
                return;
            case 9:
                aid aidVar = (aid) this.b;
                wu5 wu5Var = (wu5) this.c;
                zhd zhdVar = (zhd) this.e;
                ConcurrentHashMap concurrentHashMap = did.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = did.c();
                } else {
                    String a = wu5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = did.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = did.g(did.b(wu5Var));
                    }
                }
                cn.g3(new yhd(aidVar, g, zhdVar));
                return;
            case 10:
                aid aidVar2 = (aid) this.b;
                TLObject tLObject = (TLObject) this.c;
                zhd zhdVar2 = (zhd) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    zhdVar2.e = document;
                    zhdVar2.f = tL_wallPaper;
                    aidVar2.c(zhdVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = zhdVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(aidVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(y50.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                aidVar2.a(zhdVar2, null);
                return;
            default:
                fld fldVar = (fld) this.b;
                ((ArrayDeque) fldVar.b).addLast(new eld((uq2) this.d, (ce9) this.c, (RequestTimeDelegate) this.e));
                fldVar.o();
                return;
        }
    }

    public u7d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public u7d(VoIPService voIPService, TLObject tLObject, TL_phone.PhoneCall phoneCall, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.c = tLObject;
        this.d = phoneCall;
        this.e = tLMethod_phone_exportGroupCallInvite;
    }

    public u7d(WalletEngine2 walletEngine2, String str, byte[] bArr, vwc vwcVar) {
        this.a = (byte) 6;
        this.b = walletEngine2;
        this.d = str;
        this.e = bArr;
        this.c = vwcVar;
    }

    public u7d(WalletEngine2 walletEngine2, byte[] bArr, String str, zwc zwcVar) {
        this.a = (byte) 7;
        this.b = walletEngine2;
        this.e = bArr;
        this.d = str;
        this.c = zwcVar;
    }
}
