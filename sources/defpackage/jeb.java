package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class jeb extends seb {
    public final qeb N;

    public jeb(qeb qebVar, Context context, vsb vsbVar, geb gebVar) {
        super(context, vsbVar, gebVar);
        this.N = qebVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        qeb qebVar = this.N;
        m85 m85Var = qebVar.E;
        float y = getY();
        FrameLayout frameLayout = qebVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        m85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        qeb qebVar = this.N;
        m85 m85Var = qebVar.E;
        float y = getY();
        FrameLayout frameLayout = qebVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        m85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
