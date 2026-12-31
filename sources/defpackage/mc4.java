package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public class mc4 extends ViewGroup implements ss7 {
    public static View S;
    public static final int T = pm.M(20.0f);
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public ValueAnimator M;
    public ValueAnimator N;
    public kc4 O;
    public String P;
    public String Q;
    public boolean R;
    public final wue a;
    public final int b;
    public final TextView c;
    public final ArrayList d;
    public final ArrayList e;
    public TextView f;
    public View h;
    public ImageView n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public mc4(int i, wue wueVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.J = 1.0f;
        this.K = -1;
        this.L = 1.0f;
        this.a = wueVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(pm.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        bwe.X(textView, ave.A6, wueVar);
        addView(textView);
    }

    public final void a(defpackage.kc4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.a(kc4):void");
    }

    public final void b() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            removeView((hc4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((lc4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((hc4) obj).invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.J >= 1.0f && this.K < 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight() - 1);
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        ws7.e().n(this, ws7.r4);
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.R) {
            return;
        }
        canvas.drawLine(pm.M(14.0f), getHeight() - 1, getWidth() - pm.M(14.0f), getHeight() - 1, ave.h0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int width = getWidth();
        View view = this.h;
        if (view != null) {
            int measuredWidth = (width - view.getMeasuredWidth()) / 2;
            View view2 = this.h;
            view2.layout(measuredWidth, this.r, view2.getMeasuredWidth() + measuredWidth, this.h.getMeasuredHeight() + this.r);
        }
        ImageView imageView = this.n;
        float f = 40.0f;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.n.layout((width - pm.M(8.0f)) - pm.M(36.0f), pm.M(4.0f), width - pm.M(8.0f), pm.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M2 = pm.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 14.0f);
        int i10 = this.s;
        int i11 = width - M2;
        this.c.layout(M2, i10, i11, this.w + i10);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = this.f;
            int i12 = this.x;
            textView2.layout(M2, i12, i11, textView2.getMeasuredHeight() + i12);
        }
        boolean z2 = this.R;
        float f2 = 28.0f;
        int i13 = T;
        if (z2) {
            M = pm.M(14.0f) + i13;
        } else {
            M = pm.M(28.0f);
        }
        int i14 = width - M;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i15 = this.y;
        for (int i16 = 0; i16 < size; i16 = i7) {
            i7 = i16;
            int i17 = 0;
            while (i7 < size) {
                int measuredWidth2 = ((hc4) arrayList.get(i7)).getMeasuredWidth();
                if (i17 != 0) {
                    measuredWidth2 = dd8.v(5.0f, i17, measuredWidth2);
                }
                if (i17 > 0 && measuredWidth2 > i14) {
                    break;
                }
                i7++;
                i17 = measuredWidth2;
            }
            if (this.R) {
                if (rf6.a0) {
                    i8 = (width - i13) - i17;
                } else {
                    i8 = i13;
                }
            } else {
                i8 = (width - i17) / 2;
            }
            int i18 = i16;
            while (i18 < i7) {
                if (rf6.a0) {
                    i9 = ((i16 + i7) - 1) - i18;
                } else {
                    i9 = i18;
                }
                View view3 = (View) arrayList.get(i9);
                float f3 = f2;
                view3.layout(i8, i15, view3.getMeasuredWidth() + i8, pm.M(f3) + i15);
                i8 = dd8.v(5.0f, view3.getMeasuredWidth(), i8);
                i18++;
                f2 = f3;
            }
            i15 += pm.M(34.0f);
            f2 = f2;
        }
        ArrayList arrayList2 = this.e;
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i19 = 0;
            int i20 = 0;
            while (i20 < size2) {
                Object obj = arrayList2.get(i20);
                i20++;
                int measuredWidth3 = ((lc4) obj).getMeasuredWidth();
                if (i19 > 0) {
                    i6 = pm.M(8.0f);
                } else {
                    i6 = 0;
                }
                i19 += measuredWidth3 + i6;
            }
            int i21 = (width - i19) / 2;
            for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                if (rf6.a0) {
                    i5 = (arrayList2.size() - 1) - i22;
                } else {
                    i5 = i22;
                }
                View view4 = (View) arrayList2.get(i5);
                view4.layout(i21, this.H, view4.getMeasuredWidth() + i21, view4.getMeasuredHeight() + this.H);
                i21 = dd8.v(8.0f, view4.getMeasuredWidth(), i21);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        boolean z;
        float f;
        float f2;
        float f3;
        int i3;
        TextView textView;
        int M2;
        int i4;
        int i5;
        int M3;
        int size = View.MeasureSpec.getSize(i);
        float f4 = 28.0f;
        if (this.R) {
            M = pm.M(14.0f) + T;
        } else {
            M = pm.M(28.0f);
        }
        int i6 = size - M;
        ImageView imageView = this.n;
        boolean z2 = true;
        if (imageView != null && imageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 40.0f;
        } else {
            f = 14.0f;
        }
        int M4 = size - (pm.M(f) << 1);
        int M5 = pm.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i5 = layoutParams.width) <= 0) {
                i5 = i6;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            if (layoutParams == null || (M3 = layoutParams.height) <= 0) {
                M3 = pm.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M3, 1073741824));
            int M6 = pm.M(15.0f);
            this.r = M6;
            M5 = pm.M(13.0f) + this.h.getMeasuredHeight() + M6;
        }
        if (z) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M4, 1073741824);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        }
        this.s = M5;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        float f5 = 5.0f;
        int v = dd8.v(5.0f, measuredHeight, M5);
        if (this.R) {
            this.w = 0;
            v = pm.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), 0);
            int M7 = v - pm.M(1.0f);
            this.x = M7;
            v = pm.M(9.0f) + this.f.getMeasuredHeight() + M7;
        }
        this.y = v;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            float f6 = f4;
            hc4 hc4Var = (hc4) obj;
            hc4Var.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(f6), 1073741824));
            if (i7 > 0 && hc4Var.getMeasuredWidth() + i7 > i6) {
                v = pm.M(34.0f) + v;
                i7 = 0;
            }
            i7 = dd8.v(5.0f, hc4Var.getMeasuredWidth(), i7);
            f4 = f6;
        }
        float f7 = f4;
        if (!arrayList.isEmpty()) {
            v += pm.M(f7);
        }
        ArrayList arrayList2 = this.e;
        if (!arrayList2.isEmpty()) {
            if (!arrayList.isEmpty()) {
                M2 = pm.M(12.0f);
            } else {
                M2 = pm.M(2.0f);
            }
            int i9 = M2 + v;
            this.H = i9;
            int size3 = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size3) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                boolean z3 = z2;
                lc4 lc4Var = (lc4) obj2;
                lc4Var.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824));
                int measuredWidth = lc4Var.getMeasuredWidth();
                if (i10 > 0) {
                    i4 = pm.M(8.0f);
                } else {
                    i4 = 0;
                }
                i10 += measuredWidth + i4;
                z2 = z3;
            }
            f2 = 8.0f;
            int size4 = arrayList2.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size4) {
                Object obj3 = arrayList2.get(i13);
                i13++;
                i12 = Math.max(i12, ((lc4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i12, (i6 - ((arrayList2.size() - 1) * pm.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj4 = arrayList2.get(i14);
                i14++;
                ((lc4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824));
            }
            v = pm.M(30.0f) + i9;
        } else {
            f2 = 8.0f;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.R)) {
            if (this.h != null) {
                f5 = f2;
            }
            v -= pm.M(f5);
        }
        if (this.R) {
            f3 = 14.0f;
        } else {
            f3 = 13.0f;
        }
        int M8 = pm.M(f3) + v;
        this.I = M8;
        if (this.K >= 0) {
            M8 = Math.round(pm.Y1(this.L, i3, M8));
        }
        setMeasuredDimension(size, Math.round(M8 * this.J));
    }

    public void setArt(View view) {
        View view2 = this.h;
        if (view2 != view) {
            if (view2 != null) {
                removeView(view2);
            }
            this.h = view;
            if (view != null) {
                addView(view);
            }
        }
    }

    public void setClose(Runnable runnable) {
        ImageView imageView = this.n;
        if (runnable == null) {
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.n = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.n.setImageResource(2131232111);
            this.n.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
            bwe.s(this.n, ave.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(sue.c(null, sue.b(ave.v0(null, sue.a, false))));
            this.n.setContentDescription(rf6.M0(2131751964, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new sm3(runnable, (byte) 2));
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f;
        if (isEmpty) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setTextSize(13.0f);
            this.f.setGravity(1);
            this.f.setLineSpacing(pm.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            bwe.X(this.f, ave.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
