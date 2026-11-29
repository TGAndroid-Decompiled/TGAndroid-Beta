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
public final class n77 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final s77 F;
    public final FrameLayout G;
    public final s77 H;
    public final s77 I;
    public final int J;
    public final oz6 K;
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
    public final y91 b;
    public int b0;
    public final a77 c;
    public boolean c0;
    public final npb d;
    public final t77 d0;
    public final h77 e;
    public final fv f;
    public final j77 h;
    public final js n;
    public u67 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final g77 w;
    public final g77 x;
    public final a8 y;

    public n77(defpackage.t77 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n77.<init>(t77, android.content.Context, int):void");
    }

    public final s67 a(s67 s67Var) {
        n67 n67Var;
        w67 w67Var = this.d0.d;
        u67 u67Var = w67Var.a;
        if (u67Var != null) {
            LongSparseArray longSparseArray = u67Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (n67Var = (n67) w67Var.a.d.valueAt(0)) != null) {
                if (n67Var.i) {
                    if (s67Var != null) {
                        return s67Var;
                    }
                    ov1 ov1Var = w67Var.d;
                    if (ov1Var != null) {
                        return ov1Var.a;
                    }
                }
                return n67Var.h;
            }
            return (s67) w67Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        s67 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                fv fvVar = this.f;
                if (i >= fvVar.getChildCount()) {
                    break;
                }
                childAt = fvVar.getChildAt(i);
                jm5 jm5Var = (jm5) childAt;
                if (jm5Var.getMessageObject() == null || (jm5Var.getMessageObject() != a && jm5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final n67 c(s67 s67Var) {
        if (s67Var.c1() != 0) {
            n67 n67Var = (n67) this.r.d.get(s67Var.c1());
            if (n67Var == null || (n67Var.d.size() > 1 && n67Var.d(s67Var) != null)) {
                return n67Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(bd2 bd2Var) {
        s67 a;
        if (bd2Var != null && bd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (bd2Var.getMessageObject() == a || bd2Var.getMessageObject().e1() == a.e1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        y91 y91Var = this.b;
        a77 a77Var = this.c;
        if (z) {
            a77Var.setTranslationY(0.0f);
            y91Var.invalidateOutline();
            y91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            a77Var.setTranslationY(i);
            y91Var.invalidateOutline();
            y91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y91Var.getMeasuredHeight()) - hm.L(2.0f));
        }
        float x = y91Var.getX();
        npb npbVar = this.d;
        npbVar.setTranslationX(x);
        npbVar.setTranslationY(y91Var.getY());
    }

    public final void f() {
        t77 t77Var = this.d0;
        new d41(t77Var, t77Var.G).I(2131624012, nd6.M0(2131746132, null), nd6.M0(2131746131, null)).j();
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
            g77 g77Var = this.x;
            g77 g77Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (g77Var2 != null) {
                    g77Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(g77Var2, property, f6));
                }
                if (g77Var != null) {
                    g77Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(g77Var, property, f5));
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
                this.Q.setInterpolator(r53.h);
                this.Q.addListener(new kg4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (g77Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                g77Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                g77Var2.setVisibility(i3);
            }
            if (g77Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                g77Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                g77Var.setVisibility(i2);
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

    public final void h(bd2 bd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            w67 w67Var = this.d0.d;
            if (!w67Var.n && (uRLSpan = w67Var.w) != null && (webPage = w67Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                bd2Var.t3(uRLSpan);
                return;
            }
        }
        bd2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        t77 t77Var = this.d0;
        w67 w67Var = t77Var.d;
        j77 j77Var = this.h;
        if (j77Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            s67 s67Var = (s67) this.r.f.get(i3);
            s67Var.M1 = true;
            s67Var.h2 = t77Var.a;
            boolean z = w67Var.k;
            TLRPC.Message message = s67Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                s67Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                s67Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = w67Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = s67Var.k.media;
                        messageMedia2.webpage = w67Var.v;
                        boolean z2 = w67Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        s67Var.y = null;
                        s67Var.o0();
                        s67Var.p0 = null;
                        s67Var.q0 = null;
                        s67Var.n0 = null;
                        s67Var.o0 = null;
                        s67Var.r0(true);
                        s67Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (w67Var.l) {
                s67Var.z = null;
            } else {
                s67Var.k0();
            }
            if (s67Var.S3()) {
                v67 v67Var = (v67) s67Var.k.media;
                TLRPC.PollResults pollResults = v67Var.results;
                if (w67Var.l) {
                    i2 = 0;
                } else {
                    i2 = v67Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !w67Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            j77Var.U((n67) this.r.d.valueAt(i5));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        t77 t77Var = this.d0;
        boolean z = t77Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        fv fvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = fvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < fvVar.getChildCount(); i4++) {
                View childAt = fvVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            u67 u67Var = this.r;
            if (u67Var != null && i3 != 0 && i3 <= u67Var.f.size()) {
                int d = b10.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (fvVar.getMeasuredHeight() - this.S) + d;
                int i5 = hm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = hm.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - hm.L(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = bq1.z(getMeasuredHeight() - hm.L(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - hm.L(8.0f)), 2.0f, hm.L(8.0f)) - this.S;
            this.T = z2;
            if (z2 > hm.L(8.0f)) {
                this.T = hm.L(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(hm.L(8.0f) + fvVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = t77Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            t77Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    n77 n77Var = n77.this;
                    int i6 = (int) ((n77Var.S * floatValue) + (i * f2));
                    n77Var.U = i6;
                    n77Var.e((n77Var.T * floatValue) + (f * f2), i6);
                }
            });
            t77Var.h.setDuration(250L);
            t77Var.h.setInterpolator(fc2.V);
            t77Var.h.addListener(new zb5(this, (byte) 18));
            hm.d3(t77Var.E, 50L);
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
        s67 s67Var;
        s67 s67Var2;
        t77 t77Var = this.d0;
        w67 w67Var = t77Var.d;
        if (this.a == 0) {
            h77 h77Var = this.e;
            if (h77Var.v - h77Var.u <= ye7.t1(t77Var.x).m4.V1.f()) {
                jpb jpbVar = h77Var.W;
                if (jpbVar != null) {
                    s67Var = ((bd2) jpbVar).getMessageObject();
                } else {
                    s67Var = null;
                }
                s67 a = a(s67Var);
                if (w67Var.d != null && h77Var.w()) {
                    w67Var.e = h77Var.u;
                    w67Var.f = h77Var.v;
                    if (a != null) {
                        ov1 ov1Var = w67Var.d;
                        if (ov1Var.m || (s67Var2 = ov1Var.a) == null || s67Var2.e1() != a.e1()) {
                            w67Var.d = ov1.b(w67Var.e, w67Var.f, a);
                            t77Var.b();
                        }
                    }
                }
                h77Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        t77 t77Var = this.d0;
        TLRPC.User user = t77Var.n;
        w67 w67Var = t77Var.d;
        TLRPC.Chat chat = t77Var.r;
        a77 a77Var = this.c;
        int i = this.a;
        if (i == 1) {
            u67 u67Var = w67Var.b;
            if (u67Var == null) {
                size = 0;
            } else {
                size = u67Var.g.size();
            }
            a77Var.b(nd6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!w67Var.h) {
                if (w67Var.m) {
                    if (user != null) {
                        M0 = nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name));
                    } else if (de2.T(chat) && !chat.megagroup) {
                        M0 = nd6.M0(2131750506, null);
                    } else {
                        M0 = nd6.M0(2131750505, null);
                    }
                } else if (user != null) {
                    M0 = nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name));
                } else if (de2.T(chat) && !chat.megagroup) {
                    M0 = nd6.M0(2131750509, null);
                } else {
                    M0 = nd6.M0(2131750508, null);
                }
            } else if (!w67Var.k) {
                if (user != null) {
                    M0 = nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name));
                } else if (de2.T(chat) && !chat.megagroup) {
                    M0 = nd6.M0(2131750506, null);
                } else {
                    M0 = nd6.M0(2131750505, null);
                }
            } else if (user != null) {
                M0 = nd6.a0("ForwardPreviewSendersNameHidden", null, 2131750510, rw2.m(0, user.first_name, user.last_name));
            } else if (de2.T(chat) && !chat.megagroup) {
                M0 = nd6.M0(2131750509, null);
            } else {
                M0 = nd6.M0(2131750508, null);
            }
            a77Var.a(M0, z);
        } else if (i == 0) {
            if (w67Var.d != null && w67Var.a.j) {
                a77Var.b(nd6.M0(2131746577, null), z);
                a77Var.a(nd6.M0(2131746576, null), z);
                return;
            }
            a77Var.b(nd6.M0(2131748267, null), z);
            if (w67Var.a.j) {
                str = nd6.M0(2131748268, null);
            } else {
                str = "";
            }
            a77Var.a(str, z);
        } else if (i == 2) {
            a77Var.b(nd6.M0(2131748270, null), z);
            a77Var.a(nd6.M0(2131748271, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            hm.d0(this.f, new gl3(this, (byte) 28));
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
        t77 t77Var = this.d0;
        t77Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = t77Var.w;
        y91 y91Var = this.b;
        if (z2) {
            y91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).topMargin = hm.L(8.0f);
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).bottomMargin = hm.L(8.0f);
            y91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(hm.L(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).bottomMargin = 0;
            y91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - hm.L(6.0f)) - this.a0;
            if (y91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y91Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                s67 s67Var = (s67) this.r.f.get(i4);
                if (t77Var.w) {
                    size = y91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - hm.L(16.0f);
                }
                s67Var.d2 = size;
                s67Var.S1 = false;
                s67Var.M1 = true;
                js jsVar = this.n;
                if (jsVar != null) {
                    jsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
