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
public final class gn9 extends an9 implements tie {
    public final ArrayList H;
    public en9 I;
    public int J;
    public int K;
    public final bv6 L;
    public final int n;
    public final wie r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final to9 x;
    public final TextView y;

    public gn9(int i, wie wieVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new bv6(this, (byte) 22);
        this.n = i;
        this.r = wieVar;
        f(nm.M(16.0f), nm.M(4.0f), nm.M(16.0f), nm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, nqh.e(-1, -1, 23));
        to9 to9Var = new to9(2131232057, wieVar, context);
        to9Var.e = (byte) 19;
        to9Var.updateColors();
        this.x = to9Var;
        to9Var.setSelected(true);
        to9Var.setContentDescription(ki6.M0(2131754479, null));
        to9Var.setOnClickListener(new View.OnClickListener(this) {
            public final gn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b = r2;
                gn9 gn9Var = this.b;
                switch (b) {
                    case 0:
                        en9 en9Var = gn9Var.I;
                        if (en9Var != null && (nm0Var = gn9Var.a) != null) {
                            mq9 mq9Var = ((eq9) en9Var).a;
                            mq9Var.t3(false);
                            mq9Var.s3.i0(new jq9(mq9Var, nm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        en9 en9Var2 = gn9Var.I;
                        if (en9Var2 != null && (nm0Var2 = gn9Var.a) != null) {
                            mq9 mq9Var2 = ((eq9) en9Var2).a;
                            mq9Var2.t3(false);
                            mq9Var2.s3.i0(new jq9(mq9Var2, nm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(to9Var, nqh.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ki6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(nm.M(7.0f));
        textView.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final gn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b = r2;
                gn9 gn9Var = this.b;
                switch (b) {
                    case 0:
                        en9 en9Var = gn9Var.I;
                        if (en9Var != null && (nm0Var = gn9Var.a) != null) {
                            mq9 mq9Var = ((eq9) en9Var).a;
                            mq9Var.t3(false);
                            mq9Var.s3.i0(new jq9(mq9Var, nm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        en9 en9Var2 = gn9Var.I;
                        if (en9Var2 != null && (nm0Var2 = gn9Var.a) != null) {
                            mq9 mq9Var2 = ((eq9) en9Var2).a;
                            mq9Var2.t3(false);
                            mq9Var2.s3.i0(new jq9(mq9Var2, nm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, nqh.e(-2, 38, 17));
        int i2 = aje.xi;
        int u0 = aje.u0(i2, wieVar);
        int s = aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.1f, u0));
        cke.X(textView, i2, wieVar);
        textView.setBackground(aje.X(s, aje.q1(0.16f, u0), nm.M(19.0f), nm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232057).mutate();
        cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean g(View view, float f, float f2) {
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
        hashSet.add(Integer.valueOf(aje.X5));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn9.i():void");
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
            i3 = nm.M(45.0f);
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
                int max2 = Math.max(0, max - (nm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    dn9 dn9Var = (dn9) arrayList.get(i10);
                    dn9Var.getClass();
                    int max3 = Math.max(nm.M(34.0f), dn9Var.a.h());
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
                        dn9 dn9Var2 = (dn9) arrayList.get(i20);
                        dn9Var2.getClass();
                        i19 += i21 - Math.max(nm.M(34.0f), dn9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            dn9 dn9Var3 = (dn9) arrayList.get(i22);
                            dn9Var3.getClass();
                            iArr[i22] = Math.max(nm.M(34.0f), dn9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            dn9 dn9Var4 = (dn9) arrayList.get(i23);
                            dn9Var4.getClass();
                            int max4 = i25 - Math.max(nm.M(34.0f), dn9Var4.a.e());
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
                    dn9 dn9Var5 = (dn9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    cs9 cs9Var = dn9Var5.a;
                    cs9Var.e = Math.max(nm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) dn9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = cs9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            dn9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((dn9) arrayList.get(0)).a.c();
            M2 = nm.M(8.0f);
        } else {
            M = nm.M(fna.S0 + 18);
            M2 = nm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = aje.xi;
        wie wieVar = this.r;
        int u0 = aje.u0(i, wieVar);
        int i2 = aje.X5;
        int u02 = aje.u0(i2, wieVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            aje.G1(background, aje.s(u02, aje.q1(0.1f, u0)), false);
            aje.G1(background, aje.q1(0.16f, u0), true);
            textView.invalidate();
            bv6 bv6Var = this.L;
            removeCallbacks(bv6Var);
            postDelayed(bv6Var, 100L);
            try {
                if (getBackground() instanceof uo9) {
                    ((uo9) getBackground()).a(aje.u0(i2, wieVar));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
