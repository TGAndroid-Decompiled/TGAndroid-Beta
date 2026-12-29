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
public final class me8 extends FrameLayout {
    public int H;
    public int I;
    public vd8 J;
    public in0 K;
    public in0 L;
    public boolean M;
    private Path N;
    public int O;
    public final le8 a;
    public final xb6 b;
    public final vs c;
    public int d;
    public final sn e;
    public final ArrayList f;
    public xd8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public me8(Context context, ule uleVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = Integer.MIN_VALUE;
        le8 le8Var = new le8(this, context, uleVar, (byte) 0);
        this.a = le8Var;
        le8Var.setClipToPadding(false);
        le8Var.setClipChildren(false);
        le8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        le8Var.setOverScrollMode(2);
        le8Var.setHorizontalScrollBarEnabled(false);
        le8Var.setItemAnimator(null);
        xb6 xb6Var = new xb6(0, false);
        this.b = xb6Var;
        le8Var.setLayoutManager(xb6Var);
        vs vsVar = new vs(this, (byte) 6);
        this.c = vsVar;
        le8Var.setAdapter(vsVar);
        le8Var.setOnItemClickListener(new el4(this, (byte) 19));
        addView(le8Var, euh.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new sn(le8Var, 0L, 320L, i63.h);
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
        le8 le8Var = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                le8Var.E0(j);
            } else {
                le8Var.B0(j);
            }
        }
        le8Var.invalidate();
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
        su3.g(this.K, 0, 0, getWidth(), getHeight());
        su3.g(this.L, 0, 0, getWidth(), getHeight());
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
