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
public final class gz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public ey3 e;
    public final iz3 f;

    public gz3(iz3 iz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = iz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(ul.p1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(ul.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (iz3Var.z0(4)) {
            dz3 dz3Var = new dz3(this, 4, 2131232208, fg6.M0(2131744038, null));
            int i = iz3.y1;
            if (!uic.h(iz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                dz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(svb.r1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                dz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(dz3Var);
        }
        if (iz3Var.z0(0)) {
            arrayList.add(new dz3(this, 0, 2131231655, fg6.M0(2131744037, null)));
        }
        if (iz3Var.z0(5)) {
            f5d f5dVar = g5d.b;
            dz3[] dz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (f5dVar == null) {
                str = "🌤";
            } else {
                str = f5dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (f5dVar == null) {
                if (g5d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = f5dVar.a();
            }
            sb.append(a);
            CharSequence m = yx3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (qh7.s1(iz3Var.a).n4.G2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (h4f.d("android.permission.ACCESS_COARSE_LOCATION") && f5dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new of6(ul.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    dz3VarArr[0] = new dz3(this, spannableStringBuilder2);
                    h4f.c(2131624123, 2131746977, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ua((byte) 10, new ua((byte) 9, new yy1(this, dz3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            dz3 dz3Var2 = dz3VarArr[0];
            arrayList.add(dz3Var2 == null ? new dz3(this, spannableStringBuilder) : dz3Var2);
        }
        if (iz3Var.z0(6)) {
            arrayList.add(new dz3(this, 6, 2131231193, fg6.M0(2131744039, null)));
        }
        if (iz3Var.z0(1)) {
            arrayList.add(new dz3(this, 1, 2131231194, fg6.M0(2131744040, null)));
        }
        if (iz3Var.z0(2)) {
            arrayList.add(new dz3(this, 2, 2131231151, fg6.M0(2131744036, null)));
        }
        if (iz3Var.z0(3)) {
            arrayList.add(new fz3(this));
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
                if4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cz3 cz3Var = (cz3) obj;
            int i4 = cz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + ul.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + cz3Var.h.e(false, cz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            cz3 cz3Var2 = (cz3) obj2;
            cz3Var2.a(canvas, iq1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[cz3Var2.e - 1], 2.0f, getPaddingLeft()) + cz3Var2.d, to9.y(48.0f, cz3Var2.e - 1, ul.M(12.0f)));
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
            ((cz3) obj).b(true);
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
            ((cz3) obj).b(false);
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
            cz3 cz3Var = (cz3) obj;
            cz3Var.d = f;
            float M = cz3Var.b + ul.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                cz3Var.d = 0.0f;
                f = cz3Var.b + ul.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            cz3Var.e = i4;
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
            cz3 cz3Var2 = (cz3) obj2;
            int i6 = cz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + ul.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + cz3Var2.b;
        }
        setMeasuredDimension(size, to9.y(12.0f, i4 - 1, to9.y(36.0f, i4, ul.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cz3 cz3Var;
        ey3 ey3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cz3Var = (cz3) obj;
                if (cz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                cz3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            cz3 cz3Var2 = (cz3) obj2;
            if (cz3Var2 != cz3Var) {
                cz3Var2.g.c(false);
            }
        }
        if (cz3Var != null) {
            z51 z51Var = cz3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            z51Var.c(z);
        }
        if (motionEvent.getAction() == 1 && cz3Var != null && (ey3Var = this.e) != null) {
            byte b = cz3Var.a;
            iz3 iz3Var = ey3Var.b;
            int i3 = iz3.y1;
            iz3Var.C0(b);
        }
        if (cz3Var == null) {
            return false;
        }
        return true;
    }
}
