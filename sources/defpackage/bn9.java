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
public final class bn9 extends vm9 implements fwb {
    public final ArrayList E;
    public zm9 F;
    public int G;
    public int H;
    public final va7 I;
    public final int n;
    public final iwb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final oo9 x;
    public final TextView y;

    public bn9(int i, iwb iwbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new va7(this, (byte) 19);
        this.n = i;
        this.r = iwbVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, k1f.e(-1, -1, 23));
        oo9 oo9Var = new oo9(2131232052, iwbVar, context);
        oo9Var.e = (byte) 19;
        oo9Var.updateColors();
        this.x = oo9Var;
        oo9Var.setSelected(true);
        oo9Var.setContentDescription(kh6.M0(2131754479, null));
        oo9Var.setOnClickListener(new View.OnClickListener(this) {
            public final bn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b = r2;
                bn9 bn9Var = this.b;
                switch (b) {
                    case 0:
                        zm9 zm9Var = bn9Var.F;
                        if (zm9Var != null && (vl0Var = bn9Var.a) != null) {
                            jq9 jq9Var = ((bq9) zm9Var).a;
                            jq9Var.r3(false);
                            jq9Var.q3.H(new gq9(jq9Var, vl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        zm9 zm9Var2 = bn9Var.F;
                        if (zm9Var2 != null && (vl0Var2 = bn9Var.a) != null) {
                            jq9 jq9Var2 = ((bq9) zm9Var2).a;
                            jq9Var2.r3(false);
                            jq9Var2.q3.H(new gq9(jq9Var2, vl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(oo9Var, k1f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(kh6.M0(2131745675, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final bn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b = r2;
                bn9 bn9Var = this.b;
                switch (b) {
                    case 0:
                        zm9 zm9Var = bn9Var.F;
                        if (zm9Var != null && (vl0Var = bn9Var.a) != null) {
                            jq9 jq9Var = ((bq9) zm9Var).a;
                            jq9Var.r3(false);
                            jq9Var.q3.H(new gq9(jq9Var, vl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        zm9 zm9Var2 = bn9Var.F;
                        if (zm9Var2 != null && (vl0Var2 = bn9Var.a) != null) {
                            jq9 jq9Var2 = ((bq9) zm9Var2).a;
                            jq9Var2.r3(false);
                            jq9Var2.q3.H(new gq9(jq9Var2, vl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, k1f.e(-2, 38, 17));
        int i2 = nwb.Di;
        int w0 = nwb.w0(i2, iwbVar);
        int v = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.1f, w0));
        lxb.X(textView, i2, iwbVar);
        textView.setBackground(nwb.Z(v, nwb.r1(0.16f, w0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232052).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn9.i():void");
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
                    ym9 ym9Var = (ym9) arrayList.get(i10);
                    ym9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), ym9Var.a.i());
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
                        ym9 ym9Var2 = (ym9) arrayList.get(i20);
                        ym9Var2.getClass();
                        i19 += i21 - Math.max(bm.M(34.0f), ym9Var2.a.f());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            ym9 ym9Var3 = (ym9) arrayList.get(i22);
                            ym9Var3.getClass();
                            iArr[i22] = Math.max(bm.M(34.0f), ym9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            ym9 ym9Var4 = (ym9) arrayList.get(i23);
                            ym9Var4.getClass();
                            int max4 = i25 - Math.max(bm.M(34.0f), ym9Var4.a.f());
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
                    ym9 ym9Var5 = (ym9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    yr9 yr9Var = ym9Var5.a;
                    yr9Var.e = Math.max(bm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ym9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = yr9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            ym9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((ym9) arrayList.get(0)).a.d();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(bna.R0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = nwb.Di;
        iwb iwbVar = this.r;
        int w0 = nwb.w0(i, iwbVar);
        int i2 = nwb.d6;
        int w02 = nwb.w0(i2, iwbVar);
        if (w0 != this.G || w02 != this.H) {
            this.G = w0;
            this.H = w02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            nwb.H1(background, nwb.v(w02, nwb.r1(0.1f, w0)), false);
            nwb.H1(background, nwb.r1(0.16f, w0), true);
            textView.invalidate();
            va7 va7Var = this.I;
            removeCallbacks(va7Var);
            postDelayed(va7Var, 100L);
            try {
                if (getBackground() instanceof po9) {
                    ((po9) getBackground()).a(nwb.w0(i2, iwbVar));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
