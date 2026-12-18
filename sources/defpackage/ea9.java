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
public abstract class ea9 extends FrameLayout implements r18 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ck2 K;
    public final FrameLayout L;
    public int M;
    public y56 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public b95 S;
    public boolean T;
    public int U;
    public final g99 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final reb d;
    public final qeb e;
    public final f6c f;
    public final ts0 h;
    public final o3d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final f71 x;
    public final d79 y;

    public ea9(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.f6c r36, defpackage.jn0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea9.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, f6c, jn0):void");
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

    public static void l(c8 c8Var, final reb rebVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                reb rebVar2 = reb.this;
                rebVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = rebVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = rebVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    rebVar2.g = i5;
                    rebVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                reb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        reb rebVar;
        aa9 currentPage = getCurrentPage();
        if (currentPage != null && (rebVar = currentPage.e) != null && currentPage.d) {
            int i = rebVar.d;
            new bja(this.a, this.c, i, new l81(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        qeb qebVar = this.e;
        if (qebVar.h() && qebVar.d().size() < ep7.s1(this.b).q4.C.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != ztc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return dg2.w(5, ep7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = v18.J3;
        LinearLayout linearLayout = this.I;
        f71 f71Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                f71Var.setVisibility(i4);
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
        } else if (i == v18.K3) {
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
            f71Var.setVisibility(i3);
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
        ts0 ts0Var = this.h;
        if (ts0Var != null && this.n != null) {
            ts0Var.o(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        reb rebVar;
        aa9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (rebVar = currentPage.e) == null || !rebVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - ny6.y(this.H, Math.max(cm.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < cm.M(240.0f)) {
            translationY += Math.min(cm.M(240.0f) - this.c0, cm.M(this.H));
        }
        return (int) (cm.M(this.H) - translationY);
    }

    public reb getCurrentList() {
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public bn9 getCurrentListView() {
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public aa9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (aa9) currentView;
    }

    public int getGiftsCount() {
        int i;
        reb rebVar;
        int i2;
        aa9 currentPage = getCurrentPage();
        reb rebVar2 = this.d;
        if (currentPage != null && (rebVar = currentPage.e) != rebVar2) {
            if (rebVar != null && (i2 = rebVar.n) > 0) {
                return i2;
            }
        } else if (rebVar2 != null && (i = rebVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = ep7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = ep7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        reb rebVar = this.d;
        if (rebVar != null && !rebVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < rebVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) rebVar.l.get(i2)).gift.getDocument();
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
        ts0 ts0Var = this.h;
        float f = 0.0f;
        if (ts0Var.getViewPages() != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    f = (((aa9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        o3d o3dVar = this.n;
        if (o3dVar != null) {
            return o3dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        aa9 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(yvc yvcVar, String str) {
        int i;
        String M0;
        int i2;
        r56 r56Var;
        y56 y56Var = this.N;
        if (y56Var != null && (r56Var = y56Var.m) != null) {
            r56Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750140;
        } else {
            i = 2131750020;
        }
        String M02 = on6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = on6.M0(2131750021, null);
        }
        String M03 = on6.M0(2131750022, null);
        if (str != null) {
            i2 = 2131751294;
        } else {
            i2 = 2131751712;
        }
        ek.O(context, this.a, M02, M0, M03, str, 12, on6.M0(i2, null), this.f, new c92(yvcVar, (byte) 2));
    }

    public final void j() {
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(jn0 jn0Var, m69 m69Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        hn0 c = jn0Var.c(view, m69Var, false);
        c.r(cm.M(8.0f));
        c.s(cm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            o3d o3dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                qeb qebVar = this.e;
                qebVar.l(arrayList3);
                int i = 0;
                f(false);
                aa9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = qebVar.f(currentPage.e.d) + 1;
                    }
                    o3dVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            m0b m0bVar = ((mxa) this).e0;
            m0b.d(m0bVar, h);
            m0bVar.K1(true);
            m0bVar.V0();
            o3dVar.setReordering(z);
            if (!z) {
                g99 g99Var = this.V;
                cm.r(g99Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    cm.f3(g99Var);
                }
                this.W = null;
            }
        }
    }

    public final boolean n(int i) {
        reb rebVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            qeb qebVar = this.e;
            if (i2 < qebVar.d().size()) {
                if (i2 >= 0 && i2 < qebVar.d().size()) {
                    rebVar = qebVar.e(((TL_stars.TL_starGiftCollection) qebVar.d().get(i2)).collection_id);
                } else {
                    rebVar = null;
                }
                if (rebVar != null) {
                    return rebVar.l.isEmpty();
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
        a41 a41Var;
        ts0 ts0Var = this.h;
        if (ts0Var != null) {
            if (ts0Var.getCurrentPosition() == ts0Var.getNextPosition()) {
                if (n(ts0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(ts0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = ts0Var.getCurrentPositionAlpha() * f;
                if (n(ts0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (ts0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float y = ny6.y(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cm.M(68.0f) + 2) * nextPositionAlpha) + y;
            int i = 0;
            if (this.c0 > cm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fo0 fo0Var = this.a0;
            fo0Var.a(z, true);
            float f3 = fo0Var.e;
            float U1 = cm.U1(cm.M(60.0f) + y, (cm.M(16.0f) * nextPositionAlpha) + y, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(cm.U1(cm.M(60.0f) + M, M, f3) - cm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && ts0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            w41 w41Var = w41.x;
            if (w41Var != null && (a41Var = w41Var.e) != null) {
                a41Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        v18.f(i).b(this, v18.J3);
        v18.f(i).b(this, v18.K3);
        v18.f(i).b(this, 2);
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        reb rebVar = this.d;
        if (rebVar != null) {
            rebVar.o = true;
            rebVar.a();
        }
        qeb qebVar = this.e;
        if (qebVar != null) {
            qebVar.j = true;
            qebVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        aa9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        v18.f(i).n(this, v18.J3);
        v18.f(i).n(this, v18.K3);
        v18.f(i).n(this, 2);
        reb rebVar = this.d;
        if (rebVar != null) {
            rebVar.o = false;
        }
        qeb qebVar = this.e;
        if (qebVar != null) {
            qebVar.j = false;
        }
    }

    public final void p() {
        f71 f71Var = this.x;
        f71Var.updateColors();
        int i = j6c.xi;
        f6c f6cVar = this.f;
        int h1 = ((mxa) this).e0.h1(j6c.u0(i, f6cVar));
        if (f71Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) f71Var.getBackground()).getPaint().getColor() != h1) {
                j6c.A1(h1, f71Var.getBackground());
                f71Var.invalidate();
            }
        } else {
            f71Var.setBackground(j6c.Y(cm.M(19.0f), h1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    aa9 aa9Var = (aa9) view;
                    f6c f6cVar2 = aa9Var.c;
                    if (aa9Var.r != null) {
                        aa9Var.w.setTextColor(j6c.u0(j6c.A6, f6cVar2));
                        aa9Var.x.setTextColor(j6c.u0(j6c.xi, f6cVar2));
                    } else {
                        aa9Var.I.setTextColor(j6c.u0(j6c.A6, f6cVar2));
                        aa9Var.J.setTextColor(j6c.u0(j6c.s6, f6cVar2));
                        aa9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(j6c.u0(j6c.d5, f6cVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof aa9) {
                aa9 aa9Var = (aa9) view;
                za zaVar = aa9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                aa9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cm.K(zaVar, new m99(aa9Var, paddingTop2, (byte) 0));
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
        ts0 ts0Var = this.h;
        if (ts0Var.getViewPages() != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    ((aa9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        o3d o3dVar = this.n;
        if (o3dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cm.M(42.0f));
        float l = Utilities.l(cm.A1(min - this.P, -cm.M(42.0f), 0.0f));
        float U1 = cm.U1(0.9f, 1.0f, l);
        o3dVar.setTranslationY(min);
        o3dVar.setScaleX(U1);
        o3dVar.setScaleY(U1);
        ts0 ts0Var = this.h;
        if (ts0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    if (((aa9) view).M) {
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
        o3dVar.setAlpha(dff.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(b95 b95Var) {
        View[] viewPages;
        this.S = b95Var;
        ts0 ts0Var = this.h;
        b95Var.c(ts0Var);
        for (View view : ts0Var.getViewPages()) {
            if (view instanceof aa9) {
                b95Var.b(((aa9) view).f);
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
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            aa9.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        ts0 ts0Var = this.h;
        if (ts0Var != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    ((aa9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
