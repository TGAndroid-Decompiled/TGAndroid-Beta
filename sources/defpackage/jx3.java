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
public final class jx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public gw3 e;
    public final lx3 f;

    public jx3(lx3 lx3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = lx3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(hl.o1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(hl.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (lx3Var.F0(4)) {
            gx3 gx3Var = new gx3(this, 4, 2131232208, xd6.M0(2131744088, null));
            int i = lx3.C1;
            if (!wec.h(lx3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                gx3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(xrb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                gx3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(gx3Var);
        }
        if (lx3Var.F0(0)) {
            arrayList.add(new gx3(this, 0, 2131231655, xd6.M0(2131744087, null)));
        }
        if (lx3Var.F0(5)) {
            g1d g1dVar = h1d.b;
            gx3[] gx3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (g1dVar == null) {
                str = "🌤";
            } else {
                str = g1dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (g1dVar == null) {
                if (h1d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = g1dVar.a();
            }
            sb.append(a);
            CharSequence m = bw3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (ef7.s1(lx3Var.a).l4.E2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (e0f.d("android.permission.ACCESS_COARSE_LOCATION") && g1dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new gd6(hl.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    gx3VarArr[0] = new gx3(this, spannableStringBuilder2);
                    e0f.c(2131624122, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new ux1(this, gx3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            gx3 gx3Var2 = gx3VarArr[0];
            arrayList.add(gx3Var2 == null ? new gx3(this, spannableStringBuilder) : gx3Var2);
        }
        if (lx3Var.F0(6)) {
            arrayList.add(new gx3(this, 6, 2131231193, xd6.M0(2131744089, null)));
        }
        if (lx3Var.F0(1)) {
            arrayList.add(new gx3(this, 1, 2131231194, xd6.M0(2131744090, null)));
        }
        if (lx3Var.F0(2)) {
            arrayList.add(new gx3(this, 2, 2131231151, xd6.M0(2131744086, null)));
        }
        if (lx3Var.F0(3)) {
            arrayList.add(new ix3(this));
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
                ed4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            fx3 fx3Var = (fx3) obj;
            int i4 = fx3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + hl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + fx3Var.h.e(false, fx3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            fx3 fx3Var2 = (fx3) obj2;
            fx3Var2.a(canvas, dp1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[fx3Var2.e - 1], 2.0f, getPaddingLeft()) + fx3Var2.d, jl9.y(48.0f, fx3Var2.e - 1, hl.M(12.0f)));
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
            ((fx3) obj).b(true);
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
            ((fx3) obj).b(false);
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
            fx3 fx3Var = (fx3) obj;
            fx3Var.d = f;
            float M = fx3Var.b + hl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                fx3Var.d = 0.0f;
                f = fx3Var.b + hl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            fx3Var.e = i4;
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
            fx3 fx3Var2 = (fx3) obj2;
            int i6 = fx3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + hl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + fx3Var2.b;
        }
        setMeasuredDimension(size, jl9.y(12.0f, i4 - 1, jl9.y(36.0f, i4, hl.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fx3 fx3Var;
        gw3 gw3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fx3Var = (fx3) obj;
                if (fx3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                fx3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            fx3 fx3Var2 = (fx3) obj2;
            if (fx3Var2 != fx3Var) {
                fx3Var2.g.c(false);
            }
        }
        if (fx3Var != null) {
            w41 w41Var = fx3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            w41Var.c(z);
        }
        if (motionEvent.getAction() == 1 && fx3Var != null && (gw3Var = this.e) != null) {
            byte b = fx3Var.a;
            lx3 lx3Var = gw3Var.b;
            int i3 = lx3.C1;
            lx3Var.I0(b);
        }
        if (fx3Var == null) {
            return false;
        }
        return true;
    }
}
