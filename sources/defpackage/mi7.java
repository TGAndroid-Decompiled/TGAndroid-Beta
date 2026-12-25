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
public final class mi7 extends FrameLayout {
    public static final int h0 = 0;
    public final c8 H;
    public final ri7 I;
    public final FrameLayout J;
    public final ri7 K;
    public final ri7 L;
    public final int M;
    public final ma7 N;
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
    public final yb1 b;
    public boolean b0;
    public final yh7 c;
    public boolean c0;
    public final q5c d;
    public int d0;
    public final gi7 e;
    public int e0;
    public final ew f;
    public boolean f0;
    public final si7 g0;
    public final ii7 h;
    public final lt n;
    public sh7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final fi7 w;
    public final fi7 x;
    public final c8 y;

    public mi7(defpackage.si7 r36, android.content.Context r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi7.<init>(si7, android.content.Context, int):void");
    }

    public final qh7 a(qh7 qh7Var) {
        lh7 lh7Var;
        uh7 uh7Var = this.g0.d;
        sh7 sh7Var = uh7Var.a;
        if (sh7Var != null) {
            LongSparseArray longSparseArray = sh7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (lh7Var = (lh7) uh7Var.a.d.valueAt(0)) != null) {
                if (lh7Var.i) {
                    if (qh7Var != null) {
                        return qh7Var;
                    }
                    lx1 lx1Var = uh7Var.d;
                    if (lx1Var != null) {
                        return lx1Var.a;
                    }
                }
                return lh7Var.h;
            }
            return (qh7) uh7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        qh7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ew ewVar = this.f;
                if (i >= ewVar.getChildCount()) {
                    break;
                }
                childAt = ewVar.getChildAt(i);
                ww5 ww5Var = (ww5) childAt;
                if (ww5Var.getMessageObject() == null || (ww5Var.getMessageObject() != a && ww5Var.getMessageObject().i1() != a.i1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final lh7 c(qh7 qh7Var) {
        if (qh7Var.g1() != 0) {
            lh7 lh7Var = (lh7) this.r.d.get(qh7Var.g1());
            if (lh7Var == null || (lh7Var.d.size() > 1 && lh7Var.e(qh7Var) != null)) {
                return lh7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(dg2 dg2Var) {
        qh7 a;
        if (dg2Var != null && dg2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (dg2Var.getMessageObject() == a || dg2Var.getMessageObject().i1() == a.i1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        yb1 yb1Var = this.b;
        yh7 yh7Var = this.c;
        if (z) {
            yh7Var.setTranslationY(0.0f);
            yb1Var.invalidateOutline();
            yb1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            yh7Var.setTranslationY(i);
            yb1Var.invalidateOutline();
            yb1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + yb1Var.getMeasuredHeight()) - cn.M(2.0f));
        }
        float x = yb1Var.getX();
        q5c q5cVar = this.d;
        q5cVar.setTranslationX(x);
        q5cVar.setTranslationY(yb1Var.getY());
    }

    public final void f() {
        si7 si7Var = this.g0;
        new b61(si7Var, si7Var.J).I(2131624012, uo6.M0(2131746001, null), uo6.M0(2131746000, null)).j();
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
            fi7 fi7Var = this.x;
            fi7 fi7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (fi7Var2 != null) {
                    fi7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(fi7Var2, property, f6));
                }
                if (fi7Var != null) {
                    fi7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(fi7Var, property, f5));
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
                this.T.setInterpolator(k93.h);
                this.T.addListener(new wp4((byte) 13, this, z));
                this.T.start();
                return;
            }
            if (fi7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                fi7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                fi7Var2.setVisibility(i3);
            }
            if (fi7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                fi7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                fi7Var.setVisibility(i2);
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

    public final void h(dg2 dg2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            uh7 uh7Var = this.g0.d;
            if (!uh7Var.n && (uRLSpan = uh7Var.w) != null && (webPage = uh7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                dg2Var.F3(uRLSpan);
                return;
            }
        }
        dg2Var.F3(null);
    }

    public final void i() {
        int i;
        int i2;
        si7 si7Var = this.g0;
        uh7 uh7Var = si7Var.d;
        ii7 ii7Var = this.h;
        if (ii7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            qh7 qh7Var = (qh7) this.r.f.get(i3);
            qh7Var.M1 = true;
            qh7Var.i2 = si7Var.a;
            boolean z = uh7Var.k;
            TLRPC.Message message = qh7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                qh7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                qh7Var.h2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = uh7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = qh7Var.k.media;
                        messageMedia2.webpage = uh7Var.v;
                        boolean z2 = uh7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        qh7Var.y = null;
                        qh7Var.p0();
                        qh7Var.p0 = null;
                        qh7Var.q0 = null;
                        qh7Var.n0 = null;
                        qh7Var.o0 = null;
                        qh7Var.s0(true);
                        qh7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (uh7Var.l) {
                qh7Var.z = null;
            } else {
                qh7Var.l0();
            }
            if (qh7Var.e4()) {
                th7 th7Var = (th7) qh7Var.k.media;
                TLRPC.PollResults pollResults = th7Var.results;
                if (uh7Var.l) {
                    i2 = 0;
                } else {
                    i2 = th7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !uh7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            ii7Var.U((lh7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        si7 si7Var = this.g0;
        boolean z = si7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ew ewVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = ewVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < ewVar.getChildCount(); i4++) {
                View childAt = ewVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            sh7 sh7Var = this.r;
            if (sh7Var != null && i3 != 0 && i3 <= sh7Var.f.size()) {
                int d = y50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (ewVar.getMeasuredHeight() - this.V) + d;
                int i5 = cn.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = cn.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - cn.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = bs1.x(getMeasuredHeight() - cn.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cn.M(8.0f)), 2.0f, cn.M(8.0f)) - this.V;
            this.W = x;
            if (x > cn.M(8.0f)) {
                this.W = cn.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cn.M(8.0f) + ewVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = si7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            si7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    mi7 mi7Var = mi7.this;
                    int i6 = (int) ((mi7Var.V * floatValue) + (i * f2));
                    mi7Var.a0 = i6;
                    mi7Var.e((mi7Var.W * floatValue) + (f * f2), i6);
                }
            });
            si7Var.h.setDuration(250L);
            si7Var.h.setInterpolator(ff2.V);
            si7Var.h.addListener(new qo4(this, (byte) 27));
            cn.h3(si7Var.H, 50L);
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
        qh7 qh7Var;
        qh7 qh7Var2;
        si7 si7Var = this.g0;
        uh7 uh7Var = si7Var.d;
        if (this.a == 0) {
            gi7 gi7Var = this.e;
            if (gi7Var.v - gi7Var.u <= cq7.w1(si7Var.x).r4.c2.f()) {
                m5c m5cVar = gi7Var.W;
                if (m5cVar != null) {
                    qh7Var = ((dg2) m5cVar).getMessageObject();
                } else {
                    qh7Var = null;
                }
                qh7 a = a(qh7Var);
                if (uh7Var.d != null && gi7Var.w()) {
                    uh7Var.e = gi7Var.u;
                    uh7Var.f = gi7Var.v;
                    if (a != null) {
                        lx1 lx1Var = uh7Var.d;
                        if (lx1Var.m || (qh7Var2 = lx1Var.a) == null || qh7Var2.i1() != a.i1()) {
                            uh7Var.d = lx1.b(uh7Var.e, uh7Var.f, a);
                            si7Var.b();
                        }
                    }
                }
                gi7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        si7 si7Var = this.g0;
        TLRPC.User user = si7Var.n;
        uh7 uh7Var = si7Var.d;
        TLRPC.Chat chat = si7Var.r;
        yh7 yh7Var = this.c;
        int i = this.a;
        if (i == 1) {
            sh7 sh7Var = uh7Var.b;
            if (sh7Var == null) {
                size = 0;
            } else {
                size = sh7Var.g.size();
            }
            yh7Var.b(uo6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!uh7Var.h) {
                if (uh7Var.m) {
                    if (user != null) {
                        M0 = uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name));
                    } else if (fh2.T(chat) && !chat.megagroup) {
                        M0 = uo6.M0(2131750496, null);
                    } else {
                        M0 = uo6.M0(2131750495, null);
                    }
                } else if (user != null) {
                    M0 = uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name));
                } else if (fh2.T(chat) && !chat.megagroup) {
                    M0 = uo6.M0(2131750499, null);
                } else {
                    M0 = uo6.M0(2131750498, null);
                }
            } else if (!uh7Var.k) {
                if (user != null) {
                    M0 = uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name));
                } else if (fh2.T(chat) && !chat.megagroup) {
                    M0 = uo6.M0(2131750496, null);
                } else {
                    M0 = uo6.M0(2131750495, null);
                }
            } else if (user != null) {
                M0 = uo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, h03.m(0, user.first_name, user.last_name));
            } else if (fh2.T(chat) && !chat.megagroup) {
                M0 = uo6.M0(2131750499, null);
            } else {
                M0 = uo6.M0(2131750498, null);
            }
            yh7Var.a(M0, z);
        } else if (i == 0) {
            if (uh7Var.d != null && uh7Var.a.j) {
                yh7Var.b(uo6.M0(2131746446, null), z);
                yh7Var.a(uo6.M0(2131746445, null), z);
                return;
            }
            yh7Var.b(uo6.M0(2131748184, null), z);
            if (uh7Var.a.j) {
                str = uo6.M0(2131748185, null);
            } else {
                str = "";
            }
            yh7Var.a(str, z);
        } else if (i == 2) {
            yh7Var.b(uo6.M0(2131748187, null), z);
            yh7Var.a(uo6.M0(2131748188, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cn.e0(this.f, new bi7(this, (byte) 0));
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
        si7 si7Var = this.g0;
        si7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = si7Var.w;
        yb1 yb1Var = this.b;
        if (z2) {
            yb1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).topMargin = cn.M(8.0f);
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).bottomMargin = cn.M(8.0f);
            yb1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cn.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).bottomMargin = 0;
            yb1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cn.M(6.0f)) - this.d0;
            if (yb1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                yb1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            yb1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - yb1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                qh7 qh7Var = (qh7) this.r.f.get(i4);
                if (si7Var.w) {
                    size = yb1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - cn.M(16.0f);
                }
                qh7Var.e2 = size;
                qh7Var.S1 = false;
                qh7Var.M1 = true;
                lt ltVar = this.n;
                if (ltVar != null) {
                    ltVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
