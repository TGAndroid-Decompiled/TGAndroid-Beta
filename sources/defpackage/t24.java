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
public final class t24 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public r14 e;
    public final v24 f;

    public t24(v24 v24Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = v24Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(cm.q1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(cm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (v24Var.y0(4)) {
            q24 q24Var = new q24(this, 4, 2131232214, on6.M0(2131743963, null));
            int i = v24.B1;
            if (!ztc.h(v24Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232257).mutate();
                q24Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                q24Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(q24Var);
        }
        if (v24Var.y0(0)) {
            arrayList.add(new q24(this, 0, 2131231657, on6.M0(2131743962, null)));
        }
        if (v24Var.y0(5)) {
            fid fidVar = gid.b;
            q24[] q24VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (fidVar == null) {
                str = "🌤";
            } else {
                str = fidVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (fidVar == null) {
                if (gid.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = fidVar.a();
            }
            sb.append(a);
            CharSequence m = m14.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (ep7.s1(v24Var.a).q4.F2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (uhf.d("android.permission.ACCESS_COARSE_LOCATION") && fidVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new xm6(cm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    q24VarArr[0] = new q24(this, spannableStringBuilder2);
                    uhf.c(2131624139, 2131746908, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new py1(this, q24VarArr, (byte) 16), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            q24 q24Var2 = q24VarArr[0];
            arrayList.add(q24Var2 == null ? new q24(this, spannableStringBuilder) : q24Var2);
        }
        if (v24Var.y0(6)) {
            arrayList.add(new q24(this, 6, 2131231195, on6.M0(2131743964, null)));
        }
        if (v24Var.y0(1)) {
            arrayList.add(new q24(this, 1, 2131231196, on6.M0(2131743965, null)));
        }
        if (v24Var.y0(2)) {
            arrayList.add(new q24(this, 2, 2131231151, on6.M0(2131743961, null)));
        }
        if (v24Var.y0(3)) {
            arrayList.add(new s24(this));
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
                pj4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            p24 p24Var = (p24) obj;
            int i4 = p24Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + cm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + p24Var.h.e(false, p24Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            p24 p24Var2 = (p24) obj2;
            p24Var2.a(canvas, fr1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[p24Var2.e - 1], 2.0f, getPaddingLeft()) + p24Var2.d, le9.y(48.0f, p24Var2.e - 1, cm.M(12.0f)));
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
            ((p24) obj).b(true);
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
            ((p24) obj).b(false);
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
            p24 p24Var = (p24) obj;
            p24Var.d = f;
            float M = p24Var.b + cm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                p24Var.d = 0.0f;
                f = p24Var.b + cm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            p24Var.e = i4;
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
            p24 p24Var2 = (p24) obj2;
            int i6 = p24Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + cm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + p24Var2.b;
        }
        setMeasuredDimension(size, le9.y(12.0f, i4 - 1, le9.y(36.0f, i4, cm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p24 p24Var;
        r14 r14Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p24Var = (p24) obj;
                if (p24Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                p24Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            p24 p24Var2 = (p24) obj2;
            if (p24Var2 != p24Var) {
                p24Var2.g.c(false);
            }
        }
        if (p24Var != null) {
            v61 v61Var = p24Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            v61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && p24Var != null && (r14Var = this.e) != null) {
            byte b = p24Var.a;
            v24 v24Var = r14Var.b;
            int i3 = v24.B1;
            v24Var.C0(b);
        }
        if (p24Var == null) {
            return false;
        }
        return true;
    }
}
