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
public final class bk8 extends FrameLayout {
    public int H;
    public int I;
    public kj8 J;
    public ho0 K;
    public ho0 L;
    public boolean M;
    private Path N;
    public int O;
    public final ew a;
    public final bi6 b;
    public final lt c;
    public int d;
    public final io e;
    public final ArrayList f;
    public nj8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public bk8(Context context, z6c z6cVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = Integer.MIN_VALUE;
        ew ewVar = new ew(this, context, z6cVar, (byte) 28);
        this.a = ewVar;
        ewVar.setClipToPadding(false);
        ewVar.setClipChildren(false);
        ewVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        ewVar.setOverScrollMode(2);
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setItemAnimator(null);
        bi6 bi6Var = new bi6(0, false);
        this.b = bi6Var;
        ewVar.setLayoutManager(bi6Var);
        lt ltVar = new lt(this, (byte) 6);
        this.c = ltVar;
        ewVar.setAdapter(ltVar);
        ewVar.setOnItemClickListener(new cp4(this, (byte) 19));
        addView(ewVar, eff.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new io(ewVar, 0L, 320L, k93.h);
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
        ew ewVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                ewVar.E0(j);
            } else {
                ewVar.B0(j);
            }
        }
        ewVar.invalidate();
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
        ho0 ho0Var;
        wx3.g(this.K, 0, 0, getWidth(), getHeight());
        wx3.g(this.L, 0, 0, getWidth(), getHeight());
        if (this.M) {
            ho0Var = this.L;
        } else {
            ho0Var = this.K;
        }
        ho0Var.draw(canvas);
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
        int M = cn.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, cn.M(18.0f) - M, cn.M(18.0f) - M, Path.Direction.CW);
    }
}
