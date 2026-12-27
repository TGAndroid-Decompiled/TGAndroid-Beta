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
public abstract class ob9 extends FrameLayout implements a38 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final wk2 K;
    public final FrameLayout L;
    public int M;
    public y66 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ea5 S;
    public boolean T;
    public int U;
    public final qa9 V;
    public ArrayList W;
    public final e a;
    public final bp0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final jgb d;
    public final igb e;
    public final krd f;
    public final ot0 h;
    public final epe n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final z71 x;
    public final k79 y;

    public ob9(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.krd r36, defpackage.go0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob9.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, krd, go0):void");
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

    public static void l(c8 c8Var, final jgb jgbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                jgb jgbVar2 = jgb.this;
                jgbVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = jgbVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = jgbVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    jgbVar2.g = i5;
                    jgbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                jgb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        jgb jgbVar;
        kb9 currentPage = getCurrentPage();
        if (currentPage != null && (jgbVar = currentPage.e) != null && currentPage.d) {
            int i = jgbVar.d;
            new mka(this.a, this.c, i, new f91(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        igb igbVar = this.e;
        if (igbVar.h() && igbVar.d().size() < kq7.w1(this.b).r4.G.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != mfe.h(i2).e()) {
                return false;
            }
            return true;
        }
        return yg2.w(5, kq7.w1(i2).O0(Long.valueOf(-j)));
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
        int i5 = e38.M3;
        LinearLayout linearLayout = this.I;
        z71 z71Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                z71Var.setVisibility(i4);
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
        } else if (i == e38.N3) {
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
            z71Var.setVisibility(i3);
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
        ot0 ot0Var = this.h;
        if (ot0Var != null && this.n != null) {
            ot0Var.m(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        jgb jgbVar;
        kb9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (jgbVar = currentPage.e) == null || !jgbVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - qz6.z(this.H, Math.max(an.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < an.M(240.0f)) {
            translationY += Math.min(an.M(240.0f) - this.c0, an.M(this.H));
        }
        return (int) (an.M(this.H) - translationY);
    }

    public jgb getCurrentList() {
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public oo9 getCurrentListView() {
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public kb9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (kb9) currentView;
    }

    public int getGiftsCount() {
        int i;
        jgb jgbVar;
        int i2;
        kb9 currentPage = getCurrentPage();
        jgb jgbVar2 = this.d;
        if (currentPage != null && (jgbVar = currentPage.e) != jgbVar2) {
            if (jgbVar != null && (i2 = jgbVar.n) > 0) {
                return i2;
            }
        } else if (jgbVar2 != null && (i = jgbVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull c2 = kq7.w1(i4).c2(j);
            if (c2 == null) {
                return 0;
            }
            return c2.stargifts_count;
        }
        TLRPC.ChatFull P0 = kq7.w1(i4).P0(-j);
        if (P0 == null) {
            return 0;
        }
        return P0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        jgb jgbVar = this.d;
        if (jgbVar != null && !jgbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < jgbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) jgbVar.l.get(i2)).gift.getDocument();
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
        ot0 ot0Var = this.h;
        float f = 0.0f;
        if (ot0Var.getViewPages() != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    f = (((kb9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        epe epeVar = this.n;
        if (epeVar != null) {
            return epeVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        kb9 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(qhe qheVar, String str) {
        int i;
        String M0;
        int i2;
        r66 r66Var;
        y66 y66Var = this.N;
        if (y66Var != null && (r66Var = y66Var.m) != null) {
            r66Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750093;
        } else {
            i = 2131749973;
        }
        String M02 = qo6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = qo6.M0(2131749974, null);
        }
        String M03 = qo6.M0(2131749975, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        dl.O(context, this.a, M02, M0, M03, str, 12, qo6.M0(i2, null), this.f, new s92(qheVar, (byte) 2));
    }

    public final void j() {
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(go0 go0Var, jo0 jo0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        eo0 c = go0Var.c(view, jo0Var, false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            epe epeVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                igb igbVar = this.e;
                igbVar.l(arrayList3);
                int i = 0;
                f(false);
                kb9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = igbVar.f(currentPage.e.d) + 1;
                    }
                    epeVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            s1b s1bVar = ((uya) this).e0;
            s1b.d(s1bVar, h);
            s1bVar.L1(true);
            s1bVar.W0();
            epeVar.setReordering(z);
            if (!z) {
                qa9 qa9Var = this.V;
                an.r(qa9Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    an.h3(qa9Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        jgb jgbVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            igb igbVar = this.e;
            if (i2 < igbVar.d().size()) {
                if (i2 >= 0 && i2 < igbVar.d().size()) {
                    jgbVar = igbVar.e(((TL_stars.TL_starGiftCollection) igbVar.d().get(i2)).collection_id);
                } else {
                    jgbVar = null;
                }
                if (jgbVar != null) {
                    return jgbVar.l.isEmpty();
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
        u41 u41Var;
        ot0 ot0Var = this.h;
        if (ot0Var != null) {
            if (ot0Var.getCurrentPosition() == ot0Var.getNextPosition()) {
                if (n(ot0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(ot0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = ot0Var.getCurrentPositionAlpha() * f;
                if (n(ot0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (ot0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float z2 = qz6.z(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((an.M(68.0f) + 2) * nextPositionAlpha) + z2;
            int i = 0;
            if (this.c0 > an.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            bp0 bp0Var = this.a0;
            bp0Var.a(z, true);
            float f3 = bp0Var.e;
            float V1 = an.V1(an.M(60.0f) + z2, (an.M(16.0f) * nextPositionAlpha) + z2, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(an.V1(an.M(60.0f) + M, M, f3) - an.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && ot0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            q51 q51Var = q51.x;
            if (q51Var != null && (u41Var = q51Var.e) != null) {
                u41Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        e38.f(i).b(this, e38.M3);
        e38.f(i).b(this, e38.N3);
        e38.f(i).b(this, 2);
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        jgb jgbVar = this.d;
        if (jgbVar != null) {
            jgbVar.o = true;
            jgbVar.a();
        }
        igb igbVar = this.e;
        if (igbVar != null) {
            igbVar.j = true;
            igbVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        kb9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        e38.f(i).n(this, e38.M3);
        e38.f(i).n(this, e38.N3);
        e38.f(i).n(this, 2);
        jgb jgbVar = this.d;
        if (jgbVar != null) {
            jgbVar.o = false;
        }
        igb igbVar = this.e;
        if (igbVar != null) {
            igbVar.j = false;
        }
    }

    public final void p() {
        z71 z71Var = this.x;
        z71Var.updateColors();
        int i = ord.xi;
        krd krdVar = this.f;
        int i1 = ((uya) this).e0.i1(ord.u0(i, krdVar));
        if (z71Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) z71Var.getBackground()).getPaint().getColor() != i1) {
                ord.B1(i1, z71Var.getBackground());
                z71Var.invalidate();
            }
        } else {
            z71Var.setBackground(ord.Z(an.M(19.0f), i1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    kb9 kb9Var = (kb9) view;
                    krd krdVar2 = kb9Var.c;
                    if (kb9Var.r != null) {
                        kb9Var.w.setTextColor(ord.u0(ord.A6, krdVar2));
                        kb9Var.x.setTextColor(ord.u0(ord.xi, krdVar2));
                    } else {
                        kb9Var.I.setTextColor(ord.u0(ord.A6, krdVar2));
                        kb9Var.J.setTextColor(ord.u0(ord.s6, krdVar2));
                        kb9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(ord.u0(ord.d5, krdVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof kb9) {
                kb9 kb9Var = (kb9) view;
                za zaVar = kb9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                kb9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(zaVar, new wa9(kb9Var, paddingTop2, (byte) 0));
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
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    ((kb9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        epe epeVar = this.n;
        if (epeVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - an.M(42.0f));
        float l = Utilities.l(an.B1(min - this.P, -an.M(42.0f), 0.0f));
        float V1 = an.V1(0.9f, 1.0f, l);
        epeVar.setTranslationY(min);
        epeVar.setScaleX(V1);
        epeVar.setScaleY(V1);
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    if (((kb9) view).M) {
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
        epeVar.setAlpha(x0h.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ea5 ea5Var) {
        View[] viewPages;
        this.S = ea5Var;
        ot0 ot0Var = this.h;
        ea5Var.c(ot0Var);
        for (View view : ot0Var.getViewPages()) {
            if (view instanceof kb9) {
                ea5Var.b(((kb9) view).f);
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
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            kb9.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        ot0 ot0Var = this.h;
        if (ot0Var != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    ((kb9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
