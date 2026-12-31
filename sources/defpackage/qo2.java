package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LanguageSelectActivity;
public final class qo2 extends hc9 {
    public final byte a;
    public final Object b;

    public qo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        View view;
        View view2;
        View m;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                dp2 dp2Var = (dp2) obj;
                if (i == 0) {
                    dp2Var.e = !dp2Var.d.canScrollVertically(-1);
                    dp2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 12:
            case 13:
            case 15:
            case 16:
            case 24:
            case 26:
            case 28:
            default:
                return;
            case 4:
                if (i == 1) {
                    pm.x1(((sy2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                uy3 uy3Var = (uy3) obj;
                if (i == 0 && uy3Var.n >= 0.0f && !uy3Var.b.canScrollVertically(-1)) {
                    uy3Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                n04 n04Var = (n04) obj;
                if (i == 1) {
                    z2 = true;
                }
                n04Var.g0 = z2;
                if (i != 0) {
                    n04Var.e0 = System.currentTimeMillis() - n04.j0;
                }
                n04Var.invalidate();
                return;
            case 14:
                if (i == 1) {
                    pm.x1(((hj4) obj).O.getCurrentFocus());
                    return;
                }
                return;
            case 17:
                if (i == 0) {
                    i15 i15Var = (i15) obj;
                    if (i15Var.l2) {
                        i15Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((j35) obj).g++;
                return;
            case 19:
                e65 e65Var = (e65) obj;
                if (i == 0) {
                    int M = pm.M(16.0f) + e65Var.w0().getBottom();
                    int i2 = (e65Var.w > 0.5f ? 1 : (e65Var.w == 0.5f ? 0 : -1));
                    rb9 rb9Var = e65Var.c;
                    if (i2 > 0) {
                        rb9Var.C0(0, e65Var.r - M, null);
                        return;
                    }
                    if (rb9Var.getLayoutManager() != null) {
                        view = e65Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (e65Var.x0() + view.getTop() < 0.0f) {
                            e65Var.c.C0(0, Math.round(e65Var.x0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                zf5 zf5Var = (zf5) obj;
                if (i == 0) {
                    float f = zf5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = zf5.v1(zf5Var).getBottom();
                        cc9 layoutManager = zf5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            zf5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (zf5Var.Q.getLayoutManager() != null) {
                            view2 = zf5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            zf5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 21:
                mg5 mg5Var = (mg5) obj;
                if (i == 1) {
                    mg5Var.f.r.m();
                    pm.x1(mg5Var.f.r);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    pm.x1(((qg5) obj).c);
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    pm.x1(((ch5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 25:
                bw5 bw5Var = (bw5) obj;
                if (i == 1 && bw5.e0(bw5Var).Q) {
                    pm.x1(bw5.f0(bw5Var).getSearchField());
                    return;
                }
                return;
            case 27:
                if (i == 1) {
                    pm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 29:
                k57 k57Var = (k57) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                k57Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                k57Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yy3 yy3Var;
        int i3;
        yy3 yy3Var2;
        vh4 vh4Var;
        lv3 lv3Var;
        z77 z77Var;
        int i4;
        ts3 ts3Var;
        int M0;
        String str;
        s8d s8dVar;
        String str2;
        byte b = this.a;
        int i5 = -1;
        boolean z = false;
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ro2 ro2Var = (ro2) obj;
                ro2Var.w.b(ro2Var.d);
                return;
            case 1:
                fp2 fp2Var = (fp2) obj;
                if (fp2Var.z1.M1) {
                    pm.x1(fp2Var.x1.r);
                    return;
                }
                return;
            case 2:
                fp2 fp2Var2 = ((dp2) obj).f;
                int i8 = fp2.O1;
                fp2Var2.b.invalidate();
                return;
            case 3:
                zo2 zo2Var = (zo2) obj;
                zo2Var.n.F1.b(zo2Var.d);
                return;
            case 4:
            case 22:
            case 23:
            case 25:
            case 27:
            default:
                return;
            case 5:
                ((zy2) obj).V0();
                return;
            case 6:
                xg3 xg3Var = (xg3) obj;
                nz0 nz0Var = xg3Var.s1;
                if (nz0Var != null) {
                    xo7 xo7Var = nz0Var.c0;
                    if (xo7Var != null && xo7Var.getTop() == nz0Var.e0) {
                        z = true;
                    }
                    xg3Var.u1 = !z;
                    nz0Var.invalidate();
                    return;
                }
                return;
            case 7:
                bk3 bk3Var = (bk3) obj;
                bk3Var.invalidate();
                bk3Var.c();
                wj5 wj5Var = bk3Var.N;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    return;
                }
                return;
            case 8:
                oy3 oy3Var = (oy3) obj;
                my3 my3Var = oy3Var.c;
                fz3 fz3Var = oy3Var.r;
                int i9 = fz3.B1;
                fz3Var.b.invalidate();
                if (fz3Var.d && oy3Var.b.M1 && (yy3Var = oy3Var.d) != null && yy3Var.e != null) {
                    fz3Var.B0();
                }
                if (oy3Var.e.L0() + 7 >= my3Var.b() - 1) {
                    my3Var.F();
                    return;
                }
                return;
            case 9:
                uy3 uy3Var = (uy3) obj;
                ty3 ty3Var = uy3Var.c;
                ky3 ky3Var = uy3Var.b;
                fz3 fz3Var2 = uy3Var.s;
                int i10 = fz3.B1;
                fz3Var2.b.invalidate();
                if (uy3Var.n < 0.0f) {
                    i3 = uy3Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < ky3Var.getChildCount()) {
                            View childAt = ky3Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > uy3Var.n + ky3Var.getPaddingTop()) {
                                ky3Var.getClass();
                                i3 = RecyclerView.U(childAt);
                            } else {
                                i7++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                        return;
                    }
                }
                int size = ty3Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = ty3Var.H.keyAt(size);
                        int valueAt = ty3Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    uy3Var.e.j(i5, true);
                }
                if (fz3Var2.d && ky3Var.M1 && (yy3Var2 = uy3Var.f) != null && yy3Var2.e != null) {
                    fz3Var2.B0();
                    return;
                }
                return;
            case 10:
                l04 l04Var = (l04) obj;
                e04 e04Var = l04Var.o1;
                if (e04Var != null && l04Var.p1.M1 && e04Var.s) {
                    e04Var.s = false;
                    e04Var.invalidate();
                    return;
                }
                return;
            case 11:
                n04 n04Var = (n04) obj;
                if (i2 != 0) {
                    n04Var.e0 = System.currentTimeMillis() - n04.j0;
                    n04Var.invalidate();
                    return;
                }
                return;
            case 12:
                yh4 yh4Var = (yh4) obj;
                if (yh4Var.a.M1 && (vh4Var = yh4Var.O) != null && (lv3Var = vh4Var.b) != null) {
                    if (lv3Var.e) {
                        lv3Var.m(true);
                        return;
                    } else {
                        lv3Var.l();
                        return;
                    }
                }
                return;
            case 13:
                qi4 qi4Var = (qi4) obj;
                qi4Var.J.invalidate();
                qi4Var.invalidate();
                return;
            case 14:
                hj4 hj4Var = (hj4) obj;
                aj4 aj4Var = hj4Var.q0;
                l86 l86Var = hj4Var.n0;
                zn0 zn0Var = hj4Var.a;
                xx3 xx3Var = hj4Var.r0;
                if (recyclerView.getAdapter() != null && hj4Var.d != null) {
                    int K0 = l86Var.K0();
                    int M02 = l86Var.M0();
                    int abs = Math.abs(M02 - K0) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (!hj4Var.Q && abs > 0 && M02 >= b2 - 10 && !hj4Var.R) {
                        pm.h3(new xx3(this, (byte) 29));
                    }
                    if (hj4Var.d == hj4Var.b0) {
                        if (i2 != 0 && !hj4Var.f.isEmpty() && TextUtils.isEmpty(hj4Var.U)) {
                            pm.r(xx3Var);
                            pm.i3(xx3Var, 1650L);
                            zn0Var.a(true, true);
                        }
                        rc9 N = recyclerView.N(K0);
                        if (N != null && N.f == 0) {
                            View view = N.a;
                            if (view instanceof xla) {
                                xla xlaVar = (xla) view;
                                if (xlaVar.e <= 0) {
                                    z77Var = null;
                                } else {
                                    z77Var = xlaVar.b[0];
                                }
                                if (z77Var != null) {
                                    int i11 = z77Var.k.date;
                                    aj4Var.getClass();
                                    String u = rf6.u(i11, false);
                                    if (!TextUtils.equals(aj4Var.c, u)) {
                                        aj4Var.c = u;
                                        aj4Var.a.t(u, true, true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    View pinnedHeader = hj4Var.b.getPinnedHeader();
                    if (pinnedHeader instanceof qa5) {
                        qa5 qa5Var = (qa5) pinnedHeader;
                        CharSequence text = qa5Var.getText();
                        if (!TextUtils.isEmpty(text) && qa5Var.getAlpha() > 0.0f) {
                            String charSequence = text.toString();
                            if (!TextUtils.equals(aj4Var.c, charSequence)) {
                                aj4Var.c = charSequence;
                                aj4Var.a.t(charSequence, true, true);
                            }
                            if (i2 != 0) {
                                pm.r(xx3Var);
                                pm.i3(xx3Var, 1650L);
                                zn0Var.a(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    pm.r(xx3Var);
                    zn0Var.a(false, true);
                    return;
                }
                return;
            case 15:
                ((jj4) obj).A0();
                return;
            case 16:
                ((nz4) obj).F0();
                return;
            case 17:
                i15 i15Var = (i15) obj;
                i15Var.g1();
                if (i15Var.m1.M1 && !i15Var.l2) {
                    pm.x1(i15Var.b);
                    return;
                }
                return;
            case 18:
                ((j35) obj).h(i, i2);
                return;
            case 19:
                ((e65) obj).s.invalidate();
                return;
            case 20:
                zf5 zf5Var = (zf5) obj;
                ni1 ni1Var = zf5Var.D0;
                if (ni1Var == null) {
                    ni1Var = (ni1) zf5Var.K0(zf5Var.d0);
                    zf5Var.D0 = ni1Var;
                }
                int measuredHeight = ni1Var.getMeasuredHeight() - zf5.u1(zf5Var).getMeasuredHeight();
                float top = zf5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                zf5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(zf5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                zf5Var.D0.b.setAlpha(pm.V1(1.0f, 0.0f, min));
                zf5Var.D0.f.setAlpha(pm.V1(1.0f, 0.0f, min));
                zf5Var.D0.c.setAlpha(pm.V1(0.0f, 1.0f, min2));
                int i12 = (zf5Var.E0 > 1.0f ? 1 : (zf5Var.E0 == 1.0f ? 0 : -1));
                ni1 ni1Var2 = zf5Var.D0;
                if (i12 >= 0) {
                    ni1Var2.setTranslationY(top - f);
                    return;
                } else {
                    ni1Var2.setTranslationY(0.0f);
                    return;
                }
            case 21:
                mg5 mg5Var = (mg5) obj;
                int K02 = mg5Var.r.K0();
                View childAt2 = mg5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                if (K02 != 0 || i4 < mg5Var.n.getPaddingTop()) {
                    z2 = true;
                }
                ((zn0) mg5Var.e.c).a(z2, true);
                if (Build.VERSION.SDK_INT >= 31 && (ts3Var = mg5Var.t0) != null) {
                    ts3Var.f(i, i2);
                    mg5Var.n0();
                    return;
                }
                return;
            case 24:
                zj5 zj5Var = (zj5) obj;
                if (zj5Var.a.M1) {
                    pm.x1(zj5Var.fragmentView);
                    return;
                }
                return;
            case 26:
                ((oz5) obj).C0();
                return;
            case 28:
                l86 l86Var2 = (l86) recyclerView.getLayoutManager();
                i47 i47Var = (i47) obj;
                k47 k47Var = i47Var.C;
                if (i47Var.x && !i47Var.w && l86Var2 != null) {
                    if (i47Var.f.b() - l86Var2.M0() < 10) {
                        pm.r(k47Var);
                        pm.h3(k47Var);
                        return;
                    }
                    return;
                }
                return;
            case 29:
                k57 k57Var = (k57) obj;
                cc9 layoutManager = k57Var.getLayoutManager();
                l57 l57Var = k57Var.m3;
                g57 g57Var = l57Var.d;
                if (layoutManager == g57Var) {
                    M0 = g57Var.M0();
                } else {
                    M0 = l57Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    d57 d57Var = l57Var.f;
                    if (M0 > d57Var.Q0 - 5 && d57Var.y0 == 0 && (str = d57Var.w0) != null && str.length() != 0 && (s8dVar = d57Var.A0) != null && (str2 = d57Var.v0) != null) {
                        d57Var.T(true, s8dVar, str2, d57Var.w0);
                    }
                }
                k57Var.canScrollVertically(1);
                l57Var.n(!k57Var.canScrollVertically(-1));
                l57Var.b();
                return;
        }
    }
}
