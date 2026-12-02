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
public final class p97 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final u97 F;
    public final FrameLayout G;
    public final u97 H;
    public final u97 I;
    public final int J;
    public final o17 K;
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
    public final w91 b;
    public int b0;
    public final c97 c;
    public boolean c0;
    public final ksb d;
    public final v97 d0;
    public final j97 e;
    public final ru f;
    public final l97 h;
    public final vr n;
    public v87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final i97 w;
    public final i97 x;
    public final a8 y;

    public p97(defpackage.v97 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.<init>(v97, android.content.Context, int):void");
    }

    public final t87 a(t87 t87Var) {
        o87 o87Var;
        x87 x87Var = this.d0.d;
        v87 v87Var = x87Var.a;
        if (v87Var != null) {
            LongSparseArray longSparseArray = v87Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (o87Var = (o87) x87Var.a.d.valueAt(0)) != null) {
                if (o87Var.i) {
                    if (t87Var != null) {
                        return t87Var;
                    }
                    qv1 qv1Var = x87Var.d;
                    if (qv1Var != null) {
                        return qv1Var.a;
                    }
                }
                return o87Var.h;
            }
            return (t87) x87Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        t87 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ru ruVar = this.f;
                if (i >= ruVar.getChildCount()) {
                    break;
                }
                childAt = ruVar.getChildAt(i);
                ko5 ko5Var = (ko5) childAt;
                if (ko5Var.getMessageObject() == null || (ko5Var.getMessageObject() != a && ko5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final o87 c(t87 t87Var) {
        if (t87Var.c1() != 0) {
            o87 o87Var = (o87) this.r.d.get(t87Var.c1());
            if (o87Var == null || (o87Var.d.size() > 1 && o87Var.d(t87Var) != null)) {
                return o87Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        t87 a;
        if (ld2Var != null && ld2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (ld2Var.getMessageObject() == a || ld2Var.getMessageObject().e1() == a.e1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        w91 w91Var = this.b;
        c97 c97Var = this.c;
        if (z) {
            c97Var.setTranslationY(0.0f);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            c97Var.setTranslationY(i);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + w91Var.getMeasuredHeight()) - ol.M(2.0f));
        }
        float x = w91Var.getX();
        ksb ksbVar = this.d;
        ksbVar.setTranslationX(x);
        ksbVar.setTranslationY(w91Var.getY());
    }

    public final void f() {
        v97 v97Var = this.d0;
        new b41(v97Var, v97Var.G).I(2131624012, pf6.M0(2131746151, null), pf6.M0(2131746150, null)).j();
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
            i97 i97Var = this.x;
            i97 i97Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (i97Var2 != null) {
                    i97Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(i97Var2, property, f6));
                }
                if (i97Var != null) {
                    i97Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(i97Var, property, f5));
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
                this.Q.setInterpolator(j63.h);
                this.Q.addListener(new ai4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (i97Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                i97Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                i97Var2.setVisibility(i3);
            }
            if (i97Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                i97Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                i97Var.setVisibility(i2);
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

    public final void h(ld2 ld2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            x87 x87Var = this.d0.d;
            if (!x87Var.n && (uRLSpan = x87Var.w) != null && (webPage = x87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        v97 v97Var = this.d0;
        x87 x87Var = v97Var.d;
        l97 l97Var = this.h;
        if (l97Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            t87 t87Var = (t87) this.r.f.get(i3);
            t87Var.M1 = true;
            t87Var.h2 = v97Var.a;
            boolean z = x87Var.k;
            TLRPC.Message message = t87Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                t87Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                t87Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = x87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = t87Var.k.media;
                        messageMedia2.webpage = x87Var.v;
                        boolean z2 = x87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        t87Var.y = null;
                        t87Var.o0();
                        t87Var.p0 = null;
                        t87Var.q0 = null;
                        t87Var.n0 = null;
                        t87Var.o0 = null;
                        t87Var.r0(true);
                        t87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (x87Var.l) {
                t87Var.z = null;
            } else {
                t87Var.k0();
            }
            if (t87Var.S3()) {
                w87 w87Var = (w87) t87Var.k.media;
                TLRPC.PollResults pollResults = w87Var.results;
                if (x87Var.l) {
                    i2 = 0;
                } else {
                    i2 = w87Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !x87Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            l97Var.U((o87) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        v97 v97Var = this.d0;
        boolean z = v97Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ru ruVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = ruVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < ruVar.getChildCount(); i4++) {
                View childAt = ruVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            v87 v87Var = this.r;
            if (v87Var != null && i3 != 0 && i3 <= v87Var.f.size()) {
                int d = z00.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (ruVar.getMeasuredHeight() - this.S) + d;
                int i5 = ol.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = ol.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - ol.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = cq1.z(getMeasuredHeight() - ol.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - ol.M(8.0f)), 2.0f, ol.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > ol.M(8.0f)) {
                this.T = ol.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(ol.M(8.0f) + ruVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = v97Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v97Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    p97 p97Var = p97.this;
                    int i6 = (int) ((p97Var.S * floatValue) + (i * f2));
                    p97Var.U = i6;
                    p97Var.e((p97Var.T * floatValue) + (f * f2), i6);
                }
            });
            v97Var.h.setDuration(250L);
            v97Var.h.setInterpolator(pc2.V);
            v97Var.h.addListener(new ae5(this, (byte) 18));
            ol.e3(v97Var.E, 50L);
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
        t87 t87Var;
        t87 t87Var2;
        v97 v97Var = this.d0;
        x87 x87Var = v97Var.d;
        if (this.a == 0) {
            j97 j97Var = this.e;
            if (j97Var.v - j97Var.u <= zg7.s1(v97Var.x).l4.W1.f()) {
                gsb gsbVar = j97Var.W;
                if (gsbVar != null) {
                    t87Var = ((ld2) gsbVar).getMessageObject();
                } else {
                    t87Var = null;
                }
                t87 a = a(t87Var);
                if (x87Var.d != null && j97Var.w()) {
                    x87Var.e = j97Var.u;
                    x87Var.f = j97Var.v;
                    if (a != null) {
                        qv1 qv1Var = x87Var.d;
                        if (qv1Var.m || (t87Var2 = qv1Var.a) == null || t87Var2.e1() != a.e1()) {
                            x87Var.d = qv1.b(x87Var.e, x87Var.f, a);
                            v97Var.b();
                        }
                    }
                }
                j97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        v97 v97Var = this.d0;
        TLRPC.User user = v97Var.n;
        x87 x87Var = v97Var.d;
        TLRPC.Chat chat = v97Var.r;
        c97 c97Var = this.c;
        int i = this.a;
        if (i == 1) {
            v87 v87Var = x87Var.b;
            if (v87Var == null) {
                size = 0;
            } else {
                size = v87Var.g.size();
            }
            c97Var.b(pf6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!x87Var.h) {
                if (x87Var.m) {
                    if (user != null) {
                        M0 = pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                    } else if (ne2.T(chat) && !chat.megagroup) {
                        M0 = pf6.M0(2131750530, null);
                    } else {
                        M0 = pf6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = pf6.M0(2131750533, null);
                } else {
                    M0 = pf6.M0(2131750532, null);
                }
            } else if (!x87Var.k) {
                if (user != null) {
                    M0 = pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = pf6.M0(2131750530, null);
                } else {
                    M0 = pf6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = pf6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name));
            } else if (ne2.T(chat) && !chat.megagroup) {
                M0 = pf6.M0(2131750533, null);
            } else {
                M0 = pf6.M0(2131750532, null);
            }
            c97Var.a(M0, z);
        } else if (i == 0) {
            if (x87Var.d != null && x87Var.a.j) {
                c97Var.b(pf6.M0(2131746596, null), z);
                c97Var.a(pf6.M0(2131746595, null), z);
                return;
            }
            c97Var.b(pf6.M0(2131748288, null), z);
            if (x87Var.a.j) {
                str = pf6.M0(2131748289, null);
            } else {
                str = "";
            }
            c97Var.a(str, z);
        } else if (i == 2) {
            c97Var.b(pf6.M0(2131748291, null), z);
            c97Var.a(pf6.M0(2131748292, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            ol.e0(this.f, new wl3(this, (byte) 28));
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
        v97 v97Var = this.d0;
        v97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = v97Var.w;
        w91 w91Var = this.b;
        if (z2) {
            w91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = ol.M(8.0f);
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = ol.M(8.0f);
            w91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(ol.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = 0;
            w91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - ol.M(6.0f)) - this.a0;
            if (w91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                w91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            w91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - w91Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                t87 t87Var = (t87) this.r.f.get(i4);
                if (v97Var.w) {
                    size = w91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - ol.M(16.0f);
                }
                t87Var.d2 = size;
                t87Var.S1 = false;
                t87Var.M1 = true;
                vr vrVar = this.n;
                if (vrVar != null) {
                    vrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
