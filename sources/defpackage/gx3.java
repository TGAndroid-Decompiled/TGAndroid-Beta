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
public final class gx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public dw3 e;
    public final ix3 f;

    public gx3(ix3 ix3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = ix3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(gl.o1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(gl.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (ix3Var.F0(4)) {
            dx3 dx3Var = new dx3(this, 4, 2131232208, sc6.M0(2131744088, null));
            int i = ix3.C1;
            if (!pdc.h(ix3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                dx3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(pqb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                dx3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(dx3Var);
        }
        if (ix3Var.F0(0)) {
            arrayList.add(new dx3(this, 0, 2131231655, sc6.M0(2131744087, null)));
        }
        if (ix3Var.F0(5)) {
            qzc qzcVar = rzc.b;
            dx3[] dx3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (qzcVar == null) {
                str = "🌤";
            } else {
                str = qzcVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (qzcVar == null) {
                if (rzc.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = qzcVar.a();
            }
            sb.append(a);
            CharSequence m = yv3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (ce7.s1(ix3Var.a).l4.D2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (kye.d("android.permission.ACCESS_COARSE_LOCATION") && qzcVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new cc6(gl.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    dx3VarArr[0] = new dx3(this, spannableStringBuilder2);
                    kye.c(2131624122, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new ux1(this, dx3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            dx3 dx3Var2 = dx3VarArr[0];
            arrayList.add(dx3Var2 == null ? new dx3(this, spannableStringBuilder) : dx3Var2);
        }
        if (ix3Var.F0(6)) {
            arrayList.add(new dx3(this, 6, 2131231193, sc6.M0(2131744089, null)));
        }
        if (ix3Var.F0(1)) {
            arrayList.add(new dx3(this, 1, 2131231194, sc6.M0(2131744090, null)));
        }
        if (ix3Var.F0(2)) {
            arrayList.add(new dx3(this, 2, 2131231151, sc6.M0(2131744086, null)));
        }
        if (ix3Var.F0(3)) {
            arrayList.add(new fx3(this));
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
                yc4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cx3 cx3Var = (cx3) obj;
            int i4 = cx3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + cx3Var.h.e(false, cx3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            cx3 cx3Var2 = (cx3) obj2;
            cx3Var2.a(canvas, dp1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[cx3Var2.e - 1], 2.0f, getPaddingLeft()) + cx3Var2.d, ck9.y(48.0f, cx3Var2.e - 1, gl.M(12.0f)));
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
            ((cx3) obj).b(true);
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
            ((cx3) obj).b(false);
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
            cx3 cx3Var = (cx3) obj;
            cx3Var.d = f;
            float M = cx3Var.b + gl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                cx3Var.d = 0.0f;
                f = cx3Var.b + gl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            cx3Var.e = i4;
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
            cx3 cx3Var2 = (cx3) obj2;
            int i6 = cx3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + cx3Var2.b;
        }
        setMeasuredDimension(size, ck9.y(12.0f, i4 - 1, ck9.y(36.0f, i4, gl.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cx3 cx3Var;
        dw3 dw3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cx3Var = (cx3) obj;
                if (cx3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                cx3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            cx3 cx3Var2 = (cx3) obj2;
            if (cx3Var2 != cx3Var) {
                cx3Var2.g.c(false);
            }
        }
        if (cx3Var != null) {
            w41 w41Var = cx3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            w41Var.c(z);
        }
        if (motionEvent.getAction() == 1 && cx3Var != null && (dw3Var = this.e) != null) {
            byte b = cx3Var.a;
            ix3 ix3Var = dw3Var.b;
            int i3 = ix3.C1;
            ix3Var.I0(b);
        }
        if (cx3Var == null) {
            return false;
        }
        return true;
    }
}
