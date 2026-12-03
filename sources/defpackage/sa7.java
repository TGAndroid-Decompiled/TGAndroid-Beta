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
public class sa7 extends Dialog implements zr7 {
    public boolean A0;
    public ld2 B0;
    public mqb C0;
    public Paint D0;
    public float E;
    public final ha7 F;
    public final na7 G;
    public final ha7 H;
    public long I;
    public bm J;
    public final oa7 K;
    public final tm2 L;
    public final z77 M;
    public final ArrayList N;
    public int O;
    public final zl6 P;
    public ld2 Q;
    public int R;
    public vy1 S;
    public final Paint T;
    public c U;
    public lx1 V;
    public c02 W;
    public ja7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final ia7 a0;
    public final rtb b;
    public boolean b0;
    public final int c;
    public float c0;
    public eu5 d;
    public FrameLayout d0;
    public Bitmap e;
    public ka7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final dva i0;
    public final w25 j0;
    public final im0 k0;
    public RectF l0;
    public pk4 m0;
    public Matrix n;
    public dy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public ld2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public sa7(Context context, rtb rtbVar) {
        super(context, 2131755352);
        int i = xgc.t0;
        this.c = i;
        this.d = eu5.e;
        this.N = new ArrayList();
        this.P = new zl6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = rtbVar;
        ol.T(getWindow());
        ha7 ha7Var = new ha7(this, context, (byte) 1);
        this.F = ha7Var;
        this.i0 = dva.d(1, ha7Var, ha7Var);
        ha7Var.setOnClickListener(new View.OnClickListener(this) {
            public final sa7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sa7 sa7Var = this.b;
                switch (b) {
                    case 0:
                        sa7Var.onBackPressed();
                        return;
                    default:
                        sa7Var.onBackPressed();
                        return;
                }
            }
        });
        ha7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 1));
        w25 w25Var = new w25();
        this.j0 = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.k0 = im0Var;
        im0Var.h = new yoc(ha7Var);
        im0Var.i = ha7Var;
        na7 na7Var = new na7(this, context, rtbVar);
        this.G = na7Var;
        na7Var.setClipToPadding(false);
        ha7Var.addView(na7Var, sye.e(-1, -1, 119));
        zo3 zo3Var = new zo3(this, (byte) 18);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(ha7Var, zo3Var);
        oa7 oa7Var = new oa7(this, context, rtbVar);
        this.K = oa7Var;
        oa7Var.setOnClickListener(new View.OnClickListener(this) {
            public final sa7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sa7 sa7Var = this.b;
                switch (b) {
                    case 0:
                        sa7Var.onBackPressed();
                        return;
                    default:
                        sa7Var.onBackPressed();
                        return;
                }
            }
        });
        oa7Var.setOnItemClickListener(new uj4(this, (byte) 12));
        oa7Var.setOnScrollListener(new gq2(this, (byte) 27));
        oa7Var.setItemAnimator(new pc2(null, oa7Var, rtbVar));
        z77 z77Var = new z77(this, (byte) 2);
        this.M = z77Var;
        z77Var.O = new as1(this, (byte) 10);
        oa7Var.setLayoutManager(z77Var);
        oa7Var.i(new bs1((byte) 10));
        tm2 tm2Var = new tm2(this, context, rtbVar, (byte) 1);
        this.L = tm2Var;
        oa7Var.setAdapter(tm2Var);
        oa7Var.setVerticalScrollBarEnabled(false);
        oa7Var.setOverScrollMode(2);
        na7Var.addView(oa7Var, sye.c(-2.0f, -1));
        ha7 ha7Var2 = new ha7(this, context, (byte) 0);
        this.H = ha7Var2;
        ha7Var.addView(ha7Var2, sye.c(-1.0f, -1));
        this.a0 = new ia7(this, ha7Var2, i);
    }

    public final void a(e eVar) {
        z63 z63Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            yg7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, ol.M(24.0f));
            ?? q99Var = new q99(5, this.c, this.b, getContext(), null);
            this.e0 = q99Var;
            q99Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(ol.M(4.0f), ol.M(22.0f), ol.M(4.0f), ol.M(22.0f));
            this.e0.setDelegate(new la7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(of6.M0(2131754436, null));
            this.e0.setBubbleOffset(ol.M(-25.0f));
            this.e0.setMiniBubblesOffset(ol.M(2.0f));
            this.G.addView(this.d0, sye.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, sye.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = yg7.s1(i).X4;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                ds7.f(i).b(this, ds7.v3);
            }
            ka7 ka7Var = this.e0;
            if (ka7Var != null && !ka7Var.h1) {
                ka7Var.h1 = true;
                ka7Var.i1 = true;
                d73 d73Var = ka7Var.y0;
                if (d73Var != null && (z63Var = d73Var.m) != null && !z63Var.M1) {
                    z63Var.M1 = true;
                    z63Var.N1 = true;
                    u5a u5aVar = z63Var.i0;
                    if (u5aVar != null) {
                        u5aVar.invalidate();
                    }
                    k5a k5aVar = z63Var.j0;
                    if (k5aVar != null) {
                        k5aVar.invalidate();
                    }
                }
            }
            new m16(this.F, false, new wl3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        dy dyVar = this.n0;
        if (dyVar != null) {
            int[] iArr2 = (int[]) dyVar.c;
            ntc ntcVar = (ntc) dyVar.d;
            if (!dyVar.b || (!ntcVar.H3 && ntcVar.isAttachedToWindow() && !ntcVar.l0.isEmpty())) {
                int[] iArr3 = ntcVar.I3;
                RectF rectF = ntcVar.l0;
                ntcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                dyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = ol.M(22.0f) + ((i - this.W.l()) - ol.M(6.0f));
            iArr[1] = ol.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = z00.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        ka7 ka7Var;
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
        if (!z && (ka7Var = this.e0) != null && this.f0) {
            ka7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-ol.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        ofFloat.addUpdateListener(new a30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(j63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(s87 s87Var) {
        n87 j = j(s87Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((s87) obj);
            }
            return;
        }
        e(s87Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == ds7.v3 && (messages_availableeffects = yg7.s1(this.c).X4) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        ja7 ja7Var = this.X;
        if (ja7Var != null) {
            ja7Var.invalidate();
        }
        c02 c02Var = this.W;
        if (c02Var != null) {
            c02Var.invalidate();
        }
        c(new da7(this, (byte) 2), false);
        this.F.invalidate();
        ds7.f(this.c).n(this, ds7.v3);
    }

    public final void e(s87 s87Var) {
        ld2 ld2Var;
        oa7 oa7Var = this.K;
        if (oa7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < oa7Var.getChildCount()) {
                View childAt = oa7Var.getChildAt(i2);
                if (childAt instanceof ld2) {
                    ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject() == s87Var) {
                        break;
                    }
                }
                i2++;
            } else {
                ld2Var = null;
                break;
            }
        }
        ld2 ld2Var2 = ld2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == s87Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (ld2Var2 == null) {
            oa7Var.getAdapter().g(i3);
            return;
        }
        s87Var.M1 = true;
        ld2Var2.z3(s87Var, ld2Var2.getCurrentMessagesGroup(), ld2Var2.K2(), ld2Var2.L2(), ld2Var2.C2(), false);
        oa7Var.getAdapter().g(i3);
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
        dva.f(false);
        dva dvaVar = this.i0;
        if (dvaVar != null) {
            dvaVar.b(this.F);
        }
        super.dismiss();
        ds7.f(this.c).n(this, ds7.v3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = ol.M(28.0f) + this.C0.c;
            RectF rectF = ol.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = ol.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + ol.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        s87 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            ld2 ld2Var = this.Q;
            if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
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

    public final n87 j(s87 s87Var) {
        if (s87Var.c1() != 0) {
            n87 n87Var = (n87) this.P.f(s87Var.c1());
            if (n87Var == null || (n87Var.d.size() > 1 && n87Var.d(s87Var) != null)) {
                return n87Var;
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
        z77 z77Var;
        int i;
        oa7 oa7Var = this.K;
        if (oa7Var != null && oa7Var.getAdapter() != null && (z77Var = this.M) != null) {
            int b = oa7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            z77Var.h1(i, ol.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        dy dyVar = this.n0;
        if (dyVar != null) {
            ntc ntcVar = (ntc) dyVar.d;
            ntcVar.H3 = z;
            ntcVar.invalidate();
            return;
        }
        c02 c02Var = this.W;
        if (c02Var != null) {
            if (z) {
                f = 0.0f;
            }
            c02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            ol.u1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        ka7 ka7Var = this.e0;
        if (ka7Var != null && ka7Var.getReactionsWindow() != null) {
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
        ha7 ha7Var = this.F;
        setContentView(ha7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        ha7Var.setSystemUiVisibility(256);
        ol.k3(ha7Var, !wtb.I.o());
    }

    public final void p(long j) {
        int i;
        s87 s87Var;
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i2 = this.P.i();
        ArrayList arrayList = this.N;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            s87Var = (s87) arrayList.get(i);
        } else {
            s87Var = null;
        }
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = yg7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(ea9.e(Z0));
        }
    }

    public final void q(by5 by5Var) {
        int i = wtb.E8;
        rtb rtbVar = this.b;
        by5Var.W(wtb.p1(0.06f, wtb.v0(i, rtbVar)));
        by5Var.T(this.k0, h0e.k(rtbVar), false);
        ViewGroup viewGroup = by5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, sye.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        zl6 zl6Var;
        ld2 ld2Var;
        int i;
        int i2;
        ld2 ld2Var2;
        ArrayList arrayList2;
        n87 n87Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            zl6Var = this.P;
            if (i4 >= size) {
                break;
            }
            s87 s87Var = (s87) arrayList.get(i4);
            if (s87Var.z2()) {
                n87 n87Var2 = (n87) zl6Var.f(s87Var.d1());
                if (n87Var2 == null) {
                    n87Var2 = new n87();
                    n87Var2.n = false;
                    long c1 = s87Var.c1();
                    n87Var2.a = c1;
                    zl6Var.k(c1, n87Var2);
                }
                ArrayList arrayList3 = n87Var2.d;
                if (n87Var2.d(s87Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((s87) arrayList3.get(i5)).e1() != s87Var.e1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(s87Var);
                            break;
                        }
                    }
                }
            } else if (s87Var.d1() != 0) {
                s87Var.k.grouped_id = 0L;
                s87Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < zl6Var.m(); i6++) {
            ((n87) zl6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            s87 s87Var2 = (s87) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                ld2 ld2Var3 = this.B0;
                if (ld2Var3 == null) {
                    ld2 ld2Var4 = new ld2(getContext(), this.c, true, null, this.b);
                    this.B0 = ld2Var4;
                    ld2Var = ld2Var4;
                } else {
                    ld2Var = ld2Var3;
                }
                ld2Var.i6 = false;
                ld2Var.k6 = false;
                ld2Var.l6 = false;
                ld2Var.m6 = false;
                ld2Var.n6 = false;
                n87 n87Var3 = (n87) zl6Var.f(s87Var2.c1());
                ul ulVar = ld2Var.U0;
                ulVar.p0 = true;
                ImageReceiver imageReceiver = ld2Var.D7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = ld2Var.W7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = ld2Var.I7;
                imageReceiver3.p0 = true;
                if (n87Var3 != null) {
                    ArrayList arrayList5 = n87Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != n87Var3.f.size()) {
                            n87Var3.a();
                        }
                        ld2Var.xd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            s87 s87Var3 = (s87) arrayList5.get(i9);
                            k87 d = n87Var3.d(s87Var3);
                            if (d != null && (d.l & 4) != 0) {
                                ld2 ld2Var5 = ld2Var;
                                arrayList2 = arrayList5;
                                n87Var = n87Var3;
                                ld2Var5.y3(s87Var3, n87Var, false, false, false, false);
                                ld2Var2 = ld2Var5;
                                i2 += ld2Var2.e7;
                            } else {
                                n87 n87Var4 = n87Var3;
                                ld2Var2 = ld2Var;
                                arrayList2 = arrayList5;
                                n87Var = n87Var4;
                            }
                            i9++;
                            n87 n87Var5 = n87Var;
                            arrayList5 = arrayList2;
                            ld2Var = ld2Var2;
                            n87Var3 = n87Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                ld2Var.y3(s87Var2, n87Var3, false, false, false, false);
                ulVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                ld2Var.T3();
                i2 = ld2Var.e7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        oa7 oa7Var = this.K;
        oa7Var.getAdapter().f();
        int b = oa7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, ol.M(12.0f), true);
    }

    public final c02 s(c02 c02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = c02Var;
        ja7 ja7Var = new ja7(this, getContext(), c02Var.d, this.b, c02Var, z);
        this.X = ja7Var;
        ja7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        c02 c02Var2 = this.W;
        ja7 ja7Var2 = this.X;
        ja7Var2.H = c02Var2.H;
        ja7Var2.t0 = c02Var2.t0;
        ja7Var2.f0.t(c02Var2.f0.i, false, true);
        ja7Var2.g0 = c02Var2.g0;
        ja7Var2.setEmoji(c02Var2.n.f[0]);
        ja7Var2.i(c02Var2.x, c02Var2.w, true);
        ja7Var2.S.e(true, c02Var2.S.c);
        ja7Var2.F.e(true, c02Var2.F.c);
        int i = c02Var2.L;
        int i2 = c02Var2.M;
        ja7Var2.L = i;
        ja7Var2.M = i2;
        float f = c02Var2.P;
        float f2 = c02Var2.Q;
        ja7Var2.P = f;
        ja7Var2.Q = f2;
        this.X.S.e(true, c02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(c02Var.getWidth(), c02Var.getHeight()));
        c02 c02Var3 = this.W;
        c02Var.getHeight();
        this.Y = c02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        dva.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        vz9.d(new iic() {
            @Override
            public final void a(Object obj, Object obj2) {
                sa7 sa7Var = sa7.this;
                sa7Var.o(false, alpha);
                sa7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                sa7Var.h = paint;
                Bitmap bitmap = sa7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                sa7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                sa7Var.n = new Matrix();
                w25 w25Var = sa7Var.j0;
                w25Var.a((Bitmap) obj2);
                rl0.d(w25Var, sa7Var.F);
                ViewGroup viewGroup = sa7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        ha7 ha7Var = this.H;
        if (ha7Var != null) {
            ha7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mqb mqbVar = null;
        if (i > 0) {
            mqbVar = new mqb(e5b.b1(false, of6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ol.o());
        }
        this.C0 = mqbVar;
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
                s87 s87Var = (s87) arrayList.get(i2);
                if (s87Var != null && (message = s87Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(j63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
