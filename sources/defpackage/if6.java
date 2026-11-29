package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class if6 extends FrameLayout implements tqb {
    public final wqb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public if6(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(sqb.e(brb.v0(brb.Fi, wqbVar), 8.0f));
        addView(frameLayout, dve.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        yoaVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        yoaVar.setGravity(17);
        yoaVar.setDrawablePadding(hm.L(8.0f));
        asb.W(yoaVar, brb.Ji, wqbVar);
        yoaVar.setTextSize(14);
        yoaVar.l(nd6.M0(2131751369, null), false);
        yoaVar.setLeftDrawable(2131231107);
        yoaVar.setTypeface(hm.o());
        frameLayout.addView(yoaVar, dve.c(-1.0f, -1));
        frameLayout.setOutlineProvider(blc.b);
        frameLayout.setClipToOutline(true);
        s1f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = brb.v0(brb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != brb.I.o())) {
                this.d = brb.I.o();
                this.c = v0;
                brb.F1(frameLayout.getBackground(), v0, false);
                brb.F1(frameLayout.getBackground(), sqb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
