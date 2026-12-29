package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class ad7 extends View implements rle {
    public final ArrayList a;
    public float b;
    public final ule c;
    public final Paint d;
    public int e;
    public int f;
    public Drawable h;
    public float n;
    public float r;
    public final RectF s;
    public ubf w;

    public ad7(Context context, ule uleVar) {
        super(context);
        this.a = new ArrayList();
        this.d = new Paint(1);
        this.n = nm.M(14.0f);
        this.r = nm.M(0.0f);
        this.s = new RectF();
        this.c = uleVar;
        b();
    }

    public final void a(int i, String str) {
        this.a.add(new zc7(i, str));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ye));
    }

    public final void b() {
        int[] iArr;
        boolean o = yle.I.o();
        Paint paint = this.d;
        if (o) {
            this.e = -1862270977;
            this.f = -1325400065;
            paint.setColor(285212671);
            return;
        }
        int i = yle.ye;
        ule uleVar = this.c;
        int u0 = yle.u0(i, uleVar);
        if ((uleVar instanceof wv1) && (((wv1) uleVar).m() instanceof bp7) && (iArr = ((bp7) ((wv1) uleVar).m()).a) != null) {
            u0 = nm.y0(nm.y0(iArr[0], iArr[1]), nm.y0(iArr[2], iArr[3]));
        }
        this.e = yle.b(-1606201797, u0);
        this.f = yle.b(-448573893, u0);
        paint.setColor(yle.b(814980216, u0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ArrayList arrayList = this.a;
        boolean z2 = true;
        if (arrayList.size() > 1) {
            float f = this.b;
            double d = f;
            int floor = (int) Math.floor(d);
            if (floor >= 0 && floor < arrayList.size()) {
                z = true;
            } else {
                z = false;
            }
            int ceil = (int) Math.ceil(d);
            z2 = (ceil < 0 || ceil >= arrayList.size()) ? false : false;
            RectF rectF = this.s;
            if (z) {
                if (z2) {
                    nm.Z1(f - floor, ((zc7) arrayList.get(floor)).c, ((zc7) arrayList.get(ceil)).c, rectF);
                } else {
                    rectF.set(((zc7) arrayList.get(floor)).c);
                }
            } else if (z2) {
                rectF.set(((zc7) arrayList.get(ceil)).c);
            }
            Drawable drawable = this.h;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            if (z || z2) {
                canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), this.d);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                zc7 zc7Var = (zc7) arrayList.get(i);
                zc7Var.b.c(zc7Var.c.left + this.n, getMeasuredHeight() / 2.0f, 1.0f, so2.f(1.0f - Math.abs(f - i), this.e, this.f), canvas);
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        ubf ubfVar;
        ArrayList arrayList = this.a;
        if (arrayList.size() > 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((zc7) arrayList.get(i)).d.contains(x, y)) {
                        b = ((zc7) arrayList.get(i)).a;
                        break;
                    }
                    i++;
                } else {
                    b = -1;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                if (b != -1) {
                    return true;
                }
            } else if (motionEvent.getAction() == 1 && b != -1 && (ubfVar = this.w) != null) {
                ubfVar.a(Integer.valueOf(b));
            }
        }
        return false;
    }

    public int getColor() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        super.onMeasure(i, i2);
        this.n = nm.M(14.0f);
        float f = 0.0f;
        this.r = nm.M(0.0f);
        int i3 = 0;
        while (true) {
            arrayList = this.a;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                f += this.r;
            }
            f += ((zc7) arrayList.get(i3)).b.j() + this.n + this.n;
            i3++;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float M = (measuredHeight - nm.M(26.0f)) / 2.0f;
        float M2 = (nm.M(26.0f) + measuredHeight) / 2.0f;
        float f2 = measuredWidth;
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            float j = ((zc7) arrayList.get(i4)).b.j() + this.n + this.n;
            ((zc7) arrayList.get(i4)).c.set(f4, M, f4 + j, M2);
            ((zc7) arrayList.get(i4)).d.set(((zc7) arrayList.get(i4)).c);
            ((zc7) arrayList.get(i4)).d.inset((-this.r) / 2.0f, -M);
            f4 += j + this.r;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            Rect rect = nm.Q;
            drawable.getPadding(rect);
            int i5 = measuredHeight / 2;
            this.h.setBounds((((int) f3) - nm.M(3.0f)) - rect.left, (i5 - nm.M(16.0f)) - rect.top, nm.M(3.0f) + ((int) ((f2 + f) / 2.0f)) + rect.right, nm.M(16.0f) + i5 + rect.bottom);
        }
    }

    @Override
    public void setBackground(Drawable drawable) {
        this.h = drawable;
    }

    public void setOnTabClick(ubf ubfVar) {
        this.w = ubfVar;
    }

    public void setSelectedTab(float f) {
        this.b = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            b();
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
