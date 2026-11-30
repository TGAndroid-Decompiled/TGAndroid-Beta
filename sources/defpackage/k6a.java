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
public abstract class k6a extends FrameLayout implements hqb, ap7 {
    public static final int c0 = 0;
    public q6a E;
    public j6a F;
    public j6a G;
    public n8b H;
    public int I;
    public boolean J;
    public final q89 K;
    public final cfb L;
    public final x5a M;
    public final y5a N;
    public final ak9 O;
    public final y5a P;
    public final c6a Q;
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
    public b6a f;
    public final TextView h;
    public int n;
    public final t5a r;
    public final g63 s;
    public final int w;
    public final g6a x;
    public final pe4 y;

    public k6a(cfb cfbVar, Context context, y5a y5aVar, ak9 ak9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new y5a();
        this.N = y5aVar;
        this.O = ak9Var;
        g63 g63Var = cfbVar.E;
        this.s = g63Var;
        this.L = cfbVar;
        this.w = cfbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        nrb.X(textView, pqb.j5, g63Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(21.0f), gl.M(6.0f), gl.M(21.0f), gl.M(8.0f));
        c6a c6aVar = new c6a(this, getContext());
        this.Q = c6aVar;
        t5a t5aVar = new t5a(this, context, g63Var);
        this.r = t5aVar;
        t5aVar.setClipToPadding(false);
        this.K = new q89(t5aVar, true);
        pe4 pe4Var = new pe4(0, t5aVar);
        this.y = pe4Var;
        t5aVar.setLayoutManager(pe4Var);
        t5aVar.setNestedScrollingEnabled(true);
        g6a g6aVar = new g6a(this);
        this.x = g6aVar;
        t5aVar.setAdapter(g6aVar);
        addView(t5aVar);
        this.d = new kp(t5aVar);
        t5aVar.setOnScrollListener(new cb8(this, (byte) 20));
        t5aVar.setOnItemClickListener(new l0(this, cfbVar, (byte) 21));
        t5aVar.setOnItemLongClickListener(new w5a(this, cfbVar));
        g6aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = pqb.h5;
        int v0 = pqb.v0(i, g63Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, que.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        nrb.h(i, g63Var, view2);
        frameLayout.addView(view2, que.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(c6aVar);
        frameLayout.addView(textView);
        x5a x5aVar = new x5a(this, getContext(), g63Var);
        this.M = x5aVar;
        x5aVar.setHint(sc6.M0(2131745556, null));
        frameLayout.addView(x5aVar, que.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        j6a j6aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ce7.s1(i).e0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                j6aVar = null;
            } else {
                j6aVar = (j6a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (j6aVar != null) {
                if (j6aVar.a != i2) {
                    j6aVar.d();
                } else {
                    return;
                }
            }
            j6a j6aVar2 = new j6a(i, j, storyItem);
            j6aVar2.c();
            if (sparseArray == null) {
                ej6 ej6Var = ce7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                ej6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, j6aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        rab rabVar;
        mcb mcbVar;
        if (storyView != null) {
            int i = this.w;
            if (ce7.s1(i).O1().M(storyView) || ce7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(storyView.user_id));
            q6a q6aVar = this.E;
            if (q6aVar != null) {
                TL_stories.StoryItem storyItem = q6aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new mcb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                r8b r8bVar = q6aVar.b;
                if (r8bVar != null && (rabVar = r8bVar.c) != null && (mcbVar = rabVar.E0) != null) {
                    return mcbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(j6a j6aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        g6a g6aVar = this.x;
        int size = g6aVar.c.size();
        y5a y5aVar = this.P;
        if (TextUtils.isEmpty(y5aVar.c) && !y5aVar.b) {
            h();
        }
        g6aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = j6aVar.i;
            if (j6aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = fg3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == ep7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ce7.s1(i4).e0.x(pdc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            q6a q6aVar = this.E;
                            q6aVar.b = null;
                            q6aVar.a = storyItem;
                            f(this.a0, q6aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != ep7.c3) {
        } else {
            while (true) {
                t5a t5aVar = this.r;
                if (i3 < t5aVar.getChildCount()) {
                    View childAt = t5aVar.getChildAt(i3);
                    if ((childAt instanceof m59) && (S = RecyclerView.S(childAt)) >= 0) {
                        g6a g6aVar = this.x;
                        if (S < g6aVar.c.size()) {
                            m59 m59Var = (m59) childAt;
                            if (b(((d6a) g6aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            m59Var.a(true, f);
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
        t5a t5aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            t5aVar = this.r;
            if (i2 >= t5aVar.getChildCount()) {
                break;
            }
            View childAt = t5aVar.getChildAt(i2);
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
            paddingTop = t5aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            n6a n6aVar = (n6a) this;
            int intValue = ((Integer) n6aVar.getTag()).intValue();
            r6a r6aVar = n6aVar.d0.e;
            l6a l6aVar = r6aVar.h;
            if (intValue == r6aVar.F.getCurrentItem()) {
                l6aVar.setAlpha(Utilities.i(f / r6aVar.d, 1.0f, 0.0f));
                l6aVar.setTranslationY((-(r6aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-gl.M(6.0f), paddingTop, gl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != t5aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (t5aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (t5aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kp kpVar = this.d;
                if (i3 > 0) {
                    kpVar.z((int) (-(t5aVar.getPaddingTop() - frameLayout.getTranslationY())));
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
            canvas.clipRect(0, gl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            j6aVar.r.remove(this);
        }
        j6a j6aVar2 = this.G;
        this.F = j6aVar2;
        if (j6aVar2 == null) {
            return;
        }
        ArrayList arrayList = j6aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, q6a q6aVar) {
        this.a0 = j;
        this.E = q6aVar;
        h();
        g(false);
        if (q6aVar != null && q6aVar.a != null) {
            dr7 n = dr7.n(this.w);
            int i = q6aVar.a.id;
            if (j == n.getUserConfig().e()) {
                dr7.l0.c(new wq7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        y5a y5aVar = this.P;
        boolean z2 = y5aVar.b;
        c6a c6aVar = this.Q;
        if (z2 != c6aVar.s || !z) {
            ValueAnimator valueAnimator = c6aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                c6aVar.x.cancel();
            }
            c6aVar.s = z2;
            if (!z) {
                c6aVar.r = 1.0f;
                c6aVar.invalidate();
            } else {
                c6aVar.e.set(c6aVar.n);
                c6aVar.f = c6aVar.c.getAlpha();
                c6aVar.h = c6aVar.d.getAlpha();
                c6aVar.r = 0.0f;
                c6aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c6aVar.x = ofFloat;
                ofFloat.addUpdateListener(new k69(c6aVar, (byte) 21));
                c6aVar.x.addListener(new zq9(c6aVar, (byte) 9));
                c6aVar.x.setDuration(250L);
                c6aVar.x.setInterpolator(t43.f);
                c6aVar.x.start();
            }
        }
        boolean z3 = y5aVar.a;
        gd9 gd9Var = c6aVar.w;
        if (z3) {
            j6a j6aVar = this.F;
            if (j6aVar != null && j6aVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        gd9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            ArrayList arrayList = j6aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        ep7.f(i).b(this, ep7.y5);
        ep7.f(i).b(this, ep7.c3);
        setTag(2131296353, new s10(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            j6aVar.r.remove(this);
        }
        int i = this.w;
        ep7.f(i).n(this, ep7.y5);
        ep7.f(i).n(this, ep7.c3);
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
        t5a t5aVar = this.r;
        if (f != t5aVar.getPaddingBottom()) {
            t5aVar.setPadding(0, (int) f, 0, 0);
            t5aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = pqb.v0(pqb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
