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
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;
public final class vfb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vfb(WalletEngine2 walletEngine2, fyc fycVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = fycVar;
        this.e = tLMethod_wallet_sendTransfer;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfb.run():void");
    }

    public vfb(iob iobVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = iobVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public vfb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public vfb(List list, dyc dycVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = dycVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public vfb(ygb ygbVar, TLRPC.TL_error tL_error, dyc dycVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = ygbVar;
        this.c = tL_error;
        this.f = dycVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public vfb(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, dyc dycVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = dycVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public vfb(boolean[] zArr, WebView webView, p89 p89Var, String str, dx0 dx0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = p89Var;
        this.d = str;
        this.f = dx0Var;
    }
}
