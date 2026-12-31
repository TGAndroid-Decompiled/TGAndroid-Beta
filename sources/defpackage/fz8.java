package defpackage;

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
import org.telegram.ui.ActionBar.e;
public abstract class fz8 extends FrameLayout implements ss7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final xg2 K;
    public final FrameLayout L;
    public int M;
    public wx5 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public j35 S;
    public boolean T;
    public int U;
    public final jy8 V;
    public ArrayList W;
    public final e a;
    public final zn0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final c0b d;
    public final b0b e;
    public final wue f;
    public final hs0 h;
    public final trf n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final k61 x;
    public final yi8 y;

    public fz8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.wue r36, defpackage.en0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, wue, en0):void");
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((kxc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(c8 c8Var, final c0b c0bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                c0b c0bVar2 = c0b.this;
                c0bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = c0bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = c0bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    c0bVar2.g = i5;
                    c0bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                c0b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        c0b c0bVar;
        cz8 currentPage = getCurrentPage();
        if (currentPage != null && (c0bVar = currentPage.e) != null && currentPage.d) {
            int i = c0bVar.d;
            new d6a(this.a, this.c, i, new p71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        b0b b0bVar = this.e;
        if (!b0bVar.h() || b0bVar.d().size() >= gg7.w1(this.b).r4.G.f()) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != zhf.h(i2).e()) {
                return false;
            }
            return true;
        }
        return gd2.w(5, gg7.w1(i2).O0(Long.valueOf(-j)));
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
        int i5 = ws7.M3;
        LinearLayout linearLayout = this.I;
        k61 k61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                k61Var.setVisibility(i4);
                if (d()) {
                    i6 = 0;
                }
                linearLayout.setVisibility(i6);
                this.H = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.K.a(bool.booleanValue(), true);
                }
            }
        } else if (i == ws7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            k61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        kxc kxcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((kxc) d.get(i)).collection_id == this.U) {
                        kxcVar = (kxc) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    kxcVar = null;
                    break;
                }
            }
            if (i >= 0 && kxcVar != null) {
                this.U = 0;
                this.n.f(kxcVar.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        hs0 hs0Var = this.h;
        if (hs0Var != null && this.n != null) {
            hs0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        c0b c0bVar;
        cz8 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (c0bVar = currentPage.e) == null || !c0bVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - zo6.A(this.H, Math.max(pm.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < pm.M(240.0f)) {
            translationY += Math.min(pm.M(240.0f) - this.c0, pm.M(this.H));
        }
        return (int) (pm.M(this.H) - translationY);
    }

    public c0b getCurrentList() {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public rb9 getCurrentListView() {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public cz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (cz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        c0b c0bVar;
        int i2;
        cz8 currentPage = getCurrentPage();
        c0b c0bVar2 = this.d;
        if (currentPage != null && (c0bVar = currentPage.e) != c0bVar2) {
            if (c0bVar != null && (i2 = c0bVar.n) > 0) {
                return i2;
            }
        } else if (c0bVar2 != null && (i = c0bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            t8d c2 = gg7.w1(i4).c2(j);
            if (c2 == null) {
                return 0;
            }
            return c2.stargifts_count;
        }
        lqb P0 = gg7.w1(i4).P0(-j);
        if (P0 == null) {
            return 0;
        }
        return P0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        c0b c0bVar = this.d;
        if (c0bVar != null && !c0bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < c0bVar.l.size(); i2++) {
                TLRPC.Document b = roe.b(((etc) c0bVar.l.get(i2)).gift);
                if (b != null && hashSet.add(Long.valueOf(b.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(b.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        View[] viewPages;
        hs0 hs0Var = this.h;
        float f = 0.0f;
        if (hs0Var.getViewPages() != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    f = (((cz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        trf trfVar = this.n;
        if (trfVar != null) {
            return trfVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        cz8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(yjf yjfVar, String str) {
        int i;
        String M0;
        int i2;
        px5 px5Var;
        wx5 wx5Var = this.N;
        if (wx5Var != null && (px5Var = wx5Var.m) != null) {
            px5Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750093;
        } else {
            i = 2131749973;
        }
        String M02 = rf6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = rf6.M0(2131749974, null);
        }
        String M03 = rf6.M0(2131749975, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        sk.O(context, this.a, M02, M0, M03, str, 12, rf6.M0(i2, null), this.f, new o62(yjfVar, (byte) 2));
    }

    public final void j() {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(en0 en0Var, hn0 hn0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        cn0 c = en0Var.c(view, hn0Var, false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            trf trfVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                b0b b0bVar = this.e;
                b0bVar.l(arrayList3);
                int i = 0;
                f(false);
                cz8 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = b0bVar.f(currentPage.e.d) + 1;
                    }
                    trfVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            tla tlaVar = ((sja) this).e0;
            tla.d(tlaVar, h);
            tlaVar.M1(true);
            tlaVar.X0();
            trfVar.setReordering(z);
            if (!z) {
                jy8 jy8Var = this.V;
                pm.r(jy8Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    pm.h3(jy8Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        c0b c0bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            b0b b0bVar = this.e;
            if (i2 < b0bVar.d().size()) {
                if (i2 >= 0 && i2 < b0bVar.d().size()) {
                    c0bVar = b0bVar.e(((kxc) b0bVar.d().get(i2)).collection_id);
                } else {
                    c0bVar = null;
                }
                if (c0bVar != null) {
                    return c0bVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        h31 h31Var;
        hs0 hs0Var = this.h;
        if (hs0Var != null) {
            if (hs0Var.getCurrentPosition() == hs0Var.getNextPosition()) {
                if (n(hs0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(hs0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = hs0Var.getCurrentPositionAlpha() * f;
                if (n(hs0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (hs0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float A = zo6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((pm.M(68.0f) + 2) * nextPositionAlpha) + A;
            int i = 0;
            if (this.c0 > pm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            zn0 zn0Var = this.a0;
            zn0Var.a(z, true);
            float f3 = zn0Var.e;
            float V1 = pm.V1(pm.M(60.0f) + A, (pm.M(16.0f) * nextPositionAlpha) + A, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(pm.V1(pm.M(60.0f) + M, M, f3) - pm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && hs0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            c41 c41Var = c41.x;
            if (c41Var != null && (h31Var = c41Var.e) != null) {
                h31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ws7.f(i).b(this, ws7.M3);
        ws7.f(i).b(this, ws7.N3);
        ws7.f(i).b(this, 2);
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        c0b c0bVar = this.d;
        if (c0bVar != null) {
            c0bVar.o = true;
            c0bVar.a();
        }
        b0b b0bVar = this.e;
        if (b0bVar != null) {
            b0bVar.j = true;
            b0bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        cz8 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ws7.f(i).n(this, ws7.M3);
        ws7.f(i).n(this, ws7.N3);
        ws7.f(i).n(this, 2);
        c0b c0bVar = this.d;
        if (c0bVar != null) {
            c0bVar.o = false;
        }
        b0b b0bVar = this.e;
        if (b0bVar != null) {
            b0bVar.j = false;
        }
    }

    public final void p() {
        k61 k61Var = this.x;
        k61Var.updateColors();
        int i = ave.xi;
        wue wueVar = this.f;
        int j1 = ((sja) this).e0.j1(ave.u0(i, wueVar));
        if (k61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) k61Var.getBackground()).getPaint().getColor() != j1) {
                ave.B1(j1, k61Var.getBackground());
                k61Var.invalidate();
            }
        } else {
            k61Var.setBackground(ave.Z(pm.M(19.0f), j1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    cz8 cz8Var = (cz8) view;
                    wue wueVar2 = cz8Var.c;
                    if (cz8Var.r != null) {
                        cz8Var.w.setTextColor(ave.u0(ave.A6, wueVar2));
                        cz8Var.x.setTextColor(ave.u0(ave.xi, wueVar2));
                    } else {
                        cz8Var.I.setTextColor(ave.u0(ave.A6, wueVar2));
                        cz8Var.J.setTextColor(ave.u0(ave.s6, wueVar2));
                        cz8Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(ave.u0(ave.d5, wueVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof cz8) {
                cz8 cz8Var = (cz8) view;
                za zaVar = cz8Var.f;
                int paddingTop = zaVar.getPaddingTop();
                cz8Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(zaVar, new py8(cz8Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void r() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        hs0 hs0Var = this.h;
        if (hs0Var.getViewPages() != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    ((cz8) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        trf trfVar = this.n;
        if (trfVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - pm.M(42.0f));
        float l = Utilities.l(pm.B1(min - this.P, -pm.M(42.0f), 0.0f));
        float V1 = pm.V1(0.9f, 1.0f, l);
        trfVar.setTranslationY(min);
        trfVar.setScaleX(V1);
        trfVar.setScaleY(V1);
        hs0 hs0Var = this.h;
        if (hs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    if (((cz8) view).M) {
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
        trfVar.setAlpha(o3i.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(j35 j35Var) {
        View[] viewPages;
        this.S = j35Var;
        hs0 hs0Var = this.h;
        j35Var.c(hs0Var);
        for (View view : hs0Var.getViewPages()) {
            if (view instanceof cz8) {
                j35Var.b(((cz8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.P != i) {
            this.P = i;
            q();
            s();
            o();
        }
    }

    public void setReordering(boolean z) {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            cz8.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        hs0 hs0Var = this.h;
        if (hs0Var != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    ((cz8) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
