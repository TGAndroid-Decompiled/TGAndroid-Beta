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
public final class vn2 implements e79, mq5, bk7, d79, jl9, ns2, v8a, vob {
    public static final b27 h = new b27((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public vn2(int[] iArr, int i, g88[] g88VarArr) {
        un2 un2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = g88VarArr;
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
                so2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new i88(Color.rgb(w((i10 >> 10) & 31, 5, 8), w((i10 >> 5) & 31, 5, 8), w(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new un2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (un2Var = (un2) priorityQueue.poll()) != null) {
            int i11 = un2Var.b;
            int i12 = un2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            vn2 vn2Var = un2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = un2Var.e - un2Var.d;
                int i14 = un2Var.g - un2Var.f;
                int i15 = un2Var.i - un2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) vn2Var.b;
                int[] iArr5 = (int[]) vn2Var.c;
                v(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, un2Var.b + 1);
                v(i2, i12, un2Var.b, iArr4);
                int i16 = un2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = un2Var.b;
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
                un2 un2Var2 = new un2(vn2Var, i12 + 1, un2Var.b);
                un2Var.b = i12;
                un2Var.a();
                priorityQueue.offer(un2Var2);
                priorityQueue.offer(un2Var);
            } else {
                rfe.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            un2 un2Var3 = (un2) it.next();
            vn2 vn2Var2 = un2Var3.j;
            int[] iArr6 = (int[]) vn2Var2.b;
            int[] iArr7 = (int[]) vn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = un2Var3.a; i24 <= un2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            i88 i88Var = new i88(Color.rgb(w(Math.round(i20 / f), 5, 8), w(Math.round(i22 / f), 5, 8), w(Math.round(i23 / f), 5, 8)), i21);
            if (!L(i88Var.b())) {
                arrayList.add(i88Var);
            }
        }
        this.d = arrayList;
    }

    public static void O(vn2 vn2Var, rni rniVar) {
        gni P;
        byte b = rniVar.e;
        if (b == 2 && ((gni) vn2Var.e) != null) {
            vn2Var.Q();
        }
        if (b == 2) {
            P = new gni((dch) vn2Var.b, (String) vn2Var.d);
            vn2Var.e = P;
        } else {
            P = vn2Var.P();
            vn2Var.e = P;
        }
        ryh.h(P);
        rniVar.d = P.h;
        P.b.add(rniVar);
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
        us2 us2Var = (us2) ((p8a) this.b).b;
        sbg sbgVar = (sbg) us2Var.a;
        if (sbgVar != null) {
            try {
                e2i e2iVar = (e2i) sbgVar.c;
                e2iVar.V(e2iVar.R(), 5);
                return;
            } catch (RemoteException e) {
                i3g.k(e);
                return;
            }
        }
        while (!((LinkedList) us2Var.b).isEmpty() && ((h8g) ((LinkedList) us2Var.b).getLast()).a() >= 1) {
            ((LinkedList) us2Var.b).removeLast();
        }
    }

    public final void B() {
        if (((xg3) this.f).x) {
            ((Executor) this.b).execute(new fd3((pef) this.c, (byte) 4));
            nb3.c();
            return;
        }
        ((mef) this.d).f(new qg3((xg3) this.f, (byte) 3), true);
    }

    public final void C() {
        us2 us2Var = (us2) ((p8a) this.b).b;
        sbg sbgVar = (sbg) us2Var.a;
        if (sbgVar != null) {
            try {
                e2i e2iVar = (e2i) sbgVar.c;
                e2iVar.V(e2iVar.R(), 4);
                return;
            } catch (RemoteException e) {
                i3g.k(e);
                return;
            }
        }
        while (!((LinkedList) us2Var.b).isEmpty() && ((h8g) ((LinkedList) us2Var.b).getLast()).a() >= 5) {
            ((LinkedList) us2Var.b).removeLast();
        }
    }

    public final void D() {
        us2 us2Var = (us2) ((p8a) this.b).b;
        us2Var.getClass();
        us2Var.u(new h8g(us2Var, (byte) 1));
    }

    public final synchronized void E(d1f d1fVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        ur a = ((d1f) this.f).a();
        if (!Objects.equals(d1fVar.b, ((d1f) this.d).b)) {
            String n = xn7.n(d1fVar.b);
            if (n == null || xn7.i(n)) {
                z2 = true;
            }
            wyh.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(d1fVar.c, ((d1f) this.d).c)) {
            a.t(d1fVar.c);
        }
        int i = d1fVar.a;
        d1f d1fVar2 = (d1f) this.d;
        if (i != d1fVar2.a) {
            a.a = i;
        }
        int i2 = d1fVar.d;
        if (i2 != d1fVar2.d) {
            a.b = i2;
        }
        d1f e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((d1f) this.d).equals((d1f) this.f)) {
            ((krb) this.c).f(new c04(this, e, (byte) 15));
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
            wh8 wh8Var = new wh8(2, false, false, null);
            wh8Var.I = false;
            wh8Var.b0 = new q8b(this, (byte) 9);
            wallpapersListActivity.presentFragment(wh8Var);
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
                    tdi.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        tdi.a(sb2.toString());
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
                    tdi.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        tdi.a("String array is empty and is ignored by put method.");
    }

    public final Task I() {
        Task forException;
        int i;
        boolean t = t();
        if (t && ((nn7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new f08("Firebase-Messaging-Network-Io"));
            return ((mn4) ((nn4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final vn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    vn2 vn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.s(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            en4 en4Var = (en4) vn2Var.c;
                            en4Var.a();
                            tn4 tn4Var = en4Var.c;
                            String str3 = tn4Var.a;
                            en4Var.a();
                            ui9 ui9Var = new ui9(nn7.b(en4Var), tn4Var.b, str3, str, str2);
                            if4 if4Var = (if4) vn2Var.b;
                            the b2 = uhe.b();
                            b2.c = new tc4[]{qqg.a};
                            ?? obj = new Object();
                            obj.a = if4Var;
                            obj.b = ui9Var;
                            b2.a = obj;
                            b2.d = (char) 39001;
                            return if4Var.e(0, b2.a()).continueWith(executorService, new ld3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.s(task));
                            }
                            return ((mn4) ((nn4) vn2Var.d)).e().continueWithTask(executorService, new ld3(vn2Var, ((bc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final vn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    vn2 vn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.s(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            en4 en4Var = (en4) vn2Var.c;
                            en4Var.a();
                            tn4 tn4Var = en4Var.c;
                            String str3 = tn4Var.a;
                            en4Var.a();
                            ui9 ui9Var = new ui9(nn7.b(en4Var), tn4Var.b, str3, str, str2);
                            if4 if4Var = (if4) vn2Var.b;
                            the b2 = uhe.b();
                            b2.c = new tc4[]{qqg.a};
                            ?? obj = new Object();
                            obj.a = if4Var;
                            obj.b = ui9Var;
                            b2.a = obj;
                            b2.d = (char) 39001;
                            return if4Var.e(0, b2.a()).continueWith(executorService, new ld3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.s(task));
                            }
                            return ((mn4) ((nn4) vn2Var.d)).e().continueWithTask(executorService, new ld3(vn2Var, ((bc0) task.getResult()).a));
                    }
                }
            });
        }
        qq qqVar = (qq) this.e;
        String b = nn7.b((en4) qqVar.a);
        Bundle bundle = new Bundle();
        try {
            qqVar.m(b, bundle, t);
            zz9 zz9Var = (zz9) qqVar.c;
            ds3 ds3Var = ds3.d;
            tmi tmiVar = zz9Var.c;
            if (tmiVar.b() < 12000000) {
                if (tmiVar.a() != 0) {
                    forException = zz9Var.d(bundle).continueWithTask(ds3Var, new dfi(zz9Var, bundle));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                cmi t2 = cmi.t(zz9Var.b);
                synchronized (t2) {
                    i = t2.a;
                    t2.a = i + 1;
                }
                forException = t2.u(new ygi(i, 1, bundle, (byte) 1)).continueWith(ds3Var, v1g.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new lc((byte) 1), new gn4(qqVar));
    }

    public final void J() {
        ud3 ud3Var = (ud3) this.b;
        synchronized (ud3Var) {
            ud3Var.d = true;
        }
    }

    public final Set K(Class cls) {
        return d(sa9.a(cls));
    }

    public final boolean L(float[] fArr) {
        g88[] g88VarArr = (g88[]) this.e;
        if (g88VarArr != null && g88VarArr.length > 0) {
            for (g88 g88Var : g88VarArr) {
                g88Var.getClass();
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
        w4h w4hVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            N();
        } else if (!uri.equals((Uri) this.d)) {
            N();
            this.d = uri;
            zs5 zs5Var = (zs5) this.c;
            int i2 = zs5Var.b;
            if (i2 != 0 && (i = zs5Var.c) != 0) {
                w4hVar = new w4h(context, i2, i, this);
                this.e = w4hVar;
            } else {
                w4hVar = new w4h(context, 0, 0, this);
                this.e = w4hVar;
            }
            Uri uri2 = (Uri) this.d;
            ryh.h(uri2);
            w4hVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void N() {
        w4h w4hVar = (w4h) this.e;
        if (w4hVar != null) {
            w4hVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final gni P() {
        if (((gni) this.e) == null) {
            gni gniVar = new gni((dch) this.b, (String) this.d);
            this.e = gniVar;
            gniVar.b(1);
        }
        return (gni) this.e;
    }

    public final void Q() {
        int i;
        s9i s9iVar;
        int i2;
        int i3;
        long j;
        gni gniVar = (gni) this.e;
        if (gniVar != null) {
            Map map = gniVar.e;
            List<hfi> list = gniVar.d;
            List<ubg> list2 = gniVar.c;
            List<rni> list3 = gniVar.b;
            df1 df1Var = gniVar.j;
            if (df1Var != null) {
                df1Var.l = null;
                gniVar.j = null;
            }
            long j2 = gniVar.i;
            s9i m = u9i.m();
            m.c();
            u9i.t((u9i) m.b, j2);
            String str = gniVar.l;
            if (str != null) {
                m.c();
                u9i.y((u9i) m.b, str);
            }
            String str2 = gniVar.m;
            if (str2 != null) {
                m.c();
                u9i.u((u9i) m.b, str2);
            }
            b9i l = e9i.l();
            String str3 = gni.o;
            l.c();
            e9i.n((e9i) l.b, str3);
            String str4 = gniVar.g;
            l.c();
            e9i.m((e9i) l.b, str4);
            m.c();
            u9i.r((u9i) m.b, (e9i) l.a());
            py2 py2Var = gniVar.a;
            eai l2 = gai.l();
            Object zza = py2Var.zza();
            if (zza != null) {
                aci l3 = cci.l();
                l3.c();
                cci.m((cci) l3.b, (String) zza);
                l2.c();
                gai.m((gai) l2.b, (cci) l3.a());
            }
            String str5 = gniVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    zl6 zl6Var = gni.n;
                    Log.w(zl6Var.a, zl6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                gai.n((gai) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (rni rniVar : list3) {
                    rniVar.getClass();
                    aai l4 = cai.l();
                    byte b = rniVar.e;
                    l4.c();
                    cai.p((cai) l4.b, b);
                    l4.c();
                    cai.m((cai) l4.b, (int) (rniVar.b - rniVar.d));
                    Integer num = rniVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        cai.n((cai) l4.b, intValue);
                    }
                    Boolean bool = rniVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        cai.o((cai) l4.b, booleanValue);
                    }
                    arrayList.add((cai) l4.a());
                }
                l2.c();
                gai.o((gai) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (ubg ubgVar : list2) {
                    ubgVar.getClass();
                    nai l5 = pai.l();
                    l5.c();
                    pai.m((pai) l5.b, (int) (ubgVar.b - ubgVar.c));
                    byte b2 = ubgVar.a;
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
                    pai.n((pai) l5.b, i3);
                    arrayList2.add((pai) l5.a());
                }
                i = 1;
                l2.c();
                gai.q((gai) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (hfi hfiVar : list) {
                    String str6 = hfiVar.a;
                    x9i l6 = z9i.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5);
                                int i6 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52);
                                int i62 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522);
                                int i622 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222);
                                int i6222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222);
                                int i62222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222);
                                int i622222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222);
                                int i6222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222222);
                                int i62222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222222);
                                int i622222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222222);
                                int i6222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222222222);
                                int i62222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222222222);
                                int i622222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222222222);
                                int i6222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222222222222);
                                int i62222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222222222222);
                                int i622222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222222222222);
                                int i6222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222222222222222);
                                int i62222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222222222222222);
                                int i622222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222222222222222);
                                int i6222222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i52222222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i52222222222222222222);
                                int i62222222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i62222222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i72222222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i72222222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i522222222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i522222222222222222222);
                                int i622222222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i622222222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i722222222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i722222222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                z9i.q((z9i) l6.b, i2);
                                int i5222222222222222222222 = (int) hfiVar.b;
                                l6.c();
                                z9i.m((z9i) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = hfiVar.c;
                                l6.c();
                                z9i.n((z9i) l6.b, i6222222222222222222222);
                                l6.c();
                                z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                                int i7222222222222222222222 = (int) (hfiVar.e - hfiVar.f);
                                l6.c();
                                z9i.p((z9i) l6.b, i7222222222222222222222);
                                arrayList3.add((z9i) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    z9i.q((z9i) l6.b, i2);
                    int i52222222222222222222222 = (int) hfiVar.b;
                    l6.c();
                    z9i.m((z9i) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = hfiVar.c;
                    l6.c();
                    z9i.n((z9i) l6.b, i62222222222222222222222);
                    l6.c();
                    z9i.o((z9i) l6.b, (int) (hfiVar.d - hfiVar.f));
                    int i72222222222222222222222 = (int) (hfiVar.e - hfiVar.f);
                    l6.c();
                    z9i.p((z9i) l6.b, i72222222222222222222222);
                    arrayList3.add((z9i) l6.a());
                    m = m;
                    i4 = 2;
                }
                s9iVar = m;
                l2.c();
                gai.p((gai) l2.b, arrayList3);
            } else {
                s9iVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (fcg fcgVar : map.values()) {
                    fcgVar.getClass();
                    iai l7 = kai.l();
                    byte b3 = fcgVar.e;
                    l7.c();
                    kai.p((kai) l7.b, b3);
                    int i8 = fcgVar.d.get();
                    l7.c();
                    kai.m((kai) l7.b, i8);
                    int i9 = (int) (fcgVar.a - fcgVar.c);
                    l7.c();
                    kai.n((kai) l7.b, i9);
                    l7.c();
                    kai.o((kai) l7.b, (int) (fcgVar.b - fcgVar.c));
                    arrayList4.add((kai) l7.a());
                }
                l2.c();
                gai.r((gai) l2.b, arrayList4);
            }
            s9iVar.c();
            u9i.q((u9i) s9iVar.b, (gai) l2.a());
            gniVar.f.a((u9i) s9iVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final List V(long j) {
        zh3[] zh3VarArr;
        i5f i5fVar = (i5f) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        i5fVar.g(j, i5fVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        i5fVar.i(j, false, i5fVar.h, treeMap);
        i5fVar.h(j, (Map) this.d, hashMap, i5fVar.h, treeMap);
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
                l5f l5fVar = (l5f) hashMap.get(pair.first);
                l5fVar.getClass();
                arrayList2.add(new k63(null, null, null, decodeByteArray, l5fVar.c, 0, l5fVar.e, l5fVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, l5fVar.f, l5fVar.g, false, -16777216, l5fVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            l5f l5fVar2 = (l5f) hashMap.get(entry.getKey());
            l5fVar2.getClass();
            j63 j63Var = (j63) entry.getValue();
            CharSequence charSequence = j63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (zh3 zh3Var : (zh3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zh3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(zh3Var), spannableStringBuilder.getSpanEnd(zh3Var), (CharSequence) "");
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
            float f = l5fVar2.c;
            int i10 = l5fVar2.d;
            j63Var.e = f;
            j63Var.f = i10;
            j63Var.g = l5fVar2.e;
            j63Var.h = l5fVar2.b;
            j63Var.l = l5fVar2.f;
            float f2 = l5fVar2.i;
            int i11 = l5fVar2.h;
            j63Var.k = f2;
            j63Var.j = i11;
            j63Var.p = l5fVar2.j;
            arrayList2.add(j63Var.a());
        }
        return arrayList2;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.f;
        if (!launchActivity.isFinishing()) {
            qk.r0((e) h50.g(1, launchActivity.h0), null, fj6.M0(2131748717, null), null);
        }
        try {
            ((m66) this.b).run();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(sa9.a(cls))) {
            Object b = ((ns2) this.f).b(cls);
            if (!cls.equals(k89.class)) {
                return b;
            }
            k89 k89Var = (k89) b;
            return new Object();
        }
        s98.e(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final void c() {
        nm.i3(new gl9((Runnable) this.b, (v41) this.c, (Context) this.d, (ule) this.e, (byte) 2), 200L);
    }

    @Override
    public final Set d(sa9 sa9Var) {
        if (((Set) this.e).contains(sa9Var)) {
            return ((ns2) this.f).d(sa9Var);
        }
        s98.e(sa9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final f79 e(Class cls) {
        return h(sa9.a(cls));
    }

    @Override
    public final m48 f(sa9 sa9Var) {
        if (((Set) this.d).contains(sa9Var)) {
            return ((ns2) this.f).f(sa9Var);
        }
        s98.e(sa9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.c;
        int b = lbf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 4:
                return new lf3((Executor) ((e79) this.b).mo6get(), (pn7) ((e79) this.c).mo6get(), (cl2) ((cc7) this.d).mo6get(), (a2a) ((e79) this.e).mo6get(), (a2a) ((e79) this.f).mo6get());
            case 12:
                return new xj9((upe) ((d79) this.b).mo6get(), (nn4) ((zd3) this.c).b, (dt) ((d79) this.d).mo6get(), (zj9) ((d79) this.e).mo6get(), (yla) ((d79) this.f).mo6get());
            default:
                return new yja((en4) ((zd3) this.b).b, (nn4) ((zd3) this.c).b, (cla) ((d79) this.d).mo6get(), (e84) ((d79) this.e).mo6get(), (jz2) ((zd3) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final f79 h(sa9 sa9Var) {
        if (((Set) this.c).contains(sa9Var)) {
            return ((ns2) this.f).h(sa9Var);
        }
        s98.e(sa9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object i(sa9 sa9Var) {
        if (((Set) this.b).contains(sa9Var)) {
            return ((ns2) this.f).i(sa9Var);
        }
        s98.e(sa9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final void j() {
        nm.i3(new n99((Runnable) this.b, (v41) this.c, (byte) 21), 200L);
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
        BigInteger bigInteger2 = zxf.b;
        BigInteger bigInteger3 = zxf.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = zxf.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = zxf.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = zxf.d(b2, bArr2, bArr3);
                byte[] d2 = zxf.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                ug4.b("wear-auth: built answer; session " + zxf.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            ej6.j("peer pubkey out of range");
            return null;
        }
        rfe.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final fng m() {
        String str;
        String str2;
        ryh.i((String) this.f, "setActionToken is required before calling build().");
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
        ryh.i((String) this.c, "setObject is required before calling build().");
        ryh.i((String) this.d, "setObject is required before calling build().");
        return new fng("AssistAction", (String) this.c, (String) this.d, null, new nhg(), (String) this.e, (Bundle) this.b);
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
    public final void o(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) ((wa3) this.f).e;
        e3a e3aVar = (e3a) this.e;
        e3a e3aVar2 = (e3a) this.c;
        e3a e3aVar3 = (e3a) this.d;
        boolean isAttachedToWindow = ((w8a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = h50.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            e3aVar2.e(false, isAttachedToWindow);
            e3aVar3.e(false, isAttachedToWindow);
            e3aVar.e(true, isAttachedToWindow);
            nm.Y3(e3aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            e3aVar2.e(true, isAttachedToWindow);
            e3aVar3.e(false, isAttachedToWindow);
            e3aVar.e(false, isAttachedToWindow);
            nm.Y3(e3aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            e3aVar3.c(fj6.a0("UpToFileSize", null, 2131743238, nm.j0(j, true, false)), false, true);
            e3aVar2.e(false, isAttachedToWindow);
            e3aVar3.e(true, isAttachedToWindow);
            e3aVar.e(false, isAttachedToWindow);
            nm.Y3(e3aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.k0().c = j;
            saveToGallerySettingsActivity.l0();
        }
    }

    @Override
    public final int o0() {
        return ((long[]) this.c).length;
    }

    public final m48 p(Class cls) {
        return f(sa9.a(cls));
    }

    public final void q(pv2 pv2Var) {
        p8a p8aVar = (p8a) this.b;
        m85 m85Var = new m85(this, pv2Var);
        p8aVar.getClass();
        ryh.e("getMapAsync() must be called on the main thread");
        us2 us2Var = (us2) p8aVar.b;
        sbg sbgVar = (sbg) us2Var.a;
        if (sbgVar != null) {
            sbgVar.a(m85Var);
        } else {
            ((ArrayList) us2Var.h).add(m85Var);
        }
    }

    @Override
    public final void r(boolean z) {
        try {
            ((m66) this.b).run();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (((boolean[]) this.c)[0]) {
            return;
        }
        yv1 yv1Var = new yv1((Bundle) this.d);
        lyb lybVar = (lyb) this.e;
        if (lybVar instanceof pyb) {
            yv1Var.h6 = lybVar;
        }
        ((ActionBarLayout) ((LaunchActivity) this.f).O()).S(yv1Var);
    }

    public final boolean t() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        en4 en4Var = (en4) this.c;
        en4Var.a();
        Context context = en4Var.a;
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

    public final ypb u(int i) {
        ypb ypbVar;
        HashMap hashMap = (HashMap) this.c;
        ypb ypbVar2 = (ypb) hashMap.get(Integer.valueOf(i));
        if (ypbVar2 != null) {
            return ypbVar2;
        }
        final gj2 gj2Var = (gj2) this.e;
        gj2Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ypbVar = new ypb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    gj2 gj2Var2 = gj2Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return bf3.e((Class) obj, gj2Var2);
                                        case 1:
                                            return bf3.e((Class) obj, gj2Var2);
                                        case 2:
                                            return bf3.e((Class) obj, gj2Var2);
                                        default:
                                            return new m69(gj2Var2, (ud3) ((vn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            ej6.j(mob.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        ypbVar = new ze3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(g77.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(g77.class);
                    ypbVar = new ypb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            gj2 gj2Var2 = gj2Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return bf3.e((Class) obj, gj2Var2);
                                case 1:
                                    return bf3.e((Class) obj, gj2Var2);
                                case 2:
                                    return bf3.e((Class) obj, gj2Var2);
                                default:
                                    return new m69(gj2Var2, (ud3) ((vn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(g77.class);
                ypbVar = new ypb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        gj2 gj2Var2 = gj2Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return bf3.e((Class) obj, gj2Var2);
                            case 1:
                                return bf3.e((Class) obj, gj2Var2);
                            case 2:
                                return bf3.e((Class) obj, gj2Var2);
                            default:
                                return new m69(gj2Var2, (ud3) ((vn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(g77.class);
            ypbVar = new ypb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    gj2 gj2Var2 = gj2Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return bf3.e((Class) obj, gj2Var2);
                        case 1:
                            return bf3.e((Class) obj, gj2Var2);
                        case 2:
                            return bf3.e((Class) obj, gj2Var2);
                        default:
                            return new m69(gj2Var2, (ud3) ((vn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), ypbVar);
        return ypbVar;
    }

    public final void x(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn2.x(int, int, android.content.Intent):void");
    }

    public final void z() {
        p8a p8aVar = (p8a) this.b;
        us2 us2Var = (us2) p8aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            us2Var.getClass();
            us2Var.u(new h8g(us2Var, (byte) 0));
            if (((sbg) us2Var.a) == null) {
                us2.t(p8aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override
    public final void y() {
    }

    public vn2(byte b, boolean z) {
        this.a = b;
    }

    public vn2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public vn2(dch dchVar, scg scgVar, String str) {
        this.a = (byte) 27;
        this.b = dchVar;
        this.c = scgVar;
        this.d = str;
        this.f = new q8b(this, (byte) 24);
    }

    public vn2(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = ct3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public vn2(Context context) {
        this(context, new zs5(-1, 0, 0));
        this.a = (byte) 23;
    }

    public vn2(Context context, en4 en4Var, nn4 nn4Var, qq qqVar, nn7 nn7Var) {
        this.a = (byte) 7;
        this.b = new u75(context, if4.t, jp.g, t75.c);
        this.c = en4Var;
        this.d = nn4Var;
        this.e = qqVar;
        this.f = nn7Var;
    }

    public vn2(Context context, zs5 zs5Var) {
        this.a = (byte) 23;
        this.b = context;
        this.c = zs5Var;
        N();
    }

    public vn2(cs2 cs2Var, ns2 ns2Var) {
        this.a = (byte) 14;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ci3> set = cs2Var.c;
        Set set2 = cs2Var.g;
        for (ci3 ci3Var : set) {
            byte b = ci3Var.c;
            byte b2 = ci3Var.b;
            boolean z = b == 0;
            sa9 sa9Var = ci3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(sa9Var);
                } else {
                    hashSet.add(sa9Var);
                }
            } else if (b == 2) {
                hashSet3.add(sa9Var);
            } else if (b2 == 2) {
                hashSet5.add(sa9Var);
            } else {
                hashSet2.add(sa9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(sa9.a(k89.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ns2Var;
    }

    public vn2(i5f i5fVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 19;
        this.b = i5fVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        i5fVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public vn2(ht2 ht2Var, df6 df6Var, krb krbVar, d1f d1fVar) {
        this.a = (byte) 6;
        this.b = df6Var;
        this.c = krbVar;
        this.d = d1fVar;
        this.f = d1fVar;
        this.e = new AtomicInteger();
    }

    public vn2(Activity activity, WallpapersListActivity wallpapersListActivity, fxf fxfVar) {
        this.a = (byte) 20;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = fxfVar;
    }

    public vn2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public vn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 21;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public vn2(int i) {
        this.a = (byte) 22;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public vn2(ud3 ud3Var, yji yjiVar) {
        this.a = (byte) 3;
        this.b = ud3Var;
        this.f = yjiVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
