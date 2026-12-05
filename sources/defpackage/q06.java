package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class q06 extends ly0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public c41 o1;

    public q06(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.hvb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q06.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, hvb):void");
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), pl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, c41 c41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (c41Var == null) {
            c41Var = c41.b0(eVar);
        }
        r31 r31Var = new r31(context, eVar.getResourceProvider());
        r31Var.a.f(2131624289, 28, 28, null);
        r31Var.b.setText(ag6.M0(2131745833, null));
        if (z) {
            M0 = ag6.M0(2131745843, null);
        } else {
            M0 = ag6.M0(2131745839, null);
        }
        r31Var.c.setText(M0);
        c41Var.b(r31Var, 2750).j();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (v0 = lvb.v0(lvb.d6, this.H0)) != this.F0) {
                G(v0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
