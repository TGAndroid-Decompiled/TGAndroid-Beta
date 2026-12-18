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
import android.widget.TextView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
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
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;
public final class pp2 implements df4, uc9, bv5, tc9, gu2, mfa, owb {
    public static final n67 h = new n67((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pp2(int[] iArr, int i, yc8[] yc8VarArr) {
        op2 op2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = yc8VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int u = (u(Color.red(i4), 8, 5) << 10) | (u(Color.green(i4), 8, 5) << 5) | u(Color.blue(i4), 8, 5);
            iArr[i3] = u;
            iArr2[u] = iArr2[u] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(u((i6 >> 10) & 31, 5, 8), u((i6 >> 5) & 31, 5, 8), u(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                lq2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (I(fArr)) {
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
                ((ArrayList) this.d).add(new ad8(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new op2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (op2Var = (op2) priorityQueue.poll()) != null) {
            int i11 = op2Var.b;
            int i12 = op2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            pp2 pp2Var = op2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = op2Var.e - op2Var.d;
                int i14 = op2Var.g - op2Var.f;
                int i15 = op2Var.i - op2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) pp2Var.b;
                int[] iArr5 = (int[]) pp2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, op2Var.b + 1);
                t(i2, i12, op2Var.b, iArr4);
                int i16 = op2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = op2Var.b;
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
                op2 op2Var2 = new op2(pp2Var, i12 + 1, op2Var.b);
                op2Var.b = i12;
                op2Var.a();
                priorityQueue.offer(op2Var2);
                priorityQueue.offer(op2Var);
            } else {
                wzb.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            op2 op2Var3 = (op2) it.next();
            pp2 pp2Var2 = op2Var3.j;
            int[] iArr6 = (int[]) pp2Var2.b;
            int[] iArr7 = (int[]) pp2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = op2Var3.a; i24 <= op2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            ad8 ad8Var = new ad8(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(ad8Var.b())) {
                arrayList.add(ad8Var);
            }
        }
        this.d = arrayList;
    }

    public static void M(pp2 pp2Var, x7g x7gVar) {
        m7g N;
        byte b = x7gVar.e;
        if (b == 2 && ((m7g) pp2Var.e) != null) {
            pp2Var.O();
        }
        if (b == 2) {
            N = new m7g((hwe) pp2Var.b, (String) pp2Var.d);
            pp2Var.e = N;
        } else {
            N = pp2Var.N();
            pp2Var.e = N;
        }
        mif.h(N);
        x7gVar.d = N.h;
        N.b.add(x7gVar);
    }

    public static Exception q(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void t(int i, int i2, int i3, int[] iArr) {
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

    public static int u(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    public final void A() {
        igc igcVar = (igc) ((gfa) this.b).b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var != null) {
            try {
                kmf kmfVar = (kmf) e29Var.c;
                kmfVar.V(kmfVar.R(), 4);
                return;
            } catch (RemoteException e) {
                hpd.i(e);
                return;
            }
        }
        while (!((LinkedList) igcVar.c).isEmpty() && ((ksd) ((LinkedList) igcVar.c).getLast()).a() >= 5) {
            ((LinkedList) igcVar.c).removeLast();
        }
    }

    public final void B() {
        igc igcVar = (igc) ((gfa) this.b).b;
        igcVar.getClass();
        igcVar.f(new ksd(igcVar, (byte) 1));
    }

    public final synchronized void C(qlc qlcVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        jr a = ((qlc) this.f).a();
        if (!Objects.equals(qlcVar.b, ((qlc) this.d).b)) {
            String n = ns7.n(qlcVar.b);
            if (n == null || ns7.i(n)) {
                z2 = true;
            }
            nif.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(qlcVar.c, ((qlc) this.d).c)) {
            a.t(qlcVar.c);
        }
        int i = qlcVar.a;
        qlc qlcVar2 = (qlc) this.d;
        if (i != qlcVar2.a) {
            a.a = i;
        }
        int i2 = qlcVar.d;
        if (i2 != qlcVar2.d) {
            a.b = i2;
        }
        qlc e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((qlc) this.d).equals((qlc) this.f)) {
            ((fzb) this.c).f(new s34(this, e, (byte) 14));
        }
    }

    public final void D() {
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
            fn8 fn8Var = new fn8(2, false, false, null);
            fn8Var.I = false;
            fn8Var.b0 = new d99(this, (byte) 20);
            wallpapersListActivity.presentFragment(fn8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    public final void E(String str, String... strArr) {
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
                    wwf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        wwf.a(sb2.toString());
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
                    wwf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        wwf.a("String array is empty and is ignored by put method.");
    }

    public final Task F() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((ds7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new v48("Firebase-Messaging-Network-Io"));
            return ((iq4) ((jq4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final pp2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pp2 pp2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            aq4 aq4Var = (aq4) pp2Var.c;
                            aq4Var.a();
                            pq4 pq4Var = aq4Var.c;
                            String str3 = pq4Var.a;
                            aq4Var.a();
                            uo9 uo9Var = new uo9(ds7.b(aq4Var), pq4Var.b, str3, str, str2);
                            di4 di4Var = (di4) pp2Var.b;
                            e2c b2 = f2c.b();
                            b2.c = new lf4[]{nae.a};
                            b2.a = new hsa(di4Var, uo9Var, (byte) 21);
                            b2.d = (char) 39001;
                            return di4Var.e(0, b2.a()).continueWith(executorService, new lf3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            return ((iq4) ((jq4) pp2Var.d)).e().continueWithTask(executorService, new lf3(pp2Var, ((tb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final pp2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pp2 pp2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            aq4 aq4Var = (aq4) pp2Var.c;
                            aq4Var.a();
                            pq4 pq4Var = aq4Var.c;
                            String str3 = pq4Var.a;
                            aq4Var.a();
                            uo9 uo9Var = new uo9(ds7.b(aq4Var), pq4Var.b, str3, str, str2);
                            di4 di4Var = (di4) pp2Var.b;
                            e2c b2 = f2c.b();
                            b2.c = new lf4[]{nae.a};
                            b2.a = new hsa(di4Var, uo9Var, (byte) 21);
                            b2.d = (char) 39001;
                            return di4Var.e(0, b2.a()).continueWith(executorService, new lf3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            return ((iq4) ((jq4) pp2Var.d)).e().continueWithTask(executorService, new lf3(pp2Var, ((tb0) task.getResult()).a));
                    }
                }
            });
        }
        fq fqVar = (fq) this.e;
        String b = ds7.b((aq4) fqVar.a);
        Bundle bundle = new Bundle();
        try {
            fqVar.k(b, bundle, r);
            i6a i6aVar = (i6a) fqVar.c;
            cu3 cu3Var = cu3.d;
            z6g z6gVar = i6aVar.c;
            if (z6gVar.b() < 12000000) {
                if (z6gVar.a() != 0) {
                    forException = i6aVar.d(bundle).continueWithTask(cu3Var, new jzf(i6aVar, bundle));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                i6g t = i6g.t(i6aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new e1g(i, 1, bundle, (byte) 1)).continueWith(cu3Var, wld.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc((byte) 1), new cq4(fqVar));
    }

    public final void G() {
        uf3 uf3Var = (uf3) this.b;
        synchronized (uf3Var) {
            uf3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(kg9.a(cls));
    }

    public final boolean I(float[] fArr) {
        yc8[] yc8VarArr = (yc8[]) this.e;
        if (yc8VarArr != null && yc8VarArr.length > 0) {
            for (yc8 yc8Var : yc8VarArr) {
                yc8Var.getClass();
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

    public final void J(Uri uri) {
        zoe zoeVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            ox5 ox5Var = (ox5) this.c;
            int i2 = ox5Var.b;
            if (i2 != 0 && (i = ox5Var.c) != 0) {
                zoeVar = new zoe(context, i2, i, this);
                this.e = zoeVar;
            } else {
                zoeVar = new zoe(context, 0, 0, this);
                this.e = zoeVar;
            }
            Uri uri2 = (Uri) this.d;
            mif.h(uri2);
            zoeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        zoe zoeVar = (zoe) this.e;
        if (zoeVar != null) {
            zoeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((TextView) this.c).setAlpha(cm.U1(0.5f, 1.0f, ((fo0) this.e).e));
        ((ax1) this.f).b(this);
    }

    public final m7g N() {
        if (((m7g) this.e) == null) {
            m7g m7gVar = new m7g((hwe) this.b, (String) this.d);
            this.e = m7gVar;
            m7gVar.b(1);
        }
        return (m7g) this.e;
    }

    public final void O() {
        int i;
        xtf xtfVar;
        int i2;
        int i3;
        long j;
        m7g m7gVar = (m7g) this.e;
        if (m7gVar != null) {
            Map map = m7gVar.e;
            List<nzf> list = m7gVar.d;
            List<yvd> list2 = m7gVar.c;
            List<x7g> list3 = m7gVar.b;
            rf1 rf1Var = m7gVar.j;
            if (rf1Var != null) {
                rf1Var.l = null;
                m7gVar.j = null;
            }
            long j2 = m7gVar.i;
            xtf m = ztf.m();
            m.c();
            ztf.t((ztf) m.b, j2);
            String str = m7gVar.l;
            if (str != null) {
                m.c();
                ztf.y((ztf) m.b, str);
            }
            String str2 = m7gVar.m;
            if (str2 != null) {
                m.c();
                ztf.u((ztf) m.b, str2);
            }
            gtf l = jtf.l();
            String str3 = m7g.o;
            l.c();
            jtf.n((jtf) l.b, str3);
            String str4 = m7gVar.g;
            l.c();
            jtf.m((jtf) l.b, str4);
            m.c();
            ztf.r((ztf) m.b, (jtf) l.a());
            o03 o03Var = m7gVar.a;
            kuf l2 = muf.l();
            Object zza = o03Var.zza();
            if (zza != null) {
                fwf l3 = hwf.l();
                l3.c();
                hwf.m((hwf) l3.b, (String) zza);
                l2.c();
                muf.m((muf) l2.b, (hwf) l3.a());
            }
            String str5 = m7gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    jq6 jq6Var = m7g.n;
                    Log.w(jq6Var.a, jq6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                muf.n((muf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (x7g x7gVar : list3) {
                    x7gVar.getClass();
                    guf l4 = iuf.l();
                    byte b = x7gVar.e;
                    l4.c();
                    iuf.p((iuf) l4.b, b);
                    l4.c();
                    iuf.m((iuf) l4.b, (int) (x7gVar.b - x7gVar.d));
                    Integer num = x7gVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        iuf.n((iuf) l4.b, intValue);
                    }
                    Boolean bool = x7gVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        iuf.o((iuf) l4.b, booleanValue);
                    }
                    arrayList.add((iuf) l4.a());
                }
                l2.c();
                muf.o((muf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (yvd yvdVar : list2) {
                    yvdVar.getClass();
                    tuf l5 = vuf.l();
                    l5.c();
                    vuf.m((vuf) l5.b, (int) (yvdVar.b - yvdVar.c));
                    byte b2 = yvdVar.a;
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
                    vuf.n((vuf) l5.b, i3);
                    arrayList2.add((vuf) l5.a());
                }
                i = 1;
                l2.c();
                muf.q((muf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (nzf nzfVar : list) {
                    String str6 = nzfVar.a;
                    cuf l6 = euf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5);
                                int i6 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52);
                                int i62 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522);
                                int i622 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222);
                                int i6222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222);
                                int i62222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222);
                                int i622222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222);
                                int i6222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222222);
                                int i62222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222222);
                                int i622222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222222);
                                int i6222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222222222);
                                int i62222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222222222);
                                int i622222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222222222);
                                int i6222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222222222222);
                                int i62222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222222222222);
                                int i622222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222222222222);
                                int i6222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222222222222222);
                                int i62222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222222222222222);
                                int i622222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i52222222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i62222222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i72222222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i72222222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i522222222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i622222222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i722222222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i722222222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                euf.q((euf) l6.b, i2);
                                int i5222222222222222222222 = (int) nzfVar.b;
                                l6.c();
                                euf.m((euf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = nzfVar.c;
                                l6.c();
                                euf.n((euf) l6.b, i6222222222222222222222);
                                l6.c();
                                euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                                int i7222222222222222222222 = (int) (nzfVar.e - nzfVar.f);
                                l6.c();
                                euf.p((euf) l6.b, i7222222222222222222222);
                                arrayList3.add((euf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    euf.q((euf) l6.b, i2);
                    int i52222222222222222222222 = (int) nzfVar.b;
                    l6.c();
                    euf.m((euf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = nzfVar.c;
                    l6.c();
                    euf.n((euf) l6.b, i62222222222222222222222);
                    l6.c();
                    euf.o((euf) l6.b, (int) (nzfVar.d - nzfVar.f));
                    int i72222222222222222222222 = (int) (nzfVar.e - nzfVar.f);
                    l6.c();
                    euf.p((euf) l6.b, i72222222222222222222222);
                    arrayList3.add((euf) l6.a());
                    m = m;
                    i4 = 2;
                }
                xtfVar = m;
                l2.c();
                muf.p((muf) l2.b, arrayList3);
            } else {
                xtfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (jwd jwdVar : map.values()) {
                    jwdVar.getClass();
                    ouf l7 = quf.l();
                    byte b3 = jwdVar.e;
                    l7.c();
                    quf.p((quf) l7.b, b3);
                    int i8 = jwdVar.d.get();
                    l7.c();
                    quf.m((quf) l7.b, i8);
                    int i9 = (int) (jwdVar.a - jwdVar.c);
                    l7.c();
                    quf.n((quf) l7.b, i9);
                    l7.c();
                    quf.o((quf) l7.b, (int) (jwdVar.b - jwdVar.c));
                    arrayList4.add((quf) l7.a());
                }
                l2.c();
                muf.r((muf) l2.b, arrayList4);
            }
            xtfVar.c();
            ztf.q((ztf) xtfVar.b, (muf) l2.a());
            m7gVar.f.a((ztf) xtfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = ovc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(kg9.a(cls))) {
            Object b = ((gu2) this.f).b(cls);
            if (!cls.equals(ce9.class)) {
                return b;
            }
            ce9 ce9Var = (ce9) b;
            return new Object();
        }
        xt9.b(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set c(kg9 kg9Var) {
        if (((Set) this.e).contains(kg9Var)) {
            return ((gu2) this.f).c(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final vc9 e(Class cls) {
        return g(kg9.a(cls));
    }

    @Override
    public final b98 f(kg9 kg9Var) {
        if (((Set) this.d).contains(kg9Var)) {
            return ((gu2) this.f).f(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final vc9 g(kg9 kg9Var) {
        if (((Set) this.c).contains(kg9Var)) {
            return ((gu2) this.f).g(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 4:
                return new jh3((Executor) ((uc9) this.b).mo4get(), (fs7) ((uc9) this.c).mo4get(), (re3) ((e29) this.d).mo4get(), (p8a) ((uc9) this.e).mo4get(), (p8a) ((uc9) this.f).mo4get());
            case 11:
                return new yp9((lac) ((tc9) this.b).mo4get(), (jq4) ((x16) this.c).a, (ss) ((tc9) this.d).mo4get(), (aq9) ((tc9) this.e).mo4get(), (eta) ((tc9) this.f).mo4get());
            default:
                return new dra((aq4) ((x16) this.b).a, (jq4) ((x16) this.c).a, (gsa) ((tc9) this.d).mo4get(), (sa4) ((tc9) this.e).mo4get(), (i13) ((x16) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final List h(long j) {
        xj3[] xj3VarArr;
        opc opcVar = (opc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        opcVar.g(j, opcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        opcVar.i(j, false, opcVar.h, treeMap);
        opcVar.h(j, (Map) this.d, hashMap, opcVar.h, treeMap);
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
                rpc rpcVar = (rpc) hashMap.get(pair.first);
                rpcVar.getClass();
                arrayList2.add(new k83(null, null, null, decodeByteArray, rpcVar.c, 0, rpcVar.e, rpcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, rpcVar.f, rpcVar.g, false, -16777216, rpcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            rpc rpcVar2 = (rpc) hashMap.get(entry.getKey());
            rpcVar2.getClass();
            j83 j83Var = (j83) entry.getValue();
            CharSequence charSequence = j83Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (xj3 xj3Var : (xj3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xj3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(xj3Var), spannableStringBuilder.getSpanEnd(xj3Var), (CharSequence) "");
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
            float f = rpcVar2.c;
            int i10 = rpcVar2.d;
            j83Var.e = f;
            j83Var.f = i10;
            j83Var.g = rpcVar2.e;
            j83Var.h = rpcVar2.b;
            j83Var.l = rpcVar2.f;
            float f2 = rpcVar2.i;
            int i11 = rpcVar2.h;
            j83Var.k = f2;
            j83Var.j = i11;
            j83Var.p = rpcVar2.j;
            arrayList2.add(j83Var.a());
        }
        return arrayList2;
    }

    @Override
    public final Object i(kg9 kg9Var) {
        if (((Set) this.b).contains(kg9Var)) {
            return ((gu2) this.f).i(kg9Var);
        }
        xt9.b(kg9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] j() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = xhd.b;
        BigInteger bigInteger3 = xhd.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = xhd.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = xhd.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = xhd.d(b2, bArr2, bArr3);
                byte[] d2 = xhd.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                pj4.b("wear-auth: built answer; session " + xhd.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            nn6.k("peer pubkey out of range");
            return null;
        }
        wzb.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final h7e k() {
        String str;
        String str2;
        mif.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        E("actionToken", (String) this.f);
        String str3 = (String) this.c;
        String str4 = null;
        if (str3 == null) {
            str = null;
        } else {
            str = new String(str3);
        }
        if (str == null) {
            this.c = "AssistAction";
            E("name", "AssistAction");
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
            E("url", str2);
        }
        mif.i((String) this.c, "setObject is required before calling build().");
        mif.i((String) this.d, "setObject is required before calling build().");
        return new h7e("AssistAction", (String) this.c, (String) this.d, null, new q1e(), (String) this.e, (Bundle) this.b);
    }

    @Override
    public final int l() {
        return ((long[]) this.c).length;
    }

    public final void m(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m(viewGroup.getChildAt(i));
            }
        }
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((t9a) this.f).d;
        v9a v9aVar = (v9a) this.e;
        v9a v9aVar2 = (v9a) this.c;
        v9a v9aVar3 = (v9a) this.d;
        boolean isAttachedToWindow = ((nfa) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = y40.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            v9aVar2.e(false, isAttachedToWindow);
            v9aVar3.e(false, isAttachedToWindow);
            v9aVar.e(true, isAttachedToWindow);
            cm.W3(v9aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            v9aVar2.e(true, isAttachedToWindow);
            v9aVar3.e(false, isAttachedToWindow);
            v9aVar.e(false, isAttachedToWindow);
            cm.W3(v9aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            v9aVar3.c(on6.a0("UpToFileSize", null, 2131743345, cm.j0(j, true, false)), false, true);
            v9aVar2.e(false, isAttachedToWindow);
            v9aVar3.e(true, isAttachedToWindow);
            v9aVar.e(false, isAttachedToWindow);
            cm.W3(v9aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = j;
            saveToGallerySettingsActivity.k0();
        }
    }

    public final b98 o(Class cls) {
        return f(kg9.a(cls));
    }

    public final void p(lx2 lx2Var) {
        gfa gfaVar = (gfa) this.b;
        lb5 lb5Var = new lb5(this, lx2Var);
        gfaVar.getClass();
        mif.e("getMapAsync() must be called on the main thread");
        igc igcVar = (igc) gfaVar.b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var != null) {
            e29Var.J(lb5Var);
        } else {
            ((ArrayList) igcVar.h).add(lb5Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        aq4 aq4Var = (aq4) this.c;
        aq4Var.a();
        Context context = aq4Var.a;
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

    public final sxb s(int i) {
        sxb sxbVar;
        HashMap hashMap = (HashMap) this.c;
        sxb sxbVar2 = (sxb) hashMap.get(Integer.valueOf(i));
        if (sxbVar2 != null) {
            return sxbVar2;
        }
        final yk2 yk2Var = (yk2) this.e;
        yk2Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            sxbVar = new sxb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    yk2 yk2Var2 = yk2Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return zg3.e((Class) obj, yk2Var2);
                                        case 1:
                                            return zg3.e((Class) obj, yk2Var2);
                                        case 2:
                                            return zg3.e((Class) obj, yk2Var2);
                                        default:
                                            return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                                    }
                                }
                            };
                        } else {
                            nn6.k(le9.l(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        sxbVar = new xg3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(rb7.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(rb7.class);
                    sxbVar = new sxb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            yk2 yk2Var2 = yk2Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return zg3.e((Class) obj, yk2Var2);
                                case 1:
                                    return zg3.e((Class) obj, yk2Var2);
                                case 2:
                                    return zg3.e((Class) obj, yk2Var2);
                                default:
                                    return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(rb7.class);
                sxbVar = new sxb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        yk2 yk2Var2 = yk2Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return zg3.e((Class) obj, yk2Var2);
                            case 1:
                                return zg3.e((Class) obj, yk2Var2);
                            case 2:
                                return zg3.e((Class) obj, yk2Var2);
                            default:
                                return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(rb7.class);
            sxbVar = new sxb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    yk2 yk2Var2 = yk2Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return zg3.e((Class) obj, yk2Var2);
                        case 1:
                            return zg3.e((Class) obj, yk2Var2);
                        case 2:
                            return zg3.e((Class) obj, yk2Var2);
                        default:
                            return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), sxbVar);
        return sxbVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp2.v(int, int, android.content.Intent):void");
    }

    public final void x() {
        gfa gfaVar = (gfa) this.b;
        igc igcVar = (igc) gfaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            igcVar.getClass();
            igcVar.f(new ksd(igcVar, (byte) 0));
            if (((e29) igcVar.b) == null) {
                igc.d(gfaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        igc igcVar = (igc) ((gfa) this.b).b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var != null) {
            try {
                kmf kmfVar = (kmf) e29Var.c;
                kmfVar.V(kmfVar.R(), 5);
                return;
            } catch (RemoteException e) {
                hpd.i(e);
                return;
            }
        }
        while (!((LinkedList) igcVar.c).isEmpty() && ((ksd) ((LinkedList) igcVar.c).getLast()).a() >= 1) {
            ((LinkedList) igcVar.c).removeLast();
        }
    }

    public final void z() {
        if (((wi3) this.f).x) {
            ((Executor) this.b).execute(new pi3((syc) this.c, (byte) 1));
            nd3.c();
            return;
        }
        ((pyc) this.d).f(new oi3((wi3) this.f, (byte) 3), true);
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z0(float f, int i) {
    }

    public pp2(byte b, boolean z) {
        this.a = b;
    }

    public pp2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public pp2(hwe hweVar, wwd wwdVar, String str) {
        this.a = (byte) 25;
        this.b = hweVar;
        this.c = wwdVar;
        this.d = str;
        this.f = new zzb(this, (byte) 20);
    }

    public pp2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = bv3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public pp2(Context context) {
        this(context, new ox5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public pp2(Context context, aq4 aq4Var, jq4 jq4Var, fq fqVar, ds7 ds7Var) {
        this.a = (byte) 7;
        this.b = new ta5(context, di4.t, yo.g, sa5.c);
        this.c = aq4Var;
        this.d = jq4Var;
        this.e = fqVar;
        this.f = ds7Var;
    }

    public pp2(Context context, ox5 ox5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = ox5Var;
        K();
    }

    public pp2(vt2 vt2Var, gu2 gu2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ak3> set = vt2Var.c;
        Set set2 = vt2Var.g;
        for (ak3 ak3Var : set) {
            byte b = ak3Var.c;
            byte b2 = ak3Var.b;
            boolean z = b == 0;
            kg9 kg9Var = ak3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(kg9Var);
                } else {
                    hashSet.add(kg9Var);
                }
            } else if (b == 2) {
                hashSet3.add(kg9Var);
            } else if (b2 == 2) {
                hashSet5.add(kg9Var);
            } else {
                hashSet2.add(kg9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(kg9.a(ce9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = gu2Var;
    }

    public pp2(opc opcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = opcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        opcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public pp2(av2 av2Var, bk6 bk6Var, fzb fzbVar, qlc qlcVar) {
        this.a = (byte) 6;
        this.b = bk6Var;
        this.c = fzbVar;
        this.d = qlcVar;
        this.f = qlcVar;
        this.e = new AtomicInteger();
    }

    public pp2(Activity activity, WallpapersListActivity wallpapersListActivity, dhd dhdVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = dhdVar;
    }

    public pp2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public pp2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public pp2(ax1 ax1Var) {
        this.a = (byte) 2;
        this.f = ax1Var;
        i83 i83Var = i83.h;
        this.d = new fo0(0, this, i83Var, 320L, true);
        this.e = new fo0(1, this, i83Var, 320L, true);
    }

    public pp2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public pp2(uf3 uf3Var, jsf jsfVar) {
        this.a = (byte) 3;
        this.b = uf3Var;
        this.f = jsfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
