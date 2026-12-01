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
public class aa7 extends Dialog implements jr7 {
    public boolean A0;
    public yc2 B0;
    public spb C0;
    public Paint D0;
    public float E;
    public final p97 F;
    public final v97 G;
    public final p97 H;
    public long I;
    public tl J;
    public final w97 K;
    public final fm2 L;
    public final h77 M;
    public final ArrayList N;
    public int O;
    public final gl6 P;
    public yc2 Q;
    public int R;
    public iy1 S;
    public final Paint T;
    public c U;
    public yw1 V;
    public pz1 W;
    public r97 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final q97 a0;
    public final ysb b;
    public boolean b0;
    public final int c;
    public float c0;
    public lt5 d;
    public FrameLayout d0;
    public Bitmap e;
    public s97 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final kua i0;
    public final d25 j0;
    public final wl0 k0;
    public RectF l0;
    public wj4 m0;
    public Matrix n;
    public px n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yc2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public aa7(Context context, ysb ysbVar) {
        super(context, 2131755352);
        int i = bgc.t0;
        this.c = i;
        this.d = lt5.e;
        this.N = new ArrayList();
        this.P = new gl6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = ysbVar;
        gl.T(getWindow());
        p97 p97Var = new p97(this, context, (byte) 1);
        this.F = p97Var;
        this.i0 = kua.d(1, p97Var, p97Var);
        p97Var.setOnClickListener(new View.OnClickListener(this) {
            public final aa7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aa7 aa7Var = this.b;
                switch (b) {
                    case 0:
                        aa7Var.onBackPressed();
                        return;
                    default:
                        aa7Var.onBackPressed();
                        return;
                }
            }
        });
        p97Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, (byte) 1));
        d25 d25Var = new d25();
        this.j0 = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.k0 = wl0Var;
        wl0Var.h = new aoc(p97Var);
        wl0Var.i = p97Var;
        v97 v97Var = new v97(this, context, ysbVar);
        this.G = v97Var;
        v97Var.setClipToPadding(false);
        p97Var.addView(v97Var, uxe.e(-1, -1, 119));
        fo3 fo3Var = new fo3(this, (byte) 20);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(p97Var, fo3Var);
        w97 w97Var = new w97(this, context, ysbVar);
        this.K = w97Var;
        w97Var.setOnClickListener(new View.OnClickListener(this) {
            public final aa7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aa7 aa7Var = this.b;
                switch (b) {
                    case 0:
                        aa7Var.onBackPressed();
                        return;
                    default:
                        aa7Var.onBackPressed();
                        return;
                }
            }
        });
        w97Var.setOnItemClickListener(new bj4(this, (byte) 12));
        w97Var.setOnScrollListener(new tp2(this, (byte) 27));
        w97Var.setItemAnimator(new cc2(null, w97Var, ysbVar));
        h77 h77Var = new h77(this, (byte) 2);
        this.M = h77Var;
        h77Var.O = new nr1(this, (byte) 10);
        w97Var.setLayoutManager(h77Var);
        w97Var.i(new or1((byte) 10));
        fm2 fm2Var = new fm2(this, context, ysbVar, (byte) 1);
        this.L = fm2Var;
        w97Var.setAdapter(fm2Var);
        w97Var.setVerticalScrollBarEnabled(false);
        w97Var.setOverScrollMode(2);
        v97Var.addView(w97Var, uxe.c(-2.0f, -1));
        p97 p97Var2 = new p97(this, context, (byte) 0);
        this.H = p97Var2;
        p97Var.addView(p97Var2, uxe.c(-1.0f, -1));
        this.a0 = new q97(this, p97Var2, i);
    }

    public final void a(e eVar) {
        g63 g63Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            fg7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, gl.M(24.0f));
            ?? y89Var = new y89(5, this.c, this.b, getContext(), null);
            this.e0 = y89Var;
            y89Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(gl.M(4.0f), gl.M(22.0f), gl.M(4.0f), gl.M(22.0f));
            this.e0.setDelegate(new t97(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(ve6.M0(2131754436, null));
            this.e0.setBubbleOffset(gl.M(-25.0f));
            this.e0.setMiniBubblesOffset(gl.M(2.0f));
            this.G.addView(this.d0, uxe.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, uxe.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = fg7.s1(i).X4;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                nr7.f(i).b(this, nr7.v3);
            }
            s97 s97Var = this.e0;
            if (s97Var != null && !s97Var.h1) {
                s97Var.h1 = true;
                s97Var.i1 = true;
                k63 k63Var = s97Var.y0;
                if (k63Var != null && (g63Var = k63Var.m) != null && !g63Var.M1) {
                    g63Var.M1 = true;
                    g63Var.N1 = true;
                    e5a e5aVar = g63Var.i0;
                    if (e5aVar != null) {
                        e5aVar.invalidate();
                    }
                    u4a u4aVar = g63Var.j0;
                    if (u4aVar != null) {
                        u4aVar.invalidate();
                    }
                }
            }
            new t06(this.F, false, new dl3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        px pxVar = this.n0;
        if (pxVar != null) {
            int[] iArr2 = (int[]) pxVar.c;
            rsc rscVar = (rsc) pxVar.d;
            if (!pxVar.b || (!rscVar.H3 && rscVar.isAttachedToWindow() && !rscVar.l0.isEmpty())) {
                int[] iArr3 = rscVar.I3;
                RectF rectF = rscVar.l0;
                rscVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                pxVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = gl.M(22.0f) + ((i - this.W.l()) - gl.M(6.0f));
            iArr[1] = gl.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = m00.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        s97 s97Var;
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
        if (!z && (s97Var = this.e0) != null && this.f0) {
            s97Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-gl.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        ofFloat.addUpdateListener(new n20((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(q53.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(a87 a87Var) {
        v77 j = j(a87Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((a87) obj);
            }
            return;
        }
        e(a87Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == nr7.v3 && (messages_availableeffects = fg7.s1(this.c).X4) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        r97 r97Var = this.X;
        if (r97Var != null) {
            r97Var.invalidate();
        }
        pz1 pz1Var = this.W;
        if (pz1Var != null) {
            pz1Var.invalidate();
        }
        c(new l97(this, (byte) 2), false);
        this.F.invalidate();
        nr7.f(this.c).n(this, nr7.v3);
    }

    public final void e(a87 a87Var) {
        yc2 yc2Var;
        w97 w97Var = this.K;
        if (w97Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < w97Var.getChildCount()) {
                View childAt = w97Var.getChildAt(i2);
                if (childAt instanceof yc2) {
                    yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject() == a87Var) {
                        break;
                    }
                }
                i2++;
            } else {
                yc2Var = null;
                break;
            }
        }
        yc2 yc2Var2 = yc2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == a87Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yc2Var2 == null) {
            w97Var.getAdapter().g(i3);
            return;
        }
        a87Var.M1 = true;
        yc2Var2.z3(a87Var, yc2Var2.getCurrentMessagesGroup(), yc2Var2.K2(), yc2Var2.L2(), yc2Var2.C2(), false);
        w97Var.getAdapter().g(i3);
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
        kua.f(false);
        kua kuaVar = this.i0;
        if (kuaVar != null) {
            kuaVar.b(this.F);
        }
        super.dismiss();
        nr7.f(this.c).n(this, nr7.v3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = gl.M(28.0f) + this.C0.c;
            RectF rectF = gl.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = gl.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + gl.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        a87 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            yc2 yc2Var = this.Q;
            if (yc2Var != null && (messageObject = yc2Var.getMessageObject()) != null) {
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

    public final v77 j(a87 a87Var) {
        if (a87Var.c1() != 0) {
            v77 v77Var = (v77) this.P.f(a87Var.c1());
            if (v77Var == null || (v77Var.d.size() > 1 && v77Var.d(a87Var) != null)) {
                return v77Var;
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
        h77 h77Var;
        int i;
        w97 w97Var = this.K;
        if (w97Var != null && w97Var.getAdapter() != null && (h77Var = this.M) != null) {
            int b = w97Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            h77Var.h1(i, gl.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        px pxVar = this.n0;
        if (pxVar != null) {
            rsc rscVar = (rsc) pxVar.d;
            rscVar.H3 = z;
            rscVar.invalidate();
            return;
        }
        pz1 pz1Var = this.W;
        if (pz1Var != null) {
            if (z) {
                f = 0.0f;
            }
            pz1Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            gl.u1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        s97 s97Var = this.e0;
        if (s97Var != null && s97Var.getReactionsWindow() != null) {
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
        p97 p97Var = this.F;
        setContentView(p97Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        p97Var.setSystemUiVisibility(256);
        gl.k3(p97Var, !ctb.I.o());
    }

    public final void p(long j) {
        int i;
        a87 a87Var;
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
            a87Var = (a87) arrayList.get(i);
        } else {
            a87Var = null;
        }
        if (a87Var != null) {
            TLRPC.Message message = a87Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = fg7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(m99.e(Z0));
        }
    }

    public final void q(ix5 ix5Var) {
        int i = ctb.E8;
        ysb ysbVar = this.b;
        ix5Var.W(ctb.p1(0.06f, ctb.v0(i, ysbVar)));
        ix5Var.T(this.k0, hzd.k(ysbVar), false);
        ViewGroup viewGroup = ix5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, uxe.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        gl6 gl6Var;
        yc2 yc2Var;
        int i;
        int i2;
        yc2 yc2Var2;
        ArrayList arrayList2;
        v77 v77Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            gl6Var = this.P;
            if (i4 >= size) {
                break;
            }
            a87 a87Var = (a87) arrayList.get(i4);
            if (a87Var.z2()) {
                v77 v77Var2 = (v77) gl6Var.f(a87Var.d1());
                if (v77Var2 == null) {
                    v77Var2 = new v77();
                    v77Var2.n = false;
                    long c1 = a87Var.c1();
                    v77Var2.a = c1;
                    gl6Var.k(c1, v77Var2);
                }
                ArrayList arrayList3 = v77Var2.d;
                if (v77Var2.d(a87Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((a87) arrayList3.get(i5)).e1() != a87Var.e1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(a87Var);
                            break;
                        }
                    }
                }
            } else if (a87Var.d1() != 0) {
                a87Var.k.grouped_id = 0L;
                a87Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < gl6Var.m(); i6++) {
            ((v77) gl6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            a87 a87Var2 = (a87) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                yc2 yc2Var3 = this.B0;
                if (yc2Var3 == null) {
                    yc2 yc2Var4 = new yc2(getContext(), this.c, true, null, this.b);
                    this.B0 = yc2Var4;
                    yc2Var = yc2Var4;
                } else {
                    yc2Var = yc2Var3;
                }
                yc2Var.f6 = false;
                yc2Var.h6 = false;
                yc2Var.i6 = false;
                yc2Var.j6 = false;
                yc2Var.k6 = false;
                v77 v77Var3 = (v77) gl6Var.f(a87Var2.c1());
                ml mlVar = yc2Var.U0;
                mlVar.p0 = true;
                ImageReceiver imageReceiver = yc2Var.A7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yc2Var.T7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yc2Var.F7;
                imageReceiver3.p0 = true;
                if (v77Var3 != null) {
                    ArrayList arrayList5 = v77Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != v77Var3.f.size()) {
                            v77Var3.a();
                        }
                        yc2Var.ud = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            a87 a87Var3 = (a87) arrayList5.get(i9);
                            s77 d = v77Var3.d(a87Var3);
                            if (d != null && (d.l & 4) != 0) {
                                yc2 yc2Var5 = yc2Var;
                                arrayList2 = arrayList5;
                                v77Var = v77Var3;
                                yc2Var5.y3(a87Var3, v77Var, false, false, false, false);
                                yc2Var2 = yc2Var5;
                                i2 += yc2Var2.b7;
                            } else {
                                v77 v77Var4 = v77Var3;
                                yc2Var2 = yc2Var;
                                arrayList2 = arrayList5;
                                v77Var = v77Var4;
                            }
                            i9++;
                            v77 v77Var5 = v77Var;
                            arrayList5 = arrayList2;
                            yc2Var = yc2Var2;
                            v77Var3 = v77Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                yc2Var.y3(a87Var2, v77Var3, false, false, false, false);
                mlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yc2Var.S3();
                i2 = yc2Var.b7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        w97 w97Var = this.K;
        w97Var.getAdapter().f();
        int b = w97Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, gl.M(12.0f), true);
    }

    public final pz1 s(pz1 pz1Var, boolean z, View.OnClickListener onClickListener) {
        this.W = pz1Var;
        r97 r97Var = new r97(this, getContext(), pz1Var.d, this.b, pz1Var, z);
        this.X = r97Var;
        r97Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        pz1 pz1Var2 = this.W;
        r97 r97Var2 = this.X;
        r97Var2.H = pz1Var2.H;
        r97Var2.t0 = pz1Var2.t0;
        r97Var2.f0.t(pz1Var2.f0.i, false, true);
        r97Var2.g0 = pz1Var2.g0;
        r97Var2.setEmoji(pz1Var2.n.f[0]);
        r97Var2.i(pz1Var2.x, pz1Var2.w, true);
        r97Var2.S.e(true, pz1Var2.S.c);
        r97Var2.F.e(true, pz1Var2.F.c);
        int i = pz1Var2.L;
        int i2 = pz1Var2.M;
        r97Var2.L = i;
        r97Var2.M = i2;
        float f = pz1Var2.P;
        float f2 = pz1Var2.Q;
        r97Var2.P = f;
        r97Var2.Q = f2;
        this.X.S.e(true, pz1Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(pz1Var.getWidth(), pz1Var.getHeight()));
        pz1 pz1Var3 = this.W;
        pz1Var.getHeight();
        this.Y = pz1Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        kua.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        fz9.d(new lhc() {
            @Override
            public final void a(Object obj, Object obj2) {
                aa7 aa7Var = aa7.this;
                aa7Var.o(false, alpha);
                aa7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                aa7Var.h = paint;
                Bitmap bitmap = aa7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                aa7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                aa7Var.n = new Matrix();
                d25 d25Var = aa7Var.j0;
                d25Var.a((Bitmap) obj2);
                fl0.d(d25Var, aa7Var.F);
                ViewGroup viewGroup = aa7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        p97 p97Var = this.H;
        if (p97Var != null) {
            p97Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        spb spbVar = null;
        if (i > 0) {
            spbVar = new spb(l4b.a1(false, ve6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
        }
        this.C0 = spbVar;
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
                a87 a87Var = (a87) arrayList.get(i2);
                if (a87Var != null && (message = a87Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(q53.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
