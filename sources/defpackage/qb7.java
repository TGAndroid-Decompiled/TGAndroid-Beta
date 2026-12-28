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
public final class qb7 extends FrameLayout {
    public static final int h0 = 0;
    public final a8 H;
    public final vb7 I;
    public final FrameLayout J;
    public final vb7 K;
    public final vb7 L;
    public final int M;
    public final w37 N;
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
    public final pa1 b;
    public boolean b0;
    public final db7 c;
    public boolean c0;
    public final nhe d;
    public int d0;
    public final lb7 e;
    public int e0;
    public final ov f;
    public boolean f0;
    public final wb7 g0;
    public final nb7 h;
    public final vs n;
    public za7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final kb7 w;
    public final kb7 x;
    public final a8 y;

    public qb7(defpackage.wb7 r34, android.content.Context r35, int r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb7.<init>(wb7, android.content.Context, int):void");
    }

    public final xa7 a(xa7 xa7Var) {
        ra7 ra7Var;
        bb7 bb7Var = this.g0.d;
        za7 za7Var = bb7Var.a;
        if (za7Var != null) {
            LongSparseArray longSparseArray = za7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (ra7Var = (ra7) bb7Var.a.d.valueAt(0)) != null) {
                if (ra7Var.i) {
                    if (xa7Var != null) {
                        return xa7Var;
                    }
                    pv1 pv1Var = bb7Var.d;
                    if (pv1Var != null) {
                        return pv1Var.a;
                    }
                }
                return ra7Var.h;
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
                ov ovVar = this.f;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                childAt = ovVar.getChildAt(i);
                cr5 cr5Var = (cr5) childAt;
                if (cr5Var.getMessageObject() == null || (cr5Var.getMessageObject() != a && cr5Var.getMessageObject().j1() != a.j1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final ra7 c(xa7 xa7Var) {
        if (xa7Var.h1() != 0) {
            ra7 ra7Var = (ra7) this.r.d.get(xa7Var.h1());
            if (ra7Var == null || (ra7Var.d.size() > 1 && ra7Var.e(xa7Var) != null)) {
                return ra7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(od2 od2Var) {
        xa7 a;
        if (od2Var != null && od2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (od2Var.getMessageObject() == a || od2Var.getMessageObject().j1() == a.j1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        pa1 pa1Var = this.b;
        db7 db7Var = this.c;
        if (z) {
            db7Var.setTranslationY(0.0f);
            pa1Var.invalidateOutline();
            pa1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            db7Var.setTranslationY(i);
            pa1Var.invalidateOutline();
            pa1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + pa1Var.getMeasuredHeight()) - nm.M(2.0f));
        }
        float x = pa1Var.getX();
        nhe nheVar = this.d;
        nheVar.setTranslationX(x);
        nheVar.setTranslationY(pa1Var.getY());
    }

    public final void f() {
        wb7 wb7Var = this.g0;
        new u41(wb7Var, wb7Var.J).I(2131624012, ki6.M0(2131746001, null), ki6.M0(2131746000, null)).j();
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
            a8 a8Var = this.H;
            a8 a8Var2 = this.y;
            kb7 kb7Var = this.x;
            kb7 kb7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (kb7Var2 != null) {
                    kb7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(kb7Var2, property, f6));
                }
                if (kb7Var != null) {
                    kb7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(kb7Var, property, f5));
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
                this.T.playTogether(arrayList);
                this.T.setDuration(360L);
                this.T.setInterpolator(h63.h);
                this.T.addListener(new vl4(this, z, (byte) 13));
                this.T.start();
                return;
            }
            if (kb7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                kb7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                kb7Var2.setVisibility(i3);
            }
            if (kb7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                kb7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                kb7Var.setVisibility(i2);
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

    public final void h(od2 od2Var) {
        URLSpan uRLSpan;
        j2d j2dVar;
        if (this.a == 2) {
            bb7 bb7Var = this.g0.d;
            if (!bb7Var.n && (uRLSpan = bb7Var.w) != null && (j2dVar = bb7Var.v) != null && !(j2dVar instanceof p2d)) {
                od2Var.G3(uRLSpan);
                return;
            }
        }
        od2Var.G3(null);
    }

    public final void i() {
        int i;
        int i2;
        wb7 wb7Var = this.g0;
        bb7 bb7Var = wb7Var.d;
        nb7 nb7Var = this.h;
        if (nb7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            xa7 xa7Var = (xa7) this.r.f.get(i3);
            xa7Var.M1 = true;
            xa7Var.i2 = wb7Var.a;
            boolean z = bb7Var.k;
            TLRPC.Message message = xa7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                xa7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                xa7Var.h2 = true;
            }
            if (this.a == 2) {
                j2d j2dVar = bb7Var.v;
                if (j2dVar != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != j2dVar) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                        messageMedia2.webpage = bb7Var.v;
                        boolean z2 = bb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        xa7Var.y = null;
                        xa7Var.p0();
                        xa7Var.p0 = null;
                        xa7Var.q0 = null;
                        xa7Var.n0 = null;
                        xa7Var.o0 = null;
                        xa7Var.s0(true);
                        xa7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (bb7Var.l) {
                xa7Var.z = null;
            } else {
                xa7Var.l0();
            }
            if (xa7Var.f4()) {
                ab7 ab7Var = (ab7) xa7Var.k.media;
                rjc rjcVar = ab7Var.results;
                if (bb7Var.l) {
                    i2 = 0;
                } else {
                    i2 = ab7Var.a;
                }
                rjcVar.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((pjc) this.r.h.get(i4)).chosen = !bb7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            nb7Var.U((ra7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        wb7 wb7Var = this.g0;
        boolean z = wb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ov ovVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = ovVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < ovVar.getChildCount(); i4++) {
                View childAt = ovVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            za7 za7Var = this.r;
            if (za7Var != null && i3 != 0 && i3 <= za7Var.f.size()) {
                int d = h50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (ovVar.getMeasuredHeight() - this.V) + d;
                int i5 = nm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = nm.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - nm.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = mq1.x(getMeasuredHeight() - nm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - nm.M(8.0f)), 2.0f, nm.M(8.0f)) - this.V;
            this.W = x;
            if (x > nm.M(8.0f)) {
                this.W = nm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(nm.M(8.0f) + ovVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = wb7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            wb7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    qb7 qb7Var = qb7.this;
                    int i6 = (int) ((qb7Var.V * floatValue) + (i * f2));
                    qb7Var.a0 = i6;
                    qb7Var.e((qb7Var.W * floatValue) + (f * f2), i6);
                }
            });
            wb7Var.h.setDuration(250L);
            wb7Var.h.setInterpolator(qc2.V);
            wb7Var.h.addListener(new ti4(this, (byte) 28));
            nm.i3(wb7Var.H, 50L);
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
        xa7 xa7Var;
        xa7 xa7Var2;
        wb7 wb7Var = this.g0;
        bb7 bb7Var = wb7Var.d;
        if (this.a == 0) {
            lb7 lb7Var = this.e;
            if (lb7Var.v - lb7Var.u <= gj7.w1(wb7Var.x).r4.d2.f()) {
                jhe jheVar = lb7Var.W;
                if (jheVar != null) {
                    xa7Var = ((od2) jheVar).getMessageObject();
                } else {
                    xa7Var = null;
                }
                xa7 a = a(xa7Var);
                if (bb7Var.d != null && lb7Var.w()) {
                    bb7Var.e = lb7Var.u;
                    bb7Var.f = lb7Var.v;
                    if (a != null) {
                        pv1 pv1Var = bb7Var.d;
                        if (pv1Var.m || (xa7Var2 = pv1Var.a) == null || xa7Var2.j1() != a.j1()) {
                            bb7Var.d = pv1.b(bb7Var.e, bb7Var.f, a);
                            wb7Var.b();
                        }
                    }
                }
                lb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        wb7 wb7Var = this.g0;
        qzc qzcVar = wb7Var.n;
        bb7 bb7Var = wb7Var.d;
        tub tubVar = wb7Var.r;
        db7 db7Var = this.c;
        int i = this.a;
        if (i == 1) {
            za7 za7Var = bb7Var.b;
            if (za7Var == null) {
                size = 0;
            } else {
                size = za7Var.g.size();
            }
            db7Var.b(ki6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!bb7Var.h) {
                if (bb7Var.m) {
                    if (qzcVar != null) {
                        M0 = ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    } else if (pe2.T(tubVar) && !tubVar.megagroup) {
                        M0 = ki6.M0(2131750496, null);
                    } else {
                        M0 = ki6.M0(2131750495, null);
                    }
                } else if (qzcVar != null) {
                    M0 = ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                } else if (pe2.T(tubVar) && !tubVar.megagroup) {
                    M0 = ki6.M0(2131750499, null);
                } else {
                    M0 = ki6.M0(2131750498, null);
                }
            } else if (!bb7Var.k) {
                if (qzcVar != null) {
                    M0 = ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                } else if (pe2.T(tubVar) && !tubVar.megagroup) {
                    M0 = ki6.M0(2131750496, null);
                } else {
                    M0 = ki6.M0(2131750495, null);
                }
            } else if (qzcVar != null) {
                M0 = ki6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
            } else if (pe2.T(tubVar) && !tubVar.megagroup) {
                M0 = ki6.M0(2131750499, null);
            } else {
                M0 = ki6.M0(2131750498, null);
            }
            db7Var.a(M0, z);
        } else if (i == 0) {
            if (bb7Var.d != null && bb7Var.a.j) {
                db7Var.b(ki6.M0(2131746446, null), z);
                db7Var.a(ki6.M0(2131746445, null), z);
                return;
            }
            db7Var.b(ki6.M0(2131748184, null), z);
            if (bb7Var.a.j) {
                str = ki6.M0(2131748185, null);
            } else {
                str = "";
            }
            db7Var.a(str, z);
        } else if (i == 2) {
            db7Var.b(ki6.M0(2131748187, null), z);
            db7Var.a(ki6.M0(2131748188, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            nm.e0(this.f, new gb7(this, (byte) 0));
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
        wb7 wb7Var = this.g0;
        wb7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = wb7Var.w;
        pa1 pa1Var = this.b;
        if (z2) {
            pa1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).topMargin = nm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).bottomMargin = nm.M(8.0f);
            pa1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(nm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).bottomMargin = 0;
            pa1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - nm.M(6.0f)) - this.d0;
            if (pa1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                pa1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            pa1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - pa1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                xa7 xa7Var = (xa7) this.r.f.get(i4);
                if (wb7Var.w) {
                    size = pa1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - nm.M(16.0f);
                }
                xa7Var.e2 = size;
                xa7Var.S1 = false;
                xa7Var.M1 = true;
                vs vsVar = this.n;
                if (vsVar != null) {
                    vsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
