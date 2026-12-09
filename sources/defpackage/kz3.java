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
public final class kz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public iy3 e;
    public final mz3 f;

    public kz3(mz3 mz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = mz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(bm.q1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(bm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (mz3Var.z0(4)) {
            hz3 hz3Var = new hz3(this, 4, 2131232210, kh6.M0(2131744029, null));
            int i = mz3.y1;
            if (!njc.h(mz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232253).mutate();
                hz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(nwb.r1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                hz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(hz3Var);
        }
        if (mz3Var.z0(0)) {
            arrayList.add(new hz3(this, 0, 2131231655, kh6.M0(2131744028, null)));
        }
        if (mz3Var.z0(5)) {
            a6d a6dVar = b6d.b;
            hz3[] hz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (a6dVar == null) {
                str = "🌤";
            } else {
                str = a6dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (a6dVar == null) {
                if (b6d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = a6dVar.a();
            }
            sb.append(a);
            CharSequence m = dy3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (xi7.s1(mz3Var.a).n4.G2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (c5f.d("android.permission.ACCESS_COARSE_LOCATION") && a6dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new tg6(bm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    hz3VarArr[0] = new hz3(this, spannableStringBuilder2);
                    c5f.c(2131624123, 2131746968, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new xx1(this, hz3VarArr, (byte) 16), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            hz3 hz3Var2 = hz3VarArr[0];
            arrayList.add(hz3Var2 == null ? new hz3(this, spannableStringBuilder) : hz3Var2);
        }
        if (mz3Var.z0(6)) {
            arrayList.add(new hz3(this, 6, 2131231193, kh6.M0(2131744030, null)));
        }
        if (mz3Var.z0(1)) {
            arrayList.add(new hz3(this, 1, 2131231194, kh6.M0(2131744031, null)));
        }
        if (mz3Var.z0(2)) {
            arrayList.add(new hz3(this, 2, 2131231151, kh6.M0(2131744027, null)));
        }
        if (mz3Var.z0(3)) {
            arrayList.add(new jz3(this));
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
                mf4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            gz3 gz3Var = (gz3) obj;
            int i4 = gz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + gz3Var.h.e(false, gz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            gz3 gz3Var2 = (gz3) obj2;
            gz3Var2.a(canvas, nq1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[gz3Var2.e - 1], 2.0f, getPaddingLeft()) + gz3Var2.d, op9.y(48.0f, gz3Var2.e - 1, bm.M(12.0f)));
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
            ((gz3) obj).b(true);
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
            ((gz3) obj).b(false);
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
            gz3 gz3Var = (gz3) obj;
            gz3Var.d = f;
            float M = gz3Var.b + bm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                gz3Var.d = 0.0f;
                f = gz3Var.b + bm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            gz3Var.e = i4;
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
            gz3 gz3Var2 = (gz3) obj2;
            int i6 = gz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + gz3Var2.b;
        }
        setMeasuredDimension(size, op9.y(12.0f, i4 - 1, op9.y(36.0f, i4, bm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gz3 gz3Var;
        iy3 iy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gz3Var = (gz3) obj;
                if (gz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                gz3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            gz3 gz3Var2 = (gz3) obj2;
            if (gz3Var2 != gz3Var) {
                gz3Var2.g.c(false);
            }
        }
        if (gz3Var != null) {
            e61 e61Var = gz3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            e61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && gz3Var != null && (iy3Var = this.e) != null) {
            byte b = gz3Var.a;
            mz3 mz3Var = iy3Var.b;
            int i3 = mz3.y1;
            mz3Var.C0(b);
        }
        if (gz3Var == null) {
            return false;
        }
        return true;
    }
}
