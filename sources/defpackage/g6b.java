package defpackage;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class g6b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public g6b(WalletEngine2 walletEngine2, pbf pbfVar, bfe bfeVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = pbfVar;
        this.e = bfeVar;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6b.run():void");
    }

    public g6b(meb mebVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = mebVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public g6b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public g6b(List list, nbf nbfVar, lbc lbcVar, mtc mtcVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = nbfVar;
        this.c = lbcVar;
        this.d = mtcVar;
        this.e = activity;
    }

    public g6b(h7b h7bVar, TLRPC.TL_error tL_error, nbf nbfVar, TLObject tLObject, q7c q7cVar) {
        this.a = (byte) 3;
        this.b = h7bVar;
        this.c = tL_error;
        this.f = nbfVar;
        this.d = tLObject;
        this.e = q7cVar;
    }

    public g6b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, nbf nbfVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = nbfVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public g6b(boolean[] zArr, WebView webView, zyf zyfVar, String str, yv0 yv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = zyfVar;
        this.d = str;
        this.f = yv0Var;
    }
}
