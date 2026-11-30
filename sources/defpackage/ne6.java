package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ne6 extends FrameLayout implements hqb {
    public final kqb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ne6(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(gqb.e(pqb.v0(pqb.Fi, kqbVar), 8.0f));
        addView(frameLayout, que.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        qoaVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        qoaVar.setGravity(17);
        qoaVar.setDrawablePadding(gl.M(8.0f));
        nrb.W(qoaVar, pqb.Ji, kqbVar);
        qoaVar.setTextSize(14);
        qoaVar.l(sc6.M0(2131751393, null), false);
        qoaVar.setLeftDrawable(2131231109);
        qoaVar.setTypeface(gl.o());
        frameLayout.addView(qoaVar, que.c(-1.0f, -1));
        frameLayout.setOutlineProvider(pkc.b);
        frameLayout.setClipToOutline(true);
        g1f.b(frameLayout, 0.02f, 1.2f);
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
            int v0 = pqb.v0(pqb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != pqb.I.o())) {
                this.d = pqb.I.o();
                this.c = v0;
                pqb.F1(frameLayout.getBackground(), v0, false);
                pqb.F1(frameLayout.getBackground(), gqb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
