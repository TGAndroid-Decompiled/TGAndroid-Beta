package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class g06 extends ky0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public b41 o1;

    public g06(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.stb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g06.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, stb):void");
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), ol.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, b41 b41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (b41Var == null) {
            b41Var = b41.b0(eVar);
        }
        q31 q31Var = new q31(context, eVar.getResourceProvider());
        q31Var.a.f(2131624289, 28, 28, null);
        q31Var.b.setText(pf6.M0(2131745875, null));
        if (z) {
            M0 = pf6.M0(2131745885, null);
        } else {
            M0 = pf6.M0(2131745881, null);
        }
        q31Var.c.setText(M0);
        b41Var.b(q31Var, 2750).j();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (v0 = xtb.v0(xtb.d6, this.H0)) != this.F0) {
                H(v0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
