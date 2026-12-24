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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class b59 extends FrameLayout implements tw7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public g16 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public x45 P;
    public boolean Q;
    public int R;
    public final d49 S;
    public ArrayList T;
    public final mn0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final r8b d;
    public final q8b e;
    public final k0c f;
    public final bs0 h;
    public final nwc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final y19 y;

    public b59(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.k0c r36, defpackage.sm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b59.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, k0c, sm0):void");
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

    public static void l(c8 c8Var, final r8b r8bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                r8b r8bVar2 = r8b.this;
                r8bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = r8bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = r8bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    r8bVar2.g = i5;
                    r8bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                r8b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        r8b r8bVar;
        x49 currentPage = getCurrentPage();
        if (currentPage != null && (r8bVar = currentPage.e) != null && currentPage.d) {
            int i = r8bVar.d;
            new dda(this.a, this.c, i, new r71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        q8b q8bVar = this.e;
        if (q8bVar.h() && q8bVar.d().size() < pk7.u1(this.b).n4.G.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != znc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return bf2.w(5, pk7.u1(i2).M0(Long.valueOf(-j)));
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
        int i5 = xw7.M3;
        LinearLayout linearLayout = this.F;
        l61 l61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                l61Var.setVisibility(i4);
                if (d()) {
                    i6 = 0;
                }
                linearLayout.setVisibility(i6);
                this.E = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.H.a(bool.booleanValue(), true);
                }
            }
        } else if (i == xw7.N3) {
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
            l61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.E = (byte) 60;
            setVisibleHeight(this.W);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.R > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.R) {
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
                this.R = 0;
                this.n.f(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        bs0 bs0Var = this.h;
        if (bs0Var != null && this.n != null) {
            bs0Var.o(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        r8b r8bVar;
        x49 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (r8bVar = currentPage.e) == null || !r8bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - j47.x(this.E, Math.max(bm.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public r8b getCurrentList() {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public bi9 getCurrentListView() {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public x49 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (x49) currentView;
    }

    public int getGiftsCount() {
        int i;
        r8b r8bVar;
        int i2;
        x49 currentPage = getCurrentPage();
        r8b r8bVar2 = this.d;
        if (currentPage != null && (r8bVar = currentPage.e) != r8bVar2) {
            if (r8bVar != null && (i2 = r8bVar.n) > 0) {
                return i2;
            }
        } else if (r8bVar2 != null && (i = r8bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull a2 = pk7.u1(i4).a2(j);
            if (a2 == null) {
                return 0;
            }
            return a2.stargifts_count;
        }
        TLRPC.ChatFull N0 = pk7.u1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        r8b r8bVar = this.d;
        if (r8bVar != null && !r8bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < r8bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) r8bVar.l.get(i2)).gift.getDocument();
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
        bs0 bs0Var = this.h;
        float f = 0.0f;
        if (bs0Var.getViewPages() != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    f = (((x49) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        nwc nwcVar = this.n;
        if (nwcVar != null) {
            return nwcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        x49 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(cqc cqcVar, String str) {
        int i;
        String M0;
        int i2;
        z06 z06Var;
        g16 g16Var = this.K;
        if (g16Var != null && (z06Var = g16Var.m) != null) {
            z06Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750127;
        } else {
            i = 2131750007;
        }
        String M02 = wi6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = wi6.M0(2131750008, null);
        }
        String M03 = wi6.M0(2131750009, null);
        if (str != null) {
            i2 = 2131751291;
        } else {
            i2 = 2131751709;
        }
        dk.O(context, this.a, M02, M0, M03, str, 12, wi6.M0(i2, null), this.f, new u72(cqcVar, (byte) 2));
    }

    public final void j() {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(sm0 sm0Var, vm0 vm0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        qm0 c = sm0Var.c(view, vm0Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            nwc nwcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                q8b q8bVar = this.e;
                q8bVar.l(arrayList3);
                int i = 0;
                f(false);
                x49 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = q8bVar.f(currentPage.e.d) + 1;
                    }
                    nwcVar.g(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            kua kuaVar = ((mra) this).b0;
            kua.d(kuaVar, h);
            kuaVar.L1(true);
            kuaVar.W0();
            nwcVar.setReordering(z);
            if (!z) {
                d49 d49Var = this.S;
                bm.r(d49Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    bm.g3(d49Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        r8b r8bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            q8b q8bVar = this.e;
            if (i2 < q8bVar.d().size()) {
                if (i2 >= 0 && i2 < q8bVar.d().size()) {
                    r8bVar = q8bVar.e(((TL_stars.TL_starGiftCollection) q8bVar.d().get(i2)).collection_id);
                } else {
                    r8bVar = null;
                }
                if (r8bVar != null) {
                    return r8bVar.l.isEmpty();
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
        f31 f31Var;
        bs0 bs0Var = this.h;
        if (bs0Var != null) {
            if (bs0Var.getCurrentPosition() == bs0Var.getNextPosition()) {
                if (n(bs0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(bs0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = bs0Var.getCurrentPositionAlpha() * f;
                if (n(bs0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (bs0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = j47.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.W > bm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            mn0 mn0Var = this.U;
            mn0Var.a(z, true);
            float f3 = mn0Var.e;
            float V1 = bm.V1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.I.setTranslationY(bm.V1(bm.M(60.0f) + M, M, f3) - bm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.V);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && bs0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            b41 b41Var = b41.x;
            if (b41Var != null && (f31Var = b41Var.e) != null) {
                f31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        xw7.f(i).b(this, xw7.M3);
        xw7.f(i).b(this, xw7.N3);
        xw7.f(i).b(this, 2);
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        r8b r8bVar = this.d;
        if (r8bVar != null) {
            r8bVar.o = true;
            r8bVar.a();
        }
        q8b q8bVar = this.e;
        if (q8bVar != null) {
            q8bVar.j = true;
            q8bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        x49 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        xw7.f(i).n(this, xw7.M3);
        xw7.f(i).n(this, xw7.N3);
        xw7.f(i).n(this, 2);
        r8b r8bVar = this.d;
        if (r8bVar != null) {
            r8bVar.o = false;
        }
        q8b q8bVar = this.e;
        if (q8bVar != null) {
            q8bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = p0c.xi;
        k0c k0cVar = this.f;
        int i1 = ((mra) this).b0.i1(p0c.u0(i, k0cVar));
        if (l61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != i1) {
                p0c.A1(i1, l61Var.getBackground());
                l61Var.invalidate();
            }
        } else {
            l61Var.setBackground(p0c.Z(bm.M(19.0f), i1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    x49 x49Var = (x49) view;
                    k0c k0cVar2 = x49Var.c;
                    if (x49Var.r != null) {
                        x49Var.w.setTextColor(p0c.u0(p0c.A6, k0cVar2));
                        x49Var.x.setTextColor(p0c.u0(p0c.xi, k0cVar2));
                    } else {
                        x49Var.F.setTextColor(p0c.u0(p0c.A6, k0cVar2));
                        x49Var.G.setTextColor(p0c.u0(p0c.s6, k0cVar2));
                        x49Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(p0c.u0(p0c.d5, k0cVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof x49) {
                x49 x49Var = (x49) view;
                za zaVar = x49Var.f;
                int paddingTop = zaVar.getPaddingTop();
                x49Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new j49(x49Var, paddingTop2, (byte) 0));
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
        bs0 bs0Var = this.h;
        if (bs0Var.getViewPages() != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    ((x49) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        nwc nwcVar = this.n;
        if (nwcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.B1(min - this.M, -bm.M(42.0f), 0.0f));
        float V1 = bm.V1(0.9f, 1.0f, l);
        nwcVar.setTranslationY(min);
        nwcVar.setScaleX(V1);
        nwcVar.setScaleY(V1);
        bs0 bs0Var = this.h;
        if (bs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    if (((x49) view).J) {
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
        nwcVar.setAlpha(u7f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(x45 x45Var) {
        View[] viewPages;
        this.P = x45Var;
        bs0 bs0Var = this.h;
        x45Var.c(bs0Var);
        for (View view : bs0Var.getViewPages()) {
            if (view instanceof x49) {
                x45Var.b(((x49) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.M != i) {
            this.M = i;
            q();
            s();
            o();
        }
    }

    public void setReordering(boolean z) {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            x49.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.W = i;
        o();
        bs0 bs0Var = this.h;
        if (bs0Var != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    ((x49) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
