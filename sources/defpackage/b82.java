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
public final class b82 extends k12 implements ap7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public boolean E;
    public int F;
    public mi9 G;
    public int H;
    public gv5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public x77 P;
    public final q72 Q;
    public final int n;
    public final xk9 r;
    public final cl9 s;
    public gr2 w;
    public x24 x;
    public boolean y;

    public b82(int i, s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        x72 x72Var = new x72(this);
        this.K = true;
        this.Q = new q72(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        xk9 xk9Var = new xk9(context, i, kqbVar, new th2(this, kqbVar, false, (byte) 15));
        this.r = xk9Var;
        xk9Var.setAdaptiveLinkDialogs(false);
        xk9Var.setAllowTapAboveContent(false);
        addView(xk9Var, que.e(-1, -1, 119));
        addView(xk9Var.getOverlayView(), que.e(-1, -1, 119));
        xk9Var.E4();
        kj9 kj9Var = xk9Var.R3;
        if (kj9Var != null) {
            kj9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        cl9 cl9Var = new cl9(context, x72Var);
        this.s = cl9Var;
        cl9Var.setBackVisible(false);
        cl9Var.setTopGradientVisible(false);
        c0();
        addView(cl9Var, que.e(-1, -1, 119));
        b0();
        d0();
        Y(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new u72(this, (byte) 0));
    }

    public static void W(Context context, final String str, final gfc gfcVar, kqb kqbVar) {
        String str2;
        nx0 h = ck9.h(1, kqbVar, context, true);
        LinearLayout j = ck9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        int M = gl.M(8.0f);
        int i = pqb.G6;
        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.05f, pqb.v0(i, kqbVar)));
        jrb K = nrb.K(0.05f, i);
        imageView.setBackground(b0);
        nrb.j(imageView, b0, K, null, kqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, que.t(-1, -2, 49, 12, 2, 12, 0));
        d51 i2 = mqb.i(24, kqbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        nn0 nn0Var = new nn0(strArr, horizontalScrollView, i2, zArr2, new c(strArr, (byte) 29), imageView, kqbVar, new int[]{6}, (byte) 2);
        final ju3 ju3Var = new ju3(context, sc6.M0(2131753993, null), true, false, -1, kqbVar);
        iu3 iu3Var = ju3Var.d;
        iu3Var.setImeOptions(6);
        iu3Var.setMaxLines(5);
        int M2 = gl.M(24.0f);
        int i3 = pqb.d6;
        ShapeDrawable b02 = pqb.b0(M2, pqb.v0(i3, kqbVar));
        jrb M3 = nrb.M(i3);
        ju3Var.setBackground(b02);
        nrb.j(ju3Var, b02, M3, null, kqbVar);
        ju3Var.setText(strArr[0]);
        iu3Var.addTextChangedListener(new qy(strArr, nn0Var, false, (byte) 3));
        j.addView(ju3Var, que.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(sc6.M0(2131751311, null));
        j.addView(i2, que.t(-1, 48, 55, 12, 12, 12, 12));
        nn0Var.run();
        h.O = j;
        h.I0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                iu3 iu3Var2 = ju3.this.d;
                iu3Var2.clearFocus();
                gl.u1(iu3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        gfcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i4 = pqb.a7;
        h.t0(i4);
        h.L(i4);
        i2.setOnClickListener(new mh(i2, zArr, gfcVar, strArr, h, (byte) 6));
        gl.e3(new o72(ju3Var, (byte) 0), 200L);
    }

    private int getEmojiPanelHeight() {
        String str;
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences d1 = ce7.d1();
            Point point = gl.q;
            if (point.x > point.y) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            Q = d1.getInt(str, gl.M(200.0f));
        }
        if (Q <= 0) {
            Q = gl.M(200.0f);
        }
        return Q + gl.n;
    }

    @Override
    public final void A(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        e0();
    }

    @Override
    public final void C(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b82.C(int, int):void");
    }

    @Override
    public final void H(k12 k12Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Y(false);
        post(new q72(this, (byte) 4));
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public final boolean L(boolean z, int i, int i2, long j, boolean z2) {
        y57 y57Var;
        ru1 ru1Var;
        n7a n7aVar;
        long j2;
        y57 y57Var2;
        pr1 pr1Var;
        az1 az1Var;
        pr1 pr1Var2;
        int i3 = this.n;
        boolean D4 = ce7.s1(i3).D4();
        xk9 xk9Var = this.r;
        if (!D4 && !pdc.h(i3).p() && cm9.d(xk9Var.t3, xk9Var.u3)) {
            gj9.p0(this.a, getContext(), new s72(xk9Var, (byte) 0), new q72(this, (byte) 2));
            return false;
        }
        if (xk9Var.j3() && !xk9Var.l3()) {
            if (!xk9Var.L3()) {
                cl9 cl9Var = this.s;
                if (cl9Var != null) {
                    cl9Var.setSendEnabled(xk9Var.L3());
                    return false;
                }
            } else {
                boolean D42 = ce7.s1(i3).D4();
                s12 s12Var = this.b;
                if (!D42) {
                    e eVar = s12Var.Z1;
                    if ((eVar instanceof cv1) && (pr1Var2 = ((cv1) eVar).a0) != null) {
                        pr1Var2.D1(cm9.g(xk9Var.t3), z, i, i2);
                        s12Var.a(true);
                        return true;
                    }
                } else {
                    ArrayList Y2 = xk9Var.Y2();
                    if (!Y2.isEmpty()) {
                        ArrayList A2 = xk9Var.A2();
                        ArrayList x2 = xk9Var.x2();
                        ArrayList a = bm9.a(i3, Y2);
                        e eVar2 = s12Var.Z1;
                        if (eVar2 instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar2;
                            y57 y57Var3 = cv1Var.F5;
                            y57 y57Var4 = cv1Var.m4;
                            ru1 ru1Var2 = cv1Var.D5;
                            long j7 = cv1Var.j7();
                            n7aVar = cv1Var.W6();
                            y57Var = y57Var4;
                            ru1Var = ru1Var2;
                            j2 = j7;
                            y57Var2 = y57Var3;
                        } else {
                            y57Var = null;
                            ru1Var = null;
                            n7aVar = null;
                            j2 = 0;
                            y57Var2 = null;
                        }
                        eaa.Q(k5.a(s12Var.G3), Y2, A2, x2, a, s12Var.W0(), y57Var2, y57Var, ru1Var, z, i, i2, n7aVar, j, j2, 0L);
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

    public final void O(gv5 gv5Var, mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, gv5 gv5Var2) {
        boolean z;
        if (mk0Var != null && mk0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        gv5Var.i(z, i, null, str, new co1(this, mk0Var, pageBlock, gv5Var2, (byte) 7));
        gv5Var.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        gv5Var.B().a.setTextSize(1, i2);
    }

    public final boolean P() {
        xk9 xk9Var = this.r;
        if (xk9Var == null || !xk9Var.j3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = sc6.M0(2131753978, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131753979, null);
        alertDialog$Builder.g(sc6.M0(2131751555, null), new ed(this) {
            public final b82 b;

            {
                this.b = this;
            }

            @Override
            public final void w(hd hdVar2, int i) {
                byte b = r2;
                b82 b82Var = this.b;
                switch (b) {
                    case 0:
                        b82Var.b.dismiss();
                        return;
                    default:
                        b82Var.T();
                        b82Var.b.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(sc6.M0(2131745666, null), new ed(this) {
            public final b82 b;

            {
                this.b = this;
            }

            @Override
            public final void w(hd hdVar2, int i) {
                byte b = r2;
                b82 b82Var = this.b;
                switch (b) {
                    case 0:
                        b82Var.b.dismiss();
                        return;
                    default:
                        b82Var.T();
                        b82Var.b.dismiss();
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
            x24 x24Var = this.x;
            if (x24Var != null) {
                x24Var.r(false);
                if (!z) {
                    this.x.z();
                }
            }
        }
        this.G = null;
        x24 x24Var2 = this.x;
        if (x24Var2 != null) {
            x24Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            cl9Var.setEmojiOpened(false);
        }
        Y(false);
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
            i = gl.M(245.0f);
        } else {
            i = this.F;
        }
        x24 x24Var = this.x;
        float f4 = 0.0f;
        s12 s12Var = this.b;
        if (x24Var != null) {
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
            x24Var.setTranslationY(f2);
        }
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            boolean z = this.y;
            if (z) {
                f = i;
            } else {
                if (!this.M && this.F <= 0) {
                    i2 = gl.n;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.E) {
                f += s12Var.i4;
            }
            cl9Var.getBottomContainer().animate().cancel();
            cl9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.E) {
                f4 += s12Var.i4;
            }
            cl9Var.setBottomGradientTranslationY(-f4);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = cl9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-i3).setDuration(320L).setInterpolator(t43.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        s12 s12Var = this.b;
        if (s12Var.Z1 == null) {
            return;
        }
        s12 s12Var2 = new s12(getContext(), s12Var.Z1, false, false, true, this.a);
        s12Var2.W3 = new y72(this, s12Var2);
        s12Var2.d2.g0();
        s12Var2.u1(1, true);
        s12Var2.Q0(i);
        s12Var2.t4 = new r72(this, s12Var2);
        s12Var2.S1 = new r72(this, s12Var2);
        s12Var2.R1 = new z72(this, s12Var2);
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
            xk9 xk9Var = this.r;
            if (!xk9Var.p2()) {
                return false;
            }
            TL_iv.RichMessage h2 = xk9Var.h2();
            ot6.d0(k5.a(this.n).a).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, h2);
            pr1 pr1Var = cv1Var.a0;
            if (pr1Var != null) {
                pr1Var.setRichDraftPreview(h2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final mi9 U() {
        xk9 xk9Var = this.r;
        mi9 focusedEditTextOrNull = xk9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.G = focusedEditTextOrNull;
            this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        mi9 mi9Var = this.G;
        if (mi9Var != null) {
            return mi9Var;
        }
        return xk9Var.O2();
    }

    public final int V(mi9 mi9Var) {
        if (mi9Var == this.G && this.r.getFocusedEditTextOrNull() != mi9Var) {
            return Math.min(this.H, mi9Var.length());
        }
        return Math.max(0, mi9Var.getSelectionEnd());
    }

    public final void X() {
        boolean z = this.y;
        xk9 xk9Var = this.r;
        if (z) {
            mi9 O2 = xk9Var.O2();
            if (O2 != null) {
                O2.O();
                gl.F3(O2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            s12 s12Var = this.b;
            x24 x24Var = new x24(s12Var.Z1, true, false, false, getContext(), true, null, s12Var.o3, true, this.a, false, false);
            this.x = x24Var;
            x24Var.setVisibility(8);
            x24 x24Var2 = this.x;
            x24Var2.x2 = false;
            x24Var2.setBottomInset(gl.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new a82(this));
            addView(this.x, que.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        mi9 O22 = xk9Var.O2();
        if (O22 != null) {
            gl.u1(O22);
        }
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            cl9Var.setEmojiOpened(true);
        }
        Y(false);
        requestLayout();
    }

    public final void Y(boolean z) {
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
                        f2 = gl.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new k02(s12Var, z2, (byte) 3)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    p02Var.setAlpha(f);
                    if (z2) {
                        f2 = gl.M(48.0f);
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
            i2 = gl.M(62.0f);
        }
        this.L = i2;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void Z() {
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
                i = gl.M(62.0f);
            }
        }
        if (this.L != i) {
            this.L = i;
            R();
        }
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b82.a0():void");
    }

    public final void b0() {
        boolean z;
        float f;
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            xk9 xk9Var = this.r;
            boolean p2 = xk9Var.p2();
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null && !kj9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = cl9Var.r;
            ImageView imageView2 = cl9Var.n;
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

    public final void c0() {
        boolean z;
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            int i = this.n;
            boolean z2 = false;
            if (!ce7.s1(i).D4() && !pdc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            ez1 sendButton = cl9Var.getSendButton();
            if (z) {
                xk9 xk9Var = this.r;
                if (cm9.d(xk9Var.t3, xk9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            cl9Var.setPremiumLocked(z);
        }
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b82.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.i5) {
            c0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        xk9 xk9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof cv1) && xk9Var.p2() && T()) {
                ks2.v(null, 2131745722, new e31(this.s, this.a), 2131623990, 36);
                return true;
            }
        } else if (!xk9Var.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        x24 x24Var;
        xk9 xk9Var = this.r;
        lk9 lk9Var = xk9Var.v3;
        bpb bpbVar = xk9Var.w3;
        if (!lk9Var.w() || !bpbVar.onTouchEvent(motionEvent)) {
            if (this.E && (x24Var = this.x) != null) {
                height = (int) x24Var.getY();
            } else {
                height = getHeight() - this.F;
            }
            int M = (height - gl.M(60.0f)) - this.L;
            if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < M) {
                Q(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > gl.M(60.0f) && motionEvent.getY() < M)) && bpbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && xk9Var.h3(motionEvent)) {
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
        int i;
        cl9 cl9Var = this.s;
        if (cl9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - gl.M(44.0f)) / 2) + gl.m) - gl.M(8.0f);
        xk9 xk9Var = this.r;
        if (xk9Var.getChildCount() <= 0) {
            i = xk9Var.getPaddingTop();
        } else {
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < xk9Var.getChildCount(); i3++) {
                View childAt = xk9Var.getChildAt(i3);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 == Integer.MAX_VALUE) {
                i = xk9Var.getPaddingTop();
            } else {
                i = i2;
            }
        }
        cl9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, i));
    }

    @Override
    public int getCurrentItemTop() {
        xk9 xk9Var = this.r;
        if (xk9Var.getChildCount() <= 0) {
            int paddingTop = xk9Var.getPaddingTop();
            this.J = paddingTop;
            xk9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xk9Var.getChildCount(); i2++) {
            View childAt = xk9Var.getChildAt(i2);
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
        xk9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - gl.m;
        int M = gl.M(7.0f);
        if (i3 < gl.M(7.0f) || !z) {
            i3 = M;
        }
        this.J = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - gl.m) - a.getCurrentActionBarHeight();
    }

    public qob getTextSelectionHelper() {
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
                x24 x24Var = this.x;
                if (x24Var != null) {
                    x24Var.r(false);
                    this.x.z();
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
        ep7.f(this.n).b(this, ep7.i5);
        c0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.n).n(this, ep7.i5);
    }

    @Override
    public final void p() {
        x77 x77Var = this.P;
        if (x77Var != null) {
            x77Var.g();
            this.P = null;
        }
        gr2 gr2Var = this.w;
        if (gr2Var != null) {
            gr2Var.n();
        }
        xk9 xk9Var = this.r;
        if (xk9Var != null) {
            xk9Var.u2();
        }
        x24 x24Var = this.x;
        if (x24Var != null) {
            x24Var.A();
        }
    }

    @Override
    public final boolean q() {
        xk9 xk9Var = this.r;
        if (xk9Var != null) {
            xk9Var.u2();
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
    public final void v() {
        gr2 gr2Var = this.w;
        if (gr2Var != null) {
            gr2Var.n();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override
    public final void z() {
        boolean z;
        if (this.b.o3.Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.M = z;
        R();
        e0();
    }

    @Override
    public final void u() {
    }
}
