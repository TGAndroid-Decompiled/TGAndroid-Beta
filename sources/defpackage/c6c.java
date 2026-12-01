package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class c6c extends tec {
    public final vn3 n3;
    public final lm o3;
    public final lm p3;
    public final RectF q3;
    public final Paint r3;
    public final lm s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final o6c w3;

    public c6c(o6c o6cVar, Activity activity, int i, b6c b6cVar, w5c w5cVar, w5c w5cVar2, ysb ysbVar) {
        super(activity, i, 0, false, b6cVar, w5cVar, w5cVar2, ysbVar);
        this.w3 = o6cVar;
        this.n3 = new vn3((byte) 8);
        q53 q53Var = q53.h;
        this.o3 = new lm(320L, this, q53Var);
        this.p3 = new lm(320L, this, q53Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new lm(420L, this, q53Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer a1(int i) {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z2;
        float d = this.o3.d(canScrollHorizontally(-1));
        float d2 = this.p3.d(canScrollHorizontally(1));
        int i2 = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i2 <= 0 && d2 <= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof j6c) {
                j6c j6cVar = (j6c) childAt;
                if (j6cVar.s) {
                    if (width > j6cVar.getX()) {
                        width = j6cVar.getX();
                        RecyclerView.S(j6cVar);
                    }
                    if (f4 < j6cVar.getX() + j6cVar.getWidth()) {
                        f4 = j6cVar.getX() + j6cVar.getWidth();
                        RecyclerView.S(j6cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        ysb ysbVar = this.o2;
        if (i4 > 0) {
            int p1 = ctb.p1(0.06f, ctb.v0(ctb.G6, ysbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = gl.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + gl.M(1.0f), (getHeight() - gl.M(28.0f)) / 2.0f, f4 - gl.M(1.0f), (gl.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v0 = ctb.v0(ctb.b9, ysbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (gl.M(-17.0f) + f4), (int) (rectF.top + gl.M(10.0f)), (int) (f4 + gl.M(-7.0f)), (int) (rectF.top + gl.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        o6c o6cVar = this.w3;
        long j = o6cVar.L;
        int i5 = (j > o6cVar.f0 ? 1 : (j == o6cVar.f0 ? 0 : -1));
        lm lmVar = this.s3;
        if (i5 != 0) {
            o6cVar.M = j;
            lmVar.e(true, 0.0f);
        }
        o6cVar.L = o6cVar.f0;
        j6c j6cVar2 = null;
        j6c j6cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof j6c) {
                j6c j6cVar4 = (j6c) childAt2;
                if (!j6cVar4.y) {
                    i = i2;
                    if (j6cVar4.getTopicId() == o6cVar.f0) {
                        j6cVar2 = j6cVar4;
                    }
                    z2 = z;
                    if (j6cVar4.getTopicId() == o6cVar.M) {
                        j6cVar3 = j6cVar4;
                    }
                    i6++;
                    i2 = i;
                    z = z2;
                }
            }
            i = i2;
            z2 = z;
            i6++;
            i2 = i;
            z = z2;
        }
        int i7 = i2;
        boolean z3 = z;
        if (j6cVar2 != null) {
            float x = j6cVar2.getX() + gl.M(f);
            float y = j6cVar2.getY() + gl.M(4.0f);
            float x2 = (j6cVar2.getX() + j6cVar2.getWidth()) - gl.M(f);
            float y2 = (j6cVar2.getY() + getHeight()) - gl.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (j6cVar3 != null) {
                RectF rectF3 = gl.P;
                rectF3.set(j6cVar3.getX() + gl.M(f), j6cVar3.getY() + gl.M(4.0f), (j6cVar3.getX() + j6cVar3.getWidth()) - gl.M(f), (j6cVar3.getY() + getHeight()) - gl.M(4.0f));
                gl.W1(lmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = yn2.o(ctb.v0(ctb.Fi, ysbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, gl.M(f2), gl.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            vn3 vn3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = gl.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, gl.M(12.0f), getHeight());
                vn3Var.s(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = gl.P;
                rectF5.set(getWidth() - gl.M(12.0f), f3, getWidth(), getHeight());
                vn3Var.s(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
