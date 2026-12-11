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
public final class iz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public gy3 e;
    public final kz3 f;

    public iz3(kz3 kz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = kz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(am.q1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(am.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (kz3Var.z0(4)) {
            fz3 fz3Var = new fz3(this, 4, 2131232210, jh6.M0(2131744015, null));
            int i = kz3.y1;
            if (!djc.h(kz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232253).mutate();
                fz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(jwb.r1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                fz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(fz3Var);
        }
        if (kz3Var.z0(0)) {
            arrayList.add(new fz3(this, 0, 2131231655, jh6.M0(2131744014, null)));
        }
        if (kz3Var.z0(5)) {
            q5d q5dVar = r5d.b;
            fz3[] fz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (q5dVar == null) {
                str = "🌤";
            } else {
                str = q5dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (q5dVar == null) {
                if (r5d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = q5dVar.a();
            }
            sb.append(a);
            CharSequence m = ay3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (li7.s1(kz3Var.a).n4.F2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (t4f.d("android.permission.ACCESS_COARSE_LOCATION") && q5dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new sg6(am.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    fz3VarArr[0] = new fz3(this, spannableStringBuilder2);
                    t4f.c(2131624123, 2131746960, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ua((byte) 11, new ua((byte) 10, new tx1(this, fz3VarArr, (byte) 16), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            fz3 fz3Var2 = fz3VarArr[0];
            arrayList.add(fz3Var2 == null ? new fz3(this, spannableStringBuilder) : fz3Var2);
        }
        if (kz3Var.z0(6)) {
            arrayList.add(new fz3(this, 6, 2131231193, jh6.M0(2131744016, null)));
        }
        if (kz3Var.z0(1)) {
            arrayList.add(new fz3(this, 1, 2131231194, jh6.M0(2131744017, null)));
        }
        if (kz3Var.z0(2)) {
            arrayList.add(new fz3(this, 2, 2131231151, jh6.M0(2131744013, null)));
        }
        if (kz3Var.z0(3)) {
            arrayList.add(new hz3(this));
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
                lf4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ez3 ez3Var = (ez3) obj;
            int i4 = ez3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + am.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + ez3Var.h.e(false, ez3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ez3 ez3Var2 = (ez3) obj2;
            ez3Var2.a(canvas, kq1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[ez3Var2.e - 1], 2.0f, getPaddingLeft()) + ez3Var2.d, gp9.y(48.0f, ez3Var2.e - 1, am.M(12.0f)));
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
            ((ez3) obj).b(true);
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
            ((ez3) obj).b(false);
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
            ez3 ez3Var = (ez3) obj;
            ez3Var.d = f;
            float M = ez3Var.b + am.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                ez3Var.d = 0.0f;
                f = ez3Var.b + am.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            ez3Var.e = i4;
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
            ez3 ez3Var2 = (ez3) obj2;
            int i6 = ez3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + am.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + ez3Var2.b;
        }
        setMeasuredDimension(size, gp9.y(12.0f, i4 - 1, gp9.y(36.0f, i4, am.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ez3 ez3Var;
        gy3 gy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ez3Var = (ez3) obj;
                if (ez3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                ez3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ez3 ez3Var2 = (ez3) obj2;
            if (ez3Var2 != ez3Var) {
                ez3Var2.g.c(false);
            }
        }
        if (ez3Var != null) {
            e61 e61Var = ez3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            e61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && ez3Var != null && (gy3Var = this.e) != null) {
            byte b = ez3Var.a;
            kz3 kz3Var = gy3Var.b;
            int i3 = kz3.y1;
            kz3Var.C0(b);
        }
        if (ez3Var == null) {
            return false;
        }
        return true;
    }
}
