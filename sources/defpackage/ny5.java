package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class ny5 extends nx0 {
    public static final int t1 = 0;
    public int l1;
    public final String m1;
    public final e n1;
    public final TLRPC.ChatInvite o1;
    public final TLRPC.Chat p1;
    public final TextView q1;
    public final RadialProgressView r1;
    public e31 s1;

    public ny5(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.trb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny5.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, trb):void");
    }

    public static CharSequence E0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), hl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void F0(Context context, e eVar, e31 e31Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (e31Var == null) {
            e31Var = e31.b0(eVar);
        }
        t21 t21Var = new t21(context, eVar.getResourceProvider());
        t21Var.a.f(2131624289, 28, 28, null);
        t21Var.b.setText(xd6.M0(2131745880, null));
        if (z) {
            M0 = xd6.M0(2131745890, null);
        } else {
            M0 = xd6.M0(2131745886, null);
        }
        t21Var.c.setText(M0);
        e31Var.b(t21Var, 2750).j();
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.H0 == this.l1 && (v0 = xrb.v0(xrb.d6, this.J0)) != this.H0) {
                K(v0);
                this.l1 = this.H0;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
