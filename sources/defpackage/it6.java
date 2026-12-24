package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_checkRecoveryPassword;
import org.telegram.ui.ActionBar.e;
public final class it6 extends o6b {
    public final ev6 H;
    public final ms6 a;
    public final TextView b;
    public final TextView c;
    public final e9b d;
    public final yj9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final gt6 y;

    public it6(defpackage.ev6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it6.<init>(ev6, android.content.Context):void");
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
        return xo6.M0(2131748362, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ms6 ms6Var = this.a;
        ms6Var.e = true;
        for (ep2 ep2Var : ms6Var.f) {
            ep2Var.C(0.0f);
        }
        String code = ms6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ev6 ev6Var = this.H;
        ev6Var.R1(0, true);
        TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
        tLMethod_auth_checkRecoveryPassword.code = code;
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkRecoveryPassword, new q34(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        cn.h3(new gt6(this, (byte) 0), ev6.G0);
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
        ms6 ms6Var = this.a;
        ms6Var.setText("");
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
            valueOf.setSpan(new d7c(obj, 0), indexOf, i, 0);
        }
        this.d.setText(cn.n0(xo6.M0(2131745639, null), valueOf));
        this.H.d2(ms6Var);
        ms6Var.requestFocus();
    }

    public final void n(boolean z) {
        ms6 ms6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            ms6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (ep2 ep2Var : ms6Var.f) {
                ep2Var.setText("");
            }
        }
        for (ep2 ep2Var2 : ms6Var.f) {
            ep2Var2.B(1.0f);
        }
        ms6Var.f[0].requestFocus();
        cn.E3(10.0f, ms6Var, new gt6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(l8c.v0(null, l8c.A6, false));
        this.c.setTextColor(l8c.v0(null, l8c.x6, false));
        this.d.setTextColor(l8c.v0(null, l8c.k6, false));
        this.a.invalidate();
    }
}
