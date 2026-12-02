package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kh6 extends FrameLayout implements ptb {
    public final stb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public kh6(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(otb.e(xtb.v0(xtb.Fi, stbVar), 8.0f));
        addView(frameLayout, tye.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        ura uraVar = new ura(context);
        uraVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        uraVar.setGravity(17);
        uraVar.setDrawablePadding(ol.M(8.0f));
        vub.W(uraVar, xtb.Ji, stbVar);
        uraVar.setTextSize(14);
        uraVar.l(pf6.M0(2131751393, null), false);
        uraVar.setLeftDrawable(2131231109);
        uraVar.setTypeface(ol.o());
        frameLayout.addView(uraVar, tye.c(-1.0f, -1));
        frameLayout.setOutlineProvider(aoc.b);
        frameLayout.setClipToOutline(true);
        e5f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = xtb.v0(xtb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != xtb.I.o())) {
                this.d = xtb.I.o();
                this.c = v0;
                xtb.F1(frameLayout.getBackground(), v0, false);
                xtb.F1(frameLayout.getBackground(), otb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
