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
public final class q4b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public q4b(WalletEngine2 walletEngine2, blc blcVar, TL_wallet.sendTransfer sendtransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = blcVar;
        this.e = sendtransfer;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q4b.run():void");
    }

    public q4b(fdb fdbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = fdbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public q4b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public q4b(List list, zkc zkcVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = zkcVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public q4b(s5b s5bVar, TLRPC.TL_error tL_error, zkc zkcVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = s5bVar;
        this.c = tL_error;
        this.f = zkcVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public q4b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, zkc zkcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = zkcVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public q4b(boolean[] zArr, WebView webView, mz8 mz8Var, String str, qv0 qv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = mz8Var;
        this.d = str;
        this.f = qv0Var;
    }
}
