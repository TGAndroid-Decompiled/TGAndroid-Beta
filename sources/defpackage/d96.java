package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class d96 extends d01 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public x51 r1;

    public d96(android.content.Context r29, org.telegram.tgnet.TLObject r30, java.lang.String r31, org.telegram.ui.ActionBar.e r32, defpackage.krd r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d96.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, krd):void");
    }

    public static void A0(Context context, e eVar, x51 x51Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (x51Var == null) {
            x51Var = x51.b0(eVar);
        }
        n51 n51Var = new n51(context, eVar.getResourceProvider());
        n51Var.a.f(2131624304, 28, 28, null);
        n51Var.b.setText(qo6.M0(2131745723, null));
        if (z) {
            M0 = qo6.M0(2131745733, null);
        } else {
            M0 = qo6.M0(2131745729, null);
        }
        n51Var.c.setText(M0);
        x51Var.b(n51Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), an.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.I0 == this.k1 && (u0 = ord.u0(ord.X5, this.K0)) != this.I0) {
                E(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
