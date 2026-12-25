package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class qq6 extends FrameLayout implements w6c {
    public final z6c a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public qq6(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(v6c.e(d7c.u0(d7c.xi, z6cVar), 8.0f));
        addView(frameLayout, eff.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        q4bVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        q4bVar.setGravity(17);
        q4bVar.setDrawablePadding(cn.M(8.0f));
        f8c.W(q4bVar, d7c.Bi, z6cVar);
        q4bVar.setTextSize(14);
        q4bVar.l(uo6.M0(2131751359, null), false);
        q4bVar.setLeftDrawable(2131231110);
        q4bVar.setTypeface(cn.o());
        frameLayout.addView(q4bVar, eff.c(-1.0f, -1));
        frameLayout.setOutlineProvider(s3d.b);
        frameLayout.setClipToOutline(true);
        slf.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = d7c.u0(d7c.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != d7c.I.o())) {
                this.d = d7c.I.o();
                this.c = u0;
                d7c.G1(frameLayout.getBackground(), u0, false);
                d7c.G1(frameLayout.getBackground(), v6c.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
