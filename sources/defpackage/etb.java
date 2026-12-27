package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class etb extends mtb {
    public final ktb Q;

    public etb(ktb ktbVar, Context context, krd krdVar, btb btbVar) {
        super(context, krdVar, btbVar);
        this.Q = ktbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ktb ktbVar = this.Q;
        mh5 mh5Var = ktbVar.H;
        float y = getY();
        FrameLayout frameLayout = ktbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        mh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        ktb ktbVar = this.Q;
        mh5 mh5Var = ktbVar.H;
        float y = getY();
        FrameLayout frameLayout = ktbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        mh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
