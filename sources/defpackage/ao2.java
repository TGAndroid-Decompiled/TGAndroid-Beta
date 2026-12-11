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
public final class ao2 implements za4, u49, jp5, t49, ps2, k6a, rmb {
    public static final uz6 h = new uz6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ao2(int[] iArr, int i, d58[] d58VarArr) {
        zn2 zn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = d58VarArr;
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
                vo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new f58(Color.rgb(v((i10 >> 10) & 31, 5, 8), v((i10 >> 5) & 31, 5, 8), v(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new zn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (zn2Var = (zn2) priorityQueue.poll()) != null) {
            int i11 = zn2Var.b;
            int i12 = zn2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            ao2 ao2Var = zn2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = zn2Var.e - zn2Var.d;
                int i14 = zn2Var.g - zn2Var.f;
                int i15 = zn2Var.i - zn2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) ao2Var.b;
                int[] iArr5 = (int[]) ao2Var.c;
                u(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, zn2Var.b + 1);
                u(i2, i12, zn2Var.b, iArr4);
                int i16 = zn2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = zn2Var.b;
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
                zn2 zn2Var2 = new zn2(ao2Var, i12 + 1, zn2Var.b);
                zn2Var.b = i12;
                zn2Var.a();
                priorityQueue.offer(zn2Var2);
                priorityQueue.offer(zn2Var);
            } else {
                xpb.d("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            zn2 zn2Var3 = (zn2) it.next();
            ao2 ao2Var2 = zn2Var3.j;
            int[] iArr6 = (int[]) ao2Var2.b;
            int[] iArr7 = (int[]) ao2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = zn2Var3.a; i24 <= zn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            f58 f58Var = new f58(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!H(f58Var.b())) {
                arrayList.add(f58Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(ao2 ao2Var, lvf lvfVar) {
        avf M;
        byte b = lvfVar.e;
        if (b == 2 && ((avf) ao2Var.e) != null) {
            ao2Var.N();
        }
        if (b == 2) {
            M = new avf((uje) ao2Var.b, (String) ao2Var.d);
            ao2Var.e = M;
        } else {
            M = ao2Var.M();
            ao2Var.e = M;
        }
        f5f.h(M);
        lvfVar.d = M.h;
        M.b.add(lvfVar);
    }

    public static Exception p(Task task) {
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
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var != null) {
            try {
                x9f x9fVar = (x9f) op9Var.c;
                x9fVar.V(x9fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                t8d.j(e);
                return;
            }
        }
        while (!((LinkedList) x5cVar.c).isEmpty() && ((sfd) ((LinkedList) x5cVar.c).getLast()).a() >= 5) {
            ((LinkedList) x5cVar.c).removeLast();
        }
    }

    public final void B() {
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        x5cVar.getClass();
        x5cVar.f(new sfd(x5cVar, (byte) 1));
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
            hf8 hf8Var = new hf8(2, false, false, null);
            hf8Var.F = false;
            hf8Var.Y = new uj9(this, (byte) 18);
            wallpapersListActivity.presentFragment(hf8Var);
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
                    xjf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        xjf.a(sb2.toString());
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
                    xjf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        xjf.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((jl7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new rx7("Firebase-Messaging-Network-Io"));
            return ((am4) ((bm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final ao2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ao2 ao2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            sl4 sl4Var = (sl4) ao2Var.c;
                            sl4Var.a();
                            hm4 hm4Var = sl4Var.c;
                            String str3 = hm4Var.a;
                            sl4Var.a();
                            rg9 rg9Var = new rg9(jl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            zd4 zd4Var = (zd4) ao2Var.b;
                            esb b2 = fsb.b();
                            b2.c = new hb4[]{vxd.a};
                            b2.a = new sxa(zd4Var, rg9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return zd4Var.e(0, b2.a()).continueWith(executorService, new hd4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            return ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new hd4(ao2Var, ((hb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final ao2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ao2 ao2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            sl4 sl4Var = (sl4) ao2Var.c;
                            sl4Var.a();
                            hm4 hm4Var = sl4Var.c;
                            String str3 = hm4Var.a;
                            sl4Var.a();
                            rg9 rg9Var = new rg9(jl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            zd4 zd4Var = (zd4) ao2Var.b;
                            esb b2 = fsb.b();
                            b2.c = new hb4[]{vxd.a};
                            b2.a = new sxa(zd4Var, rg9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return zd4Var.e(0, b2.a()).continueWith(executorService, new hd4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            return ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new hd4(ao2Var, ((hb0) task.getResult()).a));
                    }
                }
            });
        }
        dq dqVar = (dq) this.e;
        String b = jl7.b((sl4) dqVar.a);
        Bundle bundle = new Bundle();
        try {
            dqVar.k(b, bundle, r);
            jx9 jx9Var = (jx9) dqVar.c;
            wq3 wq3Var = wq3.d;
            muf mufVar = jx9Var.c;
            if (mufVar.b() < 12000000) {
                if (mufVar.a() != 0) {
                    forException = jx9Var.d(bundle).continueWithTask(wq3Var, new qec(jx9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                vtf t = vtf.t(jx9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new rof(i, 1, bundle, (byte) 1)).continueWith(wq3Var, vjd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new sc((byte) 1), new ul4(dqVar));
    }

    public final void F() {
        ld3 ld3Var = (ld3) this.b;
        synchronized (ld3Var) {
            ld3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(i89.a(cls));
    }

    public final boolean H(float[] fArr) {
        d58[] d58VarArr = (d58[]) this.e;
        if (d58VarArr != null && d58VarArr.length > 0) {
            for (d58 d58Var : d58VarArr) {
                d58Var.getClass();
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
        nce nceVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            tr5 tr5Var = (tr5) this.c;
            int i2 = tr5Var.b;
            if (i2 != 0 && (i = tr5Var.c) != 0) {
                nceVar = new nce(context, i2, i, this);
                this.e = nceVar;
            } else {
                nceVar = new nce(context, 0, 0, this);
                this.e = nceVar;
            }
            Uri uri2 = (Uri) this.d;
            f5f.h(uri2);
            nceVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        nce nceVar = (nce) this.e;
        if (nceVar != null) {
            nceVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final avf M() {
        if (((avf) this.e) == null) {
            avf avfVar = new avf((uje) this.b, (String) this.d);
            this.e = avfVar;
            avfVar.b(1);
        }
        return (avf) this.e;
    }

    public final void N() {
        int i;
        lhf lhfVar;
        int i2;
        int i3;
        long j;
        avf avfVar = (avf) this.e;
        if (avfVar != null) {
            Map map = avfVar.e;
            List<anf> list = avfVar.d;
            List<ejd> list2 = avfVar.c;
            List<lvf> list3 = avfVar.b;
            we1 we1Var = avfVar.j;
            if (we1Var != null) {
                we1Var.l = null;
                avfVar.j = null;
            }
            long j2 = avfVar.i;
            lhf m = nhf.m();
            m.c();
            nhf.t((nhf) m.b, j2);
            String str = avfVar.l;
            if (str != null) {
                m.c();
                nhf.y((nhf) m.b, str);
            }
            String str2 = avfVar.m;
            if (str2 != null) {
                m.c();
                nhf.u((nhf) m.b, str2);
            }
            ugf l = xgf.l();
            String str3 = avf.o;
            l.c();
            xgf.n((xgf) l.b, str3);
            String str4 = avfVar.g;
            l.c();
            xgf.m((xgf) l.b, str4);
            m.c();
            nhf.r((nhf) m.b, (xgf) l.a());
            wy2 wy2Var = avfVar.a;
            xhf l2 = zhf.l();
            Object zza = wy2Var.zza();
            if (zza != null) {
                tjf l3 = vjf.l();
                l3.c();
                vjf.m((vjf) l3.b, (String) zza);
                l2.c();
                zhf.m((zhf) l2.b, (vjf) l3.a());
            }
            String str5 = avfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    dk6 dk6Var = avf.n;
                    Log.w(dk6Var.a, dk6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                zhf.n((zhf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (lvf lvfVar : list3) {
                    lvfVar.getClass();
                    thf l4 = vhf.l();
                    byte b = lvfVar.e;
                    l4.c();
                    vhf.p((vhf) l4.b, b);
                    l4.c();
                    vhf.m((vhf) l4.b, (int) (lvfVar.b - lvfVar.d));
                    Integer num = lvfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        vhf.n((vhf) l4.b, intValue);
                    }
                    Boolean bool = lvfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        vhf.o((vhf) l4.b, booleanValue);
                    }
                    arrayList.add((vhf) l4.a());
                }
                l2.c();
                zhf.o((zhf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (ejd ejdVar : list2) {
                    ejdVar.getClass();
                    gif l5 = iif.l();
                    l5.c();
                    iif.m((iif) l5.b, (int) (ejdVar.b - ejdVar.c));
                    byte b2 = ejdVar.a;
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
                    iif.n((iif) l5.b, i3);
                    arrayList2.add((iif) l5.a());
                }
                i = 1;
                l2.c();
                zhf.q((zhf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (anf anfVar : list) {
                    String str6 = anfVar.a;
                    qhf l6 = shf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5);
                                int i6 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52);
                                int i62 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522);
                                int i622 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222);
                                int i6222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222);
                                int i62222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222);
                                int i622222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222);
                                int i6222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222222);
                                int i62222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222222);
                                int i622222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222222);
                                int i6222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222222222);
                                int i62222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222222222);
                                int i622222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222222222);
                                int i6222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222222222222);
                                int i62222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222222222222);
                                int i622222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222222222222);
                                int i6222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222222222222222);
                                int i62222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222222222222222);
                                int i622222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i52222222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i62222222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i72222222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i72222222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i522222222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i622222222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i722222222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i722222222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                shf.q((shf) l6.b, i2);
                                int i5222222222222222222222 = (int) anfVar.b;
                                l6.c();
                                shf.m((shf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = anfVar.c;
                                l6.c();
                                shf.n((shf) l6.b, i6222222222222222222222);
                                l6.c();
                                shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                                int i7222222222222222222222 = (int) (anfVar.e - anfVar.f);
                                l6.c();
                                shf.p((shf) l6.b, i7222222222222222222222);
                                arrayList3.add((shf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    shf.q((shf) l6.b, i2);
                    int i52222222222222222222222 = (int) anfVar.b;
                    l6.c();
                    shf.m((shf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = anfVar.c;
                    l6.c();
                    shf.n((shf) l6.b, i62222222222222222222222);
                    l6.c();
                    shf.o((shf) l6.b, (int) (anfVar.d - anfVar.f));
                    int i72222222222222222222222 = (int) (anfVar.e - anfVar.f);
                    l6.c();
                    shf.p((shf) l6.b, i72222222222222222222222);
                    arrayList3.add((shf) l6.a());
                    m = m;
                    i4 = 2;
                }
                lhfVar = m;
                l2.c();
                zhf.p((zhf) l2.b, arrayList3);
            } else {
                lhfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (qjd qjdVar : map.values()) {
                    qjdVar.getClass();
                    bif l7 = dif.l();
                    byte b3 = qjdVar.e;
                    l7.c();
                    dif.p((dif) l7.b, b3);
                    int i8 = qjdVar.d.get();
                    l7.c();
                    dif.m((dif) l7.b, i8);
                    int i9 = (int) (qjdVar.a - qjdVar.c);
                    l7.c();
                    dif.n((dif) l7.b, i9);
                    l7.c();
                    dif.o((dif) l7.b, (int) (qjdVar.b - qjdVar.c));
                    arrayList4.add((dif) l7.a());
                }
                l2.c();
                zhf.r((zhf) l2.b, arrayList4);
            }
            lhfVar.c();
            nhf.q((nhf) lhfVar.b, (zhf) l2.a());
            avfVar.f.a((nhf) lhfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(i89.a(cls))) {
            Object a = ((ps2) this.f).a(cls);
            if (!cls.equals(d69.class)) {
                return a;
            }
            d69 d69Var = (d69) a;
            return new Object();
        }
        dc8.l(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(i89 i89Var) {
        if (((Set) this.e).contains(i89Var)) {
            return ((ps2) this.f).b(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final v49 c(Class cls) {
        return e(i89.a(cls));
    }

    @Override
    public final h18 d(i89 i89Var) {
        if (((Set) this.d).contains(i89Var)) {
            return ((ps2) this.f).d(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final v49 e(i89 i89Var) {
        if (((Set) this.c).contains(i89Var)) {
            return ((ps2) this.f).e(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object f(i89 i89Var) {
        if (((Set) this.b).contains(i89Var)) {
            return ((ps2) this.f).f(i89Var);
        }
        dc8.l(i89Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.c;
        int b = nkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 4:
                return new ze3((Executor) ((u49) this.b).mo8get(), (ll7) ((u49) this.c).mo8get(), (wo3) ((op9) this.d).mo8get(), (rz9) ((u49) this.e).mo8get(), (rz9) ((u49) this.f).mo8get());
            case 9:
                return new uh9((b0c) ((t49) this.b).mo8get(), (bm4) ((u9) this.c).a, (qs) ((t49) this.d).mo8get(), (wh9) ((t49) this.e).mo8get(), (qja) ((t49) this.f).mo8get());
            default:
                return new qha((sl4) ((u9) this.b).a, (bm4) ((u9) this.c).a, (uia) ((t49) this.d).mo8get(), (g74) ((t49) this.e).mo8get(), (qz2) ((u9) this.f).a);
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
        BigInteger bigInteger2 = i5d.b;
        BigInteger bigInteger3 = i5d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = i5d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = i5d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = i5d.d(b2, bArr2, bArr3);
                byte[] d2 = i5d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                lf4.b("wear-auth: built answer; session " + i5d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            ih6.i("peer pubkey out of range");
            return null;
        }
        xpb.d("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final long i(int i) {
        return ((long[]) this.c)[i];
    }

    public final vud j() {
        String str;
        String str2;
        f5f.i((String) this.f, "setActionToken is required before calling build().");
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
        f5f.i((String) this.c, "setObject is required before calling build().");
        f5f.i((String) this.d, "setObject is required before calling build().");
        return new vud("AssistAction", (String) this.c, (String) this.d, null, new cpd(), (String) this.e, (Bundle) this.b);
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

    public final h18 l(Class cls) {
        return d(i89.a(cls));
    }

    @Override
    public final void m(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((t0a) this.f).d;
        v0a v0aVar = (v0a) this.e;
        v0a v0aVar2 = (v0a) this.c;
        v0a v0aVar3 = (v0a) this.d;
        boolean isAttachedToWindow = ((l6a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = j10.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            v0aVar2.e(false, isAttachedToWindow);
            v0aVar3.e(false, isAttachedToWindow);
            v0aVar.e(true, isAttachedToWindow);
            am.W3(v0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            v0aVar2.e(true, isAttachedToWindow);
            v0aVar3.e(false, isAttachedToWindow);
            v0aVar.e(false, isAttachedToWindow);
            am.W3(v0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            v0aVar3.c(jh6.a0("UpToFileSize", null, 2131743397, am.j0(j, true, false)), false, true);
            v0aVar2.e(false, isAttachedToWindow);
            v0aVar3.e(true, isAttachedToWindow);
            v0aVar.e(false, isAttachedToWindow);
            am.W3(v0aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.d0().c = j;
            saveToGallerySettingsActivity.e0();
        }
    }

    @Override
    public final List n(long j) {
        wg3[] wg3VarArr;
        vec vecVar = (vec) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        vecVar.g(j, vecVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        vecVar.i(j, false, vecVar.h, treeMap);
        vecVar.h(j, (Map) this.d, hashMap, vecVar.h, treeMap);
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
                yec yecVar = (yec) hashMap.get(pair.first);
                yecVar.getClass();
                arrayList2.add(new t63(null, null, null, decodeByteArray, yecVar.c, 0, yecVar.e, yecVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, yecVar.f, yecVar.g, false, -16777216, yecVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            yec yecVar2 = (yec) hashMap.get(entry.getKey());
            yecVar2.getClass();
            s63 s63Var = (s63) entry.getValue();
            CharSequence charSequence = s63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (wg3 wg3Var : (wg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(wg3Var), spannableStringBuilder.getSpanEnd(wg3Var), (CharSequence) "");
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
            float f = yecVar2.c;
            int i10 = yecVar2.d;
            s63Var.e = f;
            s63Var.f = i10;
            s63Var.g = yecVar2.e;
            s63Var.h = yecVar2.b;
            s63Var.l = yecVar2.f;
            float f2 = yecVar2.i;
            int i11 = yecVar2.h;
            s63Var.k = f2;
            s63Var.j = i11;
            s63Var.p = yecVar2.j;
            arrayList2.add(s63Var.a());
        }
        return arrayList2;
    }

    public final void o(tv2 tv2Var) {
        f6a f6aVar = (f6a) this.b;
        c65 c65Var = new c65(this, tv2Var);
        f6aVar.getClass();
        f5f.e("getMapAsync() must be called on the main thread");
        x5c x5cVar = (x5c) f6aVar.b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var != null) {
            op9Var.q(c65Var);
        } else {
            ((ArrayList) x5cVar.h).add(c65Var);
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((TextView) this.c).setAlpha(am.U1(0.5f, 1.0f, ((on0) this.e).e));
        ((iw1) this.f).b(this);
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        sl4 sl4Var = (sl4) this.c;
        sl4Var.a();
        Context context = sl4Var.a;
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

    @Override
    public final int s() {
        return ((long[]) this.c).length;
    }

    public final vnb t(int i) {
        vnb vnbVar;
        HashMap hashMap = (HashMap) this.c;
        vnb vnbVar2 = (vnb) hashMap.get(Integer.valueOf(i));
        if (vnbVar2 != null) {
            return vnbVar2;
        }
        final w27 w27Var = (w27) this.e;
        w27Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            vnbVar = new vnb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    w27 w27Var2 = w27Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return re3.e((Class) obj, w27Var2);
                                        case 1:
                                            return re3.e((Class) obj, w27Var2);
                                        case 2:
                                            return re3.e((Class) obj, w27Var2);
                                        default:
                                            return new d49(w27Var2, (ld3) ((ao2) obj).b);
                                    }
                                }
                            };
                        } else {
                            ih6.i(gp9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        vnbVar = new pe3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(a57.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(a57.class);
                    vnbVar = new vnb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            w27 w27Var2 = w27Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return re3.e((Class) obj, w27Var2);
                                case 1:
                                    return re3.e((Class) obj, w27Var2);
                                case 2:
                                    return re3.e((Class) obj, w27Var2);
                                default:
                                    return new d49(w27Var2, (ld3) ((ao2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(a57.class);
                vnbVar = new vnb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        w27 w27Var2 = w27Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return re3.e((Class) obj, w27Var2);
                            case 1:
                                return re3.e((Class) obj, w27Var2);
                            case 2:
                                return re3.e((Class) obj, w27Var2);
                            default:
                                return new d49(w27Var2, (ld3) ((ao2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(a57.class);
            vnbVar = new vnb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    w27 w27Var2 = w27Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return re3.e((Class) obj, w27Var2);
                        case 1:
                            return re3.e((Class) obj, w27Var2);
                        case 2:
                            return re3.e((Class) obj, w27Var2);
                        default:
                            return new d49(w27Var2, (ld3) ((ao2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), vnbVar);
        return vnbVar;
    }

    public final void x(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao2.x(int, int, android.content.Intent):void");
    }

    public final void y() {
        f6a f6aVar = (f6a) this.b;
        x5c x5cVar = (x5c) f6aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            x5cVar.getClass();
            x5cVar.f(new sfd(x5cVar, (byte) 0));
            if (((op9) x5cVar.b) == null) {
                x5c.d(f6aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void z() {
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var != null) {
            try {
                x9f x9fVar = (x9f) op9Var.c;
                x9fVar.V(x9fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                t8d.j(e);
                return;
            }
        }
        while (!((LinkedList) x5cVar.c).isEmpty() && ((sfd) ((LinkedList) x5cVar.c).getLast()).a() >= 1) {
            ((LinkedList) x5cVar.c).removeLast();
        }
    }

    @Override
    public final void w() {
    }

    @Override
    public final void I(float f, int i) {
    }

    public ao2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ao2(uje ujeVar, fkd fkdVar, String str) {
        this.a = (byte) 23;
        this.b = ujeVar;
        this.c = fkdVar;
        this.d = str;
        this.f = new ykd(this, (byte) 9);
    }

    public ao2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = vr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public ao2(Context context) {
        this(context, new tr5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public ao2(Context context, sl4 sl4Var, bm4 bm4Var, dq dqVar, jl7 jl7Var) {
        this.a = (byte) 5;
        this.b = new k55(context, zd4.t, wo.g, j55.c);
        this.c = sl4Var;
        this.d = bm4Var;
        this.e = dqVar;
        this.f = jl7Var;
    }

    public ao2(Context context, tr5 tr5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = tr5Var;
        K();
    }

    public ao2(es2 es2Var, ps2 ps2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<zg3> set = es2Var.c;
        Set set2 = es2Var.g;
        for (zg3 zg3Var : set) {
            byte b = zg3Var.c;
            byte b2 = zg3Var.b;
            boolean z = b == 0;
            i89 i89Var = zg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(i89Var);
                } else {
                    hashSet.add(i89Var);
                }
            } else if (b == 2) {
                hashSet3.add(i89Var);
            } else if (b2 == 2) {
                hashSet5.add(i89Var);
            } else {
                hashSet2.add(i89Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(i89.a(d69.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ps2Var;
    }

    public ao2(vec vecVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = vecVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        vecVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ao2(Activity activity, WallpapersListActivity wallpapersListActivity, o4d o4dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = o4dVar;
    }

    public ao2(byte b, boolean z) {
        this.a = b;
    }

    public ao2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public ao2(iw1 iw1Var) {
        this.a = (byte) 2;
        this.f = iw1Var;
        r63 r63Var = r63.h;
        this.d = new on0(0, this, r63Var, 320L, true);
        this.e = new on0(1, this, r63Var, 320L, true);
    }

    public ao2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ao2(t0a t0aVar, l6a l6aVar, v0a v0aVar, v0a v0aVar2, v0a v0aVar3) {
        this.a = (byte) 12;
        this.f = t0aVar;
        this.b = l6aVar;
        this.c = v0aVar;
        this.d = v0aVar2;
        this.e = v0aVar3;
    }

    public ao2(ld3 ld3Var, rrf rrfVar) {
        this.a = (byte) 3;
        this.b = ld3Var;
        this.f = rrfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
