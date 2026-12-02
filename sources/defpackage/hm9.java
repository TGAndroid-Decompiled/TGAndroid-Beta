package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class hm9 extends e implements as7 {
    public o3c A0;
    public r44 B0;
    public boolean C0;
    public boolean D0;
    public RectF E;
    public int E0;
    public boolean F;
    public int F0;
    public final int[] G;
    public int G0;
    public int[] H;
    public boolean H0;
    public int[] I;
    public ul9 I0;
    public float J;
    public int J0;
    public bw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public vl9 O0;
    public bm9 P;
    public ta7 P0;
    public yn9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public nl9 S0;
    public FrameLayout T;
    public int T0;
    public ImageView U;
    public int U0;
    public LinearLayout V;
    public int V0;
    public ImageView W;
    public boolean W0;
    public ImageView X;
    public int X0;
    public FrameLayout Y;
    public int Y0;
    public FrameLayout Z;
    public int Z0;
    public final Editable a;
    public FrameLayout a0;
    public boolean a1;
    public final TL_iv.RichMessage b;
    public LinearLayout b0;
    public int c;
    public j02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public ac4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public lub i0;
    public LinearLayout j0;
    public cm9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public dm9 q0;
    public t87 r;
    public dm9 r0;
    public ob2 s;
    public dm9 s0;
    public dm9 t0;
    public dm9 u0;
    public dm9 v0;
    public ns1 w;
    public FrameLayout w0;
    public final Rect x;
    public o79 x0;
    public gm0 y;
    public cy5 y0;
    public bk3 z0;

    public hm9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new ql9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return pf6.M0(2131754864, null);
                    }
                    return pf6.M0(2131754859, null);
                }
                return pf6.M0(2131754850, null);
            }
            return pf6.M0(2131754855, null);
        }
        return pf6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return pf6.M0(2131753656, null);
        }
        if (i == 2) {
            return pf6.M0(2131748833, null);
        }
        if (i == 16) {
            return pf6.M0(2131743530, null);
        }
        if (i == 8) {
            return pf6.M0(2131744076, null);
        }
        if (i == 256) {
            return pf6.M0(2131744905, null);
        }
        if (i == 4) {
            return pf6.M0(2131748093, null);
        }
        if (i == 65536) {
            return pf6.M0(2131749049, null);
        }
        if (i == 16384) {
            return pf6.M0(2131744064, null);
        }
        if (i != 32768) {
            return null;
        }
        return pf6.M0(2131743966, null);
    }

    public static void r0(stb stbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final ky0 h = dn9.h(1, stbVar, context, false);
        LinearLayout j = dn9.j(context, 1);
        h.N = j;
        ImageView k = jg4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = ol.M(80.0f);
        int i = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        k.setBackground(K);
        vub.j(k, K, M2, null, stbVar);
        j.addView(k, tye.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        TextView m = op8.m(j, textView, tye.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(ol.T2(pf6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        vub.X(m, i2, stbVar);
        j.addView(m, tye.t(-1, -2, 49, 25, 11, 25, 0));
        a61 i3 = utb.i(24, stbVar, context, true);
        i3.setText(pf6.M0(2131754028, null));
        j.addView(i3, tye.t(-1, 48, 49, 14, 31, 14, 0));
        a61 i4 = utb.i(24, stbVar, context, false);
        i4.setText(pf6.M0(2131754029, null));
        j.addView(i4, tye.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                ky0 ky0Var = h;
                switch (b) {
                    case 0:
                        ky0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        ky0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable;
                ky0 ky0Var = h;
                switch (b) {
                    case 0:
                        ky0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        ky0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        ob2 ob2Var = this.s;
        int[] iArr = this.G;
        ob2Var.getLocationInWindow(iArr);
        if (this.E == null) {
            this.E = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.E = rectF;
        rectF.offset(iArr[0], iArr[1]);
        int[] iArr2 = this.H;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.H = iArr2;
        }
        this.w.getLocationInWindow(iArr2);
        int[] iArr3 = this.I;
        if (iArr3 == null) {
            iArr3 = new int[2];
            this.I = iArr3;
        }
        iArr3[0] = this.Q.getPaddingLeft();
        this.I[1] = this.Q.getPaddingTop();
        int[] iArr4 = this.I;
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - ol.M(16.0f)));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm9.B0():void");
    }

    public final void C0(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float M;
        int i3;
        float f4;
        float f5;
        float f6;
        float M2;
        float f7;
        float f8;
        float f9;
        float f10;
        float M3;
        float f11;
        float f12;
        float f13;
        float M4;
        float f14;
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        int i4 = 0;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = this.b0.animate();
            if (this.L0 == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (this.L0 == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (this.L0 == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (this.L0 == 0) {
                M3 = 0.0f;
            } else {
                M3 = ol.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new ql9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            ViewPropertyAnimator animate2 = this.i0.animate();
            if (this.L0 == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (this.L0 == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (this.L0 == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (this.L0 == 1) {
                M4 = 0.0f;
            } else {
                M4 = ol.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(j63Var).withEndAction(new ql9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            ViewPropertyAnimator animate3 = this.w0.animate();
            if (this.L0 == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (this.L0 == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (this.L0 == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(j63Var).withEndAction(new ql9(this, (byte) 3)).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        LinearLayout linearLayout2 = this.b0;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout2.setAlpha(f);
        LinearLayout linearLayout3 = this.b0;
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout3.setScaleX(f2);
        LinearLayout linearLayout4 = this.b0;
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout4.setScaleY(f3);
        LinearLayout linearLayout5 = this.b0;
        if (i == 0) {
            M = 0.0f;
        } else {
            M = ol.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        lub lubVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        lubVar.setVisibility(i3);
        lub lubVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        lubVar2.setAlpha(f4);
        lub lubVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        lubVar3.setScaleX(f5);
        lub lubVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        lubVar4.setScaleY(f6);
        lub lubVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = ol.M(30.0f);
        }
        lubVar5.setTranslationY(M2);
        FrameLayout frameLayout = this.w0;
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        FrameLayout frameLayout2 = this.w0;
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout2.setAlpha(f15);
        FrameLayout frameLayout3 = this.w0;
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout3.setScaleX(f7);
        FrameLayout frameLayout4 = this.w0;
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout4.setScaleY(f16);
    }

    public final void D0() {
        boolean z;
        boolean z2;
        boolean g;
        boolean z3;
        boolean h;
        boolean z4;
        int max;
        int max2;
        boolean z5;
        boolean z6;
        boolean z7;
        nl9 nl9Var;
        int max3;
        boolean z8;
        boolean z9;
        zrb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            dm9 dm9Var = this.v0;
            boolean z10 = false;
            if (dm9Var != null) {
                yn9 yn9Var = this.Q;
                int[] K4 = yn9Var.K4();
                if (K4 != null && yn9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                dm9Var.setSelected(z9);
            }
            boolean O3 = this.Q.O3();
            yn9 yn9Var2 = this.Q;
            if (O3) {
                zrb textSelectionHelper2 = yn9Var2.getTextSelectionHelper();
                int i = textSelectionHelper2.p0;
                int i2 = textSelectionHelper2.q0;
                int i3 = textSelectionHelper2.t0;
                int i4 = textSelectionHelper2.r0;
                int i5 = textSelectionHelper2.u0;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    dm9 dm9Var2 = (dm9) obj;
                    dm9Var2.setSelected(this.Q.N3(((Integer) dm9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    nl9Var = this.Q.X4(i, i2);
                } else {
                    nl9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (nl9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), nl9Var.length()));
                }
                dm9 dm9Var3 = this.r0;
                if (dm9Var3 != null) {
                    if (nl9Var != null && max4 < max3 && wr9.h(nl9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    dm9Var3.setSelected(z8);
                }
                dm9 dm9Var4 = this.t0;
                if (dm9Var4 != null) {
                    if (nl9Var != null && max4 < max3 && wr9.g(nl9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    dm9Var4.setSelected(z10);
                }
                x0(true);
                y0(z7, this.Q.n2());
            } else if (yn9Var2.z3()) {
                zrb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                nl9 v2 = this.Q.v2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (v2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), v2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), v2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    dm9 dm9Var5 = (dm9) obj2;
                    int intValue = ((Integer) dm9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    dm9Var5.setSelected(z6);
                }
                dm9 dm9Var6 = this.r0;
                if (dm9Var6 != null) {
                    if (v2 != null && max < max2 && wr9.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    dm9Var6.setSelected(z5);
                }
                dm9 dm9Var7 = this.t0;
                if (dm9Var7 != null) {
                    if (v2 != null && max < max2 && wr9.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    dm9Var7.setSelected(z10);
                }
                x0(true);
                y0(true, this.Q.n2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.x4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    dm9 dm9Var8 = (dm9) arrayList.get(i14);
                    int intValue2 = ((Integer) dm9Var8.getTag()).intValue();
                    if (z && this.Q.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    dm9Var8.setSelected(z4);
                    i14 = i15;
                }
                x0(!this.Q.L3());
                dm9 dm9Var9 = this.r0;
                if (dm9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = wr9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            dm9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    dm9Var9.setSelected(z3);
                }
                dm9 dm9Var10 = this.t0;
                if (dm9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = wr9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            dm9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    dm9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                y0(z10, this.Q.n2());
            }
        }
    }

    public final void E0() {
        boolean z;
        float f;
        boolean t2 = this.Q.t2();
        lm9 lm9Var = this.Q.R3;
        if (lm9Var != null && !lm9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(t2);
            ImageView imageView2 = this.W;
            if (t2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
        }
        ImageView imageView3 = this.X;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
            ImageView imageView4 = this.X;
            if (z) {
                f2 = 1.0f;
            }
            imageView4.setAlpha(f2);
        }
    }

    public final void F0() {
        boolean z;
        int i = 0;
        if (!zg7.s1(this.currentAccount).C4() && !ygc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dm9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean P3 = this.Q.P3();
        this.z0.setEnabled(P3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (P3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        op8.s(animate, f, 150L);
    }

    public final dm9 Z(int i, int i2, boolean z) {
        int i3;
        dm9 dm9Var = new dm9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            dm9Var.d();
            this.O.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(d0(i2));
        this.g0.add(dm9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(dm9Var, tye.t(38, 38, 16, i3, 0, 0, 0));
        return dm9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        dm9 dm9Var = new dm9(i, getResourceProvider(), context);
        if (z) {
            dm9Var.d();
            this.O.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(f0(i2));
        dm9Var.setOnClickListener(new w0(this, i2, (byte) 23));
        this.m0.add(dm9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(dm9Var, tye.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new sl9(this, (byte) 1));
        this.Q0.setInterpolator(j63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        r44 r44Var = this.B0;
        if (r44Var != null && (layoutParams = (FrameLayout.LayoutParams) r44Var.getLayoutParams()) != null) {
            int g0 = g0();
            bm9 bm9Var = this.P;
            if (bm9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((bm9Var.getMeasuredHeight() - this.P.getPaddingTop()) - ol.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - g0) * this.R0) + g0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.B0.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new bm9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = zg7.d1().getInt("kbd_height", ol.M(200.0f));
        this.G0 = zg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        yn9 yn9Var = new yn9(context, this.currentAccount, getResourceProvider(), new gw8(this, (byte) 7));
        this.Q = yn9Var;
        yn9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, tye.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), tye.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            yn9 yn9Var2 = this.Q;
            ArrayList arrayList2 = yn9Var2.t3;
            yn9Var2.s3 = richMessage;
            yn9.Z2(arrayList2, richMessage.blocks, yn9Var2.u3);
            yn9Var2.Z3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                yn9Var2.D4((jl0) arrayList2.get(i4));
            }
            yn9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                yn9 yn9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = yn9Var3.u3;
                ArrayList arrayList3 = yn9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    yn9.Z2(arrayList3, ep9.b(charSequence), hashMap);
                }
                arrayList3.addAll(yn9Var3.E4(fo9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    yn9.Z2(arrayList3, ep9.b(charSequence2), hashMap);
                }
                yn9Var3.Z3();
                yn9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        lm9 lm9Var = this.Q.R3;
        if (lm9Var != null) {
            lm9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = xtb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), xtb.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, tye.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{xtb.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, tye.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, tye.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = xtb.i6;
        imageView3.setBackground(new gm9(xtb.Z(themedColor, xtb.v(themedColor2, getThemedColor(i6)), ol.M(22.0f), ol.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = xtb.G6;
        stb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView4, i7, resourceProvider, mode);
        e5f.a(this.U);
        this.U.setContentDescription(pf6.M0(2131754874, null));
        this.U.setOnClickListener(new pl9(this, (byte) 2));
        this.T.addView(this.U, tye.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, tye.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        vub.R(this.W, xtb.f0(getThemedColor(i6), 1, -1), null, vub.M(i6), getResourceProvider());
        vub.s(this.W, i7, getResourceProvider(), mode);
        e5f.a(this.W);
        this.W.setContentDescription(pf6.M0(2131743528, null));
        this.W.setOnClickListener(new pl9(this, (byte) 3));
        this.V.addView(this.W, tye.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        vub.R(this.X, xtb.f0(getThemedColor(i6), 1, -1), null, vub.M(i6), getResourceProvider());
        vub.s(this.X, i7, getResourceProvider(), mode);
        e5f.a(this.X);
        this.X.setContentDescription(pf6.M0(2131746056, null));
        this.X.setOnClickListener(new pl9(this, (byte) 4));
        this.V.addView(this.X, tye.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, tye.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, tye.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.a0.addView(this.b0, tye.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new oc(context));
        this.d0.setScaleType(scaleType);
        vub.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new gm9(xtb.Z(getThemedColor(i5), xtb.v(getThemedColor(i5), getThemedColor(i6)), ol.M(22.0f), ol.M(22.0f))));
        this.b0.addView(this.d0, tye.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        e5f.a(this.d0);
        this.d0.setContentDescription(pf6.M0(2131755003, null));
        this.d0.setOnClickListener(new pl9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, tye.e(-2, 44, 81));
        ac4 ac4Var = new ac4(context, (byte) 1);
        this.e0 = ac4Var;
        ac4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new fj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, tye.c(-1.0f, -1));
        j02 j02Var = new j02(context, 24);
        this.c0 = j02Var;
        j02Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
        vub.s(this.c0, i7, getResourceProvider(), mode);
        vub.R(this.c0, xtb.Z(getThemedColor(i5), getThemedColor(i6), ol.M(20.0f), ol.M(20.0f)), vub.M(i5), vub.M(i6), getResourceProvider());
        this.c0.j(h02.e, false);
        this.f0.addView(this.c0, tye.r(38, 38, 16));
        e5f.a(this.c0);
        this.c0.setContentDescription(pf6.M0(2131754880, null));
        this.c0.setOnClickListener(new pl9(this, (byte) 6));
        Z(2131231602, 1, false).setOnClickListener(new w29(this, context, (byte) 6));
        Z(2131231574, 2, true).setOnClickListener(new pl9(this, (byte) 7));
        Z(2131231591, 4, true).setOnClickListener(new pl9(this, (byte) 8));
        Z(2131231576, 7, true).setOnClickListener(new pl9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232509);
        this.h0.setScaleType(scaleType);
        vub.s(this.h0, i7, getResourceProvider(), mode);
        vub.R(this.h0, xtb.Z(getThemedColor(i5), getThemedColor(i6), ol.M(20.0f), ol.M(20.0f)), vub.M(i5), vub.M(i6), getResourceProvider());
        this.f0.addView(this.h0, tye.t(38, 38, 16, 2, 0, 0, 0));
        e5f.a(this.h0);
        this.h0.setContentDescription(pf6.M0(2131754917, null));
        this.h0.setOnClickListener(new pl9(this, (byte) 11));
        this.b0.addView(frameLayout5, tye.l(1.0f, 0, 44));
        lub lubVar = new lub((byte) 13, context, this);
        this.i0 = lubVar;
        lubVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.Z.addView(this.i0, tye.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.Z.addView(this.w0, tye.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624043, ol.M(16.0f), ol.M(16.0f), null);
        l79 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        vub.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, tye.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, tye.c(44.0f, -2));
        cm9 cm9Var = new cm9(this, context);
        this.k0 = cm9Var;
        cm9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new fj((byte) 14));
        frameLayout8.addView(this.k0, tye.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, 2131231205, 1, false);
        a0(context, 2131231207, 2, false);
        a0(context, 2131231213, 16, false);
        a0(context, 2131231212, 8, false);
        a0(context, 2131231211, 256, false);
        a0(context, 2131231558, 4, false);
        a0(context, 2131231208, 65536, true);
        a0(context, 2131231589, 16384, true);
        a0(context, 2131231590, 32768, true);
        dm9 dm9Var = new dm9(2131231587, getResourceProvider(), context);
        this.v0 = dm9Var;
        dm9Var.setContentDescription(pf6.M0(2131746154, null));
        this.v0.setOnClickListener(new pl9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        dm9 dm9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(dm9Var2, tye.t(38, 38, 16, i, 0, 0, 0));
        dm9 dm9Var3 = new dm9(2131231555, getResourceProvider(), context);
        this.s0 = dm9Var3;
        dm9Var3.setContentDescription(pf6.M0(2131745725, null));
        this.s0.setOnClickListener(new pl9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        dm9 dm9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(dm9Var4, tye.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        this.o0.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, tye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var5 = new dm9(2131231752, getResourceProvider(), context);
        this.r0 = dm9Var5;
        dm9Var5.setContentDescription(pf6.M0(2131751701, null));
        this.r0.setOnClickListener(new pl9(this, (byte) 14));
        this.o0.addView(this.r0, tye.r(38, 38, 16));
        dm9 dm9Var6 = new dm9(2131232085, getResourceProvider(), context);
        this.t0 = dm9Var6;
        dm9Var6.setContentDescription(pf6.M0(2131754857, null));
        this.t0.setOnClickListener(new pl9(this, (byte) 15));
        this.o0.addView(this.t0, tye.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        this.p0.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, tye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var7 = new dm9(2131231576, getResourceProvider(), context);
        this.u0 = dm9Var7;
        dm9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(pf6.M0(2131754859, null));
        this.u0.setOnClickListener(new pl9(this, (byte) 16));
        this.p0.addView(this.u0, tye.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        this.n0.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, tye.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        dm9 dm9Var8 = new dm9(0, getResourceProvider(), context);
        this.q0 = dm9Var8;
        dm9Var8.setImageDrawable(new oc(context));
        this.q0.setContentDescription(pf6.M0(2131755003, null));
        this.q0.setOnClickListener(new pl9(this, (byte) 0));
        this.n0.addView(this.q0, tye.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (i0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232714;
        }
        bk3 bk3Var = new bk3(this, context, i3, getResourceProvider());
        this.z0 = bk3Var;
        bk3Var.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(xtb.Pe))));
        e5f.a(this.z0);
        this.b0.addView(this.z0, tye.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(pf6.M0(2131745355, null));
        this.z0.setOnClickListener(new pl9(this, (byte) 1));
        this.z0.setOnLongClickListener(new lt(this, (byte) 13));
        bk3 bk3Var2 = this.z0;
        if (bk3Var2 != null) {
            bk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, ol.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        bm9 bm9Var = this.P;
        this.fragmentView = bm9Var;
        return bm9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
            bk3 bk3Var = this.z0;
            if (bk3Var != null) {
                bk3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        r44 r44Var = this.B0;
        if (r44Var != null && (layoutParams = (FrameLayout.LayoutParams) r44Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, ol.M(60.0f), 0, ol.M(110.0f) + max);
        yn9 yn9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        yn9Var.W3 = i3;
        yn9Var.X3 = i4;
        yn9Var.Y3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int g0() {
        int i;
        Point point = ol.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return ol.M(200.0f);
        }
        return i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            r44 r44Var = this.B0;
            if (r44Var != null) {
                r44Var.r(false);
                this.B0.y();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        r44 r44Var2 = this.B0;
        if (r44Var2 != null) {
            r44Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        j02 j02Var = this.c0;
        if (j02Var != null) {
            j02Var.j(h02.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        bw1 bw1Var;
        if (this.r == null && (bw1Var = this.K) != null && bw1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        yn9 yn9Var = this.Q;
        if (yn9Var != null && yn9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!zg7.s1(this.currentAccount).C4() && !ygc.h(this.currentAccount).p()) {
            yn9 yn9Var = this.Q;
            if (ep9.d(yn9Var.t3, yn9Var.u3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0(Context context, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        float f;
        float f2;
        boolean z9;
        boolean z10;
        boolean z11;
        float f3;
        float f4;
        boolean z12;
        boolean z13;
        float f5;
        cy5 cy5Var = this.y0;
        if (cy5Var != null) {
            cy5Var.v();
            this.y0 = null;
        }
        if (!zg7.s1(this.currentAccount).C4() && !ygc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final jl0 T2 = this.Q.T2();
        final cy5 L = cy5.L(this, view);
        L.b0 = true;
        cy5 M = L.M();
        M.b(2131231246, pf6.M0(2131753741, null), new wo1(L, (byte) 10), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, pf6.M0(2131754015, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, pf6.M0(2131754014, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, pf6.M0(2131754013, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, pf6.M0(2131754012, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, pf6.M0(2131754011, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, pf6.M0(2131754010, null), new Runnable(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                cy5 cy5Var2 = L;
                jl0 jl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading1());
                        cy5Var2.v();
                        return;
                    case 1:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading2());
                        cy5Var2.v();
                        return;
                    case 2:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading3());
                        cy5Var2.v();
                        return;
                    case 3:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading4());
                        cy5Var2.v();
                        return;
                    case 4:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading5());
                        cy5Var2.v();
                        return;
                    default:
                        hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockHeading6());
                        cy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 3);
        if (T2 != null && yn9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        fm9 fm9Var = new fm9(context, 2131231564);
        fm9Var.a(z);
        int i = xtb.G8;
        fm9Var.d = i;
        L.i(z8, 0, fm9Var, pf6.M0(2131754016, null), new z10(L, M, (byte) 10));
        L.B().a.setTypeface(ol.o());
        a8 B = L.B();
        float f6 = 9.0f;
        if (pf6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = ol.M(f);
        if (pf6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, ol.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, pf6.M0(2131753973, null), new ol9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, pf6.M0(2131753981, null), new ol9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        fm9 fm9Var2 = new fm9(context, 2131231586);
        fm9Var2.a(z);
        fm9Var2.d = i;
        L.i(z11, 0, fm9Var2, pf6.M0(2131753982, null), new ol9(this, T2, (byte) 1));
        a8 B2 = L.B();
        if (pf6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = ol.M(f3);
        if (pf6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, ol.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, pf6.M0(2131754040, null), new ol9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        fm9 fm9Var3 = new fm9(context, 2131231561);
        fm9Var3.a(z);
        fm9Var3.d = i;
        L.i(z13, 0, fm9Var3, pf6.M0(2131754017, null), new ol9(this, T2, (byte) 3));
        a8 B3 = L.B();
        if (pf6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = ol.M(f5);
        if (!pf6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, ol.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        mn9 mn9Var = this.Q.v3;
        if (mn9Var != null && mn9Var.w()) {
            o0();
            return;
        }
        new gk9(this.currentAccount, getResourceProvider(), new lm7(this, (byte) 29), getParentActivity()).show();
    }

    public final void m0(t87 t87Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, t87 t87Var2, t87 t87Var3, qv1 qv1Var, boolean z, int i, int i2, naa naaVar, long j2) {
        int i3 = this.currentAccount;
        if (t87Var != null) {
            k5 a = k5.a(i3);
            bw1 bw1Var = this.K;
            uq3 uq3Var = dda.J;
            if (arrayList.isEmpty()) {
                return;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            int i4 = 0;
            richMessage.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    richMessage.blocks.add(pageBlock);
                }
            }
            if (richMessage.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                richMessage.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                richMessage.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
                i4++;
                dda.j(pageBlock2, identityHashMap);
            }
            dda.B(a.a).u(t87Var, richMessage, arrayList4, bw1Var, false);
            return;
        }
        dda.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, t87Var2, t87Var3, qv1Var, z, i, i2, naaVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!ygc.h(this.currentAccount).p()) {
            showDialog(new dq8((e) this, 43, true));
        }
    }

    public final void o0() {
        pn9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new jg2(j2, (byte) 20);
            b1Var.show();
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    yn9 yn9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        yn9Var.getClass();
                        return;
                    } else if (yn9Var.getContext() != null) {
                        Utilities.e.c(new s49(yn9Var, data, (byte) 25));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.g2(intent.getData());
                    return;
                }
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.D0;
        if (z2) {
            if (z2) {
                this.D0 = false;
                r44 r44Var = this.B0;
                if (r44Var != null) {
                    r44Var.r(false);
                    this.B0.y();
                }
                b0(false);
                return false;
            }
        } else if (this.C0) {
            h0(true);
            return false;
        } else if (!this.Q.I2()) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        if (!z && !this.W0) {
            s0();
            this.W0 = true;
        }
        if (!ol.P1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ob2 ob2Var = this.s;
            this.y = ob2Var.r;
            ob2Var.e = false;
            ob2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.p2.setVisibility(4);
            A0();
            float f2 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.J = f;
            if (!z) {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            this.F = true;
            this.P.invalidate();
            ofFloat.addUpdateListener(new sl9(this, (byte) 0));
            ofFloat.addListener(new aj8(this, runnable, (byte) 9));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -ol.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, ol.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -ol.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, ol.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(j63.h);
            this.P.post(new mt(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.i5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ul9 ul9Var;
        es7.f(this.currentAccount).n(this, es7.i5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        vl9 vl9Var = this.O0;
        if (vl9Var != null) {
            this.O0 = null;
            ol.d3(vl9Var);
        }
        ta7 ta7Var = this.P0;
        if (ta7Var != null) {
            ta7Var.g();
            this.P0 = null;
        }
        yn9 yn9Var = this.Q;
        if (yn9Var != null) {
            yn9Var.J2();
        }
        o3c o3cVar = this.A0;
        if (o3cVar != null) {
            o3cVar.a();
        }
        super.onFragmentDestroy();
        r44 r44Var = this.B0;
        if (r44Var != null) {
            r44Var.z();
        }
        bm9 bm9Var = this.P;
        if (bm9Var != null && (ul9Var = this.I0) != null) {
            bm9Var.r.remove(ul9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = ol.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override
    public final e9d onInsetsInternal(View view, e9d e9dVar) {
        boolean z;
        cy5 cy5Var;
        fu5 f = e9dVar.a.f(3);
        int i = e9dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > ol.M(50.0f) && !ol.E && !ol.P1()) {
            Point point = ol.q;
            if (point.x > point.y) {
                this.G0 = i2;
                zg7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                zg7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (cy5Var = this.y0) != null) {
            cy5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return e9d.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = xtb.d6;
            int themedColor = getThemedColor(i);
            int i2 = xtb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = xtb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), xtb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xtb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new gm9(xtb.Z(getThemedColor(i), xtb.v(getThemedColor(i), getThemedColor(i2)), ol.M(22.0f), ol.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new gm9(xtb.Z(getThemedColor(i), xtb.v(getThemedColor(i), getThemedColor(i2)), ol.M(22.0f), ol.M(22.0f))));
                }
                o79 o79Var = this.x0;
                if (o79Var != null) {
                    o79Var.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i))));
                }
                bk3 bk3Var = this.z0;
                if (bk3Var != null) {
                    bk3Var.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        yn9 yn9Var;
        int i;
        yn9 yn9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (yn9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!yn9Var2.b2(i, i2)) {
                yn9Var2.post(new vm9(yn9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (yn9Var = this.Q) != null && !yn9Var.d3()) {
                yn9Var.post(new b92(yn9Var, (byte) 5));
            }
        }
    }

    public final boolean p0(View view) {
        int i;
        bw1 bw1Var = this.K;
        if (bw1Var != null && this.r == null && !bw1Var.W7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                ta7 ta7Var = this.P0;
                if (ta7Var != null) {
                    ta7Var.f(false);
                    this.P0 = null;
                }
                ta7 ta7Var2 = new ta7(getParentActivity(), getResourceProvider());
                this.P0 = ta7Var2;
                ta7Var2.setOnDismissListener(new jf8(this, (byte) 5));
                long a = this.K.a();
                t87 t87Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = zg7.s1(this.currentAccount).y1(a);
                tL_message.from_id = zg7.s1(this.currentAccount).y1(ygc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (t87Var != null && !t87Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = t87Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                t87 t87Var2 = new t87(this.currentAccount, tL_message, false, false);
                if (t87Var != null && !t87Var.p) {
                    t87Var2.C = t87Var;
                }
                t87Var2.B0 = true;
                t87Var2.W2 = Boolean.TRUE;
                t87Var2.n0(null);
                t87Var2.w1 = true;
                this.P0.r(jg4.t(t87Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                c02 s = this.P0.s(this.z0, true, new pl9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new gm9(xtb.b0(ol.M(22.0f), getThemedColor(xtb.Fi))));
                    ta7 ta7Var3 = this.P0;
                    int M = ol.M(44.0f);
                    ta7Var3.p0 = true;
                    ta7Var3.Y = M;
                }
                cy5 K = cy5.K(this, this.z0);
                boolean D = mhc.D(this.K.i());
                if (this.K.M4()) {
                    if (D) {
                        i = 2131745229;
                    } else {
                        i = 2131745574;
                    }
                    K.b(2131232085, pf6.M0(i, null), new vt(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232272, pf6.M0(2131745301, null), new ql9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, pf6.M0(2131745298, null), new ql9(this, (byte) 6), false);
                }
                K.b0();
                this.P0.q(K);
                this.P0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(int i, int i2) {
        yn9 yn9Var = this.Q;
        yn9Var.k4 = yn9Var.T2();
        w22 w22Var = new w22(getParentActivity(), this, false, false, true, getResourceProvider());
        w22Var.d3 = new yl9(this, w22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        w22Var.X0(1, true);
        w22Var.a0(i);
        w22Var.v4 = new xl9(this, w22Var);
        w22Var.Z0 = new xl9(this, w22Var);
        w22Var.Y0 = new zl9(this, w22Var);
        w22Var.v0();
        if (i2 != 0) {
            w22Var.I0(i2);
        }
        w22Var.u(true, false);
        w22Var.show();
    }

    public final boolean s0() {
        TL_iv.RichMessage l2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.t2()) {
            return false;
        }
        if (this.N) {
            l2 = null;
        } else {
            l2 = this.Q.l2();
        }
        if (l2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ns1 ns1Var = this.K.a0;
        if (l2 != null && !this.N) {
            yn9 yn9Var = this.Q;
            if (yn9Var.n3() && !ep9.d(yn9Var.t3, yn9Var.u3) && ns1Var != null) {
                SpannableStringBuilder g = ep9.g(this.Q.t3);
                bw1 bw1Var = ns1Var.E3;
                if (ns1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                sx3.m(spannableStringBuilder, ns1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                om[] omVarArr = (om[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om.class);
                if (omVarArr != null) {
                    for (om omVar : omVarArr) {
                        omVar.applyFontMetrics(ns1Var.F0.getPaint().getFontMetricsInt(), dm.f());
                    }
                }
                b79.c(spannableStringBuilder);
                if (bw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    hw6.d0(ns1Var.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), charSequenceArr[0], hw6.d0(ns1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ns1Var.setRichDraftPreview(null);
                if (ns1Var.F0.getText() != null) {
                    ns1Var.F0.getText().clear();
                }
                ns1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        hw6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        bw1 bw1Var2 = this.K;
        mediaDataController.U1(a, bw1Var2.N5(bw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final nl9 t0() {
        nl9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        nl9 nl9Var = this.S0;
        if (nl9Var != null) {
            return nl9Var;
        }
        return this.Q.S2();
    }

    public final int u0(nl9 nl9Var) {
        if (nl9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != nl9Var) {
            return Math.min(this.T0, nl9Var.length());
        }
        return Math.max(0, nl9Var.getSelectionEnd());
    }

    public final void v0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            yn9 yn9Var = this.Q;
            Objects.requireNonNull(yn9Var);
            r0(getResourceProvider(), parentActivity, new b92(yn9Var, (byte) 0), new ql9(this, (byte) 4));
        } else if (i0()) {
            qj.I(getParentActivity(), this.K.a(), new yc9(this, (byte) 2), getResourceProvider());
        } else {
            w0(0, 0, true);
        }
    }

    public final void w0(final int i, final int i2, final boolean z) {
        ns1 ns1Var;
        zz1 zz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            yn9 yn9Var = this.Q;
            Objects.requireNonNull(yn9Var);
            r0(getResourceProvider(), parentActivity, new b92(yn9Var, (byte) 0), new ql9(this, (byte) 4));
        } else if (this.K != null && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
            } else if (!zg7.s1(this.currentAccount).C4()) {
                ns1 ns1Var2 = this.K.a0;
                if (ns1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ns1Var2.D1(ep9.g(this.Q.t3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList c3 = this.Q.c3();
                if (c3.isEmpty()) {
                    return;
                }
                final ArrayList E2 = this.Q.E2();
                final ArrayList B2 = this.Q.B2();
                final ArrayList a = dp9.a(this.currentAccount, c3);
                final long a2 = this.K.a();
                bw1 bw1Var = this.K;
                final t87 t87Var = bw1Var.F5;
                final t87 t87Var2 = bw1Var.m4;
                final qv1 qv1Var = bw1Var.D5;
                final long j7 = bw1Var.j7();
                final naa X6 = this.K.X6();
                final t87 t87Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        hm9.this.m0(t87Var3, c3, E2, B2, a, a2, t87Var, t87Var2, qv1Var, z, i, i2, X6, j7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (t87Var3 == null && (ns1Var = this.K.a0) != null && (zz1Var = ns1Var.O3) != null) {
                    zz1Var.w(null, z, i, i2, 0L);
                }
                if (i != 0 && t87Var3 == null) {
                    this.O0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void x0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dm9 dm9Var = (dm9) obj;
            if (((Integer) dm9Var.getTag()).intValue() == 1) {
                dm9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        dm9 dm9Var = this.r0;
        if (dm9Var != null) {
            dm9Var.setEnabled(z);
        }
        dm9 dm9Var2 = this.s0;
        if (dm9Var2 != null) {
            dm9Var2.setEnabled(z2);
        }
        dm9 dm9Var3 = this.t0;
        if (dm9Var3 != null) {
            dm9Var3.setEnabled(z);
        }
        dm9 dm9Var4 = this.u0;
        if (dm9Var4 != null) {
            dm9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.K0 != z || !z2) {
            this.K0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            o79 o79Var = this.x0;
            if (z2) {
                o79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(j63.h).start();
            } else {
                o79Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            o79 o79Var2 = this.x0;
            if (z) {
                i = xtb.q7;
            } else {
                i = xtb.G6;
            }
            vub.s(o79Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            l79 animatedDrawable = this.x0.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.b0 > 34) {
                        animatedDrawable.I(0, false, false);
                    }
                    animatedDrawable.K(33);
                } else {
                    animatedDrawable.K(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public hm9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new ql9(this, (byte) 0);
        this.f = str;
    }

    public hm9(TL_iv.RichMessage richMessage) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new ql9(this, (byte) 0);
        this.b = richMessage;
    }
}
