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
public final class az3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public yx3 e;
    public final cz3 f;

    public az3(cz3 cz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = cz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(ol.o1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(ol.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (cz3Var.z0(4)) {
            xy3 xy3Var = new xy3(this, 4, 2131232208, of6.M0(2131744082, null));
            int i = cz3.y1;
            if (!xgc.h(cz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                xy3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(wtb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                xy3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(xy3Var);
        }
        if (cz3Var.z0(0)) {
            arrayList.add(new xy3(this, 0, 2131231655, of6.M0(2131744081, null)));
        }
        if (cz3Var.z0(5)) {
            i3d i3dVar = j3d.b;
            xy3[] xy3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (i3dVar == null) {
                str = "🌤";
            } else {
                str = i3dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (i3dVar == null) {
                if (j3d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = i3dVar.a();
            }
            sb.append(a);
            CharSequence m = sx3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (yg7.s1(cz3Var.a).l4.F2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (h2f.d("android.permission.ACCESS_COARSE_LOCATION") && i3dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new xe6(ol.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    xy3VarArr[0] = new xy3(this, spannableStringBuilder2);
                    h2f.c(2131624122, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new ty1(this, xy3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            xy3 xy3Var2 = xy3VarArr[0];
            arrayList.add(xy3Var2 == null ? new xy3(this, spannableStringBuilder) : xy3Var2);
        }
        if (cz3Var.z0(6)) {
            arrayList.add(new xy3(this, 6, 2131231193, of6.M0(2131744083, null)));
        }
        if (cz3Var.z0(1)) {
            arrayList.add(new xy3(this, 1, 2131231194, of6.M0(2131744084, null)));
        }
        if (cz3Var.z0(2)) {
            arrayList.add(new xy3(this, 2, 2131231151, of6.M0(2131744080, null)));
        }
        if (cz3Var.z0(3)) {
            arrayList.add(new zy3(this));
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
                ue4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wy3 wy3Var = (wy3) obj;
            int i4 = wy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + ol.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + wy3Var.h.e(false, wy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            wy3 wy3Var2 = (wy3) obj2;
            wy3Var2.a(canvas, cq1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[wy3Var2.e - 1], 2.0f, getPaddingLeft()) + wy3Var2.d, cn9.y(48.0f, wy3Var2.e - 1, ol.M(12.0f)));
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
            ((wy3) obj).b(true);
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
            ((wy3) obj).b(false);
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
            wy3 wy3Var = (wy3) obj;
            wy3Var.d = f;
            float M = wy3Var.b + ol.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                wy3Var.d = 0.0f;
                f = wy3Var.b + ol.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            wy3Var.e = i4;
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
            wy3 wy3Var2 = (wy3) obj2;
            int i6 = wy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + ol.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + wy3Var2.b;
        }
        setMeasuredDimension(size, cn9.y(12.0f, i4 - 1, cn9.y(36.0f, i4, ol.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wy3 wy3Var;
        yx3 yx3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wy3Var = (wy3) obj;
                if (wy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                wy3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            wy3 wy3Var2 = (wy3) obj2;
            if (wy3Var2 != wy3Var) {
                wy3Var2.g.c(false);
            }
        }
        if (wy3Var != null) {
            t51 t51Var = wy3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            t51Var.c(z);
        }
        if (motionEvent.getAction() == 1 && wy3Var != null && (yx3Var = this.e) != null) {
            byte b = wy3Var.a;
            cz3 cz3Var = yx3Var.b;
            int i3 = cz3.y1;
            cz3Var.C0(b);
        }
        if (wy3Var == null) {
            return false;
        }
        return true;
    }
}
