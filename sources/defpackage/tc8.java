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
public final class tc8 extends FrameLayout {
    public int H;
    public int I;
    public bc8 J;
    public in0 K;
    public in0 L;
    public boolean M;
    private Path N;
    public int O;
    public final sc8 a;
    public final tb6 b;
    public final vs c;
    public int d;
    public final sn e;
    public final ArrayList f;
    public ec8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public tc8(Context context, wie wieVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = Integer.MIN_VALUE;
        sc8 sc8Var = new sc8(this, context, wieVar, (byte) 0);
        this.a = sc8Var;
        sc8Var.setClipToPadding(false);
        sc8Var.setClipChildren(false);
        sc8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        sc8Var.setOverScrollMode(2);
        sc8Var.setHorizontalScrollBarEnabled(false);
        sc8Var.setItemAnimator(null);
        tb6 tb6Var = new tb6(0, false);
        this.b = tb6Var;
        sc8Var.setLayoutManager(tb6Var);
        vs vsVar = new vs(this, (byte) 6);
        this.c = vsVar;
        sc8Var.setAdapter(vsVar);
        sc8Var.setOnItemClickListener(new dl4(this, (byte) 19));
        addView(sc8Var, nqh.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new sn(sc8Var, 0L, 320L, h63.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.f(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        sc8 sc8Var = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                sc8Var.E0(j);
            } else {
                sc8Var.B0(j);
            }
        }
        sc8Var.invalidate();
    }

    public final void b(int i) {
        int i2;
        View m = this.b.m(i);
        if (m instanceof TextView) {
            TextView textView = (TextView) m;
            if (i == this.d) {
                i2 = this.I;
            } else {
                i2 = this.H;
            }
            textView.setTextColor(i2);
            m.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        in0 in0Var;
        ru3.g(this.K, 0, 0, getWidth(), getHeight());
        ru3.g(this.L, 0, 0, getWidth(), getHeight());
        if (this.M) {
            in0Var = this.L;
        } else {
            in0Var = this.K;
        }
        in0Var.draw(canvas);
        canvas.save();
        canvas.clipPath(this.N);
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
        int M = nm.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, nm.M(18.0f) - M, nm.M(18.0f) - M, Path.Direction.CW);
    }
}
