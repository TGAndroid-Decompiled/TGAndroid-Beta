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
public final class ew3 extends View implements r18, c6c {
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
    public final bi9 s;
    public final bi9 w;
    public boolean x;
    public int y;

    public ew3(Context context, int i) {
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
        bi9 bi9Var = new bi9(2131624005, cm.M(28.0f), cm.M(28.0f), true, null);
        this.s = bi9Var;
        bi9 bi9Var2 = new bi9(2131624004, cm.M(28.0f), cm.M(28.0f), true, null);
        this.w = bi9Var2;
        imageReceiver.f0(bi9Var);
        imageReceiver2.f0(bi9Var2);
        imageReceiver.L(1);
        bi9Var.G(1);
        bi9Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = bw3.q(i).K;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((dw3) arrayList.get(i2)).c, (dw3) arrayList.get(i2));
            bw3.q(i).v((zv3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String T0 = ((ug7) arrayList2.get(i3)).T0();
            if (kj4.H(i).U(T0)) {
                dw3 dw3Var = (dw3) hashMap.get(T0);
                if (dw3Var == null) {
                    dw3Var = new dw3(this, T0);
                }
                bw3.q(i).a(T0, null, dw3Var);
                arrayList.add(dw3Var);
            }
        }
        if (arrayList.size() == 0 && !this.H) {
            if (bw3.q(i).M.size() > 0) {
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
        sr7.a0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((dw3) arrayList.get(i)).a;
            j2 += ((dw3) arrayList.get(i)).b;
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
        if (i == v18.g5) {
            a();
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v18.f(this.c).b(this, v18.g5);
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
                bw3.q(i2).v((zv3) arrayList.get(i));
                i++;
            } else {
                arrayList.clear();
                v18.f(i2).n(this, v18.g5);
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
            int i2 = j6c.p8;
            int v0 = j6c.v0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != v0) {
                this.y = j6c.v0(null, i2, false);
                paint.setColor(j6c.v0(null, i2, false));
                paint2.setColor(j6c.v0(null, i2, false));
                int v02 = j6c.v0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.r1 = new PorterDuffColorFilter(v02, mode);
                imageReceiver.r1 = new PorterDuffColorFilter(j6c.v0(null, i2, false), mode);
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
            int M = cm.M(8.0f);
            float M2 = cm.M(1.0f);
            float M3 = cm.M(16.0f);
            RectF rectF = cm.P;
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
                bi9 bi9Var = this.w;
                bi9Var.J(0, false, false);
                bi9Var.start();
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
        int M = cm.M(15.0f);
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
        bi9 bi9Var;
        bi9 bi9Var2 = this.s;
        if (bi9Var2 != null && (bi9Var = this.w) != null) {
            int v0 = j6c.v0(null, j6c.p8, false);
            if (v0 != this.I || bi9Var2.getColorFilter() == null) {
                this.I = v0;
                bi9Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                bi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
