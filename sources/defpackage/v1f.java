package defpackage;

import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class v1f extends ov7 {
    public final h2f e;

    public v1f(h2f h2fVar, e eVar, ule uleVar, tlb tlbVar) {
        super(eVar, uleVar, tlbVar);
        this.e = h2fVar;
    }

    @Override
    public final void a() {
        this.e.dismiss();
    }

    @Override
    public final FrameLayout b() {
        return (FrameLayout) this.e.b;
    }

    @Override
    public final int m() {
        return yle.u0(yle.b5, this.e.K0);
    }

    @Override
    public final void r(l4a l4aVar) {
        h2f h2fVar = this.e;
        if (!h2fVar.L && nm.O1(h2fVar.getContext())) {
            if (h2fVar.a2 && l4aVar.getWindow() != null) {
                l4aVar.getWindow().addFlags(8192);
            }
            h2fVar.W1 = l4aVar;
            l4aVar.show();
        }
    }

    @Override
    public final CharacterStyle u(od6 od6Var, CharacterStyle characterStyle) {
        f2f[] f2fVarArr;
        if (characterStyle != null && (od6Var.getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) od6Var.getText();
            for (f2f f2fVar : (f2f[]) spanned.getSpans(0, spanned.length(), f2f.class)) {
                if (f2fVar.a == characterStyle) {
                    return f2fVar;
                }
            }
            return null;
        }
        return null;
    }
}
