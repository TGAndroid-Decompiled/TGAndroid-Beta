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
public abstract class r8a extends FrameLayout implements ssb, gr7 {
    public static final int c0 = 0;
    public x8a E;
    public q8a F;
    public q8a G;
    public vab H;
    public int I;
    public boolean J;
    public final ua9 K;
    public final khb L;
    public final e8a M;
    public final f8a N;
    public final hm9 O;
    public final f8a P;
    public final j8a Q;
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
    public final jp d;
    public byte e;
    public i8a f;
    public final TextView h;
    public int n;
    public final a8a r;
    public final d73 s;
    public final int w;
    public final n8a x;
    public final qf4 y;

    public r8a(khb khbVar, Context context, f8a f8aVar, hm9 hm9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new f8a();
        this.N = f8aVar;
        this.O = hm9Var;
        d73 d73Var = khbVar.E;
        this.s = d73Var;
        this.L = khbVar;
        this.w = khbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        xtb.X(textView, zsb.j5, d73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(21.0f), gl.M(6.0f), gl.M(21.0f), gl.M(8.0f));
        j8a j8aVar = new j8a(this, getContext());
        this.Q = j8aVar;
        a8a a8aVar = new a8a(this, context, d73Var);
        this.r = a8aVar;
        a8aVar.setClipToPadding(false);
        this.K = new ua9(a8aVar, true);
        qf4 qf4Var = new qf4(0, a8aVar);
        this.y = qf4Var;
        a8aVar.setLayoutManager(qf4Var);
        a8aVar.setNestedScrollingEnabled(true);
        n8a n8aVar = new n8a(this);
        this.x = n8aVar;
        a8aVar.setAdapter(n8aVar);
        addView(a8aVar);
        this.d = new jp(a8aVar);
        a8aVar.setOnScrollListener(new st7(this, (byte) 21));
        a8aVar.setOnItemClickListener(new l0(this, khbVar, (byte) 21));
        a8aVar.setOnItemLongClickListener(new d8a(this, khbVar));
        n8aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = zsb.h5;
        int v0 = zsb.v0(i, d73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, rxe.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        xtb.h(i, d73Var, view2);
        frameLayout.addView(view2, rxe.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(j8aVar);
        frameLayout.addView(textView);
        e8a e8aVar = new e8a(this, getContext(), d73Var);
        this.M = e8aVar;
        e8aVar.setHint(ue6.M0(2131745556, null));
        frameLayout.addView(e8aVar, rxe.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        q8a q8aVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) fg7.s1(i).e0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                q8aVar = null;
            } else {
                q8aVar = (q8a) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (q8aVar != null) {
                if (q8aVar.a != i2) {
                    q8aVar.d();
                } else {
                    return;
                }
            }
            q8a q8aVar2 = new q8a(i, j, storyItem);
            q8aVar2.c();
            if (sparseArray == null) {
                fl6 fl6Var = fg7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                fl6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, q8aVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        zcb zcbVar;
        teb tebVar;
        if (storyView != null) {
            int i = this.w;
            if (fg7.s1(i).O1().M(storyView) || fg7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(storyView.user_id));
            x8a x8aVar = this.E;
            if (x8aVar != null) {
                TL_stories.StoryItem storyItem = x8aVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new teb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                zab zabVar = x8aVar.b;
                if (zabVar != null && (zcbVar = zabVar.c) != null && (tebVar = zcbVar.E0) != null) {
                    return tebVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(q8a q8aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        n8a n8aVar = this.x;
        int size = n8aVar.c.size();
        f8a f8aVar = this.P;
        if (TextUtils.isEmpty(f8aVar.c) && !f8aVar.b) {
            h();
        }
        n8aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = q8aVar.i;
            if (q8aVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = bh3.n(tL_storyReactionPublicRepost.peer_id);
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
        if (i == kr7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = fg7.s1(i4).e0.x(yfc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            x8a x8aVar = this.E;
                            x8aVar.b = null;
                            x8aVar.a = storyItem;
                            f(this.a0, x8aVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != kr7.b3) {
        } else {
            while (true) {
                a8a a8aVar = this.r;
                if (i3 < a8aVar.getChildCount()) {
                    View childAt = a8aVar.getChildAt(i3);
                    if ((childAt instanceof r79) && (S = RecyclerView.S(childAt)) >= 0) {
                        n8a n8aVar = this.x;
                        if (S < n8aVar.c.size()) {
                            r79 r79Var = (r79) childAt;
                            if (b(((k8a) n8aVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            r79Var.a(true, f);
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
        a8a a8aVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            a8aVar = this.r;
            if (i2 >= a8aVar.getChildCount()) {
                break;
            }
            View childAt = a8aVar.getChildAt(i2);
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
            paddingTop = a8aVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            u8a u8aVar = (u8a) this;
            int intValue = ((Integer) u8aVar.getTag()).intValue();
            y8a y8aVar = u8aVar.d0.e;
            s8a s8aVar = y8aVar.h;
            if (intValue == y8aVar.F.getCurrentItem()) {
                s8aVar.setAlpha(Utilities.i(f / y8aVar.d, 1.0f, 0.0f));
                s8aVar.setTranslationY((-(y8aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-gl.M(6.0f), paddingTop, gl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != a8aVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (a8aVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (a8aVar.getPaddingTop() / 2.0f) ? 0 : -1));
                jp jpVar = this.d;
                if (i3 > 0) {
                    jpVar.z((int) (-(a8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jpVar.z((int) frameLayout.getTranslationY());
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
        q8a q8aVar = this.F;
        if (q8aVar != null) {
            q8aVar.r.remove(this);
        }
        q8a q8aVar2 = this.G;
        this.F = q8aVar2;
        if (q8aVar2 == null) {
            return;
        }
        ArrayList arrayList = q8aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, x8a x8aVar) {
        this.a0 = j;
        this.E = x8aVar;
        h();
        g(false);
        if (x8aVar != null && x8aVar.a != null) {
            lt7 n = lt7.n(this.w);
            int i = x8aVar.a.id;
            if (j == n.getUserConfig().e()) {
                lt7.l0.c(new et7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        f8a f8aVar = this.P;
        boolean z2 = f8aVar.b;
        j8a j8aVar = this.Q;
        if (z2 != j8aVar.s || !z) {
            ValueAnimator valueAnimator = j8aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                j8aVar.x.cancel();
            }
            j8aVar.s = z2;
            if (!z) {
                j8aVar.r = 1.0f;
                j8aVar.invalidate();
            } else {
                j8aVar.e.set(j8aVar.n);
                j8aVar.f = j8aVar.c.getAlpha();
                j8aVar.h = j8aVar.d.getAlpha();
                j8aVar.r = 0.0f;
                j8aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                j8aVar.x = ofFloat;
                ofFloat.addUpdateListener(new t79(j8aVar, (byte) 25));
                j8aVar.x.addListener(new va9(j8aVar, (byte) 11));
                j8aVar.x.setDuration(250L);
                j8aVar.x.setInterpolator(q53.f);
                j8aVar.x.start();
            }
        }
        boolean z3 = f8aVar.a;
        of9 of9Var = j8aVar.w;
        if (z3) {
            q8a q8aVar = this.F;
            if (q8aVar != null && q8aVar.f) {
                i = 2131231930;
            } else {
                i = 2131231925;
            }
        } else {
            i = 2131231928;
        }
        of9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8a.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        q8a q8aVar = this.F;
        if (q8aVar != null) {
            ArrayList arrayList = q8aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        kr7.f(i).b(this, kr7.y5);
        kr7.f(i).b(this, kr7.b3);
        setTag(2131296353, new fy(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        q8a q8aVar = this.F;
        if (q8aVar != null) {
            q8aVar.r.remove(this);
        }
        int i = this.w;
        kr7.f(i).n(this, kr7.y5);
        kr7.f(i).n(this, kr7.b3);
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
        a8a a8aVar = this.r;
        if (f != a8aVar.getPaddingBottom()) {
            a8aVar.setPadding(0, (int) f, 0, 0);
            a8aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = zsb.v0(zsb.h5, this.s);
            View view = this.a;
            if (view != null && v0 != this.b0) {
                this.b0 = v0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
