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
public final class dn2 implements z94, m19, ym5, l19, tr2, n3a, kjb {
    public static final sx6 h = new sx6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dn2(int[] iArr, int i, b28[] b28VarArr) {
        cn2 cn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = b28VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int r = (r(Color.red(i4), 8, 5) << 10) | (r(Color.green(i4), 8, 5) << 5) | r(Color.blue(i4), 8, 5);
            iArr[i3] = r;
            iArr2[r] = iArr2[r] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(r((i6 >> 10) & 31, 5, 8), r((i6 >> 5) & 31, 5, 8), r(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                yn2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new d28(Color.rgb(r((i10 >> 10) & 31, 5, 8), r((i10 >> 5) & 31, 5, 8), r(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new cn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (cn2Var = (cn2) priorityQueue.poll()) != null) {
            int i11 = cn2Var.b;
            int i12 = cn2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            dn2 dn2Var = cn2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = cn2Var.e - cn2Var.d;
                int i14 = cn2Var.g - cn2Var.f;
                int i15 = cn2Var.i - cn2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) dn2Var.b;
                int[] iArr5 = (int[]) dn2Var.c;
                q(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, cn2Var.b + 1);
                q(i2, i12, cn2Var.b, iArr4);
                int i16 = cn2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = cn2Var.b;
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
                cn2 cn2Var2 = new cn2(dn2Var, i12 + 1, cn2Var.b);
                cn2Var.b = i12;
                cn2Var.a();
                priorityQueue.offer(cn2Var2);
                priorityQueue.offer(cn2Var);
            } else {
                qmb.g("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            cn2 cn2Var3 = (cn2) it.next();
            dn2 dn2Var2 = cn2Var3.j;
            int[] iArr6 = (int[]) dn2Var2.b;
            int[] iArr7 = (int[]) dn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = cn2Var3.a; i24 <= cn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            d28 d28Var = new d28(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!I(d28Var.b())) {
                arrayList.add(d28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(dn2 dn2Var, esf esfVar) {
        trf M;
        byte b = esfVar.e;
        if (b == 2 && ((trf) dn2Var.e) != null) {
            dn2Var.N();
        }
        if (b == 2) {
            M = new trf((pge) dn2Var.b, (String) dn2Var.d);
            dn2Var.e = M;
        } else {
            M = dn2Var.M();
            dn2Var.e = M;
        }
        w1f.h(M);
        esfVar.d = M.h;
        M.b.add(esfVar);
    }

    public static Exception m(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void q(int i, int i2, int i3, int[] iArr) {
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

    public static int r(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    public final void A() {
        t2c t2cVar = (t2c) ((rt) this.b).b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var != null) {
            try {
                s6f s6fVar = (s6f) gs9Var.c;
                s6fVar.V(s6fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                s5d.k(e);
                return;
            }
        }
        while (!((LinkedList) t2cVar.c).isEmpty() && ((mcd) ((LinkedList) t2cVar.c).getLast()).a() >= 5) {
            ((LinkedList) t2cVar.c).removeLast();
        }
    }

    public final void B() {
        t2c t2cVar = (t2c) ((rt) this.b).b;
        t2cVar.getClass();
        t2cVar.f(new mcd(t2cVar, (byte) 1));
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
            fc8 fc8Var = new fc8(2, false, false, null);
            fc8Var.F = false;
            fc8Var.Y = new wm8(this, (byte) 25);
            wallpapersListActivity.presentFragment(fc8Var);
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
                    jgf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        jgf.a(sb2.toString());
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
                    jgf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        jgf.a("String array is empty and is ignored by put method.");
    }

    public final Task F() {
        Task forException;
        int i;
        boolean o = o();
        if (o && ((fj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ru7("Firebase-Messaging-Network-Io"));
            return ((qk4) ((rk4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final dn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    dn2 dn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ik4 ik4Var = (ik4) dn2Var.c;
                            ik4Var.a();
                            xk4 xk4Var = ik4Var.c;
                            String str3 = xk4Var.a;
                            ik4Var.a();
                            qd9 qd9Var = new qd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            oc4 oc4Var = (oc4) dn2Var.b;
                            zob b2 = apb.b();
                            b2.c = new ha4[]{pud.a};
                            b2.a = new whb(oc4Var, qd9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return oc4Var.e(0, b2.a()).continueWith(executorService, new wb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            return ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new wb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final dn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    dn2 dn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ik4 ik4Var = (ik4) dn2Var.c;
                            ik4Var.a();
                            xk4 xk4Var = ik4Var.c;
                            String str3 = xk4Var.a;
                            ik4Var.a();
                            qd9 qd9Var = new qd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            oc4 oc4Var = (oc4) dn2Var.b;
                            zob b2 = apb.b();
                            b2.c = new ha4[]{pud.a};
                            b2.a = new whb(oc4Var, qd9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return oc4Var.e(0, b2.a()).continueWith(executorService, new wb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            return ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new wb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            });
        }
        dp dpVar = (dp) this.e;
        String b = fj7.b((ik4) dpVar.a);
        Bundle bundle = new Bundle();
        try {
            dpVar.k(b, bundle, o);
            nu9 nu9Var = (nu9) dpVar.c;
            up3 up3Var = up3.d;
            grf grfVar = nu9Var.c;
            if (grfVar.b() < 12000000) {
                if (grfVar.a() != 0) {
                    forException = nu9Var.d(bundle).continueWithTask(up3Var, new pob(nu9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                pqf t = pqf.t(nu9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new llf(i, 1, bundle, (byte) 1)).continueWith(up3Var, qgd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new hc((byte) 1), new kk4(dpVar));
    }

    public final void G() {
        jc3 jc3Var = (jc3) this.b;
        synchronized (jc3Var) {
            jc3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(a59.a(cls));
    }

    public final boolean I(float[] fArr) {
        b28[] b28VarArr = (b28[]) this.e;
        if (b28VarArr != null && b28VarArr.length > 0) {
            for (b28 b28Var : b28VarArr) {
                b28Var.getClass();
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
        h9e h9eVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            hp5 hp5Var = (hp5) this.c;
            int i2 = hp5Var.b;
            if (i2 != 0 && (i = hp5Var.c) != 0) {
                h9eVar = new h9e(context, i2, i, this);
                this.e = h9eVar;
            } else {
                h9eVar = new h9e(context, 0, 0, this);
                this.e = h9eVar;
            }
            Uri uri2 = (Uri) this.d;
            w1f.h(uri2);
            h9eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        h9e h9eVar = (h9e) this.e;
        if (h9eVar != null) {
            h9eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final trf M() {
        if (((trf) this.e) == null) {
            trf trfVar = new trf((pge) this.b, (String) this.d);
            this.e = trfVar;
            trfVar.b(1);
        }
        return (trf) this.e;
    }

    public final void N() {
        int i;
        eef eefVar;
        int i2;
        int i3;
        long j;
        trf trfVar = (trf) this.e;
        if (trfVar != null) {
            Map map = trfVar.e;
            List<ujf> list = trfVar.d;
            List<zfd> list2 = trfVar.c;
            List<esf> list3 = trfVar.b;
            ae1 ae1Var = trfVar.j;
            if (ae1Var != null) {
                ae1Var.l = null;
                trfVar.j = null;
            }
            long j2 = trfVar.i;
            eef m = gef.m();
            m.c();
            gef.t((gef) m.b, j2);
            String str = trfVar.l;
            if (str != null) {
                m.c();
                gef.y((gef) m.b, str);
            }
            String str2 = trfVar.m;
            if (str2 != null) {
                m.c();
                gef.u((gef) m.b, str2);
            }
            odf l = rdf.l();
            String str3 = trf.o;
            l.c();
            rdf.n((rdf) l.b, str3);
            String str4 = trfVar.g;
            l.c();
            rdf.m((rdf) l.b, str4);
            m.c();
            gef.r((gef) m.b, (rdf) l.a());
            wx2 wx2Var = trfVar.a;
            ref l2 = tef.l();
            Object zza = wx2Var.zza();
            if (zza != null) {
                ngf l3 = pgf.l();
                l3.c();
                pgf.m((pgf) l3.b, (String) zza);
                l2.c();
                tef.m((tef) l2.b, (pgf) l3.a());
            }
            String str5 = trfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ph6 ph6Var = trf.n;
                    Log.w(ph6Var.a, ph6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                tef.n((tef) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (esf esfVar : list3) {
                    esfVar.getClass();
                    nef l4 = pef.l();
                    byte b = esfVar.e;
                    l4.c();
                    pef.p((pef) l4.b, b);
                    l4.c();
                    pef.m((pef) l4.b, (int) (esfVar.b - esfVar.d));
                    Integer num = esfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        pef.n((pef) l4.b, intValue);
                    }
                    Boolean bool = esfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        pef.o((pef) l4.b, booleanValue);
                    }
                    arrayList.add((pef) l4.a());
                }
                l2.c();
                tef.o((tef) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (zfd zfdVar : list2) {
                    zfdVar.getClass();
                    aff l5 = cff.l();
                    l5.c();
                    cff.m((cff) l5.b, (int) (zfdVar.b - zfdVar.c));
                    byte b2 = zfdVar.a;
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
                    cff.n((cff) l5.b, i3);
                    arrayList2.add((cff) l5.a());
                }
                i = 1;
                l2.c();
                tef.q((tef) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (ujf ujfVar : list) {
                    String str6 = ujfVar.a;
                    jef l6 = lef.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5);
                                int i6 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52);
                                int i62 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522);
                                int i622 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222);
                                int i6222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222);
                                int i62222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222);
                                int i622222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222);
                                int i6222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222222);
                                int i62222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222222);
                                int i622222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222222);
                                int i6222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222222222);
                                int i62222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222222222);
                                int i622222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222222222);
                                int i6222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222222222222);
                                int i62222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222222222222);
                                int i622222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222222222222);
                                int i6222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222222222222222);
                                int i62222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222222222222222);
                                int i622222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222222222222222);
                                int i6222222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i52222222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i52222222222222222222);
                                int i62222222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i62222222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i72222222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i72222222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i522222222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i522222222222222222222);
                                int i622222222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i622222222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i722222222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i722222222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                lef.q((lef) l6.b, i2);
                                int i5222222222222222222222 = (int) ujfVar.b;
                                l6.c();
                                lef.m((lef) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = ujfVar.c;
                                l6.c();
                                lef.n((lef) l6.b, i6222222222222222222222);
                                l6.c();
                                lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                                int i7222222222222222222222 = (int) (ujfVar.e - ujfVar.f);
                                l6.c();
                                lef.p((lef) l6.b, i7222222222222222222222);
                                arrayList3.add((lef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    lef.q((lef) l6.b, i2);
                    int i52222222222222222222222 = (int) ujfVar.b;
                    l6.c();
                    lef.m((lef) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = ujfVar.c;
                    l6.c();
                    lef.n((lef) l6.b, i62222222222222222222222);
                    l6.c();
                    lef.o((lef) l6.b, (int) (ujfVar.d - ujfVar.f));
                    int i72222222222222222222222 = (int) (ujfVar.e - ujfVar.f);
                    l6.c();
                    lef.p((lef) l6.b, i72222222222222222222222);
                    arrayList3.add((lef) l6.a());
                    m = m;
                    i4 = 2;
                }
                eefVar = m;
                l2.c();
                tef.p((tef) l2.b, arrayList3);
            } else {
                eefVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (lgd lgdVar : map.values()) {
                    lgdVar.getClass();
                    vef l7 = xef.l();
                    byte b3 = lgdVar.e;
                    l7.c();
                    xef.p((xef) l7.b, b3);
                    int i8 = lgdVar.d.get();
                    l7.c();
                    xef.m((xef) l7.b, i8);
                    int i9 = (int) (lgdVar.a - lgdVar.c);
                    l7.c();
                    xef.n((xef) l7.b, i9);
                    l7.c();
                    xef.o((xef) l7.b, (int) (lgdVar.b - lgdVar.c));
                    arrayList4.add((xef) l7.a());
                }
                l2.c();
                tef.r((tef) l2.b, arrayList4);
            }
            eefVar.c();
            gef.q((gef) eefVar.b, (tef) l2.a());
            trfVar.f.a((gef) eefVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(a59.a(cls))) {
            Object a = ((tr2) this.f).a(cls);
            if (!cls.equals(v29.class)) {
                return a;
            }
            v29 v29Var = (v29) a;
            return new Object();
        }
        ze8.h(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(a59 a59Var) {
        if (((Set) this.e).contains(a59Var)) {
            return ((tr2) this.f).b(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final n19 c(Class cls) {
        return e(a59.a(cls));
    }

    @Override
    public final hy7 d(a59 a59Var) {
        if (((Set) this.d).contains(a59Var)) {
            return ((tr2) this.f).d(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final n19 e(a59 a59Var) {
        if (((Set) this.c).contains(a59Var)) {
            return ((tr2) this.f).e(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object f(a59 a59Var) {
        if (((Set) this.b).contains(a59Var)) {
            return ((tr2) this.f).f(a59Var);
        }
        ze8.h(a59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] g() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = b2d.b;
        BigInteger bigInteger3 = b2d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = b2d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = b2d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = b2d.d(b2, bArr2, bArr3);
                byte[] d2 = b2d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                ae4.b("wear-auth: built answer; session " + b2d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            ue6.j("peer pubkey out of range");
            return null;
        }
        qmb.g("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final Object mo15get() {
        switch (this.a) {
            case 4:
                return new xd3((Executor) ((m19) this.b).mo15get(), (hj7) ((m19) this.c).mo15get(), (vn3) ((gs9) this.d).mo15get(), (ww9) ((m19) this.e).mo15get(), (ww9) ((m19) this.f).mo15get());
            case 9:
                return new te9((uwb) ((l19) this.b).mo15get(), (rk4) ((fo3) this.c).b, (rr) ((l19) this.d).mo15get(), (ve9) ((l19) this.e).mo15get(), (uga) ((l19) this.f).mo15get());
            default:
                return new vea((ik4) ((fo3) this.b).b, (rk4) ((fo3) this.c).b, (yfa) ((l19) this.d).mo15get(), (f64) ((l19) this.e).mo15get(), (qy2) ((fo3) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final int h(long j) {
        long[] jArr = (long[]) this.c;
        int b = jhc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final ord i() {
        String str;
        String str2;
        w1f.i((String) this.f, "setActionToken is required before calling build().");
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
        w1f.i((String) this.c, "setObject is required before calling build().");
        w1f.i((String) this.d, "setObject is required before calling build().");
        return new ord("AssistAction", (String) this.c, (String) this.d, null, new vld(), (String) this.e, (Bundle) this.b);
    }

    public final void j(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                j(viewGroup.getChildAt(i));
            }
        }
    }

    @Override
    public final int j0() {
        return 0;
    }

    public final hy7 k(Class cls) {
        return d(a59.a(cls));
    }

    public final void l(su2 su2Var) {
        rt rtVar = (rt) this.b;
        p35 p35Var = new p35(this, su2Var);
        rtVar.getClass();
        w1f.e("getMapAsync() must be called on the main thread");
        t2c t2cVar = (t2c) rtVar.b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var != null) {
            gs9Var.o(p35Var);
        } else {
            ((ArrayList) t2cVar.h).add(p35Var);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((yx9) this.f).d;
        ay9 ay9Var = (ay9) this.e;
        ay9 ay9Var2 = (ay9) this.c;
        ay9 ay9Var3 = (ay9) this.d;
        boolean isAttachedToWindow = ((o3a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = m00.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            ay9Var2.e(false, isAttachedToWindow);
            ay9Var3.e(false, isAttachedToWindow);
            ay9Var.e(true, isAttachedToWindow);
            gl.U3(ay9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            ay9Var2.e(true, isAttachedToWindow);
            ay9Var3.e(false, isAttachedToWindow);
            ay9Var.e(false, isAttachedToWindow);
            gl.U3(ay9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            ay9Var3.c(ve6.a0("UpToFileSize", null, 2131743470, gl.j0(j, true, false)), false, true);
            ay9Var2.e(false, isAttachedToWindow);
            ay9Var3.e(true, isAttachedToWindow);
            ay9Var.e(false, isAttachedToWindow);
            gl.U3(ay9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.b0().c = j;
            saveToGallerySettingsActivity.c0();
        }
    }

    public final boolean o() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ik4 ik4Var = (ik4) this.c;
        ik4Var.a();
        Context context = ik4Var.a;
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

    public final okb p(int i) {
        okb okbVar;
        HashMap hashMap = (HashMap) this.c;
        okb okbVar2 = (okb) hashMap.get(Integer.valueOf(i));
        if (okbVar2 != null) {
            return okbVar2;
        }
        final u07 u07Var = (u07) this.e;
        u07Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            okbVar = new okb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    u07 u07Var2 = u07Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return pd3.e((Class) obj, u07Var2);
                                        case 1:
                                            return pd3.e((Class) obj, u07Var2);
                                        case 2:
                                            return pd3.e((Class) obj, u07Var2);
                                        default:
                                            return new v09(u07Var2, (jc3) ((dn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            ue6.j(mm9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        okbVar = new nd3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(y27.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(y27.class);
                    okbVar = new okb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            u07 u07Var2 = u07Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return pd3.e((Class) obj, u07Var2);
                                case 1:
                                    return pd3.e((Class) obj, u07Var2);
                                case 2:
                                    return pd3.e((Class) obj, u07Var2);
                                default:
                                    return new v09(u07Var2, (jc3) ((dn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(y27.class);
                okbVar = new okb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        u07 u07Var2 = u07Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return pd3.e((Class) obj, u07Var2);
                            case 1:
                                return pd3.e((Class) obj, u07Var2);
                            case 2:
                                return pd3.e((Class) obj, u07Var2);
                            default:
                                return new v09(u07Var2, (jc3) ((dn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(y27.class);
            okbVar = new okb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    u07 u07Var2 = u07Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return pd3.e((Class) obj, u07Var2);
                        case 1:
                            return pd3.e((Class) obj, u07Var2);
                        case 2:
                            return pd3.e((Class) obj, u07Var2);
                        default:
                            return new v09(u07Var2, (jc3) ((dn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), okbVar);
        return okbVar;
    }

    public final void s(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn2.s(int, int, android.content.Intent):void");
    }

    public final void t() {
        rt rtVar = (rt) this.b;
        t2c t2cVar = (t2c) rtVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            t2cVar.getClass();
            t2cVar.f(new mcd(t2cVar, (byte) 0));
            if (((gs9) t2cVar.b) == null) {
                t2c.d(rtVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((TextView) this.c).setAlpha(gl.S1(0.5f, 1.0f, ((qm0) this.e).e));
        ((pv1) this.f).b(this);
    }

    @Override
    public final List w(long j) {
        tf3[] tf3VarArr;
        pbc pbcVar = (pbc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        pbcVar.g(j, pbcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        pbcVar.i(j, false, pbcVar.h, treeMap);
        pbcVar.h(j, (Map) this.d, hashMap, pbcVar.h, treeMap);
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
                sbc sbcVar = (sbc) hashMap.get(pair.first);
                sbcVar.getClass();
                arrayList2.add(new s53(null, null, null, decodeByteArray, sbcVar.c, 0, sbcVar.e, sbcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, sbcVar.f, sbcVar.g, false, -16777216, sbcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            sbc sbcVar2 = (sbc) hashMap.get(entry.getKey());
            sbcVar2.getClass();
            r53 r53Var = (r53) entry.getValue();
            CharSequence charSequence = r53Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (tf3 tf3Var : (tf3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tf3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(tf3Var), spannableStringBuilder.getSpanEnd(tf3Var), (CharSequence) "");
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
            float f = sbcVar2.c;
            int i10 = sbcVar2.d;
            r53Var.e = f;
            r53Var.f = i10;
            r53Var.g = sbcVar2.e;
            r53Var.h = sbcVar2.b;
            r53Var.l = sbcVar2.f;
            float f2 = sbcVar2.i;
            int i11 = sbcVar2.h;
            r53Var.k = f2;
            r53Var.j = i11;
            r53Var.p = sbcVar2.j;
            arrayList2.add(r53Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int y() {
        return ((long[]) this.c).length;
    }

    public final void z() {
        t2c t2cVar = (t2c) ((rt) this.b).b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var != null) {
            try {
                s6f s6fVar = (s6f) gs9Var.c;
                s6fVar.V(s6fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                s5d.k(e);
                return;
            }
        }
        while (!((LinkedList) t2cVar.c).isEmpty() && ((mcd) ((LinkedList) t2cVar.c).getLast()).a() >= 1) {
            ((LinkedList) t2cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void D(float f, int i) {
    }

    public dn2(Object obj, Object obj2, Object obj3, Object obj4, m19 m19Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = m19Var;
    }

    public dn2(pge pgeVar, ahd ahdVar, String str) {
        this.a = (byte) 23;
        this.b = pgeVar;
        this.c = ahdVar;
        this.d = str;
        this.f = new nsd(this, (byte) 7);
    }

    public dn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = uq3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public dn2(Context context) {
        this(context, new hp5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public dn2(Context context, ik4 ik4Var, rk4 rk4Var, dp dpVar, fj7 fj7Var) {
        this.a = (byte) 5;
        this.b = new x25(context, oc4.t, vn.g, w25.c);
        this.c = ik4Var;
        this.d = rk4Var;
        this.e = dpVar;
        this.f = fj7Var;
    }

    public dn2(Context context, hp5 hp5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = hp5Var;
        K();
    }

    public dn2(ir2 ir2Var, tr2 tr2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<wf3> set = ir2Var.c;
        Set set2 = ir2Var.g;
        for (wf3 wf3Var : set) {
            byte b = wf3Var.c;
            byte b2 = wf3Var.b;
            boolean z = b == 0;
            a59 a59Var = wf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(a59Var);
                } else {
                    hashSet.add(a59Var);
                }
            } else if (b == 2) {
                hashSet3.add(a59Var);
            } else if (b2 == 2) {
                hashSet5.add(a59Var);
            } else {
                hashSet2.add(a59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(a59.a(v29.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = tr2Var;
    }

    public dn2(pbc pbcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = pbcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        pbcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public dn2(Activity activity, WallpapersListActivity wallpapersListActivity, g1d g1dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = g1dVar;
    }

    public dn2(byte b, boolean z) {
        this.a = b;
    }

    public dn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public dn2(pv1 pv1Var) {
        this.a = (byte) 2;
        this.f = pv1Var;
        q53 q53Var = q53.h;
        this.d = new qm0(0, this, q53Var, 320L, true);
        this.e = new qm0(1, this, q53Var, 320L, true);
    }

    public dn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public dn2(yx9 yx9Var, o3a o3aVar, ay9 ay9Var, ay9 ay9Var2, ay9 ay9Var3) {
        this.a = (byte) 12;
        this.f = yx9Var;
        this.b = o3aVar;
        this.c = ay9Var;
        this.d = ay9Var2;
        this.e = ay9Var3;
    }

    public dn2(jc3 jc3Var, lof lofVar) {
        this.a = (byte) 3;
        this.b = jc3Var;
        this.f = lofVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
