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
public final class sm9 extends mm9 implements bwb {
    public final ArrayList E;
    public qm9 F;
    public int G;
    public int H;
    public final ic7 I;
    public final int n;
    public final ewb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final go9 x;
    public final TextView y;

    public sm9(int i, ewb ewbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new ic7(this, (byte) 18);
        this.n = i;
        this.r = ewbVar;
        f(am.M(16.0f), am.M(4.0f), am.M(16.0f), am.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, b1f.e(-1, -1, 23));
        go9 go9Var = new go9(2131232052, ewbVar, context);
        go9Var.e = (byte) 19;
        go9Var.updateColors();
        this.x = go9Var;
        go9Var.setSelected(true);
        go9Var.setContentDescription(jh6.M0(2131754479, null));
        go9Var.setOnClickListener(new View.OnClickListener(this) {
            public final sm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                sm9 sm9Var = this.b;
                switch (b) {
                    case 0:
                        qm9 qm9Var = sm9Var.F;
                        if (qm9Var != null && (wl0Var = sm9Var.a) != null) {
                            cq9 cq9Var = ((up9) qm9Var).a;
                            cq9Var.r3(false);
                            cq9Var.q3.R(new zp9(cq9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        qm9 qm9Var2 = sm9Var.F;
                        if (qm9Var2 != null && (wl0Var2 = sm9Var.a) != null) {
                            cq9 cq9Var2 = ((up9) qm9Var2).a;
                            cq9Var2.r3(false);
                            cq9Var2.q3.R(new zp9(cq9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(go9Var, b1f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(jh6.M0(2131745667, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(am.M(7.0f));
        textView.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final sm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b = r2;
                sm9 sm9Var = this.b;
                switch (b) {
                    case 0:
                        qm9 qm9Var = sm9Var.F;
                        if (qm9Var != null && (wl0Var = sm9Var.a) != null) {
                            cq9 cq9Var = ((up9) qm9Var).a;
                            cq9Var.r3(false);
                            cq9Var.q3.R(new zp9(cq9Var, wl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        qm9 qm9Var2 = sm9Var.F;
                        if (qm9Var2 != null && (wl0Var2 = sm9Var.a) != null) {
                            cq9 cq9Var2 = ((up9) qm9Var2).a;
                            cq9Var2.r3(false);
                            cq9Var2.q3.R(new zp9(cq9Var2, wl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, b1f.e(-2, 38, 17));
        int i2 = jwb.Di;
        int w0 = jwb.w0(i2, ewbVar);
        int v = jwb.v(jwb.w0(jwb.d6, ewbVar), jwb.r1(0.1f, w0));
        hxb.X(textView, i2, ewbVar);
        textView.setBackground(jwb.Z(v, jwb.r1(0.16f, w0), am.M(19.0f), am.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232052).mutate();
        hxb.x(this, mutate, i2, ewbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm9.i():void");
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
            i3 = am.M(45.0f);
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
                int max2 = Math.max(0, max - (am.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    pm9 pm9Var = (pm9) arrayList.get(i10);
                    pm9Var.getClass();
                    int max3 = Math.max(am.M(34.0f), pm9Var.a.h());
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
                        pm9 pm9Var2 = (pm9) arrayList.get(i20);
                        pm9Var2.getClass();
                        i19 += i21 - Math.max(am.M(34.0f), pm9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            pm9 pm9Var3 = (pm9) arrayList.get(i22);
                            pm9Var3.getClass();
                            iArr[i22] = Math.max(am.M(34.0f), pm9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            pm9 pm9Var4 = (pm9) arrayList.get(i23);
                            pm9Var4.getClass();
                            int max4 = i25 - Math.max(am.M(34.0f), pm9Var4.a.e());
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
                    pm9 pm9Var5 = (pm9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    rr9 rr9Var = pm9Var5.a;
                    rr9Var.e = Math.max(am.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pm9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = rr9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            pm9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((pm9) arrayList.get(0)).a.c();
            M2 = am.M(8.0f);
        } else {
            M = am.M(uma.R0 + 18);
            M2 = am.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = jwb.Di;
        ewb ewbVar = this.r;
        int w0 = jwb.w0(i, ewbVar);
        int i2 = jwb.d6;
        int w02 = jwb.w0(i2, ewbVar);
        if (w0 != this.G || w02 != this.H) {
            this.G = w0;
            this.H = w02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            jwb.H1(background, jwb.v(w02, jwb.r1(0.1f, w0)), false);
            jwb.H1(background, jwb.r1(0.16f, w0), true);
            textView.invalidate();
            ic7 ic7Var = this.I;
            removeCallbacks(ic7Var);
            postDelayed(ic7Var, 100L);
            try {
                if (getBackground() instanceof ho9) {
                    ((ho9) getBackground()).a(jwb.w0(i2, ewbVar));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
