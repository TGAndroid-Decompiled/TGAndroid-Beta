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
public abstract class raa extends FrameLayout implements evb, nt7 {
    public static final int c0 = 0;
    public yaa E;
    public qaa F;
    public qaa G;
    public hdb H;
    public int I;
    public boolean J;
    public final yc9 K;
    public final ujb L;
    public final eaa M;
    public final faa N;
    public final pw9 O;
    public final faa P;
    public final jaa Q;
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
    public iaa f;
    public final TextView h;
    public int n;
    public final aaa r;
    public final w73 s;
    public final int w;
    public final naa x;
    public final wg4 y;

    public raa(ujb ujbVar, Context context, faa faaVar, pw9 pw9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new faa();
        this.N = faaVar;
        this.O = pw9Var;
        w73 w73Var = ujbVar.E;
        this.s = w73Var;
        this.L = ujbVar;
        this.w = ujbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        jwb.X(textView, lvb.j5, w73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setPadding(pl.M(21.0f), pl.M(6.0f), pl.M(21.0f), pl.M(8.0f));
        jaa jaaVar = new jaa(this, getContext());
        this.Q = jaaVar;
        aaa aaaVar = new aaa(this, context, w73Var);
        this.r = aaaVar;
        aaaVar.setClipToPadding(false);
        this.K = new yc9(aaaVar, true);
        wg4 wg4Var = new wg4(0, aaaVar);
        this.y = wg4Var;
        aaaVar.setLayoutManager(wg4Var);
        aaaVar.setNestedScrollingEnabled(true);
        naa naaVar = new naa(this);
        this.x = naaVar;
        aaaVar.setAdapter(naaVar);
        addView(aaaVar);
        this.d = new xp(aaaVar);
        aaaVar.setOnScrollListener(new qr7(this, (byte) 22));
        aaaVar.setOnItemClickListener(new l0(this, ujbVar, (byte) 21));
        aaaVar.setOnItemLongClickListener(new daa(this, ujbVar));
        naaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = lvb.h5;
        int v0 = lvb.v0(i, w73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, j0f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        jwb.h(i, w73Var, view2);
        frameLayout.addView(view2, j0f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(jaaVar);
        frameLayout.addView(textView);
        eaa eaaVar = new eaa(this, getContext(), w73Var);
        this.M = eaaVar;
        eaaVar.setHint(ag6.M0(2131745508, null));
        frameLayout.addView(eaaVar, j0f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        qaa qaaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) kh7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                qaaVar = null;
            } else {
                qaaVar = (qaa) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (qaaVar != null) {
                if (qaaVar.a != i2) {
                    qaaVar.d();
                } else {
                    return;
                }
            }
            qaa qaaVar2 = new qaa(i, j, storyItem);
            qaaVar2.c();
            if (sparseArray == null) {
                lm6 lm6Var = kh7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                lm6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, qaaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        lfb lfbVar;
        dhb dhbVar;
        if (storyView != null) {
            int i = this.w;
            if (kh7.s1(i).O1().M(storyView) || kh7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(storyView.user_id));
            yaa yaaVar = this.E;
            if (yaaVar != null) {
                TL_stories.StoryItem storyItem = yaaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new dhb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                ldb ldbVar = yaaVar.b;
                if (ldbVar != null && (lfbVar = ldbVar.c) != null && (dhbVar = lfbVar.E0) != null) {
                    return dhbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(qaa qaaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        naa naaVar = this.x;
        int size = naaVar.c.size();
        faa faaVar = this.P;
        if (TextUtils.isEmpty(faaVar.c) && !faaVar.b) {
            h();
        }
        naaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = qaaVar.i;
            if (qaaVar == this.F && this.I < arrayList.size()) {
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
        if (i == rt7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = kh7.s1(i4).g0.x(nic.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            yaa yaaVar = this.E;
                            yaaVar.b = null;
                            yaaVar.a = storyItem;
                            f(this.a0, yaaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != rt7.d3) {
        } else {
            while (true) {
                aaa aaaVar = this.r;
                if (i3 < aaaVar.getChildCount()) {
                    View childAt = aaaVar.getChildAt(i3);
                    if ((childAt instanceof w99) && (S = RecyclerView.S(childAt)) >= 0) {
                        naa naaVar = this.x;
                        if (S < naaVar.c.size()) {
                            w99 w99Var = (w99) childAt;
                            if (b(((kaa) naaVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            w99Var.a(true, f);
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
        aaa aaaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            aaaVar = this.r;
            if (i2 >= aaaVar.getChildCount()) {
                break;
            }
            View childAt = aaaVar.getChildAt(i2);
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
            paddingTop = aaaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            vaa vaaVar = (vaa) this;
            int intValue = ((Integer) vaaVar.getTag()).intValue();
            zaa zaaVar = vaaVar.d0.e;
            taa taaVar = zaaVar.h;
            if (intValue == zaaVar.F.getCurrentItem()) {
                taaVar.setAlpha(Utilities.i(f / zaaVar.d, 1.0f, 0.0f));
                taaVar.setTranslationY((-(zaaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-pl.M(6.0f), paddingTop, pl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != aaaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (aaaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (aaaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                xp xpVar = this.d;
                if (i3 > 0) {
                    xpVar.z((int) (-(aaaVar.getPaddingTop() - frameLayout.getTranslationY())));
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
        qaa qaaVar = this.F;
        if (qaaVar != null) {
            qaaVar.r.remove(this);
        }
        qaa qaaVar2 = this.G;
        this.F = qaaVar2;
        if (qaaVar2 == null) {
            return;
        }
        ArrayList arrayList = qaaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, yaa yaaVar) {
        this.a0 = j;
        this.E = yaaVar;
        h();
        g(false);
        if (yaaVar != null && yaaVar.a != null) {
            qv7 n = qv7.n(this.w);
            int i = yaaVar.a.id;
            if (j == n.getUserConfig().e()) {
                qv7.l0.b(new jv7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        faa faaVar = this.P;
        boolean z2 = faaVar.b;
        jaa jaaVar = this.Q;
        if (z2 != jaaVar.s || !z) {
            ValueAnimator valueAnimator = jaaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                jaaVar.x.cancel();
            }
            jaaVar.s = z2;
            if (!z) {
                jaaVar.r = 1.0f;
                jaaVar.invalidate();
            } else {
                jaaVar.e.set(jaaVar.n);
                jaaVar.f = jaaVar.c.getAlpha();
                jaaVar.h = jaaVar.d.getAlpha();
                jaaVar.r = 0.0f;
                jaaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jaaVar.x = ofFloat;
                ofFloat.addUpdateListener(new e49(jaaVar, (byte) 29));
                jaaVar.x.addListener(new x49(jaaVar, (byte) 15));
                jaaVar.x.setDuration(250L);
                jaaVar.x.setInterpolator(j63.f);
                jaaVar.x.start();
            }
        }
        boolean z3 = faaVar.a;
        nh9 nh9Var = jaaVar.w;
        if (z3) {
            qaa qaaVar = this.F;
            if (qaaVar != null && qaaVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        nh9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.raa.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        qaa qaaVar = this.F;
        if (qaaVar != null) {
            ArrayList arrayList = qaaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        rt7.f(i).b(this, rt7.A5);
        rt7.f(i).b(this, rt7.d3);
        setTag(2131296353, new ty(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        qaa qaaVar = this.F;
        if (qaaVar != null) {
            qaaVar.r.remove(this);
        }
        int i = this.w;
        rt7.f(i).n(this, rt7.A5);
        rt7.f(i).n(this, rt7.d3);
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
        aaa aaaVar = this.r;
        if (f != aaaVar.getPaddingBottom()) {
            aaaVar.setPadding(0, (int) f, 0, 0);
            aaaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = lvb.v0(lvb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
