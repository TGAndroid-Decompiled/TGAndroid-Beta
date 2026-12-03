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
public abstract class j9a extends FrameLayout implements otb, zr7 {
    public static final int c0 = 0;
    public p9a E;
    public i9a F;
    public i9a G;
    public rbb H;
    public int I;
    public boolean J;
    public final pb9 K;
    public final gib L;
    public final w8a M;
    public final x8a N;
    public final an9 O;
    public final x8a P;
    public final b9a Q;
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
    public final wp d;
    public byte e;
    public a9a f;
    public final TextView h;
    public int n;
    public final s8a r;
    public final w73 s;
    public final int w;
    public final f9a x;
    public final lg4 y;

    public j9a(gib gibVar, Context context, x8a x8aVar, an9 an9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new x8a();
        this.N = x8aVar;
        this.O = an9Var;
        w73 w73Var = gibVar.E;
        this.s = w73Var;
        this.L = gibVar;
        this.w = gibVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        uub.X(textView, wtb.j5, w73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setPadding(ol.M(21.0f), ol.M(6.0f), ol.M(21.0f), ol.M(8.0f));
        b9a b9aVar = new b9a(this, getContext());
        this.Q = b9aVar;
        s8a s8aVar = new s8a(this, context, w73Var);
        this.r = s8aVar;
        s8aVar.setClipToPadding(false);
        this.K = new pb9(s8aVar, true);
        lg4 lg4Var = new lg4(0, s8aVar);
        this.y = lg4Var;
        s8aVar.setLayoutManager(lg4Var);
        s8aVar.setNestedScrollingEnabled(true);
        f9a f9aVar = new f9a(this);
        this.x = f9aVar;
        s8aVar.setAdapter(f9aVar);
        addView(s8aVar);
        this.d = new wp(s8aVar);
        s8aVar.setOnScrollListener(new lu7(this, (byte) 21));
        s8aVar.setOnItemClickListener(new l0(this, gibVar, (byte) 21));
        s8aVar.setOnItemLongClickListener(new v8a(this, gibVar));
        f9aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = wtb.h5;
        int v0 = wtb.v0(i, w73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, sye.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        uub.h(i, w73Var, view2);
        frameLayout.addView(view2, sye.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(b9aVar);
        frameLayout.addView(textView);
        w8a w8aVar = new w8a(this, getContext(), w73Var);
        this.M = w8aVar;
        w8aVar.setHint(of6.M0(2131745551, null));
        frameLayout.addView(w8aVar, sye.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        i9a i9aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) yg7.s1(i).e0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                i9aVar = null;
            } else {
                i9aVar = (i9a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (i9aVar != null) {
                if (i9aVar.a != i2) {
                    i9aVar.d();
                } else {
                    return;
                }
            }
            i9a i9aVar2 = new i9a(i, j, storyItem);
            i9aVar2.c();
            if (sparseArray == null) {
                zl6 zl6Var = yg7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                zl6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, i9aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        vdb vdbVar;
        pfb pfbVar;
        if (storyView != null) {
            int i = this.w;
            if (yg7.s1(i).O1().M(storyView) || yg7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(storyView.user_id));
            p9a p9aVar = this.E;
            if (p9aVar != null) {
                TL_stories.StoryItem storyItem = p9aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new pfb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                vbb vbbVar = p9aVar.b;
                if (vbbVar != null && (vdbVar = vbbVar.c) != null && (pfbVar = vdbVar.E0) != null) {
                    return pfbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(i9a i9aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        f9a f9aVar = this.x;
        int size = f9aVar.c.size();
        x8a x8aVar = this.P;
        if (TextUtils.isEmpty(x8aVar.c) && !x8aVar.b) {
            h();
        }
        f9aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = i9aVar.i;
            if (i9aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = uh3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == ds7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = yg7.s1(i4).e0.x(xgc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            p9a p9aVar = this.E;
                            p9aVar.b = null;
                            p9aVar.a = storyItem;
                            f(this.a0, p9aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != ds7.b3) {
        } else {
            while (true) {
                s8a s8aVar = this.r;
                if (i3 < s8aVar.getChildCount()) {
                    View childAt = s8aVar.getChildAt(i3);
                    if ((childAt instanceof m89) && (S = RecyclerView.S(childAt)) >= 0) {
                        f9a f9aVar = this.x;
                        if (S < f9aVar.c.size()) {
                            m89 m89Var = (m89) childAt;
                            if (b(((c9a) f9aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            m89Var.a(true, f);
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
        s8a s8aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            s8aVar = this.r;
            if (i2 >= s8aVar.getChildCount()) {
                break;
            }
            View childAt = s8aVar.getChildAt(i2);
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
            paddingTop = s8aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            m9a m9aVar = (m9a) this;
            int intValue = ((Integer) m9aVar.getTag()).intValue();
            q9a q9aVar = m9aVar.d0.e;
            k9a k9aVar = q9aVar.h;
            if (intValue == q9aVar.F.getCurrentItem()) {
                k9aVar.setAlpha(Utilities.i(f / q9aVar.d, 1.0f, 0.0f));
                k9aVar.setTranslationY((-(q9aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-ol.M(6.0f), paddingTop, ol.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != s8aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (s8aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (s8aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                wp wpVar = this.d;
                if (i3 > 0) {
                    wpVar.z((int) (-(s8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    wpVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, ol.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        i9a i9aVar = this.F;
        if (i9aVar != null) {
            i9aVar.r.remove(this);
        }
        i9a i9aVar2 = this.G;
        this.F = i9aVar2;
        if (i9aVar2 == null) {
            return;
        }
        ArrayList arrayList = i9aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, p9a p9aVar) {
        this.a0 = j;
        this.E = p9aVar;
        h();
        g(false);
        if (p9aVar != null && p9aVar.a != null) {
            eu7 n = eu7.n(this.w);
            int i = p9aVar.a.id;
            if (j == n.getUserConfig().e()) {
                eu7.l0.c(new xt7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        x8a x8aVar = this.P;
        boolean z2 = x8aVar.b;
        b9a b9aVar = this.Q;
        if (z2 != b9aVar.s || !z) {
            ValueAnimator valueAnimator = b9aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                b9aVar.x.cancel();
            }
            b9aVar.s = z2;
            if (!z) {
                b9aVar.r = 1.0f;
                b9aVar.invalidate();
            } else {
                b9aVar.e.set(b9aVar.n);
                b9aVar.f = b9aVar.c.getAlpha();
                b9aVar.h = b9aVar.d.getAlpha();
                b9aVar.r = 0.0f;
                b9aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                b9aVar.x = ofFloat;
                ofFloat.addUpdateListener(new o89(b9aVar, (byte) 25));
                b9aVar.x.addListener(new qb9(b9aVar, (byte) 11));
                b9aVar.x.setDuration(250L);
                b9aVar.x.setInterpolator(j63.f);
                b9aVar.x.start();
            }
        }
        boolean z3 = x8aVar.a;
        hg9 hg9Var = b9aVar.w;
        if (z3) {
            i9a i9aVar = this.F;
            if (i9aVar != null && i9aVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        hg9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        i9a i9aVar = this.F;
        if (i9aVar != null) {
            ArrayList arrayList = i9aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        ds7.f(i).b(this, ds7.y5);
        ds7.f(i).b(this, ds7.b3);
        setTag(2131296353, new sy(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        i9a i9aVar = this.F;
        if (i9aVar != null) {
            i9aVar.r.remove(this);
        }
        int i = this.w;
        ds7.f(i).n(this, ds7.y5);
        ds7.f(i).n(this, ds7.b3);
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
        s8a s8aVar = this.r;
        if (f != s8aVar.getPaddingBottom()) {
            s8aVar.setPadding(0, (int) f, 0, 0);
            s8aVar.requestLayout();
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
