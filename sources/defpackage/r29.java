package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class r29 implements y0d, zt8, xz5, uv9, qn2, gv4, md9, cga, OnCompleteListener, m45, a78, qn8, iq9, jtd, OnFailureListener {
    public final byte a;
    public Object b;

    public r29(Context context) {
        boolean isEmpty;
        this.a = (byte) 18;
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
                        c();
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
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    public final void B(int i, int i2) {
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
            vo9 X2 = RecyclerView.X(recyclerView.e.W(i11));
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
            vo9 vo9Var = (vo9) arrayList.get(i12);
            if (vo9Var != null && (i8 = vo9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    vo9Var.n(i2 - i, false);
                } else {
                    vo9Var.n(i10, false);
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
    public final f5c D0() {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var == null) {
            return null;
        }
        return vy9Var.a.getTextSelectionHelper();
    }

    public final void E(ye4 ye4Var, ve4 ve4Var) {
        int b;
        qmc qmcVar = (qmc) this.b;
        qmcVar.c();
        il6 il6Var = qmcVar.f;
        l8a l8aVar = new l8a(this, ye4Var, ve4Var);
        int i = -1;
        il6Var.e(-1, l8aVar);
        if (qmcVar.a()) {
            ?? obj = new Object();
            if (Looper.myLooper() == qmcVar.k) {
                ug3 ug3Var = qmcVar.o;
                if (ug3Var == 0) {
                    b = 0;
                } else {
                    b = ug3Var.b(obj);
                }
                if (b == 2) {
                    i = obj.a;
                }
                if (qmcVar.s == null) {
                    qmcVar.d();
                }
                s14 s14Var = qmcVar.s;
                s14Var.getClass();
                s14Var.f(i, ve4Var, ye4Var);
            } else {
                qac.g("Transformer is accessed on the wrong thread.");
                return;
            }
        }
        qmcVar.o = null;
    }

    public final void F(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        rg9 rg9Var = ((ng9) this.b).e;
        if (rg9Var != null && rg9Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (rg9Var.c.d && i == 2) {
                b = 1;
            }
            rg9Var.d = b;
            SharedPreferences.Editor edit = rg9Var.f().edit();
            if (rg9Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = rg9Var.d;
            if (b2 == 0) {
                if (rg9Var.n != 0) {
                    ConnectionsManager.getInstance(rg9Var.a).cancelRequest(rg9Var.n, true);
                    rg9Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = rg9Var.c()) != null) {
                rg9Var.f = c;
                rg9Var.b.setFreeLink(rg9Var.d(c));
            }
            if (rg9Var.d != 1) {
                z2 = false;
            }
            rg9Var.n(false, z2);
        }
    }

    @Override
    public final TextureView J() {
        return null;
    }

    @Override
    public final void L() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((pq2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void M0(CharSequence charSequence) {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null && charSequence != null && charSequence.length() > 0) {
            vy9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void O(Bundle bundle) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            xudVar.m = tx2.f;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void P() {
        q0a q0aVar = (q0a) this.b;
        q0aVar.m0(q0aVar.g0);
    }

    @Override
    public final void U() {
        q0a q0aVar = (q0a) this.b;
        q0aVar.m0(null);
        q0aVar.g0 = null;
    }

    @Override
    public final e5c V0() {
        return (jw9) this.b;
    }

    @Override
    public final void Y(qh7 qh7Var) {
        i99 i99Var = ((ProfileActivity) this.b).q0;
        if (i99Var != null && i99Var.a) {
            i99Var.O.f(true, 0.0f);
            i99Var.invalidate();
        }
    }

    @Override
    public final mn0 Z0() {
        return ((jw9) this.b).a;
    }

    @Override
    public final void a(pw9 pw9Var) {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null) {
            az9 az9Var = vy9Var.a;
            az9Var.r4(pw9Var);
            az9Var.s3.B(pw9Var, true);
        }
    }

    @Override
    public final boolean a1() {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null && vy9Var.a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                jud judVar = (jud) ((zsd) obj).k();
                Parcel c = judVar.c();
                ptd.b(c, (ysd) this.b);
                try {
                    judVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            default:
                cqe cqeVar = new cqe((TaskCompletionSource) obj2, (byte) 0);
                t3g t3gVar = (t3g) ((tyf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(t3gVar.b);
                int i = v7e.a;
                obtain.writeStrongBinder(cqeVar);
                obtain.writeInt(1);
                ((oe9) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    t3gVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    public final int b(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        h45 h45Var = (h45) this.b;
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
                int i8 = h45Var.a[(h45Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            h45 h45Var2 = h45.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = h45Var.c(i8, i3) ^ iArr2[i10];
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
            i45 i45Var = new i45(h45Var, iArr5);
            i45 a = h45Var.a(i, 1);
            i45 i45Var2 = h45Var.c;
            if (a.d() >= i45Var.d()) {
                a = i45Var;
                i45Var = a;
            }
            i45 i45Var3 = h45Var.d;
            i45 i45Var4 = a;
            i45 i45Var5 = i45Var;
            i45 i45Var6 = i45Var4;
            i45 i45Var7 = i45Var2;
            while ((i45Var6.d() << 1) >= i) {
                if (!i45Var6.e()) {
                    int b = h45Var.b(i45Var6.c(i45Var6.d()));
                    i45 i45Var8 = i45Var2;
                    while (i45Var5.d() >= i45Var6.d() && !i45Var5.e()) {
                        int d = i45Var5.d() - i45Var6.d();
                        int c = h45Var.c(i45Var5.c(i45Var5.d()), b);
                        i45Var8 = i45Var8.a(h45Var.a(d, c));
                        i45Var5 = i45Var5.a(i45Var6.h(d, c));
                    }
                    i45 a2 = i45Var8.g(i45Var3).a(i45Var7);
                    if (i45Var5.d() < i45Var6.d()) {
                        i45 i45Var9 = i45Var5;
                        i45Var5 = i45Var6;
                        i45Var6 = i45Var9;
                        i45Var7 = i45Var3;
                        i45Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + i45Var5 + ", rLast: " + i45Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = i45Var3.c(0);
            if (c2 != 0) {
                int b2 = h45Var.b(c2);
                i45[] i45VarArr = {i45Var3.f(b2), i45Var6.f(b2)};
                i45 i45Var10 = i45VarArr[0];
                i45 i45Var11 = i45VarArr[1];
                int d2 = i45Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{i45Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < h45Var.e && i11 < d2; i12++) {
                        if (i45Var10.b(i12) == 0) {
                            iArr6[i11] = h45Var.b(i12);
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
                    int b3 = h45Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = h45Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = h45Var.c(i14, i2);
                        }
                    }
                    int c4 = h45Var.c(i45Var11.b(b3), h45Var.b(i14));
                    iArr7[i13] = c4;
                    if (h45Var.g) {
                        iArr7[i13] = h45Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - h45Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        qe8.d();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        qe8.d();
        return 0;
    }

    public final synchronized void c() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void c2() {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null) {
            vy9Var.a.f4();
        }
    }

    @Override
    public final java.lang.Object e(defpackage.hv4 r5, defpackage.v13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r29.e(hv4, v13):java.lang.Object");
    }

    @Override
    public final int e0() {
        n5b n5bVar = ((o5b) this.b).r;
        if (n5bVar == null) {
            return 0;
        }
        int[] iArr = n5bVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * n5bVar.d;
        }
        return n5bVar.a() - n5bVar.b();
    }

    @Override
    public final void f(tx2 tx2Var) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            xudVar.m = tx2Var;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean f0(float f, float f2) {
        q0a q0aVar = (q0a) this.b;
        p0a j0 = q0aVar.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        q0aVar.g0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object mo24get() {
        return new lra((vra) ((md9) this.b).mo24get());
    }

    @Override
    public final CharSequence getContentDescription() {
        wwc wwcVar;
        o5b o5bVar = (o5b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(o5bVar.s)) {
                sb.append(o5bVar.s);
            }
            n5b n5bVar = o5bVar.r;
            if (n5bVar != null && (wwcVar = n5bVar.e) != null) {
                CharSequence charSequence = (CharSequence) wwcVar.i(0, Integer.valueOf(o5bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) o5bVar.r.e.i(-1, Integer.valueOf(o5bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) o5bVar.r.e.i(1, Integer.valueOf(o5bVar.r.a()));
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
            rk4.g(th, true);
            return o5bVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        q0a q0aVar = (q0a) this.b;
        if (q0aVar.g0 != null) {
            p0a j0 = q0aVar.j0(f, f2);
            p0a p0aVar = q0aVar.g0;
            if (j0 == p0aVar) {
                s1a s1aVar = q0aVar.a;
                wf2 wf2Var = s1aVar.F;
                if (wf2Var != null) {
                    wf2Var.i0(s1aVar.E, p0aVar.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void j(int i) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            if (xudVar.n) {
                xudVar.n = false;
                xudVar.b.j(i);
                xudVar.m = null;
                xudVar.l = null;
            } else {
                xudVar.n = true;
                xudVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void j1(int i, int i2) {
        ox9 ox9Var;
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null && (ox9Var = vy9Var.a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        pq2 pq2Var = (pq2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                dpa dpaVar = (dpa) arrayList.get(0);
                if (dpaVar.c != null) {
                    File B = mk4.B(4);
                    pq2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = sz5.H(dpaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) pq2Var.f));
                    ((jid) pq2Var.e).b((File) pq2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void m(float f, float f2) {
        q0a q0aVar = (q0a) this.b;
        p0a j0 = q0aVar.j0(f, f2);
        p0a p0aVar = q0aVar.g0;
        if (j0 != p0aVar) {
            p0aVar = null;
        }
        q0aVar.m0(p0aVar);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        o5b o5bVar = (o5b) this.b;
        n5b n5bVar = o5bVar.r;
        if (n5bVar != null && o5bVar.n != null) {
            if (n5bVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), o5bVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), o5bVar.r.c.length - 1, 0);
                int[] iArr2 = o5bVar.r.c;
                round = Math.round(cn.Y1(Math.round(((float) (length - Math.floor(length))) * o5bVar.r.d) / o5bVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((o5bVar.r.a() - o5bVar.r.b()) * f) + n5bVar.b());
            }
            int i = o5bVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = o5bVar.f;
            if (i2 != round) {
                if (o5bVar.c(i2) != o5bVar.c(round)) {
                    cn.b4(o5bVar.e);
                }
                o5bVar.f = round;
                o5bVar.e(round, true);
                cxc cxcVar = o5bVar.n;
                if (cxcVar != null) {
                    cxcVar.a(Integer.valueOf(o5bVar.f));
                }
            }
        }
    }

    @Override
    public final void onComplete(Task task) {
        xd1 xd1Var = (xd1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                xd1Var.m(null);
                return;
            } else {
                xd1Var.resumeWith(task.getResult());
                return;
            }
        }
        xd1Var.resumeWith(new tu9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((y9c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final void onFailure(Exception exc) {
        g5e g5eVar = (g5e) this.b;
        g5eVar.getClass();
        pr6 pr6Var = g5e.i;
        Log.w(pr6Var.a, pr6Var.d("Fail to store SessionState", new Object[0]), exc);
        g5eVar.b(100);
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        y9c y9cVar = (y9c) this.b;
        Scroller scroller = y9cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            y9cVar.c.fling((int) y9cVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) y9cVar.b2, 0, Integer.MAX_VALUE);
            y9cVar.C0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        y9c y9cVar = (y9c) this.b;
        Scroller scroller = y9cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        y9cVar.c2 = Utilities.i(y9cVar.c2 + f, y9cVar.b2, 0.0f);
        y9cVar.f1();
        y9cVar.C0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        s29 s29Var = (s29) this.b;
        a1d a1dVar = s29Var.y;
        if (a1dVar == null) {
            return;
        }
        boolean c0 = a1dVar.c0();
        q29 q29Var = s29Var.Q;
        if (c0) {
            cn.g3(q29Var);
        } else {
            cn.r(q29Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        r6a r6aVar = ((s29) this.b).x;
        if (r6aVar != null) {
            float f2 = i / i2;
            if (Math.abs(r6aVar.D0 - f2) >= 1.0E-4f) {
                r6aVar.D0 = f2;
                r6aVar.requestLayout();
            }
        }
    }

    @Override
    public final void p() {
        jw9 jw9Var = (jw9) this.b;
        vy9 vy9Var = jw9Var.W;
        if (vy9Var != null) {
            vy9Var.a.c4(jw9Var.a);
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 2:
                m99 m99Var = ((p99) this.b).h.K0;
                if (m99Var != null) {
                    m99Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vi9 x;
        switch (this.a) {
            case 2:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
                    x.J(0, false, false);
                    cn.g3(new l55(x, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(qh7 qh7Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.P0(true);
        g69 g69Var = profileActivity.R;
        if (g69Var != null && g69Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(mr2.f(0.1f, profileActivity.l2(profileActivity.h5.f), d7c.u0(d7c.U6, profileActivity.D0)));
    }

    public final void u(ka kaVar) {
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
    public final void v(float f, float f2) {
        s1a s1aVar;
        wf2 wf2Var;
        q0a q0aVar = (q0a) this.b;
        p0a p0aVar = q0aVar.g0;
        if (p0aVar != null && (wf2Var = (s1aVar = q0aVar.a).F) != null) {
            wf2Var.H0(s1aVar.E, p0aVar.c);
        }
    }

    public final g3d x(Class cls) {
        String str;
        String a;
        ym2 a2 = ip9.a(cls);
        xg8 xg8Var = (xg8) this.b;
        Map map = ym2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = pje.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = pje.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return xg8Var.O(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        to6.k("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    public final void y(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < X; i6++) {
            View W = recyclerView.e.W(i6);
            vo9 X2 = RecyclerView.X(W);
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
                ((ho9) W.getLayoutParams()).c = true;
            }
        }
        cm2 cm2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) cm2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            vo9 vo9Var = (vo9) arrayList2.get(size);
            if (vo9Var != null && (i3 = vo9Var.c) >= i && i3 < i5) {
                vo9Var.a(2);
                cm2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override
    public final void y1() {
        vy9 vy9Var = ((jw9) this.b).W;
        if (vy9Var != null) {
            az9 az9Var = vy9Var.a;
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.g();
            }
            az9Var.s3.onContentChanged();
        }
    }

    public final void z(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        for (int i3 = 0; i3 < X; i3++) {
            vo9 X2 = RecyclerView.X(recyclerView.e.W(i3));
            if (X2 != null && !X2.r() && X2.c >= i) {
                X2.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            vo9 vo9Var = (vo9) arrayList.get(i4);
            if (vo9Var != null && vo9Var.c >= i) {
                vo9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        adc adcVar = (adc) this.b;
        x26 g = ipdVar.a.g(519);
        adcVar.n = g;
        adcVar.c.setPadding(g.a, g.b, g.c, g.d);
        adcVar.b.requestLayout();
        return ipd.b;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void w() {
    }

    private final void C(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private final void i(int i, Drawable drawable) {
    }

    private final void o(int i, Drawable drawable) {
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final void r0(View view, float f, float f2) {
    }

    public r29(fj4 fj4Var, oe9 oe9Var) {
        this.a = (byte) 28;
        this.b = oe9Var;
    }

    public r29(ef9 ef9Var) {
        this.a = (byte) 4;
        this.b = (m6e) ef9Var.b;
    }

    public r29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public r29(l3d l3dVar, j3d j3dVar) {
        this(l3dVar, j3dVar, b73.b);
        this.a = (byte) 23;
        l3dVar.getClass();
    }

    public r29(byte b) {
        this.a = b;
    }

    public r29(l3d l3dVar, j3d j3dVar, d73 d73Var) {
        this.a = (byte) 23;
        l3dVar.getClass();
        j3dVar.getClass();
        d73Var.getClass();
        this.b = new xg8(l3dVar, j3dVar, d73Var);
    }

    public r29(fy4 fy4Var) {
        this(fy4Var.f(), fy4Var.c(), fy4Var.d());
        this.a = (byte) 23;
        fy4Var.getClass();
    }

    public r29(ArrayList arrayList) {
        this.a = (byte) 16;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void g(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
