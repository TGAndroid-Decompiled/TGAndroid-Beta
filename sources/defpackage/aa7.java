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
public final class aa7 extends FrameLayout {
    public static final int e0 = 0;
    public final b8 E;
    public final fa7 F;
    public final FrameLayout G;
    public final fa7 H;
    public final fa7 I;
    public final int J;
    public final z17 K;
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
    public final n97 c;
    public boolean c0;
    public final xtb d;
    public final ga7 d0;
    public final u97 e;
    public final su f;
    public final w97 h;
    public final wr n;
    public g97 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final t97 w;
    public final t97 x;
    public final b8 y;

    public aa7(defpackage.ga7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa7.<init>(ga7, android.content.Context, int):void");
    }

    public final e97 a(e97 e97Var) {
        z87 z87Var;
        i97 i97Var = this.d0.d;
        g97 g97Var = i97Var.a;
        if (g97Var != null) {
            LongSparseArray longSparseArray = g97Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (z87Var = (z87) i97Var.a.d.valueAt(0)) != null) {
                if (z87Var.i) {
                    if (e97Var != null) {
                        return e97Var;
                    }
                    qv1 qv1Var = i97Var.d;
                    if (qv1Var != null) {
                        return qv1Var.a;
                    }
                }
                return z87Var.h;
            }
            return (e97) i97Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        e97 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                su suVar = this.f;
                if (i >= suVar.getChildCount()) {
                    break;
                }
                childAt = suVar.getChildAt(i);
                so5 so5Var = (so5) childAt;
                if (so5Var.getMessageObject() == null || (so5Var.getMessageObject() != a && so5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final z87 c(e97 e97Var) {
        if (e97Var.d1() != 0) {
            z87 z87Var = (z87) this.r.d.get(e97Var.d1());
            if (z87Var == null || (z87Var.d.size() > 1 && z87Var.d(e97Var) != null)) {
                return z87Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        e97 a;
        if (ld2Var != null && ld2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (ld2Var.getMessageObject() == a || ld2Var.getMessageObject().f1() == a.f1()) {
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
        n97 n97Var = this.c;
        if (z) {
            n97Var.setTranslationY(0.0f);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            n97Var.setTranslationY(i);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + x91Var.getMeasuredHeight()) - pl.M(2.0f));
        }
        float x = x91Var.getX();
        xtb xtbVar = this.d;
        xtbVar.setTranslationX(x);
        xtbVar.setTranslationY(x91Var.getY());
    }

    public final void f() {
        ga7 ga7Var = this.d0;
        new c41(ga7Var, ga7Var.G).I(2131624012, ag6.M0(2131746111, null), ag6.M0(2131746110, null)).j();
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
            b8 b8Var = this.E;
            b8 b8Var2 = this.y;
            t97 t97Var = this.x;
            t97 t97Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (t97Var2 != null) {
                    t97Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(t97Var2, property, f6));
                }
                if (t97Var != null) {
                    t97Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(t97Var, property, f5));
                }
                if (b8Var2 != null) {
                    b8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(b8Var2, property, f4));
                }
                if (b8Var != null) {
                    b8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(b8Var, property, f7));
                }
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(j63.h);
                this.Q.addListener(new ki4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (t97Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                t97Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                t97Var2.setVisibility(i3);
            }
            if (t97Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                t97Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                t97Var.setVisibility(i2);
            }
            if (b8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                b8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                b8Var2.setVisibility(i);
            }
            if (b8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                b8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                b8Var.setVisibility(i4);
            }
        }
    }

    public final void h(ld2 ld2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            i97 i97Var = this.d0.d;
            if (!i97Var.n && (uRLSpan = i97Var.w) != null && (webPage = i97Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        ga7 ga7Var = this.d0;
        i97 i97Var = ga7Var.d;
        w97 w97Var = this.h;
        if (w97Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            e97 e97Var = (e97) this.r.f.get(i3);
            e97Var.M1 = true;
            e97Var.h2 = ga7Var.a;
            boolean z = i97Var.k;
            TLRPC.Message message = e97Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                e97Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                e97Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = i97Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = e97Var.k.media;
                        messageMedia2.webpage = i97Var.v;
                        boolean z2 = i97Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        e97Var.y = null;
                        e97Var.o0();
                        e97Var.p0 = null;
                        e97Var.q0 = null;
                        e97Var.n0 = null;
                        e97Var.o0 = null;
                        e97Var.r0(true);
                        e97Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (i97Var.l) {
                e97Var.z = null;
            } else {
                e97Var.k0();
            }
            if (e97Var.T3()) {
                h97 h97Var = (h97) e97Var.k.media;
                TLRPC.PollResults pollResults = h97Var.results;
                if (i97Var.l) {
                    i2 = 0;
                } else {
                    i2 = h97Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !i97Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            w97Var.U((z87) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        ga7 ga7Var = this.d0;
        boolean z = ga7Var.w;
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
            g97 g97Var = this.r;
            if (g97Var != null && i3 != 0 && i3 <= g97Var.f.size()) {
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
            float y = cq1.y(getMeasuredHeight() - pl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - pl.M(8.0f)), 2.0f, pl.M(8.0f)) - this.S;
            this.T = y;
            if (y > pl.M(8.0f)) {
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
            ValueAnimator valueAnimator = ga7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ga7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    aa7 aa7Var = aa7.this;
                    int i6 = (int) ((aa7Var.S * floatValue) + (i * f2));
                    aa7Var.U = i6;
                    aa7Var.e((aa7Var.T * floatValue) + (f * f2), i6);
                }
            });
            ga7Var.h.setDuration(250L);
            ga7Var.h.setInterpolator(pc2.V);
            ga7Var.h.addListener(new sw4(this, (byte) 22));
            pl.f3(ga7Var.E, 50L);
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
        e97 e97Var;
        e97 e97Var2;
        ga7 ga7Var = this.d0;
        i97 i97Var = ga7Var.d;
        if (this.a == 0) {
            u97 u97Var = this.e;
            if (u97Var.v - u97Var.u <= kh7.s1(ga7Var.x).n4.Y1.f()) {
                ttb ttbVar = u97Var.W;
                if (ttbVar != null) {
                    e97Var = ((ld2) ttbVar).getMessageObject();
                } else {
                    e97Var = null;
                }
                e97 a = a(e97Var);
                if (i97Var.d != null && u97Var.w()) {
                    i97Var.e = u97Var.u;
                    i97Var.f = u97Var.v;
                    if (a != null) {
                        qv1 qv1Var = i97Var.d;
                        if (qv1Var.m || (e97Var2 = qv1Var.a) == null || e97Var2.f1() != a.f1()) {
                            i97Var.d = qv1.b(i97Var.e, i97Var.f, a);
                            ga7Var.b();
                        }
                    }
                }
                u97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        ga7 ga7Var = this.d0;
        TLRPC.User user = ga7Var.n;
        i97 i97Var = ga7Var.d;
        TLRPC.Chat chat = ga7Var.r;
        n97 n97Var = this.c;
        int i = this.a;
        if (i == 1) {
            g97 g97Var = i97Var.b;
            if (g97Var == null) {
                size = 0;
            } else {
                size = g97Var.g.size();
            }
            n97Var.b(ag6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!i97Var.h) {
                if (i97Var.m) {
                    if (user != null) {
                        M0 = ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                    } else if (ne2.T(chat) && !chat.megagroup) {
                        M0 = ag6.M0(2131750530, null);
                    } else {
                        M0 = ag6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = ag6.M0(2131750533, null);
                } else {
                    M0 = ag6.M0(2131750532, null);
                }
            } else if (!i97Var.k) {
                if (user != null) {
                    M0 = ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = ag6.M0(2131750530, null);
                } else {
                    M0 = ag6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = ag6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name));
            } else if (ne2.T(chat) && !chat.megagroup) {
                M0 = ag6.M0(2131750533, null);
            } else {
                M0 = ag6.M0(2131750532, null);
            }
            n97Var.a(M0, z);
        } else if (i == 0) {
            if (i97Var.d != null && i97Var.a.j) {
                n97Var.b(ag6.M0(2131746556, null), z);
                n97Var.a(ag6.M0(2131746555, null), z);
                return;
            }
            n97Var.b(ag6.M0(2131748288, null), z);
            if (i97Var.a.j) {
                str = ag6.M0(2131748289, null);
            } else {
                str = "";
            }
            n97Var.a(str, z);
        } else if (i == 2) {
            n97Var.b(ag6.M0(2131748291, null), z);
            n97Var.a(ag6.M0(2131748292, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pl.e0(this.f, new wl3(this, (byte) 28));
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
        ga7 ga7Var = this.d0;
        ga7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = ga7Var.w;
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
                e97 e97Var = (e97) this.r.f.get(i4);
                if (ga7Var.w) {
                    size = x91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - pl.M(16.0f);
                }
                e97Var.d2 = size;
                e97Var.S1 = false;
                e97Var.M1 = true;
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
