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
public final class rn2 implements ta4, e29, sn5, d29, gs2, e4a, ekb {
    public static final ky6 h = new ky6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rn2(int[] iArr, int i, s28[] s28VarArr) {
        qn2 qn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = s28VarArr;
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
                lo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new u28(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new qn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (qn2Var = (qn2) priorityQueue.poll()) != null) {
            int i11 = qn2Var.b;
            int i12 = qn2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            rn2 rn2Var = qn2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = qn2Var.e - qn2Var.d;
                int i14 = qn2Var.g - qn2Var.f;
                int i15 = qn2Var.i - qn2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) rn2Var.b;
                int[] iArr5 = (int[]) rn2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, qn2Var.b + 1);
                t(i2, i12, qn2Var.b, iArr4);
                int i16 = qn2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = qn2Var.b;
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
                qn2 qn2Var2 = new qn2(rn2Var, i12 + 1, qn2Var.b);
                qn2Var.b = i12;
                qn2Var.a();
                priorityQueue.offer(qn2Var2);
                priorityQueue.offer(qn2Var);
            } else {
                knb.g("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            qn2 qn2Var3 = (qn2) it.next();
            rn2 rn2Var2 = qn2Var3.j;
            int[] iArr6 = (int[]) rn2Var2.b;
            int[] iArr7 = (int[]) rn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = qn2Var3.a; i24 <= qn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            u28 u28Var = new u28(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(u28Var.b())) {
                arrayList.add(u28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(rn2 rn2Var, ftf ftfVar) {
        usf M;
        byte b = ftfVar.e;
        if (b == 2 && ((usf) rn2Var.e) != null) {
            rn2Var.N();
        }
        if (b == 2) {
            M = new usf((phe) rn2Var.b, (String) rn2Var.d);
            rn2Var.e = M;
        } else {
            M = rn2Var.M();
            rn2Var.e = M;
        }
        v2f.h(M);
        ftfVar.d = M.h;
        M.b.add(ftfVar);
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
        o3c o3cVar = (o3c) ((eu) this.b).b;
        o3cVar.getClass();
        o3cVar.f(new mdd(o3cVar, (byte) 1));
    }

    public final void B() {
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
            wc8 wc8Var = new wc8(2, false, false, null);
            wc8Var.F = false;
            wc8Var.Y = new yc9(this, (byte) 18);
            wallpapersListActivity.presentFragment(wc8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    public final void C(String str, String... strArr) {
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
                    khf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        khf.a(sb2.toString());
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
                    khf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        khf.a("String array is empty and is ignored by put method.");
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((TextView) this.c).setAlpha(ol.S1(0.5f, 1.0f, ((cn0) this.e).e));
        ((cw1) this.f).b(this);
    }

    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((zj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new iv7("Firebase-Messaging-Network-Io"));
            return ((kl4) ((ll4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final rn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rn2 rn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            cl4 cl4Var = (cl4) rn2Var.c;
                            cl4Var.a();
                            rl4 rl4Var = cl4Var.c;
                            String str3 = rl4Var.a;
                            cl4Var.a();
                            he9 he9Var = new he9(zj7.b(cl4Var), rl4Var.b, str3, str, str2);
                            jd4 jd4Var = (jd4) rn2Var.b;
                            tpb b2 = upb.b();
                            b2.c = new bb4[]{pvd.a};
                            b2.a = new jpb(jd4Var, he9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return jd4Var.e(0, b2.a()).continueWith(executorService, new qc4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.q(task));
                            }
                            return ((kl4) ((ll4) rn2Var.d)).e().continueWithTask(executorService, new qc4(rn2Var, ((wa0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final rn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rn2 rn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            cl4 cl4Var = (cl4) rn2Var.c;
                            cl4Var.a();
                            rl4 rl4Var = cl4Var.c;
                            String str3 = rl4Var.a;
                            cl4Var.a();
                            he9 he9Var = new he9(zj7.b(cl4Var), rl4Var.b, str3, str, str2);
                            jd4 jd4Var = (jd4) rn2Var.b;
                            tpb b2 = upb.b();
                            b2.c = new bb4[]{pvd.a};
                            b2.a = new jpb(jd4Var, he9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return jd4Var.e(0, b2.a()).continueWith(executorService, new qc4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.q(task));
                            }
                            return ((kl4) ((ll4) rn2Var.d)).e().continueWithTask(executorService, new qc4(rn2Var, ((wa0) task.getResult()).a));
                    }
                }
            });
        }
        qp qpVar = (qp) this.e;
        String b = zj7.b((cl4) qpVar.a);
        Bundle bundle = new Bundle();
        try {
            qpVar.k(b, bundle, r);
            ev9 ev9Var = (ev9) qpVar.c;
            oq3 oq3Var = oq3.d;
            hsf hsfVar = ev9Var.c;
            if (hsfVar.b() < 12000000) {
                if (hsfVar.a() != 0) {
                    forException = ev9Var.d(bundle).continueWithTask(oq3Var, new qib(ev9Var, bundle, false, (byte) 26));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                qrf t = qrf.t(ev9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new mmf(i, 1, bundle, (byte) 1)).continueWith(oq3Var, qhd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new pc((byte) 1), new el4(qpVar));
    }

    public final void F() {
        cd3 cd3Var = (cd3) this.b;
        synchronized (cd3Var) {
            cd3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(t59.a(cls));
    }

    public final boolean I(float[] fArr) {
        s28[] s28VarArr = (s28[]) this.e;
        if (s28VarArr != null && s28VarArr.length > 0) {
            for (s28 s28Var : s28VarArr) {
                s28Var.getClass();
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
        hae haeVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            bq5 bq5Var = (bq5) this.c;
            int i2 = bq5Var.b;
            if (i2 != 0 && (i = bq5Var.c) != 0) {
                haeVar = new hae(context, i2, i, this);
                this.e = haeVar;
            } else {
                haeVar = new hae(context, 0, 0, this);
                this.e = haeVar;
            }
            Uri uri2 = (Uri) this.d;
            v2f.h(uri2);
            haeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        hae haeVar = (hae) this.e;
        if (haeVar != null) {
            haeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final usf M() {
        if (((usf) this.e) == null) {
            usf usfVar = new usf((phe) this.b, (String) this.d);
            this.e = usfVar;
            usfVar.b(1);
        }
        return (usf) this.e;
    }

    public final void N() {
        int i;
        fff fffVar;
        int i2;
        int i3;
        long j;
        usf usfVar = (usf) this.e;
        if (usfVar != null) {
            Map map = usfVar.e;
            List<vkf> list = usfVar.d;
            List<zgd> list2 = usfVar.c;
            List<ftf> list3 = usfVar.b;
            me1 me1Var = usfVar.j;
            if (me1Var != null) {
                me1Var.l = null;
                usfVar.j = null;
            }
            long j2 = usfVar.i;
            fff m = hff.m();
            m.c();
            hff.t((hff) m.b, j2);
            String str = usfVar.l;
            if (str != null) {
                m.c();
                hff.y((hff) m.b, str);
            }
            String str2 = usfVar.m;
            if (str2 != null) {
                m.c();
                hff.u((hff) m.b, str2);
            }
            pef l = sef.l();
            String str3 = usf.o;
            l.c();
            sef.n((sef) l.b, str3);
            String str4 = usfVar.g;
            l.c();
            sef.m((sef) l.b, str4);
            m.c();
            hff.r((hff) m.b, (sef) l.a());
            py2 py2Var = usfVar.a;
            sff l2 = uff.l();
            Object zza = py2Var.zza();
            if (zza != null) {
                ohf l3 = qhf.l();
                l3.c();
                qhf.m((qhf) l3.b, (String) zza);
                l2.c();
                uff.m((uff) l2.b, (qhf) l3.a());
            }
            String str5 = usfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ji6 ji6Var = usf.n;
                    Log.w(ji6Var.a, ji6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                uff.n((uff) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (ftf ftfVar : list3) {
                    ftfVar.getClass();
                    off l4 = qff.l();
                    byte b = ftfVar.e;
                    l4.c();
                    qff.p((qff) l4.b, b);
                    l4.c();
                    qff.m((qff) l4.b, (int) (ftfVar.b - ftfVar.d));
                    Integer num = ftfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        qff.n((qff) l4.b, intValue);
                    }
                    Boolean bool = ftfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        qff.o((qff) l4.b, booleanValue);
                    }
                    arrayList.add((qff) l4.a());
                }
                l2.c();
                uff.o((uff) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (zgd zgdVar : list2) {
                    zgdVar.getClass();
                    bgf l5 = dgf.l();
                    l5.c();
                    dgf.m((dgf) l5.b, (int) (zgdVar.b - zgdVar.c));
                    byte b2 = zgdVar.a;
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
                    dgf.n((dgf) l5.b, i3);
                    arrayList2.add((dgf) l5.a());
                }
                i = 1;
                l2.c();
                uff.q((uff) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (vkf vkfVar : list) {
                    String str6 = vkfVar.a;
                    kff l6 = mff.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5);
                                int i6 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52);
                                int i62 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522);
                                int i622 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222);
                                int i6222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222);
                                int i62222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222);
                                int i622222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222);
                                int i6222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222222);
                                int i62222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222222);
                                int i622222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222222);
                                int i6222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222222222);
                                int i62222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222222222);
                                int i622222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222222222);
                                int i6222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222222222222);
                                int i62222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222222222222);
                                int i622222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222222222222);
                                int i6222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222222222222222);
                                int i62222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222222222222222);
                                int i622222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222222222222222);
                                int i6222222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i52222222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i52222222222222222222);
                                int i62222222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i62222222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i72222222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i72222222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i522222222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i522222222222222222222);
                                int i622222222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i622222222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i722222222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i722222222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                mff.q((mff) l6.b, i2);
                                int i5222222222222222222222 = (int) vkfVar.b;
                                l6.c();
                                mff.m((mff) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = vkfVar.c;
                                l6.c();
                                mff.n((mff) l6.b, i6222222222222222222222);
                                l6.c();
                                mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                                int i7222222222222222222222 = (int) (vkfVar.e - vkfVar.f);
                                l6.c();
                                mff.p((mff) l6.b, i7222222222222222222222);
                                arrayList3.add((mff) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    mff.q((mff) l6.b, i2);
                    int i52222222222222222222222 = (int) vkfVar.b;
                    l6.c();
                    mff.m((mff) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = vkfVar.c;
                    l6.c();
                    mff.n((mff) l6.b, i62222222222222222222222);
                    l6.c();
                    mff.o((mff) l6.b, (int) (vkfVar.d - vkfVar.f));
                    int i72222222222222222222222 = (int) (vkfVar.e - vkfVar.f);
                    l6.c();
                    mff.p((mff) l6.b, i72222222222222222222222);
                    arrayList3.add((mff) l6.a());
                    m = m;
                    i4 = 2;
                }
                fffVar = m;
                l2.c();
                uff.p((uff) l2.b, arrayList3);
            } else {
                fffVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (lhd lhdVar : map.values()) {
                    lhdVar.getClass();
                    wff l7 = yff.l();
                    byte b3 = lhdVar.e;
                    l7.c();
                    yff.p((yff) l7.b, b3);
                    int i8 = lhdVar.d.get();
                    l7.c();
                    yff.m((yff) l7.b, i8);
                    int i9 = (int) (lhdVar.a - lhdVar.c);
                    l7.c();
                    yff.n((yff) l7.b, i9);
                    l7.c();
                    yff.o((yff) l7.b, (int) (lhdVar.b - lhdVar.c));
                    arrayList4.add((yff) l7.a());
                }
                l2.c();
                uff.r((uff) l2.b, arrayList4);
            }
            fffVar.c();
            hff.q((hff) fffVar.b, (uff) l2.a());
            usfVar.f.a((hff) fffVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = hic.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(t59.a(cls))) {
            Object b = ((gs2) this.f).b(cls);
            if (!cls.equals(n39.class)) {
                return b;
            }
            n39 n39Var = (n39) b;
            return new Object();
        }
        zf8.h(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set c(t59 t59Var) {
        if (((Set) this.e).contains(t59Var)) {
            return ((gs2) this.f).c(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final f29 e(Class cls) {
        return i(t59.a(cls));
    }

    @Override
    public final List f(long j) {
        mg3[] mg3VarArr;
        lcc lccVar = (lcc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        lccVar.g(j, lccVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        lccVar.i(j, false, lccVar.h, treeMap);
        lccVar.h(j, (Map) this.d, hashMap, lccVar.h, treeMap);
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
                occ occVar = (occ) hashMap.get(pair.first);
                occVar.getClass();
                arrayList2.add(new l63(null, null, null, decodeByteArray, occVar.c, 0, occVar.e, occVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, occVar.f, occVar.g, false, -16777216, occVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            occ occVar2 = (occ) hashMap.get(entry.getKey());
            occVar2.getClass();
            k63 k63Var = (k63) entry.getValue();
            CharSequence charSequence = k63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (mg3 mg3Var : (mg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), mg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(mg3Var), spannableStringBuilder.getSpanEnd(mg3Var), (CharSequence) "");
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
            float f = occVar2.c;
            int i10 = occVar2.d;
            k63Var.e = f;
            k63Var.f = i10;
            k63Var.g = occVar2.e;
            k63Var.h = occVar2.b;
            k63Var.l = occVar2.f;
            float f2 = occVar2.i;
            int i11 = occVar2.h;
            k63Var.k = f2;
            k63Var.j = i11;
            k63Var.p = occVar2.j;
            arrayList2.add(k63Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 4:
                return new qe3((Executor) ((e29) this.b).mo11get(), (bk7) ((e29) this.c).mo11get(), (no3) ((ys9) this.d).mo11get(), (nx9) ((e29) this.e).mo11get(), (nx9) ((e29) this.f).mo11get());
            case 9:
                return new kf9((pxb) ((d29) this.b).mo11get(), (ll4) ((ju5) this.c).a, (es) ((d29) this.d).mo11get(), (mf9) ((d29) this.e).mo11get(), (kha) ((d29) this.f).mo11get());
            default:
                return new lfa((cl4) ((ju5) this.b).a, (ll4) ((ju5) this.c).a, (oga) ((d29) this.d).mo11get(), (z64) ((d29) this.e).mo11get(), (jz2) ((ju5) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final yy7 h(t59 t59Var) {
        if (((Set) this.d).contains(t59Var)) {
            return ((gs2) this.f).h(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final f29 i(t59 t59Var) {
        if (((Set) this.c).contains(t59Var)) {
            return ((gs2) this.f).i(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final Object j(t59 t59Var) {
        if (((Set) this.b).contains(t59Var)) {
            return ((gs2) this.f).j(t59Var);
        }
        zf8.h(t59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = b3d.b;
        BigInteger bigInteger3 = b3d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = b3d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = b3d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = b3d.d(b2, bArr2, bArr3);
                byte[] d2 = b3d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                ve4.b("wear-auth: built answer; session " + b3d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            of6.i("peer pubkey out of range");
            return null;
        }
        knb.g("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final psd l() {
        String str;
        String str2;
        v2f.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        C("actionToken", (String) this.f);
        String str3 = (String) this.c;
        String str4 = null;
        if (str3 == null) {
            str = null;
        } else {
            str = new String(str3);
        }
        if (str == null) {
            this.c = "AssistAction";
            C("name", "AssistAction");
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
            C("url", str2);
        }
        v2f.i((String) this.c, "setObject is required before calling build().");
        v2f.i((String) this.d, "setObject is required before calling build().");
        return new psd("AssistAction", (String) this.c, (String) this.d, null, new wmd(), (String) this.e, (Bundle) this.b);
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
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((py9) this.f).d;
        ry9 ry9Var = (ry9) this.e;
        ry9 ry9Var2 = (ry9) this.c;
        ry9 ry9Var3 = (ry9) this.d;
        boolean isAttachedToWindow = ((f4a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = z00.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            ry9Var2.e(false, isAttachedToWindow);
            ry9Var3.e(false, isAttachedToWindow);
            ry9Var.e(true, isAttachedToWindow);
            ol.U3(ry9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            ry9Var2.e(true, isAttachedToWindow);
            ry9Var3.e(false, isAttachedToWindow);
            ry9Var.e(false, isAttachedToWindow);
            ol.U3(ry9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            ry9Var3.c(pf6.a0("UpToFileSize", null, 2131743464, ol.j0(j, true, false)), false, true);
            ry9Var2.e(false, isAttachedToWindow);
            ry9Var3.e(true, isAttachedToWindow);
            ry9Var.e(false, isAttachedToWindow);
            ol.U3(ry9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final yy7 o(Class cls) {
        return h(t59.a(cls));
    }

    public final void p(lv2 lv2Var) {
        eu euVar = (eu) this.b;
        j45 j45Var = new j45(this, lv2Var);
        euVar.getClass();
        v2f.e("getMapAsync() must be called on the main thread");
        o3c o3cVar = (o3c) euVar.b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var != null) {
            ys9Var.s(j45Var);
        } else {
            ((ArrayList) o3cVar.h).add(j45Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        cl4 cl4Var = (cl4) this.c;
        cl4Var.a();
        Context context = cl4Var.a;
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

    public final ilb s(int i) {
        ilb ilbVar;
        HashMap hashMap = (HashMap) this.c;
        ilb ilbVar2 = (ilb) hashMap.get(Integer.valueOf(i));
        if (ilbVar2 != null) {
            return ilbVar2;
        }
        final n17 n17Var = (n17) this.e;
        n17Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ilbVar = new ilb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    n17 n17Var2 = n17Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return ie3.e((Class) obj, n17Var2);
                                        case 1:
                                            return ie3.e((Class) obj, n17Var2);
                                        case 2:
                                            return ie3.e((Class) obj, n17Var2);
                                        default:
                                            return new n19(n17Var2, (cd3) ((rn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            of6.i(dn9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        ilbVar = new ge3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(r37.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(r37.class);
                    ilbVar = new ilb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            n17 n17Var2 = n17Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return ie3.e((Class) obj, n17Var2);
                                case 1:
                                    return ie3.e((Class) obj, n17Var2);
                                case 2:
                                    return ie3.e((Class) obj, n17Var2);
                                default:
                                    return new n19(n17Var2, (cd3) ((rn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(r37.class);
                ilbVar = new ilb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        n17 n17Var2 = n17Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return ie3.e((Class) obj, n17Var2);
                            case 1:
                                return ie3.e((Class) obj, n17Var2);
                            case 2:
                                return ie3.e((Class) obj, n17Var2);
                            default:
                                return new n19(n17Var2, (cd3) ((rn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(r37.class);
            ilbVar = new ilb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    n17 n17Var2 = n17Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return ie3.e((Class) obj, n17Var2);
                        case 1:
                            return ie3.e((Class) obj, n17Var2);
                        case 2:
                            return ie3.e((Class) obj, n17Var2);
                        default:
                            return new n19(n17Var2, (cd3) ((rn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), ilbVar);
        return ilbVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn2.v(int, int, android.content.Intent):void");
    }

    public final void w() {
        eu euVar = (eu) this.b;
        o3c o3cVar = (o3c) euVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            o3cVar.getClass();
            o3cVar.f(new mdd(o3cVar, (byte) 0));
            if (((ys9) o3cVar.b) == null) {
                o3c.d(euVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        o3c o3cVar = (o3c) ((eu) this.b).b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var != null) {
            try {
                s7f s7fVar = (s7f) ys9Var.c;
                s7fVar.V(s7fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        while (!((LinkedList) o3cVar.c).isEmpty() && ((mdd) ((LinkedList) o3cVar.c).getLast()).a() >= 1) {
            ((LinkedList) o3cVar.c).removeLast();
        }
    }

    public final void z() {
        o3c o3cVar = (o3c) ((eu) this.b).b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var != null) {
            try {
                s7f s7fVar = (s7f) ys9Var.c;
                s7fVar.V(s7fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        while (!((LinkedList) o3cVar.c).isEmpty() && ((mdd) ((LinkedList) o3cVar.c).getLast()).a() >= 5) {
            ((LinkedList) o3cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void G(float f, int i) {
    }

    public rn2(Object obj, Object obj2, Object obj3, Object obj4, e29 e29Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = e29Var;
    }

    public rn2(phe pheVar, aid aidVar, String str) {
        this.a = (byte) 23;
        this.b = pheVar;
        this.c = aidVar;
        this.d = str;
        this.f = new nhe(this, (byte) 4);
    }

    public rn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = nr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public rn2(Context context) {
        this(context, new bq5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public rn2(Context context, cl4 cl4Var, ll4 ll4Var, qp qpVar, zj7 zj7Var) {
        this.a = (byte) 5;
        this.b = new r35(context, jd4.t, jo.g, q35.c);
        this.c = cl4Var;
        this.d = ll4Var;
        this.e = qpVar;
        this.f = zj7Var;
    }

    public rn2(Context context, bq5 bq5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = bq5Var;
        K();
    }

    public rn2(vr2 vr2Var, gs2 gs2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<pg3> set = vr2Var.c;
        Set set2 = vr2Var.g;
        for (pg3 pg3Var : set) {
            byte b = pg3Var.c;
            byte b2 = pg3Var.b;
            boolean z = b == 0;
            t59 t59Var = pg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(t59Var);
                } else {
                    hashSet.add(t59Var);
                }
            } else if (b == 2) {
                hashSet3.add(t59Var);
            } else if (b2 == 2) {
                hashSet5.add(t59Var);
            } else {
                hashSet2.add(t59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(t59.a(n39.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = gs2Var;
    }

    public rn2(lcc lccVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = lccVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        lccVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public rn2(Activity activity, WallpapersListActivity wallpapersListActivity, g2d g2dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = g2dVar;
    }

    public rn2(byte b, boolean z) {
        this.a = b;
    }

    public rn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public rn2(cw1 cw1Var) {
        this.a = (byte) 2;
        this.f = cw1Var;
        j63 j63Var = j63.h;
        this.d = new cn0(0, this, j63Var, 320L, true);
        this.e = new cn0(1, this, j63Var, 320L, true);
    }

    public rn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public rn2(py9 py9Var, f4a f4aVar, ry9 ry9Var, ry9 ry9Var2, ry9 ry9Var3) {
        this.a = (byte) 12;
        this.f = py9Var;
        this.b = f4aVar;
        this.c = ry9Var;
        this.d = ry9Var2;
        this.e = ry9Var3;
    }

    public rn2(cd3 cd3Var, mpf mpfVar) {
        this.a = (byte) 3;
        this.b = cd3Var;
        this.f = mpfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
