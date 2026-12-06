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
public final class va8 extends FrameLayout {
    public int E;
    public int F;
    public ea8 G;
    public lm0 H;
    public lm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final xu a;
    public final l96 b;
    public final bs c;
    public int d;
    public final zm e;
    public final ArrayList f;
    public ha8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public va8(Context context, nvb nvbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        xu xuVar = new xu(this, context, nvbVar, (byte) 27);
        this.a = xuVar;
        xuVar.setClipToPadding(false);
        xuVar.setClipChildren(false);
        xuVar.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        xuVar.setOverScrollMode(2);
        xuVar.setHorizontalScrollBarEnabled(false);
        xuVar.setItemAnimator(null);
        l96 l96Var = new l96(0, false);
        this.b = l96Var;
        xuVar.setLayoutManager(l96Var);
        bs bsVar = new bs(this, (byte) 6);
        this.c = bsVar;
        xuVar.setAdapter(bsVar);
        xuVar.setOnItemClickListener(new hk4(this, (byte) 17));
        addView(xuVar, n0f.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new zm(xuVar, 0L, 320L, n63.h);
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
        xu xuVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                xuVar.C0(j);
            } else {
                xuVar.z0(j);
            }
        }
        xuVar.invalidate();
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
        lm0 lm0Var;
        it3.g(this.H, 0, 0, getWidth(), getHeight());
        it3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            lm0Var = this.I;
        } else {
            lm0Var = this.H;
        }
        lm0Var.draw(canvas);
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
        int M = ul.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, ul.M(18.0f) - M, ul.M(18.0f) - M, Path.Direction.CW);
    }
}
