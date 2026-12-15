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
public final class ao9 extends un9 implements vxb {
    public final ArrayList E;
    public yn9 F;
    public int G;
    public int H;
    public final gd7 I;
    public final int n;
    public final yxb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final pp9 x;
    public final TextView y;

    public ao9(int i, yxb yxbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new gd7(this, (byte) 18);
        this.n = i;
        this.r = yxbVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, h3f.e(-1, -1, 23));
        pp9 pp9Var = new pp9(2131232052, yxbVar, context);
        pp9Var.e = (byte) 19;
        pp9Var.updateColors();
        this.x = pp9Var;
        pp9Var.setSelected(true);
        pp9Var.setContentDescription(hi6.M0(2131754479, null));
        pp9Var.setOnClickListener(new View.OnClickListener(this) {
            public final ao9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                ao9 ao9Var = this.b;
                switch (b) {
                    case 0:
                        yn9 yn9Var = ao9Var.F;
                        if (yn9Var != null && (wl0Var = ao9Var.a) != null) {
                            jr9 jr9Var = ((br9) yn9Var).a;
                            jr9Var.r3(false);
                            jr9Var.q3.K(new gr9(jr9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        yn9 yn9Var2 = ao9Var.F;
                        if (yn9Var2 != null && (wl0Var2 = ao9Var.a) != null) {
                            jr9 jr9Var2 = ((br9) yn9Var2).a;
                            jr9Var2.r3(false);
                            jr9Var2.q3.K(new gr9(jr9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(pp9Var, h3f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(hi6.M0(2131745651, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ao9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                ao9 ao9Var = this.b;
                switch (b) {
                    case 0:
                        yn9 yn9Var = ao9Var.F;
                        if (yn9Var != null && (wl0Var = ao9Var.a) != null) {
                            jr9 jr9Var = ((br9) yn9Var).a;
                            jr9Var.r3(false);
                            jr9Var.q3.K(new gr9(jr9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        yn9 yn9Var2 = ao9Var.F;
                        if (yn9Var2 != null && (wl0Var2 = ao9Var.a) != null) {
                            jr9 jr9Var2 = ((br9) yn9Var2).a;
                            jr9Var2.r3(false);
                            jr9Var2.q3.K(new gr9(jr9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, h3f.e(-2, 38, 17));
        int i2 = cyb.xi;
        int u0 = cyb.u0(i2, yxbVar);
        int s = cyb.s(cyb.u0(cyb.X5, yxbVar), cyb.p1(0.1f, u0));
        ezb.X(textView, i2, yxbVar);
        textView.setBackground(cyb.W(s, cyb.p1(0.16f, u0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232052).mutate();
        ezb.x(this, mutate, i2, yxbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao9.h():void");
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
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        if (size2 > 0 && size2 < 8) {
            i3 = bm.M(45.0f);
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
                int max2 = Math.max(0, max - (bm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    xn9 xn9Var = (xn9) arrayList.get(i10);
                    xn9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), xn9Var.a.i());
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
                        xn9 xn9Var2 = (xn9) arrayList.get(i20);
                        xn9Var2.getClass();
                        i19 += i21 - Math.max(bm.M(34.0f), xn9Var2.a.f());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            xn9 xn9Var3 = (xn9) arrayList.get(i22);
                            xn9Var3.getClass();
                            iArr[i22] = Math.max(bm.M(34.0f), xn9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            xn9 xn9Var4 = (xn9) arrayList.get(i23);
                            xn9Var4.getClass();
                            int max4 = i25 - Math.max(bm.M(34.0f), xn9Var4.a.f());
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
                    xn9 xn9Var5 = (xn9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    zs9 zs9Var = xn9Var5.a;
                    zs9Var.e = Math.max(bm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) xn9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = zs9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            xn9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((xn9) arrayList.get(0)).a.d();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(goa.S0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = cyb.xi;
        yxb yxbVar = this.r;
        int u0 = cyb.u0(i, yxbVar);
        int i2 = cyb.X5;
        int u02 = cyb.u0(i2, yxbVar);
        if (u0 != this.G || u02 != this.H) {
            this.G = u0;
            this.H = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            cyb.F1(background, cyb.s(u02, cyb.p1(0.1f, u0)), false);
            cyb.F1(background, cyb.p1(0.16f, u0), true);
            textView.invalidate();
            gd7 gd7Var = this.I;
            removeCallbacks(gd7Var);
            postDelayed(gd7Var, 100L);
            try {
                if (getBackground() instanceof qp9) {
                    ((qp9) getBackground()).a(cyb.u0(i2, yxbVar));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
