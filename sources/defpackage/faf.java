package defpackage;

import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class faf extends sca {
    public final paf s;

    public faf(paf pafVar, e eVar, wue wueVar, i9b i9bVar) {
        super(eVar, wueVar, i9bVar);
        this.s = pafVar;
    }

    @Override
    public final int G() {
        return ave.u0(ave.b5, this.s.K0);
    }

    @Override
    public final void O(ny9 ny9Var) {
        paf pafVar = this.s;
        if (!pafVar.L && pm.O1(pafVar.getContext())) {
            if (pafVar.a2 && ny9Var.getWindow() != null) {
                ny9Var.getWindow().addFlags(8192);
            }
            pafVar.W1 = ny9Var;
            ny9Var.show();
        }
    }

    @Override
    public final CharacterStyle R(aa6 aa6Var, CharacterStyle characterStyle) {
        naf[] nafVarArr;
        if (characterStyle != null && (aa6Var.getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) aa6Var.getText();
            for (naf nafVar : (naf[]) spanned.getSpans(0, spanned.length(), naf.class)) {
                if (nafVar.a == characterStyle) {
                    return nafVar;
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void d() {
        this.s.dismiss();
    }

    @Override
    public final FrameLayout g() {
        return (FrameLayout) this.s.b;
    }
}
