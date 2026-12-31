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
public final class v98 extends FrameLayout {
    public int H;
    public int I;
    public g98 J;
    public cn0 K;
    public cn0 L;
    public boolean M;
    private Path N;
    public int O;
    public final u98 a;
    public final l86 b;
    public final xs c;
    public int d;
    public final un e;
    public final ArrayList f;
    public h98 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public v98(Context context, wue wueVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = Integer.MIN_VALUE;
        u98 u98Var = new u98(this, context, wueVar, (byte) 0);
        this.a = u98Var;
        u98Var.setClipToPadding(false);
        u98Var.setClipChildren(false);
        u98Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        u98Var.setOverScrollMode(2);
        u98Var.setHorizontalScrollBarEnabled(false);
        u98Var.setItemAnimator(null);
        l86 l86Var = new l86(0, false);
        this.b = l86Var;
        u98Var.setLayoutManager(l86Var);
        xs xsVar = new xs(this, (byte) 7);
        this.c = xsVar;
        u98Var.setAdapter(xsVar);
        u98Var.setOnItemClickListener(new si4(this, (byte) 19));
        addView(u98Var, g2i.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new un(u98Var, 0L, 320L, t43.h);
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
        u98 u98Var = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                u98Var.E0(j);
            } else {
                u98Var.B0(j);
            }
        }
        u98Var.invalidate();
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
        cn0 cn0Var;
        ct3.g(this.K, 0, 0, getWidth(), getHeight());
        ct3.g(this.L, 0, 0, getWidth(), getHeight());
        if (this.M) {
            cn0Var = this.L;
        } else {
            cn0Var = this.K;
        }
        cn0Var.draw(canvas);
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
        int M = pm.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, pm.M(18.0f) - M, pm.M(18.0f) - M, Path.Direction.CW);
    }
}
