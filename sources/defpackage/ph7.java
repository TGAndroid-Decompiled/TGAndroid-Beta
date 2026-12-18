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
public final class ph7 extends FrameLayout {
    public static final int h0 = 0;
    public final c8 H;
    public final uh7 I;
    public final FrameLayout J;
    public final uh7 K;
    public final uh7 L;
    public final int M;
    public final p97 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final bb1 b;
    public boolean b0;
    public final ch7 c;
    public boolean c0;
    public final v4c d;
    public int d0;
    public final jh7 e;
    public int e0;
    public final ev f;
    public boolean f0;
    public final vh7 g0;
    public final lh7 h;
    public final ks n;
    public wg7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ih7 w;
    public final ih7 x;
    public final c8 y;

    public ph7(defpackage.vh7 r35, android.content.Context r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.<init>(vh7, android.content.Context, int):void");
    }

    public final ug7 a(ug7 ug7Var) {
        pg7 pg7Var;
        yg7 yg7Var = this.g0.d;
        wg7 wg7Var = yg7Var.a;
        if (wg7Var != null) {
            LongSparseArray longSparseArray = wg7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (pg7Var = (pg7) yg7Var.a.d.valueAt(0)) != null) {
                if (pg7Var.i) {
                    if (ug7Var != null) {
                        return ug7Var;
                    }
                    ow1 ow1Var = yg7Var.d;
                    if (ow1Var != null) {
                        return ow1Var.a;
                    }
                }
                return pg7Var.h;
            }
            return (ug7) yg7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        ug7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ev evVar = this.f;
                if (i >= evVar.getChildCount()) {
                    break;
                }
                childAt = evVar.getChildAt(i);
                tv5 tv5Var = (tv5) childAt;
                if (tv5Var.getMessageObject() == null || (tv5Var.getMessageObject() != a && tv5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final pg7 c(ug7 ug7Var) {
        if (ug7Var.d1() != 0) {
            pg7 pg7Var = (pg7) this.r.d.get(ug7Var.d1());
            if (pg7Var == null || (pg7Var.d.size() > 1 && pg7Var.d(ug7Var) != null)) {
                return pg7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(bf2 bf2Var) {
        ug7 a;
        if (bf2Var != null && bf2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (bf2Var.getMessageObject() == a || bf2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        bb1 bb1Var = this.b;
        ch7 ch7Var = this.c;
        if (z) {
            ch7Var.setTranslationY(0.0f);
            bb1Var.invalidateOutline();
            bb1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ch7Var.setTranslationY(i);
            bb1Var.invalidateOutline();
            bb1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + bb1Var.getMeasuredHeight()) - cm.M(2.0f));
        }
        float x = bb1Var.getX();
        v4c v4cVar = this.d;
        v4cVar.setTranslationX(x);
        v4cVar.setTranslationY(bb1Var.getY());
    }

    public final void f() {
        vh7 vh7Var = this.g0;
        new d51(vh7Var, vh7Var.J).I(2131624012, on6.M0(2131746043, null), on6.M0(2131746042, null)).j();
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
        if (this.g0.b) {
            z = false;
        }
        if (!z2 || this.S != z) {
            this.S = z;
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.T = null;
            }
            c8 c8Var = this.H;
            c8 c8Var2 = this.y;
            ih7 ih7Var = this.x;
            ih7 ih7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (ih7Var2 != null) {
                    ih7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ih7Var2, property, f6));
                }
                if (ih7Var != null) {
                    ih7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ih7Var, property, f5));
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
                this.T.playTogether(arrayList);
                this.T.setDuration(360L);
                this.T.setInterpolator(i83.h);
                this.T.addListener(new ro4((byte) 13, this, z));
                this.T.start();
                return;
            }
            if (ih7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ih7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                ih7Var2.setVisibility(i3);
            }
            if (ih7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ih7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ih7Var.setVisibility(i2);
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

    public final void h(bf2 bf2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            yg7 yg7Var = this.g0.d;
            if (!yg7Var.n && (uRLSpan = yg7Var.w) != null && (webPage = yg7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                bf2Var.x3(uRLSpan);
                return;
            }
        }
        bf2Var.x3(null);
    }

    public final void i() {
        int i;
        int i2;
        vh7 vh7Var = this.g0;
        yg7 yg7Var = vh7Var.d;
        lh7 lh7Var = this.h;
        if (lh7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            ug7 ug7Var = (ug7) this.r.f.get(i3);
            ug7Var.M1 = true;
            ug7Var.h2 = vh7Var.a;
            boolean z = yg7Var.k;
            TLRPC.Message message = ug7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                ug7Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                ug7Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = yg7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = ug7Var.k.media;
                        messageMedia2.webpage = yg7Var.v;
                        boolean z2 = yg7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        ug7Var.y = null;
                        ug7Var.o0();
                        ug7Var.p0 = null;
                        ug7Var.q0 = null;
                        ug7Var.n0 = null;
                        ug7Var.o0 = null;
                        ug7Var.r0(true);
                        ug7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (yg7Var.l) {
                ug7Var.z = null;
            } else {
                ug7Var.k0();
            }
            if (ug7Var.X3()) {
                xg7 xg7Var = (xg7) ug7Var.k.media;
                TLRPC.PollResults pollResults = xg7Var.results;
                if (yg7Var.l) {
                    i2 = 0;
                } else {
                    i2 = xg7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !yg7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            lh7Var.U((pg7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        vh7 vh7Var = this.g0;
        boolean z = vh7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ev evVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = evVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < evVar.getChildCount(); i4++) {
                View childAt = evVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            wg7 wg7Var = this.r;
            if (wg7Var != null && i3 != 0 && i3 <= wg7Var.f.size()) {
                int d = y40.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (evVar.getMeasuredHeight() - this.V) + d;
                int i5 = cm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = cm.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - cm.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = fr1.x(getMeasuredHeight() - cm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cm.M(8.0f)), 2.0f, cm.M(8.0f)) - this.V;
            this.W = x;
            if (x > cm.M(8.0f)) {
                this.W = cm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cm.M(8.0f) + evVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = vh7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            vh7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    ph7 ph7Var = ph7.this;
                    int i6 = (int) ((ph7Var.V * floatValue) + (i * f2));
                    ph7Var.a0 = i6;
                    ph7Var.e((ph7Var.W * floatValue) + (f * f2), i6);
                }
            });
            vh7Var.h.setDuration(250L);
            vh7Var.h.setInterpolator(fe2.V);
            vh7Var.h.addListener(new g15(this, (byte) 25));
            cm.g3(vh7Var.H, 50L);
            this.a0 = i;
            e(f, i);
            return;
        }
        float f2 = this.W;
        int i6 = this.V;
        this.a0 = i6;
        e(f2, i6);
    }

    public final void k() {
        ug7 ug7Var;
        ug7 ug7Var2;
        vh7 vh7Var = this.g0;
        yg7 yg7Var = vh7Var.d;
        if (this.a == 0) {
            jh7 jh7Var = this.e;
            if (jh7Var.v - jh7Var.u <= ep7.s1(vh7Var.x).q4.X1.f()) {
                r4c r4cVar = jh7Var.W;
                if (r4cVar != null) {
                    ug7Var = ((bf2) r4cVar).getMessageObject();
                } else {
                    ug7Var = null;
                }
                ug7 a = a(ug7Var);
                if (yg7Var.d != null && jh7Var.w()) {
                    yg7Var.e = jh7Var.u;
                    yg7Var.f = jh7Var.v;
                    if (a != null) {
                        ow1 ow1Var = yg7Var.d;
                        if (ow1Var.m || (ug7Var2 = ow1Var.a) == null || ug7Var2.f1() != a.f1()) {
                            yg7Var.d = ow1.b(yg7Var.e, yg7Var.f, a);
                            vh7Var.b();
                        }
                    }
                }
                jh7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        vh7 vh7Var = this.g0;
        TLRPC.User user = vh7Var.n;
        yg7 yg7Var = vh7Var.d;
        TLRPC.Chat chat = vh7Var.r;
        ch7 ch7Var = this.c;
        int i = this.a;
        if (i == 1) {
            wg7 wg7Var = yg7Var.b;
            if (wg7Var == null) {
                size = 0;
            } else {
                size = wg7Var.g.size();
            }
            ch7Var.b(on6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!yg7Var.h) {
                if (yg7Var.m) {
                    if (user != null) {
                        M0 = on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name));
                    } else if (dg2.T(chat) && !chat.megagroup) {
                        M0 = on6.M0(2131750532, null);
                    } else {
                        M0 = on6.M0(2131750531, null);
                    }
                } else if (user != null) {
                    M0 = on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name));
                } else if (dg2.T(chat) && !chat.megagroup) {
                    M0 = on6.M0(2131750535, null);
                } else {
                    M0 = on6.M0(2131750534, null);
                }
            } else if (!yg7Var.k) {
                if (user != null) {
                    M0 = on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name));
                } else if (dg2.T(chat) && !chat.megagroup) {
                    M0 = on6.M0(2131750532, null);
                } else {
                    M0 = on6.M0(2131750531, null);
                }
            } else if (user != null) {
                M0 = on6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, gz2.m(0, user.first_name, user.last_name));
            } else if (dg2.T(chat) && !chat.megagroup) {
                M0 = on6.M0(2131750535, null);
            } else {
                M0 = on6.M0(2131750534, null);
            }
            ch7Var.a(M0, z);
        } else if (i == 0) {
            if (yg7Var.d != null && yg7Var.a.j) {
                ch7Var.b(on6.M0(2131746488, null), z);
                ch7Var.a(on6.M0(2131746487, null), z);
                return;
            }
            ch7Var.b(on6.M0(2131748227, null), z);
            if (yg7Var.a.j) {
                str = on6.M0(2131748228, null);
            } else {
                str = "";
            }
            ch7Var.a(str, z);
        } else if (i == 2) {
            ch7Var.b(on6.M0(2131748230, null), z);
            ch7Var.a(on6.M0(2131748231, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cm.e0(this.f, new gp3(this, (byte) 29));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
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
        vh7 vh7Var = this.g0;
        vh7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = vh7Var.w;
        bb1 bb1Var = this.b;
        if (z2) {
            bb1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).topMargin = cm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).bottomMargin = cm.M(8.0f);
            bb1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).bottomMargin = 0;
            bb1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cm.M(6.0f)) - this.d0;
            if (bb1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                bb1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            bb1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - bb1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                ug7 ug7Var = (ug7) this.r.f.get(i4);
                if (vh7Var.w) {
                    size = bb1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - cm.M(16.0f);
                }
                ug7Var.d2 = size;
                ug7Var.S1 = false;
                ug7Var.M1 = true;
                ks ksVar = this.n;
                if (ksVar != null) {
                    ksVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
