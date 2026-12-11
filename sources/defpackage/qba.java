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
public abstract class qba extends FrameLayout implements bwb, nu7 {
    public static final int c0 = 0;
    public wba E;
    public pba F;
    public pba G;
    public heb H;
    public int I;
    public boolean J;
    public final ce9 K;
    public final ukb L;
    public final dba M;
    public final eba N;
    public final ox9 O;
    public final eba P;
    public final iba Q;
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
    public final jq d;
    public byte e;
    public hba f;
    public final TextView h;
    public int n;
    public final zaa r;
    public final e83 s;
    public final int w;
    public final mba x;
    public final dh4 y;

    public qba(ukb ukbVar, Context context, eba ebaVar, ox9 ox9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new eba();
        this.N = ebaVar;
        this.O = ox9Var;
        e83 e83Var = ukbVar.E;
        this.s = e83Var;
        this.L = ukbVar;
        this.w = ukbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        hxb.X(textView, jwb.j5, e83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setPadding(am.M(21.0f), am.M(6.0f), am.M(21.0f), am.M(8.0f));
        iba ibaVar = new iba(this, getContext());
        this.Q = ibaVar;
        zaa zaaVar = new zaa(this, context, e83Var);
        this.r = zaaVar;
        zaaVar.setClipToPadding(false);
        this.K = new ce9(zaaVar, true);
        dh4 dh4Var = new dh4(0, zaaVar);
        this.y = dh4Var;
        zaaVar.setLayoutManager(dh4Var);
        zaaVar.setNestedScrollingEnabled(true);
        mba mbaVar = new mba(this);
        this.x = mbaVar;
        zaaVar.setAdapter(mbaVar);
        addView(zaaVar);
        this.d = new jq(zaaVar);
        zaaVar.setOnScrollListener(new ao7(this, (byte) 23));
        zaaVar.setOnItemClickListener(new l0(this, ukbVar, (byte) 21));
        zaaVar.setOnItemLongClickListener(new cba(this, ukbVar));
        mbaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = jwb.h5;
        int w0 = jwb.w0(i, e83Var);
        this.b0 = w0;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        frameLayout.addView(view, b1f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        hxb.h(i, e83Var, view2);
        frameLayout.addView(view2, b1f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(ibaVar);
        frameLayout.addView(textView);
        dba dbaVar = new dba(this, getContext(), e83Var);
        this.M = dbaVar;
        dbaVar.setHint(jh6.M0(2131745492, null));
        frameLayout.addView(dbaVar, b1f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        pba pbaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) li7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                pbaVar = null;
            } else {
                pbaVar = (pba) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (pbaVar != null) {
                if (pbaVar.a != i2) {
                    pbaVar.d();
                } else {
                    return;
                }
            }
            pba pbaVar2 = new pba(i, j, storyItem);
            pbaVar2.c();
            if (sparseArray == null) {
                vn6 vn6Var = li7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                vn6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, pbaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        kgb kgbVar;
        cib cibVar;
        if (storyView != null) {
            int i = this.w;
            if (li7.s1(i).O1().M(storyView) || li7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(storyView.user_id));
            wba wbaVar = this.E;
            if (wbaVar != null) {
                TL_stories.StoryItem storyItem = wbaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new cib(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                leb lebVar = wbaVar.b;
                if (lebVar != null && (kgbVar = lebVar.c) != null && (cibVar = kgbVar.E0) != null) {
                    return cibVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(pba pbaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        mba mbaVar = this.x;
        int size = mbaVar.c.size();
        eba ebaVar = this.P;
        if (TextUtils.isEmpty(ebaVar.c) && !ebaVar.b) {
            h();
        }
        mbaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = pbaVar.i;
            if (pbaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = fi3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == ru7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = li7.s1(i4).g0.x(djc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            wba wbaVar = this.E;
                            wbaVar.b = null;
                            wbaVar.a = storyItem;
                            f(this.a0, wbaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != ru7.d3) {
        } else {
            while (true) {
                zaa zaaVar = this.r;
                if (i3 < zaaVar.getChildCount()) {
                    View childAt = zaaVar.getChildAt(i3);
                    if ((childAt instanceof bb9) && (S = RecyclerView.S(childAt)) >= 0) {
                        mba mbaVar = this.x;
                        if (S < mbaVar.c.size()) {
                            bb9 bb9Var = (bb9) childAt;
                            if (b(((jba) mbaVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            bb9Var.a(true, f);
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
        zaa zaaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            zaaVar = this.r;
            if (i2 >= zaaVar.getChildCount()) {
                break;
            }
            View childAt = zaaVar.getChildAt(i2);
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
            paddingTop = zaaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            tba tbaVar = (tba) this;
            int intValue = ((Integer) tbaVar.getTag()).intValue();
            xba xbaVar = tbaVar.d0.e;
            rba rbaVar = xbaVar.h;
            if (intValue == xbaVar.F.getCurrentItem()) {
                rbaVar.setAlpha(Utilities.i(f / xbaVar.d, 1.0f, 0.0f));
                rbaVar.setTranslationY((-(xbaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-am.M(6.0f), paddingTop, am.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != zaaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (zaaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (zaaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                jq jqVar = this.d;
                if (i3 > 0) {
                    jqVar.z((int) (-(zaaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, am.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        pba pbaVar = this.F;
        if (pbaVar != null) {
            pbaVar.r.remove(this);
        }
        pba pbaVar2 = this.G;
        this.F = pbaVar2;
        if (pbaVar2 == null) {
            return;
        }
        ArrayList arrayList = pbaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, wba wbaVar) {
        this.a0 = j;
        this.E = wbaVar;
        h();
        g(false);
        if (wbaVar != null && wbaVar.a != null) {
            pw7 n = pw7.n(this.w);
            int i = wbaVar.a.id;
            if (j == n.getUserConfig().e()) {
                pw7.l0.b(new jw7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        eba ebaVar = this.P;
        boolean z2 = ebaVar.b;
        iba ibaVar = this.Q;
        if (z2 != ibaVar.s || !z) {
            ValueAnimator valueAnimator = ibaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ibaVar.x.cancel();
            }
            ibaVar.s = z2;
            if (!z) {
                ibaVar.r = 1.0f;
                ibaVar.invalidate();
            } else {
                ibaVar.e.set(ibaVar.n);
                ibaVar.f = ibaVar.c.getAlpha();
                ibaVar.h = ibaVar.d.getAlpha();
                ibaVar.r = 0.0f;
                ibaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ibaVar.x = ofFloat;
                ofFloat.addUpdateListener(new oaa(ibaVar, (byte) 1));
                ibaVar.x.addListener(new w29(ibaVar, (byte) 17));
                ibaVar.x.setDuration(250L);
                ibaVar.x.setInterpolator(r63.f);
                ibaVar.x.start();
            }
        }
        boolean z3 = ebaVar.a;
        si9 si9Var = ibaVar.w;
        if (z3) {
            pba pbaVar = this.F;
            if (pbaVar != null && pbaVar.f) {
                i = 2131231931;
            } else {
                i = 2131231926;
            }
        } else {
            i = 2131231929;
        }
        si9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        pba pbaVar = this.F;
        if (pbaVar != null) {
            ArrayList arrayList = pbaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        ru7.f(i).b(this, ru7.A5);
        ru7.f(i).b(this, ru7.d3);
        setTag(2131296353, new cz(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        pba pbaVar = this.F;
        if (pbaVar != null) {
            pbaVar.r.remove(this);
        }
        int i = this.w;
        ru7.f(i).n(this, ru7.A5);
        ru7.f(i).n(this, ru7.d3);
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
        zaa zaaVar = this.r;
        if (f != zaaVar.getPaddingBottom()) {
            zaaVar.setPadding(0, (int) f, 0, 0);
            zaaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = jwb.w0(jwb.h5, this.s);
            View view = this.a;
            if (view != null && w0 != this.b0) {
                this.b0 = w0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
