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
public final class sr9 extends e implements tw7 {
    public qac A0;
    public n54 B0;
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
    public dr9 I0;
    public float J;
    public int J0;
    public zv1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public er9 O0;
    public mr9 P;
    public fe7 P0;
    public ht9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public wq9 S0;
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
    public i02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public tc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public d1c i0;
    public LinearLayout j0;
    public nr9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public or9 q0;
    public fc7 r;
    public or9 r0;
    public zb2 s;
    public or9 s0;
    public or9 t0;
    public or9 u0;
    public or9 v0;
    public ps1 w;
    public FrameLayout w0;
    public final Rect x;
    public fd9 x0;
    public qm0 y;
    public g16 y0;
    public xk3 z0;

    public sr9(Editable editable) {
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
        this.N0 = new zq9(this, (byte) 0);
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
                        return wi6.M0(2131754864, null);
                    }
                    return wi6.M0(2131754859, null);
                }
                return wi6.M0(2131754850, null);
            }
            return wi6.M0(2131754855, null);
        }
        return wi6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return wi6.M0(2131753658, null);
        }
        if (i == 2) {
            return wi6.M0(2131748759, null);
        }
        if (i == 16) {
            return wi6.M0(2131743366, null);
        }
        if (i == 8) {
            return wi6.M0(2131743914, null);
        }
        if (i == 256) {
            return wi6.M0(2131744743, null);
        }
        if (i == 4) {
            return wi6.M0(2131748012, null);
        }
        if (i == 65536) {
            return wi6.M0(2131748975, null);
        }
        if (i == 16384) {
            return wi6.M0(2131743902, null);
        }
        if (i != 32768) {
            return null;
        }
        return wi6.M0(2131743804, null);
    }

    public static void s0(k0c k0cVar, Context context, Runnable runnable, Runnable runnable2) {
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i = nu9.i(context, 1);
        g.N = i;
        ImageView k = ho4.k(context, 2131231611);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = bm.M(80.0f);
        int i2 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        k.setBackground(I);
        r1c.j(k, I, M2, null, k0cVar);
        i.addView(k, n6f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        TextView j = nu9.j(i, textView, n6f.t(-1, -2, 49, 25, 16, 25, 0), context);
        j.setText(bm.W2(wi6.M0(2131754027, null)));
        j.setTextSize(1, 14.0f);
        j.setGravity(17);
        r1c.X(j, i3, k0cVar);
        i.addView(j, n6f.t(-1, -2, 49, 25, 11, 25, 0));
        l61 i4 = m0c.i(24, k0cVar, context, true);
        i4.setText(wi6.M0(2131754028, null));
        i.addView(i4, n6f.t(-1, 48, 49, 14, 31, 14, 0));
        l61 i5 = m0c.i(24, k0cVar, context, false);
        i5.setText(wi6.M0(2131754029, null));
        i.addView(i5, n6f.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i4.setOnClickListener(new ar9(g, runnable2, (byte) 0));
        i5.setOnClickListener(new ar9(g, runnable, (byte) 1));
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
            fd9 fd9Var = this.x0;
            if (z2) {
                fd9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(a73.h).start();
            } else {
                fd9Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            fd9 fd9Var2 = this.x0;
            if (z) {
                i = p0c.k7;
            } else {
                i = p0c.A6;
            }
            r1c.s(fd9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            cd9 animatedDrawable = this.x0.getAnimatedDrawable();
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
        zb2 zb2Var = this.s;
        int[] iArr = this.G;
        zb2Var.getLocationInWindow(iArr);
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

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr9.C0():void");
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
                M3 = bm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new zq9(this, (byte) 1)).start();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(a73Var).withEndAction(new zq9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(a73Var).withEndAction(new zq9(this, (byte) 3)).start();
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
        d1c d1cVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        d1cVar.setVisibility(i3);
        d1c d1cVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        d1cVar2.setAlpha(f4);
        d1c d1cVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        d1cVar3.setScaleX(f5);
        d1c d1cVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        d1cVar4.setScaleY(f6);
        d1c d1cVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(30.0f);
        }
        d1cVar5.setTranslationY(M2);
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
        wq9 wq9Var;
        int max3;
        boolean z8;
        boolean z9;
        qyb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            or9 or9Var = this.v0;
            boolean z10 = false;
            if (or9Var != null) {
                ht9 ht9Var = this.Q;
                int[] L4 = ht9Var.L4();
                if (L4 != null && ht9Var.L3(L4[0], L4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                or9Var.setSelected(z9);
            }
            boolean P3 = this.Q.P3();
            ht9 ht9Var2 = this.Q;
            if (P3) {
                qyb textSelectionHelper2 = ht9Var2.getTextSelectionHelper();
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
                    or9 or9Var2 = (or9) obj;
                    or9Var2.setSelected(this.Q.O3(((Integer) or9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    wq9Var = this.Q.Y4(i, i2);
                } else {
                    wq9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (wq9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), wq9Var.length()));
                }
                or9 or9Var3 = this.r0;
                if (or9Var3 != null) {
                    if (wq9Var != null && max4 < max3 && fx9.h(wq9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    or9Var3.setSelected(z8);
                }
                or9 or9Var4 = this.t0;
                if (or9Var4 != null) {
                    if (wq9Var != null && max4 < max3 && fx9.g(wq9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    or9Var4.setSelected(z10);
                }
                y0(true);
                z0(z7, this.Q.o2());
            } else if (ht9Var2.A3()) {
                qyb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                wq9 w2 = this.Q.w2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (w2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), w2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), w2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    or9 or9Var5 = (or9) obj2;
                    int intValue = ((Integer) or9Var5.getTag()).intValue();
                    if (w2 != null && max < max2 && (w2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    or9Var5.setSelected(z6);
                }
                or9 or9Var6 = this.r0;
                if (or9Var6 != null) {
                    if (w2 != null && max < max2 && fx9.h(w2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    or9Var6.setSelected(z5);
                }
                or9 or9Var7 = this.t0;
                if (or9Var7 != null) {
                    if (w2 != null && max < max2 && fx9.g(w2.getText(), max, max2)) {
                        z10 = true;
                    }
                    or9Var7.setSelected(z10);
                }
                y0(true);
                z0(true, this.Q.o2());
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
                    or9 or9Var8 = (or9) arrayList.get(i14);
                    int intValue2 = ((Integer) or9Var8.getTag()).intValue();
                    if (z && this.Q.N3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    or9Var8.setSelected(z4);
                    i14 = i15;
                }
                y0(!this.Q.M3());
                or9 or9Var9 = this.r0;
                if (or9Var9 != null) {
                    if (z) {
                        Editable R4 = this.Q.R4(i10, i12, i11, i13);
                        if (R4 == null) {
                            h = false;
                        } else {
                            h = fx9.h(R4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            or9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    or9Var9.setSelected(z3);
                }
                or9 or9Var10 = this.t0;
                if (or9Var10 != null) {
                    if (z) {
                        Editable R42 = this.Q.R4(i10, i12, i11, i13);
                        if (R42 == null) {
                            g = false;
                        } else {
                            g = fx9.g(R42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            or9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    or9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                z0(z10, this.Q.o2());
            }
        }
    }

    public final void F0() {
        boolean z;
        float f;
        boolean u2 = this.Q.u2();
        wr9 wr9Var = this.Q.R3;
        if (wr9Var != null && !wr9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(u2);
            ImageView imageView2 = this.W;
            if (u2) {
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
        if (!pk7.u1(this.currentAccount).G4() && !znc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((or9) obj).setPremiumLocked(z);
        }
    }

    public final void H0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean Q3 = this.Q.Q3();
        this.z0.setEnabled(Q3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (Q3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        vu8.t(animate, f, 150L);
    }

    public final or9 Z(int i, int i2, boolean z) {
        int i3;
        or9 or9Var = new or9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            or9Var.d();
            this.O.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(d0(i2));
        this.g0.add(or9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, i3, 0, 0, 0));
        return or9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        or9 or9Var = new or9(i, getResourceProvider(), context);
        if (z) {
            or9Var.d();
            this.O.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(f0(i2));
        or9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(or9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, i3, 0, 0, 0));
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
        ofFloat.addUpdateListener(new br9(this, (byte) 1));
        this.Q0.setInterpolator(a73.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        n54 n54Var = this.B0;
        if (n54Var != null && (layoutParams = (FrameLayout.LayoutParams) n54Var.getLayoutParams()) != null) {
            int g0 = g0();
            mr9 mr9Var = this.P;
            if (mr9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((mr9Var.getMeasuredHeight() - this.P.getPaddingTop()) - bm.M(240.0f)) - this.U0);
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
        this.P = new mr9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
        this.G0 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        ht9 ht9Var = new ht9(context, this.currentAccount, getResourceProvider(), new wh8(this, (byte) 10));
        this.Q = ht9Var;
        ht9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, n6f.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), n6f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            ht9 ht9Var2 = this.Q;
            ArrayList arrayList2 = ht9Var2.t3;
            ht9Var2.s3 = richMessage;
            ht9.a3(arrayList2, richMessage.blocks, ht9Var2.u3);
            ht9Var2.a4();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ht9Var2.E4((vl0) arrayList2.get(i4));
            }
            ht9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                ht9 ht9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = ht9Var3.u3;
                ArrayList arrayList3 = ht9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    ht9.a3(arrayList3, mu9.b(charSequence), hashMap);
                }
                arrayList3.addAll(ht9Var3.F4(ot9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    ht9.a3(arrayList3, mu9.b(charSequence2), hashMap);
                }
                ht9Var3.a4();
                ht9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        wr9 wr9Var = this.Q.R3;
        if (wr9Var != null) {
            wr9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = p0c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), p0c.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, n6f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{p0c.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, n6f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, n6f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231248);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = p0c.c6;
        imageView3.setBackground(new rr9(p0c.X(themedColor, p0c.s(themedColor2, getThemedColor(i6)), bm.M(22.0f), bm.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = p0c.A6;
        k0c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView4, i7, resourceProvider, mode);
        bdf.a(this.U);
        this.U.setContentDescription(wi6.M0(2131754874, null));
        this.U.setOnClickListener(new yq9(this, (byte) 2));
        this.T.addView(this.U, n6f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, n6f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231607);
        this.W.setScaleType(scaleType);
        r1c.R(this.W, p0c.d0(getThemedColor(i6), 1, -1), null, r1c.M(i6), getResourceProvider());
        r1c.s(this.W, i7, getResourceProvider(), mode);
        bdf.a(this.W);
        this.W.setContentDescription(wi6.M0(2131743364, null));
        this.W.setOnClickListener(new yq9(this, (byte) 3));
        this.V.addView(this.W, n6f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231590);
        this.X.setScaleType(scaleType);
        r1c.R(this.X, p0c.d0(getThemedColor(i6), 1, -1), null, r1c.M(i6), getResourceProvider());
        r1c.s(this.X, i7, getResourceProvider(), mode);
        bdf.a(this.X);
        this.X.setContentDescription(wi6.M0(2131745934, null));
        this.X.setOnClickListener(new yq9(this, (byte) 4));
        this.V.addView(this.X, n6f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, n6f.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, n6f.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.a0.addView(this.b0, n6f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new sc(context));
        this.d0.setScaleType(scaleType);
        r1c.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new rr9(p0c.X(getThemedColor(i5), p0c.s(getThemedColor(i5), getThemedColor(i6)), bm.M(22.0f), bm.M(22.0f))));
        this.b0.addView(this.d0, n6f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        bdf.a(this.d0);
        this.d0.setContentDescription(wi6.M0(2131755003, null));
        this.d0.setOnClickListener(new yq9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, n6f.e(-2, 44, 81));
        tc4 tc4Var = new tc4(context, (byte) 1);
        this.e0 = tc4Var;
        tc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new sj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, n6f.c(-1.0f, -1));
        i02 i02Var = new i02(context, 24);
        this.c0 = i02Var;
        i02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        r1c.s(this.c0, i7, getResourceProvider(), mode);
        r1c.R(this.c0, p0c.X(getThemedColor(i5), getThemedColor(i6), bm.M(20.0f), bm.M(20.0f)), r1c.M(i5), r1c.M(i6), getResourceProvider());
        this.c0.j(g02.e, false);
        this.f0.addView(this.c0, n6f.r(38, 38, 16));
        bdf.a(this.c0);
        this.c0.setContentDescription(wi6.M0(2131754880, null));
        this.c0.setOnClickListener(new yq9(this, (byte) 6));
        Z(2131231604, 1, false).setOnClickListener(new b09(this, context, (byte) 8));
        Z(2131231576, 2, true).setOnClickListener(new yq9(this, (byte) 7));
        Z(2131231593, 4, true).setOnClickListener(new yq9(this, (byte) 8));
        Z(2131231578, 7, true).setOnClickListener(new yq9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232519);
        this.h0.setScaleType(scaleType);
        r1c.s(this.h0, i7, getResourceProvider(), mode);
        r1c.R(this.h0, p0c.X(getThemedColor(i5), getThemedColor(i6), bm.M(20.0f), bm.M(20.0f)), r1c.M(i5), r1c.M(i6), getResourceProvider());
        this.f0.addView(this.h0, n6f.t(38, 38, 16, 2, 0, 0, 0));
        bdf.a(this.h0);
        this.h0.setContentDescription(wi6.M0(2131754917, null));
        this.h0.setOnClickListener(new yq9(this, (byte) 11));
        this.b0.addView(frameLayout5, n6f.l(1.0f, 0, 44));
        d1c d1cVar = new d1c((byte) 12, context, this);
        this.i0 = d1cVar;
        d1cVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.i0, n6f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.w0, n6f.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624045, bm.M(16.0f), bm.M(16.0f), null);
        cd9 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        r1c.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, n6f.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, n6f.c(44.0f, -2));
        nr9 nr9Var = new nr9(this, context);
        this.k0 = nr9Var;
        nr9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new sj((byte) 14));
        frameLayout8.addView(this.k0, n6f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, 2131231207, 1, false);
        a0(context, 2131231209, 2, false);
        a0(context, 2131231215, 16, false);
        a0(context, 2131231214, 8, false);
        a0(context, 2131231213, 256, false);
        a0(context, 2131231560, 4, false);
        a0(context, 2131231210, 65536, true);
        a0(context, 2131231591, 16384, true);
        a0(context, 2131231592, 32768, true);
        or9 or9Var = new or9(2131231589, getResourceProvider(), context);
        this.v0 = or9Var;
        or9Var.setContentDescription(wi6.M0(2131746032, null));
        this.v0.setOnClickListener(new yq9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        or9 or9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(or9Var2, n6f.t(38, 38, 16, i, 0, 0, 0));
        or9 or9Var3 = new or9(2131231557, getResourceProvider(), context);
        this.s0 = or9Var3;
        or9Var3.setContentDescription(wi6.M0(2131745600, null));
        this.s0.setOnClickListener(new yq9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        or9 or9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(or9Var4, n6f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.o0.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var5 = new or9(2131231757, getResourceProvider(), context);
        this.r0 = or9Var5;
        or9Var5.setContentDescription(wi6.M0(2131751700, null));
        this.r0.setOnClickListener(new yq9(this, (byte) 14));
        this.o0.addView(this.r0, n6f.r(38, 38, 16));
        or9 or9Var6 = new or9(2131232091, getResourceProvider(), context);
        this.t0 = or9Var6;
        or9Var6.setContentDescription(wi6.M0(2131754857, null));
        this.t0.setOnClickListener(new yq9(this, (byte) 15));
        this.o0.addView(this.t0, n6f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.p0.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var7 = new or9(2131231578, getResourceProvider(), context);
        this.u0 = or9Var7;
        or9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(wi6.M0(2131754859, null));
        this.u0.setOnClickListener(new yq9(this, (byte) 16));
        this.p0.addView(this.u0, n6f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.n0.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, n6f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        or9 or9Var8 = new or9(0, getResourceProvider(), context);
        this.q0 = or9Var8;
        or9Var8.setImageDrawable(new sc(context));
        this.q0.setContentDescription(wi6.M0(2131755003, null));
        this.q0.setOnClickListener(new yq9(this, (byte) 0));
        this.n0.addView(this.q0, n6f.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231510;
        } else if (i0()) {
            i3 = 2131231520;
        } else {
            i3 = 2131232724;
        }
        xk3 xk3Var = new xk3(this, context, i3, getResourceProvider());
        this.z0 = xk3Var;
        xk3Var.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(p0c.Je))));
        bdf.a(this.z0);
        this.b0.addView(this.z0, n6f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(wi6.M0(2131745224, null));
        this.z0.setOnClickListener(new yq9(this, (byte) 1));
        this.z0.setOnLongClickListener(new yt(this, (byte) 13));
        xk3 xk3Var2 = this.z0;
        if (xk3Var2 != null) {
            xk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, bm.m, 0, 0);
        e0();
        D0(0, false);
        F0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new f92(this, (byte) 2));
        G0();
        if (this.e) {
            this.Q.G2();
            this.e = false;
        }
        mr9 mr9Var = this.P;
        this.fragmentView = mr9Var;
        return mr9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.n5) {
            xk3 xk3Var = this.z0;
            if (xk3Var != null) {
                xk3Var.setLocked(j0());
            }
            G0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        n54 n54Var = this.B0;
        if (n54Var != null && (layoutParams = (FrameLayout.LayoutParams) n54Var.getLayoutParams()) != null) {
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
        ht9 ht9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        ht9Var.W3 = i3;
        ht9Var.X3 = i4;
        ht9Var.Y3 = i5;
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
            n54 n54Var = this.B0;
            if (n54Var != null) {
                n54Var.r(false);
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
        n54 n54Var2 = this.B0;
        if (n54Var2 != null) {
            n54Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        i02 i02Var = this.c0;
        if (i02Var != null) {
            i02Var.j(g02.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        zv1 zv1Var;
        if (this.r == null && (zv1Var = this.K) != null && zv1Var.U7()) {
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
        ht9 ht9Var = this.Q;
        if (ht9Var != null && ht9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!pk7.u1(this.currentAccount).G4() && !znc.h(this.currentAccount).p()) {
            ht9 ht9Var = this.Q;
            if (mu9.d(ht9Var.t3, ht9Var.u3)) {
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
        g16 g16Var = this.y0;
        if (g16Var != null) {
            g16Var.v();
            this.y0 = null;
        }
        if (!pk7.u1(this.currentAccount).G4() && !znc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final vl0 U2 = this.Q.U2();
        final g16 L = g16.L(this, view);
        L.h0 = true;
        g16 M = L.M();
        M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 6), false);
        M.k();
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231567, null, wi6.M0(2131754015, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0 + 2);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231568, null, wi6.M0(2131754014, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0 + 1);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231569, null, wi6.M0(2131754013, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231570, null, wi6.M0(2131754012, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0 - 1);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231571, null, wi6.M0(2131754011, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0 - 2);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231572, null, wi6.M0(2131754010, null), new Runnable(this) {
            public final sr9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                g16 g16Var2 = L;
                vl0 vl0Var = U2;
                sr9 sr9Var = this.b;
                switch (b) {
                    case 0:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        return;
                    case 1:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        return;
                    case 2:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        return;
                    case 3:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        return;
                    case 4:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        return;
                    default:
                        sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hqa.T0 - 3);
        if (U2 != null && ht9.G3(U2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        qr9 qr9Var = new qr9(context, 2131231566);
        qr9Var.a(z);
        int i = p0c.A8;
        qr9Var.d = i;
        L.i(z8, 0, qr9Var, wi6.M0(2131754016, null), new j20(L, M, (byte) 10));
        L.B().a.setTypeface(bm.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (wi6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = bm.M(f);
        if (wi6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, bm.M(f2), 0);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231605, null, wi6.M0(2131753973, null), new xq9(this, U2, (byte) 4));
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231589, null, wi6.M0(2131753981, null), new xq9(this, U2, (byte) 5));
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        qr9 qr9Var2 = new qr9(context, 2131231588);
        qr9Var2.a(z);
        qr9Var2.d = i;
        L.i(z11, 0, qr9Var2, wi6.M0(2131753982, null), new xq9(this, U2, (byte) 1));
        c8 B2 = L.B();
        if (wi6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = bm.M(f3);
        if (wi6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, bm.M(f4), 0);
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231560, null, wi6.M0(2131754040, null), new xq9(this, U2, (byte) 2));
        if (U2 != null && (U2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        qr9 qr9Var3 = new qr9(context, 2131231563);
        qr9Var3.a(z);
        qr9Var3.d = i;
        L.i(z13, 0, qr9Var3, wi6.M0(2131754017, null), new xq9(this, U2, (byte) 3));
        c8 B3 = L.B();
        if (wi6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = bm.M(f5);
        if (!wi6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, bm.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        vs9 vs9Var = this.Q.v3;
        if (vs9Var != null && vs9Var.w()) {
            p0();
            return;
        }
        new pp9(this.currentAccount, getResourceProvider(), new gr9(this, (byte) 0), getParentActivity()).show();
    }

    public final void m0(fc7 fc7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, fc7 fc7Var2, fc7 fc7Var3, ov1 ov1Var, boolean z, int i, int i2, zfa zfaVar, long j2) {
        int i3 = this.currentAccount;
        if (fc7Var != null) {
            k5 a = k5.a(i3);
            zv1 zv1Var = this.K;
            wr3 wr3Var = pia.J;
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
                pia.j(pageBlock2, identityHashMap);
            }
            pia.B(a.a).u(fc7Var, richMessage, arrayList4, zv1Var, false);
            return;
        }
        pia.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, fc7Var2, fc7Var3, ov1Var, z, i, i2, zfaVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!znc.h(this.currentAccount).p()) {
            showDialog(new lv8((e) this, 43, true));
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    ht9 ht9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        ht9Var.getClass();
                        return;
                    } else if (ht9Var.getContext() != null) {
                        Utilities.e.b(new yc9(ht9Var, data, (byte) 19));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.h2(intent.getData());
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
                n54 n54Var = this.B0;
                if (n54Var != null) {
                    n54Var.r(false);
                    this.B0.z();
                }
                b0(false);
                return false;
            }
        } else if (this.C0) {
            h0(true);
            return false;
        } else if (!this.Q.J2()) {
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
        if (!bm.S1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            zb2 zb2Var = this.s;
            this.y = zb2Var.r;
            zb2Var.e = false;
            zb2Var.invalidate();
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
            ofFloat.addUpdateListener(new br9(this, (byte) 0));
            ofFloat.addListener(new sa8(this, runnable, (byte) 11));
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
            animatorSet.setInterpolator(a73.h);
            this.P.post(new zt(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.n5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dr9 dr9Var;
        xw7.f(this.currentAccount).n(this, xw7.n5);
        if (!this.W0) {
            t0();
            this.W0 = true;
        }
        er9 er9Var = this.O0;
        if (er9Var != null) {
            this.O0 = null;
            bm.g3(er9Var);
        }
        fe7 fe7Var = this.P0;
        if (fe7Var != null) {
            fe7Var.g();
            this.P0 = null;
        }
        ht9 ht9Var = this.Q;
        if (ht9Var != null) {
            ht9Var.K2();
        }
        qac qacVar = this.A0;
        if (qacVar != null) {
            qacVar.b();
        }
        super.onFragmentDestroy();
        n54 n54Var = this.B0;
        if (n54Var != null) {
            n54Var.A();
        }
        mr9 mr9Var = this.P;
        if (mr9Var != null && (dr9Var = this.I0) != null) {
            mr9Var.r.remove(dr9Var);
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
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        boolean z;
        g16 g16Var;
        hx5 f = bhdVar.a.f(3);
        int i = bhdVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > bm.M(50.0f) && !bm.E && !bm.S1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                pk7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                pk7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (g16Var = this.y0) != null) {
            g16Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return bhd.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = p0c.X5;
            int themedColor = getThemedColor(i);
            int i2 = p0c.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = p0c.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), p0c.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new rr9(p0c.X(getThemedColor(i), p0c.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new rr9(p0c.X(getThemedColor(i), p0c.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                fd9 fd9Var = this.x0;
                if (fd9Var != null) {
                    fd9Var.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i))));
                }
                xk3 xk3Var = this.z0;
                if (xk3Var != null) {
                    xk3Var.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ht9 ht9Var;
        int i;
        ht9 ht9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (ht9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!ht9Var2.c2(i, i2)) {
                ht9Var2.post(new gs9(ht9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (ht9Var = this.Q) != null && !ht9Var.e3()) {
                ht9Var.post(new d92(ht9Var, (byte) 5));
            }
        }
    }

    public final void p0() {
        ys9 k2 = this.Q.k2();
        if (k2 != null) {
            TL_iv.RichMessage a = k2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.k1(a);
            b1Var.b2 = new ah2(k2, (byte) 21);
            b1Var.show();
        }
    }

    public final boolean q0(View view) {
        int i;
        zv1 zv1Var = this.K;
        if (zv1Var != null && this.r == null && !zv1Var.U7() && this.Q.o3() && !this.Q.q3()) {
            if (!this.Q.Q3()) {
                H0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> d3 = this.Q.d3();
            if (!d3.isEmpty()) {
                fe7 fe7Var = this.P0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                    this.P0 = null;
                }
                fe7 fe7Var2 = new fe7(getParentActivity(), getResourceProvider());
                this.P0 = fe7Var2;
                fe7Var2.setOnDismissListener(new qk8(this, (byte) 5));
                long a = this.K.a();
                fc7 fc7Var = this.K.G5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = pk7.u1(this.currentAccount).A1(a);
                tL_message.from_id = pk7.u1(this.currentAccount).A1(znc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = d3;
                richMessage.photos = this.Q.F2();
                tL_message.rich_message.documents = this.Q.C2();
                if (fc7Var != null && !fc7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = fc7Var.i1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                fc7 fc7Var2 = new fc7(this.currentAccount, tL_message, false, false);
                if (fc7Var != null && !fc7Var.p) {
                    fc7Var2.C = fc7Var;
                }
                fc7Var2.B0 = true;
                fc7Var2.d3 = Boolean.TRUE;
                fc7Var2.o0(null);
                fc7Var2.w1 = true;
                this.P0.r(ho4.t(fc7Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                b02 s = this.P0.s(this.z0, true, new yq9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new rr9(p0c.Z(bm.M(22.0f), getThemedColor(p0c.xi))));
                    fe7 fe7Var3 = this.P0;
                    int M = bm.M(44.0f);
                    fe7Var3.p0 = true;
                    fe7Var3.Y = M;
                }
                g16 K = g16.K(this, this.z0);
                boolean D = moc.D(this.K.i());
                if (this.K.L4()) {
                    if (D) {
                        i = 2131745098;
                    } else {
                        i = 2131745449;
                    }
                    K.b(2131232091, wi6.M0(i, null), new fr9(this, a, (byte) 0), false);
                    if (!D && a > 0) {
                        K.b(2131232278, wi6.M0(2131745170, null), new zq9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231517, wi6.M0(2131745167, null), new zq9(this, (byte) 6), false);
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
        ht9 ht9Var = this.Q;
        ht9Var.k4 = ht9Var.U2();
        u22 u22Var = new u22(getParentActivity(), this, false, false, true, getResourceProvider());
        u22Var.d3 = new jr9(this, u22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        u22Var.X0(1, true);
        u22Var.Z(i);
        u22Var.v4 = new ir9(this, u22Var);
        u22Var.Z0 = new ir9(this, u22Var);
        u22Var.Y0 = new kr9(this, u22Var);
        u22Var.v0();
        if (i2 != 0) {
            u22Var.I0(i2);
        }
        u22Var.u(true, false);
        u22Var.show();
    }

    public final boolean t0() {
        TL_iv.RichMessage m2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.u2()) {
            return false;
        }
        if (this.N) {
            m2 = null;
        } else {
            m2 = this.Q.m2();
        }
        if (m2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ps1 ps1Var = this.K.b0;
        if (m2 != null && !this.N) {
            ht9 ht9Var = this.Q;
            if (ht9Var.o3() && !mu9.d(ht9Var.t3, ht9Var.u3) && ps1Var != null) {
                SpannableStringBuilder g = mu9.g(this.Q.t3);
                zv1 zv1Var = ps1Var.E3;
                if (ps1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                sy3.m(spannableStringBuilder, ps1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                if (bnVarArr != null) {
                    for (bn bnVar : bnVarArr) {
                        bnVar.applyFontMetrics(ps1Var.F0.getPaint().getFontMetricsInt(), qm.f());
                    }
                }
                rc9.c(spannableStringBuilder);
                if (zv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    uz6.e0(ps1Var.R).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), charSequenceArr[0], uz6.e0(ps1Var.R).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ps1Var.setRichDraftPreview(null);
                if (ps1Var.F0.getText() != null) {
                    ps1Var.F0.getText().clear();
                }
                ps1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        uz6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        zv1 zv1Var2 = this.K;
        mediaDataController.V1(a, zv1Var2.M5(zv1Var2.G5), "", null, null, null, null, 0L, false, false, m2);
        TL_iv.RichMessage richMessage = m2;
        if (ps1Var == null) {
            return true;
        }
        ps1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final wq9 u0() {
        wq9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wq9 wq9Var = this.S0;
        if (wq9Var != null) {
            return wq9Var;
        }
        return this.Q.T2();
    }

    public final int v0(wq9 wq9Var) {
        if (wq9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != wq9Var) {
            return Math.min(this.T0, wq9Var.length());
        }
        return Math.max(0, wq9Var.getSelectionEnd());
    }

    public final void w0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            ht9 ht9Var = this.Q;
            Objects.requireNonNull(ht9Var);
            s0(getResourceProvider(), parentActivity, new d92(ht9Var, (byte) 0), new zq9(this, (byte) 4));
        } else if (i0()) {
            dk.I(getParentActivity(), this.K.a(), new k59(this, (byte) 5), getResourceProvider());
        } else {
            x0(0, 0, true);
        }
    }

    public final void x0(final int i, final int i2, final boolean z) {
        ps1 ps1Var;
        xz1 xz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            ht9 ht9Var = this.Q;
            Objects.requireNonNull(ht9Var);
            s0(getResourceProvider(), parentActivity, new d92(ht9Var, (byte) 0), new zq9(this, (byte) 4));
        } else if (this.K != null && this.Q.o3() && !this.Q.q3()) {
            if (!this.Q.Q3()) {
                H0();
            } else if (!pk7.u1(this.currentAccount).G4()) {
                ps1 ps1Var2 = this.K.b0;
                if (ps1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ps1Var2.D1(mu9.g(this.Q.t3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList d3 = this.Q.d3();
                if (d3.isEmpty()) {
                    return;
                }
                final ArrayList F2 = this.Q.F2();
                final ArrayList C2 = this.Q.C2();
                final ArrayList a = lu9.a(this.currentAccount, d3);
                final long a2 = this.K.a();
                zv1 zv1Var = this.K;
                final fc7 fc7Var = zv1Var.G5;
                final fc7 fc7Var2 = zv1Var.n4;
                final ov1 ov1Var = zv1Var.E5;
                final long i7 = zv1Var.i7();
                final zfa W6 = this.K.W6();
                final fc7 fc7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        sr9.this.m0(fc7Var3, d3, F2, C2, a, a2, fc7Var, fc7Var2, ov1Var, z, i, i2, W6, i7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (fc7Var3 == null && (ps1Var = this.K.b0) != null && (xz1Var = ps1Var.O3) != null) {
                    xz1Var.u(null, z, i, i2, 0L);
                }
                if (i != 0 && fc7Var3 == null) {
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
            or9 or9Var = (or9) obj;
            if (((Integer) or9Var.getTag()).intValue() == 1) {
                or9Var.setEnabled(z);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
        or9 or9Var = this.r0;
        if (or9Var != null) {
            or9Var.setEnabled(z);
        }
        or9 or9Var2 = this.s0;
        if (or9Var2 != null) {
            or9Var2.setEnabled(z2);
        }
        or9 or9Var3 = this.t0;
        if (or9Var3 != null) {
            or9Var3.setEnabled(z);
        }
        or9 or9Var4 = this.u0;
        if (or9Var4 != null) {
            or9Var4.setEnabled(z);
        }
    }

    public sr9(String str) {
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
        this.N0 = new zq9(this, (byte) 0);
        this.f = str;
    }

    public sr9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new zq9(this, (byte) 0);
        this.b = richMessage;
    }
}
