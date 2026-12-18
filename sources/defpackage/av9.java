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
public final class av9 extends uu9 implements c6c {
    public final ArrayList H;
    public yu9 I;
    public int J;
    public int K;
    public final zi7 L;
    public final int n;
    public final f6c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final pw9 x;
    public final TextView y;

    public av9(int i, f6c f6cVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new zi7(this, (byte) 18);
        this.n = i;
        this.r = f6cVar;
        f(cm.M(16.0f), cm.M(4.0f), cm.M(16.0f), cm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, zdf.e(-1, -1, 23));
        pw9 pw9Var = new pw9(2131232056, f6cVar, context);
        pw9Var.e = (byte) 19;
        pw9Var.updateColors();
        this.x = pw9Var;
        pw9Var.setSelected(true);
        pw9Var.setContentDescription(on6.M0(2131754479, null));
        pw9Var.setOnClickListener(new View.OnClickListener(this) {
            public final av9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mm0 mm0Var;
                mm0 mm0Var2;
                byte b = r2;
                av9 av9Var = this.b;
                switch (b) {
                    case 0:
                        yu9 yu9Var = av9Var.I;
                        if (yu9Var != null && (mm0Var = av9Var.a) != null) {
                            ky9 ky9Var = ((cy9) yu9Var).a;
                            ky9Var.r3(false);
                            ky9Var.t3.S(new hy9(ky9Var, mm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        yu9 yu9Var2 = av9Var.I;
                        if (yu9Var2 != null && (mm0Var2 = av9Var.a) != null) {
                            ky9 ky9Var2 = ((cy9) yu9Var2).a;
                            ky9Var2.r3(false);
                            ky9Var2.t3.S(new hy9(ky9Var2, mm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(pw9Var, zdf.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(on6.M0(2131745615, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cm.M(7.0f));
        textView.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final av9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mm0 mm0Var;
                mm0 mm0Var2;
                byte b = r2;
                av9 av9Var = this.b;
                switch (b) {
                    case 0:
                        yu9 yu9Var = av9Var.I;
                        if (yu9Var != null && (mm0Var = av9Var.a) != null) {
                            ky9 ky9Var = ((cy9) yu9Var).a;
                            ky9Var.r3(false);
                            ky9Var.t3.S(new hy9(ky9Var, mm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        yu9 yu9Var2 = av9Var.I;
                        if (yu9Var2 != null && (mm0Var2 = av9Var.a) != null) {
                            ky9 ky9Var2 = ((cy9) yu9Var2).a;
                            ky9Var2.r3(false);
                            ky9Var2.t3.S(new hy9(ky9Var2, mm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, zdf.e(-2, 38, 17));
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, f6cVar);
        int s = j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.1f, u0));
        m7c.X(textView, i2, f6cVar);
        textView.setBackground(j6c.W(s, j6c.p1(0.16f, u0), cm.M(19.0f), cm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232056).mutate();
        m7c.x(this, mutate, i2, f6cVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av9.h():void");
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
            i3 = cm.M(45.0f);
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
                int max2 = Math.max(0, max - (cm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    xu9 xu9Var = (xu9) arrayList.get(i10);
                    xu9Var.getClass();
                    int max3 = Math.max(cm.M(34.0f), xu9Var.a.h());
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
                        xu9 xu9Var2 = (xu9) arrayList.get(i20);
                        xu9Var2.getClass();
                        i19 += i21 - Math.max(cm.M(34.0f), xu9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            xu9 xu9Var3 = (xu9) arrayList.get(i22);
                            xu9Var3.getClass();
                            iArr[i22] = Math.max(cm.M(34.0f), xu9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            xu9 xu9Var4 = (xu9) arrayList.get(i23);
                            xu9Var4.getClass();
                            int max4 = i25 - Math.max(cm.M(34.0f), xu9Var4.a.e());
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
                    xu9 xu9Var5 = (xu9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    zz9 zz9Var = xu9Var5.a;
                    zz9Var.e = Math.max(cm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) xu9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = zz9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            xu9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((xu9) arrayList.get(0)).a.c();
            M2 = cm.M(8.0f);
        } else {
            M = cm.M(hwa.S0 + 18);
            M2 = cm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = j6c.xi;
        f6c f6cVar = this.r;
        int u0 = j6c.u0(i, f6cVar);
        int i2 = j6c.X5;
        int u02 = j6c.u0(i2, f6cVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            j6c.F1(background, j6c.s(u02, j6c.p1(0.1f, u0)), false);
            j6c.F1(background, j6c.p1(0.16f, u0), true);
            textView.invalidate();
            zi7 zi7Var = this.L;
            removeCallbacks(zi7Var);
            postDelayed(zi7Var, 100L);
            try {
                if (getBackground() instanceof qw9) {
                    ((qw9) getBackground()).a(j6c.u0(i2, f6cVar));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
