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
public final class o68 extends FrameLayout {
    public int E;
    public int F;
    public x58 G;
    public jm0 H;
    public jm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final fv a;
    public final v66 b;
    public final js c;
    public int d;
    public final mn e;
    public final ArrayList f;
    public a68 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public o68(Context context, wqb wqbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        fv fvVar = new fv(this, context, wqbVar, (byte) 27);
        this.a = fvVar;
        fvVar.setClipToPadding(false);
        fvVar.setClipChildren(false);
        fvVar.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        fvVar.setOverScrollMode(2);
        fvVar.setHorizontalScrollBarEnabled(false);
        fvVar.setItemAnimator(null);
        v66 v66Var = new v66(0, false);
        this.b = v66Var;
        fvVar.setLayoutManager(v66Var);
        js jsVar = new js(this, (byte) 6);
        this.c = jsVar;
        fvVar.setAdapter(jsVar);
        fvVar.setOnItemClickListener(new mh4(this, (byte) 18));
        addView(fvVar, dve.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new mn(fvVar, 0L, 320L, r53.h);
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
        fv fvVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                fvVar.A0(j);
            } else {
                fvVar.x0(j);
            }
        }
        fvVar.invalidate();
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
        jm0 jm0Var;
        is3.g(this.H, 0, 0, getWidth(), getHeight());
        is3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            jm0Var = this.I;
        } else {
            jm0Var = this.H;
        }
        jm0Var.draw(canvas);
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
        int L = hm.L(3.0f);
        this.K.rewind();
        float f = L;
        this.K.addRoundRect(f, f, i - L, i2 - L, hm.L(18.0f) - L, hm.L(18.0f) - L, Path.Direction.CW);
    }
}
