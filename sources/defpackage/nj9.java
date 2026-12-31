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
public final class nj9 extends gj9 implements tue {
    public final ArrayList H;
    public lj9 I;
    public int J;
    public int K;
    public final js6 L;
    public final int n;
    public final wue r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final vk9 x;
    public final TextView y;

    public nj9(int i, wue wueVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new js6(this, (byte) 22);
        this.n = i;
        this.r = wueVar;
        g(pm.M(16.0f), pm.M(4.0f), pm.M(16.0f), pm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, g2i.e(-1, -1, 23));
        vk9 vk9Var = new vk9(2131232057, wueVar, context);
        vk9Var.e = (byte) 19;
        vk9Var.updateColors();
        this.x = vk9Var;
        vk9Var.setSelected(true);
        vk9Var.setContentDescription(rf6.M0(2131754479, null));
        vk9Var.setOnClickListener(new View.OnClickListener(this) {
            public final nj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hm0 hm0Var;
                hm0 hm0Var2;
                byte b = r2;
                nj9 nj9Var = this.b;
                switch (b) {
                    case 0:
                        lj9 lj9Var = nj9Var.I;
                        if (lj9Var != null && (hm0Var = nj9Var.a) != null) {
                            om9 om9Var = ((gm9) lj9Var).a;
                            om9Var.t3(false);
                            om9Var.s3.f0(new lm9(om9Var, hm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        lj9 lj9Var2 = nj9Var.I;
                        if (lj9Var2 != null && (hm0Var2 = nj9Var.a) != null) {
                            om9 om9Var2 = ((gm9) lj9Var2).a;
                            om9Var2.t3(false);
                            om9Var2.s3.f0(new lm9(om9Var2, hm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(vk9Var, g2i.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(rf6.M0(2131745540, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(pm.M(7.0f));
        textView.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final nj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hm0 hm0Var;
                hm0 hm0Var2;
                byte b = r2;
                nj9 nj9Var = this.b;
                switch (b) {
                    case 0:
                        lj9 lj9Var = nj9Var.I;
                        if (lj9Var != null && (hm0Var = nj9Var.a) != null) {
                            om9 om9Var = ((gm9) lj9Var).a;
                            om9Var.t3(false);
                            om9Var.s3.f0(new lm9(om9Var, hm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        lj9 lj9Var2 = nj9Var.I;
                        if (lj9Var2 != null && (hm0Var2 = nj9Var.a) != null) {
                            om9 om9Var2 = ((gm9) lj9Var2).a;
                            om9Var2.t3(false);
                            om9Var2.s3.f0(new lm9(om9Var2, hm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, g2i.e(-2, 38, 17));
        int i2 = ave.xi;
        int u0 = ave.u0(i2, wueVar);
        int s = ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.1f, u0));
        bwe.X(textView, i2, wueVar);
        textView.setBackground(ave.X(s, ave.q1(0.16f, u0), pm.M(19.0f), pm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232057).mutate();
        bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(ave.X5));
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj9.j():void");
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
            i3 = pm.M(45.0f);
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
                int max2 = Math.max(0, max - (pm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    kj9 kj9Var = (kj9) arrayList.get(i10);
                    kj9Var.getClass();
                    int max3 = Math.max(pm.M(34.0f), kj9Var.a.h());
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
                        kj9 kj9Var2 = (kj9) arrayList.get(i20);
                        kj9Var2.getClass();
                        i19 += i21 - Math.max(pm.M(34.0f), kj9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            kj9 kj9Var3 = (kj9) arrayList.get(i22);
                            kj9Var3.getClass();
                            iArr[i22] = Math.max(pm.M(34.0f), kj9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            kj9 kj9Var4 = (kj9) arrayList.get(i23);
                            kj9Var4.getClass();
                            int max4 = i25 - Math.max(pm.M(34.0f), kj9Var4.a.e());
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
                    kj9 kj9Var5 = (kj9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    co9 co9Var = kj9Var5.a;
                    co9Var.e = Math.max(pm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) kj9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = co9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            kj9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((kj9) arrayList.get(0)).a.c();
            M2 = pm.M(8.0f);
        } else {
            M = pm.M(oia.S0 + 18);
            M2 = pm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = ave.xi;
        wue wueVar = this.r;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.X5;
        int u02 = ave.u0(i2, wueVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            ave.G1(background, ave.s(u02, ave.q1(0.1f, u0)), false);
            ave.G1(background, ave.q1(0.16f, u0), true);
            textView.invalidate();
            js6 js6Var = this.L;
            removeCallbacks(js6Var);
            postDelayed(js6Var, 100L);
            try {
                if (getBackground() instanceof wk9) {
                    ((wk9) getBackground()).a(ave.u0(i2, wueVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
