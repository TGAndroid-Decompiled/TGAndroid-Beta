package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public class r87 extends Dialog implements kp7 {
    public boolean A0;
    public bd2 B0;
    public qnb C0;
    public Paint D0;
    public float E;
    public final g87 F;
    public final m87 G;
    public final g87 H;
    public long I;
    public um J;
    public final n87 K;
    public final jm2 L;
    public final z57 M;
    public final ArrayList N;
    public int O;
    public final zj6 P;
    public bd2 Q;
    public int R;
    public ty1 S;
    public final Paint T;
    public c U;
    public lx1 V;
    public a02 W;
    public i87 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final h87 a0;
    public final wqb b;
    public boolean b0;
    public final int c;
    public float c0;
    public gs5 d;
    public FrameLayout d0;
    public Bitmap e;
    public j87 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final hsa i0;
    public final g15 j0;
    public final lm0 k0;
    public RectF l0;
    public bj4 m0;
    public Matrix n;
    public ry n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public bd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public r87(Context context, wqb wqbVar) {
        super(context, 2131755352);
        int i = aec.t0;
        this.c = i;
        this.d = gs5.e;
        this.N = new ArrayList();
        this.P = new zj6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = wqbVar;
        hm.S(getWindow());
        g87 g87Var = new g87(this, context, (byte) 1);
        this.F = g87Var;
        this.i0 = hsa.d(1, g87Var, g87Var);
        g87Var.setOnClickListener(new View.OnClickListener(this) {
            public final r87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r87 r87Var = this.b;
                switch (b) {
                    case 0:
                        r87Var.onBackPressed();
                        return;
                    default:
                        r87Var.onBackPressed();
                        return;
                }
            }
        });
        g87Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new r82(this, (byte) 1));
        g15 g15Var = new g15();
        this.j0 = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.k0 = lm0Var;
        lm0Var.h = new amc(g87Var);
        lm0Var.i = g87Var;
        m87 m87Var = new m87(this, context, wqbVar);
        this.G = m87Var;
        m87Var.setClipToPadding(false);
        g87Var.addView(m87Var, dve.e(-1, -1, 119));
        a54 a54Var = new a54(this, (byte) 19);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(g87Var, a54Var);
        n87 n87Var = new n87(this, context, wqbVar);
        this.K = n87Var;
        n87Var.setOnClickListener(new View.OnClickListener(this) {
            public final r87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r87 r87Var = this.b;
                switch (b) {
                    case 0:
                        r87Var.onBackPressed();
                        return;
                    default:
                        r87Var.onBackPressed();
                        return;
                }
            }
        });
        n87Var.setOnItemClickListener(new mh4(this, (byte) 13));
        n87Var.setOnScrollListener(new wp2(this, (byte) 27));
        n87Var.setItemAnimator(new fc2(null, n87Var, wqbVar));
        z57 z57Var = new z57(this, (byte) 2);
        this.M = z57Var;
        z57Var.O = new as1(this, (byte) 10);
        n87Var.setLayoutManager(z57Var);
        n87Var.i(new bs1((byte) 10));
        jm2 jm2Var = new jm2(this, context, wqbVar, (byte) 1);
        this.L = jm2Var;
        n87Var.setAdapter(jm2Var);
        n87Var.setVerticalScrollBarEnabled(false);
        n87Var.setOverScrollMode(2);
        m87Var.addView(n87Var, dve.c(-2.0f, -1));
        g87 g87Var2 = new g87(this, context, (byte) 0);
        this.H = g87Var2;
        g87Var.addView(g87Var2, dve.c(-1.0f, -1));
        this.a0 = new h87(this, g87Var2, i);
    }

    public final void a(e eVar) {
        h63 h63Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            ye7.t1(i).F0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, hm.L(24.0f));
            ?? x69Var = new x69(5, this.c, this.b, getContext(), null);
            this.e0 = x69Var;
            x69Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(hm.L(4.0f), hm.L(22.0f), hm.L(4.0f), hm.L(22.0f));
            this.e0.setDelegate(new k87(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(nd6.M0(2131754436, null));
            this.e0.setBubbleOffset(hm.L(-25.0f));
            this.e0.setMiniBubblesOffset(hm.L(2.0f));
            this.G.addView(this.d0, dve.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, dve.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = ye7.t1(i).Y4;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                op7.f(i).b(this, op7.v3);
            }
            j87 j87Var = this.e0;
            if (j87Var != null && !j87Var.h1) {
                j87Var.h1 = true;
                j87Var.i1 = true;
                l63 l63Var = j87Var.y0;
                if (l63Var != null && (h63Var = l63Var.m) != null && !h63Var.M1) {
                    h63Var.M1 = true;
                    h63Var.N1 = true;
                    d3a d3aVar = h63Var.i0;
                    if (d3aVar != null) {
                        d3aVar.invalidate();
                    }
                    t2a t2aVar = h63Var.j0;
                    if (t2aVar != null) {
                        t2aVar.invalidate();
                    }
                }
            }
            new nz5(this.F, false, new gl3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        ry ryVar = this.n0;
        if (ryVar != null) {
            int[] iArr2 = (int[]) ryVar.c;
            oqc oqcVar = (oqc) ryVar.d;
            if (!ryVar.b || (!oqcVar.H3 && oqcVar.isAttachedToWindow() && !oqcVar.l0.isEmpty())) {
                int[] iArr3 = oqcVar.I3;
                RectF rectF = oqcVar.l0;
                oqcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                ryVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = hm.L(22.0f) + ((i - this.W.l()) - hm.L(6.0f));
            iArr[1] = hm.L(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = b10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        j87 j87Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        float f = 0.0f;
        if (!z && (j87Var = this.e0) != null && this.f0) {
            j87Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-hm.L(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new d30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(r53.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(s67 s67Var) {
        n67 j = j(s67Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((s67) obj);
            }
            return;
        }
        e(s67Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == op7.v3 && (messages_availableeffects = ye7.t1(this.c).Y4) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        i87 i87Var = this.X;
        if (i87Var != null) {
            i87Var.invalidate();
        }
        a02 a02Var = this.W;
        if (a02Var != null) {
            a02Var.invalidate();
        }
        c(new c87(this, (byte) 2), false);
        this.F.invalidate();
        op7.f(this.c).n(this, op7.v3);
    }

    public final void e(s67 s67Var) {
        bd2 bd2Var;
        n87 n87Var = this.K;
        if (n87Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < n87Var.getChildCount()) {
                View childAt = n87Var.getChildAt(i2);
                if (childAt instanceof bd2) {
                    bd2Var = (bd2) childAt;
                    if (bd2Var.getMessageObject() == s67Var) {
                        break;
                    }
                }
                i2++;
            } else {
                bd2Var = null;
                break;
            }
        }
        bd2 bd2Var2 = bd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == s67Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (bd2Var2 == null) {
            n87Var.getAdapter().g(i3);
            return;
        }
        s67Var.M1 = true;
        bd2Var2.z3(s67Var, bd2Var2.getCurrentMessagesGroup(), bd2Var2.K2(), bd2Var2.L2(), bd2Var2.C2(), false);
        n87Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        hsa.f(false);
        hsa hsaVar = this.i0;
        if (hsaVar != null) {
            hsaVar.b(this.F);
        }
        super.dismiss();
        op7.f(this.c).n(this, op7.v3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float L = hm.L(28.0f) + this.C0.c;
            RectF rectF = hm.P;
            float f7 = L / 2.0f;
            float f8 = f5 - f7;
            float L2 = hm.L(32.0f) / 2.0f;
            rectF.set(f8, f6 - L2, f5 + f7, f6 + L2);
            canvas.save();
            canvas.drawRoundRect(rectF, L2, L2, this.D0);
            this.C0.c(f8 + hm.L(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        s67 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            bd2 bd2Var = this.Q;
            if (bd2Var != null && (messageObject = bd2Var.getMessageObject()) != null) {
                TLRPC.Message message = messageObject.k;
                if ((message.flags2 & 4) != 0) {
                    this.q0 = true;
                    return message.effect;
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    @Override
    public final boolean isShowing() {
        return !this.u0;
    }

    public final n67 j(s67 s67Var) {
        if (s67Var.c1() != 0) {
            n67 n67Var = (n67) this.P.f(s67Var.c1());
            if (n67Var == null || (n67Var.d.size() > 1 && n67Var.d(s67Var) != null)) {
                return n67Var;
            }
            return null;
        }
        return null;
    }

    public final void k() {
        super.dismiss();
    }

    public final void l() {
        super.dismiss();
    }

    public final void n(boolean z) {
        z57 z57Var;
        int i;
        n87 n87Var = this.K;
        if (n87Var != null && n87Var.getAdapter() != null && (z57Var = this.M) != null) {
            int b = n87Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            z57Var.h1(i, hm.L(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        ry ryVar = this.n0;
        if (ryVar != null) {
            oqc oqcVar = (oqc) ryVar.d;
            oqcVar.H3 = z;
            oqcVar.invalidate();
            return;
        }
        a02 a02Var = this.W;
        if (a02Var != null) {
            if (z) {
                f = 0.0f;
            }
            a02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            hm.t1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        j87 j87Var = this.e0;
        if (j87Var != null && j87Var.getReactionsWindow() != null) {
            if (!this.e0.getReactionsWindow().D) {
                this.e0.getReactionsWindow().d();
                return;
            }
            return;
        }
        this.q0 = true;
        super.onBackPressed();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        g87 g87Var = this.F;
        setContentView(g87Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        g87Var.setSystemUiVisibility(256);
        hm.j3(g87Var, !brb.I.o());
    }

    public final void p(long j) {
        int i;
        s67 s67Var;
        TLRPC.TL_availableEffect a1;
        this.I = j;
        boolean i2 = this.P.i();
        ArrayList arrayList = this.N;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            s67Var = (s67) arrayList.get(i);
        } else {
            s67Var = null;
        }
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (a1 = ye7.t1(this.c).a1(j)) != null) {
            this.e0.setSelectedReactionAnimated(l79.e(a1));
        }
    }

    public final void q(bw5 bw5Var) {
        int i = brb.E8;
        wqb wqbVar = this.b;
        bw5Var.U(brb.p1(0.06f, brb.v0(i, wqbVar)));
        bw5Var.R(this.k0, swd.k(wqbVar), false);
        ViewGroup viewGroup = bw5Var.A;
        this.Z = viewGroup;
        this.G.addView(viewGroup, dve.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        zj6 zj6Var;
        bd2 bd2Var;
        int i;
        int i2;
        bd2 bd2Var2;
        ArrayList arrayList2;
        n67 n67Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            zj6Var = this.P;
            if (i4 >= size) {
                break;
            }
            s67 s67Var = (s67) arrayList.get(i4);
            if (s67Var.z2()) {
                n67 n67Var2 = (n67) zj6Var.f(s67Var.d1());
                if (n67Var2 == null) {
                    n67Var2 = new n67();
                    n67Var2.n = false;
                    long c1 = s67Var.c1();
                    n67Var2.a = c1;
                    zj6Var.k(c1, n67Var2);
                }
                ArrayList arrayList3 = n67Var2.d;
                if (n67Var2.d(s67Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((s67) arrayList3.get(i5)).e1() != s67Var.e1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(s67Var);
                            break;
                        }
                    }
                }
            } else if (s67Var.d1() != 0) {
                s67Var.k.grouped_id = 0L;
                s67Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < zj6Var.m(); i6++) {
            ((n67) zj6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            s67 s67Var2 = (s67) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                bd2 bd2Var3 = this.B0;
                if (bd2Var3 == null) {
                    bd2 bd2Var4 = new bd2(getContext(), this.c, true, null, this.b);
                    this.B0 = bd2Var4;
                    bd2Var = bd2Var4;
                } else {
                    bd2Var = bd2Var3;
                }
                bd2Var.f6 = false;
                bd2Var.h6 = false;
                bd2Var.i6 = false;
                bd2Var.j6 = false;
                bd2Var.k6 = false;
                n67 n67Var3 = (n67) zj6Var.f(s67Var2.c1());
                nm nmVar = bd2Var.U0;
                nmVar.p0 = true;
                ImageReceiver imageReceiver = bd2Var.A7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = bd2Var.T7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = bd2Var.F7;
                imageReceiver3.p0 = true;
                if (n67Var3 != null) {
                    ArrayList arrayList5 = n67Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != n67Var3.f.size()) {
                            n67Var3.a();
                        }
                        bd2Var.ud = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            s67 s67Var3 = (s67) arrayList5.get(i9);
                            k67 d = n67Var3.d(s67Var3);
                            if (d != null && (d.l & 4) != 0) {
                                bd2 bd2Var5 = bd2Var;
                                arrayList2 = arrayList5;
                                n67Var = n67Var3;
                                bd2Var5.y3(s67Var3, n67Var, false, false, false, false);
                                bd2Var2 = bd2Var5;
                                i2 += bd2Var2.b7;
                            } else {
                                n67 n67Var4 = n67Var3;
                                bd2Var2 = bd2Var;
                                arrayList2 = arrayList5;
                                n67Var = n67Var4;
                            }
                            i9++;
                            n67 n67Var5 = n67Var;
                            arrayList5 = arrayList2;
                            bd2Var = bd2Var2;
                            n67Var3 = n67Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                bd2Var.y3(s67Var2, n67Var3, false, false, false, false);
                nmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                bd2Var.S3();
                i2 = bd2Var.b7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        n87 n87Var = this.K;
        n87Var.getAdapter().f();
        int b = n87Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, hm.L(12.0f), true);
    }

    public final a02 s(a02 a02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = a02Var;
        i87 i87Var = new i87(this, getContext(), a02Var.d, this.b, a02Var, z);
        this.X = i87Var;
        i87Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        a02 a02Var2 = this.W;
        i87 i87Var2 = this.X;
        i87Var2.H = a02Var2.H;
        i87Var2.t0 = a02Var2.t0;
        i87Var2.f0.t(a02Var2.f0.i, false, true);
        i87Var2.g0 = a02Var2.g0;
        i87Var2.setEmoji(a02Var2.n.f[0]);
        i87Var2.i(a02Var2.x, a02Var2.w, true);
        i87Var2.S.e(true, a02Var2.S.c);
        i87Var2.F.e(true, a02Var2.F.c);
        int i = a02Var2.L;
        int i2 = a02Var2.M;
        i87Var2.L = i;
        i87Var2.M = i2;
        float f = a02Var2.P;
        float f2 = a02Var2.Q;
        i87Var2.P = f;
        i87Var2.Q = f2;
        this.X.S.e(true, a02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(a02Var.getWidth(), a02Var.getHeight()));
        a02 a02Var3 = this.W;
        a02Var.getHeight();
        this.Y = a02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        hsa.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        ex9.d(new kfc() {
            @Override
            public final void a(Object obj, Object obj2) {
                r87 r87Var = r87.this;
                r87Var.o(false, alpha);
                r87Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                r87Var.h = paint;
                Bitmap bitmap = r87Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                r87Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                r87Var.n = new Matrix();
                g15 g15Var = r87Var.j0;
                g15Var.a((Bitmap) obj2);
                ul0.c(g15Var, r87Var.F);
                ViewGroup viewGroup = r87Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        g87 g87Var = this.H;
        if (g87Var != null) {
            g87Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        qnb qnbVar = null;
        if (i > 0) {
            qnbVar = new qnb(h2b.b1(false, nd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hm.o());
        }
        this.C0 = qnbVar;
        if (this.D0 == null) {
            Paint paint = new Paint(1);
            this.D0 = paint;
            paint.setColor(1073741824);
        }
        this.K.invalidate();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.N;
            if (i2 < arrayList.size()) {
                s67 s67Var = (s67) arrayList.get(i2);
                if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    messageMedia.spoiler = z;
                }
                i2++;
            } else {
                this.L.f();
                return;
            }
        }
    }

    public final void u() {
        if (this.f0) {
            return;
        }
        this.g0 = false;
        this.f0 = true;
        this.e0.m(null, null, true);
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(r53.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
