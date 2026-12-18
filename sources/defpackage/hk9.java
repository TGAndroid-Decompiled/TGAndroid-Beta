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
public class hk9 extends FrameLayout implements r18, c6c {
    public static final uz1 p1 = new uz1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public c93 B0;
    public ValueAnimator C0;
    public final fk9 D0;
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
    public ug7 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public ch2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final ro P0;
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
    public mi6 V0;
    public gfa W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public hn0 a1;
    public final ev b;
    public final ArrayList b0;
    public hn0 b1;
    public final float c;
    public final ArrayList c0;
    public hn0 c1;
    public final ArrayList d;
    public final zi2 d0;
    public jn0 d1;
    public final ArrayList e;
    public final wc3 e0;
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
    public ch2 i1;
    public final int[] j0;
    public boolean j1;
    public gk9 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final f6c o0;
    public LinearGradient o1;
    public vk9 p0;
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
    public r09 y0;
    public g93 z0;

    public hk9(int i, int i2, f6c f6cVar, Context context, e eVar) {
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
        this.H = cm.M(72.0f);
        float M = cm.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = cm.M(36.0f);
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
        this.P0 = new ro((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(j6c.u0(j6c.c6, f6cVar));
        paint3.setColor(j6c.u0(j6c.sk, f6cVar));
        this.o0 = f6cVar;
        this.N = i2;
        this.x0 = eVar;
        fk9 fk9Var = new fk9(this, context);
        this.D0 = fk9Var;
        fk9Var.setVisibility(8);
        fk9Var.S = false;
        fk9Var.c.setVisibility(8);
        addView(fk9Var);
        if (hwa.c() && hwa.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n0 = z;
        Drawable mutate = context.getDrawable(2131232703).mutate();
        this.m0 = mutate;
        int M2 = cm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        m7c.x(this, mutate, j6c.Ee, null, PorterDuff.Mode.MULTIPLY);
        ev evVar = new ev((byte) 29, context, this);
        this.b = evVar;
        evVar.setClipChildren(false);
        evVar.setClipToPadding(false);
        zi2 zi2Var = new zi2((ViewGroup) this, (byte) 4);
        this.d0 = zi2Var;
        evVar.i(new vj9(this, (byte) 0));
        evVar.setLayoutManager(zi2Var);
        evVar.setOverScrollMode(2);
        wc3 wc3Var = new wc3(this, (byte) 2);
        this.e0 = wc3Var;
        evVar.setAdapter(wc3Var);
        evVar.l(new bk9(this));
        evVar.l(new xu7(this, (byte) 11));
        evVar.i(new vj9(this, (byte) 1));
        evVar.setOnItemClickListener(new fj9(this, (byte) 1));
        evVar.setOnItemLongClickListener(new ge3(this, i));
        addView(evVar, zdf.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (evVar.getLayoutParams().height - evVar.getPaddingTop()) - evVar.getPaddingBottom();
        fk9Var.getLayoutParams().width = paddingTop - cm.M(12.0f);
        fk9Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(j6c.u0(j6c.A8, f6cVar));
        } else {
            paint.setColor(lq2.f(0.13f, -16777216, -1));
        }
        l47.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            ug7 ug7Var = (ug7) arrayList.get(i);
            hashSet.clear();
            if (ug7Var != null && (tL_messageReactions = ug7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < ug7Var.k.reactions.results.size(); i2++) {
                    if (ug7Var.k.reactions.results.get(i2).chosen) {
                        vk9 d = vk9.d(ug7Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(d.h) >= 0) {
                            hashSet.add(Long.valueOf(d.h));
                            longSparseArray.put(d.h, d);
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
                hashSet2.add((vk9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        c93 c93Var = this.B0;
        if (c93Var != null) {
            if (!c93Var.r || !z) {
                c93Var.r = true;
                if (!z) {
                    c93Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new x83(c93Var, (byte) 0));
                    ofFloat.addListener(new a93(c93Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.B0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A8));
        hashSet.add(Integer.valueOf(j6c.z8));
        hashSet.add(Integer.valueOf(j6c.b5));
    }

    public final void b() {
        c93 c93Var = this.B0;
        if (c93Var != null) {
            c93Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        i83 i83Var;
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
            i83Var = i83.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (cm.U1(rectF2.top, getMeasuredHeight(), i83Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            i83Var = i83.f;
            canvas.clipRect(0.0f, (cm.U1(f6, 0.0f, i83Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), cm.U1(cm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), i83Var.getInterpolation(this.S)));
        }
        if (!on6.a0 && !this.Q) {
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
        int M = cm.M(3.0f);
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
        boolean S = this.k0.S();
        float f14 = height;
        RectF rectF3 = this.f0;
        if (S) {
            rectF3.set(f8, f11, f12, f13);
            this.k0.K(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = cm.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = cm.Q;
                rectF4.round(rect);
                rect.inset(-cm.M(8.0f), -cm.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = on6.a0;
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
            height2 = (getPaddingTop() - d()) - cm.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float U1 = cm.U1(height2, (f17 + f9) - d(), i83Var.getInterpolation(this.S));
        float f18 = (-cm.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((U1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + U1 + f18));
        drawable.draw(canvas2);
        if (this.k0.S()) {
            rectF.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.K(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = cm.P;
            rectF5.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Rect rect2 = cm.Q;
            rectF5.round(rect2);
            rect2.inset(-cm.M(8.0f), -cm.M(8.0f));
            this.c1.setBounds(rect2);
            this.c1.setAlpha(paint.getAlpha());
            this.c1.draw(canvas2);
        } else {
            canvas2.drawCircle(f16, U1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(255);
        paint.setAlpha(255);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * cm.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.O && getVisibility() != 0 && !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                m(this.L, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == v18.n4) {
            if (this.Q0 == 4) {
                invalidate();
                ev evVar = this.b;
                evVar.invalidate();
                evVar.m1();
                for (int i3 = 0; i3 < evVar.getChildCount(); i3++) {
                    View childAt = evVar.getChildAt(i3);
                    if (childAt instanceof fk9) {
                        fk9 fk9Var = (fk9) childAt;
                        fk9Var.a.invalidate();
                        fk9Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == v18.x3) {
            m(this.L, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk9.dispatchDraw(android.graphics.Canvas):void");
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
                vk9 vk9Var = (vk9) it.next();
                if (!hashSet.contains(vk9Var)) {
                    hashSet.add(vk9Var);
                    arrayList.add(vk9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = l47.d0(this.N).n;
            while (i < arrayList3.size()) {
                vk9 c = vk9.c((TLRPC.TL_availableReaction) arrayList3.get(i));
                if (!hashSet.contains(c)) {
                    hashSet.add(c);
                    arrayList.add(c);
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
                TLRPC.messages_AvailableEffects E0 = ep7.s1(i3).E0();
                if (E0 != null) {
                    while (i < E0.effects.size()) {
                        vk9 e = vk9.e(E0.effects.get(i));
                        if (!hashSet.contains(e)) {
                            hashSet.add(e);
                            arrayList.add(e);
                        }
                        i++;
                    }
                    return;
                }
                return;
            }
            if (b == 3) {
                arrayList2 = l47.d0(i3).K1;
            } else {
                arrayList2 = l47.d0(i3).J1;
            }
            if (b == 3) {
                TLRPC.TL_messages_savedReactionsTags H1 = ep7.s1(this.N).H1(0L, false);
                if (H1 != null) {
                    for (int i4 = 0; i4 < H1.tags.size(); i4++) {
                        vk9 d = vk9.d(H1.tags.get(i4).reaction);
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    vk9 d2 = vk9.d((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    vk9 d3 = vk9.d((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(d3) && (b == 3 || ztc.h(this.N).p() || d3.g == 0)) {
                        hashSet.add(d3);
                        arrayList.add(d3);
                    }
                }
            }
            if (b != 3 || ztc.h(this.N).p()) {
                ArrayList arrayList4 = l47.d0(this.N).I1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    vk9 d4 = vk9.d((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(d4)) {
                        hashSet.add(d4);
                        arrayList.add(d4);
                    }
                }
                ArrayList arrayList5 = l47.d0(this.N).n;
                while (i < arrayList5.size()) {
                    vk9 c2 = vk9.c((TLRPC.TL_availableReaction) arrayList5.get(i));
                    if (!hashSet.contains(c2)) {
                        hashSet.add(c2);
                        arrayList.add(c2);
                    }
                    i++;
                }
            }
        } else {
            int i8 = this.N;
            if (b == 3) {
                ArrayList arrayList6 = l47.d0(i8).K1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    vk9 d5 = vk9.d((TLRPC.Reaction) arrayList6.get(i));
                    if (!hashSet.contains(d5)) {
                        hashSet.add(d5);
                        arrayList.add(d5);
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
            ArrayList arrayList7 = l47.d0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(vk9.c((TLRPC.TL_availableReaction) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            ev evVar = this.b;
            if (i < evVar.getChildCount()) {
                View childAt = evVar.getChildAt(i);
                if (childAt instanceof fk9) {
                    ((fk9) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public gk9 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / cm.M(42.0f), 2.0f, 0.0f);
    }

    public c93 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        vk9 vk9Var = (vk9) hashSet.iterator().next();
        long j = vk9Var.g;
        String str = null;
        if (j != 0 && (e = rm.e(this.N, j)) != null) {
            str = ug7.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = vk9Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<vk9> getSelectedReactions() {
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
            return cm.M(16.0f) + fr1.i(itemsCount, 1, cm.M(2.0f), cm.M(36.0f) * itemsCount);
        }
        return (cm.M(36.0f) * itemsCount) - cm.M(4.0f);
    }

    public List<vk9> getVisibleReactionsList() {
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
        c93 c93Var = this.B0;
        if (c93Var == null) {
            return null;
        }
        return c93Var.c;
    }

    public final void h() {
        int M = cm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = j6c.v0(null, j6c.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, vk9 vk9Var, boolean z) {
        gk9 gk9Var = this.k0;
        if (gk9Var != null) {
            gk9Var.z(view, vk9Var, z, true);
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
        uj9 uj9Var = new uj9(this, (byte) 1);
        ev evVar = this.b;
        cm.e0(evVar, uj9Var);
        this.G0.clear();
        evVar.invalidate();
        gfa gfaVar = this.W;
        if (gfaVar != null) {
            gfaVar.invalidate();
        }
        invalidate();
    }

    public final void l(jn0 jn0Var, nn0 nn0Var) {
        this.d1 = jn0Var;
        this.e1 = nn0Var;
        hn0 c = jn0Var.c(this, null, true);
        c.q(nn0Var);
        wz8.s(c, cm.M(24.0f), 8.0f);
        this.a1 = c;
        hn0 c2 = jn0Var.c(this, null, true);
        c2.q(nn0Var);
        wz8.s(c2, cm.M(8.0f), 8.0f);
        this.b1 = c2;
        hn0 c3 = jn0Var.c(this, null, true);
        c3.q(nn0Var);
        wz8.s(c3, cm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(ug7 ug7Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.L = ug7Var;
        if (ug7Var != null && (message = ug7Var.k) != null && (tL_messageReactions2 = message.reactions) != null) {
            ArrayList<TLRPC.ReactionCount> arrayList = tL_messageReactions2.results;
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
        if (b == 0 && this.L != null && i >= ep7.s1(this.N).O0(ug7.B0(this.L.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.M = z2;
        if (b == 0 && this.L != null && dg2.V(ep7.s1(this.N).M0(Long.valueOf(-ug7.B0(this.L.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (ug7Var != null && ug7Var.p3()) {
            chatFull2 = ep7.s1(this.N).N0(-ug7Var.a1());
            if (chatFull2 == null) {
                this.O = -ug7Var.a1();
                ep7.s1(this.N).e3(0, -ug7Var.a1(), true);
                setVisibility(4);
                return;
            }
        } else {
            chatFull2 = chatFull;
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = ztc.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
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
                arrayList2.add(vk9.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.g0 = true;
                ?? obj2 = new Object();
                obj2.a = true;
                arrayList2.add(obj2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat M0 = ep7.s1(this.N).M0(Long.valueOf(chatFull2.id));
                if (M0 != null && !dg2.V(M0)) {
                    this.I0 = true;
                } else {
                    this.I0 = false;
                }
                e(arrayList2);
            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i5);
                    i5++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = l47.d0(this.N).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(vk9.d(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(vk9.d(reaction2));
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
                hashSet.add((vk9) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !ztc.h(this.N).p() && ep7.s1(this.N).N3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.J0 = z4;
        if (b == 3 && !ztc.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (cm.q.x - cm.M(36.0f)) / cm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((vk9) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.D0.d(-1, (vk9) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((vk9) arrayList6.get(i9)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < cm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        wc3 wc3Var = this.e0;
        hk9 hk9Var = (hk9) wc3Var.e;
        ArrayList arrayList8 = hk9Var.e;
        ArrayList arrayList9 = hk9Var.a0;
        ArrayList arrayList10 = hk9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            vk9 vk9Var = (vk9) arrayList9.get(i10);
            if (vk9Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new yj9(i2, vk9Var));
        }
        if (!hk9Var.b0.isEmpty() && !ep7.s1(hk9Var.N).N3()) {
            arrayList10.add(new yj9(1, null));
        }
        if (hk9Var.n()) {
            arrayList10.add(new yj9(2, null));
        }
        if (z) {
            wc3Var.E(arrayList8, arrayList10);
        } else {
            wc3Var.f();
        }
        if (ug7Var != null && (tL_messageReactions = ug7Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i11 = 0; i11 < ug7Var.k.reactions.results.size(); i11++) {
                if (ug7Var.k.reactions.results.get(i11).chosen) {
                    this.h0.add(vk9.d(ug7Var.k.reactions.results.get(i11).reaction));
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
        c93 c93Var = new c93(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = c93Var;
        jn0 jn0Var = this.d1;
        boolean z = true;
        if (jn0Var != null) {
            nn0 nn0Var = this.e1;
            zga zgaVar = c93Var.m.j0;
            zgaVar.y = true;
            zgaVar.setBackground(null);
            zgaVar.updateColors();
            zgaVar.invalidate();
            hn0 c = jn0Var.c(c93Var.a, null, true);
            c.q(nn0Var);
            wz8.s(c, cm.M(12.0f), 8.0f);
            c93Var.A = c;
        }
        c93 c93Var2 = this.B0;
        gk9 gk9Var = this.k0;
        if (gk9Var != null && !gk9Var.A()) {
            z = false;
        }
        c93Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new bb9(this, (byte) 9);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
        v18.f(this.N).b(this, v18.V);
        if (this.Q0 == 5) {
            v18.f(this.N).b(this, v18.x3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        v18.f(this.N).n(this, v18.V);
        if (this.Q0 == 5) {
            v18.f(this.N).n(this, v18.x3);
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
        boolean j = hwa.j();
        uz1 uz1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, uz1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, uz1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new ub8(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                ev evVar = this.b;
                if (i >= evVar.getChildCount()) {
                    break;
                }
                if (evVar.getChildAt(i) instanceof fk9) {
                    ((fk9) evVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(ch2 ch2Var) {
        this.i1 = ch2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        ch2 ch2Var = this.i1;
        if (ch2Var != null) {
            ch2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        g93 g93Var = this.z0;
        if (z) {
            int M = cm.M(28.0f);
            int i = j6c.c6;
            m7c.R(g93Var, j6c.f0(M, 0, lq2.o(j6c.v0(null, i, false), 40)), null, m7c.g(i, 40), null);
            return;
        }
        g93Var.setBackground(null);
    }

    public void setDelegate(gk9 gk9Var) {
        this.k0 = gk9Var;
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
            f6c f6cVar = this.o0;
            mi6 mi6Var = new mi6(context, f6cVar);
            this.V0 = mi6Var;
            mi6Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b != 1 && b != 2 && b != 4) {
                m7c.X(this.V0, j6c.t6, f6cVar);
            } else {
                m7c.X(this.V0, j6c.A6, f6cVar);
                this.V0.setAlpha(0.5f);
            }
            this.V0.setGravity(1);
            addView(this.V0, zdf.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = cm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = cm.M(20.0f);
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

    public void setParentLayout(ch2 ch2Var) {
        this.N0 = ch2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            vk9 b = vk9.b(str);
            hashSet.add(b);
            this.i0.add(b);
        }
        cm.e0(this.b, new uj9(this, (byte) 0));
    }

    public void setSelectedReaction(vk9 vk9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (vk9Var != null) {
            hashSet.add(vk9Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(vk9 vk9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (vk9Var != null) {
            hashSet.add(vk9Var);
        }
        cm.e0(this.b, new uj9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(vk9 vk9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (vk9Var != null) {
            hashSet.add(vk9Var);
        }
        cm.e0(this.b, new uj9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<ug7> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ug7 ug7Var = arrayList.get(i);
            if (ug7Var != null && (tL_messageReactions = ug7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < ug7Var.k.reactions.results.size(); i2++) {
                    if (ug7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(vk9.d(ug7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<ug7> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        cm.e0(this.b, new uj9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    ev evVar = this.b;
                    if (i >= evVar.getChildCount()) {
                        break;
                    }
                    if (evVar.getChildAt(i) instanceof fk9) {
                        fk9 fk9Var = (fk9) evVar.getChildAt(i);
                        boolean z2 = fk9Var.r;
                        ek9 ek9Var = fk9Var.b;
                        if (z2 && (ek9Var.getImageReceiver().x() != null || ek9Var.getImageReceiver().l() != null)) {
                            ek9Var.setVisibility(0);
                            fk9Var.a.setVisibility(4);
                            if (fk9Var.s) {
                                fk9Var.w = true;
                            }
                        }
                        fk9Var.invalidate();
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
            hashSet.add(vk9.d(reaction));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ch2 ch2Var = this.N0;
        if (ch2Var != null) {
            ch2Var.setReactionsTransitionProgress((this.O0 && hwa.j()) ? 1.0f : 1.0f);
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
                if (b != 2 && b != 4 && paint.getColor() != (u0 = j6c.u0(j6c.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setColor(lq2.f(0.7f, j6c.v0(null, j6c.z8, false), j6c.v0(null, j6c.b5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.f1 != j6c.v0(null, j6c.A8, false)) {
            h();
        }
    }

    public void j() {
    }
}
