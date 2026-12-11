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
public final class rb8 extends FrameLayout {
    public int E;
    public int F;
    public ab8 G;
    public rm0 H;
    public rm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final bv a;
    public final pa6 b;
    public final is c;
    public int d;
    public final fn e;
    public final ArrayList f;
    public db8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public rb8(Context context, ewb ewbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        bv bvVar = new bv(this, context, ewbVar, (byte) 28);
        this.a = bvVar;
        bvVar.setClipToPadding(false);
        bvVar.setClipChildren(false);
        bvVar.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        bvVar.setOverScrollMode(2);
        bvVar.setHorizontalScrollBarEnabled(false);
        bvVar.setItemAnimator(null);
        pa6 pa6Var = new pa6(0, false);
        this.b = pa6Var;
        bvVar.setLayoutManager(pa6Var);
        is isVar = new is(this, (byte) 6);
        this.c = isVar;
        bvVar.setAdapter(isVar);
        bvVar.setOnItemClickListener(new lk4(this, (byte) 18));
        addView(bvVar, b1f.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new fn(bvVar, 0L, 320L, r63.h);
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
        bv bvVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                bvVar.C0(j);
            } else {
                bvVar.z0(j);
            }
        }
        bvVar.invalidate();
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
        rm0 rm0Var;
        kt3.g(this.H, 0, 0, getWidth(), getHeight());
        kt3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            rm0Var = this.I;
        } else {
            rm0Var = this.H;
        }
        rm0Var.draw(canvas);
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
        int M = am.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, am.M(18.0f) - M, am.M(18.0f) - M, Path.Direction.CW);
    }
}
