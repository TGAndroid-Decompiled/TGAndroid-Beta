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
public abstract class f19 extends FrameLayout implements ut7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final ii2 H;
    public final FrameLayout I;
    public int J;
    public sy5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public t25 P;
    public boolean Q;
    public int R;
    public final h09 S;
    public ArrayList T;
    public final in0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final o4b d;
    public final n4b e;
    public final nvb f;
    public final xr0 h;
    public final sqc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final g61 x;
    public final gy8 y;

    public f19(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.nvb r36, defpackage.nm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f19.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, nvb, nm0):void");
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

    public static void l(c8 c8Var, final o4b o4bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                o4b o4bVar2 = o4b.this;
                o4bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = o4bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = o4bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    o4bVar2.g = i5;
                    o4bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                o4b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        o4b o4bVar;
        b19 currentPage = getCurrentPage();
        if (currentPage != null && (o4bVar = currentPage.e) != null && currentPage.d) {
            int i = o4bVar.d;
            new k9a(this.a, this.c, i, new m71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        n4b n4bVar = this.e;
        if (n4bVar.h() && n4bVar.d().size() < qh7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != uic.h(i2).e()) {
                return false;
            }
            return true;
        }
        return se2.w(5, qh7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = yt7.J3;
        LinearLayout linearLayout = this.F;
        g61 g61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                g61Var.setVisibility(i4);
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
        } else if (i == yt7.K3) {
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
            g61Var.setVisibility(i3);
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
                this.n.e(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        xr0 xr0Var = this.h;
        if (xr0Var != null && this.n != null) {
            xr0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        o4b o4bVar;
        b19 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (o4bVar = currentPage.e) == null || !o4bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - ez6.x(this.E, Math.max(ul.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < ul.M(240.0f)) {
            translationY += Math.min(ul.M(240.0f) - this.W, ul.M(this.E));
        }
        return (int) (ul.M(this.E) - translationY);
    }

    public o4b getCurrentList() {
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public ce9 getCurrentListView() {
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public b19 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (b19) currentView;
    }

    public int getGiftsCount() {
        int i;
        o4b o4bVar;
        int i2;
        b19 currentPage = getCurrentPage();
        o4b o4bVar2 = this.d;
        if (currentPage != null && (o4bVar = currentPage.e) != o4bVar2) {
            if (o4bVar != null && (i2 = o4bVar.n) > 0) {
                return i2;
            }
        } else if (o4bVar2 != null && (i = o4bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = qh7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = qh7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        o4b o4bVar = this.d;
        if (o4bVar != null && !o4bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < o4bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) o4bVar.l.get(i2)).gift.getDocument();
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
        xr0 xr0Var = this.h;
        float f = 0.0f;
        if (xr0Var.getViewPages() != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    f = (((b19) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        sqc sqcVar = this.n;
        if (sqcVar != null) {
            return sqcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        b19 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(mkc mkcVar, String str) {
        int i;
        String M0;
        int i2;
        ly5 ly5Var;
        sy5 sy5Var = this.K;
        if (sy5Var != null && (ly5Var = sy5Var.m) != null) {
            ly5Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750167;
        } else {
            i = 2131750047;
        }
        String M02 = fg6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = fg6.M0(2131750048, null);
        }
        String M03 = fg6.M0(2131750049, null);
        if (str != null) {
            i2 = 2131751293;
        } else {
            i2 = 2131751711;
        }
        xj.O(context, this.a, M02, M0, M03, str, 12, fg6.M0(i2, null), this.f, new y72(mkcVar, (byte) 2));
    }

    public final void j() {
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(nm0 nm0Var, px8 px8Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        lm0 c = nm0Var.c(view, px8Var, false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            sqc sqcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                n4b n4bVar = this.e;
                n4bVar.l(arrayList3);
                int i = 0;
                f(false);
                b19 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = n4bVar.f(currentPage.e.d) + 1;
                    }
                    sqcVar.f(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            oqa oqaVar = ((mna) this).b0;
            oqa.d(oqaVar, h);
            oqaVar.L1(true);
            oqaVar.U0();
            sqcVar.setReordering(z);
            if (!z) {
                h09 h09Var = this.S;
                ul.r(h09Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    ul.e3(h09Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        o4b o4bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            n4b n4bVar = this.e;
            if (i2 < n4bVar.d().size()) {
                if (i2 >= 0 && i2 < n4bVar.d().size()) {
                    o4bVar = n4bVar.e(((TL_stars.TL_starGiftCollection) n4bVar.d().get(i2)).collection_id);
                } else {
                    o4bVar = null;
                }
                if (o4bVar != null) {
                    return o4bVar.l.isEmpty();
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
        d31 d31Var;
        xr0 xr0Var = this.h;
        if (xr0Var != null) {
            if (xr0Var.getCurrentPosition() == xr0Var.getNextPosition()) {
                if (n(xr0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(xr0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = xr0Var.getCurrentPositionAlpha() * f;
                if (n(xr0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (xr0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = ez6.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((ul.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.W > ul.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            in0 in0Var = this.U;
            in0Var.a(z, true);
            float f3 = in0Var.e;
            float T1 = ul.T1(ul.M(60.0f) + x, (ul.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.I.setTranslationY(ul.T1(ul.M(60.0f) + M, M, f3) - ul.M(200.0f));
            frameLayout.setTranslationY(T1 - this.V);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && xr0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            z31 z31Var = z31.x;
            if (z31Var != null && (d31Var = z31Var.e) != null) {
                d31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        yt7.f(i).b(this, yt7.J3);
        yt7.f(i).b(this, yt7.K3);
        yt7.f(i).b(this, 2);
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        o4b o4bVar = this.d;
        if (o4bVar != null) {
            o4bVar.o = true;
            o4bVar.a();
        }
        n4b n4bVar = this.e;
        if (n4bVar != null) {
            n4bVar.j = true;
            n4bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        b19 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        yt7.f(i).n(this, yt7.J3);
        yt7.f(i).n(this, yt7.K3);
        yt7.f(i).n(this, 2);
        o4b o4bVar = this.d;
        if (o4bVar != null) {
            o4bVar.o = false;
        }
        n4b n4bVar = this.e;
        if (n4bVar != null) {
            n4bVar.j = false;
        }
    }

    public final void p() {
        g61 g61Var = this.x;
        g61Var.updateColors();
        int i = svb.Di;
        nvb nvbVar = this.f;
        int g1 = ((mna) this).b0.g1(svb.w0(i, nvbVar));
        if (g61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) g61Var.getBackground()).getPaint().getColor() != g1) {
                svb.C1(g1, g61Var.getBackground());
                g61Var.invalidate();
            }
        } else {
            g61Var.setBackground(svb.b0(ul.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    b19 b19Var = (b19) view;
                    nvb nvbVar2 = b19Var.c;
                    if (b19Var.r != null) {
                        b19Var.w.setTextColor(svb.w0(svb.G6, nvbVar2));
                        b19Var.x.setTextColor(svb.w0(svb.Di, nvbVar2));
                    } else {
                        b19Var.F.setTextColor(svb.w0(svb.G6, nvbVar2));
                        b19Var.G.setTextColor(svb.w0(svb.y6, nvbVar2));
                        b19Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(svb.w0(svb.j5, nvbVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof b19) {
                b19 b19Var = (b19) view;
                ya yaVar = b19Var.f;
                int paddingTop = yaVar.getPaddingTop();
                b19Var.h();
                int paddingTop2 = paddingTop - yaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    ul.K(yaVar, new n09(b19Var, paddingTop2, (byte) 0));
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
        xr0 xr0Var = this.h;
        if (xr0Var.getViewPages() != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    ((b19) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        sqc sqcVar = this.n;
        if (sqcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - ul.M(42.0f));
        float l = Utilities.l(ul.z1(min - this.M, -ul.M(42.0f), 0.0f));
        float T1 = ul.T1(0.9f, 1.0f, l);
        sqcVar.setTranslationY(min);
        sqcVar.setScaleX(T1);
        sqcVar.setScaleY(T1);
        xr0 xr0Var = this.h;
        if (xr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    if (((b19) view).J) {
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
        sqcVar.setAlpha(t1f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(t25 t25Var) {
        View[] viewPages;
        this.P = t25Var;
        xr0 xr0Var = this.h;
        t25Var.c(xr0Var);
        for (View view : xr0Var.getViewPages()) {
            if (view instanceof b19) {
                t25Var.b(((b19) view).f);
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
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            b19.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.W = i;
        o();
        xr0 xr0Var = this.h;
        if (xr0Var != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    ((b19) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
