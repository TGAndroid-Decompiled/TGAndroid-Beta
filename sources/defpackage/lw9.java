package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class lw9 extends fw9 implements hrd {
    public final ArrayList H;
    public jw9 I;
    public int J;
    public int K;
    public final ak7 L;
    public final int n;
    public final krd r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final zx9 x;
    public final TextView y;

    public lw9(int i, krd krdVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new ak7(this, (byte) 18);
        this.n = i;
        this.r = krdVar;
        f(an.M(16.0f), an.M(4.0f), an.M(16.0f), an.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, tzg.e(-1, -1, 23));
        zx9 zx9Var = new zx9(2131232057, krdVar, context);
        zx9Var.e = (byte) 19;
        zx9Var.updateColors();
        this.x = zx9Var;
        zx9Var.setSelected(true);
        zx9Var.setContentDescription(qo6.M0(2131754479, null));
        zx9Var.setOnClickListener(new View.OnClickListener(this) {
            public final lw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b = r2;
                lw9 lw9Var = this.b;
                switch (b) {
                    case 0:
                        jw9 jw9Var = lw9Var.I;
                        if (jw9Var != null && (jn0Var = lw9Var.a) != null) {
                            uz9 uz9Var = ((mz9) jw9Var).a;
                            uz9Var.t3(false);
                            uz9Var.s3.E0(new rz9(uz9Var, jn0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        jw9 jw9Var2 = lw9Var.I;
                        if (jw9Var2 != null && (jn0Var2 = lw9Var.a) != null) {
                            uz9 uz9Var2 = ((mz9) jw9Var2).a;
                            uz9Var2.t3(false);
                            uz9Var2.s3.E0(new rz9(uz9Var2, jn0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(zx9Var, tzg.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(qo6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(an.M(7.0f));
        textView.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final lw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b = r2;
                lw9 lw9Var = this.b;
                switch (b) {
                    case 0:
                        jw9 jw9Var = lw9Var.I;
                        if (jw9Var != null && (jn0Var = lw9Var.a) != null) {
                            uz9 uz9Var = ((mz9) jw9Var).a;
                            uz9Var.t3(false);
                            uz9Var.s3.E0(new rz9(uz9Var, jn0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        jw9 jw9Var2 = lw9Var.I;
                        if (jw9Var2 != null && (jn0Var2 = lw9Var.a) != null) {
                            uz9 uz9Var2 = ((mz9) jw9Var2).a;
                            uz9Var2.t3(false);
                            uz9Var2.s3.E0(new rz9(uz9Var2, jn0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, tzg.e(-2, 38, 17));
        int i2 = ord.xi;
        int u0 = ord.u0(i2, krdVar);
        int s = ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.1f, u0));
        qsd.X(textView, i2, krdVar);
        textView.setBackground(ord.X(s, ord.q1(0.16f, u0), an.M(19.0f), an.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232057).mutate();
        qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean h(View view, float f, float f2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        if (f >= i && f <= view.getWidth() + i) {
            int i2 = iArr[1];
            if (f2 >= i2 && f2 <= view.getHeight() + i2) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw9.j():void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        int M2;
        int i4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (size2 > 0 && size2 < 8) {
            i3 = an.M(45.0f);
        } else {
            i3 = 0;
        }
        HorizontalScrollView horizontalScrollView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) horizontalScrollView.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
            horizontalScrollView.setLayoutParams(layoutParams);
        }
        if (size2 > 0) {
            int max = Math.max(0, ((size - getPaddingLeft()) - getPaddingRight()) - i3);
            int size3 = arrayList.size();
            if (size3 != 0) {
                int i8 = size3 - 1;
                int max2 = Math.max(0, max - (an.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    iw9 iw9Var = (iw9) arrayList.get(i10);
                    iw9Var.getClass();
                    int max3 = Math.max(an.M(34.0f), iw9Var.a.h());
                    iArr[i10] = max3;
                    i9 += max3;
                }
                if (i9 <= max2) {
                    boolean[] zArr = new boolean[size3];
                    int i11 = size3;
                    boolean z = true;
                    while (z && i11 > 0) {
                        int i12 = max2 / i11;
                        int i13 = i11;
                        boolean z2 = false;
                        for (int i14 = 0; i14 < size3; i14++) {
                            if (!zArr[i14] && (i7 = iArr[i14]) > i12) {
                                zArr[i14] = true;
                                max2 -= i7;
                                i13--;
                                z2 = true;
                            }
                        }
                        z = z2;
                        i11 = i13;
                    }
                    if (i11 > 0) {
                        int i15 = max2 / i11;
                        int i16 = max2 - (i11 * i15);
                        for (int i17 = 0; i17 < size3; i17++) {
                            if (!zArr[i17]) {
                                int i18 = i16 - 1;
                                if (i16 > 0) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                iArr[i17] = i6 + i15;
                                i16 = i18;
                            }
                        }
                    }
                } else {
                    int i19 = 0;
                    for (int i20 = 0; i20 < size3; i20++) {
                        int i21 = iArr[i20];
                        iw9 iw9Var2 = (iw9) arrayList.get(i20);
                        iw9Var2.getClass();
                        i19 += i21 - Math.max(an.M(34.0f), iw9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            iw9 iw9Var3 = (iw9) arrayList.get(i22);
                            iw9Var3.getClass();
                            iArr[i22] = Math.max(an.M(34.0f), iw9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            iw9 iw9Var4 = (iw9) arrayList.get(i23);
                            iw9Var4.getClass();
                            int max4 = i25 - Math.max(an.M(34.0f), iw9Var4.a.e());
                            if (i23 == i8) {
                                i5 = min - i24;
                                i4 = min;
                            } else {
                                i4 = min;
                                i5 = (int) ((min * max4) / i19);
                            }
                            int min2 = Math.min(i5, max4);
                            iArr[i23] = iArr[i23] - min2;
                            i24 += min2;
                            i23++;
                            min = i4;
                        }
                    }
                }
                for (int i26 = 0; i26 < size3; i26++) {
                    iw9 iw9Var5 = (iw9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    j1a j1aVar = iw9Var5.a;
                    j1aVar.e = Math.max(an.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) iw9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = j1aVar.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            iw9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((iw9) arrayList.get(0)).a.c();
            M2 = an.M(8.0f);
        } else {
            M = an.M(pxa.S0 + 18);
            M2 = an.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = ord.xi;
        krd krdVar = this.r;
        int u0 = ord.u0(i, krdVar);
        int i2 = ord.X5;
        int u02 = ord.u0(i2, krdVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            ord.G1(background, ord.s(u02, ord.q1(0.1f, u0)), false);
            ord.G1(background, ord.q1(0.16f, u0), true);
            textView.invalidate();
            ak7 ak7Var = this.L;
            removeCallbacks(ak7Var);
            postDelayed(ak7Var, 100L);
            try {
                if (getBackground() instanceof by9) {
                    ((by9) getBackground()).a(ord.u0(i2, krdVar));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
