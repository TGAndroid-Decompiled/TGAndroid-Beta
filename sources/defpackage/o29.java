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
public abstract class o29 extends FrameLayout implements zu7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final mi2 H;
    public final FrameLayout I;
    public int J;
    public wz5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public y35 P;
    public boolean Q;
    public int R;
    public final q19 S;
    public ArrayList T;
    public final nn0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final j5b d;
    public final i5b e;
    public final iwb f;
    public final cs0 h;
    public final lrc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final mz8 y;

    public o29(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.iwb r36, defpackage.sm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o29.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, iwb, sm0):void");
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

    public static void l(c8 c8Var, final j5b j5bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                j5b j5bVar2 = j5b.this;
                j5bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = j5bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = j5bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    j5bVar2.g = i5;
                    j5bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                j5b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        j5b j5bVar;
        k29 currentPage = getCurrentPage();
        if (currentPage != null && (j5bVar = currentPage.e) != null && currentPage.d) {
            int i = j5bVar.d;
            new faa(this.a, this.c, i, new r71(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        i5b i5bVar = this.e;
        if (i5bVar.h() && i5bVar.d().size() < xi7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != njc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return we2.w(5, xi7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = dv7.J3;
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
        } else if (i == dv7.K3) {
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
                this.n.e(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        cs0 cs0Var = this.h;
        if (cs0Var != null && this.n != null) {
            cs0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        j5b j5bVar;
        k29 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (j5bVar = currentPage.e) == null || !j5bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - j07.x(this.E, Math.max(bm.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public j5b getCurrentList() {
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public hf9 getCurrentListView() {
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public k29 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (k29) currentView;
    }

    public int getGiftsCount() {
        int i;
        j5b j5bVar;
        int i2;
        k29 currentPage = getCurrentPage();
        j5b j5bVar2 = this.d;
        if (currentPage != null && (j5bVar = currentPage.e) != j5bVar2) {
            if (j5bVar != null && (i2 = j5bVar.n) > 0) {
                return i2;
            }
        } else if (j5bVar2 != null && (i = j5bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = xi7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = xi7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        j5b j5bVar = this.d;
        if (j5bVar != null && !j5bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < j5bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) j5bVar.l.get(i2)).gift.getDocument();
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
        cs0 cs0Var = this.h;
        float f = 0.0f;
        if (cs0Var.getViewPages() != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    f = (((k29) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        lrc lrcVar = this.n;
        if (lrcVar != null) {
            return lrcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        k29 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(glc glcVar, String str) {
        int i;
        String M0;
        int i2;
        pz5 pz5Var;
        wz5 wz5Var = this.K;
        if (wz5Var != null && (pz5Var = wz5Var.m) != null) {
            pz5Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750167;
        } else {
            i = 2131750047;
        }
        String M02 = kh6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = kh6.M0(2131750048, null);
        }
        String M03 = kh6.M0(2131750049, null);
        if (str != null) {
            i2 = 2131751293;
        } else {
            i2 = 2131751711;
        }
        dk.O(context, this.a, M02, M0, M03, str, 12, kh6.M0(i2, null), this.f, new c82(glcVar, (byte) 2));
    }

    public final void j() {
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(sm0 sm0Var, vy8 vy8Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        qm0 c = sm0Var.c(view, vy8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            lrc lrcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                i5b i5bVar = this.e;
                i5bVar.l(arrayList3);
                int i = 0;
                f(false);
                k29 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = i5bVar.f(currentPage.e.d) + 1;
                    }
                    lrcVar.f(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            kra kraVar = ((goa) this).b0;
            kraVar.setReorderSaveShown(h);
            kraVar.L1(true);
            kraVar.U0();
            lrcVar.setReordering(z);
            if (!z) {
                q19 q19Var = this.S;
                bm.r(q19Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    bm.f3(q19Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        j5b j5bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            i5b i5bVar = this.e;
            if (i2 < i5bVar.d().size()) {
                if (i2 >= 0 && i2 < i5bVar.d().size()) {
                    j5bVar = i5bVar.e(((TL_stars.TL_starGiftCollection) i5bVar.d().get(i2)).collection_id);
                } else {
                    j5bVar = null;
                }
                if (j5bVar != null) {
                    return j5bVar.l.isEmpty();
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
        cs0 cs0Var = this.h;
        if (cs0Var != null) {
            if (cs0Var.getCurrentPosition() == cs0Var.getNextPosition()) {
                if (n(cs0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(cs0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = cs0Var.getCurrentPositionAlpha() * f;
                if (n(cs0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (cs0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = j07.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.W > bm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            nn0 nn0Var = this.U;
            nn0Var.a(z, true);
            float f3 = nn0Var.e;
            float U1 = bm.U1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.I.setTranslationY(bm.U1(bm.M(60.0f) + M, M, f3) - bm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.V);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && cs0Var.getPositionAnimated() >= 0.5f) {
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
        dv7.f(i).b(this, dv7.J3);
        dv7.f(i).b(this, dv7.K3);
        dv7.f(i).b(this, 2);
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        j5b j5bVar = this.d;
        if (j5bVar != null) {
            j5bVar.o = true;
            j5bVar.a();
        }
        i5b i5bVar = this.e;
        if (i5bVar != null) {
            i5bVar.j = true;
            i5bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        k29 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        dv7.f(i).n(this, dv7.J3);
        dv7.f(i).n(this, dv7.K3);
        dv7.f(i).n(this, 2);
        j5b j5bVar = this.d;
        if (j5bVar != null) {
            j5bVar.o = false;
        }
        i5b i5bVar = this.e;
        if (i5bVar != null) {
            i5bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = nwb.Di;
        iwb iwbVar = this.f;
        int g1 = ((goa) this).b0.g1(nwb.w0(i, iwbVar));
        if (l61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != g1) {
                nwb.C1(g1, l61Var.getBackground());
                l61Var.invalidate();
            }
        } else {
            l61Var.setBackground(nwb.b0(bm.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    k29 k29Var = (k29) view;
                    iwb iwbVar2 = k29Var.c;
                    if (k29Var.r != null) {
                        k29Var.w.setTextColor(nwb.w0(nwb.G6, iwbVar2));
                        k29Var.x.setTextColor(nwb.w0(nwb.Di, iwbVar2));
                    } else {
                        k29Var.F.setTextColor(nwb.w0(nwb.G6, iwbVar2));
                        k29Var.G.setTextColor(nwb.w0(nwb.y6, iwbVar2));
                        k29Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(nwb.w0(nwb.j5, iwbVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof k29) {
                k29 k29Var = (k29) view;
                za zaVar = k29Var.f;
                int paddingTop = zaVar.getPaddingTop();
                k29Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new w19(k29Var, paddingTop2, (byte) 0));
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
        cs0 cs0Var = this.h;
        if (cs0Var.getViewPages() != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    ((k29) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        lrc lrcVar = this.n;
        if (lrcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        lrcVar.setTranslationY(min);
        lrcVar.setScaleX(U1);
        lrcVar.setScaleY(U1);
        cs0 cs0Var = this.h;
        if (cs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    if (((k29) view).J) {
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
        lrcVar.setAlpha(r2f.a(f, 0.0f, 1.0f) * l);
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
        cs0 cs0Var = this.h;
        y35Var.c(cs0Var);
        for (View view : cs0Var.getViewPages()) {
            if (view instanceof k29) {
                y35Var.b(((k29) view).f);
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
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            k29.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.W = i;
        o();
        cs0 cs0Var = this.h;
        if (cs0Var != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    ((k29) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
