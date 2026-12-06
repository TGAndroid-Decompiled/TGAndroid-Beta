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
public abstract class cba extends FrameLayout implements kvb, ut7 {
    public static final int c0 = 0;
    public jba E;
    public bba F;
    public bba G;
    public qdb H;
    public int I;
    public boolean J;
    public final gd9 K;
    public final dkb L;
    public final paa M;
    public final qaa N;
    public final ax9 O;
    public final qaa P;
    public final uaa Q;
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
    public final cq d;
    public byte e;
    public taa f;
    public final TextView h;
    public int n;
    public final laa r;
    public final b83 s;
    public final int w;
    public final yaa x;
    public final ah4 y;

    public cba(dkb dkbVar, Context context, qaa qaaVar, ax9 ax9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new qaa();
        this.N = qaaVar;
        this.O = ax9Var;
        b83 b83Var = dkbVar.E;
        this.s = b83Var;
        this.L = dkbVar;
        this.w = dkbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        qwb.X(textView, svb.j5, b83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setPadding(ul.M(21.0f), ul.M(6.0f), ul.M(21.0f), ul.M(8.0f));
        uaa uaaVar = new uaa(this, getContext());
        this.Q = uaaVar;
        laa laaVar = new laa(this, context, b83Var);
        this.r = laaVar;
        laaVar.setClipToPadding(false);
        this.K = new gd9(laaVar, true);
        ah4 ah4Var = new ah4(0, laaVar);
        this.y = ah4Var;
        laaVar.setLayoutManager(ah4Var);
        laaVar.setNestedScrollingEnabled(true);
        yaa yaaVar = new yaa(this);
        this.x = yaaVar;
        laaVar.setAdapter(yaaVar);
        addView(laaVar);
        this.d = new cq(laaVar);
        laaVar.setOnScrollListener(new wr7(this, (byte) 22));
        laaVar.setOnItemClickListener(new l0(this, dkbVar, (byte) 21));
        laaVar.setOnItemLongClickListener(new oaa(this, dkbVar));
        yaaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = svb.h5;
        int w0 = svb.w0(i, b83Var);
        this.b0 = w0;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        frameLayout.addView(view, n0f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        qwb.h(i, b83Var, view2);
        frameLayout.addView(view2, n0f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(uaaVar);
        frameLayout.addView(textView);
        paa paaVar = new paa(this, getContext(), b83Var);
        this.M = paaVar;
        paaVar.setHint(fg6.M0(2131745509, null));
        frameLayout.addView(paaVar, n0f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        bba bbaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) qh7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                bbaVar = null;
            } else {
                bbaVar = (bba) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (bbaVar != null) {
                if (bbaVar.a != i2) {
                    bbaVar.d();
                } else {
                    return;
                }
            }
            bba bbaVar2 = new bba(i, j, storyItem);
            bbaVar2.c();
            if (sparseArray == null) {
                qm6 qm6Var = qh7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                qm6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, bbaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        ufb ufbVar;
        mhb mhbVar;
        if (storyView != null) {
            int i = this.w;
            if (qh7.s1(i).O1().M(storyView) || qh7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(storyView.user_id));
            jba jbaVar = this.E;
            if (jbaVar != null) {
                TL_stories.StoryItem storyItem = jbaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new mhb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                udb udbVar = jbaVar.b;
                if (udbVar != null && (ufbVar = udbVar.c) != null && (mhbVar = ufbVar.E0) != null) {
                    return mhbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(bba bbaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        yaa yaaVar = this.x;
        int size = yaaVar.c.size();
        qaa qaaVar = this.P;
        if (TextUtils.isEmpty(qaaVar.c) && !qaaVar.b) {
            h();
        }
        yaaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = bbaVar.i;
            if (bbaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = ai3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == yt7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = qh7.s1(i4).g0.x(uic.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            jba jbaVar = this.E;
                            jbaVar.b = null;
                            jbaVar.a = storyItem;
                            f(this.a0, jbaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != yt7.d3) {
        } else {
            while (true) {
                laa laaVar = this.r;
                if (i3 < laaVar.getChildCount()) {
                    View childAt = laaVar.getChildAt(i3);
                    if ((childAt instanceof fa9) && (S = RecyclerView.S(childAt)) >= 0) {
                        yaa yaaVar = this.x;
                        if (S < yaaVar.c.size()) {
                            fa9 fa9Var = (fa9) childAt;
                            if (b(((vaa) yaaVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            fa9Var.a(true, f);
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
        laa laaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            laaVar = this.r;
            if (i2 >= laaVar.getChildCount()) {
                break;
            }
            View childAt = laaVar.getChildAt(i2);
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
            paddingTop = laaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            gba gbaVar = (gba) this;
            int intValue = ((Integer) gbaVar.getTag()).intValue();
            kba kbaVar = gbaVar.d0.e;
            eba ebaVar = kbaVar.h;
            if (intValue == kbaVar.F.getCurrentItem()) {
                ebaVar.setAlpha(Utilities.i(f / kbaVar.d, 1.0f, 0.0f));
                ebaVar.setTranslationY((-(kbaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-ul.M(6.0f), paddingTop, ul.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != laaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (laaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (laaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                cq cqVar = this.d;
                if (i3 > 0) {
                    cqVar.z((int) (-(laaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    cqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, ul.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        bba bbaVar = this.F;
        if (bbaVar != null) {
            bbaVar.r.remove(this);
        }
        bba bbaVar2 = this.G;
        this.F = bbaVar2;
        if (bbaVar2 == null) {
            return;
        }
        ArrayList arrayList = bbaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, jba jbaVar) {
        this.a0 = j;
        this.E = jbaVar;
        h();
        g(false);
        if (jbaVar != null && jbaVar.a != null) {
            xv7 n = xv7.n(this.w);
            int i = jbaVar.a.id;
            if (j == n.getUserConfig().e()) {
                xv7.l0.b(new qv7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        qaa qaaVar = this.P;
        boolean z2 = qaaVar.b;
        uaa uaaVar = this.Q;
        if (z2 != uaaVar.s || !z) {
            ValueAnimator valueAnimator = uaaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                uaaVar.x.cancel();
            }
            uaaVar.s = z2;
            if (!z) {
                uaaVar.r = 1.0f;
                uaaVar.invalidate();
            } else {
                uaaVar.e.set(uaaVar.n);
                uaaVar.f = uaaVar.c.getAlpha();
                uaaVar.h = uaaVar.d.getAlpha();
                uaaVar.r = 0.0f;
                uaaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                uaaVar.x = ofFloat;
                ofFloat.addUpdateListener(new n49(uaaVar, (byte) 29));
                uaaVar.x.addListener(new g59(uaaVar, (byte) 15));
                uaaVar.x.setDuration(250L);
                uaaVar.x.setInterpolator(n63.f);
                uaaVar.x.start();
            }
        }
        boolean z3 = qaaVar.a;
        yh9 yh9Var = uaaVar.w;
        if (z3) {
            bba bbaVar = this.F;
            if (bbaVar != null && bbaVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        yh9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cba.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        bba bbaVar = this.F;
        if (bbaVar != null) {
            ArrayList arrayList = bbaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        yt7.f(i).b(this, yt7.A5);
        yt7.f(i).b(this, yt7.d3);
        setTag(2131296353, new yy(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        bba bbaVar = this.F;
        if (bbaVar != null) {
            bbaVar.r.remove(this);
        }
        int i = this.w;
        yt7.f(i).n(this, yt7.A5);
        yt7.f(i).n(this, yt7.d3);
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
        laa laaVar = this.r;
        if (f != laaVar.getPaddingBottom()) {
            laaVar.setPadding(0, (int) f, 0, 0);
            laaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = svb.w0(svb.h5, this.s);
            View view = this.a;
            if (view != null && w0 != this.b0) {
                this.b0 = w0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
