package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class d86 extends jz0 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public d51 r1;

    public d86(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.f6c r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d86.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, f6c):void");
    }

    public static CharSequence x0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), cm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void y0(Context context, e eVar, d51 d51Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d51Var == null) {
            d51Var = d51.b0(eVar);
        }
        t41 t41Var = new t41(context, eVar.getResourceProvider());
        t41Var.a.f(2131624303, 28, 28, null);
        t41Var.b.setText(on6.M0(2131745765, null));
        if (z) {
            M0 = on6.M0(2131745775, null);
        } else {
            M0 = on6.M0(2131745771, null);
        }
        t41Var.c.setText(M0);
        d51Var.b(t41Var, 2750).j();
    }

    @Override
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.I0 == this.k1 && (u0 = j6c.u0(j6c.X5, this.K0)) != this.I0) {
                E(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
