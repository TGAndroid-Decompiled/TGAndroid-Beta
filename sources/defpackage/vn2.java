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
public final class vn2 implements wa4, u39, go5, t39, ls2, w5a, zlb {
    public static final bz6 h = new bz6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public vn2(int[] iArr, int i, g48[] g48VarArr) {
        un2 un2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = g48VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int v = (v(Color.red(i4), 8, 5) << 10) | (v(Color.green(i4), 8, 5) << 5) | v(Color.blue(i4), 8, 5);
            iArr[i3] = v;
            iArr2[v] = iArr2[v] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(v((i6 >> 10) & 31, 5, 8), v((i6 >> 5) & 31, 5, 8), v(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                qo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new i48(Color.rgb(v((i10 >> 10) & 31, 5, 8), v((i10 >> 5) & 31, 5, 8), v(i10 & 31, 5, 8)), iArr2[i10]));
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
                u(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, un2Var.b + 1);
                u(i2, i12, un2Var.b, iArr4);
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
                fpb.c("Can not split a box with only 1 color");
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
            i48 i48Var = new i48(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!H(i48Var.b())) {
                arrayList.add(i48Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(vn2 vn2Var, avf avfVar) {
        puf M;
        byte b = avfVar.e;
        if (b == 2 && ((puf) vn2Var.e) != null) {
            vn2Var.N();
        }
        if (b == 2) {
            M = new puf((jje) vn2Var.b, (String) vn2Var.d);
            vn2Var.e = M;
        } else {
            M = vn2Var.M();
            vn2Var.e = M;
        }
        r4f.h(M);
        avfVar.d = M.h;
        M.b.add(avfVar);
    }

    public static Exception r(Task task) {
        if (task.getException() != null) {
            return task.getException();
        }
        return new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void u(int i, int i2, int i3, int[] iArr) {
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

    public static int v(int i, int i2, int i3) {
        int i4;
        if (i3 > i2) {
            i4 = i << (i3 - i2);
        } else {
            i4 = i >> (i2 - i3);
        }
        return i4 & ((1 << i3) - 1);
    }

    public final void A() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var != null) {
            try {
                m9f m9fVar = (m9f) ou9Var.c;
                m9fVar.V(m9fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                i8d.j(e);
                return;
            }
        }
        while (!((LinkedList) j5cVar.c).isEmpty() && ((gfd) ((LinkedList) j5cVar.c).getLast()).a() >= 5) {
            ((LinkedList) j5cVar.c).removeLast();
        }
    }

    public final void B() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        j5cVar.getClass();
        j5cVar.f(new gfd(j5cVar, (byte) 1));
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
            le8 le8Var = new le8(2, false, false, null);
            le8Var.F = false;
            le8Var.Y = new sg9(this, (byte) 18);
            wallpapersListActivity.presentFragment(le8Var);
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
                    jjf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        jjf.a(sb2.toString());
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
                    jjf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        jjf.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean s = s();
        if (s && ((qk7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zw7("Firebase-Messaging-Network-Io"));
            return ((wl4) ((xl4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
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
                                return Tasks.forException(vn2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ol4 ol4Var = (ol4) vn2Var.c;
                            ol4Var.a();
                            dm4 dm4Var = ol4Var.c;
                            String str3 = dm4Var.a;
                            ol4Var.a();
                            wf9 wf9Var = new wf9(qk7.b(ol4Var), dm4Var.b, str3, str, str2);
                            wd4 wd4Var = (wd4) vn2Var.b;
                            nrb b2 = orb.b();
                            b2.c = new eb4[]{jxd.a};
                            b2.a = new cxa(wd4Var, wf9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return wd4Var.e(0, b2.a()).continueWith(executorService, new ed4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.r(task));
                            }
                            return ((wl4) ((xl4) vn2Var.d)).e().continueWithTask(executorService, new ed4(vn2Var, ((cb0) task.getResult()).a));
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
                                return Tasks.forException(vn2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ol4 ol4Var = (ol4) vn2Var.c;
                            ol4Var.a();
                            dm4 dm4Var = ol4Var.c;
                            String str3 = dm4Var.a;
                            ol4Var.a();
                            wf9 wf9Var = new wf9(qk7.b(ol4Var), dm4Var.b, str3, str, str2);
                            wd4 wd4Var = (wd4) vn2Var.b;
                            nrb b2 = orb.b();
                            b2.c = new eb4[]{jxd.a};
                            b2.a = new cxa(wd4Var, wf9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return wd4Var.e(0, b2.a()).continueWith(executorService, new ed4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.r(task));
                            }
                            return ((wl4) ((xl4) vn2Var.d)).e().continueWithTask(executorService, new ed4(vn2Var, ((cb0) task.getResult()).a));
                    }
                }
            });
        }
        wp wpVar = (wp) this.e;
        String b = qk7.b((ol4) wpVar.a);
        Bundle bundle = new Bundle();
        try {
            wpVar.k(b, bundle, s);
            ww9 ww9Var = (ww9) wpVar.c;
            uq3 uq3Var = uq3.d;
            buf bufVar = ww9Var.c;
            if (bufVar.b() < 12000000) {
                if (bufVar.a() != 0) {
                    forException = ww9Var.d(bundle).continueWithTask(uq3Var, new bec(ww9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                ktf t = ktf.t(ww9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new gof(i, 1, bundle, (byte) 1)).continueWith(uq3Var, kjd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new sc((byte) 1), new ql4(wpVar));
    }

    public final void F() {
        id3 id3Var = (id3) this.b;
        synchronized (id3Var) {
            id3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return c(l79.a(cls));
    }

    public final boolean H(float[] fArr) {
        g48[] g48VarArr = (g48[]) this.e;
        if (g48VarArr != null && g48VarArr.length > 0) {
            for (g48 g48Var : g48VarArr) {
                g48Var.getClass();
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
        bce bceVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            qq5 qq5Var = (qq5) this.c;
            int i2 = qq5Var.b;
            if (i2 != 0 && (i = qq5Var.c) != 0) {
                bceVar = new bce(context, i2, i, this);
                this.e = bceVar;
            } else {
                bceVar = new bce(context, 0, 0, this);
                this.e = bceVar;
            }
            Uri uri2 = (Uri) this.d;
            r4f.h(uri2);
            bceVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        bce bceVar = (bce) this.e;
        if (bceVar != null) {
            bceVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final puf M() {
        if (((puf) this.e) == null) {
            puf pufVar = new puf((jje) this.b, (String) this.d);
            this.e = pufVar;
            pufVar.b(1);
        }
        return (puf) this.e;
    }

    public final void N() {
        int i;
        ahf ahfVar;
        int i2;
        int i3;
        long j;
        puf pufVar = (puf) this.e;
        if (pufVar != null) {
            Map map = pufVar.e;
            List<pmf> list = pufVar.d;
            List<tid> list2 = pufVar.c;
            List<avf> list3 = pufVar.b;
            se1 se1Var = pufVar.j;
            if (se1Var != null) {
                se1Var.l = null;
                pufVar.j = null;
            }
            long j2 = pufVar.i;
            ahf m = chf.m();
            m.c();
            chf.t((chf) m.b, j2);
            String str = pufVar.l;
            if (str != null) {
                m.c();
                chf.y((chf) m.b, str);
            }
            String str2 = pufVar.m;
            if (str2 != null) {
                m.c();
                chf.u((chf) m.b, str2);
            }
            jgf l = mgf.l();
            String str3 = puf.o;
            l.c();
            mgf.n((mgf) l.b, str3);
            String str4 = pufVar.g;
            l.c();
            mgf.m((mgf) l.b, str4);
            m.c();
            chf.r((chf) m.b, (mgf) l.a());
            uy2 uy2Var = pufVar.a;
            mhf l2 = ohf.l();
            Object zza = uy2Var.zza();
            if (zza != null) {
                ijf l3 = kjf.l();
                l3.c();
                kjf.m((kjf) l3.b, (String) zza);
                l2.c();
                ohf.m((ohf) l2.b, (kjf) l3.a());
            }
            String str5 = pufVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    zi6 zi6Var = puf.n;
                    Log.w(zi6Var.a, zi6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                ohf.n((ohf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (avf avfVar : list3) {
                    avfVar.getClass();
                    ihf l4 = khf.l();
                    byte b = avfVar.e;
                    l4.c();
                    khf.p((khf) l4.b, b);
                    l4.c();
                    khf.m((khf) l4.b, (int) (avfVar.b - avfVar.d));
                    Integer num = avfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        khf.n((khf) l4.b, intValue);
                    }
                    Boolean bool = avfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        khf.o((khf) l4.b, booleanValue);
                    }
                    arrayList.add((khf) l4.a());
                }
                l2.c();
                ohf.o((ohf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (tid tidVar : list2) {
                    tidVar.getClass();
                    vhf l5 = xhf.l();
                    l5.c();
                    xhf.m((xhf) l5.b, (int) (tidVar.b - tidVar.c));
                    byte b2 = tidVar.a;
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
                    xhf.n((xhf) l5.b, i3);
                    arrayList2.add((xhf) l5.a());
                }
                i = 1;
                l2.c();
                ohf.q((ohf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (pmf pmfVar : list) {
                    String str6 = pmfVar.a;
                    fhf l6 = ghf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5);
                                int i6 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52);
                                int i62 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522);
                                int i622 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222);
                                int i6222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222);
                                int i62222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222);
                                int i622222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222);
                                int i6222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222222);
                                int i62222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222222);
                                int i622222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222222);
                                int i6222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222222222);
                                int i62222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222222222);
                                int i622222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222222222);
                                int i6222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222222222222);
                                int i62222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222222222222);
                                int i622222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222222222222);
                                int i6222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222222222222222);
                                int i62222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222222222222222);
                                int i622222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i52222222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i62222222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i72222222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i72222222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i522222222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i622222222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i722222222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i722222222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                ghf.q((ghf) l6.b, i2);
                                int i5222222222222222222222 = (int) pmfVar.b;
                                l6.c();
                                ghf.m((ghf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = pmfVar.c;
                                l6.c();
                                ghf.n((ghf) l6.b, i6222222222222222222222);
                                l6.c();
                                ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                                int i7222222222222222222222 = (int) (pmfVar.e - pmfVar.f);
                                l6.c();
                                ghf.p((ghf) l6.b, i7222222222222222222222);
                                arrayList3.add((ghf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    ghf.q((ghf) l6.b, i2);
                    int i52222222222222222222222 = (int) pmfVar.b;
                    l6.c();
                    ghf.m((ghf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = pmfVar.c;
                    l6.c();
                    ghf.n((ghf) l6.b, i62222222222222222222222);
                    l6.c();
                    ghf.o((ghf) l6.b, (int) (pmfVar.d - pmfVar.f));
                    int i72222222222222222222222 = (int) (pmfVar.e - pmfVar.f);
                    l6.c();
                    ghf.p((ghf) l6.b, i72222222222222222222222);
                    arrayList3.add((ghf) l6.a());
                    m = m;
                    i4 = 2;
                }
                ahfVar = m;
                l2.c();
                ohf.p((ohf) l2.b, arrayList3);
            } else {
                ahfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (fjd fjdVar : map.values()) {
                    fjdVar.getClass();
                    qhf l7 = shf.l();
                    byte b3 = fjdVar.e;
                    l7.c();
                    shf.p((shf) l7.b, b3);
                    int i8 = fjdVar.d.get();
                    l7.c();
                    shf.m((shf) l7.b, i8);
                    int i9 = (int) (fjdVar.a - fjdVar.c);
                    l7.c();
                    shf.n((shf) l7.b, i9);
                    l7.c();
                    shf.o((shf) l7.b, (int) (fjdVar.b - fjdVar.c));
                    arrayList4.add((shf) l7.a());
                }
                l2.c();
                ohf.r((ohf) l2.b, arrayList4);
            }
            ahfVar.c();
            chf.q((chf) ahfVar.b, (ohf) l2.a());
            pufVar.f.a((chf) ahfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = dkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(l79.a(cls))) {
            Object b = ((ls2) this.f).b(cls);
            if (!cls.equals(e59.class)) {
                return b;
            }
            e59 e59Var = (e59) b;
            return new Object();
        }
        hb8.k(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set c(l79 l79Var) {
        if (((Set) this.e).contains(l79Var)) {
            return ((ls2) this.f).c(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final v39 e(Class cls) {
        return i(l79.a(cls));
    }

    @Override
    public final List f(long j) {
        sg3[] sg3VarArr;
        gec gecVar = (gec) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        gecVar.g(j, gecVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        gecVar.i(j, false, gecVar.h, treeMap);
        gecVar.h(j, (Map) this.d, hashMap, gecVar.h, treeMap);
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
                jec jecVar = (jec) hashMap.get(pair.first);
                jecVar.getClass();
                arrayList2.add(new p63(null, null, null, decodeByteArray, jecVar.c, 0, jecVar.e, jecVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, jecVar.f, jecVar.g, false, -16777216, jecVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            jec jecVar2 = (jec) hashMap.get(entry.getKey());
            jecVar2.getClass();
            o63 o63Var = (o63) entry.getValue();
            CharSequence charSequence = o63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (sg3 sg3Var : (sg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(sg3Var), spannableStringBuilder.getSpanEnd(sg3Var), (CharSequence) "");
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
            float f = jecVar2.c;
            int i10 = jecVar2.d;
            o63Var.e = f;
            o63Var.f = i10;
            o63Var.g = jecVar2.e;
            o63Var.h = jecVar2.b;
            o63Var.l = jecVar2.f;
            float f2 = jecVar2.i;
            int i11 = jecVar2.h;
            o63Var.k = f2;
            o63Var.j = i11;
            o63Var.p = jecVar2.j;
            arrayList2.add(o63Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override
    public final Object mo0get() {
        switch (this.a) {
            case 4:
                return new we3((Executor) ((u39) this.b).mo0get(), (sk7) ((u39) this.c).mo0get(), (uo3) ((ou9) this.d).mo0get(), (fz9) ((u39) this.e).mo0get(), (fz9) ((u39) this.f).mo0get());
            case 9:
                return new ah9((mzb) ((t39) this.b).mo0get(), (xl4) ((u9) this.c).a, (ks) ((t39) this.d).mo0get(), (ch9) ((t39) this.e).mo0get(), (cja) ((t39) this.f).mo0get());
            default:
                return new dha((ol4) ((u9) this.b).a, (xl4) ((u9) this.c).a, (gia) ((t39) this.d).mo0get(), (d74) ((t39) this.e).mo0get(), (oz2) ((u9) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final n08 h(l79 l79Var) {
        if (((Set) this.d).contains(l79Var)) {
            return ((ls2) this.f).h(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final v39 i(l79 l79Var) {
        if (((Set) this.c).contains(l79Var)) {
            return ((ls2) this.f).i(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object j(l79 l79Var) {
        if (((Set) this.b).contains(l79Var)) {
            return ((ls2) this.f).j(l79Var);
        }
        hb8.k(l79Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = x4d.b;
        BigInteger bigInteger3 = x4d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = x4d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = x4d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = x4d.d(b2, bArr2, bArr3);
                byte[] d2 = x4d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                if4.b("wear-auth: built answer; session " + x4d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            eg6.i("peer pubkey out of range");
            return null;
        }
        fpb.c("our pubkey invalid (extremely unlikely)");
        return null;
    }

    public final jud l() {
        String str;
        String str2;
        r4f.i((String) this.f, "setActionToken is required before calling build().");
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
        r4f.i((String) this.c, "setObject is required before calling build().");
        r4f.i((String) this.d, "setObject is required before calling build().");
        return new jud("AssistAction", (String) this.c, (String) this.d, null, new qod(), (String) this.e, (Bundle) this.b);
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
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((h0a) this.f).d;
        j0a j0aVar = (j0a) this.e;
        j0a j0aVar2 = (j0a) this.c;
        j0a j0aVar3 = (j0a) this.d;
        boolean isAttachedToWindow = ((x5a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = f10.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            j0aVar2.e(false, isAttachedToWindow);
            j0aVar3.e(false, isAttachedToWindow);
            j0aVar.e(true, isAttachedToWindow);
            ul.V3(j0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            j0aVar2.e(true, isAttachedToWindow);
            j0aVar3.e(false, isAttachedToWindow);
            j0aVar.e(false, isAttachedToWindow);
            ul.V3(j0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            j0aVar3.c(fg6.a0("UpToFileSize", null, 2131743420, ul.j0(j, true, false)), false, true);
            j0aVar2.e(false, isAttachedToWindow);
            j0aVar3.e(true, isAttachedToWindow);
            j0aVar.e(false, isAttachedToWindow);
            ul.V3(j0aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final n08 o(Class cls) {
        return h(l79.a(cls));
    }

    public final void p(pv2 pv2Var) {
        ku kuVar = (ku) this.b;
        y45 y45Var = new y45(this, pv2Var);
        kuVar.getClass();
        r4f.e("getMapAsync() must be called on the main thread");
        j5c j5cVar = (j5c) kuVar.b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var != null) {
            ou9Var.s(y45Var);
        } else {
            ((ArrayList) j5cVar.h).add(y45Var);
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((TextView) this.c).setAlpha(ul.T1(0.5f, 1.0f, ((in0) this.e).e));
        ((hw1) this.f).b(this);
    }

    public final boolean s() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ol4 ol4Var = (ol4) this.c;
        ol4Var.a();
        Context context = ol4Var.a;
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

    public final dnb t(int i) {
        dnb dnbVar;
        HashMap hashMap = (HashMap) this.c;
        dnb dnbVar2 = (dnb) hashMap.get(Integer.valueOf(i));
        if (dnbVar2 != null) {
            return dnbVar2;
        }
        final e27 e27Var = (e27) this.e;
        e27Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            dnbVar = new dnb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    e27 e27Var2 = e27Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return oe3.e((Class) obj, e27Var2);
                                        case 1:
                                            return oe3.e((Class) obj, e27Var2);
                                        case 2:
                                            return oe3.e((Class) obj, e27Var2);
                                        default:
                                            return new d39(e27Var2, (id3) ((vn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            eg6.i(to9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        dnbVar = new me3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(i47.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(i47.class);
                    dnbVar = new dnb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            e27 e27Var2 = e27Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return oe3.e((Class) obj, e27Var2);
                                case 1:
                                    return oe3.e((Class) obj, e27Var2);
                                case 2:
                                    return oe3.e((Class) obj, e27Var2);
                                default:
                                    return new d39(e27Var2, (id3) ((vn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(i47.class);
                dnbVar = new dnb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        e27 e27Var2 = e27Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return oe3.e((Class) obj, e27Var2);
                            case 1:
                                return oe3.e((Class) obj, e27Var2);
                            case 2:
                                return oe3.e((Class) obj, e27Var2);
                            default:
                                return new d39(e27Var2, (id3) ((vn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(i47.class);
            dnbVar = new dnb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    e27 e27Var2 = e27Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return oe3.e((Class) obj, e27Var2);
                        case 1:
                            return oe3.e((Class) obj, e27Var2);
                        case 2:
                            return oe3.e((Class) obj, e27Var2);
                        default:
                            return new d39(e27Var2, (id3) ((vn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), dnbVar);
        return dnbVar;
    }

    public final void w(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn2.w(int, int, android.content.Intent):void");
    }

    public final void y() {
        ku kuVar = (ku) this.b;
        j5c j5cVar = (j5c) kuVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            j5cVar.getClass();
            j5cVar.f(new gfd(j5cVar, (byte) 0));
            if (((ou9) j5cVar.b) == null) {
                j5c.d(kuVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void z() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var != null) {
            try {
                m9f m9fVar = (m9f) ou9Var.c;
                m9fVar.V(m9fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                i8d.j(e);
                return;
            }
        }
        while (!((LinkedList) j5cVar.c).isEmpty() && ((gfd) ((LinkedList) j5cVar.c).getLast()).a() >= 1) {
            ((LinkedList) j5cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void J(float f, int i) {
    }

    public vn2(Object obj, Object obj2, Object obj3, Object obj4, u39 u39Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = u39Var;
    }

    public vn2(jje jjeVar, ujd ujdVar, String str) {
        this.a = (byte) 23;
        this.b = jjeVar;
        this.c = ujdVar;
        this.d = str;
        this.f = new hje(this, (byte) 4);
    }

    public vn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = tr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public vn2(Context context) {
        this(context, new qq5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public vn2(Context context, ol4 ol4Var, xl4 xl4Var, wp wpVar, qk7 qk7Var) {
        this.a = (byte) 5;
        this.b = new g45(context, wd4.t, po.g, f45.c);
        this.c = ol4Var;
        this.d = xl4Var;
        this.e = wpVar;
        this.f = qk7Var;
    }

    public vn2(Context context, qq5 qq5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = qq5Var;
        K();
    }

    public vn2(as2 as2Var, ls2 ls2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<vg3> set = as2Var.c;
        Set set2 = as2Var.g;
        for (vg3 vg3Var : set) {
            byte b = vg3Var.c;
            byte b2 = vg3Var.b;
            boolean z = b == 0;
            l79 l79Var = vg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(l79Var);
                } else {
                    hashSet.add(l79Var);
                }
            } else if (b == 2) {
                hashSet3.add(l79Var);
            } else if (b2 == 2) {
                hashSet5.add(l79Var);
            } else {
                hashSet2.add(l79Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(l79.a(e59.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ls2Var;
    }

    public vn2(gec gecVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = gecVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        gecVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public vn2(Activity activity, WallpapersListActivity wallpapersListActivity, d4d d4dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = d4dVar;
    }

    public vn2(byte b, boolean z) {
        this.a = b;
    }

    public vn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public vn2(hw1 hw1Var) {
        this.a = (byte) 2;
        this.f = hw1Var;
        n63 n63Var = n63.h;
        this.d = new in0(0, this, n63Var, 320L, true);
        this.e = new in0(1, this, n63Var, 320L, true);
    }

    public vn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public vn2(h0a h0aVar, x5a x5aVar, j0a j0aVar, j0a j0aVar2, j0a j0aVar3) {
        this.a = (byte) 12;
        this.f = h0aVar;
        this.b = x5aVar;
        this.c = j0aVar;
        this.d = j0aVar2;
        this.e = j0aVar3;
    }

    public vn2(id3 id3Var, grf grfVar) {
        this.a = (byte) 3;
        this.b = id3Var;
        this.f = grfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
