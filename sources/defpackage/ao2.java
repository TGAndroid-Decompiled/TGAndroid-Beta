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
public final class ao2 implements ab4, f59, kp5, e59, qs2, q6a, vmb {
    public static final g07 h = new g07((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ao2(int[] iArr, int i, o58[] o58VarArr) {
        zn2 zn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = o58VarArr;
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
                ((ArrayList) this.d).add(new q58(Color.rgb(v((i10 >> 10) & 31, 5, 8), v((i10 >> 5) & 31, 5, 8), v(i10 & 31, 5, 8)), iArr2[i10]));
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
                bqb.d("Can not split a box with only 1 color");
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
            q58 q58Var = new q58(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!I(q58Var.b())) {
                arrayList.add(q58Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(ao2 ao2Var, tvf tvfVar) {
        ivf M;
        byte b = tvfVar.e;
        if (b == 2 && ((ivf) ao2Var.e) != null) {
            ao2Var.N();
        }
        if (b == 2) {
            M = new ivf((bke) ao2Var.b, (String) ao2Var.d);
            ao2Var.e = M;
        } else {
            M = ao2Var.M();
            ao2Var.e = M;
        }
        o5f.h(M);
        tvfVar.d = M.h;
        M.b.add(tvfVar);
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
        d6c d6cVar = (d6c) ((pu) this.b).b;
        kv9 kv9Var = (kv9) d6cVar.b;
        if (kv9Var != null) {
            try {
                gaf gafVar = (gaf) kv9Var.c;
                gafVar.V(gafVar.R(), 4);
                return;
            } catch (RemoteException e) {
                c9d.j(e);
                return;
            }
        }
        while (!((LinkedList) d6cVar.c).isEmpty() && ((zfd) ((LinkedList) d6cVar.c).getLast()).a() >= 5) {
            ((LinkedList) d6cVar.c).removeLast();
        }
    }

    public final void B() {
        d6c d6cVar = (d6c) ((pu) this.b).b;
        d6cVar.getClass();
        d6cVar.f(new zfd(d6cVar, (byte) 1));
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
            qf8 qf8Var = new qf8(2, false, false, null);
            qf8Var.F = false;
            qf8Var.Y = new dk9(this, (byte) 18);
            wallpapersListActivity.presentFragment(qf8Var);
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
                    fkf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        fkf.a(sb2.toString());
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
                    fkf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        fkf.a("String array is empty and is ignored by put method.");
    }

    public final Task F() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((wl7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ey7("Firebase-Messaging-Network-Io"));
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
                            ah9 ah9Var = new ah9(wl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            ae4 ae4Var = (ae4) ao2Var.b;
                            isb b2 = jsb.b();
                            b2.c = new ib4[]{cyd.a};
                            b2.a = new yxa(ae4Var, ah9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return ae4Var.e(0, b2.a()).continueWith(executorService, new id4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            return ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new id4(ao2Var, ((hb0) task.getResult()).a));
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
                            ah9 ah9Var = new ah9(wl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            ae4 ae4Var = (ae4) ao2Var.b;
                            isb b2 = jsb.b();
                            b2.c = new ib4[]{cyd.a};
                            b2.a = new yxa(ae4Var, ah9Var, (byte) 19);
                            b2.d = (char) 39001;
                            return ae4Var.e(0, b2.a()).continueWith(executorService, new id4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            return ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new id4(ao2Var, ((hb0) task.getResult()).a));
                    }
                }
            });
        }
        dq dqVar = (dq) this.e;
        String b = wl7.b((sl4) dqVar.a);
        Bundle bundle = new Bundle();
        try {
            dqVar.k(b, bundle, r);
            sx9 sx9Var = (sx9) dqVar.c;
            xq3 xq3Var = xq3.d;
            uuf uufVar = sx9Var.c;
            if (uufVar.b() < 12000000) {
                if (uufVar.a() != 0) {
                    forException = sx9Var.d(bundle).continueWithTask(xq3Var, new vec(sx9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                duf t = duf.t(sx9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new zof(i, 1, bundle, (byte) 1)).continueWith(xq3Var, dkd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc((byte) 1), new ul4(dqVar));
    }

    public final void G() {
        nd3 nd3Var = (nd3) this.b;
        synchronized (nd3Var) {
            nd3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(r89.a(cls));
    }

    public final boolean I(float[] fArr) {
        o58[] o58VarArr = (o58[]) this.e;
        if (o58VarArr != null && o58VarArr.length > 0) {
            for (o58 o58Var : o58VarArr) {
                o58Var.getClass();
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
        uce uceVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            ur5 ur5Var = (ur5) this.c;
            int i2 = ur5Var.b;
            if (i2 != 0 && (i = ur5Var.c) != 0) {
                uceVar = new uce(context, i2, i, this);
                this.e = uceVar;
            } else {
                uceVar = new uce(context, 0, 0, this);
                this.e = uceVar;
            }
            Uri uri2 = (Uri) this.d;
            o5f.h(uri2);
            uceVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        uce uceVar = (uce) this.e;
        if (uceVar != null) {
            uceVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final ivf M() {
        if (((ivf) this.e) == null) {
            ivf ivfVar = new ivf((bke) this.b, (String) this.d);
            this.e = ivfVar;
            ivfVar.b(1);
        }
        return (ivf) this.e;
    }

    public final void N() {
        int i;
        thf thfVar;
        int i2;
        int i3;
        long j;
        ivf ivfVar = (ivf) this.e;
        if (ivfVar != null) {
            Map map = ivfVar.e;
            List<inf> list = ivfVar.d;
            List<mjd> list2 = ivfVar.c;
            List<tvf> list3 = ivfVar.b;
            xe1 xe1Var = ivfVar.j;
            if (xe1Var != null) {
                xe1Var.l = null;
                ivfVar.j = null;
            }
            long j2 = ivfVar.i;
            thf m = vhf.m();
            m.c();
            vhf.t((vhf) m.b, j2);
            String str = ivfVar.l;
            if (str != null) {
                m.c();
                vhf.y((vhf) m.b, str);
            }
            String str2 = ivfVar.m;
            if (str2 != null) {
                m.c();
                vhf.u((vhf) m.b, str2);
            }
            chf l = fhf.l();
            String str3 = ivf.o;
            l.c();
            fhf.n((fhf) l.b, str3);
            String str4 = ivfVar.g;
            l.c();
            fhf.m((fhf) l.b, str4);
            m.c();
            vhf.r((vhf) m.b, (fhf) l.a());
            zy2 zy2Var = ivfVar.a;
            fif l2 = hif.l();
            Object zza = zy2Var.zza();
            if (zza != null) {
                bkf l3 = dkf.l();
                l3.c();
                dkf.m((dkf) l3.b, (String) zza);
                l2.c();
                hif.m((hif) l2.b, (dkf) l3.a());
            }
            String str5 = ivfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ek6 ek6Var = ivf.n;
                    Log.w(ek6Var.a, ek6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                hif.n((hif) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (tvf tvfVar : list3) {
                    tvfVar.getClass();
                    bif l4 = dif.l();
                    byte b = tvfVar.e;
                    l4.c();
                    dif.p((dif) l4.b, b);
                    l4.c();
                    dif.m((dif) l4.b, (int) (tvfVar.b - tvfVar.d));
                    Integer num = tvfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        dif.n((dif) l4.b, intValue);
                    }
                    Boolean bool = tvfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        dif.o((dif) l4.b, booleanValue);
                    }
                    arrayList.add((dif) l4.a());
                }
                l2.c();
                hif.o((hif) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (mjd mjdVar : list2) {
                    mjdVar.getClass();
                    oif l5 = qif.l();
                    l5.c();
                    qif.m((qif) l5.b, (int) (mjdVar.b - mjdVar.c));
                    byte b2 = mjdVar.a;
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
                    qif.n((qif) l5.b, i3);
                    arrayList2.add((qif) l5.a());
                }
                i = 1;
                l2.c();
                hif.q((hif) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (inf infVar : list) {
                    String str6 = infVar.a;
                    yhf l6 = aif.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5);
                                int i6 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52);
                                int i62 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522);
                                int i622 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222);
                                int i6222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222);
                                int i62222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222);
                                int i622222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222);
                                int i6222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222222);
                                int i62222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222222);
                                int i622222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222222);
                                int i6222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222222222);
                                int i62222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222222222);
                                int i622222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222222222);
                                int i6222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222222222222);
                                int i62222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222222222222);
                                int i622222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222222222222);
                                int i6222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222222222222222);
                                int i62222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222222222222222);
                                int i622222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222222222222222);
                                int i6222222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i52222222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i52222222222222222222);
                                int i62222222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i62222222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i72222222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i72222222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i522222222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i522222222222222222222);
                                int i622222222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i622222222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i722222222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i722222222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                aif.q((aif) l6.b, i2);
                                int i5222222222222222222222 = (int) infVar.b;
                                l6.c();
                                aif.m((aif) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = infVar.c;
                                l6.c();
                                aif.n((aif) l6.b, i6222222222222222222222);
                                l6.c();
                                aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                                int i7222222222222222222222 = (int) (infVar.e - infVar.f);
                                l6.c();
                                aif.p((aif) l6.b, i7222222222222222222222);
                                arrayList3.add((aif) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    aif.q((aif) l6.b, i2);
                    int i52222222222222222222222 = (int) infVar.b;
                    l6.c();
                    aif.m((aif) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = infVar.c;
                    l6.c();
                    aif.n((aif) l6.b, i62222222222222222222222);
                    l6.c();
                    aif.o((aif) l6.b, (int) (infVar.d - infVar.f));
                    int i72222222222222222222222 = (int) (infVar.e - infVar.f);
                    l6.c();
                    aif.p((aif) l6.b, i72222222222222222222222);
                    arrayList3.add((aif) l6.a());
                    m = m;
                    i4 = 2;
                }
                thfVar = m;
                l2.c();
                hif.p((hif) l2.b, arrayList3);
            } else {
                thfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (yjd yjdVar : map.values()) {
                    yjdVar.getClass();
                    jif l7 = lif.l();
                    byte b3 = yjdVar.e;
                    l7.c();
                    lif.p((lif) l7.b, b3);
                    int i8 = yjdVar.d.get();
                    l7.c();
                    lif.m((lif) l7.b, i8);
                    int i9 = (int) (yjdVar.a - yjdVar.c);
                    l7.c();
                    lif.n((lif) l7.b, i9);
                    l7.c();
                    lif.o((lif) l7.b, (int) (yjdVar.b - yjdVar.c));
                    arrayList4.add((lif) l7.a());
                }
                l2.c();
                hif.r((hif) l2.b, arrayList4);
            }
            thfVar.c();
            vhf.q((vhf) thfVar.b, (hif) l2.a());
            ivfVar.f.a((vhf) thfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(r89.a(cls))) {
            Object a = ((qs2) this.f).a(cls);
            if (!cls.equals(n69.class)) {
                return a;
            }
            n69 n69Var = (n69) a;
            return new Object();
        }
        mc8.l(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(r89 r89Var) {
        if (((Set) this.e).contains(r89Var)) {
            return ((qs2) this.f).b(r89Var);
        }
        mc8.l(r89Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final g59 c(Class cls) {
        return e(r89.a(cls));
    }

    @Override
    public final s18 d(r89 r89Var) {
        if (((Set) this.d).contains(r89Var)) {
            return ((qs2) this.f).d(r89Var);
        }
        mc8.l(r89Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final g59 e(r89 r89Var) {
        if (((Set) this.c).contains(r89Var)) {
            return ((qs2) this.f).e(r89Var);
        }
        mc8.l(r89Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object f(r89 r89Var) {
        if (((Set) this.b).contains(r89Var)) {
            return ((qs2) this.f).f(r89Var);
        }
        mc8.l(r89Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.c;
        int b = wkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo9get() {
        switch (this.a) {
            case 4:
                return new bf3((Executor) ((f59) this.b).mo9get(), (yl7) ((f59) this.c).mo9get(), (xo3) ((kv9) this.d).mo9get(), (a0a) ((f59) this.e).mo9get(), (a0a) ((f59) this.f).mo9get());
            case 9:
                return new di9((g0c) ((e59) this.b).mo9get(), (bm4) ((bw5) this.c).a, (qs) ((e59) this.d).mo9get(), (fi9) ((e59) this.e).mo9get(), (xja) ((e59) this.f).mo9get());
            default:
                return new yha((sl4) ((bw5) this.b).a, (bm4) ((bw5) this.c).a, (bja) ((e59) this.d).mo9get(), (h74) ((e59) this.e).mo9get(), (tz2) ((bw5) this.f).a);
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
        BigInteger bigInteger2 = s5d.b;
        BigInteger bigInteger3 = s5d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = s5d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = s5d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = s5d.d(b2, bArr2, bArr3);
                byte[] d2 = s5d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                mf4.b("wear-auth: built answer; session " + s5d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            jh6.j("peer pubkey out of range");
            return null;
        }
        bqb.d("our pubkey invalid (extremely unlikely)");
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

    public final bvd j() {
        String str;
        String str2;
        o5f.i((String) this.f, "setActionToken is required before calling build().");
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
        o5f.i((String) this.c, "setObject is required before calling build().");
        o5f.i((String) this.d, "setObject is required before calling build().");
        return new bvd("AssistAction", (String) this.c, (String) this.d, null, new jpd(), (String) this.e, (Bundle) this.b);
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

    public final s18 l(Class cls) {
        return d(r89.a(cls));
    }

    @Override
    public final List m(long j) {
        xg3[] xg3VarArr;
        afc afcVar = (afc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        afcVar.g(j, afcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        afcVar.i(j, false, afcVar.h, treeMap);
        afcVar.h(j, (Map) this.d, hashMap, afcVar.h, treeMap);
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
                dfc dfcVar = (dfc) hashMap.get(pair.first);
                dfcVar.getClass();
                arrayList2.add(new v63(null, null, null, decodeByteArray, dfcVar.c, 0, dfcVar.e, dfcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, dfcVar.f, dfcVar.g, false, -16777216, dfcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            dfc dfcVar2 = (dfc) hashMap.get(entry.getKey());
            dfcVar2.getClass();
            u63 u63Var = (u63) entry.getValue();
            CharSequence charSequence = u63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (xg3 xg3Var : (xg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(xg3Var), spannableStringBuilder.getSpanEnd(xg3Var), (CharSequence) "");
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
            float f = dfcVar2.c;
            int i10 = dfcVar2.d;
            u63Var.e = f;
            u63Var.f = i10;
            u63Var.g = dfcVar2.e;
            u63Var.h = dfcVar2.b;
            u63Var.l = dfcVar2.f;
            float f2 = dfcVar2.i;
            int i11 = dfcVar2.h;
            u63Var.k = f2;
            u63Var.j = i11;
            u63Var.p = dfcVar2.j;
            arrayList2.add(u63Var.a());
        }
        return arrayList2;
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((c1a) this.f).d;
        e1a e1aVar = (e1a) this.e;
        e1a e1aVar2 = (e1a) this.c;
        e1a e1aVar3 = (e1a) this.d;
        boolean isAttachedToWindow = ((r6a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = k10.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            e1aVar2.e(false, isAttachedToWindow);
            e1aVar3.e(false, isAttachedToWindow);
            e1aVar.e(true, isAttachedToWindow);
            bm.W3(e1aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            e1aVar2.e(true, isAttachedToWindow);
            e1aVar3.e(false, isAttachedToWindow);
            e1aVar.e(false, isAttachedToWindow);
            bm.W3(e1aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            e1aVar3.c(kh6.a0("UpToFileSize", null, 2131743411, bm.j0(j, true, false)), false, true);
            e1aVar2.e(false, isAttachedToWindow);
            e1aVar3.e(true, isAttachedToWindow);
            e1aVar.e(false, isAttachedToWindow);
            bm.W3(e1aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final void o(vv2 vv2Var) {
        pu puVar = (pu) this.b;
        c65 c65Var = new c65(this, vv2Var);
        puVar.getClass();
        o5f.e("getMapAsync() must be called on the main thread");
        d6c d6cVar = (d6c) puVar.b;
        kv9 kv9Var = (kv9) d6cVar.b;
        if (kv9Var != null) {
            kv9Var.s(c65Var);
        } else {
            ((ArrayList) d6cVar.h).add(c65Var);
        }
    }

    @Override
    public final int q() {
        return ((long[]) this.c).length;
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

    public final znb s(int i) {
        znb znbVar;
        HashMap hashMap = (HashMap) this.c;
        znb znbVar2 = (znb) hashMap.get(Integer.valueOf(i));
        if (znbVar2 != null) {
            return znbVar2;
        }
        final i37 i37Var = (i37) this.e;
        i37Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            znbVar = new znb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    i37 i37Var2 = i37Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return te3.e((Class) obj, i37Var2);
                                        case 1:
                                            return te3.e((Class) obj, i37Var2);
                                        case 2:
                                            return te3.e((Class) obj, i37Var2);
                                        default:
                                            return new o49(i37Var2, (nd3) ((ao2) obj).b);
                                    }
                                }
                            };
                        } else {
                            jh6.j(op9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        znbVar = new re3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(m57.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(m57.class);
                    znbVar = new znb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            i37 i37Var2 = i37Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return te3.e((Class) obj, i37Var2);
                                case 1:
                                    return te3.e((Class) obj, i37Var2);
                                case 2:
                                    return te3.e((Class) obj, i37Var2);
                                default:
                                    return new o49(i37Var2, (nd3) ((ao2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(m57.class);
                znbVar = new znb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        i37 i37Var2 = i37Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return te3.e((Class) obj, i37Var2);
                            case 1:
                                return te3.e((Class) obj, i37Var2);
                            case 2:
                                return te3.e((Class) obj, i37Var2);
                            default:
                                return new o49(i37Var2, (nd3) ((ao2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(m57.class);
            znbVar = new znb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    i37 i37Var2 = i37Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return te3.e((Class) obj, i37Var2);
                        case 1:
                            return te3.e((Class) obj, i37Var2);
                        case 2:
                            return te3.e((Class) obj, i37Var2);
                        default:
                            return new o49(i37Var2, (nd3) ((ao2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), znbVar);
        return znbVar;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        ((TextView) this.c).setAlpha(bm.U1(0.5f, 1.0f, ((nn0) this.e).e));
        ((lw1) this.f).b(this);
    }

    public final void x(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao2.x(int, int, android.content.Intent):void");
    }

    public final void y() {
        pu puVar = (pu) this.b;
        d6c d6cVar = (d6c) puVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            d6cVar.getClass();
            d6cVar.f(new zfd(d6cVar, (byte) 0));
            if (((kv9) d6cVar.b) == null) {
                d6c.d(puVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void z() {
        d6c d6cVar = (d6c) ((pu) this.b).b;
        kv9 kv9Var = (kv9) d6cVar.b;
        if (kv9Var != null) {
            try {
                gaf gafVar = (gaf) kv9Var.c;
                gafVar.V(gafVar.R(), 5);
                return;
            } catch (RemoteException e) {
                c9d.j(e);
                return;
            }
        }
        while (!((LinkedList) d6cVar.c).isEmpty() && ((zfd) ((LinkedList) d6cVar.c).getLast()).a() >= 1) {
            ((LinkedList) d6cVar.c).removeLast();
        }
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D(float f, int i) {
    }

    public ao2(Object obj, Object obj2, Object obj3, Object obj4, f59 f59Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = f59Var;
    }

    public ao2(bke bkeVar, nkd nkdVar, String str) {
        this.a = (byte) 23;
        this.b = bkeVar;
        this.c = nkdVar;
        this.d = str;
        this.f = new awd(this, (byte) 7);
    }

    public ao2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = xr3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public ao2(Context context) {
        this(context, new ur5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public ao2(Context context, sl4 sl4Var, bm4 bm4Var, dq dqVar, wl7 wl7Var) {
        this.a = (byte) 5;
        this.b = new k55(context, ae4.t, wo.g, j55.c);
        this.c = sl4Var;
        this.d = bm4Var;
        this.e = dqVar;
        this.f = wl7Var;
    }

    public ao2(Context context, ur5 ur5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = ur5Var;
        K();
    }

    public ao2(fs2 fs2Var, qs2 qs2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ah3> set = fs2Var.c;
        Set set2 = fs2Var.g;
        for (ah3 ah3Var : set) {
            byte b = ah3Var.c;
            byte b2 = ah3Var.b;
            boolean z = b == 0;
            r89 r89Var = ah3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(r89Var);
                } else {
                    hashSet.add(r89Var);
                }
            } else if (b == 2) {
                hashSet3.add(r89Var);
            } else if (b2 == 2) {
                hashSet5.add(r89Var);
            } else {
                hashSet2.add(r89Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(r89.a(n69.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = qs2Var;
    }

    public ao2(afc afcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = afcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        afcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ao2(Activity activity, WallpapersListActivity wallpapersListActivity, y4d y4dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = y4dVar;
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

    public ao2(lw1 lw1Var) {
        this.a = (byte) 2;
        this.f = lw1Var;
        t63 t63Var = t63.h;
        this.d = new nn0(0, this, t63Var, 320L, true);
        this.e = new nn0(1, this, t63Var, 320L, true);
    }

    public ao2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ao2(c1a c1aVar, r6a r6aVar, e1a e1aVar, e1a e1aVar2, e1a e1aVar3) {
        this.a = (byte) 12;
        this.f = c1aVar;
        this.b = r6aVar;
        this.c = e1aVar;
        this.d = e1aVar2;
        this.e = e1aVar3;
    }

    public ao2(nd3 nd3Var, zrf zrfVar) {
        this.a = (byte) 3;
        this.b = nd3Var;
        this.f = zrfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
