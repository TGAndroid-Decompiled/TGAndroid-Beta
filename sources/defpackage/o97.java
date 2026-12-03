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
public final class o97 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final t97 F;
    public final FrameLayout G;
    public final t97 H;
    public final t97 I;
    public final int J;
    public final n17 K;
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
    public final b97 c;
    public boolean c0;
    public final jsb d;
    public final u97 d0;
    public final i97 e;
    public final ru f;
    public final k97 h;
    public final vr n;
    public u87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final h97 w;
    public final h97 x;
    public final a8 y;

    public o97(defpackage.u97 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o97.<init>(u97, android.content.Context, int):void");
    }

    public final s87 a(s87 s87Var) {
        n87 n87Var;
        w87 w87Var = this.d0.d;
        u87 u87Var = w87Var.a;
        if (u87Var != null) {
            LongSparseArray longSparseArray = u87Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (n87Var = (n87) w87Var.a.d.valueAt(0)) != null) {
                if (n87Var.i) {
                    if (s87Var != null) {
                        return s87Var;
                    }
                    qv1 qv1Var = w87Var.d;
                    if (qv1Var != null) {
                        return qv1Var.a;
                    }
                }
                return n87Var.h;
            }
            return (s87) w87Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        s87 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ru ruVar = this.f;
                if (i >= ruVar.getChildCount()) {
                    break;
                }
                childAt = ruVar.getChildAt(i);
                jo5 jo5Var = (jo5) childAt;
                if (jo5Var.getMessageObject() == null || (jo5Var.getMessageObject() != a && jo5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final n87 c(s87 s87Var) {
        if (s87Var.c1() != 0) {
            n87 n87Var = (n87) this.r.d.get(s87Var.c1());
            if (n87Var == null || (n87Var.d.size() > 1 && n87Var.d(s87Var) != null)) {
                return n87Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        s87 a;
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
        b97 b97Var = this.c;
        if (z) {
            b97Var.setTranslationY(0.0f);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            b97Var.setTranslationY(i);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + w91Var.getMeasuredHeight()) - ol.M(2.0f));
        }
        float x = w91Var.getX();
        jsb jsbVar = this.d;
        jsbVar.setTranslationX(x);
        jsbVar.setTranslationY(w91Var.getY());
    }

    public final void f() {
        u97 u97Var = this.d0;
        new b41(u97Var, u97Var.G).I(2131624012, of6.M0(2131746151, null), of6.M0(2131746150, null)).j();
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
            h97 h97Var = this.x;
            h97 h97Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (h97Var2 != null) {
                    h97Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(h97Var2, property, f6));
                }
                if (h97Var != null) {
                    h97Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(h97Var, property, f5));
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
                this.Q.addListener(new zh4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (h97Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                h97Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                h97Var2.setVisibility(i3);
            }
            if (h97Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                h97Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                h97Var.setVisibility(i2);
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
            w87 w87Var = this.d0.d;
            if (!w87Var.n && (uRLSpan = w87Var.w) != null && (webPage = w87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        u97 u97Var = this.d0;
        w87 w87Var = u97Var.d;
        k97 k97Var = this.h;
        if (k97Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            s87 s87Var = (s87) this.r.f.get(i3);
            s87Var.M1 = true;
            s87Var.h2 = u97Var.a;
            boolean z = w87Var.k;
            TLRPC.Message message = s87Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                s87Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                s87Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = w87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = s87Var.k.media;
                        messageMedia2.webpage = w87Var.v;
                        boolean z2 = w87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        s87Var.y = null;
                        s87Var.o0();
                        s87Var.p0 = null;
                        s87Var.q0 = null;
                        s87Var.n0 = null;
                        s87Var.o0 = null;
                        s87Var.r0(true);
                        s87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (w87Var.l) {
                s87Var.z = null;
            } else {
                s87Var.k0();
            }
            if (s87Var.S3()) {
                v87 v87Var = (v87) s87Var.k.media;
                TLRPC.PollResults pollResults = v87Var.results;
                if (w87Var.l) {
                    i2 = 0;
                } else {
                    i2 = v87Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !w87Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            k97Var.U((n87) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        u97 u97Var = this.d0;
        boolean z = u97Var.w;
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
            u87 u87Var = this.r;
            if (u87Var != null && i3 != 0 && i3 <= u87Var.f.size()) {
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
            ValueAnimator valueAnimator = u97Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            u97Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    o97 o97Var = o97.this;
                    int i6 = (int) ((o97Var.S * floatValue) + (i * f2));
                    o97Var.U = i6;
                    o97Var.e((o97Var.T * floatValue) + (f * f2), i6);
                }
            });
            u97Var.h.setDuration(250L);
            u97Var.h.setInterpolator(pc2.V);
            u97Var.h.addListener(new zd5(this, (byte) 18));
            ol.e3(u97Var.E, 50L);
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
        s87 s87Var;
        s87 s87Var2;
        u97 u97Var = this.d0;
        w87 w87Var = u97Var.d;
        if (this.a == 0) {
            i97 i97Var = this.e;
            if (i97Var.v - i97Var.u <= yg7.s1(u97Var.x).l4.X1.f()) {
                fsb fsbVar = i97Var.W;
                if (fsbVar != null) {
                    s87Var = ((ld2) fsbVar).getMessageObject();
                } else {
                    s87Var = null;
                }
                s87 a = a(s87Var);
                if (w87Var.d != null && i97Var.w()) {
                    w87Var.e = i97Var.u;
                    w87Var.f = i97Var.v;
                    if (a != null) {
                        qv1 qv1Var = w87Var.d;
                        if (qv1Var.m || (s87Var2 = qv1Var.a) == null || s87Var2.e1() != a.e1()) {
                            w87Var.d = qv1.b(w87Var.e, w87Var.f, a);
                            u97Var.b();
                        }
                    }
                }
                i97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        u97 u97Var = this.d0;
        TLRPC.User user = u97Var.n;
        w87 w87Var = u97Var.d;
        TLRPC.Chat chat = u97Var.r;
        b97 b97Var = this.c;
        int i = this.a;
        if (i == 1) {
            u87 u87Var = w87Var.b;
            if (u87Var == null) {
                size = 0;
            } else {
                size = u87Var.g.size();
            }
            b97Var.b(of6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!w87Var.h) {
                if (w87Var.m) {
                    if (user != null) {
                        M0 = of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                    } else if (ne2.T(chat) && !chat.megagroup) {
                        M0 = of6.M0(2131750530, null);
                    } else {
                        M0 = of6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = of6.M0(2131750533, null);
                } else {
                    M0 = of6.M0(2131750532, null);
                }
            } else if (!w87Var.k) {
                if (user != null) {
                    M0 = of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name));
                } else if (ne2.T(chat) && !chat.megagroup) {
                    M0 = of6.M0(2131750530, null);
                } else {
                    M0 = of6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = of6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name));
            } else if (ne2.T(chat) && !chat.megagroup) {
                M0 = of6.M0(2131750533, null);
            } else {
                M0 = of6.M0(2131750532, null);
            }
            b97Var.a(M0, z);
        } else if (i == 0) {
            if (w87Var.d != null && w87Var.a.j) {
                b97Var.b(of6.M0(2131746596, null), z);
                b97Var.a(of6.M0(2131746595, null), z);
                return;
            }
            b97Var.b(of6.M0(2131748288, null), z);
            if (w87Var.a.j) {
                str = of6.M0(2131748289, null);
            } else {
                str = "";
            }
            b97Var.a(str, z);
        } else if (i == 2) {
            b97Var.b(of6.M0(2131748291, null), z);
            b97Var.a(of6.M0(2131748292, null), z);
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
        u97 u97Var = this.d0;
        u97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = u97Var.w;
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
                s87 s87Var = (s87) this.r.f.get(i4);
                if (u97Var.w) {
                    size = w91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - ol.M(16.0f);
                }
                s87Var.d2 = size;
                s87Var.S1 = false;
                s87Var.M1 = true;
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
