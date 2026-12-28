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
public final class djf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public djf(ctf ctfVar, TLObject tLObject, btf btfVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 9;
        this.b = ctfVar;
        this.c = tLObject;
        this.e = btfVar;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        qsf g;
        Object putIfAbsent;
        String str;
        w1d w1dVar;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.d, (TLObject) this.c, (l7e) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (wic) this.d, (x7e) this.e);
                return;
            case 2:
                ((cof) this.b).O0((LinearLayout) this.d, (c) this.c, (g16) this.e);
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.d;
                a8 a8Var = (a8) this.c;
                djf djfVar = (djf) this.e;
                p63 p63Var = ((c) this.b).h;
                if (p63Var.f() != null && !zArr[0]) {
                    a8Var.setSubtext(p63Var.i());
                    djfVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$signMessage$13((w7f) this.d, (String) this.c, (String) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.c, (w7f) this.e);
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.c, (a8f) this.e);
                return;
            case 7:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (w7f) this.d, (TL_wallet.walletTransaction) this.c, (String) this.e);
                return;
            case 8:
                ctf ctfVar = (ctf) this.b;
                cp5 cp5Var = (cp5) this.c;
                btf btfVar = (btf) this.e;
                ConcurrentHashMap concurrentHashMap = etf.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = etf.c();
                } else {
                    String a = cp5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = etf.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = etf.g(etf.b(cp5Var));
                    }
                }
                nm.h3(new atf(ctfVar, g, btfVar));
                return;
            case 9:
                ctf ctfVar2 = (ctf) this.b;
                TLObject tLObject = (TLObject) this.c;
                btf btfVar2 = (btf) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                if ((tLObject instanceof w1d) && (document = (w1dVar = (w1d) tLObject).document) != null) {
                    btfVar2.e = document;
                    btfVar2.f = w1dVar;
                    ctfVar2.c(btfVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = btfVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(ctfVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(h50.i("rejected_", str2), System.currentTimeMillis()).apply();
                }
                ctfVar2.a(btfVar2, null);
                return;
            default:
                ewf ewfVar = (ewf) this.b;
                ((ArrayDeque) ewfVar.b).addLast(new dwf((zn2) this.d, (y59) this.c, (RequestTimeDelegate) this.e));
                ewfVar.z();
                return;
        }
    }

    public djf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public djf(VoIPService voIPService, TLObject tLObject, wic wicVar, x7e x7eVar) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.c = tLObject;
        this.d = wicVar;
        this.e = x7eVar;
    }
}
