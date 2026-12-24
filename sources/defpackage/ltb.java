package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ltb extends ttb {
    public final rtb Q;

    public ltb(rtb rtbVar, Context context, h8c h8cVar, itb itbVar) {
        super(context, h8cVar, itbVar);
        this.Q = rtbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        rtb rtbVar = this.Q;
        vh5 vh5Var = rtbVar.H;
        float y = getY();
        FrameLayout frameLayout = rtbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        vh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        rtb rtbVar = this.Q;
        vh5 vh5Var = rtbVar.H;
        float y = getY();
        FrameLayout frameLayout = rtbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        vh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
