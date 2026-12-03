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
public final class pk9 extends jk9 implements otb {
    public final ArrayList E;
    public nk9 F;
    public int G;
    public int H;
    public final y87 I;
    public final int n;
    public final rtb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final cm9 x;
    public final TextView y;

    public pk9(int i, rtb rtbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new y87(this, (byte) 19);
        this.n = i;
        this.r = rtbVar;
        f(ol.M(16.0f), ol.M(4.0f), ol.M(16.0f), ol.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, sye.e(-1, -1, 23));
        cm9 cm9Var = new cm9(2131232050, rtbVar, context);
        cm9Var.e = (byte) 19;
        cm9Var.updateColors();
        this.x = cm9Var;
        cm9Var.setSelected(true);
        cm9Var.setContentDescription(of6.M0(2131754479, null));
        cm9Var.setOnClickListener(new View.OnClickListener(this) {
            public final pk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b = r2;
                pk9 pk9Var = this.b;
                switch (b) {
                    case 0:
                        nk9 nk9Var = pk9Var.F;
                        if (nk9Var != null && (jl0Var = pk9Var.a) != null) {
                            xn9 xn9Var = ((pn9) nk9Var).a;
                            xn9Var.r3(false);
                            xn9Var.p3.U(new un9(xn9Var, jl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        nk9 nk9Var2 = pk9Var.F;
                        if (nk9Var2 != null && (jl0Var2 = pk9Var.a) != null) {
                            xn9 xn9Var2 = ((pn9) nk9Var2).a;
                            xn9Var2.r3(false);
                            xn9Var2.p3.U(new un9(xn9Var2, jl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(cm9Var, sye.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(of6.M0(2131745726, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ol.M(7.0f));
        textView.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final pk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b = r2;
                pk9 pk9Var = this.b;
                switch (b) {
                    case 0:
                        nk9 nk9Var = pk9Var.F;
                        if (nk9Var != null && (jl0Var = pk9Var.a) != null) {
                            xn9 xn9Var = ((pn9) nk9Var).a;
                            xn9Var.r3(false);
                            xn9Var.p3.U(new un9(xn9Var, jl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        nk9 nk9Var2 = pk9Var.F;
                        if (nk9Var2 != null && (jl0Var2 = pk9Var.a) != null) {
                            xn9 xn9Var2 = ((pn9) nk9Var2).a;
                            xn9Var2.r3(false);
                            xn9Var2.p3.U(new un9(xn9Var2, jl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, sye.e(-2, 38, 17));
        int i2 = wtb.Fi;
        int v0 = wtb.v0(i2, rtbVar);
        int v = wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.1f, v0));
        uub.X(textView, i2, rtbVar);
        textView.setBackground(wtb.Z(v, wtb.p1(0.16f, v0), ol.M(19.0f), ol.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        uub.x(this, mutate, i2, rtbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk9.i():void");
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
                    mk9 mk9Var = (mk9) arrayList.get(i10);
                    mk9Var.getClass();
                    int max3 = Math.max(ol.M(34.0f), mk9Var.a.h());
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
                        mk9 mk9Var2 = (mk9) arrayList.get(i20);
                        mk9Var2.getClass();
                        i19 += i21 - Math.max(ol.M(34.0f), mk9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            mk9 mk9Var3 = (mk9) arrayList.get(i22);
                            mk9Var3.getClass();
                            iArr[i22] = Math.max(ol.M(34.0f), mk9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            mk9 mk9Var4 = (mk9) arrayList.get(i23);
                            mk9Var4.getClass();
                            int max4 = i25 - Math.max(ol.M(34.0f), mk9Var4.a.e());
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
                    mk9 mk9Var5 = (mk9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    np9 np9Var = mk9Var5.a;
                    np9Var.e = Math.max(ol.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) mk9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = np9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            mk9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((mk9) arrayList.get(0)).a.c();
            M2 = ol.M(8.0f);
        } else {
            M = ol.M(lka.R0 + 18);
            M2 = ol.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = wtb.Fi;
        rtb rtbVar = this.r;
        int v0 = wtb.v0(i, rtbVar);
        int i2 = wtb.d6;
        int v02 = wtb.v0(i2, rtbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            wtb.F1(background, wtb.v(v02, wtb.p1(0.1f, v0)), false);
            wtb.F1(background, wtb.p1(0.16f, v0), true);
            textView.invalidate();
            y87 y87Var = this.I;
            removeCallbacks(y87Var);
            postDelayed(y87Var, 100L);
            try {
                if (getBackground() instanceof dm9) {
                    ((dm9) getBackground()).a(wtb.v0(i2, rtbVar));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
