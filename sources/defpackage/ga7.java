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
public final class ga7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final la7 F;
    public final FrameLayout G;
    public final la7 H;
    public final la7 I;
    public final int J;
    public final f27 K;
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
    public final ca1 b;
    public int b0;
    public final t97 c;
    public boolean c0;
    public final eub d;
    public final ma7 d0;
    public final aa7 e;
    public final xu f;
    public final ca7 h;
    public final bs n;
    public m97 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final z97 w;
    public final z97 x;
    public final c8 y;

    public ga7(defpackage.ma7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.<init>(ma7, android.content.Context, int):void");
    }

    public final k97 a(k97 k97Var) {
        f97 f97Var;
        o97 o97Var = this.d0.d;
        m97 m97Var = o97Var.a;
        if (m97Var != null) {
            LongSparseArray longSparseArray = m97Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (f97Var = (f97) o97Var.a.d.valueAt(0)) != null) {
                if (f97Var.i) {
                    if (k97Var != null) {
                        return k97Var;
                    }
                    vv1 vv1Var = o97Var.d;
                    if (vv1Var != null) {
                        return vv1Var.a;
                    }
                }
                return f97Var.h;
            }
            return (k97) o97Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        k97 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                xu xuVar = this.f;
                if (i >= xuVar.getChildCount()) {
                    break;
                }
                childAt = xuVar.getChildAt(i);
                yo5 yo5Var = (yo5) childAt;
                if (yo5Var.getMessageObject() == null || (yo5Var.getMessageObject() != a && yo5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final f97 c(k97 k97Var) {
        if (k97Var.d1() != 0) {
            f97 f97Var = (f97) this.r.d.get(k97Var.d1());
            if (f97Var == null || (f97Var.d.size() > 1 && f97Var.d(k97Var) != null)) {
                return f97Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(qd2 qd2Var) {
        k97 a;
        if (qd2Var != null && qd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (qd2Var.getMessageObject() == a || qd2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ca1 ca1Var = this.b;
        t97 t97Var = this.c;
        if (z) {
            t97Var.setTranslationY(0.0f);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            t97Var.setTranslationY(i);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ca1Var.getMeasuredHeight()) - ul.M(2.0f));
        }
        float x = ca1Var.getX();
        eub eubVar = this.d;
        eubVar.setTranslationX(x);
        eubVar.setTranslationY(ca1Var.getY());
    }

    public final void f() {
        ma7 ma7Var = this.d0;
        new h41(ma7Var, ma7Var.G).I(2131624012, fg6.M0(2131746112, null), fg6.M0(2131746111, null)).j();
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
            c8 c8Var = this.E;
            c8 c8Var2 = this.y;
            z97 z97Var = this.x;
            z97 z97Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (z97Var2 != null) {
                    z97Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(z97Var2, property, f6));
                }
                if (z97Var != null) {
                    z97Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(z97Var, property, f5));
                }
                if (c8Var2 != null) {
                    c8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var2, property, f4));
                }
                if (c8Var != null) {
                    c8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var, property, f7));
                }
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(n63.h);
                this.Q.addListener(new oi4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (z97Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                z97Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                z97Var2.setVisibility(i3);
            }
            if (z97Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                z97Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                z97Var.setVisibility(i2);
            }
            if (c8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                c8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                c8Var2.setVisibility(i);
            }
            if (c8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                c8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                c8Var.setVisibility(i4);
            }
        }
    }

    public final void h(qd2 qd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            o97 o97Var = this.d0.d;
            if (!o97Var.n && (uRLSpan = o97Var.w) != null && (webPage = o97Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                qd2Var.q3(uRLSpan);
                return;
            }
        }
        qd2Var.q3(null);
    }

    public final void i() {
        int i;
        int i2;
        ma7 ma7Var = this.d0;
        o97 o97Var = ma7Var.d;
        ca7 ca7Var = this.h;
        if (ca7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            k97 k97Var = (k97) this.r.f.get(i3);
            k97Var.M1 = true;
            k97Var.h2 = ma7Var.a;
            boolean z = o97Var.k;
            TLRPC.Message message = k97Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                k97Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                k97Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = o97Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = k97Var.k.media;
                        messageMedia2.webpage = o97Var.v;
                        boolean z2 = o97Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        k97Var.y = null;
                        k97Var.o0();
                        k97Var.p0 = null;
                        k97Var.q0 = null;
                        k97Var.n0 = null;
                        k97Var.o0 = null;
                        k97Var.r0(true);
                        k97Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (o97Var.l) {
                k97Var.z = null;
            } else {
                k97Var.k0();
            }
            if (k97Var.T3()) {
                n97 n97Var = (n97) k97Var.k.media;
                TLRPC.PollResults pollResults = n97Var.results;
                if (o97Var.l) {
                    i2 = 0;
                } else {
                    i2 = n97Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !o97Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            ca7Var.U((f97) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        ma7 ma7Var = this.d0;
        boolean z = ma7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        xu xuVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = xuVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < xuVar.getChildCount(); i4++) {
                View childAt = xuVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            m97 m97Var = this.r;
            if (m97Var != null && i3 != 0 && i3 <= m97Var.f.size()) {
                int d = f10.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (xuVar.getMeasuredHeight() - this.S) + d;
                int i5 = ul.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = ul.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - ul.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float y = iq1.y(getMeasuredHeight() - ul.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - ul.M(8.0f)), 2.0f, ul.M(8.0f)) - this.S;
            this.T = y;
            if (y > ul.M(8.0f)) {
                this.T = ul.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(ul.M(8.0f) + xuVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = ma7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ma7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    ga7 ga7Var = ga7.this;
                    int i6 = (int) ((ga7Var.S * floatValue) + (i * f2));
                    ga7Var.U = i6;
                    ga7Var.e((ga7Var.T * floatValue) + (f * f2), i6);
                }
            });
            ma7Var.h.setDuration(250L);
            ma7Var.h.setInterpolator(uc2.V);
            ma7Var.h.addListener(new xw4(this, (byte) 22));
            ul.f3(ma7Var.E, 50L);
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
        k97 k97Var;
        k97 k97Var2;
        ma7 ma7Var = this.d0;
        o97 o97Var = ma7Var.d;
        if (this.a == 0) {
            aa7 aa7Var = this.e;
            if (aa7Var.v - aa7Var.u <= qh7.s1(ma7Var.x).n4.Y1.f()) {
                aub aubVar = aa7Var.W;
                if (aubVar != null) {
                    k97Var = ((qd2) aubVar).getMessageObject();
                } else {
                    k97Var = null;
                }
                k97 a = a(k97Var);
                if (o97Var.d != null && aa7Var.w()) {
                    o97Var.e = aa7Var.u;
                    o97Var.f = aa7Var.v;
                    if (a != null) {
                        vv1 vv1Var = o97Var.d;
                        if (vv1Var.m || (k97Var2 = vv1Var.a) == null || k97Var2.f1() != a.f1()) {
                            o97Var.d = vv1.b(o97Var.e, o97Var.f, a);
                            ma7Var.b();
                        }
                    }
                }
                aa7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        ma7 ma7Var = this.d0;
        TLRPC.User user = ma7Var.n;
        o97 o97Var = ma7Var.d;
        TLRPC.Chat chat = ma7Var.r;
        t97 t97Var = this.c;
        int i = this.a;
        if (i == 1) {
            m97 m97Var = o97Var.b;
            if (m97Var == null) {
                size = 0;
            } else {
                size = m97Var.g.size();
            }
            t97Var.b(fg6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!o97Var.h) {
                if (o97Var.m) {
                    if (user != null) {
                        M0 = fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name));
                    } else if (se2.T(chat) && !chat.megagroup) {
                        M0 = fg6.M0(2131750531, null);
                    } else {
                        M0 = fg6.M0(2131750530, null);
                    }
                } else if (user != null) {
                    M0 = fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name));
                } else if (se2.T(chat) && !chat.megagroup) {
                    M0 = fg6.M0(2131750534, null);
                } else {
                    M0 = fg6.M0(2131750533, null);
                }
            } else if (!o97Var.k) {
                if (user != null) {
                    M0 = fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name));
                } else if (se2.T(chat) && !chat.megagroup) {
                    M0 = fg6.M0(2131750531, null);
                } else {
                    M0 = fg6.M0(2131750530, null);
                }
            } else if (user != null) {
                M0 = fg6.a0("ForwardPreviewSendersNameHidden", null, 2131750535, nx2.m(0, user.first_name, user.last_name));
            } else if (se2.T(chat) && !chat.megagroup) {
                M0 = fg6.M0(2131750534, null);
            } else {
                M0 = fg6.M0(2131750533, null);
            }
            t97Var.a(M0, z);
        } else if (i == 0) {
            if (o97Var.d != null && o97Var.a.j) {
                t97Var.b(fg6.M0(2131746557, null), z);
                t97Var.a(fg6.M0(2131746556, null), z);
                return;
            }
            t97Var.b(fg6.M0(2131748289, null), z);
            if (o97Var.a.j) {
                str = fg6.M0(2131748290, null);
            } else {
                str = "";
            }
            t97Var.a(str, z);
        } else if (i == 2) {
            t97Var.b(fg6.M0(2131748292, null), z);
            t97Var.a(fg6.M0(2131748293, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            ul.e0(this.f, new cm3(this, (byte) 28));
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
        ma7 ma7Var = this.d0;
        ma7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = ma7Var.w;
        ca1 ca1Var = this.b;
        if (z2) {
            ca1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = ul.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = ul.M(8.0f);
            ca1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(ul.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = 0;
            ca1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - ul.M(6.0f)) - this.a0;
            if (ca1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ca1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ca1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ca1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                k97 k97Var = (k97) this.r.f.get(i4);
                if (ma7Var.w) {
                    size = ca1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - ul.M(16.0f);
                }
                k97Var.d2 = size;
                k97Var.S1 = false;
                k97Var.M1 = true;
                bs bsVar = this.n;
                if (bsVar != null) {
                    bsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
