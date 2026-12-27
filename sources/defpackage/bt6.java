package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class bt6 extends h6b {
    public final xu6 H;
    public final gs6 a;
    public final TextView b;
    public final TextView c;
    public final x8b d;
    public final tj9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final zs6 y;

    public bt6(defpackage.xu6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt6.<init>(xu6, android.content.Context):void");
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override
    public final void d() {
        this.n = false;
    }

    @Override
    public String getHeaderName() {
        return qo6.M0(2131748365, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        gs6 gs6Var = this.a;
        gs6Var.e = true;
        for (wo2 wo2Var : gs6Var.f) {
            wo2Var.C(0.0f);
        }
        String code = gs6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        xu6 xu6Var = this.H;
        xu6Var.R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.code = code;
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new l34(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        an.i3(new zs6(this, (byte) 0), xu6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("recoveryview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("recoveryview_code", code);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("recoveryview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        gs6 gs6Var = this.a;
        gs6Var.setText("");
        this.f = bundle;
        this.h = bundle.getString("password");
        this.r = this.f.getString("requestPhone");
        this.s = this.f.getString("phoneHash");
        this.w = this.f.getString("phoneCode");
        String string = this.f.getString("email_unconfirmed_pattern");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(string);
        int indexOf = string.indexOf(42);
        int lastIndexOf = string.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            ?? obj = new Object();
            obj.a |= 256;
            obj.b = indexOf;
            int i = lastIndexOf + 1;
            obj.c = i;
            valueOf.setSpan(new hqd(obj, 0), indexOf, i, 0);
        }
        this.d.setText(an.n0(qo6.M0(2131745642, null), valueOf));
        this.H.d2(gs6Var);
        gs6Var.requestFocus();
    }

    public final void n(boolean z) {
        gs6 gs6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            gs6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (wo2 wo2Var : gs6Var.f) {
                wo2Var.setText("");
            }
        }
        for (wo2 wo2Var2 : gs6Var.f) {
            wo2Var2.B(1.0f);
        }
        gs6Var.f[0].requestFocus();
        an.F3(10.0f, gs6Var, new zs6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(ord.v0(null, ord.A6, false));
        this.c.setTextColor(ord.v0(null, ord.x6, false));
        this.d.setTextColor(ord.v0(null, ord.k6, false));
        this.a.invalidate();
    }
}
