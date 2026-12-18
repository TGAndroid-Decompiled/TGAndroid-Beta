package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class d99 implements uy5, cv9, pm2, du4, tc9, mfa, OnCompleteListener, k35, i68, en8, qp9, fsd, OnFailureListener, wj6, u9 {
    public final byte a;
    public Object b;

    public d99(m2d m2dVar, k2d k2dVar, b63 b63Var) {
        this.a = (byte) 19;
        m2dVar.getClass();
        k2dVar.getClass();
        b63Var.getClass();
        this.b = new e29(m2dVar, k2dVar, b63Var);
    }

    public final void A(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < X; i6++) {
            View W = recyclerView.e.W(i6);
            co9 X2 = RecyclerView.X(W);
            if (X2 != null && !X2.r() && (i4 = X2.c) >= i && i4 < i5) {
                X2.a(2);
                if (obj == null) {
                    X2.a(1024);
                } else if ((X2.l & 1024) == 0) {
                    if (X2.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X2.m = arrayList;
                        X2.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X2.m.add(obj);
                }
                ((on9) W.getLayoutParams()).c = true;
            }
        }
        bl2 bl2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) bl2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            co9 co9Var = (co9) arrayList2.get(size);
            if (co9Var != null && (i3 = co9Var.c) >= i && i3 < i5) {
                co9Var.a(2);
                bl2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override
    public final void A1() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            ky9 ky9Var = fy9Var.a;
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.g();
            }
            ky9Var.t3.onContentChanged();
        }
    }

    public final void B(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        for (int i3 = 0; i3 < X; i3++) {
            co9 X2 = RecyclerView.X(recyclerView.e.W(i3));
            if (X2 != null && !X2.r() && X2.c >= i) {
                X2.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            co9 co9Var = (co9) arrayList.get(i4);
            if (co9Var != null && co9Var.c >= i) {
                co9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    public final void C(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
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
        for (int i11 = 0; i11 < X; i11++) {
            co9 X2 = RecyclerView.X(recyclerView.e.W(i11));
            if (X2 != null && (i9 = X2.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X2.n(i2 - i, false);
                } else {
                    X2.n(i5, false);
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
            co9 co9Var = (co9) arrayList.get(i12);
            if (co9Var != null && (i8 = co9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    co9Var.n(i2 - i, false);
                } else {
                    co9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final k4c F0() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var == null) {
            return null;
        }
        return fy9Var.a.getTextSelectionHelper();
    }

    public final void G(wd4 wd4Var, td4 td4Var) {
        int b;
        ulc ulcVar = (ulc) this.b;
        ulcVar.c();
        bk6 bk6Var = ulcVar.f;
        g8a g8aVar = new g8a(this, wd4Var, td4Var);
        int i = -1;
        bk6Var.e(-1, g8aVar);
        if (ulcVar.a()) {
            ?? obj = new Object();
            if (Looper.myLooper() == ulcVar.k) {
                sf3 sf3Var = ulcVar.o;
                if (sf3Var == 0) {
                    b = 0;
                } else {
                    b = sf3Var.b(obj);
                }
                if (b == 2) {
                    i = obj.a;
                }
                if (ulcVar.s == null) {
                    ulcVar.d();
                }
                n04 n04Var = ulcVar.s;
                n04Var.getClass();
                n04Var.f(i, td4Var, wd4Var);
            } else {
                wzb.b("Transformer is accessed on the wrong thread.");
                return;
            }
        }
        ulcVar.o = null;
    }

    public final void H(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        xf9 xf9Var = ((tf9) this.b).e;
        if (xf9Var != null && xf9Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (xf9Var.c.d && i == 2) {
                b = 1;
            }
            xf9Var.d = b;
            SharedPreferences.Editor edit = xf9Var.f().edit();
            if (xf9Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = xf9Var.d;
            if (b2 == 0) {
                if (xf9Var.n != 0) {
                    ConnectionsManager.getInstance(xf9Var.a).cancelRequest(xf9Var.n, true);
                    xf9Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = xf9Var.c()) != null) {
                xf9Var.f = c;
                xf9Var.b.setFreeLink(xf9Var.d(c));
            }
            if (xf9Var.d != 1) {
                z2 = false;
            }
            xf9Var.n(false, z2);
        }
    }

    @Override
    public final cod J0(View view, cod codVar) {
        ecc eccVar = (ecc) this.b;
        u16 g = codVar.a.g(519);
        eccVar.n = g;
        eccVar.c.setPadding(g.a, g.b, g.c, g.d);
        eccVar.b.requestLayout();
        return cod.b;
    }

    @Override
    public final void N() {
        a0a a0aVar = (a0a) this.b;
        a0aVar.m0(a0aVar.g0);
    }

    @Override
    public final void N0(CharSequence charSequence) {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null && charSequence != null && charSequence.length() > 0) {
            fy9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void O() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((pp2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void R() {
        a0a a0aVar = (a0a) this.b;
        a0aVar.m0(null);
        a0aVar.g0 = null;
    }

    @Override
    public final j4c X0() {
        return (rv9) this.b;
    }

    @Override
    public final void Z1() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            fy9Var.a.d4();
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            ky9 ky9Var = fy9Var.a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 23:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ftd ftdVar = (ftd) ((vrd) obj).k();
                Parcel c = ftdVar.c();
                lsd.b(c, (urd) this.b);
                try {
                    ftdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 24:
            default:
                h36 h36Var = new h36((TaskCompletionSource) obj2, (byte) 0);
                jp jpVar = new jp(new st2(-1, -1, 0, true), false);
                jpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = s6e.a;
                obtain.writeStrongBinder(h36Var);
                s6e.b(obtain, (x43) this.b);
                s6e.b(obtain, jpVar);
                ((ou5) ((qu5) ((gx5) obj).k())).a(obtain, 6);
                return;
            case 25:
                woe woeVar = new woe((TaskCompletionSource) obj2, (byte) 0);
                q2g q2gVar = (q2g) ((pxf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(q2gVar.b);
                int i2 = p6e.a;
                obtain2.writeStrongBinder(woeVar);
                obtain2.writeInt(1);
                ((vd9) this.b).writeToParcel(obtain2, 0);
                Parcel obtain3 = Parcel.obtain();
                try {
                    q2gVar.a.transact(1, obtain2, obtain3, 0);
                    obtain3.readException();
                    return;
                } finally {
                    obtain2.recycle();
                    obtain3.recycle();
                }
        }
    }

    public final int b(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        f35 f35Var = (f35) this.b;
        if (iArr.length != 0) {
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i5 = 1;
                while (i5 < length && iArr[i5] == 0) {
                    i5++;
                }
                if (i5 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i6 = length - i5;
                    int[] iArr4 = new int[i6];
                    System.arraycopy(iArr, i5, iArr4, 0, i6);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i];
            int i7 = 0;
            boolean z = true;
            while (i7 < i) {
                int i8 = f35Var.a[(f35Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            f35 f35Var2 = f35.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = f35Var.c(i8, i3) ^ iArr2[i10];
                        }
                    }
                    i4 = i3;
                }
                iArr5[(i - 1) - i7] = i4;
                if (i4 != 0) {
                    z = false;
                }
                i7++;
                z = z;
            }
            if (z) {
                return 0;
            }
            g35 g35Var = new g35(f35Var, iArr5);
            g35 a = f35Var.a(i, 1);
            g35 g35Var2 = f35Var.c;
            if (a.d() >= g35Var.d()) {
                a = g35Var;
                g35Var = a;
            }
            g35 g35Var3 = f35Var.d;
            g35 g35Var4 = a;
            g35 g35Var5 = g35Var;
            g35 g35Var6 = g35Var4;
            g35 g35Var7 = g35Var2;
            while ((g35Var6.d() << 1) >= i) {
                if (!g35Var6.e()) {
                    int b = f35Var.b(g35Var6.c(g35Var6.d()));
                    g35 g35Var8 = g35Var2;
                    while (g35Var5.d() >= g35Var6.d() && !g35Var5.e()) {
                        int d = g35Var5.d() - g35Var6.d();
                        int c = f35Var.c(g35Var5.c(g35Var5.d()), b);
                        g35Var8 = g35Var8.a(f35Var.a(d, c));
                        g35Var5 = g35Var5.a(g35Var6.h(d, c));
                    }
                    g35 a2 = g35Var8.g(g35Var3).a(g35Var7);
                    if (g35Var5.d() < g35Var6.d()) {
                        g35 g35Var9 = g35Var5;
                        g35Var5 = g35Var6;
                        g35Var6 = g35Var9;
                        g35Var7 = g35Var3;
                        g35Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + g35Var5 + ", rLast: " + g35Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = g35Var3.c(0);
            if (c2 != 0) {
                int b2 = f35Var.b(c2);
                g35[] g35VarArr = {g35Var3.f(b2), g35Var6.f(b2)};
                g35 g35Var10 = g35VarArr[0];
                g35 g35Var11 = g35VarArr[1];
                int d2 = g35Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{g35Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < f35Var.e && i11 < d2; i12++) {
                        if (g35Var10.b(i12) == 0) {
                            iArr6[i11] = f35Var.b(i12);
                            i11++;
                        }
                    }
                    if (i11 == d2) {
                        iArr3 = iArr6;
                    } else {
                        throw new Exception("Error locator degree does not match number of roots");
                    }
                }
                int length3 = iArr3.length;
                int[] iArr7 = new int[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    int b3 = f35Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = f35Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = f35Var.c(i14, i2);
                        }
                    }
                    int c4 = f35Var.c(g35Var11.b(b3), f35Var.b(i14));
                    iArr7[i13] = c4;
                    if (f35Var.g) {
                        iArr7[i13] = f35Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - f35Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        ce8.d();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        ce8.d();
        return 0;
    }

    @Override
    public final boolean b0(float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        zz9 j0 = a0aVar.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        a0aVar.g0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final mm0 b1() {
        return ((rv9) this.b).a;
    }

    @Override
    public final java.lang.Object d(defpackage.eu4 r5, defpackage.v03 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d99.d(eu4, v03):java.lang.Object");
    }

    @Override
    public final boolean d0(View view, float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        if (a0aVar.g0 != null) {
            zz9 j0 = a0aVar.j0(f, f2);
            zz9 zz9Var = a0aVar.g0;
            if (j0 == zz9Var) {
                d1a d1aVar = a0aVar.a;
                ve2 ve2Var = d1aVar.F;
                if (ve2Var != null) {
                    ve2Var.k0(d1aVar.E, zz9Var.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(sw2 sw2Var) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.m = sw2Var;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean e1() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null && fy9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(Object obj) {
        Location location;
        tu5 tu5Var = ((db5) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        tu5Var.onLocationChanged(location);
    }

    @Override
    public final void g(int i) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            if (ttdVar.n) {
                ttdVar.n = false;
                ttdVar.b.g(i);
                ttdVar.m = null;
                ttdVar.l = null;
            } else {
                ttdVar.n = true;
                ttdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int g0() {
        p4b p4bVar = ((q4b) this.b).r;
        if (p4bVar == null) {
            return 0;
        }
        int[] iArr = p4bVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * p4bVar.d;
        }
        return p4bVar.a() - p4bVar.b();
    }

    @Override
    public final Object mo4get() {
        return new uqa((era) ((tc9) this.b).mo4get());
    }

    @Override
    public final CharSequence getContentDescription() {
        svc svcVar;
        q4b q4bVar = (q4b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(q4bVar.s)) {
                sb.append(q4bVar.s);
            }
            p4b p4bVar = q4bVar.r;
            if (p4bVar != null && (svcVar = p4bVar.e) != null) {
                CharSequence charSequence = (CharSequence) svcVar.i(0, Integer.valueOf(q4bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) q4bVar.r.e.i(-1, Integer.valueOf(q4bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) q4bVar.r.e.i(1, Integer.valueOf(q4bVar.r.a()));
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
            pj4.g(th, true);
            return q4bVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void i(ArrayList arrayList) {
        pp2 pp2Var = (pp2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                moa moaVar = (moa) arrayList.get(0);
                if (moaVar.c != null) {
                    File A = kj4.A(4);
                    pp2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = cm.e1();
                    Bitmap H = py5.H(moaVar.c, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) pp2Var.f));
                    ((dhd) pp2Var.e).b((File) pp2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 0:
                a99 a99Var = ((e99) this.b).h.K0;
                if (a99Var != null) {
                    a99Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void m(float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        zz9 j0 = a0aVar.j0(f, f2);
        zz9 zz9Var = a0aVar.g0;
        if (j0 != zz9Var) {
            zz9Var = null;
        }
        a0aVar.m0(zz9Var);
    }

    @Override
    public final void m1(int i, int i2) {
        xw9 xw9Var;
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null && (xw9Var = fy9Var.a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        q4b q4bVar = (q4b) this.b;
        p4b p4bVar = q4bVar.r;
        if (p4bVar != null && q4bVar.n != null) {
            if (p4bVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), q4bVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), q4bVar.r.c.length - 1, 0);
                int[] iArr2 = q4bVar.r.c;
                round = Math.round(cm.X1(Math.round(((float) (length - Math.floor(length))) * q4bVar.r.d) / q4bVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((q4bVar.r.a() - q4bVar.r.b()) * f) + p4bVar.b());
            }
            int i = q4bVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = q4bVar.f;
            if (i2 != round) {
                if (q4bVar.c(i2) != q4bVar.c(round)) {
                    cm.Z3(q4bVar.e);
                }
                q4bVar.f = round;
                q4bVar.e(round, true);
                yvc yvcVar = q4bVar.n;
                if (yvcVar != null) {
                    yvcVar.a(Integer.valueOf(q4bVar.f));
                }
            }
        }
    }

    @Override
    public final void onComplete(Task task) {
        ad1 ad1Var = (ad1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                ad1Var.m(null);
                return;
            } else {
                ad1Var.resumeWith(task.getResult());
                return;
            }
        }
        ad1Var.resumeWith(new cu9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((f9c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final void onFailure(Exception exc) {
        a4e a4eVar = (a4e) this.b;
        a4eVar.getClass();
        jq6 jq6Var = a4e.i;
        Log.w(jq6Var.a, jq6Var.d("Fail to store SessionState", new Object[0]), exc);
        a4eVar.b(100);
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f9c f9cVar = (f9c) this.b;
        Scroller scroller = f9cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            f9cVar.c.fling((int) f9cVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) f9cVar.b2, 0, Integer.MAX_VALUE);
            f9cVar.C0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f9c f9cVar = (f9c) this.b;
        Scroller scroller = f9cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        f9cVar.c2 = Utilities.i(f9cVar.c2 + f, f9cVar.b2, 0.0f);
        f9cVar.f1();
        f9cVar.C0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public final void p(ka kaVar) {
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

    @Override
    public final void q() {
        rv9 rv9Var = (rv9) this.b;
        fy9 fy9Var = rv9Var.W;
        if (fy9Var != null) {
            fy9Var.a.a4(rv9Var.a);
        }
    }

    @Override
    public final boolean r0() {
        return true;
    }

    @Override
    public final void s(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            z6e.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = z6e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            z6e.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            z6e.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final h2d t(Class cls) {
        String str;
        String a;
        xl2 a2 = po9.a(cls);
        e29 e29Var = (e29) this.b;
        Map map = xl2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = eie.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = eie.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return e29Var.L(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        nn6.k("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bi9 x;
        switch (this.a) {
            case 0:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
                    x.J(0, false, false);
                    cm.f3(new j45(x, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(float f, float f2) {
        d1a d1aVar;
        ve2 ve2Var;
        a0a a0aVar = (a0a) this.b;
        zz9 zz9Var = a0aVar.g0;
        if (zz9Var != null && (ve2Var = (d1aVar = a0aVar.a).F) != null) {
            ve2Var.I0(d1aVar.E, zz9Var.c);
        }
    }

    @Override
    public final void y(Bundle bundle) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.m = sw2.f;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean z() {
        gsd gsdVar = ((trd) this.b).d;
        if (gsdVar != null && gsdVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x() {
    }

    public d99(di4 di4Var, vd9 vd9Var) {
        this.a = (byte) 25;
        this.b = vd9Var;
    }

    public d99(kf8 kf8Var) {
        this.a = (byte) 2;
        this.b = (g5e) kf8Var.b;
    }

    public d99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public d99(m2d m2dVar, k2d k2dVar) {
        this(m2dVar, k2dVar, z53.b);
        this.a = (byte) 19;
        m2dVar.getClass();
    }

    private final void F(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    public d99(byte b) {
        this.a = b;
    }

    public d99(dx4 dx4Var) {
        this(dx4Var.f(), dx4Var.c(), dx4Var.d());
        this.a = (byte) 19;
        dx4Var.getClass();
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void j0(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    private final void c(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
