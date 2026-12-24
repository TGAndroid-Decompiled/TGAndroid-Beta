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
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;
public final class rq2 implements me9, iw5, le9, jv2, cha, pyb {
    public static final y77 h = new y77((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rq2(int[] iArr, int i, ne8[] ne8VarArr) {
        qq2 qq2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = ne8VarArr;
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
                or2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new pe8(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new qq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (qq2Var = (qq2) priorityQueue.poll()) != null) {
            int i11 = qq2Var.b;
            int i12 = qq2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            rq2 rq2Var = qq2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = qq2Var.e - qq2Var.d;
                int i14 = qq2Var.g - qq2Var.f;
                int i15 = qq2Var.i - qq2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) rq2Var.b;
                int[] iArr5 = (int[]) rq2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, qq2Var.b + 1);
                t(i2, i12, qq2Var.b, iArr4);
                int i16 = qq2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = qq2Var.b;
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
                qq2 qq2Var2 = new qq2(rq2Var, i12 + 1, qq2Var.b);
                qq2Var.b = i12;
                qq2Var.a();
                priorityQueue.offer(qq2Var2);
                priorityQueue.offer(qq2Var);
            } else {
                w5c.h("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            qq2 qq2Var3 = (qq2) it.next();
            rq2 rq2Var2 = qq2Var3.j;
            int[] iArr6 = (int[]) rq2Var2.b;
            int[] iArr7 = (int[]) rq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = qq2Var3.a; i24 <= qq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            pe8 pe8Var = new pe8(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(pe8Var.b())) {
                arrayList.add(pe8Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(rq2 rq2Var, jag jagVar) {
        y9g M;
        byte b = jagVar.e;
        if (b == 2 && ((y9g) rq2Var.e) != null) {
            rq2Var.N();
        }
        if (b == 2) {
            M = new y9g((vye) rq2Var.b, (String) rq2Var.d);
            rq2Var.e = M;
        } else {
            M = rq2Var.M();
            rq2Var.e = M;
        }
        zkf.h(M);
        jagVar.d = M.h;
        M.b.add(jagVar);
    }

    public static Exception o(Task task) {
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
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var != null) {
            try {
                xof xofVar = (xof) xh8Var.c;
                xofVar.V(xofVar.R(), 4);
                return;
            } catch (RemoteException e) {
                uod.k(e);
                return;
            }
        }
        while (!((LinkedList) qv2Var.b).isEmpty() && ((xud) ((LinkedList) qv2Var.b).getLast()).a() >= 5) {
            ((LinkedList) qv2Var.b).removeLast();
        }
    }

    public final void B() {
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        qv2Var.getClass();
        qv2Var.w(new xud(qv2Var, (byte) 1));
    }

    public final synchronized void C(unc uncVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        js a = ((unc) this.f).a();
        if (!Objects.equals(uncVar.b, ((unc) this.d).b)) {
            String n = zt7.n(uncVar.b);
            if (n == null || zt7.i(n)) {
                z2 = true;
            }
            alf.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(uncVar.c, ((unc) this.d).c)) {
            a.t(uncVar.c);
        }
        int i = uncVar.a;
        unc uncVar2 = (unc) this.d;
        if (i != uncVar2.a) {
            a.a = i;
        }
        int i2 = uncVar.d;
        if (i2 != uncVar2.d) {
            a.b = i2;
        }
        unc e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((unc) this.d).equals((unc) this.f)) {
            ((h1c) this.c).f(new j34(this, e, (byte) 15));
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
            ro8 ro8Var = new ro8(2, false, false, null);
            ro8Var.I = false;
            ro8Var.b0 = new r39(this, (byte) 24);
            wallpapersListActivity.presentFragment(ro8Var);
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
                    jzf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        jzf.a(sb2.toString());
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
                    jzf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        jzf.a("String array is empty and is ignored by put method.");
    }

    public final Task F() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((pt7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k68("Firebase-Messaging-Network-Io"));
            return ((pr4) ((qr4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final rq2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rq2 rq2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hr4 hr4Var = (hr4) rq2Var.c;
                            hr4Var.a();
                            wr4 wr4Var = hr4Var.c;
                            String str3 = wr4Var.a;
                            hr4Var.a();
                            nq9 nq9Var = new nq9(pt7.b(hr4Var), wr4Var.b, str3, str, str2);
                            hj4 hj4Var = (hj4) rq2Var.b;
                            f4c b2 = g4c.b();
                            b2.c = new pg4[]{cde.a};
                            b2.a = new e6b(hj4Var, nq9Var, (byte) 20);
                            b2.d = (char) 39001;
                            return hj4Var.e(0, b2.a()).continueWith(executorService, new pg3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            return ((pr4) ((qr4) rq2Var.d)).e().continueWithTask(executorService, new pg3(rq2Var, ((tc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final rq2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rq2 rq2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hr4 hr4Var = (hr4) rq2Var.c;
                            hr4Var.a();
                            wr4 wr4Var = hr4Var.c;
                            String str3 = wr4Var.a;
                            hr4Var.a();
                            nq9 nq9Var = new nq9(pt7.b(hr4Var), wr4Var.b, str3, str, str2);
                            hj4 hj4Var = (hj4) rq2Var.b;
                            f4c b2 = g4c.b();
                            b2.c = new pg4[]{cde.a};
                            b2.a = new e6b(hj4Var, nq9Var, (byte) 20);
                            b2.d = (char) 39001;
                            return hj4Var.e(0, b2.a()).continueWith(executorService, new pg3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            return ((pr4) ((qr4) rq2Var.d)).e().continueWithTask(executorService, new pg3(rq2Var, ((tc0) task.getResult()).a));
                    }
                }
            });
        }
        fr frVar = (fr) this.e;
        String b = pt7.b((hr4) frVar.a);
        Bundle bundle = new Bundle();
        try {
            frVar.k(b, bundle, r);
            w7a w7aVar = (w7a) frVar.c;
            jv3 jv3Var = jv3.d;
            l9g l9gVar = w7aVar.c;
            if (l9gVar.b() < 12000000) {
                if (l9gVar.a() != 0) {
                    forException = w7aVar.d(bundle).continueWithTask(jv3Var, new s8b(w7aVar, bundle, (byte) 29));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                u8g t = u8g.t(w7aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new q3g(i, 1, bundle, (byte) 1)).continueWith(jv3Var, kod.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc((byte) 1), new jr4(frVar));
    }

    public final void G() {
        yg3 yg3Var = (yg3) this.b;
        synchronized (yg3Var) {
            yg3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(ei9.a(cls));
    }

    public final boolean I(float[] fArr) {
        ne8[] ne8VarArr = (ne8[]) this.e;
        if (ne8VarArr != null && ne8VarArr.length > 0) {
            for (ne8 ne8Var : ne8VarArr) {
                ne8Var.getClass();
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
        ore oreVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            vy5 vy5Var = (vy5) this.c;
            int i2 = vy5Var.b;
            if (i2 != 0 && (i = vy5Var.c) != 0) {
                oreVar = new ore(context, i2, i, this);
                this.e = oreVar;
            } else {
                oreVar = new ore(context, 0, 0, this);
                this.e = oreVar;
            }
            Uri uri2 = (Uri) this.d;
            zkf.h(uri2);
            oreVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        ore oreVar = (ore) this.e;
        if (oreVar != null) {
            oreVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final y9g M() {
        if (((y9g) this.e) == null) {
            y9g y9gVar = new y9g((vye) this.b, (String) this.d);
            this.e = y9gVar;
            y9gVar.b(1);
        }
        return (y9g) this.e;
    }

    public final void N() {
        int i;
        kwf kwfVar;
        int i2;
        int i3;
        long j;
        y9g y9gVar = (y9g) this.e;
        if (y9gVar != null) {
            Map map = y9gVar.e;
            List<z1g> list = y9gVar.d;
            List<myd> list2 = y9gVar.c;
            List<jag> list3 = y9gVar.b;
            rg1 rg1Var = y9gVar.j;
            if (rg1Var != null) {
                rg1Var.l = null;
                y9gVar.j = null;
            }
            long j2 = y9gVar.i;
            kwf m = mwf.m();
            m.c();
            mwf.t((mwf) m.b, j2);
            String str = y9gVar.l;
            if (str != null) {
                m.c();
                mwf.y((mwf) m.b, str);
            }
            String str2 = y9gVar.m;
            if (str2 != null) {
                m.c();
                mwf.u((mwf) m.b, str2);
            }
            tvf l = wvf.l();
            String str3 = y9g.o;
            l.c();
            wvf.n((wvf) l.b, str3);
            String str4 = y9gVar.g;
            l.c();
            wvf.m((wvf) l.b, str4);
            m.c();
            mwf.r((mwf) m.b, (wvf) l.a());
            q13 q13Var = y9gVar.a;
            xwf l2 = zwf.l();
            Object zza = q13Var.zza();
            if (zza != null) {
                syf l3 = uyf.l();
                l3.c();
                uyf.m((uyf) l3.b, (String) zza);
                l2.c();
                zwf.m((zwf) l2.b, (uyf) l3.a());
            }
            String str5 = y9gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    sr6 sr6Var = y9g.n;
                    Log.w(sr6Var.a, sr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                zwf.n((zwf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (jag jagVar : list3) {
                    jagVar.getClass();
                    twf l4 = vwf.l();
                    byte b = jagVar.e;
                    l4.c();
                    vwf.p((vwf) l4.b, b);
                    l4.c();
                    vwf.m((vwf) l4.b, (int) (jagVar.b - jagVar.d));
                    Integer num = jagVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        vwf.n((vwf) l4.b, intValue);
                    }
                    Boolean bool = jagVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        vwf.o((vwf) l4.b, booleanValue);
                    }
                    arrayList.add((vwf) l4.a());
                }
                l2.c();
                zwf.o((zwf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (myd mydVar : list2) {
                    mydVar.getClass();
                    gxf l5 = ixf.l();
                    l5.c();
                    ixf.m((ixf) l5.b, (int) (mydVar.b - mydVar.c));
                    byte b2 = mydVar.a;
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
                    ixf.n((ixf) l5.b, i3);
                    arrayList2.add((ixf) l5.a());
                }
                i = 1;
                l2.c();
                zwf.q((zwf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (z1g z1gVar : list) {
                    String str6 = z1gVar.a;
                    pwf l6 = rwf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5);
                                int i6 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52);
                                int i62 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522);
                                int i622 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222);
                                int i6222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222);
                                int i62222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222);
                                int i622222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222);
                                int i6222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222222);
                                int i62222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222222);
                                int i622222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222222);
                                int i6222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222222222);
                                int i62222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222222222);
                                int i622222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222222222);
                                int i6222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222222222222);
                                int i62222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222222222222);
                                int i622222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222222222222);
                                int i6222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222222222222222);
                                int i62222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222222222222222);
                                int i622222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i52222222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i62222222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i72222222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i72222222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i522222222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i622222222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i722222222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i722222222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                rwf.q((rwf) l6.b, i2);
                                int i5222222222222222222222 = (int) z1gVar.b;
                                l6.c();
                                rwf.m((rwf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = z1gVar.c;
                                l6.c();
                                rwf.n((rwf) l6.b, i6222222222222222222222);
                                l6.c();
                                rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                                int i7222222222222222222222 = (int) (z1gVar.e - z1gVar.f);
                                l6.c();
                                rwf.p((rwf) l6.b, i7222222222222222222222);
                                arrayList3.add((rwf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    rwf.q((rwf) l6.b, i2);
                    int i52222222222222222222222 = (int) z1gVar.b;
                    l6.c();
                    rwf.m((rwf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = z1gVar.c;
                    l6.c();
                    rwf.n((rwf) l6.b, i62222222222222222222222);
                    l6.c();
                    rwf.o((rwf) l6.b, (int) (z1gVar.d - z1gVar.f));
                    int i72222222222222222222222 = (int) (z1gVar.e - z1gVar.f);
                    l6.c();
                    rwf.p((rwf) l6.b, i72222222222222222222222);
                    arrayList3.add((rwf) l6.a());
                    m = m;
                    i4 = 2;
                }
                kwfVar = m;
                l2.c();
                zwf.p((zwf) l2.b, arrayList3);
            } else {
                kwfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (xyd xydVar : map.values()) {
                    xydVar.getClass();
                    bxf l7 = dxf.l();
                    byte b3 = xydVar.e;
                    l7.c();
                    dxf.p((dxf) l7.b, b3);
                    int i8 = xydVar.d.get();
                    l7.c();
                    dxf.m((dxf) l7.b, i8);
                    int i9 = (int) (xydVar.a - xydVar.c);
                    l7.c();
                    dxf.n((dxf) l7.b, i9);
                    l7.c();
                    dxf.o((dxf) l7.b, (int) (xydVar.b - xydVar.c));
                    arrayList4.add((dxf) l7.a());
                }
                l2.c();
                zwf.r((zwf) l2.b, arrayList4);
            }
            kwfVar.c();
            mwf.q((mwf) kwfVar.b, (zwf) l2.a());
            y9gVar.f.a((mwf) kwfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(ei9.a(cls))) {
            Object a = ((jv2) this.f).a(cls);
            if (!cls.equals(uf9.class)) {
                return a;
            }
            uf9 uf9Var = (uf9) a;
            return new Object();
        }
        ov9.b(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(ei9 ei9Var) {
        if (((Set) this.e).contains(ei9Var)) {
            return ((jv2) this.f).b(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final ne9 c(Class cls) {
        return f(ei9.a(cls));
    }

    @Override
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = ayc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final qa8 e(ei9 ei9Var) {
        if (((Set) this.d).contains(ei9Var)) {
            return ((jv2) this.f).e(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final ne9 f(ei9 ei9Var) {
        if (((Set) this.c).contains(ei9Var)) {
            return ((jv2) this.f).f(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final Object g(ei9 ei9Var) {
        if (((Set) this.b).contains(ei9Var)) {
            return ((jv2) this.f).g(ei9Var);
        }
        ov9.b(ei9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 4:
                return new ni3((Executor) ((me9) this.b).mo24get(), (rt7) ((me9) this.c).mo24get(), (b73) ((xh8) this.d).mo24get(), (daa) ((me9) this.e).mo24get(), (daa) ((me9) this.f).mo24get());
            case 11:
                return new qr9((ncc) ((le9) this.b).mo24get(), (qr4) ((up4) this.c).b, (tt) ((le9) this.d).mo24get(), (sr9) ((le9) this.e).mo24get(), (vua) ((le9) this.f).mo24get());
            default:
                return new usa((hr4) ((up4) this.b).b, (qr4) ((up4) this.c).b, (yta) ((le9) this.d).mo24get(), (zb4) ((le9) this.e).mo24get(), (k23) ((up4) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = lkd.b;
        BigInteger bigInteger3 = lkd.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = lkd.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = lkd.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = lkd.d(b2, bArr2, bArr3);
                byte[] d2 = lkd.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                tk4.b("wear-auth: built answer; session " + lkd.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            wo6.j("peer pubkey out of range");
            return null;
        }
        w5c.h("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final w9e i() {
        String str;
        String str2;
        zkf.i((String) this.f, "setActionToken is required before calling build().");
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
        zkf.i((String) this.c, "setObject is required before calling build().");
        zkf.i((String) this.d, "setObject is required before calling build().");
        return new w9e("AssistAction", (String) this.c, (String) this.d, null, new e4e(), (String) this.e, (Bundle) this.b);
    }

    @Override
    public final long j(int i) {
        return ((long[]) this.c)[i];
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

    public final qa8 l(Class cls) {
        return e(ei9.a(cls));
    }

    public final void m(oy2 oy2Var) {
        wga wgaVar = (wga) this.b;
        uc5 uc5Var = new uc5(this, oy2Var);
        wgaVar.getClass();
        zkf.e("getMapAsync() must be called on the main thread");
        qv2 qv2Var = (qv2) wgaVar.b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var != null) {
            xh8Var.N(uc5Var);
        } else {
            ((ArrayList) qv2Var.h).add(uc5Var);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((hba) this.f).d;
        jba jbaVar = (jba) this.e;
        jba jbaVar2 = (jba) this.c;
        jba jbaVar3 = (jba) this.d;
        boolean isAttachedToWindow = ((dha) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = y50.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            jbaVar2.e(false, isAttachedToWindow);
            jbaVar3.e(false, isAttachedToWindow);
            jbaVar.e(true, isAttachedToWindow);
            cn.X3(jbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            jbaVar2.e(true, isAttachedToWindow);
            jbaVar3.e(false, isAttachedToWindow);
            jbaVar.e(false, isAttachedToWindow);
            cn.X3(jbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            jbaVar3.c(xo6.a0("UpToFileSize", null, 2131743269, cn.j0(j, true, false)), false, true);
            jbaVar2.e(false, isAttachedToWindow);
            jbaVar3.e(true, isAttachedToWindow);
            jbaVar.e(false, isAttachedToWindow);
            cn.X3(jbaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = j;
            saveToGallerySettingsActivity.k0();
        }
    }

    @Override
    public final List p(long j) {
        cl3[] cl3VarArr;
        trc trcVar = (trc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        trcVar.g(j, trcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        trcVar.i(j, false, trcVar.h, treeMap);
        trcVar.h(j, (Map) this.d, hashMap, trcVar.h, treeMap);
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
                wrc wrcVar = (wrc) hashMap.get(pair.first);
                wrcVar.getClass();
                arrayList2.add(new o93(null, null, null, decodeByteArray, wrcVar.c, 0, wrcVar.e, wrcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, wrcVar.f, wrcVar.g, false, -16777216, wrcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            wrc wrcVar2 = (wrc) hashMap.get(entry.getKey());
            wrcVar2.getClass();
            n93 n93Var = (n93) entry.getValue();
            CharSequence charSequence = n93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (cl3 cl3Var : (cl3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cl3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(cl3Var), spannableStringBuilder.getSpanEnd(cl3Var), (CharSequence) "");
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
            float f = wrcVar2.c;
            int i10 = wrcVar2.d;
            n93Var.e = f;
            n93Var.f = i10;
            n93Var.g = wrcVar2.e;
            n93Var.h = wrcVar2.b;
            n93Var.l = wrcVar2.f;
            float f2 = wrcVar2.i;
            int i11 = wrcVar2.h;
            n93Var.k = f2;
            n93Var.j = i11;
            n93Var.p = wrcVar2.j;
            arrayList2.add(n93Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        hr4 hr4Var = (hr4) this.c;
        hr4Var.a();
        Context context = hr4Var.a;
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

    public final vzb s(int i) {
        vzb vzbVar;
        HashMap hashMap = (HashMap) this.c;
        vzb vzbVar2 = (vzb) hashMap.get(Integer.valueOf(i));
        if (vzbVar2 != null) {
            return vzbVar2;
        }
        final ab7 ab7Var = (ab7) this.e;
        ab7Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            vzbVar = new vzb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    ab7 ab7Var2 = ab7Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return di3.e((Class) obj, ab7Var2);
                                        case 1:
                                            return di3.e((Class) obj, ab7Var2);
                                        case 2:
                                            return di3.e((Class) obj, ab7Var2);
                                        default:
                                            return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                                    }
                                }
                            };
                        } else {
                            wo6.j(dg9.m(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        vzbVar = new bi3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(ed7.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(ed7.class);
                    vzbVar = new vzb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            ab7 ab7Var2 = ab7Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return di3.e((Class) obj, ab7Var2);
                                case 1:
                                    return di3.e((Class) obj, ab7Var2);
                                case 2:
                                    return di3.e((Class) obj, ab7Var2);
                                default:
                                    return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(ed7.class);
                vzbVar = new vzb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        ab7 ab7Var2 = ab7Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return di3.e((Class) obj, ab7Var2);
                            case 1:
                                return di3.e((Class) obj, ab7Var2);
                            case 2:
                                return di3.e((Class) obj, ab7Var2);
                            default:
                                return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(ed7.class);
            vzbVar = new vzb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    ab7 ab7Var2 = ab7Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return di3.e((Class) obj, ab7Var2);
                        case 1:
                            return di3.e((Class) obj, ab7Var2);
                        case 2:
                            return di3.e((Class) obj, ab7Var2);
                        default:
                            return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), vzbVar);
        return vzbVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq2.v(int, int, android.content.Intent):void");
    }

    public final void x() {
        wga wgaVar = (wga) this.b;
        qv2 qv2Var = (qv2) wgaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            qv2Var.getClass();
            qv2Var.w(new xud(qv2Var, (byte) 0));
            if (((xh8) qv2Var.a) == null) {
                qv2.v(wgaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var != null) {
            try {
                xof xofVar = (xof) xh8Var.c;
                xofVar.V(xofVar.R(), 5);
                return;
            } catch (RemoteException e) {
                uod.k(e);
                return;
            }
        }
        while (!((LinkedList) qv2Var.b).isEmpty() && ((xud) ((LinkedList) qv2Var.b).getLast()).a() >= 1) {
            ((LinkedList) qv2Var.b).removeLast();
        }
    }

    public final void z() {
        if (((ak3) this.f).x) {
            ((Executor) this.b).execute(new kg3((d1d) this.c, (byte) 3));
            re3.c();
            return;
        }
        ((a1d) this.d).f(new tj3((ak3) this.f, (byte) 3), true);
    }

    @Override
    public final void w() {
    }

    public rq2(byte b, boolean z) {
        this.a = b;
    }

    public rq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public rq2(vye vyeVar, kzd kzdVar, String str) {
        this.a = (byte) 25;
        this.b = vyeVar;
        this.c = kzdVar;
        this.d = str;
        this.f = new jxd(this, (byte) 10);
    }

    public rq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = iw3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public rq2(Context context) {
        this(context, new vy5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public rq2(Context context, hr4 hr4Var, qr4 qr4Var, fr frVar, pt7 pt7Var) {
        this.a = (byte) 7;
        this.b = new bc5(context, hj4.t, yp.g, ac5.c);
        this.c = hr4Var;
        this.d = qr4Var;
        this.e = frVar;
        this.f = pt7Var;
    }

    public rq2(Context context, vy5 vy5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = vy5Var;
        K();
    }

    public rq2(yu2 yu2Var, jv2 jv2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<fl3> set = yu2Var.c;
        Set set2 = yu2Var.g;
        for (fl3 fl3Var : set) {
            byte b = fl3Var.c;
            byte b2 = fl3Var.b;
            boolean z = b == 0;
            ei9 ei9Var = fl3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(ei9Var);
                } else {
                    hashSet.add(ei9Var);
                }
            } else if (b == 2) {
                hashSet3.add(ei9Var);
            } else if (b2 == 2) {
                hashSet5.add(ei9Var);
            } else {
                hashSet2.add(ei9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(ei9.a(uf9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = jv2Var;
    }

    public rq2(trc trcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = trcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        trcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public rq2(dw2 dw2Var, kl6 kl6Var, h1c h1cVar, unc uncVar) {
        this.a = (byte) 6;
        this.b = kl6Var;
        this.c = h1cVar;
        this.d = uncVar;
        this.f = uncVar;
        this.e = new AtomicInteger();
    }

    public rq2(Activity activity, WallpapersListActivity wallpapersListActivity, sjd sjdVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = sjdVar;
    }

    public rq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public rq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public rq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public rq2(yg3 yg3Var, wuf wufVar) {
        this.a = (byte) 3;
        this.b = yg3Var;
        this.f = wufVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
