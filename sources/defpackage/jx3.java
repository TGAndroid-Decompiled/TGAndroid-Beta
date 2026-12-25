package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class jx3 extends View implements r28, w6c {
    public boolean H;
    public int I;
    public final Paint a;
    public final Paint b;
    public final int c;
    public final ArrayList d;
    public float e;
    public float f;
    public float h;
    public final ImageReceiver n;
    public final ImageReceiver r;
    public final vi9 s;
    public final vi9 w;
    public boolean x;
    public int y;

    public jx3(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.d = new ArrayList();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.r = imageReceiver2;
        this.c = i;
        imageReceiver.y = true;
        imageReceiver2.y = true;
        vi9 vi9Var = new vi9(2131624005, cn.M(28.0f), cn.M(28.0f), true, null);
        this.s = vi9Var;
        vi9 vi9Var2 = new vi9(2131624004, cn.M(28.0f), cn.M(28.0f), true, null);
        this.w = vi9Var2;
        imageReceiver.f0(vi9Var);
        imageReceiver2.f0(vi9Var2);
        imageReceiver.L(1);
        vi9Var.G(1);
        vi9Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = gx3.q(i).K;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((ix3) arrayList.get(i2)).c, (ix3) arrayList.get(i2));
            gx3.q(i).v((ex3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String W0 = ((qh7) arrayList2.get(i3)).W0();
            if (mk4.I(i).V(W0)) {
                ix3 ix3Var = (ix3) hashMap.get(W0);
                if (ix3Var == null) {
                    ix3Var = new ix3(this, W0);
                }
                gx3.q(i).a(W0, null, ix3Var);
                arrayList.add(ix3Var);
            }
        }
        if (arrayList.size() == 0 && !this.H) {
            if (gx3.q(i).M.size() > 0) {
                this.e = 1.0f;
                this.f = 1.0f;
                this.x = true;
                return;
            }
            this.e = 0.0f;
            this.f = 0.0f;
            this.x = false;
        }
    }

    public final void b() {
        float f;
        qs7.a0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((ix3) arrayList.get(i)).a;
            j2 += ((ix3) arrayList.get(i)).b;
            i++;
        }
        float f2 = 1.0f;
        if (j == 0) {
            this.e = 1.0f;
            f = 1.0f;
        } else {
            f = ((float) j2) / ((float) j);
            this.e = f;
        }
        if (f > 1.0f) {
            this.e = 1.0f;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                this.e = 0.0f;
            } else {
                f2 = f;
            }
        }
        this.h = ((f2 - this.f) * 16.0f) / 150.0f;
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.k5) {
            a();
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v28.f(this.c).b(this, v28.k5);
        this.n.H();
        this.r.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i2 = this.c;
            if (i < size) {
                gx3.q(i2).v((ex3) arrayList.get(i));
                i++;
            } else {
                arrayList.clear();
                v28.f(i2).n(this, v28.k5);
                this.n.J();
                this.r.J();
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i = this.y;
            int i2 = d7c.p8;
            int v0 = d7c.v0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != v0) {
                this.y = d7c.v0(null, i2, false);
                paint.setColor(d7c.v0(null, i2, false));
                paint2.setColor(d7c.v0(null, i2, false));
                int v02 = d7c.v0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.r1 = new PorterDuffColorFilter(v02, mode);
                imageReceiver.r1 = new PorterDuffColorFilter(d7c.v0(null, i2, false), mode);
                paint2.setAlpha(100);
            }
            float f = this.f;
            float f2 = this.e;
            if (f != f2) {
                float f3 = this.h;
                float f4 = f + f3;
                this.f = f4;
                if (f3 > 0.0f && f4 > f2) {
                    this.f = f2;
                } else if (f3 < 0.0f && f4 < f2) {
                    this.f = f2;
                } else {
                    invalidate();
                }
            }
            int M = cn.M(8.0f);
            float M2 = cn.M(1.0f);
            float M3 = cn.M(16.0f);
            RectF rectF = cn.P;
            float measuredHeight = M + (getMeasuredHeight() / 2);
            float f5 = measuredHeight - M2;
            float f6 = measuredHeight + M2;
            rectF.set(M3, f5, getMeasuredWidth() - M3, f6);
            canvas.drawRoundRect(rectF, M2, M2, paint2);
            rectF.set(M3, f5, ((getMeasuredWidth() - (2.0f * M3)) * this.f) + M3, f6);
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), f5);
            if (this.e != 1.0f) {
                this.x = false;
            }
            if (this.x) {
                imageReceiver.g(canvas);
            } else {
                imageReceiver2.g(canvas);
            }
            if (this.e == 1.0f && !this.x && this.s.e0 == 0) {
                vi9 vi9Var = this.w;
                vi9Var.J(0, false, false);
                vi9Var.start();
                this.x = true;
            }
            canvas.restore();
            if (getAlpha() != 0.0f) {
                this.H = true;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        int M = cn.M(15.0f);
        float f = M;
        int i3 = M << 1;
        this.n.h0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
        this.r.h0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
    }

    @Override
    public void setAlpha(float f) {
        if (f == 0.0f) {
            this.H = false;
        }
        super.setAlpha(f);
    }

    @Override
    public void setVisibility(int i) {
        if (i != 0) {
            this.H = false;
        }
        super.setVisibility(i);
    }

    @Override
    public final void updateColors() {
        vi9 vi9Var;
        vi9 vi9Var2 = this.s;
        if (vi9Var2 != null && (vi9Var = this.w) != null) {
            int v0 = d7c.v0(null, d7c.p8, false);
            if (v0 != this.I || vi9Var2.getColorFilter() == null) {
                this.I = v0;
                vi9Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                vi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
