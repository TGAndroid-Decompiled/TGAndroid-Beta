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
public final class qj9 extends e implements kp7 {
    public ds2 A0;
    public t34 B0;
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
    public cj9 I0;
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
    public dj9 O0;
    public jj9 P;
    public r87 P0;
    public hl9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public vi9 S0;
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
    public h02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public kj9 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public qrb i0;
    public LinearLayout j0;
    public lj9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public mj9 q0;
    public s67 r;
    public mj9 r0;
    public db2 s;
    public mj9 s0;
    public mj9 t0;
    public mj9 u0;
    public mj9 v0;
    public ns1 w;
    public FrameLayout w0;
    public final Rect x;
    public t49 x0;
    public jm0 y;
    public bw5 y0;
    public kj3 z0;

    public qj9(Editable editable) {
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
        this.N0 = new yi9(this, (byte) 0);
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
                        return nd6.M0(2131754864, null);
                    }
                    return nd6.M0(2131754859, null);
                }
                return nd6.M0(2131754850, null);
            }
            return nd6.M0(2131754855, null);
        }
        return nd6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return nd6.M0(2131753632, null);
        }
        if (i == 2) {
            return nd6.M0(2131748809, null);
        }
        if (i == 16) {
            return nd6.M0(2131743512, null);
        }
        if (i == 8) {
            return nd6.M0(2131744058, null);
        }
        if (i == 256) {
            return nd6.M0(2131744887, null);
        }
        if (i == 4) {
            return nd6.M0(2131748072, null);
        }
        if (i == 65536) {
            return nd6.M0(2131749025, null);
        }
        if (i == 16384) {
            return nd6.M0(2131744046, null);
        }
        if (i != 32768) {
            return null;
        }
        return nd6.M0(2131743948, null);
    }

    public static void r0(wqb wqbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j = mk9.j(context, 1);
        h.O = j;
        ImageView k = te4.k(context, 2131231607);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int L = hm.L(80.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        k.setBackground(K);
        asb.j(k, K, M, null, wqbVar);
        j.addView(k, dve.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131754002, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        TextView m = um8.m(j, textView, dve.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(hm.S2(nd6.M0(2131754003, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        asb.X(m, i2, wqbVar);
        j.addView(m, dve.t(-1, -2, 49, 25, 11, 25, 0));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.setText(nd6.M0(2131754004, null));
        j.addView(i3, dve.t(-1, 48, 49, 14, 31, 14, 0));
        c61 i4 = yqb.i(24, wqbVar, context, false);
        i4.setText(nd6.M0(2131754005, null));
        j.addView(i4, dve.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                my0 my0Var = h;
                switch (b) {
                    case 0:
                        my0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        my0Var.dismiss();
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
                my0 my0Var = h;
                switch (b) {
                    case 0:
                        my0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        my0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        db2 db2Var = this.s;
        int[] iArr = this.G;
        db2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - hm.L(16.0f)));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj9.B0():void");
    }

    public final void C0(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float L;
        int i3;
        float f4;
        float f5;
        float f6;
        float L2;
        float f7;
        float f8;
        float f9;
        float f10;
        float L3;
        float f11;
        float f12;
        float f13;
        float L4;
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
                L3 = 0.0f;
            } else {
                L3 = hm.L(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(L3).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 1)).start();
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
                L4 = 0.0f;
            } else {
                L4 = hm.L(30.0f);
            }
            scaleY2.translationY(L4).setDuration(420L).setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 3)).start();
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
            L = 0.0f;
        } else {
            L = hm.L(30.0f);
        }
        linearLayout5.setTranslationY(L);
        qrb qrbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        qrbVar.setVisibility(i3);
        qrb qrbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        qrbVar2.setAlpha(f4);
        qrb qrbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        qrbVar3.setScaleX(f5);
        qrb qrbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        qrbVar4.setScaleY(f6);
        qrb qrbVar5 = this.i0;
        if (i == 1) {
            L2 = 0.0f;
        } else {
            L2 = hm.L(30.0f);
        }
        qrbVar5.setTranslationY(L2);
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
        vi9 vi9Var;
        int max3;
        boolean z8;
        boolean z9;
        cpb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            mj9 mj9Var = this.v0;
            boolean z10 = false;
            if (mj9Var != null) {
                hl9 hl9Var = this.Q;
                int[] F4 = hl9Var.F4();
                if (F4 != null && hl9Var.F3(F4[0], F4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                mj9Var.setSelected(z9);
            }
            boolean J3 = this.Q.J3();
            hl9 hl9Var2 = this.Q;
            if (J3) {
                cpb textSelectionHelper2 = hl9Var2.getTextSelectionHelper();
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
                    mj9 mj9Var2 = (mj9) obj;
                    mj9Var2.setSelected(this.Q.I3(((Integer) mj9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    vi9Var = this.Q.S4(i, i2);
                } else {
                    vi9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (vi9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), vi9Var.length()));
                }
                mj9 mj9Var3 = this.r0;
                if (mj9Var3 != null) {
                    if (vi9Var != null && max4 < max3 && ep9.h(vi9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    mj9Var3.setSelected(z8);
                }
                mj9 mj9Var4 = this.t0;
                if (mj9Var4 != null) {
                    if (vi9Var != null && max4 < max3 && ep9.g(vi9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    mj9Var4.setSelected(z10);
                }
                x0(true);
                y0(z7, this.Q.i2());
            } else if (hl9Var2.u3()) {
                cpb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                vi9 q2 = this.Q.q2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (q2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), q2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), q2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    mj9 mj9Var5 = (mj9) obj2;
                    int intValue = ((Integer) mj9Var5.getTag()).intValue();
                    if (q2 != null && max < max2 && (q2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    mj9Var5.setSelected(z6);
                }
                mj9 mj9Var6 = this.r0;
                if (mj9Var6 != null) {
                    if (q2 != null && max < max2 && ep9.h(q2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    mj9Var6.setSelected(z5);
                }
                mj9 mj9Var7 = this.t0;
                if (mj9Var7 != null) {
                    if (q2 != null && max < max2 && ep9.g(q2.getText(), max, max2)) {
                        z10 = true;
                    }
                    mj9Var7.setSelected(z10);
                }
                x0(true);
                y0(true, this.Q.i2());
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
                    mj9 mj9Var8 = (mj9) arrayList.get(i14);
                    int intValue2 = ((Integer) mj9Var8.getTag()).intValue();
                    if (z && this.Q.H3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    mj9Var8.setSelected(z4);
                    i14 = i15;
                }
                x0(!this.Q.G3());
                mj9 mj9Var9 = this.r0;
                if (mj9Var9 != null) {
                    if (z) {
                        Editable L4 = this.Q.L4(i10, i12, i11, i13);
                        if (L4 == null) {
                            h = false;
                        } else {
                            h = ep9.h(L4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            mj9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    mj9Var9.setSelected(z3);
                }
                mj9 mj9Var10 = this.t0;
                if (mj9Var10 != null) {
                    if (z) {
                        Editable L42 = this.Q.L4(i10, i12, i11, i13);
                        if (L42 == null) {
                            g = false;
                        } else {
                            g = ep9.g(L42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            mj9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    mj9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                y0(z10, this.Q.i2());
            }
        }
    }

    public final void E0() {
        boolean z;
        float f;
        boolean o2 = this.Q.o2();
        uj9 uj9Var = this.Q.R3;
        if (uj9Var != null && !uj9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(o2);
            ImageView imageView2 = this.W;
            if (o2) {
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
        if (!ye7.t1(this.currentAccount).E4() && !aec.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mj9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean K3 = this.Q.K3();
        this.z0.setEnabled(K3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (K3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        um8.s(animate, f, 150L);
    }

    public final mj9 Z(int i, int i2, boolean z) {
        int i3;
        mj9 mj9Var = new mj9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            mj9Var.d();
            this.O.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(d0(i2));
        this.g0.add(mj9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, i3, 0, 0, 0));
        return mj9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        mj9 mj9Var = new mj9(i, getResourceProvider(), context);
        if (z) {
            mj9Var.d();
            this.O.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(f0(i2));
        mj9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(mj9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, i3, 0, 0, 0));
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
        ofFloat.addUpdateListener(new aj9(this, (byte) 1));
        this.Q0.setInterpolator(r53.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        t34 t34Var = this.B0;
        if (t34Var != null && (layoutParams = (FrameLayout.LayoutParams) t34Var.getLayoutParams()) != null) {
            int g0 = g0();
            jj9 jj9Var = this.P;
            if (jj9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((jj9Var.getMeasuredHeight() - this.P.getPaddingTop()) - hm.L(240.0f)) - this.U0);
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
        this.P = new jj9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
        this.G0 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        hl9 hl9Var = new hl9(context, this.currentAccount, getResourceProvider(), new ha9(this, (byte) 3));
        this.Q = hl9Var;
        hl9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, dve.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), dve.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            hl9 hl9Var2 = this.Q;
            ArrayList arrayList2 = hl9Var2.t3;
            hl9Var2.s3 = richMessage;
            hl9.U2(arrayList2, richMessage.blocks, hl9Var2.u3);
            hl9Var2.U3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                hl9Var2.y4((ml0) arrayList2.get(i4));
            }
            hl9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                hl9 hl9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = hl9Var3.u3;
                ArrayList arrayList3 = hl9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    hl9.U2(arrayList3, mm9.b(charSequence), hashMap);
                }
                arrayList3.addAll(hl9Var3.z4(ol9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    hl9.U2(arrayList3, mm9.b(charSequence2), hashMap);
                }
                hl9Var3.U3();
                hl9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        uj9 uj9Var = this.Q.R3;
        if (uj9Var != null) {
            uj9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = brb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), brb.p1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, dve.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{brb.p1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, dve.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, dve.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231244);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = brb.i6;
        imageView3.setBackground(new pj9(brb.Z(themedColor, brb.v(themedColor2, getThemedColor(i6)), hm.L(22.0f), hm.L(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = brb.G6;
        wqb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView4, i7, resourceProvider, mode);
        s1f.a(this.U);
        this.U.setContentDescription(nd6.M0(2131754874, null));
        this.U.setOnClickListener(new xi9(this, (byte) 2));
        this.T.addView(this.U, dve.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, dve.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231603);
        this.W.setScaleType(scaleType);
        asb.R(this.W, brb.f0(getThemedColor(i6), 1, -1), null, asb.M(i6), getResourceProvider());
        asb.s(this.W, i7, getResourceProvider(), mode);
        s1f.a(this.W);
        this.W.setContentDescription(nd6.M0(2131743510, null));
        this.W.setOnClickListener(new xi9(this, (byte) 3));
        this.V.addView(this.W, dve.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231586);
        this.X.setScaleType(scaleType);
        asb.R(this.X, brb.f0(getThemedColor(i6), 1, -1), null, asb.M(i6), getResourceProvider());
        asb.s(this.X, i7, getResourceProvider(), mode);
        s1f.a(this.X);
        this.X.setContentDescription(nd6.M0(2131746037, null));
        this.X.setOnClickListener(new xi9(this, (byte) 4));
        this.V.addView(this.X, dve.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, dve.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, dve.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.a0.addView(this.b0, dve.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new id(context));
        this.d0.setScaleType(scaleType);
        asb.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new pj9(brb.Z(getThemedColor(i5), brb.v(getThemedColor(i5), getThemedColor(i6)), hm.L(22.0f), hm.L(22.0f))));
        this.b0.addView(this.d0, dve.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        s1f.a(this.d0);
        this.d0.setContentDescription(nd6.M0(2131755003, null));
        this.d0.setOnClickListener(new xi9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, dve.e(-2, 44, 81));
        kj9 kj9Var = new kj9(context, (byte) 0);
        this.e0 = kj9Var;
        kj9Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new yj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, dve.c(-1.0f, -1));
        h02 h02Var = new h02(context, 24);
        this.c0 = h02Var;
        h02Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        asb.s(this.c0, i7, getResourceProvider(), mode);
        asb.R(this.c0, brb.Z(getThemedColor(i5), getThemedColor(i6), hm.L(20.0f), hm.L(20.0f)), asb.M(i5), asb.M(i6), getResourceProvider());
        this.c0.j(f02.e, false);
        this.f0.addView(this.c0, dve.r(38, 38, 16));
        s1f.a(this.c0);
        this.c0.setContentDescription(nd6.M0(2131754880, null));
        this.c0.setOnClickListener(new xi9(this, (byte) 6));
        Z(2131231600, 1, false).setOnClickListener(new y09(this, context, (byte) 5));
        Z(2131231572, 2, true).setOnClickListener(new xi9(this, (byte) 7));
        Z(2131231589, 4, true).setOnClickListener(new xi9(this, (byte) 8));
        Z(2131231574, 7, true).setOnClickListener(new xi9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232506);
        this.h0.setScaleType(scaleType);
        asb.s(this.h0, i7, getResourceProvider(), mode);
        asb.R(this.h0, brb.Z(getThemedColor(i5), getThemedColor(i6), hm.L(20.0f), hm.L(20.0f)), asb.M(i5), asb.M(i6), getResourceProvider());
        this.f0.addView(this.h0, dve.t(38, 38, 16, 2, 0, 0, 0));
        s1f.a(this.h0);
        this.h0.setContentDescription(nd6.M0(2131754917, null));
        this.h0.setOnClickListener(new xi9(this, (byte) 11));
        this.b0.addView(frameLayout5, dve.l(1.0f, 0, 44));
        qrb qrbVar = new qrb((byte) 13, context, this);
        this.i0 = qrbVar;
        qrbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.Z.addView(this.i0, dve.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.Z.addView(this.w0, dve.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624043, hm.L(16.0f), hm.L(16.0f), null);
        q49 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        asb.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, dve.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, dve.c(44.0f, -2));
        lj9 lj9Var = new lj9(this, context);
        this.k0 = lj9Var;
        lj9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new yj((byte) 14));
        frameLayout8.addView(this.k0, dve.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, 2131231203, 1, false);
        a0(context, 2131231205, 2, false);
        a0(context, 2131231211, 16, false);
        a0(context, 2131231210, 8, false);
        a0(context, 2131231209, 256, false);
        a0(context, 2131231556, 4, false);
        a0(context, 2131231206, 65536, true);
        a0(context, 2131231587, 16384, true);
        a0(context, 2131231588, 32768, true);
        mj9 mj9Var = new mj9(2131231585, getResourceProvider(), context);
        this.v0 = mj9Var;
        mj9Var.setContentDescription(nd6.M0(2131746135, null));
        this.v0.setOnClickListener(new xi9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        mj9 mj9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(mj9Var2, dve.t(38, 38, 16, i, 0, 0, 0));
        mj9 mj9Var3 = new mj9(2131231553, getResourceProvider(), context);
        this.s0 = mj9Var3;
        mj9Var3.setContentDescription(nd6.M0(2131745706, null));
        this.s0.setOnClickListener(new xi9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        mj9 mj9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(mj9Var4, dve.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.o0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var5 = new mj9(2131231750, getResourceProvider(), context);
        this.r0 = mj9Var5;
        mj9Var5.setContentDescription(nd6.M0(2131751677, null));
        this.r0.setOnClickListener(new xi9(this, (byte) 14));
        this.o0.addView(this.r0, dve.r(38, 38, 16));
        mj9 mj9Var6 = new mj9(2131232083, getResourceProvider(), context);
        this.t0 = mj9Var6;
        mj9Var6.setContentDescription(nd6.M0(2131754857, null));
        this.t0.setOnClickListener(new xi9(this, (byte) 15));
        this.o0.addView(this.t0, dve.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.p0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var7 = new mj9(2131231574, getResourceProvider(), context);
        this.u0 = mj9Var7;
        mj9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(nd6.M0(2131754859, null));
        this.u0.setOnClickListener(new xi9(this, (byte) 16));
        this.p0.addView(this.u0, dve.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.n0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, dve.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mj9 mj9Var8 = new mj9(0, getResourceProvider(), context);
        this.q0 = mj9Var8;
        mj9Var8.setImageDrawable(new id(context));
        this.q0.setContentDescription(nd6.M0(2131755003, null));
        this.q0.setOnClickListener(new xi9(this, (byte) 0));
        this.n0.addView(this.q0, dve.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231506;
        } else if (i0()) {
            i3 = 2131231516;
        } else {
            i3 = 2131232711;
        }
        kj3 kj3Var = new kj3(this, context, i3, getResourceProvider());
        this.z0 = kj3Var;
        kj3Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(brb.Pe))));
        s1f.a(this.z0);
        this.b0.addView(this.z0, dve.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(nd6.M0(2131745336, null));
        this.z0.setOnClickListener(new xi9(this, (byte) 1));
        this.z0.setOnLongClickListener(new zt(this, (byte) 13));
        kj3 kj3Var2 = this.z0;
        if (kj3Var2 != null) {
            kj3Var2.setLocked(j0());
        }
        this.P.setPadding(0, hm.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new r82(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.A2();
            this.e = false;
        }
        jj9 jj9Var = this.P;
        this.fragmentView = jj9Var;
        return jj9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
            kj3 kj3Var = this.z0;
            if (kj3Var != null) {
                kj3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        t34 t34Var = this.B0;
        if (t34Var != null && (layoutParams = (FrameLayout.LayoutParams) t34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, hm.L(60.0f), 0, hm.L(110.0f) + max);
        hl9 hl9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        hl9Var.W3 = i3;
        hl9Var.X3 = i4;
        hl9Var.Y3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int g0() {
        int i;
        Point point = hm.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return hm.L(200.0f);
        }
        return i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            t34 t34Var = this.B0;
            if (t34Var != null) {
                t34Var.r(false);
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
        t34 t34Var2 = this.B0;
        if (t34Var2 != null) {
            t34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        h02 h02Var = this.c0;
        if (h02Var != null) {
            h02Var.j(f02.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        zv1 zv1Var;
        if (this.r == null && (zv1Var = this.K) != null && zv1Var.X7()) {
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
        hl9 hl9Var = this.Q;
        if (hl9Var != null && hl9Var.v3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!ye7.t1(this.currentAccount).E4() && !aec.h(this.currentAccount).p()) {
            hl9 hl9Var = this.Q;
            if (mm9.d(hl9Var.t3, hl9Var.u3)) {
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
        bw5 bw5Var = this.y0;
        if (bw5Var != null) {
            bw5Var.u();
            this.y0 = null;
        }
        if (!ye7.t1(this.currentAccount).E4() && !aec.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final ml0 O2 = this.Q.O2();
        final bw5 J = bw5.J(this, view);
        J.W = true;
        bw5 K = J.K();
        K.b(2131231244, nd6.M0(2131753717, null), new vo1(J, (byte) 10), false);
        K.j();
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        K.i(z2, 2131231563, null, nd6.M0(2131753991, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 + 2);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        K.i(z3, 2131231564, null, nd6.M0(2131753990, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 + 1);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        K.i(z4, 2131231565, null, nd6.M0(2131753989, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.i(z5, 2131231566, null, nd6.M0(2131753988, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 1);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.i(z6, 2131231567, null, nd6.M0(2131753987, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 2);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        K.i(z7, 2131231568, null, nd6.M0(2131753986, null), new Runnable(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        return;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        return;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        return;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        return;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        return;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        return;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 3);
        if (O2 != null && hl9.A3(O2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        oj9 oj9Var = new oj9(context, 2131231562);
        oj9Var.a(z);
        int i = brb.G8;
        oj9Var.d = i;
        J.i(z8, 0, oj9Var, nd6.M0(2131753992, null), new b20(J, K, (byte) 8));
        J.z().a.setTypeface(hm.o());
        a8 z14 = J.z();
        float f6 = 9.0f;
        if (nd6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int L = hm.L(f);
        if (nd6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        z14.setPadding(L, 0, hm.L(f2), 0);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        J.i(z9, 2131231601, null, nd6.M0(2131753949, null), new wi9(this, O2, (byte) 4));
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        J.i(z10, 2131231585, null, nd6.M0(2131753957, null), new wi9(this, O2, (byte) 5));
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        oj9 oj9Var2 = new oj9(context, 2131231584);
        oj9Var2.a(z);
        oj9Var2.d = i;
        J.i(z11, 0, oj9Var2, nd6.M0(2131753958, null), new wi9(this, O2, (byte) 1));
        a8 z15 = J.z();
        if (nd6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int L2 = hm.L(f3);
        if (nd6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        z15.setPadding(L2, 0, hm.L(f4), 0);
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        J.i(z12, 2131231556, null, nd6.M0(2131754016, null), new wi9(this, O2, (byte) 2));
        if (O2 != null && (O2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        oj9 oj9Var3 = new oj9(context, 2131231559);
        oj9Var3.a(z);
        oj9Var3.d = i;
        J.i(z13, 0, oj9Var3, nd6.M0(2131753993, null), new wi9(this, O2, (byte) 3));
        a8 z16 = J.z();
        if (nd6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int L3 = hm.L(f5);
        if (!nd6.a0) {
            f6 = 18.0f;
        }
        z16.setPadding(L3, 0, hm.L(f6), 0);
        J.a0();
        this.y0 = J;
    }

    public final void l0() {
        vk9 vk9Var = this.Q.v3;
        if (vk9Var != null && vk9Var.w()) {
            o0();
            return;
        }
        new oh9(this.currentAccount, getResourceProvider(), new nk7(this, (byte) 29), getParentActivity()).show();
    }

    public final void m0(s67 s67Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, s67 s67Var2, s67 s67Var3, ov1 ov1Var, boolean z, int i, int i2, u7a u7aVar, long j2) {
        int i3 = this.currentAccount;
        if (s67Var != null) {
            k5 a = k5.a(i3);
            zv1 zv1Var = this.K;
            aq3 aq3Var = jaa.J;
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
                jaa.j(pageBlock2, identityHashMap);
            }
            jaa.B(a.a).u(s67Var, richMessage, arrayList4, zv1Var, false);
            return;
        }
        jaa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, s67Var2, s67Var3, ov1Var, z, i, i2, u7aVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!aec.h(this.currentAccount).p()) {
            showDialog(new jn8((e) this, 43, true));
        }
    }

    public final void o0() {
        yk9 e2 = this.Q.e2();
        if (e2 != null) {
            TL_iv.RichMessage a = e2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.p1(a);
            b1Var.f2 = new zf2(e2, (byte) 20);
            b1Var.show();
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    hl9 hl9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        hl9Var.getClass();
                        return;
                    } else if (hl9Var.getContext() != null) {
                        Utilities.e.c(new d29(hl9Var, data, (byte) 21));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.b2(intent.getData());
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
                t34 t34Var = this.B0;
                if (t34Var != null) {
                    t34Var.r(false);
                    this.B0.y();
                }
                b0(false);
                return false;
            }
        } else if (this.C0) {
            h0(true);
            return false;
        } else if (!this.Q.D2()) {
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
        if (!hm.O1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            db2 db2Var = this.s;
            this.y = db2Var.r;
            db2Var.e = false;
            db2Var.invalidate();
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
            ofFloat.addUpdateListener(new aj9(this, (byte) 0));
            ofFloat.addListener(new gg8(this, runnable, (byte) 9));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -hm.L(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(r53.h);
            this.P.post(new au(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.i5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        cj9 cj9Var;
        op7.f(this.currentAccount).n(this, op7.i5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        dj9 dj9Var = this.O0;
        if (dj9Var != null) {
            this.O0 = null;
            hm.c3(dj9Var);
        }
        r87 r87Var = this.P0;
        if (r87Var != null) {
            r87Var.g();
            this.P0 = null;
        }
        hl9 hl9Var = this.Q;
        if (hl9Var != null) {
            hl9Var.E2();
        }
        ds2 ds2Var = this.A0;
        if (ds2Var != null) {
            ds2Var.m();
        }
        super.onFragmentDestroy();
        t34 t34Var = this.B0;
        if (t34Var != null) {
            t34Var.z();
        }
        jj9 jj9Var = this.P;
        if (jj9Var != null && (cj9Var = this.I0) != null) {
            jj9Var.r.remove(cj9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = hm.L(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override
    public final t5d onInsetsInternal(View view, t5d t5dVar) {
        boolean z;
        bw5 bw5Var;
        gs5 f = t5dVar.a.f(3);
        int i = t5dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > hm.L(50.0f) && !hm.E && !hm.O1()) {
            Point point = hm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                ye7.e1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                ye7.e1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (bw5Var = this.y0) != null) {
            bw5Var.u();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return t5d.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = brb.d6;
            int themedColor = getThemedColor(i);
            int i2 = brb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = brb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), brb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new pj9(brb.Z(getThemedColor(i), brb.v(getThemedColor(i), getThemedColor(i2)), hm.L(22.0f), hm.L(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new pj9(brb.Z(getThemedColor(i), brb.v(getThemedColor(i), getThemedColor(i2)), hm.L(22.0f), hm.L(22.0f))));
                }
                t49 t49Var = this.x0;
                if (t49Var != null) {
                    t49Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
                }
                kj3 kj3Var = this.z0;
                if (kj3Var != null) {
                    kj3Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hl9 hl9Var;
        int i;
        hl9 hl9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (hl9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!hl9Var2.W1(i, i2)) {
                hl9Var2.post(new ek9(hl9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (hl9Var = this.Q) != null && !hl9Var.Y2()) {
                hl9Var.post(new p82(hl9Var, (byte) 5));
            }
        }
    }

    public final boolean p0(View view) {
        int i;
        zv1 zv1Var = this.K;
        if (zv1Var != null && this.r == null && !zv1Var.X7() && this.Q.i3() && !this.Q.k3()) {
            if (!this.Q.K3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> X2 = this.Q.X2();
            if (!X2.isEmpty()) {
                r87 r87Var = this.P0;
                if (r87Var != null) {
                    r87Var.f(false);
                    this.P0 = null;
                }
                r87 r87Var2 = new r87(getParentActivity(), getResourceProvider());
                this.P0 = r87Var2;
                r87Var2.setOnDismissListener(new pn8(this, (byte) 4));
                long a = this.K.a();
                s67 s67Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ye7.t1(this.currentAccount).z1(a);
                tL_message.from_id = ye7.t1(this.currentAccount).z1(aec.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = X2;
                richMessage.photos = this.Q.z2();
                tL_message.rich_message.documents = this.Q.w2();
                if (s67Var != null && !s67Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = s67Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                s67 s67Var2 = new s67(this.currentAccount, tL_message, false, false);
                if (s67Var != null && !s67Var.p) {
                    s67Var2.C = s67Var;
                }
                s67Var2.B0 = true;
                s67Var2.W2 = Boolean.TRUE;
                s67Var2.n0(null);
                s67Var2.w1 = true;
                this.P0.r(te4.t(s67Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                a02 s = this.P0.s(this.z0, true, new xi9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(brb.Fi))));
                    r87 r87Var3 = this.P0;
                    int L = hm.L(44.0f);
                    r87Var3.p0 = true;
                    r87Var3.Y = L;
                }
                bw5 I = bw5.I(this, this.z0);
                boolean D = nec.D(this.K.i());
                if (this.K.M4()) {
                    if (D) {
                        i = 2131745210;
                    } else {
                        i = 2131745555;
                    }
                    I.b(2131232083, nd6.M0(i, null), new ju(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        I.b(2131232270, nd6.M0(2131745282, null), new yi9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    I.b(2131231513, nd6.M0(2131745279, null), new yi9(this, (byte) 6), false);
                }
                I.Z();
                this.P0.q(I);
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
        hl9 hl9Var = this.Q;
        hl9Var.k4 = hl9Var.O2();
        o22 o22Var = new o22(getParentActivity(), this, false, false, true, getResourceProvider());
        o22Var.W3 = new gj9(this, o22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.i0();
        o22Var.u1(1, true);
        o22Var.Q0(i);
        o22Var.t4 = new fj9(this, o22Var);
        o22Var.S1 = new fj9(this, o22Var);
        o22Var.R1 = new hj9(this, o22Var);
        o22Var.a1();
        if (i2 != 0) {
            o22Var.k1(i2);
        }
        o22Var.w0(true);
        o22Var.show();
    }

    public final boolean s0() {
        TL_iv.RichMessage g2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.o2()) {
            return false;
        }
        if (this.N) {
            g2 = null;
        } else {
            g2 = this.Q.g2();
        }
        if (g2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ns1 ns1Var = this.K.a0;
        if (g2 != null && !this.N) {
            hl9 hl9Var = this.Q;
            if (hl9Var.i3() && !mm9.d(hl9Var.t3, hl9Var.u3) && ns1Var != null) {
                SpannableStringBuilder g = mm9.g(this.Q.t3);
                zv1 zv1Var = ns1Var.E3;
                if (ns1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                uw3.m(spannableStringBuilder, ns1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class);
                if (hnVarArr != null) {
                    for (hn hnVar : hnVarArr) {
                        hnVar.applyFontMetrics(ns1Var.F0.getPaint().getFontMetricsInt(), wm.f());
                    }
                }
                g49.c(spannableStringBuilder);
                if (zv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    iu6.d0(ns1Var.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), charSequenceArr[0], iu6.d0(ns1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ns1Var.setRichDraftPreview(null);
                if (ns1Var.F0.getText() != null) {
                    ns1Var.F0.getText().clear();
                }
                ns1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        iu6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        zv1 zv1Var2 = this.K;
        mediaDataController.U1(a, zv1Var2.N5(zv1Var2.F5), "", null, null, null, null, 0L, false, false, g2);
        TL_iv.RichMessage richMessage = g2;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final vi9 t0() {
        vi9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        vi9 vi9Var = this.S0;
        if (vi9Var != null) {
            return vi9Var;
        }
        return this.Q.N2();
    }

    public final int u0(vi9 vi9Var) {
        if (vi9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != vi9Var) {
            return Math.min(this.T0, vi9Var.length());
        }
        return Math.max(0, vi9Var.getSelectionEnd());
    }

    public final void v0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            hl9 hl9Var = this.Q;
            Objects.requireNonNull(hl9Var);
            r0(getResourceProvider(), parentActivity, new p82(hl9Var, (byte) 0), new yi9(this, (byte) 4));
        } else if (i0()) {
            jk.J(getParentActivity(), this.K.a(), new et8(this, (byte) 6), getResourceProvider());
        } else {
            w0(0, 0, true);
        }
    }

    public final void w0(final int i, final int i2, final boolean z) {
        ns1 ns1Var;
        xz1 xz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            hl9 hl9Var = this.Q;
            Objects.requireNonNull(hl9Var);
            r0(getResourceProvider(), parentActivity, new p82(hl9Var, (byte) 0), new yi9(this, (byte) 4));
        } else if (this.K != null && this.Q.i3() && !this.Q.k3()) {
            if (!this.Q.K3()) {
                G0();
            } else if (!ye7.t1(this.currentAccount).E4()) {
                ns1 ns1Var2 = this.K.a0;
                if (ns1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ns1Var2.F1(mm9.g(this.Q.t3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList X2 = this.Q.X2();
                if (X2.isEmpty()) {
                    return;
                }
                final ArrayList z2 = this.Q.z2();
                final ArrayList w2 = this.Q.w2();
                final ArrayList a = lm9.a(this.currentAccount, X2);
                final long a2 = this.K.a();
                zv1 zv1Var = this.K;
                final s67 s67Var = zv1Var.F5;
                final s67 s67Var2 = zv1Var.m4;
                final ov1 ov1Var = zv1Var.D5;
                final long k7 = zv1Var.k7();
                final u7a X6 = this.K.X6();
                final s67 s67Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        qj9.this.m0(s67Var3, X2, z2, w2, a, a2, s67Var, s67Var2, ov1Var, z, i, i2, X6, k7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (s67Var3 == null && (ns1Var = this.K.a0) != null && (xz1Var = ns1Var.O3) != null) {
                    xz1Var.w(null, z, i, i2, 0L);
                }
                if (i != 0 && s67Var3 == null) {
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
            mj9 mj9Var = (mj9) obj;
            if (((Integer) mj9Var.getTag()).intValue() == 1) {
                mj9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        mj9 mj9Var = this.r0;
        if (mj9Var != null) {
            mj9Var.setEnabled(z);
        }
        mj9 mj9Var2 = this.s0;
        if (mj9Var2 != null) {
            mj9Var2.setEnabled(z2);
        }
        mj9 mj9Var3 = this.t0;
        if (mj9Var3 != null) {
            mj9Var3.setEnabled(z);
        }
        mj9 mj9Var4 = this.u0;
        if (mj9Var4 != null) {
            mj9Var4.setEnabled(z);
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
            t49 t49Var = this.x0;
            if (z2) {
                t49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r53.h).start();
            } else {
                t49Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            t49 t49Var2 = this.x0;
            if (z) {
                i = brb.q7;
            } else {
                i = brb.G6;
            }
            asb.s(t49Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            q49 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public qj9(String str) {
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
        this.N0 = new yi9(this, (byte) 0);
        this.f = str;
    }

    public qj9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new yi9(this, (byte) 0);
        this.b = richMessage;
    }
}
