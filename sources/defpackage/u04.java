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
public final class u04 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public tz3 e;
    public final w04 f;

    public u04(w04 w04Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = w04Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(nm.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(nm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (w04Var.A0(4)) {
            r04 r04Var = new r04(this, 4, 2131232215, fj6.M0(2131743858, null));
            int i = w04.B1;
            if (!t9f.h(w04Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                r04Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(yle.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                r04Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(r04Var);
        }
        if (w04Var.A0(0)) {
            arrayList.add(new r04(this, 0, 2131231658, fj6.M0(2131743857, null)));
        }
        if (w04Var.A0(5)) {
            hyf hyfVar = iyf.b;
            r04[] r04VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (hyfVar == null) {
                str = "🌤";
            } else {
                str = hyfVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (hyfVar == null) {
                if (iyf.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = hyfVar.a();
            }
            sb.append(a);
            CharSequence m = oz3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (mk7.w1(w04Var.a).r4.N2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (gyh.d("android.permission.ACCESS_COARSE_LOCATION") && hyfVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new xh6(nm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    r04VarArr[0] = new r04(this, spannableStringBuilder2);
                    gyh.c(2131624140, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ta(new ta(new ox1(this, r04VarArr, (byte) 17), false, (byte) 10), false, (byte) 11));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            r04 r04Var2 = r04VarArr[0];
            arrayList.add(r04Var2 == null ? new r04(this, spannableStringBuilder) : r04Var2);
        }
        if (w04Var.A0(6)) {
            arrayList.add(new r04(this, 6, 2131231196, fj6.M0(2131743859, null)));
        }
        if (w04Var.A0(1)) {
            arrayList.add(new r04(this, 1, 2131231197, fj6.M0(2131743860, null)));
        }
        if (w04Var.A0(2)) {
            arrayList.add(new r04(this, 2, 2131231152, fj6.M0(2131743856, null)));
        }
        if (w04Var.A0(3)) {
            arrayList.add(new t04(this));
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
                ug4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            q04 q04Var = (q04) obj;
            int i4 = q04Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + nm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + q04Var.h.f(false, q04Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            q04 q04Var2 = (q04) obj2;
            q04Var2.a(canvas, oq1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[q04Var2.e - 1], 2.0f, getPaddingLeft()) + q04Var2.d, y69.x(48.0f, q04Var2.e - 1, nm.M(12.0f)));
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
            ((q04) obj).b(true);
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
            ((q04) obj).b(false);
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
            q04 q04Var = (q04) obj;
            q04Var.d = f;
            float M = q04Var.b + nm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                q04Var.d = 0.0f;
                f = q04Var.b + nm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            q04Var.e = i4;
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
            q04 q04Var2 = (q04) obj2;
            int i6 = q04Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + nm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + q04Var2.b;
        }
        setMeasuredDimension(size, y69.x(12.0f, i4 - 1, y69.x(36.0f, i4, nm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q04 q04Var;
        tz3 tz3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q04Var = (q04) obj;
                if (q04Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                q04Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            q04 q04Var2 = (q04) obj2;
            if (q04Var2 != q04Var) {
                q04Var2.g.c(false);
            }
        }
        if (q04Var != null) {
            m61 m61Var = q04Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            m61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && q04Var != null && (tz3Var = this.e) != null) {
            byte b = q04Var.a;
            w04 w04Var = tz3Var.b;
            int i3 = w04.B1;
            w04Var.D0(b);
        }
        if (q04Var == null) {
            return false;
        }
        return true;
    }
}
