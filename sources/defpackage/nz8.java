package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class nz8 extends FrameLayout implements zr7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final di2 G;
    public final FrameLayout H;
    public int I;
    public by5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public d25 O;
    public boolean P;
    public int Q;
    public final oy8 R;
    public final cn0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final s2b d;
    public final r2b e;
    public final rtb f;
    public final rr0 h;
    public final uoc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final a61 x;
    public byte y;

    public nz8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.rtb r36, defpackage.im0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, rtb, im0):void");
    }

    public static void j(a8 a8Var, final s2b s2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                s2b s2bVar2 = s2b.this;
                s2bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = s2bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = s2bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    s2bVar2.g = i5;
                    s2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                s2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        s2b s2bVar;
        jz8 currentPage = getCurrentPage();
        if (currentPage != null && (s2bVar = currentPage.e) != null && currentPage.d) {
            int i = s2bVar.d;
            new r7a(this.a, this.c, i, new g71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        r2b r2bVar = this.e;
        if (r2bVar.h() && r2bVar.d().size() < yg7.s1(this.b).l4.A.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != xgc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return ne2.w(5, yg7.s1(i2).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        if (this.c >= 0 || this.d.h == null) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int i5 = ds7.H3;
        LinearLayout linearLayout = this.E;
        a61 a61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                a61Var.setVisibility(i4);
                if (d()) {
                    i6 = 0;
                }
                linearLayout.setVisibility(i6);
                this.y = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.G.a(bool.booleanValue(), true);
                }
            }
        } else if (i == ds7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            a61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.y = (byte) 60;
            setVisibleHeight(this.U);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.Q > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.Q) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                }
            }
            if (i >= 0 && tL_starGiftCollection != null) {
                this.Q = 0;
                this.n.e(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        rr0 rr0Var = this.h;
        if (rr0Var != null && this.n != null) {
            rr0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        jz8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - my6.x(this.y, Math.max(ol.M(240.0f), this.U) + (-frameLayout.getTop()), 1);
        if (this.U < ol.M(240.0f)) {
            translationY += Math.min(ol.M(240.0f) - this.U, ol.M(this.y));
        }
        return (int) (ol.M(this.y) - translationY);
    }

    public s2b getCurrentList() {
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public lc9 getCurrentListView() {
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public jz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (jz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        s2b s2bVar;
        int i2;
        jz8 currentPage = getCurrentPage();
        s2b s2bVar2 = this.d;
        if (currentPage != null && (s2bVar = currentPage.e) != s2bVar2) {
            if (s2bVar != null && (i2 = s2bVar.n) > 0) {
                return i2;
            }
        } else if (s2bVar2 != null && (i = s2bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = yg7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = yg7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        s2b s2bVar = this.d;
        if (s2bVar != null && !s2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < s2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) s2bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        View[] viewPages;
        rr0 rr0Var = this.h;
        float f = 0.0f;
        if (rr0Var.getViewPages() != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    f = (((jz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        uoc uocVar = this.n;
        if (uocVar != null) {
            return uocVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(pic picVar, String str) {
        View view;
        int i;
        vx5 vx5Var;
        Context context = getContext();
        Activity X = ol.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        pd[] pdVarArr = new pd[1];
        rtb rtbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        pd pdVar = alertDialog$Builder.a;
        if (str != null) {
            pdVar.S = of6.M0(2131750166, null);
        } else {
            pdVar.S = of6.M0(2131750046, null);
            pdVar.U = of6.M0(2131750047, null);
        }
        yy8 yy8Var = new yy8(this, context, rtbVar);
        yy8Var.s0 = true;
        yy8Var.setOnEditorActionListener(new fw0(yy8Var, picVar, pdVarArr, view, (byte) 1));
        gw6.d0(this.b).O(ol.G0(), true);
        yy8Var.setTextSize(1, 18.0f);
        uub.X(yy8Var, wtb.j5, rtbVar);
        uub.l(yy8Var, 34, wtb.Oi, rtbVar);
        yy8Var.setHintText(of6.M0(2131750048, null));
        yy8Var.setFocusable(true);
        yy8Var.setInputType(147457);
        uub.F(yy8Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        yy8Var.setImeOptions(6);
        yy8Var.setBackgroundDrawable(null);
        yy8Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        yy8Var.addTextChangedListener(new yy1(yy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        yy8Var.setText(str);
        linearLayout.addView(yy8Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(of6.M0(i, null), new ld8(yy8Var, picVar, (byte) 14));
        alertDialog$Builder.g(of6.M0(2131752562, null), new yf8((byte) 7));
        pdVarArr[0] = pdVar;
        by5 by5Var = this.J;
        if (by5Var != null && (vx5Var = by5Var.m) != null) {
            vx5Var.setSoftInputMode(48);
        }
        ol.V2(X, this.a.getClassGuid());
        pdVarArr[0].setOnDismissListener(new kf(this, yy8Var, X, (byte) 7));
        pdVarArr[0].setOnShowListener(new pg(yy8Var, (byte) 5));
        pdVarArr[0].show();
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        pdVar2.c(-1);
        yy8Var.setSelection(yy8Var.getText().length());
    }

    public final void i() {
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        s2b s2bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            r2b r2bVar = this.e;
            if (i2 < r2bVar.d().size()) {
                if (i2 >= 0 && i2 < r2bVar.d().size()) {
                    s2bVar = r2bVar.e(((TL_stars.TL_starGiftCollection) r2bVar.d().get(i2)).collection_id);
                } else {
                    s2bVar = null;
                }
                if (s2bVar != null) {
                    return s2bVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        x21 x21Var;
        rr0 rr0Var = this.h;
        if (rr0Var != null) {
            if (rr0Var.getCurrentPosition() == rr0Var.getNextPosition()) {
                if (k(rr0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (k(rr0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = rr0Var.getCurrentPositionAlpha() * f;
                if (k(rr0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (rr0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = my6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((ol.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.U > ol.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            cn0 cn0Var = this.S;
            cn0Var.a(z, true);
            float f3 = cn0Var.e;
            float S1 = ol.S1(ol.M(60.0f) + x, (ol.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(ol.S1(ol.M(60.0f) + M, M, f3) - ol.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && rr0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            t31 t31Var = t31.x;
            if (t31Var != null && (x21Var = t31Var.e) != null) {
                x21Var.updatePosition();
            }
        }
    }

    public final void m() {
        a61 a61Var = this.x;
        a61Var.updateColors();
        int i = wtb.Fi;
        rtb rtbVar = this.f;
        int c1 = ((qla) this).W.c1(wtb.v0(i, rtbVar));
        if (a61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) a61Var.getBackground()).getPaint().getColor() != c1) {
                wtb.A1(c1, a61Var.getBackground());
                a61Var.invalidate();
            }
        } else {
            a61Var.setBackground(wtb.b0(ol.M(19.0f), c1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    jz8 jz8Var = (jz8) view;
                    rtb rtbVar2 = jz8Var.c;
                    if (jz8Var.r != null) {
                        jz8Var.w.setTextColor(wtb.v0(wtb.G6, rtbVar2));
                        jz8Var.x.setTextColor(wtb.v0(wtb.Fi, rtbVar2));
                    } else {
                        jz8Var.F.setTextColor(wtb.v0(wtb.G6, rtbVar2));
                        jz8Var.G.setTextColor(wtb.v0(wtb.y6, rtbVar2));
                        jz8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(wtb.v0(wtb.j5, rtbVar));
    }

    public final void n() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof jz8) {
                jz8 jz8Var = (jz8) view;
                wa waVar = jz8Var.f;
                int paddingTop = waVar.getPaddingTop();
                jz8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    ol.K(waVar, new uy8(jz8Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void o() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    ((jz8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ds7.f(i).b(this, ds7.H3);
        ds7.f(i).b(this, ds7.I3);
        ds7.f(i).b(this, 2);
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        s2b s2bVar = this.d;
        if (s2bVar != null) {
            s2bVar.o = true;
            s2bVar.a();
        }
        r2b r2bVar = this.e;
        if (r2bVar != null) {
            r2bVar.j = true;
            r2bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jz8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ds7.f(i).n(this, ds7.H3);
        ds7.f(i).n(this, ds7.I3);
        ds7.f(i).n(this, 2);
        s2b s2bVar = this.d;
        if (s2bVar != null) {
            s2bVar.o = false;
        }
        r2b r2bVar = this.e;
        if (r2bVar != null) {
            r2bVar.j = false;
        }
    }

    public final void p() {
        float f;
        View[] viewPages;
        float f2;
        uoc uocVar = this.n;
        if (uocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - ol.M(42.0f));
        float l = Utilities.l(ol.y1(min - this.L, -ol.M(42.0f), 0.0f));
        float S1 = ol.S1(0.9f, 1.0f, l);
        uocVar.setTranslationY(min);
        uocVar.setScaleX(S1);
        uocVar.setScaleY(S1);
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    if (((jz8) view).I) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    f += f2;
                }
            }
        } else {
            f = 0.0f;
        }
        uocVar.setAlpha(yze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(d25 d25Var) {
        View[] viewPages;
        this.O = d25Var;
        rr0 rr0Var = this.h;
        d25Var.c(rr0Var);
        for (View view : rr0Var.getViewPages()) {
            if (view instanceof jz8) {
                d25Var.b(((jz8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            n();
            p();
            l();
        }
    }

    public void setReordering(boolean z) {
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            jz8.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        if (this.P != z) {
            this.P = z;
            q(g());
            this.n.setReordering(z);
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new v96(profileActivity, (byte) 28));
                }
            }
            if (!z) {
                oy8 oy8Var = this.R;
                ol.r(oy8Var);
                ol.d3(oy8Var);
            }
        }
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.U = i;
        l();
        rr0 rr0Var = this.h;
        if (rr0Var != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    ((jz8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
