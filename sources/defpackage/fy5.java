package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class fy5 extends my0 {
    public static final int t1 = 0;
    public int l1;
    public final String m1;
    public final e n1;
    public final TLRPC.ChatInvite o1;
    public final TLRPC.Chat p1;
    public final TextView q1;
    public final RadialProgressView r1;
    public d41 s1;

    public fy5(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.wqb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy5.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, wqb):void");
    }

    public static CharSequence E0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), hm.L(120.0f), TextUtils.TruncateAt.END);
    }

    public static void F0(Context context, e eVar, d41 d41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d41Var == null) {
            d41Var = d41.b0(eVar);
        }
        s31 s31Var = new s31(context, eVar.getResourceProvider());
        s31Var.a.f(2131624287, 28, 28, null);
        s31Var.b.setText(nd6.M0(2131745856, null));
        if (z) {
            M0 = nd6.M0(2131745866, null);
        } else {
            M0 = nd6.M0(2131745862, null);
        }
        s31Var.c.setText(M0);
        d41Var.b(s31Var, 2750).j();
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.H0 == this.l1 && (v0 = brb.v0(brb.d6, this.J0)) != this.H0) {
                K(v0);
                this.l1 = this.H0;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
