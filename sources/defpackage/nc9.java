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
public class nc9 extends FrameLayout implements zu7, fwb {
    public static final bz1 m1 = new bz1(Float.class, "transitionProgress", (byte) 3);
    public final lc9 A0;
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
    public pa7 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public rf2 K0;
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
    public ic6 S0;
    public pu T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public qm0 X0;
    public qm0 Y0;
    public qm0 Z0;
    public boolean a;
    public final nh2 a0;
    public sm0 a1;
    public final cv b;
    public final eb3 b0;
    public wm0 b1;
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
    public rf2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public mc9 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final iwb l0;
    public LinearGradient l1;
    public bd9 m0;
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
    public dt8 v0;
    public float w;
    public r73 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public n73 y0;
    public ValueAnimator z0;

    public nc9(int i, int i2, iwb iwbVar, Context context, e eVar) {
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
        this.E = bm.M(72.0f);
        float M = bm.M(8.0f);
        this.F = M;
        this.G = M / 2.0f;
        this.H = bm.M(36.0f);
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
        paint2.setColor(nwb.w0(nwb.i6, iwbVar));
        paint3.setColor(nwb.w0(nwb.yk, iwbVar));
        this.l0 = iwbVar;
        this.K = i2;
        this.u0 = eVar;
        lc9 lc9Var = new lc9(this, context);
        this.A0 = lc9Var;
        lc9Var.setVisibility(8);
        lc9Var.P = false;
        lc9Var.c.setVisibility(8);
        addView(lc9Var);
        if (bna.c() && bna.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.k0 = z;
        Drawable mutate = context.getDrawable(2131232699).mutate();
        this.j0 = mutate;
        int M2 = bm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        lxb.x(this, mutate, nwb.Ke, null, PorterDuff.Mode.MULTIPLY);
        cv cvVar = new cv((byte) 29, context, this);
        this.b = cvVar;
        cvVar.setClipChildren(false);
        cvVar.setClipToPadding(false);
        nh2 nh2Var = new nh2((ViewGroup) this, (byte) 4);
        this.a0 = nh2Var;
        cvVar.i(new bc9(this, (byte) 0));
        cvVar.setLayoutManager(nh2Var);
        cvVar.setOverScrollMode(2);
        eb3 eb3Var = new eb3(this, (byte) 2);
        this.b0 = eb3Var;
        cvVar.setAdapter(eb3Var);
        cvVar.j(new hc9(this));
        cvVar.j(new no7(this, (byte) 11));
        cvVar.i(new bc9(this, (byte) 1));
        cvVar.setOnItemClickListener(new lb9(this, (byte) 1));
        cvVar.setOnItemLongClickListener(new kc3(this, i));
        addView(cvVar, k1f.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (cvVar.getLayoutParams().height - cvVar.getPaddingTop()) - cvVar.getPaddingBottom();
        lc9Var.getLayoutParams().width = paddingTop - bm.M(12.0f);
        lc9Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(nwb.w0(nwb.G8, iwbVar));
        } else {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        }
        dy6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            pa7 pa7Var = (pa7) arrayList.get(i);
            hashSet.clear();
            if (pa7Var != null && (tL_messageReactions = pa7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < pa7Var.k.reactions.results.size(); i2++) {
                    if (pa7Var.k.reactions.results.get(i2).chosen) {
                        bd9 d = bd9.d(pa7Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((bd9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        n73 n73Var = this.y0;
        if (n73Var != null) {
            if (!n73Var.r || !z) {
                n73Var.r = true;
                if (!z) {
                    n73Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new i73(n73Var, (byte) 0));
                    ofFloat.addListener(new l73(n73Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.y0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G8));
        hashSet.add(Integer.valueOf(nwb.F8));
        hashSet.add(Integer.valueOf(nwb.h5));
    }

    public final void b() {
        n73 n73Var = this.y0;
        if (n73Var != null) {
            n73Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        t63 t63Var;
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
            t63Var = t63.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (bm.U1(rectF2.top, getMeasuredHeight(), t63Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            t63Var = t63.f;
            canvas.clipRect(0.0f, (bm.U1(f6, 0.0f, t63Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), bm.U1(bm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), t63Var.getInterpolation(this.P)));
        }
        if (!kh6.a0 && !this.N) {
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
        int M = bm.M(3.0f);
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
        boolean t = this.h0.t();
        float f14 = height;
        RectF rectF3 = this.c0;
        if (t) {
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
                RectF rectF4 = bm.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = bm.Q;
                rectF4.round(rect);
                rect.inset(-bm.M(8.0f), -bm.M(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = kh6.a0;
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
            height2 = (getPaddingTop() - d()) - bm.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float U1 = bm.U1(height2, (f17 + f9) - d(), t63Var.getInterpolation(this.P));
        float f18 = (-bm.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((U1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + U1 + f18));
        drawable.draw(canvas2);
        if (this.h0.t()) {
            rectF.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.r(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = bm.P;
            rectF5.set(f16 - f3, U1 - f3, f16 + f3, U1 + f3);
            Rect rect2 = bm.Q;
            rectF5.round(rect2);
            rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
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
        return (int) (getPullingLeftProgress() * bm.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.L && getVisibility() != 0 && !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                m(this.I, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == dv7.n4) {
            if (this.N0 == 4) {
                invalidate();
                cv cvVar = this.b;
                cvVar.invalidate();
                cvVar.m1();
                for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
                    View childAt = cvVar.getChildAt(i3);
                    if (childAt instanceof lc9) {
                        lc9 lc9Var = (lc9) childAt;
                        lc9Var.a.invalidate();
                        lc9Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == dv7.x3) {
            m(this.I, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc9.dispatchDraw(android.graphics.Canvas):void");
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
                bd9 bd9Var = (bd9) it.next();
                if (!hashSet.contains(bd9Var)) {
                    hashSet.add(bd9Var);
                    arrayList.add(bd9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = dy6.d0(this.K).n;
            while (i < arrayList3.size()) {
                bd9 c = bd9.c((TLRPC.TL_availableReaction) arrayList3.get(i));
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
                TLRPC.messages_AvailableEffects E0 = xi7.s1(i3).E0();
                if (E0 != null) {
                    while (i < E0.effects.size()) {
                        bd9 e = bd9.e(E0.effects.get(i));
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
                arrayList2 = dy6.d0(i3).H1;
            } else {
                arrayList2 = dy6.d0(i3).G1;
            }
            if (b == 3) {
                TLRPC.TL_messages_savedReactionsTags H1 = xi7.s1(this.K).H1(0L, false);
                if (H1 != null) {
                    for (int i4 = 0; i4 < H1.tags.size(); i4++) {
                        bd9 d = bd9.d(H1.tags.get(i4).reaction);
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    bd9 d2 = bd9.d((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    bd9 d3 = bd9.d((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(d3) && (b == 3 || njc.h(this.K).p() || d3.g == 0)) {
                        hashSet.add(d3);
                        arrayList.add(d3);
                    }
                }
            }
            if (b != 3 || njc.h(this.K).p()) {
                ArrayList arrayList4 = dy6.d0(this.K).F1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    bd9 d4 = bd9.d((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(d4)) {
                        hashSet.add(d4);
                        arrayList.add(d4);
                    }
                }
                ArrayList arrayList5 = dy6.d0(this.K).n;
                while (i < arrayList5.size()) {
                    bd9 c2 = bd9.c((TLRPC.TL_availableReaction) arrayList5.get(i));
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
                ArrayList arrayList6 = dy6.d0(i8).H1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    bd9 d5 = bd9.d((TLRPC.Reaction) arrayList6.get(i));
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
            ArrayList arrayList7 = dy6.d0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(bd9.c((TLRPC.TL_availableReaction) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            cv cvVar = this.b;
            if (i < cvVar.getChildCount()) {
                View childAt = cvVar.getChildAt(i);
                if (childAt instanceof lc9) {
                    ((lc9) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public mc9 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / bm.M(42.0f), 2.0f, 0.0f);
    }

    public n73 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        bd9 bd9Var = (bd9) hashSet.iterator().next();
        long j = bd9Var.g;
        String str = null;
        if (j != 0 && (e = qm.e(this.K, j)) != null) {
            str = pa7.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = bd9Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<bd9> getSelectedReactions() {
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
            return bm.M(16.0f) + nq1.j(itemsCount, 1, bm.M(2.0f), bm.M(36.0f) * itemsCount);
        }
        return (bm.M(36.0f) * itemsCount) - bm.M(4.0f);
    }

    public List<bd9> getVisibleReactionsList() {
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
        n73 n73Var = this.y0;
        if (n73Var == null) {
            return null;
        }
        return n73Var.c;
    }

    public final void h() {
        int M = bm.M(24.0f);
        float height = getHeight() / 2.0f;
        int x0 = nwb.x0(null, nwb.G8, false);
        this.c1 = x0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, x0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, x0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, bd9 bd9Var, boolean z) {
        mc9 mc9Var = this.h0;
        if (mc9Var != null) {
            mc9Var.m(view, bd9Var, z, true);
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
        ac9 ac9Var = new ac9(this, (byte) 1);
        cv cvVar = this.b;
        bm.e0(cvVar, ac9Var);
        this.D0.clear();
        cvVar.invalidate();
        pu puVar = this.T;
        if (puVar != null) {
            puVar.invalidate();
        }
        invalidate();
    }

    public final void l(sm0 sm0Var, wm0 wm0Var) {
        this.a1 = sm0Var;
        this.b1 = wm0Var;
        qm0 c = sm0Var.c(this, null, true);
        c.q(wm0Var);
        js8.r(c, bm.M(24.0f), 8.0f);
        this.X0 = c;
        qm0 c2 = sm0Var.c(this, null, true);
        c2.q(wm0Var);
        js8.r(c2, bm.M(8.0f), 8.0f);
        this.Y0 = c2;
        qm0 c3 = sm0Var.c(this, null, true);
        c3.q(wm0Var);
        js8.r(c3, bm.M(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(pa7 pa7Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = pa7Var;
        if (pa7Var != null && (message = pa7Var.k) != null && (tL_messageReactions2 = message.reactions) != null) {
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
        if (b == 0 && this.I != null && i >= xi7.s1(this.K).O0(pa7.B0(this.I.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.J = z2;
        if (b == 0 && this.I != null && we2.V(xi7.s1(this.K).M0(Long.valueOf(-pa7.B0(this.I.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.B0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (pa7Var != null && pa7Var.l3()) {
            chatFull2 = xi7.s1(this.K).N0(-pa7Var.a1());
            if (chatFull2 == null) {
                this.L = -pa7Var.a1();
                xi7.s1(this.K).e3(0, -pa7Var.a1(), true);
                setVisibility(4);
                return;
            }
        } else {
            chatFull2 = chatFull;
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = njc.h(this.K).p();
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
                arrayList2.add(bd9.d(reactionCount2.reaction));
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
                TLRPC.Chat M0 = xi7.s1(this.K).M0(Long.valueOf(chatFull2.id));
                if (M0 != null && !we2.V(M0)) {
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
                    ArrayList arrayList5 = dy6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(bd9.d(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(bd9.d(reaction2));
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
                hashSet.add((bd9) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !njc.h(this.K).p() && xi7.s1(this.K).N3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.G0 = z4;
        if (b == 3 && !njc.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int M = (bm.q.x - bm.M(36.0f)) / bm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((bd9) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.A0.d(-1, (bd9) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((bd9) arrayList6.get(i9)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < bm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        eb3 eb3Var = this.b0;
        nc9 nc9Var = (nc9) eb3Var.e;
        ArrayList arrayList8 = nc9Var.e;
        ArrayList arrayList9 = nc9Var.U;
        ArrayList arrayList10 = nc9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            bd9 bd9Var = (bd9) arrayList9.get(i10);
            if (bd9Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new ec9(i2, bd9Var));
        }
        if (!nc9Var.V.isEmpty() && !xi7.s1(nc9Var.K).N3()) {
            arrayList10.add(new ec9(1, null));
        }
        if (nc9Var.n()) {
            arrayList10.add(new ec9(2, null));
        }
        if (z) {
            eb3Var.E(arrayList8, arrayList10);
        } else {
            eb3Var.f();
        }
        if (pa7Var != null && (tL_messageReactions = pa7Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i11 = 0; i11 < pa7Var.k.reactions.results.size(); i11++) {
                if (pa7Var.k.reactions.results.get(i11).chosen) {
                    this.e0.add(bd9.d(pa7Var.k.reactions.results.get(i11).reaction));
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
        n73 n73Var = new n73(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = n73Var;
        sm0 sm0Var = this.a1;
        boolean z = true;
        if (sm0Var != null) {
            wm0 wm0Var = this.b1;
            c8a c8aVar = n73Var.m.g0;
            c8aVar.y = true;
            c8aVar.setBackground(null);
            c8aVar.updateColors();
            c8aVar.invalidate();
            qm0 c = sm0Var.c(n73Var.a, null, true);
            c.q(wm0Var);
            js8.r(c, bm.M(12.0f), 8.0f);
            n73Var.A = c;
        }
        n73 n73Var2 = this.y0;
        mc9 mc9Var = this.h0;
        if (mc9Var != null && !mc9Var.n()) {
            z = false;
        }
        n73Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new o39(this, (byte) 8);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
        dv7.f(this.K).b(this, dv7.V);
        if (this.N0 == 5) {
            dv7.f(this.K).b(this, dv7.x3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
        dv7.f(this.K).n(this, dv7.V);
        if (this.N0 == 5) {
            dv7.f(this.K).n(this, dv7.x3);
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
        boolean j = bna.j();
        bz1 bz1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, bz1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, bz1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new j48(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                cv cvVar = this.b;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                if (cvVar.getChildAt(i) instanceof lc9) {
                    ((lc9) cvVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(rf2 rf2Var) {
        this.f1 = rf2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        rf2 rf2Var = this.f1;
        if (rf2Var != null) {
            rf2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        r73 r73Var = this.w0;
        if (z) {
            int M = bm.M(28.0f);
            int i = nwb.i6;
            lxb.R(r73Var, nwb.h0(M, 0, vo2.o(nwb.x0(null, i, false), 40)), null, lxb.g(i, 40), null);
            return;
        }
        r73Var.setBackground(null);
    }

    public void setDelegate(mc9 mc9Var) {
        this.h0 = mc9Var;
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
            iwb iwbVar = this.l0;
            ic6 ic6Var = new ic6(context, iwbVar);
            this.S0 = ic6Var;
            ic6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b != 1 && b != 2 && b != 4) {
                lxb.X(this.S0, nwb.z6, iwbVar);
            } else {
                lxb.X(this.S0, nwb.G6, iwbVar);
                this.S0.setAlpha(0.5f);
            }
            this.S0.setGravity(1);
            addView(this.S0, k1f.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = bm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = bm.M(20.0f);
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

    public void setParentLayout(rf2 rf2Var) {
        this.K0 = rf2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            bd9 b = bd9.b(str);
            hashSet.add(b);
            this.f0.add(b);
        }
        bm.e0(this.b, new ac9(this, (byte) 0));
    }

    public void setSelectedReaction(bd9 bd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (bd9Var != null) {
            hashSet.add(bd9Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(bd9 bd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (bd9Var != null) {
            hashSet.add(bd9Var);
        }
        bm.e0(this.b, new ac9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(bd9 bd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (bd9Var != null) {
            hashSet.add(bd9Var);
        }
        bm.e0(this.b, new ac9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<pa7> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            pa7 pa7Var = arrayList.get(i);
            if (pa7Var != null && (tL_messageReactions = pa7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < pa7Var.k.reactions.results.size(); i2++) {
                    if (pa7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(bd9.d(pa7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<pa7> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        bm.e0(this.b, new ac9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    cv cvVar = this.b;
                    if (i >= cvVar.getChildCount()) {
                        break;
                    }
                    if (cvVar.getChildAt(i) instanceof lc9) {
                        lc9 lc9Var = (lc9) cvVar.getChildAt(i);
                        boolean z2 = lc9Var.r;
                        kc9 kc9Var = lc9Var.b;
                        if (z2 && (kc9Var.getImageReceiver().y() != null || kc9Var.getImageReceiver().m() != null)) {
                            kc9Var.setVisibility(0);
                            lc9Var.a.setVisibility(4);
                            if (lc9Var.s) {
                                lc9Var.w = true;
                            }
                        }
                        lc9Var.invalidate();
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
            hashSet.add(bd9.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        rf2 rf2Var = this.K0;
        if (rf2Var != null) {
            rf2Var.setReactionsTransitionProgress((this.L0 && bna.j()) ? 1.0f : 1.0f);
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
                if (b != 2 && b != 4 && paint.getColor() != (w0 = nwb.w0(nwb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(w0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        dt8 dt8Var = this.v0;
        if (dt8Var != null) {
            dt8Var.setColor(vo2.f(0.7f, nwb.x0(null, nwb.F8, false), nwb.x0(null, nwb.h5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.c1 != nwb.x0(null, nwb.G8, false)) {
            h();
        }
    }

    public void j() {
    }
}
