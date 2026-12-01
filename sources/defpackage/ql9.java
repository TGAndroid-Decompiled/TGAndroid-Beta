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
public final class ql9 extends e implements jr7 {
    public t2c A0;
    public x34 B0;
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
    public dl9 I0;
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
    public el9 O0;
    public kl9 P;
    public aa7 P0;
    public hn9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public wk9 S0;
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
    public gb4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public qtb i0;
    public LinearLayout j0;
    public ll9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public ml9 q0;
    public a87 r;
    public ml9 r0;
    public bb2 s;
    public ml9 s0;
    public ml9 t0;
    public ml9 u0;
    public ml9 v0;
    public as1 w;
    public FrameLayout w0;
    public final Rect x;
    public u69 x0;
    public ul0 y;
    public ix5 y0;
    public ij3 z0;

    public ql9(Editable editable) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.a = editable;
    }

    public static String c0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return ve6.M0(2131754864, null);
                    }
                    return ve6.M0(2131754859, null);
                }
                return ve6.M0(2131754850, null);
            }
            return ve6.M0(2131754855, null);
        }
        return ve6.M0(2131754849, null);
    }

    public static String e0(int i) {
        if (i == 1) {
            return ve6.M0(2131753656, null);
        }
        if (i == 2) {
            return ve6.M0(2131748833, null);
        }
        if (i == 16) {
            return ve6.M0(2131743536, null);
        }
        if (i == 8) {
            return ve6.M0(2131744082, null);
        }
        if (i == 256) {
            return ve6.M0(2131744911, null);
        }
        if (i == 4) {
            return ve6.M0(2131748096, null);
        }
        if (i == 65536) {
            return ve6.M0(2131749049, null);
        }
        if (i == 16384) {
            return ve6.M0(2131744070, null);
        }
        if (i != 32768) {
            return null;
        }
        return ve6.M0(2131743972, null);
    }

    public static void q0(ysb ysbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i = mm9.i(context, 1);
        h.N = i;
        ImageView k = of4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = gl.M(80.0f);
        int i2 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i2, ysbVar));
        wtb M2 = aub.M(i2);
        k.setBackground(K);
        aub.j(k, K, M2, null, ysbVar);
        i.addView(k, uxe.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i3 = ctb.G6;
        aub.X(textView, i3, ysbVar);
        TextView m = yo8.m(i, textView, uxe.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(gl.T2(ve6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        aub.X(m, i3, ysbVar);
        i.addView(m, uxe.t(-1, -2, 49, 25, 11, 25, 0));
        o51 i4 = nsb.i(24, ysbVar, context, true);
        i4.setText(ve6.M0(2131754028, null));
        i.addView(i4, uxe.t(-1, 48, 49, 14, 31, 14, 0));
        o51 i5 = nsb.i(24, ysbVar, context, false);
        i5.setText(ve6.M0(2131754029, null));
        i.addView(i5, uxe.t(-1, 48, 49, 14, 2, 14, 6));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql9.A0():void");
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 1)).start();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 3)).start();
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
        qtb qtbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        qtbVar.setVisibility(i3);
        qtb qtbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        qtbVar2.setAlpha(f4);
        qtb qtbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        qtbVar3.setScaleX(f5);
        qtb qtbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        qtbVar4.setScaleY(f6);
        qtb qtbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(30.0f);
        }
        qtbVar5.setTranslationY(M2);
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
        wk9 wk9Var;
        int max3;
        boolean z8;
        boolean z9;
        erb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            ml9 ml9Var = this.v0;
            boolean z10 = false;
            if (ml9Var != null) {
                hn9 hn9Var = this.Q;
                int[] J4 = hn9Var.J4();
                if (J4 != null && hn9Var.J3(J4[0], J4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                ml9Var.setSelected(z9);
            }
            boolean N3 = this.Q.N3();
            hn9 hn9Var2 = this.Q;
            if (N3) {
                erb textSelectionHelper2 = hn9Var2.getTextSelectionHelper();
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
                    ml9 ml9Var2 = (ml9) obj;
                    ml9Var2.setSelected(this.Q.M3(((Integer) ml9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    wk9Var = this.Q.W4(i, i2);
                } else {
                    wk9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (wk9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), wk9Var.length()));
                }
                ml9 ml9Var3 = this.r0;
                if (ml9Var3 != null) {
                    if (wk9Var != null && max4 < max3 && fr9.h(wk9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ml9Var3.setSelected(z8);
                }
                ml9 ml9Var4 = this.t0;
                if (ml9Var4 != null) {
                    if (wk9Var != null && max4 < max3 && fr9.g(wk9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    ml9Var4.setSelected(z10);
                }
                w0(true);
                x0(z7, this.Q.m2());
            } else if (hn9Var2.y3()) {
                erb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                wk9 u2 = this.Q.u2(textSelectionHelper3.p0);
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
                    ml9 ml9Var5 = (ml9) obj2;
                    int intValue = ((Integer) ml9Var5.getTag()).intValue();
                    if (u2 != null && max < max2 && (u2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ml9Var5.setSelected(z6);
                }
                ml9 ml9Var6 = this.r0;
                if (ml9Var6 != null) {
                    if (u2 != null && max < max2 && fr9.h(u2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ml9Var6.setSelected(z5);
                }
                ml9 ml9Var7 = this.t0;
                if (ml9Var7 != null) {
                    if (u2 != null && max < max2 && fr9.g(u2.getText(), max, max2)) {
                        z10 = true;
                    }
                    ml9Var7.setSelected(z10);
                }
                w0(true);
                x0(true, this.Q.m2());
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
                    ml9 ml9Var8 = (ml9) arrayList.get(i14);
                    int intValue2 = ((Integer) ml9Var8.getTag()).intValue();
                    if (z && this.Q.L3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ml9Var8.setSelected(z4);
                    i14 = i15;
                }
                w0(!this.Q.K3());
                ml9 ml9Var9 = this.r0;
                if (ml9Var9 != null) {
                    if (z) {
                        Editable P4 = this.Q.P4(i10, i12, i11, i13);
                        if (P4 == null) {
                            h = false;
                        } else {
                            h = fr9.h(P4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            ml9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    ml9Var9.setSelected(z3);
                }
                ml9 ml9Var10 = this.t0;
                if (ml9Var10 != null) {
                    if (z) {
                        Editable P42 = this.Q.P4(i10, i12, i11, i13);
                        if (P42 == null) {
                            g = false;
                        } else {
                            g = fr9.g(P42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            ml9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    ml9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                x0(z10, this.Q.m2());
            }
        }
    }

    public final void D0() {
        boolean z;
        float f;
        boolean s2 = this.Q.s2();
        ul9 ul9Var = this.Q.R3;
        if (ul9Var != null && !ul9Var.c.isEmpty()) {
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

    public final void E0() {
        boolean z;
        int i = 0;
        if (!fg7.s1(this.currentAccount).D4() && !bgc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ml9) obj).setPremiumLocked(z);
        }
    }

    public final void F0() {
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
        yo8.s(animate, f, 150L);
    }

    public final ml9 Y(int i, int i2, boolean z) {
        int i3;
        ml9 ml9Var = new ml9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            ml9Var.d();
            this.O.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(c0(i2));
        this.g0.add(ml9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, i3, 0, 0, 0));
        return ml9Var;
    }

    public final void Z(Context context, int i, int i2, boolean z) {
        int i3;
        ml9 ml9Var = new ml9(i, getResourceProvider(), context);
        if (z) {
            ml9Var.d();
            this.O.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(e0(i2));
        ml9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(ml9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void a0(boolean z) {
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
        ofFloat.addUpdateListener(new bl9(this, (byte) 1));
        this.Q0.setInterpolator(q53.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void b0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        x34 x34Var = this.B0;
        if (x34Var != null && (layoutParams = (FrameLayout.LayoutParams) x34Var.getLayoutParams()) != null) {
            int f0 = f0();
            kl9 kl9Var = this.P;
            if (kl9Var == null) {
                max = f0();
            } else {
                max = Math.max(f0(), ((kl9Var.getMeasuredHeight() - this.P.getPaddingTop()) - gl.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - f0) * this.R0) + f0);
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
        this.P = new kl9(this, context);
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
        hn9 hn9Var = new hn9(context, this.currentAccount, getResourceProvider(), new ac9(this, (byte) 4));
        this.Q = hn9Var;
        hn9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, uxe.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), uxe.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            hn9 hn9Var2 = this.Q;
            ArrayList arrayList2 = hn9Var2.t3;
            hn9Var2.s3 = richMessage;
            hn9.Y2(arrayList2, richMessage.blocks, hn9Var2.u3);
            hn9Var2.Y3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                hn9Var2.C4((xk0) arrayList2.get(i4));
            }
            hn9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                hn9 hn9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = hn9Var3.u3;
                ArrayList arrayList3 = hn9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    hn9.Y2(arrayList3, mo9.b(charSequence), hashMap);
                }
                arrayList3.addAll(hn9Var3.D4(on9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    hn9.Y2(arrayList3, mo9.b(charSequence2), hashMap);
                }
                hn9Var3.Y3();
                hn9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        ul9 ul9Var = this.Q.R3;
        if (ul9Var != null) {
            ul9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ctb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), ctb.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, uxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ctb.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, uxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, uxe.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = ctb.i6;
        imageView3.setBackground(new pl9(ctb.Z(themedColor, ctb.v(themedColor2, getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = ctb.G6;
        ysb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView4, i7, resourceProvider, mode);
        f4f.a(this.U);
        this.U.setContentDescription(ve6.M0(2131754874, null));
        this.U.setOnClickListener(new yk9(this, (byte) 2));
        this.T.addView(this.U, uxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, uxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        aub.R(this.W, ctb.f0(getThemedColor(i6), 1, -1), null, aub.M(i6), getResourceProvider());
        aub.s(this.W, i7, getResourceProvider(), mode);
        f4f.a(this.W);
        this.W.setContentDescription(ve6.M0(2131743534, null));
        this.W.setOnClickListener(new yk9(this, (byte) 3));
        this.V.addView(this.W, uxe.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        aub.R(this.X, ctb.f0(getThemedColor(i6), 1, -1), null, aub.M(i6), getResourceProvider());
        aub.s(this.X, i7, getResourceProvider(), mode);
        f4f.a(this.X);
        this.X.setContentDescription(ve6.M0(2131746061, null));
        this.X.setOnClickListener(new yk9(this, (byte) 4));
        this.V.addView(this.X, uxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, uxe.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, uxe.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.a0.addView(this.b0, uxe.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new gc(context));
        this.d0.setScaleType(scaleType);
        aub.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new pl9(ctb.Z(getThemedColor(i5), ctb.v(getThemedColor(i5), getThemedColor(i6)), gl.M(22.0f), gl.M(22.0f))));
        this.b0.addView(this.d0, uxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        f4f.a(this.d0);
        this.d0.setContentDescription(ve6.M0(2131755003, null));
        this.d0.setOnClickListener(new yk9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, uxe.e(-2, 44, 81));
        gb4 gb4Var = new gb4(context, (byte) 1);
        this.e0 = gb4Var;
        gb4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new xi((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, uxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.c0 = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        aub.s(this.c0, i7, getResourceProvider(), mode);
        aub.R(this.c0, ctb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), aub.M(i5), aub.M(i6), getResourceProvider());
        this.c0.j(uz1.e, false);
        this.f0.addView(this.c0, uxe.r(38, 38, 16));
        f4f.a(this.c0);
        this.c0.setContentDescription(ve6.M0(2131754880, null));
        this.c0.setOnClickListener(new yk9(this, (byte) 6));
        Y(2131231602, 1, false).setOnClickListener(new e29(this, context, (byte) 6));
        Y(2131231574, 2, true).setOnClickListener(new yk9(this, (byte) 7));
        Y(2131231591, 4, true).setOnClickListener(new yk9(this, (byte) 8));
        Y(2131231576, 7, true).setOnClickListener(new yk9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232508);
        this.h0.setScaleType(scaleType);
        aub.s(this.h0, i7, getResourceProvider(), mode);
        aub.R(this.h0, ctb.Z(getThemedColor(i5), getThemedColor(i6), gl.M(20.0f), gl.M(20.0f)), aub.M(i5), aub.M(i6), getResourceProvider());
        this.f0.addView(this.h0, uxe.t(38, 38, 16, 2, 0, 0, 0));
        f4f.a(this.h0);
        this.h0.setContentDescription(ve6.M0(2131754917, null));
        this.h0.setOnClickListener(new yk9(this, (byte) 11));
        this.b0.addView(frameLayout5, uxe.l(1.0f, 0, 44));
        qtb qtbVar = new qtb((byte) 13, context, this);
        this.i0 = qtbVar;
        qtbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.i0, uxe.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.w0, uxe.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624043, gl.M(16.0f), gl.M(16.0f), null);
        r69 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        aub.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, uxe.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, uxe.c(44.0f, -2));
        ll9 ll9Var = new ll9(this, context);
        this.k0 = ll9Var;
        ll9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new xi((byte) 14));
        frameLayout8.addView(this.k0, uxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        Z(context, 2131231205, 1, false);
        Z(context, 2131231207, 2, false);
        Z(context, 2131231213, 16, false);
        Z(context, 2131231212, 8, false);
        Z(context, 2131231211, 256, false);
        Z(context, 2131231558, 4, false);
        Z(context, 2131231208, 65536, true);
        Z(context, 2131231589, 16384, true);
        Z(context, 2131231590, 32768, true);
        ml9 ml9Var = new ml9(2131231587, getResourceProvider(), context);
        this.v0 = ml9Var;
        ml9Var.setContentDescription(ve6.M0(2131746159, null));
        this.v0.setOnClickListener(new yk9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        ml9 ml9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(ml9Var2, uxe.t(38, 38, 16, i, 0, 0, 0));
        ml9 ml9Var3 = new ml9(2131231555, getResourceProvider(), context);
        this.s0 = ml9Var3;
        ml9Var3.setContentDescription(ve6.M0(2131745730, null));
        this.s0.setOnClickListener(new yk9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        ml9 ml9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(ml9Var4, uxe.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.o0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var5 = new ml9(2131231752, getResourceProvider(), context);
        this.r0 = ml9Var5;
        ml9Var5.setContentDescription(ve6.M0(2131751701, null));
        this.r0.setOnClickListener(new yk9(this, (byte) 14));
        this.o0.addView(this.r0, uxe.r(38, 38, 16));
        ml9 ml9Var6 = new ml9(2131232085, getResourceProvider(), context);
        this.t0 = ml9Var6;
        ml9Var6.setContentDescription(ve6.M0(2131754857, null));
        this.t0.setOnClickListener(new yk9(this, (byte) 15));
        this.o0.addView(this.t0, uxe.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.p0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var7 = new ml9(2131231576, getResourceProvider(), context);
        this.u0 = ml9Var7;
        ml9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(ve6.M0(2131754859, null));
        this.u0.setOnClickListener(new yk9(this, (byte) 16));
        this.p0.addView(this.u0, uxe.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.n0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, uxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        ml9 ml9Var8 = new ml9(0, getResourceProvider(), context);
        this.q0 = ml9Var8;
        ml9Var8.setImageDrawable(new gc(context));
        this.q0.setContentDescription(ve6.M0(2131755003, null));
        this.q0.setOnClickListener(new yk9(this, (byte) 0));
        this.n0.addView(this.q0, uxe.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (h0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232713;
        }
        ij3 ij3Var = new ij3(this, context, i3, getResourceProvider());
        this.z0 = ij3Var;
        ij3Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(ctb.Pe))));
        f4f.a(this.z0);
        this.b0.addView(this.z0, uxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(ve6.M0(2131745360, null));
        this.z0.setOnClickListener(new yk9(this, (byte) 1));
        this.z0.setOnLongClickListener(new xs(this, (byte) 13));
        ij3 ij3Var2 = this.z0;
        if (ij3Var2 != null) {
            ij3Var2.setLocked(i0());
        }
        this.P.setPadding(0, gl.m, 0, 0);
        d0();
        B0(0, false);
        D0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, (byte) 2));
        E0();
        if (this.e) {
            this.Q.E2();
            this.e = false;
        }
        kl9 kl9Var = this.P;
        this.fragmentView = kl9Var;
        return kl9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        x34 x34Var = this.B0;
        if (x34Var != null && (layoutParams = (FrameLayout.LayoutParams) x34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        b0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, gl.M(60.0f), 0, gl.M(110.0f) + max);
        hn9 hn9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        hn9Var.W3 = i3;
        hn9Var.X3 = i4;
        hn9Var.Y3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.i5) {
            ij3 ij3Var = this.z0;
            if (ij3Var != null) {
                ij3Var.setLocked(i0());
            }
            E0();
        }
    }

    public final int f0() {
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

    public final void g0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            x34 x34Var = this.B0;
            if (x34Var != null) {
                x34Var.r(false);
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
        x34 x34Var2 = this.B0;
        if (x34Var2 != null) {
            x34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            d0();
        }
        wz1 wz1Var = this.c0;
        if (wz1Var != null) {
            wz1Var.j(uz1.e, z);
        }
    }

    public final boolean h0() {
        ov1 ov1Var;
        if (this.r == null && (ov1Var = this.K) != null && ov1Var.V7()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        if (!fg7.s1(this.currentAccount).D4() && !bgc.h(this.currentAccount).p()) {
            hn9 hn9Var = this.Q;
            if (mo9.d(hn9Var.t3, hn9Var.u3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        hn9 hn9Var = this.Q;
        if (hn9Var != null && hn9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(Context context, View view) {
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
        ix5 ix5Var = this.y0;
        if (ix5Var != null) {
            ix5Var.v();
            this.y0 = null;
        }
        if (!fg7.s1(this.currentAccount).D4() && !bgc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final xk0 S2 = this.Q.S2();
        final ix5 L = ix5.L(this, view);
        L.b0 = true;
        ix5 M = L.M();
        M.b(2131231246, ve6.M0(2131753741, null), new jo1(L, (byte) 10), false);
        M.k();
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, ve6.M0(2131754015, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 + 2);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, ve6.M0(2131754014, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 + 1);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, ve6.M0(2131754013, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, ve6.M0(2131754012, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 1);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, ve6.M0(2131754011, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 2);
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, ve6.M0(2131754010, null), new Runnable(this) {
            public final ql9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        return;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        return;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        return;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        return;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        return;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 3);
        if (S2 != null && hn9.E3(S2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        ol9 ol9Var = new ol9(context, 2131231564);
        ol9Var.a(z);
        int i = ctb.G8;
        ol9Var.d = i;
        L.i(z8, 0, ol9Var, ve6.M0(2131754016, null), new m10(L, M, (byte) 10));
        L.B().a.setTypeface(gl.o());
        a8 B = L.B();
        float f6 = 9.0f;
        if (ve6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = gl.M(f);
        if (ve6.a0) {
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
        L.i(z9, 2131231603, null, ve6.M0(2131753973, null), new xk9(this, S2, (byte) 4));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, ve6.M0(2131753981, null), new xk9(this, S2, (byte) 5));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        ol9 ol9Var2 = new ol9(context, 2131231586);
        ol9Var2.a(z);
        ol9Var2.d = i;
        L.i(z11, 0, ol9Var2, ve6.M0(2131753982, null), new xk9(this, S2, (byte) 1));
        a8 B2 = L.B();
        if (ve6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = gl.M(f3);
        if (ve6.a0) {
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
        L.i(z12, 2131231558, null, ve6.M0(2131754040, null), new xk9(this, S2, (byte) 2));
        if (S2 != null && (S2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        ol9 ol9Var3 = new ol9(context, 2131231561);
        ol9Var3.a(z);
        ol9Var3.d = i;
        L.i(z13, 0, ol9Var3, ve6.M0(2131754017, null), new xk9(this, S2, (byte) 3));
        a8 B3 = L.B();
        if (ve6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = gl.M(f5);
        if (!ve6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, gl.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void k0() {
        vm9 vm9Var = this.Q.v3;
        if (vm9Var != null && vm9Var.w()) {
            n0();
            return;
        }
        new qj9(this.currentAccount, getResourceProvider(), new vl7(this, (byte) 29), getParentActivity()).show();
    }

    public final void l0(a87 a87Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, a87 a87Var2, a87 a87Var3, dv1 dv1Var, boolean z, int i, int i2, x9a x9aVar, long j2) {
        int i3 = this.currentAccount;
        if (a87Var != null) {
            k5 a = k5.a(i3);
            ov1 ov1Var = this.K;
            aq3 aq3Var = nca.J;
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
                nca.j(pageBlock2, identityHashMap);
            }
            nca.B(a.a).u(a87Var, richMessage, arrayList4, ov1Var, false);
            return;
        }
        nca.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, a87Var2, a87Var3, dv1Var, z, i, i2, x9aVar, 0L, j2, 0L);
    }

    public final void m0() {
        if (!bgc.h(this.currentAccount).p()) {
            showDialog(new np8((e) this, 43, true));
        }
    }

    public final void n0() {
        ym9 i2 = this.Q.i2();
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

    public final boolean o0(View view) {
        int i;
        ov1 ov1Var = this.K;
        if (ov1Var != null && this.r == null && !ov1Var.V7() && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                F0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> b3 = this.Q.b3();
            if (!b3.isEmpty()) {
                aa7 aa7Var = this.P0;
                if (aa7Var != null) {
                    aa7Var.f(false);
                    this.P0 = null;
                }
                aa7 aa7Var2 = new aa7(getParentActivity(), getResourceProvider());
                this.P0 = aa7Var2;
                aa7Var2.setOnDismissListener(new se8(this, (byte) 5));
                long a = this.K.a();
                a87 a87Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = fg7.s1(this.currentAccount).y1(a);
                tL_message.from_id = fg7.s1(this.currentAccount).y1(bgc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = b3;
                richMessage.photos = this.Q.D2();
                tL_message.rich_message.documents = this.Q.A2();
                if (a87Var != null && !a87Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = a87Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                a87 a87Var2 = new a87(this.currentAccount, tL_message, false, false);
                if (a87Var != null && !a87Var.p) {
                    a87Var2.C = a87Var;
                }
                a87Var2.B0 = true;
                a87Var2.W2 = Boolean.TRUE;
                a87Var2.n0(null);
                a87Var2.w1 = true;
                this.P0.r(of4.u(a87Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                pz1 s = this.P0.s(this.z0, true, new yk9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(ctb.Fi))));
                    aa7 aa7Var3 = this.P0;
                    int M = gl.M(44.0f);
                    aa7Var3.p0 = true;
                    aa7Var3.Y = M;
                }
                ix5 K = ix5.K(this, this.z0);
                boolean D = ogc.D(this.K.i());
                if (this.K.L4()) {
                    if (D) {
                        i = 2131745234;
                    } else {
                        i = 2131745579;
                    }
                    K.b(2131232085, ve6.M0(i, null), new ht(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232272, ve6.M0(2131745306, null), new zk9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, ve6.M0(2131745303, null), new zk9(this, (byte) 6), false);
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

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    hn9 hn9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        hn9Var.getClass();
                        return;
                    } else if (hn9Var.getContext() != null) {
                        Utilities.e.c(new f49(hn9Var, data, (byte) 24));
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
                x34 x34Var = this.B0;
                if (x34Var != null) {
                    x34Var.r(false);
                    this.B0.z();
                }
                a0(false);
                return false;
            }
        } else if (this.C0) {
            g0(true);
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
            r0();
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
            ofFloat.addUpdateListener(new bl9(this, (byte) 0));
            ofFloat.addListener(new ji8(this, runnable, (byte) 9));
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
        nr7.f(this.currentAccount).b(this, nr7.i5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dl9 dl9Var;
        nr7.f(this.currentAccount).n(this, nr7.i5);
        if (!this.W0) {
            r0();
            this.W0 = true;
        }
        el9 el9Var = this.O0;
        if (el9Var != null) {
            this.O0 = null;
            gl.d3(el9Var);
        }
        aa7 aa7Var = this.P0;
        if (aa7Var != null) {
            aa7Var.g();
            this.P0 = null;
        }
        hn9 hn9Var = this.Q;
        if (hn9Var != null) {
            hn9Var.I2();
        }
        t2c t2cVar = this.A0;
        if (t2cVar != null) {
            t2cVar.a();
        }
        super.onFragmentDestroy();
        x34 x34Var = this.B0;
        if (x34Var != null) {
            x34Var.A();
        }
        kl9 kl9Var = this.P;
        if (kl9Var != null && (dl9Var = this.I0) != null) {
            kl9Var.r.remove(dl9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = gl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        d0();
    }

    @Override
    public final e8d onInsetsInternal(View view, e8d e8dVar) {
        boolean z;
        ix5 ix5Var;
        lt5 f = e8dVar.a.f(3);
        int i = e8dVar.a.f(8).d;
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
            g0(false);
        }
        if (!this.H0 && z2 && (ix5Var = this.y0) != null) {
            ix5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return e8d.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ctb.d6;
            int themedColor = getThemedColor(i);
            int i2 = ctb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ctb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ctb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new pl9(ctb.Z(getThemedColor(i), ctb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new pl9(ctb.Z(getThemedColor(i), ctb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
                }
                u69 u69Var = this.x0;
                if (u69Var != null) {
                    u69Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
                }
                ij3 ij3Var = this.z0;
                if (ij3Var != null) {
                    ij3Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hn9 hn9Var;
        int i;
        hn9 hn9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (hn9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!hn9Var2.a2(i, i2)) {
                hn9Var2.post(new em9(hn9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (hn9Var = this.Q) != null && !hn9Var.c3()) {
                hn9Var.post(new o82(hn9Var, (byte) 5));
            }
        }
    }

    public final void p0(int i, int i2) {
        hn9 hn9Var = this.Q;
        hn9Var.k4 = hn9Var.S2();
        j22 j22Var = new j22(getParentActivity(), this, false, false, true, getResourceProvider());
        j22Var.d3 = new hl9(this, j22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        j22Var.X0(1, true);
        j22Var.a0(i);
        j22Var.v4 = new gl9(this, j22Var);
        j22Var.Z0 = new gl9(this, j22Var);
        j22Var.Y0 = new il9(this, j22Var);
        j22Var.v0();
        if (i2 != 0) {
            j22Var.I0(i2);
        }
        j22Var.u(true, false);
        j22Var.show();
    }

    public final boolean r0() {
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
            hn9 hn9Var = this.Q;
            if (hn9Var.m3() && !mo9.d(hn9Var.t3, hn9Var.u3) && as1Var != null) {
                SpannableStringBuilder g = mo9.g(this.Q.t3);
                ov1 ov1Var = as1Var.E3;
                if (as1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                zw3.m(spannableStringBuilder, as1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                if (gmVarArr != null) {
                    for (gm gmVar : gmVarArr) {
                        gmVar.applyFontMetrics(as1Var.F0.getPaint().getFontMetricsInt(), vl.f());
                    }
                }
                h69.c(spannableStringBuilder);
                if (ov1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    ov6.d0(as1Var.R).U1(ov1Var.a(), ov1Var.M5(ov1Var.F5), charSequenceArr[0], ov6.d0(as1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                as1Var.setRichDraftPreview(null);
                if (as1Var.F0.getText() != null) {
                    as1Var.F0.getText().clear();
                }
                as1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        ov6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        ov1 ov1Var2 = this.K;
        mediaDataController.U1(a, ov1Var2.M5(ov1Var2.F5), "", null, null, null, null, 0L, false, false, k2);
        TL_iv.RichMessage richMessage = k2;
        if (as1Var == null) {
            return true;
        }
        as1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final wk9 s0() {
        wk9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wk9 wk9Var = this.S0;
        if (wk9Var != null) {
            return wk9Var;
        }
        return this.Q.R2();
    }

    public final int t0(wk9 wk9Var) {
        if (wk9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != wk9Var) {
            return Math.min(this.T0, wk9Var.length());
        }
        return Math.max(0, wk9Var.getSelectionEnd());
    }

    public final void u0() {
        if (i0()) {
            Activity parentActivity = getParentActivity();
            hn9 hn9Var = this.Q;
            Objects.requireNonNull(hn9Var);
            q0(getResourceProvider(), parentActivity, new o82(hn9Var, (byte) 0), new zk9(this, (byte) 4));
        } else if (h0()) {
            ij.I(getParentActivity(), this.K.a(), new wm8(this, (byte) 8), getResourceProvider());
        } else {
            v0(0, 0, true);
        }
    }

    public final void v0(final int i, final int i2, final boolean z) {
        as1 as1Var;
        mz1 mz1Var;
        if (i0()) {
            Activity parentActivity = getParentActivity();
            hn9 hn9Var = this.Q;
            Objects.requireNonNull(hn9Var);
            q0(getResourceProvider(), parentActivity, new o82(hn9Var, (byte) 0), new zk9(this, (byte) 4));
        } else if (this.K != null && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                F0();
            } else if (!fg7.s1(this.currentAccount).D4()) {
                as1 as1Var2 = this.K.a0;
                if (as1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    as1Var2.D1(mo9.g(this.Q.t3), z, i, i2);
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
                final ArrayList a = lo9.a(this.currentAccount, b3);
                final long a2 = this.K.a();
                ov1 ov1Var = this.K;
                final a87 a87Var = ov1Var.F5;
                final a87 a87Var2 = ov1Var.m4;
                final dv1 dv1Var = ov1Var.D5;
                final long i7 = ov1Var.i7();
                final x9a W6 = this.K.W6();
                final a87 a87Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        ql9.this.l0(a87Var3, b3, D2, A2, a, a2, a87Var, a87Var2, dv1Var, z, i, i2, W6, i7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (a87Var3 == null && (as1Var = this.K.a0) != null && (mz1Var = as1Var.O3) != null) {
                    mz1Var.w(null, z, i, i2, 0L);
                }
                if (i != 0 && a87Var3 == null) {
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
            ml9 ml9Var = (ml9) obj;
            if (((Integer) ml9Var.getTag()).intValue() == 1) {
                ml9Var.setEnabled(z);
            }
        }
    }

    public final void x0(boolean z, boolean z2) {
        ml9 ml9Var = this.r0;
        if (ml9Var != null) {
            ml9Var.setEnabled(z);
        }
        ml9 ml9Var2 = this.s0;
        if (ml9Var2 != null) {
            ml9Var2.setEnabled(z2);
        }
        ml9 ml9Var3 = this.t0;
        if (ml9Var3 != null) {
            ml9Var3.setEnabled(z);
        }
        ml9 ml9Var4 = this.u0;
        if (ml9Var4 != null) {
            ml9Var4.setEnabled(z);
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
            u69 u69Var = this.x0;
            if (z2) {
                u69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
            } else {
                u69Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            u69 u69Var2 = this.x0;
            if (z) {
                i = ctb.q7;
            } else {
                i = ctb.G6;
            }
            aub.s(u69Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            r69 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public ql9(String str) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.f = str;
    }

    public ql9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.b = richMessage;
    }
}
