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
public final class ko9 extends e implements nu7 {
    public x5c A0;
    public y44 B0;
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
    public wn9 I0;
    public float J;
    public int J0;
    public hw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public xn9 O0;
    public eo9 P;
    public dc7 P0;
    public cq9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public pn9 S0;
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
    public p02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public fc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public xwb i0;
    public LinearLayout j0;
    public fo9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public go9 q0;
    public ca7 r;
    public go9 r0;
    public wb2 s;
    public go9 s0;
    public go9 t0;
    public go9 u0;
    public go9 v0;
    public ws1 w;
    public FrameLayout w0;
    public final Rect x;
    public ca9 x0;
    public rm0 y;
    public uz5 y0;
    public kk3 z0;

    public ko9(Editable editable) {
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
        this.N0 = new sn9(this, (byte) 0);
        this.a = editable;
    }

    public static String e0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return jh6.M0(2131754864, null);
                    }
                    return jh6.M0(2131754859, null);
                }
                return jh6.M0(2131754850, null);
            }
            return jh6.M0(2131754855, null);
        }
        return jh6.M0(2131754849, null);
    }

    public static String g0(int i) {
        if (i == 1) {
            return jh6.M0(2131753658, null);
        }
        if (i == 2) {
            return jh6.M0(2131748817, null);
        }
        if (i == 16) {
            return jh6.M0(2131743463, null);
        }
        if (i == 8) {
            return jh6.M0(2131744009, null);
        }
        if (i == 256) {
            return jh6.M0(2131744838, null);
        }
        if (i == 4) {
            return jh6.M0(2131748077, null);
        }
        if (i == 65536) {
            return jh6.M0(2131749033, null);
        }
        if (i == 16384) {
            return jh6.M0(2131743997, null);
        }
        if (i != 32768) {
            return null;
        }
        return jh6.M0(2131743899, null);
    }

    public static void s0(ewb ewbVar, Context context, Runnable runnable, Runnable runnable2) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j = gp9.j(context, 1);
        h.N = j;
        ImageView k = ah4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = am.M(80.0f);
        int i = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        k.setBackground(K);
        hxb.j(k, K, M2, null, ewbVar);
        j.addView(k, b1f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        TextView m = zr8.m(j, textView, b1f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(am.V2(jh6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        hxb.X(m, i2, ewbVar);
        j.addView(m, b1f.t(-1, -2, 49, 25, 11, 25, 0));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.setText(jh6.M0(2131754028, null));
        j.addView(i3, b1f.t(-1, 48, 49, 14, 31, 14, 0));
        l61 i4 = gwb.i(24, ewbVar, context, false);
        i4.setText(jh6.M0(2131754029, null));
        j.addView(i4, b1f.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new tn9(h, runnable2, (byte) 0));
        i4.setOnClickListener(new tn9(h, runnable, (byte) 1));
    }

    public final void A0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.K0 != z || !z2) {
            this.K0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            ca9 ca9Var = this.x0;
            if (z2) {
                ca9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r63.h).start();
            } else {
                ca9Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            ca9 ca9Var2 = this.x0;
            if (z) {
                i = jwb.q7;
            } else {
                i = jwb.G6;
            }
            hxb.s(ca9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            z99 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public final void B0() {
        wb2 wb2Var = this.s;
        int[] iArr = this.G;
        wb2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - am.M(16.0f)));
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko9.C0():void");
    }

    public final void D0(int i, boolean z) {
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
                M3 = am.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).withEndAction(new sn9(this, (byte) 1)).start();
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
                M4 = am.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(r63Var).withEndAction(new sn9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(r63Var).withEndAction(new sn9(this, (byte) 3)).start();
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
            M = am.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        xwb xwbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        xwbVar.setVisibility(i3);
        xwb xwbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        xwbVar2.setAlpha(f4);
        xwb xwbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        xwbVar3.setScaleX(f5);
        xwb xwbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        xwbVar4.setScaleY(f6);
        xwb xwbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = am.M(30.0f);
        }
        xwbVar5.setTranslationY(M2);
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

    public final void E0() {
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
        pn9 pn9Var;
        int max3;
        boolean z8;
        boolean z9;
        lub textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            go9 go9Var = this.v0;
            boolean z10 = false;
            if (go9Var != null) {
                cq9 cq9Var = this.Q;
                int[] K4 = cq9Var.K4();
                if (K4 != null && cq9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                go9Var.setSelected(z9);
            }
            boolean O3 = this.Q.O3();
            cq9 cq9Var2 = this.Q;
            if (O3) {
                lub textSelectionHelper2 = cq9Var2.getTextSelectionHelper();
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
                    go9 go9Var2 = (go9) obj;
                    go9Var2.setSelected(this.Q.N3(((Integer) go9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    pn9Var = this.Q.X4(i, i2);
                } else {
                    pn9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (pn9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), pn9Var.length()));
                }
                go9 go9Var3 = this.r0;
                if (go9Var3 != null) {
                    if (pn9Var != null && max4 < max3 && zt9.h(pn9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    go9Var3.setSelected(z8);
                }
                go9 go9Var4 = this.t0;
                if (go9Var4 != null) {
                    if (pn9Var != null && max4 < max3 && zt9.g(pn9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    go9Var4.setSelected(z10);
                }
                y0(true);
                z0(z7, this.Q.n2());
            } else if (cq9Var2.z3()) {
                lub textSelectionHelper3 = this.Q.getTextSelectionHelper();
                pn9 v2 = this.Q.v2(textSelectionHelper3.p0);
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
                    go9 go9Var5 = (go9) obj2;
                    int intValue = ((Integer) go9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    go9Var5.setSelected(z6);
                }
                go9 go9Var6 = this.r0;
                if (go9Var6 != null) {
                    if (v2 != null && max < max2 && zt9.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    go9Var6.setSelected(z5);
                }
                go9 go9Var7 = this.t0;
                if (go9Var7 != null) {
                    if (v2 != null && max < max2 && zt9.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    go9Var7.setSelected(z10);
                }
                y0(true);
                z0(true, this.Q.n2());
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
                    go9 go9Var8 = (go9) arrayList.get(i14);
                    int intValue2 = ((Integer) go9Var8.getTag()).intValue();
                    if (z && this.Q.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    go9Var8.setSelected(z4);
                    i14 = i15;
                }
                y0(!this.Q.L3());
                go9 go9Var9 = this.r0;
                if (go9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = zt9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            go9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    go9Var9.setSelected(z3);
                }
                go9 go9Var10 = this.t0;
                if (go9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = zt9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            go9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    go9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                z0(z10, this.Q.n2());
            }
        }
    }

    public final void F0() {
        boolean z;
        float f;
        boolean t2 = this.Q.t2();
        oo9 oo9Var = this.Q.S3;
        if (oo9Var != null && !oo9Var.c.isEmpty()) {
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

    public final void G0() {
        boolean z;
        int i = 0;
        if (!li7.s1(this.currentAccount).E4() && !djc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((go9) obj).setPremiumLocked(z);
        }
    }

    public final void H0() {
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
        zr8.s(animate, f, 150L);
    }

    public final go9 a0(int i, int i2, boolean z) {
        int i3;
        go9 go9Var = new go9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            go9Var.d();
            this.O.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(e0(i2));
        this.g0.add(go9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, i3, 0, 0, 0));
        return go9Var;
    }

    public final void b0(Context context, int i, int i2, boolean z) {
        int i3;
        go9 go9Var = new go9(i, getResourceProvider(), context);
        if (z) {
            go9Var.d();
            this.O.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(g0(i2));
        go9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(go9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c0(boolean z) {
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
        ofFloat.addUpdateListener(new un9(this, (byte) 1));
        this.Q0.setInterpolator(r63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new eo9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = li7.d1().getInt("kbd_height", am.M(200.0f));
        this.G0 = li7.d1().getInt("kbd_height_land3", am.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        cq9 cq9Var = new cq9(context, this.currentAccount, getResourceProvider(), new tf8(this, (byte) 13));
        this.Q = cq9Var;
        cq9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, b1f.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), b1f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            cq9 cq9Var2 = this.Q;
            ArrayList arrayList2 = cq9Var2.u3;
            cq9Var2.t3 = richMessage;
            cq9.Z2(arrayList2, richMessage.blocks, cq9Var2.v3);
            cq9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                cq9Var2.D4((wl0) arrayList2.get(i));
            }
            cq9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                cq9 cq9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = cq9Var3.v3;
                ArrayList arrayList3 = cq9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    cq9.Z2(arrayList3, hr9.b(charSequence), hashMap);
                }
                arrayList3.addAll(cq9Var3.E4(jq9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    cq9.Z2(arrayList3, hr9.b(charSequence2), hashMap);
                }
                cq9Var3.Z3();
                cq9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        oo9 oo9Var = this.Q.S3;
        if (oo9Var != null) {
            oo9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = jwb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), jwb.r1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, b1f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{jwb.r1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, b1f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, b1f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = jwb.i6;
        imageView3.setBackground(new jo9(jwb.Z(themedColor, jwb.v(themedColor2, getThemedColor(i3)), am.M(22.0f), am.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = jwb.G6;
        ewb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView4, i4, resourceProvider, mode);
        n7f.a(this.U);
        this.U.setContentDescription(jh6.M0(2131754874, null));
        this.U.setOnClickListener(new rn9(this, (byte) 2));
        this.T.addView(this.U, b1f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, b1f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        hxb.R(this.W, jwb.f0(getThemedColor(i3), 1, -1), null, hxb.M(i3), getResourceProvider());
        hxb.s(this.W, i4, getResourceProvider(), mode);
        n7f.a(this.W);
        this.W.setContentDescription(jh6.M0(2131743461, null));
        this.W.setOnClickListener(new rn9(this, (byte) 3));
        this.V.addView(this.W, b1f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        hxb.R(this.X, jwb.f0(getThemedColor(i3), 1, -1), null, hxb.M(i3), getResourceProvider());
        hxb.s(this.X, i4, getResourceProvider(), mode);
        n7f.a(this.X);
        this.X.setContentDescription(jh6.M0(2131746000, null));
        this.X.setOnClickListener(new rn9(this, (byte) 4));
        this.V.addView(this.X, b1f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, b1f.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, b1f.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.a0.addView(this.b0, b1f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new rc(context));
        this.d0.setScaleType(scaleType);
        hxb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new jo9(jwb.Z(getThemedColor(i2), jwb.v(getThemedColor(i2), getThemedColor(i3)), am.M(22.0f), am.M(22.0f))));
        this.b0.addView(this.d0, b1f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        n7f.a(this.d0);
        this.d0.setContentDescription(jh6.M0(2131755003, null));
        this.d0.setOnClickListener(new rn9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, b1f.e(-2, 44, 81));
        fc4 fc4Var = new fc4(context, (byte) 1);
        this.e0 = fc4Var;
        fc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new rj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, b1f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.c0 = p02Var;
        p02Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        hxb.s(this.c0, i4, getResourceProvider(), mode);
        hxb.R(this.c0, jwb.Z(getThemedColor(i2), getThemedColor(i3), am.M(20.0f), am.M(20.0f)), hxb.M(i2), hxb.M(i3), getResourceProvider());
        this.c0.j(n02.e, false);
        this.f0.addView(this.c0, b1f.r(38, 38, 16));
        n7f.a(this.c0);
        this.c0.setContentDescription(jh6.M0(2131754880, null));
        this.c0.setOnClickListener(new rn9(this, (byte) 6));
        a0(2131231602, 1, false).setOnClickListener(new gx8(this, context, (byte) 8));
        a0(2131231574, 2, true).setOnClickListener(new rn9(this, (byte) 7));
        a0(2131231591, 4, true).setOnClickListener(new rn9(this, (byte) 8));
        a0(2131231576, 7, true).setOnClickListener(new rn9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232515);
        this.h0.setScaleType(scaleType);
        hxb.s(this.h0, i4, getResourceProvider(), mode);
        hxb.R(this.h0, jwb.Z(getThemedColor(i2), getThemedColor(i3), am.M(20.0f), am.M(20.0f)), hxb.M(i2), hxb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, b1f.t(38, 38, 16, 2, 0, 0, 0));
        n7f.a(this.h0);
        this.h0.setContentDescription(jh6.M0(2131754917, null));
        this.h0.setOnClickListener(new rn9(this, (byte) 11));
        this.b0.addView(frameLayout5, b1f.l(1.0f, 0, 44));
        xwb xwbVar = new xwb((byte) 12, context, this);
        this.i0 = xwbVar;
        xwbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.Z.addView(this.i0, b1f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.Z.addView(this.w0, b1f.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624044, am.M(16.0f), am.M(16.0f), null);
        z99 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        hxb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, b1f.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, b1f.c(44.0f, -2));
        fo9 fo9Var = new fo9(this, context);
        this.k0 = fo9Var;
        fo9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new rj((byte) 14));
        frameLayout8.addView(this.k0, b1f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        b0(context, 2131231205, 1, false);
        b0(context, 2131231207, 2, false);
        b0(context, 2131231213, 16, false);
        b0(context, 2131231212, 8, false);
        b0(context, 2131231211, 256, false);
        b0(context, 2131231558, 4, false);
        b0(context, 2131231208, 65536, true);
        b0(context, 2131231589, 16384, true);
        b0(context, 2131231590, 32768, true);
        go9 go9Var = new go9(2131231587, getResourceProvider(), context);
        this.v0 = go9Var;
        go9Var.setContentDescription(jh6.M0(2131746098, null));
        this.v0.setOnClickListener(new rn9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, b1f.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        go9 go9Var2 = new go9(2131231555, getResourceProvider(), context);
        this.s0 = go9Var2;
        go9Var2.setContentDescription(jh6.M0(2131745666, null));
        this.s0.setOnClickListener(new rn9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, b1f.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        this.o0.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var3 = new go9(2131231753, getResourceProvider(), context);
        this.r0 = go9Var3;
        go9Var3.setContentDescription(jh6.M0(2131751703, null));
        this.r0.setOnClickListener(new rn9(this, (byte) 14));
        this.o0.addView(this.r0, b1f.r(38, 38, 16));
        go9 go9Var4 = new go9(2131232087, getResourceProvider(), context);
        this.t0 = go9Var4;
        go9Var4.setContentDescription(jh6.M0(2131754857, null));
        this.t0.setOnClickListener(new rn9(this, (byte) 15));
        this.o0.addView(this.t0, b1f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        this.p0.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var5 = new go9(2131231576, getResourceProvider(), context);
        this.u0 = go9Var5;
        go9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(jh6.M0(2131754859, null));
        this.u0.setOnClickListener(new rn9(this, (byte) 16));
        this.p0.addView(this.u0, b1f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        this.n0.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, b1f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        go9 go9Var6 = new go9(0, getResourceProvider(), context);
        this.q0 = go9Var6;
        go9Var6.setImageDrawable(new rc(context));
        this.q0.setContentDescription(jh6.M0(2131755003, null));
        this.q0.setOnClickListener(new rn9(this, (byte) 0));
        this.n0.addView(this.q0, b1f.r(38, 38, 16));
        kk3 kk3Var = new kk3(this, context, this.r != null ? 2131231508 : j0() ? 2131231518 : 2131232720, getResourceProvider());
        this.z0 = kk3Var;
        kk3Var.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(jwb.Pe))));
        n7f.a(this.z0);
        this.b0.addView(this.z0, b1f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(jh6.M0(2131745290, null));
        this.z0.setOnClickListener(new rn9(this, (byte) 1));
        this.z0.setOnLongClickListener(new xt(this, (byte) 13));
        kk3 kk3Var2 = this.z0;
        if (kk3Var2 != null) {
            kk3Var2.setLocked(k0());
        }
        this.P.setPadding(0, am.m, 0, 0);
        f0();
        D0(0, false);
        F0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 2));
        G0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        eo9 eo9Var = this.P;
        this.fragmentView = eo9Var;
        return eo9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        y44 y44Var = this.B0;
        if (y44Var != null && (layoutParams = (FrameLayout.LayoutParams) y44Var.getLayoutParams()) != null) {
            int h0 = h0();
            eo9 eo9Var = this.P;
            if (eo9Var == null) {
                max = h0();
            } else {
                max = Math.max(h0(), ((eo9Var.getMeasuredHeight() - this.P.getPaddingTop()) - am.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - h0) * this.R0) + h0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.B0.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.k5) {
            kk3 kk3Var = this.z0;
            if (kk3Var != null) {
                kk3Var.setLocked(k0());
            }
            G0();
        }
    }

    public final void f0() {
        FrameLayout.LayoutParams layoutParams;
        y44 y44Var = this.B0;
        if (y44Var != null && (layoutParams = (FrameLayout.LayoutParams) y44Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        d0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, am.M(60.0f), 0, am.M(110.0f) + max);
        cq9 cq9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        cq9Var.X3 = i3;
        cq9Var.Y3 = i4;
        cq9Var.Z3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int h0() {
        int i;
        Point point = am.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return am.M(200.0f);
        }
        return i;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            y44 y44Var = this.B0;
            if (y44Var != null) {
                y44Var.s(false);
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
        y44 y44Var2 = this.B0;
        if (y44Var2 != null) {
            y44Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            f0();
        }
        p02 p02Var = this.c0;
        if (p02Var != null) {
            p02Var.j(n02.e, z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        cq9 cq9Var = this.Q;
        if (cq9Var != null && cq9Var.w3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        hw1 hw1Var;
        if (this.r == null && (hw1Var = this.K) != null && hw1Var.X7()) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        if (!li7.s1(this.currentAccount).E4() && !djc.h(this.currentAccount).p()) {
            cq9 cq9Var = this.Q;
            if (hr9.d(cq9Var.u3, cq9Var.v3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l0(Context context, View view) {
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
        uz5 uz5Var = this.y0;
        if (uz5Var != null) {
            uz5Var.v();
            this.y0 = null;
        }
        if (!li7.s1(this.currentAccount).E4() && !djc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final wl0 T2 = this.Q.T2();
        final uz5 L = uz5.L(this, view);
        L.h0 = true;
        uz5 M = L.M();
        M.b(2131231246, jh6.M0(2131753742, null), new vo1(L, (byte) 6), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, jh6.M0(2131754015, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, jh6.M0(2131754014, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, jh6.M0(2131754013, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, jh6.M0(2131754012, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, jh6.M0(2131754011, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, jh6.M0(2131754010, null), new Runnable(this) {
            public final ko9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                uz5 uz5Var2 = L;
                wl0 wl0Var = T2;
                ko9 ko9Var = this.b;
                switch (b) {
                    case 0:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        uz5Var2.v();
                        return;
                    case 1:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        uz5Var2.v();
                        return;
                    case 2:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        uz5Var2.v();
                        return;
                    case 3:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        uz5Var2.v();
                        return;
                    case 4:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        uz5Var2.v();
                        return;
                    default:
                        ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        uz5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, uma.R0 - 3);
        if (T2 != null && cq9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        io9 io9Var = new io9(context, 2131231564);
        io9Var.a(z);
        int i = jwb.G8;
        io9Var.d = i;
        L.i(z8, 0, io9Var, jh6.M0(2131754016, null), new j20(L, M, (byte) 10));
        L.B().a.setTypeface(am.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (jh6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = am.M(f);
        if (jh6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, am.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, jh6.M0(2131753973, null), new qn9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, jh6.M0(2131753981, null), new qn9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        io9 io9Var2 = new io9(context, 2131231586);
        io9Var2.a(z);
        io9Var2.d = i;
        L.i(z11, 0, io9Var2, jh6.M0(2131753982, null), new qn9(this, T2, (byte) 1));
        c8 B2 = L.B();
        if (jh6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = am.M(f3);
        if (jh6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, am.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, jh6.M0(2131754040, null), new qn9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        io9 io9Var3 = new io9(context, 2131231561);
        io9Var3.a(z);
        io9Var3.d = i;
        L.i(z13, 0, io9Var3, jh6.M0(2131754017, null), new qn9(this, T2, (byte) 3));
        c8 B3 = L.B();
        if (jh6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = am.M(f5);
        if (!jh6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, am.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void m0() {
        qp9 qp9Var = this.Q.w3;
        if (qp9Var != null && qp9Var.w()) {
            p0();
            return;
        }
        new jm9(this.currentAccount, getResourceProvider(), new vn7(this, (byte) 28), getParentActivity()).show();
    }

    public final void n0(ca7 ca7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, ca7 ca7Var2, ca7 ca7Var3, wv1 wv1Var, boolean z, int i, int i2, tca tcaVar, long j2) {
        int i3 = this.currentAccount;
        if (ca7Var != null) {
            k5 a = k5.a(i3);
            hw1 hw1Var = this.K;
            cr3 cr3Var = ifa.J;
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
                ifa.j(pageBlock2, identityHashMap);
            }
            ifa.B(a.a).u(ca7Var, richMessage, arrayList4, hw1Var, false);
            return;
        }
        ifa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, ca7Var2, ca7Var3, wv1Var, z, i, i2, tcaVar, 0L, j2, 0L);
    }

    public final void o0() {
        if (!djc.h(this.currentAccount).p()) {
            showDialog(new os8((e) this, 43, true));
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    cq9 cq9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        cq9Var.getClass();
                        return;
                    } else if (cq9Var.getContext() != null) {
                        Utilities.e.b(new yi9(cq9Var, data, (byte) 13));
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
                y44 y44Var = this.B0;
                if (y44Var != null) {
                    y44Var.s(false);
                    this.B0.z();
                }
                c0(false);
                return false;
            }
        } else if (this.C0) {
            i0(true);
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
            t0();
            this.W0 = true;
        }
        if (!am.R1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            wb2 wb2Var = this.s;
            this.y = wb2Var.r;
            wb2Var.e = false;
            wb2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.p2.setVisibility(4);
            B0();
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
            ofFloat.addUpdateListener(new un9(this, (byte) 0));
            ofFloat.addListener(new hj8(this, runnable, (byte) 10));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -am.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, am.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -am.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, am.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(r63.h);
            this.P.post(new yt(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.k5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        wn9 wn9Var;
        ru7.f(this.currentAccount).n(this, ru7.k5);
        if (!this.W0) {
            t0();
            this.W0 = true;
        }
        xn9 xn9Var = this.O0;
        if (xn9Var != null) {
            this.O0 = null;
            am.f3(xn9Var);
        }
        dc7 dc7Var = this.P0;
        if (dc7Var != null) {
            dc7Var.g();
            this.P0 = null;
        }
        cq9 cq9Var = this.Q;
        if (cq9Var != null) {
            cq9Var.J2();
        }
        x5c x5cVar = this.A0;
        if (x5cVar != null) {
            x5cVar.a();
        }
        super.onFragmentDestroy();
        y44 y44Var = this.B0;
        if (y44Var != null) {
            y44Var.A();
        }
        eo9 eo9Var = this.P;
        if (eo9Var != null && (wn9Var = this.I0) != null) {
            eo9Var.r.remove(wn9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = am.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        f0();
    }

    @Override
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        boolean z;
        uz5 uz5Var;
        xv5 f = kbdVar.a.f(3);
        int i = kbdVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > am.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > am.M(50.0f) && !am.E && !am.R1()) {
            Point point = am.q;
            if (point.x > point.y) {
                this.G0 = i2;
                li7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                li7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            i0(false);
        }
        if (!this.H0 && z2 && (uz5Var = this.y0) != null) {
            uz5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return kbd.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = jwb.d6;
            int themedColor = getThemedColor(i);
            int i2 = jwb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = jwb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), jwb.r1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new jo9(jwb.Z(getThemedColor(i), jwb.v(getThemedColor(i), getThemedColor(i2)), am.M(22.0f), am.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new jo9(jwb.Z(getThemedColor(i), jwb.v(getThemedColor(i), getThemedColor(i2)), am.M(22.0f), am.M(22.0f))));
                }
                ca9 ca9Var = this.x0;
                if (ca9Var != null) {
                    ca9Var.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i))));
                }
                kk3 kk3Var = this.z0;
                if (kk3Var != null) {
                    kk3Var.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        cq9 cq9Var;
        int i;
        cq9 cq9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (cq9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!cq9Var2.b2(i, i2)) {
                cq9Var2.post(new yo9(cq9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (cq9Var = this.Q) != null && !cq9Var.d3()) {
                cq9Var.post(new i92(cq9Var, (byte) 5));
            }
        }
    }

    public final void p0() {
        tp9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new rg2(j2, (byte) 20);
            b1Var.show();
        }
    }

    public final boolean q0(View view) {
        int i;
        hw1 hw1Var = this.K;
        if (hw1Var != null && this.r == null && !hw1Var.X7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                H0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                dc7 dc7Var = this.P0;
                if (dc7Var != null) {
                    dc7Var.f(false);
                    this.P0 = null;
                }
                dc7 dc7Var2 = new dc7(getParentActivity(), getResourceProvider());
                this.P0 = dc7Var2;
                dc7Var2.setOnDismissListener(new uh8(this, (byte) 5));
                long a = this.K.a();
                ca7 ca7Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = li7.s1(this.currentAccount).y1(a);
                tL_message.from_id = li7.s1(this.currentAccount).y1(djc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (ca7Var != null && !ca7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = ca7Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                ca7 ca7Var2 = new ca7(this.currentAccount, tL_message, false, false);
                if (ca7Var != null && !ca7Var.p) {
                    ca7Var2.C = ca7Var;
                }
                ca7Var2.B0 = true;
                ca7Var2.W2 = Boolean.TRUE;
                ca7Var2.n0(null);
                ca7Var2.w1 = true;
                this.P0.r(ah4.t(ca7Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                i02 s = this.P0.s(this.z0, true, new rn9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new jo9(jwb.b0(am.M(22.0f), getThemedColor(jwb.Di))));
                    dc7 dc7Var3 = this.P0;
                    int M = am.M(44.0f);
                    dc7Var3.p0 = true;
                    dc7Var3.Y = M;
                }
                uz5 K = uz5.K(this, this.z0);
                boolean D = rjc.D(this.K.i());
                if (this.K.N4()) {
                    if (D) {
                        i = 2131745164;
                    } else {
                        i = 2131745515;
                    }
                    K.b(2131232087, jh6.M0(i, null), new gu(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232274, jh6.M0(2131745236, null), new sn9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, jh6.M0(2131745233, null), new sn9(this, (byte) 6), false);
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

    public final void r0(int i, int i2) {
        cq9 cq9Var = this.Q;
        cq9Var.l4 = cq9Var.T2();
        b32 b32Var = new b32(getParentActivity(), this, false, false, true, getResourceProvider());
        b32Var.d3 = new bo9(this, b32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var.X0(1, true);
        b32Var.a0(i);
        b32Var.v4 = new ao9(this, b32Var);
        b32Var.Z0 = new ao9(this, b32Var);
        b32Var.Y0 = new co9(this, b32Var);
        b32Var.v0();
        if (i2 != 0) {
            b32Var.I0(i2);
        }
        b32Var.v(true, false);
        b32Var.show();
    }

    public final boolean t0() {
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
        ws1 ws1Var = this.K.a0;
        if (l2 != null && !this.N) {
            cq9 cq9Var = this.Q;
            if (cq9Var.n3() && !hr9.d(cq9Var.u3, cq9Var.v3) && ws1Var != null) {
                SpannableStringBuilder g = hr9.g(this.Q.u3);
                hw1 hw1Var = ws1Var.E3;
                if (ws1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                ay3.m(spannableStringBuilder, ws1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                an[] anVarArr = (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class);
                if (anVarArr != null) {
                    for (an anVar : anVarArr) {
                        anVar.applyFontMetrics(ws1Var.F0.getPaint().getFontMetricsInt(), pm.f());
                    }
                }
                p99.c(spannableStringBuilder);
                if (hw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    rx6.d0(ws1Var.R).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), charSequenceArr[0], rx6.d0(ws1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ws1Var.setRichDraftPreview(null);
                if (ws1Var.F0.getText() != null) {
                    ws1Var.F0.getText().clear();
                }
                ws1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        rx6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        hw1 hw1Var2 = this.K;
        mediaDataController.U1(a, hw1Var2.O5(hw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ws1Var == null) {
            return true;
        }
        ws1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final pn9 u0() {
        pn9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        pn9 pn9Var = this.S0;
        if (pn9Var != null) {
            return pn9Var;
        }
        return this.Q.S2();
    }

    public final int v0(pn9 pn9Var) {
        if (pn9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != pn9Var) {
            return Math.min(this.T0, pn9Var.length());
        }
        return Math.max(0, pn9Var.getSelectionEnd());
    }

    public final void w0() {
        if (k0()) {
            Activity parentActivity = getParentActivity();
            cq9 cq9Var = this.Q;
            Objects.requireNonNull(cq9Var);
            s0(getResourceProvider(), parentActivity, new i92(cq9Var, (byte) 0), new sn9(this, (byte) 4));
        } else if (j0()) {
            ck.I(getParentActivity(), this.K.a(), new uj9(this, (byte) 1), getResourceProvider());
        } else {
            x0(0, 0, true);
        }
    }

    public final void x0(final int i, final int i2, final boolean z) {
        ws1 ws1Var;
        e02 e02Var;
        if (k0()) {
            Activity parentActivity = getParentActivity();
            cq9 cq9Var = this.Q;
            Objects.requireNonNull(cq9Var);
            s0(getResourceProvider(), parentActivity, new i92(cq9Var, (byte) 0), new sn9(this, (byte) 4));
        } else if (this.K != null && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                H0();
            } else if (!li7.s1(this.currentAccount).E4()) {
                ws1 ws1Var2 = this.K.a0;
                if (ws1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ws1Var2.C1(hr9.g(this.Q.u3), z, i, i2);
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
                final ArrayList a = gr9.a(this.currentAccount, c3);
                final long a2 = this.K.a();
                hw1 hw1Var = this.K;
                final ca7 ca7Var = hw1Var.F5;
                final ca7 ca7Var2 = hw1Var.m4;
                final wv1 wv1Var = hw1Var.D5;
                final long k7 = hw1Var.k7();
                final tca Y6 = this.K.Y6();
                final ca7 ca7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        ko9.this.n0(ca7Var3, c3, E2, B2, a, a2, ca7Var, ca7Var2, wv1Var, z, i, i2, Y6, k7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (ca7Var3 == null && (ws1Var = this.K.a0) != null && (e02Var = ws1Var.O3) != null) {
                    e02Var.v(null, z, i, i2, 0L);
                }
                if (i != 0 && ca7Var3 == null) {
                    this.O0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void y0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            go9 go9Var = (go9) obj;
            if (((Integer) go9Var.getTag()).intValue() == 1) {
                go9Var.setEnabled(z);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
        go9 go9Var = this.r0;
        if (go9Var != null) {
            go9Var.setEnabled(z);
        }
        go9 go9Var2 = this.s0;
        if (go9Var2 != null) {
            go9Var2.setEnabled(z2);
        }
        go9 go9Var3 = this.t0;
        if (go9Var3 != null) {
            go9Var3.setEnabled(z);
        }
        go9 go9Var4 = this.u0;
        if (go9Var4 != null) {
            go9Var4.setEnabled(z);
        }
    }

    public ko9(String str) {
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
        this.N0 = new sn9(this, (byte) 0);
        this.f = str;
    }

    public ko9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new sn9(this, (byte) 0);
        this.b = richMessage;
    }
}
