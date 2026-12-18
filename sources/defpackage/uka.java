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
public abstract class uka extends FrameLayout implements c6c, r18 {
    public static final int f0 = 0;
    public ala H;
    public tka I;
    public tka J;
    public qnb K;
    public int L;
    public boolean M;
    public final fm9 N;
    public final kub O;
    public final hka P;
    public final ika Q;
    public final nx9 R;
    public final ika S;
    public final mka T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final lq d;
    public long d0;
    public byte e;
    public int e0;
    public lka f;
    public final TextView h;
    public int n;
    public final cka r;
    public final y93 s;
    public final int w;
    public final qka x;
    public final il4 y;

    public uka(kub kubVar, Context context, ika ikaVar, nx9 nx9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ika();
        this.Q = ikaVar;
        this.R = nx9Var;
        y93 y93Var = kubVar.H;
        this.s = y93Var;
        this.O = kubVar;
        this.w = kubVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        m7c.X(textView, j6c.d5, y93Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setPadding(cm.M(21.0f), cm.M(6.0f), cm.M(21.0f), cm.M(8.0f));
        mka mkaVar = new mka(this, getContext());
        this.T = mkaVar;
        cka ckaVar = new cka(this, context, y93Var);
        this.r = ckaVar;
        ckaVar.setClipToPadding(false);
        this.N = new fm9(ckaVar, true);
        il4 il4Var = new il4(0, ckaVar);
        this.y = il4Var;
        ckaVar.setLayoutManager(il4Var);
        ckaVar.setNestedScrollingEnabled(true);
        qka qkaVar = new qka(this);
        this.x = qkaVar;
        ckaVar.setAdapter(qkaVar);
        addView(ckaVar);
        this.d = new lq(ckaVar, (byte) 13);
        ckaVar.setOnScrollListener(new xu7(this, (byte) 23));
        ckaVar.setOnItemClickListener(new k0(this, kubVar, (byte) 21));
        ckaVar.setOnItemLongClickListener(new fka(this, kubVar));
        qkaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = j6c.b5;
        int u0 = j6c.u0(i, y93Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, zdf.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        m7c.h(i, y93Var, view2);
        frameLayout.addView(view2, zdf.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(mkaVar);
        frameLayout.addView(textView);
        hka hkaVar = new hka(this, getContext(), y93Var);
        this.P = hkaVar;
        hkaVar.setHint(on6.M0(2131745440, null));
        frameLayout.addView(hkaVar, zdf.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        tka tkaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ep7.s1(i).j0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                tkaVar = null;
            } else {
                tkaVar = (tka) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (tkaVar != null) {
                if (tkaVar.a != i2) {
                    tkaVar.d();
                } else {
                    return;
                }
            }
            tka tkaVar2 = new tka(i, j, storyItem);
            tkaVar2.c();
            if (sparseArray == null) {
                cu6 cu6Var = ep7.s1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                cu6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, tkaVar2);
        }
    }

    public final void a() {
        if (this.I != null && this.y.M0() > this.x.c.size() - 10) {
            this.I.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        aqb aqbVar;
        srb srbVar;
        if (storyView != null) {
            int i = this.w;
            if (ep7.s1(i).O1().M(storyView) || ep7.s1(i).C0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(storyView.user_id));
            ala alaVar = this.H;
            if (alaVar != null) {
                TL_stories.StoryItem storyItem = alaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new srb(i, storyItem.privacy);
                    }
                    return this.H.a.parsedPrivacy.b(X1);
                }
                unb unbVar = alaVar.b;
                if (unbVar != null && (aqbVar = unbVar.c) != null && (srbVar = aqbVar.E0) != null) {
                    return srbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(tka tkaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        qka qkaVar = this.x;
        int size = qkaVar.c.size();
        ika ikaVar = this.S;
        if (TextUtils.isEmpty(ikaVar.c) && !ikaVar.b) {
            h();
        }
        qkaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = tkaVar.i;
            if (tkaVar == this.I && this.L < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.L; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = gl3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == v18.A5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ep7.s1(i4).j0.x(ztc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            ala alaVar = this.H;
                            alaVar.b = null;
                            alaVar.a = storyItem;
                            f(this.d0, alaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != v18.d3) {
        } else {
            while (true) {
                cka ckaVar = this.r;
                if (i3 < ckaVar.getChildCount()) {
                    View childAt = ckaVar.getChildAt(i3);
                    if ((childAt instanceof ej9) && (U = RecyclerView.U(childAt)) >= 0) {
                        qka qkaVar = this.x;
                        if (U < qkaVar.c.size()) {
                            ej9 ej9Var = (ej9) childAt;
                            if (b(((nka) qkaVar.c.get(U)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            ej9Var.a(true, f);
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
        cka ckaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            ckaVar = this.r;
            if (i2 >= ckaVar.getChildCount()) {
                break;
            }
            View childAt = ckaVar.getChildAt(i2);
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
            paddingTop = ckaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            xka xkaVar = (xka) this;
            int intValue = ((Integer) xkaVar.getTag()).intValue();
            bla blaVar = xkaVar.g0.e;
            vka vkaVar = blaVar.h;
            if (intValue == blaVar.I.getCurrentItem()) {
                vkaVar.setAlpha(Utilities.i(f / blaVar.d, 1.0f, 0.0f));
                vkaVar.setTranslationY((-(blaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-cm.M(6.0f), paddingTop, cm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != ckaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (ckaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (ckaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                lq lqVar = this.d;
                if (i3 > 0) {
                    lqVar.z((int) (-(ckaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    lqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, cm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        tka tkaVar = this.I;
        if (tkaVar != null) {
            tkaVar.r.remove(this);
        }
        tka tkaVar2 = this.J;
        this.I = tkaVar2;
        if (tkaVar2 == null) {
            return;
        }
        ArrayList arrayList = tkaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, ala alaVar) {
        this.d0 = j;
        this.H = alaVar;
        h();
        g(false);
        if (alaVar != null && alaVar.a != null) {
            t38 n = t38.n(this.w);
            int i = alaVar.a.id;
            if (j == n.getUserConfig().e()) {
                t38.o0.b(new n38(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        ika ikaVar = this.S;
        boolean z2 = ikaVar.b;
        mka mkaVar = this.T;
        if (z2 != mkaVar.s || !z) {
            ValueAnimator valueAnimator = mkaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                mkaVar.x.cancel();
            }
            mkaVar.s = z2;
            if (!z) {
                mkaVar.r = 1.0f;
                mkaVar.invalidate();
            } else {
                mkaVar.e.set(mkaVar.n);
                mkaVar.f = mkaVar.c.getAlpha();
                mkaVar.h = mkaVar.d.getAlpha();
                mkaVar.r = 0.0f;
                mkaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mkaVar.x = ofFloat;
                ofFloat.addUpdateListener(new vha(mkaVar, (byte) 3));
                mkaVar.x.addListener(new t79(mkaVar, (byte) 18));
                mkaVar.x.setDuration(250L);
                mkaVar.x.setInterpolator(i83.f);
                mkaVar.x.start();
            }
        }
        boolean z3 = ikaVar.a;
        xq9 xq9Var = mkaVar.w;
        if (z3) {
            tka tkaVar = this.I;
            if (tkaVar != null && tkaVar.f) {
                i = 2131231935;
            } else {
                i = 2131231930;
            }
        } else {
            i = 2131231933;
        }
        xq9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uka.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        tka tkaVar = this.I;
        if (tkaVar != null) {
            ArrayList arrayList = tkaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        v18.f(i).b(this, v18.A5);
        v18.f(i).b(this, v18.d3);
        setTag(2131296353, new iz(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        tka tkaVar = this.I;
        if (tkaVar != null) {
            tkaVar.r.remove(this);
        }
        int i = this.w;
        v18.f(i).n(this, v18.A5);
        v18.f(i).n(this, v18.d3);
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
        cka ckaVar = this.r;
        if (f != ckaVar.getPaddingBottom()) {
            ckaVar.setPadding(0, (int) f, 0, 0);
            ckaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = j6c.u0(j6c.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.e0) {
                this.e0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
