package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class pn6 extends axa {
    public final kp6 H;
    public final tm6 a;
    public final TextView b;
    public final TextView c;
    public final qza d;
    public final lc9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final nn6 y;

    public pn6(defpackage.kp6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.<init>(kp6, android.content.Context):void");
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
    public final void e() {
        this.n = false;
    }

    @Override
    public String getHeaderName() {
        return fj6.M0(2131748332, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tm6 tm6Var = this.a;
        tm6Var.e = true;
        for (im2 im2Var : tm6Var.f) {
            im2Var.C(0.0f);
        }
        String code = tm6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        kp6 kp6Var = this.H;
        kp6Var.R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.code = code;
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j04(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        nm.i3(new nn6(this, (byte) 0), kp6.G0);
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
        tm6 tm6Var = this.a;
        tm6Var.setText("");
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
            valueOf.setSpan(new pke(obj, 0), indexOf, i, 0);
        }
        this.d.setText(nm.n0(fj6.M0(2131745609, null), valueOf));
        this.H.d2(tm6Var);
        tm6Var.requestFocus();
    }

    public final void n(boolean z) {
        tm6 tm6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            tm6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (im2 im2Var : tm6Var.f) {
                im2Var.setText("");
            }
        }
        for (im2 im2Var2 : tm6Var.f) {
            im2Var2.B(1.0f);
        }
        tm6Var.f[0].requestFocus();
        nm.F3(10.0f, tm6Var, new nn6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(yle.v0(null, yle.A6, false));
        this.c.setTextColor(yle.v0(null, yle.x6, false));
        this.d.setTextColor(yle.v0(null, yle.k6, false));
        this.a.invalidate();
    }
}
