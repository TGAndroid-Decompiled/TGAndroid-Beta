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
public final class m78 extends FrameLayout {
    public int E;
    public int F;
    public v68 G;
    public jl0 H;
    public jl0 I;
    public boolean J;
    private Path K;
    public int L;
    public final fu a;
    public final e76 b;
    public final jr c;
    public int d;
    public final mm e;
    public final ArrayList f;
    public y68 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public m78(Context context, trb trbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        fu fuVar = new fu(this, context, trbVar, (byte) 27);
        this.a = fuVar;
        fuVar.setClipToPadding(false);
        fuVar.setClipChildren(false);
        fuVar.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        fuVar.setOverScrollMode(2);
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setItemAnimator(null);
        e76 e76Var = new e76(0, false);
        this.b = e76Var;
        fuVar.setLayoutManager(e76Var);
        jr jrVar = new jr(this, (byte) 6);
        this.c = jrVar;
        fuVar.setAdapter(jrVar);
        fuVar.setOnItemClickListener(new di4(this, (byte) 17));
        addView(fuVar, rwe.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new mm(fuVar, 0L, 320L, v43.h);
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
        fu fuVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                fuVar.B0(j);
            } else {
                fuVar.y0(j);
            }
        }
        fuVar.invalidate();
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
        jl0 jl0Var;
        or3.g(this.H, 0, 0, getWidth(), getHeight());
        or3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            jl0Var = this.I;
        } else {
            jl0Var = this.H;
        }
        jl0Var.draw(canvas);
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
        int M = hl.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, hl.M(18.0f) - M, hl.M(18.0f) - M, Path.Direction.CW);
    }
}
