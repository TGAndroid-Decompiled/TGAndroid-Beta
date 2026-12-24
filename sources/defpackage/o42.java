package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class o42 extends teb {
    public final byte L = 1;
    public final Object M;

    public o42(scc sccVar, Context context, po4 po4Var) {
        super(context, po4Var, 0, null);
        this.M = sccVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                scc sccVar = (scc) this.M;
                wac wacVar = sccVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) wacVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) wacVar.d).animate().cancel();
                TextView textView = (TextView) sccVar.n.d;
                if (z) {
                    f = 0.0f;
                }
                textView.setAlpha(f);
                return;
            default:
                super.e(z, z2);
                return;
        }
    }

    @Override
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((b52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                wea weaVar = ((sea) this.M).d;
                super.onMeasure(i, vu8.g(weaVar.e, weaVar.n - weaVar.r.getPaddingTop(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((b52) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public o42(int i, n83 n83Var, sea seaVar, Context context) {
        super(context, null, i, n83Var);
        this.M = seaVar;
    }

    public o42(b52 b52Var, Context context, po4 po4Var, k0c k0cVar) {
        super(context, po4Var, 1, k0cVar);
        this.M = b52Var;
    }
}
