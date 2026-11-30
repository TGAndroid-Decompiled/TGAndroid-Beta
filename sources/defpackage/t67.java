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
public final class t67 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final y67 F;
    public final FrameLayout G;
    public final y67 H;
    public final y67 I;
    public final int J;
    public final vy6 K;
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
    public final g67 c;
    public boolean c0;
    public final bpb d;
    public final z67 d0;
    public final n67 e;
    public final fu f;
    public final p67 h;
    public final jr n;
    public a67 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final m67 w;
    public final m67 x;
    public final a8 y;

    public t67(defpackage.z67 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t67.<init>(z67, android.content.Context, int):void");
    }

    public final y57 a(y57 y57Var) {
        t57 t57Var;
        c67 c67Var = this.d0.d;
        a67 a67Var = c67Var.a;
        if (a67Var != null) {
            LongSparseArray longSparseArray = a67Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (t57Var = (t57) c67Var.a.d.valueAt(0)) != null) {
                if (t57Var.i) {
                    if (y57Var != null) {
                        return y57Var;
                    }
                    ru1 ru1Var = c67Var.d;
                    if (ru1Var != null) {
                        return ru1Var.a;
                    }
                }
                return t57Var.h;
            }
            return (y57) c67Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        y57 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                fu fuVar = this.f;
                if (i >= fuVar.getChildCount()) {
                    break;
                }
                childAt = fuVar.getChildAt(i);
                ol5 ol5Var = (ol5) childAt;
                if (ol5Var.getMessageObject() == null || (ol5Var.getMessageObject() != a && ol5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final t57 c(y57 y57Var) {
        if (y57Var.c1() != 0) {
            t57 t57Var = (t57) this.r.d.get(y57Var.c1());
            if (t57Var == null || (t57Var.d.size() > 1 && t57Var.d(y57Var) != null)) {
                return t57Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(ec2 ec2Var) {
        y57 a;
        if (ec2Var != null && ec2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (ec2Var.getMessageObject() == a || ec2Var.getMessageObject().e1() == a.e1()) {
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
        g67 g67Var = this.c;
        if (z) {
            g67Var.setTranslationY(0.0f);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            g67Var.setTranslationY(i);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y81Var.getMeasuredHeight()) - gl.M(2.0f));
        }
        float x = y81Var.getX();
        bpb bpbVar = this.d;
        bpbVar.setTranslationX(x);
        bpbVar.setTranslationY(y81Var.getY());
    }

    public final void f() {
        z67 z67Var = this.d0;
        new e31(z67Var, z67Var.G).I(2131624012, sc6.M0(2131746156, null), sc6.M0(2131746155, null)).j();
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
            m67 m67Var = this.x;
            m67 m67Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (m67Var2 != null) {
                    m67Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(m67Var2, property, f6));
                }
                if (m67Var != null) {
                    m67Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(m67Var, property, f5));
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
                this.Q.setInterpolator(t43.h);
                this.Q.addListener(new dg4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (m67Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                m67Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                m67Var2.setVisibility(i3);
            }
            if (m67Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                m67Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                m67Var.setVisibility(i2);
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

    public final void h(ec2 ec2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            c67 c67Var = this.d0.d;
            if (!c67Var.n && (uRLSpan = c67Var.w) != null && (webPage = c67Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ec2Var.t3(uRLSpan);
                return;
            }
        }
        ec2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        z67 z67Var = this.d0;
        c67 c67Var = z67Var.d;
        p67 p67Var = this.h;
        if (p67Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            y57 y57Var = (y57) this.r.f.get(i3);
            y57Var.M1 = true;
            y57Var.h2 = z67Var.a;
            boolean z = c67Var.k;
            TLRPC.Message message = y57Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                y57Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                y57Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = c67Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = y57Var.k.media;
                        messageMedia2.webpage = c67Var.v;
                        boolean z2 = c67Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        y57Var.y = null;
                        y57Var.o0();
                        y57Var.p0 = null;
                        y57Var.q0 = null;
                        y57Var.n0 = null;
                        y57Var.o0 = null;
                        y57Var.r0(true);
                        y57Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (c67Var.l) {
                y57Var.z = null;
            } else {
                y57Var.k0();
            }
            if (y57Var.S3()) {
                b67 b67Var = (b67) y57Var.k.media;
                TLRPC.PollResults pollResults = b67Var.results;
                if (c67Var.l) {
                    i2 = 0;
                } else {
                    i2 = b67Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !c67Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            p67Var.U((t57) this.r.d.valueAt(i5));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        z67 z67Var = this.d0;
        boolean z = z67Var.w;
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
            a67 a67Var = this.r;
            if (a67Var != null && i3 != 0 && i3 <= a67Var.f.size()) {
                int d = b00.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (fuVar.getMeasuredHeight() - this.S) + d;
                int i5 = gl.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = gl.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - gl.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = dp1.z(getMeasuredHeight() - gl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - gl.M(8.0f)), 2.0f, gl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > gl.M(8.0f)) {
                this.T = gl.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(gl.M(8.0f) + fuVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = z67Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            z67Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    t67 t67Var = t67.this;
                    int i6 = (int) ((t67Var.S * floatValue) + (i * f2));
                    t67Var.U = i6;
                    t67Var.e((t67Var.T * floatValue) + (f * f2), i6);
                }
            });
            z67Var.h.setDuration(250L);
            z67Var.h.setInterpolator(ib2.V);
            z67Var.h.addListener(new yd5(this, (byte) 16));
            gl.e3(z67Var.E, 50L);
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
        y57 y57Var;
        y57 y57Var2;
        z67 z67Var = this.d0;
        c67 c67Var = z67Var.d;
        if (this.a == 0) {
            n67 n67Var = this.e;
            if (n67Var.v - n67Var.u <= ce7.s1(z67Var.x).l4.V1.f()) {
                xob xobVar = n67Var.W;
                if (xobVar != null) {
                    y57Var = ((ec2) xobVar).getMessageObject();
                } else {
                    y57Var = null;
                }
                y57 a = a(y57Var);
                if (c67Var.d != null && n67Var.w()) {
                    c67Var.e = n67Var.u;
                    c67Var.f = n67Var.v;
                    if (a != null) {
                        ru1 ru1Var = c67Var.d;
                        if (ru1Var.m || (y57Var2 = ru1Var.a) == null || y57Var2.e1() != a.e1()) {
                            c67Var.d = ru1.b(c67Var.e, c67Var.f, a);
                            z67Var.b();
                        }
                    }
                }
                n67Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        z67 z67Var = this.d0;
        TLRPC.User user = z67Var.n;
        c67 c67Var = z67Var.d;
        TLRPC.Chat chat = z67Var.r;
        g67 g67Var = this.c;
        int i = this.a;
        if (i == 1) {
            a67 a67Var = c67Var.b;
            if (a67Var == null) {
                size = 0;
            } else {
                size = a67Var.g.size();
            }
            g67Var.b(sc6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!c67Var.h) {
                if (c67Var.m) {
                    if (user != null) {
                        M0 = sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name));
                    } else if (fd2.T(chat) && !chat.megagroup) {
                        M0 = sc6.M0(2131750530, null);
                    } else {
                        M0 = sc6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name));
                } else if (fd2.T(chat) && !chat.megagroup) {
                    M0 = sc6.M0(2131750533, null);
                } else {
                    M0 = sc6.M0(2131750532, null);
                }
            } else if (!c67Var.k) {
                if (user != null) {
                    M0 = sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name));
                } else if (fd2.T(chat) && !chat.megagroup) {
                    M0 = sc6.M0(2131750530, null);
                } else {
                    M0 = sc6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = sc6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, uv2.m(0, user.first_name, user.last_name));
            } else if (fd2.T(chat) && !chat.megagroup) {
                M0 = sc6.M0(2131750533, null);
            } else {
                M0 = sc6.M0(2131750532, null);
            }
            g67Var.a(M0, z);
        } else if (i == 0) {
            if (c67Var.d != null && c67Var.a.j) {
                g67Var.b(sc6.M0(2131746601, null), z);
                g67Var.a(sc6.M0(2131746600, null), z);
                return;
            }
            g67Var.b(sc6.M0(2131748291, null), z);
            if (c67Var.a.j) {
                str = sc6.M0(2131748292, null);
            } else {
                str = "";
            }
            g67Var.a(str, z);
        } else if (i == 2) {
            g67Var.b(sc6.M0(2131748294, null), z);
            g67Var.a(sc6.M0(2131748295, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            gl.e0(this.f, new ik3(this, (byte) 28));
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
        z67 z67Var = this.d0;
        z67Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = z67Var.w;
        y81 y81Var = this.b;
        if (z2) {
            y81Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = gl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = gl.M(8.0f);
            y81Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(gl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = 0;
            y81Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - gl.M(6.0f)) - this.a0;
            if (y81Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y81Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y81Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y81Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                y57 y57Var = (y57) this.r.f.get(i4);
                if (z67Var.w) {
                    size = y81Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - gl.M(16.0f);
                }
                y57Var.d2 = size;
                y57Var.S1 = false;
                y57Var.M1 = true;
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
