package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class i96 extends h01 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public b61 r1;

    public i96(android.content.Context r29, org.telegram.tgnet.TLObject r30, java.lang.String r31, org.telegram.ui.ActionBar.e r32, defpackage.z6c r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i96.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, z6c):void");
    }

    public static void A0(Context context, e eVar, b61 b61Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (b61Var == null) {
            b61Var = b61.b0(eVar);
        }
        r51 r51Var = new r51(context, eVar.getResourceProvider());
        r51Var.a.f(2131624304, 28, 28, null);
        r51Var.b.setText(uo6.M0(2131745723, null));
        if (z) {
            M0 = uo6.M0(2131745733, null);
        } else {
            M0 = uo6.M0(2131745729, null);
        }
        r51Var.c.setText(M0);
        b61Var.b(r51Var, 2750).j();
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
            if (this.I0 == this.k1 && (u0 = d7c.u0(d7c.X5, this.K0)) != this.I0) {
                F(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
