package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ah6 extends ppa {
    public final vi6 E;
    public final gg6 a;
    public final TextView b;
    public final TextView c;
    public final fsa d;
    public final m49 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final yg6 y;

    public ah6(defpackage.vi6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah6.<init>(vi6, android.content.Context):void");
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
        this.E.x1(true, true);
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
        return sc6.M0(2131748472, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        gg6 gg6Var = this.a;
        gg6Var.e = true;
        for (xk2 xk2Var : gg6Var.f) {
            xk2Var.B(0.0f);
        }
        String code = gg6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        vi6 vi6Var = this.E;
        vi6Var.A1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) vi6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vw3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        gl.e3(new yg6(this, (byte) 0), vi6.A0);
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
        gg6 gg6Var = this.a;
        gg6Var.setText("");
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
            valueOf.setSpan(new ipb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(gl.n0(sc6.M0(2131745800, null), valueOf));
        this.E.L1(gg6Var);
        gg6Var.requestFocus();
    }

    public final void n(boolean z) {
        gg6 gg6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            gg6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (xk2 xk2Var : gg6Var.f) {
                xk2Var.setText("");
            }
        }
        for (xk2 xk2Var2 : gg6Var.f) {
            xk2Var2.A(1.0f);
        }
        gg6Var.f[0].requestFocus();
        gl.B3(10.0f, gg6Var, new yg6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(pqb.w0(null, pqb.G6, false));
        this.c.setTextColor(pqb.w0(null, pqb.D6, false));
        this.d.setTextColor(pqb.w0(null, pqb.q6, false));
        this.a.invalidate();
    }
}
