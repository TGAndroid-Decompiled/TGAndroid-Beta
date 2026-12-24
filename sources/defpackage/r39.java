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
public final class r39 implements k2d, zu8, b06, uw9, sn2, iv4, le9, cha, OnCompleteListener, o45, x78, qo8, ir9, sud, OnFailureListener {
    public final byte a;
    public Object b;

    public r39(Context context) {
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

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        kec kecVar = (kec) this.b;
        b36 g = rqdVar.a.g(519);
        kecVar.n = g;
        kecVar.c.setPadding(g.a, g.b, g.c, g.d);
        kecVar.b.requestLayout();
        return rqd.b;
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
            vp9 X2 = RecyclerView.X(recyclerView.e.W(i11));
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
            vp9 vp9Var = (vp9) arrayList.get(i12);
            if (vp9Var != null && (i8 = vp9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    vp9Var.n(i2 - i, false);
                } else {
                    vp9Var.n(i10, false);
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

    public final void E(af4 af4Var, xe4 xe4Var) {
        int b;
        ync yncVar = (ync) this.b;
        yncVar.c();
        kl6 kl6Var = yncVar.f;
        l9a l9aVar = new l9a(this, af4Var, xe4Var);
        int i = -1;
        kl6Var.e(-1, l9aVar);
        if (yncVar.a()) {
            ?? obj = new Object();
            if (Looper.myLooper() == yncVar.k) {
                wg3 wg3Var = yncVar.o;
                if (wg3Var == 0) {
                    b = 0;
                } else {
                    b = wg3Var.b(obj);
                }
                if (b == 2) {
                    i = obj.a;
                }
                if (yncVar.s == null) {
                    yncVar.d();
                }
                u14 u14Var = yncVar.s;
                u14Var.getClass();
                u14Var.f(i, xe4Var, af4Var);
            } else {
                w5c.h("Transformer is accessed on the wrong thread.");
                return;
            }
        }
        yncVar.o = null;
    }

    @Override
    public final m6c E0() {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var == null) {
            return null;
        }
        return wz9Var.a.getTextSelectionHelper();
    }

    public final void F(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        qh9 qh9Var = ((mh9) this.b).e;
        if (qh9Var != null && qh9Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (qh9Var.c.d && i == 2) {
                b = 1;
            }
            qh9Var.d = b;
            SharedPreferences.Editor edit = qh9Var.f().edit();
            if (qh9Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = qh9Var.d;
            if (b2 == 0) {
                if (qh9Var.n != 0) {
                    ConnectionsManager.getInstance(qh9Var.a).cancelRequest(qh9Var.n, true);
                    qh9Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = qh9Var.c()) != null) {
                qh9Var.f = c;
                qh9Var.b.setFreeLink(qh9Var.d(c));
            }
            if (qh9Var.d != 1) {
                z2 = false;
            }
            qh9Var.n(false, z2);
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
            ((Activity) ((rq2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void N0(CharSequence charSequence) {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null && charSequence != null && charSequence.length() > 0) {
            wz9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final void O(Bundle bundle) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            gwdVar.m = vx2.f;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void P() {
        r1a r1aVar = (r1a) this.b;
        r1aVar.m0(r1aVar.g0);
    }

    @Override
    public final void U() {
        r1a r1aVar = (r1a) this.b;
        r1aVar.m0(null);
        r1aVar.g0 = null;
    }

    @Override
    public final l6c W0() {
        return (jx9) this.b;
    }

    @Override
    public final void Z(fi7 fi7Var) {
        ha9 ha9Var = ((ProfileActivity) this.b).q0;
        if (ha9Var != null && ha9Var.a) {
            ha9Var.O.f(true, 0.0f);
            ha9Var.invalidate();
        }
    }

    @Override
    public final void a(px9 px9Var) {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null) {
            b0a b0aVar = wz9Var.a;
            b0aVar.q4(px9Var);
            b0aVar.s3.B(px9Var, true);
        }
    }

    @Override
    public final nn0 a1() {
        return ((jx9) this.b).a;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                svd svdVar = (svd) ((iud) obj).k();
                Parcel c = svdVar.c();
                yud.b(c, (hud) this.b);
                try {
                    svdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            default:
                lre lreVar = new lre((TaskCompletionSource) obj2, (byte) 0);
                c5g c5gVar = (c5g) ((c0g) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(c5gVar.b);
                int i = e9e.a;
                obtain.writeStrongBinder(lreVar);
                obtain.writeInt(1);
                ((nf9) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    c5gVar.a.transact(1, obtain, obtain2, 0);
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
        j45 j45Var = (j45) this.b;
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
                int i8 = j45Var.a[(j45Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            j45 j45Var2 = j45.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = j45Var.c(i8, i3) ^ iArr2[i10];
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
            k45 k45Var = new k45(j45Var, iArr5);
            k45 a = j45Var.a(i, 1);
            k45 k45Var2 = j45Var.c;
            if (a.d() >= k45Var.d()) {
                a = k45Var;
                k45Var = a;
            }
            k45 k45Var3 = j45Var.d;
            k45 k45Var4 = a;
            k45 k45Var5 = k45Var;
            k45 k45Var6 = k45Var4;
            k45 k45Var7 = k45Var2;
            while ((k45Var6.d() << 1) >= i) {
                if (!k45Var6.e()) {
                    int b = j45Var.b(k45Var6.c(k45Var6.d()));
                    k45 k45Var8 = k45Var2;
                    while (k45Var5.d() >= k45Var6.d() && !k45Var5.e()) {
                        int d = k45Var5.d() - k45Var6.d();
                        int c = j45Var.c(k45Var5.c(k45Var5.d()), b);
                        k45Var8 = k45Var8.a(j45Var.a(d, c));
                        k45Var5 = k45Var5.a(k45Var6.h(d, c));
                    }
                    k45 a2 = k45Var8.g(k45Var3).a(k45Var7);
                    if (k45Var5.d() < k45Var6.d()) {
                        k45 k45Var9 = k45Var5;
                        k45Var5 = k45Var6;
                        k45Var6 = k45Var9;
                        k45Var7 = k45Var3;
                        k45Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + k45Var5 + ", rLast: " + k45Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = k45Var3.c(0);
            if (c2 != 0) {
                int b2 = j45Var.b(c2);
                k45[] k45VarArr = {k45Var3.f(b2), k45Var6.f(b2)};
                k45 k45Var10 = k45VarArr[0];
                k45 k45Var11 = k45VarArr[1];
                int d2 = k45Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{k45Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < j45Var.e && i11 < d2; i12++) {
                        if (k45Var10.b(i12) == 0) {
                            iArr6[i11] = j45Var.b(i12);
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
                    int b3 = j45Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = j45Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = j45Var.c(i14, i2);
                        }
                    }
                    int c4 = j45Var.c(k45Var11.b(b3), j45Var.b(i14));
                    iArr7[i13] = c4;
                    if (j45Var.g) {
                        iArr7[i13] = j45Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - j45Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        qf8.d();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        qf8.d();
        return 0;
    }

    @Override
    public final boolean b1() {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null && wz9Var.a.d5()) {
            return true;
        }
        return false;
    }

    public final synchronized void c() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void c2() {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null) {
            wz9Var.a.e4();
        }
    }

    @Override
    public final java.lang.Object e(defpackage.jv4 r5, defpackage.x13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r39.e(jv4, x13):java.lang.Object");
    }

    @Override
    public final boolean e0(float f, float f2) {
        r1a r1aVar = (r1a) this.b;
        q1a j0 = r1aVar.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        r1aVar.g0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(vx2 vx2Var) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            gwdVar.m = vx2Var;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int f0() {
        m6b m6bVar = ((n6b) this.b).r;
        if (m6bVar == null) {
            return 0;
        }
        int[] iArr = m6bVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * m6bVar.d;
        }
        return m6bVar.a() - m6bVar.b();
    }

    @Override
    public final Object mo24get() {
        return new lsa((vsa) ((le9) this.b).mo24get());
    }

    @Override
    public final CharSequence getContentDescription() {
        eyc eycVar;
        n6b n6bVar = (n6b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(n6bVar.s)) {
                sb.append(n6bVar.s);
            }
            m6b m6bVar = n6bVar.r;
            if (m6bVar != null && (eycVar = m6bVar.e) != null) {
                CharSequence charSequence = (CharSequence) eycVar.i(0, Integer.valueOf(n6bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) n6bVar.r.e.i(-1, Integer.valueOf(n6bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) n6bVar.r.e.i(1, Integer.valueOf(n6bVar.r.a()));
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
            tk4.g(th, true);
            return n6bVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        r1a r1aVar = (r1a) this.b;
        if (r1aVar.g0 != null) {
            q1a j0 = r1aVar.j0(f, f2);
            q1a q1aVar = r1aVar.g0;
            if (j0 == q1aVar) {
                t2a t2aVar = r1aVar.a;
                xf2 xf2Var = t2aVar.F;
                if (xf2Var != null) {
                    xf2Var.j0(t2aVar.E, q1aVar.c);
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
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            if (gwdVar.n) {
                gwdVar.n = false;
                gwdVar.b.j(i);
                gwdVar.m = null;
                gwdVar.l = null;
            } else {
                gwdVar.n = true;
                gwdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        rq2 rq2Var = (rq2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                dqa dqaVar = (dqa) arrayList.get(0);
                if (dqaVar.c != null) {
                    File B = ok4.B(4);
                    rq2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = wz5.H(dqaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) rq2Var.f));
                    ((sjd) rq2Var.e).b((File) rq2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final void k1(int i, int i2) {
        py9 py9Var;
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null && (py9Var = wz9Var.a.U3) != null) {
            py9Var.f(i, i2);
        }
    }

    @Override
    public final void m(float f, float f2) {
        r1a r1aVar = (r1a) this.b;
        q1a j0 = r1aVar.j0(f, f2);
        q1a q1aVar = r1aVar.g0;
        if (j0 != q1aVar) {
            q1aVar = null;
        }
        r1aVar.m0(q1aVar);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        n6b n6bVar = (n6b) this.b;
        m6b m6bVar = n6bVar.r;
        if (m6bVar != null && n6bVar.n != null) {
            if (m6bVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), n6bVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), n6bVar.r.c.length - 1, 0);
                int[] iArr2 = n6bVar.r.c;
                round = Math.round(cn.Y1(Math.round(((float) (length - Math.floor(length))) * n6bVar.r.d) / n6bVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((n6bVar.r.a() - n6bVar.r.b()) * f) + m6bVar.b());
            }
            int i = n6bVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = n6bVar.f;
            if (i2 != round) {
                if (n6bVar.c(i2) != n6bVar.c(round)) {
                    cn.b4(n6bVar.e);
                }
                n6bVar.f = round;
                n6bVar.e(round, true);
                kyc kycVar = n6bVar.n;
                if (kycVar != null) {
                    kycVar.a(Integer.valueOf(n6bVar.f));
                }
            }
        }
    }

    @Override
    public final void onComplete(Task task) {
        zd1 zd1Var = (zd1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                zd1Var.m(null);
                return;
            } else {
                zd1Var.resumeWith(task.getResult());
                return;
            }
        }
        zd1Var.resumeWith(new tv9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((hbc) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final void onFailure(Exception exc) {
        p6e p6eVar = (p6e) this.b;
        p6eVar.getClass();
        sr6 sr6Var = p6e.i;
        Log.w(sr6Var.a, sr6Var.d("Fail to store SessionState", new Object[0]), exc);
        p6eVar.b(100);
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hbc hbcVar = (hbc) this.b;
        Scroller scroller = hbcVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            hbcVar.c.fling((int) hbcVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) hbcVar.b2, 0, Integer.MAX_VALUE);
            hbcVar.C0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hbc hbcVar = (hbc) this.b;
        Scroller scroller = hbcVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        hbcVar.c2 = Utilities.i(hbcVar.c2 + f, hbcVar.b2, 0.0f);
        hbcVar.f1();
        hbcVar.C0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        s39 s39Var = (s39) this.b;
        m2d m2dVar = s39Var.y;
        if (m2dVar == null) {
            return;
        }
        boolean c0 = m2dVar.c0();
        q39 q39Var = s39Var.Q;
        if (c0) {
            cn.g3(q39Var);
        } else {
            cn.r(q39Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        r7a r7aVar = ((s39) this.b).x;
        if (r7aVar != null) {
            float f2 = i / i2;
            if (Math.abs(r7aVar.D0 - f2) >= 1.0E-4f) {
                r7aVar.D0 = f2;
                r7aVar.requestLayout();
            }
        }
    }

    @Override
    public final void p() {
        jx9 jx9Var = (jx9) this.b;
        wz9 wz9Var = jx9Var.W;
        if (wz9Var != null) {
            wz9Var.a.b4(jx9Var.a);
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 2:
                la9 la9Var = ((oa9) this.b).h.K0;
                if (la9Var != null) {
                    la9Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vj9 x;
        switch (this.a) {
            case 2:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
                    x.J(0, false, false);
                    cn.g3(new n55(x, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(fi7 fi7Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.P0(true);
        f79 f79Var = profileActivity.R;
        if (f79Var != null && f79Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(or2.f(0.1f, profileActivity.l2(profileActivity.h5.f), l8c.u0(l8c.U6, profileActivity.D0)));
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
        t2a t2aVar;
        xf2 xf2Var;
        r1a r1aVar = (r1a) this.b;
        q1a q1aVar = r1aVar.g0;
        if (q1aVar != null && (xf2Var = (t2aVar = r1aVar.a).F) != null) {
            xf2Var.I0(t2aVar.E, q1aVar.c);
        }
    }

    public final r4d x(Class cls) {
        String str;
        String a;
        an2 a2 = iq9.a(cls);
        xh8 xh8Var = (xh8) this.b;
        Map map = an2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = uke.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = uke.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return xh8Var.O(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        wo6.j("Local and anonymous classes can not be ViewModels");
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
            vp9 X2 = RecyclerView.X(W);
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
                ((hp9) W.getLayoutParams()).c = true;
            }
        }
        em2 em2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) em2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            vp9 vp9Var = (vp9) arrayList2.get(size);
            if (vp9Var != null && (i3 = vp9Var.c) >= i && i3 < i5) {
                vp9Var.a(2);
                em2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    public final void z(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        for (int i3 = 0; i3 < X; i3++) {
            vp9 X2 = RecyclerView.X(recyclerView.e.W(i3));
            if (X2 != null && !X2.r() && X2.c >= i) {
                X2.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            vp9 vp9Var = (vp9) arrayList.get(i4);
            if (vp9Var != null && vp9Var.c >= i) {
                vp9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final void z1() {
        wz9 wz9Var = ((jx9) this.b).W;
        if (wz9Var != null) {
            b0a b0aVar = wz9Var.a;
            py9 py9Var = b0aVar.U3;
            if (py9Var != null) {
                py9Var.g();
            }
            b0aVar.s3.onContentChanged();
        }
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
    public final void onError(m2d m2dVar, Exception exc) {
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

    public r39(hj4 hj4Var, nf9 nf9Var) {
        this.a = (byte) 28;
        this.b = nf9Var;
    }

    public r39(eg9 eg9Var) {
        this.a = (byte) 4;
        this.b = (v7e) eg9Var.b;
    }

    public r39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public r39(w4d w4dVar, u4d u4dVar) {
        this(w4dVar, u4dVar, d73.b);
        this.a = (byte) 23;
        w4dVar.getClass();
    }

    public r39(byte b) {
        this.a = b;
    }

    public r39(w4d w4dVar, u4d u4dVar, f73 f73Var) {
        this.a = (byte) 23;
        w4dVar.getClass();
        u4dVar.getClass();
        f73Var.getClass();
        this.b = new xh8(w4dVar, u4dVar, f73Var);
    }

    public r39(hy4 hy4Var) {
        this(hy4Var.f(), hy4Var.c(), hy4Var.d());
        this.a = (byte) 23;
        hy4Var.getClass();
    }

    public r39(ArrayList arrayList) {
        this.a = (byte) 16;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void g(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
