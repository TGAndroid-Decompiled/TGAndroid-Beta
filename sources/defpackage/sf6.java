package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class sf6 extends FrameLayout implements qrb {
    public final trb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public sf6(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(prb.e(xrb.v0(xrb.Fi, trbVar), 8.0f));
        addView(frameLayout, rwe.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        xpaVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xpaVar.setGravity(17);
        xpaVar.setDrawablePadding(hl.M(8.0f));
        vsb.W(xpaVar, xrb.Ji, trbVar);
        xpaVar.setTextSize(14);
        xpaVar.l(xd6.M0(2131751393, null), false);
        xpaVar.setLeftDrawable(2131231109);
        xpaVar.setTypeface(hl.o());
        frameLayout.addView(xpaVar, rwe.c(-1.0f, -1));
        frameLayout.setOutlineProvider(xlc.b);
        frameLayout.setClipToOutline(true);
        c3f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = xrb.v0(xrb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != xrb.I.o())) {
                this.d = xrb.I.o();
                this.c = v0;
                xrb.F1(frameLayout.getBackground(), v0, false);
                xrb.F1(frameLayout.getBackground(), prb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
