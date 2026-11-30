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
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;
public final class km2 implements d94, j09, am5, i09, ar2, l2a, fib {
    public static final uw6 h = new uw6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public km2(int[] iArr, int i, x08[] x08VarArr) {
        jm2 jm2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = x08VarArr;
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
                fn2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (H(fArr)) {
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
                ((ArrayList) this.d).add(new z08(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new jm2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (jm2Var = (jm2) priorityQueue.poll()) != null) {
            int i11 = jm2Var.b;
            int i12 = jm2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            km2 km2Var = jm2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = jm2Var.e - jm2Var.d;
                int i14 = jm2Var.g - jm2Var.f;
                int i15 = jm2Var.i - jm2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) km2Var.b;
                int[] iArr5 = (int[]) km2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, jm2Var.b + 1);
                t(i2, i12, jm2Var.b, iArr4);
                int i16 = jm2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = jm2Var.b;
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
                jm2 jm2Var2 = new jm2(km2Var, i12 + 1, jm2Var.b);
                jm2Var.b = i12;
                jm2Var.a();
                priorityQueue.offer(jm2Var2);
                priorityQueue.offer(jm2Var);
            } else {
                llb.g("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            jm2 jm2Var3 = (jm2) it.next();
            km2 km2Var2 = jm2Var3.j;
            int[] iArr6 = (int[]) km2Var2.b;
            int[] iArr7 = (int[]) km2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = jm2Var3.a; i24 <= jm2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            z08 z08Var = new z08(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!H(z08Var.b())) {
                arrayList.add(z08Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(km2 km2Var, crf crfVar) {
        rqf L;
        byte b = crfVar.e;
        if (b == 2 && ((rqf) km2Var.e) != null) {
            km2Var.M();
        }
        if (b == 2) {
            L = new rqf((mfe) km2Var.b, (String) km2Var.d);
            km2Var.e = L;
        } else {
            L = km2Var.L();
            km2Var.e = L;
        }
        r0f.h(L);
        crfVar.d = L.h;
        L.b.add(crfVar);
    }

    public static Exception p(Task task) {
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
        m1c m1cVar = (m1c) ((st) this.b).b;
        m1cVar.getClass();
        m1cVar.f(new jbd(m1cVar, (byte) 1));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((TextView) this.c).setAlpha(hl.S1(0.5f, 1.0f, ((fm0) this.e).e));
        ((dv1) this.f).b(this);
    }

    public final void C() {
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
            bb8 bb8Var = new bb8(2, false, false, null);
            bb8Var.F = false;
            bb8Var.Y = new du8(this, (byte) 23);
            wallpapersListActivity.presentFragment(bb8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    public final void D(String str, String... strArr) {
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
                    cff.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        cff.a(sb2.toString());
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
                    cff.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        cff.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((ei7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new nt7("Firebase-Messaging-Network-Io"));
            return ((uj4) ((vj4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final km2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    km2 km2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            mj4 mj4Var = (mj4) km2Var.c;
                            mj4Var.a();
                            bk4 bk4Var = mj4Var.c;
                            String str3 = bk4Var.a;
                            mj4Var.a();
                            mc9 mc9Var = new mc9(ei7.b(mj4Var), bk4Var.b, str3, str, str2);
                            sb4 sb4Var = (sb4) km2Var.b;
                            tnb b2 = unb.b();
                            b2.c = new l94[]{ltd.a};
                            b2.a = new gbb(sb4Var, mc9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return sb4Var.e(0, b2.a()).continueWith(executorService, new ab4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            return ((uj4) ((vj4) km2Var.d)).e().continueWithTask(executorService, new ab4(km2Var, ((z90) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final km2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    km2 km2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            mj4 mj4Var = (mj4) km2Var.c;
                            mj4Var.a();
                            bk4 bk4Var = mj4Var.c;
                            String str3 = bk4Var.a;
                            mj4Var.a();
                            mc9 mc9Var = new mc9(ei7.b(mj4Var), bk4Var.b, str3, str, str2);
                            sb4 sb4Var = (sb4) km2Var.b;
                            tnb b2 = unb.b();
                            b2.c = new l94[]{ltd.a};
                            b2.a = new gbb(sb4Var, mc9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return sb4Var.e(0, b2.a()).continueWith(executorService, new ab4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            return ((uj4) ((vj4) km2Var.d)).e().continueWithTask(executorService, new ab4(km2Var, ((z90) task.getResult()).a));
                    }
                }
            });
        }
        ep epVar = (ep) this.e;
        String b = ei7.b((mj4) epVar.a);
        Bundle bundle = new Bundle();
        try {
            epVar.k(b, bundle, r);
            lt9 lt9Var = (lt9) epVar.c;
            ap3 ap3Var = ap3.d;
            eqf eqfVar = lt9Var.c;
            if (eqfVar.b() < 12000000) {
                if (eqfVar.a() != 0) {
                    forException = lt9Var.d(bundle).continueWithTask(ap3Var, new ylc(lt9Var, bundle, false, (byte) 22));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                npf t = npf.t(lt9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new jkf(i, 1, bundle, (byte) 1)).continueWith(ap3Var, nfd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new ic((byte) 1), new oj4(epVar));
    }

    public final void F() {
        pb3 pb3Var = (pb3) this.b;
        synchronized (pb3Var) {
            pb3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return c(y39.a(cls));
    }

    public final boolean H(float[] fArr) {
        x08[] x08VarArr = (x08[]) this.e;
        if (x08VarArr != null && x08VarArr.length > 0) {
            for (x08 x08Var : x08VarArr) {
                x08Var.getClass();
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

    public final void I(Uri uri) {
        f8e f8eVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            J();
        } else if (!uri.equals((Uri) this.d)) {
            J();
            this.d = uri;
            ko5 ko5Var = (ko5) this.c;
            int i2 = ko5Var.b;
            if (i2 != 0 && (i = ko5Var.c) != 0) {
                f8eVar = new f8e(context, i2, i, this);
                this.e = f8eVar;
            } else {
                f8eVar = new f8e(context, 0, 0, this);
                this.e = f8eVar;
            }
            Uri uri2 = (Uri) this.d;
            r0f.h(uri2);
            f8eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void J() {
        f8e f8eVar = (f8e) this.e;
        if (f8eVar != null) {
            f8eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final rqf L() {
        if (((rqf) this.e) == null) {
            rqf rqfVar = new rqf((mfe) this.b, (String) this.d);
            this.e = rqfVar;
            rqfVar.b(1);
        }
        return (rqf) this.e;
    }

    public final void M() {
        int i;
        cdf cdfVar;
        int i2;
        int i3;
        long j;
        rqf rqfVar = (rqf) this.e;
        if (rqfVar != null) {
            Map map = rqfVar.e;
            List<sif> list = rqfVar.d;
            List<wed> list2 = rqfVar.c;
            List<crf> list3 = rqfVar.b;
            od1 od1Var = rqfVar.j;
            if (od1Var != null) {
                od1Var.l = null;
                rqfVar.j = null;
            }
            long j2 = rqfVar.i;
            cdf m = edf.m();
            m.c();
            edf.t((edf) m.b, j2);
            String str = rqfVar.l;
            if (str != null) {
                m.c();
                edf.y((edf) m.b, str);
            }
            String str2 = rqfVar.m;
            if (str2 != null) {
                m.c();
                edf.u((edf) m.b, str2);
            }
            mcf l = pcf.l();
            String str3 = rqf.o;
            l.c();
            pcf.n((pcf) l.b, str3);
            String str4 = rqfVar.g;
            l.c();
            pcf.m((pcf) l.b, str4);
            m.c();
            edf.r((edf) m.b, (pcf) l.a());
            dx2 dx2Var = rqfVar.a;
            pdf l2 = rdf.l();
            Object zza = dx2Var.zza();
            if (zza != null) {
                lff l3 = nff.l();
                l3.c();
                nff.m((nff) l3.b, (String) zza);
                l2.c();
                rdf.m((rdf) l2.b, (nff) l3.a());
            }
            String str5 = rqfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    rg6 rg6Var = rqf.n;
                    Log.w(rg6Var.a, rg6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                rdf.n((rdf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (crf crfVar : list3) {
                    crfVar.getClass();
                    ldf l4 = ndf.l();
                    byte b = crfVar.e;
                    l4.c();
                    ndf.p((ndf) l4.b, b);
                    l4.c();
                    ndf.m((ndf) l4.b, (int) (crfVar.b - crfVar.d));
                    Integer num = crfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        ndf.n((ndf) l4.b, intValue);
                    }
                    Boolean bool = crfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        ndf.o((ndf) l4.b, booleanValue);
                    }
                    arrayList.add((ndf) l4.a());
                }
                l2.c();
                rdf.o((rdf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (wed wedVar : list2) {
                    wedVar.getClass();
                    ydf l5 = aef.l();
                    l5.c();
                    aef.m((aef) l5.b, (int) (wedVar.b - wedVar.c));
                    byte b2 = wedVar.a;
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
                    aef.n((aef) l5.b, i3);
                    arrayList2.add((aef) l5.a());
                }
                i = 1;
                l2.c();
                rdf.q((rdf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (sif sifVar : list) {
                    String str6 = sifVar.a;
                    hdf l6 = jdf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5);
                                int i6 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52);
                                int i62 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522);
                                int i622 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222);
                                int i6222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222);
                                int i62222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222);
                                int i622222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222);
                                int i6222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222222);
                                int i62222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222222);
                                int i622222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222222);
                                int i6222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222222222);
                                int i62222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222222222);
                                int i622222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222222222);
                                int i6222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222222222222);
                                int i62222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222222222222);
                                int i622222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222222222222);
                                int i6222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222222222222222);
                                int i62222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222222222222222);
                                int i622222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i52222222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i62222222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i72222222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i72222222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i522222222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i622222222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i722222222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i722222222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                jdf.q((jdf) l6.b, i2);
                                int i5222222222222222222222 = (int) sifVar.b;
                                l6.c();
                                jdf.m((jdf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = sifVar.c;
                                l6.c();
                                jdf.n((jdf) l6.b, i6222222222222222222222);
                                l6.c();
                                jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                                int i7222222222222222222222 = (int) (sifVar.e - sifVar.f);
                                l6.c();
                                jdf.p((jdf) l6.b, i7222222222222222222222);
                                arrayList3.add((jdf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    jdf.q((jdf) l6.b, i2);
                    int i52222222222222222222222 = (int) sifVar.b;
                    l6.c();
                    jdf.m((jdf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = sifVar.c;
                    l6.c();
                    jdf.n((jdf) l6.b, i62222222222222222222222);
                    l6.c();
                    jdf.o((jdf) l6.b, (int) (sifVar.d - sifVar.f));
                    int i72222222222222222222222 = (int) (sifVar.e - sifVar.f);
                    l6.c();
                    jdf.p((jdf) l6.b, i72222222222222222222222);
                    arrayList3.add((jdf) l6.a());
                    m = m;
                    i4 = 2;
                }
                cdfVar = m;
                l2.c();
                rdf.p((rdf) l2.b, arrayList3);
            } else {
                cdfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ifd ifdVar : map.values()) {
                    ifdVar.getClass();
                    tdf l7 = vdf.l();
                    byte b3 = ifdVar.e;
                    l7.c();
                    vdf.p((vdf) l7.b, b3);
                    int i8 = ifdVar.d.get();
                    l7.c();
                    vdf.m((vdf) l7.b, i8);
                    int i9 = (int) (ifdVar.a - ifdVar.c);
                    l7.c();
                    vdf.n((vdf) l7.b, i9);
                    l7.c();
                    vdf.o((vdf) l7.b, (int) (ifdVar.b - ifdVar.c));
                    arrayList4.add((vdf) l7.a());
                }
                l2.c();
                rdf.r((rdf) l2.b, arrayList4);
            }
            cdfVar.c();
            edf.q((edf) cdfVar.b, (rdf) l2.a());
            rqfVar.f.a((edf) cdfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(y39.a(cls))) {
            Object a = ((ar2) this.f).a(cls);
            if (!cls.equals(s19.class)) {
                return a;
            }
            s19 s19Var = (s19) a;
            return new Object();
        }
        vd8.f(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final int b(long j) {
        long[] jArr = (long[]) this.c;
        int b = egc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Set c(y39 y39Var) {
        if (((Set) this.e).contains(y39Var)) {
            return ((ar2) this.f).c(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final k09 d(Class cls) {
        return g(y39.a(cls));
    }

    public final byte[] e() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = y0d.b;
        BigInteger bigInteger3 = y0d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = y0d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = y0d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = y0d.d(b2, bArr2, bArr3);
                byte[] d2 = y0d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                ed4.b("wear-auth: built answer; session " + y0d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            wd6.i("peer pubkey out of range");
            return null;
        }
        llb.g("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final dx7 f(y39 y39Var) {
        if (((Set) this.d).contains(y39Var)) {
            return ((ar2) this.f).f(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final k09 g(y39 y39Var) {
        if (((Set) this.c).contains(y39Var)) {
            return ((ar2) this.f).g(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 4:
                return new dd3((Executor) ((j09) this.b).mo8get(), (gi7) ((j09) this.c).mo8get(), (cn3) ((er9) this.d).mo8get(), (uv9) ((j09) this.e).mo8get(), (uv9) ((j09) this.f).mo8get());
            case 9:
                return new pd9((pvb) ((i09) this.b).mo8get(), (vj4) ((h44) this.c).b, (sr) ((i09) this.d).mo8get(), (rd9) ((i09) this.e).mo8get(), (qfa) ((i09) this.f).mo8get());
            default:
                return new rda((mj4) ((h44) this.b).b, (vj4) ((h44) this.c).b, (uea) ((i09) this.d).mo8get(), (j54) ((i09) this.e).mo8get(), (xx2) ((h44) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final Object h(y39 y39Var) {
        if (((Set) this.b).contains(y39Var)) {
            return ((ar2) this.f).h(y39Var);
        }
        vd8.f(y39Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final long i(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final int i0() {
        return 0;
    }

    public final lqd j() {
        String str;
        String str2;
        r0f.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        D("actionToken", (String) this.f);
        String str3 = (String) this.c;
        String str4 = null;
        if (str3 == null) {
            str = null;
        } else {
            str = new String(str3);
        }
        if (str == null) {
            this.c = "AssistAction";
            D("name", "AssistAction");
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
            D("url", str2);
        }
        r0f.i((String) this.c, "setObject is required before calling build().");
        r0f.i((String) this.d, "setObject is required before calling build().");
        return new lqd("AssistAction", (String) this.c, (String) this.d, null, new skd(), (String) this.e, (Bundle) this.b);
    }

    public final void k(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                k(viewGroup.getChildAt(i));
            }
        }
    }

    public final dx7 l(Class cls) {
        return f(y39.a(cls));
    }

    @Override
    public final List m(long j) {
        ze3[] ze3VarArr;
        kac kacVar = (kac) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        kacVar.g(j, kacVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        kacVar.i(j, false, kacVar.h, treeMap);
        kacVar.h(j, (Map) this.d, hashMap, kacVar.h, treeMap);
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
                nac nacVar = (nac) hashMap.get(pair.first);
                nacVar.getClass();
                arrayList2.add(new x43(null, null, null, decodeByteArray, nacVar.c, 0, nacVar.e, nacVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, nacVar.f, nacVar.g, false, -16777216, nacVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            nac nacVar2 = (nac) hashMap.get(entry.getKey());
            nacVar2.getClass();
            w43 w43Var = (w43) entry.getValue();
            CharSequence charSequence = w43Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ze3 ze3Var : (ze3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ze3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ze3Var), spannableStringBuilder.getSpanEnd(ze3Var), (CharSequence) "");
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
            float f = nacVar2.c;
            int i10 = nacVar2.d;
            w43Var.e = f;
            w43Var.f = i10;
            w43Var.g = nacVar2.e;
            w43Var.h = nacVar2.b;
            w43Var.l = nacVar2.f;
            float f2 = nacVar2.i;
            int i11 = nacVar2.h;
            w43Var.k = f2;
            w43Var.j = i11;
            w43Var.p = nacVar2.j;
            arrayList2.add(w43Var.a());
        }
        return arrayList2;
    }

    public final void n(yt2 yt2Var) {
        st stVar = (st) this.b;
        r25 r25Var = new r25(this, yt2Var);
        stVar.getClass();
        r0f.e("getMapAsync() must be called on the main thread");
        m1c m1cVar = (m1c) stVar.b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var != null) {
            er9Var.s(r25Var);
        } else {
            ((ArrayList) m1cVar.h).add(r25Var);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((ww9) this.f).d;
        yw9 yw9Var = (yw9) this.e;
        yw9 yw9Var2 = (yw9) this.c;
        yw9 yw9Var3 = (yw9) this.d;
        boolean isAttachedToWindow = ((m2a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = b00.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            yw9Var2.e(false, isAttachedToWindow);
            yw9Var3.e(false, isAttachedToWindow);
            yw9Var.e(true, isAttachedToWindow);
            hl.U3(yw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            yw9Var2.e(true, isAttachedToWindow);
            yw9Var3.e(false, isAttachedToWindow);
            yw9Var.e(false, isAttachedToWindow);
            hl.U3(yw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            yw9Var3.c(xd6.a0("UpToFileSize", null, 2131743470, hl.j0(j, true, false)), false, true);
            yw9Var2.e(false, isAttachedToWindow);
            yw9Var3.e(true, isAttachedToWindow);
            yw9Var.e(false, isAttachedToWindow);
            hl.U3(yw9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.b0().c = j;
            saveToGallerySettingsActivity.c0();
        }
    }

    @Override
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        mj4 mj4Var = (mj4) this.c;
        mj4Var.a();
        Context context = mj4Var.a;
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

    public final jjb s(int i) {
        jjb jjbVar;
        HashMap hashMap = (HashMap) this.c;
        jjb jjbVar2 = (jjb) hashMap.get(Integer.valueOf(i));
        if (jjbVar2 != null) {
            return jjbVar2;
        }
        final uh2 uh2Var = (uh2) this.e;
        uh2Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            jjbVar = new jjb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    uh2 uh2Var2 = uh2Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return vc3.e((Class) obj, uh2Var2);
                                        case 1:
                                            return vc3.e((Class) obj, uh2Var2);
                                        case 2:
                                            return vc3.e((Class) obj, uh2Var2);
                                        default:
                                            return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                                    }
                                }
                            };
                        } else {
                            wd6.i(jl9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        jjbVar = new tc3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(z17.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(z17.class);
                    jjbVar = new jjb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            uh2 uh2Var2 = uh2Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return vc3.e((Class) obj, uh2Var2);
                                case 1:
                                    return vc3.e((Class) obj, uh2Var2);
                                case 2:
                                    return vc3.e((Class) obj, uh2Var2);
                                default:
                                    return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(z17.class);
                jjbVar = new jjb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        uh2 uh2Var2 = uh2Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return vc3.e((Class) obj, uh2Var2);
                            case 1:
                                return vc3.e((Class) obj, uh2Var2);
                            case 2:
                                return vc3.e((Class) obj, uh2Var2);
                            default:
                                return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(z17.class);
            jjbVar = new jjb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    uh2 uh2Var2 = uh2Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return vc3.e((Class) obj, uh2Var2);
                        case 1:
                            return vc3.e((Class) obj, uh2Var2);
                        case 2:
                            return vc3.e((Class) obj, uh2Var2);
                        default:
                            return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), jjbVar);
        return jjbVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km2.v(int, int, android.content.Intent):void");
    }

    public final void w() {
        st stVar = (st) this.b;
        m1c m1cVar = (m1c) stVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            m1cVar.getClass();
            m1cVar.f(new jbd(m1cVar, (byte) 0));
            if (((er9) m1cVar.b) == null) {
                m1c.d(stVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        m1c m1cVar = (m1c) ((st) this.b).b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var != null) {
            try {
                q5f q5fVar = (q5f) er9Var.c;
                q5fVar.V(q5fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                p4d.k(e);
                return;
            }
        }
        while (!((LinkedList) m1cVar.c).isEmpty() && ((jbd) ((LinkedList) m1cVar.c).getLast()).a() >= 1) {
            ((LinkedList) m1cVar.c).removeLast();
        }
    }

    public final void z() {
        m1c m1cVar = (m1c) ((st) this.b).b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var != null) {
            try {
                q5f q5fVar = (q5f) er9Var.c;
                q5fVar.V(q5fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                p4d.k(e);
                return;
            }
        }
        while (!((LinkedList) m1cVar.c).isEmpty() && ((jbd) ((LinkedList) m1cVar.c).getLast()).a() >= 5) {
            ((LinkedList) m1cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void X(float f, int i) {
    }

    public km2(Object obj, Object obj2, Object obj3, Object obj4, j09 j09Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = j09Var;
    }

    public km2(mfe mfeVar, xfd xfdVar, String str) {
        this.a = (byte) 23;
        this.b = mfeVar;
        this.c = xfdVar;
        this.d = str;
        this.f = new a8e(this, (byte) 5);
    }

    public km2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = zp3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public km2(Context context) {
        this(context, new ko5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public km2(Context context, mj4 mj4Var, vj4 vj4Var, ep epVar, ei7 ei7Var) {
        this.a = (byte) 5;
        this.b = new y15(context, sb4.t, wn.g, x15.c);
        this.c = mj4Var;
        this.d = vj4Var;
        this.e = epVar;
        this.f = ei7Var;
    }

    public km2(Context context, ko5 ko5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = ko5Var;
        J();
    }

    public km2(pq2 pq2Var, ar2 ar2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<cf3> set = pq2Var.c;
        Set set2 = pq2Var.g;
        for (cf3 cf3Var : set) {
            byte b = cf3Var.c;
            byte b2 = cf3Var.b;
            boolean z = b == 0;
            y39 y39Var = cf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(y39Var);
                } else {
                    hashSet.add(y39Var);
                }
            } else if (b == 2) {
                hashSet3.add(y39Var);
            } else if (b2 == 2) {
                hashSet5.add(y39Var);
            } else {
                hashSet2.add(y39Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(y39.a(s19.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ar2Var;
    }

    public km2(kac kacVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = kacVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        kacVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public km2(Activity activity, WallpapersListActivity wallpapersListActivity, d0d d0dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = d0dVar;
    }

    public km2(byte b, boolean z) {
        this.a = b;
    }

    public km2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public km2(dv1 dv1Var) {
        this.a = (byte) 2;
        this.f = dv1Var;
        v43 v43Var = v43.h;
        this.d = new fm0(0, this, v43Var, 320L, true);
        this.e = new fm0(1, this, v43Var, 320L, true);
    }

    public km2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public km2(ww9 ww9Var, m2a m2aVar, yw9 yw9Var, yw9 yw9Var2, yw9 yw9Var3) {
        this.a = (byte) 12;
        this.f = ww9Var;
        this.b = m2aVar;
        this.c = yw9Var;
        this.d = yw9Var2;
        this.e = yw9Var3;
    }

    public km2(pb3 pb3Var, jnf jnfVar) {
        this.a = (byte) 3;
        this.b = pb3Var;
        this.f = jnfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
