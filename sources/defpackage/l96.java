package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class l96 extends i01 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public d61 r1;

    public l96(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.h8c r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l96.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, h8c):void");
    }

    public static void A0(Context context, e eVar, d61 d61Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d61Var == null) {
            d61Var = d61.b0(eVar);
        }
        t51 t51Var = new t51(context, eVar.getResourceProvider());
        t51Var.a.f(2131624304, 28, 28, null);
        t51Var.b.setText(xo6.M0(2131745720, null));
        if (z) {
            M0 = xo6.M0(2131745730, null);
        } else {
            M0 = xo6.M0(2131745726, null);
        }
        t51Var.c.setText(M0);
        d61Var.b(t51Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), cn.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.I0 == this.k1 && (u0 = l8c.u0(l8c.X5, this.K0)) != this.I0) {
                F(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
