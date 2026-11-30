package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class kx5 extends nx0 {
    public static final int t1 = 0;
    public int l1;
    public final String m1;
    public final e n1;
    public final TLRPC.ChatInvite o1;
    public final TLRPC.Chat p1;
    public final TextView q1;
    public final RadialProgressView r1;
    public e31 s1;

    public kx5(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.kqb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx5.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, kqb):void");
    }

    public static CharSequence E0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), gl.M(120.0f), TextUtils.TruncateAt.END);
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
        t21Var.b.setText(sc6.M0(2131745880, null));
        if (z) {
            M0 = sc6.M0(2131745890, null);
        } else {
            M0 = sc6.M0(2131745886, null);
        }
        t21Var.c.setText(M0);
        e31Var.b(t21Var, 2750).j();
    }

    @Override
    public final void p0() {
        int v0;
        super.p0();
        try {
            if (this.H0 == this.l1 && (v0 = pqb.v0(pqb.d6, this.J0)) != this.H0) {
                K(v0);
                this.l1 = this.H0;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
