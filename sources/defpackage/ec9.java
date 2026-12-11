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
public class ec9 extends FrameLayout implements nu7, bwb {
    public static final xy1 m1 = new xy1(Float.class, "transitionProgress", (byte) 3);
    public final cc9 A0;
    public boolean B0;
    public float C0;
    public final HashSet D0;
    public float E;
    public final HashSet E0;
    public final float F;
    public boolean F0;
    public final float G;
    public boolean G0;
    public int H;
    public boolean H0;
    public ca7 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public qf2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final po M0;
    public boolean N;
    public final byte N0;
    public boolean O;
    public boolean O0;
    public float P;
    public boolean P0;
    public long Q;
    public Runnable Q0;
    public ValueAnimator R;
    public boolean R0;
    public FrameLayout S;
    public hc6 S0;
    public f6a T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public rm0 X0;
    public rm0 Y0;
    public rm0 Z0;
    public boolean a;
    public final mh2 a0;
    public tm0 a1;
    public final bv b;
    public final cb3 b0;
    public xm0 b1;
    public final float c;
    public final RectF c0;
    public int c1;
    public final ArrayList d;
    public boolean d0;
    public boolean d1;
    public final ArrayList e;
    public final HashSet e0;
    public boolean e1;
    public final Paint f;
    public final HashSet f0;
    public qf2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public dc9 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final ewb l0;
    public LinearGradient l1;
    public sc9 m0;
    public final Paint n;
    public int n0;
    public float o0;
    public float p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public boolean s0;
    public long t0;
    public e u0;
    public ts8 v0;
    public float w;
    public p73 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public l73 y0;
    public ValueAnimator z0;

    public ec9(int i, int i2, ewb ewbVar, Context context, e eVar) {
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
        this.E = am.M(72.0f);
        float M = am.M(8.0f);
        this.F = M;
        this.G = M / 2.0f;
        this.H = am.M(36.0f);
        this.U = new ArrayList(20);
        this.V = new ArrayList(10);
        this.W = new ArrayList(20);
        this.c0 = new RectF();
        this.d0 = false;
        this.e0 = new HashSet();
        this.f0 = new HashSet();
        this.g0 = new int[2];
        Rect rect = new Rect();
        this.i0 = rect;
        this.D0 = new HashSet();
        this.E0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.I0 = paint2;
        Paint paint3 = new Paint(1);
        this.J0 = paint3;
        this.M0 = new po((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(jwb.w0(jwb.i6, ewbVar));
        paint3.setColor(jwb.w0(jwb.yk, ewbVar));
        this.l0 = ewbVar;
        this.K = i2;
        this.u0 = eVar;
        cc9 cc9Var = new cc9(this, context);
        this.A0 = cc9Var;
        cc9Var.setVisibility(8);
        cc9Var.P = false;
        cc9Var.c.setVisibility(8);
        addView(cc9Var);
        if (uma.c() && uma.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.k0 = z;
        Drawable mutate = context.getDrawable(2131232699).mutate();
        this.j0 = mutate;
        int M2 = am.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        hxb.x(this, mutate, jwb.Ke, null, PorterDuff.Mode.MULTIPLY);
        bv bvVar = new bv((byte) 29, context, this);
        this.b = bvVar;
        bvVar.setClipChildren(false);
        bvVar.setClipToPadding(false);
        mh2 mh2Var = new mh2((ViewGroup) this, (byte) 4);
        this.a0 = mh2Var;
        bvVar.i(new sb9(this, (byte) 0));
        bvVar.setLayoutManager(mh2Var);
        bvVar.setOverScrollMode(2);
        cb3 cb3Var = new cb3(this, (byte) 2);
        this.b0 = cb3Var;
        bvVar.setAdapter(cb3Var);
        bvVar.j(new yb9(this));
        bvVar.j(new ao7(this, (byte) 11));
        bvVar.i(new sb9(this, (byte) 1));
        bvVar.setOnItemClickListener(new cb9(this, (byte) 1));
        bvVar.setOnItemLongClickListener(new ic3(this, i));
        addView(bvVar, b1f.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (bvVar.getLayoutParams().height - bvVar.getPaddingTop()) - bvVar.getPaddingBottom();
        cc9Var.getLayoutParams().width = paddingTop - am.M(12.0f);
        cc9Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(jwb.w0(jwb.G8, ewbVar));
        } else {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        }
        rx6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            ca7 ca7Var = (ca7) arrayList.get(i);
            hashSet.clear();
            if (ca7Var != null && (tL_messageReactions = ca7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < ca7Var.k.reactions.results.size(); i2++) {
                    if (ca7Var.k.reactions.results.get(i2).chosen) {
                        sc9 d = sc9.d(ca7Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((sc9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        l73 l73Var = this.y0;
        if (l73Var != null) {
            if (!l73Var.r || !z) {
                l73Var.r = true;
                if (!z) {
                    l73Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new g73(l73Var, (byte) 0));
                    ofFloat.addListener(new j73(l73Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.y0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G8));
        hashSet.add(Integer.valueOf(jwb.F8));
        hashSet.add(Integer.valueOf(jwb.h5));
    }

    public final void b() {
        l73 l73Var = this.y0;
        if (l73Var != null) {
            l73Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        r63 r63Var;
        int i2;
        float height;
        RectF rectF;
        Canvas canvas2;
        float f4;
        float f5;
        float height2;
        if (this.N0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.M;
        RectF rectF2 = this.x;
        if (z) {
            r63Var = r63.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (am.U1(rectF2.top, getMeasuredHeight(), r63Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            r63Var = r63.f;
            canvas.clipRect(0.0f, (am.U1(f6, 0.0f, r63Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), am.U1(am.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), r63Var.getInterpolation(this.P)));
        }
        if (!jh6.a0 && !this.N) {
            i2 = getWidth() - this.H;
        } else {
            i2 = this.H;
        }
        float f7 = i2 + this.V0;
        if (this.M) {
            height = getPaddingTop() - d();
        } else {
            height = (getHeight() - getPaddingBottom()) + d();
        }
        int M = am.M(3.0f);
        Drawable drawable = this.j0;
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
        boolean y = this.h0.y();
        float f14 = height;
        RectF rectF3 = this.c0;
        if (y) {
            rectF3.set(f8, f11, f12, f13);
            this.h0.r(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.Y0 != null) {
                RectF rectF4 = am.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = am.Q;
                rectF4.round(rect);
                rect.inset(-am.M(8.0f), -am.M(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = jh6.a0;
        float f15 = this.F;
        if (!z2 && !this.N) {
            f5 = (getWidth() - this.H) + f15;
        } else {
            f5 = this.H - f15;
        }
        float f16 = this.V0 + this.W0 + f5;
        boolean z3 = this.M;
        float f17 = this.G;
        if (z3) {
            height2 = (getPaddingTop() - d()) - am.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float U1 = am.U1(height2, (f17 + f9) - d(), r63Var.getInterpolation(this.P));
        float f18 = (-am.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((U1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + U1 + f18));
        drawable.draw(canvas2);
        if (this.h0.y()) {
            rectF.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.r(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = am.P;
            rectF5.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Rect rect2 = am.Q;
            rectF5.round(rect2);
            rect2.inset(-am.M(8.0f), -am.M(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(f16, U1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(255);
        paint.setAlpha(255);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * am.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.L && getVisibility() != 0 && !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                m(this.I, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == ru7.n4) {
            if (this.N0 == 4) {
                invalidate();
                bv bvVar = this.b;
                bvVar.invalidate();
                bvVar.m1();
                for (int i3 = 0; i3 < bvVar.getChildCount(); i3++) {
                    View childAt = bvVar.getChildAt(i3);
                    if (childAt instanceof cc9) {
                        cc9 cc9Var = (cc9) childAt;
                        cc9Var.a.invalidate();
                        cc9Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == ru7.x3) {
            m(this.I, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec9.dispatchDraw(android.graphics.Canvas):void");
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
        byte b = this.N0;
        if (b == 4) {
            Iterator it = this.e0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                sc9 sc9Var = (sc9) it.next();
                if (!hashSet.contains(sc9Var)) {
                    hashSet.add(sc9Var);
                    arrayList.add(sc9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = rx6.d0(this.K).n;
            while (i < arrayList3.size()) {
                sc9 c = sc9.c((TLRPC.TL_availableReaction) arrayList3.get(i));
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
        } else if (this.F0 && b != 4) {
            int i3 = this.K;
            if (b == 5) {
                TLRPC.messages_AvailableEffects E0 = li7.s1(i3).E0();
                if (E0 != null) {
                    while (i < E0.effects.size()) {
                        sc9 e = sc9.e(E0.effects.get(i));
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
                arrayList2 = rx6.d0(i3).H1;
            } else {
                arrayList2 = rx6.d0(i3).G1;
            }
            if (b == 3) {
                TLRPC.TL_messages_savedReactionsTags H1 = li7.s1(this.K).H1(0L, false);
                if (H1 != null) {
                    for (int i4 = 0; i4 < H1.tags.size(); i4++) {
                        sc9 d = sc9.d(H1.tags.get(i4).reaction);
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    sc9 d2 = sc9.d((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    sc9 d3 = sc9.d((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(d3) && (b == 3 || djc.h(this.K).p() || d3.g == 0)) {
                        hashSet.add(d3);
                        arrayList.add(d3);
                    }
                }
            }
            if (b != 3 || djc.h(this.K).p()) {
                ArrayList arrayList4 = rx6.d0(this.K).F1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    sc9 d4 = sc9.d((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(d4)) {
                        hashSet.add(d4);
                        arrayList.add(d4);
                    }
                }
                ArrayList arrayList5 = rx6.d0(this.K).n;
                while (i < arrayList5.size()) {
                    sc9 c2 = sc9.c((TLRPC.TL_availableReaction) arrayList5.get(i));
                    if (!hashSet.contains(c2)) {
                        hashSet.add(c2);
                        arrayList.add(c2);
                    }
                    i++;
                }
            }
        } else {
            int i8 = this.K;
            if (b == 3) {
                ArrayList arrayList6 = rx6.d0(i8).H1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    sc9 d5 = sc9.d((TLRPC.Reaction) arrayList6.get(i));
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
            ArrayList arrayList7 = rx6.d0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(sc9.c((TLRPC.TL_availableReaction) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            bv bvVar = this.b;
            if (i < bvVar.getChildCount()) {
                View childAt = bvVar.getChildAt(i);
                if (childAt instanceof cc9) {
                    ((cc9) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public dc9 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / am.M(42.0f), 2.0f, 0.0f);
    }

    public l73 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        sc9 sc9Var = (sc9) hashSet.iterator().next();
        long j = sc9Var.g;
        String str = null;
        if (j != 0 && (e = pm.e(this.K, j)) != null) {
            str = ca7.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = sc9Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<sc9> getSelectedReactions() {
        return this.e0;
    }

    public float getTopOffset() {
        if (this.R0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (!n()) {
            return am.M(16.0f) + kq1.j(itemsCount, 1, am.M(2.0f), am.M(36.0f) * itemsCount);
        }
        return (am.M(36.0f) * itemsCount) - am.M(4.0f);
    }

    public List<sc9> getVisibleReactionsList() {
        return this.U;
    }

    public int getWindowType() {
        byte b = this.N0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        if (this.G0) {
            return 8;
        }
        return 1;
    }

    public View getWindowView() {
        l73 l73Var = this.y0;
        if (l73Var == null) {
            return null;
        }
        return l73Var.c;
    }

    public final void h() {
        int M = am.M(24.0f);
        float height = getHeight() / 2.0f;
        int x0 = jwb.x0(null, jwb.G8, false);
        this.c1 = x0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, x0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, x0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, sc9 sc9Var, boolean z) {
        dc9 dc9Var = this.h0;
        if (dc9Var != null) {
            dc9Var.l(view, sc9Var, z, true);
        }
        if (this.N0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.P0 = true;
        this.n0 = 0;
        this.o0 = 0.0f;
        this.C0 = 0.0f;
        this.m0 = null;
        this.s0 = false;
        rb9 rb9Var = new rb9(this, (byte) 1);
        bv bvVar = this.b;
        am.e0(bvVar, rb9Var);
        this.D0.clear();
        bvVar.invalidate();
        f6a f6aVar = this.T;
        if (f6aVar != null) {
            f6aVar.invalidate();
        }
        invalidate();
    }

    public final void l(tm0 tm0Var, xm0 xm0Var) {
        this.a1 = tm0Var;
        this.b1 = xm0Var;
        rm0 c = tm0Var.c(this, null, true);
        c.q(xm0Var);
        zr8.r(c, am.M(24.0f), 8.0f);
        this.X0 = c;
        rm0 c2 = tm0Var.c(this, null, true);
        c2.q(xm0Var);
        zr8.r(c2, am.M(8.0f), 8.0f);
        this.Y0 = c2;
        rm0 c3 = tm0Var.c(this, null, true);
        c3.q(xm0Var);
        zr8.r(c3, am.M(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(ca7 ca7Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = ca7Var;
        if (ca7Var != null && (message = ca7Var.k) != null && (tL_messageReactions2 = message.reactions) != null) {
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
        byte b = this.N0;
        if (b == 0 && this.I != null && i >= li7.s1(this.K).O0(ca7.B0(this.I.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.J = z2;
        if (b == 0 && this.I != null && ve2.V(li7.s1(this.K).M0(Long.valueOf(-ca7.B0(this.I.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.B0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (ca7Var != null && ca7Var.l3()) {
            chatFull2 = li7.s1(this.K).N0(-ca7Var.a1());
            if (chatFull2 == null) {
                this.L = -ca7Var.a1();
                li7.s1(this.K).e3(0, -ca7Var.a1(), true);
                setVisibility(4);
                return;
            }
        } else {
            chatFull2 = chatFull;
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = djc.h(this.K).p();
            e(arrayList2);
        } else if (b == 5) {
            this.F0 = true;
            e(arrayList2);
        } else if (this.J) {
            this.F0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.d0 = true;
                ?? obj = new Object();
                obj.a = true;
                arrayList2.add(obj);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.I.k.reactions.results;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i4);
                i4++;
                arrayList2.add(sc9.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.d0 = true;
                ?? obj2 = new Object();
                obj2.a = true;
                arrayList2.add(obj2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat M0 = li7.s1(this.K).M0(Long.valueOf(chatFull2.id));
                if (M0 != null && !ve2.V(M0)) {
                    this.F0 = true;
                } else {
                    this.F0 = false;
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
                    ArrayList arrayList5 = rx6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(sc9.d(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(sc9.d(reaction2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.F0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i7))) {
                i7--;
                arrayList2.remove(i7);
            } else {
                hashSet.add((sc9) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !djc.h(this.K).p() && li7.s1(this.K).N3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.G0 = z4;
        if (b == 3 && !djc.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int M = (am.q.x - am.M(36.0f)) / am.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((sc9) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.A0.d(-1, (sc9) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((sc9) arrayList6.get(i9)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < am.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        cb3 cb3Var = this.b0;
        ec9 ec9Var = (ec9) cb3Var.e;
        ArrayList arrayList8 = ec9Var.e;
        ArrayList arrayList9 = ec9Var.U;
        ArrayList arrayList10 = ec9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            sc9 sc9Var = (sc9) arrayList9.get(i10);
            if (sc9Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new vb9(i2, sc9Var));
        }
        if (!ec9Var.V.isEmpty() && !li7.s1(ec9Var.K).N3()) {
            arrayList10.add(new vb9(1, null));
        }
        if (ec9Var.n()) {
            arrayList10.add(new vb9(2, null));
        }
        if (z) {
            cb3Var.E(arrayList8, arrayList10);
        } else {
            cb3Var.f();
        }
        if (ca7Var != null && (tL_messageReactions = ca7Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i11 = 0; i11 < ca7Var.k.reactions.results.size(); i11++) {
                if (ca7Var.k.reactions.results.get(i11).chosen) {
                    this.e0.add(sc9.d(ca7Var.k.reactions.results.get(i11).reaction));
                }
            }
        }
    }

    public final boolean n() {
        if (!this.F0 && !this.G0) {
            return false;
        }
        return true;
    }

    public final void o() {
        if (this.y0 != null) {
            return;
        }
        l73 l73Var = new l73(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = l73Var;
        tm0 tm0Var = this.a1;
        boolean z = true;
        if (tm0Var != null) {
            xm0 xm0Var = this.b1;
            v7a v7aVar = l73Var.m.g0;
            v7aVar.y = true;
            v7aVar.setBackground(null);
            v7aVar.updateColors();
            v7aVar.invalidate();
            rm0 c = tm0Var.c(l73Var.a, null, true);
            c.q(xm0Var);
            zr8.r(c, am.M(12.0f), 8.0f);
            l73Var.A = c;
        }
        l73 l73Var2 = this.y0;
        dc9 dc9Var = this.h0;
        if (dc9Var != null && !dc9Var.n()) {
            z = false;
        }
        l73Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new b59(this, (byte) 6);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
        ru7.f(this.K).b(this, ru7.V);
        if (this.N0 == 5) {
            ru7.f(this.K).b(this, ru7.x3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
        ru7.f(this.K).n(this, ru7.V);
        if (this.N0 == 5) {
            ru7.f(this.K).n(this, ru7.x3);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.L0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.M0.d();
        boolean j = uma.j();
        xy1 xy1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, xy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, xy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new x38(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                bv bvVar = this.b;
                if (i >= bvVar.getChildCount()) {
                    break;
                }
                if (bvVar.getChildAt(i) instanceof cc9) {
                    ((cc9) bvVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(qf2 qf2Var) {
        this.f1 = qf2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        qf2 qf2Var = this.f1;
        if (qf2Var != null) {
            qf2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        p73 p73Var = this.w0;
        if (z) {
            int M = am.M(28.0f);
            int i = jwb.i6;
            hxb.R(p73Var, jwb.h0(M, 0, vo2.o(jwb.x0(null, i, false), 40)), null, hxb.g(i, 40), null);
            return;
        }
        p73Var.setBackground(null);
    }

    public void setDelegate(dc9 dc9Var) {
        this.h0 = dc9Var;
    }

    public void setFlippedVertically(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.u0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.R0 = true;
        if (this.S0 == null) {
            Context context = getContext();
            ewb ewbVar = this.l0;
            hc6 hc6Var = new hc6(context, ewbVar);
            this.S0 = hc6Var;
            hc6Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b != 1 && b != 2 && b != 4) {
                hxb.X(this.S0, jwb.z6, ewbVar);
            } else {
                hxb.X(this.S0, jwb.G6, ewbVar);
                this.S0.setAlpha(0.5f);
            }
            this.S0.setGravity(1);
            addView(this.S0, b1f.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = am.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = am.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.W0 = f;
    }

    public void setMirrorX(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.Q0 = runnable;
    }

    public void setParentLayout(qf2 qf2Var) {
        this.K0 = qf2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            sc9 b = sc9.b(str);
            hashSet.add(b);
            this.f0.add(b);
        }
        am.e0(this.b, new rb9(this, (byte) 0));
    }

    public void setSelectedReaction(sc9 sc9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (sc9Var != null) {
            hashSet.add(sc9Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(sc9 sc9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (sc9Var != null) {
            hashSet.add(sc9Var);
        }
        am.e0(this.b, new rb9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(sc9 sc9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (sc9Var != null) {
            hashSet.add(sc9Var);
        }
        am.e0(this.b, new rb9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<ca7> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ca7 ca7Var = arrayList.get(i);
            if (ca7Var != null && (tL_messageReactions = ca7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < ca7Var.k.reactions.results.size(); i2++) {
                    if (ca7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(sc9.d(ca7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<ca7> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        am.e0(this.b, new rb9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    bv bvVar = this.b;
                    if (i >= bvVar.getChildCount()) {
                        break;
                    }
                    if (bvVar.getChildAt(i) instanceof cc9) {
                        cc9 cc9Var = (cc9) bvVar.getChildAt(i);
                        boolean z2 = cc9Var.r;
                        bc9 bc9Var = cc9Var.b;
                        if (z2 && (bc9Var.getImageReceiver().y() != null || bc9Var.getImageReceiver().m() != null)) {
                            bc9Var.setVisibility(0);
                            cc9Var.a.setVisibility(4);
                            if (cc9Var.s) {
                                cc9Var.w = true;
                            }
                        }
                        cc9Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(sc9.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        qf2 qf2Var = this.K0;
        if (qf2Var != null) {
            qf2Var.setReactionsTransitionProgress((this.L0 && uma.j()) ? 1.0f : 1.0f);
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
        int w0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.N0;
                if (b != 2 && b != 4 && paint.getColor() != (w0 = jwb.w0(jwb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(w0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        ts8 ts8Var = this.v0;
        if (ts8Var != null) {
            ts8Var.setColor(vo2.f(0.7f, jwb.x0(null, jwb.F8, false), jwb.x0(null, jwb.h5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.c1 != jwb.x0(null, jwb.G8, false)) {
            h();
        }
    }

    public void j() {
    }
}
