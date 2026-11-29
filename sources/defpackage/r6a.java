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
public abstract class r6a extends FrameLayout implements tqb, kp7 {
    public static final int c0 = 0;
    public x6a E;
    public q6a F;
    public q6a G;
    public u8b H;
    public int I;
    public boolean J;
    public final x89 K;
    public final lfb L;
    public final e6a M;
    public final f6a N;
    public final kk9 O;
    public final f6a P;
    public final j6a Q;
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
    public final kq d;
    public byte e;
    public i6a f;
    public final TextView h;
    public int n;
    public final a6a r;
    public final f73 s;
    public final int w;
    public final n6a x;
    public final we4 y;

    public r6a(lfb lfbVar, Context context, f6a f6aVar, kk9 kk9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new f6a();
        this.N = f6aVar;
        this.O = kk9Var;
        f73 f73Var = lfbVar.E;
        this.s = f73Var;
        this.L = lfbVar;
        this.w = lfbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        asb.X(textView, brb.j5, f73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setPadding(hm.L(21.0f), hm.L(6.0f), hm.L(21.0f), hm.L(8.0f));
        j6a j6aVar = new j6a(this, getContext());
        this.Q = j6aVar;
        a6a a6aVar = new a6a(this, context, f73Var);
        this.r = a6aVar;
        a6aVar.setClipToPadding(false);
        this.K = new x89(a6aVar, true);
        we4 we4Var = new we4(0, a6aVar);
        this.y = we4Var;
        a6aVar.setLayoutManager(we4Var);
        a6aVar.setNestedScrollingEnabled(true);
        n6a n6aVar = new n6a(this);
        this.x = n6aVar;
        a6aVar.setAdapter(n6aVar);
        addView(a6aVar);
        this.d = new kq(a6aVar);
        a6aVar.setOnScrollListener(new ur7(this, (byte) 20));
        a6aVar.setOnItemClickListener(new l0(this, lfbVar, (byte) 21));
        a6aVar.setOnItemLongClickListener(new d6a(this, lfbVar));
        n6aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = brb.h5;
        int v0 = brb.v0(i, f73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, dve.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        asb.h(i, f73Var, view2);
        frameLayout.addView(view2, dve.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(j6aVar);
        frameLayout.addView(textView);
        e6a e6aVar = new e6a(this, getContext(), f73Var);
        this.M = e6aVar;
        e6aVar.setHint(nd6.M0(2131745532, null));
        frameLayout.addView(e6aVar, dve.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        q6a q6aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ye7.t1(i).e0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                q6aVar = null;
            } else {
                q6aVar = (q6a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (q6aVar != null) {
                if (q6aVar.a != i2) {
                    q6aVar.d();
                } else {
                    return;
                }
            }
            q6a q6aVar2 = new q6a(i, j, storyItem);
            q6aVar2.c();
            if (sparseArray == null) {
                zj6 zj6Var = ye7.t1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                zj6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, q6aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        zab zabVar;
        ucb ucbVar;
        if (storyView != null) {
            int i = this.w;
            if (ye7.t1(i).P1().M(storyView) || ye7.t1(i).x0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(storyView.user_id));
            x6a x6aVar = this.E;
            if (x6aVar != null) {
                TL_stories.StoryItem storyItem = x6aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new ucb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(Y1);
                }
                y8b y8bVar = x6aVar.b;
                if (y8bVar != null && (zabVar = y8bVar.c) != null && (ucbVar = zabVar.E0) != null) {
                    return ucbVar.b(Y1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(q6a q6aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        n6a n6aVar = this.x;
        int size = n6aVar.c.size();
        f6a f6aVar = this.P;
        if (TextUtils.isEmpty(f6aVar.c) && !f6aVar.b) {
            h();
        }
        n6aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = q6aVar.i;
            if (q6aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = fh3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == op7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ye7.t1(i4).e0.x(aec.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            x6a x6aVar = this.E;
                            x6aVar.b = null;
                            x6aVar.a = storyItem;
                            f(this.a0, x6aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != op7.b3) {
        } else {
            while (true) {
                a6a a6aVar = this.r;
                if (i3 < a6aVar.getChildCount()) {
                    View childAt = a6aVar.getChildAt(i3);
                    if ((childAt instanceof t59) && (S = RecyclerView.S(childAt)) >= 0) {
                        n6a n6aVar = this.x;
                        if (S < n6aVar.c.size()) {
                            t59 t59Var = (t59) childAt;
                            if (b(((k6a) n6aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            t59Var.a(true, f);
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
        a6a a6aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            a6aVar = this.r;
            if (i2 >= a6aVar.getChildCount()) {
                break;
            }
            View childAt = a6aVar.getChildAt(i2);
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
            paddingTop = a6aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            u6a u6aVar = (u6a) this;
            int intValue = ((Integer) u6aVar.getTag()).intValue();
            y6a y6aVar = u6aVar.d0.e;
            s6a s6aVar = y6aVar.h;
            if (intValue == y6aVar.F.getCurrentItem()) {
                s6aVar.setAlpha(Utilities.i(f / y6aVar.d, 1.0f, 0.0f));
                s6aVar.setTranslationY((-(y6aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-hm.L(6.0f), paddingTop, hm.L(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != a6aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (a6aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (a6aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kq kqVar = this.d;
                if (i3 > 0) {
                    kqVar.z((int) (-(a6aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, hm.L(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        q6a q6aVar = this.F;
        if (q6aVar != null) {
            q6aVar.r.remove(this);
        }
        q6a q6aVar2 = this.G;
        this.F = q6aVar2;
        if (q6aVar2 == null) {
            return;
        }
        ArrayList arrayList = q6aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, x6a x6aVar) {
        this.a0 = j;
        this.E = x6aVar;
        h();
        g(false);
        if (x6aVar != null && x6aVar.a != null) {
            nr7 n = nr7.n(this.w);
            int i = x6aVar.a.id;
            if (j == n.getUserConfig().e()) {
                nr7.l0.c(new gr7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        f6a f6aVar = this.P;
        boolean z2 = f6aVar.b;
        j6a j6aVar = this.Q;
        if (z2 != j6aVar.s || !z) {
            ValueAnimator valueAnimator = j6aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                j6aVar.x.cancel();
            }
            j6aVar.s = z2;
            if (!z) {
                j6aVar.r = 1.0f;
                j6aVar.invalidate();
            } else {
                j6aVar.e.set(j6aVar.n);
                j6aVar.f = j6aVar.c.getAlpha();
                j6aVar.h = j6aVar.d.getAlpha();
                j6aVar.r = 0.0f;
                j6aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                j6aVar.x = ofFloat;
                ofFloat.addUpdateListener(new o69(j6aVar, (byte) 23));
                j6aVar.x.addListener(new z89(j6aVar, (byte) 11));
                j6aVar.x.setDuration(250L);
                j6aVar.x.setInterpolator(r53.f);
                j6aVar.x.start();
            }
        }
        boolean z3 = f6aVar.a;
        qd9 qd9Var = j6aVar.w;
        if (z3) {
            q6a q6aVar = this.F;
            if (q6aVar != null && q6aVar.f) {
                i = 2131231928;
            } else {
                i = 2131231923;
            }
        } else {
            i = 2131231926;
        }
        qd9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        q6a q6aVar = this.F;
        if (q6aVar != null) {
            ArrayList arrayList = q6aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        op7.f(i).b(this, op7.y5);
        op7.f(i).b(this, op7.b3);
        setTag(2131296353, new s20(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        q6a q6aVar = this.F;
        if (q6aVar != null) {
            q6aVar.r.remove(this);
        }
        int i = this.w;
        op7.f(i).n(this, op7.y5);
        op7.f(i).n(this, op7.b3);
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
        a6a a6aVar = this.r;
        if (f != a6aVar.getPaddingBottom()) {
            a6aVar.setPadding(0, (int) f, 0, 0);
            a6aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = brb.v0(brb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
