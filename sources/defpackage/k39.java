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
public abstract class k39 extends FrameLayout implements ov7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public t06 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public m45 P;
    public boolean Q;
    public int R;
    public final m29 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final v6b d;
    public final u6b e;
    public final ayb f;
    public final ds0 h;
    public final etc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o61 x;
    public final k09 y;

    public k39(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.ayb r36, defpackage.tm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k39.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, ayb, tm0):void");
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

    public static void l(c8 c8Var, final v6b v6bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                v6b v6bVar2 = v6b.this;
                v6bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = v6bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = v6bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    v6bVar2.g = i5;
                    v6bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                v6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        v6b v6bVar;
        g39 currentPage = getCurrentPage();
        if (currentPage != null && (v6bVar = currentPage.e) != null && currentPage.d) {
            int i = v6bVar.d;
            new gba(this.a, this.c, i, new u71(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        u6b u6bVar = this.e;
        if (u6bVar.h() && u6bVar.d().size() < mj7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != glc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return bf2.w(5, mj7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = sv7.J3;
        LinearLayout linearLayout = this.F;
        o61 o61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                o61Var.setVisibility(i4);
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
        } else if (i == sv7.K3) {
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
            o61Var.setVisibility(i3);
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
        ds0 ds0Var = this.h;
        if (ds0Var != null && this.n != null) {
            ds0Var.m(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        v6b v6bVar;
        g39 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (v6bVar = currentPage.e) == null || !v6bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - e37.x(this.E, Math.max(bm.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public v6b getCurrentList() {
        g39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public eg9 getCurrentListView() {
        g39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public g39 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (g39) currentView;
    }

    public int getGiftsCount() {
        int i;
        v6b v6bVar;
        int i2;
        g39 currentPage = getCurrentPage();
        v6b v6bVar2 = this.d;
        if (currentPage != null && (v6bVar = currentPage.e) != v6bVar2) {
            if (v6bVar != null && (i2 = v6bVar.n) > 0) {
                return i2;
            }
        } else if (v6bVar2 != null && (i = v6bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = mj7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = mj7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        v6b v6bVar = this.d;
        if (v6bVar != null && !v6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < v6bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) v6bVar.l.get(i2)).gift.getDocument();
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
        ds0 ds0Var = this.h;
        float f = 0.0f;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof g39) {
                    f = (((g39) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        etc etcVar = this.n;
        if (etcVar != null) {
            return etcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        g39 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(zmc zmcVar, String str) {
        int i;
        String M0;
        int i2;
        m06 m06Var;
        t06 t06Var = this.K;
        if (t06Var != null && (m06Var = t06Var.m) != null) {
            m06Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750164;
        } else {
            i = 2131750044;
        }
        String M02 = ii6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = ii6.M0(2131750045, null);
        }
        String M03 = ii6.M0(2131750046, null);
        if (str != null) {
            i2 = 2131751294;
        } else {
            i2 = 2131751712;
        }
        dk.O(context, this.a, M02, M0, M03, str, 12, ii6.M0(i2, null), this.f, new z72(zmcVar, (byte) 2));
    }

    public final void j() {
        g39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, rz8 rz8Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        rm0 c = tm0Var.c(view, rz8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            etc etcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                u6b u6bVar = this.e;
                u6bVar.l(arrayList3);
                int i = 0;
                f(false);
                g39 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = u6bVar.f(currentPage.e.d) + 1;
                    }
                    etcVar.g(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            rsa rsaVar = ((mpa) this).b0;
            rsa.d(rsaVar, h);
            rsaVar.L1(true);
            rsaVar.U0();
            etcVar.setReordering(z);
            if (!z) {
                m29 m29Var = this.S;
                bm.r(m29Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    bm.f3(m29Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        v6b v6bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            u6b u6bVar = this.e;
            if (i2 < u6bVar.d().size()) {
                if (i2 >= 0 && i2 < u6bVar.d().size()) {
                    v6bVar = u6bVar.e(((TL_stars.TL_starGiftCollection) u6bVar.d().get(i2)).collection_id);
                } else {
                    v6bVar = null;
                }
                if (v6bVar != null) {
                    return v6bVar.l.isEmpty();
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
        i31 i31Var;
        ds0 ds0Var = this.h;
        if (ds0Var != null) {
            if (ds0Var.getCurrentPosition() == ds0Var.getNextPosition()) {
                if (n(ds0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(ds0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = ds0Var.getCurrentPositionAlpha() * f;
                if (n(ds0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (ds0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = e37.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.W > bm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            on0 on0Var = this.U;
            on0Var.a(z, true);
            float f3 = on0Var.e;
            float U1 = bm.U1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.I.setTranslationY(bm.U1(bm.M(60.0f) + M, M, f3) - bm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.V);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && ds0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            e41 e41Var = e41.x;
            if (e41Var != null && (i31Var = e41Var.e) != null) {
                i31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        sv7.f(i).b(this, sv7.J3);
        sv7.f(i).b(this, sv7.K3);
        sv7.f(i).b(this, 2);
        g39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        v6b v6bVar = this.d;
        if (v6bVar != null) {
            v6bVar.o = true;
            v6bVar.a();
        }
        u6b u6bVar = this.e;
        if (u6bVar != null) {
            u6bVar.j = true;
            u6bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        g39 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        sv7.f(i).n(this, sv7.J3);
        sv7.f(i).n(this, sv7.K3);
        sv7.f(i).n(this, 2);
        v6b v6bVar = this.d;
        if (v6bVar != null) {
            v6bVar.o = false;
        }
        u6b u6bVar = this.e;
        if (u6bVar != null) {
            u6bVar.j = false;
        }
    }

    public final void p() {
        o61 o61Var = this.x;
        o61Var.updateColors();
        int i = eyb.xi;
        ayb aybVar = this.f;
        int g1 = ((mpa) this).b0.g1(eyb.u0(i, aybVar));
        if (o61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) o61Var.getBackground()).getPaint().getColor() != g1) {
                eyb.A1(g1, o61Var.getBackground());
                o61Var.invalidate();
            }
        } else {
            o61Var.setBackground(eyb.Y(bm.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    g39 g39Var = (g39) view;
                    ayb aybVar2 = g39Var.c;
                    if (g39Var.r != null) {
                        g39Var.w.setTextColor(eyb.u0(eyb.A6, aybVar2));
                        g39Var.x.setTextColor(eyb.u0(eyb.xi, aybVar2));
                    } else {
                        g39Var.F.setTextColor(eyb.u0(eyb.A6, aybVar2));
                        g39Var.G.setTextColor(eyb.u0(eyb.s6, aybVar2));
                        g39Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(eyb.u0(eyb.d5, aybVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof g39) {
                g39 g39Var = (g39) view;
                za zaVar = g39Var.f;
                int paddingTop = zaVar.getPaddingTop();
                g39Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new s29(g39Var, paddingTop2, (byte) 0));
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
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof g39) {
                    ((g39) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        etc etcVar = this.n;
        if (etcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        etcVar.setTranslationY(min);
        etcVar.setScaleX(U1);
        etcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof g39) {
                    if (((g39) view).J) {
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
        etcVar.setAlpha(o4f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(m45 m45Var) {
        View[] viewPages;
        this.P = m45Var;
        ds0 ds0Var = this.h;
        m45Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof g39) {
                m45Var.b(((g39) view).f);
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
        g39 currentPage = getCurrentPage();
        if (currentPage != null) {
            g39.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.W = i;
        o();
        ds0 ds0Var = this.h;
        if (ds0Var != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof g39) {
                    ((g39) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
