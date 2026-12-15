package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rm6 extends twa {
    public final lo6 E;
    public final wl6 a;
    public final TextView b;
    public final TextView c;
    public final lza d;
    public final hb9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final om6 y;

    public rm6(defpackage.lo6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm6.<init>(lo6, android.content.Context):void");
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
        return ii6.M0(2131748444, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        wl6 wl6Var = this.a;
        wl6Var.e = true;
        for (zm2 zm2Var : wl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = wl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        lo6 lo6Var = this.E;
        lo6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) lo6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new oz3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        bm.g3(new om6(this, (byte) 0), lo6.C0);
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
        wl6 wl6Var = this.a;
        wl6Var.setText("");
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
            valueOf.setSpan(new ywb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(ii6.M0(2131745720, null), valueOf));
        this.E.O1(wl6Var);
        wl6Var.requestFocus();
    }

    public final void n(boolean z) {
        wl6 wl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            wl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : wl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : wl6Var.f) {
            zm2Var2.B(1.0f);
        }
        wl6Var.f[0].requestFocus();
        bm.D3(10.0f, wl6Var, new om6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(eyb.v0(null, eyb.A6, false));
        this.c.setTextColor(eyb.v0(null, eyb.x6, false));
        this.d.setTextColor(eyb.v0(null, eyb.k6, false));
        this.a.invalidate();
    }
}
