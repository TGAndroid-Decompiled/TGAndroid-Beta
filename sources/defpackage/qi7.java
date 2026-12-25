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
public final class qi7 extends View implements w6c {
    public final ArrayList a;
    public float b;
    public final z6c c;
    public final Paint d;
    public int e;
    public int f;
    public Drawable h;
    public float n;
    public float r;
    public final RectF s;
    public cxc w;

    public qi7(Context context, z6c z6cVar) {
        super(context);
        this.a = new ArrayList();
        this.d = new Paint(1);
        this.n = cn.M(14.0f);
        this.r = cn.M(0.0f);
        this.s = new RectF();
        this.c = z6cVar;
        b();
    }

    public final void a(int i, String str) {
        this.a.add(new pi7(i, str));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ye));
    }

    public final void b() {
        int[] iArr;
        boolean o = d7c.I.o();
        Paint paint = this.d;
        if (o) {
            this.e = -1862270977;
            this.f = -1325400065;
            paint.setColor(285212671);
            return;
        }
        int i = d7c.ye;
        z6c z6cVar = this.c;
        int u0 = d7c.u0(i, z6cVar);
        if ((z6cVar instanceof ux1) && (((ux1) z6cVar).m() instanceof pu7) && (iArr = ((pu7) ((ux1) z6cVar).m()).a) != null) {
            u0 = cn.y0(cn.y0(iArr[0], iArr[1]), cn.y0(iArr[2], iArr[3]));
        }
        this.e = d7c.b(-1606201797, u0);
        this.f = d7c.b(-448573893, u0);
        paint.setColor(d7c.b(814980216, u0));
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
                    cn.Z1(f - floor, ((pi7) arrayList.get(floor)).c, ((pi7) arrayList.get(ceil)).c, rectF);
                } else {
                    rectF.set(((pi7) arrayList.get(floor)).c);
                }
            } else if (z2) {
                rectF.set(((pi7) arrayList.get(ceil)).c);
            }
            Drawable drawable = this.h;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            if (z || z2) {
                canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), this.d);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                pi7 pi7Var = (pi7) arrayList.get(i);
                pi7Var.b.c(pi7Var.c.left + this.n, getMeasuredHeight() / 2.0f, 1.0f, mr2.f(1.0f - Math.abs(f - i), this.e, this.f), canvas);
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        cxc cxcVar;
        ArrayList arrayList = this.a;
        if (arrayList.size() > 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((pi7) arrayList.get(i)).d.contains(x, y)) {
                        b = ((pi7) arrayList.get(i)).a;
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
            } else if (motionEvent.getAction() == 1 && b != -1 && (cxcVar = this.w) != null) {
                cxcVar.a(Integer.valueOf(b));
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
        this.n = cn.M(14.0f);
        float f = 0.0f;
        this.r = cn.M(0.0f);
        int i3 = 0;
        while (true) {
            arrayList = this.a;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                f += this.r;
            }
            f += ((pi7) arrayList.get(i3)).b.j() + this.n + this.n;
            i3++;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float M = (measuredHeight - cn.M(26.0f)) / 2.0f;
        float M2 = (cn.M(26.0f) + measuredHeight) / 2.0f;
        float f2 = measuredWidth;
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            float j = ((pi7) arrayList.get(i4)).b.j() + this.n + this.n;
            ((pi7) arrayList.get(i4)).c.set(f4, M, f4 + j, M2);
            ((pi7) arrayList.get(i4)).d.set(((pi7) arrayList.get(i4)).c);
            ((pi7) arrayList.get(i4)).d.inset((-this.r) / 2.0f, -M);
            f4 += j + this.r;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            Rect rect = cn.Q;
            drawable.getPadding(rect);
            int i5 = measuredHeight / 2;
            this.h.setBounds((((int) f3) - cn.M(3.0f)) - rect.left, (i5 - cn.M(16.0f)) - rect.top, cn.M(3.0f) + ((int) ((f2 + f) / 2.0f)) + rect.right, cn.M(16.0f) + i5 + rect.bottom);
        }
    }

    @Override
    public void setBackground(Drawable drawable) {
        this.h = drawable;
    }

    public void setOnTabClick(cxc cxcVar) {
        this.w = cxcVar;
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
            rk4.g(e, true);
        }
    }
}
