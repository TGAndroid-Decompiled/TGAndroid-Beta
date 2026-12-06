package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ai6 extends FrameLayout implements kvb {
    public final nvb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ai6(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(jvb.e(svb.w0(svb.Di, nvbVar), 8.0f));
        addView(frameLayout, n0f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        tta ttaVar = new tta(context);
        ttaVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        ttaVar.setGravity(17);
        ttaVar.setDrawablePadding(ul.M(8.0f));
        qwb.W(ttaVar, svb.Hi, nvbVar);
        ttaVar.setTextSize(14);
        ttaVar.l(fg6.M0(2131751394, null), false);
        ttaVar.setLeftDrawable(2131231109);
        ttaVar.setTypeface(ul.o());
        frameLayout.addView(ttaVar, n0f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(wpc.b);
        frameLayout.setClipToOutline(true);
        b7f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = svb.w0(svb.Di, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (w0 != this.c || this.d != svb.I.o())) {
                this.d = svb.I.o();
                this.c = w0;
                svb.H1(frameLayout.getBackground(), w0, false);
                svb.H1(frameLayout.getBackground(), jvb.b(w0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
