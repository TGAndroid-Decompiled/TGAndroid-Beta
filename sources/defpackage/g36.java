package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class g36 extends dz0 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final dwb n1;
    public final tub o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public u41 r1;

    public g36(android.content.Context r29, org.telegram.tgnet.TLObject r30, java.lang.String r31, org.telegram.ui.ActionBar.e r32, defpackage.wie r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g36.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, wie):void");
    }

    public static void A0(Context context, e eVar, u41 u41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (u41Var == null) {
            u41Var = u41.b0(eVar);
        }
        k41 k41Var = new k41(context, eVar.getResourceProvider());
        k41Var.a.f(2131624304, 28, 28, null);
        k41Var.b.setText(ki6.M0(2131745723, null));
        if (z) {
            M0 = ki6.M0(2131745733, null);
        } else {
            M0 = ki6.M0(2131745729, null);
        }
        k41Var.c.setText(M0);
        u41Var.b(k41Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, dwb dwbVar, int i) {
        String str = dwbVar.participants.get(i).first_name;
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
            if (this.I0 == this.k1 && (u0 = aje.u0(aje.X5, this.K0)) != this.I0) {
                E(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
