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
public final class ph9 extends jh9 implements hqb {
    public final ArrayList E;
    public nh9 F;
    public int G;
    public int H;
    public final uj7 I;
    public final int n;
    public final kqb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final cj9 x;
    public final TextView y;

    public ph9(int i, kqb kqbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new uj7(this, (byte) 17);
        this.n = i;
        this.r = kqbVar;
        f(gl.M(16.0f), gl.M(4.0f), gl.M(16.0f), gl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, que.e(-1, -1, 23));
        cj9 cj9Var = new cj9(2131232050, kqbVar, context);
        cj9Var.e = (byte) 19;
        cj9Var.updateColors();
        this.x = cj9Var;
        cj9Var.setSelected(true);
        cj9Var.setContentDescription(sc6.M0(2131754479, null));
        cj9Var.setOnClickListener(new View.OnClickListener(this) {
            public final ph9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b = r2;
                ph9 ph9Var = this.b;
                switch (b) {
                    case 0:
                        nh9 nh9Var = ph9Var.F;
                        if (nh9Var != null && (mk0Var = ph9Var.a) != null) {
                            xk9 xk9Var = ((pk9) nh9Var).a;
                            xk9Var.n3(false);
                            xk9Var.p3.S(new uk9(xk9Var, mk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        nh9 nh9Var2 = ph9Var.F;
                        if (nh9Var2 != null && (mk0Var2 = ph9Var.a) != null) {
                            xk9 xk9Var2 = ((pk9) nh9Var2).a;
                            xk9Var2.n3(false);
                            xk9Var2.p3.S(new uk9(xk9Var2, mk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(cj9Var, que.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(sc6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(gl.M(7.0f));
        textView.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ph9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b = r2;
                ph9 ph9Var = this.b;
                switch (b) {
                    case 0:
                        nh9 nh9Var = ph9Var.F;
                        if (nh9Var != null && (mk0Var = ph9Var.a) != null) {
                            xk9 xk9Var = ((pk9) nh9Var).a;
                            xk9Var.n3(false);
                            xk9Var.p3.S(new uk9(xk9Var, mk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        nh9 nh9Var2 = ph9Var.F;
                        if (nh9Var2 != null && (mk0Var2 = ph9Var.a) != null) {
                            xk9 xk9Var2 = ((pk9) nh9Var2).a;
                            xk9Var2.n3(false);
                            xk9Var2.p3.S(new uk9(xk9Var2, mk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, que.e(-2, 38, 17));
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, kqbVar);
        int v = pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.1f, v0));
        nrb.X(textView, i2, kqbVar);
        textView.setBackground(pqb.Z(v, pqb.p1(0.16f, v0), gl.M(19.0f), gl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        nrb.x(this, mutate, i2, kqbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph9.h():void");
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
            i3 = gl.M(45.0f);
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
                int max2 = Math.max(0, max - (gl.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    mh9 mh9Var = (mh9) arrayList.get(i10);
                    mh9Var.getClass();
                    int max3 = Math.max(gl.M(34.0f), mh9Var.a.h());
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
                        mh9 mh9Var2 = (mh9) arrayList.get(i20);
                        mh9Var2.getClass();
                        i19 += i21 - Math.max(gl.M(34.0f), mh9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            mh9 mh9Var3 = (mh9) arrayList.get(i22);
                            mh9Var3.getClass();
                            iArr[i22] = Math.max(gl.M(34.0f), mh9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            mh9 mh9Var4 = (mh9) arrayList.get(i23);
                            mh9Var4.getClass();
                            int max4 = i25 - Math.max(gl.M(34.0f), mh9Var4.a.e());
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
                    mh9 mh9Var5 = (mh9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    mm9 mm9Var = mh9Var5.a;
                    mm9Var.e = Math.max(gl.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) mh9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = mm9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            mh9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((mh9) arrayList.get(0)).a.c();
            M2 = gl.M(8.0f);
        } else {
            M = gl.M(kha.S0 + 18);
            M2 = gl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = pqb.Fi;
        kqb kqbVar = this.r;
        int v0 = pqb.v0(i, kqbVar);
        int i2 = pqb.d6;
        int v02 = pqb.v0(i2, kqbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            pqb.F1(background, pqb.v(v02, pqb.p1(0.1f, v0)), false);
            pqb.F1(background, pqb.p1(0.16f, v0), true);
            textView.invalidate();
            uj7 uj7Var = this.I;
            removeCallbacks(uj7Var);
            postDelayed(uj7Var, 100L);
            try {
                if (getBackground() instanceof dj9) {
                    ((dj9) getBackground()).a(pqb.v0(i2, kqbVar));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
