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
public final class bo9 extends vn9 implements xxb {
    public final ArrayList E;
    public zn9 F;
    public int G;
    public int H;
    public final hd7 I;
    public final int n;
    public final ayb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final qp9 x;
    public final TextView y;

    public bo9(int i, ayb aybVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new hd7(this, (byte) 18);
        this.n = i;
        this.r = aybVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, j3f.e(-1, -1, 23));
        qp9 qp9Var = new qp9(2131232052, aybVar, context);
        qp9Var.e = (byte) 19;
        qp9Var.updateColors();
        this.x = qp9Var;
        qp9Var.setSelected(true);
        qp9Var.setContentDescription(ii6.M0(2131754479, null));
        qp9Var.setOnClickListener(new View.OnClickListener(this) {
            public final bo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                bo9 bo9Var = this.b;
                switch (b) {
                    case 0:
                        zn9 zn9Var = bo9Var.F;
                        if (zn9Var != null && (wl0Var = bo9Var.a) != null) {
                            kr9 kr9Var = ((cr9) zn9Var).a;
                            kr9Var.r3(false);
                            kr9Var.q3.K(new hr9(kr9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        zn9 zn9Var2 = bo9Var.F;
                        if (zn9Var2 != null && (wl0Var2 = bo9Var.a) != null) {
                            kr9 kr9Var2 = ((cr9) zn9Var2).a;
                            kr9Var2.r3(false);
                            kr9Var2.q3.K(new hr9(kr9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(qp9Var, j3f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ii6.M0(2131745651, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final bo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                bo9 bo9Var = this.b;
                switch (b) {
                    case 0:
                        zn9 zn9Var = bo9Var.F;
                        if (zn9Var != null && (wl0Var = bo9Var.a) != null) {
                            kr9 kr9Var = ((cr9) zn9Var).a;
                            kr9Var.r3(false);
                            kr9Var.q3.K(new hr9(kr9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        zn9 zn9Var2 = bo9Var.F;
                        if (zn9Var2 != null && (wl0Var2 = bo9Var.a) != null) {
                            kr9 kr9Var2 = ((cr9) zn9Var2).a;
                            kr9Var2.r3(false);
                            kr9Var2.q3.K(new hr9(kr9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, j3f.e(-2, 38, 17));
        int i2 = eyb.xi;
        int u0 = eyb.u0(i2, aybVar);
        int s = eyb.s(eyb.u0(eyb.X5, aybVar), eyb.p1(0.1f, u0));
        gzb.X(textView, i2, aybVar);
        textView.setBackground(eyb.W(s, eyb.p1(0.16f, u0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232052).mutate();
        gzb.x(this, mutate, i2, aybVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo9.h():void");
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
                    yn9 yn9Var = (yn9) arrayList.get(i10);
                    yn9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), yn9Var.a.i());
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
                        yn9 yn9Var2 = (yn9) arrayList.get(i20);
                        yn9Var2.getClass();
                        i19 += i21 - Math.max(bm.M(34.0f), yn9Var2.a.f());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            yn9 yn9Var3 = (yn9) arrayList.get(i22);
                            yn9Var3.getClass();
                            iArr[i22] = Math.max(bm.M(34.0f), yn9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            yn9 yn9Var4 = (yn9) arrayList.get(i23);
                            yn9Var4.getClass();
                            int max4 = i25 - Math.max(bm.M(34.0f), yn9Var4.a.f());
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
                    yn9 yn9Var5 = (yn9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    at9 at9Var = yn9Var5.a;
                    at9Var.e = Math.max(bm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) yn9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = at9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            yn9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((yn9) arrayList.get(0)).a.d();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(hoa.S0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = eyb.xi;
        ayb aybVar = this.r;
        int u0 = eyb.u0(i, aybVar);
        int i2 = eyb.X5;
        int u02 = eyb.u0(i2, aybVar);
        if (u0 != this.G || u02 != this.H) {
            this.G = u0;
            this.H = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            eyb.F1(background, eyb.s(u02, eyb.p1(0.1f, u0)), false);
            eyb.F1(background, eyb.p1(0.16f, u0), true);
            textView.invalidate();
            hd7 hd7Var = this.I;
            removeCallbacks(hd7Var);
            postDelayed(hd7Var, 100L);
            try {
                if (getBackground() instanceof rp9) {
                    ((rp9) getBackground()).a(eyb.u0(i2, aybVar));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
