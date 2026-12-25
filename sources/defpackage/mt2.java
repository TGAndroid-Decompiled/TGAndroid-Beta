package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class mt2 extends FrameLayout {
    public a a;
    public final n22 b;
    public final FrameLayout c;
    public ptc d;
    public boolean e;
    public final ot2 f;

    public mt2(ot2 ot2Var, Context context) {
        super(context);
        this.f = ot2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, eff.e(-1, -1, 119));
        n22 n22Var = new n22(getContext());
        this.b = n22Var;
        n22Var.setupColorKey(d7c.U6);
        n22Var.setFadeZoneBottom(cn.M(72.0f) + cn.n);
        n22Var.setFadeHeightBottom(cn.M(24.0f));
        n22Var.setFadeZoneTop(cn.M(64.0f) + cn.m);
        n22Var.a.b(-cn.M(20.0f), false);
        frameLayout.addView(n22Var, eff.g());
    }

    public final void a() {
        this.d.l(new zs2(this, (byte) 2));
        lt2 lt2Var = new lt2(this);
        lt2Var.n(350L);
        lt2Var.o(k93.h);
        lt2Var.C = false;
        lt2Var.m = false;
        this.d.setItemAnimator(lt2Var);
    }

    public float b() {
        float f = cn.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            vo9 W = this.d.W(childAt);
            if (W != null) {
                yrc G = this.d.j3.G(W.b());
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
