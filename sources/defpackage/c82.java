package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c82 extends k12 implements hq7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public boolean E;
    public int F;
    public tj9 G;
    public int H;
    public jw5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public z87 P;
    public final r72 Q;
    public final int n;
    public final em9 r;
    public final jm9 s;
    public m1c w;
    public a34 x;
    public boolean y;

    public c82(int i, s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        y72 y72Var = new y72(this);
        this.K = true;
        this.Q = new r72(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        em9 em9Var = new em9(context, i, trbVar, new uh2(this, trbVar, false, (byte) 15));
        this.r = em9Var;
        em9Var.setAdaptiveLinkDialogs(false);
        em9Var.setAllowTapAboveContent(false);
        addView(em9Var, rwe.e(-1, -1, 119));
        addView(em9Var.getOverlayView(), rwe.e(-1, -1, 119));
        em9Var.E4();
        rk9 rk9Var = em9Var.R3;
        if (rk9Var != null) {
            rk9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        jm9 jm9Var = new jm9(context, y72Var);
        this.s = jm9Var;
        jm9Var.setBackVisible(false);
        jm9Var.setTopGradientVisible(false);
        d0();
        addView(jm9Var, rwe.e(-1, -1, 119));
        c0();
        e0();
        Z(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new v72(this, (byte) 0));
    }

    public static void W(Context context, final String str, final ngc ngcVar, trb trbVar) {
        String str2;
        nx0 h = jl9.h(1, trbVar, context, true);
        LinearLayout i = jl9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        int M = hl.M(8.0f);
        int i2 = xrb.G6;
        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.05f, xrb.v0(i2, trbVar)));
        rsb K = vsb.K(0.05f, i2);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, K, null, trbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, rwe.t(-1, -2, 49, 12, 2, 12, 0));
        d51 i3 = irb.i(24, trbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        nn0 nn0Var = new nn0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, trbVar, new int[]{6}, (byte) 2);
        final nu3 nu3Var = new nu3(context, xd6.M0(2131753993, null), true, false, -1, trbVar);
        mu3 mu3Var = nu3Var.d;
        mu3Var.setImeOptions(6);
        mu3Var.setMaxLines(5);
        int M2 = hl.M(24.0f);
        int i4 = xrb.d6;
        ShapeDrawable b02 = xrb.b0(M2, xrb.v0(i4, trbVar));
        rsb M3 = vsb.M(i4);
        nu3Var.setBackground(b02);
        vsb.j(nu3Var, b02, M3, null, trbVar);
        nu3Var.setText(strArr[0]);
        mu3Var.addTextChangedListener(new qy(strArr, nn0Var, false, (byte) 3));
        i.addView(nu3Var, rwe.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(xd6.M0(2131751311, null));
        i.addView(i3, rwe.t(-1, 48, 55, 12, 12, 12, 12));
        nn0Var.run();
        h.O = i;
        h.I0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                mu3 mu3Var2 = nu3.this.d;
                mu3Var2.clearFocus();
                hl.u1(mu3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        ngcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i5 = xrb.a7;
        h.u0(i5);
        h.L(i5);
        i3.setOnClickListener(new nh(i3, zArr, ngcVar, strArr, h, (byte) 6));
        hl.e3(new p72(nu3Var, (byte) 0), 200L);
    }

    private int getEmojiPanelHeight() {
        String str;
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences d1 = ef7.d1();
            Point point = hl.q;
            if (point.x > point.y) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            Q = d1.getInt(str, hl.M(200.0f));
        }
        if (Q <= 0) {
            Q = hl.M(200.0f);
        }
        return Q + hl.n;
    }

    @Override
    public final void C(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c82.C(int, int):void");
    }

    @Override
    public final void H(k12 k12Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Z(false);
        post(new r72(this, (byte) 4));
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public final boolean L(boolean z, int i, int i2, long j, boolean z2) {
        a77 a77Var;
        ru1 ru1Var;
        u8a u8aVar;
        long j2;
        a77 a77Var2;
        pr1 pr1Var;
        az1 az1Var;
        pr1 pr1Var2;
        int i3 = this.n;
        boolean D4 = ef7.s1(i3).D4();
        em9 em9Var = this.r;
        if (!D4 && !wec.h(i3).p() && jn9.d(em9Var.t3, em9Var.u3)) {
            nk9.q0(this.a, getContext(), new t72(em9Var, (byte) 0), new r72(this, (byte) 2));
            return false;
        }
        if (em9Var.j3() && !em9Var.l3()) {
            if (!em9Var.L3()) {
                jm9 jm9Var = this.s;
                if (jm9Var != null) {
                    jm9Var.setSendEnabled(em9Var.L3());
                    return false;
                }
            } else {
                boolean D42 = ef7.s1(i3).D4();
                s12 s12Var = this.b;
                if (!D42) {
                    e eVar = s12Var.Z1;
                    if ((eVar instanceof cv1) && (pr1Var2 = ((cv1) eVar).a0) != null) {
                        pr1Var2.D1(jn9.g(em9Var.t3), z, i, i2);
                        s12Var.a(true);
                        return true;
                    }
                } else {
                    ArrayList Y2 = em9Var.Y2();
                    if (!Y2.isEmpty()) {
                        ArrayList A2 = em9Var.A2();
                        ArrayList x2 = em9Var.x2();
                        ArrayList a = in9.a(i3, Y2);
                        e eVar2 = s12Var.Z1;
                        if (eVar2 instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar2;
                            a77 a77Var3 = cv1Var.F5;
                            a77 a77Var4 = cv1Var.m4;
                            ru1 ru1Var2 = cv1Var.D5;
                            long i7 = cv1Var.i7();
                            u8aVar = cv1Var.W6();
                            a77Var = a77Var4;
                            ru1Var = ru1Var2;
                            j2 = i7;
                            a77Var2 = a77Var3;
                        } else {
                            a77Var = null;
                            ru1Var = null;
                            u8aVar = null;
                            j2 = 0;
                            a77Var2 = null;
                        }
                        kba.Q(k5.a(s12Var.G3), Y2, A2, x2, a, s12Var.W0(), a77Var2, a77Var, ru1Var, z, i, i2, u8aVar, j, j2, 0L);
                        e eVar3 = s12Var.Z1;
                        if ((eVar3 instanceof cv1) && (pr1Var = ((cv1) eVar3).a0) != null && (az1Var = pr1Var.O3) != null) {
                            az1Var.x(null, z, i, i2, 0L);
                        }
                        s12Var.a(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean M() {
        return !this.r.j3();
    }

    public final void O(jw5 jw5Var, mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, jw5 jw5Var2) {
        boolean z;
        if (mk0Var != null && mk0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        jw5Var.i(z, i, null, str, new co1(this, mk0Var, pageBlock, jw5Var2, (byte) 7));
        jw5Var.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        jw5Var.B().a.setTextSize(1, i2);
    }

    public final boolean P() {
        em9 em9Var = this.r;
        if (em9Var == null || !em9Var.j3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = xd6.M0(2131753978, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131753979, null);
        alertDialog$Builder.g(xd6.M0(2131751555, null), new fd(this) {
            public final c82 b;

            {
                this.b = this;
            }

            @Override
            public final void u(id idVar2, int i) {
                byte b = r2;
                c82 c82Var = this.b;
                switch (b) {
                    case 0:
                        c82Var.b.dismiss();
                        return;
                    default:
                        c82Var.T();
                        c82Var.b.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(xd6.M0(2131745666, null), new fd(this) {
            public final c82 b;

            {
                this.b = this;
            }

            @Override
            public final void u(id idVar2, int i) {
                byte b = r2;
                c82 c82Var = this.b;
                switch (b) {
                    case 0:
                        c82Var.b.dismiss();
                        return;
                    default:
                        c82Var.T();
                        c82Var.b.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final void Q(boolean z) {
        if (this.E) {
            this.E = false;
            a34 a34Var = this.x;
            if (a34Var != null) {
                a34Var.r(false);
                if (!z) {
                    this.x.y();
                }
            }
        }
        this.G = null;
        a34 a34Var2 = this.x;
        if (a34Var2 != null) {
            a34Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            jm9Var.setEmojiOpened(false);
        }
        Z(false);
        requestLayout();
    }

    public final void R() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.E) {
            i = hl.M(245.0f);
        } else {
            i = this.F;
        }
        a34 a34Var = this.x;
        float f4 = 0.0f;
        s12 s12Var = this.b;
        if (a34Var != null) {
            if (this.y) {
                float f5 = this.F - i;
                if (this.E) {
                    f3 = -s12Var.i4;
                } else {
                    f3 = 0.0f;
                }
                f2 = f5 + f3;
            } else {
                f2 = 0.0f;
            }
            a34Var.setTranslationY(f2);
        }
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            boolean z = this.y;
            if (z) {
                f = i;
            } else {
                if (!this.M && this.F <= 0) {
                    i2 = hl.n;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.E) {
                f += s12Var.i4;
            }
            jm9Var.getBottomContainer().animate().cancel();
            jm9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.E) {
                f4 += s12Var.i4;
            }
            jm9Var.setBottomGradientTranslationY(-f4);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = jm9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-i3).setDuration(320L).setInterpolator(v43.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        s12 s12Var = this.b;
        if (s12Var.Z1 == null) {
            return;
        }
        s12 s12Var2 = new s12(getContext(), s12Var.Z1, false, false, true, this.a);
        s12Var2.W3 = new z72(this, s12Var2);
        s12Var2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        s12Var2.u1(1, true);
        s12Var2.Q0(i);
        s12Var2.t4 = new s72(this, s12Var2);
        s12Var2.S1 = new s72(this, s12Var2);
        s12Var2.R1 = new a82(this, s12Var2);
        s12Var2.a1();
        if (i2 != 0) {
            s12Var2.k1(i2);
        }
        s12Var2.w0(true);
        s12Var2.show();
    }

    public final boolean T() {
        e eVar = this.b.Z1;
        if (eVar instanceof cv1) {
            cv1 cv1Var = (cv1) eVar;
            em9 em9Var = this.r;
            if (!em9Var.p2()) {
                return false;
            }
            TL_iv.RichMessage h2 = em9Var.h2();
            qu6.d0(k5.a(this.n).a).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, h2);
            pr1 pr1Var = cv1Var.a0;
            if (pr1Var != null) {
                pr1Var.setRichDraftPreview(h2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final tj9 U() {
        em9 em9Var = this.r;
        tj9 focusedEditTextOrNull = em9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.G = focusedEditTextOrNull;
            this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        tj9 tj9Var = this.G;
        if (tj9Var != null) {
            return tj9Var;
        }
        return em9Var.O2();
    }

    public final int V(tj9 tj9Var) {
        if (tj9Var == this.G && this.r.getFocusedEditTextOrNull() != tj9Var) {
            return Math.min(this.H, tj9Var.length());
        }
        return Math.max(0, tj9Var.getSelectionEnd());
    }

    public final void Y() {
        boolean z = this.y;
        em9 em9Var = this.r;
        if (z) {
            tj9 O2 = em9Var.O2();
            if (O2 != null) {
                O2.O();
                hl.F3(O2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            s12 s12Var = this.b;
            a34 a34Var = new a34(s12Var.Z1, true, false, false, getContext(), true, null, s12Var.o3, true, this.a, false, false);
            this.x = a34Var;
            a34Var.setVisibility(8);
            a34 a34Var2 = this.x;
            a34Var2.x2 = false;
            a34Var2.setBottomInset(hl.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new b82(this));
            addView(this.x, rwe.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        tj9 O22 = em9Var.O2();
        if (O22 != null) {
            hl.u1(O22);
        }
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            jm9Var.setEmojiOpened(true);
        }
        Z(false);
        requestLayout();
    }

    public final void Z(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.r.j3() && !this.y) {
            z2 = false;
        } else {
            z2 = true;
        }
        s12 s12Var = this.b;
        p02 p02Var = s12Var.u3;
        if (s12Var.u4 != z2) {
            s12Var.u4 = z2;
            if (s12Var.P2) {
                p02Var.animate().cancel();
                if (!z2) {
                    p02Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = p02Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = hl.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new k02(s12Var, z2, (byte) 3)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    p02Var.setAlpha(f);
                    if (z2) {
                        f2 = hl.M(48.0f);
                    }
                    p02Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    p02Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !s12Var.L1 && s12Var.P2) {
            i2 = hl.M(62.0f);
        }
        this.L = i2;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void a0() {
        boolean z;
        int i = 0;
        if (!this.r.j3() && !this.y) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            s12 s12Var = this.b;
            if (!s12Var.L1 && s12Var.P2) {
                i = hl.M(62.0f);
            }
        }
        if (this.L != i) {
            this.L = i;
            R();
        }
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c82.b0():void");
    }

    public final void c0() {
        boolean z;
        float f;
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            em9 em9Var = this.r;
            boolean p2 = em9Var.p2();
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null && !rk9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = jm9Var.r;
            ImageView imageView2 = jm9Var.n;
            imageView2.setEnabled(p2);
            float f2 = 0.35f;
            if (p2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
            imageView.setEnabled(z);
            if (z) {
                f2 = 1.0f;
            }
            imageView.setAlpha(f2);
        }
    }

    public final void d0() {
        boolean z;
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            int i = this.n;
            boolean z2 = false;
            if (!ef7.s1(i).D4() && !wec.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            ez1 sendButton = jm9Var.getSendButton();
            if (z) {
                em9 em9Var = this.r;
                if (jn9.d(em9Var.t3, em9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            jm9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i5) {
            d0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        em9 em9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof cv1) && em9Var.p2() && T()) {
                ls2.u(null, 2131745722, new e31(this.s, this.a), 2131623990, 36);
                return true;
            }
        } else if (!em9Var.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        a34 a34Var;
        em9 em9Var = this.r;
        sl9 sl9Var = em9Var.v3;
        jqb jqbVar = em9Var.w3;
        if (!sl9Var.w() || !jqbVar.onTouchEvent(motionEvent)) {
            if (this.E && (a34Var = this.x) != null) {
                height = (int) a34Var.getY();
            } else {
                height = getHeight() - this.F;
            }
            int M = (height - hl.M(60.0f)) - this.L;
            if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < M) {
                Q(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > hl.M(60.0f) && motionEvent.getY() < M)) && jqbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && em9Var.h3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c82.e0():void");
    }

    public final void f0() {
        int i;
        jm9 jm9Var = this.s;
        if (jm9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - hl.M(44.0f)) / 2) + hl.m) - hl.M(8.0f);
        em9 em9Var = this.r;
        if (em9Var.getChildCount() <= 0) {
            i = em9Var.getPaddingTop();
        } else {
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < em9Var.getChildCount(); i3++) {
                View childAt = em9Var.getChildAt(i3);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 == Integer.MAX_VALUE) {
                i = em9Var.getPaddingTop();
            } else {
                i = i2;
            }
        }
        jm9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, i));
    }

    @Override
    public int getCurrentItemTop() {
        em9 em9Var = this.r;
        if (em9Var.getChildCount() <= 0) {
            int paddingTop = em9Var.getPaddingTop();
            this.J = paddingTop;
            em9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < em9Var.getChildCount(); i2++) {
            View childAt = em9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S == 0) {
                z = true;
            }
            if (S >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        em9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - hl.m;
        int M = hl.M(7.0f);
        if (i3 < hl.M(7.0f) || !z) {
            i3 = M;
        }
        this.J = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - hl.m) - a.getCurrentActionBarHeight();
    }

    public ypb getTextSelectionHelper() {
        return this.r.getTextSelectionHelper();
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean k() {
        boolean z = this.E;
        if (z) {
            if (z) {
                this.E = false;
                a34 a34Var = this.x;
                if (a34Var != null) {
                    a34Var.r(false);
                    this.x.y();
                }
                R();
                return false;
            }
        } else if (this.y) {
            Q(false);
            return false;
        } else if (!this.r.E2() && !P()) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(float f) {
        R();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.n).b(this, lq7.i5);
        d0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.n).n(this, lq7.i5);
    }

    @Override
    public final void p() {
        z87 z87Var = this.P;
        if (z87Var != null) {
            z87Var.g();
            this.P = null;
        }
        m1c m1cVar = this.w;
        if (m1cVar != null) {
            m1cVar.a();
        }
        em9 em9Var = this.r;
        if (em9Var != null) {
            em9Var.u2();
        }
        a34 a34Var = this.x;
        if (a34Var != null) {
            a34Var.z();
        }
    }

    @Override
    public final boolean q() {
        em9 em9Var = this.r;
        if (em9Var != null) {
            em9Var.u2();
            return false;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.O) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (!P()) {
            return false;
        }
        return true;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }

    @Override
    public final void u() {
        m1c m1cVar = this.w;
        if (m1cVar != null) {
            m1cVar.a();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override
    public final void y() {
        boolean z;
        if (this.b.o3.Q() > hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.M = z;
        R();
        f0();
    }

    @Override
    public final void z(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        f0();
    }

    @Override
    public final void t() {
    }
}
