package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class rq2 extends FrameLayout {
    public a a;
    public final n02 b;
    public final FrameLayout c;
    public t4f d;
    public boolean e;
    public final tq2 f;

    public rq2(tq2 tq2Var, Context context) {
        super(context);
        this.f = tq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, nqh.e(-1, -1, 119));
        n02 n02Var = new n02(getContext());
        this.b = n02Var;
        n02Var.setupColorKey(aje.U6);
        n02Var.setFadeZoneBottom(nm.M(72.0f) + nm.n);
        n02Var.setFadeHeightBottom(nm.M(24.0f));
        n02Var.setFadeZoneTop(nm.M(64.0f) + nm.m);
        n02Var.a.b(-nm.M(20.0f), false);
        frameLayout.addView(n02Var, nqh.g());
    }

    public final void a() {
        this.d.l(new eq2(this, (byte) 2));
        qq2 qq2Var = new qq2(this);
        qq2Var.n(350L);
        qq2Var.o(h63.h);
        qq2Var.C = false;
        qq2Var.m = false;
        this.d.setItemAnimator(qq2Var);
    }

    public float b() {
        float f = nm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            kg9 W = this.d.W(childAt);
            if (W != null) {
                d3f G = this.d.j3.G(W.b());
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
            aVar.setTranslationY(Math.max(nm.m, b));
        }
    }
}
