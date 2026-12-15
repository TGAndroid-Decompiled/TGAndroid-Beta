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
public final class sb7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final xb7 F;
    public final FrameLayout G;
    public final xb7 H;
    public final xb7 I;
    public final int J;
    public final s37 K;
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
    public final ka1 b;
    public int b0;
    public final fb7 c;
    public boolean c0;
    public final jwb d;
    public final yb7 d0;
    public final mb7 e;
    public final cv f;
    public final ob7 h;
    public final js n;
    public za7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final lb7 w;
    public final lb7 x;
    public final c8 y;

    public sb7(defpackage.yb7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb7.<init>(yb7, android.content.Context, int):void");
    }

    public final xa7 a(xa7 xa7Var) {
        sa7 sa7Var;
        bb7 bb7Var = this.d0.d;
        za7 za7Var = bb7Var.a;
        if (za7Var != null) {
            LongSparseArray longSparseArray = za7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (sa7Var = (sa7) bb7Var.a.d.valueAt(0)) != null) {
                if (sa7Var.i) {
                    if (xa7Var != null) {
                        return xa7Var;
                    }
                    vv1 vv1Var = bb7Var.d;
                    if (vv1Var != null) {
                        return vv1Var.a;
                    }
                }
                return sa7Var.h;
            }
            return (xa7) bb7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        xa7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                wq5 wq5Var = (wq5) childAt;
                if (wq5Var.getMessageObject() == null || (wq5Var.getMessageObject() != a && wq5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final sa7 c(xa7 xa7Var) {
        if (xa7Var.d1() != 0) {
            sa7 sa7Var = (sa7) this.r.d.get(xa7Var.d1());
            if (sa7Var == null || (sa7Var.d.size() > 1 && sa7Var.d(xa7Var) != null)) {
                return sa7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        xa7 a;
        if (yd2Var != null && yd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (yd2Var.getMessageObject() == a || yd2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ka1 ka1Var = this.b;
        fb7 fb7Var = this.c;
        if (z) {
            fb7Var.setTranslationY(0.0f);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            fb7Var.setTranslationY(i);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ka1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ka1Var.getX();
        jwb jwbVar = this.d;
        jwbVar.setTranslationX(x);
        jwbVar.setTranslationY(ka1Var.getY());
    }

    public final void f() {
        yb7 yb7Var = this.d0;
        new m41(yb7Var, yb7Var.G).I(2131624012, fi6.M0(2131746079, null), fi6.M0(2131746078, null)).j();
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
            lb7 lb7Var = this.x;
            lb7 lb7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (lb7Var2 != null) {
                    lb7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(lb7Var2, property, f6));
                }
                if (lb7Var != null) {
                    lb7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(lb7Var, property, f5));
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
                this.Q.setInterpolator(f73.h);
                this.Q.addListener(new dj4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (lb7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                lb7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                lb7Var2.setVisibility(i3);
            }
            if (lb7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                lb7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                lb7Var.setVisibility(i2);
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
            bb7 bb7Var = this.d0.d;
            if (!bb7Var.n && (uRLSpan = bb7Var.w) != null && (webPage = bb7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.u3(uRLSpan);
                return;
            }
        }
        yd2Var.u3(null);
    }

    public final void i() {
        int i;
        int i2;
        yb7 yb7Var = this.d0;
        bb7 bb7Var = yb7Var.d;
        ob7 ob7Var = this.h;
        if (ob7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            xa7 xa7Var = (xa7) this.r.f.get(i3);
            xa7Var.M1 = true;
            xa7Var.h2 = yb7Var.a;
            boolean z = bb7Var.k;
            TLRPC.Message message = xa7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                xa7Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                xa7Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = bb7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                        messageMedia2.webpage = bb7Var.v;
                        boolean z2 = bb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        xa7Var.y = null;
                        xa7Var.o0();
                        xa7Var.p0 = null;
                        xa7Var.q0 = null;
                        xa7Var.n0 = null;
                        xa7Var.o0 = null;
                        xa7Var.r0(true);
                        xa7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (bb7Var.l) {
                xa7Var.z = null;
            } else {
                xa7Var.k0();
            }
            if (xa7Var.U3()) {
                ab7 ab7Var = (ab7) xa7Var.k.media;
                TLRPC.PollResults pollResults = ab7Var.results;
                if (bb7Var.l) {
                    i2 = 0;
                } else {
                    i2 = ab7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !bb7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            ob7Var.U((sa7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        yb7 yb7Var = this.d0;
        boolean z = yb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < cvVar.getChildCount(); i4++) {
                View childAt = cvVar.getChildAt(i4);
                if (RecyclerView.T(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            za7 za7Var = this.r;
            if (za7Var != null && i3 != 0 && i3 <= za7Var.f.size()) {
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
            float y = ds1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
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
            ValueAnimator valueAnimator = yb7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            yb7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    sb7 sb7Var = sb7.this;
                    int i6 = (int) ((sb7Var.S * floatValue) + (i * f2));
                    sb7Var.U = i6;
                    sb7Var.e((sb7Var.T * floatValue) + (f * f2), i6);
                }
            });
            yb7Var.h.setDuration(250L);
            yb7Var.h.setInterpolator(cd2.V);
            yb7Var.h.addListener(new nx4(this, (byte) 25));
            bm.g3(yb7Var.E, 50L);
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
        xa7 xa7Var;
        xa7 xa7Var2;
        yb7 yb7Var = this.d0;
        bb7 bb7Var = yb7Var.d;
        if (this.a == 0) {
            mb7 mb7Var = this.e;
            if (mb7Var.v - mb7Var.u <= ij7.s1(yb7Var.x).n4.W1.f()) {
                fwb fwbVar = mb7Var.W;
                if (fwbVar != null) {
                    xa7Var = ((yd2) fwbVar).getMessageObject();
                } else {
                    xa7Var = null;
                }
                xa7 a = a(xa7Var);
                if (bb7Var.d != null && mb7Var.w()) {
                    bb7Var.e = mb7Var.u;
                    bb7Var.f = mb7Var.v;
                    if (a != null) {
                        vv1 vv1Var = bb7Var.d;
                        if (vv1Var.m || (xa7Var2 = vv1Var.a) == null || xa7Var2.f1() != a.f1()) {
                            bb7Var.d = vv1.b(bb7Var.e, bb7Var.f, a);
                            yb7Var.b();
                        }
                    }
                }
                mb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        yb7 yb7Var = this.d0;
        TLRPC.User user = yb7Var.n;
        bb7 bb7Var = yb7Var.d;
        TLRPC.Chat chat = yb7Var.r;
        fb7 fb7Var = this.c;
        int i = this.a;
        if (i == 1) {
            za7 za7Var = bb7Var.b;
            if (za7Var == null) {
                size = 0;
            } else {
                size = za7Var.g.size();
            }
            fb7Var.b(fi6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!bb7Var.h) {
                if (bb7Var.m) {
                    if (user != null) {
                        M0 = fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                    } else if (bf2.T(chat) && !chat.megagroup) {
                        M0 = fi6.M0(2131750532, null);
                    } else {
                        M0 = fi6.M0(2131750531, null);
                    }
                } else if (user != null) {
                    M0 = fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = fi6.M0(2131750535, null);
                } else {
                    M0 = fi6.M0(2131750534, null);
                }
            } else if (!bb7Var.k) {
                if (user != null) {
                    M0 = fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = fi6.M0(2131750532, null);
                } else {
                    M0 = fi6.M0(2131750531, null);
                }
            } else if (user != null) {
                M0 = fi6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, by2.m(0, user.first_name, user.last_name));
            } else if (bf2.T(chat) && !chat.megagroup) {
                M0 = fi6.M0(2131750535, null);
            } else {
                M0 = fi6.M0(2131750534, null);
            }
            fb7Var.a(M0, z);
        } else if (i == 0) {
            if (bb7Var.d != null && bb7Var.a.j) {
                fb7Var.b(fi6.M0(2131746524, null), z);
                fb7Var.a(fi6.M0(2131746523, null), z);
                return;
            }
            fb7Var.b(fi6.M0(2131748263, null), z);
            if (bb7Var.a.j) {
                str = fi6.M0(2131748264, null);
            } else {
                str = "";
            }
            fb7Var.a(str, z);
        } else if (i == 2) {
            fb7Var.b(fi6.M0(2131748266, null), z);
            fb7Var.a(fi6.M0(2131748267, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new sm3(this, (byte) 29));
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
        yb7 yb7Var = this.d0;
        yb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = yb7Var.w;
        ka1 ka1Var = this.b;
        if (z2) {
            ka1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ka1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = 0;
            ka1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ka1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ka1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ka1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ka1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                xa7 xa7Var = (xa7) this.r.f.get(i4);
                if (yb7Var.w) {
                    size = ka1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - bm.M(16.0f);
                }
                xa7Var.d2 = size;
                xa7Var.S1 = false;
                xa7Var.M1 = true;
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
