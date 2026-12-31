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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public final class s87 extends FrameLayout {
    public static final int h0 = 0;
    public final c8 H;
    public final x87 I;
    public final FrameLayout J;
    public final x87 K;
    public final x87 L;
    public final int M;
    public final f17 N;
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
    public final ca1 b;
    public boolean b0;
    public final f87 c;
    public boolean c0;
    public final lte d;
    public int d0;
    public final n87 e;
    public int e0;
    public final pv f;
    public boolean f0;
    public final y87 g0;
    public final p87 h;
    public final xs n;
    public b87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final m87 w;
    public final m87 x;
    public final c8 y;

    public s87(defpackage.y87 r36, android.content.Context r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s87.<init>(y87, android.content.Context, int):void");
    }

    public final z77 a(z77 z77Var) {
        u77 u77Var;
        d87 d87Var = this.g0.d;
        b87 b87Var = d87Var.a;
        if (b87Var != null) {
            LongSparseArray longSparseArray = b87Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (u77Var = (u77) d87Var.a.d.valueAt(0)) != null) {
                if (u77Var.i) {
                    if (z77Var != null) {
                        return z77Var;
                    }
                    nu1 nu1Var = d87Var.d;
                    if (nu1Var != null) {
                        return nu1Var.a;
                    }
                }
                return u77Var.h;
            }
            return (z77) d87Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        z77 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                pv pvVar = this.f;
                if (i >= pvVar.getChildCount()) {
                    break;
                }
                childAt = pvVar.getChildAt(i);
                yn5 yn5Var = (yn5) childAt;
                if (yn5Var.getMessageObject() == null || (yn5Var.getMessageObject() != a && yn5Var.getMessageObject().j1() != a.j1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final u77 c(z77 z77Var) {
        if (z77Var.h1() != 0) {
            u77 u77Var = (u77) this.r.d.get(z77Var.h1());
            if (u77Var == null || (u77Var.d.size() > 1 && u77Var.e(z77Var) != null)) {
                return u77Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(hc2 hc2Var) {
        z77 a;
        if (hc2Var != null && hc2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (hc2Var.getMessageObject() == a || hc2Var.getMessageObject().j1() == a.j1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ca1 ca1Var = this.b;
        f87 f87Var = this.c;
        if (z) {
            f87Var.setTranslationY(0.0f);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            f87Var.setTranslationY(i);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ca1Var.getMeasuredHeight()) - pm.M(2.0f));
        }
        float x = ca1Var.getX();
        lte lteVar = this.d;
        lteVar.setTranslationX(x);
        lteVar.setTranslationY(ca1Var.getY());
    }

    public final void f() {
        y87 y87Var = this.g0;
        new j41(y87Var, y87Var.J).I(2131624012, rf6.M0(2131745968, null), rf6.M0(2131745967, null)).j();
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
            m87 m87Var = this.x;
            m87 m87Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (m87Var2 != null) {
                    m87Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(m87Var2, property, f6));
                }
                if (m87Var != null) {
                    m87Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(m87Var, property, f5));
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
                this.T.setInterpolator(t43.h);
                this.T.addListener(new ij4(this, z, (byte) 13));
                this.T.start();
                return;
            }
            if (m87Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                m87Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                m87Var2.setVisibility(i3);
            }
            if (m87Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                m87Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                m87Var.setVisibility(i2);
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

    public final void h(hc2 hc2Var) {
        URLSpan uRLSpan;
        tcd tcdVar;
        if (this.a == 2) {
            d87 d87Var = this.g0.d;
            if (!d87Var.n && (uRLSpan = d87Var.w) != null && (tcdVar = d87Var.v) != null && !(tcdVar instanceof jdd)) {
                hc2Var.I3(uRLSpan);
                return;
            }
        }
        hc2Var.I3(null);
    }

    public final void i() {
        int i;
        int i2;
        y87 y87Var = this.g0;
        d87 d87Var = y87Var.d;
        p87 p87Var = this.h;
        if (p87Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            z77 z77Var = (z77) this.r.f.get(i3);
            z77Var.M1 = true;
            z77Var.i2 = y87Var.a;
            boolean z = d87Var.k;
            fac facVar = z77Var.k;
            if (!z) {
                i = facVar.flags | 4;
                facVar.flags = i;
                z77Var.h2 = false;
            } else {
                i = facVar.flags & (-5);
                facVar.flags = i;
                z77Var.h2 = true;
            }
            if (this.a == 2) {
                tcd tcdVar = d87Var.v;
                if (tcdVar != null) {
                    mfc mfcVar = facVar.media;
                    if (mfcVar == null || mfcVar.webpage != tcdVar) {
                        facVar.flags = i | 512;
                        facVar.media = new mfc();
                        mfc mfcVar2 = z77Var.k.media;
                        mfcVar2.webpage = d87Var.v;
                        boolean z2 = d87Var.q;
                        mfcVar2.force_large_media = !z2;
                        mfcVar2.force_small_media = z2;
                        mfcVar2.manual = true;
                        z77Var.y = null;
                        z77Var.p0();
                        z77Var.p0 = null;
                        z77Var.q0 = null;
                        z77Var.n0 = null;
                        z77Var.o0 = null;
                        z77Var.s0(true);
                        z77Var.L(true);
                    }
                } else {
                    facVar.flags = i & (-513);
                    facVar.media = null;
                }
            }
            if (d87Var.l) {
                z77Var.z = null;
            } else {
                z77Var.l0();
            }
            if (z77Var.g4()) {
                c87 c87Var = (c87) z77Var.k.media;
                apc apcVar = c87Var.results;
                if (d87Var.l) {
                    i2 = 0;
                } else {
                    i2 = c87Var.a;
                }
                apcVar.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((uoc) this.r.h.get(i4)).chosen = !d87Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            p87Var.U((u77) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        y87 y87Var = this.g0;
        boolean z = y87Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        pv pvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = pvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < pvVar.getChildCount(); i4++) {
                View childAt = pvVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            b87 b87Var = this.r;
            if (b87Var != null && i3 != 0 && i3 <= b87Var.f.size()) {
                int d = c50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (pvVar.getMeasuredHeight() - this.V) + d;
                int i5 = pm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = pm.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - pm.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = vp1.x(getMeasuredHeight() - pm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - pm.M(8.0f)), 2.0f, pm.M(8.0f)) - this.V;
            this.W = x;
            if (x > pm.M(8.0f)) {
                this.W = pm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(pm.M(8.0f) + pvVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = y87Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y87Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    s87 s87Var = s87.this;
                    int i6 = (int) ((s87Var.V * floatValue) + (i * f2));
                    s87Var.a0 = i6;
                    s87Var.e((s87Var.W * floatValue) + (f * f2), i6);
                }
            });
            y87Var.h.setDuration(250L);
            y87Var.h.setInterpolator(jb2.V);
            y87Var.h.addListener(new qg4(this, (byte) 28));
            pm.i3(y87Var.H, 50L);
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
        z77 z77Var;
        z77 z77Var2;
        y87 y87Var = this.g0;
        d87 d87Var = y87Var.d;
        if (this.a == 0) {
            n87 n87Var = this.e;
            if (n87Var.v - n87Var.u <= gg7.w1(y87Var.x).r4.f2.f()) {
                hte hteVar = n87Var.W;
                if (hteVar != null) {
                    z77Var = ((hc2) hteVar).getMessageObject();
                } else {
                    z77Var = null;
                }
                z77 a = a(z77Var);
                if (d87Var.d != null && n87Var.w()) {
                    d87Var.e = n87Var.u;
                    d87Var.f = n87Var.v;
                    if (a != null) {
                        nu1 nu1Var = d87Var.d;
                        if (nu1Var.m || (z77Var2 = nu1Var.a) == null || z77Var2.j1() != a.j1()) {
                            d87Var.d = nu1.b(d87Var.e, d87Var.f, a);
                            y87Var.b();
                        }
                    }
                }
                n87Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        y87 y87Var = this.g0;
        s8d s8dVar = y87Var.n;
        d87 d87Var = y87Var.d;
        iqb iqbVar = y87Var.r;
        f87 f87Var = this.c;
        int i = this.a;
        if (i == 1) {
            b87 b87Var = d87Var.b;
            if (b87Var == null) {
                size = 0;
            } else {
                size = b87Var.g.size();
            }
            f87Var.b(rf6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!d87Var.h) {
                if (d87Var.m) {
                    if (s8dVar != null) {
                        M0 = rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                    } else if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                        M0 = rf6.M0(2131750496, null);
                    } else {
                        M0 = rf6.M0(2131750495, null);
                    }
                } else if (s8dVar != null) {
                    M0 = rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                } else if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                    M0 = rf6.M0(2131750499, null);
                } else {
                    M0 = rf6.M0(2131750498, null);
                }
            } else if (!d87Var.k) {
                if (s8dVar != null) {
                    M0 = rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                } else if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                    M0 = rf6.M0(2131750496, null);
                } else {
                    M0 = rf6.M0(2131750495, null);
                }
            } else if (s8dVar != null) {
                M0 = rf6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
            } else if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                M0 = rf6.M0(2131750499, null);
            } else {
                M0 = rf6.M0(2131750498, null);
            }
            f87Var.a(M0, z);
        } else if (i == 0) {
            if (d87Var.d != null && d87Var.a.j) {
                f87Var.b(rf6.M0(2131746413, null), z);
                f87Var.a(rf6.M0(2131746412, null), z);
                return;
            }
            f87Var.b(rf6.M0(2131748151, null), z);
            if (d87Var.a.j) {
                str = rf6.M0(2131748152, null);
            } else {
                str = "";
            }
            f87Var.a(str, z);
        } else if (i == 2) {
            f87Var.b(rf6.M0(2131748154, null), z);
            f87Var.a(rf6.M0(2131748155, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pm.e0(this.f, new i87(this, (byte) 0));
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
        y87 y87Var = this.g0;
        y87Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = y87Var.w;
        ca1 ca1Var = this.b;
        if (z2) {
            ca1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = pm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = pm.M(8.0f);
            ca1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(pm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = 0;
            ca1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - pm.M(6.0f)) - this.d0;
            if (ca1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ca1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ca1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ca1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                z77 z77Var = (z77) this.r.f.get(i4);
                if (y87Var.w) {
                    size = ca1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - pm.M(16.0f);
                }
                z77Var.e2 = size;
                z77Var.S1 = false;
                z77Var.M1 = true;
                xs xsVar = this.n;
                if (xsVar != null) {
                    xsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
