package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class fk6 extends FrameLayout implements tie {
    public final wie a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public fk6(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(sie.e(aje.u0(aje.xi, wieVar), 8.0f));
        addView(frameLayout, nqh.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        hua huaVar = new hua(context);
        huaVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        huaVar.setGravity(17);
        huaVar.setDrawablePadding(nm.M(8.0f));
        cke.W(huaVar, aje.Bi, wieVar);
        huaVar.setTextSize(14);
        huaVar.l(ki6.M0(2131751359, null), false);
        huaVar.setLeftDrawable(2131231110);
        huaVar.setTypeface(nm.o());
        frameLayout.addView(huaVar, nqh.c(-1.0f, -1));
        frameLayout.setOutlineProvider(xef.b);
        frameLayout.setClipToOutline(true);
        cxh.b(frameLayout, 0.02f, 1.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(73.0f), 1073741824));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = aje.u0(aje.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != aje.I.o())) {
                this.d = aje.I.o();
                this.c = u0;
                aje.G1(frameLayout.getBackground(), u0, false);
                aje.G1(frameLayout.getBackground(), sie.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
