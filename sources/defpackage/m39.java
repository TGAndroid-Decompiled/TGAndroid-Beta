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
public abstract class m39 extends FrameLayout implements qv7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public v06 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public o45 P;
    public boolean Q;
    public int R;
    public final o29 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final x6b d;
    public final w6b e;
    public final cyb f;
    public final ds0 h;
    public final gtc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o61 x;
    public final m09 y;

    public m39(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.cyb r36, defpackage.tm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m39.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, cyb, tm0):void");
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

    public static void l(c8 c8Var, final x6b x6bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                x6b x6bVar2 = x6b.this;
                x6bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = x6bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = x6bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    x6bVar2.g = i5;
                    x6bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                x6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        x6b x6bVar;
        i39 currentPage = getCurrentPage();
        if (currentPage != null && (x6bVar = currentPage.e) != null && currentPage.d) {
            int i = x6bVar.d;
            new iba(this.a, this.c, i, new u71(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        w6b w6bVar = this.e;
        if (w6bVar.h() && w6bVar.d().size() < oj7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != ilc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return bf2.w(5, oj7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = uv7.J3;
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
        } else if (i == uv7.K3) {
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
        x6b x6bVar;
        i39 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (x6bVar = currentPage.e) == null || !x6bVar.l(currentPage.I)) {
            if (this.Q && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - g37.x(this.E, Math.max(bm.M(240.0f), this.W) + (-frameLayout.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public x6b getCurrentList() {
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public gg9 getCurrentListView() {
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public i39 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (i39) currentView;
    }

    public int getGiftsCount() {
        int i;
        x6b x6bVar;
        int i2;
        i39 currentPage = getCurrentPage();
        x6b x6bVar2 = this.d;
        if (currentPage != null && (x6bVar = currentPage.e) != x6bVar2) {
            if (x6bVar != null && (i2 = x6bVar.n) > 0) {
                return i2;
            }
        } else if (x6bVar2 != null && (i = x6bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = oj7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = oj7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        x6b x6bVar = this.d;
        if (x6bVar != null && !x6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < x6bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) x6bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof i39) {
                    f = (((i39) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        gtc gtcVar = this.n;
        if (gtcVar != null) {
            return gtcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        i39 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(cnc cncVar, String str) {
        int i;
        String M0;
        int i2;
        o06 o06Var;
        v06 v06Var = this.K;
        if (v06Var != null && (o06Var = v06Var.m) != null) {
            o06Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750164;
        } else {
            i = 2131750044;
        }
        String M02 = ki6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = ki6.M0(2131750045, null);
        }
        String M03 = ki6.M0(2131750046, null);
        if (str != null) {
            i2 = 2131751294;
        } else {
            i2 = 2131751712;
        }
        dk.O(context, this.a, M02, M0, M03, str, 12, ki6.M0(i2, null), this.f, new z72(cncVar, (byte) 2));
    }

    public final void j() {
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, tz8 tz8Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        rm0 c = tm0Var.c(view, tz8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            gtc gtcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                w6b w6bVar = this.e;
                w6bVar.l(arrayList3);
                int i = 0;
                f(false);
                i39 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = w6bVar.f(currentPage.e.d) + 1;
                    }
                    gtcVar.g(0.0f, i, i);
                }
            }
            this.Q = z;
            boolean h = h();
            tsa tsaVar = ((opa) this).b0;
            tsa.d(tsaVar, h);
            tsaVar.L1(true);
            tsaVar.U0();
            gtcVar.setReordering(z);
            if (!z) {
                o29 o29Var = this.S;
                bm.r(o29Var);
                if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                    bm.f3(o29Var);
                }
                this.T = null;
            }
        }
    }

    public final boolean n(int i) {
        x6b x6bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            w6b w6bVar = this.e;
            if (i2 < w6bVar.d().size()) {
                if (i2 >= 0 && i2 < w6bVar.d().size()) {
                    x6bVar = w6bVar.e(((TL_stars.TL_starGiftCollection) w6bVar.d().get(i2)).collection_id);
                } else {
                    x6bVar = null;
                }
                if (x6bVar != null) {
                    return x6bVar.l.isEmpty();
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
            float x = g37.x(this.E, (-frameLayout.getTop()) + this.W, 1);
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
        uv7.f(i).b(this, uv7.J3);
        uv7.f(i).b(this, uv7.K3);
        uv7.f(i).b(this, 2);
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        x6b x6bVar = this.d;
        if (x6bVar != null) {
            x6bVar.o = true;
            x6bVar.a();
        }
        w6b w6bVar = this.e;
        if (w6bVar != null) {
            w6bVar.j = true;
            w6bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        i39 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        uv7.f(i).n(this, uv7.J3);
        uv7.f(i).n(this, uv7.K3);
        uv7.f(i).n(this, 2);
        x6b x6bVar = this.d;
        if (x6bVar != null) {
            x6bVar.o = false;
        }
        w6b w6bVar = this.e;
        if (w6bVar != null) {
            w6bVar.j = false;
        }
    }

    public final void p() {
        o61 o61Var = this.x;
        o61Var.updateColors();
        int i = gyb.xi;
        cyb cybVar = this.f;
        int g1 = ((opa) this).b0.g1(gyb.u0(i, cybVar));
        if (o61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) o61Var.getBackground()).getPaint().getColor() != g1) {
                gyb.A1(g1, o61Var.getBackground());
                o61Var.invalidate();
            }
        } else {
            o61Var.setBackground(gyb.Y(bm.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    i39 i39Var = (i39) view;
                    cyb cybVar2 = i39Var.c;
                    if (i39Var.r != null) {
                        i39Var.w.setTextColor(gyb.u0(gyb.A6, cybVar2));
                        i39Var.x.setTextColor(gyb.u0(gyb.xi, cybVar2));
                    } else {
                        i39Var.F.setTextColor(gyb.u0(gyb.A6, cybVar2));
                        i39Var.G.setTextColor(gyb.u0(gyb.s6, cybVar2));
                        i39Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(gyb.u0(gyb.d5, cybVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof i39) {
                i39 i39Var = (i39) view;
                za zaVar = i39Var.f;
                int paddingTop = zaVar.getPaddingTop();
                i39Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new u29(i39Var, paddingTop2, (byte) 0));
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
                if (view instanceof i39) {
                    ((i39) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        gtc gtcVar = this.n;
        if (gtcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        gtcVar.setTranslationY(min);
        gtcVar.setScaleX(U1);
        gtcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof i39) {
                    if (((i39) view).J) {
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
        gtcVar.setAlpha(q4f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(o45 o45Var) {
        View[] viewPages;
        this.P = o45Var;
        ds0 ds0Var = this.h;
        o45Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof i39) {
                o45Var.b(((i39) view).f);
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
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            i39.a(currentPage, z);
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
                if (view instanceof i39) {
                    ((i39) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
