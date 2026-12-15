package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ck6 extends FrameLayout implements vxb {
    public final yxb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ck6(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(uxb.e(cyb.u0(cyb.xi, yxbVar), 8.0f));
        addView(frameLayout, h3f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        vva vvaVar = new vva(context);
        vvaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        vvaVar.setGravity(17);
        vvaVar.setDrawablePadding(bm.M(8.0f));
        ezb.W(vvaVar, cyb.Bi, yxbVar);
        vvaVar.setTextSize(14);
        vvaVar.l(hi6.M0(2131751395, null), false);
        vvaVar.setLeftDrawable(2131231109);
        vvaVar.setTypeface(bm.o());
        frameLayout.addView(vvaVar, h3f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(hsc.b);
        frameLayout.setClipToOutline(true);
        r9f.b(frameLayout, 0.02f, 1.2f);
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
            int u0 = cyb.u0(cyb.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != cyb.I.o())) {
                this.d = cyb.I.o();
                this.c = u0;
                cyb.F1(frameLayout.getBackground(), u0, false);
                cyb.F1(frameLayout.getBackground(), uxb.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
