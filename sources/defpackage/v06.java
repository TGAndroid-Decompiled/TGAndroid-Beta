package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class v06 extends qy0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public h41 o1;

    public v06(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.nvb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v06.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, nvb):void");
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), ul.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, h41 h41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (h41Var == null) {
            h41Var = h41.b0(eVar);
        }
        w31 w31Var = new w31(context, eVar.getResourceProvider());
        w31Var.a.f(2131624290, 28, 28, null);
        w31Var.b.setText(fg6.M0(2131745834, null));
        if (z) {
            M0 = fg6.M0(2131745844, null);
        } else {
            M0 = fg6.M0(2131745840, null);
        }
        w31Var.c.setText(M0);
        h41Var.b(w31Var, 2750).j();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (w0 = svb.w0(svb.d6, this.H0)) != this.F0) {
                G(w0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
