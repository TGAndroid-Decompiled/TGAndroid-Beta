package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public final class q97 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final v97 F;
    public final FrameLayout G;
    public final v97 H;
    public final v97 I;
    public final int J;
    public final p17 K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public final Rect R;
    public int S;
    public float T;
    public int U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final x91 b;
    public int b0;
    public final d97 c;
    public boolean c0;
    public final ksb d;
    public final w97 d0;
    public final k97 e;
    public final su f;
    public final m97 h;
    public final wr n;
    public w87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final j97 w;
    public final j97 x;
    public final a8 y;

    public q97(defpackage.w97 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q97.<init>(w97, android.content.Context, int):void");
    }

    public final u87 a(u87 u87Var) {
        p87 p87Var;
        y87 y87Var = this.d0.d;
        w87 w87Var = y87Var.a;
        if (w87Var != null) {
            LongSparseArray longSparseArray = w87Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (p87Var = (p87) y87Var.a.d.valueAt(0)) != null) {
                if (p87Var.i) {
                    if (u87Var != null) {
                        return u87Var;
                    }
                    rv1 rv1Var = y87Var.d;
                    if (rv1Var != null) {
                        return rv1Var.a;
                    }
                }
                return p87Var.h;
            }
            return (u87) y87Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        u87 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                su suVar = this.f;
                if (i >= suVar.getChildCount()) {
                    break;
                }
                childAt = suVar.getChildAt(i);
                lo5 lo5Var = (lo5) childAt;
                if (lo5Var.getMessageObject() == null || (lo5Var.getMessageObject() != a && lo5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final p87 c(u87 u87Var) {
        if (u87Var.d1() != 0) {
            p87 p87Var = (p87) this.r.d.get(u87Var.d1());
            if (p87Var == null || (p87Var.d.size() > 1 && p87Var.d(u87Var) != null)) {
                return p87Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(md2 md2Var) {
        u87 a;
        if (md2Var != null && md2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (md2Var.getMessageObject() == a || md2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        x91 x91Var = this.b;
        d97 d97Var = this.c;
        if (z) {
            d97Var.setTranslationY(0.0f);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            d97Var.setTranslationY(i);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + x91Var.getMeasuredHeight()) - pl.M(2.0f));
        }
        float x = x91Var.getX();
        ksb ksbVar = this.d;
        ksbVar.setTranslationX(x);
        ksbVar.setTranslationY(x91Var.getY());
    }

    public final void f() {
        w97 w97Var = this.d0;
        new c41(w97Var, w97Var.G).I(2131624012, qf6.M0(2131746151, null), qf6.M0(2131746150, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        int i4 = 0;
        if (this.d0.b) {
            z = false;
        }
        if (!z2 || this.P != z) {
            this.P = z;
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            a8 a8Var = this.E;
            a8 a8Var2 = this.y;
            j97 j97Var = this.x;
            j97 j97Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (j97Var2 != null) {
                    j97Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(j97Var2, property, f6));
                }
                if (j97Var != null) {
                    j97Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(j97Var, property, f5));
                }
                if (a8Var2 != null) {
                    a8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a8Var2, property, f4));
                }
                if (a8Var != null) {
                    a8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a8Var, property, f7));
                }
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(k63.h);
                this.Q.addListener(new ai4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (j97Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                j97Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                j97Var2.setVisibility(i3);
            }
            if (j97Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                j97Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                j97Var.setVisibility(i2);
            }
            if (a8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                a8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                a8Var2.setVisibility(i);
            }
            if (a8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                a8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                a8Var.setVisibility(i4);
            }
        }
    }

    public final void h(md2 md2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            y87 y87Var = this.d0.d;
            if (!y87Var.n && (uRLSpan = y87Var.w) != null && (webPage = y87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                md2Var.t3(uRLSpan);
                return;
            }
        }
        md2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        w97 w97Var = this.d0;
        y87 y87Var = w97Var.d;
        m97 m97Var = this.h;
        if (m97Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            u87 u87Var = (u87) this.r.f.get(i3);
            u87Var.M1 = true;
            u87Var.h2 = w97Var.a;
            boolean z = y87Var.k;
            TLRPC.Message message = u87Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                u87Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                u87Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = y87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = u87Var.k.media;
                        messageMedia2.webpage = y87Var.v;
                        boolean z2 = y87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        u87Var.y = null;
                        u87Var.o0();
                        u87Var.p0 = null;
                        u87Var.q0 = null;
                        u87Var.n0 = null;
                        u87Var.o0 = null;
                        u87Var.r0(true);
                        u87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (y87Var.l) {
                u87Var.z = null;
            } else {
                u87Var.k0();
            }
            if (u87Var.T3()) {
                x87 x87Var = (x87) u87Var.k.media;
                TLRPC.PollResults pollResults = x87Var.results;
                if (y87Var.l) {
                    i2 = 0;
                } else {
                    i2 = x87Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !y87Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            m97Var.U((p87) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        w97 w97Var = this.d0;
        boolean z = w97Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        su suVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = suVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < suVar.getChildCount(); i4++) {
                View childAt = suVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            w87 w87Var = this.r;
            if (w87Var != null && i3 != 0 && i3 <= w87Var.f.size()) {
                int d = a10.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (suVar.getMeasuredHeight() - this.S) + d;
                int i5 = pl.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = pl.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - pl.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = dq1.z(getMeasuredHeight() - pl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - pl.M(8.0f)), 2.0f, pl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > pl.M(8.0f)) {
                this.T = pl.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(pl.M(8.0f) + suVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = w97Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            w97Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    q97 q97Var = q97.this;
                    int i6 = (int) ((q97Var.S * floatValue) + (i * f2));
                    q97Var.U = i6;
                    q97Var.e((q97Var.T * floatValue) + (f * f2), i6);
                }
            });
            w97Var.h.setDuration(250L);
            w97Var.h.setInterpolator(qc2.V);
            w97Var.h.addListener(new be5(this, (byte) 18));
            pl.f3(w97Var.E, 50L);
            this.U = i;
            e(f, i);
            return;
        }
        float f2 = this.T;
        int i6 = this.S;
        this.U = i6;
        e(f2, i6);
    }

    public final void k() {
        u87 u87Var;
        u87 u87Var2;
        w97 w97Var = this.d0;
        y87 y87Var = w97Var.d;
        if (this.a == 0) {
            k97 k97Var = this.e;
            if (k97Var.v - k97Var.u <= ah7.s1(w97Var.x).n4.X1.f()) {
                gsb gsbVar = k97Var.W;
                if (gsbVar != null) {
                    u87Var = ((md2) gsbVar).getMessageObject();
                } else {
                    u87Var = null;
                }
                u87 a = a(u87Var);
                if (y87Var.d != null && k97Var.w()) {
                    y87Var.e = k97Var.u;
                    y87Var.f = k97Var.v;
                    if (a != null) {
                        rv1 rv1Var = y87Var.d;
                        if (rv1Var.m || (u87Var2 = rv1Var.a) == null || u87Var2.f1() != a.f1()) {
                            y87Var.d = rv1.b(y87Var.e, y87Var.f, a);
                            w97Var.b();
                        }
                    }
                }
                k97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        w97 w97Var = this.d0;
        TLRPC.User user = w97Var.n;
        y87 y87Var = w97Var.d;
        TLRPC.Chat chat = w97Var.r;
        d97 d97Var = this.c;
        int i = this.a;
        if (i == 1) {
            w87 w87Var = y87Var.b;
            if (w87Var == null) {
                size = 0;
            } else {
                size = w87Var.g.size();
            }
            d97Var.b(qf6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!y87Var.h) {
                if (y87Var.m) {
                    if (user != null) {
                        M0 = qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name));
                    } else if (oe2.T(chat) && !chat.megagroup) {
                        M0 = qf6.M0(2131750530, null);
                    } else {
                        M0 = qf6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name));
                } else if (oe2.T(chat) && !chat.megagroup) {
                    M0 = qf6.M0(2131750533, null);
                } else {
                    M0 = qf6.M0(2131750532, null);
                }
            } else if (!y87Var.k) {
                if (user != null) {
                    M0 = qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name));
                } else if (oe2.T(chat) && !chat.megagroup) {
                    M0 = qf6.M0(2131750530, null);
                } else {
                    M0 = qf6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = qf6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, jx2.m(0, user.first_name, user.last_name));
            } else if (oe2.T(chat) && !chat.megagroup) {
                M0 = qf6.M0(2131750533, null);
            } else {
                M0 = qf6.M0(2131750532, null);
            }
            d97Var.a(M0, z);
        } else if (i == 0) {
            if (y87Var.d != null && y87Var.a.j) {
                d97Var.b(qf6.M0(2131746596, null), z);
                d97Var.a(qf6.M0(2131746595, null), z);
                return;
            }
            d97Var.b(qf6.M0(2131748288, null), z);
            if (y87Var.a.j) {
                str = qf6.M0(2131748289, null);
            } else {
                str = "";
            }
            d97Var.a(str, z);
        } else if (i == 2) {
            d97Var.b(qf6.M0(2131748291, null), z);
            d97Var.a(qf6.M0(2131748292, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pl.e0(this.f, new xl3(this, (byte) 28));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.c0 = true;
        this.L = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.L = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        w97 w97Var = this.d0;
        w97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = w97Var.w;
        x91 x91Var = this.b;
        if (z2) {
            x91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).topMargin = pl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).bottomMargin = pl.M(8.0f);
            x91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(pl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).bottomMargin = 0;
            x91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - pl.M(6.0f)) - this.a0;
            if (x91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                x91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            x91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - x91Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                u87 u87Var = (u87) this.r.f.get(i4);
                if (w97Var.w) {
                    size = x91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - pl.M(16.0f);
                }
                u87Var.d2 = size;
                u87Var.S1 = false;
                u87Var.M1 = true;
                wr wrVar = this.n;
                if (wrVar != null) {
                    wrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
