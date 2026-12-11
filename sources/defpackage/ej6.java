package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ej6 extends FrameLayout implements bwb {
    public final ewb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ej6(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(awb.e(jwb.w0(jwb.Di, ewbVar), 8.0f));
        addView(frameLayout, b1f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        kua kuaVar = new kua(context);
        kuaVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        kuaVar.setGravity(17);
        kuaVar.setDrawablePadding(am.M(8.0f));
        hxb.W(kuaVar, jwb.Hi, ewbVar);
        kuaVar.setTextSize(14);
        kuaVar.l(jh6.M0(2131751395, null), false);
        kuaVar.setLeftDrawable(2131231109);
        kuaVar.setTypeface(am.o());
        frameLayout.addView(kuaVar, b1f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(gqc.b);
        frameLayout.setClipToOutline(true);
        n7f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = jwb.w0(jwb.Di, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (w0 != this.c || this.d != jwb.I.o())) {
                this.d = jwb.I.o();
                this.c = w0;
                jwb.H1(frameLayout.getBackground(), w0, false);
                jwb.H1(frameLayout.getBackground(), awb.b(w0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
