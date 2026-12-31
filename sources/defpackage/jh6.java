package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jh6 extends FrameLayout implements tue {
    public final wue a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public jh6(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(sue.e(ave.u0(ave.xi, wueVar), 8.0f));
        addView(frameLayout, g2i.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        kpaVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        kpaVar.setGravity(17);
        kpaVar.setDrawablePadding(pm.M(8.0f));
        bwe.W(kpaVar, ave.Bi, wueVar);
        kpaVar.setTextSize(14);
        kpaVar.l(rf6.M0(2131751359, null), false);
        kpaVar.setLeftDrawable(2131231110);
        kpaVar.setTypeface(pm.o());
        frameLayout.addView(kpaVar, g2i.c(-1.0f, -1));
        frameLayout.setOutlineProvider(yqf.b);
        frameLayout.setClipToOutline(true);
        u8i.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = ave.u0(ave.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != ave.I.o())) {
                this.d = ave.I.o();
                this.c = u0;
                ave.G1(frameLayout.getBackground(), u0, false);
                ave.G1(frameLayout.getBackground(), sue.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
