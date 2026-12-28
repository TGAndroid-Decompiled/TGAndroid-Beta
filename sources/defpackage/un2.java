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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;
public final class un2 implements m59, kq5, wi7, l59, rj9, ms2, z6a, nmb {
    public static final u07 h = new u07((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public un2(int[] iArr, int i, o68[] o68VarArr) {
        tn2 tn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = o68VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int w = (w(Color.red(i4), 8, 5) << 10) | (w(Color.green(i4), 8, 5) << 5) | w(Color.blue(i4), 8, 5);
            iArr[i3] = w;
            iArr2[w] = iArr2[w] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(w((i6 >> 10) & 31, 5, 8), w((i6 >> 5) & 31, 5, 8), w(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                ro2.j(rgb, fArr);
                if (L(fArr)) {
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
                ((ArrayList) this.d).add(new q68(Color.rgb(w((i10 >> 10) & 31, 5, 8), w((i10 >> 5) & 31, 5, 8), w(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new tn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (tn2Var = (tn2) priorityQueue.poll()) != null) {
            int i11 = tn2Var.b;
            int i12 = tn2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            un2 un2Var = tn2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = tn2Var.e - tn2Var.d;
                int i14 = tn2Var.g - tn2Var.f;
                int i15 = tn2Var.i - tn2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) un2Var.b;
                int[] iArr5 = (int[]) un2Var.c;
                v(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, tn2Var.b + 1);
                v(i2, i12, tn2Var.b, iArr4);
                int i16 = tn2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = tn2Var.b;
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
                tn2 tn2Var2 = new tn2(un2Var, i12 + 1, tn2Var.b);
                tn2Var.b = i12;
                tn2Var.a();
                priorityQueue.offer(tn2Var2);
                priorityQueue.offer(tn2Var);
            } else {
                vce.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            tn2 tn2Var3 = (tn2) it.next();
            un2 un2Var2 = tn2Var3.j;
            int[] iArr6 = (int[]) un2Var2.b;
            int[] iArr7 = (int[]) un2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = tn2Var3.a; i24 <= tn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            q68 q68Var = new q68(Color.rgb(w(Math.round(i20 / f), 5, 8), w(Math.round(i22 / f), 5, 8), w(Math.round(i23 / f), 5, 8)), i21);
            if (!L(q68Var.b())) {
                arrayList.add(q68Var);
            }
        }
        this.d = arrayList;
    }

    public static void O(un2 un2Var, xji xjiVar) {
        mji P;
        byte b = xjiVar.e;
        if (b == 2 && ((mji) un2Var.e) != null) {
            un2Var.Q();
        }
        if (b == 2) {
            P = new mji((j8h) un2Var.b, (String) un2Var.d);
            un2Var.e = P;
        } else {
            P = un2Var.P();
            un2Var.e = P;
        }
        dvh.h(P);
        xjiVar.d = P.h;
        P.b.add(xjiVar);
    }

    public static Exception s(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void v(int i, int i2, int i3, int[] iArr) {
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

    public static int w(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    public final void A() {
        ts2 ts2Var = (ts2) ((u6a) this.b).b;
        y7g y7gVar = (y7g) ts2Var.a;
        if (y7gVar != null) {
            try {
                lyh lyhVar = (lyh) y7gVar.c;
                lyhVar.V(lyhVar.R(), 5);
                return;
            } catch (RemoteException e) {
                i1g.i(e);
                return;
            }
        }
        while (!((LinkedList) ts2Var.b).isEmpty() && ((n4g) ((LinkedList) ts2Var.b).getLast()).a() >= 1) {
            ((LinkedList) ts2Var.b).removeLast();
        }
    }

    public final void B() {
        if (((wg3) this.f).x) {
            ((Executor) this.b).execute(new ed3((taf) this.c, (byte) 4));
            mb3.c();
            return;
        }
        ((qaf) this.d).f(new pg3((wg3) this.f, (byte) 3), true);
    }

    public final void C() {
        ts2 ts2Var = (ts2) ((u6a) this.b).b;
        y7g y7gVar = (y7g) ts2Var.a;
        if (y7gVar != null) {
            try {
                lyh lyhVar = (lyh) y7gVar.c;
                lyhVar.V(lyhVar.R(), 4);
                return;
            } catch (RemoteException e) {
                i1g.i(e);
                return;
            }
        }
        while (!((LinkedList) ts2Var.b).isEmpty() && ((n4g) ((LinkedList) ts2Var.b).getLast()).a() >= 5) {
            ((LinkedList) ts2Var.b).removeLast();
        }
    }

    public final void D() {
        ts2 ts2Var = (ts2) ((u6a) this.b).b;
        ts2Var.getClass();
        ts2Var.u(new n4g(ts2Var, (byte) 1));
    }

    public final synchronized void E(aye ayeVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        ur a = ((aye) this.f).a();
        if (!Objects.equals(ayeVar.b, ((aye) this.d).b)) {
            String n = sm7.n(ayeVar.b);
            if (n == null || sm7.i(n)) {
                z2 = true;
            }
            evh.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(ayeVar.c, ((aye) this.d).c)) {
            a.t(ayeVar.c);
        }
        int i = ayeVar.a;
        aye ayeVar2 = (aye) this.d;
        if (i != ayeVar2.a) {
            a.a = i;
        }
        int i2 = ayeVar.d;
        if (i2 != ayeVar2.d) {
            a.b = i2;
        }
        aye e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((aye) this.d).equals((aye) this.f)) {
            ((cpb) this.c).f(new b04(this, e, (byte) 15));
        }
    }

    public final void F() {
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
            eg8 eg8Var = new eg8(2, false, false, null);
            eg8Var.I = false;
            eg8Var.b0 = new x6b(this, (byte) 9);
            wallpapersListActivity.presentFragment(eg8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    @Override
    public final long G(int i) {
        return ((long[]) this.c)[i];
    }

    public final void H(String str, String... strArr) {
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
                    bai.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        bai.a(sb2.toString());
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
                    bai.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        bai.a("String array is empty and is ignored by put method.");
    }

    public final Task I() {
        Task forException;
        int i;
        boolean t = t();
        if (t && ((im7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zy7("Firebase-Messaging-Network-Io"));
            return ((ln4) ((mn4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final un2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    un2 un2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(un2.s(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dn4 dn4Var = (dn4) un2Var.c;
                            dn4Var.a();
                            sn4 sn4Var = dn4Var.c;
                            String str3 = sn4Var.a;
                            dn4Var.a();
                            ch9 ch9Var = new ch9(im7.b(dn4Var), sn4Var.b, str3, str, str2);
                            hf4 hf4Var = (hf4) un2Var.b;
                            xee b2 = yee.b();
                            b2.c = new sc4[]{ang.a};
                            b2.a = new ck9(hf4Var, ch9Var, false, (byte) 26);
                            b2.d = (char) 39001;
                            return hf4Var.e(0, b2.a()).continueWith(executorService, new kd3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(un2.s(task));
                            }
                            return ((ln4) ((mn4) un2Var.d)).e().continueWithTask(executorService, new kd3(un2Var, ((bc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final un2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    un2 un2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(un2.s(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dn4 dn4Var = (dn4) un2Var.c;
                            dn4Var.a();
                            sn4 sn4Var = dn4Var.c;
                            String str3 = sn4Var.a;
                            dn4Var.a();
                            ch9 ch9Var = new ch9(im7.b(dn4Var), sn4Var.b, str3, str, str2);
                            hf4 hf4Var = (hf4) un2Var.b;
                            xee b2 = yee.b();
                            b2.c = new sc4[]{ang.a};
                            b2.a = new ck9(hf4Var, ch9Var, false, (byte) 26);
                            b2.d = (char) 39001;
                            return hf4Var.e(0, b2.a()).continueWith(executorService, new kd3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(un2.s(task));
                            }
                            return ((ln4) ((mn4) un2Var.d)).e().continueWithTask(executorService, new kd3(un2Var, ((bc0) task.getResult()).a));
                    }
                }
            });
        }
        qq qqVar = (qq) this.e;
        String b = im7.b((dn4) qqVar.a);
        Bundle bundle = new Bundle();
        try {
            qqVar.m(b, bundle, t);
            gy9 gy9Var = (gy9) qqVar.c;
            cs3 cs3Var = cs3.d;
            zii ziiVar = gy9Var.c;
            if (ziiVar.b() < 12000000) {
                if (ziiVar.a() != 0) {
                    Task d = gy9Var.d(bundle);
                    ?? obj = new Object();
                    obj.a = gy9Var;
                    obj.b = bundle;
                    forException = d.continueWithTask(cs3Var, obj);
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                iii t2 = iii.t(gy9Var.b);
                synchronized (t2) {
                    i = t2.a;
                    t2.a = i + 1;
                }
                forException = t2.u(new edi(i, 1, bundle, (byte) 1)).continueWith(cs3Var, byf.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new lc((byte) 1), new fn4(qqVar));
    }

    public final void J() {
        td3 td3Var = (td3) this.b;
        synchronized (td3Var) {
            td3Var.d = true;
        }
    }

    public final Set K(Class cls) {
        return d(z89.a(cls));
    }

    public final boolean L(float[] fArr) {
        o68[] o68VarArr = (o68[]) this.e;
        if (o68VarArr != null && o68VarArr.length > 0) {
            for (o68 o68Var : o68VarArr) {
                o68Var.getClass();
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

    public final void M(Uri uri) {
        c1h c1hVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            N();
        } else if (!uri.equals((Uri) this.d)) {
            N();
            this.d = uri;
            xs5 xs5Var = (xs5) this.c;
            int i2 = xs5Var.b;
            if (i2 != 0 && (i = xs5Var.c) != 0) {
                c1hVar = new c1h(context, i2, i, this);
                this.e = c1hVar;
            } else {
                c1hVar = new c1h(context, 0, 0, this);
                this.e = c1hVar;
            }
            Uri uri2 = (Uri) this.d;
            dvh.h(uri2);
            c1hVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void N() {
        c1h c1hVar = (c1h) this.e;
        if (c1hVar != null) {
            c1hVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final mji P() {
        if (((mji) this.e) == null) {
            mji mjiVar = new mji((j8h) this.b, (String) this.d);
            this.e = mjiVar;
            mjiVar.b(1);
        }
        return (mji) this.e;
    }

    public final void Q() {
        int i;
        z5i z5iVar;
        int i2;
        int i3;
        long j;
        mji mjiVar = (mji) this.e;
        if (mjiVar != null) {
            Map map = mjiVar.e;
            List<nbi> list = mjiVar.d;
            List<a8g> list2 = mjiVar.c;
            List<xji> list3 = mjiVar.b;
            cf1 cf1Var = mjiVar.j;
            if (cf1Var != null) {
                cf1Var.l = null;
                mjiVar.j = null;
            }
            long j2 = mjiVar.i;
            z5i m = b6i.m();
            m.c();
            b6i.t((b6i) m.b, j2);
            String str = mjiVar.l;
            if (str != null) {
                m.c();
                b6i.y((b6i) m.b, str);
            }
            String str2 = mjiVar.m;
            if (str2 != null) {
                m.c();
                b6i.u((b6i) m.b, str2);
            }
            i5i l = l5i.l();
            String str3 = mji.o;
            l.c();
            l5i.n((l5i) l.b, str3);
            String str4 = mjiVar.g;
            l.c();
            l5i.m((l5i) l.b, str4);
            m.c();
            b6i.r((b6i) m.b, (l5i) l.a());
            ny2 ny2Var = mjiVar.a;
            l6i l2 = n6i.l();
            Object zza = ny2Var.zza();
            if (zza != null) {
                h8i l3 = j8i.l();
                l3.c();
                j8i.m((j8i) l3.b, (String) zza);
                l2.c();
                n6i.m((n6i) l2.b, (j8i) l3.a());
            }
            String str5 = mjiVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    el6 el6Var = mji.n;
                    Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                n6i.n((n6i) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (xji xjiVar : list3) {
                    xjiVar.getClass();
                    i6i l4 = j6i.l();
                    byte b = xjiVar.e;
                    l4.c();
                    j6i.p((j6i) l4.b, b);
                    l4.c();
                    j6i.m((j6i) l4.b, (int) (xjiVar.b - xjiVar.d));
                    Integer num = xjiVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        j6i.n((j6i) l4.b, intValue);
                    }
                    Boolean bool = xjiVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        j6i.o((j6i) l4.b, booleanValue);
                    }
                    arrayList.add((j6i) l4.a());
                }
                l2.c();
                n6i.o((n6i) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (a8g a8gVar : list2) {
                    a8gVar.getClass();
                    u6i l5 = w6i.l();
                    l5.c();
                    w6i.m((w6i) l5.b, (int) (a8gVar.b - a8gVar.c));
                    byte b2 = a8gVar.a;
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
                    w6i.n((w6i) l5.b, i3);
                    arrayList2.add((w6i) l5.a());
                }
                i = 1;
                l2.c();
                n6i.q((n6i) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (nbi nbiVar : list) {
                    String str6 = nbiVar.a;
                    e6i l6 = g6i.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5);
                                int i6 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52);
                                int i62 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522);
                                int i622 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222);
                                int i6222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222);
                                int i62222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222);
                                int i622222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222);
                                int i6222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222222);
                                int i62222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222222);
                                int i622222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222222);
                                int i6222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222222222);
                                int i62222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222222222);
                                int i622222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222222222);
                                int i6222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222222222222);
                                int i62222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222222222222);
                                int i622222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222222222222);
                                int i6222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222222222222222);
                                int i62222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222222222222222);
                                int i622222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222222222222222);
                                int i6222222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i52222222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i52222222222222222222);
                                int i62222222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i62222222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i72222222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i72222222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i522222222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i522222222222222222222);
                                int i622222222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i622222222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i722222222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i722222222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                g6i.q((g6i) l6.b, i2);
                                int i5222222222222222222222 = (int) nbiVar.b;
                                l6.c();
                                g6i.m((g6i) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = nbiVar.c;
                                l6.c();
                                g6i.n((g6i) l6.b, i6222222222222222222222);
                                l6.c();
                                g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                                int i7222222222222222222222 = (int) (nbiVar.e - nbiVar.f);
                                l6.c();
                                g6i.p((g6i) l6.b, i7222222222222222222222);
                                arrayList3.add((g6i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    g6i.q((g6i) l6.b, i2);
                    int i52222222222222222222222 = (int) nbiVar.b;
                    l6.c();
                    g6i.m((g6i) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = nbiVar.c;
                    l6.c();
                    g6i.n((g6i) l6.b, i62222222222222222222222);
                    l6.c();
                    g6i.o((g6i) l6.b, (int) (nbiVar.d - nbiVar.f));
                    int i72222222222222222222222 = (int) (nbiVar.e - nbiVar.f);
                    l6.c();
                    g6i.p((g6i) l6.b, i72222222222222222222222);
                    arrayList3.add((g6i) l6.a());
                    m = m;
                    i4 = 2;
                }
                z5iVar = m;
                l2.c();
                n6i.p((n6i) l2.b, arrayList3);
            } else {
                z5iVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (l8g l8gVar : map.values()) {
                    l8gVar.getClass();
                    p6i l7 = r6i.l();
                    byte b3 = l8gVar.e;
                    l7.c();
                    r6i.p((r6i) l7.b, b3);
                    int i8 = l8gVar.d.get();
                    l7.c();
                    r6i.m((r6i) l7.b, i8);
                    int i9 = (int) (l8gVar.a - l8gVar.c);
                    l7.c();
                    r6i.n((r6i) l7.b, i9);
                    l7.c();
                    r6i.o((r6i) l7.b, (int) (l8gVar.b - l8gVar.c));
                    arrayList4.add((r6i) l7.a());
                }
                l2.c();
                n6i.r((n6i) l2.b, arrayList4);
            }
            z5iVar.c();
            b6i.q((b6i) z5iVar.b, (n6i) l2.a());
            mjiVar.f.a((b6i) z5iVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final List S(long j) {
        yh3[] yh3VarArr;
        q1f q1fVar = (q1f) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        q1fVar.g(j, q1fVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        q1fVar.i(j, false, q1fVar.h, treeMap);
        q1fVar.h(j, (Map) this.d, hashMap, q1fVar.h, treeMap);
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
                t1f t1fVar = (t1f) hashMap.get(pair.first);
                t1fVar.getClass();
                arrayList2.add(new j63(null, null, null, decodeByteArray, t1fVar.c, 0, t1fVar.e, t1fVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, t1fVar.f, t1fVar.g, false, -16777216, t1fVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            t1f t1fVar2 = (t1f) hashMap.get(entry.getKey());
            t1fVar2.getClass();
            i63 i63Var = (i63) entry.getValue();
            CharSequence charSequence = i63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (yh3 yh3Var : (yh3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), yh3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(yh3Var), spannableStringBuilder.getSpanEnd(yh3Var), (CharSequence) "");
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
            float f = t1fVar2.c;
            int i10 = t1fVar2.d;
            i63Var.e = f;
            i63Var.f = i10;
            i63Var.g = t1fVar2.e;
            i63Var.h = t1fVar2.b;
            i63Var.l = t1fVar2.f;
            float f2 = t1fVar2.i;
            int i11 = t1fVar2.h;
            i63Var.k = f2;
            i63Var.j = i11;
            i63Var.p = t1fVar2.j;
            arrayList2.add(i63Var.a());
        }
        return arrayList2;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.f;
        if (!launchActivity.isFinishing()) {
            qk.r0((e) h50.g(1, launchActivity.h0), null, ki6.M0(2131748717, null), null);
        }
        try {
            ((j66) this.b).run();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(z89.a(cls))) {
            Object b = ((ms2) this.f).b(cls);
            if (!cls.equals(r69.class)) {
                return b;
            }
            r69 r69Var = (r69) b;
            return new Object();
        }
        dm9.c(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final void c() {
        nm.i3(new oj9((Runnable) this.b, (u41) this.c, (Context) this.d, (wie) this.e, (byte) 2), 200L);
    }

    @Override
    public final Set d(z89 z89Var) {
        if (((Set) this.e).contains(z89Var)) {
            return ((ms2) this.f).d(z89Var);
        }
        dm9.c(z89Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final n59 e(Class cls) {
        return h(z89.a(cls));
    }

    @Override
    public final v28 f(z89 z89Var) {
        if (((Set) this.d).contains(z89Var)) {
            return ((ms2) this.f).f(z89Var);
        }
        dm9.c(z89Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.c;
        int b = t7f.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 4:
                return new kf3((Executor) ((m59) this.b).mo6get(), (km7) ((m59) this.c).mo6get(), (bl2) ((wa7) this.d).mo6get(), (h0a) ((m59) this.e).mo6get(), (h0a) ((m59) this.f).mo6get());
            case 12:
                return new fi9((tme) ((l59) this.b).mo6get(), (mn4) ((yd3) this.c).b, (dt) ((l59) this.d).mo6get(), (hi9) ((l59) this.e).mo6get(), (dka) ((l59) this.f).mo6get());
            default:
                return new eia((dn4) ((yd3) this.b).b, (mn4) ((yd3) this.c).b, (hja) ((l59) this.d).mo6get(), (d84) ((l59) this.e).mo6get(), (hz2) ((yd3) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final n59 h(z89 z89Var) {
        if (((Set) this.c).contains(z89Var)) {
            return ((ms2) this.f).h(z89Var);
        }
        dm9.c(z89Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object i(z89 z89Var) {
        if (((Set) this.b).contains(z89Var)) {
            return ((ms2) this.f).i(z89Var);
        }
        dm9.c(z89Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final void j() {
        nm.i3(new e89((Runnable) this.b, (u41) this.c, (byte) 16), 200L);
    }

    @Override
    public final void k() {
        ((Runnable) this.f).run();
    }

    public final byte[] l() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = cuf.b;
        BigInteger bigInteger3 = cuf.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = cuf.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = cuf.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = cuf.d(b2, bArr2, bArr3);
                byte[] d2 = cuf.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                tg4.b("wear-auth: built answer; session " + cuf.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            ji6.l("peer pubkey out of range");
            return null;
        }
        vce.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final ljg m() {
        String str;
        String str2;
        dvh.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        H("actionToken", (String) this.f);
        String str3 = (String) this.c;
        String str4 = null;
        if (str3 == null) {
            str = null;
        } else {
            str = new String(str3);
        }
        if (str == null) {
            this.c = "AssistAction";
            H("name", "AssistAction");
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
            H("url", str2);
        }
        dvh.i((String) this.c, "setObject is required before calling build().");
        dvh.i((String) this.d, "setObject is required before calling build().");
        return new ljg("AssistAction", (String) this.c, (String) this.d, null, new tdg(), (String) this.e, (Bundle) this.b);
    }

    public final void n(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                n(viewGroup.getChildAt(i));
            }
        }
    }

    @Override
    public final int n0() {
        return ((long[]) this.c).length;
    }

    @Override
    public final void o(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) ((va3) this.f).e;
        l1a l1aVar = (l1a) this.e;
        l1a l1aVar2 = (l1a) this.c;
        l1a l1aVar3 = (l1a) this.d;
        boolean isAttachedToWindow = ((a7a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = h50.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            l1aVar2.e(false, isAttachedToWindow);
            l1aVar3.e(false, isAttachedToWindow);
            l1aVar.e(true, isAttachedToWindow);
            nm.Y3(l1aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            l1aVar2.e(true, isAttachedToWindow);
            l1aVar3.e(false, isAttachedToWindow);
            l1aVar.e(false, isAttachedToWindow);
            nm.Y3(l1aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            l1aVar3.c(ki6.a0("UpToFileSize", null, 2131743272, nm.j0(j, true, false)), false, true);
            l1aVar2.e(false, isAttachedToWindow);
            l1aVar3.e(true, isAttachedToWindow);
            l1aVar.e(false, isAttachedToWindow);
            nm.Y3(l1aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.k0().c = j;
            saveToGallerySettingsActivity.l0();
        }
    }

    @Override
    public final void p(boolean z) {
        try {
            ((j66) this.b).run();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (((boolean[]) this.c)[0]) {
            return;
        }
        yv1 yv1Var = new yv1((Bundle) this.d);
        dwb dwbVar = (dwb) this.e;
        if (dwbVar instanceof hwb) {
            yv1Var.h6 = dwbVar;
        }
        ((ActionBarLayout) ((LaunchActivity) this.f).O()).S(yv1Var);
    }

    public final v28 q(Class cls) {
        return f(z89.a(cls));
    }

    public final void r(ov2 ov2Var) {
        u6a u6aVar = (u6a) this.b;
        l85 l85Var = new l85(this, ov2Var);
        u6aVar.getClass();
        dvh.e("getMapAsync() must be called on the main thread");
        ts2 ts2Var = (ts2) u6aVar.b;
        y7g y7gVar = (y7g) ts2Var.a;
        if (y7gVar != null) {
            y7gVar.a(l85Var);
        } else {
            ((ArrayList) ts2Var.h).add(l85Var);
        }
    }

    public final boolean t() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        dn4 dn4Var = (dn4) this.c;
        dn4Var.a();
        Context context = dn4Var.a;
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

    public final qnb u(int i) {
        qnb qnbVar;
        HashMap hashMap = (HashMap) this.c;
        qnb qnbVar2 = (qnb) hashMap.get(Integer.valueOf(i));
        if (qnbVar2 != null) {
            return qnbVar2;
        }
        final fj2 fj2Var = (fj2) this.e;
        fj2Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            qnbVar = new qnb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    fj2 fj2Var2 = fj2Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return af3.e((Class) obj, fj2Var2);
                                        case 1:
                                            return af3.e((Class) obj, fj2Var2);
                                        case 2:
                                            return af3.e((Class) obj, fj2Var2);
                                        default:
                                            return new u49(fj2Var2, (td3) ((un2) obj).b);
                                    }
                                }
                            };
                        } else {
                            ji6.l(emb.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        qnbVar = new ye3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(z57.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(z57.class);
                    qnbVar = new qnb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            fj2 fj2Var2 = fj2Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return af3.e((Class) obj, fj2Var2);
                                case 1:
                                    return af3.e((Class) obj, fj2Var2);
                                case 2:
                                    return af3.e((Class) obj, fj2Var2);
                                default:
                                    return new u49(fj2Var2, (td3) ((un2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(z57.class);
                qnbVar = new qnb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        fj2 fj2Var2 = fj2Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return af3.e((Class) obj, fj2Var2);
                            case 1:
                                return af3.e((Class) obj, fj2Var2);
                            case 2:
                                return af3.e((Class) obj, fj2Var2);
                            default:
                                return new u49(fj2Var2, (td3) ((un2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(z57.class);
            qnbVar = new qnb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    fj2 fj2Var2 = fj2Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return af3.e((Class) obj, fj2Var2);
                        case 1:
                            return af3.e((Class) obj, fj2Var2);
                        case 2:
                            return af3.e((Class) obj, fj2Var2);
                        default:
                            return new u49(fj2Var2, (td3) ((un2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), qnbVar);
        return qnbVar;
    }

    public final void x(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un2.x(int, int, android.content.Intent):void");
    }

    public final void z() {
        u6a u6aVar = (u6a) this.b;
        ts2 ts2Var = (ts2) u6aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            ts2Var.getClass();
            ts2Var.u(new n4g(ts2Var, (byte) 0));
            if (((y7g) ts2Var.a) == null) {
                ts2.t(u6aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override
    public final void y() {
    }

    public un2(byte b, boolean z) {
        this.a = b;
    }

    public un2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public un2(j8h j8hVar, y8g y8gVar, String str) {
        this.a = (byte) 27;
        this.b = j8hVar;
        this.c = y8gVar;
        this.d = str;
        this.f = new x6b(this, (byte) 24);
    }

    public un2(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = bt3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public un2(Context context) {
        this(context, new xs5(-1, 0, 0));
        this.a = (byte) 23;
    }

    public un2(Context context, dn4 dn4Var, mn4 mn4Var, qq qqVar, im7 im7Var) {
        this.a = (byte) 7;
        this.b = new t75(context, hf4.t, jp.g, s75.c);
        this.c = dn4Var;
        this.d = mn4Var;
        this.e = qqVar;
        this.f = im7Var;
    }

    public un2(Context context, xs5 xs5Var) {
        this.a = (byte) 23;
        this.b = context;
        this.c = xs5Var;
        N();
    }

    public un2(bs2 bs2Var, ms2 ms2Var) {
        this.a = (byte) 14;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<bi3> set = bs2Var.c;
        Set set2 = bs2Var.g;
        for (bi3 bi3Var : set) {
            byte b = bi3Var.c;
            byte b2 = bi3Var.b;
            boolean z = b == 0;
            z89 z89Var = bi3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(z89Var);
                } else {
                    hashSet.add(z89Var);
                }
            } else if (b == 2) {
                hashSet3.add(z89Var);
            } else if (b2 == 2) {
                hashSet5.add(z89Var);
            } else {
                hashSet2.add(z89Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(z89.a(r69.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ms2Var;
    }

    public un2(q1f q1fVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 19;
        this.b = q1fVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        q1fVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public un2(gt2 gt2Var, ze6 ze6Var, cpb cpbVar, aye ayeVar) {
        this.a = (byte) 6;
        this.b = ze6Var;
        this.c = cpbVar;
        this.d = ayeVar;
        this.f = ayeVar;
        this.e = new AtomicInteger();
    }

    public un2(Activity activity, WallpapersListActivity wallpapersListActivity, ktf ktfVar) {
        this.a = (byte) 20;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = ktfVar;
    }

    public un2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public un2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 21;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public un2(int i) {
        this.a = (byte) 22;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public un2(td3 td3Var, egi egiVar) {
        this.a = (byte) 3;
        this.b = td3Var;
        this.f = egiVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
