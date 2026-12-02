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
public final class qk9 extends kk9 implements ptb {
    public final ArrayList E;
    public ok9 F;
    public int G;
    public int H;
    public final z87 I;
    public final int n;
    public final stb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final dm9 x;
    public final TextView y;

    public qk9(int i, stb stbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new z87(this, (byte) 19);
        this.n = i;
        this.r = stbVar;
        f(ol.M(16.0f), ol.M(4.0f), ol.M(16.0f), ol.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, tye.e(-1, -1, 23));
        dm9 dm9Var = new dm9(2131232050, stbVar, context);
        dm9Var.e = (byte) 19;
        dm9Var.updateColors();
        this.x = dm9Var;
        dm9Var.setSelected(true);
        dm9Var.setContentDescription(pf6.M0(2131754479, null));
        dm9Var.setOnClickListener(new View.OnClickListener(this) {
            public final qk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b = r2;
                qk9 qk9Var = this.b;
                switch (b) {
                    case 0:
                        ok9 ok9Var = qk9Var.F;
                        if (ok9Var != null && (jl0Var = qk9Var.a) != null) {
                            yn9 yn9Var = ((qn9) ok9Var).a;
                            yn9Var.r3(false);
                            yn9Var.p3.U(new vn9(yn9Var, jl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        ok9 ok9Var2 = qk9Var.F;
                        if (ok9Var2 != null && (jl0Var2 = qk9Var.a) != null) {
                            yn9 yn9Var2 = ((qn9) ok9Var2).a;
                            yn9Var2.r3(false);
                            yn9Var2.p3.U(new vn9(yn9Var2, jl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(dm9Var, tye.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(pf6.M0(2131745726, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ol.M(7.0f));
        textView.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final qk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b = r2;
                qk9 qk9Var = this.b;
                switch (b) {
                    case 0:
                        ok9 ok9Var = qk9Var.F;
                        if (ok9Var != null && (jl0Var = qk9Var.a) != null) {
                            yn9 yn9Var = ((qn9) ok9Var).a;
                            yn9Var.r3(false);
                            yn9Var.p3.U(new vn9(yn9Var, jl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        ok9 ok9Var2 = qk9Var.F;
                        if (ok9Var2 != null && (jl0Var2 = qk9Var.a) != null) {
                            yn9 yn9Var2 = ((qn9) ok9Var2).a;
                            yn9Var2.r3(false);
                            yn9Var2.p3.U(new vn9(yn9Var2, jl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, tye.e(-2, 38, 17));
        int i2 = xtb.Fi;
        int v0 = xtb.v0(i2, stbVar);
        int v = xtb.v(xtb.v0(xtb.d6, stbVar), xtb.p1(0.1f, v0));
        vub.X(textView, i2, stbVar);
        textView.setBackground(xtb.Z(v, xtb.p1(0.16f, v0), ol.M(19.0f), ol.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        vub.x(this, mutate, i2, stbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk9.i():void");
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
            i3 = ol.M(45.0f);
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
                int max2 = Math.max(0, max - (ol.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    nk9 nk9Var = (nk9) arrayList.get(i10);
                    nk9Var.getClass();
                    int max3 = Math.max(ol.M(34.0f), nk9Var.a.h());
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
                        nk9 nk9Var2 = (nk9) arrayList.get(i20);
                        nk9Var2.getClass();
                        i19 += i21 - Math.max(ol.M(34.0f), nk9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            nk9 nk9Var3 = (nk9) arrayList.get(i22);
                            nk9Var3.getClass();
                            iArr[i22] = Math.max(ol.M(34.0f), nk9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            nk9 nk9Var4 = (nk9) arrayList.get(i23);
                            nk9Var4.getClass();
                            int max4 = i25 - Math.max(ol.M(34.0f), nk9Var4.a.e());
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
                    nk9 nk9Var5 = (nk9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    op9 op9Var = nk9Var5.a;
                    op9Var.e = Math.max(ol.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) nk9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = op9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            nk9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((nk9) arrayList.get(0)).a.c();
            M2 = ol.M(8.0f);
        } else {
            M = ol.M(mka.R0 + 18);
            M2 = ol.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = xtb.Fi;
        stb stbVar = this.r;
        int v0 = xtb.v0(i, stbVar);
        int i2 = xtb.d6;
        int v02 = xtb.v0(i2, stbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            xtb.F1(background, xtb.v(v02, xtb.p1(0.1f, v0)), false);
            xtb.F1(background, xtb.p1(0.16f, v0), true);
            textView.invalidate();
            z87 z87Var = this.I;
            removeCallbacks(z87Var);
            postDelayed(z87Var, 100L);
            try {
                if (getBackground() instanceof em9) {
                    ((em9) getBackground()).a(xtb.v0(i2, stbVar));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
