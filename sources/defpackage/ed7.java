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
public class ed7 extends Dialog implements qv7 {
    public boolean A0;
    public yd2 B0;
    public xub C0;
    public Paint D0;
    public float E;
    public final tc7 F;
    public final zc7 G;
    public final tc7 H;
    public long I;
    public om J;
    public final ad7 K;
    public final on2 L;
    public final ka7 M;
    public final ArrayList N;
    public int O;
    public final wo6 P;
    public yd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public rx1 V;
    public i02 W;
    public vc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final uc7 a0;
    public final cyb b;
    public boolean b0;
    public final int c;
    public float c0;
    public xw5 d;
    public FrameLayout d0;
    public Bitmap e;
    public wc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final eza i0;
    public final k55 j0;
    public final tm0 k0;
    public RectF l0;
    public wl4 m0;
    public Matrix n;
    public oy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public ed7(Context context, cyb cybVar) {
        super(context, 2131755352);
        int i = ilc.t0;
        this.c = i;
        this.d = xw5.e;
        this.N = new ArrayList();
        this.P = new wo6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = cybVar;
        bm.T(getWindow());
        tc7 tc7Var = new tc7(this, context, (byte) 1);
        this.F = tc7Var;
        this.i0 = eza.d(1, tc7Var, tc7Var);
        tc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ed7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ed7 ed7Var = this.b;
                switch (b) {
                    case 0:
                        ed7Var.onBackPressed();
                        return;
                    default:
                        ed7Var.onBackPressed();
                        return;
                }
            }
        });
        tc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 1));
        k55 k55Var = new k55();
        this.j0 = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.k0 = tm0Var;
        tm0Var.h = new ktc(tc7Var);
        tm0Var.i = tc7Var;
        zc7 zc7Var = new zc7(this, context, cybVar);
        this.G = zc7Var;
        zc7Var.setClipToPadding(false);
        tc7Var.addView(zc7Var, l3f.e(-1, -1, 119));
        w64 w64Var = new w64(this);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(tc7Var, w64Var);
        ad7 ad7Var = new ad7(this, context, cybVar);
        this.K = ad7Var;
        ad7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ed7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ed7 ed7Var = this.b;
                switch (b) {
                    case 0:
                        ed7Var.onBackPressed();
                        return;
                    default:
                        ed7Var.onBackPressed();
                        return;
                }
            }
        });
        ad7Var.setOnItemClickListener(new al4(this, (byte) 13));
        ad7Var.setOnScrollListener(new br2(this, (byte) 28));
        ad7Var.setItemAnimator(new cd2(null, ad7Var, cybVar));
        ka7 ka7Var = new ka7(this, (byte) 2);
        this.M = ka7Var;
        ka7Var.O = new is1(this, (byte) 10);
        ad7Var.setLayoutManager(ka7Var);
        ad7Var.i(new js1((byte) 10));
        on2 on2Var = new on2(this, context, cybVar, (byte) 1);
        this.L = on2Var;
        ad7Var.setAdapter(on2Var);
        ad7Var.setVerticalScrollBarEnabled(false);
        ad7Var.setOverScrollMode(2);
        zc7Var.addView(ad7Var, l3f.c(-2.0f, -1));
        tc7 tc7Var2 = new tc7(this, context, (byte) 0);
        this.H = tc7Var2;
        tc7Var.addView(tc7Var2, l3f.c(-1.0f, -1));
        this.a0 = new uc7(this, tc7Var2, i);
    }

    public final void a(e eVar) {
        v73 v73Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            oj7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, bm.M(24.0f));
            ?? md9Var = new md9(5, this.c, this.b, getContext(), null);
            this.e0 = md9Var;
            md9Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
            this.e0.setDelegate(new xc7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(ki6.M0(2131754436, null));
            this.e0.setBubbleOffset(bm.M(-25.0f));
            this.e0.setMiniBubblesOffset(bm.M(2.0f));
            this.G.addView(this.d0, l3f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, l3f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = oj7.s1(i).b5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                uv7.f(i).b(this, uv7.x3);
            }
            wc7 wc7Var = this.e0;
            if (wc7Var != null && !wc7Var.h1) {
                wc7Var.h1 = true;
                wc7Var.i1 = true;
                z73 z73Var = wc7Var.y0;
                if (z73Var != null && (v73Var = z73Var.m) != null && !v73Var.M1) {
                    v73Var.M1 = true;
                    v73Var.N1 = true;
                    l9a l9aVar = v73Var.i0;
                    if (l9aVar != null) {
                        l9aVar.invalidate();
                    }
                    b9a b9aVar = v73Var.j0;
                    if (b9aVar != null) {
                        b9aVar.invalidate();
                    }
                }
            }
            new g46(this.F, false, new ob7(this, (byte) 1));
        }
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            int[] iArr2 = (int[]) oyVar.c;
            ayc aycVar = (ayc) oyVar.d;
            if (!oyVar.b || (!aycVar.L3 && aycVar.isAttachedToWindow() && !aycVar.S1.isEmpty())) {
                int[] iArr3 = aycVar.M3;
                RectF rectF = aycVar.S1;
                aycVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                oyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = bm.M(22.0f) + ((i - this.W.l()) - bm.M(6.0f));
            iArr[1] = bm.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = ds1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        wc7 wc7Var;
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
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        float f = 0.0f;
        if (!z && (wc7Var = this.e0) != null && this.f0) {
            wc7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        ofFloat.addUpdateListener(new k30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(f73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(db7 db7Var) {
        ya7 j = j(db7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((db7) obj);
            }
            return;
        }
        e(db7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == uv7.x3 && (messages_availableeffects = oj7.s1(this.c).b5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        vc7 vc7Var = this.X;
        if (vc7Var != null) {
            vc7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new pc7(this, (byte) 2), false);
        this.F.invalidate();
        uv7.f(this.c).n(this, uv7.x3);
    }

    public final void e(db7 db7Var) {
        yd2 yd2Var;
        ad7 ad7Var = this.K;
        if (ad7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < ad7Var.getChildCount()) {
                View childAt = ad7Var.getChildAt(i2);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == db7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                yd2Var = null;
                break;
            }
        }
        yd2 yd2Var2 = yd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == db7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            ad7Var.getAdapter().g(i3);
            return;
        }
        db7Var.M1 = true;
        yd2Var2.B3(db7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.L2(), yd2Var2.M2(), yd2Var2.C2(), false);
        ad7Var.getAdapter().g(i3);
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
        eza.f(false);
        eza ezaVar = this.i0;
        if (ezaVar != null) {
            ezaVar.b(this.F);
        }
        super.dismiss();
        uv7.f(this.c).n(this, uv7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = bm.M(28.0f) + this.C0.c;
            RectF rectF = bm.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = bm.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + bm.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        db7 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            yd2 yd2Var = this.Q;
            if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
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

    public final ya7 j(db7 db7Var) {
        if (db7Var.d1() != 0) {
            ya7 ya7Var = (ya7) this.P.f(db7Var.d1());
            if (ya7Var == null || (ya7Var.d.size() > 1 && ya7Var.d(db7Var) != null)) {
                return ya7Var;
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
        ka7 ka7Var;
        int i;
        ad7 ad7Var = this.K;
        if (ad7Var != null && ad7Var.getAdapter() != null && (ka7Var = this.M) != null) {
            int b = ad7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            ka7Var.h1(i, bm.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            ayc aycVar = (ayc) oyVar.d;
            aycVar.L3 = z;
            aycVar.invalidate();
            return;
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            if (z) {
                f = 0.0f;
            }
            i02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        wc7 wc7Var = this.e0;
        if (wc7Var != null && wc7Var.getReactionsWindow() != null) {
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
        tc7 tc7Var = this.F;
        setContentView(tc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        tc7Var.setSystemUiVisibility(256);
        bm.m3(tc7Var, !gyb.I.o());
    }

    public final void p(long j) {
        int i;
        db7 db7Var;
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
            db7Var = (db7) arrayList.get(i);
        } else {
            db7Var = null;
        }
        if (db7Var != null) {
            TLRPC.Message message = db7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = oj7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(ae9.e(Z0));
        }
    }

    public final void q(v06 v06Var) {
        int i = gyb.y8;
        cyb cybVar = this.b;
        v06Var.W(gyb.p1(0.06f, gyb.u0(i, cybVar)));
        v06Var.T(this.k0, u4e.k(cybVar), false);
        ViewGroup viewGroup = v06Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, l3f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        wo6 wo6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        ya7 ya7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            wo6Var = this.P;
            if (i4 >= size) {
                break;
            }
            db7 db7Var = (db7) arrayList.get(i4);
            if (db7Var.B2()) {
                ya7 ya7Var2 = (ya7) wo6Var.f(db7Var.e1());
                if (ya7Var2 == null) {
                    ya7Var2 = new ya7();
                    ya7Var2.n = false;
                    long d1 = db7Var.d1();
                    ya7Var2.a = d1;
                    wo6Var.k(d1, ya7Var2);
                }
                ArrayList arrayList3 = ya7Var2.d;
                if (ya7Var2.d(db7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((db7) arrayList3.get(i5)).f1() != db7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(db7Var);
                            break;
                        }
                    }
                }
            } else if (db7Var.e1() != 0) {
                db7Var.k.grouped_id = 0L;
                db7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < wo6Var.m(); i6++) {
            ((ya7) wo6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            db7 db7Var2 = (db7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                yd2 yd2Var3 = this.B0;
                if (yd2Var3 == null) {
                    yd2 yd2Var4 = new yd2(getContext(), this.c, true, null, this.b);
                    this.B0 = yd2Var4;
                    yd2Var = yd2Var4;
                } else {
                    yd2Var = yd2Var3;
                }
                yd2Var.i6 = false;
                yd2Var.k6 = false;
                yd2Var.l6 = false;
                yd2Var.m6 = false;
                yd2Var.n6 = false;
                ya7 ya7Var3 = (ya7) wo6Var.f(db7Var2.d1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (ya7Var3 != null) {
                    ArrayList arrayList5 = ya7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ya7Var3.f.size()) {
                            ya7Var3.a();
                        }
                        yd2Var.Rd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            db7 db7Var3 = (db7) arrayList5.get(i9);
                            va7 d = ya7Var3.d(db7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                ya7Var = ya7Var3;
                                yd2Var5.A3(db7Var3, ya7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            } else {
                                ya7 ya7Var4 = ya7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                ya7Var = ya7Var4;
                            }
                            i9++;
                            ya7 ya7Var5 = ya7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            ya7Var3 = ya7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                yd2Var.A3(db7Var2, ya7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.X3();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        ad7 ad7Var = this.K;
        ad7Var.getAdapter().f();
        int b = ad7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, bm.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        vc7 vc7Var = new vc7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = vc7Var;
        vc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        vc7 vc7Var2 = this.X;
        vc7Var2.H = i02Var2.H;
        vc7Var2.t0 = i02Var2.t0;
        vc7Var2.f0.t(i02Var2.f0.i, false, true);
        vc7Var2.g0 = i02Var2.g0;
        vc7Var2.setEmoji(i02Var2.n.f[0]);
        vc7Var2.i(i02Var2.x, i02Var2.w, true);
        vc7Var2.S.e(true, i02Var2.S.c);
        vc7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        vc7Var2.L = i;
        vc7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        vc7Var2.P = f;
        vc7Var2.Q = f2;
        this.X.S.e(true, i02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(i02Var.getWidth(), i02Var.getHeight()));
        i02 i02Var3 = this.W;
        i02Var.getHeight();
        this.Y = i02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        eza.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        m3a.d(new vmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                ed7 ed7Var = ed7.this;
                ed7Var.o(false, alpha);
                ed7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                ed7Var.h = paint;
                Bitmap bitmap = ed7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ed7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                ed7Var.n = new Matrix();
                k55 k55Var = ed7Var.j0;
                k55Var.c((Bitmap) obj2);
                em0.d(k55Var, ed7Var.F);
                ViewGroup viewGroup = ed7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        tc7 tc7Var = this.H;
        if (tc7Var != null) {
            tc7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        xub xubVar = null;
        if (i > 0) {
            xubVar = new xub(m9b.c1(false, ki6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
        }
        this.C0 = xubVar;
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
                db7 db7Var = (db7) arrayList.get(i2);
                if (db7Var != null && (message = db7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(f73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
