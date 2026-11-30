package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class ep2 extends FrameLayout {
    public a a;
    public final mz1 b;
    public final FrameLayout c;
    public hcc d;
    public boolean e;
    public final gp2 f;

    public ep2(gp2 gp2Var, Context context) {
        super(context);
        this.f = gp2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, que.e(-1, -1, 119));
        mz1 mz1Var = new mz1(getContext());
        this.b = mz1Var;
        mz1Var.setupColorKey(pqb.a7);
        mz1Var.setFadeZoneBottom(gl.M(72.0f) + gl.n);
        mz1Var.setFadeHeightBottom(gl.M(24.0f));
        mz1Var.setFadeZoneTop(gl.M(64.0f) + gl.m);
        mz1Var.a.b(-gl.M(20.0f), false);
        frameLayout.addView(mz1Var, que.g());
    }

    public final void a() {
        this.d.j(new cp2(this, (byte) 0));
        dp2 dp2Var = new dp2(this);
        dp2Var.n(350L);
        dp2Var.o(t43.h);
        dp2Var.C = false;
        dp2Var.m = false;
        this.d.setItemAnimator(dp2Var);
    }

    public float b() {
        float f = gl.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            na9 U = this.d.U(childAt);
            if (U != null) {
                tac G = this.d.g3.G(U.b());
                if (G != null && G.d != 99) {
                    f = Math.min(childAt.getY() + this.c.getPaddingTop(), f);
                }
            }
        }
        return f;
    }

    public void c() {
        float b = b();
        a aVar = this.a;
        if (aVar != null) {
            aVar.setTranslationY(Math.max(gl.m, b));
        }
    }
}
