package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public class c99 extends FrameLayout implements ss7, tue {
    public static final qx1 p1 = new qx1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public n53 B0;
    public ValueAnimator C0;
    public final a99 D0;
    public boolean E0;
    public float F0;
    public final HashSet G0;
    public float H;
    public final HashSet H0;
    public final float I;
    public boolean I0;
    public final float J;
    public boolean J0;
    public int K;
    public boolean K0;
    public z77 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public ee2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final ep P0;
    public boolean Q;
    public final byte Q0;
    public boolean R;
    public boolean R0;
    public float S;
    public boolean S0;
    public long T;
    public Runnable T0;
    public ValueAnimator U;
    public boolean U0;
    public FrameLayout V;
    public aa6 V0;
    public o2a W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public cn0 a1;
    public final u98 b;
    public final ArrayList b0;
    public cn0 b1;
    public final float c;
    public final ArrayList c0;
    public cn0 c1;
    public final ArrayList d;
    public final wf2 d0;
    public en0 d1;
    public final ArrayList e;
    public final i93 e0;
    public hn0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public ee2 i1;
    public final int[] j0;
    public boolean j1;
    public b99 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final wue o0;
    public LinearGradient o1;
    public p99 p0;
    public int q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    public float t0;
    public float u0;
    public boolean v0;
    public float w;
    public long w0;
    public final RectF x;
    public e x0;
    private Path y;
    public lq8 y0;
    public q53 z0;

    public c99(int i, int i2, wue wueVar, Context context, e eVar) {
        super(context);
        boolean z;
        this.a = false;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.w = 1.0f;
        this.x = new RectF();
        this.y = new Path();
        this.H = pm.M(72.0f);
        float M = pm.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = pm.M(36.0f);
        this.a0 = new ArrayList(20);
        this.b0 = new ArrayList(10);
        this.c0 = new ArrayList(20);
        this.f0 = new RectF();
        this.g0 = false;
        this.h0 = new HashSet();
        this.i0 = new HashSet();
        this.j0 = new int[2];
        Rect rect = new Rect();
        this.l0 = rect;
        this.G0 = new HashSet();
        this.H0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.L0 = paint2;
        Paint paint3 = new Paint(1);
        this.M0 = paint3;
        this.P0 = new ep((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(ave.u0(ave.c6, wueVar));
        paint3.setColor(ave.u0(ave.sk, wueVar));
        this.o0 = wueVar;
        this.N = i2;
        this.x0 = eVar;
        a99 a99Var = new a99(this, context);
        this.D0 = a99Var;
        a99Var.setVisibility(8);
        a99Var.S = false;
        a99Var.c.setVisibility(8);
        addView(a99Var);
        if (oia.c() && oia.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n0 = z;
        Drawable mutate = context.getDrawable(2131232704).mutate();
        this.m0 = mutate;
        int M2 = pm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        bwe.x(this, mutate, ave.Ee, null, PorterDuff.Mode.MULTIPLY);
        u98 u98Var = new u98((byte) 2, context, this);
        this.b = u98Var;
        u98Var.setClipChildren(false);
        u98Var.setClipToPadding(false);
        wf2 wf2Var = new wf2((ViewGroup) this, (byte) 4);
        this.d0 = wf2Var;
        u98Var.i(new q89(this, (byte) 0));
        u98Var.setLayoutManager(wf2Var);
        u98Var.setOverScrollMode(2);
        i93 i93Var = new i93(this, (byte) 6);
        this.e0 = i93Var;
        u98Var.setAdapter(i93Var);
        u98Var.l(new w89(this));
        u98Var.l(new q87(this, (byte) 14));
        u98Var.i(new q89(this, (byte) 1));
        u98Var.setOnItemClickListener(new t39(this, (byte) 2));
        u98Var.setOnItemLongClickListener(new ra3(this, i));
        addView(u98Var, g2i.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (u98Var.getLayoutParams().height - u98Var.getPaddingTop()) - u98Var.getPaddingBottom();
        a99Var.getLayoutParams().width = paddingTop - pm.M(12.0f);
        a99Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(ave.u0(ave.A8, wueVar));
        } else {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        }
        cw6.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        ygc ygcVar;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            hashSet.clear();
            if (z77Var != null && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        p99 e = p99.e(z77Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(e.h) >= 0) {
                            hashSet.add(Long.valueOf(e.h));
                            longSparseArray.put(e.h, e);
                        }
                    }
                }
            }
            int i3 = 0;
            while (i3 < longSparseArray.size()) {
                if (!hashSet.contains(Long.valueOf(longSparseArray.keyAt(i3)))) {
                    longSparseArray.removeAt(i3);
                    i3--;
                }
                i3++;
            }
            i++;
            z = false;
        }
        HashSet hashSet2 = new HashSet();
        for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
            if (longSparseArray.valueAt(i4) != null) {
                hashSet2.add((p99) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        n53 n53Var = this.B0;
        if (n53Var != null) {
            if (!n53Var.r || !z) {
                n53Var.r = true;
                if (!z) {
                    n53Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new i53(n53Var, (byte) 0));
                    ofFloat.addListener(new l53(n53Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.B0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.z8));
        hashSet.add(Integer.valueOf(ave.b5));
    }

    public final void b() {
        n53 n53Var = this.B0;
        if (n53Var != null) {
            n53Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        t43 t43Var;
        int i2;
        float height;
        RectF rectF;
        Canvas canvas2;
        float f4;
        float f5;
        float height2;
        if (this.Q0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.P;
        RectF rectF2 = this.x;
        if (z) {
            t43Var = t43.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (pm.V1(rectF2.top, getMeasuredHeight(), t43Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            t43Var = t43.f;
            canvas.clipRect(0.0f, (pm.V1(f6, 0.0f, t43Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), pm.V1(pm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), t43Var.getInterpolation(this.S)));
        }
        if (!rf6.a0 && !this.Q) {
            i2 = getWidth() - this.K;
        } else {
            i2 = this.K;
        }
        float f7 = i2 + this.Y0;
        if (this.P) {
            height = getPaddingTop() - d();
        } else {
            height = (getHeight() - getPaddingBottom()) + d();
        }
        int M = pm.M(3.0f);
        Drawable drawable = this.m0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f8 = f7 - f;
        float f9 = M;
        float f10 = f9 * f2;
        float f11 = height - f;
        float f12 = f7 + f;
        float f13 = height + f;
        drawable.setBounds((int) (f8 - f10), (int) (f11 - f10), (int) (f12 + f10), (int) (f13 + f10));
        drawable.draw(canvas);
        boolean O1 = this.k0.O1();
        float f14 = height;
        RectF rectF3 = this.f0;
        if (O1) {
            rectF3.set(f8, f11, f12, f13);
            this.k0.o1(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = pm.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = pm.Q;
                rectF4.round(rect);
                rect.inset(-pm.M(8.0f), -pm.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = rf6.a0;
        float f15 = this.I;
        if (!z2 && !this.Q) {
            f5 = (getWidth() - this.K) + f15;
        } else {
            f5 = this.K - f15;
        }
        float f16 = this.Y0 + this.Z0 + f5;
        boolean z3 = this.P;
        float f17 = this.J;
        if (z3) {
            height2 = (getPaddingTop() - d()) - pm.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float V1 = pm.V1(height2, (f17 + f9) - d(), t43Var.getInterpolation(this.S));
        float f18 = (-pm.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((V1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + V1 + f18));
        drawable.draw(canvas2);
        if (this.k0.O1()) {
            rectF.set(f16 - f3, V1 - f3, f16 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.o1(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = pm.P;
            rectF5.set(f16 - f3, V1 - f3, f16 + f3, V1 + f3);
            Rect rect2 = pm.Q;
            rectF5.round(rect2);
            rect2.inset(-pm.M(8.0f), -pm.M(8.0f));
            this.c1.setBounds(rect2);
            this.c1.setAlpha(paint.getAlpha());
            this.c1.draw(canvas2);
        } else {
            canvas2.drawCircle(f16, V1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(255);
        paint.setAlpha(255);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * pm.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.O && getVisibility() != 0 && !(lqbVar.available_reactions instanceof btb)) {
                m(this.L, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == ws7.r4) {
            if (this.Q0 == 4) {
                invalidate();
                u98 u98Var = this.b;
                u98Var.invalidate();
                u98Var.n1();
                for (int i3 = 0; i3 < u98Var.getChildCount(); i3++) {
                    View childAt = u98Var.getChildAt(i3);
                    if (childAt instanceof a99) {
                        a99 a99Var = (a99) childAt;
                        a99Var.a.invalidate();
                        a99Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == ws7.A3) {
            m(this.L, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c99.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2;
        HashSet hashSet = new HashSet();
        int i = 0;
        byte b = this.Q0;
        if (b == 4) {
            Iterator it = this.h0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                p99 p99Var = (p99) it.next();
                if (!hashSet.contains(p99Var)) {
                    hashSet.add(p99Var);
                    arrayList.add(p99Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = cw6.e0(this.N).n;
            while (i < arrayList3.size()) {
                p99 b2 = p99.b((blb) arrayList3.get(i));
                if (!hashSet.contains(b2)) {
                    hashSet.add(b2);
                    arrayList.add(b2);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
                i++;
            }
        } else if (this.I0 && b != 4) {
            int i3 = this.N;
            if (b == 5) {
                cld G0 = gg7.w1(i3).G0();
                if (G0 != null) {
                    while (i < G0.effects.size()) {
                        p99 d = p99.d(G0.effects.get(i));
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                        i++;
                    }
                    return;
                }
                return;
            }
            if (b == 3) {
                arrayList2 = cw6.e0(i3).K1;
            } else {
                arrayList2 = cw6.e0(i3).J1;
            }
            if (b == 3) {
                sod L1 = gg7.w1(this.N).L1(0L, false);
                if (L1 != null) {
                    for (int i4 = 0; i4 < L1.tags.size(); i4++) {
                        p99 e = p99.e(L1.tags.get(i4).reaction);
                        if (!hashSet.contains(e)) {
                            hashSet.add(e);
                            arrayList.add(e);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    p99 e2 = p99.e((qqc) arrayList2.get(i5));
                    if (!hashSet.contains(e2)) {
                        hashSet.add(e2);
                        arrayList.add(e2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    p99 e3 = p99.e((qqc) arrayList2.get(i6));
                    if (!hashSet.contains(e3) && (b == 3 || zhf.h(this.N).p() || e3.g == 0)) {
                        hashSet.add(e3);
                        arrayList.add(e3);
                    }
                }
            }
            if (b != 3 || zhf.h(this.N).p()) {
                ArrayList arrayList4 = cw6.e0(this.N).I1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    p99 e4 = p99.e((qqc) arrayList4.get(i7));
                    if (!hashSet.contains(e4)) {
                        hashSet.add(e4);
                        arrayList.add(e4);
                    }
                }
                ArrayList arrayList5 = cw6.e0(this.N).n;
                while (i < arrayList5.size()) {
                    p99 b3 = p99.b((blb) arrayList5.get(i));
                    if (!hashSet.contains(b3)) {
                        hashSet.add(b3);
                        arrayList.add(b3);
                    }
                    i++;
                }
            }
        } else {
            int i8 = this.N;
            if (b == 3) {
                ArrayList arrayList6 = cw6.e0(i8).K1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    p99 e5 = p99.e((qqc) arrayList6.get(i));
                    if (!hashSet.contains(e5)) {
                        hashSet.add(e5);
                        arrayList.add(e5);
                        i9++;
                    }
                    if (i9 != 16) {
                        i++;
                    } else {
                        return;
                    }
                }
                return;
            }
            ArrayList arrayList7 = cw6.e0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(p99.b((blb) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            u98 u98Var = this.b;
            if (i < u98Var.getChildCount()) {
                View childAt = u98Var.getChildAt(i);
                if (childAt instanceof a99) {
                    ((a99) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public b99 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / pm.M(42.0f), 2.0f, 0.0f);
    }

    public n53 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        p99 p99Var = (p99) hashSet.iterator().next();
        long j = p99Var.g;
        String str = null;
        if (j != 0 && (e = en.e(this.N, j)) != null) {
            str = z77.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = p99Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<p99> getSelectedReactions() {
        return this.h0;
    }

    public float getTopOffset() {
        if (this.U0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (!n()) {
            return pm.M(16.0f) + vp1.i(itemsCount, 1, pm.M(2.0f), pm.M(36.0f) * itemsCount);
        }
        return (pm.M(36.0f) * itemsCount) - pm.M(4.0f);
    }

    public List<p99> getVisibleReactionsList() {
        return this.a0;
    }

    public int getWindowType() {
        byte b = this.Q0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        if (this.J0) {
            return 8;
        }
        return 1;
    }

    public View getWindowView() {
        n53 n53Var = this.B0;
        if (n53Var == null) {
            return null;
        }
        return n53Var.c;
    }

    public final void h() {
        int M = pm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = ave.v0(null, ave.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, p99 p99Var, boolean z) {
        b99 b99Var = this.k0;
        if (b99Var != null) {
            b99Var.o0(view, p99Var, z, true);
        }
        if (this.Q0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.S0 = true;
        this.q0 = 0;
        this.r0 = 0.0f;
        this.F0 = 0.0f;
        this.p0 = null;
        this.v0 = false;
        p89 p89Var = new p89(this, (byte) 1);
        u98 u98Var = this.b;
        pm.e0(u98Var, p89Var);
        this.G0.clear();
        u98Var.invalidate();
        o2a o2aVar = this.W;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
        invalidate();
    }

    public final void l(en0 en0Var, hn0 hn0Var) {
        this.d1 = en0Var;
        this.e1 = hn0Var;
        cn0 c = en0Var.c(this, null, true);
        c.q(hn0Var);
        qp8.s(c, pm.M(24.0f), 8.0f);
        this.a1 = c;
        cn0 c2 = en0Var.c(this, null, true);
        c2.q(hn0Var);
        qp8.s(c2, pm.M(8.0f), 8.0f);
        this.b1 = c2;
        cn0 c3 = en0Var.c(this, null, true);
        c3.q(hn0Var);
        qp8.s(c3, pm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(z77 z77Var, lqb lqbVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        lqb lqbVar2;
        boolean z4;
        ygc ygcVar;
        int i2;
        fac facVar;
        ygc ygcVar2;
        this.L = z77Var;
        if (z77Var != null && (facVar = z77Var.k) != null && (ygcVar2 = facVar.reactions) != null) {
            ArrayList<rqc> arrayList = ygcVar2.results;
            int size = arrayList.size();
            i = 0;
            int i3 = 0;
            while (i3 < size) {
                rqc rqcVar = arrayList.get(i3);
                i3++;
                if (!(rqcVar.reaction instanceof xqc)) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        byte b = this.Q0;
        if (b == 0 && this.L != null && i >= gg7.w1(this.N).Q0(z77.E0(this.L.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.M = z2;
        if (b == 0 && this.L != null && gd2.V(gg7.w1(this.N).O0(Long.valueOf(-z77.E0(this.L.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (z77Var != null && z77Var.y3()) {
            lqbVar2 = gg7.w1(this.N).P0(-z77Var.d1());
            if (lqbVar2 == null) {
                this.O = -z77Var.d1();
                gg7.w1(this.N).h3(0, -z77Var.d1(), true);
                setVisibility(4);
                return;
            }
        } else {
            lqbVar2 = lqbVar;
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = zhf.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (lqbVar2 != null && lqbVar2.paid_reactions_available) {
                this.g0 = true;
                ?? obj = new Object();
                obj.a = true;
                arrayList2.add(obj);
            }
            ArrayList<rqc> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                rqc rqcVar2 = arrayList3.get(i4);
                i4++;
                arrayList2.add(p99.e(rqcVar2.reaction));
            }
        } else if (lqbVar2 != null) {
            if (lqbVar2.paid_reactions_available) {
                this.g0 = true;
                ?? obj2 = new Object();
                obj2.a = true;
                arrayList2.add(obj2);
            }
            zsb zsbVar = lqbVar2.available_reactions;
            if (zsbVar instanceof atb) {
                iqb O0 = gg7.w1(this.N).O0(Long.valueOf(lqbVar2.id));
                if (O0 != null && !gd2.V(O0)) {
                    this.I0 = true;
                } else {
                    this.I0 = false;
                }
                e(arrayList2);
            } else if (zsbVar instanceof ctb) {
                ArrayList<qqc> arrayList4 = ((ctb) zsbVar).reactions;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    qqc qqcVar = arrayList4.get(i5);
                    i5++;
                    qqc qqcVar2 = qqcVar;
                    ArrayList arrayList5 = cw6.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            blb blbVar = (blb) obj3;
                            if ((qqcVar2 instanceof vqc) && blbVar.reaction.equals(((vqc) qqcVar2).emoticon)) {
                                arrayList2.add(p99.e(qqcVar2));
                                break;
                            } else if (qqcVar2 instanceof uqc) {
                                arrayList2.add(p99.e(qqcVar2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i7))) {
                i7--;
                arrayList2.remove(i7);
            } else {
                hashSet.add((p99) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !zhf.h(this.N).p() && gg7.w1(this.N).R3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.J0 = z4;
        if (b == 3 && !zhf.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (pm.q.x - pm.M(36.0f)) / pm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((p99) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.D0.d(-1, (p99) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((p99) arrayList6.get(i9)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < pm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        i93 i93Var = this.e0;
        c99 c99Var = (c99) i93Var.e;
        ArrayList arrayList8 = c99Var.e;
        ArrayList arrayList9 = c99Var.a0;
        ArrayList arrayList10 = c99Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            p99 p99Var = (p99) arrayList9.get(i10);
            if (p99Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new t89(i2, p99Var));
        }
        if (!c99Var.b0.isEmpty() && !gg7.w1(c99Var.N).R3()) {
            arrayList10.add(new t89(1, null));
        }
        if (c99Var.n()) {
            arrayList10.add(new t89(2, null));
        }
        if (z) {
            i93Var.E(arrayList8, arrayList10);
        } else {
            i93Var.f();
        }
        if (z77Var != null && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
            for (int i11 = 0; i11 < z77Var.k.reactions.results.size(); i11++) {
                if (z77Var.k.reactions.results.get(i11).chosen) {
                    this.h0.add(p99.e(z77Var.k.reactions.results.get(i11).reaction));
                }
            }
        }
    }

    public final boolean n() {
        if (!this.I0 && !this.J0) {
            return false;
        }
        return true;
    }

    public final void o() {
        if (this.B0 != null) {
            return;
        }
        n53 n53Var = new n53(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = n53Var;
        en0 en0Var = this.d1;
        boolean z = true;
        if (en0Var != null) {
            hn0 hn0Var = this.e1;
            h4a h4aVar = n53Var.m.j0;
            h4aVar.y = true;
            h4aVar.setBackground(null);
            h4aVar.updateColors();
            h4aVar.invalidate();
            cn0 c = en0Var.c(n53Var.a, null, true);
            c.q(hn0Var);
            qp8.s(c, pm.M(12.0f), 8.0f);
            n53Var.A = c;
        }
        n53 n53Var2 = this.B0;
        b99 b99Var = this.k0;
        if (b99Var != null && !b99Var.p0()) {
            z = false;
        }
        n53Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new nv8(this, (byte) 16);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
        ws7.f(this.N).b(this, ws7.V);
        if (this.Q0 == 5) {
            ws7.f(this.N).b(this, ws7.A3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        ws7.f(this.N).n(this, ws7.V);
        if (this.Q0 == 5) {
            ws7.f(this.N).n(this, ws7.A3);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.O0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.P0.d();
        boolean j = oia.j();
        qx1 qx1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, qx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, qx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new t28(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                u98 u98Var = this.b;
                if (i >= u98Var.getChildCount()) {
                    break;
                }
                if (u98Var.getChildAt(i) instanceof a99) {
                    ((a99) u98Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(ee2 ee2Var) {
        this.i1 = ee2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        ee2 ee2Var = this.i1;
        if (ee2Var != null) {
            ee2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        q53 q53Var = this.z0;
        if (z) {
            int M = pm.M(28.0f);
            int i = ave.c6;
            bwe.R(q53Var, ave.g0(M, 0, en2.p(ave.v0(null, i, false), 40)), null, bwe.g(i, 40), null);
            return;
        }
        q53Var.setBackground(null);
    }

    public void setDelegate(b99 b99Var) {
        this.k0 = b99Var;
    }

    public void setFlippedVertically(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.x0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.U0 = true;
        if (this.V0 == null) {
            Context context = getContext();
            wue wueVar = this.o0;
            aa6 aa6Var = new aa6(context, wueVar);
            this.V0 = aa6Var;
            aa6Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b != 1 && b != 2 && b != 4) {
                bwe.X(this.V0, ave.t6, wueVar);
            } else {
                bwe.X(this.V0, ave.A6, wueVar);
                this.V0.setAlpha(0.5f);
            }
            this.V0.setGravity(1);
            addView(this.V0, g2i.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = pm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = pm.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.Z0 = f;
    }

    public void setMirrorX(boolean z) {
        this.Q = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.T0 = runnable;
    }

    public void setParentLayout(ee2 ee2Var) {
        this.N0 = ee2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            p99 c = p99.c(str);
            hashSet.add(c);
            this.i0.add(c);
        }
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSelectedReaction(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<z77> arrayList) {
        ygc ygcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = arrayList.get(i);
            if (z77Var != null && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(p99.e(z77Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<z77> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    u98 u98Var = this.b;
                    if (i >= u98Var.getChildCount()) {
                        break;
                    }
                    if (u98Var.getChildAt(i) instanceof a99) {
                        a99 a99Var = (a99) u98Var.getChildAt(i);
                        boolean z2 = a99Var.r;
                        z89 z89Var = a99Var.b;
                        if (z2 && (z89Var.getImageReceiver().x() != null || z89Var.getImageReceiver().l() != null)) {
                            z89Var.setVisibility(0);
                            a99Var.a.setVisibility(4);
                            if (a99Var.s) {
                                a99Var.w = true;
                            }
                        }
                        a99Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(e0d e0dVar) {
        qqc qqcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (e0dVar != null && (qqcVar = e0dVar.sent_reaction) != null) {
            hashSet.add(p99.e(qqcVar));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ee2 ee2Var = this.N0;
        if (ee2Var != null) {
            ee2Var.setReactionsTransitionProgress((this.O0 && oia.j()) ? 1.0f : 1.0f);
        }
        invalidate();
    }

    @Override
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.Q0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = ave.u0(ave.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        lq8 lq8Var = this.y0;
        if (lq8Var != null) {
            lq8Var.setColor(en2.f(0.7f, ave.v0(null, ave.z8, false), ave.v0(null, ave.b5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.f1 != ave.v0(null, ave.A8, false)) {
            h();
        }
    }

    public void j() {
    }
}
