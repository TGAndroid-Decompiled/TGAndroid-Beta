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
public final class pj8 extends FrameLayout {
    public int H;
    public int I;
    public zi8 J;
    public hn0 K;
    public hn0 L;
    public boolean M;
    private Path N;
    public int O;
    public final ev a;
    public final ug6 b;
    public final ks c;
    public int d;
    public final hn e;
    public final ArrayList f;
    public bj8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public pj8(Context context, f6c f6cVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = Integer.MIN_VALUE;
        ev evVar = new ev(this, context, f6cVar, (byte) 28);
        this.a = evVar;
        evVar.setClipToPadding(false);
        evVar.setClipChildren(false);
        evVar.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        evVar.setOverScrollMode(2);
        evVar.setHorizontalScrollBarEnabled(false);
        evVar.setItemAnimator(null);
        ug6 ug6Var = new ug6(0, false);
        this.b = ug6Var;
        evVar.setLayoutManager(ug6Var);
        ks ksVar = new ks(this, (byte) 6);
        this.c = ksVar;
        evVar.setAdapter(ksVar);
        evVar.setOnItemClickListener(new qo4(this, (byte) 18));
        addView(evVar, zdf.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new hn(evVar, 0L, 320L, i83.h);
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
        ev evVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                evVar.E0(j);
            } else {
                evVar.B0(j);
            }
        }
        evVar.invalidate();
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
        hn0 hn0Var;
        rw3.g(this.K, 0, 0, getWidth(), getHeight());
        rw3.g(this.L, 0, 0, getWidth(), getHeight());
        if (this.M) {
            hn0Var = this.L;
        } else {
            hn0Var = this.K;
        }
        hn0Var.draw(canvas);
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
        int M = cm.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, cm.M(18.0f) - M, cm.M(18.0f) - M, Path.Direction.CW);
    }
}
