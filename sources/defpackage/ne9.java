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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class ne9 extends FrameLayout implements ax7, rle {
    public static final ry1 p1 = new ry1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public c73 B0;
    public ValueAnimator C0;
    public final le9 D0;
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
    public dc7 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public of2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final cp P0;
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
    public od6 V0;
    public p8a W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public in0 a1;
    public final le8 b;
    public final ArrayList b0;
    public in0 b1;
    public final float c;
    public final ArrayList c0;
    public in0 c1;
    public final ArrayList d;
    public final jh2 d0;
    public kn0 d1;
    public final ArrayList e;
    public final wa3 e0;
    public nn0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public of2 i1;
    public final int[] j0;
    public boolean j1;
    public me9 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final ule o0;
    public LinearGradient o1;
    public af9 p0;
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
    public iv8 y0;
    public g73 z0;

    public ne9(int i, int i2, ule uleVar, Context context, e eVar) {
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
        this.H = nm.M(72.0f);
        float M = nm.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = nm.M(36.0f);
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
        this.P0 = new cp((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(yle.u0(yle.c6, uleVar));
        paint3.setColor(yle.u0(yle.sk, uleVar));
        this.o0 = uleVar;
        this.N = i2;
        this.x0 = eVar;
        le9 le9Var = new le9(this, context);
        this.D0 = le9Var;
        le9Var.setVisibility(8);
        le9Var.S = false;
        le9Var.c.setVisibility(8);
        addView(le9Var);
        if (apa.c() && apa.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n0 = z;
        Drawable mutate = context.getDrawable(2131232704).mutate();
        this.m0 = mutate;
        int M2 = nm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        ane.x(this, mutate, yle.Ee, null, PorterDuff.Mode.MULTIPLY);
        le8 le8Var = new le8((byte) 1, context, this);
        this.b = le8Var;
        le8Var.setClipChildren(false);
        le8Var.setClipToPadding(false);
        jh2 jh2Var = new jh2((ViewGroup) this, (byte) 4);
        this.d0 = jh2Var;
        le8Var.i(new be9(this, (byte) 0));
        le8Var.setLayoutManager(jh2Var);
        le8Var.setOverScrollMode(2);
        wa3 wa3Var = new wa3(this, (byte) 4);
        this.e0 = wa3Var;
        le8Var.setAdapter(wa3Var);
        le8Var.l(new he9(this));
        le8Var.l(new xd7(this, (byte) 13));
        le8Var.i(new be9(this, (byte) 1));
        le8Var.setOnItemClickListener(new c99(this, (byte) 2));
        le8Var.setOnItemLongClickListener(new gc3(this, i));
        addView(le8Var, euh.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (le8Var.getLayoutParams().height - le8Var.getPaddingTop()) - le8Var.getPaddingBottom();
        le9Var.getLayoutParams().width = paddingTop - nm.M(12.0f);
        le9Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(yle.u0(yle.A8, uleVar));
        } else {
            paint.setColor(so2.f(0.13f, -16777216, -1));
        }
        zz6.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        iic iicVar;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            dc7 dc7Var = (dc7) arrayList.get(i);
            hashSet.clear();
            if (dc7Var != null && (iicVar = dc7Var.k.reactions) != null && iicVar.results != null) {
                for (int i2 = 0; i2 < dc7Var.k.reactions.results.size(); i2++) {
                    if (dc7Var.k.reactions.results.get(i2).chosen) {
                        af9 e = af9.e(dc7Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((af9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        c73 c73Var = this.B0;
        if (c73Var != null) {
            if (!c73Var.r || !z) {
                c73Var.r = true;
                if (!z) {
                    c73Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new x63(c73Var, (byte) 0));
                    ofFloat.addListener(new a73(c73Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.B0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A8));
        hashSet.add(Integer.valueOf(yle.z8));
        hashSet.add(Integer.valueOf(yle.b5));
    }

    public final void b() {
        c73 c73Var = this.B0;
        if (c73Var != null) {
            c73Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        i63 i63Var;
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
            i63Var = i63.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (nm.V1(rectF2.top, getMeasuredHeight(), i63Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            i63Var = i63.f;
            canvas.clipRect(0.0f, (nm.V1(f6, 0.0f, i63Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), nm.V1(nm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), i63Var.getInterpolation(this.S)));
        }
        if (!fj6.a0 && !this.Q) {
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
        int M = nm.M(3.0f);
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
        boolean n0 = this.k0.n0();
        float f14 = height;
        RectF rectF3 = this.f0;
        if (n0) {
            rectF3.set(f8, f11, f12, f13);
            this.k0.a0(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = nm.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = nm.Q;
                rectF4.round(rect);
                rect.inset(-nm.M(8.0f), -nm.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = fj6.a0;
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
            height2 = (getPaddingTop() - d()) - nm.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float V1 = nm.V1(height2, (f17 + f9) - d(), i63Var.getInterpolation(this.S));
        float f18 = (-nm.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((V1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + V1 + f18));
        drawable.draw(canvas2);
        if (this.k0.n0()) {
            rectF.set(f16 - f3, V1 - f3, f16 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.a0(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = nm.P;
            rectF5.set(f16 - f3, V1 - f3, f16 + f3, V1 + f3);
            Rect rect2 = nm.Q;
            rectF5.round(rect2);
            rect2.inset(-nm.M(8.0f), -nm.M(8.0f));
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
        return (int) (getPullingLeftProgress() * nm.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.O && getVisibility() != 0 && !(dxbVar.available_reactions instanceof azb)) {
                m(this.L, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == ex7.r4) {
            if (this.Q0 == 4) {
                invalidate();
                le8 le8Var = this.b;
                le8Var.invalidate();
                le8Var.n1();
                for (int i3 = 0; i3 < le8Var.getChildCount(); i3++) {
                    View childAt = le8Var.getChildAt(i3);
                    if (childAt instanceof le9) {
                        le9 le9Var = (le9) childAt;
                        le9Var.a.invalidate();
                        le9Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == ex7.A3) {
            m(this.L, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne9.dispatchDraw(android.graphics.Canvas):void");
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
                af9 af9Var = (af9) it.next();
                if (!hashSet.contains(af9Var)) {
                    hashSet.add(af9Var);
                    arrayList.add(af9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = zz6.e0(this.N).n;
            while (i < arrayList3.size()) {
                af9 b2 = af9.b((lsb) arrayList3.get(i));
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
                wcd G0 = mk7.w1(i3).G0();
                if (G0 != null) {
                    while (i < G0.effects.size()) {
                        af9 d = af9.d(G0.effects.get(i));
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
                arrayList2 = zz6.e0(i3).K1;
            } else {
                arrayList2 = zz6.e0(i3).J1;
            }
            if (b == 3) {
                jgd L1 = mk7.w1(this.N).L1(0L, false);
                if (L1 != null) {
                    for (int i4 = 0; i4 < L1.tags.size(); i4++) {
                        af9 e = af9.e(L1.tags.get(i4).reaction);
                        if (!hashSet.contains(e)) {
                            hashSet.add(e);
                            arrayList.add(e);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    af9 e2 = af9.e((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(e2)) {
                        hashSet.add(e2);
                        arrayList.add(e2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    af9 e3 = af9.e((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(e3) && (b == 3 || t9f.h(this.N).p() || e3.g == 0)) {
                        hashSet.add(e3);
                        arrayList.add(e3);
                    }
                }
            }
            if (b != 3 || t9f.h(this.N).p()) {
                ArrayList arrayList4 = zz6.e0(this.N).I1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    af9 e4 = af9.e((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(e4)) {
                        hashSet.add(e4);
                        arrayList.add(e4);
                    }
                }
                ArrayList arrayList5 = zz6.e0(this.N).n;
                while (i < arrayList5.size()) {
                    af9 b3 = af9.b((lsb) arrayList5.get(i));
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
                ArrayList arrayList6 = zz6.e0(i8).K1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    af9 e5 = af9.e((TLRPC.Reaction) arrayList6.get(i));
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
            ArrayList arrayList7 = zz6.e0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(af9.b((lsb) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            le8 le8Var = this.b;
            if (i < le8Var.getChildCount()) {
                View childAt = le8Var.getChildAt(i);
                if (childAt instanceof le9) {
                    ((le9) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public me9 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / nm.M(42.0f), 2.0f, 0.0f);
    }

    public c73 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        af9 af9Var = (af9) hashSet.iterator().next();
        long j = af9Var.g;
        String str = null;
        if (j != 0 && (e = cn.e(this.N, j)) != null) {
            str = dc7.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = af9Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<af9> getSelectedReactions() {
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
            return nm.M(16.0f) + oq1.i(itemsCount, 1, nm.M(2.0f), nm.M(36.0f) * itemsCount);
        }
        return (nm.M(36.0f) * itemsCount) - nm.M(4.0f);
    }

    public List<af9> getVisibleReactionsList() {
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
        c73 c73Var = this.B0;
        if (c73Var == null) {
            return null;
        }
        return c73Var.c;
    }

    public final void h() {
        int M = nm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = yle.v0(null, yle.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, af9 af9Var, boolean z) {
        me9 me9Var = this.k0;
        if (me9Var != null) {
            me9Var.B(view, af9Var, z, true);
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
        ae9 ae9Var = new ae9(this, (byte) 1);
        le8 le8Var = this.b;
        nm.e0(le8Var, ae9Var);
        this.G0.clear();
        le8Var.invalidate();
        p8a p8aVar = this.W;
        if (p8aVar != null) {
            p8aVar.invalidate();
        }
        invalidate();
    }

    public final void l(kn0 kn0Var, nn0 nn0Var) {
        this.d1 = kn0Var;
        this.e1 = nn0Var;
        in0 c = kn0Var.c(this, null, true);
        c.q(nn0Var);
        nu8.s(c, nm.M(24.0f), 8.0f);
        this.a1 = c;
        in0 c2 = kn0Var.c(this, null, true);
        c2.q(nn0Var);
        nu8.s(c2, nm.M(8.0f), 8.0f);
        this.b1 = c2;
        in0 c3 = kn0Var.c(this, null, true);
        c3.q(nn0Var);
        nu8.s(c3, nm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(dc7 dc7Var, dxb dxbVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        dxb dxbVar2;
        boolean z4;
        iic iicVar;
        int i2;
        TLRPC.Message message;
        iic iicVar2;
        this.L = dc7Var;
        if (dc7Var != null && (message = dc7Var.k) != null && (iicVar2 = message.reactions) != null) {
            ArrayList<TLRPC.ReactionCount> arrayList = iicVar2.results;
            int size = arrayList.size();
            i = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.ReactionCount reactionCount = arrayList.get(i3);
                i3++;
                if (!(reactionCount.reaction instanceof TLRPC.TL_reactionPaid)) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        byte b = this.Q0;
        if (b == 0 && this.L != null && i >= mk7.w1(this.N).Q0(dc7.E0(this.L.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.M = z2;
        if (b == 0 && this.L != null && qe2.V(mk7.w1(this.N).O0(Long.valueOf(-dc7.E0(this.L.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (dc7Var != null && dc7Var.y3()) {
            dxbVar2 = mk7.w1(this.N).P0(-dc7Var.d1());
            if (dxbVar2 == null) {
                this.O = -dc7Var.d1();
                mk7.w1(this.N).h3(0, -dc7Var.d1(), true);
                setVisibility(4);
                return;
            }
        } else {
            dxbVar2 = dxbVar;
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = t9f.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (dxbVar2 != null && dxbVar2.paid_reactions_available) {
                this.g0 = true;
                ?? obj = new Object();
                obj.a = true;
                arrayList2.add(obj);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i4);
                i4++;
                arrayList2.add(af9.e(reactionCount2.reaction));
            }
        } else if (dxbVar2 != null) {
            if (dxbVar2.paid_reactions_available) {
                this.g0 = true;
                ?? obj2 = new Object();
                obj2.a = true;
                arrayList2.add(obj2);
            }
            yyb yybVar = dxbVar2.available_reactions;
            if (yybVar instanceof zyb) {
                bxb O0 = mk7.w1(this.N).O0(Long.valueOf(dxbVar2.id));
                if (O0 != null && !qe2.V(O0)) {
                    this.I0 = true;
                } else {
                    this.I0 = false;
                }
                e(arrayList2);
            } else if (yybVar instanceof bzb) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((bzb) yybVar).reactions;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i5);
                    i5++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = zz6.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            lsb lsbVar = (lsb) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && lsbVar.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(af9.e(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(af9.e(reaction2));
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
                hashSet.add((af9) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !t9f.h(this.N).p() && mk7.w1(this.N).R3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.J0 = z4;
        if (b == 3 && !t9f.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (nm.q.x - nm.M(36.0f)) / nm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((af9) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.D0.d(-1, (af9) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((af9) arrayList6.get(i9)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < nm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        wa3 wa3Var = this.e0;
        ne9 ne9Var = (ne9) wa3Var.e;
        ArrayList arrayList8 = ne9Var.e;
        ArrayList arrayList9 = ne9Var.a0;
        ArrayList arrayList10 = ne9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            af9 af9Var = (af9) arrayList9.get(i10);
            if (af9Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new ee9(i2, af9Var));
        }
        if (!ne9Var.b0.isEmpty() && !mk7.w1(ne9Var.N).R3()) {
            arrayList10.add(new ee9(1, null));
        }
        if (ne9Var.n()) {
            arrayList10.add(new ee9(2, null));
        }
        if (z) {
            wa3Var.E(arrayList8, arrayList10);
        } else {
            wa3Var.f();
        }
        if (dc7Var != null && (iicVar = dc7Var.k.reactions) != null && iicVar.results != null) {
            for (int i11 = 0; i11 < dc7Var.k.reactions.results.size(); i11++) {
                if (dc7Var.k.reactions.results.get(i11).chosen) {
                    this.h0.add(af9.e(dc7Var.k.reactions.results.get(i11).reaction));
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
        c73 c73Var = new c73(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = c73Var;
        kn0 kn0Var = this.d1;
        boolean z = true;
        if (kn0Var != null) {
            nn0 nn0Var = this.e1;
            iaa iaaVar = c73Var.m.j0;
            iaaVar.y = true;
            iaaVar.setBackground(null);
            iaaVar.updateColors();
            iaaVar.invalidate();
            in0 c = kn0Var.c(c73Var.a, null, true);
            c.q(nn0Var);
            nu8.s(c, nm.M(12.0f), 8.0f);
            c73Var.A = c;
        }
        c73 c73Var2 = this.B0;
        me9 me9Var = this.k0;
        if (me9Var != null && !me9Var.J()) {
            z = false;
        }
        c73Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new gz8(this, (byte) 19);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
        ex7.f(this.N).b(this, ex7.V);
        if (this.Q0 == 5) {
            ex7.f(this.N).b(this, ex7.A3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
        ex7.f(this.N).n(this, ex7.V);
        if (this.Q0 == 5) {
            ex7.f(this.N).n(this, ex7.A3);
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
        boolean j = apa.j();
        ry1 ry1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, ry1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, ry1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new d78(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                le8 le8Var = this.b;
                if (i >= le8Var.getChildCount()) {
                    break;
                }
                if (le8Var.getChildAt(i) instanceof le9) {
                    ((le9) le8Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(of2 of2Var) {
        this.i1 = of2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        of2 of2Var = this.i1;
        if (of2Var != null) {
            of2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        g73 g73Var = this.z0;
        if (z) {
            int M = nm.M(28.0f);
            int i = yle.c6;
            ane.R(g73Var, yle.g0(M, 0, so2.p(yle.v0(null, i, false), 40)), null, ane.g(i, 40), null);
            return;
        }
        g73Var.setBackground(null);
    }

    public void setDelegate(me9 me9Var) {
        this.k0 = me9Var;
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
            ule uleVar = this.o0;
            od6 od6Var = new od6(context, uleVar);
            this.V0 = od6Var;
            od6Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b != 1 && b != 2 && b != 4) {
                ane.X(this.V0, yle.t6, uleVar);
            } else {
                ane.X(this.V0, yle.A6, uleVar);
                this.V0.setAlpha(0.5f);
            }
            this.V0.setGravity(1);
            addView(this.V0, euh.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = nm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = nm.M(20.0f);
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

    public void setParentLayout(of2 of2Var) {
        this.N0 = of2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            af9 c = af9.c(str);
            hashSet.add(c);
            this.i0.add(c);
        }
        nm.e0(this.b, new ae9(this, (byte) 0));
    }

    public void setSelectedReaction(af9 af9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (af9Var != null) {
            hashSet.add(af9Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(af9 af9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (af9Var != null) {
            hashSet.add(af9Var);
        }
        nm.e0(this.b, new ae9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(af9 af9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (af9Var != null) {
            hashSet.add(af9Var);
        }
        nm.e0(this.b, new ae9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<dc7> arrayList) {
        iic iicVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            dc7 dc7Var = arrayList.get(i);
            if (dc7Var != null && (iicVar = dc7Var.k.reactions) != null && iicVar.results != null) {
                for (int i2 = 0; i2 < dc7Var.k.reactions.results.size(); i2++) {
                    if (dc7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(af9.e(dc7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<dc7> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        nm.e0(this.b, new ae9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    le8 le8Var = this.b;
                    if (i >= le8Var.getChildCount()) {
                        break;
                    }
                    if (le8Var.getChildAt(i) instanceof le9) {
                        le9 le9Var = (le9) le8Var.getChildAt(i);
                        boolean z2 = le9Var.r;
                        ke9 ke9Var = le9Var.b;
                        if (z2 && (ke9Var.getImageReceiver().x() != null || ke9Var.getImageReceiver().l() != null)) {
                            ke9Var.setVisibility(0);
                            le9Var.a.setVisibility(4);
                            if (le9Var.s) {
                                le9Var.w = true;
                            }
                        }
                        le9Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(af9.e(reaction));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        of2 of2Var = this.N0;
        if (of2Var != null) {
            of2Var.setReactionsTransitionProgress((this.O0 && apa.j()) ? 1.0f : 1.0f);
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
                if (b != 2 && b != 4 && paint.getColor() != (u0 = yle.u0(yle.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        iv8 iv8Var = this.y0;
        if (iv8Var != null) {
            iv8Var.setColor(so2.f(0.7f, yle.v0(null, yle.z8, false), yle.v0(null, yle.b5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.f1 != yle.v0(null, yle.A8, false)) {
            h();
        }
    }

    public void j() {
    }
}
