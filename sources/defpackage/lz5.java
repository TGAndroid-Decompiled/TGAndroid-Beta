package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class lz5 extends yx0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public p31 o1;

    public lz5(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.vsb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, vsb):void");
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), gl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, p31 p31Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (p31Var == null) {
            p31Var = p31.b0(eVar);
        }
        e31 e31Var = new e31(context, eVar.getResourceProvider());
        e31Var.a.f(2131624289, 28, 28, null);
        e31Var.b.setText(ue6.M0(2131745880, null));
        if (z) {
            M0 = ue6.M0(2131745890, null);
        } else {
            M0 = ue6.M0(2131745886, null);
        }
        e31Var.c.setText(M0);
        p31Var.b(e31Var, 2750).j();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (v0 = zsb.v0(zsb.d6, this.H0)) != this.F0) {
                H(v0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
