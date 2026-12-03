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
public abstract class pz8 extends FrameLayout implements as7 {
    public static final HashMap W = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final ei2 G;
    public final FrameLayout H;
    public int I;
    public dy5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public f25 O;
    public boolean P;
    public int Q;
    public final qy8 R;
    public ArrayList S;
    public final dn0 T;
    public int U;
    public int V;
    public final e a;
    public final int b;
    public final long c;
    public final t2b d;
    public final s2b e;
    public final stb f;
    public final sr0 h;
    public final voc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final b61 x;
    public byte y;

    public pz8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.stb r36, defpackage.jm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, stb, jm0):void");
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
        }
        return arrayList;
    }

    public static void k(a8 a8Var, final t2b t2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                t2b t2bVar2 = t2b.this;
                t2bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = t2bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = t2bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    t2bVar2.g = i5;
                    t2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                t2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        t2b t2bVar;
        lz8 currentPage = getCurrentPage();
        if (currentPage != null && (t2bVar = currentPage.e) != null && currentPage.d) {
            int i = t2bVar.d;
            new s7a(this.a, this.c, i, new h71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        s2b s2bVar = this.e;
        if (s2bVar.h() && s2bVar.d().size() < ah7.s1(this.b).n4.A.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != ygc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return oe2.w(5, ah7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = es7.H3;
        LinearLayout linearLayout = this.E;
        b61 b61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                b61Var.setVisibility(i4);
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
        } else if (i == es7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                q();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            b61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.y = (byte) 60;
            setVisibleHeight(this.V);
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
        sr0 sr0Var = this.h;
        if (sr0Var != null && this.n != null) {
            sr0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        t2b t2bVar;
        lz8 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (t2bVar = currentPage.e) == null || !t2bVar.l(currentPage.I)) {
            if (this.P && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - x07.x(this.y, Math.max(pl.M(240.0f), this.V) + (-frameLayout.getTop()), 1);
        if (this.V < pl.M(240.0f)) {
            translationY += Math.min(pl.M(240.0f) - this.V, pl.M(this.y));
        }
        return (int) (pl.M(this.y) - translationY);
    }

    public t2b getCurrentList() {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public mc9 getCurrentListView() {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public lz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (lz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        t2b t2bVar;
        int i2;
        lz8 currentPage = getCurrentPage();
        t2b t2bVar2 = this.d;
        if (currentPage != null && (t2bVar = currentPage.e) != t2bVar2) {
            if (t2bVar != null && (i2 = t2bVar.n) > 0) {
                return i2;
            }
        } else if (t2bVar2 != null && (i = t2bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = ah7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = ah7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        t2b t2bVar = this.d;
        if (t2bVar != null && !t2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < t2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) t2bVar.l.get(i2)).gift.getDocument();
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
        sr0 sr0Var = this.h;
        float f = 0.0f;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    f = (((lz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        voc vocVar = this.n;
        if (vocVar != null) {
            return vocVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.P) {
            return true;
        }
        lz8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(qic qicVar, String str) {
        View view;
        int i;
        xx5 xx5Var;
        Context context = getContext();
        Activity X = pl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        qd[] qdVarArr = new qd[1];
        stb stbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        if (str != null) {
            qdVar.S = qf6.M0(2131750166, null);
        } else {
            qdVar.S = qf6.M0(2131750046, null);
            qdVar.U = qf6.M0(2131750047, null);
        }
        az8 az8Var = new az8(this, context, stbVar);
        az8Var.s0 = true;
        az8Var.setOnEditorActionListener(new gw0(az8Var, qicVar, qdVarArr, view, (byte) 1));
        iw6.d0(this.b).O(pl.G0(), true);
        az8Var.setTextSize(1, 18.0f);
        uub.X(az8Var, wtb.j5, stbVar);
        uub.l(az8Var, 34, wtb.Oi, stbVar);
        az8Var.setHintText(qf6.M0(2131750048, null));
        az8Var.setFocusable(true);
        az8Var.setInputType(147457);
        uub.F(az8Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
        az8Var.setImeOptions(6);
        az8Var.setBackgroundDrawable(null);
        az8Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        az8Var.addTextChangedListener(new zy1(az8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        az8Var.setText(str);
        linearLayout.addView(az8Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(qf6.M0(i, null), new md8(az8Var, qicVar, (byte) 14));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new zf8((byte) 7));
        qdVarArr[0] = qdVar;
        dy5 dy5Var = this.J;
        if (dy5Var != null && (xx5Var = dy5Var.m) != null) {
            xx5Var.setSoftInputMode(48);
        }
        pl.W2(X, this.a.getClassGuid());
        qdVarArr[0].setOnDismissListener(new lf(this, az8Var, X, (byte) 7));
        qdVarArr[0].setOnShowListener(new qg(az8Var, (byte) 5));
        qdVarArr[0].show();
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.c(-1);
        az8Var.setSelection(az8Var.getText().length());
    }

    public final void j() {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void l(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.P != z) {
            voc vocVar = this.n;
            if (z) {
                this.S = getCollectionIds();
            } else if (!z2 && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.S;
                s2b s2bVar = this.e;
                s2bVar.l(arrayList3);
                int i = 0;
                f(false);
                lz8 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = s2bVar.f(currentPage.e.d) + 1;
                    }
                    vocVar.f(0.0f, i, i);
                }
            }
            this.P = z;
            boolean h = h();
            uoa uoaVar = ((sla) this).a0;
            uoa.d(uoaVar, h);
            uoaVar.L1(true);
            uoaVar.U0();
            vocVar.setReordering(z);
            if (!z) {
                qy8 qy8Var = this.R;
                pl.r(qy8Var);
                if (z2 && ((arrayList2 = this.S) == null || !arrayList2.equals(getCollectionIds()))) {
                    pl.e3(qy8Var);
                }
                this.S = null;
            }
        }
    }

    public final boolean m(int i) {
        t2b t2bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            s2b s2bVar = this.e;
            if (i2 < s2bVar.d().size()) {
                if (i2 >= 0 && i2 < s2bVar.d().size()) {
                    t2bVar = s2bVar.e(((TL_stars.TL_starGiftCollection) s2bVar.d().get(i2)).collection_id);
                } else {
                    t2bVar = null;
                }
                if (t2bVar != null) {
                    return t2bVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void n() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        y21 y21Var;
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            if (sr0Var.getCurrentPosition() == sr0Var.getNextPosition()) {
                if (m(sr0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (m(sr0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = sr0Var.getCurrentPositionAlpha() * f;
                if (m(sr0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (sr0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = x07.x(this.y, (-frameLayout.getTop()) + this.V, 1);
            float M = ((pl.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.V > pl.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            dn0 dn0Var = this.T;
            dn0Var.a(z, true);
            float f3 = dn0Var.e;
            float T1 = pl.T1(pl.M(60.0f) + x, (pl.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(pl.T1(pl.M(60.0f) + M, M, f3) - pl.M(200.0f));
            frameLayout.setTranslationY(T1 - this.U);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && sr0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            u31 u31Var = u31.x;
            if (u31Var != null && (y21Var = u31Var.e) != null) {
                y21Var.updatePosition();
            }
        }
    }

    public final void o() {
        b61 b61Var = this.x;
        b61Var.updateColors();
        int i = wtb.Fi;
        stb stbVar = this.f;
        int g1 = ((sla) this).a0.g1(wtb.v0(i, stbVar));
        if (b61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) b61Var.getBackground()).getPaint().getColor() != g1) {
                wtb.A1(g1, b61Var.getBackground());
                b61Var.invalidate();
            }
        } else {
            b61Var.setBackground(wtb.b0(pl.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    lz8 lz8Var = (lz8) view;
                    stb stbVar2 = lz8Var.c;
                    if (lz8Var.r != null) {
                        lz8Var.w.setTextColor(wtb.v0(wtb.G6, stbVar2));
                        lz8Var.x.setTextColor(wtb.v0(wtb.Fi, stbVar2));
                    } else {
                        lz8Var.F.setTextColor(wtb.v0(wtb.G6, stbVar2));
                        lz8Var.G.setTextColor(wtb.v0(wtb.y6, stbVar2));
                        lz8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(wtb.v0(wtb.j5, stbVar));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        es7.f(i).b(this, es7.H3);
        es7.f(i).b(this, es7.I3);
        es7.f(i).b(this, 2);
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        q();
        t2b t2bVar = this.d;
        if (t2bVar != null) {
            t2bVar.o = true;
            t2bVar.a();
        }
        s2b s2bVar = this.e;
        if (s2bVar != null) {
            s2bVar.j = true;
            s2bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        lz8 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        es7.f(i).n(this, es7.H3);
        es7.f(i).n(this, es7.I3);
        es7.f(i).n(this, 2);
        t2b t2bVar = this.d;
        if (t2bVar != null) {
            t2bVar.o = false;
        }
        s2b s2bVar = this.e;
        if (s2bVar != null) {
            s2bVar.j = false;
        }
    }

    public final void p() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof lz8) {
                lz8 lz8Var = (lz8) view;
                wa waVar = lz8Var.f;
                int paddingTop = waVar.getPaddingTop();
                lz8Var.h();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(waVar, new wy8(lz8Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void q() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    ((lz8) view).setHasTabs(z);
                }
            }
        }
    }

    public final void r() {
        float f;
        View[] viewPages;
        float f2;
        voc vocVar = this.n;
        if (vocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - pl.M(42.0f));
        float l = Utilities.l(pl.z1(min - this.L, -pl.M(42.0f), 0.0f));
        float T1 = pl.T1(0.9f, 1.0f, l);
        vocVar.setTranslationY(min);
        vocVar.setScaleX(T1);
        vocVar.setScaleY(T1);
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    if (((lz8) view).J) {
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
        vocVar.setAlpha(yze.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.U != i) {
            this.U = i;
            n();
        }
    }

    public void setGlassEngine(f25 f25Var) {
        View[] viewPages;
        this.O = f25Var;
        sr0 sr0Var = this.h;
        f25Var.c(sr0Var);
        for (View view : sr0Var.getViewPages()) {
            if (view instanceof lz8) {
                f25Var.b(((lz8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            p();
            r();
            n();
        }
    }

    public void setReordering(boolean z) {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            lz8.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        l(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.V = i;
        n();
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    ((lz8) view).setVisibleHeight(this.V);
                }
            }
        }
    }
}
