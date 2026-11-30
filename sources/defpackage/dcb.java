package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class dcb extends lcb {
    public final jcb N;

    public dcb(jcb jcbVar, Context context, kqb kqbVar, acb acbVar) {
        super(context, kqbVar, acbVar);
        this.N = jcbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        jcb jcbVar = this.N;
        m65 m65Var = jcbVar.E;
        float y = getY();
        FrameLayout frameLayout = jcbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        m65Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        jcb jcbVar = this.N;
        m65 m65Var = jcbVar.E;
        float y = getY();
        FrameLayout frameLayout = jcbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        m65Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
