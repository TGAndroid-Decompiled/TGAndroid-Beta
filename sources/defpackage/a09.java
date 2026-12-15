package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class a09 implements qra, yt5, do9, ml2, kq4, z59, s7a, OnCompleteListener, hz4, wz7, dtc, WebMessageListenerBoundaryInterface, si9, ija {
    public final byte a;
    public Object b;

    public a09(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        h();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final void C(bia biaVar, String str) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void D(bia biaVar, String str) {
        qz6 qz6Var;
        af1 af1Var = (af1) biaVar;
        cl6 cl6Var = std.i;
        std stdVar = (std) this.b;
        cl6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(stdVar.e));
        if (stdVar.a.E && stdVar.e == 2) {
            if (stdVar.h == null) {
                cl6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                vi9 a = stdVar.a();
                if (a == null) {
                    cl6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    cl6Var.b("resume SessionState to current session", new Object[0]);
                    oja ojaVar = stdVar.h;
                    if (ojaVar != null && (qz6Var = ojaVar.a) != null) {
                        vi9.k.b("resume SessionState", new Object[0]);
                        l7f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            vi9.t();
                        } else {
                            vi9.x(new kpd(a, qz6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        stdVar.c();
    }

    @Override
    public final hwb E0() {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var == null) {
            return null;
        }
        return fr9Var.a.getTextSelectionHelper();
    }

    public final void I(ka kaVar) {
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

    public final void J(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            fh9 W = RecyclerView.W(R);
            if (W != null && !W.r() && (i4 = W.c) >= i && i4 < i5) {
                W.a(2);
                if (obj == null) {
                    W.a(1024);
                } else if ((W.l & 1024) == 0) {
                    if (W.m == null) {
                        ArrayList arrayList = new ArrayList();
                        W.m = arrayList;
                        W.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    W.m.add(obj);
                }
                ((rg9) R.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            fh9 fh9Var = (fh9) arrayList2.get(size);
            if (fh9Var != null && (i3 = fh9Var.c) >= i && i3 < i5) {
                fh9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void K(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            fh9 W = RecyclerView.W(recyclerView.e.R(i3));
            if (W != null && !W.r() && W.c >= i) {
                W.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            fh9 fh9Var = (fh9) arrayList.get(i4);
            if (fh9Var != null && fh9Var.c >= i) {
                fh9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean K0(float f, float f2) {
        bt9 bt9Var = (bt9) this.b;
        at9 j0 = bt9Var.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        bt9Var.d0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    public final void L(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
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
        for (int i11 = 0; i11 < S; i11++) {
            fh9 W = RecyclerView.W(recyclerView.e.R(i11));
            if (W != null && (i9 = W.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    W.n(i2 - i, false);
                } else {
                    W.n(i5, false);
                }
                recyclerView.v0.f = true;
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
            fh9 fh9Var = (fh9) arrayList.get(i12);
            if (fh9Var != null && (i8 = fh9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    fh9Var.n(i2 - i, false);
                } else {
                    fh9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null && charSequence != null && charSequence.length() > 0) {
            fr9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void M(float f, float f2) {
        du9 du9Var;
        sd2 sd2Var;
        bt9 bt9Var = (bt9) this.b;
        at9 at9Var = bt9Var.d0;
        if (at9Var != null && (sd2Var = (du9Var = bt9Var.a).F) != null) {
            sd2Var.Z0(du9Var.E, at9Var.c);
        }
    }

    public final void O(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        a99 a99Var = ((w89) this.b).e;
        if (a99Var != null && a99Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (a99Var.c.d && i == 2) {
                b = 1;
            }
            a99Var.d = b;
            SharedPreferences.Editor edit = a99Var.f().edit();
            if (a99Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = a99Var.d;
            if (b2 == 0) {
                if (a99Var.n != 0) {
                    ConnectionsManager.getInstance(a99Var.a).cancelRequest(a99Var.n, true);
                    a99Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = a99Var.c()) != null) {
                a99Var.f = c;
                a99Var.b.setFreeLink(a99Var.d(c));
            }
            if (a99Var.d != 1) {
                z2 = false;
            }
            a99Var.n(false, z2);
        }
    }

    @Override
    public final gwb P0() {
        return (so9) this.b;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        bt9 bt9Var = (bt9) this.b;
        if (bt9Var.d0 != null) {
            at9 j0 = bt9Var.j0(f, f2);
            at9 at9Var = bt9Var.d0;
            if (j0 == at9Var) {
                du9 du9Var = bt9Var.a;
                sd2 sd2Var = du9Var.F;
                if (sd2Var != null) {
                    sd2Var.x0(du9Var.E, at9Var.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final wl0 V0() {
        return ((so9) this.b).a;
    }

    @Override
    public final boolean Y0() {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null && fr9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        ftc ftcVar = (ftc) this.b;
        View[] viewArr = ftcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                ftcVar.G();
                ftcVar.h.put(ftcVar.f[1], viewArr[1]);
                ftcVar.removeView(viewArr[1]);
                ftcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            ftcVar.A(ftcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (ftcVar.E) {
            ftcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            ftcVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            ftcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            ftcVar.F(view3, view3.getMeasuredWidth() * f);
        }
        ftcVar.x(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 25:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                sid sidVar = (sid) ((bjd) obj).k();
                Parcel c = sidVar.c();
                whd.b(c, (oub) this.b);
                try {
                    sidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 26:
                jjd jjdVar = new jjd((TaskCompletionSource) obj2);
                fkd fkdVar = (fkd) ((ljd) obj).k();
                String str = ((kjd) this.b).l;
                Parcel e = fkdVar.e();
                int i = qjd.a;
                e.writeStrongBinder(jjdVar);
                e.writeString(str);
                fkdVar.f(e, 2);
                return;
            case 27:
                b06 b06Var = (b06) this.b;
                pld pldVar = (pld) obj;
                pldVar.getClass();
                gld gldVar = new gld((TaskCompletionSource) obj2, (byte) 1);
                try {
                    osf osfVar = (osf) pldVar.k();
                    Bundle B = pldVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = twd.a;
                    obtain.writeInt(1);
                    b06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gldVar);
                    osfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    fbf.a(Status.h, Boolean.FALSE, gldVar.c);
                    return;
                }
            default:
                dxf dxfVar = (dxf) obj;
                smd smdVar = (smd) dxfVar.k();
                nud nudVar = ((uud) this.b).l;
                Parcel R = smdVar.R();
                cwd.d(R, nudVar);
                smdVar.W(R, 18);
                smd smdVar2 = (smd) dxfVar.k();
                smdVar2.W(smdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        ftc ftcVar = (ftc) this.b;
        if (!ftcVar.y && !ftcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        ftc ftcVar = (ftc) this.b;
        ftcVar.E = z;
        ftcVar.d = i;
        ftcVar.K(1);
        ftcVar.z(i, z);
        View[] viewArr = ftcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                ftcVar.F(view2, i2);
            } else {
                ftcVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void d(zo9 zo9Var) {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null) {
            kr9 kr9Var = fr9Var.a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override
    public final void d1(int i, int i2) {
        yp9 yp9Var;
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null && (yp9Var = fr9Var.a.S3) != null) {
            yp9Var.f(i, i2);
        }
    }

    public final int e(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        cz4 cz4Var = (cz4) this.b;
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
                int i8 = cz4Var.a[(cz4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            cz4 cz4Var2 = cz4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = cz4Var.c(i8, i3) ^ iArr2[i10];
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
            dz4 dz4Var = new dz4(cz4Var, iArr5);
            dz4 a = cz4Var.a(i, 1);
            dz4 dz4Var2 = cz4Var.c;
            if (a.d() >= dz4Var.d()) {
                a = dz4Var;
                dz4Var = a;
            }
            dz4 dz4Var3 = cz4Var.d;
            dz4 dz4Var4 = a;
            dz4 dz4Var5 = dz4Var;
            dz4 dz4Var6 = dz4Var4;
            dz4 dz4Var7 = dz4Var2;
            while ((dz4Var6.d() << 1) >= i) {
                if (!dz4Var6.e()) {
                    int b = cz4Var.b(dz4Var6.c(dz4Var6.d()));
                    dz4 dz4Var8 = dz4Var2;
                    while (dz4Var5.d() >= dz4Var6.d() && !dz4Var5.e()) {
                        int d = dz4Var5.d() - dz4Var6.d();
                        int c = cz4Var.c(dz4Var5.c(dz4Var5.d()), b);
                        dz4Var8 = dz4Var8.a(cz4Var.a(d, c));
                        dz4Var5 = dz4Var5.a(dz4Var6.h(d, c));
                    }
                    dz4 a2 = dz4Var8.g(dz4Var3).a(dz4Var7);
                    if (dz4Var5.d() < dz4Var6.d()) {
                        dz4 dz4Var9 = dz4Var5;
                        dz4Var5 = dz4Var6;
                        dz4Var6 = dz4Var9;
                        dz4Var7 = dz4Var3;
                        dz4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + dz4Var5 + ", rLast: " + dz4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = dz4Var3.c(0);
            if (c2 != 0) {
                int b2 = cz4Var.b(c2);
                dz4[] dz4VarArr = {dz4Var3.f(b2), dz4Var6.f(b2)};
                dz4 dz4Var10 = dz4VarArr[0];
                dz4 dz4Var11 = dz4VarArr[1];
                int d2 = dz4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{dz4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < cz4Var.e && i11 < d2; i12++) {
                        if (dz4Var10.b(i12) == 0) {
                            iArr6[i11] = cz4Var.b(i12);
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
                    int b3 = cz4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = cz4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = cz4Var.c(i14, i2);
                        }
                    }
                    int c4 = cz4Var.c(dz4Var11.b(b3), cz4Var.b(i14));
                    iArr7[i13] = c4;
                    if (cz4Var.g) {
                        iArr7[i13] = cz4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - cz4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        jd8.h();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        jd8.h();
        return 0;
    }

    @Override
    public final void f(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
        cl6 cl6Var = std.i;
        cl6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        std stdVar = (std) this.b;
        byte b = stdVar.e;
        if (b == 0) {
            cl6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (stdVar.h == null) {
            cl6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            cl6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), stdVar.h);
            Iterator it = new HashSet(stdVar.b).iterator();
            while (it.hasNext()) {
                q2f q2fVar = (q2f) it.next();
                byte b2 = stdVar.e;
                switch (q2fVar.a) {
                    case 0:
                        w7f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        w7f w7fVar = (w7f) q2fVar.b;
                        w7fVar.c();
                        pjf b3 = w7fVar.c.b(w7fVar.g);
                        djf m = ejf.m(b3.d());
                        m.c();
                        ejf.v((ejf) m.b, b2);
                        b3.e((ejf) m.a());
                        w7fVar.a.a((rjf) b3.a(), 231);
                        w7fVar.i = false;
                        w7fVar.g = null;
                        break;
                }
            }
        }
        if (stdVar.e == 2) {
            return;
        }
        stdVar.c();
    }

    @Override
    public final java.lang.Object g(defpackage.lq4 r5, defpackage.qz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a09.g(lq4, qz2):java.lang.Object");
    }

    @Override
    public final Object mo22get() {
        return new via((fja) ((z59) this.b).mo22get());
    }

    @Override
    public final CharSequence getContentDescription() {
        tmc tmcVar;
        swa swaVar = (swa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(swaVar.s)) {
                sb.append(swaVar.s);
            }
            rwa rwaVar = swaVar.r;
            if (rwaVar != null && (tmcVar = rwaVar.e) != null) {
                CharSequence charSequence = (CharSequence) tmcVar.f(0, Integer.valueOf(swaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) swaVar.r.e.f(-1, Integer.valueOf(swaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) swaVar.r.e.f(1, Integer.valueOf(swaVar.r.a()));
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
            cg4.g(th, true);
            return swaVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public final synchronized void h() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void i() {
        ((ftc) this.b).q();
    }

    @Override
    public final boolean i0() {
        return true;
    }

    @Override
    public final void j(bia biaVar) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void k(boolean z, float f) {
        int[] iArr;
        int round;
        swa swaVar = (swa) this.b;
        rwa rwaVar = swaVar.r;
        if (rwaVar != null && swaVar.n != null) {
            if (rwaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), swaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), swaVar.r.c.length - 1, 0);
                int[] iArr2 = swaVar.r.c;
                round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * swaVar.r.d) / swaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((swaVar.r.a() - swaVar.r.b()) * f) + rwaVar.b());
            }
            int i = swaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = swaVar.f;
            if (i2 != round) {
                if (swaVar.c(i2) != swaVar.c(round)) {
                    bm.Z3(swaVar.e);
                }
                swaVar.f = round;
                swaVar.e(round, true);
                zmc zmcVar = swaVar.n;
                if (zmcVar != null) {
                    zmcVar.a(Integer.valueOf(swaVar.f));
                }
            }
        }
    }

    @Override
    public final void l(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void m0() {
        bt9 bt9Var = (bt9) this.b;
        bt9Var.m0(bt9Var.d0);
    }

    @Override
    public final void m1() {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null) {
            kr9 kr9Var = fr9Var.a;
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.g();
            }
            kr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n2() {
        fr9 fr9Var = ((so9) this.b).T;
        if (fr9Var != null) {
            fr9Var.a.d4();
        }
    }

    @Override
    public final void o(float f, float f2) {
        bt9 bt9Var = (bt9) this.b;
        at9 j0 = bt9Var.j0(f, f2);
        at9 at9Var = bt9Var.d0;
        if (j0 != at9Var) {
            at9Var = null;
        }
        bt9Var.m0(at9Var);
    }

    @Override
    public final void onComplete(Task task) {
        jc1 jc1Var = (jc1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                jc1Var.m(null);
                return;
            } else {
                jc1Var.resumeWith(task.getResult());
                return;
            }
        }
        jc1Var.resumeWith(new bn9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((y0c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        y0c y0cVar = (y0c) this.b;
        Scroller scroller = y0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            y0cVar.c.fling((int) y0cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) y0cVar.Y1, 0, Integer.MAX_VALUE);
            y0cVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a09.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        y0c y0cVar = (y0c) this.b;
        Scroller scroller = y0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        y0cVar.Z1 = Utilities.i(y0cVar.Z1 + f, y0cVar.Y1, 0.0f);
        y0cVar.Y0();
        y0cVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void p() {
        so9 so9Var = (so9) this.b;
        fr9 fr9Var = so9Var.T;
        if (fr9Var != null) {
            fr9Var.a.a4(so9Var.a);
        }
    }

    @Override
    public final int p0() {
        rwa rwaVar = ((swa) this.b).r;
        if (rwaVar == null) {
            return 0;
        }
        int[] iArr = rwaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * rwaVar.d;
        }
        return rwaVar.a() - rwaVar.b();
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 1:
                h29 h29Var = ((k29) this.b).h.H0;
                if (h29Var != null) {
                    h29Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void r(bia biaVar) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void r0() {
        bt9 bt9Var = (bt9) this.b;
        bt9Var.m0(null);
        bt9Var.d0 = null;
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        u3c u3cVar = (u3c) this.b;
        vw5 g = pddVar.a.g(519);
        u3cVar.n = g;
        u3cVar.c.setPadding(g.a, g.b, g.c, g.d);
        u3cVar.b.requestLayout();
        return pdd.b;
    }

    @Override
    public final boolean s(int i) {
        xsc xscVar = ((ftc) this.b).M;
        if (xscVar == null) {
            return false;
        }
        return xscVar.c(i);
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        eb9 y;
        switch (this.a) {
            case 1:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
                    y.J(0, false, false);
                    bm.f3(new g05(y, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(bia biaVar, boolean z) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void w(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void y(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void z(ArrayList arrayList) {
        xsc xscVar = ((ftc) this.b).M;
        if (xscVar == null) {
            return;
        }
        xscVar.a(arrayList);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void F() {
    }

    private final void N(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    private final void G(int i, Drawable drawable) {
    }

    private final void H(int i, Drawable drawable) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void v1(View view, float f, float f2) {
    }

    public a09(lx8 lx8Var) {
        this.a = (byte) 3;
        this.b = (yud) lx8Var.b;
    }

    public a09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public a09(byte b) {
        this.a = b;
    }

    public a09(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
