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
public final class hy3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public ex3 e;
    public final jy3 f;

    public hy3(jy3 jy3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = jy3Var;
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
        if (jy3Var.z0(4)) {
            ey3 ey3Var = new ey3(this, 4, 2131232208, ve6.M0(2131744088, null));
            int i = jy3.y1;
            if (!bgc.h(jy3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                ey3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(ctb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                ey3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(ey3Var);
        }
        if (jy3Var.z0(0)) {
            arrayList.add(new ey3(this, 0, 2131231655, ve6.M0(2131744087, null)));
        }
        if (jy3Var.z0(5)) {
            j2d j2dVar = k2d.b;
            ey3[] ey3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (j2dVar == null) {
                str = "🌤";
            } else {
                str = j2dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (j2dVar == null) {
                if (k2d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = j2dVar.a();
            }
            sb.append(a);
            CharSequence m = zw3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (fg7.s1(jy3Var.a).l4.E2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (j1f.d("android.permission.ACCESS_COARSE_LOCATION") && j2dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new ee6(gl.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    ey3VarArr[0] = new ey3(this, spannableStringBuilder2);
                    j1f.c(2131624122, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new gy1(this, ey3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            ey3 ey3Var2 = ey3VarArr[0];
            arrayList.add(ey3Var2 == null ? new ey3(this, spannableStringBuilder) : ey3Var2);
        }
        if (jy3Var.z0(6)) {
            arrayList.add(new ey3(this, 6, 2131231193, ve6.M0(2131744089, null)));
        }
        if (jy3Var.z0(1)) {
            arrayList.add(new ey3(this, 1, 2131231194, ve6.M0(2131744090, null)));
        }
        if (jy3Var.z0(2)) {
            arrayList.add(new ey3(this, 2, 2131231151, ve6.M0(2131744086, null)));
        }
        if (jy3Var.z0(3)) {
            arrayList.add(new gy3(this));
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
                ae4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            dy3 dy3Var = (dy3) obj;
            int i4 = dy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + dy3Var.h.e(false, dy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            dy3 dy3Var2 = (dy3) obj2;
            dy3Var2.a(canvas, pp1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[dy3Var2.e - 1], 2.0f, getPaddingLeft()) + dy3Var2.d, mm9.y(48.0f, dy3Var2.e - 1, gl.M(12.0f)));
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
            ((dy3) obj).b(true);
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
            ((dy3) obj).b(false);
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
            dy3 dy3Var = (dy3) obj;
            dy3Var.d = f;
            float M = dy3Var.b + gl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                dy3Var.d = 0.0f;
                f = dy3Var.b + gl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            dy3Var.e = i4;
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
            dy3 dy3Var2 = (dy3) obj2;
            int i6 = dy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + dy3Var2.b;
        }
        setMeasuredDimension(size, mm9.y(12.0f, i4 - 1, mm9.y(36.0f, i4, gl.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dy3 dy3Var;
        ex3 ex3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dy3Var = (dy3) obj;
                if (dy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                dy3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            dy3 dy3Var2 = (dy3) obj2;
            if (dy3Var2 != dy3Var) {
                dy3Var2.g.c(false);
            }
        }
        if (dy3Var != null) {
            h51 h51Var = dy3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            h51Var.c(z);
        }
        if (motionEvent.getAction() == 1 && dy3Var != null && (ex3Var = this.e) != null) {
            byte b = dy3Var.a;
            jy3 jy3Var = ex3Var.b;
            int i3 = jy3.y1;
            jy3Var.C0(b);
        }
        if (dy3Var == null) {
            return false;
        }
        return true;
    }
}
