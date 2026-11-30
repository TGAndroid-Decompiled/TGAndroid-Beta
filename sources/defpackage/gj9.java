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
public final class gj9 extends e implements ap7 {
    public gr2 A0;
    public x24 B0;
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
    public ti9 I0;
    public float J;
    public int J0;
    public cv1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public ui9 O0;
    public aj9 P;
    public x77 P0;
    public xk9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public mi9 S0;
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
    public lz1 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public ea4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public drb i0;
    public LinearLayout j0;
    public bj9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public cj9 q0;
    public y57 r;
    public cj9 r0;
    public ga2 s;
    public cj9 s0;
    public cj9 t0;
    public cj9 u0;
    public cj9 v0;
    public pr1 w;
    public FrameLayout w0;
    public final Rect x;
    public m49 x0;
    public jl0 y;
    public gv5 y0;
    public mi3 z0;

    public gj9(Editable editable) {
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
        this.N0 = new pi9(this, (byte) 0);
        this.a = editable;
    }

    public static String b0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return sc6.M0(2131754864, null);
                    }
                    return sc6.M0(2131754859, null);
                }
                return sc6.M0(2131754850, null);
            }
            return sc6.M0(2131754855, null);
        }
        return sc6.M0(2131754849, null);
    }

    public static String d0(int i) {
        if (i == 1) {
            return sc6.M0(2131753656, null);
        }
        if (i == 2) {
            return sc6.M0(2131748833, null);
        }
        if (i == 16) {
            return sc6.M0(2131743536, null);
        }
        if (i == 8) {
            return sc6.M0(2131744082, null);
        }
        if (i == 256) {
            return sc6.M0(2131744911, null);
        }
        if (i == 4) {
            return sc6.M0(2131748096, null);
        }
        if (i == 65536) {
            return sc6.M0(2131749049, null);
        }
        if (i == 16384) {
            return sc6.M0(2131744070, null);
        }
        if (i != 32768) {
            return null;
        }
        return sc6.M0(2131743972, null);
    }

    public static void p0(kqb kqbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j = ck9.j(context, 1);
        h.O = j;
        ImageView k = me4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = gl.M(80.0f);
        int i = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        k.setBackground(K);
        nrb.j(k, K, M2, null, kqbVar);
        j.addView(k, que.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        TextView m = km8.m(j, textView, que.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(gl.T2(sc6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        nrb.X(m, i2, kqbVar);
        j.addView(m, que.t(-1, -2, 49, 25, 11, 25, 0));
        d51 i3 = mqb.i(24, kqbVar, context, true);
        i3.setText(sc6.M0(2131754028, null));
        j.addView(i3, que.t(-1, 48, 49, 14, 31, 14, 0));
        d51 i4 = mqb.i(24, kqbVar, context, false);
        i4.setText(sc6.M0(2131754029, null));
        j.addView(i4, que.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                nx0 nx0Var = h;
                switch (b) {
                    case 0:
                        nx0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        nx0Var.dismiss();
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
                nx0 nx0Var = h;
                switch (b) {
                    case 0:
                        nx0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        nx0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj9.A0():void");
    }

    public final void B0(int i, boolean z) {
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
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new pi9(this, (byte) 1)).start();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(t43Var).withEndAction(new pi9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(t43Var).withEndAction(new pi9(this, (byte) 3)).start();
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
        drb drbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        drbVar.setVisibility(i3);
        drb drbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        drbVar2.setAlpha(f4);
        drb drbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        drbVar3.setScaleX(f5);
        drb drbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        drbVar4.setScaleY(f6);
        drb drbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(30.0f);
        }
        drbVar5.setTranslationY(M2);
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

    public final void C0() {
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
        mi9 mi9Var;
        int max3;
        boolean z8;
        boolean z9;
        qob textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            cj9 cj9Var = this.v0;
            boolean z10 = false;
            if (cj9Var != null) {
                xk9 xk9Var = this.Q;
                int[] G4 = xk9Var.G4();
                if (G4 != null && xk9Var.G3(G4[0], G4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                cj9Var.setSelected(z9);
            }
            boolean K3 = this.Q.K3();
            xk9 xk9Var2 = this.Q;
            if (K3) {
                qob textSelectionHelper2 = xk9Var2.getTextSelectionHelper();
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
                    cj9 cj9Var2 = (cj9) obj;
                    cj9Var2.setSelected(this.Q.J3(((Integer) cj9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    mi9Var = this.Q.T4(i, i2);
                } else {
                    mi9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (mi9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), mi9Var.length()));
                }
                cj9 cj9Var3 = this.r0;
                if (cj9Var3 != null) {
                    if (mi9Var != null && max4 < max3 && uo9.h(mi9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    cj9Var3.setSelected(z8);
                }
                cj9 cj9Var4 = this.t0;
                if (cj9Var4 != null) {
                    if (mi9Var != null && max4 < max3 && uo9.g(mi9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    cj9Var4.setSelected(z10);
                }
                w0(true);
                x0(z7, this.Q.j2());
            } else if (xk9Var2.v3()) {
                qob textSelectionHelper3 = this.Q.getTextSelectionHelper();
                mi9 r2 = this.Q.r2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (r2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), r2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), r2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    cj9 cj9Var5 = (cj9) obj2;
                    int intValue = ((Integer) cj9Var5.getTag()).intValue();
                    if (r2 != null && max < max2 && (r2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    cj9Var5.setSelected(z6);
                }
                cj9 cj9Var6 = this.r0;
                if (cj9Var6 != null) {
                    if (r2 != null && max < max2 && uo9.h(r2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    cj9Var6.setSelected(z5);
                }
                cj9 cj9Var7 = this.t0;
                if (cj9Var7 != null) {
                    if (r2 != null && max < max2 && uo9.g(r2.getText(), max, max2)) {
                        z10 = true;
                    }
                    cj9Var7.setSelected(z10);
                }
                w0(true);
                x0(true, this.Q.j2());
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
                    cj9 cj9Var8 = (cj9) arrayList.get(i14);
                    int intValue2 = ((Integer) cj9Var8.getTag()).intValue();
                    if (z && this.Q.I3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    cj9Var8.setSelected(z4);
                    i14 = i15;
                }
                w0(!this.Q.H3());
                cj9 cj9Var9 = this.r0;
                if (cj9Var9 != null) {
                    if (z) {
                        Editable M4 = this.Q.M4(i10, i12, i11, i13);
                        if (M4 == null) {
                            h = false;
                        } else {
                            h = uo9.h(M4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            cj9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    cj9Var9.setSelected(z3);
                }
                cj9 cj9Var10 = this.t0;
                if (cj9Var10 != null) {
                    if (z) {
                        Editable M42 = this.Q.M4(i10, i12, i11, i13);
                        if (M42 == null) {
                            g = false;
                        } else {
                            g = uo9.g(M42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            cj9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    cj9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                x0(z10, this.Q.j2());
            }
        }
    }

    public final void D0() {
        boolean z;
        float f;
        boolean p2 = this.Q.p2();
        kj9 kj9Var = this.Q.R3;
        if (kj9Var != null && !kj9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(p2);
            ImageView imageView2 = this.W;
            if (p2) {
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

    public final void E0() {
        boolean z;
        int i = 0;
        if (!ce7.s1(this.currentAccount).D4() && !pdc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cj9) obj).setPremiumLocked(z);
        }
    }

    public final void F0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean L3 = this.Q.L3();
        this.z0.setEnabled(L3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (L3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        km8.s(animate, f, 150L);
    }

    public final cj9 X(int i, int i2, boolean z) {
        int i3;
        cj9 cj9Var = new cj9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            cj9Var.d();
            this.O.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(b0(i2));
        this.g0.add(cj9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(cj9Var, que.t(38, 38, 16, i3, 0, 0, 0));
        return cj9Var;
    }

    public final void Y(Context context, int i, int i2, boolean z) {
        int i3;
        cj9 cj9Var = new cj9(i, getResourceProvider(), context);
        if (z) {
            cj9Var.d();
            this.O.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(d0(i2));
        cj9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(cj9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(cj9Var, que.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void Z(boolean z) {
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
        ofFloat.addUpdateListener(new ri9(this, (byte) 1));
        this.Q0.setInterpolator(t43.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void a0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        x24 x24Var = this.B0;
        if (x24Var != null && (layoutParams = (FrameLayout.LayoutParams) x24Var.getLayoutParams()) != null) {
            int e0 = e0();
            aj9 aj9Var = this.P;
            if (aj9Var == null) {
                max = e0();
            } else {
                max = Math.max(e0(), ((aj9Var.getMeasuredHeight() - this.P.getPaddingTop()) - gl.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - e0) * this.R0) + e0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.B0.setLayoutParams(layoutParams);
            }
        }
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        x24 x24Var = this.B0;
        if (x24Var != null && (layoutParams = (FrameLayout.LayoutParams) x24Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        a0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, gl.M(60.0f), 0, gl.M(110.0f) + max);
        xk9 xk9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        xk9Var.W3 = i3;
        xk9Var.X3 = i4;
        xk9Var.Y3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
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
        this.P = new aj9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = ce7.d1().getInt("kbd_height", gl.M(200.0f));
        this.G0 = ce7.d1().getInt("kbd_height_land3", gl.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        xk9 xk9Var = new xk9(context, this.currentAccount, getResourceProvider(), new r29(this, (byte) 5));
        this.Q = xk9Var;
        xk9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, que.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), que.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            xk9 xk9Var2 = this.Q;
            ArrayList arrayList2 = xk9Var2.t3;
            xk9Var2.s3 = richMessage;
            xk9.V2(arrayList2, richMessage.blocks, xk9Var2.u3);
            xk9Var2.V3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                xk9Var2.z4((mk0) arrayList2.get(i4));
            }
            xk9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                xk9 xk9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = xk9Var3.u3;
                ArrayList arrayList3 = xk9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    xk9.V2(arrayList3, cm9.b(charSequence), hashMap);
                }
                arrayList3.addAll(xk9Var3.A4(el9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    xk9.V2(arrayList3, cm9.b(charSequence2), hashMap);
                }
                xk9Var3.V3();
                xk9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        kj9 kj9Var = this.Q.R3;
        if (kj9Var != null) {
            kj9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = pqb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), pqb.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, que.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{pqb.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, que.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, que.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = pqb.i6;
        imageView3.setBackground(new fj9(pqb.Z(themedColor, pqb.v(themedColor2, getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = pqb.G6;
        kqb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView4, i7, resourceProvider, mode);
        g1f.a(this.U);
        this.U.setContentDescription(sc6.M0(2131754874, null));
        this.U.setOnClickListener(new oi9(this, (byte) 2));
        this.T.addView(this.U, que.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, que.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        nrb.R(this.W, pqb.f0(getThemedColor(i6), 1, -1), null, nrb.M(i6), getResourceProvider());
        nrb.s(this.W, i7, getResourceProvider(), mode);
        g1f.a(this.W);
        this.W.setContentDescription(sc6.M0(2131743534, null));
        this.W.setOnClickListener(new oi9(this, (byte) 3));
        this.V.addView(this.W, que.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        nrb.R(this.X, pqb.f0(getThemedColor(i6), 1, -1), null, nrb.M(i6), getResourceProvider());
        nrb.s(this.X, i7, getResourceProvider(), mode);
        g1f.a(this.X);
        this.X.setContentDescription(sc6.M0(2131746061, null));
        this.X.setOnClickListener(new oi9(this, (byte) 4));
        this.V.addView(this.X, que.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, que.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, que.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.a0.addView(this.b0, que.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new gc(context));
        this.d0.setScaleType(scaleType);
        nrb.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new fj9(pqb.Z(getThemedColor(i5), pqb.v(getThemedColor(i5), getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        this.b0.addView(this.d0, que.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        g1f.a(this.d0);
        this.d0.setContentDescription(sc6.M0(2131755003, null));
        this.d0.setOnClickListener(new oi9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, que.e(-2, 44, 81));
        ea4 ea4Var = new ea4(context, (byte) 1);
        this.e0 = ea4Var;
        ea4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new xi((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, que.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.c0 = lz1Var;
        lz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        nrb.s(this.c0, i7, getResourceProvider(), mode);
        nrb.R(this.c0, pqb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), nrb.M(i5), nrb.M(i6), getResourceProvider());
        this.c0.j(jz1.e, false);
        this.f0.addView(this.c0, que.r(38, 38, 16));
        g1f.a(this.c0);
        this.c0.setContentDescription(sc6.M0(2131754880, null));
        this.c0.setOnClickListener(new oi9(this, (byte) 6));
        X(2131231602, 1, false).setOnClickListener(new sz8(this, context, (byte) 6));
        X(2131231574, 2, true).setOnClickListener(new oi9(this, (byte) 7));
        X(2131231591, 4, true).setOnClickListener(new oi9(this, (byte) 8));
        X(2131231576, 7, true).setOnClickListener(new oi9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232508);
        this.h0.setScaleType(scaleType);
        nrb.s(this.h0, i7, getResourceProvider(), mode);
        nrb.R(this.h0, pqb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), nrb.M(i5), nrb.M(i6), getResourceProvider());
        this.f0.addView(this.h0, que.t(38, 38, 16, 2, 0, 0, 0));
        g1f.a(this.h0);
        this.h0.setContentDescription(sc6.M0(2131754917, null));
        this.h0.setOnClickListener(new oi9(this, (byte) 11));
        this.b0.addView(frameLayout5, que.l(1.0f, 0, 44));
        drb drbVar = new drb((byte) 13, context, this);
        this.i0 = drbVar;
        drbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.i0, que.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.w0, que.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624043, gl.M(16.0f), gl.M(16.0f), null);
        j49 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        nrb.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, que.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, que.c(44.0f, -2));
        bj9 bj9Var = new bj9(this, context);
        this.k0 = bj9Var;
        bj9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new xi((byte) 14));
        frameLayout8.addView(this.k0, que.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        Y(context, 2131231205, 1, false);
        Y(context, 2131231207, 2, false);
        Y(context, 2131231213, 16, false);
        Y(context, 2131231212, 8, false);
        Y(context, 2131231211, 256, false);
        Y(context, 2131231558, 4, false);
        Y(context, 2131231208, 65536, true);
        Y(context, 2131231589, 16384, true);
        Y(context, 2131231590, 32768, true);
        cj9 cj9Var = new cj9(2131231587, getResourceProvider(), context);
        this.v0 = cj9Var;
        cj9Var.setContentDescription(sc6.M0(2131746159, null));
        this.v0.setOnClickListener(new oi9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        cj9 cj9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(cj9Var2, que.t(38, 38, 16, i, 0, 0, 0));
        cj9 cj9Var3 = new cj9(2131231555, getResourceProvider(), context);
        this.s0 = cj9Var3;
        cj9Var3.setContentDescription(sc6.M0(2131745730, null));
        this.s0.setOnClickListener(new oi9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        cj9 cj9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(cj9Var4, que.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.o0.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var5 = new cj9(2131231752, getResourceProvider(), context);
        this.r0 = cj9Var5;
        cj9Var5.setContentDescription(sc6.M0(2131751701, null));
        this.r0.setOnClickListener(new oi9(this, (byte) 14));
        this.o0.addView(this.r0, que.r(38, 38, 16));
        cj9 cj9Var6 = new cj9(2131232085, getResourceProvider(), context);
        this.t0 = cj9Var6;
        cj9Var6.setContentDescription(sc6.M0(2131754857, null));
        this.t0.setOnClickListener(new oi9(this, (byte) 15));
        this.o0.addView(this.t0, que.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.p0.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var7 = new cj9(2131231576, getResourceProvider(), context);
        this.u0 = cj9Var7;
        cj9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(sc6.M0(2131754859, null));
        this.u0.setOnClickListener(new oi9(this, (byte) 16));
        this.p0.addView(this.u0, que.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.n0.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, que.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        cj9 cj9Var8 = new cj9(0, getResourceProvider(), context);
        this.q0 = cj9Var8;
        cj9Var8.setImageDrawable(new gc(context));
        this.q0.setContentDescription(sc6.M0(2131755003, null));
        this.q0.setOnClickListener(new oi9(this, (byte) 0));
        this.n0.addView(this.q0, que.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (g0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232713;
        }
        mi3 mi3Var = new mi3(this, context, i3, getResourceProvider());
        this.z0 = mi3Var;
        mi3Var.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(pqb.Pe))));
        g1f.a(this.z0);
        this.b0.addView(this.z0, que.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(sc6.M0(2131745360, null));
        this.z0.setOnClickListener(new oi9(this, (byte) 1));
        this.z0.setOnLongClickListener(new ys(this, (byte) 13));
        mi3 mi3Var2 = this.z0;
        if (mi3Var2 != null) {
            mi3Var2.setLocked(h0());
        }
        this.P.setPadding(0, gl.m, 0, 0);
        c0();
        B0(0, false);
        D0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new u72(this, (byte) 2));
        E0();
        if (this.e) {
            this.Q.B2();
            this.e = false;
        }
        aj9 aj9Var = this.P;
        this.fragmentView = aj9Var;
        return aj9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.i5) {
            mi3 mi3Var = this.z0;
            if (mi3Var != null) {
                mi3Var.setLocked(h0());
            }
            E0();
        }
    }

    public final int e0() {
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

    public final void f0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            x24 x24Var = this.B0;
            if (x24Var != null) {
                x24Var.r(false);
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
        x24 x24Var2 = this.B0;
        if (x24Var2 != null) {
            x24Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            c0();
        }
        lz1 lz1Var = this.c0;
        if (lz1Var != null) {
            lz1Var.j(jz1.e, z);
        }
    }

    public final boolean g0() {
        cv1 cv1Var;
        if (this.r == null && (cv1Var = this.K) != null && cv1Var.W7()) {
            return true;
        }
        return false;
    }

    public final boolean h0() {
        if (!ce7.s1(this.currentAccount).D4() && !pdc.h(this.currentAccount).p()) {
            xk9 xk9Var = this.Q;
            if (cm9.d(xk9Var.t3, xk9Var.u3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, View view) {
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
        gv5 gv5Var = this.y0;
        if (gv5Var != null) {
            gv5Var.v();
            this.y0 = null;
        }
        if (!ce7.s1(this.currentAccount).D4() && !pdc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final mk0 P2 = this.Q.P2();
        final gv5 L = gv5.L(this, view);
        L.b0 = true;
        gv5 M = L.M();
        M.b(2131231246, sc6.M0(2131753741, null), new xn1(L, (byte) 10), false);
        M.k();
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, sc6.M0(2131754015, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0 + 2);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, sc6.M0(2131754014, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0 + 1);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, sc6.M0(2131754013, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, sc6.M0(2131754012, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0 - 1);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, sc6.M0(2131754011, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0 - 2);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, sc6.M0(2131754010, null), new Runnable(this) {
            public final gj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                gv5 gv5Var2 = L;
                mk0 mk0Var = P2;
                gj9 gj9Var = this.b;
                switch (b) {
                    case 0:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        gv5Var2.v();
                        return;
                    case 1:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        gv5Var2.v();
                        return;
                    case 2:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        gv5Var2.v();
                        return;
                    case 3:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        gv5Var2.v();
                        return;
                    case 4:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        gv5Var2.v();
                        return;
                    default:
                        gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        gv5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, kha.S0 - 3);
        if (P2 != null && xk9.B3(P2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        ej9 ej9Var = new ej9(context, 2131231564);
        ej9Var.a(z);
        int i = pqb.G8;
        ej9Var.d = i;
        L.i(z8, 0, ej9Var, sc6.M0(2131754016, null), new b10(L, M, (byte) 9));
        L.B().a.setTypeface(gl.o());
        a8 B = L.B();
        float f6 = 9.0f;
        if (sc6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = gl.M(f);
        if (sc6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, gl.M(f2), 0);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, sc6.M0(2131753973, null), new ni9(this, P2, (byte) 4));
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, sc6.M0(2131753981, null), new ni9(this, P2, (byte) 5));
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        ej9 ej9Var2 = new ej9(context, 2131231586);
        ej9Var2.a(z);
        ej9Var2.d = i;
        L.i(z11, 0, ej9Var2, sc6.M0(2131753982, null), new ni9(this, P2, (byte) 1));
        a8 B2 = L.B();
        if (sc6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = gl.M(f3);
        if (sc6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, gl.M(f4), 0);
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, sc6.M0(2131754040, null), new ni9(this, P2, (byte) 2));
        if (P2 != null && (P2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        ej9 ej9Var3 = new ej9(context, 2131231561);
        ej9Var3.a(z);
        ej9Var3.d = i;
        L.i(z13, 0, ej9Var3, sc6.M0(2131754017, null), new ni9(this, P2, (byte) 3));
        a8 B3 = L.B();
        if (sc6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = gl.M(f5);
        if (!sc6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, gl.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        xk9 xk9Var = this.Q;
        if (xk9Var != null && xk9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        lk9 lk9Var = this.Q.v3;
        if (lk9Var != null && lk9Var.w()) {
            m0();
            return;
        }
        new fh9(this.currentAccount, getResourceProvider(), new sj7(this, (byte) 29), getParentActivity()).show();
    }

    public final void k0(y57 y57Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, y57 y57Var2, y57 y57Var3, ru1 ru1Var, boolean z, int i, int i2, n7a n7aVar, long j2) {
        int i3 = this.currentAccount;
        if (y57Var != null) {
            k5 a = k5.a(i3);
            cv1 cv1Var = this.K;
            dp3 dp3Var = eaa.J;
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
                eaa.j(pageBlock2, identityHashMap);
            }
            eaa.B(a.a).u(y57Var, richMessage, arrayList4, cv1Var, false);
            return;
        }
        eaa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, y57Var2, y57Var3, ru1Var, z, i, i2, n7aVar, 0L, j2, 0L);
    }

    public final void l0() {
        if (!pdc.h(this.currentAccount).p()) {
            showDialog(new an8((e) this, 43, true));
        }
    }

    public final void m0() {
        ok9 f2 = this.Q.f2();
        if (f2 != null) {
            TL_iv.RichMessage a = f2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.p1(a);
            b1Var.f2 = new cf2(f2, (byte) 20);
            b1Var.show();
        }
    }

    public final boolean n0(View view) {
        int i;
        cv1 cv1Var = this.K;
        if (cv1Var != null && this.r == null && !cv1Var.W7() && this.Q.j3() && !this.Q.l3()) {
            if (!this.Q.L3()) {
                F0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> Y2 = this.Q.Y2();
            if (!Y2.isEmpty()) {
                x77 x77Var = this.P0;
                if (x77Var != null) {
                    x77Var.f(false);
                    this.P0 = null;
                }
                x77 x77Var2 = new x77(getParentActivity(), getResourceProvider());
                this.P0 = x77Var2;
                x77Var2.setOnDismissListener(new gn8(this, (byte) 4));
                long a = this.K.a();
                y57 y57Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ce7.s1(this.currentAccount).y1(a);
                tL_message.from_id = ce7.s1(this.currentAccount).y1(pdc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = Y2;
                richMessage.photos = this.Q.A2();
                tL_message.rich_message.documents = this.Q.x2();
                if (y57Var != null && !y57Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = y57Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                y57 y57Var2 = new y57(this.currentAccount, tL_message, false, false);
                if (y57Var != null && !y57Var.p) {
                    y57Var2.C = y57Var;
                }
                y57Var2.B0 = true;
                y57Var2.W2 = Boolean.TRUE;
                y57Var2.n0(null);
                y57Var2.w1 = true;
                this.P0.r(me4.t(y57Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                ez1 s = this.P0.s(this.z0, true, new oi9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(pqb.Fi))));
                    x77 x77Var3 = this.P0;
                    int M = gl.M(44.0f);
                    x77Var3.p0 = true;
                    x77Var3.Y = M;
                }
                gv5 K = gv5.K(this, this.z0);
                boolean D = cec.D(this.K.h());
                if (this.K.L4()) {
                    if (D) {
                        i = 2131745234;
                    } else {
                        i = 2131745579;
                    }
                    K.b(2131232085, sc6.M0(i, null), new jt(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232272, sc6.M0(2131745306, null), new pi9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, sc6.M0(2131745303, null), new pi9(this, (byte) 6), false);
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

    public final void o0(int i, int i2) {
        xk9 xk9Var = this.Q;
        xk9Var.k4 = xk9Var.P2();
        s12 s12Var = new s12(getParentActivity(), this, false, false, true, getResourceProvider());
        s12Var.W3 = new xi9(this, s12Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.g0();
        s12Var.u1(1, true);
        s12Var.Q0(i);
        s12Var.t4 = new wi9(this, s12Var);
        s12Var.S1 = new wi9(this, s12Var);
        s12Var.R1 = new yi9(this, s12Var);
        s12Var.a1();
        if (i2 != 0) {
            s12Var.k1(i2);
        }
        s12Var.w0(true);
        s12Var.show();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    xk9 xk9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        xk9Var.getClass();
                        return;
                    } else if (xk9Var.getContext() != null) {
                        Utilities.e.c(new v19(xk9Var, data, (byte) 23));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.c2(intent.getData());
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
                x24 x24Var = this.B0;
                if (x24Var != null) {
                    x24Var.r(false);
                    this.B0.z();
                }
                Z(false);
                return false;
            }
        } else if (this.C0) {
            f0(true);
            return false;
        } else if (!this.Q.E2()) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        if (!z && !this.W0) {
            q0();
            this.W0 = true;
        }
        if (!gl.P1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ga2 ga2Var = this.s;
            this.y = ga2Var.r;
            ga2Var.e = false;
            ga2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.p2.setVisibility(4);
            z0();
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
            ofFloat.addUpdateListener(new ri9(this, (byte) 0));
            ofFloat.addListener(new xf8(this, runnable, (byte) 9));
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
            animatorSet.setInterpolator(t43.h);
            this.P.post(new zs(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.i5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ti9 ti9Var;
        ep7.f(this.currentAccount).n(this, ep7.i5);
        if (!this.W0) {
            q0();
            this.W0 = true;
        }
        ui9 ui9Var = this.O0;
        if (ui9Var != null) {
            this.O0 = null;
            gl.d3(ui9Var);
        }
        x77 x77Var = this.P0;
        if (x77Var != null) {
            x77Var.g();
            this.P0 = null;
        }
        xk9 xk9Var = this.Q;
        if (xk9Var != null) {
            xk9Var.F2();
        }
        gr2 gr2Var = this.A0;
        if (gr2Var != null) {
            gr2Var.n();
        }
        super.onFragmentDestroy();
        x24 x24Var = this.B0;
        if (x24Var != null) {
            x24Var.A();
        }
        aj9 aj9Var = this.P;
        if (aj9Var != null && (ti9Var = this.I0) != null) {
            aj9Var.r.remove(ti9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = gl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        c0();
    }

    @Override
    public final i5d onInsetsInternal(View view, i5d i5dVar) {
        boolean z;
        gv5 gv5Var;
        lr5 f = i5dVar.a.f(3);
        int i = i5dVar.a.f(8).d;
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
                ce7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                ce7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            f0(false);
        }
        if (!this.H0 && z2 && (gv5Var = this.y0) != null) {
            gv5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return i5d.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = pqb.d6;
            int themedColor = getThemedColor(i);
            int i2 = pqb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = pqb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), pqb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new fj9(pqb.Z(getThemedColor(i), pqb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new fj9(pqb.Z(getThemedColor(i), pqb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                m49 m49Var = this.x0;
                if (m49Var != null) {
                    m49Var.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                mi3 mi3Var = this.z0;
                if (mi3Var != null) {
                    mi3Var.setBackground(new fj9(pqb.b0(gl.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        xk9 xk9Var;
        int i;
        xk9 xk9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (xk9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!xk9Var2.X1(i, i2)) {
                xk9Var2.post(new uj9(xk9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (xk9Var = this.Q) != null && !xk9Var.Z2()) {
                xk9Var.post(new s72(xk9Var, (byte) 5));
            }
        }
    }

    public final boolean q0() {
        TL_iv.RichMessage h2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.p2()) {
            return false;
        }
        if (this.N) {
            h2 = null;
        } else {
            h2 = this.Q.h2();
        }
        if (h2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        pr1 pr1Var = this.K.a0;
        if (h2 != null && !this.N) {
            xk9 xk9Var = this.Q;
            if (xk9Var.j3() && !cm9.d(xk9Var.t3, xk9Var.u3) && pr1Var != null) {
                SpannableStringBuilder g = cm9.g(this.Q.t3);
                cv1 cv1Var = pr1Var.E3;
                if (pr1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                yv3.m(spannableStringBuilder, pr1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                if (gmVarArr != null) {
                    for (gm gmVar : gmVarArr) {
                        gmVar.applyFontMetrics(pr1Var.F0.getPaint().getFontMetricsInt(), vl.f());
                    }
                }
                z39.c(spannableStringBuilder);
                if (cv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    ot6.d0(pr1Var.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), charSequenceArr[0], ot6.d0(pr1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                pr1Var.setRichDraftPreview(null);
                if (pr1Var.F0.getText() != null) {
                    pr1Var.F0.getText().clear();
                }
                pr1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        ot6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        cv1 cv1Var2 = this.K;
        mediaDataController.U1(a, cv1Var2.M5(cv1Var2.F5), "", null, null, null, null, 0L, false, false, h2);
        TL_iv.RichMessage richMessage = h2;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final mi9 r0() {
        mi9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        mi9 mi9Var = this.S0;
        if (mi9Var != null) {
            return mi9Var;
        }
        return this.Q.O2();
    }

    public final int s0(mi9 mi9Var) {
        if (mi9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != mi9Var) {
            return Math.min(this.T0, mi9Var.length());
        }
        return Math.max(0, mi9Var.getSelectionEnd());
    }

    public final void t0() {
        if (h0()) {
            Activity parentActivity = getParentActivity();
            xk9 xk9Var = this.Q;
            Objects.requireNonNull(xk9Var);
            p0(getResourceProvider(), parentActivity, new s72(xk9Var, (byte) 0), new pi9(this, (byte) 4));
        } else if (g0()) {
            ij.J(getParentActivity(), this.K.a(), new us8(this, (byte) 7), getResourceProvider());
        } else {
            u0(0, 0, true);
        }
    }

    public final void u0(final int i, final int i2, final boolean z) {
        pr1 pr1Var;
        az1 az1Var;
        if (h0()) {
            Activity parentActivity = getParentActivity();
            xk9 xk9Var = this.Q;
            Objects.requireNonNull(xk9Var);
            p0(getResourceProvider(), parentActivity, new s72(xk9Var, (byte) 0), new pi9(this, (byte) 4));
        } else if (this.K != null && this.Q.j3() && !this.Q.l3()) {
            if (!this.Q.L3()) {
                F0();
            } else if (!ce7.s1(this.currentAccount).D4()) {
                pr1 pr1Var2 = this.K.a0;
                if (pr1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pr1Var2.D1(cm9.g(this.Q.t3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList Y2 = this.Q.Y2();
                if (Y2.isEmpty()) {
                    return;
                }
                final ArrayList A2 = this.Q.A2();
                final ArrayList x2 = this.Q.x2();
                final ArrayList a = bm9.a(this.currentAccount, Y2);
                final long a2 = this.K.a();
                cv1 cv1Var = this.K;
                final y57 y57Var = cv1Var.F5;
                final y57 y57Var2 = cv1Var.m4;
                final ru1 ru1Var = cv1Var.D5;
                final long j7 = cv1Var.j7();
                final n7a W6 = this.K.W6();
                final y57 y57Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        gj9.this.k0(y57Var3, Y2, A2, x2, a, a2, y57Var, y57Var2, ru1Var, z, i, i2, W6, j7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (y57Var3 == null && (pr1Var = this.K.a0) != null && (az1Var = pr1Var.O3) != null) {
                    az1Var.x(null, z, i, i2, 0L);
                }
                if (i != 0 && y57Var3 == null) {
                    this.O0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void w0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cj9 cj9Var = (cj9) obj;
            if (((Integer) cj9Var.getTag()).intValue() == 1) {
                cj9Var.setEnabled(z);
            }
        }
    }

    public final void x0(boolean z, boolean z2) {
        cj9 cj9Var = this.r0;
        if (cj9Var != null) {
            cj9Var.setEnabled(z);
        }
        cj9 cj9Var2 = this.s0;
        if (cj9Var2 != null) {
            cj9Var2.setEnabled(z2);
        }
        cj9 cj9Var3 = this.t0;
        if (cj9Var3 != null) {
            cj9Var3.setEnabled(z);
        }
        cj9 cj9Var4 = this.u0;
        if (cj9Var4 != null) {
            cj9Var4.setEnabled(z);
        }
    }

    public final void y0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.K0 != z || !z2) {
            this.K0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            m49 m49Var = this.x0;
            if (z2) {
                m49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
            } else {
                m49Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            m49 m49Var2 = this.x0;
            if (z) {
                i = pqb.q7;
            } else {
                i = pqb.G6;
            }
            nrb.s(m49Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            j49 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public final void z0() {
        ga2 ga2Var = this.s;
        int[] iArr = this.G;
        ga2Var.getLocationInWindow(iArr);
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

    public gj9(String str) {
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
        this.N0 = new pi9(this, (byte) 0);
        this.f = str;
    }

    public gj9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new pi9(this, (byte) 0);
        this.b = richMessage;
    }
}
