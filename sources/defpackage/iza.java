package defpackage;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class iza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public iza(WalletEngine2 walletEngine2, tjf tjfVar, coe coeVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = tjfVar;
        this.e = coeVar;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iza.run():void");
    }

    public iza(l7b l7bVar, String str, jxb jxbVar, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = l7bVar;
        this.d = str;
        this.c = jxbVar;
        this.e = tLObject;
        this.f = textView;
    }

    public iza(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public iza(List list, rjf rjfVar, p7c p7cVar, jyc jycVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = rjfVar;
        this.c = p7cVar;
        this.d = jycVar;
        this.e = activity;
    }

    public iza(l0b l0bVar, jxb jxbVar, rjf rjfVar, TLObject tLObject, u2c u2cVar) {
        this.a = (byte) 2;
        this.b = l0bVar;
        this.c = jxbVar;
        this.f = rjfVar;
        this.d = tLObject;
        this.e = u2cVar;
    }

    public iza(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, rjf rjfVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = rjfVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public iza(boolean[] zArr, WebView webView, r6g r6gVar, String str, nv0 nv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = r6gVar;
        this.d = str;
        this.f = nv0Var;
    }
}
