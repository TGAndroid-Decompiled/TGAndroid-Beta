package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_checkRecoveryPassword;
import org.telegram.ui.ActionBar.e;
public final class gn6 extends uya {
    public final cp6 E;
    public final lm6 a;
    public final TextView b;
    public final TextView c;
    public final j1b d;
    public final fd9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final dn6 y;

    public gn6(defpackage.cp6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn6.<init>(cp6, android.content.Context):void");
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
        this.E.H1(true, true);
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
        return wi6.M0(2131748395, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        lm6 lm6Var = this.a;
        lm6Var.e = true;
        for (ym2 ym2Var : lm6Var.f) {
            ym2Var.C(0.0f);
        }
        String code = lm6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        cp6 cp6Var = this.E;
        cp6Var.K1(0, true);
        TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
        tLMethod_auth_checkRecoveryPassword.code = code;
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkRecoveryPassword, new oz3(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        bm.h3(new dn6(this, (byte) 0), cp6.D0);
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
        lm6 lm6Var = this.a;
        lm6Var.setText("");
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
            valueOf.setSpan(new hzb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(wi6.M0(2131745670, null), valueOf));
        this.E.W1(lm6Var);
        lm6Var.requestFocus();
    }

    public final void n(boolean z) {
        lm6 lm6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            lm6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (ym2 ym2Var : lm6Var.f) {
                ym2Var.setText("");
            }
        }
        for (ym2 ym2Var2 : lm6Var.f) {
            ym2Var2.B(1.0f);
        }
        lm6Var.f[0].requestFocus();
        bm.E3(10.0f, lm6Var, new dn6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(p0c.v0(null, p0c.A6, false));
        this.c.setTextColor(p0c.v0(null, p0c.x6, false));
        this.d.setTextColor(p0c.v0(null, p0c.k6, false));
        this.a.invalidate();
    }
}
