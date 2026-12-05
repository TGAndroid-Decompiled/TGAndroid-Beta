package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class oa8 extends FrameLayout {
    public int E;
    public int F;
    public x98 G;
    public hm0 H;
    public hm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final su a;
    public final g96 b;
    public final wr c;
    public int d;
    public final um e;
    public final ArrayList f;
    public aa8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public oa8(Context context, hvb hvbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        su suVar = new su(this, context, hvbVar, (byte) 27);
        this.a = suVar;
        suVar.setClipToPadding(false);
        suVar.setClipChildren(false);
        suVar.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        suVar.setOverScrollMode(2);
        suVar.setHorizontalScrollBarEnabled(false);
        suVar.setItemAnimator(null);
        g96 g96Var = new g96(0, false);
        this.b = g96Var;
        suVar.setLayoutManager(g96Var);
        wr wrVar = new wr(this, (byte) 6);
        this.c = wrVar;
        suVar.setAdapter(wrVar);
        suVar.setOnItemClickListener(new fk4(this, (byte) 17));
        addView(suVar, j0f.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new um(suVar, 0L, 320L, j63.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.e(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        su suVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                suVar.C0(j);
            } else {
                suVar.z0(j);
            }
        }
        suVar.invalidate();
    }

    public final void b(int i) {
        int i2;
        View m = this.b.m(i);
        if (m instanceof TextView) {
            TextView textView = (TextView) m;
            if (i == this.d) {
                i2 = this.F;
            } else {
                i2 = this.E;
            }
            textView.setTextColor(i2);
            m.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hm0 hm0Var;
        et3.g(this.H, 0, 0, getWidth(), getHeight());
        et3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            hm0Var = this.I;
        } else {
            hm0Var = this.H;
        }
        hm0Var.draw(canvas);
        canvas.save();
        canvas.clipPath(this.K);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = pl.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, pl.M(18.0f) - M, pl.M(18.0f) - M, Path.Direction.CW);
    }
}
