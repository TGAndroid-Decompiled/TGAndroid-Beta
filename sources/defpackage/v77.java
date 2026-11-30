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
public final class v77 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final a87 F;
    public final FrameLayout G;
    public final a87 H;
    public final a87 I;
    public final int J;
    public final wz6 K;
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
    public final y81 b;
    public int b0;
    public final i77 c;
    public boolean c0;
    public final jqb d;
    public final b87 d0;
    public final p77 e;
    public final fu f;
    public final r77 h;
    public final jr n;
    public c77 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final o77 w;
    public final o77 x;
    public final a8 y;

    public v77(defpackage.b87 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v77.<init>(b87, android.content.Context, int):void");
    }

    public final a77 a(a77 a77Var) {
        v67 v67Var;
        e77 e77Var = this.d0.d;
        c77 c77Var = e77Var.a;
        if (c77Var != null) {
            LongSparseArray longSparseArray = c77Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (v67Var = (v67) e77Var.a.d.valueAt(0)) != null) {
                if (v67Var.i) {
                    if (a77Var != null) {
                        return a77Var;
                    }
                    ru1 ru1Var = e77Var.d;
                    if (ru1Var != null) {
                        return ru1Var.a;
                    }
                }
                return v67Var.h;
            }
            return (a77) e77Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        a77 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                fu fuVar = this.f;
                if (i >= fuVar.getChildCount()) {
                    break;
                }
                childAt = fuVar.getChildAt(i);
                sm5 sm5Var = (sm5) childAt;
                if (sm5Var.getMessageObject() == null || (sm5Var.getMessageObject() != a && sm5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final v67 c(a77 a77Var) {
        if (a77Var.c1() != 0) {
            v67 v67Var = (v67) this.r.d.get(a77Var.c1());
            if (v67Var == null || (v67Var.d.size() > 1 && v67Var.d(a77Var) != null)) {
                return v67Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(fc2 fc2Var) {
        a77 a;
        if (fc2Var != null && fc2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (fc2Var.getMessageObject() == a || fc2Var.getMessageObject().e1() == a.e1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        y81 y81Var = this.b;
        i77 i77Var = this.c;
        if (z) {
            i77Var.setTranslationY(0.0f);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            i77Var.setTranslationY(i);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y81Var.getMeasuredHeight()) - hl.M(2.0f));
        }
        float x = y81Var.getX();
        jqb jqbVar = this.d;
        jqbVar.setTranslationX(x);
        jqbVar.setTranslationY(y81Var.getY());
    }

    public final void f() {
        b87 b87Var = this.d0;
        new e31(b87Var, b87Var.G).I(2131624012, xd6.M0(2131746156, null), xd6.M0(2131746155, null)).j();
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
            o77 o77Var = this.x;
            o77 o77Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (o77Var2 != null) {
                    o77Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(o77Var2, property, f6));
                }
                if (o77Var != null) {
                    o77Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(o77Var, property, f5));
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
                this.Q.setInterpolator(v43.h);
                this.Q.addListener(new jg4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (o77Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                o77Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                o77Var2.setVisibility(i3);
            }
            if (o77Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                o77Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                o77Var.setVisibility(i2);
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

    public final void h(fc2 fc2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            e77 e77Var = this.d0.d;
            if (!e77Var.n && (uRLSpan = e77Var.w) != null && (webPage = e77Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                fc2Var.t3(uRLSpan);
                return;
            }
        }
        fc2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        b87 b87Var = this.d0;
        e77 e77Var = b87Var.d;
        r77 r77Var = this.h;
        if (r77Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            a77 a77Var = (a77) this.r.f.get(i3);
            a77Var.M1 = true;
            a77Var.h2 = b87Var.a;
            boolean z = e77Var.k;
            TLRPC.Message message = a77Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                a77Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                a77Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = e77Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = a77Var.k.media;
                        messageMedia2.webpage = e77Var.v;
                        boolean z2 = e77Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        a77Var.y = null;
                        a77Var.o0();
                        a77Var.p0 = null;
                        a77Var.q0 = null;
                        a77Var.n0 = null;
                        a77Var.o0 = null;
                        a77Var.r0(true);
                        a77Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (e77Var.l) {
                a77Var.z = null;
            } else {
                a77Var.k0();
            }
            if (a77Var.S3()) {
                d77 d77Var = (d77) a77Var.k.media;
                TLRPC.PollResults pollResults = d77Var.results;
                if (e77Var.l) {
                    i2 = 0;
                } else {
                    i2 = d77Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !e77Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            r77Var.U((v67) this.r.d.valueAt(i5));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        b87 b87Var = this.d0;
        boolean z = b87Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        fu fuVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = fuVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < fuVar.getChildCount(); i4++) {
                View childAt = fuVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            c77 c77Var = this.r;
            if (c77Var != null && i3 != 0 && i3 <= c77Var.f.size()) {
                int d = b00.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (fuVar.getMeasuredHeight() - this.S) + d;
                int i5 = hl.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = hl.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - hl.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = dp1.z(getMeasuredHeight() - hl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - hl.M(8.0f)), 2.0f, hl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > hl.M(8.0f)) {
                this.T = hl.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(hl.M(8.0f) + fuVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = b87Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            b87Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    v77 v77Var = v77.this;
                    int i6 = (int) ((v77Var.S * floatValue) + (i * f2));
                    v77Var.U = i6;
                    v77Var.e((v77Var.T * floatValue) + (f * f2), i6);
                }
            });
            b87Var.h.setDuration(250L);
            b87Var.h.setInterpolator(jb2.V);
            b87Var.h.addListener(new cf5(this, (byte) 16));
            hl.e3(b87Var.E, 50L);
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
        a77 a77Var;
        a77 a77Var2;
        b87 b87Var = this.d0;
        e77 e77Var = b87Var.d;
        if (this.a == 0) {
            p77 p77Var = this.e;
            if (p77Var.v - p77Var.u <= ef7.s1(b87Var.x).l4.W1.f()) {
                fqb fqbVar = p77Var.W;
                if (fqbVar != null) {
                    a77Var = ((fc2) fqbVar).getMessageObject();
                } else {
                    a77Var = null;
                }
                a77 a = a(a77Var);
                if (e77Var.d != null && p77Var.w()) {
                    e77Var.e = p77Var.u;
                    e77Var.f = p77Var.v;
                    if (a != null) {
                        ru1 ru1Var = e77Var.d;
                        if (ru1Var.m || (a77Var2 = ru1Var.a) == null || a77Var2.e1() != a.e1()) {
                            e77Var.d = ru1.b(e77Var.e, e77Var.f, a);
                            b87Var.b();
                        }
                    }
                }
                p77Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        b87 b87Var = this.d0;
        TLRPC.User user = b87Var.n;
        e77 e77Var = b87Var.d;
        TLRPC.Chat chat = b87Var.r;
        i77 i77Var = this.c;
        int i = this.a;
        if (i == 1) {
            c77 c77Var = e77Var.b;
            if (c77Var == null) {
                size = 0;
            } else {
                size = c77Var.g.size();
            }
            i77Var.b(xd6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!e77Var.h) {
                if (e77Var.m) {
                    if (user != null) {
                        M0 = xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name));
                    } else if (gd2.T(chat) && !chat.megagroup) {
                        M0 = xd6.M0(2131750530, null);
                    } else {
                        M0 = xd6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name));
                } else if (gd2.T(chat) && !chat.megagroup) {
                    M0 = xd6.M0(2131750533, null);
                } else {
                    M0 = xd6.M0(2131750532, null);
                }
            } else if (!e77Var.k) {
                if (user != null) {
                    M0 = xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name));
                } else if (gd2.T(chat) && !chat.megagroup) {
                    M0 = xd6.M0(2131750530, null);
                } else {
                    M0 = xd6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = xd6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, wv2.m(0, user.first_name, user.last_name));
            } else if (gd2.T(chat) && !chat.megagroup) {
                M0 = xd6.M0(2131750533, null);
            } else {
                M0 = xd6.M0(2131750532, null);
            }
            i77Var.a(M0, z);
        } else if (i == 0) {
            if (e77Var.d != null && e77Var.a.j) {
                i77Var.b(xd6.M0(2131746601, null), z);
                i77Var.a(xd6.M0(2131746600, null), z);
                return;
            }
            i77Var.b(xd6.M0(2131748291, null), z);
            if (e77Var.a.j) {
                str = xd6.M0(2131748292, null);
            } else {
                str = "";
            }
            i77Var.a(str, z);
        } else if (i == 2) {
            i77Var.b(xd6.M0(2131748294, null), z);
            i77Var.a(xd6.M0(2131748295, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            hl.e0(this.f, new lk3(this, (byte) 28));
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
        b87 b87Var = this.d0;
        b87Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = b87Var.w;
        y81 y81Var = this.b;
        if (z2) {
            y81Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = hl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = hl.M(8.0f);
            y81Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(hl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = 0;
            y81Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - hl.M(6.0f)) - this.a0;
            if (y81Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y81Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y81Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y81Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                a77 a77Var = (a77) this.r.f.get(i4);
                if (b87Var.w) {
                    size = y81Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - hl.M(16.0f);
                }
                a77Var.d2 = size;
                a77Var.S1 = false;
                a77Var.M1 = true;
                jr jrVar = this.n;
                if (jrVar != null) {
                    jrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
