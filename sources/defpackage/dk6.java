package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class dk6 extends FrameLayout implements xxb {
    public final ayb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public dk6(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(wxb.e(eyb.u0(eyb.xi, aybVar), 8.0f));
        addView(frameLayout, j3f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        wva wvaVar = new wva(context);
        wvaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        wvaVar.setGravity(17);
        wvaVar.setDrawablePadding(bm.M(8.0f));
        gzb.W(wvaVar, eyb.Bi, aybVar);
        wvaVar.setTextSize(14);
        wvaVar.l(ii6.M0(2131751395, null), false);
        wvaVar.setLeftDrawable(2131231109);
        wvaVar.setTypeface(bm.o());
        frameLayout.addView(wvaVar, j3f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(jsc.b);
        frameLayout.setClipToOutline(true);
        t9f.b(frameLayout, 0.02f, 1.2f);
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
            int u0 = eyb.u0(eyb.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != eyb.I.o())) {
                this.d = eyb.I.o();
                this.c = u0;
                eyb.F1(frameLayout.getBackground(), u0, false);
                eyb.F1(frameLayout.getBackground(), wxb.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
