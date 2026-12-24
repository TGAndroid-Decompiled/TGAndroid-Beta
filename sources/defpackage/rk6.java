package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class rk6 extends FrameLayout implements h0c {
    public final k0c a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public rk6(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(g0c.e(p0c.u0(p0c.xi, k0cVar), 8.0f));
        addView(frameLayout, n6f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        xxaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        xxaVar.setGravity(17);
        xxaVar.setDrawablePadding(bm.M(8.0f));
        r1c.W(xxaVar, p0c.Bi, k0cVar);
        xxaVar.setTextSize(14);
        xxaVar.l(wi6.M0(2131751392, null), false);
        xxaVar.setLeftDrawable(2131231109);
        xxaVar.setTypeface(bm.o());
        frameLayout.addView(xxaVar, n6f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(svc.b);
        frameLayout.setClipToOutline(true);
        bdf.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = p0c.u0(p0c.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != p0c.I.o())) {
                this.d = p0c.I.o();
                this.c = u0;
                p0c.F1(frameLayout.getBackground(), u0, false);
                p0c.F1(frameLayout.getBackground(), g0c.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
