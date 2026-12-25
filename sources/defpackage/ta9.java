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
public abstract class ta9 extends FrameLayout implements r28 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final dl2 K;
    public final FrameLayout L;
    public int M;
    public d76 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ia5 S;
    public boolean T;
    public int U;
    public final v99 V;
    public ArrayList W;
    public final e a;
    public final ep0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final qfb d;
    public final pfb e;
    public final z6c f;
    public final st0 h;
    public final n4d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final d81 x;
    public final s79 y;

    public ta9(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.z6c r36, defpackage.jo0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta9.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, z6c, jo0):void");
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

    public static void l(c8 c8Var, final qfb qfbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                qfb qfbVar2 = qfb.this;
                qfbVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = qfbVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = qfbVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    qfbVar2.g = i5;
                    qfbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                qfb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        qfb qfbVar;
        pa9 currentPage = getCurrentPage();
        if (currentPage != null && (qfbVar = currentPage.e) != null && currentPage.d) {
            int i = qfbVar.d;
            new sja(this.a, this.c, i, new j91(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        pfb pfbVar = this.e;
        if (pfbVar.h() && pfbVar.d().size() < cq7.w1(this.b).r4.G.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != yuc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return fh2.w(5, cq7.w1(i2).O0(Long.valueOf(-j)));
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
        int i5 = v28.M3;
        LinearLayout linearLayout = this.I;
        d81 d81Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                d81Var.setVisibility(i4);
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
        } else if (i == v28.N3) {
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
            d81Var.setVisibility(i3);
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
        st0 st0Var = this.h;
        if (st0Var != null && this.n != null) {
            st0Var.n(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        qfb qfbVar;
        pa9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (qfbVar = currentPage.e) == null || !qfbVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - jz6.z(this.H, Math.max(cn.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < cn.M(240.0f)) {
            translationY += Math.min(cn.M(240.0f) - this.c0, cn.M(this.H));
        }
        return (int) (cn.M(this.H) - translationY);
    }

    public qfb getCurrentList() {
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public un9 getCurrentListView() {
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public pa9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (pa9) currentView;
    }

    public int getGiftsCount() {
        int i;
        qfb qfbVar;
        int i2;
        pa9 currentPage = getCurrentPage();
        qfb qfbVar2 = this.d;
        if (currentPage != null && (qfbVar = currentPage.e) != qfbVar2) {
            if (qfbVar != null && (i2 = qfbVar.n) > 0) {
                return i2;
            }
        } else if (qfbVar2 != null && (i = qfbVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull c2 = cq7.w1(i4).c2(j);
            if (c2 == null) {
                return 0;
            }
            return c2.stargifts_count;
        }
        TLRPC.ChatFull P0 = cq7.w1(i4).P0(-j);
        if (P0 == null) {
            return 0;
        }
        return P0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        qfb qfbVar = this.d;
        if (qfbVar != null && !qfbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < qfbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) qfbVar.l.get(i2)).gift.getDocument();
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
        st0 st0Var = this.h;
        float f = 0.0f;
        if (st0Var.getViewPages() != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    f = (((pa9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        n4d n4dVar = this.n;
        if (n4dVar != null) {
            return n4dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        pa9 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(cxc cxcVar, String str) {
        int i;
        String M0;
        int i2;
        w66 w66Var;
        d76 d76Var = this.N;
        if (d76Var != null && (w66Var = d76Var.m) != null) {
            w66Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750093;
        } else {
            i = 2131749973;
        }
        String M02 = uo6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = uo6.M0(2131749974, null);
        }
        String M03 = uo6.M0(2131749975, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        el.O(context, this.a, M02, M0, M03, str, 12, uo6.M0(i2, null), this.f, new x92(cxcVar, (byte) 2));
    }

    public final void j() {
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(jo0 jo0Var, mo0 mo0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        ho0 c = jo0Var.c(view, mo0Var, false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            n4d n4dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                pfb pfbVar = this.e;
                pfbVar.l(arrayList3);
                int i = 0;
                f(false);
                pa9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = pfbVar.f(currentPage.e.d) + 1;
                    }
                    n4dVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            a1b a1bVar = ((dya) this).e0;
            a1bVar.setReorderSaveShown(h);
            a1bVar.L1(true);
            a1bVar.W0();
            n4dVar.setReordering(z);
            if (!z) {
                v99 v99Var = this.V;
                cn.r(v99Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    cn.g3(v99Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        qfb qfbVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            pfb pfbVar = this.e;
            if (i2 < pfbVar.d().size()) {
                if (i2 >= 0 && i2 < pfbVar.d().size()) {
                    qfbVar = pfbVar.e(((TL_stars.TL_starGiftCollection) pfbVar.d().get(i2)).collection_id);
                } else {
                    qfbVar = null;
                }
                if (qfbVar != null) {
                    return qfbVar.l.isEmpty();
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
        y41 y41Var;
        st0 st0Var = this.h;
        if (st0Var != null) {
            if (st0Var.getCurrentPosition() == st0Var.getNextPosition()) {
                if (n(st0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(st0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = st0Var.getCurrentPositionAlpha() * f;
                if (n(st0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (st0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float z2 = jz6.z(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cn.M(68.0f) + 2) * nextPositionAlpha) + z2;
            int i = 0;
            if (this.c0 > cn.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            ep0 ep0Var = this.a0;
            ep0Var.a(z, true);
            float f3 = ep0Var.e;
            float V1 = cn.V1(cn.M(60.0f) + z2, (cn.M(16.0f) * nextPositionAlpha) + z2, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(cn.V1(cn.M(60.0f) + M, M, f3) - cn.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && st0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            u51 u51Var = u51.x;
            if (u51Var != null && (y41Var = u51Var.e) != null) {
                y41Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        v28.f(i).b(this, v28.M3);
        v28.f(i).b(this, v28.N3);
        v28.f(i).b(this, 2);
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.o = true;
            qfbVar.a();
        }
        pfb pfbVar = this.e;
        if (pfbVar != null) {
            pfbVar.j = true;
            pfbVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        pa9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        v28.f(i).n(this, v28.M3);
        v28.f(i).n(this, v28.N3);
        v28.f(i).n(this, 2);
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.o = false;
        }
        pfb pfbVar = this.e;
        if (pfbVar != null) {
            pfbVar.j = false;
        }
    }

    public final void p() {
        d81 d81Var = this.x;
        d81Var.updateColors();
        int i = d7c.xi;
        z6c z6cVar = this.f;
        int i1 = ((dya) this).e0.i1(d7c.u0(i, z6cVar));
        if (d81Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) d81Var.getBackground()).getPaint().getColor() != i1) {
                d7c.B1(i1, d81Var.getBackground());
                d81Var.invalidate();
            }
        } else {
            d81Var.setBackground(d7c.Z(cn.M(19.0f), i1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    pa9 pa9Var = (pa9) view;
                    z6c z6cVar2 = pa9Var.c;
                    if (pa9Var.r != null) {
                        pa9Var.w.setTextColor(d7c.u0(d7c.A6, z6cVar2));
                        pa9Var.x.setTextColor(d7c.u0(d7c.xi, z6cVar2));
                    } else {
                        pa9Var.I.setTextColor(d7c.u0(d7c.A6, z6cVar2));
                        pa9Var.J.setTextColor(d7c.u0(d7c.s6, z6cVar2));
                        pa9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(d7c.u0(d7c.d5, z6cVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof pa9) {
                pa9 pa9Var = (pa9) view;
                za zaVar = pa9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                pa9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(zaVar, new ba9(pa9Var, paddingTop2, (byte) 0));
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
        st0 st0Var = this.h;
        if (st0Var.getViewPages() != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    ((pa9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        n4d n4dVar = this.n;
        if (n4dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cn.M(42.0f));
        float l = Utilities.l(cn.B1(min - this.P, -cn.M(42.0f), 0.0f));
        float V1 = cn.V1(0.9f, 1.0f, l);
        n4dVar.setTranslationY(min);
        n4dVar.setScaleX(V1);
        n4dVar.setScaleY(V1);
        st0 st0Var = this.h;
        if (st0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    if (((pa9) view).M) {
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
        n4dVar.setAlpha(igf.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ia5 ia5Var) {
        View[] viewPages;
        this.S = ia5Var;
        st0 st0Var = this.h;
        ia5Var.c(st0Var);
        for (View view : st0Var.getViewPages()) {
            if (view instanceof pa9) {
                ia5Var.b(((pa9) view).f);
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
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            pa9.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        st0 st0Var = this.h;
        if (st0Var != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    ((pa9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
