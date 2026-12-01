package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class pg6 extends FrameLayout implements xsb {
    public final atb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public pg6(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(wsb.e(etb.v0(etb.Fi, atbVar), 8.0f));
        addView(frameLayout, vxe.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        era eraVar = new era(context);
        eraVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        eraVar.setGravity(17);
        eraVar.setDrawablePadding(gl.M(8.0f));
        cub.W(eraVar, etb.Ji, atbVar);
        eraVar.setTextSize(14);
        eraVar.l(ue6.M0(2131751393, null), false);
        eraVar.setLeftDrawable(2131231109);
        eraVar.setTypeface(gl.o());
        frameLayout.addView(eraVar, vxe.c(-1.0f, -1));
        frameLayout.setOutlineProvider(fnc.b);
        frameLayout.setClipToOutline(true);
        g4f.b(frameLayout, 0.02f, 1.2f);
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
            int v0 = etb.v0(etb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != etb.I.o())) {
                this.d = etb.I.o();
                this.c = v0;
                etb.F1(frameLayout.getBackground(), v0, false);
                etb.F1(frameLayout.getBackground(), wsb.b(v0), true);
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
