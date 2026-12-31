package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class m59 implements x43, pj9, qk, xq5, fk9, kv9, rz9, v19, sia, u2a, wd6, hze, tx4, n57, p4, y4g, fe9, sfg {
    public final byte a;
    public Object b;

    public m59(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                return;
            case 21:
                this.b = new SparseArray();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        m48 m48Var = (m48) zd6Var;
        if (!((id1) this.b).b) {
            return;
        }
        c5b c5bVar = (c5b) m48Var.f;
        c5bVar.getClass();
        id1 id1Var = (id1) this.b;
        id1Var.h = c5bVar;
        ((zjb) id1Var.d).f(new jua(this, c5bVar, (byte) 20));
        id1 id1Var2 = (id1) this.b;
        Uri uri = (Uri) id1Var2.e;
        uri.getClass();
        Uri uri2 = c5bVar.c;
        if (uri2 != null) {
            String uri3 = uri2.toString();
            if (uri3 != null && eei.a(uri3)[0] != -1) {
                uri = uri2;
            } else {
                uri = eei.d(uri.toString(), uri2.toString());
            }
        }
        id1Var2.e = uri;
        long j3 = c5bVar.b;
        if (j3 == -9223372036854775807L) {
            j3 = 300000;
        }
        zjb zjbVar = (zjb) ((id1) this.b).i;
        zjbVar.getClass();
        zjbVar.g(new d5b((id1) this.b, (byte) 0), j3);
        ud6 a = id1.a(m48Var, j, j2);
        yq yqVar = (yq) ((id1) this.b).g;
        yqVar.getClass();
        yqVar.r(a, 8);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        zk9 zk9Var = (zk9) this.b;
        zk9Var.D0(i, i2, z);
        w97 w97Var = zk9Var.S0;
        if (w97Var != null) {
            w97Var.g();
            zk9Var.S0 = null;
        }
    }

    @Override
    public final void C(String str, boolean z) {
        tla tlaVar = (tla) this.b;
        e eVar = tlaVar.k1;
        if (z) {
            sy0 j = qp8.j(eVar.getParentActivity(), false, 1, null);
            j.R = str;
            j.S = false;
            CharSequence[] charSequenceArr = {rf6.M0(2131747349, "Open"), rf6.M0(2131751690, "Copy")};
            cj cjVar = new cj(this, str, (byte) 13);
            j.O = charSequenceArr;
            j.N = cjVar;
            eVar.showDialog(j);
            return;
        }
        tlaVar.f1(str);
    }

    @Override
    public final void E(gk9 gk9Var, int i, int i2) {
        yl9 yl9Var;
        ate textSelectionHelper;
        cq9 cq9Var = (cq9) this.b;
        if (!cq9Var.n && i != i2 && (yl9Var = cq9Var.H) != null && (textSelectionHelper = yl9Var.a.getTextSelectionHelper()) != null) {
            gk9Var.post(new o01(this, gk9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    public final void F(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
    }

    public final int H(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((y43) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        ((no9) this.b).u0(true);
    }

    @Override
    public final void J0(CharSequence charSequence) {
        yl9 yl9Var = ((cq9) this.b).H;
        if (yl9Var != null && charSequence != null && charSequence.length() > 0) {
            yl9Var.a.D4(charSequence.toString());
        }
    }

    public final boolean K() {
        tfg tfgVar = ((gfg) this.b).d;
        if (tfgVar != null && tfgVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final ate L() {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var == null) {
                    return null;
                }
                return im9Var.a.getTextSelectionHelper();
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var == null) {
                    return null;
                }
                return ((km9) dn9Var).a.getTextSelectionHelper();
        }
    }

    @Override
    public final boolean M(gk9 gk9Var) {
        return false;
    }

    @Override
    public final void O(CharSequence charSequence) {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var != null && charSequence != null && charSequence.length() > 0) {
                    im9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var != null) {
                    km9 km9Var = (km9) dn9Var;
                    if (charSequence != null && charSequence.length() > 0) {
                        km9Var.a.D4(charSequence.toString());
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        m48 m48Var = (m48) zd6Var;
        id1 id1Var = (id1) this.b;
        if (!id1Var.b) {
            return;
        }
        ud6 a = id1.a(m48Var, j, j2);
        yq yqVar = (yq) id1Var.g;
        yqVar.getClass();
        yqVar.w(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void R(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int N = recyclerView.e.N();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < N; i6++) {
            View M = recyclerView.e.M(i6);
            rc9 X = RecyclerView.X(M);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((dc9) M.getLayoutParams()).c = true;
            }
        }
        xh2 xh2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) xh2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            rc9 rc9Var = (rc9) arrayList2.get(size);
            if (rc9Var != null && (i3 = rc9Var.c) >= i && i3 < i5) {
                rc9Var.a(2);
                xh2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override
    public final void R0(Editable editable) {
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.y != null) {
            cq9Var.v();
            yl9 yl9Var = cq9Var.H;
            if (yl9Var != null) {
                om9 om9Var = yl9Var.a;
                dl9 dl9Var = om9Var.U3;
                if (dl9Var != null) {
                    dl9Var.g();
                }
                om9Var.s3.onContentChanged();
            }
            wjc wjcVar = cq9Var.y.b;
            if (wjcVar instanceof mlc) {
                cq9Var.invalidate();
            } else if (wjcVar instanceof dkc) {
                cq9Var.invalidate();
                int measuredWidth = cq9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (cq9Var.e(measuredWidth, cq9Var.getPaddingBottom() + cq9Var.h.getMeasuredHeight() + cq9Var.b.getMeasuredHeight() + cq9Var.getPaddingTop()) == cq9Var.S) {
                        return;
                    }
                }
                cq9Var.requestLayout();
            }
        }
    }

    @Override
    public final zse S() {
        switch (this.a) {
            case 4:
                return (fj9) this.b;
            default:
                return (fn9) this.b;
        }
    }

    @Override
    public final void T0(gk9 gk9Var) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && (hm0Var = cq9Var.y) != null) {
            yl9Var.a.c4(hm0Var);
        }
    }

    @Override
    public final bm6 V() {
        byte b = this.a;
        return null;
    }

    @Override
    public final hm0 W() {
        switch (this.a) {
            case 4:
                return ((fj9) this.b).a;
            default:
                return ((fn9) this.b).a;
        }
    }

    @Override
    public final boolean W0(boolean z) {
        return false;
    }

    @Override
    public final boolean X() {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var == null || !im9Var.a.e5()) {
                    return false;
                }
                return true;
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var == null || !((km9) dn9Var).a.e5()) {
                    return false;
                }
                return true;
        }
    }

    public final void Y(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int N = recyclerView.e.N();
        for (int i3 = 0; i3 < N; i3++) {
            rc9 X = RecyclerView.X(recyclerView.e.M(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            rc9 rc9Var = (rc9) arrayList.get(i4);
            if (rc9Var != null && rc9Var.c >= i) {
                rc9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final void Z(int i) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            if (fhgVar.n) {
                fhgVar.n = false;
                fhgVar.b.Z(i);
                fhgVar.m = null;
                fhgVar.l = null;
            } else {
                fhgVar.n = true;
                fhgVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int N = recyclerView.e.N();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < N; i11++) {
            rc9 X = RecyclerView.X(recyclerView.e.M(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            rc9 rc9Var = (rc9) arrayList.get(i12);
            if (rc9Var != null && (i8 = rc9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    rc9Var.n(i2 - i, false);
                } else {
                    rc9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        tgg tggVar = (tgg) ((ifg) obj).k();
        Parcel c = tggVar.c();
        yfg.b(c, (hfg) this.b);
        try {
            tggVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final void b0(int i, int i2) {
        dl9 dl9Var;
        dl9 dl9Var2;
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var != null && (dl9Var = im9Var.a.U3) != null) {
                    dl9Var.f(i, i2);
                    return;
                }
                return;
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var != null && (dl9Var2 = ((km9) dn9Var).a.U3) != null) {
                    dl9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean c() {
        return !((tla) this.b).r1;
    }

    @Override
    public final void clear() {
        ((ArrayList) this.b).clear();
    }

    @Override
    public final void d(gk9 gk9Var) {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var != null) {
                    om9 om9Var = im9Var.a;
                    om9Var.r4(gk9Var);
                    om9Var.s3.D(gk9Var, true);
                    return;
                }
                return;
            case 5:
            default:
                yl9 yl9Var = ((cq9) this.b).H;
                if (yl9Var != null) {
                    om9 om9Var2 = yl9Var.a;
                    om9Var2.r4(gk9Var);
                    om9Var2.s3.D(gk9Var, true);
                    return;
                }
                return;
            case 6:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var != null) {
                    om9 om9Var3 = ((km9) dn9Var).a;
                    om9Var3.r4(gk9Var);
                    om9Var3.s3.D(gk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (!arrayList.isEmpty()) {
            if (j < ((y43) arrayList.get(0)).b) {
                return ((y43) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((y43) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((y43) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((y43) m1i.c(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void e0() {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var != null) {
                    om9 om9Var = im9Var.a;
                    dl9 dl9Var = om9Var.U3;
                    if (dl9Var != null) {
                        dl9Var.g();
                    }
                    om9Var.s3.onContentChanged();
                    return;
                }
                return;
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var != null) {
                    om9 om9Var2 = ((km9) dn9Var).a;
                    dl9 dl9Var2 = om9Var2.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.g();
                    }
                    om9Var2.s3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final boolean g(defpackage.y43 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m59.g(y43, long):boolean");
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        m48 m48Var = (m48) zd6Var;
        xd6 xd6Var = f17.y;
        id1 id1Var = (id1) this.b;
        if (!id1Var.b) {
            return xd6Var;
        }
        if (iOException instanceof yl5) {
            i2 = ((yl5) iOException).c;
        } else {
            i2 = Integer.MAX_VALUE;
        }
        boolean z = false;
        if (i2 == 410) {
            f17 f17Var = (f17) id1Var.j;
            f17Var.getClass();
            f17Var.f0(null);
            zjb zjbVar = (zjb) id1Var.i;
            zjbVar.getClass();
            zjbVar.h();
            j3 = -9223372036854775807L;
        } else {
            j3 = 300000;
            if (i2 == 429) {
                List list = (List) m48Var.d.d.get("Retry-After");
                if (list != null) {
                    try {
                        j3 = 1000 * Long.parseLong((String) list.get(0));
                    } catch (NumberFormatException unused) {
                        log.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                    }
                }
            } else {
                c5b c5bVar = (c5b) id1Var.h;
                if (c5bVar != null) {
                    long j4 = c5bVar.b;
                    if (j4 != -9223372036854775807L) {
                        j3 = j4;
                    }
                }
            }
        }
        if (j3 != -9223372036854775807L) {
            zjb zjbVar2 = (zjb) id1Var.i;
            zjbVar2.getClass();
            zjbVar2.g(new d5b(id1Var, (byte) 1), j3);
        } else {
            z = true;
        }
        ((zjb) id1Var.d).f(new xw7(this, iOException, z));
        ud6 a = id1.a(m48Var, j, j2);
        yq yqVar = (yq) id1Var.g;
        yqVar.getClass();
        yqVar.u(a, 8, iOException, z);
        return xd6Var;
    }

    @Override
    public final Object mo4get() {
        return new hda((rda) ((v19) this.b).mo4get());
    }

    @Override
    public final CharSequence getContentDescription() {
        sjf sjfVar;
        switch (this.a) {
            case 15:
                hqa hqaVar = (hqa) this.b;
                try {
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(hqaVar.s)) {
                        sb.append(hqaVar.s);
                    }
                    gqa gqaVar = hqaVar.r;
                    if (gqaVar != null && (sjfVar = gqaVar.e) != null) {
                        CharSequence charSequence = (CharSequence) sjfVar.h(0, Integer.valueOf(hqaVar.f));
                        if (!TextUtils.isEmpty(charSequence)) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(charSequence);
                        }
                        CharSequence charSequence2 = (CharSequence) hqaVar.r.e.h(-1, Integer.valueOf(hqaVar.r.b()));
                        CharSequence charSequence3 = (CharSequence) hqaVar.r.e.h(1, Integer.valueOf(hqaVar.r.a()));
                        if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(charSequence2);
                            sb.append(" – ");
                            sb.append(charSequence3);
                        }
                    }
                    if (sb.length() > 0) {
                        return sb.toString();
                    }
                    return null;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return hqaVar.s;
                }
            default:
                kve kveVar = (kve) this.b;
                return String.valueOf(Math.round((kveVar.a.getProgress() * kveVar.b) + 0.0f));
        }
    }

    @Override
    public final void h(File file, Bitmap bitmap, boolean z) {
        kxe kxeVar = new kxe(new h5g(file, file, ""), bitmap, false);
        kxeVar.p1(0L);
        ((WallpapersListActivity) this.b).presentFragment(kxeVar, z);
    }

    @Override
    public final int h0() {
        switch (this.a) {
            case 15:
                gqa gqaVar = ((hqa) this.b).r;
                if (gqaVar == null) {
                    return 0;
                }
                int[] iArr = gqaVar.c;
                if (iArr != null) {
                    return gqaVar.d * (iArr.length - 1);
                }
                return gqaVar.a() - gqaVar.b();
            default:
                return ((kve) this.b).b;
        }
    }

    @Override
    public final void j(gt2 gt2Var) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            fhgVar.m = gt2Var;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean j0(gk9 gk9Var) {
        gk9 gk9Var2 = ((cq9) this.b).f;
        gk9Var2.P();
        gk9Var2.setSelection(gk9Var2.length());
        return true;
    }

    @Override
    public final void k() {
        switch (this.a) {
            case 4:
                fj9 fj9Var = (fj9) this.b;
                im9 im9Var = fj9Var.S;
                if (im9Var != null) {
                    im9Var.a.c4(fj9Var.a);
                    return;
                }
                return;
            default:
                fn9 fn9Var = (fn9) this.b;
                dn9 dn9Var = fn9Var.K;
                if (dn9Var != null) {
                    ((km9) dn9Var).a.c4(fn9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean k1(int i) {
        switch (this.a) {
            case 10:
                return true;
            default:
                if (i == ((yha) this.b).r) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final boolean l() {
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && cq9Var.y != null) {
            return yl9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void l0(tcd tcdVar, z77 z77Var) {
        tla tlaVar = (tla) this.b;
        px3.D0(tlaVar.k1, z77Var, tlaVar.g1, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
    }

    @Override
    public final vr5 m(long j) {
        int H = H(j);
        if (H == 0) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        y43 y43Var = (y43) ((ArrayList) this.b).get(H - 1);
        long j2 = y43Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            mp4 mp4Var2 = vr5.b;
            return wd9.e;
        }
        return y43Var.a;
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        kve kveVar;
        switch (this.a) {
            case 15:
                hqa hqaVar = (hqa) this.b;
                gqa gqaVar = hqaVar.r;
                if (gqaVar != null && hqaVar.n != null) {
                    if (gqaVar.c != null) {
                        double length = f * (iArr.length - 1);
                        int j = Utilities.j((int) Math.floor(length), hqaVar.r.c.length - 1, 0);
                        int j2 = Utilities.j((int) Math.ceil(length), hqaVar.r.c.length - 1, 0);
                        int[] iArr2 = hqaVar.r.c;
                        round = Math.round(pm.Y1(Math.round(((float) (length - Math.floor(length))) * hqaVar.r.d) / hqaVar.r.d, iArr2[j], iArr2[j2]));
                    } else {
                        round = Math.round(((hqaVar.r.a() - hqaVar.r.b()) * f) + gqaVar.b());
                    }
                    int i = hqaVar.h;
                    if (i != Integer.MIN_VALUE) {
                        round = Math.max(round, i);
                    }
                    int i2 = hqaVar.f;
                    if (i2 != round) {
                        if (hqaVar.c(i2) != hqaVar.c(round)) {
                            pm.c4(hqaVar.e);
                        }
                        hqaVar.f = round;
                        hqaVar.e(round, true);
                        yjf yjfVar = hqaVar.n;
                        if (yjfVar != null) {
                            yjfVar.a(Integer.valueOf(hqaVar.f));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((kve) this.b).e.L0(Math.round((kveVar.b * f) + 0.0f), false);
                return;
        }
    }

    @Override
    public final long o(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty() || j < ((y43) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((y43) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                y43 y43Var = (y43) arrayList.get(i - 1);
                long j3 = y43Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return y43Var.b;
            }
        }
        y43 y43Var2 = (y43) m1i.c(arrayList);
        long j4 = y43Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return y43Var2.b;
    }

    @Override
    public final bm6 o0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((kxe) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        kxe kxeVar = (kxe) this.b;
        Scroller scroller = kxeVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            kxeVar.c.fling((int) kxeVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) kxeVar.b2, 0, Integer.MAX_VALUE);
            kxeVar.C0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final void onRejoinRequested() {
        pm.h3(new jj9(this, (byte) 15));
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        kxe kxeVar = (kxe) this.b;
        Scroller scroller = kxeVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        kxeVar.c2 = Utilities.i(kxeVar.c2 + f, kxeVar.b2, 0.0f);
        kxeVar.f1();
        kxeVar.C0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pm.h3(new cj9(this, arrayList, (byte) 21));
    }

    @Override
    public final void p(p57 p57Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var != null && e9Var.f()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
        while (it.hasNext()) {
            ((hs4) it.next()).a.t();
        }
    }

    @Override
    public final void p0(Bundle bundle) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            fhgVar.m = gt2.f;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void p1(ArrayList arrayList) {
        byte b = this.a;
    }

    public final void q0() {
        mtf mtfVar = (mtf) this.b;
        if (mtfVar.s0 == 17) {
            Intent intent = new Intent(mtfVar.b, VoIPService.class);
            intent.putExtra("user_id", mtfVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", mtfVar.X0);
            intent.putExtra("can_video_call", mtfVar.X0);
            intent.putExtra("account", mtfVar.a);
            try {
                mtfVar.b.startService(intent);
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        } else if (mtfVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            mtfVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            mtfVar.i(new tof(this, (byte) 7));
        }
    }

    @Override
    public final void r(int i) {
        switch (this.a) {
            case 10:
                su2 su2Var = (su2) this.b;
                su2Var.f();
                if (i != 0) {
                    su2Var.F();
                    return;
                }
                return;
            default:
                yha yhaVar = (yha) this.b;
                bia biaVar = yhaVar.O;
                yhaVar.s = i;
                if (yhaVar.w != i) {
                    yhaVar.d.clear();
                }
                int i2 = yhaVar.N;
                if (yhaVar.b() == 0 && !yhaVar.e.e() && !yhaVar.M) {
                    biaVar.K1.e(false, true);
                } else {
                    biaVar.r2.b(i2);
                }
                yhaVar.f();
                int i3 = bia.S2;
                biaVar.y0(true);
                return;
        }
    }

    public final void r0() {
        mtf mtfVar = (mtf) this.b;
        if (mtfVar.s0 == 17) {
            mtfVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            mtfVar.x0.b();
        }
    }

    @Override
    public final void s(int i, int i2) {
        dl9 dl9Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && cq9Var.y != null && (dl9Var = yl9Var.a.U3) != null) {
            dl9Var.f(i, i2);
        }
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        m48 m48Var = (m48) zd6Var;
        id1 id1Var = (id1) this.b;
        if (!id1Var.b) {
            return;
        }
        ud6 a = id1.a(m48Var, j, j2);
        yq yqVar = (yq) id1Var.g;
        yqVar.getClass();
        yqVar.q(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void v0() {
        switch (this.a) {
            case 4:
                im9 im9Var = ((fj9) this.b).S;
                if (im9Var != null) {
                    im9Var.a.f4();
                    return;
                }
                return;
            default:
                dn9 dn9Var = ((fn9) this.b).K;
                if (dn9Var != null) {
                    ((km9) dn9Var).a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(boolean z, float f) {
        ((j2b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final void x(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        int H = H(j);
        if (H == 0) {
            return;
        }
        long j2 = ((y43) arrayList.get(H - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            H--;
        }
        arrayList.subList(0, H).clear();
    }

    @Override
    public final void y() {
        byte b = this.a;
    }

    public final int z(int[] iArr, int i) {
        int[] iArr2;
        int b;
        px4 px4Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        ox4 ox4Var = (ox4) this.b;
        short s2 = ox4Var.e;
        px4 px4Var2 = ox4Var.c;
        boolean z = ox4Var.g;
        short s3 = ox4Var.e;
        if (length < s2) {
            if (i >= 0 && i <= iArr.length) {
                int i3 = 0;
                for (int i4 : iArr) {
                    if (i4 < 0 || i4 >= s3) {
                        throw new Exception("Invalid codeword value");
                    }
                }
                int i5 = s3 - 1;
                int i6 = (z ? 1 : 0) % i5;
                if (i6 < 0) {
                    i6 += i5;
                }
                int[] iArr4 = null;
                for (int i7 = 0; i7 < i; i7++) {
                    int b3 = ox4Var.b(iArr, i6);
                    if (b3 != 0) {
                        if (iArr4 == null) {
                            iArr4 = new int[i];
                        }
                        iArr4[(i - 1) - i7] = b3;
                    }
                    i6++;
                    if (i6 == i5) {
                        i6 = 0;
                    }
                }
                if (iArr4 == null) {
                    return 0;
                }
                px4 px4Var3 = new px4(ox4Var, iArr4);
                int i8 = 1;
                px4 a = ox4Var.a(i, 1);
                if (a.c() >= px4Var3.c()) {
                    px4 px4Var4 = ox4Var.d;
                    px4 px4Var5 = px4Var2;
                    while (!px4Var3.d() && (px4Var3.c() << i8) >= i) {
                        if (!px4Var3.d()) {
                            int c = ox4Var.c(px4Var3.b(px4Var3.c()));
                            px4 px4Var6 = px4Var2;
                            while (a.c() >= px4Var3.c() && !a.d()) {
                                int c2 = a.c() - px4Var3.c();
                                int e = ox4Var.e(a.b(a.c()), c);
                                px4Var6 = px4Var6.a(ox4Var.a(c2, e));
                                a = a.a(px4Var3.g(c2, e));
                                i8 = i8;
                            }
                            int i9 = i8;
                            px4 a2 = px4Var6.f(px4Var4).a(px4Var5);
                            if (!a.d() && a.c() >= px4Var3.c()) {
                                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + px4Var3);
                            }
                            px4 px4Var7 = a;
                            a = px4Var3;
                            px4Var3 = px4Var7;
                            px4Var5 = px4Var4;
                            px4Var4 = a2;
                            i8 = i9;
                        } else {
                            throw new Exception("r_{i-1} was zero");
                        }
                    }
                    int i10 = i8;
                    int b4 = px4Var4.b(0);
                    if (b4 != 0) {
                        int c3 = ox4Var.c(b4);
                        px4 e2 = px4Var4.e(c3);
                        px4 e3 = px4Var3.e(c3);
                        if (!e3.d() && e3.c() < e2.c()) {
                            px4[] px4VarArr = new px4[2];
                            px4VarArr[0] = e2;
                            px4VarArr[i10] = e3;
                            px4 px4Var8 = px4VarArr[0];
                            px4 px4Var9 = px4VarArr[i10];
                            int c4 = px4Var8.c();
                            if (c4 == i10) {
                                iArr2 = new int[]{px4Var8.b(i10)};
                            } else {
                                int[] iArr5 = new int[c4];
                                int i11 = 0;
                                for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                                    if (i12 == 0) {
                                        b = px4Var8.b(0);
                                    } else {
                                        ox4 ox4Var2 = px4Var8.a;
                                        b = ox4Var2.b(px4Var8.b, ox4Var2.d(i12));
                                    }
                                    if (b == 0) {
                                        iArr5[i11] = ox4Var.c(i12);
                                        i11++;
                                    }
                                }
                                if (i11 == c4) {
                                    iArr2 = iArr5;
                                } else {
                                    throw new Exception("Error locator degree does not match number of roots");
                                }
                            }
                            int length2 = iArr2.length;
                            int[] iArr6 = new int[length2];
                            for (int i13 = 0; i13 < iArr2.length; i13++) {
                                int length3 = (iArr.length - 1) - ox4Var.d(iArr2[i13]);
                                if (length3 >= 0) {
                                    iArr6[i13] = length3;
                                } else {
                                    throw new Exception("Bad error location");
                                }
                            }
                            int length4 = iArr2.length;
                            int[] iArr7 = new int[length4];
                            int i14 = s3 - 1;
                            int i15 = (z ? 1 : 0) % i14;
                            if (i15 < 0) {
                                i15 += i14;
                            }
                            int i16 = 0;
                            while (i16 < length4) {
                                int c5 = ox4Var.c(iArr2[i16]);
                                int d = ox4Var.d(c5);
                                int i17 = 1;
                                while (i3 < length4) {
                                    if (i16 != i3) {
                                        i17 = ox4Var.e(i17, ox4Var.f(iArr2[i3], d) ^ 1);
                                    }
                                    i3++;
                                }
                                if (c5 == 0) {
                                    b2 = px4Var9.b(0);
                                    px4Var = px4Var9;
                                } else {
                                    ox4 ox4Var3 = px4Var9.a;
                                    px4Var = px4Var9;
                                    b2 = ox4Var3.b(px4Var9.b, ox4Var3.d(c5));
                                }
                                int e4 = ox4Var.e(b2, ox4Var.c(i17));
                                iArr7[i16] = e4;
                                if (i15 != 0) {
                                    if (i15 == 1) {
                                        s = s3;
                                        iArr3 = iArr6;
                                    } else {
                                        s = s3;
                                        iArr3 = iArr6;
                                        int i18 = (int) ((d * i15) % i14);
                                        int[] iArr8 = ox4Var.a;
                                        if (i18 >= 0 && i18 < iArr8.length) {
                                            i2 = iArr8[i18];
                                        } else {
                                            int i19 = s - 1;
                                            int i20 = i18 % i19;
                                            if (i20 < 0) {
                                                i20 += i19;
                                            }
                                            i2 = iArr8[i20];
                                        }
                                        c5 = i2;
                                    }
                                    iArr7[i16] = ox4Var.e(e4, c5);
                                } else {
                                    s = s3;
                                    iArr3 = iArr6;
                                }
                                i16++;
                                s3 = s;
                                iArr6 = iArr3;
                                i3 = 0;
                                px4Var9 = px4Var;
                            }
                            int[] iArr9 = iArr6;
                            for (int i21 = 0; i21 < length2; i21++) {
                                int i22 = iArr9[i21];
                                iArr[i22] = iArr[i22] ^ iArr7[i21];
                            }
                            return iArr2.length;
                        }
                        throw new Exception("Error evaluator degree is not less than error locator degree");
                    }
                    throw new Exception("sigmaTilde(0) was zero");
                }
                h58.d();
                return 0;
            }
            throw new Exception("Invalid number of error correction codewords");
        }
        throw new Exception("Received data length exceeds field maximum");
    }

    private final void x0() {
    }

    private final void y0() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void v() {
    }

    private final void A0(ArrayList arrayList) {
    }

    private final void z0(ArrayList arrayList) {
    }

    @Override
    public final void D(float f) {
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void P(long j) {
    }

    @Override
    public final void U(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d0(float f) {
    }

    @Override
    public final void f0(float f) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s0(float f) {
    }

    @Override
    public final void w0(long j) {
    }

    public m59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public m59(fx6 fx6Var) {
        this.a = (byte) 0;
        this.b = (tsg) fx6Var.b;
    }

    public m59(ArrayList arrayList) {
        this.a = (byte) 16;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void c0(float f, int i) {
    }

    @Override
    public final void i0(float f, int i) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void u(long j, boolean z) {
    }

    @Override
    public final void u0(int i, long j) {
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
