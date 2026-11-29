package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class vf9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        wf9 wf9Var = (wf9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        wqb wqbVar = wf9Var.P;
        t49 t49Var = wf9Var.c;
        uf9 uf9Var = wf9Var.b0;
        if (uf9Var == null || wf9Var.a0 != stargiftattributepattern.document.id) {
            wf9Var.a0 = stargiftattributepattern.document.id;
            if (uf9Var != null) {
                uf9Var.o(t49Var);
            }
            ?? wmVar = new wm(3, wf9Var.W, stargiftattributepattern.document);
            wf9Var.b0 = wmVar;
            asb.x(wf9Var, wmVar, brb.E8, wqbVar, PorterDuff.Mode.SRC_IN);
        }
        if (t49Var.isAttachedToWindow()) {
            wf9Var.b0.b(t49Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = hm.u1(spannableStringBuilder, str, wqbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new bbc(hm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        wf9Var.j(spannableStringBuilder, 0, wf9Var.b0);
        wf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new wf9(i, wqbVar, context);
    }
}
