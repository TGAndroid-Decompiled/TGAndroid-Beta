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
public final class q88 extends FrameLayout {
    public int E;
    public int F;
    public z78 G;
    public ul0 H;
    public ul0 I;
    public boolean J;
    private Path K;
    public int L;
    public final eu a;
    public final a86 b;
    public final ir c;
    public int d;
    public final lm e;
    public final ArrayList f;
    public c88 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public q88(Context context, atb atbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        eu euVar = new eu(this, context, atbVar, (byte) 27);
        this.a = euVar;
        euVar.setClipToPadding(false);
        euVar.setClipChildren(false);
        euVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        euVar.setOverScrollMode(2);
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setItemAnimator(null);
        a86 a86Var = new a86(0, false);
        this.b = a86Var;
        euVar.setLayoutManager(a86Var);
        ir irVar = new ir(this, (byte) 6);
        this.c = irVar;
        euVar.setAdapter(irVar);
        euVar.setOnItemClickListener(new aj4(this, (byte) 17));
        addView(euVar, vxe.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new lm(euVar, 0L, 320L, q53.h);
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
        eu euVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                euVar.C0(j);
            } else {
                euVar.z0(j);
            }
        }
        euVar.invalidate();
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
        ul0 ul0Var;
        is3.g(this.H, 0, 0, getWidth(), getHeight());
        is3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            ul0Var = this.I;
        } else {
            ul0Var = this.H;
        }
        ul0Var.draw(canvas);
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
        int M = gl.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, gl.M(18.0f) - M, gl.M(18.0f) - M, Path.Direction.CW);
    }
}
