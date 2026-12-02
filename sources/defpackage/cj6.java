package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cj6 extends csa {
    public final xk6 E;
    public final ii6 a;
    public final TextView b;
    public final TextView c;
    public final sua d;
    public final w69 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final aj6 y;

    public cj6(defpackage.xk6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj6.<init>(xk6, android.content.Context):void");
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
        this.E.y1(true, true);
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
        return ue6.M0(2131748469, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ii6 ii6Var = this.a;
        ii6Var.e = true;
        for (rl2 rl2Var : ii6Var.f) {
            rl2Var.B(0.0f);
        }
        String code = ii6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        xk6 xk6Var = this.E;
        xk6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) xk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vx3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        gl.e3(new aj6(this, (byte) 0), xk6.A0);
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
        ii6 ii6Var = this.a;
        ii6Var.setText("");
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
            valueOf.setSpan(new xrb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(gl.n0(ue6.M0(2131745795, null), valueOf));
        this.E.M1(ii6Var);
        ii6Var.requestFocus();
    }

    public final void n(boolean z) {
        ii6 ii6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            ii6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (rl2 rl2Var : ii6Var.f) {
                rl2Var.setText("");
            }
        }
        for (rl2 rl2Var2 : ii6Var.f) {
            rl2Var2.A(1.0f);
        }
        ii6Var.f[0].requestFocus();
        gl.B3(10.0f, ii6Var, new aj6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(etb.w0(null, etb.G6, false));
        this.c.setTextColor(etb.w0(null, etb.D6, false));
        this.d.setTextColor(etb.w0(null, etb.q6, false));
        this.a.invalidate();
    }
}
