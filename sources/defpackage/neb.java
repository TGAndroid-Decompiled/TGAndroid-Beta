package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class neb extends web {
    public final ueb N;

    public neb(ueb uebVar, Context context, atb atbVar, keb kebVar) {
        super(context, atbVar, kebVar);
        this.N = uebVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ueb uebVar = this.N;
        m85 m85Var = uebVar.E;
        float y = getY();
        FrameLayout frameLayout = uebVar.e;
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
        ueb uebVar = this.N;
        m85 m85Var = uebVar.E;
        float y = getY();
        FrameLayout frameLayout = uebVar.e;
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
