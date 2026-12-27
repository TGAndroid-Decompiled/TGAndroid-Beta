package defpackage;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class pfb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pfb(WalletEngine2 walletEngine2, lhe lheVar, lkd lkdVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = lheVar;
        this.e = lkdVar;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pfb.run():void");
    }

    public pfb(bob bobVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = bobVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public pfb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public pfb(List list, jhe jheVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = jheVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public pfb(sgb sgbVar, TLRPC.TL_error tL_error, jhe jheVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 3;
        this.b = sgbVar;
        this.c = tL_error;
        this.f = jheVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public pfb(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, jhe jheVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = jheVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public pfb(boolean[] zArr, WebView webView, k79 k79Var, String str, yw0 yw0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = k79Var;
        this.d = str;
        this.f = yw0Var;
    }
}
