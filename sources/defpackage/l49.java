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
public abstract class l49 extends FrameLayout implements ax7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ki2 K;
    public final FrameLayout L;
    public int M;
    public h16 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public d65 S;
    public boolean T;
    public int U;
    public final o39 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final y6b d;
    public final x6b e;
    public final ule f;
    public final qs0 h;
    public final pjf n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final w61 x;
    public final sn8 y;

    public l49(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.ule r36, defpackage.kn0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l49.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, ule, kn0):void");
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((atc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(a8 a8Var, final y6b y6bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                y6b y6bVar2 = y6b.this;
                y6bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = y6bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = y6bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    y6bVar2.g = i5;
                    y6bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                y6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        y6b y6bVar;
        i49 currentPage = getCurrentPage();
        if (currentPage != null && (y6bVar = currentPage.e) != null && currentPage.d) {
            int i = y6bVar.d;
            new dca(this.a, this.c, i, new b81(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        x6b x6bVar = this.e;
        if (!x6bVar.h() || x6bVar.d().size() >= mk7.w1(this.b).r4.G.f()) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != t9f.h(i2).e()) {
                return false;
            }
            return true;
        }
        return qe2.w(5, mk7.w1(i2).O0(Long.valueOf(-j)));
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
        int i5 = ex7.M3;
        LinearLayout linearLayout = this.I;
        w61 w61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                w61Var.setVisibility(i4);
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
        } else if (i == ex7.N3) {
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
            w61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        atc atcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((atc) d.get(i)).collection_id == this.U) {
                        atcVar = (atc) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    atcVar = null;
                    break;
                }
            }
            if (i >= 0 && atcVar != null) {
                this.U = 0;
                this.n.f(atcVar.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        qs0 qs0Var = this.h;
        if (qs0Var != null && this.n != null) {
            qs0Var.n(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        y6b y6bVar;
        i49 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (y6bVar = currentPage.e) == null || !y6bVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - zt6.A(this.H, Math.max(nm.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < nm.M(240.0f)) {
            translationY += Math.min(nm.M(240.0f) - this.c0, nm.M(this.H));
        }
        return (int) (nm.M(this.H) - translationY);
    }

    public y6b getCurrentList() {
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public ch9 getCurrentListView() {
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public i49 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (i49) currentView;
    }

    public int getGiftsCount() {
        int i;
        y6b y6bVar;
        int i2;
        i49 currentPage = getCurrentPage();
        y6b y6bVar2 = this.d;
        if (currentPage != null && (y6bVar = currentPage.e) != y6bVar2) {
            if (y6bVar != null && (i2 = y6bVar.n) > 0) {
                return i2;
            }
        } else if (y6bVar2 != null && (i = y6bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            l2d c2 = mk7.w1(i4).c2(j);
            if (c2 == null) {
                return 0;
            }
            return c2.stargifts_count;
        }
        dxb P0 = mk7.w1(i4).P0(-j);
        if (P0 == null) {
            return 0;
        }
        return P0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        y6b y6bVar = this.d;
        if (y6bVar != null && !y6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < y6bVar.l.size(); i2++) {
                TLRPC.Document document = ((voc) y6bVar.l.get(i2)).gift.getDocument();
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
        qs0 qs0Var = this.h;
        float f = 0.0f;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    f = (((i49) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        pjf pjfVar = this.n;
        if (pjfVar != null) {
            return pjfVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        i49 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(ubf ubfVar, String str) {
        int i;
        String M0;
        int i2;
        a16 a16Var;
        h16 h16Var = this.N;
        if (h16Var != null && (a16Var = h16Var.m) != null) {
            a16Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750093;
        } else {
            i = 2131749973;
        }
        String M02 = fj6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = fj6.M0(2131749974, null);
        }
        String M03 = fj6.M0(2131749975, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        qk.O(context, this.a, M02, M0, M03, str, 12, fj6.M0(i2, null), this.f, new t72(ubfVar, (byte) 2));
    }

    public final void j() {
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(kn0 kn0Var, nn0 nn0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        in0 c = kn0Var.c(view, nn0Var, false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            pjf pjfVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                x6b x6bVar = this.e;
                x6bVar.l(arrayList3);
                int i = 0;
                f(false);
                i49 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = x6bVar.f(currentPage.e.d) + 1;
                    }
                    pjfVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            nsa nsaVar = ((eqa) this).e0;
            nsa.d(nsaVar, h);
            nsaVar.M1(true);
            nsaVar.X0();
            pjfVar.setReordering(z);
            if (!z) {
                o39 o39Var = this.V;
                nm.r(o39Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    nm.h3(o39Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        y6b y6bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            x6b x6bVar = this.e;
            if (i2 < x6bVar.d().size()) {
                if (i2 >= 0 && i2 < x6bVar.d().size()) {
                    y6bVar = x6bVar.e(((atc) x6bVar.d().get(i2)).collection_id);
                } else {
                    y6bVar = null;
                }
                if (y6bVar != null) {
                    return y6bVar.l.isEmpty();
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
        t31 t31Var;
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            if (qs0Var.getCurrentPosition() == qs0Var.getNextPosition()) {
                if (n(qs0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(qs0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = qs0Var.getCurrentPositionAlpha() * f;
                if (n(qs0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (qs0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float A = zt6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((nm.M(68.0f) + 2) * nextPositionAlpha) + A;
            int i = 0;
            if (this.c0 > nm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fo0 fo0Var = this.a0;
            fo0Var.a(z, true);
            float f3 = fo0Var.e;
            float V1 = nm.V1(nm.M(60.0f) + A, (nm.M(16.0f) * nextPositionAlpha) + A, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(nm.V1(nm.M(60.0f) + M, M, f3) - nm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && qs0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            o41 o41Var = o41.x;
            if (o41Var != null && (t31Var = o41Var.e) != null) {
                t31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ex7.f(i).b(this, ex7.M3);
        ex7.f(i).b(this, ex7.N3);
        ex7.f(i).b(this, 2);
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        y6b y6bVar = this.d;
        if (y6bVar != null) {
            y6bVar.o = true;
            y6bVar.a();
        }
        x6b x6bVar = this.e;
        if (x6bVar != null) {
            x6bVar.j = true;
            x6bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        i49 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ex7.f(i).n(this, ex7.M3);
        ex7.f(i).n(this, ex7.N3);
        ex7.f(i).n(this, 2);
        y6b y6bVar = this.d;
        if (y6bVar != null) {
            y6bVar.o = false;
        }
        x6b x6bVar = this.e;
        if (x6bVar != null) {
            x6bVar.j = false;
        }
    }

    public final void p() {
        w61 w61Var = this.x;
        w61Var.updateColors();
        int i = yle.xi;
        ule uleVar = this.f;
        int j1 = ((eqa) this).e0.j1(yle.u0(i, uleVar));
        if (w61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) w61Var.getBackground()).getPaint().getColor() != j1) {
                yle.B1(j1, w61Var.getBackground());
                w61Var.invalidate();
            }
        } else {
            w61Var.setBackground(yle.Z(nm.M(19.0f), j1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    i49 i49Var = (i49) view;
                    ule uleVar2 = i49Var.c;
                    if (i49Var.r != null) {
                        i49Var.w.setTextColor(yle.u0(yle.A6, uleVar2));
                        i49Var.x.setTextColor(yle.u0(yle.xi, uleVar2));
                    } else {
                        i49Var.I.setTextColor(yle.u0(yle.A6, uleVar2));
                        i49Var.J.setTextColor(yle.u0(yle.s6, uleVar2));
                        i49Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(yle.u0(yle.d5, uleVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof i49) {
                i49 i49Var = (i49) view;
                xa xaVar = i49Var.f;
                int paddingTop = xaVar.getPaddingTop();
                i49Var.h();
                int paddingTop2 = paddingTop - xaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(xaVar, new u39(i49Var, paddingTop2, (byte) 0));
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
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    ((i49) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        pjf pjfVar = this.n;
        if (pjfVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - nm.M(42.0f));
        float l = Utilities.l(nm.B1(min - this.P, -nm.M(42.0f), 0.0f));
        float V1 = nm.V1(0.9f, 1.0f, l);
        pjfVar.setTranslationY(min);
        pjfVar.setScaleX(V1);
        pjfVar.setScaleY(V1);
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    if (((i49) view).M) {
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
        pjfVar.setAlpha(mvh.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(d65 d65Var) {
        View[] viewPages;
        this.S = d65Var;
        qs0 qs0Var = this.h;
        d65Var.c(qs0Var);
        for (View view : qs0Var.getViewPages()) {
            if (view instanceof i49) {
                d65Var.b(((i49) view).f);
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
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            i49.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    ((i49) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
