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
public final class dn2 implements y94, n19, xm5, m19, tr2, o3a, ljb {
    public static final rx6 h = new rx6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dn2(int[] iArr, int i, c28[] c28VarArr) {
        cn2 cn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = c28VarArr;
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
                ((ArrayList) this.d).add(new e28(Color.rgb(r((i10 >> 10) & 31, 5, 8), r((i10 >> 5) & 31, 5, 8), r(i10 & 31, 5, 8)), iArr2[i10]));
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
                rmb.g("Can not split a box with only 1 color");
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
            e28 e28Var = new e28(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!I(e28Var.b())) {
                arrayList.add(e28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(dn2 dn2Var, fsf fsfVar) {
        urf M;
        byte b = fsfVar.e;
        if (b == 2 && ((urf) dn2Var.e) != null) {
            dn2Var.N();
        }
        if (b == 2) {
            M = new urf((qge) dn2Var.b, (String) dn2Var.d);
            dn2Var.e = M;
        } else {
            M = dn2Var.M();
            dn2Var.e = M;
        }
        x1f.h(M);
        fsfVar.d = M.h;
        M.b.add(fsfVar);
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
        v2c v2cVar = (v2c) ((rt) this.b).b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var != null) {
            try {
                t6f t6fVar = (t6f) is9Var.c;
                t6fVar.V(t6fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                u5d.k(e);
                return;
            }
        }
        while (!((LinkedList) v2cVar.c).isEmpty() && ((ncd) ((LinkedList) v2cVar.c).getLast()).a() >= 5) {
            ((LinkedList) v2cVar.c).removeLast();
        }
    }

    public final void B() {
        v2c v2cVar = (v2c) ((rt) this.b).b;
        v2cVar.getClass();
        v2cVar.f(new ncd(v2cVar, (byte) 1));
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
            gc8 gc8Var = new gc8(2, false, false, null);
            gc8Var.F = false;
            gc8Var.Y = new xm8(this, (byte) 25);
            wallpapersListActivity.presentFragment(gc8Var);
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
                    kgf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        kgf.a(sb2.toString());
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
                    kgf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        kgf.a("String array is empty and is ignored by put method.");
    }

    public final Task F() {
        Task forException;
        int i;
        boolean o = o();
        if (o && ((fj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new su7("Firebase-Messaging-Network-Io"));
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
                            rd9 rd9Var = new rd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            nc4 nc4Var = (nc4) dn2Var.b;
                            apb b2 = bpb.b();
                            b2.c = new ga4[]{qud.a};
                            b2.a = new xhb(nc4Var, rd9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return nc4Var.e(0, b2.a()).continueWith(executorService, new vb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            return ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new vb4(dn2Var, ((ja0) task.getResult()).a));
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
                            rd9 rd9Var = new rd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            nc4 nc4Var = (nc4) dn2Var.b;
                            apb b2 = bpb.b();
                            b2.c = new ga4[]{qud.a};
                            b2.a = new xhb(nc4Var, rd9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return nc4Var.e(0, b2.a()).continueWith(executorService, new vb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            return ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new vb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            });
        }
        dp dpVar = (dp) this.e;
        String b = fj7.b((ik4) dpVar.a);
        Bundle bundle = new Bundle();
        try {
            dpVar.k(b, bundle, o);
            ou9 ou9Var = (ou9) dpVar.c;
            tp3 tp3Var = tp3.d;
            hrf hrfVar = ou9Var.c;
            if (hrfVar.b() < 12000000) {
                if (hrfVar.a() != 0) {
                    forException = ou9Var.d(bundle).continueWithTask(tp3Var, new qob(ou9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                qqf t = qqf.t(ou9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new mlf(i, 1, bundle, (byte) 1)).continueWith(tp3Var, rgd.b);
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
        return b(c59.a(cls));
    }

    public final boolean I(float[] fArr) {
        c28[] c28VarArr = (c28[]) this.e;
        if (c28VarArr != null && c28VarArr.length > 0) {
            for (c28 c28Var : c28VarArr) {
                c28Var.getClass();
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
        i9e i9eVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
        } else if (!uri.equals((Uri) this.d)) {
            K();
            this.d = uri;
            gp5 gp5Var = (gp5) this.c;
            int i2 = gp5Var.b;
            if (i2 != 0 && (i = gp5Var.c) != 0) {
                i9eVar = new i9e(context, i2, i, this);
                this.e = i9eVar;
            } else {
                i9eVar = new i9e(context, 0, 0, this);
                this.e = i9eVar;
            }
            Uri uri2 = (Uri) this.d;
            x1f.h(uri2);
            i9eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void K() {
        i9e i9eVar = (i9e) this.e;
        if (i9eVar != null) {
            i9eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final urf M() {
        if (((urf) this.e) == null) {
            urf urfVar = new urf((qge) this.b, (String) this.d);
            this.e = urfVar;
            urfVar.b(1);
        }
        return (urf) this.e;
    }

    public final void N() {
        int i;
        fef fefVar;
        int i2;
        int i3;
        long j;
        urf urfVar = (urf) this.e;
        if (urfVar != null) {
            Map map = urfVar.e;
            List<vjf> list = urfVar.d;
            List<agd> list2 = urfVar.c;
            List<fsf> list3 = urfVar.b;
            ae1 ae1Var = urfVar.j;
            if (ae1Var != null) {
                ae1Var.l = null;
                urfVar.j = null;
            }
            long j2 = urfVar.i;
            fef m = hef.m();
            m.c();
            hef.t((hef) m.b, j2);
            String str = urfVar.l;
            if (str != null) {
                m.c();
                hef.y((hef) m.b, str);
            }
            String str2 = urfVar.m;
            if (str2 != null) {
                m.c();
                hef.u((hef) m.b, str2);
            }
            pdf l = sdf.l();
            String str3 = urf.o;
            l.c();
            sdf.n((sdf) l.b, str3);
            String str4 = urfVar.g;
            l.c();
            sdf.m((sdf) l.b, str4);
            m.c();
            hef.r((hef) m.b, (sdf) l.a());
            wx2 wx2Var = urfVar.a;
            sef l2 = uef.l();
            Object zza = wx2Var.zza();
            if (zza != null) {
                ogf l3 = qgf.l();
                l3.c();
                qgf.m((qgf) l3.b, (String) zza);
                l2.c();
                uef.m((uef) l2.b, (qgf) l3.a());
            }
            String str5 = urfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    oh6 oh6Var = urf.n;
                    Log.w(oh6Var.a, oh6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                uef.n((uef) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (fsf fsfVar : list3) {
                    fsfVar.getClass();
                    oef l4 = qef.l();
                    byte b = fsfVar.e;
                    l4.c();
                    qef.p((qef) l4.b, b);
                    l4.c();
                    qef.m((qef) l4.b, (int) (fsfVar.b - fsfVar.d));
                    Integer num = fsfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        qef.n((qef) l4.b, intValue);
                    }
                    Boolean bool = fsfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        qef.o((qef) l4.b, booleanValue);
                    }
                    arrayList.add((qef) l4.a());
                }
                l2.c();
                uef.o((uef) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (agd agdVar : list2) {
                    agdVar.getClass();
                    bff l5 = dff.l();
                    l5.c();
                    dff.m((dff) l5.b, (int) (agdVar.b - agdVar.c));
                    byte b2 = agdVar.a;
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
                    dff.n((dff) l5.b, i3);
                    arrayList2.add((dff) l5.a());
                }
                i = 1;
                l2.c();
                uef.q((uef) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (vjf vjfVar : list) {
                    String str6 = vjfVar.a;
                    kef l6 = mef.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5);
                                int i6 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52);
                                int i62 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522);
                                int i622 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222);
                                int i6222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222);
                                int i62222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222);
                                int i622222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222);
                                int i6222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222222);
                                int i62222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222222);
                                int i622222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222222);
                                int i6222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222222222);
                                int i62222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222222222);
                                int i622222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222222222);
                                int i6222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222222222222);
                                int i62222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222222222222);
                                int i622222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222222222222);
                                int i6222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222222222222222);
                                int i62222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222222222222222);
                                int i622222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222222222222222);
                                int i6222222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i52222222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i52222222222222222222);
                                int i62222222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i62222222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i72222222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i72222222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i522222222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i522222222222222222222);
                                int i622222222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i622222222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i722222222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i722222222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                mef.q((mef) l6.b, i2);
                                int i5222222222222222222222 = (int) vjfVar.b;
                                l6.c();
                                mef.m((mef) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = vjfVar.c;
                                l6.c();
                                mef.n((mef) l6.b, i6222222222222222222222);
                                l6.c();
                                mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                                int i7222222222222222222222 = (int) (vjfVar.e - vjfVar.f);
                                l6.c();
                                mef.p((mef) l6.b, i7222222222222222222222);
                                arrayList3.add((mef) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    mef.q((mef) l6.b, i2);
                    int i52222222222222222222222 = (int) vjfVar.b;
                    l6.c();
                    mef.m((mef) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = vjfVar.c;
                    l6.c();
                    mef.n((mef) l6.b, i62222222222222222222222);
                    l6.c();
                    mef.o((mef) l6.b, (int) (vjfVar.d - vjfVar.f));
                    int i72222222222222222222222 = (int) (vjfVar.e - vjfVar.f);
                    l6.c();
                    mef.p((mef) l6.b, i72222222222222222222222);
                    arrayList3.add((mef) l6.a());
                    m = m;
                    i4 = 2;
                }
                fefVar = m;
                l2.c();
                uef.p((uef) l2.b, arrayList3);
            } else {
                fefVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (mgd mgdVar : map.values()) {
                    mgdVar.getClass();
                    wef l7 = yef.l();
                    byte b3 = mgdVar.e;
                    l7.c();
                    yef.p((yef) l7.b, b3);
                    int i8 = mgdVar.d.get();
                    l7.c();
                    yef.m((yef) l7.b, i8);
                    int i9 = (int) (mgdVar.a - mgdVar.c);
                    l7.c();
                    yef.n((yef) l7.b, i9);
                    l7.c();
                    yef.o((yef) l7.b, (int) (mgdVar.b - mgdVar.c));
                    arrayList4.add((yef) l7.a());
                }
                l2.c();
                uef.r((uef) l2.b, arrayList4);
            }
            fefVar.c();
            hef.q((hef) fefVar.b, (uef) l2.a());
            urfVar.f.a((hef) fefVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(c59.a(cls))) {
            Object a = ((tr2) this.f).a(cls);
            if (!cls.equals(w29.class)) {
                return a;
            }
            w29 w29Var = (w29) a;
            return new Object();
        }
        af8.f(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(c59 c59Var) {
        if (((Set) this.e).contains(c59Var)) {
            return ((tr2) this.f).b(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final o19 c(Class cls) {
        return e(c59.a(cls));
    }

    @Override
    public final iy7 d(c59 c59Var) {
        if (((Set) this.d).contains(c59Var)) {
            return ((tr2) this.f).d(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final o19 e(c59 c59Var) {
        if (((Set) this.c).contains(c59Var)) {
            return ((tr2) this.f).e(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object f(c59 c59Var) {
        if (((Set) this.b).contains(c59Var)) {
            return ((tr2) this.f).f(c59Var);
        }
        af8.f(c59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] g() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = c2d.b;
        BigInteger bigInteger3 = c2d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = c2d.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = c2d.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = c2d.d(b2, bArr2, bArr3);
                byte[] d2 = c2d.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                zd4.b("wear-auth: built answer; session " + c2d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            te6.i("peer pubkey out of range");
            return null;
        }
        rmb.g("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final Object mo14get() {
        switch (this.a) {
            case 4:
                return new xd3((Executor) ((n19) this.b).mo14get(), (hj7) ((n19) this.c).mo14get(), (un3) ((is9) this.d).mo14get(), (xw9) ((n19) this.e).mo14get(), (xw9) ((n19) this.f).mo14get());
            case 9:
                return new ue9((wwb) ((m19) this.b).mo14get(), (rk4) ((eo3) this.c).b, (rr) ((m19) this.d).mo14get(), (we9) ((m19) this.e).mo14get(), (vga) ((m19) this.f).mo14get());
            default:
                return new wea((ik4) ((eo3) this.b).b, (rk4) ((eo3) this.c).b, (zfa) ((m19) this.d).mo14get(), (e64) ((m19) this.e).mo14get(), (qy2) ((eo3) this.f).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final int h(long j) {
        long[] jArr = (long[]) this.c;
        int b = mhc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final prd i() {
        String str;
        String str2;
        x1f.i((String) this.f, "setActionToken is required before calling build().");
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
        x1f.i((String) this.c, "setObject is required before calling build().");
        x1f.i((String) this.d, "setObject is required before calling build().");
        return new prd("AssistAction", (String) this.c, (String) this.d, null, new wld(), (String) this.e, (Bundle) this.b);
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

    public final iy7 k(Class cls) {
        return d(c59.a(cls));
    }

    public final void l(su2 su2Var) {
        rt rtVar = (rt) this.b;
        o35 o35Var = new o35(this, su2Var);
        rtVar.getClass();
        x1f.e("getMapAsync() must be called on the main thread");
        v2c v2cVar = (v2c) rtVar.b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var != null) {
            is9Var.o(o35Var);
        } else {
            ((ArrayList) v2cVar.h).add(o35Var);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((zx9) this.f).d;
        by9 by9Var = (by9) this.e;
        by9 by9Var2 = (by9) this.c;
        by9 by9Var3 = (by9) this.d;
        boolean isAttachedToWindow = ((p3a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = m00.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            by9Var2.e(false, isAttachedToWindow);
            by9Var3.e(false, isAttachedToWindow);
            by9Var.e(true, isAttachedToWindow);
            gl.U3(by9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            by9Var2.e(true, isAttachedToWindow);
            by9Var3.e(false, isAttachedToWindow);
            by9Var.e(false, isAttachedToWindow);
            gl.U3(by9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            by9Var3.c(ue6.a0("UpToFileSize", null, 2131743468, gl.j0(j, true, false)), false, true);
            by9Var2.e(false, isAttachedToWindow);
            by9Var3.e(true, isAttachedToWindow);
            by9Var.e(false, isAttachedToWindow);
            gl.U3(by9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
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

    public final pkb p(int i) {
        pkb pkbVar;
        HashMap hashMap = (HashMap) this.c;
        pkb pkbVar2 = (pkb) hashMap.get(Integer.valueOf(i));
        if (pkbVar2 != null) {
            return pkbVar2;
        }
        final t07 t07Var = (t07) this.e;
        t07Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            pkbVar = new pkb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    t07 t07Var2 = t07Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return pd3.e((Class) obj, t07Var2);
                                        case 1:
                                            return pd3.e((Class) obj, t07Var2);
                                        case 2:
                                            return pd3.e((Class) obj, t07Var2);
                                        default:
                                            return new w09(t07Var2, (jc3) ((dn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            te6.i(nm9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        pkbVar = new nd3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(x27.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(x27.class);
                    pkbVar = new pkb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            t07 t07Var2 = t07Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return pd3.e((Class) obj, t07Var2);
                                case 1:
                                    return pd3.e((Class) obj, t07Var2);
                                case 2:
                                    return pd3.e((Class) obj, t07Var2);
                                default:
                                    return new w09(t07Var2, (jc3) ((dn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(x27.class);
                pkbVar = new pkb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        t07 t07Var2 = t07Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return pd3.e((Class) obj, t07Var2);
                            case 1:
                                return pd3.e((Class) obj, t07Var2);
                            case 2:
                                return pd3.e((Class) obj, t07Var2);
                            default:
                                return new w09(t07Var2, (jc3) ((dn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(x27.class);
            pkbVar = new pkb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    t07 t07Var2 = t07Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return pd3.e((Class) obj, t07Var2);
                        case 1:
                            return pd3.e((Class) obj, t07Var2);
                        case 2:
                            return pd3.e((Class) obj, t07Var2);
                        default:
                            return new w09(t07Var2, (jc3) ((dn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), pkbVar);
        return pkbVar;
    }

    public final void s(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn2.s(int, int, android.content.Intent):void");
    }

    public final void t() {
        rt rtVar = (rt) this.b;
        v2c v2cVar = (v2c) rtVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            v2cVar.getClass();
            v2cVar.f(new ncd(v2cVar, (byte) 0));
            if (((is9) v2cVar.b) == null) {
                v2c.d(rtVar);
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
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((TextView) this.c).setAlpha(gl.S1(0.5f, 1.0f, ((qm0) this.e).e));
        ((pv1) this.f).b(this);
    }

    @Override
    public final List w(long j) {
        tf3[] tf3VarArr;
        sbc sbcVar = (sbc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        sbcVar.g(j, sbcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        sbcVar.i(j, false, sbcVar.h, treeMap);
        sbcVar.h(j, (Map) this.d, hashMap, sbcVar.h, treeMap);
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
                vbc vbcVar = (vbc) hashMap.get(pair.first);
                vbcVar.getClass();
                arrayList2.add(new s53(null, null, null, decodeByteArray, vbcVar.c, 0, vbcVar.e, vbcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, vbcVar.f, vbcVar.g, false, -16777216, vbcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            vbc vbcVar2 = (vbc) hashMap.get(entry.getKey());
            vbcVar2.getClass();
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
            float f = vbcVar2.c;
            int i10 = vbcVar2.d;
            r53Var.e = f;
            r53Var.f = i10;
            r53Var.g = vbcVar2.e;
            r53Var.h = vbcVar2.b;
            r53Var.l = vbcVar2.f;
            float f2 = vbcVar2.i;
            int i11 = vbcVar2.h;
            r53Var.k = f2;
            r53Var.j = i11;
            r53Var.p = vbcVar2.j;
            arrayList2.add(r53Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int y() {
        return ((long[]) this.c).length;
    }

    public final void z() {
        v2c v2cVar = (v2c) ((rt) this.b).b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var != null) {
            try {
                t6f t6fVar = (t6f) is9Var.c;
                t6fVar.V(t6fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                u5d.k(e);
                return;
            }
        }
        while (!((LinkedList) v2cVar.c).isEmpty() && ((ncd) ((LinkedList) v2cVar.c).getLast()).a() >= 1) {
            ((LinkedList) v2cVar.c).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void D(float f, int i) {
    }

    public dn2(Object obj, Object obj2, Object obj3, Object obj4, n19 n19Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = n19Var;
    }

    public dn2(qge qgeVar, bhd bhdVar, String str) {
        this.a = (byte) 23;
        this.b = qgeVar;
        this.c = bhdVar;
        this.d = str;
        this.f = new osd(this, (byte) 7);
    }

    public dn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = tq3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public dn2(Context context) {
        this(context, new gp5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public dn2(Context context, ik4 ik4Var, rk4 rk4Var, dp dpVar, fj7 fj7Var) {
        this.a = (byte) 5;
        this.b = new w25(context, nc4.t, vn.g, v25.c);
        this.c = ik4Var;
        this.d = rk4Var;
        this.e = dpVar;
        this.f = fj7Var;
    }

    public dn2(Context context, gp5 gp5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = gp5Var;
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
            c59 c59Var = wf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(c59Var);
                } else {
                    hashSet.add(c59Var);
                }
            } else if (b == 2) {
                hashSet3.add(c59Var);
            } else if (b2 == 2) {
                hashSet5.add(c59Var);
            } else {
                hashSet2.add(c59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(c59.a(w29.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = tr2Var;
    }

    public dn2(sbc sbcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = sbcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        sbcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public dn2(Activity activity, WallpapersListActivity wallpapersListActivity, h1d h1dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = h1dVar;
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

    public dn2(zx9 zx9Var, p3a p3aVar, by9 by9Var, by9 by9Var2, by9 by9Var3) {
        this.a = (byte) 12;
        this.f = zx9Var;
        this.b = p3aVar;
        this.c = by9Var;
        this.d = by9Var2;
        this.e = by9Var3;
    }

    public dn2(jc3 jc3Var, mof mofVar) {
        this.a = (byte) 3;
        this.b = jc3Var;
        this.f = mofVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
