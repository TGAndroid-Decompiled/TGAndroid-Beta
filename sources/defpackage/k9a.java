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
public abstract class k9a extends FrameLayout implements ptb, as7 {
    public static final int c0 = 0;
    public q9a E;
    public j9a F;
    public j9a G;
    public sbb H;
    public int I;
    public boolean J;
    public final qb9 K;
    public final hib L;
    public final x8a M;
    public final y8a N;
    public final bn9 O;
    public final y8a P;
    public final c9a Q;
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
    public final xp d;
    public byte e;
    public b9a f;
    public final TextView h;
    public int n;
    public final t8a r;
    public final x73 s;
    public final int w;
    public final g9a x;
    public final mg4 y;

    public k9a(hib hibVar, Context context, y8a y8aVar, bn9 bn9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new y8a();
        this.N = y8aVar;
        this.O = bn9Var;
        x73 x73Var = hibVar.E;
        this.s = x73Var;
        this.L = hibVar;
        this.w = hibVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        uub.X(textView, wtb.j5, x73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setPadding(pl.M(21.0f), pl.M(6.0f), pl.M(21.0f), pl.M(8.0f));
        c9a c9aVar = new c9a(this, getContext());
        this.Q = c9aVar;
        t8a t8aVar = new t8a(this, context, x73Var);
        this.r = t8aVar;
        t8aVar.setClipToPadding(false);
        this.K = new qb9(t8aVar, true);
        mg4 mg4Var = new mg4(0, t8aVar);
        this.y = mg4Var;
        t8aVar.setLayoutManager(mg4Var);
        t8aVar.setNestedScrollingEnabled(true);
        g9a g9aVar = new g9a(this);
        this.x = g9aVar;
        t8aVar.setAdapter(g9aVar);
        addView(t8aVar);
        this.d = new xp(t8aVar);
        t8aVar.setOnScrollListener(new mu7(this, (byte) 21));
        t8aVar.setOnItemClickListener(new l0(this, hibVar, (byte) 21));
        t8aVar.setOnItemLongClickListener(new w8a(this, hibVar));
        g9aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = wtb.h5;
        int v0 = wtb.v0(i, x73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, sye.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        uub.h(i, x73Var, view2);
        frameLayout.addView(view2, sye.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(c9aVar);
        frameLayout.addView(textView);
        x8a x8aVar = new x8a(this, getContext(), x73Var);
        this.M = x8aVar;
        x8aVar.setHint(qf6.M0(2131745548, null));
        frameLayout.addView(x8aVar, sye.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        j9a j9aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ah7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                j9aVar = null;
            } else {
                j9aVar = (j9a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (j9aVar != null) {
                if (j9aVar.a != i2) {
                    j9aVar.d();
                } else {
                    return;
                }
            }
            j9a j9aVar2 = new j9a(i, j, storyItem);
            j9aVar2.c();
            if (sparseArray == null) {
                bm6 bm6Var = ah7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                bm6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, j9aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        wdb wdbVar;
        qfb qfbVar;
        if (storyView != null) {
            int i = this.w;
            if (ah7.s1(i).O1().M(storyView) || ah7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(storyView.user_id));
            q9a q9aVar = this.E;
            if (q9aVar != null) {
                TL_stories.StoryItem storyItem = q9aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new qfb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                wbb wbbVar = q9aVar.b;
                if (wbbVar != null && (wdbVar = wbbVar.c) != null && (qfbVar = wdbVar.E0) != null) {
                    return qfbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(j9a j9aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        g9a g9aVar = this.x;
        int size = g9aVar.c.size();
        y8a y8aVar = this.P;
        if (TextUtils.isEmpty(y8aVar.c) && !y8aVar.b) {
            h();
        }
        g9aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = j9aVar.i;
            if (j9aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = vh3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == es7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ah7.s1(i4).g0.x(ygc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            q9a q9aVar = this.E;
                            q9aVar.b = null;
                            q9aVar.a = storyItem;
                            f(this.a0, q9aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != es7.b3) {
        } else {
            while (true) {
                t8a t8aVar = this.r;
                if (i3 < t8aVar.getChildCount()) {
                    View childAt = t8aVar.getChildAt(i3);
                    if ((childAt instanceof n89) && (S = RecyclerView.S(childAt)) >= 0) {
                        g9a g9aVar = this.x;
                        if (S < g9aVar.c.size()) {
                            n89 n89Var = (n89) childAt;
                            if (b(((d9a) g9aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            n89Var.a(true, f);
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
        t8a t8aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            t8aVar = this.r;
            if (i2 >= t8aVar.getChildCount()) {
                break;
            }
            View childAt = t8aVar.getChildAt(i2);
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
            paddingTop = t8aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            n9a n9aVar = (n9a) this;
            int intValue = ((Integer) n9aVar.getTag()).intValue();
            r9a r9aVar = n9aVar.d0.e;
            l9a l9aVar = r9aVar.h;
            if (intValue == r9aVar.F.getCurrentItem()) {
                l9aVar.setAlpha(Utilities.i(f / r9aVar.d, 1.0f, 0.0f));
                l9aVar.setTranslationY((-(r9aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-pl.M(6.0f), paddingTop, pl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != t8aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (t8aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (t8aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                xp xpVar = this.d;
                if (i3 > 0) {
                    xpVar.z((int) (-(t8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    xpVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, pl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            j9aVar.r.remove(this);
        }
        j9a j9aVar2 = this.G;
        this.F = j9aVar2;
        if (j9aVar2 == null) {
            return;
        }
        ArrayList arrayList = j9aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, q9a q9aVar) {
        this.a0 = j;
        this.E = q9aVar;
        h();
        g(false);
        if (q9aVar != null && q9aVar.a != null) {
            fu7 n = fu7.n(this.w);
            int i = q9aVar.a.id;
            if (j == n.getUserConfig().e()) {
                fu7.l0.b(new yt7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        y8a y8aVar = this.P;
        boolean z2 = y8aVar.b;
        c9a c9aVar = this.Q;
        if (z2 != c9aVar.s || !z) {
            ValueAnimator valueAnimator = c9aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                c9aVar.x.cancel();
            }
            c9aVar.s = z2;
            if (!z) {
                c9aVar.r = 1.0f;
                c9aVar.invalidate();
            } else {
                c9aVar.e.set(c9aVar.n);
                c9aVar.f = c9aVar.c.getAlpha();
                c9aVar.h = c9aVar.d.getAlpha();
                c9aVar.r = 0.0f;
                c9aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c9aVar.x = ofFloat;
                ofFloat.addUpdateListener(new p89(c9aVar, (byte) 25));
                c9aVar.x.addListener(new rb9(c9aVar, (byte) 11));
                c9aVar.x.setDuration(250L);
                c9aVar.x.setInterpolator(k63.f);
                c9aVar.x.start();
            }
        }
        boolean z3 = y8aVar.a;
        ig9 ig9Var = c9aVar.w;
        if (z3) {
            j9a j9aVar = this.F;
            if (j9aVar != null && j9aVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        ig9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            ArrayList arrayList = j9aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        es7.f(i).b(this, es7.y5);
        es7.f(i).b(this, es7.b3);
        setTag(2131296353, new ty(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            j9aVar.r.remove(this);
        }
        int i = this.w;
        es7.f(i).n(this, es7.y5);
        es7.f(i).n(this, es7.b3);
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
        t8a t8aVar = this.r;
        if (f != t8aVar.getPaddingBottom()) {
            t8aVar.setPadding(0, (int) f, 0, 0);
            t8aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = wtb.v0(wtb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
