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
public final class rn2 implements sa4, l39, ao5, k39, hs2, m5a, rlb {
    public static final wy6 h = new wy6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rn2(int[] iArr, int i, a48[] a48VarArr) {
        qn2 qn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = a48VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int t = (t(Color.red(i4), 8, 5) << 10) | (t(Color.green(i4), 8, 5) << 5) | t(Color.blue(i4), 8, 5);
            iArr[i3] = t;
            iArr2[t] = iArr2[t] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(t((i6 >> 10) & 31, 5, 8), t((i6 >> 5) & 31, 5, 8), t(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                mo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new c48(Color.rgb(t((i10 >> 10) & 31, 5, 8), t((i10 >> 5) & 31, 5, 8), t(i10 & 31, 5, 8)), iArr2[i10]));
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
                s(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, qn2Var.b + 1);
                s(i2, i12, qn2Var.b, iArr4);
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
                xob.c("Can not split a box with only 1 color");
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
            c48 c48Var = new c48(Color.rgb(t(Math.round(i20 / f), 5, 8), t(Math.round(i22 / f), 5, 8), t(Math.round(i23 / f), 5, 8)), i21);
            if (!H(c48Var.b())) {
                arrayList.add(c48Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(rn2 rn2Var, uuf uufVar) {
        juf M;
        byte b = uufVar.e;
        if (b == 2 && ((juf) rn2Var.e) != null) {
            rn2Var.N();
        }
        if (b == 2) {
            M = new juf((dje) rn2Var.b, (String) rn2Var.d);
            rn2Var.e = M;
        } else {
            M = rn2Var.M();
            rn2Var.e = M;
        }
        n4f.h(M);
        uufVar.d = M.h;
        M.b.add(uufVar);
    }

    public static Exception o(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void s(int i, int i2, int i3, int[] iArr) {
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

    public static int t(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((TextView) this.c).setAlpha(pl.T1(0.5f, 1.0f, ((dn0) this.e).e));
        ((cw1) this.f).b(this);
    }

    public final void B() {
        c5c c5cVar = (c5c) ((fu) this.b).b;
        c5cVar.getClass();
        c5cVar.f(new afd(c5cVar, (byte) 1));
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
            ee8 ee8Var = new ee8(2, false, false, null);
            ee8Var.F = false;
            ee8Var.Y = new mc9(this, (byte) 20);
            wallpapersListActivity.presentFragment(ee8Var);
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
                    djf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        djf.a(sb2.toString());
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
                    djf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        djf.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean q = q();
        if (q && ((kk7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new sw7("Firebase-Messaging-Network-Io"));
            return ((ul4) ((vl4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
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
                                return Tasks.forException(rn2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ml4 ml4Var = (ml4) rn2Var.c;
                            ml4Var.a();
                            bm4 bm4Var = ml4Var.c;
                            String str3 = bm4Var.a;
                            ml4Var.a();
                            mf9 mf9Var = new mf9(kk7.b(ml4Var), bm4Var.b, str3, str, str2);
                            sd4 sd4Var = (sd4) rn2Var.b;
                            grb b2 = hrb.b();
                            b2.c = new ab4[]{exd.a};
                            b2.a = new wqb(sd4Var, mf9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return sd4Var.e(0, b2.a()).continueWith(executorService, new ad4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.o(task));
                            }
                            return ((ul4) ((vl4) rn2Var.d)).e().continueWithTask(executorService, new ad4(rn2Var, ((xa0) task.getResult()).a));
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
                                return Tasks.forException(rn2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ml4 ml4Var = (ml4) rn2Var.c;
                            ml4Var.a();
                            bm4 bm4Var = ml4Var.c;
                            String str3 = bm4Var.a;
                            ml4Var.a();
                            mf9 mf9Var = new mf9(kk7.b(ml4Var), bm4Var.b, str3, str, str2);
                            sd4 sd4Var = (sd4) rn2Var.b;
                            grb b2 = hrb.b();
                            b2.c = new ab4[]{exd.a};
                            b2.a = new wqb(sd4Var, mf9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return sd4Var.e(0, b2.a()).continueWith(executorService, new ad4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rn2.o(task));
                            }
                            return ((ul4) ((vl4) rn2Var.d)).e().continueWithTask(executorService, new ad4(rn2Var, ((xa0) task.getResult()).a));
                    }
                }
            });
        }
        rp rpVar = (rp) this.e;
        String b = kk7.b((ml4) rpVar.a);
        Bundle bundle = new Bundle();
        try {
            rpVar.k(b, bundle, q);
            lw9 lw9Var = (lw9) rpVar.c;
            pq3 pq3Var = pq3.d;
            vtf vtfVar = lw9Var.c;
            if (vtfVar.b() < 12000000) {
                if (vtfVar.a() != 0) {
                    forException = lw9Var.d(bundle).continueWithTask(pq3Var, new dkb(lw9Var, bundle, false, (byte) 26));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                etf t = etf.t(lw9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new aof(i, 1, bundle, (byte) 1)).continueWith(pq3Var, ejd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new qc((byte) 1), new ol4(rpVar));
    }

    public final void F() {
        cd3 cd3Var = (cd3) this.b;
        synchronized (cd3Var) {
            cd3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(c79.a(cls));
    }

    public final boolean H(float[] fArr) {
        a48[] a48VarArr = (a48[]) this.e;
        if (a48VarArr != null && a48VarArr.length > 0) {
            for (a48 a48Var : a48VarArr) {
                a48Var.getClass();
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
        wbe wbeVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            jq5 jq5Var = (jq5) this.c;
            int i2 = jq5Var.b;
            if (i2 != 0 && (i = jq5Var.c) != 0) {
                wbeVar = new wbe(context, i2, i, this);
                this.e = wbeVar;
            } else {
                wbeVar = new wbe(context, 0, 0, this);
                this.e = wbeVar;
            }
            Uri uri2 = (Uri) this.d;
            n4f.h(uri2);
            wbeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        wbe wbeVar = (wbe) this.e;
        if (wbeVar != null) {
            wbeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final juf M() {
        if (((juf) this.e) == null) {
            juf jufVar = new juf((dje) this.b, (String) this.d);
            this.e = jufVar;
            jufVar.b(1);
        }
        return (juf) this.e;
    }

    public final void N() {
        int i;
        ugf ugfVar;
        int i2;
        int i3;
        long j;
        juf jufVar = (juf) this.e;
        if (jufVar != null) {
            Map map = jufVar.e;
            List<jmf> list = jufVar.d;
            List<nid> list2 = jufVar.c;
            List<uuf> list3 = jufVar.b;
            ne1 ne1Var = jufVar.j;
            if (ne1Var != null) {
                ne1Var.l = null;
                jufVar.j = null;
            }
            long j2 = jufVar.i;
            ugf m = wgf.m();
            m.c();
            wgf.t((wgf) m.b, j2);
            String str = jufVar.l;
            if (str != null) {
                m.c();
                wgf.y((wgf) m.b, str);
            }
            String str2 = jufVar.m;
            if (str2 != null) {
                m.c();
                wgf.u((wgf) m.b, str2);
            }
            dgf l = ggf.l();
            String str3 = juf.o;
            l.c();
            ggf.n((ggf) l.b, str3);
            String str4 = jufVar.g;
            l.c();
            ggf.m((ggf) l.b, str4);
            m.c();
            wgf.r((wgf) m.b, (ggf) l.a());
            py2 py2Var = jufVar.a;
            ghf l2 = ihf.l();
            Object zza = py2Var.zza();
            if (zza != null) {
                cjf l3 = ejf.l();
                l3.c();
                ejf.m((ejf) l3.b, (String) zza);
                l2.c();
                ihf.m((ihf) l2.b, (ejf) l3.a());
            }
            String str5 = jufVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ui6 ui6Var = juf.n;
                    Log.w(ui6Var.a, ui6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                ihf.n((ihf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (uuf uufVar : list3) {
                    uufVar.getClass();
                    chf l4 = ehf.l();
                    byte b = uufVar.e;
                    l4.c();
                    ehf.p((ehf) l4.b, b);
                    l4.c();
                    ehf.m((ehf) l4.b, (int) (uufVar.b - uufVar.d));
                    Integer num = uufVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        ehf.n((ehf) l4.b, intValue);
                    }
                    Boolean bool = uufVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        ehf.o((ehf) l4.b, booleanValue);
                    }
                    arrayList.add((ehf) l4.a());
                }
                l2.c();
                ihf.o((ihf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (nid nidVar : list2) {
                    nidVar.getClass();
                    phf l5 = rhf.l();
                    l5.c();
                    rhf.m((rhf) l5.b, (int) (nidVar.b - nidVar.c));
                    byte b2 = nidVar.a;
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
                    rhf.n((rhf) l5.b, i3);
                    arrayList2.add((rhf) l5.a());
                }
                i = 1;
                l2.c();
                ihf.q((ihf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (jmf jmfVar : list) {
                    String str6 = jmfVar.a;
                    zgf l6 = ahf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5);
                                int i6 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52);
                                int i62 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522);
                                int i622 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222);
                                int i6222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222);
                                int i62222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222);
                                int i622222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222);
                                int i6222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222222);
                                int i62222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222222);
                                int i622222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222222);
                                int i6222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222222222);
                                int i62222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222222222);
                                int i622222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222222222);
                                int i6222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222222222222);
                                int i62222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222222222222);
                                int i622222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222222222222);
                                int i6222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222222222222222);
                                int i62222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222222222222222);
                                int i622222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i52222222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i62222222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i72222222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i72222222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i522222222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i622222222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i722222222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i722222222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                ahf.q((ahf) l6.b, i2);
                                int i5222222222222222222222 = (int) jmfVar.b;
                                l6.c();
                                ahf.m((ahf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = jmfVar.c;
                                l6.c();
                                ahf.n((ahf) l6.b, i6222222222222222222222);
                                l6.c();
                                ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                                int i7222222222222222222222 = (int) (jmfVar.e - jmfVar.f);
                                l6.c();
                                ahf.p((ahf) l6.b, i7222222222222222222222);
                                arrayList3.add((ahf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    ahf.q((ahf) l6.b, i2);
                    int i52222222222222222222222 = (int) jmfVar.b;
                    l6.c();
                    ahf.m((ahf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = jmfVar.c;
                    l6.c();
                    ahf.n((ahf) l6.b, i62222222222222222222222);
                    l6.c();
                    ahf.o((ahf) l6.b, (int) (jmfVar.d - jmfVar.f));
                    int i72222222222222222222222 = (int) (jmfVar.e - jmfVar.f);
                    l6.c();
                    ahf.p((ahf) l6.b, i72222222222222222222222);
                    arrayList3.add((ahf) l6.a());
                    m = m;
                    i4 = 2;
                }
                ugfVar = m;
                l2.c();
                ihf.p((ihf) l2.b, arrayList3);
            } else {
                ugfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (zid zidVar : map.values()) {
                    zidVar.getClass();
                    khf l7 = mhf.l();
                    byte b3 = zidVar.e;
                    l7.c();
                    mhf.p((mhf) l7.b, b3);
                    int i8 = zidVar.d.get();
                    l7.c();
                    mhf.m((mhf) l7.b, i8);
                    int i9 = (int) (zidVar.a - zidVar.c);
                    l7.c();
                    mhf.n((mhf) l7.b, i9);
                    l7.c();
                    mhf.o((mhf) l7.b, (int) (zidVar.b - zidVar.c));
                    arrayList4.add((mhf) l7.a());
                }
                l2.c();
                ihf.r((ihf) l2.b, arrayList4);
            }
            ugfVar.c();
            wgf.q((wgf) ugfVar.b, (ihf) l2.a());
            jufVar.f.a((wgf) ugfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(c79.a(cls))) {
            Object a = ((hs2) this.f).a(cls);
            if (!cls.equals(v49.class)) {
                return a;
            }
            v49 v49Var = (v49) a;
            return new Object();
        }
        ab8.j(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(c79 c79Var) {
        if (((Set) this.e).contains(c79Var)) {
            return ((hs2) this.f).b(c79Var);
        }
        ab8.j(c79Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final m39 c(Class cls) {
        return e(c79.a(cls));
    }

    @Override
    public final g08 d(c79 c79Var) {
        if (((Set) this.d).contains(c79Var)) {
            return ((hs2) this.f).d(c79Var);
        }
        ab8.j(c79Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final m39 e(c79 c79Var) {
        if (((Set) this.c).contains(c79Var)) {
            return ((hs2) this.f).e(c79Var);
        }
        ab8.j(c79Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object f(c79 c79Var) {
        if (((Set) this.b).contains(c79Var)) {
            return ((hs2) this.f).f(c79Var);
        }
        ab8.j(c79Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] g() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = q4d.b;
        BigInteger bigInteger3 = q4d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = q4d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = q4d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = q4d.d(b2, bArr2, bArr3);
                byte[] d2 = q4d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                ef4.b("wear-auth: built answer; session " + q4d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            zf6.i("peer pubkey out of range");
            return null;
        }
        xob.c("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 4:
                return new qe3((Executor) ((l39) this.b).mo4get(), (mk7) ((l39) this.c).mo4get(), (oo3) ((du9) this.d).mo4get(), (uy9) ((l39) this.e).mo4get(), (uy9) ((l39) this.f).mo4get());
            case 9:
                return new pg9((fzb) ((k39) this.b).mo4get(), (vl4) ((ru5) this.c).a, (fs) ((k39) this.d).mo4get(), (rg9) ((k39) this.e).mo4get(), (ria) ((k39) this.f).mo4get());
            default:
                return new sga((ml4) ((ru5) this.b).a, (vl4) ((ru5) this.c).a, (vha) ((k39) this.d).mo4get(), (z64) ((k39) this.e).mo4get(), (jz2) ((ru5) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final int h(long j) {
        long[] jArr = (long[]) this.c;
        int b = wjc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final eud i() {
        String str;
        String str2;
        n4f.i((String) this.f, "setActionToken is required before calling build().");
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
        n4f.i((String) this.c, "setObject is required before calling build().");
        n4f.i((String) this.d, "setObject is required before calling build().");
        return new eud("AssistAction", (String) this.c, (String) this.d, null, new lod(), (String) this.e, (Bundle) this.b);
    }

    @Override
    public final int i0() {
        return 0;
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
    public final long k(int i) {
        return ((long[]) this.c)[i];
    }

    public final g08 l(Class cls) {
        return d(c79.a(cls));
    }

    public final void m(lv2 lv2Var) {
        fu fuVar = (fu) this.b;
        s45 s45Var = new s45(this, lv2Var);
        fuVar.getClass();
        n4f.e("getMapAsync() must be called on the main thread");
        c5c c5cVar = (c5c) fuVar.b;
        du9 du9Var = (du9) c5cVar.b;
        if (du9Var != null) {
            du9Var.r(s45Var);
        } else {
            ((ArrayList) c5cVar.h).add(s45Var);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((wz9) this.f).d;
        yz9 yz9Var = (yz9) this.e;
        yz9 yz9Var2 = (yz9) this.c;
        yz9 yz9Var3 = (yz9) this.d;
        boolean isAttachedToWindow = ((n5a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = a10.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            yz9Var2.e(false, isAttachedToWindow);
            yz9Var3.e(false, isAttachedToWindow);
            yz9Var.e(true, isAttachedToWindow);
            pl.V3(yz9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            yz9Var2.e(true, isAttachedToWindow);
            yz9Var3.e(false, isAttachedToWindow);
            yz9Var.e(false, isAttachedToWindow);
            pl.V3(yz9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            yz9Var3.c(ag6.a0("UpToFileSize", null, 2131743419, pl.j0(j, true, false)), false, true);
            yz9Var2.e(false, isAttachedToWindow);
            yz9Var3.e(true, isAttachedToWindow);
            yz9Var.e(false, isAttachedToWindow);
            pl.V3(yz9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    @Override
    public final List p(long j) {
        mg3[] mg3VarArr;
        aec aecVar = (aec) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        aecVar.g(j, aecVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        aecVar.i(j, false, aecVar.h, treeMap);
        aecVar.h(j, (Map) this.d, hashMap, aecVar.h, treeMap);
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
                dec decVar = (dec) hashMap.get(pair.first);
                decVar.getClass();
                arrayList2.add(new l63(null, null, null, decodeByteArray, decVar.c, 0, decVar.e, decVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, decVar.f, decVar.g, false, -16777216, decVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            dec decVar2 = (dec) hashMap.get(entry.getKey());
            decVar2.getClass();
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
            float f = decVar2.c;
            int i10 = decVar2.d;
            k63Var.e = f;
            k63Var.f = i10;
            k63Var.g = decVar2.e;
            k63Var.h = decVar2.b;
            k63Var.l = decVar2.f;
            float f2 = decVar2.i;
            int i11 = decVar2.h;
            k63Var.k = f2;
            k63Var.j = i11;
            k63Var.p = decVar2.j;
            arrayList2.add(k63Var.a());
        }
        return arrayList2;
    }

    public final boolean q() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ml4 ml4Var = (ml4) this.c;
        ml4Var.a();
        Context context = ml4Var.a;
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

    public final vmb r(int i) {
        vmb vmbVar;
        HashMap hashMap = (HashMap) this.c;
        vmb vmbVar2 = (vmb) hashMap.get(Integer.valueOf(i));
        if (vmbVar2 != null) {
            return vmbVar2;
        }
        final y17 y17Var = (y17) this.e;
        y17Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            vmbVar = new vmb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    y17 y17Var2 = y17Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return ie3.e((Class) obj, y17Var2);
                                        case 1:
                                            return ie3.e((Class) obj, y17Var2);
                                        case 2:
                                            return ie3.e((Class) obj, y17Var2);
                                        default:
                                            return new u29(y17Var2, (cd3) ((rn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            zf6.i(io9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        vmbVar = new ge3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(c47.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(c47.class);
                    vmbVar = new vmb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            y17 y17Var2 = y17Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return ie3.e((Class) obj, y17Var2);
                                case 1:
                                    return ie3.e((Class) obj, y17Var2);
                                case 2:
                                    return ie3.e((Class) obj, y17Var2);
                                default:
                                    return new u29(y17Var2, (cd3) ((rn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(c47.class);
                vmbVar = new vmb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        y17 y17Var2 = y17Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return ie3.e((Class) obj, y17Var2);
                            case 1:
                                return ie3.e((Class) obj, y17Var2);
                            case 2:
                                return ie3.e((Class) obj, y17Var2);
                            default:
                                return new u29(y17Var2, (cd3) ((rn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(c47.class);
            vmbVar = new vmb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    y17 y17Var2 = y17Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return ie3.e((Class) obj, y17Var2);
                        case 1:
                            return ie3.e((Class) obj, y17Var2);
                        case 2:
                            return ie3.e((Class) obj, y17Var2);
                        default:
                            return new u29(y17Var2, (cd3) ((rn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), vmbVar);
        return vmbVar;
    }

    public final void u(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn2.u(int, int, android.content.Intent):void");
    }

    public final void v() {
        fu fuVar = (fu) this.b;
        c5c c5cVar = (c5c) fuVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            c5cVar.getClass();
            c5cVar.f(new afd(c5cVar, (byte) 0));
            if (((du9) c5cVar.b) == null) {
                c5c.d(fuVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void w() {
        c5c c5cVar = (c5c) ((fu) this.b).b;
        du9 du9Var = (du9) c5cVar.b;
        if (du9Var != null) {
            try {
                h9f h9fVar = (h9f) du9Var.c;
                h9fVar.V(h9fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                b8d.j(e);
                return;
            }
        }
        while (!((LinkedList) c5cVar.c).isEmpty() && ((afd) ((LinkedList) c5cVar.c).getLast()).a() >= 1) {
            ((LinkedList) c5cVar.c).removeLast();
        }
    }

    @Override
    public final int y() {
        return ((long[]) this.c).length;
    }

    public final void z() {
        c5c c5cVar = (c5c) ((fu) this.b).b;
        du9 du9Var = (du9) c5cVar.b;
        if (du9Var != null) {
            try {
                h9f h9fVar = (h9f) du9Var.c;
                h9fVar.V(h9fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                b8d.j(e);
                return;
            }
        }
        while (!((LinkedList) c5cVar.c).isEmpty() && ((afd) ((LinkedList) c5cVar.c).getLast()).a() >= 5) {
            ((LinkedList) c5cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void J(float f, int i) {
    }

    public rn2(Object obj, Object obj2, Object obj3, Object obj4, l39 l39Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = l39Var;
    }

    public rn2(dje djeVar, ojd ojdVar, String str) {
        this.a = (byte) 23;
        this.b = djeVar;
        this.c = ojdVar;
        this.d = str;
        this.f = new hkd(this, (byte) 9);
    }

    public rn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = pr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public rn2(Context context) {
        this(context, new jq5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public rn2(Context context, ml4 ml4Var, vl4 vl4Var, rp rpVar, kk7 kk7Var) {
        this.a = (byte) 5;
        this.b = new a45(context, sd4.t, ko.g, z35.c);
        this.c = ml4Var;
        this.d = vl4Var;
        this.e = rpVar;
        this.f = kk7Var;
    }

    public rn2(Context context, jq5 jq5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = jq5Var;
        K();
    }

    public rn2(wr2 wr2Var, hs2 hs2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<pg3> set = wr2Var.c;
        Set set2 = wr2Var.g;
        for (pg3 pg3Var : set) {
            byte b = pg3Var.c;
            byte b2 = pg3Var.b;
            boolean z = b == 0;
            c79 c79Var = pg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(c79Var);
                } else {
                    hashSet.add(c79Var);
                }
            } else if (b == 2) {
                hashSet3.add(c79Var);
            } else if (b2 == 2) {
                hashSet5.add(c79Var);
            } else {
                hashSet2.add(c79Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(c79.a(v49.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = hs2Var;
    }

    public rn2(aec aecVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = aecVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        aecVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public rn2(Activity activity, WallpapersListActivity wallpapersListActivity, w3d w3dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = w3dVar;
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
        this.d = new dn0(0, this, j63Var, 320L, true);
        this.e = new dn0(1, this, j63Var, 320L, true);
    }

    public rn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public rn2(wz9 wz9Var, n5a n5aVar, yz9 yz9Var, yz9 yz9Var2, yz9 yz9Var3) {
        this.a = (byte) 12;
        this.f = wz9Var;
        this.b = n5aVar;
        this.c = yz9Var;
        this.d = yz9Var2;
        this.e = yz9Var3;
    }

    public rn2(cd3 cd3Var, arf arfVar) {
        this.a = (byte) 3;
        this.b = cd3Var;
        this.f = arfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
