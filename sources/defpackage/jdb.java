package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class jdb extends rdb {
    public final pdb N;

    public jdb(pdb pdbVar, Context context, trb trbVar, gdb gdbVar) {
        super(context, trbVar, gdbVar);
        this.N = pdbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        pdb pdbVar = this.N;
        p75 p75Var = pdbVar.E;
        float y = getY();
        FrameLayout frameLayout = pdbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        p75Var.setTranslationY((Math.min(hl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        pdb pdbVar = this.N;
        p75 p75Var = pdbVar.E;
        float y = getY();
        FrameLayout frameLayout = pdbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        p75Var.setTranslationY((Math.min(hl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
