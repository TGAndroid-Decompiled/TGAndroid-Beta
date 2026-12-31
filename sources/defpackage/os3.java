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
public final class os3 extends View implements ss7, tue {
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
    public final a79 s;
    public final a79 w;
    public boolean x;
    public int y;

    public os3(Context context, int i) {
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
        a79 a79Var = new a79(2131624005, pm.M(28.0f), pm.M(28.0f), true, null);
        this.s = a79Var;
        a79 a79Var2 = new a79(2131624004, pm.M(28.0f), pm.M(28.0f), true, null);
        this.w = a79Var2;
        imageReceiver.e0(a79Var);
        imageReceiver2.e0(a79Var2);
        imageReceiver.L(1);
        a79Var.G(1);
        a79Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = ls3.q(i).K;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((ns3) arrayList.get(i2)).c, (ns3) arrayList.get(i2));
            ls3.q(i).v((js3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String W0 = ((z77) arrayList2.get(i3)).W0();
            if (le4.I(i).V(W0)) {
                ns3 ns3Var = (ns3) hashMap.get(W0);
                if (ns3Var == null) {
                    ns3Var = new ns3(this, W0);
                }
                ls3.q(i).a(W0, null, ns3Var);
                arrayList.add(ns3Var);
            }
        }
        if (arrayList.size() == 0 && !this.H) {
            if (ls3.q(i).M.size() > 0) {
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
        wi7.c0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((ns3) arrayList.get(i)).a;
            j2 += ((ns3) arrayList.get(i)).b;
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
        if (i == ws7.k5) {
            a();
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ws7.f(this.c).b(this, ws7.k5);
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
                ls3.q(i2).v((js3) arrayList.get(i));
                i++;
            } else {
                arrayList.clear();
                ws7.f(i2).n(this, ws7.k5);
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
            int i2 = ave.p8;
            int v0 = ave.v0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != v0) {
                this.y = ave.v0(null, i2, false);
                paint.setColor(ave.v0(null, i2, false));
                paint2.setColor(ave.v0(null, i2, false));
                int v02 = ave.v0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.r1 = new PorterDuffColorFilter(v02, mode);
                imageReceiver.r1 = new PorterDuffColorFilter(ave.v0(null, i2, false), mode);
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
            int M = pm.M(8.0f);
            float M2 = pm.M(1.0f);
            float M3 = pm.M(16.0f);
            RectF rectF = pm.P;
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
                a79 a79Var = this.w;
                a79Var.J(0, false, false);
                a79Var.start();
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
        int M = pm.M(15.0f);
        float f = M;
        int i3 = M << 1;
        this.n.g0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
        this.r.g0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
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
        a79 a79Var;
        a79 a79Var2 = this.s;
        if (a79Var2 != null && (a79Var = this.w) != null) {
            int v0 = ave.v0(null, ave.p8, false);
            if (v0 != this.I || a79Var2.getColorFilter() == null) {
                this.I = v0;
                a79Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                a79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
