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
public final class rl9 extends e implements kr7 {
    public v2c A0;
    public w34 B0;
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
    public el9 I0;
    public float J;
    public int J0;
    public ov1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public fl9 O0;
    public ll9 P;
    public z97 P0;
    public in9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public xk9 S0;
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
    public wz1 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public fb4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public stb i0;
    public LinearLayout j0;
    public ml9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public nl9 q0;
    public z77 r;
    public nl9 r0;
    public bb2 s;
    public nl9 s0;
    public nl9 t0;
    public nl9 u0;
    public nl9 v0;
    public as1 w;
    public FrameLayout w0;
    public final Rect x;
    public w69 x0;
    public ul0 y;
    public hx5 y0;
    public ij3 z0;

    public rl9(Editable editable) {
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
        this.N0 = new al9(this, (byte) 0);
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
                        return ue6.M0(2131754864, null);
                    }
                    return ue6.M0(2131754859, null);
                }
                return ue6.M0(2131754850, null);
            }
            return ue6.M0(2131754855, null);
        }
        return ue6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return ue6.M0(2131753656, null);
        }
        if (i == 2) {
            return ue6.M0(2131748833, null);
        }
        if (i == 16) {
            return ue6.M0(2131743531, null);
        }
        if (i == 8) {
            return ue6.M0(2131744077, null);
        }
        if (i == 256) {
            return ue6.M0(2131744906, null);
        }
        if (i == 4) {
            return ue6.M0(2131748093, null);
        }
        if (i == 65536) {
            return ue6.M0(2131749049, null);
        }
        if (i == 16384) {
            return ue6.M0(2131744065, null);
        }
        if (i != 32768) {
            return null;
        }
        return ue6.M0(2131743967, null);
    }

    public static void r0(atb atbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final yx0 h = nm9.h(1, atbVar, context, false);
        LinearLayout i = nm9.i(context, 1);
        h.N = i;
        ImageView k = nf4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = gl.M(80.0f);
        int i2 = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.v0(i2, atbVar));
        ytb M2 = cub.M(i2);
        k.setBackground(K);
        cub.j(k, K, M2, null, atbVar);
        i.addView(k, vxe.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i3 = etb.G6;
        cub.X(textView, i3, atbVar);
        TextView m = zo8.m(i, textView, vxe.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(gl.T2(ue6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        cub.X(m, i3, atbVar);
        i.addView(m, vxe.t(-1, -2, 49, 25, 11, 25, 0));
        o51 i4 = psb.i(24, atbVar, context, true);
        i4.setText(ue6.M0(2131754028, null));
        i.addView(i4, vxe.t(-1, 48, 49, 14, 31, 14, 0));
        o51 i5 = psb.i(24, atbVar, context, false);
        i5.setText(ue6.M0(2131754029, null));
        i.addView(i5, vxe.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                yx0 yx0Var = h;
                switch (b) {
                    case 0:
                        yx0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        yx0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
        i5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable;
                yx0 yx0Var = h;
                switch (b) {
                    case 0:
                        yx0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        yx0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        bb2 bb2Var = this.s;
        int[] iArr = this.G;
        bb2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - gl.M(16.0f)));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl9.B0():void");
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
                M3 = gl.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new al9(this, (byte) 1)).start();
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
                M4 = gl.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(q53Var).withEndAction(new al9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(q53Var).withEndAction(new al9(this, (byte) 3)).start();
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
            M = gl.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        stb stbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        stbVar.setVisibility(i3);
        stb stbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        stbVar2.setAlpha(f4);
        stb stbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        stbVar3.setScaleX(f5);
        stb stbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        stbVar4.setScaleY(f6);
        stb stbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(30.0f);
        }
        stbVar5.setTranslationY(M2);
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
        xk9 xk9Var;
        int max3;
        boolean z8;
        boolean z9;
        grb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            nl9 nl9Var = this.v0;
            boolean z10 = false;
            if (nl9Var != null) {
                in9 in9Var = this.Q;
                int[] J4 = in9Var.J4();
                if (J4 != null && in9Var.J3(J4[0], J4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                nl9Var.setSelected(z9);
            }
            boolean N3 = this.Q.N3();
            in9 in9Var2 = this.Q;
            if (N3) {
                grb textSelectionHelper2 = in9Var2.getTextSelectionHelper();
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
                    nl9 nl9Var2 = (nl9) obj;
                    nl9Var2.setSelected(this.Q.M3(((Integer) nl9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    xk9Var = this.Q.W4(i, i2);
                } else {
                    xk9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (xk9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), xk9Var.length()));
                }
                nl9 nl9Var3 = this.r0;
                if (nl9Var3 != null) {
                    if (xk9Var != null && max4 < max3 && gr9.h(xk9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    nl9Var3.setSelected(z8);
                }
                nl9 nl9Var4 = this.t0;
                if (nl9Var4 != null) {
                    if (xk9Var != null && max4 < max3 && gr9.g(xk9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    nl9Var4.setSelected(z10);
                }
                x0(true);
                y0(z7, this.Q.m2());
            } else if (in9Var2.y3()) {
                grb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                xk9 u2 = this.Q.u2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (u2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), u2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), u2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    nl9 nl9Var5 = (nl9) obj2;
                    int intValue = ((Integer) nl9Var5.getTag()).intValue();
                    if (u2 != null && max < max2 && (u2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    nl9Var5.setSelected(z6);
                }
                nl9 nl9Var6 = this.r0;
                if (nl9Var6 != null) {
                    if (u2 != null && max < max2 && gr9.h(u2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    nl9Var6.setSelected(z5);
                }
                nl9 nl9Var7 = this.t0;
                if (nl9Var7 != null) {
                    if (u2 != null && max < max2 && gr9.g(u2.getText(), max, max2)) {
                        z10 = true;
                    }
                    nl9Var7.setSelected(z10);
                }
                x0(true);
                y0(true, this.Q.m2());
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
                    nl9 nl9Var8 = (nl9) arrayList.get(i14);
                    int intValue2 = ((Integer) nl9Var8.getTag()).intValue();
                    if (z && this.Q.L3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nl9Var8.setSelected(z4);
                    i14 = i15;
                }
                x0(!this.Q.K3());
                nl9 nl9Var9 = this.r0;
                if (nl9Var9 != null) {
                    if (z) {
                        Editable P4 = this.Q.P4(i10, i12, i11, i13);
                        if (P4 == null) {
                            h = false;
                        } else {
                            h = gr9.h(P4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            nl9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    nl9Var9.setSelected(z3);
                }
                nl9 nl9Var10 = this.t0;
                if (nl9Var10 != null) {
                    if (z) {
                        Editable P42 = this.Q.P4(i10, i12, i11, i13);
                        if (P42 == null) {
                            g = false;
                        } else {
                            g = gr9.g(P42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            nl9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    nl9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                y0(z10, this.Q.m2());
            }
        }
    }

    public final void E0() {
        boolean z;
        float f;
        boolean s2 = this.Q.s2();
        vl9 vl9Var = this.Q.R3;
        if (vl9Var != null && !vl9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(s2);
            ImageView imageView2 = this.W;
            if (s2) {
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
        if (!fg7.s1(this.currentAccount).D4() && !dgc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nl9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean O3 = this.Q.O3();
        this.z0.setEnabled(O3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (O3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zo8.s(animate, f, 150L);
    }

    public final nl9 Z(int i, int i2, boolean z) {
        int i3;
        nl9 nl9Var = new nl9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            nl9Var.d();
            this.O.add(nl9Var);
        }
        nl9Var.setTag(Integer.valueOf(i2));
        nl9Var.setContentDescription(d0(i2));
        this.g0.add(nl9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(nl9Var, vxe.t(38, 38, 16, i3, 0, 0, 0));
        return nl9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        nl9 nl9Var = new nl9(i, getResourceProvider(), context);
        if (z) {
            nl9Var.d();
            this.O.add(nl9Var);
        }
        nl9Var.setTag(Integer.valueOf(i2));
        nl9Var.setContentDescription(f0(i2));
        nl9Var.setOnClickListener(new w0(this, i2, (byte) 23));
        this.m0.add(nl9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(nl9Var, vxe.t(38, 38, 16, i3, 0, 0, 0));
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
        ofFloat.addUpdateListener(new cl9(this, (byte) 1));
        this.Q0.setInterpolator(q53.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        w34 w34Var = this.B0;
        if (w34Var != null && (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) != null) {
            int g0 = g0();
            ll9 ll9Var = this.P;
            if (ll9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((ll9Var.getMeasuredHeight() - this.P.getPaddingTop()) - gl.M(240.0f)) - this.U0);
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
        this.P = new ll9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = fg7.d1().getInt("kbd_height", gl.M(200.0f));
        this.G0 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        in9 in9Var = new in9(context, this.currentAccount, getResourceProvider(), new bc9(this, (byte) 4));
        this.Q = in9Var;
        in9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, vxe.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), vxe.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            in9 in9Var2 = this.Q;
            ArrayList arrayList2 = in9Var2.t3;
            in9Var2.s3 = richMessage;
            in9.Y2(arrayList2, richMessage.blocks, in9Var2.u3);
            in9Var2.Y3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                in9Var2.C4((xk0) arrayList2.get(i4));
            }
            in9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                in9 in9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = in9Var3.u3;
                ArrayList arrayList3 = in9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    in9.Y2(arrayList3, oo9.b(charSequence), hashMap);
                }
                arrayList3.addAll(in9Var3.D4(pn9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    in9.Y2(arrayList3, oo9.b(charSequence2), hashMap);
                }
                in9Var3.Y3();
                in9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        vl9 vl9Var = this.Q.R3;
        if (vl9Var != null) {
            vl9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = etb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), etb.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, vxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{etb.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, vxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, vxe.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = etb.i6;
        imageView3.setBackground(new ql9(etb.Z(themedColor, etb.v(themedColor2, getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = etb.G6;
        atb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView4, i7, resourceProvider, mode);
        g4f.a(this.U);
        this.U.setContentDescription(ue6.M0(2131754874, null));
        this.U.setOnClickListener(new zk9(this, (byte) 2));
        this.T.addView(this.U, vxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, vxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        cub.R(this.W, etb.f0(getThemedColor(i6), 1, -1), null, cub.M(i6), getResourceProvider());
        cub.s(this.W, i7, getResourceProvider(), mode);
        g4f.a(this.W);
        this.W.setContentDescription(ue6.M0(2131743529, null));
        this.W.setOnClickListener(new zk9(this, (byte) 3));
        this.V.addView(this.W, vxe.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        cub.R(this.X, etb.f0(getThemedColor(i6), 1, -1), null, cub.M(i6), getResourceProvider());
        cub.s(this.X, i7, getResourceProvider(), mode);
        g4f.a(this.X);
        this.X.setContentDescription(ue6.M0(2131746056, null));
        this.X.setOnClickListener(new zk9(this, (byte) 4));
        this.V.addView(this.X, vxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, vxe.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, vxe.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.a0.addView(this.b0, vxe.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new gc(context));
        this.d0.setScaleType(scaleType);
        cub.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new ql9(etb.Z(getThemedColor(i5), etb.v(getThemedColor(i5), getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        this.b0.addView(this.d0, vxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        g4f.a(this.d0);
        this.d0.setContentDescription(ue6.M0(2131755003, null));
        this.d0.setOnClickListener(new zk9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, vxe.e(-2, 44, 81));
        fb4 fb4Var = new fb4(context, (byte) 1);
        this.e0 = fb4Var;
        fb4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new xi((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, vxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.c0 = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        cub.s(this.c0, i7, getResourceProvider(), mode);
        cub.R(this.c0, etb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), cub.M(i5), cub.M(i6), getResourceProvider());
        this.c0.j(uz1.e, false);
        this.f0.addView(this.c0, vxe.r(38, 38, 16));
        g4f.a(this.c0);
        this.c0.setContentDescription(ue6.M0(2131754880, null));
        this.c0.setOnClickListener(new zk9(this, (byte) 6));
        Z(2131231602, 1, false).setOnClickListener(new f29(this, context, (byte) 6));
        Z(2131231574, 2, true).setOnClickListener(new zk9(this, (byte) 7));
        Z(2131231591, 4, true).setOnClickListener(new zk9(this, (byte) 8));
        Z(2131231576, 7, true).setOnClickListener(new zk9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232509);
        this.h0.setScaleType(scaleType);
        cub.s(this.h0, i7, getResourceProvider(), mode);
        cub.R(this.h0, etb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), cub.M(i5), cub.M(i6), getResourceProvider());
        this.f0.addView(this.h0, vxe.t(38, 38, 16, 2, 0, 0, 0));
        g4f.a(this.h0);
        this.h0.setContentDescription(ue6.M0(2131754917, null));
        this.h0.setOnClickListener(new zk9(this, (byte) 11));
        this.b0.addView(frameLayout5, vxe.l(1.0f, 0, 44));
        stb stbVar = new stb((byte) 13, context, this);
        this.i0 = stbVar;
        stbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.i0, vxe.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.w0, vxe.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624043, gl.M(16.0f), gl.M(16.0f), null);
        t69 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        cub.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, vxe.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, vxe.c(44.0f, -2));
        ml9 ml9Var = new ml9(this, context);
        this.k0 = ml9Var;
        ml9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new xi((byte) 14));
        frameLayout8.addView(this.k0, vxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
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
        nl9 nl9Var = new nl9(2131231587, getResourceProvider(), context);
        this.v0 = nl9Var;
        nl9Var.setContentDescription(ue6.M0(2131746154, null));
        this.v0.setOnClickListener(new zk9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        nl9 nl9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(nl9Var2, vxe.t(38, 38, 16, i, 0, 0, 0));
        nl9 nl9Var3 = new nl9(2131231555, getResourceProvider(), context);
        this.s0 = nl9Var3;
        nl9Var3.setContentDescription(ue6.M0(2131745725, null));
        this.s0.setOnClickListener(new zk9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        nl9 nl9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(nl9Var4, vxe.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.o0.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, vxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        nl9 nl9Var5 = new nl9(2131231752, getResourceProvider(), context);
        this.r0 = nl9Var5;
        nl9Var5.setContentDescription(ue6.M0(2131751701, null));
        this.r0.setOnClickListener(new zk9(this, (byte) 14));
        this.o0.addView(this.r0, vxe.r(38, 38, 16));
        nl9 nl9Var6 = new nl9(2131232085, getResourceProvider(), context);
        this.t0 = nl9Var6;
        nl9Var6.setContentDescription(ue6.M0(2131754857, null));
        this.t0.setOnClickListener(new zk9(this, (byte) 15));
        this.o0.addView(this.t0, vxe.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.p0.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, vxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        nl9 nl9Var7 = new nl9(2131231576, getResourceProvider(), context);
        this.u0 = nl9Var7;
        nl9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(ue6.M0(2131754859, null));
        this.u0.setOnClickListener(new zk9(this, (byte) 16));
        this.p0.addView(this.u0, vxe.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.n0.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, vxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        nl9 nl9Var8 = new nl9(0, getResourceProvider(), context);
        this.q0 = nl9Var8;
        nl9Var8.setImageDrawable(new gc(context));
        this.q0.setContentDescription(ue6.M0(2131755003, null));
        this.q0.setOnClickListener(new zk9(this, (byte) 0));
        this.n0.addView(this.q0, vxe.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (i0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232714;
        }
        ij3 ij3Var = new ij3(this, context, i3, getResourceProvider());
        this.z0 = ij3Var;
        ij3Var.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(etb.Pe))));
        g4f.a(this.z0);
        this.b0.addView(this.z0, vxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(ue6.M0(2131745355, null));
        this.z0.setOnClickListener(new zk9(this, (byte) 1));
        this.z0.setOnLongClickListener(new xs(this, (byte) 13));
        ij3 ij3Var2 = this.z0;
        if (ij3Var2 != null) {
            ij3Var2.setLocked(j0());
        }
        this.P.setPadding(0, gl.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.E2();
            this.e = false;
        }
        ll9 ll9Var = this.P;
        this.fragmentView = ll9Var;
        return ll9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.i5) {
            ij3 ij3Var = this.z0;
            if (ij3Var != null) {
                ij3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        w34 w34Var = this.B0;
        if (w34Var != null && (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, gl.M(60.0f), 0, gl.M(110.0f) + max);
        in9 in9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        in9Var.W3 = i3;
        in9Var.X3 = i4;
        in9Var.Y3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int g0() {
        int i;
        Point point = gl.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return gl.M(200.0f);
        }
        return i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            w34 w34Var = this.B0;
            if (w34Var != null) {
                w34Var.r(false);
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
        w34 w34Var2 = this.B0;
        if (w34Var2 != null) {
            w34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        wz1 wz1Var = this.c0;
        if (wz1Var != null) {
            wz1Var.j(uz1.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        ov1 ov1Var;
        if (this.r == null && (ov1Var = this.K) != null && ov1Var.W7()) {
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
        in9 in9Var = this.Q;
        if (in9Var != null && in9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!fg7.s1(this.currentAccount).D4() && !dgc.h(this.currentAccount).p()) {
            in9 in9Var = this.Q;
            if (oo9.d(in9Var.t3, in9Var.u3)) {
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
        hx5 hx5Var = this.y0;
        if (hx5Var != null) {
            hx5Var.v();
            this.y0 = null;
        }
        if (!fg7.s1(this.currentAccount).D4() && !dgc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final xk0 S2 = this.Q.S2();
        final hx5 L = hx5.L(this, view);
        L.b0 = true;
        hx5 M = L.M();
        M.b(2131231246, ue6.M0(2131753741, null), new jo1(L, (byte) 10), false);
        M.k();
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, ue6.M0(2131754015, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0 + 2);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, ue6.M0(2131754014, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0 + 1);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, ue6.M0(2131754013, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, ue6.M0(2131754012, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0 - 1);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, ue6.M0(2131754011, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0 - 2);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, ue6.M0(2131754010, null), new Runnable(this) {
            public final rl9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                hx5 hx5Var2 = L;
                xk0 xk0Var = S2;
                rl9 rl9Var = this.b;
                switch (b) {
                    case 0:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        hx5Var2.v();
                        return;
                    case 1:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        hx5Var2.v();
                        return;
                    case 2:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        hx5Var2.v();
                        return;
                    case 3:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        hx5Var2.v();
                        return;
                    case 4:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        hx5Var2.v();
                        return;
                    default:
                        rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        hx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, wja.S0 - 3);
        if (S2 != null && in9.E3(S2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        pl9 pl9Var = new pl9(context, 2131231564);
        pl9Var.a(z);
        int i = etb.G8;
        pl9Var.d = i;
        L.i(z8, 0, pl9Var, ue6.M0(2131754016, null), new m10(L, M, (byte) 10));
        L.B().a.setTypeface(gl.o());
        a8 B = L.B();
        float f6 = 9.0f;
        if (ue6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = gl.M(f);
        if (ue6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, gl.M(f2), 0);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, ue6.M0(2131753973, null), new yk9(this, S2, (byte) 4));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, ue6.M0(2131753981, null), new yk9(this, S2, (byte) 5));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        pl9 pl9Var2 = new pl9(context, 2131231586);
        pl9Var2.a(z);
        pl9Var2.d = i;
        L.i(z11, 0, pl9Var2, ue6.M0(2131753982, null), new yk9(this, S2, (byte) 1));
        a8 B2 = L.B();
        if (ue6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = gl.M(f3);
        if (ue6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, gl.M(f4), 0);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, ue6.M0(2131754040, null), new yk9(this, S2, (byte) 2));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        pl9 pl9Var3 = new pl9(context, 2131231561);
        pl9Var3.a(z);
        pl9Var3.d = i;
        L.i(z13, 0, pl9Var3, ue6.M0(2131754017, null), new yk9(this, S2, (byte) 3));
        a8 B3 = L.B();
        if (ue6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = gl.M(f5);
        if (!ue6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, gl.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        wm9 wm9Var = this.Q.v3;
        if (wm9Var != null && wm9Var.w()) {
            o0();
            return;
        }
        new qj9(this.currentAccount, getResourceProvider(), new vl7(this, (byte) 29), getParentActivity()).show();
    }

    public final void m0(z77 z77Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, z77 z77Var2, z77 z77Var3, dv1 dv1Var, boolean z, int i, int i2, y9a y9aVar, long j2) {
        int i3 = this.currentAccount;
        if (z77Var != null) {
            k5 a = k5.a(i3);
            ov1 ov1Var = this.K;
            zp3 zp3Var = oca.J;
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
                oca.j(pageBlock2, identityHashMap);
            }
            oca.B(a.a).u(z77Var, richMessage, arrayList4, ov1Var, false);
            return;
        }
        oca.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, z77Var2, z77Var3, dv1Var, z, i, i2, y9aVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!dgc.h(this.currentAccount).p()) {
            showDialog(new op8((e) this, 43, true));
        }
    }

    public final void o0() {
        zm9 i2 = this.Q.i2();
        if (i2 != null) {
            TL_iv.RichMessage a = i2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new wf2(i2, (byte) 20);
            b1Var.show();
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    in9 in9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        in9Var.getClass();
                        return;
                    } else if (in9Var.getContext() != null) {
                        Utilities.e.c(new b49(in9Var, data, (byte) 25));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.f2(intent.getData());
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
                w34 w34Var = this.B0;
                if (w34Var != null) {
                    w34Var.r(false);
                    this.B0.z();
                }
                b0(false);
                return false;
            }
        } else if (this.C0) {
            h0(true);
            return false;
        } else if (!this.Q.H2()) {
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
        if (!gl.P1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            bb2 bb2Var = this.s;
            this.y = bb2Var.r;
            bb2Var.e = false;
            bb2Var.invalidate();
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
            ofFloat.addUpdateListener(new cl9(this, (byte) 0));
            ofFloat.addListener(new ki8(this, runnable, (byte) 9));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -gl.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(q53.h);
            this.P.post(new ys(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.i5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        el9 el9Var;
        or7.f(this.currentAccount).n(this, or7.i5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        fl9 fl9Var = this.O0;
        if (fl9Var != null) {
            this.O0 = null;
            gl.d3(fl9Var);
        }
        z97 z97Var = this.P0;
        if (z97Var != null) {
            z97Var.g();
            this.P0 = null;
        }
        in9 in9Var = this.Q;
        if (in9Var != null) {
            in9Var.I2();
        }
        v2c v2cVar = this.A0;
        if (v2cVar != null) {
            v2cVar.a();
        }
        super.onFragmentDestroy();
        w34 w34Var = this.B0;
        if (w34Var != null) {
            w34Var.A();
        }
        ll9 ll9Var = this.P;
        if (ll9Var != null && (el9Var = this.I0) != null) {
            ll9Var.r.remove(el9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = gl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override
    public final f8d onInsetsInternal(View view, f8d f8dVar) {
        boolean z;
        hx5 hx5Var;
        kt5 f = f8dVar.a.f(3);
        int i = f8dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > gl.M(50.0f) && !gl.E && !gl.P1()) {
            Point point = gl.q;
            if (point.x > point.y) {
                this.G0 = i2;
                fg7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                fg7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (hx5Var = this.y0) != null) {
            hx5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return f8d.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = etb.d6;
            int themedColor = getThemedColor(i);
            int i2 = etb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = etb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), etb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new ql9(etb.Z(getThemedColor(i), etb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new ql9(etb.Z(getThemedColor(i), etb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                w69 w69Var = this.x0;
                if (w69Var != null) {
                    w69Var.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                ij3 ij3Var = this.z0;
                if (ij3Var != null) {
                    ij3Var.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        in9 in9Var;
        int i;
        in9 in9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (in9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!in9Var2.a2(i, i2)) {
                in9Var2.post(new fm9(in9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (in9Var = this.Q) != null && !in9Var.c3()) {
                in9Var.post(new o82(in9Var, (byte) 5));
            }
        }
    }

    public final boolean p0(View view) {
        int i;
        ov1 ov1Var = this.K;
        if (ov1Var != null && this.r == null && !ov1Var.W7() && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> b3 = this.Q.b3();
            if (!b3.isEmpty()) {
                z97 z97Var = this.P0;
                if (z97Var != null) {
                    z97Var.f(false);
                    this.P0 = null;
                }
                z97 z97Var2 = new z97(getParentActivity(), getResourceProvider());
                this.P0 = z97Var2;
                z97Var2.setOnDismissListener(new te8(this, (byte) 5));
                long a = this.K.a();
                z77 z77Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = fg7.s1(this.currentAccount).y1(a);
                tL_message.from_id = fg7.s1(this.currentAccount).y1(dgc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = b3;
                richMessage.photos = this.Q.D2();
                tL_message.rich_message.documents = this.Q.A2();
                if (z77Var != null && !z77Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = z77Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                z77 z77Var2 = new z77(this.currentAccount, tL_message, false, false);
                if (z77Var != null && !z77Var.p) {
                    z77Var2.C = z77Var;
                }
                z77Var2.B0 = true;
                z77Var2.W2 = Boolean.TRUE;
                z77Var2.n0(null);
                z77Var2.w1 = true;
                this.P0.r(nf4.u(z77Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                pz1 s = this.P0.s(this.z0, true, new zk9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new ql9(etb.b0(gl.M(22.0f), getThemedColor(etb.Fi))));
                    z97 z97Var3 = this.P0;
                    int M = gl.M(44.0f);
                    z97Var3.p0 = true;
                    z97Var3.Y = M;
                }
                hx5 K = hx5.K(this, this.z0);
                boolean D = rgc.D(this.K.i());
                if (this.K.M4()) {
                    if (D) {
                        i = 2131745229;
                    } else {
                        i = 2131745574;
                    }
                    K.b(2131232085, ue6.M0(i, null), new ht(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232272, ue6.M0(2131745301, null), new al9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, ue6.M0(2131745298, null), new al9(this, (byte) 6), false);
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
        in9 in9Var = this.Q;
        in9Var.k4 = in9Var.S2();
        j22 j22Var = new j22(getParentActivity(), this, false, false, true, getResourceProvider());
        j22Var.d3 = new il9(this, j22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        j22Var.X0(1, true);
        j22Var.a0(i);
        j22Var.v4 = new hl9(this, j22Var);
        j22Var.Z0 = new hl9(this, j22Var);
        j22Var.Y0 = new jl9(this, j22Var);
        j22Var.v0();
        if (i2 != 0) {
            j22Var.I0(i2);
        }
        j22Var.u(true, false);
        j22Var.show();
    }

    public final boolean s0() {
        TL_iv.RichMessage k2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.s2()) {
            return false;
        }
        if (this.N) {
            k2 = null;
        } else {
            k2 = this.Q.k2();
        }
        if (k2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        as1 as1Var = this.K.a0;
        if (k2 != null && !this.N) {
            in9 in9Var = this.Q;
            if (in9Var.m3() && !oo9.d(in9Var.t3, in9Var.u3) && as1Var != null) {
                SpannableStringBuilder g = oo9.g(this.Q.t3);
                ov1 ov1Var = as1Var.E3;
                if (as1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                yw3.m(spannableStringBuilder, as1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                if (gmVarArr != null) {
                    for (gm gmVar : gmVarArr) {
                        gmVar.applyFontMetrics(as1Var.F0.getPaint().getFontMetricsInt(), vl.f());
                    }
                }
                j69.c(spannableStringBuilder);
                if (ov1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    nv6.d0(as1Var.R).U1(ov1Var.a(), ov1Var.N5(ov1Var.F5), charSequenceArr[0], nv6.d0(as1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                as1Var.setRichDraftPreview(null);
                if (as1Var.F0.getText() != null) {
                    as1Var.F0.getText().clear();
                }
                as1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        nv6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        ov1 ov1Var2 = this.K;
        mediaDataController.U1(a, ov1Var2.N5(ov1Var2.F5), "", null, null, null, null, 0L, false, false, k2);
        TL_iv.RichMessage richMessage = k2;
        if (as1Var == null) {
            return true;
        }
        as1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final xk9 t0() {
        xk9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        xk9 xk9Var = this.S0;
        if (xk9Var != null) {
            return xk9Var;
        }
        return this.Q.R2();
    }

    public final int u0(xk9 xk9Var) {
        if (xk9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != xk9Var) {
            return Math.min(this.T0, xk9Var.length());
        }
        return Math.max(0, xk9Var.getSelectionEnd());
    }

    public final void v0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            in9 in9Var = this.Q;
            Objects.requireNonNull(in9Var);
            r0(getResourceProvider(), parentActivity, new o82(in9Var, (byte) 0), new al9(this, (byte) 4));
        } else if (i0()) {
            ij.I(getParentActivity(), this.K.a(), new xm8(this, (byte) 8), getResourceProvider());
        } else {
            w0(0, 0, true);
        }
    }

    public final void w0(final int i, final int i2, final boolean z) {
        as1 as1Var;
        mz1 mz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            in9 in9Var = this.Q;
            Objects.requireNonNull(in9Var);
            r0(getResourceProvider(), parentActivity, new o82(in9Var, (byte) 0), new al9(this, (byte) 4));
        } else if (this.K != null && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                G0();
            } else if (!fg7.s1(this.currentAccount).D4()) {
                as1 as1Var2 = this.K.a0;
                if (as1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    as1Var2.D1(oo9.g(this.Q.t3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList b3 = this.Q.b3();
                if (b3.isEmpty()) {
                    return;
                }
                final ArrayList D2 = this.Q.D2();
                final ArrayList A2 = this.Q.A2();
                final ArrayList a = no9.a(this.currentAccount, b3);
                final long a2 = this.K.a();
                ov1 ov1Var = this.K;
                final z77 z77Var = ov1Var.F5;
                final z77 z77Var2 = ov1Var.m4;
                final dv1 dv1Var = ov1Var.D5;
                final long j7 = ov1Var.j7();
                final y9a X6 = this.K.X6();
                final z77 z77Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        rl9.this.m0(z77Var3, b3, D2, A2, a, a2, z77Var, z77Var2, dv1Var, z, i, i2, X6, j7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (z77Var3 == null && (as1Var = this.K.a0) != null && (mz1Var = as1Var.O3) != null) {
                    mz1Var.w(null, z, i, i2, 0L);
                }
                if (i != 0 && z77Var3 == null) {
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
            nl9 nl9Var = (nl9) obj;
            if (((Integer) nl9Var.getTag()).intValue() == 1) {
                nl9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        nl9 nl9Var = this.r0;
        if (nl9Var != null) {
            nl9Var.setEnabled(z);
        }
        nl9 nl9Var2 = this.s0;
        if (nl9Var2 != null) {
            nl9Var2.setEnabled(z2);
        }
        nl9 nl9Var3 = this.t0;
        if (nl9Var3 != null) {
            nl9Var3.setEnabled(z);
        }
        nl9 nl9Var4 = this.u0;
        if (nl9Var4 != null) {
            nl9Var4.setEnabled(z);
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
            w69 w69Var = this.x0;
            if (z2) {
                w69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
            } else {
                w69Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            w69 w69Var2 = this.x0;
            if (z) {
                i = etb.q7;
            } else {
                i = etb.G6;
            }
            cub.s(w69Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            t69 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public rl9(String str) {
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
        this.N0 = new al9(this, (byte) 0);
        this.f = str;
    }

    public rl9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new al9(this, (byte) 0);
        this.b = richMessage;
    }
}
