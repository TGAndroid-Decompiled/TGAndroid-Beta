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
public final class hm9 extends bm9 implements kvb {
    public final ArrayList E;
    public fm9 F;
    public int G;
    public int H;
    public final q97 I;
    public final int n;
    public final nvb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final un9 x;
    public final TextView y;

    public hm9(int i, nvb nvbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new q97(this, (byte) 19);
        this.n = i;
        this.r = nvbVar;
        f(ul.M(16.0f), ul.M(4.0f), ul.M(16.0f), ul.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, n0f.e(-1, -1, 23));
        un9 un9Var = new un9(2131232050, nvbVar, context);
        un9Var.e = (byte) 19;
        un9Var.updateColors();
        this.x = un9Var;
        un9Var.setSelected(true);
        un9Var.setContentDescription(fg6.M0(2131754479, null));
        un9Var.setOnClickListener(new View.OnClickListener(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ql0 ql0Var;
                ql0 ql0Var2;
                byte b = r2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        fm9 fm9Var = hm9Var.F;
                        if (fm9Var != null && (ql0Var = hm9Var.a) != null) {
                            op9 op9Var = ((gp9) fm9Var).a;
                            op9Var.r3(false);
                            op9Var.q3.L(new lp9(op9Var, ql0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        fm9 fm9Var2 = hm9Var.F;
                        if (fm9Var2 != null && (ql0Var2 = hm9Var.a) != null) {
                            op9 op9Var2 = ((gp9) fm9Var2).a;
                            op9Var2.r3(false);
                            op9Var2.q3.L(new lp9(op9Var2, ql0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(un9Var, n0f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(fg6.M0(2131745684, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ul.M(7.0f));
        textView.setPadding(ul.M(15.0f), 0, ul.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ql0 ql0Var;
                ql0 ql0Var2;
                byte b = r2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        fm9 fm9Var = hm9Var.F;
                        if (fm9Var != null && (ql0Var = hm9Var.a) != null) {
                            op9 op9Var = ((gp9) fm9Var).a;
                            op9Var.r3(false);
                            op9Var.q3.L(new lp9(op9Var, ql0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        fm9 fm9Var2 = hm9Var.F;
                        if (fm9Var2 != null && (ql0Var2 = hm9Var.a) != null) {
                            op9 op9Var2 = ((gp9) fm9Var2).a;
                            op9Var2.r3(false);
                            op9Var2.q3.L(new lp9(op9Var2, ql0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, n0f.e(-2, 38, 17));
        int i2 = svb.Di;
        int w0 = svb.w0(i2, nvbVar);
        int v = svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.1f, w0));
        qwb.X(textView, i2, nvbVar);
        textView.setBackground(svb.Z(v, svb.r1(0.16f, w0), ul.M(19.0f), ul.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm9.i():void");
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
            i3 = ul.M(45.0f);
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
                int max2 = Math.max(0, max - (ul.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    em9 em9Var = (em9) arrayList.get(i10);
                    em9Var.getClass();
                    int max3 = Math.max(ul.M(34.0f), em9Var.a.h());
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
                        em9 em9Var2 = (em9) arrayList.get(i20);
                        em9Var2.getClass();
                        i19 += i21 - Math.max(ul.M(34.0f), em9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            em9 em9Var3 = (em9) arrayList.get(i22);
                            em9Var3.getClass();
                            iArr[i22] = Math.max(ul.M(34.0f), em9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            em9 em9Var4 = (em9) arrayList.get(i23);
                            em9Var4.getClass();
                            int max4 = i25 - Math.max(ul.M(34.0f), em9Var4.a.e());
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
                    em9 em9Var5 = (em9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    dr9 dr9Var = em9Var5.a;
                    dr9Var.e = Math.max(ul.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) em9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = dr9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            em9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((em9) arrayList.get(0)).a.c();
            M2 = ul.M(8.0f);
        } else {
            M = ul.M(fma.R0 + 18);
            M2 = ul.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = svb.Di;
        nvb nvbVar = this.r;
        int w0 = svb.w0(i, nvbVar);
        int i2 = svb.d6;
        int w02 = svb.w0(i2, nvbVar);
        if (w0 != this.G || w02 != this.H) {
            this.G = w0;
            this.H = w02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            svb.H1(background, svb.v(w02, svb.r1(0.1f, w0)), false);
            svb.H1(background, svb.r1(0.16f, w0), true);
            textView.invalidate();
            q97 q97Var = this.I;
            removeCallbacks(q97Var);
            postDelayed(q97Var, 100L);
            try {
                if (getBackground() instanceof vn9) {
                    ((vn9) getBackground()).a(svb.w0(i2, nvbVar));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
