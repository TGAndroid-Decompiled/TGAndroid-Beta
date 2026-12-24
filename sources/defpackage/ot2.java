package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class ot2 extends FrameLayout {
    public a a;
    public final p22 b;
    public final FrameLayout c;
    public yuc d;
    public boolean e;
    public final qt2 f;

    public ot2(qt2 qt2Var, Context context) {
        super(context);
        this.f = qt2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, mgf.e(-1, -1, 119));
        p22 p22Var = new p22(getContext());
        this.b = p22Var;
        p22Var.setupColorKey(l8c.U6);
        p22Var.setFadeZoneBottom(cn.M(72.0f) + cn.n);
        p22Var.setFadeHeightBottom(cn.M(24.0f));
        p22Var.setFadeZoneTop(cn.M(64.0f) + cn.m);
        p22Var.a.b(-cn.M(20.0f), false);
        frameLayout.addView(p22Var, mgf.g());
    }

    public final void a() {
        this.d.l(new bt2(this, (byte) 2));
        nt2 nt2Var = new nt2(this);
        nt2Var.n(350L);
        nt2Var.o(m93.h);
        nt2Var.C = false;
        nt2Var.m = false;
        this.d.setItemAnimator(nt2Var);
    }

    public float b() {
        float f = cn.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            vp9 W = this.d.W(childAt);
            if (W != null) {
                htc G = this.d.j3.G(W.b());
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
            aVar.setTranslationY(Math.max(cn.m, b));
        }
    }
}
