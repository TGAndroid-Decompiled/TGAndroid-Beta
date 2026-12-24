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
public final class sw9 extends mw9 implements e8c {
    public final ArrayList H;
    public qw9 I;
    public int J;
    public int K;
    public final kk7 L;
    public final int n;
    public final h8c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final gy9 x;
    public final TextView y;

    public sw9(int i, h8c h8cVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new kk7(this, (byte) 18);
        this.n = i;
        this.r = h8cVar;
        f(cn.M(16.0f), cn.M(4.0f), cn.M(16.0f), cn.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, mgf.e(-1, -1, 23));
        gy9 gy9Var = new gy9(2131232057, h8cVar, context);
        gy9Var.e = (byte) 19;
        gy9Var.updateColors();
        this.x = gy9Var;
        gy9Var.setSelected(true);
        gy9Var.setContentDescription(xo6.M0(2131754479, null));
        gy9Var.setOnClickListener(new View.OnClickListener(this) {
            public final sw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nn0 nn0Var;
                nn0 nn0Var2;
                byte b = r2;
                sw9 sw9Var = this.b;
                switch (b) {
                    case 0:
                        qw9 qw9Var = sw9Var.I;
                        if (qw9Var != null && (nn0Var = sw9Var.a) != null) {
                            b0a b0aVar = ((tz9) qw9Var).a;
                            b0aVar.s3(false);
                            b0aVar.s3.Z(new yz9(b0aVar, nn0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        qw9 qw9Var2 = sw9Var.I;
                        if (qw9Var2 != null && (nn0Var2 = sw9Var.a) != null) {
                            b0a b0aVar2 = ((tz9) qw9Var2).a;
                            b0aVar2.s3(false);
                            b0aVar2.s3.Z(new yz9(b0aVar2, nn0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(gy9Var, mgf.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(xo6.M0(2131745570, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cn.M(7.0f));
        textView.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final sw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nn0 nn0Var;
                nn0 nn0Var2;
                byte b = r2;
                sw9 sw9Var = this.b;
                switch (b) {
                    case 0:
                        qw9 qw9Var = sw9Var.I;
                        if (qw9Var != null && (nn0Var = sw9Var.a) != null) {
                            b0a b0aVar = ((tz9) qw9Var).a;
                            b0aVar.s3(false);
                            b0aVar.s3.Z(new yz9(b0aVar, nn0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        qw9 qw9Var2 = sw9Var.I;
                        if (qw9Var2 != null && (nn0Var2 = sw9Var.a) != null) {
                            b0a b0aVar2 = ((tz9) qw9Var2).a;
                            b0aVar2.s3(false);
                            b0aVar2.s3.Z(new yz9(b0aVar2, nn0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, mgf.e(-2, 38, 17));
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, h8cVar);
        int s = l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.1f, u0));
        n9c.X(textView, i2, h8cVar);
        textView.setBackground(l8c.X(s, l8c.q1(0.16f, u0), cn.M(19.0f), cn.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232057).mutate();
        n9c.x(this, mutate, i2, h8cVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw9.j():void");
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
            i3 = cn.M(45.0f);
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
                int max2 = Math.max(0, max - (cn.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    pw9 pw9Var = (pw9) arrayList.get(i10);
                    pw9Var.getClass();
                    int max3 = Math.max(cn.M(34.0f), pw9Var.a.h());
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
                        pw9 pw9Var2 = (pw9) arrayList.get(i20);
                        pw9Var2.getClass();
                        i19 += i21 - Math.max(cn.M(34.0f), pw9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            pw9 pw9Var3 = (pw9) arrayList.get(i22);
                            pw9Var3.getClass();
                            iArr[i22] = Math.max(cn.M(34.0f), pw9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            pw9 pw9Var4 = (pw9) arrayList.get(i23);
                            pw9Var4.getClass();
                            int max4 = i25 - Math.max(cn.M(34.0f), pw9Var4.a.e());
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
                    pw9 pw9Var5 = (pw9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    q1a q1aVar = pw9Var5.a;
                    q1aVar.e = Math.max(cn.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pw9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = q1aVar.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            pw9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((pw9) arrayList.get(0)).a.c();
            M2 = cn.M(8.0f);
        } else {
            M = cn.M(yxa.S0 + 18);
            M2 = cn.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = l8c.xi;
        h8c h8cVar = this.r;
        int u0 = l8c.u0(i, h8cVar);
        int i2 = l8c.X5;
        int u02 = l8c.u0(i2, h8cVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            l8c.G1(background, l8c.s(u02, l8c.q1(0.1f, u0)), false);
            l8c.G1(background, l8c.q1(0.16f, u0), true);
            textView.invalidate();
            kk7 kk7Var = this.L;
            removeCallbacks(kk7Var);
            postDelayed(kk7Var, 100L);
            try {
                if (getBackground() instanceof iy9) {
                    ((iy9) getBackground()).a(l8c.u0(i2, h8cVar));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
