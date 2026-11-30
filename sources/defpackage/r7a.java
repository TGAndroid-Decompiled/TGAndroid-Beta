package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class r7a extends FrameLayout implements qrb, hq7 {
    public static final int c0 = 0;
    public x7a E;
    public q7a F;
    public q7a G;
    public u9b H;
    public int I;
    public boolean J;
    public final w99 K;
    public final jgb L;
    public final e7a M;
    public final f7a N;
    public final hl9 O;
    public final f7a P;
    public final j7a Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public boolean W;
    public final View a;
    public long a0;
    public final View b;
    public int b0;
    public final FrameLayout c;
    public final kp d;
    public byte e;
    public i7a f;
    public final TextView h;
    public int n;
    public final a7a r;
    public final j63 s;
    public final int w;
    public final n7a x;
    public final ve4 y;

    public r7a(jgb jgbVar, Context context, f7a f7aVar, hl9 hl9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new f7a();
        this.N = f7aVar;
        this.O = hl9Var;
        j63 j63Var = jgbVar.E;
        this.s = j63Var;
        this.L = jgbVar;
        this.w = jgbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        vsb.X(textView, xrb.j5, j63Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setPadding(hl.M(21.0f), hl.M(6.0f), hl.M(21.0f), hl.M(8.0f));
        j7a j7aVar = new j7a(this, getContext());
        this.Q = j7aVar;
        a7a a7aVar = new a7a(this, context, j63Var);
        this.r = a7aVar;
        a7aVar.setClipToPadding(false);
        this.K = new w99(a7aVar, true);
        ve4 ve4Var = new ve4(0, a7aVar);
        this.y = ve4Var;
        a7aVar.setLayoutManager(ve4Var);
        a7aVar.setNestedScrollingEnabled(true);
        n7a n7aVar = new n7a(this);
        this.x = n7aVar;
        a7aVar.setAdapter(n7aVar);
        addView(a7aVar);
        this.d = new kp(a7aVar);
        a7aVar.setOnScrollListener(new jc8(this, (byte) 20));
        a7aVar.setOnItemClickListener(new l0(this, jgbVar, (byte) 21));
        a7aVar.setOnItemLongClickListener(new d7a(this, jgbVar));
        n7aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = xrb.h5;
        int v0 = xrb.v0(i, j63Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, rwe.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        vsb.h(i, j63Var, view2);
        frameLayout.addView(view2, rwe.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(j7aVar);
        frameLayout.addView(textView);
        e7a e7aVar = new e7a(this, getContext(), j63Var);
        this.M = e7aVar;
        e7aVar.setHint(xd6.M0(2131745556, null));
        frameLayout.addView(e7aVar, rwe.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        q7a q7aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ef7.s1(i).e0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                q7aVar = null;
            } else {
                q7aVar = (q7a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (q7aVar != null) {
                if (q7aVar.a != i2) {
                    q7aVar.d();
                } else {
                    return;
                }
            }
            q7a q7aVar2 = new q7a(i, j, storyItem);
            q7aVar2.c();
            if (sparseArray == null) {
                ik6 ik6Var = ef7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                ik6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, q7aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        zbb zbbVar;
        sdb sdbVar;
        if (storyView != null) {
            int i = this.w;
            if (ef7.s1(i).O1().M(storyView) || ef7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(storyView.user_id));
            x7a x7aVar = this.E;
            if (x7aVar != null) {
                TL_stories.StoryItem storyItem = x7aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new sdb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                y9b y9bVar = x7aVar.b;
                if (y9bVar != null && (zbbVar = y9bVar.c) != null && (sdbVar = zbbVar.E0) != null) {
                    return sdbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(q7a q7aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        n7a n7aVar = this.x;
        int size = n7aVar.c.size();
        f7a f7aVar = this.P;
        if (TextUtils.isEmpty(f7aVar.c) && !f7aVar.b) {
            h();
        }
        n7aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = q7aVar.i;
            if (q7aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = ig3.n(tL_storyReactionPublicRepost.peer_id);
                        arrayList2.add(storyItem);
                    }
                }
                this.I = arrayList.size();
                if (!arrayList2.isEmpty()) {
                    this.H.F(arrayList2);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        float f;
        int i3 = 0;
        if (i == lq7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ef7.s1(i4).e0.x(wec.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            x7a x7aVar = this.E;
                            x7aVar.b = null;
                            x7aVar.a = storyItem;
                            f(this.a0, x7aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != lq7.b3) {
        } else {
            while (true) {
                a7a a7aVar = this.r;
                if (i3 < a7aVar.getChildCount()) {
                    View childAt = a7aVar.getChildAt(i3);
                    if ((childAt instanceof s69) && (S = RecyclerView.S(childAt)) >= 0) {
                        n7a n7aVar = this.x;
                        if (S < n7aVar.c.size()) {
                            s69 s69Var = (s69) childAt;
                            if (b(((k7a) n7aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            s69Var.a(true, f);
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a7a a7aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            a7aVar = this.r;
            if (i2 >= a7aVar.getChildCount()) {
                break;
            }
            View childAt = a7aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = a7aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            u7a u7aVar = (u7a) this;
            int intValue = ((Integer) u7aVar.getTag()).intValue();
            y7a y7aVar = u7aVar.d0.e;
            s7a s7aVar = y7aVar.h;
            if (intValue == y7aVar.F.getCurrentItem()) {
                s7aVar.setAlpha(Utilities.i(f / y7aVar.d, 1.0f, 0.0f));
                s7aVar.setTranslationY((-(y7aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-hl.M(6.0f), paddingTop, hl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != a7aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (a7aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (a7aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kp kpVar = this.d;
                if (i3 > 0) {
                    kpVar.z((int) (-(a7aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kpVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, hl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            q7aVar.r.remove(this);
        }
        q7a q7aVar2 = this.G;
        this.F = q7aVar2;
        if (q7aVar2 == null) {
            return;
        }
        ArrayList arrayList = q7aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, x7a x7aVar) {
        this.a0 = j;
        this.E = x7aVar;
        h();
        g(false);
        if (x7aVar != null && x7aVar.a != null) {
            ls7 n = ls7.n(this.w);
            int i = x7aVar.a.id;
            if (j == n.getUserConfig().e()) {
                ls7.l0.c(new es7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        f7a f7aVar = this.P;
        boolean z2 = f7aVar.b;
        j7a j7aVar = this.Q;
        if (z2 != j7aVar.s || !z) {
            ValueAnimator valueAnimator = j7aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                j7aVar.x.cancel();
            }
            j7aVar.s = z2;
            if (!z) {
                j7aVar.r = 1.0f;
                j7aVar.invalidate();
            } else {
                j7aVar.e.set(j7aVar.n);
                j7aVar.f = j7aVar.c.getAlpha();
                j7aVar.h = j7aVar.d.getAlpha();
                j7aVar.r = 0.0f;
                j7aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                j7aVar.x = ofFloat;
                ofFloat.addUpdateListener(new q79(j7aVar, (byte) 21));
                j7aVar.x.addListener(new gs9(j7aVar, (byte) 9));
                j7aVar.x.setDuration(250L);
                j7aVar.x.setInterpolator(v43.f);
                j7aVar.x.start();
            }
        }
        boolean z3 = f7aVar.a;
        ne9 ne9Var = j7aVar.w;
        if (z3) {
            q7a q7aVar = this.F;
            if (q7aVar != null && q7aVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        ne9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            ArrayList arrayList = q7aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        lq7.f(i).b(this, lq7.y5);
        lq7.f(i).b(this, lq7.b3);
        setTag(2131296353, new s10(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            q7aVar.r.remove(this);
        }
        int i = this.w;
        lq7.f(i).n(this, lq7.y5);
        lq7.f(i).n(this, lq7.b3);
        setTag(2131296353, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListBottomPadding(float f) {
        a7a a7aVar = this.r;
        if (f != a7aVar.getPaddingBottom()) {
            a7aVar.setPadding(0, (int) f, 0, 0);
            a7aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = xrb.v0(xrb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
