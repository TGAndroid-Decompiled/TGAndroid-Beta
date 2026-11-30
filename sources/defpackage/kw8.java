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
public abstract class kw8 extends FrameLayout implements ap7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final xg2 G;
    public final FrameLayout H;
    public int I;
    public gv5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public sz4 O;
    public boolean P;
    public int Q;
    public final lv8 R;
    public final fm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final nza d;
    public final mza e;
    public final kqb f;
    public final uq0 h;
    public final llc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final d51 x;
    public byte y;

    public kw8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.kqb r36, defpackage.ll0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, kqb, ll0):void");
    }

    public static void j(a8 a8Var, final nza nzaVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                nza nzaVar2 = nza.this;
                nzaVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = nzaVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = nzaVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    nzaVar2.g = i5;
                    nzaVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                nza.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        nza nzaVar;
        gw8 currentPage = getCurrentPage();
        if (currentPage != null && (nzaVar = currentPage.e) != null && currentPage.d) {
            int i = nzaVar.d;
            new s4a(this.a, this.c, i, new j61(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        mza mzaVar = this.e;
        if (mzaVar.h() && mzaVar.d().size() < ce7.s1(this.b).l4.z.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != pdc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return fd2.w(5, ce7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = ep7.I3;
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
        } else if (i == ep7.J3) {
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
        gw8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - uv6.x(this.y, Math.max(gl.M(240.0f), this.U) + (-frameLayout.getTop()), 1);
        if (this.U < gl.M(240.0f)) {
            translationY += Math.min(gl.M(240.0f) - this.U, gl.M(this.y));
        }
        return (int) (gl.M(this.y) - translationY);
    }

    public nza getCurrentList() {
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public l99 getCurrentListView() {
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public gw8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (gw8) currentView;
    }

    public int getGiftsCount() {
        int i;
        nza nzaVar;
        int i2;
        gw8 currentPage = getCurrentPage();
        nza nzaVar2 = this.d;
        if (currentPage != null && (nzaVar = currentPage.e) != nzaVar2) {
            if (nzaVar != null && (i2 = nzaVar.n) > 0) {
                return i2;
            }
        } else if (nzaVar2 != null && (i = nzaVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = ce7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = ce7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        nza nzaVar = this.d;
        if (nzaVar != null && !nzaVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < nzaVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) nzaVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof gw8) {
                    f = (((gw8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        llc llcVar = this.n;
        if (llcVar != null) {
            return llcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(gfc gfcVar, String str) {
        View view;
        int i;
        av5 av5Var;
        Context context = getContext();
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        hd[] hdVarArr = new hd[1];
        kqb kqbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        if (str != null) {
            hdVar.S = sc6.M0(2131750166, null);
        } else {
            hdVar.S = sc6.M0(2131750046, null);
            hdVar.U = sc6.M0(2131750047, null);
        }
        vv8 vv8Var = new vv8(this, context, kqbVar);
        vv8Var.s0 = true;
        vv8Var.setOnEditorActionListener(new iv0(vv8Var, gfcVar, hdVarArr, view, (byte) 1));
        ot6.d0(this.b).O(gl.G0(), true);
        vv8Var.setTextSize(1, 18.0f);
        nrb.X(vv8Var, pqb.j5, kqbVar);
        nrb.l(vv8Var, 34, pqb.Oi, kqbVar);
        vv8Var.setHintText(sc6.M0(2131750048, null));
        vv8Var.setFocusable(true);
        vv8Var.setInputType(147457);
        nrb.F(vv8Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        vv8Var.setImeOptions(6);
        vv8Var.setBackgroundDrawable(null);
        vv8Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        vv8Var.addTextChangedListener(new zx1(vv8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        vv8Var.setText(str);
        linearLayout.addView(vv8Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(sc6.M0(i, null), new ka8(vv8Var, gfcVar, (byte) 14));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 27));
        hdVarArr[0] = hdVar;
        gv5 gv5Var = this.J;
        if (gv5Var != null && (av5Var = gv5Var.m) != null) {
            av5Var.setSoftInputMode(48);
        }
        gl.V2(X, this.a.getClassGuid());
        hdVarArr[0].setOnDismissListener(new bf(this, vv8Var, X, (byte) 7));
        hdVarArr[0].setOnShowListener(new hg(vv8Var, (byte) 5));
        hdVarArr[0].show();
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.c(-1);
        vv8Var.setSelection(vv8Var.getText().length());
    }

    public final void i() {
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        nza nzaVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            mza mzaVar = this.e;
            if (i2 < mzaVar.d().size()) {
                if (i2 >= 0 && i2 < mzaVar.d().size()) {
                    nzaVar = mzaVar.e(((TL_stars.TL_starGiftCollection) mzaVar.d().get(i2)).collection_id);
                } else {
                    nzaVar = null;
                }
                if (nzaVar != null) {
                    return nzaVar.l.isEmpty();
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
            float x = uv6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((gl.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.U > gl.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fm0 fm0Var = this.S;
            fm0Var.a(z, true);
            float f3 = fm0Var.e;
            float S1 = gl.S1(gl.M(60.0f) + x, (gl.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(gl.S1(gl.M(60.0f) + M, M, f3) - gl.M(200.0f));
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
        int i = pqb.Fi;
        kqb kqbVar = this.f;
        int c1 = ((pia) this).W.c1(pqb.v0(i, kqbVar));
        if (d51Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) d51Var.getBackground()).getPaint().getColor() != c1) {
                pqb.A1(c1, d51Var.getBackground());
                d51Var.invalidate();
            }
        } else {
            d51Var.setBackground(pqb.b0(gl.M(19.0f), c1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    gw8 gw8Var = (gw8) view;
                    kqb kqbVar2 = gw8Var.c;
                    if (gw8Var.r != null) {
                        gw8Var.w.setTextColor(pqb.v0(pqb.G6, kqbVar2));
                        gw8Var.x.setTextColor(pqb.v0(pqb.Fi, kqbVar2));
                    } else {
                        gw8Var.F.setTextColor(pqb.v0(pqb.G6, kqbVar2));
                        gw8Var.G.setTextColor(pqb.v0(pqb.y6, kqbVar2));
                        gw8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(pqb.v0(pqb.j5, kqbVar));
    }

    public final void n() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof gw8) {
                gw8 gw8Var = (gw8) view;
                va vaVar = gw8Var.f;
                int paddingTop = vaVar.getPaddingTop();
                gw8Var.g();
                int paddingTop2 = paddingTop - vaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(vaVar, new rv8(gw8Var, paddingTop2, (byte) 0));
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
                if (view instanceof gw8) {
                    ((gw8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ep7.f(i).b(this, ep7.I3);
        ep7.f(i).b(this, ep7.J3);
        ep7.f(i).b(this, 2);
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        nza nzaVar = this.d;
        if (nzaVar != null) {
            nzaVar.o = true;
            nzaVar.a();
        }
        mza mzaVar = this.e;
        if (mzaVar != null) {
            mzaVar.j = true;
            mzaVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        gw8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ep7.f(i).n(this, ep7.I3);
        ep7.f(i).n(this, ep7.J3);
        ep7.f(i).n(this, 2);
        nza nzaVar = this.d;
        if (nzaVar != null) {
            nzaVar.o = false;
        }
        mza mzaVar = this.e;
        if (mzaVar != null) {
            mzaVar.j = false;
        }
    }

    public final void p() {
        float f;
        View[] viewPages;
        float f2;
        llc llcVar = this.n;
        if (llcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - gl.M(42.0f));
        float l = Utilities.l(gl.y1(min - this.L, -gl.M(42.0f), 0.0f));
        float S1 = gl.S1(0.9f, 1.0f, l);
        llcVar.setTranslationY(min);
        llcVar.setScaleX(S1);
        llcVar.setScaleY(S1);
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof gw8) {
                    if (((gw8) view).I) {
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
        llcVar.setAlpha(bwe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(sz4 sz4Var) {
        View[] viewPages;
        this.O = sz4Var;
        uq0 uq0Var = this.h;
        sz4Var.c(uq0Var);
        for (View view : uq0Var.getViewPages()) {
            if (view instanceof gw8) {
                sz4Var.b(((gw8) view).f);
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
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            gw8.a(currentPage, z);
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
                    gl.d3(new b76(profileActivity, (byte) 28));
                }
            }
            if (!z) {
                lv8 lv8Var = this.R;
                gl.r(lv8Var);
                gl.d3(lv8Var);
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
                if (view instanceof gw8) {
                    ((gw8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
