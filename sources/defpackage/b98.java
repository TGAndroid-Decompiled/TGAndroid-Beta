package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class b98 extends View implements tue {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wue d;
    public final Drawable e;
    public final ore f;
    public final sd h;
    public final Paint n;
    public ore r;
    public int s;
    public boolean w;
    public p98 x;
    public p98 y;

    public b98(int i, long j, wue wueVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        gg7 w1 = gg7.w1(i);
        us usVar = w1.r4;
        iqb O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !gd2.V(O0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = wueVar;
        Drawable e = c50.e(context, 2131231803);
        this.e = e;
        bwe.x(this, e, ave.k6, wueVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752489;
            } else {
                i2 = 2131752494;
            }
        } else {
            i2 = 2131752473;
        }
        String M0 = rf6.M0(i2, null);
        if (z && !z2 && gg7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            a01 a01Var = w1.K3;
            int i4 = Integer.MAX_VALUE;
            if (a01Var != null) {
                int min = Math.min(Integer.MAX_VALUE, a01Var.i(false));
                int max = Math.max(0, w1.K3.i(false));
                int min2 = Math.min(min, w1.K3.j());
                int max2 = Math.max(max, w1.K3.j());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            int min3 = Math.min(i4, usVar.n2.f());
            int min4 = Math.min(i3, usVar.n2.f());
            a01 a01Var2 = w1.L3;
            if (a01Var2 != null) {
                int min5 = Math.min(min3, a01Var2.i(false));
                int max3 = Math.max(min4, w1.L3.i(false));
                min3 = Math.min(min5, w1.L3.j());
                min4 = Math.max(max3, w1.L3.j());
            }
            int min6 = Math.min(min3, usVar.o2.f());
            int max4 = Math.max(min4, usVar.o2.f());
            int min7 = Math.min(min6, usVar.p2.f());
            int max5 = Math.max(max4, usVar.p2.f());
            int min8 = Math.min(min7, usVar.x2.f());
            int max6 = Math.max(max5, usVar.x2.f());
            int min9 = Math.min(min8, usVar.y2.f());
            int max7 = Math.max(max6, usVar.y2.f());
            int i5 = O0 != null ? O0.level : 0;
            if (i5 < max7) {
                this.h = new sd(Math.max(i5, min9), wueVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new ore(M0, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int A;
        int measuredWidth;
        int A2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = pm.M(64.0f) / 2;
        if (rf6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        ct3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - pm.M(171.0f);
        int i2 = 0;
        sd sdVar = this.h;
        if (sdVar != null) {
            i = pm.M(8.0f) + sdVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        ore oreVar = this.f;
        oreVar.p = measuredWidth4 - i;
        if (rf6.a0) {
            M = (getMeasuredWidth() - oreVar.j()) - pm.M(71.0f);
        } else {
            M = pm.M(71.0f);
        }
        oreVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (sdVar != null) {
            int j = (int) (oreVar.j() + M + pm.M(6.0f));
            sdVar.setBounds(j, 0, j, getHeight());
            sdVar.draw(canvas);
        }
        wue wueVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (rf6.a0) {
                measuredWidth3 = pm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - pm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pm.O(3.0f), ave.u0(ave.X5, wueVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (rf6.a0) {
                measuredWidth2 = pm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - pm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            p98 p98Var = this.y;
            float O = pm.O(3.0f);
            int i3 = ave.X5;
            p98Var.f(O, ave.u0(i3, wueVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - pm.M(18.0f);
            this.x.setBounds(M5 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), M5, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pm.O(3.0f), ave.u0(i3, wueVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - pm.M(116.0f);
            float j2 = oreVar.j();
            if (sdVar == null) {
                M2 = 0;
            } else {
                M2 = pm.M(12.0f) + sdVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - pm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = pm.P;
            if (rf6.a0) {
                A = pm.M(15.0f);
            } else {
                A = zo6.A(33.0f, getMeasuredWidth(), min2);
            }
            float f = A;
            float measuredHeight = (getMeasuredHeight() - pm.M(22.0f)) / 2.0f;
            if (rf6.a0) {
                measuredWidth = pm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - pm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (pm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), this.n);
            ore oreVar2 = this.r;
            oreVar2.p = min;
            if (rf6.a0) {
                A2 = pm.M(24.0f);
            } else {
                A2 = zo6.A(24.0f, getMeasuredWidth(), min2);
            }
            oreVar2.e(canvas, A2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (wueVar != null) {
                paint = wueVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ave.h0;
            }
            Paint paint2 = paint;
            if (rf6.a0) {
                M3 = 0.0f;
            } else {
                M3 = pm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (rf6.a0) {
                i2 = pm.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(s8d s8dVar) {
        String trim;
        p98 p98Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        if (s8dVar == null) {
            return;
        }
        String str = s8dVar.first_name;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        wf7 wf7Var = null;
        this.r = new ore(wx3.m(trim, ave.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
        p98 p98Var2 = this.x;
        if (p98Var2 != null) {
            p98Var2.e(null);
        }
        rwb rwbVar = s8dVar.emoji_status;
        boolean z = rwbVar instanceof twb;
        int i4 = this.a;
        if (z) {
            twb twbVar = (twb) rwbVar;
            int i5 = p98.j;
            int i6 = twbVar.center_color | (-16777216);
            p98Var = new p98(i6, i6, i6, twbVar.document_id);
            this.x = p98Var;
        } else {
            if (iif.n(s8dVar) >= 0) {
                p98 c = p98.c(i4, iif.n(s8dVar));
                c.a = pm.M(11.0f);
                c.d();
                p98Var = c;
            } else {
                p98Var = null;
            }
            this.x = p98Var;
        }
        if (p98Var != null) {
            p98Var.e(this);
        }
        dnc dncVar = s8dVar.color;
        boolean z2 = dncVar instanceof gnc;
        Paint paint = this.n;
        wue wueVar = this.d;
        if (z2) {
            gnc gncVar = (gnc) dncVar;
            if (wueVar != null) {
                o = wueVar.a();
            } else {
                o = ave.I.o();
            }
            if (o && (gncVar.flags & 1) != 0) {
                i = gncVar.dark_accent_color;
            } else {
                i = gncVar.accent_color;
            }
            if (!o || (arrayList = gncVar.dark_colors) == null) {
                arrayList = gncVar.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            if (arrayList.size() >= 2) {
                i2 = arrayList.get(1).intValue() | (-16777216);
            } else {
                i2 = intValue;
            }
            if (arrayList.size() >= 3) {
                i3 = arrayList.get(2).intValue() | (-16777216);
            } else {
                i3 = intValue;
            }
            this.r.m(i);
            paint.setColor(ave.q1(0.1f, i));
            p98 p98Var3 = new p98(intValue, i2, i3, gncVar.gift_emoji_id);
            p98Var3.a = pm.M(11.0f);
            p98Var3.d();
            this.y = p98Var3;
            p98Var3.e(this);
            return;
        }
        int f = iif.f(s8dVar);
        if (f < 7) {
            int i7 = ave.l8[f];
            this.s = i7;
            u0 = ave.u0(i7, wueVar);
        } else {
            a01 a01Var = gg7.w1(zhf.w0).K3;
            if (a01Var != null) {
                wf7Var = a01Var.g(f);
            }
            if (wf7Var != null) {
                this.s = -1;
                u0 = wf7Var.f();
            } else {
                int i8 = ave.l8[0];
                this.s = i8;
                u0 = ave.u0(i8, wueVar);
            }
        }
        this.r.m(u0);
        paint.setColor(ave.q1(0.1f, u0));
        p98 a = p98.a(i4, f);
        a.a = pm.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        Paint paint;
        int i3;
        boolean z = this.b;
        if (z) {
            i = ave.g6;
        } else {
            i = ave.k6;
        }
        wue wueVar = this.d;
        int u0 = ave.u0(i, wueVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = ave.A6;
        } else {
            i2 = ave.k6;
        }
        this.f.m(ave.u0(i2, wueVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = ave.u0(i3, wueVar);
            this.r.m(u02);
            paint.setColor(ave.q1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
