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
public abstract class d29 extends FrameLayout implements nu7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final mi2 H;
    public final FrameLayout I;
    public int J;
    public uz5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public y35 P;
    public boolean Q;
    public int R;
    public final f19 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final f5b d;
    public final e5b e;
    public final ewb f;
    public final ds0 h;
    public final brc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final dz8 y;

    public d29(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.ewb r36, defpackage.tm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d29.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, ewb, tm0):void");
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

    public static void l(c8 c8Var, final f5b f5bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                f5b f5bVar2 = f5b.this;
                f5bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = f5bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = f5bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    f5bVar2.g = i5;
                    f5bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                f5b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        f5b f5bVar;
        z19 currentPage = getCurrentPage();
        if (currentPage != null && (f5bVar = currentPage.e) != null && currentPage.d) {
            int i = f5bVar.d;
            new x9a(this.a, this.c, i, new r71(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        e5b e5bVar = this.e;
        if (e5bVar.h() && e5bVar.d().size() < li7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != djc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return ve2.w(5, li7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = ru7.J3;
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
        } else if (i == ru7.K3) {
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
        ds0 ds0Var = this.h;
        if (ds0Var != null && this.n != null) {
            ds0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        f5b f5bVar;
        z19 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f5bVar = currentPage.e) == null || !f5bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - xz6.x(this.E, Math.max(am.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < am.M(240.0f)) {
            translationY += Math.min(am.M(240.0f) - this.W, am.M(this.E));
        }
        return (int) (am.M(this.E) - translationY);
    }

    public f5b getCurrentList() {
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public ye9 getCurrentListView() {
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public z19 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (z19) currentView;
    }

    public int getGiftsCount() {
        int i;
        f5b f5bVar;
        int i2;
        z19 currentPage = getCurrentPage();
        f5b f5bVar2 = this.d;
        if (currentPage != null && (f5bVar = currentPage.e) != f5bVar2) {
            if (f5bVar != null && (i2 = f5bVar.n) > 0) {
                return i2;
            }
        } else if (f5bVar2 != null && (i = f5bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = li7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = li7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        f5b f5bVar = this.d;
        if (f5bVar != null && !f5bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < f5bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) f5bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof z19) {
                    f = (((z19) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        brc brcVar = this.n;
        if (brcVar != null) {
            return brcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        z19 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(xkc xkcVar, String str) {
        int i;
        String M0;
        int i2;
        nz5 nz5Var;
        uz5 uz5Var = this.K;
        if (uz5Var != null && (nz5Var = uz5Var.m) != null) {
            nz5Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750168;
        } else {
            i = 2131750048;
        }
        String M02 = jh6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = jh6.M0(2131750049, null);
        }
        String M03 = jh6.M0(2131750050, null);
        if (str != null) {
            i2 = 2131751294;
        } else {
            i2 = 2131751712;
        }
        ck.O(context, this.a, M02, M0, M03, str, 12, jh6.M0(i2, null), this.f, new z72(xkcVar, (byte) 2));
    }

    public final void j() {
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, my8 my8Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        rm0 c = tm0Var.c(view, my8Var, false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            brc brcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                e5b e5bVar = this.e;
                e5bVar.l(arrayList3);
                int i = 0;
                f(false);
                z19 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = e5bVar.f(currentPage.e.d) + 1;
                    }
                    brcVar.g(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            era eraVar = ((aoa) this).b0;
            era.d(eraVar, h);
            eraVar.L1(true);
            eraVar.U0();
            brcVar.setReordering(z);
            if (!z) {
                f19 f19Var = this.S;
                am.r(f19Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    am.f3(f19Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        f5b f5bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            e5b e5bVar = this.e;
            if (i2 < e5bVar.d().size()) {
                if (i2 >= 0 && i2 < e5bVar.d().size()) {
                    f5bVar = e5bVar.e(((TL_stars.TL_starGiftCollection) e5bVar.d().get(i2)).collection_id);
                } else {
                    f5bVar = null;
                }
                if (f5bVar != null) {
                    return f5bVar.l.isEmpty();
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
            float x = xz6.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((am.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.W > am.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            on0 on0Var = this.U;
            on0Var.a(z, true);
            float f3 = on0Var.e;
            float U1 = am.U1(am.M(60.0f) + x, (am.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.I.setTranslationY(am.U1(am.M(60.0f) + M, M, f3) - am.M(200.0f));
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
        ru7.f(i).b(this, ru7.J3);
        ru7.f(i).b(this, ru7.K3);
        ru7.f(i).b(this, 2);
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        f5b f5bVar = this.d;
        if (f5bVar != null) {
            f5bVar.o = true;
            f5bVar.a();
        }
        e5b e5bVar = this.e;
        if (e5bVar != null) {
            e5bVar.j = true;
            e5bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        z19 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ru7.f(i).n(this, ru7.J3);
        ru7.f(i).n(this, ru7.K3);
        ru7.f(i).n(this, 2);
        f5b f5bVar = this.d;
        if (f5bVar != null) {
            f5bVar.o = false;
        }
        e5b e5bVar = this.e;
        if (e5bVar != null) {
            e5bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = jwb.Di;
        ewb ewbVar = this.f;
        int g1 = ((aoa) this).b0.g1(jwb.w0(i, ewbVar));
        if (l61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != g1) {
                jwb.C1(g1, l61Var.getBackground());
                l61Var.invalidate();
            }
        } else {
            l61Var.setBackground(jwb.b0(am.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    z19 z19Var = (z19) view;
                    ewb ewbVar2 = z19Var.c;
                    if (z19Var.r != null) {
                        z19Var.w.setTextColor(jwb.w0(jwb.G6, ewbVar2));
                        z19Var.x.setTextColor(jwb.w0(jwb.Di, ewbVar2));
                    } else {
                        z19Var.F.setTextColor(jwb.w0(jwb.G6, ewbVar2));
                        z19Var.G.setTextColor(jwb.w0(jwb.y6, ewbVar2));
                        z19Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(jwb.w0(jwb.j5, ewbVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof z19) {
                z19 z19Var = (z19) view;
                ya yaVar = z19Var.f;
                int paddingTop = yaVar.getPaddingTop();
                z19Var.h();
                int paddingTop2 = paddingTop - yaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    am.K(yaVar, new l19(z19Var, paddingTop2, (byte) 0));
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
                if (view instanceof z19) {
                    ((z19) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        brc brcVar = this.n;
        if (brcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - am.M(42.0f));
        float l = Utilities.l(am.A1(min - this.M, -am.M(42.0f), 0.0f));
        float U1 = am.U1(0.9f, 1.0f, l);
        brcVar.setTranslationY(min);
        brcVar.setScaleX(U1);
        brcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof z19) {
                    if (((z19) view).J) {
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
        brcVar.setAlpha(i2f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(y35 y35Var) {
        View[] viewPages;
        this.P = y35Var;
        ds0 ds0Var = this.h;
        y35Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof z19) {
                y35Var.b(((z19) view).f);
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
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            z19.a(currentPage, z);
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
                if (view instanceof z19) {
                    ((z19) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
