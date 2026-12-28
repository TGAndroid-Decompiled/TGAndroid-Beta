package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class tm6 extends fva {
    public final po6 H;
    public final zl6 a;
    public final TextView b;
    public final TextView c;
    public final vxa d;
    public final sa9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final rm6 y;

    public tm6(defpackage.po6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm6.<init>(po6, android.content.Context):void");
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
        return ki6.M0(2131748365, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        zl6 zl6Var = this.a;
        zl6Var.e = true;
        for (hm2 hm2Var : zl6Var.f) {
            hm2Var.C(0.0f);
        }
        String code = zl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        po6 po6Var = this.H;
        po6Var.R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.code = code;
        i = ((e) po6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new i04(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        nm.i3(new rm6(this, (byte) 0), po6.G0);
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
        zl6 zl6Var = this.a;
        zl6Var.setText("");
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
            valueOf.setSpan(new the(obj, 0), indexOf, i, 0);
        }
        this.d.setText(nm.n0(ki6.M0(2131745642, null), valueOf));
        this.H.d2(zl6Var);
        zl6Var.requestFocus();
    }

    public final void n(boolean z) {
        zl6 zl6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            zl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (hm2 hm2Var : zl6Var.f) {
                hm2Var.setText("");
            }
        }
        for (hm2 hm2Var2 : zl6Var.f) {
            hm2Var2.B(1.0f);
        }
        zl6Var.f[0].requestFocus();
        nm.F3(10.0f, zl6Var, new rm6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(aje.v0(null, aje.A6, false));
        this.c.setTextColor(aje.v0(null, aje.x6, false));
        this.d.setTextColor(aje.v0(null, aje.k6, false));
        this.a.invalidate();
    }
}
