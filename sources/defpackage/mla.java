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
public abstract class mla extends FrameLayout implements w6c, r28 {
    public static final int f0 = 0;
    public sla H;
    public lla I;
    public lla J;
    public pob K;
    public int L;
    public boolean M;
    public final zm9 N;
    public final nvb O;
    public final zka P;
    public final ala Q;
    public final yw9 R;
    public final ala S;
    public final ela T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final lr d;
    public long d0;
    public byte e;
    public int e0;
    public dla f;
    public final TextView h;
    public int n;
    public final uka r;
    public final ab3 s;
    public final int w;
    public final ila x;
    public final km4 y;

    public mla(nvb nvbVar, Context context, ala alaVar, yw9 yw9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ala();
        this.Q = alaVar;
        this.R = yw9Var;
        ab3 ab3Var = nvbVar.H;
        this.s = ab3Var;
        this.O = nvbVar;
        this.w = nvbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        f8c.X(textView, d7c.d5, ab3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(21.0f), cn.M(6.0f), cn.M(21.0f), cn.M(8.0f));
        ela elaVar = new ela(this, getContext());
        this.T = elaVar;
        uka ukaVar = new uka(this, context, ab3Var);
        this.r = ukaVar;
        ukaVar.setClipToPadding(false);
        this.N = new zm9(ukaVar, true);
        km4 km4Var = new km4(0, ukaVar);
        this.y = km4Var;
        ukaVar.setLayoutManager(km4Var);
        ukaVar.setNestedScrollingEnabled(true);
        ila ilaVar = new ila(this);
        this.x = ilaVar;
        ukaVar.setAdapter(ilaVar);
        addView(ukaVar);
        this.d = new lr(ukaVar, (byte) 13);
        ukaVar.setOnScrollListener(new wj7(this, (byte) 24));
        ukaVar.setOnItemClickListener(new k0(this, nvbVar, (byte) 21));
        ukaVar.setOnItemLongClickListener(new xka(this, nvbVar));
        ilaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = d7c.b5;
        int u0 = d7c.u0(i, ab3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, eff.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        f8c.h(i, ab3Var, view2);
        frameLayout.addView(view2, eff.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(elaVar);
        frameLayout.addView(textView);
        zka zkaVar = new zka(this, getContext(), ab3Var);
        this.P = zkaVar;
        zkaVar.setHint(uo6.M0(2131745398, null));
        frameLayout.addView(zkaVar, eff.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        lla llaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) cq7.w1(i).j0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                llaVar = null;
            } else {
                llaVar = (lla) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (llaVar != null) {
                if (llaVar.a != i2) {
                    llaVar.d();
                } else {
                    return;
                }
            }
            lla llaVar2 = new lla(i, j, storyItem);
            llaVar2.c();
            if (sparseArray == null) {
                jv6 jv6Var = cq7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                jv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, llaVar2);
        }
    }

    public final void a() {
        if (this.I != null && this.y.M0() > this.x.c.size() - 10) {
            this.I.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        crb crbVar;
        wsb wsbVar;
        if (storyView != null) {
            int i = this.w;
            if (cq7.w1(i).S1().M(storyView) || cq7.w1(i).C0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(storyView.user_id));
            sla slaVar = this.H;
            if (slaVar != null) {
                TL_stories.StoryItem storyItem = slaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new wsb(i, storyItem.privacy);
                    }
                    return this.H.a.parsedPrivacy.b(b2);
                }
                tob tobVar = slaVar.b;
                if (tobVar != null && (crbVar = tobVar.c) != null && (wsbVar = crbVar.E0) != null) {
                    return wsbVar.b(b2);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(lla llaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ila ilaVar = this.x;
        int size = ilaVar.c.size();
        ala alaVar = this.S;
        if (TextUtils.isEmpty(alaVar.c) && !alaVar.b) {
            h();
        }
        ilaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = llaVar.i;
            if (llaVar == this.I && this.L < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.L; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = im3.n(tL_storyReactionPublicRepost.peer_id);
                        arrayList2.add(storyItem);
                    }
                }
                this.L = arrayList.size();
                if (!arrayList2.isEmpty()) {
                    this.K.F(arrayList2);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        float f;
        int i3 = 0;
        if (i == v28.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = cq7.w1(i4).j0.x(yuc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            sla slaVar = this.H;
                            slaVar.b = null;
                            slaVar.a = storyItem;
                            f(this.d0, slaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != v28.d3) {
        } else {
            while (true) {
                uka ukaVar = this.r;
                if (i3 < ukaVar.getChildCount()) {
                    View childAt = ukaVar.getChildAt(i3);
                    if ((childAt instanceof yj9) && (U = RecyclerView.U(childAt)) >= 0) {
                        ila ilaVar = this.x;
                        if (U < ilaVar.c.size()) {
                            yj9 yj9Var = (yj9) childAt;
                            if (b(((fla) ilaVar.c.get(U)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            yj9Var.a(true, f);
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
        uka ukaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            ukaVar = this.r;
            if (i2 >= ukaVar.getChildCount()) {
                break;
            }
            View childAt = ukaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = ukaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            pla plaVar = (pla) this;
            int intValue = ((Integer) plaVar.getTag()).intValue();
            tla tlaVar = plaVar.g0.e;
            nla nlaVar = tlaVar.h;
            if (intValue == tlaVar.I.getCurrentItem()) {
                nlaVar.setAlpha(Utilities.i(f / tlaVar.d, 1.0f, 0.0f));
                nlaVar.setTranslationY((-(tlaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-cn.M(6.0f), paddingTop, cn.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != ukaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (ukaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (ukaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                lr lrVar = this.d;
                if (i3 > 0) {
                    lrVar.z((int) (-(ukaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    lrVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, cn.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        lla llaVar = this.I;
        if (llaVar != null) {
            llaVar.r.remove(this);
        }
        lla llaVar2 = this.J;
        this.I = llaVar2;
        if (llaVar2 == null) {
            return;
        }
        ArrayList arrayList = llaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, sla slaVar) {
        this.d0 = j;
        this.H = slaVar;
        h();
        g(false);
        if (slaVar != null && slaVar.a != null) {
            t48 n = t48.n(this.w);
            int i = slaVar.a.id;
            if (j == n.getUserConfig().e()) {
                t48.o0.b(new n48(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        ala alaVar = this.S;
        boolean z2 = alaVar.b;
        ela elaVar = this.T;
        if (z2 != elaVar.s || !z) {
            ValueAnimator valueAnimator = elaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                elaVar.x.cancel();
            }
            elaVar.s = z2;
            if (!z) {
                elaVar.r = 1.0f;
                elaVar.invalidate();
            } else {
                elaVar.e.set(elaVar.n);
                elaVar.f = elaVar.c.getAlpha();
                elaVar.h = elaVar.d.getAlpha();
                elaVar.r = 0.0f;
                elaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                elaVar.x = ofFloat;
                ofFloat.addUpdateListener(new nfa(elaVar, (byte) 5));
                elaVar.x.addListener(new k49(elaVar, (byte) 20));
                elaVar.x.setDuration(250L);
                elaVar.x.setInterpolator(k93.f);
                elaVar.x.start();
            }
        }
        boolean z3 = alaVar.a;
        pr9 pr9Var = elaVar.w;
        if (z3) {
            lla llaVar = this.I;
            if (llaVar != null && llaVar.f) {
                i = 2131231936;
            } else {
                i = 2131231931;
            }
        } else {
            i = 2131231934;
        }
        pr9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mla.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        lla llaVar = this.I;
        if (llaVar != null) {
            ArrayList arrayList = llaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        v28.f(i).b(this, v28.E5);
        v28.f(i).b(this, v28.d3);
        setTag(2131296353, new k00(this, (byte) 20));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        lla llaVar = this.I;
        if (llaVar != null) {
            llaVar.r.remove(this);
        }
        int i = this.w;
        v28.f(i).n(this, v28.E5);
        v28.f(i).n(this, v28.d3);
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
        uka ukaVar = this.r;
        if (f != ukaVar.getPaddingBottom()) {
            ukaVar.setPadding(0, (int) f, 0, 0);
            ukaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = d7c.u0(d7c.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.e0) {
                this.e0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
