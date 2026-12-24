package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class j36 extends ry0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public j41 o1;

    public j36(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.k0c r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j36.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, k0c):void");
    }

    public static void A0(Context context, e eVar, j41 j41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (j41Var == null) {
            j41Var = j41.b0(eVar);
        }
        y31 y31Var = new y31(context, eVar.getResourceProvider());
        y31Var.a.f(2131624291, 28, 28, null);
        y31Var.b.setText(wi6.M0(2131745751, null));
        if (z) {
            M0 = wi6.M0(2131745761, null);
        } else {
            M0 = wi6.M0(2131745757, null);
        }
        y31Var.c.setText(M0);
        j41Var.b(y31Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), bm.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (u0 = p0c.u0(p0c.X5, this.H0)) != this.F0) {
                G(u0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
