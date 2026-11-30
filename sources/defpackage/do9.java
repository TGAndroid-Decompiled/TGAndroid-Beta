package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class do9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        fo9 fo9Var = (fo9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        fk9 fk9Var = (fk9) tacVar.I;
        ho9 ho9Var = fo9Var.w;
        boolean z3 = true;
        if (fo9Var.a != mk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        fo9Var.a = mk0Var;
        fo9Var.F = fk9Var;
        fo9Var.E = sc6.a0;
        fo9Var.c(mk0Var);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        plb plbVar = new plb((TL_iv.pageBlockTable) pageBlock);
        fo9Var.G = plbVar;
        ho9Var.setModel(plbVar);
        LinkedHashSet linkedHashSet = fo9Var.I;
        Objects.requireNonNull(linkedHashSet);
        ho9Var.setSelectionProvider(new ud9(linkedHashSet, (byte) 10));
        fo9Var.A();
        mi9 mi9Var = fo9Var.r;
        mk0 mk0Var2 = fo9Var.a;
        if (mk0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = mk0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = uo9.l(richText);
                SpannableStringBuilder r = uo9.r(pageblocktable.title, null, true);
                mk0 mk0Var3 = fo9Var.a;
                if (!mk0Var3.s) {
                    mk0Var3.s = true;
                    if (r.length() != 0 && (uo9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    mk0Var3.r = z3;
                }
                mi9Var.setAutoBold(fo9Var.a.r);
                if (z2 || !String.valueOf(mi9Var.getText()).equals(l)) {
                    mi9Var.setTextSilently(yv3.m(r, mi9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    mi9Var.f();
                }
            }
        }
        fo9Var.updateColors();
        fo9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        fo9 fo9Var = new fo9(context, kqbVar);
        fo9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return fo9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
