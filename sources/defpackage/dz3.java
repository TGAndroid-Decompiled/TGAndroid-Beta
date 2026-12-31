package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class dz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public cy3 e;
    public final fz3 f;

    public dz3(fz3 fz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = fz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(pm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (fz3Var.z0(4)) {
            az3 az3Var = new az3(this, 4, 2131232215, rf6.M0(2131743856, null));
            int i = fz3.B1;
            if (!zhf.h(fz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                az3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(ave.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                az3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(az3Var);
        }
        if (fz3Var.z0(0)) {
            arrayList.add(new az3(this, 0, 2131231658, rf6.M0(2131743855, null)));
        }
        if (fz3Var.z0(5)) {
            a6g a6gVar = xei.b;
            az3[] az3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (a6gVar == null) {
                str = "🌤";
            } else {
                str = a6gVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (a6gVar == null) {
                if (xei.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = a6gVar.a();
            }
            sb.append(a);
            CharSequence m = wx3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (gg7.w1(fz3Var.a).r4.N2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (l6i.d("android.permission.ACCESS_COARSE_LOCATION") && a6gVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new je6(pm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    az3VarArr[0] = new az3(this, spannableStringBuilder2);
                    l6i.c(2131624140, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va(new va(new mw1(this, az3VarArr, (byte) 17), false, (byte) 10), false, (byte) 11));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            az3 az3Var2 = az3VarArr[0];
            arrayList.add(az3Var2 == null ? new az3(this, spannableStringBuilder) : az3Var2);
        }
        if (fz3Var.z0(6)) {
            arrayList.add(new az3(this, 6, 2131231196, rf6.M0(2131743857, null)));
        }
        if (fz3Var.z0(1)) {
            arrayList.add(new az3(this, 1, 2131231197, rf6.M0(2131743858, null)));
        }
        if (fz3Var.z0(2)) {
            arrayList.add(new az3(this, 2, 2131231152, rf6.M0(2131743854, null)));
        }
        if (fz3Var.z0(3)) {
            arrayList.add(new cz3(this));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                float[] fArr = this.d;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = 0.0f;
                i2++;
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zy3 zy3Var = (zy3) obj;
            int i4 = zy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + pm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + zy3Var.h.f(false, zy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            zy3 zy3Var2 = (zy3) obj2;
            zy3Var2.a(canvas, vp1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[zy3Var2.e - 1], 2.0f, getPaddingLeft()) + zy3Var2.d, dd8.x(48.0f, zy3Var2.e - 1, pm.M(12.0f)));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zy3) obj).b(true);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zy3) obj).b(false);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        ArrayList arrayList = this.c;
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 1;
        float f = 0.0f;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            zy3 zy3Var = (zy3) obj;
            zy3Var.d = f;
            float M = zy3Var.b + pm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                zy3Var.d = 0.0f;
                f = zy3Var.b + pm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            zy3Var.e = i4;
        }
        float[] fArr = this.d;
        if (fArr != null && fArr.length == i4) {
            Arrays.fill(fArr, 0.0f);
        } else {
            this.d = new float[i4];
        }
        int size3 = arrayList.size();
        while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            i3++;
            zy3 zy3Var2 = (zy3) obj2;
            int i6 = zy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + pm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + zy3Var2.b;
        }
        setMeasuredDimension(size, dd8.x(12.0f, i4 - 1, dd8.x(36.0f, i4, pm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zy3 zy3Var;
        cy3 cy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zy3Var = (zy3) obj;
                if (zy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                zy3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            zy3 zy3Var2 = (zy3) obj2;
            if (zy3Var2 != zy3Var) {
                zy3Var2.g.c(false);
            }
        }
        if (zy3Var != null) {
            a61 a61Var = zy3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            a61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && zy3Var != null && (cy3Var = this.e) != null) {
            byte b = zy3Var.a;
            fz3 fz3Var = cy3Var.b;
            int i3 = fz3.B1;
            fz3Var.C0(b);
        }
        if (zy3Var == null) {
            return false;
        }
        return true;
    }
}
