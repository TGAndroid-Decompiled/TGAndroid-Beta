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
public abstract class sb9 extends FrameLayout implements f38 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final fl2 K;
    public final FrameLayout L;
    public int M;
    public g76 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ka5 S;
    public boolean T;
    public int U;
    public final ua9 V;
    public ArrayList W;
    public final e a;
    public final fp0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final pgb d;
    public final ogb e;
    public final h8c f;
    public final tt0 h;
    public final y5d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final f81 x;
    public final p89 y;

    public sb9(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.h8c r36, defpackage.ko0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb9.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, h8c, ko0):void");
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

    public static void l(c8 c8Var, final pgb pgbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                pgb pgbVar2 = pgb.this;
                pgbVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = pgbVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = pgbVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    pgbVar2.g = i5;
                    pgbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                pgb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        pgb pgbVar;
        ob9 currentPage = getCurrentPage();
        if (currentPage != null && (pgbVar = currentPage.e) != null && currentPage.d) {
            int i = pgbVar.d;
            new tka(this.a, this.c, i, new l91(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        ogb ogbVar = this.e;
        if (ogbVar.h() && ogbVar.d().size() < pq7.v1(this.b).r4.G.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != hwc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return hh2.w(5, pq7.v1(i2).N0(Long.valueOf(-j)));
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
        int i5 = j38.M3;
        LinearLayout linearLayout = this.I;
        f81 f81Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                f81Var.setVisibility(i4);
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
        } else if (i == j38.N3) {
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
            f81Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.U) {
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
                this.U = 0;
                this.n.f(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        tt0 tt0Var = this.h;
        if (tt0Var != null && this.n != null) {
            tt0Var.n(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        pgb pgbVar;
        ob9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (pgbVar = currentPage.e) == null || !pgbVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - yz6.y(this.H, Math.max(cn.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < cn.M(240.0f)) {
            translationY += Math.min(cn.M(240.0f) - this.c0, cn.M(this.H));
        }
        return (int) (cn.M(this.H) - translationY);
    }

    public pgb getCurrentList() {
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public uo9 getCurrentListView() {
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public ob9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (ob9) currentView;
    }

    public int getGiftsCount() {
        int i;
        pgb pgbVar;
        int i2;
        ob9 currentPage = getCurrentPage();
        pgb pgbVar2 = this.d;
        if (currentPage != null && (pgbVar = currentPage.e) != pgbVar2) {
            if (pgbVar != null && (i2 = pgbVar.n) > 0) {
                return i2;
            }
        } else if (pgbVar2 != null && (i = pgbVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull b2 = pq7.v1(i4).b2(j);
            if (b2 == null) {
                return 0;
            }
            return b2.stargifts_count;
        }
        TLRPC.ChatFull O0 = pq7.v1(i4).O0(-j);
        if (O0 == null) {
            return 0;
        }
        return O0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        pgb pgbVar = this.d;
        if (pgbVar != null && !pgbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < pgbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) pgbVar.l.get(i2)).gift.getDocument();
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
        tt0 tt0Var = this.h;
        float f = 0.0f;
        if (tt0Var.getViewPages() != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    f = (((ob9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        y5d y5dVar = this.n;
        if (y5dVar != null) {
            return y5dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        ob9 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(kyc kycVar, String str) {
        int i;
        String M0;
        int i2;
        z66 z66Var;
        g76 g76Var = this.N;
        if (g76Var != null && (z66Var = g76Var.m) != null) {
            z66Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750094;
        } else {
            i = 2131749974;
        }
        String M02 = xo6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = xo6.M0(2131749975, null);
        }
        String M03 = xo6.M0(2131749976, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        el.O(context, this.a, M02, M0, M03, str, 12, xo6.M0(i2, null), this.f, new z92(kycVar, (byte) 2));
    }

    public final void j() {
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(ko0 ko0Var, no0 no0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        io0 c = ko0Var.c(view, no0Var, false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            y5d y5dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                ogb ogbVar = this.e;
                ogbVar.l(arrayList3);
                int i = 0;
                f(false);
                ob9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = ogbVar.f(currentPage.e.d) + 1;
                    }
                    y5dVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            a2b a2bVar = ((dza) this).e0;
            a2bVar.setReorderSaveShown(h);
            a2bVar.L1(true);
            a2bVar.W0();
            y5dVar.setReordering(z);
            if (!z) {
                ua9 ua9Var = this.V;
                cn.r(ua9Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    cn.g3(ua9Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        pgb pgbVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            ogb ogbVar = this.e;
            if (i2 < ogbVar.d().size()) {
                if (i2 >= 0 && i2 < ogbVar.d().size()) {
                    pgbVar = ogbVar.e(((TL_stars.TL_starGiftCollection) ogbVar.d().get(i2)).collection_id);
                } else {
                    pgbVar = null;
                }
                if (pgbVar != null) {
                    return pgbVar.l.isEmpty();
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
        a51 a51Var;
        tt0 tt0Var = this.h;
        if (tt0Var != null) {
            if (tt0Var.getCurrentPosition() == tt0Var.getNextPosition()) {
                if (n(tt0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(tt0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = tt0Var.getCurrentPositionAlpha() * f;
                if (n(tt0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (tt0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float y = yz6.y(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cn.M(68.0f) + 2) * nextPositionAlpha) + y;
            int i = 0;
            if (this.c0 > cn.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fp0 fp0Var = this.a0;
            fp0Var.a(z, true);
            float f3 = fp0Var.e;
            float V1 = cn.V1(cn.M(60.0f) + y, (cn.M(16.0f) * nextPositionAlpha) + y, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(cn.V1(cn.M(60.0f) + M, M, f3) - cn.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && tt0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            w51 w51Var = w51.x;
            if (w51Var != null && (a51Var = w51Var.e) != null) {
                a51Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        j38.f(i).b(this, j38.M3);
        j38.f(i).b(this, j38.N3);
        j38.f(i).b(this, 2);
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.o = true;
            pgbVar.a();
        }
        ogb ogbVar = this.e;
        if (ogbVar != null) {
            ogbVar.j = true;
            ogbVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ob9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        j38.f(i).n(this, j38.M3);
        j38.f(i).n(this, j38.N3);
        j38.f(i).n(this, 2);
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.o = false;
        }
        ogb ogbVar = this.e;
        if (ogbVar != null) {
            ogbVar.j = false;
        }
    }

    public final void p() {
        f81 f81Var = this.x;
        f81Var.updateColors();
        int i = l8c.xi;
        h8c h8cVar = this.f;
        int i1 = ((dza) this).e0.i1(l8c.u0(i, h8cVar));
        if (f81Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) f81Var.getBackground()).getPaint().getColor() != i1) {
                l8c.B1(i1, f81Var.getBackground());
                f81Var.invalidate();
            }
        } else {
            f81Var.setBackground(l8c.Z(cn.M(19.0f), i1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    ob9 ob9Var = (ob9) view;
                    h8c h8cVar2 = ob9Var.c;
                    if (ob9Var.r != null) {
                        ob9Var.w.setTextColor(l8c.u0(l8c.A6, h8cVar2));
                        ob9Var.x.setTextColor(l8c.u0(l8c.xi, h8cVar2));
                    } else {
                        ob9Var.I.setTextColor(l8c.u0(l8c.A6, h8cVar2));
                        ob9Var.J.setTextColor(l8c.u0(l8c.s6, h8cVar2));
                        ob9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(l8c.u0(l8c.d5, h8cVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof ob9) {
                ob9 ob9Var = (ob9) view;
                za zaVar = ob9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                ob9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(zaVar, new ab9(ob9Var, paddingTop2, (byte) 0));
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
        tt0 tt0Var = this.h;
        if (tt0Var.getViewPages() != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    ((ob9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        y5d y5dVar = this.n;
        if (y5dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cn.M(42.0f));
        float l = Utilities.l(cn.B1(min - this.P, -cn.M(42.0f), 0.0f));
        float V1 = cn.V1(0.9f, 1.0f, l);
        y5dVar.setTranslationY(min);
        y5dVar.setScaleX(V1);
        y5dVar.setScaleY(V1);
        tt0 tt0Var = this.h;
        if (tt0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    if (((ob9) view).M) {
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
        y5dVar.setAlpha(qhf.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ka5 ka5Var) {
        View[] viewPages;
        this.S = ka5Var;
        tt0 tt0Var = this.h;
        ka5Var.c(tt0Var);
        for (View view : tt0Var.getViewPages()) {
            if (view instanceof ob9) {
                ka5Var.b(((ob9) view).f);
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
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            ob9.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        tt0 tt0Var = this.h;
        if (tt0Var != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    ((ob9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
