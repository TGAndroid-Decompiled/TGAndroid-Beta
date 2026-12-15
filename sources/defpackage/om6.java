package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class om6 extends pwa {
    public final io6 E;
    public final tl6 a;
    public final TextView b;
    public final TextView c;
    public final hza d;
    public final db9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final lm6 y;

    public om6(defpackage.io6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om6.<init>(io6, android.content.Context):void");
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
        this.E.z1(true, true);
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
        return fi6.M0(2131748444, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tl6 tl6Var = this.a;
        tl6Var.e = true;
        for (zm2 zm2Var : tl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = tl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        io6 io6Var = this.E;
        io6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) io6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new lz3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        bm.g3(new lm6(this, (byte) 0), io6.C0);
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
        tl6 tl6Var = this.a;
        tl6Var.setText("");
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
            valueOf.setSpan(new pwb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(fi6.M0(2131745720, null), valueOf));
        this.E.O1(tl6Var);
        tl6Var.requestFocus();
    }

    public final void n(boolean z) {
        tl6 tl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            tl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : tl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : tl6Var.f) {
            zm2Var2.B(1.0f);
        }
        tl6Var.f[0].requestFocus();
        bm.D3(10.0f, tl6Var, new lm6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(vxb.v0(null, vxb.A6, false));
        this.c.setTextColor(vxb.v0(null, vxb.x6, false));
        this.d.setTextColor(vxb.v0(null, vxb.k6, false));
        this.a.invalidate();
    }
}
