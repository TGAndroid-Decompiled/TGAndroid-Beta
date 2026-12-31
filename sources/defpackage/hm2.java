package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;
public final class hm2 implements w19, gn5, vf7, v19, yf9, xq2, u2a, khb {
    public static final ey6 h = new ey6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hm2(int[] iArr, int i, w38[] w38VarArr) {
        gm2 gm2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = w38VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int z = (z(Color.red(i4), 8, 5) << 10) | (z(Color.green(i4), 8, 5) << 5) | z(Color.blue(i4), 8, 5);
            iArr[i3] = z;
            iArr2[z] = iArr2[z] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(z((i6 >> 10) & 31, 5, 8), z((i6 >> 5) & 31, 5, 8), z(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                en2.j(rgb, fArr);
                if (N(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.b = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 <= i) {
            this.d = new ArrayList();
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = iArr3[i9];
                ((ArrayList) this.d).add(new y38(Color.rgb(z((i10 >> 10) & 31, 5, 8), z((i10 >> 5) & 31, 5, 8), z(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new gm2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (gm2Var = (gm2) priorityQueue.poll()) != null) {
            int i11 = gm2Var.b;
            int i12 = gm2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            hm2 hm2Var = gm2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = gm2Var.e - gm2Var.d;
                int i14 = gm2Var.g - gm2Var.f;
                int i15 = gm2Var.i - gm2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) hm2Var.b;
                int[] iArr5 = (int[]) hm2Var.c;
                x(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, gm2Var.b + 1);
                x(i2, i12, gm2Var.b, iArr4);
                int i16 = gm2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = gm2Var.b;
                    if (i18 > i19) {
                        break;
                    }
                    i17 += iArr5[iArr4[i18]];
                    if (i17 >= i16) {
                        i12 = Math.min(i19 - 1, i18);
                        break;
                    }
                    i18++;
                }
                gm2 gm2Var2 = new gm2(hm2Var, i12 + 1, gm2Var.b);
                gm2Var.b = i12;
                gm2Var.a();
                priorityQueue.offer(gm2Var2);
                priorityQueue.offer(gm2Var);
            } else {
                une.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            gm2 gm2Var3 = (gm2) it.next();
            hm2 hm2Var2 = gm2Var3.j;
            int[] iArr6 = (int[]) hm2Var2.b;
            int[] iArr7 = (int[]) hm2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = gm2Var3.a; i24 <= gm2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            y38 y38Var = new y38(Color.rgb(z(Math.round(i20 / f), 5, 8), z(Math.round(i22 / f), 5, 8), z(Math.round(i23 / f), 5, 8)), i21);
            if (!N(y38Var.b())) {
                arrayList.add(y38Var);
            }
        }
        this.d = arrayList;
    }

    public static void Q(hm2 hm2Var, cvi cviVar) {
        rui R;
        byte b = cviVar.e;
        if (b == 2 && ((rui) hm2Var.e) != null) {
            hm2Var.S();
        }
        if (b == 2) {
            R = new rui((rjh) hm2Var.b, (String) hm2Var.d);
            hm2Var.e = R;
        } else {
            R = hm2Var.R();
            hm2Var.e = R;
        }
        z6i.h(R);
        cviVar.d = R.h;
        R.b.add(cviVar);
    }

    public static Exception u(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void x(int i, int i2, int i3, int[] iArr) {
        if (i != -2) {
            if (i == -1) {
                while (i2 <= i3) {
                    int i4 = iArr[i2];
                    iArr[i2] = ((i4 & 31) << 10) | (((i4 >> 5) & 31) << 5) | ((i4 >> 10) & 31);
                    i2++;
                }
                return;
            }
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = (((i5 >> 5) & 31) << 10) | (((i5 >> 10) & 31) << 5) | (i5 & 31);
            i2++;
        }
    }

    public static int z(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    public final void A(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm2.A(int, int, android.content.Intent):void");
    }

    public final void B() {
        o2a o2aVar = (o2a) this.b;
        er2 er2Var = (er2) o2aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            er2Var.getClass();
            er2Var.t(new xfg(er2Var, (byte) 0));
            if (((qqf) er2Var.a) == null) {
                er2.s(o2aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void C() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar != null) {
            try {
                t9i t9iVar = (t9i) qqfVar.c;
                t9iVar.V(t9iVar.R(), 5);
                return;
            } catch (RemoteException e) {
                scg.j(e);
                return;
            }
        }
        while (!((LinkedList) er2Var.b).isEmpty() && ((xfg) ((LinkedList) er2Var.b).getLast()).a() >= 1) {
            ((LinkedList) er2Var.b).removeLast();
        }
    }

    public final void D() {
        if (((gf3) this.f).x) {
            ((Executor) this.b).execute(new qb3((smf) this.c, (byte) 4));
            y93.c();
            return;
        }
        ((pmf) this.d).f(new ze3((gf3) this.f, (byte) 3), true);
    }

    public final void E() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar != null) {
            try {
                t9i t9iVar = (t9i) qqfVar.c;
                t9iVar.V(t9iVar.R(), 4);
                return;
            } catch (RemoteException e) {
                scg.j(e);
                return;
            }
        }
        while (!((LinkedList) er2Var.b).isEmpty() && ((xfg) ((LinkedList) er2Var.b).getLast()).a() >= 5) {
            ((LinkedList) er2Var.b).removeLast();
        }
    }

    @Override
    public final long F(int i) {
        return ((long[]) this.c)[i];
    }

    public final void G() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        er2Var.getClass();
        er2Var.t(new xfg(er2Var, (byte) 1));
    }

    public final synchronized void H(n9f n9fVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        wr a = ((n9f) this.f).a();
        if (!Objects.equals(n9fVar.b, ((n9f) this.d).b)) {
            String n = rj7.n(n9fVar.b);
            if (n == null || rj7.i(n)) {
                z2 = true;
            }
            a7i.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(n9fVar.c, ((n9f) this.d).c)) {
            a.t(n9fVar.c);
        }
        int i = n9fVar.a;
        n9f n9fVar2 = (n9f) this.d;
        if (i != n9fVar2.a) {
            a.a = i;
        }
        int i2 = n9fVar.d;
        if (i2 != n9fVar2.d) {
            a.b = i2;
        }
        n9f e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((n9f) this.d).equals((n9f) this.f)) {
            ((zjb) this.c).f(new ly3(this, e, (byte) 15));
        }
    }

    public final void I() {
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.d;
        if (wallpapersListActivity != null) {
            Activity parentActivity = wallpapersListActivity.getParentActivity();
            if (parentActivity != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    }
                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    return;
                }
            }
            ad8 ad8Var = new ad8(2, false, false, null);
            ad8Var.I = false;
            ad8Var.b0 = new ina(this, (byte) 11);
            wallpapersListActivity.presentFragment(ad8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    public final void J(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length > 0) {
            int i = 0;
            for (int i2 = 0; i2 < Math.min(strArr2.length, 100); i2++) {
                String str2 = strArr2[i2];
                strArr2[i] = str2;
                if (strArr2[i2] == null) {
                    StringBuilder sb = new StringBuilder(59);
                    sb.append("String at ");
                    sb.append(i2);
                    sb.append(" is null and is ignored by put method.");
                    ymi.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        ymi.a(sb2.toString());
                        String str3 = strArr2[i];
                        if (str3.length() > 20000) {
                            if (Character.isHighSurrogate(str3.charAt(19999)) && Character.isLowSurrogate(str3.charAt(20000))) {
                                i3 = 19999;
                            }
                            str3 = str3.substring(0, i3);
                        }
                        strArr2[i] = str3;
                    }
                    i++;
                }
            }
            if (i > 0) {
                Object[] objArr = (String[]) Arrays.copyOfRange(strArr2, 0, i);
                if (objArr.length >= 100) {
                    ymi.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        ymi.a("String array is empty and is ignored by put method.");
    }

    public final Task K() {
        Task forException;
        int i;
        boolean v = v();
        if (v && ((hj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new yv7("Firebase-Messaging-Network-Io"));
            return ((zk4) ((al4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final hm2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hm2 hm2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            rk4 rk4Var = (rk4) hm2Var.c;
                            rk4Var.a();
                            gl4 gl4Var = rk4Var.c;
                            String str3 = gl4Var.a;
                            rk4Var.a();
                            kd9 kd9Var = new kd9(hj7.b(rk4Var), gl4Var.b, str3, str, str2);
                            fd4 fd4Var = (fd4) hm2Var.b;
                            wqe b2 = xqe.b();
                            b2.c = new sa4[]{iyg.a};
                            b2.a = new rpg(fd4Var, kd9Var, (byte) 6);
                            b2.d = (char) 39001;
                            return fd4Var.e(0, b2.a()).continueWith(executorService, new wb3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            return ((zk4) ((al4) hm2Var.d)).e().continueWithTask(executorService, new wb3(hm2Var, ((wb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final hm2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hm2 hm2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            rk4 rk4Var = (rk4) hm2Var.c;
                            rk4Var.a();
                            gl4 gl4Var = rk4Var.c;
                            String str3 = gl4Var.a;
                            rk4Var.a();
                            kd9 kd9Var = new kd9(hj7.b(rk4Var), gl4Var.b, str3, str, str2);
                            fd4 fd4Var = (fd4) hm2Var.b;
                            wqe b2 = xqe.b();
                            b2.c = new sa4[]{iyg.a};
                            b2.a = new rpg(fd4Var, kd9Var, (byte) 6);
                            b2.d = (char) 39001;
                            return fd4Var.e(0, b2.a()).continueWith(executorService, new wb3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            return ((zk4) ((al4) hm2Var.d)).e().continueWithTask(executorService, new wb3(hm2Var, ((wb0) task.getResult()).a));
                    }
                }
            });
        }
        sq sqVar = (sq) this.e;
        String b = hj7.b((rk4) sqVar.a);
        Bundle bundle = new Bundle();
        try {
            sqVar.n(b, bundle, v);
            bu9 bu9Var = (bu9) sqVar.c;
            nq3 nq3Var = nq3.d;
            eui euiVar = bu9Var.c;
            if (euiVar.b() < 12000000) {
                if (euiVar.a() != 0) {
                    Task d = bu9Var.d(bundle);
                    ?? obj = new Object();
                    obj.a = bu9Var;
                    obj.b = bundle;
                    forException = d.continueWithTask(nq3Var, obj);
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                nti t = nti.t(bu9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new joi(i, 1, bundle, (byte) 1)).continueWith(nq3Var, rhf.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new mc((byte) 1), new tk4(sqVar));
    }

    public final void L() {
        fc3 fc3Var = (fc3) this.b;
        synchronized (fc3Var) {
            fc3Var.d = true;
        }
    }

    public final Set M(Class cls) {
        return c(k59.a(cls));
    }

    public final boolean N(float[] fArr) {
        w38[] w38VarArr = (w38[]) this.e;
        if (w38VarArr != null && w38VarArr.length > 0) {
            for (w38 w38Var : w38VarArr) {
                w38Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void O(Uri uri) {
        kch kchVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            P();
        } else if (!uri.equals((Uri) this.d)) {
            P();
            this.d = uri;
            sp5 sp5Var = (sp5) this.c;
            int i2 = sp5Var.b;
            if (i2 != 0 && (i = sp5Var.c) != 0) {
                kchVar = new kch(context, i2, i, this);
                this.e = kchVar;
            } else {
                kchVar = new kch(context, 0, 0, this);
                this.e = kchVar;
            }
            Uri uri2 = (Uri) this.d;
            z6i.h(uri2);
            kchVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void P() {
        kch kchVar = (kch) this.e;
        if (kchVar != null) {
            kchVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final rui R() {
        if (((rui) this.e) == null) {
            rui ruiVar = new rui((rjh) this.b, (String) this.d);
            this.e = ruiVar;
            ruiVar.b(1);
        }
        return (rui) this.e;
    }

    public final void S() {
        int i;
        ehi ehiVar;
        int i2;
        int i3;
        long j;
        rui ruiVar = (rui) this.e;
        if (ruiVar != null) {
            Map map = ruiVar.e;
            List<smi> list = ruiVar.d;
            List<jjg> list2 = ruiVar.c;
            List<cvi> list3 = ruiVar.b;
            oe1 oe1Var = ruiVar.j;
            if (oe1Var != null) {
                oe1Var.l = null;
                ruiVar.j = null;
            }
            long j2 = ruiVar.i;
            ehi m = ghi.m();
            m.c();
            ghi.t((ghi) m.b, j2);
            String str = ruiVar.l;
            if (str != null) {
                m.c();
                ghi.y((ghi) m.b, str);
            }
            String str2 = ruiVar.m;
            if (str2 != null) {
                m.c();
                ghi.u((ghi) m.b, str2);
            }
            ogi l = qgi.l();
            String str3 = rui.o;
            l.c();
            qgi.n((qgi) l.b, str3);
            String str4 = ruiVar.g;
            l.c();
            qgi.m((qgi) l.b, str4);
            m.c();
            ghi.r((ghi) m.b, (qgi) l.a());
            ax2 ax2Var = ruiVar.a;
            rhi l2 = thi.l();
            Object zza = ax2Var.zza();
            if (zza != null) {
                nji l3 = pji.l();
                l3.c();
                pji.m((pji) l3.b, (String) zza);
                l2.c();
                thi.m((thi) l2.b, (pji) l3.a());
            }
            String str5 = ruiVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ii6 ii6Var = rui.n;
                    Log.w(ii6Var.a, ii6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                thi.n((thi) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (cvi cviVar : list3) {
                    cviVar.getClass();
                    nhi l4 = phi.l();
                    byte b = cviVar.e;
                    l4.c();
                    phi.p((phi) l4.b, b);
                    l4.c();
                    phi.m((phi) l4.b, (int) (cviVar.b - cviVar.d));
                    Integer num = cviVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        phi.n((phi) l4.b, intValue);
                    }
                    Boolean bool = cviVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        phi.o((phi) l4.b, booleanValue);
                    }
                    arrayList.add((phi) l4.a());
                }
                l2.c();
                thi.o((thi) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (jjg jjgVar : list2) {
                    jjgVar.getClass();
                    aii l5 = cii.l();
                    l5.c();
                    cii.m((cii) l5.b, (int) (jjgVar.b - jjgVar.c));
                    byte b2 = jjgVar.a;
                    if (b2 != 1) {
                        if (b2 != 2) {
                            if (b2 != 3) {
                                i3 = 1;
                            } else {
                                i3 = 4;
                            }
                        } else {
                            i3 = 3;
                        }
                    } else {
                        i3 = 2;
                    }
                    l5.c();
                    cii.n((cii) l5.b, i3);
                    arrayList2.add((cii) l5.a());
                }
                i = 1;
                l2.c();
                thi.q((thi) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (smi smiVar : list) {
                    String str6 = smiVar.a;
                    jhi l6 = lhi.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5);
                                int i6 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52);
                                int i62 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522);
                                int i622 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222);
                                int i6222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222);
                                int i62222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222);
                                int i622222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222);
                                int i6222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222222);
                                int i62222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222222);
                                int i622222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222222);
                                int i6222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222222222);
                                int i62222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222222222);
                                int i622222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222222222);
                                int i6222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222222222222);
                                int i62222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222222222222);
                                int i622222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222222222222);
                                int i6222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222222222222222);
                                int i62222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222222222222222);
                                int i622222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222222222222222);
                                int i6222222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i52222222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i52222222222222222222);
                                int i62222222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i62222222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i72222222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i72222222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i522222222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i522222222222222222222);
                                int i622222222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i622222222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i722222222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i722222222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                lhi.q((lhi) l6.b, i2);
                                int i5222222222222222222222 = (int) smiVar.b;
                                l6.c();
                                lhi.m((lhi) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = smiVar.c;
                                l6.c();
                                lhi.n((lhi) l6.b, i6222222222222222222222);
                                l6.c();
                                lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                                int i7222222222222222222222 = (int) (smiVar.e - smiVar.f);
                                l6.c();
                                lhi.p((lhi) l6.b, i7222222222222222222222);
                                arrayList3.add((lhi) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    lhi.q((lhi) l6.b, i2);
                    int i52222222222222222222222 = (int) smiVar.b;
                    l6.c();
                    lhi.m((lhi) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = smiVar.c;
                    l6.c();
                    lhi.n((lhi) l6.b, i62222222222222222222222);
                    l6.c();
                    lhi.o((lhi) l6.b, (int) (smiVar.d - smiVar.f));
                    int i72222222222222222222222 = (int) (smiVar.e - smiVar.f);
                    l6.c();
                    lhi.p((lhi) l6.b, i72222222222222222222222);
                    arrayList3.add((lhi) l6.a());
                    m = m;
                    i4 = 2;
                }
                ehiVar = m;
                l2.c();
                thi.p((thi) l2.b, arrayList3);
            } else {
                ehiVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ujg ujgVar : map.values()) {
                    ujgVar.getClass();
                    vhi l7 = xhi.l();
                    byte b3 = ujgVar.e;
                    l7.c();
                    xhi.p((xhi) l7.b, b3);
                    int i8 = ujgVar.d.get();
                    l7.c();
                    xhi.m((xhi) l7.b, i8);
                    int i9 = (int) (ujgVar.a - ujgVar.c);
                    l7.c();
                    xhi.n((xhi) l7.b, i9);
                    l7.c();
                    xhi.o((xhi) l7.b, (int) (ujgVar.b - ujgVar.c));
                    arrayList4.add((xhi) l7.a());
                }
                l2.c();
                thi.r((thi) l2.b, arrayList4);
            }
            ehiVar.c();
            ghi.q((ghi) ehiVar.b, (thi) l2.a());
            ruiVar.f.a((ghi) ehiVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final List Z(long j) {
        hg3[] hg3VarArr;
        odf odfVar = (odf) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        odfVar.g(j, odfVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        odfVar.i(j, false, odfVar.h, treeMap);
        odfVar.h(j, (Map) this.d, hashMap, odfVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) hashMap2.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                rdf rdfVar = (rdf) hashMap.get(pair.first);
                rdfVar.getClass();
                arrayList2.add(new v43(null, null, null, decodeByteArray, rdfVar.c, 0, rdfVar.e, rdfVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, rdfVar.f, rdfVar.g, false, -16777216, rdfVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            rdf rdfVar2 = (rdf) hashMap.get(entry.getKey());
            rdfVar2.getClass();
            u43 u43Var = (u43) entry.getValue();
            CharSequence charSequence = u43Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (hg3 hg3Var : (hg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(hg3Var), spannableStringBuilder.getSpanEnd(hg3Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = rdfVar2.c;
            int i10 = rdfVar2.d;
            u43Var.e = f;
            u43Var.f = i10;
            u43Var.g = rdfVar2.e;
            u43Var.h = rdfVar2.b;
            u43Var.l = rdfVar2.f;
            float f2 = rdfVar2.i;
            int i11 = rdfVar2.h;
            u43Var.k = f2;
            u43Var.j = i11;
            u43Var.p = rdfVar2.j;
            arrayList2.add(u43Var.a());
        }
        return arrayList2;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.f;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) c50.g(1, launchActivity.h0), null, rf6.M0(2131748717, null), null);
        }
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(k59.a(cls))) {
            Object b = ((xq2) this.f).b(cls);
            if (!cls.equals(b39.class)) {
                return b;
            }
            b39 b39Var = (b39) b;
            return new Object();
        }
        h58.e(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set c(k59 k59Var) {
        if (((Set) this.e).contains(k59Var)) {
            return ((xq2) this.f).c(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final x19 d(Class cls) {
        return j(k59.a(cls));
    }

    @Override
    public final int e(long j) {
        long[] jArr = (long[]) this.c;
        int b = pjf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void f() {
        pm.i3(new vf9((Runnable) this.b, (j41) this.c, (Context) this.d, (wue) this.e, (byte) 2), 200L);
    }

    @Override
    public final c08 g(k59 k59Var) {
        if (((Set) this.d).contains(k59Var)) {
            return ((xq2) this.f).g(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 4:
                return new td3((Executor) ((w19) this.b).mo4get(), (jj7) ((w19) this.c).mo4get(), (oh2) ((c27) this.d).mo4get(), (cw9) ((w19) this.e).mo4get(), (cw9) ((w19) this.f).mo4get());
            case 13:
                return new ne9((qye) ((v19) this.b).mo4get(), (al4) ((v9) this.c).a, (ft) ((v19) this.d).mo4get(), (pe9) ((v19) this.e).mo4get(), (nfa) ((v19) this.f).mo4get());
            default:
                return new qda((rk4) ((v9) this.b).a, (al4) ((v9) this.c).a, (rea) ((v19) this.d).mo4get(), (d64) ((v19) this.e).mo4get(), (ux2) ((v9) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h() {
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (((boolean[]) this.c)[0]) {
            return;
        }
        wu1 wu1Var = new wu1((Bundle) this.d);
        bsb bsbVar = (bsb) this.e;
        if (bsbVar instanceof fsb) {
            wu1Var.h6 = bsbVar;
        }
        ((ActionBarLayout) ((LaunchActivity) this.f).O()).S(wu1Var);
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void i() {
        pm.i3(new e49((Runnable) this.b, (j41) this.c, (byte) 21), 200L);
    }

    @Override
    public final x19 j(k59 k59Var) {
        if (((Set) this.c).contains(k59Var)) {
            return ((xq2) this.f).j(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final void k() {
        ((Runnable) this.f).run();
    }

    @Override
    public final Object l(k59 k59Var) {
        if (((Set) this.b).contains(k59Var)) {
            return ((xq2) this.f).l(k59Var);
        }
        h58.e(k59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] m() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = s5g.b;
        BigInteger bigInteger3 = s5g.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = s5g.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = s5g.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = s5g.d(b2, bArr2, bArr3);
                byte[] d2 = s5g.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                qe4.b("wear-auth: built answer; session " + s5g.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            qf6.j("peer pubkey out of range");
            return null;
        }
        une.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) ((i93) this.f).e;
        gx9 gx9Var = (gx9) this.e;
        gx9 gx9Var2 = (gx9) this.c;
        gx9 gx9Var3 = (gx9) this.d;
        boolean isAttachedToWindow = ((v2a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = c50.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            gx9Var2.e(false, isAttachedToWindow);
            gx9Var3.e(false, isAttachedToWindow);
            gx9Var.e(true, isAttachedToWindow);
            pm.Y3(gx9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            gx9Var2.e(true, isAttachedToWindow);
            gx9Var3.e(false, isAttachedToWindow);
            gx9Var.e(false, isAttachedToWindow);
            pm.Y3(gx9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            gx9Var3.c(rf6.a0("UpToFileSize", null, 2131743236, pm.j0(j, true, false)), false, true);
            gx9Var2.e(false, isAttachedToWindow);
            gx9Var3.e(true, isAttachedToWindow);
            gx9Var.e(false, isAttachedToWindow);
            pm.Y3(gx9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = j;
            saveToGallerySettingsActivity.k0();
        }
    }

    public final void o(w3d w3dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        fxb fxbVar = w3dVar.message;
        if (fxbVar.anchor_msg_id != 0) {
            ((ArrayList) ((t54) this.f).b).add(fxbVar);
        } else if (fxbVar.welcome) {
            thc b = u54.b(fxbVar);
            z77 z77Var = new z77(i, (fac) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
            b.flags |= 32768;
            ((oh2) this.c).G(fxbVar, b, z77Var);
        } else {
            ((ArrayList) ((t54) this.e).b).add(fxbVar);
        }
    }

    public final void p(g5d g5dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        fxb fxbVar = g5dVar.message;
        if (fxbVar.anchor_msg_id != 0) {
            ((ArrayList) ((t54) this.f).b).add(fxbVar);
        } else if (fxbVar.welcome) {
            thc b = u54.b(fxbVar);
            ((oh2) this.b).G(fxbVar, b, new z77(i, (fac) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        } else {
            ((ArrayList) ((t54) this.d).b).add(fxbVar);
        }
    }

    public final uug q() {
        String str;
        String str2;
        z6i.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        J("actionToken", (String) this.f);
        String str3 = (String) this.c;
        String str4 = null;
        if (str3 == null) {
            str = null;
        } else {
            str = new String(str3);
        }
        if (str == null) {
            this.c = "AssistAction";
            J("name", "AssistAction");
        }
        String str5 = (String) this.d;
        if (str5 != null) {
            str4 = new String(str5);
        }
        if (str4 == null) {
            String valueOf = String.valueOf((String) this.f);
            if (valueOf.length() != 0) {
                str2 = "https://developers.google.com/actions?invocation=".concat(valueOf);
            } else {
                str2 = new String("https://developers.google.com/actions?invocation=");
            }
            this.d = str2;
            J("url", str2);
        }
        z6i.i((String) this.c, "setObject is required before calling build().");
        z6i.i((String) this.d, "setObject is required before calling build().");
        return new uug("AssistAction", (String) this.c, (String) this.d, null, new cpg(), (String) this.e, (Bundle) this.b);
    }

    public final void r(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                r(viewGroup.getChildAt(i));
            }
        }
    }

    public final c08 s(Class cls) {
        return g(k59.a(cls));
    }

    public final void t(au2 au2Var) {
        o2a o2aVar = (o2a) this.b;
        r55 r55Var = new r55(this, au2Var);
        o2aVar.getClass();
        z6i.e("getMapAsync() must be called on the main thread");
        er2 er2Var = (er2) o2aVar.b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar != null) {
            qqfVar.a(r55Var);
        } else {
            ((ArrayList) er2Var.h).add(r55Var);
        }
    }

    public final boolean v() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        rk4 rk4Var = (rk4) this.c;
        rk4Var.a();
        Context context = rk4Var.a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) != null && bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final nib w(int i) {
        nib nibVar;
        HashMap hashMap = (HashMap) this.c;
        nib nibVar2 = (nib) hashMap.get(Integer.valueOf(i));
        if (nibVar2 != null) {
            return nibVar2;
        }
        final e17 e17Var = (e17) this.e;
        e17Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            nibVar = new nib() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    e17 e17Var2 = e17Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return kd3.e((Class) obj, e17Var2);
                                        case 1:
                                            return kd3.e((Class) obj, e17Var2);
                                        case 2:
                                            return kd3.e((Class) obj, e17Var2);
                                        default:
                                            return new f19(e17Var2, (fc3) ((hm2) obj).b);
                                    }
                                }
                            };
                        } else {
                            qf6.j(loa.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        nibVar = new id3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(j37.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(j37.class);
                    nibVar = new nib() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            e17 e17Var2 = e17Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return kd3.e((Class) obj, e17Var2);
                                case 1:
                                    return kd3.e((Class) obj, e17Var2);
                                case 2:
                                    return kd3.e((Class) obj, e17Var2);
                                default:
                                    return new f19(e17Var2, (fc3) ((hm2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(j37.class);
                nibVar = new nib() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        e17 e17Var2 = e17Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return kd3.e((Class) obj, e17Var2);
                            case 1:
                                return kd3.e((Class) obj, e17Var2);
                            case 2:
                                return kd3.e((Class) obj, e17Var2);
                            default:
                                return new f19(e17Var2, (fc3) ((hm2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(j37.class);
            nibVar = new nib() {
                @Override
                public final Object get() {
                    byte b = r3;
                    e17 e17Var2 = e17Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return kd3.e((Class) obj, e17Var2);
                        case 1:
                            return kd3.e((Class) obj, e17Var2);
                        case 2:
                            return kd3.e((Class) obj, e17Var2);
                        default:
                            return new f19(e17Var2, (fc3) ((hm2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), nibVar);
        return nibVar;
    }

    @Override
    public final int y0() {
        return ((long[]) this.c).length;
    }

    @Override
    public final void y() {
    }

    public hm2(byte b, boolean z) {
        this.a = b;
    }

    public hm2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public hm2(rjh rjhVar, hkg hkgVar, String str) {
        this.a = (byte) 28;
        this.b = rjhVar;
        this.c = hkgVar;
        this.d = str;
        this.f = new ina(this, (byte) 26);
    }

    public hm2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new oh2((byte) 12);
                this.c = new oh2((byte) 12);
                this.d = new oh2((byte) 12);
                this.e = new oh2((byte) 12);
                this.f = new oh2((byte) 12);
                return;
            case 11:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = mr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public hm2(Context context) {
        this(context, new sp5(-1, 0, 0));
        this.a = (byte) 24;
    }

    public hm2(Context context, rk4 rk4Var, al4 al4Var, sq sqVar, hj7 hj7Var) {
        this.a = (byte) 8;
        this.b = new z45(context, fd4.t, lp.g, y45.c);
        this.c = rk4Var;
        this.d = al4Var;
        this.e = sqVar;
        this.f = hj7Var;
    }

    public hm2(Context context, sp5 sp5Var) {
        this.a = (byte) 24;
        this.b = context;
        this.c = sp5Var;
        P();
    }

    public hm2(mq2 mq2Var, xq2 xq2Var) {
        this.a = (byte) 15;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<kg3> set = mq2Var.c;
        Set set2 = mq2Var.g;
        for (kg3 kg3Var : set) {
            byte b = kg3Var.c;
            byte b2 = kg3Var.b;
            boolean z = b == 0;
            k59 k59Var = kg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(k59Var);
                } else {
                    hashSet.add(k59Var);
                }
            } else if (b == 2) {
                hashSet3.add(k59Var);
            } else if (b2 == 2) {
                hashSet5.add(k59Var);
            } else {
                hashSet2.add(k59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(k59.a(b39.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = xq2Var;
    }

    public hm2(odf odfVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 20;
        this.b = odfVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        odfVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public hm2(rr2 rr2Var, pb6 pb6Var, zjb zjbVar, n9f n9fVar) {
        this.a = (byte) 7;
        this.b = pb6Var;
        this.c = zjbVar;
        this.d = n9fVar;
        this.f = n9fVar;
        this.e = new AtomicInteger();
    }

    public hm2(Activity activity, WallpapersListActivity wallpapersListActivity, y4g y4gVar) {
        this.a = (byte) 21;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = y4gVar;
    }

    public hm2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public hm2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 22;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public hm2(int i) {
        this.a = (byte) 23;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public hm2(fc3 fc3Var, jri jriVar) {
        this.a = (byte) 3;
        this.b = fc3Var;
        this.f = jriVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
