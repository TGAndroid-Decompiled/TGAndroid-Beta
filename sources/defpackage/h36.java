package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class h36 extends dz0 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final lyb n1;
    public final bxb o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public v41 r1;

    public h36(android.content.Context r29, org.telegram.tgnet.TLObject r30, java.lang.String r31, org.telegram.ui.ActionBar.e r32, defpackage.ule r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, ule):void");
    }

    public static void A0(Context context, e eVar, v41 v41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (v41Var == null) {
            v41Var = v41.b0(eVar);
        }
        l41 l41Var = new l41(context, eVar.getResourceProvider());
        l41Var.a.f(2131624304, 28, 28, null);
        l41Var.b.setText(fj6.M0(2131745690, null));
        if (z) {
            M0 = fj6.M0(2131745700, null);
        } else {
            M0 = fj6.M0(2131745696, null);
        }
        l41Var.c.setText(M0);
        v41Var.b(l41Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, lyb lybVar, int i) {
        String str = lybVar.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), nm.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.I0 == this.k1 && (u0 = yle.u0(yle.X5, this.K0)) != this.I0) {
                E(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
