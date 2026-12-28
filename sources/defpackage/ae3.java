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
public final class ae3 implements f3a, jna, iaf, iq5, b90, nga, mfe, z6a, uk2, ti9, xmb, vk4, a68 {
    public final byte a;
    public Object b;

    public ae3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new tw4(5, 1.0f, false, (byte) 0);
                return;
            case 16:
                this.b = dv5.p();
                return;
            case 23:
                this.b = new Bundle();
                return;
            case 25:
                this.b = new z68();
                return;
            default:
                this.b = new xo6();
                return;
        }
    }

    public final void A() {
        ((bu4) this.b).d.R();
    }

    public final void B(eo6 eo6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        oo6 oo6Var = (oo6) this.b;
        boolean z5 = true;
        oo6Var.R = true;
        po6 po6Var = oo6Var.m0;
        po6Var.N = false;
        po6Var.R1(0, false);
        if (nm.P1()) {
            if (po6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (po6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && po6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && po6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            mo6 mo6Var = oo6Var.a;
            if (mo6Var != null && "888".equals(mo6Var.getText().toString())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (po6Var.w) {
                po6Var.r.clear();
                if (!z) {
                    po6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    po6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    po6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    po6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!po6Var.r.isEmpty()) {
                    SharedPreferences g1 = gj7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !po6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !po6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            po6Var.getParentActivity().requestPermissions((String[]) po6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    ze zeVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        zeVar.X = ki6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        zeVar.X = ki6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        zeVar.X = ki6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = aje.F5;
                    alertDialog$Builder.l(i2, 46, aje.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    po6Var.h = po6Var.showDialog(zeVar);
                    oo6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        no6 no6Var = new no6((byte) 0, this, eo6Var);
        int i4 = eo6.J;
        eo6Var.h.b.a(z5, z5);
        nm.i3(no6Var, 400L);
    }

    @Override
    public final void C() {
        qk8 qk8Var = (qk8) this.b;
        qk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ja6(qk8Var, (byte) 7)).setInterpolator(h63.h);
    }

    @Override
    public final boolean E0(float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        View view = null;
        fq6Var.S = null;
        int childCount = fq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = fq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !fq6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    public final void F() {
        io5[] io5VarArr;
        io5[] io5VarArr2;
        jn5 jn5Var = (jn5) this.b;
        int i = jn5Var.L - 1;
        jn5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (io5 io5Var : jn5Var.N) {
            io5Var.d();
            i2 += io5Var.c0.a;
        }
        wwe[] wweVarArr = new wwe[i2];
        int i3 = 0;
        for (io5 io5Var2 : jn5Var.N) {
            io5Var2.d();
            int i4 = io5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                io5Var2.d();
                wweVarArr[i3] = io5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        jn5Var.M = new xwe(wweVarArr);
        jn5Var.K.d(jn5Var);
    }

    @Override
    public final boolean H1() {
        return true;
    }

    @Override
    public final boolean I0(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        nm.r(fq6Var.L);
        fq6.k(fq6Var);
        fq6Var.m(true, false, f);
        fq6Var.invalidate();
        fq6Var.U.a(true, true);
        return true;
    }

    public final void J(String str, Bitmap bitmap) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    public final void K(long j, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    @Override
    public final void K0(float f) {
        bjb bjbVar = (bjb) this.b;
        nf8.e(bjbVar.l1).k(String.valueOf(n21.a.indexOf(bjbVar.s0.getCurrentBrush())), f);
        nob nobVar = bjbVar.g1;
        nobVar.c = f;
        bjbVar.y0(nobVar, null, false);
    }

    public final void L(String str, jb9 jb9Var) {
        Rating rating;
        float f = jb9Var.b;
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = jb9Var.c;
        if (rating2 == null) {
            boolean b = jb9Var.b();
            int i = jb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        jb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        jb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, jb9Var.a());
                        jb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && jb9Var.b()) ? -1.0f : -1.0f);
                        jb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            jb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void M(String str, String str2) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    public final void N(CharSequence charSequence, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void N0() {
        ((qk8) this.b).x.setViewHidden(true);
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 2:
                kj3 kj3Var = (kj3) this.b;
                jj3[] jj3VarArr = kj3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || jj3VarArr[1].getVisibility() == 0) {
                    if (kj3Var.r) {
                        jj3 jj3Var = jj3VarArr[0];
                        jj3Var.setTranslationX((-f) * jj3Var.getMeasuredWidth());
                        jj3VarArr[1].setTranslationX(jj3VarArr[0].getMeasuredWidth() - (f * jj3VarArr[0].getMeasuredWidth()));
                    } else {
                        jj3 jj3Var2 = jj3VarArr[0];
                        jj3Var2.setTranslationX(jj3Var2.getMeasuredWidth() * f);
                        jj3VarArr[1].setTranslationX((f * jj3VarArr[0].getMeasuredWidth()) - jj3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        jj3 jj3Var3 = jj3VarArr[0];
                        jj3VarArr[0] = jj3VarArr[1];
                        jj3VarArr[1] = jj3Var3;
                        jj3Var3.setVisibility(8);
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
        kj3 kj3Var = (kj3) this.b;
        jj3[] jj3VarArr = kj3Var.f;
        if (jj3VarArr[0].f == i) {
            return;
        }
        if (i == kj3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        kj3Var.x = z2;
        jj3 jj3Var = jj3VarArr[1];
        jj3Var.f = i;
        jj3Var.setVisibility(0);
        kj3Var.z0(true);
        kj3Var.r = z;
    }

    @Override
    public final boolean c() {
        boolean q;
        switch (this.a) {
            case 5:
                q = ((rl4) this.b).w.s0.q();
                break;
            default:
                q = ((st7) this.b).Q;
                break;
        }
        return !q;
    }

    @Override
    public final void dismiss() {
        ((nj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(String str, boolean z) {
        ul4 ul4Var = ((rl4) this.b).w;
        if (z) {
            dz0 j = vs8.j(ul4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            zi ziVar = new zi(this, str, (byte) 5);
            j.O = new CharSequence[]{ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
            j.N = ziVar;
            ul4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
        ul4Var.g(str);
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 2:
                return;
            default:
                ((st7) this.b).y();
                return;
        }
    }

    @Override
    public final boolean g(yk4 yk4Var) {
        return false;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float get() {
        bjb bjbVar = (bjb) this.b;
        n21 currentBrush = bjbVar.s0.getCurrentBrush();
        int i = bjbVar.l1;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f(String.valueOf(n21.a.indexOf(currentBrush)), currentBrush.c());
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
        ((oq4) this.b).p.invalidate();
    }

    @Override
    public final void k(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, true, f);
        nm.i3(fq6Var.L, 450L);
        View view2 = fq6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        fq6Var.S = null;
        fq6Var.invalidate();
        fq6Var.U.a(false, true);
    }

    @Override
    public final int l(int i) {
        return 0;
    }

    @Override
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        boolean z;
        j63 a;
        boolean z2;
        z68 z68Var = (z68) this.b;
        z68Var.L(i2 + i, bArr);
        z68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (z68Var.a() > 0) {
            if (z68Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            evh.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = z68Var.m() - 8;
            if (z68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                i63 i63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    evh.e("Incomplete vtt cue box header found.", z2);
                    int m2 = z68Var.m();
                    int m3 = z68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = z68Var.a;
                    int i4 = z68Var.b;
                    String str = t7f.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    z68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        jxf jxfVar = new jxf();
                        kxf.e(str2, jxfVar);
                        i63Var = jxfVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = kxf.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (i63Var != null) {
                    i63Var.a = charSequence;
                    i63Var.b = null;
                    a = i63Var.a();
                } else {
                    Pattern pattern = kxf.a;
                    jxf jxfVar2 = new jxf();
                    jxfVar2.c = charSequence;
                    a = jxfVar2.a().a();
                }
                arrayList.add(a);
            } else {
                z68Var.O(m);
            }
        }
        nv2Var.accept(new m63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void n(j2d j2dVar, xa7 xa7Var) {
        ul4 ul4Var = ((rl4) this.b).w;
        SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
        gz3.E0(ul4Var.P, xa7Var, ul4Var.k0, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        if6 if6Var = (if6) this.b;
        kf6 kf6Var = if6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != crh.c()) {
            crh.g = trh.b(round, 0, 100);
            crh.k();
            crh.d(false);
            kf6Var.l0();
            ArrayList arrayList = kf6Var.s;
            if (arrayList.isEmpty()) {
                kf6Var.k0();
            } else if (arrayList.size() >= 2) {
                if (crh.c() <= 0) {
                    a0 = ki6.M0(2131748510, null);
                } else if (crh.c() >= 100) {
                    a0 = ki6.M0(2131748509, null);
                } else {
                    a0 = ki6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(crh.c())));
                }
                arrayList.set(1, new ef6(2, 0, 0, 0, a0));
                kf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    if6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void p(oga ogaVar) {
        io5 io5Var = (io5) ogaVar;
        jn5 jn5Var = (jn5) this.b;
        jn5Var.K.p(jn5Var);
    }

    @Override
    public final nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override
    public final void r(wk4 wk4Var, boolean z) {
        ms1 ms1Var = ((st7) this.b).x;
        if (ms1Var != null) {
            ms1Var.E(wk4Var.a);
        }
    }

    @Override
    public final int r0() {
        return 2;
    }

    @Override
    public final void r1(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, false, f);
        fq6Var.invalidate();
    }

    public final h85 s() {
        n66 n66Var = (n66) this.b;
        dvh.j("no included points", !Double.isNaN(n66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(n66Var.b, n66Var.d), new LatLng(n66Var.c, n66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final SparseIntArray t(long j) {
        return (SparseIntArray) ((xo6) this.b).f(j);
    }

    @Override
    public final boolean t0(int i, View view) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                dlb dlbVar = dlb.e;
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
        if (x1Var instanceof w68) {
            StringBuilder sb = ((w68) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void v(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, true, f);
        nm.i3(fq6Var.L, 450L);
        fq6Var.S = null;
        fq6Var.invalidate();
        fq6Var.U.a(false, true);
    }

    public final ae3 w(nq5 nq5Var) {
        n66 n66Var = (n66) this.b;
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        n66Var.getClass();
        double d = n66Var.b;
        double d2 = latLng.a;
        n66Var.b = Math.min(d, d2);
        n66Var.c = Math.max(n66Var.c, d2);
        boolean isNaN = Double.isNaN(n66Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            n66Var.d = d3;
            n66Var.e = d3;
            return this;
        }
        double d4 = n66Var.d;
        double d5 = n66Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                n66Var.d = d3;
                return this;
            }
            n66Var.e = d3;
        }
        return this;
    }

    @Override
    public final void x(int i, int i2) {
        nj5 nj5Var = (nj5) this.b;
        nj5Var.Y = i;
        nm.a4(nj5Var.b);
    }

    @Override
    public final void z0() {
        qk8 qk8Var = (qk8) this.b;
        qk8Var.b.a.W();
        qk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = qk8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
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
    public final void j0() {
    }

    @Override
    public final void o0() {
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

    public ae3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ae3(byte b, boolean z) {
        this.a = b;
    }
}
