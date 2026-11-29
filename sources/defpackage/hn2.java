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
public final class hn2 implements v94, jz8, rl5, iz8, wr2, m1a, ihb {
    public static final lw6 h = new lw6((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hn2(int[] iArr, int i, c08[] c08VarArr) {
        gn2 gn2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = c08VarArr;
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
                co2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new e08(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new gn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (gn2Var = (gn2) priorityQueue.poll()) != null) {
            int i11 = gn2Var.b;
            int i12 = gn2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            hn2 hn2Var = gn2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = gn2Var.e - gn2Var.d;
                int i14 = gn2Var.g - gn2Var.f;
                int i15 = gn2Var.i - gn2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) hn2Var.b;
                int[] iArr5 = (int[]) hn2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, gn2Var.b + 1);
                t(i2, i12, gn2Var.b, iArr4);
                int i16 = gn2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = gn2Var.b;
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
                gn2 gn2Var2 = new gn2(hn2Var, i12 + 1, gn2Var.b);
                gn2Var.b = i12;
                gn2Var.a();
                priorityQueue.offer(gn2Var2);
                priorityQueue.offer(gn2Var);
            } else {
                okb.g("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            gn2 gn2Var3 = (gn2) it.next();
            hn2 hn2Var2 = gn2Var3.j;
            int[] iArr6 = (int[]) hn2Var2.b;
            int[] iArr7 = (int[]) hn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = gn2Var3.a; i24 <= gn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            e08 e08Var = new e08(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!H(e08Var.b())) {
                arrayList.add(e08Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(hn2 hn2Var, wpf wpfVar) {
        lpf L;
        byte b = wpfVar.e;
        if (b == 2 && ((lpf) hn2Var.e) != null) {
            hn2Var.M();
        }
        if (b == 2) {
            L = new lpf((gee) hn2Var.b, (String) hn2Var.d);
            hn2Var.e = L;
        } else {
            L = hn2Var.L();
            hn2Var.e = L;
        }
        hze.h(L);
        wpfVar.d = L.h;
        L.b.add(wpfVar);
    }

    public static Exception p(Task task) {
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
        ds2 ds2Var = (ds2) ((su) this.b).b;
        ds2Var.getClass();
        ds2Var.y(new dad(ds2Var, (byte) 1));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((TextView) this.c).setAlpha(hm.R1(0.5f, 1.0f, ((fn0) this.e).e));
        ((aw1) this.f).b(this);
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
            fa8 fa8Var = new fa8(2, false, false, null);
            fa8Var.F = false;
            fa8Var.Y = new et8(this, (byte) 23);
            wallpapersListActivity.presentFragment(fa8Var);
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
                    udf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        udf.a(sb2.toString());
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
                    udf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        udf.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((xh7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new qs7("Firebase-Messaging-Network-Io"));
            return ((wj4) ((xj4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final hn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hn2 hn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hn2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            oj4 oj4Var = (oj4) hn2Var.c;
                            oj4Var.a();
                            dk4 dk4Var = oj4Var.c;
                            String str3 = dk4Var.a;
                            oj4Var.a();
                            pb9 pb9Var = new pb9(xh7.b(oj4Var), dk4Var.b, str3, str, str2);
                            tb4 tb4Var = (tb4) hn2Var.b;
                            xmb b2 = ymb.b();
                            b2.c = new da4[]{zrd.a};
                            b2.a = new ufb(tb4Var, pb9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return tb4Var.e(0, b2.a()).continueWith(executorService, new bb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hn2.p(task));
                            }
                            return ((wj4) ((xj4) hn2Var.d)).e().continueWithTask(executorService, new bb4(hn2Var, ((za0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final hn2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hn2 hn2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hn2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            oj4 oj4Var = (oj4) hn2Var.c;
                            oj4Var.a();
                            dk4 dk4Var = oj4Var.c;
                            String str3 = dk4Var.a;
                            oj4Var.a();
                            pb9 pb9Var = new pb9(xh7.b(oj4Var), dk4Var.b, str3, str, str2);
                            tb4 tb4Var = (tb4) hn2Var.b;
                            xmb b2 = ymb.b();
                            b2.c = new da4[]{zrd.a};
                            b2.a = new ufb(tb4Var, pb9Var, false, (byte) 18);
                            b2.d = (char) 39001;
                            return tb4Var.e(0, b2.a()).continueWith(executorService, new bb4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hn2.p(task));
                            }
                            return ((wj4) ((xj4) hn2Var.d)).e().continueWithTask(executorService, new bb4(hn2Var, ((za0) task.getResult()).a));
                    }
                }
            });
        }
        eq eqVar = (eq) this.e;
        String b = xh7.b((oj4) eqVar.a);
        Bundle bundle = new Bundle();
        try {
            eqVar.k(b, bundle, r);
            ms9 ms9Var = (ms9) eqVar.c;
            up3 up3Var = up3.d;
            yof yofVar = ms9Var.c;
            if (yofVar.b() < 12000000) {
                if (yofVar.a() != 0) {
                    forException = ms9Var.d(bundle).continueWithTask(up3Var, new nmb(ms9Var, bundle, false, (byte) 24));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                hof t = hof.t(ms9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new djf(i, 1, bundle, (byte) 1)).continueWith(up3Var, hed.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new lc((byte) 1), new qj4(eqVar));
    }

    public final void F() {
        lc3 lc3Var = (lc3) this.b;
        synchronized (lc3Var) {
            lc3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return c(z29.a(cls));
    }

    public final boolean H(float[] fArr) {
        c08[] c08VarArr = (c08[]) this.e;
        if (c08VarArr != null && c08VarArr.length > 0) {
            for (c08 c08Var : c08VarArr) {
                c08Var.getClass();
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
        z6e z6eVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            J();
        } else if (!uri.equals((Uri) this.d)) {
            J();
            this.d = uri;
            bo5 bo5Var = (bo5) this.c;
            int i2 = bo5Var.b;
            if (i2 != 0 && (i = bo5Var.c) != 0) {
                z6eVar = new z6e(context, i2, i, this);
                this.e = z6eVar;
            } else {
                z6eVar = new z6e(context, 0, 0, this);
                this.e = z6eVar;
            }
            Uri uri2 = (Uri) this.d;
            hze.h(uri2);
            z6eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void J() {
        z6e z6eVar = (z6e) this.e;
        if (z6eVar != null) {
            z6eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final lpf L() {
        if (((lpf) this.e) == null) {
            lpf lpfVar = new lpf((gee) this.b, (String) this.d);
            this.e = lpfVar;
            lpfVar.b(1);
        }
        return (lpf) this.e;
    }

    public final void M() {
        int i;
        wbf wbfVar;
        int i2;
        int i3;
        long j;
        lpf lpfVar = (lpf) this.e;
        if (lpfVar != null) {
            Map map = lpfVar.e;
            List<mhf> list = lpfVar.d;
            List<qdd> list2 = lpfVar.c;
            List<wpf> list3 = lpfVar.b;
            ne1 ne1Var = lpfVar.j;
            if (ne1Var != null) {
                ne1Var.l = null;
                lpfVar.j = null;
            }
            long j2 = lpfVar.i;
            wbf m = ybf.m();
            m.c();
            ybf.t((ybf) m.b, j2);
            String str = lpfVar.l;
            if (str != null) {
                m.c();
                ybf.y((ybf) m.b, str);
            }
            String str2 = lpfVar.m;
            if (str2 != null) {
                m.c();
                ybf.u((ybf) m.b, str2);
            }
            gbf l = jbf.l();
            String str3 = lpf.o;
            l.c();
            jbf.n((jbf) l.b, str3);
            String str4 = lpfVar.g;
            l.c();
            jbf.m((jbf) l.b, str4);
            m.c();
            ybf.r((ybf) m.b, (jbf) l.a());
            yx2 yx2Var = lpfVar.a;
            jcf l2 = lcf.l();
            Object zza = yx2Var.zza();
            if (zza != null) {
                fef l3 = hef.l();
                l3.c();
                hef.m((hef) l3.b, (String) zza);
                l2.c();
                lcf.m((lcf) l2.b, (hef) l3.a());
            }
            String str5 = lpfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    hg6 hg6Var = lpf.n;
                    Log.w(hg6Var.a, hg6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                lcf.n((lcf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (wpf wpfVar : list3) {
                    wpfVar.getClass();
                    fcf l4 = hcf.l();
                    byte b = wpfVar.e;
                    l4.c();
                    hcf.p((hcf) l4.b, b);
                    l4.c();
                    hcf.m((hcf) l4.b, (int) (wpfVar.b - wpfVar.d));
                    Integer num = wpfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        hcf.n((hcf) l4.b, intValue);
                    }
                    Boolean bool = wpfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        hcf.o((hcf) l4.b, booleanValue);
                    }
                    arrayList.add((hcf) l4.a());
                }
                l2.c();
                lcf.o((lcf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (qdd qddVar : list2) {
                    qddVar.getClass();
                    scf l5 = ucf.l();
                    l5.c();
                    ucf.m((ucf) l5.b, (int) (qddVar.b - qddVar.c));
                    byte b2 = qddVar.a;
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
                    ucf.n((ucf) l5.b, i3);
                    arrayList2.add((ucf) l5.a());
                }
                i = 1;
                l2.c();
                lcf.q((lcf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (mhf mhfVar : list) {
                    String str6 = mhfVar.a;
                    bcf l6 = dcf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5);
                                int i6 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52);
                                int i62 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522);
                                int i622 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222);
                                int i6222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222);
                                int i62222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222);
                                int i622222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222);
                                int i6222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222222);
                                int i62222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222222);
                                int i622222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222222);
                                int i6222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222222222);
                                int i62222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222222222);
                                int i622222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222222222);
                                int i6222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222222222222);
                                int i62222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222222222222);
                                int i622222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222222222222);
                                int i6222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222222222222222);
                                int i62222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222222222222222);
                                int i622222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i52222222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i62222222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i72222222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i72222222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i522222222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i622222222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i722222222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i722222222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                dcf.q((dcf) l6.b, i2);
                                int i5222222222222222222222 = (int) mhfVar.b;
                                l6.c();
                                dcf.m((dcf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = mhfVar.c;
                                l6.c();
                                dcf.n((dcf) l6.b, i6222222222222222222222);
                                l6.c();
                                dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                                int i7222222222222222222222 = (int) (mhfVar.e - mhfVar.f);
                                l6.c();
                                dcf.p((dcf) l6.b, i7222222222222222222222);
                                arrayList3.add((dcf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    dcf.q((dcf) l6.b, i2);
                    int i52222222222222222222222 = (int) mhfVar.b;
                    l6.c();
                    dcf.m((dcf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = mhfVar.c;
                    l6.c();
                    dcf.n((dcf) l6.b, i62222222222222222222222);
                    l6.c();
                    dcf.o((dcf) l6.b, (int) (mhfVar.d - mhfVar.f));
                    int i72222222222222222222222 = (int) (mhfVar.e - mhfVar.f);
                    l6.c();
                    dcf.p((dcf) l6.b, i72222222222222222222222);
                    arrayList3.add((dcf) l6.a());
                    m = m;
                    i4 = 2;
                }
                wbfVar = m;
                l2.c();
                lcf.p((lcf) l2.b, arrayList3);
            } else {
                wbfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ced cedVar : map.values()) {
                    cedVar.getClass();
                    ncf l7 = pcf.l();
                    byte b3 = cedVar.e;
                    l7.c();
                    pcf.p((pcf) l7.b, b3);
                    int i8 = cedVar.d.get();
                    l7.c();
                    pcf.m((pcf) l7.b, i8);
                    int i9 = (int) (cedVar.a - cedVar.c);
                    l7.c();
                    pcf.n((pcf) l7.b, i9);
                    l7.c();
                    pcf.o((pcf) l7.b, (int) (cedVar.b - cedVar.c));
                    arrayList4.add((pcf) l7.a());
                }
                l2.c();
                lcf.r((lcf) l2.b, arrayList4);
            }
            wbfVar.c();
            ybf.q((ybf) wbfVar.b, (lcf) l2.a());
            lpfVar.f.a((ybf) wbfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(z29.a(cls))) {
            Object a = ((wr2) this.f).a(cls);
            if (!cls.equals(r09.class)) {
                return a;
            }
            r09 r09Var = (r09) a;
            return new Object();
        }
        vr8.e(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final int b(long j) {
        long[] jArr = (long[]) this.c;
        int b = ifc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Set c(z29 z29Var) {
        if (((Set) this.e).contains(z29Var)) {
            return ((wr2) this.f).c(z29Var);
        }
        vr8.e(z29Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final kz8 d(Class cls) {
        return f(z29.a(cls));
    }

    @Override
    public final fw7 e(z29 z29Var) {
        if (((Set) this.d).contains(z29Var)) {
            return ((wr2) this.f).e(z29Var);
        }
        vr8.e(z29Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final kz8 f(z29 z29Var) {
        if (((Set) this.c).contains(z29Var)) {
            return ((wr2) this.f).f(z29Var);
        }
        vr8.e(z29Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object g(z29 z29Var) {
        if (((Set) this.b).contains(z29Var)) {
            return ((wr2) this.f).g(z29Var);
        }
        vr8.e(z29Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 5:
                return new zd3((Executor) ((jz8) this.b).mo4get(), (zh7) ((jz8) this.c).mo4get(), (wn3) ((gq9) this.d).mo4get(), (wu9) ((jz8) this.e).mo4get(), (wu9) ((jz8) this.f).mo4get());
            case 10:
                return new sc9((uub) ((iz8) this.b).mo4get(), (xj4) ((a54) this.c).b, (ss) ((iz8) this.d).mo4get(), (uc9) ((iz8) this.e).mo4get(), (qea) ((iz8) this.f).mo4get());
            default:
                return new rca((oj4) ((a54) this.b).b, (xj4) ((a54) this.c).b, (uda) ((iz8) this.d).mo4get(), (c64) ((iz8) this.e).mo4get(), (sy2) ((a54) this.f).b);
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
        BigInteger bigInteger2 = szc.b;
        BigInteger bigInteger3 = szc.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = szc.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = szc.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = szc.d(b2, bArr2, bArr3);
                byte[] d2 = szc.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                fd4.b("wear-auth: built answer; session " + szc.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            no5.i("peer pubkey out of range");
            return null;
        }
        okb.g("our pubkey invalid (extremely unlikely)");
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

    public final fpd j() {
        String str;
        String str2;
        hze.i((String) this.f, "setActionToken is required before calling build().");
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
        hze.i((String) this.c, "setObject is required before calling build().");
        hze.i((String) this.d, "setObject is required before calling build().");
        return new fpd("AssistAction", (String) this.c, (String) this.d, null, new mjd(), (String) this.e, (Bundle) this.b);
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

    public final fw7 l(Class cls) {
        return e(z29.a(cls));
    }

    @Override
    public final List m(long j) {
        wf3[] wf3VarArr;
        o9c o9cVar = (o9c) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        o9cVar.g(j, o9cVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        o9cVar.i(j, false, o9cVar.h, treeMap);
        o9cVar.h(j, (Map) this.d, hashMap, o9cVar.h, treeMap);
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
                r9c r9cVar = (r9c) hashMap.get(pair.first);
                r9cVar.getClass();
                arrayList2.add(new t53(null, null, null, decodeByteArray, r9cVar.c, 0, r9cVar.e, r9cVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, r9cVar.f, r9cVar.g, false, -16777216, r9cVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            r9c r9cVar2 = (r9c) hashMap.get(entry.getKey());
            r9cVar2.getClass();
            s53 s53Var = (s53) entry.getValue();
            CharSequence charSequence = s53Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (wf3 wf3Var : (wf3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wf3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(wf3Var), spannableStringBuilder.getSpanEnd(wf3Var), (CharSequence) "");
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
            float f = r9cVar2.c;
            int i10 = r9cVar2.d;
            s53Var.e = f;
            s53Var.f = i10;
            s53Var.g = r9cVar2.e;
            s53Var.h = r9cVar2.b;
            s53Var.l = r9cVar2.f;
            float f2 = r9cVar2.i;
            int i11 = r9cVar2.h;
            s53Var.k = f2;
            s53Var.j = i11;
            s53Var.p = r9cVar2.j;
            arrayList2.add(s53Var.a());
        }
        return arrayList2;
    }

    public final void n(uu2 uu2Var) {
        su suVar = (su) this.b;
        r25 r25Var = new r25(this, uu2Var);
        suVar.getClass();
        hze.e("getMapAsync() must be called on the main thread");
        ds2 ds2Var = (ds2) suVar.b;
        gq9 gq9Var = (gq9) ds2Var.a;
        if (gq9Var != null) {
            gq9Var.s(r25Var);
        } else {
            ((ArrayList) ds2Var.h).add(r25Var);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((yv9) this.f).d;
        aw9 aw9Var = (aw9) this.e;
        aw9 aw9Var2 = (aw9) this.c;
        aw9 aw9Var3 = (aw9) this.d;
        boolean isAttachedToWindow = ((n1a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = b10.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            aw9Var2.e(false, isAttachedToWindow);
            aw9Var3.e(false, isAttachedToWindow);
            aw9Var.e(true, isAttachedToWindow);
            hm.T3(aw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            aw9Var2.e(true, isAttachedToWindow);
            aw9Var3.e(false, isAttachedToWindow);
            aw9Var.e(false, isAttachedToWindow);
            hm.T3(aw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            aw9Var3.c(nd6.a0("UpToFileSize", null, 2131743446, hm.i0(j, true, false)), false, true);
            aw9Var2.e(false, isAttachedToWindow);
            aw9Var3.e(true, isAttachedToWindow);
            aw9Var.e(false, isAttachedToWindow);
            hm.T3(aw9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    @Override
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        oj4 oj4Var = (oj4) this.c;
        oj4Var.a();
        Context context = oj4Var.a;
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

    public final mib s(int i) {
        mib mibVar;
        HashMap hashMap = (HashMap) this.c;
        mib mibVar2 = (mib) hashMap.get(Integer.valueOf(i));
        if (mibVar2 != null) {
            return mibVar2;
        }
        final nz6 nz6Var = (nz6) this.e;
        nz6Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            mibVar = new mib() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    nz6 nz6Var2 = nz6Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return rd3.e((Class) obj, nz6Var2);
                                        case 1:
                                            return rd3.e((Class) obj, nz6Var2);
                                        case 2:
                                            return rd3.e((Class) obj, nz6Var2);
                                        default:
                                            return new sy8(nz6Var2, (lc3) ((hn2) obj).b);
                                    }
                                }
                            };
                        } else {
                            no5.i(mk9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        mibVar = new pd3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(r17.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(r17.class);
                    mibVar = new mib() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            nz6 nz6Var2 = nz6Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return rd3.e((Class) obj, nz6Var2);
                                case 1:
                                    return rd3.e((Class) obj, nz6Var2);
                                case 2:
                                    return rd3.e((Class) obj, nz6Var2);
                                default:
                                    return new sy8(nz6Var2, (lc3) ((hn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(r17.class);
                mibVar = new mib() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        nz6 nz6Var2 = nz6Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return rd3.e((Class) obj, nz6Var2);
                            case 1:
                                return rd3.e((Class) obj, nz6Var2);
                            case 2:
                                return rd3.e((Class) obj, nz6Var2);
                            default:
                                return new sy8(nz6Var2, (lc3) ((hn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(r17.class);
            mibVar = new mib() {
                @Override
                public final Object get() {
                    byte b = r3;
                    nz6 nz6Var2 = nz6Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return rd3.e((Class) obj, nz6Var2);
                        case 1:
                            return rd3.e((Class) obj, nz6Var2);
                        case 2:
                            return rd3.e((Class) obj, nz6Var2);
                        default:
                            return new sy8(nz6Var2, (lc3) ((hn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), mibVar);
        return mibVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn2.v(int, int, android.content.Intent):void");
    }

    public final void w() {
        su suVar = (su) this.b;
        ds2 ds2Var = (ds2) suVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            ds2Var.getClass();
            ds2Var.y(new dad(ds2Var, (byte) 0));
            if (((gq9) ds2Var.a) == null) {
                ds2.w(suVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        ds2 ds2Var = (ds2) ((su) this.b).b;
        gq9 gq9Var = (gq9) ds2Var.a;
        if (gq9Var != null) {
            try {
                k4f k4fVar = (k4f) gq9Var.c;
                k4fVar.V(k4fVar.R(), 5);
                return;
            } catch (RemoteException e) {
                w3d.k(e);
                return;
            }
        }
        while (!((LinkedList) ds2Var.b).isEmpty() && ((dad) ((LinkedList) ds2Var.b).getLast()).a() >= 1) {
            ((LinkedList) ds2Var.b).removeLast();
        }
    }

    public final void z() {
        ds2 ds2Var = (ds2) ((su) this.b).b;
        gq9 gq9Var = (gq9) ds2Var.a;
        if (gq9Var != null) {
            try {
                k4f k4fVar = (k4f) gq9Var.c;
                k4fVar.V(k4fVar.R(), 4);
                return;
            } catch (RemoteException e) {
                w3d.k(e);
                return;
            }
        }
        while (!((LinkedList) ds2Var.b).isEmpty() && ((dad) ((LinkedList) ds2Var.b).getLast()).a() >= 5) {
            ((LinkedList) ds2Var.b).removeLast();
        }
    }

    @Override
    public final void x() {
    }

    @Override
    public final void X(float f, int i) {
    }

    public hn2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public hn2(gee geeVar, red redVar, String str) {
        this.a = (byte) 24;
        this.b = geeVar;
        this.c = redVar;
        this.d = str;
        this.f = new u6e(this, (byte) 5);
    }

    public hn2(byte b) {
        this.a = b;
        switch (b) {
            case 8:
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

    public hn2(Context context) {
        this(context, new bo5(-1, 0, 0));
        this.a = (byte) 20;
    }

    public hn2(Context context, oj4 oj4Var, xj4 xj4Var, eq eqVar, xh7 xh7Var) {
        this.a = (byte) 6;
        this.b = new z15(context, tb4.t, xo.g, y15.c);
        this.c = oj4Var;
        this.d = xj4Var;
        this.e = eqVar;
        this.f = xh7Var;
    }

    public hn2(Context context, bo5 bo5Var) {
        this.a = (byte) 20;
        this.b = context;
        this.c = bo5Var;
        J();
    }

    public hn2(lr2 lr2Var, wr2 wr2Var) {
        this.a = (byte) 11;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<zf3> set = lr2Var.c;
        Set set2 = lr2Var.g;
        for (zf3 zf3Var : set) {
            byte b = zf3Var.c;
            byte b2 = zf3Var.b;
            boolean z = b == 0;
            z29 z29Var = zf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(z29Var);
                } else {
                    hashSet.add(z29Var);
                }
            } else if (b == 2) {
                hashSet3.add(z29Var);
            } else if (b2 == 2) {
                hashSet5.add(z29Var);
            } else {
                hashSet2.add(z29Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(z29.a(r09.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = wr2Var;
    }

    public hn2(o9c o9cVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 16;
        this.b = o9cVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        o9cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public hn2(Activity activity, WallpapersListActivity wallpapersListActivity, vyc vycVar) {
        this.a = (byte) 17;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = vycVar;
    }

    public hn2(byte b, boolean z) {
        this.a = b;
    }

    public hn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 18;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public hn2(aw1 aw1Var) {
        this.a = (byte) 3;
        this.f = aw1Var;
        r53 r53Var = r53.h;
        this.d = new fn0(0, this, r53Var, 320L, true);
        this.e = new fn0(1, this, r53Var, 320L, true);
    }

    public hn2(int i) {
        this.a = (byte) 19;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public hn2(yv9 yv9Var, n1a n1aVar, aw9 aw9Var, aw9 aw9Var2, aw9 aw9Var3) {
        this.a = (byte) 13;
        this.f = yv9Var;
        this.b = n1aVar;
        this.c = aw9Var;
        this.d = aw9Var2;
        this.e = aw9Var3;
    }

    public hn2(lc3 lc3Var, dmf dmfVar) {
        this.a = (byte) 4;
        this.b = lc3Var;
        this.f = dmfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
