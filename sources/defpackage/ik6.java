package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ik6 extends hua {
    public final dm6 E;
    public final oj6 a;
    public final TextView b;
    public final TextView c;
    public final ywa d;
    public final x89 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final gk6 y;

    public ik6(defpackage.dm6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik6.<init>(dm6, android.content.Context):void");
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
        return ag6.M0(2131748469, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        oj6 oj6Var = this.a;
        oj6Var.e = true;
        for (em2 em2Var : oj6Var.f) {
            em2Var.C(0.0f);
        }
        String code = oj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        dm6 dm6Var = this.E;
        dm6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) dm6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new ry3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        pl.f3(new gk6(this, (byte) 0), dm6.A0);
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
        oj6 oj6Var = this.a;
        oj6Var.setText("");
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
            valueOf.setSpan(new dub(obj, 0), indexOf, i, 0);
        }
        this.d.setText(pl.n0(ag6.M0(2131745752, null), valueOf));
        this.E.M1(oj6Var);
        oj6Var.requestFocus();
    }

    public final void n(boolean z) {
        oj6 oj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            oj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (em2 em2Var : oj6Var.f) {
                em2Var.setText("");
            }
        }
        for (em2 em2Var2 : oj6Var.f) {
            em2Var2.B(1.0f);
        }
        oj6Var.f[0].requestFocus();
        pl.C3(10.0f, oj6Var, new gk6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(lvb.w0(null, lvb.G6, false));
        this.c.setTextColor(lvb.w0(null, lvb.D6, false));
        this.d.setTextColor(lvb.w0(null, lvb.q6, false));
        this.a.invalidate();
    }
}
