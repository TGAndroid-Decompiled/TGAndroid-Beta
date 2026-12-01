package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class pg6 extends FrameLayout implements ssb {
    public final vsb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public pg6(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(rsb.e(zsb.v0(zsb.Fi, vsbVar), 8.0f));
        addView(frameLayout, rxe.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        ara araVar = new ara(context);
        araVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        araVar.setGravity(17);
        araVar.setDrawablePadding(gl.M(8.0f));
        xtb.W(araVar, zsb.Ji, vsbVar);
        araVar.setTextSize(14);
        araVar.l(ue6.M0(2131751393, null), false);
        araVar.setLeftDrawable(2131231109);
        araVar.setTypeface(gl.o());
        frameLayout.addView(araVar, rxe.c(-1.0f, -1));
        frameLayout.setOutlineProvider(ymc.b);
        frameLayout.setClipToOutline(true);
        c4f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = zsb.v0(zsb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != zsb.I.o())) {
                this.d = zsb.I.o();
                this.c = v0;
                zsb.F1(frameLayout.getBackground(), v0, false);
                zsb.F1(frameLayout.getBackground(), rsb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
