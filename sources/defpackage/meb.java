package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class meb extends veb {
    public final teb N;

    public meb(teb tebVar, Context context, ysb ysbVar, jeb jebVar) {
        super(context, ysbVar, jebVar);
        this.N = tebVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        teb tebVar = this.N;
        n85 n85Var = tebVar.E;
        float y = getY();
        FrameLayout frameLayout = tebVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        n85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        teb tebVar = this.N;
        n85 n85Var = tebVar.E;
        float y = getY();
        FrameLayout frameLayout = tebVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        n85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
