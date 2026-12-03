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
public final class bz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public zx3 e;
    public final dz3 f;

    public bz3(dz3 dz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = dz3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(pl.p1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(pl.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (dz3Var.z0(4)) {
            yy3 yy3Var = new yy3(this, 4, 2131232208, qf6.M0(2131744079, null));
            int i = dz3.y1;
            if (!ygc.h(dz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                yy3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(wtb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                yy3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(yy3Var);
        }
        if (dz3Var.z0(0)) {
            arrayList.add(new yy3(this, 0, 2131231655, qf6.M0(2131744078, null)));
        }
        if (dz3Var.z0(5)) {
            j3d j3dVar = k3d.b;
            yy3[] yy3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (j3dVar == null) {
                str = "🌤";
            } else {
                str = j3dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (j3dVar == null) {
                if (k3d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = j3dVar.a();
            }
            sb.append(a);
            CharSequence m = tx3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (ah7.s1(dz3Var.a).n4.F2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (h2f.d("android.permission.ACCESS_COARSE_LOCATION") && j3dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new ze6(pl.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    yy3VarArr[0] = new yy3(this, spannableStringBuilder2);
                    h2f.c(2131624122, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new uy1(this, yy3VarArr, (byte) 15), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            yy3 yy3Var2 = yy3VarArr[0];
            arrayList.add(yy3Var2 == null ? new yy3(this, spannableStringBuilder) : yy3Var2);
        }
        if (dz3Var.z0(6)) {
            arrayList.add(new yy3(this, 6, 2131231193, qf6.M0(2131744080, null)));
        }
        if (dz3Var.z0(1)) {
            arrayList.add(new yy3(this, 1, 2131231194, qf6.M0(2131744081, null)));
        }
        if (dz3Var.z0(2)) {
            arrayList.add(new yy3(this, 2, 2131231151, qf6.M0(2131744077, null)));
        }
        if (dz3Var.z0(3)) {
            arrayList.add(new az3(this));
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
                ve4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            xy3 xy3Var = (xy3) obj;
            int i4 = xy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + pl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + xy3Var.h.e(false, xy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            xy3 xy3Var2 = (xy3) obj2;
            xy3Var2.a(canvas, dq1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[xy3Var2.e - 1], 2.0f, getPaddingLeft()) + xy3Var2.d, ep9.x(48.0f, xy3Var2.e - 1, pl.M(12.0f)));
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
            ((xy3) obj).b(true);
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
            ((xy3) obj).b(false);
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
            xy3 xy3Var = (xy3) obj;
            xy3Var.d = f;
            float M = xy3Var.b + pl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                xy3Var.d = 0.0f;
                f = xy3Var.b + pl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            xy3Var.e = i4;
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
            xy3 xy3Var2 = (xy3) obj2;
            int i6 = xy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + pl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + xy3Var2.b;
        }
        setMeasuredDimension(size, ep9.x(12.0f, i4 - 1, ep9.x(36.0f, i4, pl.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xy3 xy3Var;
        zx3 zx3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xy3Var = (xy3) obj;
                if (xy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                xy3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            xy3 xy3Var2 = (xy3) obj2;
            if (xy3Var2 != xy3Var) {
                xy3Var2.g.c(false);
            }
        }
        if (xy3Var != null) {
            u51 u51Var = xy3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            u51Var.c(z);
        }
        if (motionEvent.getAction() == 1 && xy3Var != null && (zx3Var = this.e) != null) {
            byte b = xy3Var.a;
            dz3 dz3Var = zx3Var.b;
            int i3 = dz3.y1;
            dz3Var.C0(b);
        }
        if (xy3Var == null) {
            return false;
        }
        return true;
    }
}
