package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nk6 extends qua {
    public final im6 E;
    public final tj6 a;
    public final TextView b;
    public final TextView c;
    public final hxa d;
    public final g99 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final lk6 y;

    public nk6(defpackage.im6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk6.<init>(im6, android.content.Context):void");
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
    public final void d() {
        this.n = false;
    }

    @Override
    public String getHeaderName() {
        return fg6.M0(2131748470, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tj6 tj6Var = this.a;
        tj6Var.e = true;
        for (jm2 jm2Var : tj6Var.f) {
            jm2Var.C(0.0f);
        }
        String code = tj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        im6 im6Var = this.E;
        im6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vy3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        ul.f3(new lk6(this, (byte) 0), im6.A0);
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
        tj6 tj6Var = this.a;
        tj6Var.setText("");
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
            valueOf.setSpan(new kub(obj, 0), indexOf, i, 0);
        }
        this.d.setText(ul.n0(fg6.M0(2131745753, null), valueOf));
        this.E.M1(tj6Var);
        tj6Var.requestFocus();
    }

    public final void n(boolean z) {
        tj6 tj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            tj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (jm2 jm2Var : tj6Var.f) {
                jm2Var.setText("");
            }
        }
        for (jm2 jm2Var2 : tj6Var.f) {
            jm2Var2.B(1.0f);
        }
        tj6Var.f[0].requestFocus();
        ul.C3(10.0f, tj6Var, new lk6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(svb.x0(null, svb.G6, false));
        this.c.setTextColor(svb.x0(null, svb.D6, false));
        this.d.setTextColor(svb.x0(null, svb.q6, false));
        this.a.invalidate();
    }
}
