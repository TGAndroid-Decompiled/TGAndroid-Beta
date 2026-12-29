package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.Rating;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
public final class be3 implements a5a, epa, eef, kq5, b90, hia, iie, v8a, vk2, lk9, fpb, wk4, s78 {
    public final byte a;
    public Object b;

    public be3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new uw4(5, 1.0f, false, (byte) 0);
                return;
            case 16:
                this.b = fv5.p();
                return;
            case 23:
                this.b = new Bundle();
                return;
            case 25:
                this.b = new r88();
                return;
            default:
                this.b = new sp6();
                return;
        }
    }

    public final void A() {
        ((cu4) this.b).d.R();
    }

    public final void B(zo6 zo6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        jp6 jp6Var = (jp6) this.b;
        boolean z5 = true;
        jp6Var.R = true;
        kp6 kp6Var = jp6Var.m0;
        kp6Var.N = false;
        kp6Var.R1(0, false);
        if (nm.P1()) {
            if (kp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (kp6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && kp6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && kp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            hp6 hp6Var = jp6Var.a;
            if (hp6Var != null && "888".equals(hp6Var.getText().toString())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (kp6Var.w) {
                kp6Var.r.clear();
                if (!z) {
                    kp6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    kp6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    kp6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    kp6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!kp6Var.r.isEmpty()) {
                    SharedPreferences g1 = mk7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !kp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !kp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            kp6Var.getParentActivity().requestPermissions((String[]) kp6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                    alertDialog$Builder.j(fj6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    ze zeVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        zeVar.X = fj6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        zeVar.X = fj6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        zeVar.X = fj6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = yle.F5;
                    alertDialog$Builder.l(i2, 46, yle.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    kp6Var.h = kp6Var.showDialog(zeVar);
                    jp6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        ip6 ip6Var = new ip6((byte) 0, this, zo6Var);
        int i4 = zo6.J;
        zo6Var.h.b.a(z5, z5);
        nm.i3(ip6Var, 400L);
    }

    @Override
    public final void C() {
        im8 im8Var = (im8) this.b;
        im8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new na6(im8Var, (byte) 7)).setInterpolator(i63.h);
    }

    public final void F() {
        ko5[] ko5VarArr;
        ko5[] ko5VarArr2;
        ln5 ln5Var = (ln5) this.b;
        int i = ln5Var.L - 1;
        ln5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ko5 ko5Var : ln5Var.N) {
            ko5Var.d();
            i2 += ko5Var.c0.a;
        }
        a0f[] a0fVarArr = new a0f[i2];
        int i3 = 0;
        for (ko5 ko5Var2 : ln5Var.N) {
            ko5Var2.d();
            int i4 = ko5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                ko5Var2.d();
                a0fVarArr[i3] = ko5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ln5Var.M = new b0f(a0fVarArr);
        ln5Var.K.d(ln5Var);
    }

    @Override
    public final boolean F0(float f, float f2) {
        ar6 ar6Var = (ar6) this.b;
        View view = null;
        ar6Var.S = null;
        int childCount = ar6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ar6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !ar6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void I0(float f) {
        wkb wkbVar = (wkb) this.b;
        fh8.e(wkbVar.l1).k(String.valueOf(o21.a.indexOf(wkbVar.s0.getCurrentBrush())), f);
        vqb vqbVar = wkbVar.g1;
        vqbVar.c = f;
        wkbVar.y0(vqbVar, null, false);
    }

    @Override
    public final boolean I1() {
        return true;
    }

    public final void J(String str, Bitmap bitmap) {
        Integer num = (Integer) e17.c.get(str);
        if (num != null && num.intValue() != 2) {
            ej6.j(zt6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final boolean J0(View view, float f, float f2) {
        ar6 ar6Var = (ar6) this.b;
        ar6.n(view, f, f2);
        nm.r(ar6Var.L);
        ar6.k(ar6Var);
        ar6Var.m(true, false, f);
        ar6Var.invalidate();
        ar6Var.U.a(true, true);
        return true;
    }

    public final void K(long j, String str) {
        Integer num = (Integer) e17.c.get(str);
        if (num != null && num.intValue() != 0) {
            ej6.j(zt6.o("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    public final void L(String str, cd9 cd9Var) {
        Rating rating;
        float f = cd9Var.b;
        Integer num = (Integer) e17.c.get(str);
        if (num != null && num.intValue() != 3) {
            ej6.j(zt6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = cd9Var.c;
        if (rating2 == null) {
            boolean b = cd9Var.b();
            int i = cd9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        cd9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        cd9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, cd9Var.a());
                        cd9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && cd9Var.b()) ? -1.0f : -1.0f);
                        cd9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            cd9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void M(String str, String str2) {
        Integer num = (Integer) e17.c.get(str);
        if (num != null && num.intValue() != 1) {
            ej6.j(zt6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    public final void N(CharSequence charSequence, String str) {
        Integer num = (Integer) e17.c.get(str);
        if (num != null && num.intValue() != 1) {
            ej6.j(zt6.o("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void N0() {
        ((im8) this.b).x.setViewHidden(true);
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 2:
                lj3 lj3Var = (lj3) this.b;
                kj3[] kj3VarArr = lj3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || kj3VarArr[1].getVisibility() == 0) {
                    if (lj3Var.r) {
                        kj3 kj3Var = kj3VarArr[0];
                        kj3Var.setTranslationX((-f) * kj3Var.getMeasuredWidth());
                        kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth() - (f * kj3VarArr[0].getMeasuredWidth()));
                    } else {
                        kj3 kj3Var2 = kj3VarArr[0];
                        kj3Var2.setTranslationX(kj3Var2.getMeasuredWidth() * f);
                        kj3VarArr[1].setTranslationX((f * kj3VarArr[0].getMeasuredWidth()) - kj3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        kj3 kj3Var3 = kj3VarArr[0];
                        kj3VarArr[0] = kj3VarArr[1];
                        kj3VarArr[1] = kj3Var3;
                        kj3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(int i, boolean z) {
        boolean z2;
        lj3 lj3Var = (lj3) this.b;
        kj3[] kj3VarArr = lj3Var.f;
        if (kj3VarArr[0].f == i) {
            return;
        }
        if (i == lj3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        lj3Var.x = z2;
        kj3 kj3Var = kj3VarArr[1];
        kj3Var.f = i;
        kj3Var.setVisibility(0);
        lj3Var.z0(true);
        lj3Var.r = z;
    }

    @Override
    public final boolean c() {
        boolean q;
        switch (this.a) {
            case 5:
                q = ((sl4) this.b).w.s0.q();
                break;
            default:
                q = ((xu7) this.b).Q;
                break;
        }
        return !q;
    }

    @Override
    public final void dismiss() {
        ((pj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(String str, boolean z) {
        vl4 vl4Var = ((sl4) this.b).w;
        if (z) {
            dz0 j = nu8.j(vl4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            zi ziVar = new zi(this, str, (byte) 5);
            j.O = new CharSequence[]{fj6.M0(2131747349, null), fj6.M0(2131751690, null)};
            j.N = ziVar;
            vl4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = vl4.w0;
        vl4Var.g(str);
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 2:
                return;
            default:
                ((xu7) this.b).y();
                return;
        }
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final boolean g(zk4 zk4Var) {
        return false;
    }

    @Override
    public final float get() {
        wkb wkbVar = (wkb) this.b;
        o21 currentBrush = wkbVar.s0.getCurrentBrush();
        int i = wkbVar.l1;
        if (currentBrush == null) {
            return fh8.e(i).i;
        }
        return fh8.e(i).f(String.valueOf(o21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void invalidate() {
        ((pq4) this.b).p.invalidate();
    }

    @Override
    public final void k(View view, float f, float f2) {
        ar6 ar6Var = (ar6) this.b;
        ar6.n(view, f, f2);
        ar6Var.m(false, true, f);
        nm.i3(ar6Var.L, 450L);
        View view2 = ar6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        ar6Var.S = null;
        ar6Var.invalidate();
        ar6Var.U.a(false, true);
    }

    @Override
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        boolean z;
        k63 a;
        boolean z2;
        r88 r88Var = (r88) this.b;
        r88Var.L(i2 + i, bArr);
        r88Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (r88Var.a() > 0) {
            if (r88Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            wyh.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = r88Var.m() - 8;
            if (r88Var.m() == 1987343459) {
                CharSequence charSequence = null;
                j63 j63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wyh.e("Incomplete vtt cue box header found.", z2);
                    int m2 = r88Var.m();
                    int m3 = r88Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = r88Var.a;
                    int i4 = r88Var.b;
                    String str = lbf.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    r88Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        d1g d1gVar = new d1g();
                        e1g.e(str2, d1gVar);
                        j63Var = d1gVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = e1g.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (j63Var != null) {
                    j63Var.a = charSequence;
                    j63Var.b = null;
                    a = j63Var.a();
                } else {
                    Pattern pattern = e1g.a;
                    d1g d1gVar2 = new d1g();
                    d1gVar2.c = charSequence;
                    a = d1gVar2.a().a();
                }
                arrayList.add(a);
            } else {
                r88Var.O(m);
            }
        }
        ov2Var.accept(new n63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int l(int i) {
        return 0;
    }

    @Override
    public final int m0() {
        return 2;
    }

    @Override
    public final void n(d5d d5dVar, dc7 dc7Var) {
        vl4 vl4Var = ((sl4) this.b).w;
        SpannableStringBuilder[] spannableStringBuilderArr = vl4.w0;
        hz3.E0(vl4Var.P, dc7Var, vl4Var.k0, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        mf6 mf6Var = (mf6) this.b;
        of6 of6Var = mf6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != tuh.c()) {
            tuh.g = mvh.b(round, 0, 100);
            tuh.k();
            tuh.d(false);
            of6Var.l0();
            ArrayList arrayList = of6Var.s;
            if (arrayList.isEmpty()) {
                of6Var.k0();
            } else if (arrayList.size() >= 2) {
                if (tuh.c() <= 0) {
                    a0 = fj6.M0(2131748507, null);
                } else if (tuh.c() >= 100) {
                    a0 = fj6.M0(2131748506, null);
                } else {
                    a0 = fj6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(tuh.c())));
                }
                arrayList.set(1, new if6(2, 0, 0, 0, a0));
                of6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    mf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void p(iia iiaVar) {
        ko5 ko5Var = (ko5) iiaVar;
        ln5 ln5Var = (ln5) this.b;
        ln5Var.K.p(ln5Var);
    }

    @Override
    public final vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    @Override
    public final void q0() {
        im8 im8Var = (im8) this.b;
        im8Var.b.a.Z();
        im8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = im8Var.O;
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.h2(true, true);
    }

    @Override
    public final void r(xk4 xk4Var, boolean z) {
        os1 os1Var = ((xu7) this.b).x;
        if (os1Var != null) {
            os1Var.E(xk4Var.a);
        }
    }

    @Override
    public final void r1(View view, float f, float f2) {
        ar6 ar6Var = (ar6) this.b;
        ar6.n(view, f, f2);
        ar6Var.m(false, false, f);
        ar6Var.invalidate();
    }

    public final i85 s() {
        q66 q66Var = (q66) this.b;
        ryh.j("no included points", !Double.isNaN(q66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(q66Var.b, q66Var.d), new LatLng(q66Var.c, q66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final boolean s0(int i, View view) {
        return false;
    }

    public final SparseIntArray t(long j) {
        return (SparseIntArray) ((sp6) this.b).f(j);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                dnb dnbVar = dnb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ja) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    public final StringBuilder u() {
        x1 x1Var = (x1) this.b;
        if (x1Var instanceof o88) {
            StringBuilder sb = ((o88) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void v(View view, float f, float f2) {
        ar6 ar6Var = (ar6) this.b;
        ar6.n(view, f, f2);
        ar6Var.m(false, true, f);
        nm.i3(ar6Var.L, 450L);
        ar6Var.S = null;
        ar6Var.invalidate();
        ar6Var.U.a(false, true);
    }

    public final be3 w(pq5 pq5Var) {
        q66 q66Var = (q66) this.b;
        LatLng latLng = new LatLng(pq5Var.a, pq5Var.b);
        q66Var.getClass();
        double d = q66Var.b;
        double d2 = latLng.a;
        q66Var.b = Math.min(d, d2);
        q66Var.c = Math.max(q66Var.c, d2);
        boolean isNaN = Double.isNaN(q66Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            q66Var.d = d3;
            q66Var.e = d3;
            return this;
        }
        double d4 = q66Var.d;
        double d5 = q66Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                q66Var.d = d3;
                return this;
            }
            q66Var.e = d3;
        }
        return this;
    }

    @Override
    public final void x(int i, int i2) {
        pj5 pj5Var = (pj5) this.b;
        pj5Var.Y = i;
        nm.a4(pj5Var.b);
    }

    private final void H() {
    }

    @Override
    public final void D() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z() {
    }

    private final void E(float f) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void j(int i, int i2) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public be3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public be3(byte b, boolean z) {
        this.a = b;
    }
}
