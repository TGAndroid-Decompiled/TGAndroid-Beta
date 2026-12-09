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
public final class so9 extends e implements zu7 {
    public d6c A0;
    public a54 B0;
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
    public fo9 I0;
    public float J;
    public int J0;
    public kw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public go9 O0;
    public mo9 P;
    public pc7 P0;
    public jq9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public yn9 S0;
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
    public s02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public hc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public bxb i0;
    public LinearLayout j0;
    public no9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public oo9 q0;
    public pa7 r;
    public oo9 r0;
    public yb2 s;
    public oo9 s0;
    public oo9 t0;
    public oo9 u0;
    public oo9 v0;
    public ys1 w;
    public FrameLayout w0;
    public final Rect x;
    public la9 x0;
    public qm0 y;
    public wz5 y0;
    public lk3 z0;

    public so9(Editable editable) {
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
        this.N0 = new bo9(this, (byte) 0);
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
                        return kh6.M0(2131754864, null);
                    }
                    return kh6.M0(2131754859, null);
                }
                return kh6.M0(2131754850, null);
            }
            return kh6.M0(2131754855, null);
        }
        return kh6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return kh6.M0(2131753657, null);
        }
        if (i == 2) {
            return kh6.M0(2131748825, null);
        }
        if (i == 16) {
            return kh6.M0(2131743477, null);
        }
        if (i == 8) {
            return kh6.M0(2131744023, null);
        }
        if (i == 256) {
            return kh6.M0(2131744852, null);
        }
        if (i == 4) {
            return kh6.M0(2131748085, null);
        }
        if (i == 65536) {
            return kh6.M0(2131749041, null);
        }
        if (i == 16384) {
            return kh6.M0(2131744011, null);
        }
        if (i != 32768) {
            return null;
        }
        return kh6.M0(2131743913, null);
    }

    public static void r0(iwb iwbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout j = op9.j(context, 1);
        h.N = j;
        ImageView k = bh4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = bm.M(80.0f);
        int i = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        k.setBackground(K);
        lxb.j(k, K, M2, null, iwbVar);
        j.addView(k, k1f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        TextView m = js8.m(j, textView, k1f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(bm.V2(kh6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        lxb.X(m, i2, iwbVar);
        j.addView(m, k1f.t(-1, -2, 49, 25, 11, 25, 0));
        l61 i3 = kwb.i(24, iwbVar, context, true);
        i3.setText(kh6.M0(2131754028, null));
        j.addView(i3, k1f.t(-1, 48, 49, 14, 31, 14, 0));
        l61 i4 = kwb.i(24, iwbVar, context, false);
        i4.setText(kh6.M0(2131754029, null));
        j.addView(i4, k1f.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                vy0 vy0Var = h;
                switch (b) {
                    case 0:
                        vy0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        vy0Var.dismiss();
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
                vy0 vy0Var = h;
                switch (b) {
                    case 0:
                        vy0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        vy0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        yb2 yb2Var = this.s;
        int[] iArr = this.G;
        yb2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - bm.M(16.0f)));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so9.B0():void");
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
                M3 = bm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).withEndAction(new bo9(this, (byte) 1)).start();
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
                M4 = bm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(t63Var).withEndAction(new bo9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(t63Var).withEndAction(new bo9(this, (byte) 3)).start();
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
            M = bm.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        bxb bxbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        bxbVar.setVisibility(i3);
        bxb bxbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        bxbVar2.setAlpha(f4);
        bxb bxbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        bxbVar3.setScaleX(f5);
        bxb bxbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        bxbVar4.setScaleY(f6);
        bxb bxbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(30.0f);
        }
        bxbVar5.setTranslationY(M2);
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
        yn9 yn9Var;
        int max3;
        boolean z8;
        boolean z9;
        pub textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            oo9 oo9Var = this.v0;
            boolean z10 = false;
            if (oo9Var != null) {
                jq9 jq9Var = this.Q;
                int[] K4 = jq9Var.K4();
                if (K4 != null && jq9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                oo9Var.setSelected(z9);
            }
            boolean O3 = this.Q.O3();
            jq9 jq9Var2 = this.Q;
            if (O3) {
                pub textSelectionHelper2 = jq9Var2.getTextSelectionHelper();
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
                    oo9 oo9Var2 = (oo9) obj;
                    oo9Var2.setSelected(this.Q.N3(((Integer) oo9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    yn9Var = this.Q.X4(i, i2);
                } else {
                    yn9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (yn9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), yn9Var.length()));
                }
                oo9 oo9Var3 = this.r0;
                if (oo9Var3 != null) {
                    if (yn9Var != null && max4 < max3 && hu9.h(yn9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    oo9Var3.setSelected(z8);
                }
                oo9 oo9Var4 = this.t0;
                if (oo9Var4 != null) {
                    if (yn9Var != null && max4 < max3 && hu9.g(yn9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    oo9Var4.setSelected(z10);
                }
                x0(true);
                y0(z7, this.Q.n2());
            } else if (jq9Var2.z3()) {
                pub textSelectionHelper3 = this.Q.getTextSelectionHelper();
                yn9 v2 = this.Q.v2(textSelectionHelper3.p0);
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
                    oo9 oo9Var5 = (oo9) obj2;
                    int intValue = ((Integer) oo9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    oo9Var5.setSelected(z6);
                }
                oo9 oo9Var6 = this.r0;
                if (oo9Var6 != null) {
                    if (v2 != null && max < max2 && hu9.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    oo9Var6.setSelected(z5);
                }
                oo9 oo9Var7 = this.t0;
                if (oo9Var7 != null) {
                    if (v2 != null && max < max2 && hu9.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    oo9Var7.setSelected(z10);
                }
                x0(true);
                y0(true, this.Q.n2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.y4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    oo9 oo9Var8 = (oo9) arrayList.get(i14);
                    int intValue2 = ((Integer) oo9Var8.getTag()).intValue();
                    if (z && this.Q.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    oo9Var8.setSelected(z4);
                    i14 = i15;
                }
                x0(!this.Q.L3());
                oo9 oo9Var9 = this.r0;
                if (oo9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = hu9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            oo9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    oo9Var9.setSelected(z3);
                }
                oo9 oo9Var10 = this.t0;
                if (oo9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = hu9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            oo9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    oo9Var10.setSelected(z2);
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
        wo9 wo9Var = this.Q.S3;
        if (wo9Var != null && !wo9Var.c.isEmpty()) {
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
        if (!xi7.s1(this.currentAccount).E4() && !njc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oo9) obj).setPremiumLocked(z);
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
        js8.s(animate, f, 150L);
    }

    public final oo9 Z(int i, int i2, boolean z) {
        int i3;
        oo9 oo9Var = new oo9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            oo9Var.d();
            this.O.add(oo9Var);
        }
        oo9Var.setTag(Integer.valueOf(i2));
        oo9Var.setContentDescription(d0(i2));
        this.g0.add(oo9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(oo9Var, k1f.t(38, 38, 16, i3, 0, 0, 0));
        return oo9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        oo9 oo9Var = new oo9(i, getResourceProvider(), context);
        if (z) {
            oo9Var.d();
            this.O.add(oo9Var);
        }
        oo9Var.setTag(Integer.valueOf(i2));
        oo9Var.setContentDescription(f0(i2));
        oo9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(oo9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(oo9Var, k1f.t(38, 38, 16, i3, 0, 0, 0));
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
        ofFloat.addUpdateListener(new do9(this, (byte) 1));
        this.Q0.setInterpolator(t63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        a54 a54Var = this.B0;
        if (a54Var != null && (layoutParams = (FrameLayout.LayoutParams) a54Var.getLayoutParams()) != null) {
            int g0 = g0();
            mo9 mo9Var = this.P;
            if (mo9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((mo9Var.getMeasuredHeight() - this.P.getPaddingTop()) - bm.M(240.0f)) - this.U0);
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
        this.P = new mo9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = xi7.d1().getInt("kbd_height", bm.M(200.0f));
        this.G0 = xi7.d1().getInt("kbd_height_land3", bm.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        jq9 jq9Var = new jq9(context, this.currentAccount, getResourceProvider(), new wl8(this, (byte) 10));
        this.Q = jq9Var;
        jq9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, k1f.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), k1f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            jq9 jq9Var2 = this.Q;
            ArrayList arrayList2 = jq9Var2.u3;
            jq9Var2.t3 = richMessage;
            jq9.Z2(arrayList2, richMessage.blocks, jq9Var2.v3);
            jq9Var2.Z3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                jq9Var2.D4((vl0) arrayList2.get(i4));
            }
            jq9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                jq9 jq9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = jq9Var3.v3;
                ArrayList arrayList3 = jq9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    jq9.Z2(arrayList3, or9.b(charSequence), hashMap);
                }
                arrayList3.addAll(jq9Var3.E4(qq9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    jq9.Z2(arrayList3, or9.b(charSequence2), hashMap);
                }
                jq9Var3.Z3();
                jq9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        wo9 wo9Var = this.Q.S3;
        if (wo9Var != null) {
            wo9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = nwb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), nwb.r1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, k1f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{nwb.r1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, k1f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, k1f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = nwb.i6;
        imageView3.setBackground(new ro9(nwb.Z(themedColor, nwb.v(themedColor2, getThemedColor(i6)), bm.M(22.0f), bm.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = nwb.G6;
        iwb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView4, i7, resourceProvider, mode);
        w7f.a(this.U);
        this.U.setContentDescription(kh6.M0(2131754874, null));
        this.U.setOnClickListener(new ao9(this, (byte) 2));
        this.T.addView(this.U, k1f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, k1f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        lxb.R(this.W, nwb.f0(getThemedColor(i6), 1, -1), null, lxb.M(i6), getResourceProvider());
        lxb.s(this.W, i7, getResourceProvider(), mode);
        w7f.a(this.W);
        this.W.setContentDescription(kh6.M0(2131743475, null));
        this.W.setOnClickListener(new ao9(this, (byte) 3));
        this.V.addView(this.W, k1f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        lxb.R(this.X, nwb.f0(getThemedColor(i6), 1, -1), null, lxb.M(i6), getResourceProvider());
        lxb.s(this.X, i7, getResourceProvider(), mode);
        w7f.a(this.X);
        this.X.setContentDescription(kh6.M0(2131746008, null));
        this.X.setOnClickListener(new ao9(this, (byte) 4));
        this.V.addView(this.X, k1f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, k1f.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, k1f.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.a0.addView(this.b0, k1f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new sc(context));
        this.d0.setScaleType(scaleType);
        lxb.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new ro9(nwb.Z(getThemedColor(i5), nwb.v(getThemedColor(i5), getThemedColor(i6)), bm.M(22.0f), bm.M(22.0f))));
        this.b0.addView(this.d0, k1f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        w7f.a(this.d0);
        this.d0.setContentDescription(kh6.M0(2131755003, null));
        this.d0.setOnClickListener(new ao9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, k1f.e(-2, 44, 81));
        hc4 hc4Var = new hc4(context, (byte) 1);
        this.e0 = hc4Var;
        hc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new sj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, k1f.c(-1.0f, -1));
        s02 s02Var = new s02(context, 24);
        this.c0 = s02Var;
        s02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        lxb.s(this.c0, i7, getResourceProvider(), mode);
        lxb.R(this.c0, nwb.Z(getThemedColor(i5), getThemedColor(i6), bm.M(20.0f), bm.M(20.0f)), lxb.M(i5), lxb.M(i6), getResourceProvider());
        this.c0.j(q02.e, false);
        this.f0.addView(this.c0, k1f.r(38, 38, 16));
        w7f.a(this.c0);
        this.c0.setContentDescription(kh6.M0(2131754880, null));
        this.c0.setOnClickListener(new ao9(this, (byte) 6));
        Z(2131231602, 1, false).setOnClickListener(new px8(this, context, (byte) 9));
        Z(2131231574, 2, true).setOnClickListener(new ao9(this, (byte) 7));
        Z(2131231591, 4, true).setOnClickListener(new ao9(this, (byte) 8));
        Z(2131231576, 7, true).setOnClickListener(new ao9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232515);
        this.h0.setScaleType(scaleType);
        lxb.s(this.h0, i7, getResourceProvider(), mode);
        lxb.R(this.h0, nwb.Z(getThemedColor(i5), getThemedColor(i6), bm.M(20.0f), bm.M(20.0f)), lxb.M(i5), lxb.M(i6), getResourceProvider());
        this.f0.addView(this.h0, k1f.t(38, 38, 16, 2, 0, 0, 0));
        w7f.a(this.h0);
        this.h0.setContentDescription(kh6.M0(2131754917, null));
        this.h0.setOnClickListener(new ao9(this, (byte) 11));
        this.b0.addView(frameLayout5, k1f.l(1.0f, 0, 44));
        bxb bxbVar = new bxb((byte) 13, context, this);
        this.i0 = bxbVar;
        bxbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.i0, k1f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.w0, k1f.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624044, bm.M(16.0f), bm.M(16.0f), null);
        ia9 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        lxb.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, k1f.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, k1f.c(44.0f, -2));
        no9 no9Var = new no9(this, context);
        this.k0 = no9Var;
        no9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new sj((byte) 14));
        frameLayout8.addView(this.k0, k1f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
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
        oo9 oo9Var = new oo9(2131231587, getResourceProvider(), context);
        this.v0 = oo9Var;
        oo9Var.setContentDescription(kh6.M0(2131746106, null));
        this.v0.setOnClickListener(new ao9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        oo9 oo9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(oo9Var2, k1f.t(38, 38, 16, i, 0, 0, 0));
        oo9 oo9Var3 = new oo9(2131231555, getResourceProvider(), context);
        this.s0 = oo9Var3;
        oo9Var3.setContentDescription(kh6.M0(2131745674, null));
        this.s0.setOnClickListener(new ao9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        oo9 oo9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(oo9Var4, k1f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.o0.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, k1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        oo9 oo9Var5 = new oo9(2131231753, getResourceProvider(), context);
        this.r0 = oo9Var5;
        oo9Var5.setContentDescription(kh6.M0(2131751702, null));
        this.r0.setOnClickListener(new ao9(this, (byte) 14));
        this.o0.addView(this.r0, k1f.r(38, 38, 16));
        oo9 oo9Var6 = new oo9(2131232087, getResourceProvider(), context);
        this.t0 = oo9Var6;
        oo9Var6.setContentDescription(kh6.M0(2131754857, null));
        this.t0.setOnClickListener(new ao9(this, (byte) 15));
        this.o0.addView(this.t0, k1f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.p0.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, k1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        oo9 oo9Var7 = new oo9(2131231576, getResourceProvider(), context);
        this.u0 = oo9Var7;
        oo9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(kh6.M0(2131754859, null));
        this.u0.setOnClickListener(new ao9(this, (byte) 16));
        this.p0.addView(this.u0, k1f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.n0.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, k1f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        oo9 oo9Var8 = new oo9(0, getResourceProvider(), context);
        this.q0 = oo9Var8;
        oo9Var8.setImageDrawable(new sc(context));
        this.q0.setContentDescription(kh6.M0(2131755003, null));
        this.q0.setOnClickListener(new ao9(this, (byte) 0));
        this.n0.addView(this.q0, k1f.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (i0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232720;
        }
        lk3 lk3Var = new lk3(this, context, i3, getResourceProvider());
        this.z0 = lk3Var;
        lk3Var.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(nwb.Pe))));
        w7f.a(this.z0);
        this.b0.addView(this.z0, k1f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(kh6.M0(2131745304, null));
        this.z0.setOnClickListener(new ao9(this, (byte) 1));
        this.z0.setOnLongClickListener(new xt(this, (byte) 13));
        lk3 lk3Var2 = this.z0;
        if (lk3Var2 != null) {
            lk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, bm.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new m92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        mo9 mo9Var = this.P;
        this.fragmentView = mo9Var;
        return mo9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.k5) {
            lk3 lk3Var = this.z0;
            if (lk3Var != null) {
                lk3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        a54 a54Var = this.B0;
        if (a54Var != null && (layoutParams = (FrameLayout.LayoutParams) a54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, bm.M(60.0f), 0, bm.M(110.0f) + max);
        jq9 jq9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        jq9Var.X3 = i3;
        jq9Var.Y3 = i4;
        jq9Var.Z3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int g0() {
        int i;
        Point point = bm.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return bm.M(200.0f);
        }
        return i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            a54 a54Var = this.B0;
            if (a54Var != null) {
                a54Var.r(false);
                this.B0.z();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        a54 a54Var2 = this.B0;
        if (a54Var2 != null) {
            a54Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        s02 s02Var = this.c0;
        if (s02Var != null) {
            s02Var.j(q02.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        kw1 kw1Var;
        if (this.r == null && (kw1Var = this.K) != null && kw1Var.W7()) {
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
        jq9 jq9Var = this.Q;
        if (jq9Var != null && jq9Var.w3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!xi7.s1(this.currentAccount).E4() && !njc.h(this.currentAccount).p()) {
            jq9 jq9Var = this.Q;
            if (or9.d(jq9Var.u3, jq9Var.v3)) {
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
        wz5 wz5Var = this.y0;
        if (wz5Var != null) {
            wz5Var.v();
            this.y0 = null;
        }
        if (!xi7.s1(this.currentAccount).E4() && !njc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final vl0 T2 = this.Q.T2();
        final wz5 L = wz5.L(this, view);
        L.h0 = true;
        wz5 M = L.M();
        M.b(2131231246, kh6.M0(2131753741, null), new zo1(L, (byte) 6), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, kh6.M0(2131754015, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, kh6.M0(2131754014, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, kh6.M0(2131754013, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, kh6.M0(2131754012, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, kh6.M0(2131754011, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, kh6.M0(2131754010, null), new Runnable(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wz5 wz5Var2 = L;
                vl0 vl0Var = T2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading1());
                        wz5Var2.v();
                        return;
                    case 1:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading2());
                        wz5Var2.v();
                        return;
                    case 2:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading3());
                        wz5Var2.v();
                        return;
                    case 3:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading4());
                        wz5Var2.v();
                        return;
                    case 4:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading5());
                        wz5Var2.v();
                        return;
                    default:
                        so9Var.Q.f5(vl0Var, new TL_iv.pageBlockHeading6());
                        wz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, bna.R0 - 3);
        if (T2 != null && jq9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        qo9 qo9Var = new qo9(context, 2131231564);
        qo9Var.a(z);
        int i = nwb.G8;
        qo9Var.d = i;
        L.i(z8, 0, qo9Var, kh6.M0(2131754016, null), new k20(L, M, (byte) 10));
        L.B().a.setTypeface(bm.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (kh6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = bm.M(f);
        if (kh6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, bm.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, kh6.M0(2131753973, null), new zn9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, kh6.M0(2131753981, null), new zn9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        qo9 qo9Var2 = new qo9(context, 2131231586);
        qo9Var2.a(z);
        qo9Var2.d = i;
        L.i(z11, 0, qo9Var2, kh6.M0(2131753982, null), new zn9(this, T2, (byte) 1));
        c8 B2 = L.B();
        if (kh6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = bm.M(f3);
        if (kh6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, bm.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, kh6.M0(2131754040, null), new zn9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        qo9 qo9Var3 = new qo9(context, 2131231561);
        qo9Var3.a(z);
        qo9Var3.d = i;
        L.i(z13, 0, qo9Var3, kh6.M0(2131754017, null), new zn9(this, T2, (byte) 3));
        c8 B3 = L.B();
        if (kh6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = bm.M(f5);
        if (!kh6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, bm.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        xp9 xp9Var = this.Q.w3;
        if (xp9Var != null && xp9Var.w()) {
            o0();
            return;
        }
        new rm9(this.currentAccount, getResourceProvider(), new io7(this, (byte) 28), getParentActivity()).show();
    }

    public final void m0(pa7 pa7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, pa7 pa7Var2, pa7 pa7Var3, zv1 zv1Var, boolean z, int i, int i2, ada adaVar, long j2) {
        int i3 = this.currentAccount;
        if (pa7Var != null) {
            k5 a = k5.a(i3);
            kw1 kw1Var = this.K;
            dr3 dr3Var = qfa.J;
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
                qfa.j(pageBlock2, identityHashMap);
            }
            qfa.B(a.a).u(pa7Var, richMessage, arrayList4, kw1Var, false);
            return;
        }
        qfa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, pa7Var2, pa7Var3, zv1Var, z, i, i2, adaVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!njc.h(this.currentAccount).p()) {
            showDialog(new ys8((e) this, 43, true));
        }
    }

    public final void o0() {
        aq9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new sg2(j2, (byte) 20);
            b1Var.show();
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    jq9 jq9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        jq9Var.getClass();
                        return;
                    } else if (jq9Var.getContext() != null) {
                        Utilities.e.b(new hj9(jq9Var, data, (byte) 13));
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
                a54 a54Var = this.B0;
                if (a54Var != null) {
                    a54Var.r(false);
                    this.B0.z();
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
        if (!bm.R1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            yb2 yb2Var = this.s;
            this.y = yb2Var.r;
            yb2Var.e = false;
            yb2Var.invalidate();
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
            ofFloat.addUpdateListener(new do9(this, (byte) 0));
            ofFloat.addListener(new qj8(this, runnable, (byte) 10));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -bm.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(t63.h);
            this.P.post(new yt(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.k5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        fo9 fo9Var;
        dv7.f(this.currentAccount).n(this, dv7.k5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        go9 go9Var = this.O0;
        if (go9Var != null) {
            this.O0 = null;
            bm.f3(go9Var);
        }
        pc7 pc7Var = this.P0;
        if (pc7Var != null) {
            pc7Var.g();
            this.P0 = null;
        }
        jq9 jq9Var = this.Q;
        if (jq9Var != null) {
            jq9Var.J2();
        }
        d6c d6cVar = this.A0;
        if (d6cVar != null) {
            d6cVar.a();
        }
        super.onFragmentDestroy();
        a54 a54Var = this.B0;
        if (a54Var != null) {
            a54Var.A();
        }
        mo9 mo9Var = this.P;
        if (mo9Var != null && (fo9Var = this.I0) != null) {
            mo9Var.r.remove(fo9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = bm.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override
    public final sbd onInsetsInternal(View view, sbd sbdVar) {
        boolean z;
        wz5 wz5Var;
        yv5 f = sbdVar.a.f(3);
        int i = sbdVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > bm.M(50.0f) && !bm.E && !bm.R1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                xi7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                xi7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (wz5Var = this.y0) != null) {
            wz5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return sbd.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = nwb.d6;
            int themedColor = getThemedColor(i);
            int i2 = nwb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = nwb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), nwb.r1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new ro9(nwb.Z(getThemedColor(i), nwb.v(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new ro9(nwb.Z(getThemedColor(i), nwb.v(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                la9 la9Var = this.x0;
                if (la9Var != null) {
                    la9Var.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i))));
                }
                lk3 lk3Var = this.z0;
                if (lk3Var != null) {
                    lk3Var.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        jq9 jq9Var;
        int i;
        jq9 jq9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (jq9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!jq9Var2.b2(i, i2)) {
                jq9Var2.post(new gp9(jq9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (jq9Var = this.Q) != null && !jq9Var.d3()) {
                jq9Var.post(new k92(jq9Var, (byte) 5));
            }
        }
    }

    public final boolean p0(View view) {
        int i;
        kw1 kw1Var = this.K;
        if (kw1Var != null && this.r == null && !kw1Var.W7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                pc7 pc7Var = this.P0;
                if (pc7Var != null) {
                    pc7Var.f(false);
                    this.P0 = null;
                }
                pc7 pc7Var2 = new pc7(getParentActivity(), getResourceProvider());
                this.P0 = pc7Var2;
                pc7Var2.setOnDismissListener(new di8(this, (byte) 5));
                long a = this.K.a();
                pa7 pa7Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = xi7.s1(this.currentAccount).y1(a);
                tL_message.from_id = xi7.s1(this.currentAccount).y1(njc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (pa7Var != null && !pa7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = pa7Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                pa7 pa7Var2 = new pa7(this.currentAccount, tL_message, false, false);
                if (pa7Var != null && !pa7Var.p) {
                    pa7Var2.C = pa7Var;
                }
                pa7Var2.B0 = true;
                pa7Var2.W2 = Boolean.TRUE;
                pa7Var2.n0(null);
                pa7Var2.w1 = true;
                this.P0.r(bh4.t(pa7Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                l02 s = this.P0.s(this.z0, true, new ao9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new ro9(nwb.b0(bm.M(22.0f), getThemedColor(nwb.Di))));
                    pc7 pc7Var3 = this.P0;
                    int M = bm.M(44.0f);
                    pc7Var3.p0 = true;
                    pc7Var3.Y = M;
                }
                wz5 K = wz5.K(this, this.z0);
                boolean D = bkc.D(this.K.i());
                if (this.K.M4()) {
                    if (D) {
                        i = 2131745178;
                    } else {
                        i = 2131745523;
                    }
                    K.b(2131232087, kh6.M0(i, null), new gu(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232274, kh6.M0(2131745250, null), new bo9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, kh6.M0(2131745247, null), new bo9(this, (byte) 6), false);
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
        jq9 jq9Var = this.Q;
        jq9Var.l4 = jq9Var.T2();
        f32 f32Var = new f32(getParentActivity(), this, false, false, true, getResourceProvider());
        f32Var.d3 = new jo9(this, f32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        f32Var.X0(1, true);
        f32Var.a0(i);
        f32Var.v4 = new io9(this, f32Var);
        f32Var.Z0 = new io9(this, f32Var);
        f32Var.Y0 = new ko9(this, f32Var);
        f32Var.v0();
        if (i2 != 0) {
            f32Var.I0(i2);
        }
        f32Var.v(true, false);
        f32Var.show();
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
        ys1 ys1Var = this.K.a0;
        if (l2 != null && !this.N) {
            jq9 jq9Var = this.Q;
            if (jq9Var.n3() && !or9.d(jq9Var.u3, jq9Var.v3) && ys1Var != null) {
                SpannableStringBuilder g = or9.g(this.Q.u3);
                kw1 kw1Var = ys1Var.E3;
                if (ys1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                dy3.m(spannableStringBuilder, ys1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                if (bnVarArr != null) {
                    for (bn bnVar : bnVarArr) {
                        bnVar.applyFontMetrics(ys1Var.F0.getPaint().getFontMetricsInt(), qm.f());
                    }
                }
                y99.c(spannableStringBuilder);
                if (kw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    dy6.d0(ys1Var.R).U1(kw1Var.a(), kw1Var.N5(kw1Var.F5), charSequenceArr[0], dy6.d0(ys1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ys1Var.setRichDraftPreview(null);
                if (ys1Var.F0.getText() != null) {
                    ys1Var.F0.getText().clear();
                }
                ys1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        dy6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        kw1 kw1Var2 = this.K;
        mediaDataController.U1(a, kw1Var2.N5(kw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ys1Var == null) {
            return true;
        }
        ys1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final yn9 t0() {
        yn9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        yn9 yn9Var = this.S0;
        if (yn9Var != null) {
            return yn9Var;
        }
        return this.Q.S2();
    }

    public final int u0(yn9 yn9Var) {
        if (yn9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != yn9Var) {
            return Math.min(this.T0, yn9Var.length());
        }
        return Math.max(0, yn9Var.getSelectionEnd());
    }

    public final void v0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            jq9 jq9Var = this.Q;
            Objects.requireNonNull(jq9Var);
            r0(getResourceProvider(), parentActivity, new k92(jq9Var, (byte) 0), new bo9(this, (byte) 4));
        } else if (i0()) {
            dk.I(getParentActivity(), this.K.a(), new dk9(this, (byte) 1), getResourceProvider());
        } else {
            w0(0, 0, true);
        }
    }

    public final void w0(final int i, final int i2, final boolean z) {
        ys1 ys1Var;
        i02 i02Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            jq9 jq9Var = this.Q;
            Objects.requireNonNull(jq9Var);
            r0(getResourceProvider(), parentActivity, new k92(jq9Var, (byte) 0), new bo9(this, (byte) 4));
        } else if (this.K != null && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
            } else if (!xi7.s1(this.currentAccount).E4()) {
                ys1 ys1Var2 = this.K.a0;
                if (ys1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ys1Var2.C1(or9.g(this.Q.u3), z, i, i2);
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
                final ArrayList a = nr9.a(this.currentAccount, c3);
                final long a2 = this.K.a();
                kw1 kw1Var = this.K;
                final pa7 pa7Var = kw1Var.F5;
                final pa7 pa7Var2 = kw1Var.m4;
                final zv1 zv1Var = kw1Var.D5;
                final long j7 = kw1Var.j7();
                final ada X6 = this.K.X6();
                final pa7 pa7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        so9.this.m0(pa7Var3, c3, E2, B2, a, a2, pa7Var, pa7Var2, zv1Var, z, i, i2, X6, j7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (pa7Var3 == null && (ys1Var = this.K.a0) != null && (i02Var = ys1Var.O3) != null) {
                    i02Var.v(null, z, i, i2, 0L);
                }
                if (i != 0 && pa7Var3 == null) {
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
            oo9 oo9Var = (oo9) obj;
            if (((Integer) oo9Var.getTag()).intValue() == 1) {
                oo9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        oo9 oo9Var = this.r0;
        if (oo9Var != null) {
            oo9Var.setEnabled(z);
        }
        oo9 oo9Var2 = this.s0;
        if (oo9Var2 != null) {
            oo9Var2.setEnabled(z2);
        }
        oo9 oo9Var3 = this.t0;
        if (oo9Var3 != null) {
            oo9Var3.setEnabled(z);
        }
        oo9 oo9Var4 = this.u0;
        if (oo9Var4 != null) {
            oo9Var4.setEnabled(z);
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
            la9 la9Var = this.x0;
            if (z2) {
                la9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t63.h).start();
            } else {
                la9Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            la9 la9Var2 = this.x0;
            if (z) {
                i = nwb.q7;
            } else {
                i = nwb.G6;
            }
            lxb.s(la9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            ia9 animatedDrawable = this.x0.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.b0 > 34) {
                        animatedDrawable.J(0, false, false);
                    }
                    animatedDrawable.L(33);
                } else {
                    animatedDrawable.L(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public so9(String str) {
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
        this.N0 = new bo9(this, (byte) 0);
        this.f = str;
    }

    public so9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new bo9(this, (byte) 0);
        this.b = richMessage;
    }
}
