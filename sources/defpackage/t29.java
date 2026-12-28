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
import org.telegram.ui.ActionBar.e;
public abstract class t29 extends FrameLayout implements uv7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ji2 K;
    public final FrameLayout L;
    public int M;
    public g16 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public c65 S;
    public boolean T;
    public int U;
    public final x19 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final f5b d;
    public final e5b e;
    public final wie f;
    public final qs0 h;
    public final sff n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final v61 x;
    public final am8 y;

    public t29(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.wie r36, defpackage.kn0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t29.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, wie, kn0):void");
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((iqc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(a8 a8Var, final f5b f5bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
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
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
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
        q29 currentPage = getCurrentPage();
        if (currentPage != null && (f5bVar = currentPage.e) != null && currentPage.d) {
            int i = f5bVar.d;
            new iaa(this.a, this.c, i, new a81(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        e5b e5bVar = this.e;
        if (!e5bVar.h() || e5bVar.d().size() >= gj7.w1(this.b).r4.F.f()) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != b6f.h(i2).e()) {
                return false;
            }
            return true;
        }
        return pe2.w(5, gj7.w1(i2).O0(Long.valueOf(-j)));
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
        int i5 = yv7.M3;
        LinearLayout linearLayout = this.I;
        v61 v61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                v61Var.setVisibility(i4);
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
        } else if (i == yv7.N3) {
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
            v61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        iqc iqcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((iqc) d.get(i)).collection_id == this.U) {
                        iqcVar = (iqc) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    iqcVar = null;
                    break;
                }
            }
            if (i >= 0 && iqcVar != null) {
                this.U = 0;
                this.n.f(iqcVar.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        qs0 qs0Var = this.h;
        if (qs0Var != null && this.n != null) {
            qs0Var.n(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        f5b f5bVar;
        q29 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f5bVar = currentPage.e) == null || !f5bVar.l(currentPage.L)) {
            if (this.T && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - ss6.A(this.H, Math.max(nm.M(240.0f), this.c0) + (-frameLayout.getTop()), 1);
        if (this.c0 < nm.M(240.0f)) {
            translationY += Math.min(nm.M(240.0f) - this.c0, nm.M(this.H));
        }
        return (int) (nm.M(this.H) - translationY);
    }

    public f5b getCurrentList() {
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public kf9 getCurrentListView() {
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public q29 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (q29) currentView;
    }

    public int getGiftsCount() {
        int i;
        f5b f5bVar;
        int i2;
        q29 currentPage = getCurrentPage();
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
            rzc c2 = gj7.w1(i4).c2(j);
            if (c2 == null) {
                return 0;
            }
            return c2.stargifts_count;
        }
        vub P0 = gj7.w1(i4).P0(-j);
        if (P0 == null) {
            return 0;
        }
        return P0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        f5b f5bVar = this.d;
        if (f5bVar != null && !f5bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < f5bVar.l.size(); i2++) {
                TLRPC.Document document = ((dmc) f5bVar.l.get(i2)).gift.getDocument();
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
        qs0 qs0Var = this.h;
        float f = 0.0f;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    f = (((q29) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        sff sffVar = this.n;
        if (sffVar != null) {
            return sffVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        q29 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(d8f d8fVar, String str) {
        int i;
        String M0;
        int i2;
        z06 z06Var;
        g16 g16Var = this.N;
        if (g16Var != null && (z06Var = g16Var.m) != null) {
            z06Var.setSoftInputMode(48);
        }
        Context context = getContext();
        if (str != null) {
            i = 2131750093;
        } else {
            i = 2131749973;
        }
        String M02 = ki6.M0(i, null);
        if (str != null) {
            M0 = null;
        } else {
            M0 = ki6.M0(2131749974, null);
        }
        String M03 = ki6.M0(2131749975, null);
        if (str != null) {
            i2 = 2131751258;
        } else {
            i2 = 2131751676;
        }
        qk.O(context, this.a, M02, M0, M03, str, 12, ki6.M0(i2, null), this.f, new s72(d8fVar, (byte) 2));
    }

    public final void j() {
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(kn0 kn0Var, nn0 nn0Var) {
        View view = this.y;
        if (view == null) {
            return;
        }
        in0 c = kn0Var.c(view, nn0Var, false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        view.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            sff sffVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                e5b e5bVar = this.e;
                e5bVar.l(arrayList3);
                int i = 0;
                f(false);
                q29 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = e5bVar.f(currentPage.e.d) + 1;
                    }
                    sffVar.g(0.0f, i, i);
                }
            }
            this.T = z;
            boolean h = h();
            uqa uqaVar = ((loa) this).e0;
            uqa.d(uqaVar, h);
            uqaVar.M1(true);
            uqaVar.X0();
            sffVar.setReordering(z);
            if (!z) {
                x19 x19Var = this.V;
                nm.r(x19Var);
                if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                    nm.h3(x19Var);
                }
                this.W = null;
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
                    f5bVar = e5bVar.e(((iqc) e5bVar.d().get(i2)).collection_id);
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
        s31 s31Var;
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            if (qs0Var.getCurrentPosition() == qs0Var.getNextPosition()) {
                if (n(qs0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (n(qs0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = qs0Var.getCurrentPositionAlpha() * f;
                if (n(qs0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (qs0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float A = ss6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((nm.M(68.0f) + 2) * nextPositionAlpha) + A;
            int i = 0;
            if (this.c0 > nm.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fo0 fo0Var = this.a0;
            fo0Var.a(z, true);
            float f3 = fo0Var.e;
            float V1 = nm.V1(nm.M(60.0f) + A, (nm.M(16.0f) * nextPositionAlpha) + A, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.L.setTranslationY(nm.V1(nm.M(60.0f) + M, M, f3) - nm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && qs0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            n41 n41Var = n41.x;
            if (n41Var != null && (s31Var = n41Var.e) != null) {
                s31Var.updatePosition();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        yv7.f(i).b(this, yv7.M3);
        yv7.f(i).b(this, yv7.N3);
        yv7.f(i).b(this, 2);
        q29 currentPage = getCurrentPage();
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
        q29 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        yv7.f(i).n(this, yv7.M3);
        yv7.f(i).n(this, yv7.N3);
        yv7.f(i).n(this, 2);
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
        v61 v61Var = this.x;
        v61Var.updateColors();
        int i = aje.xi;
        wie wieVar = this.f;
        int j1 = ((loa) this).e0.j1(aje.u0(i, wieVar));
        if (v61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) v61Var.getBackground()).getPaint().getColor() != j1) {
                aje.B1(j1, v61Var.getBackground());
                v61Var.invalidate();
            }
        } else {
            v61Var.setBackground(aje.Z(nm.M(19.0f), j1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    q29 q29Var = (q29) view;
                    wie wieVar2 = q29Var.c;
                    if (q29Var.r != null) {
                        q29Var.w.setTextColor(aje.u0(aje.A6, wieVar2));
                        q29Var.x.setTextColor(aje.u0(aje.xi, wieVar2));
                    } else {
                        q29Var.I.setTextColor(aje.u0(aje.A6, wieVar2));
                        q29Var.J.setTextColor(aje.u0(aje.s6, wieVar2));
                        q29Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(aje.u0(aje.d5, wieVar));
    }

    public final void q() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof q29) {
                q29 q29Var = (q29) view;
                xa xaVar = q29Var.f;
                int paddingTop = xaVar.getPaddingTop();
                q29Var.h();
                int paddingTop2 = paddingTop - xaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(xaVar, new d29(q29Var, paddingTop2, (byte) 0));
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
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    ((q29) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        View[] viewPages;
        float f2;
        sff sffVar = this.n;
        if (sffVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - nm.M(42.0f));
        float l = Utilities.l(nm.B1(min - this.P, -nm.M(42.0f), 0.0f));
        float V1 = nm.V1(0.9f, 1.0f, l);
        sffVar.setTranslationY(min);
        sffVar.setScaleX(V1);
        sffVar.setScaleY(V1);
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    if (((q29) view).M) {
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
        sffVar.setAlpha(trh.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(c65 c65Var) {
        View[] viewPages;
        this.S = c65Var;
        qs0 qs0Var = this.h;
        c65Var.c(qs0Var);
        for (View view : qs0Var.getViewPages()) {
            if (view instanceof q29) {
                c65Var.b(((q29) view).f);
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
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            q29.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.c0 = i;
        o();
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    ((q29) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
