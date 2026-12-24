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
public final class bd7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final gd7 F;
    public final FrameLayout G;
    public final gd7 H;
    public final gd7 I;
    public final int J;
    public final b57 K;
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
    public final ha1 b;
    public int b0;
    public final nc7 c;
    public boolean c0;
    public final bzb d;
    public final hd7 d0;
    public final vc7 e;
    public final cv f;
    public final xc7 h;
    public final js n;
    public hc7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final uc7 w;
    public final uc7 x;
    public final c8 y;

    public bd7(defpackage.hd7 r37, android.content.Context r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd7.<init>(hd7, android.content.Context, int):void");
    }

    public final fc7 a(fc7 fc7Var) {
        ac7 ac7Var;
        jc7 jc7Var = this.d0.d;
        hc7 hc7Var = jc7Var.a;
        if (hc7Var != null) {
            LongSparseArray longSparseArray = hc7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (ac7Var = (ac7) jc7Var.a.d.valueAt(0)) != null) {
                if (ac7Var.i) {
                    if (fc7Var != null) {
                        return fc7Var;
                    }
                    ov1 ov1Var = jc7Var.d;
                    if (ov1Var != null) {
                        return ov1Var.a;
                    }
                }
                return ac7Var.h;
            }
            return (fc7) jc7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        fc7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                mr5 mr5Var = (mr5) childAt;
                if (mr5Var.getMessageObject() == null || (mr5Var.getMessageObject() != a && mr5Var.getMessageObject().i1() != a.i1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final ac7 c(fc7 fc7Var) {
        if (fc7Var.g1() != 0) {
            ac7 ac7Var = (ac7) this.r.d.get(fc7Var.g1());
            if (ac7Var == null || (ac7Var.d.size() > 1 && ac7Var.e(fc7Var) != null)) {
                return ac7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        fc7 a;
        if (yd2Var != null && yd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (yd2Var.getMessageObject() == a || yd2Var.getMessageObject().i1() == a.i1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        nc7 nc7Var = this.c;
        if (z) {
            nc7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            nc7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ha1Var.getX();
        bzb bzbVar = this.d;
        bzbVar.setTranslationX(x);
        bzbVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        hd7 hd7Var = this.d0;
        new j41(hd7Var, hd7Var.G).I(2131624012, wi6.M0(2131746029, null), wi6.M0(2131746028, null)).j();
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
            uc7 uc7Var = this.x;
            uc7 uc7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (uc7Var2 != null) {
                    uc7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(uc7Var2, property, f6));
                }
                if (uc7Var != null) {
                    uc7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(uc7Var, property, f5));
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
                this.Q.setInterpolator(a73.h);
                this.Q.addListener(new xk4((byte) 13, this, z));
                this.Q.start();
                return;
            }
            if (uc7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                uc7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                uc7Var2.setVisibility(i3);
            }
            if (uc7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                uc7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                uc7Var.setVisibility(i2);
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

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            jc7 jc7Var = this.d0.d;
            if (!jc7Var.n && (uRLSpan = jc7Var.w) != null && (webPage = jc7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.E3(uRLSpan);
                return;
            }
        }
        yd2Var.E3(null);
    }

    public final void i() {
        int i;
        int i2;
        hd7 hd7Var = this.d0;
        jc7 jc7Var = hd7Var.d;
        xc7 xc7Var = this.h;
        if (xc7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            fc7 fc7Var = (fc7) this.r.f.get(i3);
            fc7Var.M1 = true;
            fc7Var.i2 = hd7Var.a;
            boolean z = jc7Var.k;
            TLRPC.Message message = fc7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                fc7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                fc7Var.h2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = jc7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = fc7Var.k.media;
                        messageMedia2.webpage = jc7Var.v;
                        boolean z2 = jc7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        fc7Var.y = null;
                        fc7Var.p0();
                        fc7Var.p0 = null;
                        fc7Var.q0 = null;
                        fc7Var.n0 = null;
                        fc7Var.o0 = null;
                        fc7Var.s0(true);
                        fc7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (jc7Var.l) {
                fc7Var.z = null;
            } else {
                fc7Var.l0();
            }
            if (fc7Var.c4()) {
                ic7 ic7Var = (ic7) fc7Var.k.media;
                TLRPC.PollResults pollResults = ic7Var.results;
                if (jc7Var.l) {
                    i2 = 0;
                } else {
                    i2 = ic7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !jc7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            xc7Var.U((ac7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        hd7 hd7Var = this.d0;
        boolean z = hd7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < cvVar.getChildCount(); i4++) {
                View childAt = cvVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            hc7 hc7Var = this.r;
            if (hc7Var != null && i3 != 0 && i3 <= hc7Var.f.size()) {
                int d = o40.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (cvVar.getMeasuredHeight() - this.S) + d;
                int i5 = bm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = bm.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float y = xr1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
            this.T = y;
            if (y > bm.M(8.0f)) {
                this.T = bm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(bm.M(8.0f) + cvVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = hd7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            hd7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    bd7 bd7Var = bd7.this;
                    int i6 = (int) ((bd7Var.S * floatValue) + (i * f2));
                    bd7Var.U = i6;
                    bd7Var.e((bd7Var.T * floatValue) + (f * f2), i6);
                }
            });
            hd7Var.h.setDuration(250L);
            hd7Var.h.setInterpolator(bd2.V);
            hd7Var.h.addListener(new xx4(this, (byte) 25));
            bm.h3(hd7Var.E, 50L);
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
        fc7 fc7Var;
        fc7 fc7Var2;
        hd7 hd7Var = this.d0;
        jc7 jc7Var = hd7Var.d;
        if (this.a == 0) {
            vc7 vc7Var = this.e;
            if (vc7Var.v - vc7Var.u <= pk7.u1(hd7Var.x).n4.c2.f()) {
                xyb xybVar = vc7Var.W;
                if (xybVar != null) {
                    fc7Var = ((yd2) xybVar).getMessageObject();
                } else {
                    fc7Var = null;
                }
                fc7 a = a(fc7Var);
                if (jc7Var.d != null && vc7Var.w()) {
                    jc7Var.e = vc7Var.u;
                    jc7Var.f = vc7Var.v;
                    if (a != null) {
                        ov1 ov1Var = jc7Var.d;
                        if (ov1Var.m || (fc7Var2 = ov1Var.a) == null || fc7Var2.i1() != a.i1()) {
                            jc7Var.d = ov1.b(jc7Var.e, jc7Var.f, a);
                            hd7Var.b();
                        }
                    }
                }
                vc7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        hd7 hd7Var = this.d0;
        TLRPC.User user = hd7Var.n;
        jc7 jc7Var = hd7Var.d;
        TLRPC.Chat chat = hd7Var.r;
        nc7 nc7Var = this.c;
        int i = this.a;
        if (i == 1) {
            hc7 hc7Var = jc7Var.b;
            if (hc7Var == null) {
                size = 0;
            } else {
                size = hc7Var.g.size();
            }
            nc7Var.b(wi6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!jc7Var.h) {
                if (jc7Var.m) {
                    if (user != null) {
                        M0 = wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name));
                    } else if (bf2.T(chat) && !chat.megagroup) {
                        M0 = wi6.M0(2131750529, null);
                    } else {
                        M0 = wi6.M0(2131750528, null);
                    }
                } else if (user != null) {
                    M0 = wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = wi6.M0(2131750532, null);
                } else {
                    M0 = wi6.M0(2131750531, null);
                }
            } else if (!jc7Var.k) {
                if (user != null) {
                    M0 = wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = wi6.M0(2131750529, null);
                } else {
                    M0 = wi6.M0(2131750528, null);
                }
            } else if (user != null) {
                M0 = wi6.a0("ForwardPreviewSendersNameHidden", null, 2131750533, yx2.m(0, user.first_name, user.last_name));
            } else if (bf2.T(chat) && !chat.megagroup) {
                M0 = wi6.M0(2131750532, null);
            } else {
                M0 = wi6.M0(2131750531, null);
            }
            nc7Var.a(M0, z);
        } else if (i == 0) {
            if (jc7Var.d != null && jc7Var.a.j) {
                nc7Var.b(wi6.M0(2131746474, null), z);
                nc7Var.a(wi6.M0(2131746473, null), z);
                return;
            }
            nc7Var.b(wi6.M0(2131748214, null), z);
            if (jc7Var.a.j) {
                str = wi6.M0(2131748215, null);
            } else {
                str = "";
            }
            nc7Var.a(str, z);
        } else if (i == 2) {
            nc7Var.b(wi6.M0(2131748217, null), z);
            nc7Var.a(wi6.M0(2131748218, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new qc7(this, (byte) 0));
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
        hd7 hd7Var = this.d0;
        hd7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = hd7Var.w;
        ha1 ha1Var = this.b;
        if (z2) {
            ha1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ha1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = 0;
            ha1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ha1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ha1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ha1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ha1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                fc7 fc7Var = (fc7) this.r.f.get(i4);
                if (hd7Var.w) {
                    size = ha1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - bm.M(16.0f);
                }
                fc7Var.e2 = size;
                fc7Var.S1 = false;
                fc7Var.M1 = true;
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
