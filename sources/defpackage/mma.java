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
public abstract class mma extends FrameLayout implements e8c, f38 {
    public static final int f0 = 0;
    public sma H;
    public lma I;
    public lma J;
    public opb K;
    public int L;
    public boolean M;
    public final zn9 N;
    public final lwb O;
    public final zla P;
    public final ama Q;
    public final fz9 R;
    public final ama S;
    public final ema T;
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
    public dma f;
    public final TextView h;
    public int n;
    public final vla r;
    public final cb3 s;
    public final int w;
    public final ima x;
    public final mm4 y;

    public mma(lwb lwbVar, Context context, ama amaVar, fz9 fz9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ama();
        this.Q = amaVar;
        this.R = fz9Var;
        cb3 cb3Var = lwbVar.H;
        this.s = cb3Var;
        this.O = lwbVar;
        this.w = lwbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        n9c.X(textView, l8c.d5, cb3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(21.0f), cn.M(6.0f), cn.M(21.0f), cn.M(8.0f));
        ema emaVar = new ema(this, getContext());
        this.T = emaVar;
        vla vlaVar = new vla(this, context, cb3Var);
        this.r = vlaVar;
        vlaVar.setClipToPadding(false);
        this.N = new zn9(vlaVar, true);
        mm4 mm4Var = new mm4(0, vlaVar);
        this.y = mm4Var;
        vlaVar.setLayoutManager(mm4Var);
        vlaVar.setNestedScrollingEnabled(true);
        ima imaVar = new ima(this);
        this.x = imaVar;
        vlaVar.setAdapter(imaVar);
        addView(vlaVar);
        this.d = new lr(vlaVar, (byte) 13);
        vlaVar.setOnScrollListener(new lk7(this, (byte) 24));
        vlaVar.setOnItemClickListener(new k0(this, lwbVar, (byte) 21));
        vlaVar.setOnItemLongClickListener(new yla(this, lwbVar));
        imaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = l8c.b5;
        int u0 = l8c.u0(i, cb3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, mgf.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        n9c.h(i, cb3Var, view2);
        frameLayout.addView(view2, mgf.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(emaVar);
        frameLayout.addView(textView);
        zla zlaVar = new zla(this, getContext(), cb3Var);
        this.P = zlaVar;
        zlaVar.setHint(xo6.M0(2131745395, null));
        frameLayout.addView(zlaVar, mgf.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        lma lmaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) pq7.v1(i).j0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                lmaVar = null;
            } else {
                lmaVar = (lma) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (lmaVar != null) {
                if (lmaVar.a != i2) {
                    lmaVar.d();
                } else {
                    return;
                }
            }
            lma lmaVar2 = new lma(i, j, storyItem);
            lmaVar2.c();
            if (sparseArray == null) {
                mv6 mv6Var = pq7.v1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                mv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, lmaVar2);
        }
    }

    public final void a() {
        if (this.I != null && this.y.M0() > this.x.c.size() - 10) {
            this.I.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        bsb bsbVar;
        utb utbVar;
        if (storyView != null) {
            int i = this.w;
            if (pq7.v1(i).R1().M(storyView) || pq7.v1(i).C0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(storyView.user_id));
            sma smaVar = this.H;
            if (smaVar != null) {
                TL_stories.StoryItem storyItem = smaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new utb(i, storyItem.privacy);
                    }
                    return this.H.a.parsedPrivacy.b(a2);
                }
                tpb tpbVar = smaVar.b;
                if (tpbVar != null && (bsbVar = tpbVar.c) != null && (utbVar = bsbVar.E0) != null) {
                    return utbVar.b(a2);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(lma lmaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ima imaVar = this.x;
        int size = imaVar.c.size();
        ama amaVar = this.S;
        if (TextUtils.isEmpty(amaVar.c) && !amaVar.b) {
            h();
        }
        imaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = lmaVar.i;
            if (lmaVar == this.I && this.L < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.L; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = km3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == j38.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = pq7.v1(i4).j0.x(hwc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            sma smaVar = this.H;
                            smaVar.b = null;
                            smaVar.a = storyItem;
                            f(this.d0, smaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != j38.d3) {
        } else {
            while (true) {
                vla vlaVar = this.r;
                if (i3 < vlaVar.getChildCount()) {
                    View childAt = vlaVar.getChildAt(i3);
                    if ((childAt instanceof zk9) && (U = RecyclerView.U(childAt)) >= 0) {
                        ima imaVar = this.x;
                        if (U < imaVar.c.size()) {
                            zk9 zk9Var = (zk9) childAt;
                            if (b(((fma) imaVar.c.get(U)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            zk9Var.a(true, f);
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
        vla vlaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            vlaVar = this.r;
            if (i2 >= vlaVar.getChildCount()) {
                break;
            }
            View childAt = vlaVar.getChildAt(i2);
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
            paddingTop = vlaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            pma pmaVar = (pma) this;
            int intValue = ((Integer) pmaVar.getTag()).intValue();
            tma tmaVar = pmaVar.g0.e;
            nma nmaVar = tmaVar.h;
            if (intValue == tmaVar.I.getCurrentItem()) {
                nmaVar.setAlpha(Utilities.i(f / tmaVar.d, 1.0f, 0.0f));
                nmaVar.setTranslationY((-(tmaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-cn.M(6.0f), paddingTop, cn.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != vlaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (vlaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (vlaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                lr lrVar = this.d;
                if (i3 > 0) {
                    lrVar.z((int) (-(vlaVar.getPaddingTop() - frameLayout.getTranslationY())));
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
        lma lmaVar = this.I;
        if (lmaVar != null) {
            lmaVar.r.remove(this);
        }
        lma lmaVar2 = this.J;
        this.I = lmaVar2;
        if (lmaVar2 == null) {
            return;
        }
        ArrayList arrayList = lmaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, sma smaVar) {
        this.d0 = j;
        this.H = smaVar;
        h();
        g(false);
        if (smaVar != null && smaVar.a != null) {
            h58 n = h58.n(this.w);
            int i = smaVar.a.id;
            if (j == n.getUserConfig().e()) {
                h58.o0.b(new b58(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        ama amaVar = this.S;
        boolean z2 = amaVar.b;
        ema emaVar = this.T;
        if (z2 != emaVar.s || !z) {
            ValueAnimator valueAnimator = emaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                emaVar.x.cancel();
            }
            emaVar.s = z2;
            if (!z) {
                emaVar.r = 1.0f;
                emaVar.invalidate();
            } else {
                emaVar.e.set(emaVar.n);
                emaVar.f = emaVar.c.getAlpha();
                emaVar.h = emaVar.d.getAlpha();
                emaVar.r = 0.0f;
                emaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                emaVar.x = ofFloat;
                ofFloat.addUpdateListener(new mia(emaVar, (byte) 4));
                emaVar.x.addListener(new j59(emaVar, (byte) 20));
                emaVar.x.setDuration(250L);
                emaVar.x.setInterpolator(m93.f);
                emaVar.x.start();
            }
        }
        boolean z3 = amaVar.a;
        ps9 ps9Var = emaVar.w;
        if (z3) {
            lma lmaVar = this.I;
            if (lmaVar != null && lmaVar.f) {
                i = 2131231936;
            } else {
                i = 2131231931;
            }
        } else {
            i = 2131231934;
        }
        ps9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mma.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        lma lmaVar = this.I;
        if (lmaVar != null) {
            ArrayList arrayList = lmaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        j38.f(i).b(this, j38.E5);
        j38.f(i).b(this, j38.d3);
        setTag(2131296353, new k00(this, (byte) 20));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        lma lmaVar = this.I;
        if (lmaVar != null) {
            lmaVar.r.remove(this);
        }
        int i = this.w;
        j38.f(i).n(this, j38.E5);
        j38.f(i).n(this, j38.d3);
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
        vla vlaVar = this.r;
        if (f != vlaVar.getPaddingBottom()) {
            vlaVar.setPadding(0, (int) f, 0, 0);
            vlaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = l8c.u0(l8c.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.e0) {
                this.e0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
