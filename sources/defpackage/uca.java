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
public abstract class uca extends FrameLayout implements oxb, kv7 {
    public static final int c0 = 0;
    public ada E;
    public tca F;
    public tca G;
    public tfb H;
    public int I;
    public boolean J;
    public final ef9 K;
    public final gmb L;
    public final hca M;
    public final ica N;
    public final kq9 O;
    public final ica P;
    public final mca Q;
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
    public lca f;
    public final TextView h;
    public int n;
    public final dca r;
    public final s83 s;
    public final int w;
    public final qca x;
    public final qh4 y;

    public uca(gmb gmbVar, Context context, ica icaVar, kq9 kq9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new ica();
        this.N = icaVar;
        this.O = kq9Var;
        s83 s83Var = gmbVar.E;
        this.s = s83Var;
        this.L = gmbVar;
        this.w = gmbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        xyb.X(textView, vxb.d5, s83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        mca mcaVar = new mca(this, getContext());
        this.Q = mcaVar;
        dca dcaVar = new dca(this, context, s83Var);
        this.r = dcaVar;
        dcaVar.setClipToPadding(false);
        this.K = new ef9(dcaVar, true);
        qh4 qh4Var = new qh4(0, dcaVar);
        this.y = qh4Var;
        dcaVar.setLayoutManager(qh4Var);
        dcaVar.setNestedScrollingEnabled(true);
        qca qcaVar = new qca(this);
        this.x = qcaVar;
        dcaVar.setAdapter(qcaVar);
        addView(dcaVar);
        this.d = new kq(dcaVar);
        dcaVar.setOnScrollListener(new wo7(this, (byte) 23));
        dcaVar.setOnItemClickListener(new l0(this, gmbVar, (byte) 21));
        dcaVar.setOnItemLongClickListener(new gca(this, gmbVar));
        qcaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = vxb.b5;
        int u0 = vxb.u0(i, s83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, x2f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        xyb.h(i, s83Var, view2);
        frameLayout.addView(view2, x2f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(mcaVar);
        frameLayout.addView(textView);
        hca hcaVar = new hca(this, getContext(), s83Var);
        this.M = hcaVar;
        hcaVar.setHint(fi6.M0(2131745476, null));
        frameLayout.addView(hcaVar, x2f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        tca tcaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ij7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                tcaVar = null;
            } else {
                tcaVar = (tca) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (tcaVar != null) {
                if (tcaVar.a != i2) {
                    tcaVar.d();
                } else {
                    return;
                }
            }
            tca tcaVar2 = new tca(i, j, storyItem);
            tcaVar2.c();
            if (sparseArray == null) {
                ro6 ro6Var = ij7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                ro6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, tcaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        whb whbVar;
        pjb pjbVar;
        if (storyView != null) {
            int i = this.w;
            if (ij7.s1(i).O1().M(storyView) || ij7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(storyView.user_id));
            ada adaVar = this.E;
            if (adaVar != null) {
                TL_stories.StoryItem storyItem = adaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new pjb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                xfb xfbVar = adaVar.b;
                if (xfbVar != null && (whbVar = xfbVar.c) != null && (pjbVar = whbVar.E0) != null) {
                    return pjbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(tca tcaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        qca qcaVar = this.x;
        int size = qcaVar.c.size();
        ica icaVar = this.P;
        if (TextUtils.isEmpty(icaVar.c) && !icaVar.b) {
            h();
        }
        qcaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = tcaVar.i;
            if (tcaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = ri3.n(tL_storyReactionPublicRepost.peer_id);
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
        int T;
        float f;
        int i3 = 0;
        if (i == ov7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ij7.s1(i4).g0.x(wkc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            ada adaVar = this.E;
                            adaVar.b = null;
                            adaVar.a = storyItem;
                            f(this.a0, adaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != ov7.d3) {
        } else {
            while (true) {
                dca dcaVar = this.r;
                if (i3 < dcaVar.getChildCount()) {
                    View childAt = dcaVar.getChildAt(i3);
                    if ((childAt instanceof cc9) && (T = RecyclerView.T(childAt)) >= 0) {
                        qca qcaVar = this.x;
                        if (T < qcaVar.c.size()) {
                            cc9 cc9Var = (cc9) childAt;
                            if (b(((nca) qcaVar.c.get(T)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            cc9Var.a(true, f);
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
        dca dcaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            dcaVar = this.r;
            if (i2 >= dcaVar.getChildCount()) {
                break;
            }
            View childAt = dcaVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U < i || i == -1) {
                view = childAt;
                i = U;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = dcaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            xca xcaVar = (xca) this;
            int intValue = ((Integer) xcaVar.getTag()).intValue();
            bda bdaVar = xcaVar.d0.e;
            vca vcaVar = bdaVar.h;
            if (intValue == bdaVar.F.getCurrentItem()) {
                vcaVar.setAlpha(Utilities.i(f / bdaVar.d, 1.0f, 0.0f));
                vcaVar.setTranslationY((-(bdaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), paddingTop, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != dcaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (dcaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (dcaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kq kqVar = this.d;
                if (i3 > 0) {
                    kqVar.y((int) (-(dcaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.y((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, bm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        tca tcaVar = this.F;
        if (tcaVar != null) {
            tcaVar.r.remove(this);
        }
        tca tcaVar2 = this.G;
        this.F = tcaVar2;
        if (tcaVar2 == null) {
            return;
        }
        ArrayList arrayList = tcaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, ada adaVar) {
        this.a0 = j;
        this.E = adaVar;
        h();
        g(false);
        if (adaVar != null && adaVar.a != null) {
            mx7 n = mx7.n(this.w);
            int i = adaVar.a.id;
            if (j == n.getUserConfig().e()) {
                mx7.l0.b(new gx7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        ica icaVar = this.P;
        boolean z2 = icaVar.b;
        mca mcaVar = this.Q;
        if (z2 != mcaVar.s || !z) {
            ValueAnimator valueAnimator = mcaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                mcaVar.x.cancel();
            }
            mcaVar.s = z2;
            if (!z) {
                mcaVar.r = 1.0f;
                mcaVar.invalidate();
            } else {
                mcaVar.e.set(mcaVar.n);
                mcaVar.f = mcaVar.c.getAlpha();
                mcaVar.h = mcaVar.d.getAlpha();
                mcaVar.r = 0.0f;
                mcaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mcaVar.x = ofFloat;
                ofFloat.addUpdateListener(new aaa(mcaVar, (byte) 2));
                mcaVar.x.addListener(new w09(mcaVar, (byte) 18));
                mcaVar.x.setDuration(250L);
                mcaVar.x.setInterpolator(f73.f);
                mcaVar.x.start();
            }
        }
        boolean z3 = icaVar.a;
        uj9 uj9Var = mcaVar.w;
        if (z3) {
            tca tcaVar = this.F;
            if (tcaVar != null && tcaVar.f) {
                i = 2131231931;
            } else {
                i = 2131231926;
            }
        } else {
            i = 2131231929;
        }
        uj9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uca.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        tca tcaVar = this.F;
        if (tcaVar != null) {
            ArrayList arrayList = tcaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        ov7.f(i).b(this, ov7.A5);
        ov7.f(i).b(this, ov7.d3);
        setTag(2131296353, new dz(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        tca tcaVar = this.F;
        if (tcaVar != null) {
            tcaVar.r.remove(this);
        }
        int i = this.w;
        ov7.f(i).n(this, ov7.A5);
        ov7.f(i).n(this, ov7.d3);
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
        dca dcaVar = this.r;
        if (f != dcaVar.getPaddingBottom()) {
            dcaVar.setPadding(0, (int) f, 0, 0);
            dcaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = vxb.u0(vxb.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.b0) {
                this.b0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
