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
public abstract class tx8 extends FrameLayout implements hq7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final yg2 G;
    public final FrameLayout H;
    public int I;
    public jw5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public n05 O;
    public boolean P;
    public int Q;
    public final uw8 R;
    public final fm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final v0b d;
    public final t0b e;
    public final trb f;
    public final uq0 h;
    public final tmc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final d51 x;
    public byte y;

    public tx8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.trb r36, defpackage.ll0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, trb, ll0):void");
    }

    public static void j(a8 a8Var, final v0b v0bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                v0b v0bVar2 = v0b.this;
                v0bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = v0bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = v0bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    v0bVar2.g = i5;
                    v0bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                v0b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        v0b v0bVar;
        px8 currentPage = getCurrentPage();
        if (currentPage != null && (v0bVar = currentPage.e) != null && currentPage.d) {
            int i = v0bVar.d;
            new z5a(this.a, this.c, i, new j61(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        t0b t0bVar = this.e;
        if (t0bVar.h() && t0bVar.d().size() < ef7.s1(this.b).l4.z.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != wec.h(i2).e()) {
                return false;
            }
            return true;
        }
        return gd2.w(5, ef7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = lq7.H3;
        LinearLayout linearLayout = this.E;
        d51 d51Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                d51Var.setVisibility(i4);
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
        } else if (i == lq7.I3) {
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
            d51Var.setVisibility(i3);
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
        uq0 uq0Var = this.h;
        if (uq0Var != null && this.n != null) {
            uq0Var.m(z);
            e();
        }
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        px8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - uv6.y(this.y, Math.max(hl.M(240.0f), this.U) + (-frameLayout.getTop()), 1);
        if (this.U < hl.M(240.0f)) {
            translationY += Math.min(hl.M(240.0f) - this.U, hl.M(this.y));
        }
        return (int) (hl.M(this.y) - translationY);
    }

    public v0b getCurrentList() {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public ra9 getCurrentListView() {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public px8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (px8) currentView;
    }

    public int getGiftsCount() {
        int i;
        v0b v0bVar;
        int i2;
        px8 currentPage = getCurrentPage();
        v0b v0bVar2 = this.d;
        if (currentPage != null && (v0bVar = currentPage.e) != v0bVar2) {
            if (v0bVar != null && (i2 = v0bVar.n) > 0) {
                return i2;
            }
        } else if (v0bVar2 != null && (i = v0bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = ef7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = ef7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        v0b v0bVar = this.d;
        if (v0bVar != null && !v0bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < v0bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) v0bVar.l.get(i2)).gift.getDocument();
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
        uq0 uq0Var = this.h;
        float f = 0.0f;
        if (uq0Var.getViewPages() != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    f = (((px8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        tmc tmcVar = this.n;
        if (tmcVar != null) {
            return tmcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(ngc ngcVar, String str) {
        View view;
        int i;
        dw5 dw5Var;
        Context context = getContext();
        Activity X = hl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        id[] idVarArr = new id[1];
        trb trbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        id idVar = alertDialog$Builder.a;
        if (str != null) {
            idVar.S = xd6.M0(2131750166, null);
        } else {
            idVar.S = xd6.M0(2131750046, null);
            idVar.U = xd6.M0(2131750047, null);
        }
        ex8 ex8Var = new ex8(this, context, trbVar);
        ex8Var.s0 = true;
        ex8Var.setOnEditorActionListener(new iv0(ex8Var, ngcVar, idVarArr, view, (byte) 1));
        qu6.d0(this.b).O(hl.G0(), true);
        ex8Var.setTextSize(1, 18.0f);
        vsb.X(ex8Var, xrb.j5, trbVar);
        vsb.l(ex8Var, 34, xrb.Oi, trbVar);
        ex8Var.setHintText(xd6.M0(2131750048, null));
        ex8Var.setFocusable(true);
        ex8Var.setInputType(147457);
        vsb.F(ex8Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        ex8Var.setImeOptions(6);
        ex8Var.setBackgroundDrawable(null);
        ex8Var.setPadding(0, hl.M(6.0f), 0, hl.M(6.0f));
        ex8Var.addTextChangedListener(new zx1(ex8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ex8Var.setText(str);
        linearLayout.addView(ex8Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        idVar.a = hl.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(xd6.M0(i, null), new rb8(ex8Var, ngcVar, (byte) 14));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new vd8((byte) 8));
        idVarArr[0] = idVar;
        jw5 jw5Var = this.J;
        if (jw5Var != null && (dw5Var = jw5Var.m) != null) {
            dw5Var.setSoftInputMode(48);
        }
        hl.V2(X, this.a.getClassGuid());
        idVarArr[0].setOnDismissListener(new cf(this, ex8Var, X, (byte) 7));
        idVarArr[0].setOnShowListener(new ig(ex8Var, (byte) 5));
        idVarArr[0].show();
        id idVar2 = idVarArr[0];
        idVar2.k0 = false;
        idVar2.c(-1);
        ex8Var.setSelection(ex8Var.getText().length());
    }

    public final void i() {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        v0b v0bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            t0b t0bVar = this.e;
            if (i2 < t0bVar.d().size()) {
                if (i2 >= 0 && i2 < t0bVar.d().size()) {
                    v0bVar = t0bVar.e(((TL_stars.TL_starGiftCollection) t0bVar.d().get(i2)).collection_id);
                } else {
                    v0bVar = null;
                }
                if (v0bVar != null) {
                    return v0bVar.l.isEmpty();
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
        a21 a21Var;
        uq0 uq0Var = this.h;
        if (uq0Var != null) {
            if (uq0Var.getCurrentPosition() == uq0Var.getNextPosition()) {
                if (k(uq0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (k(uq0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = uq0Var.getCurrentPositionAlpha() * f;
                if (k(uq0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (uq0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float y = uv6.y(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((hl.M(68.0f) + 2) * nextPositionAlpha) + y;
            int i = 0;
            if (this.U > hl.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fm0 fm0Var = this.S;
            fm0Var.a(z, true);
            float f3 = fm0Var.e;
            float S1 = hl.S1(hl.M(60.0f) + y, (hl.M(16.0f) * nextPositionAlpha) + y, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(hl.S1(hl.M(60.0f) + M, M, f3) - hl.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && uq0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            w21 w21Var = w21.x;
            if (w21Var != null && (a21Var = w21Var.e) != null) {
                a21Var.updatePosition();
            }
        }
    }

    public final void m() {
        d51 d51Var = this.x;
        d51Var.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.f;
        int c1 = ((wja) this).W.c1(xrb.v0(i, trbVar));
        if (d51Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) d51Var.getBackground()).getPaint().getColor() != c1) {
                xrb.A1(c1, d51Var.getBackground());
                d51Var.invalidate();
            }
        } else {
            d51Var.setBackground(xrb.b0(hl.M(19.0f), c1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    px8 px8Var = (px8) view;
                    trb trbVar2 = px8Var.c;
                    if (px8Var.r != null) {
                        px8Var.w.setTextColor(xrb.v0(xrb.G6, trbVar2));
                        px8Var.x.setTextColor(xrb.v0(xrb.Fi, trbVar2));
                    } else {
                        px8Var.F.setTextColor(xrb.v0(xrb.G6, trbVar2));
                        px8Var.G.setTextColor(xrb.v0(xrb.y6, trbVar2));
                        px8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(xrb.v0(xrb.j5, trbVar));
    }

    public final void n() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof px8) {
                px8 px8Var = (px8) view;
                wa waVar = px8Var.f;
                int paddingTop = waVar.getPaddingTop();
                px8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    hl.K(waVar, new ax8(px8Var, paddingTop2, (byte) 0));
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
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    ((px8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        lq7.f(i).b(this, lq7.H3);
        lq7.f(i).b(this, lq7.I3);
        lq7.f(i).b(this, 2);
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        v0b v0bVar = this.d;
        if (v0bVar != null) {
            v0bVar.o = true;
            v0bVar.a();
        }
        t0b t0bVar = this.e;
        if (t0bVar != null) {
            t0bVar.j = true;
            t0bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        px8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        lq7.f(i).n(this, lq7.H3);
        lq7.f(i).n(this, lq7.I3);
        lq7.f(i).n(this, 2);
        v0b v0bVar = this.d;
        if (v0bVar != null) {
            v0bVar.o = false;
        }
        t0b t0bVar = this.e;
        if (t0bVar != null) {
            t0bVar.j = false;
        }
    }

    public final void p() {
        float f;
        View[] viewPages;
        float f2;
        tmc tmcVar = this.n;
        if (tmcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - hl.M(42.0f));
        float l = Utilities.l(hl.y1(min - this.L, -hl.M(42.0f), 0.0f));
        float S1 = hl.S1(0.9f, 1.0f, l);
        tmcVar.setTranslationY(min);
        tmcVar.setScaleX(S1);
        tmcVar.setScaleY(S1);
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    if (((px8) view).I) {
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
        tmcVar.setAlpha(xxe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(n05 n05Var) {
        View[] viewPages;
        this.O = n05Var;
        uq0 uq0Var = this.h;
        n05Var.c(uq0Var);
        for (View view : uq0Var.getViewPages()) {
            if (view instanceof px8) {
                n05Var.b(((px8) view).f);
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
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            px8.a(currentPage, z);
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
                    profileActivity.j3(false);
                    hl.d3(new f86(profileActivity, (byte) 28));
                }
            }
            if (!z) {
                uw8 uw8Var = this.R;
                hl.r(uw8Var);
                hl.d3(uw8Var);
            }
        }
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.U = i;
        l();
        uq0 uq0Var = this.h;
        if (uq0Var != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    ((px8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
