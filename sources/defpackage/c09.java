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
public final class c09 implements sra, au5, fo9, ml2, kq4, b69, u7a, OnCompleteListener, jz4, yz7, ftc, WebMessageListenerBoundaryInterface, ui9, kja {
    public final byte a;
    public Object b;

    public c09(Context context) {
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
    public final void C(dia diaVar, String str) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void D(dia diaVar, String str) {
        sz6 sz6Var;
        af1 af1Var = (af1) diaVar;
        el6 el6Var = utd.i;
        utd utdVar = (utd) this.b;
        el6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(utdVar.e));
        if (utdVar.a.E && utdVar.e == 2) {
            if (utdVar.h == null) {
                el6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                xi9 a = utdVar.a();
                if (a == null) {
                    el6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    el6Var.b("resume SessionState to current session", new Object[0]);
                    qja qjaVar = utdVar.h;
                    if (qjaVar != null && (sz6Var = qjaVar.a) != null) {
                        xi9.k.b("resume SessionState", new Object[0]);
                        n7f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            xi9.t();
                        } else {
                            xi9.x(new mpd(a, sz6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        utdVar.c();
    }

    @Override
    public final jwb E0() {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var == null) {
            return null;
        }
        return hr9Var.a.getTextSelectionHelper();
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
            hh9 W = RecyclerView.W(R);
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
                ((tg9) R.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            hh9 hh9Var = (hh9) arrayList2.get(size);
            if (hh9Var != null && (i3 = hh9Var.c) >= i && i3 < i5) {
                hh9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void K(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            hh9 W = RecyclerView.W(recyclerView.e.R(i3));
            if (W != null && !W.r() && W.c >= i) {
                W.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            hh9 hh9Var = (hh9) arrayList.get(i4);
            if (hh9Var != null && hh9Var.c >= i) {
                hh9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean K0(float f, float f2) {
        dt9 dt9Var = (dt9) this.b;
        ct9 j0 = dt9Var.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        dt9Var.d0 = j0;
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
            hh9 W = RecyclerView.W(recyclerView.e.R(i11));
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
            hh9 hh9Var = (hh9) arrayList.get(i12);
            if (hh9Var != null && (i8 = hh9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    hh9Var.n(i2 - i, false);
                } else {
                    hh9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null && charSequence != null && charSequence.length() > 0) {
            hr9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void M(float f, float f2) {
        gu9 gu9Var;
        sd2 sd2Var;
        dt9 dt9Var = (dt9) this.b;
        ct9 ct9Var = dt9Var.d0;
        if (ct9Var != null && (sd2Var = (gu9Var = dt9Var.a).F) != null) {
            sd2Var.Z0(gu9Var.E, ct9Var.c);
        }
    }

    public final void O(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        c99 c99Var = ((y89) this.b).e;
        if (c99Var != null && c99Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (c99Var.c.d && i == 2) {
                b = 1;
            }
            c99Var.d = b;
            SharedPreferences.Editor edit = c99Var.f().edit();
            if (c99Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = c99Var.d;
            if (b2 == 0) {
                if (c99Var.n != 0) {
                    ConnectionsManager.getInstance(c99Var.a).cancelRequest(c99Var.n, true);
                    c99Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = c99Var.c()) != null) {
                c99Var.f = c;
                c99Var.b.setFreeLink(c99Var.d(c));
            }
            if (c99Var.d != 1) {
                z2 = false;
            }
            c99Var.n(false, z2);
        }
    }

    @Override
    public final iwb P0() {
        return (uo9) this.b;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        dt9 dt9Var = (dt9) this.b;
        if (dt9Var.d0 != null) {
            ct9 j0 = dt9Var.j0(f, f2);
            ct9 ct9Var = dt9Var.d0;
            if (j0 == ct9Var) {
                gu9 gu9Var = dt9Var.a;
                sd2 sd2Var = gu9Var.F;
                if (sd2Var != null) {
                    sd2Var.x0(gu9Var.E, ct9Var.c);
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
        return ((uo9) this.b).a;
    }

    @Override
    public final boolean Y0() {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null && hr9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        htc htcVar = (htc) this.b;
        View[] viewArr = htcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                htcVar.G();
                htcVar.h.put(htcVar.f[1], viewArr[1]);
                htcVar.removeView(viewArr[1]);
                htcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            htcVar.A(htcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (htcVar.E) {
            htcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            htcVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            htcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            htcVar.F(view3, view3.getMeasuredWidth() * f);
        }
        htcVar.x(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 25:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                uid uidVar = (uid) ((djd) obj).k();
                Parcel c = uidVar.c();
                yhd.b(c, (qub) this.b);
                try {
                    uidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 26:
                ljd ljdVar = new ljd((TaskCompletionSource) obj2);
                hkd hkdVar = (hkd) ((njd) obj).k();
                String str = ((mjd) this.b).l;
                Parcel e = hkdVar.e();
                int i = sjd.a;
                e.writeStrongBinder(ljdVar);
                e.writeString(str);
                hkdVar.f(e, 2);
                return;
            case 27:
                d06 d06Var = (d06) this.b;
                rld rldVar = (rld) obj;
                rldVar.getClass();
                ild ildVar = new ild((TaskCompletionSource) obj2, (byte) 1);
                try {
                    qsf qsfVar = (qsf) rldVar.k();
                    Bundle B = rldVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = vwd.a;
                    obtain.writeInt(1);
                    d06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ildVar);
                    qsfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    hbf.a(Status.h, Boolean.FALSE, ildVar.c);
                    return;
                }
            default:
                fxf fxfVar = (fxf) obj;
                umd umdVar = (umd) fxfVar.k();
                pud pudVar = ((wud) this.b).l;
                Parcel R = umdVar.R();
                ewd.d(R, pudVar);
                umdVar.W(R, 18);
                umd umdVar2 = (umd) fxfVar.k();
                umdVar2.W(umdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        htc htcVar = (htc) this.b;
        if (!htcVar.y && !htcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        htc htcVar = (htc) this.b;
        htcVar.E = z;
        htcVar.d = i;
        htcVar.K(1);
        htcVar.z(i, z);
        View[] viewArr = htcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                htcVar.F(view2, i2);
            } else {
                htcVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void d(bp9 bp9Var) {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null) {
            mr9 mr9Var = hr9Var.a;
            mr9Var.p4(bp9Var);
            mr9Var.q3.r(bp9Var, true);
        }
    }

    @Override
    public final void d1(int i, int i2) {
        aq9 aq9Var;
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null && (aq9Var = hr9Var.a.S3) != null) {
            aq9Var.f(i, i2);
        }
    }

    public final int e(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        ez4 ez4Var = (ez4) this.b;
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
                int i8 = ez4Var.a[(ez4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            ez4 ez4Var2 = ez4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = ez4Var.c(i8, i3) ^ iArr2[i10];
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
            fz4 fz4Var = new fz4(ez4Var, iArr5);
            fz4 a = ez4Var.a(i, 1);
            fz4 fz4Var2 = ez4Var.c;
            if (a.d() >= fz4Var.d()) {
                a = fz4Var;
                fz4Var = a;
            }
            fz4 fz4Var3 = ez4Var.d;
            fz4 fz4Var4 = a;
            fz4 fz4Var5 = fz4Var;
            fz4 fz4Var6 = fz4Var4;
            fz4 fz4Var7 = fz4Var2;
            while ((fz4Var6.d() << 1) >= i) {
                if (!fz4Var6.e()) {
                    int b = ez4Var.b(fz4Var6.c(fz4Var6.d()));
                    fz4 fz4Var8 = fz4Var2;
                    while (fz4Var5.d() >= fz4Var6.d() && !fz4Var5.e()) {
                        int d = fz4Var5.d() - fz4Var6.d();
                        int c = ez4Var.c(fz4Var5.c(fz4Var5.d()), b);
                        fz4Var8 = fz4Var8.a(ez4Var.a(d, c));
                        fz4Var5 = fz4Var5.a(fz4Var6.h(d, c));
                    }
                    fz4 a2 = fz4Var8.g(fz4Var3).a(fz4Var7);
                    if (fz4Var5.d() < fz4Var6.d()) {
                        fz4 fz4Var9 = fz4Var5;
                        fz4Var5 = fz4Var6;
                        fz4Var6 = fz4Var9;
                        fz4Var7 = fz4Var3;
                        fz4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + fz4Var5 + ", rLast: " + fz4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = fz4Var3.c(0);
            if (c2 != 0) {
                int b2 = ez4Var.b(c2);
                fz4[] fz4VarArr = {fz4Var3.f(b2), fz4Var6.f(b2)};
                fz4 fz4Var10 = fz4VarArr[0];
                fz4 fz4Var11 = fz4VarArr[1];
                int d2 = fz4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{fz4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < ez4Var.e && i11 < d2; i12++) {
                        if (fz4Var10.b(i12) == 0) {
                            iArr6[i11] = ez4Var.b(i12);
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
                    int b3 = ez4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = ez4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = ez4Var.c(i14, i2);
                        }
                    }
                    int c4 = ez4Var.c(fz4Var11.b(b3), ez4Var.b(i14));
                    iArr7[i13] = c4;
                    if (ez4Var.g) {
                        iArr7[i13] = ez4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - ez4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        ld8.h();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        ld8.h();
        return 0;
    }

    @Override
    public final void f(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
        el6 el6Var = utd.i;
        el6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        utd utdVar = (utd) this.b;
        byte b = utdVar.e;
        if (b == 0) {
            el6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (utdVar.h == null) {
            el6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            el6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), utdVar.h);
            Iterator it = new HashSet(utdVar.b).iterator();
            while (it.hasNext()) {
                s2f s2fVar = (s2f) it.next();
                byte b2 = utdVar.e;
                switch (s2fVar.a) {
                    case 0:
                        y7f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        y7f y7fVar = (y7f) s2fVar.b;
                        y7fVar.c();
                        rjf b3 = y7fVar.c.b(y7fVar.g);
                        fjf m = gjf.m(b3.d());
                        m.c();
                        gjf.v((gjf) m.b, b2);
                        b3.e((gjf) m.a());
                        y7fVar.a.a((tjf) b3.a(), 231);
                        y7fVar.i = false;
                        y7fVar.g = null;
                        break;
                }
            }
        }
        if (utdVar.e == 2) {
            return;
        }
        utdVar.c();
    }

    @Override
    public final java.lang.Object g(defpackage.lq4 r5, defpackage.qz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c09.g(lq4, qz2):java.lang.Object");
    }

    @Override
    public final Object mo22get() {
        return new xia((hja) ((b69) this.b).mo22get());
    }

    @Override
    public final CharSequence getContentDescription() {
        wmc wmcVar;
        uwa uwaVar = (uwa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(uwaVar.s)) {
                sb.append(uwaVar.s);
            }
            twa twaVar = uwaVar.r;
            if (twaVar != null && (wmcVar = twaVar.e) != null) {
                CharSequence charSequence = (CharSequence) wmcVar.f(0, Integer.valueOf(uwaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) uwaVar.r.e.f(-1, Integer.valueOf(uwaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) uwaVar.r.e.f(1, Integer.valueOf(uwaVar.r.a()));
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
            return uwaVar.s;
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
        ((htc) this.b).q();
    }

    @Override
    public final boolean i0() {
        return true;
    }

    @Override
    public final void j(dia diaVar) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void k(boolean z, float f) {
        int[] iArr;
        int round;
        uwa uwaVar = (uwa) this.b;
        twa twaVar = uwaVar.r;
        if (twaVar != null && uwaVar.n != null) {
            if (twaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), uwaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), uwaVar.r.c.length - 1, 0);
                int[] iArr2 = uwaVar.r.c;
                round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * uwaVar.r.d) / uwaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((uwaVar.r.a() - uwaVar.r.b()) * f) + twaVar.b());
            }
            int i = uwaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = uwaVar.f;
            if (i2 != round) {
                if (uwaVar.c(i2) != uwaVar.c(round)) {
                    bm.Z3(uwaVar.e);
                }
                uwaVar.f = round;
                uwaVar.e(round, true);
                cnc cncVar = uwaVar.n;
                if (cncVar != null) {
                    cncVar.a(Integer.valueOf(uwaVar.f));
                }
            }
        }
    }

    @Override
    public final void l(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void m0() {
        dt9 dt9Var = (dt9) this.b;
        dt9Var.m0(dt9Var.d0);
    }

    @Override
    public final void m1() {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null) {
            mr9 mr9Var = hr9Var.a;
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.g();
            }
            mr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n2() {
        hr9 hr9Var = ((uo9) this.b).T;
        if (hr9Var != null) {
            hr9Var.a.d4();
        }
    }

    @Override
    public final void o(float f, float f2) {
        dt9 dt9Var = (dt9) this.b;
        ct9 j0 = dt9Var.j0(f, f2);
        ct9 ct9Var = dt9Var.d0;
        if (j0 != ct9Var) {
            ct9Var = null;
        }
        dt9Var.m0(ct9Var);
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
        jc1Var.resumeWith(new dn9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((a1c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a1c a1cVar = (a1c) this.b;
        Scroller scroller = a1cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            a1cVar.c.fling((int) a1cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) a1cVar.Y1, 0, Integer.MAX_VALUE);
            a1cVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c09.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a1c a1cVar = (a1c) this.b;
        Scroller scroller = a1cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        a1cVar.Z1 = Utilities.i(a1cVar.Z1 + f, a1cVar.Y1, 0.0f);
        a1cVar.Y0();
        a1cVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void p() {
        uo9 uo9Var = (uo9) this.b;
        hr9 hr9Var = uo9Var.T;
        if (hr9Var != null) {
            hr9Var.a.a4(uo9Var.a);
        }
    }

    @Override
    public final int p0() {
        twa twaVar = ((uwa) this.b).r;
        if (twaVar == null) {
            return 0;
        }
        int[] iArr = twaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * twaVar.d;
        }
        return twaVar.a() - twaVar.b();
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 1:
                j29 j29Var = ((m29) this.b).h.H0;
                if (j29Var != null) {
                    j29Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void r(dia diaVar) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void r0() {
        dt9 dt9Var = (dt9) this.b;
        dt9Var.m0(null);
        dt9Var.d0 = null;
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        w3c w3cVar = (w3c) this.b;
        xw5 g = rddVar.a.g(519);
        w3cVar.n = g;
        w3cVar.c.setPadding(g.a, g.b, g.c, g.d);
        w3cVar.b.requestLayout();
        return rdd.b;
    }

    @Override
    public final boolean s(int i) {
        zsc zscVar = ((htc) this.b).M;
        if (zscVar == null) {
            return false;
        }
        return zscVar.c(i);
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        gb9 y;
        switch (this.a) {
            case 1:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
                    y.J(0, false, false);
                    bm.f3(new i05(y, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(dia diaVar, boolean z) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void w(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void y(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void z(ArrayList arrayList) {
        zsc zscVar = ((htc) this.b).M;
        if (zscVar == null) {
            return;
        }
        zscVar.a(arrayList);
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

    public c09(nx8 nx8Var) {
        this.a = (byte) 3;
        this.b = (avd) nx8Var.b;
    }

    public c09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public c09(byte b) {
        this.a = b;
    }

    public c09(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
