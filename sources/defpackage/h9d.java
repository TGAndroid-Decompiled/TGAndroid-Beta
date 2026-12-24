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
public final class h9d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h9d(VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error, TLMethod_phone_checkGroupCall tLMethod_phone_checkGroupCall) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.d = tL_error;
        this.c = tLObject;
        this.e = tLMethod_phone_checkGroupCall;
    }

    @Override
    public final void run() {
        xid g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TLMethod_phone_exportGroupCallInvite) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.d, (TLObject) this.c, (TLMethod_phone_checkGroupCall) this.e);
                return;
            case 2:
                ((ied) this.b).O0((LinearLayout) this.c, (c) this.d, (g76) this.e);
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                h9d h9dVar = (h9d) this.e;
                u93 u93Var = ((c) this.b).h;
                if (u93Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(u93Var.i());
                    h9dVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$signMessage$13((dyc) this.c, (String) this.d, (String) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (dyc) this.e);
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (hyc) this.e);
                return;
            case 7:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (dyc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 8:
                kjd kjdVar = (kjd) this.b;
                av5 av5Var = (av5) this.d;
                jjd jjdVar = (jjd) this.e;
                ConcurrentHashMap concurrentHashMap = mjd.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.c)) {
                    g = mjd.c();
                } else {
                    String a = av5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = mjd.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = mjd.g(mjd.b(av5Var));
                    }
                }
                cn.g3(new ijd(kjdVar, g, jjdVar));
                return;
            case 9:
                kjd kjdVar2 = (kjd) this.b;
                TLObject tLObject = (TLObject) this.c;
                jjd jjdVar2 = (jjd) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    jjdVar2.e = document;
                    jjdVar2.f = tL_wallPaper;
                    kjdVar2.c(jjdVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = jjdVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(kjdVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(y50.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                kjdVar2.a(jjdVar2, null);
                return;
            default:
                omd omdVar = (omd) this.b;
                ((ArrayDeque) omdVar.b).addLast(new nmd((wq2) this.c, (bf9) this.d, (RequestTimeDelegate) this.e));
                omdVar.o();
                return;
        }
    }

    public h9d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
