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
public final class ko2 implements w79, uq5, v79, zs2, p9a, vqb {
    public static final y17 h = new y17((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ko2(int[] iArr, int i, b88[] b88VarArr) {
        jo2 jo2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = b88VarArr;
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
                fp2.j(rgb, fArr);
                if (G(fArr)) {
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
                ((ArrayList) this.d).add(new d88(Color.rgb(u((i10 >> 10) & 31, 5, 8), u((i10 >> 5) & 31, 5, 8), u(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new jo2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (jo2Var = (jo2) priorityQueue.poll()) != null) {
            int i11 = jo2Var.b;
            int i12 = jo2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            ko2 ko2Var = jo2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = jo2Var.e - jo2Var.d;
                int i14 = jo2Var.g - jo2Var.f;
                int i15 = jo2Var.i - jo2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) ko2Var.b;
                int[] iArr5 = (int[]) ko2Var.c;
                t(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, jo2Var.b + 1);
                t(i2, i12, jo2Var.b, iArr4);
                int i16 = jo2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = jo2Var.b;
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
                jo2 jo2Var2 = new jo2(ko2Var, i12 + 1, jo2Var.b);
                jo2Var.b = i12;
                jo2Var.a();
                priorityQueue.offer(jo2Var2);
                priorityQueue.offer(jo2Var);
            } else {
                cub.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            jo2 jo2Var3 = (jo2) it.next();
            ko2 ko2Var2 = jo2Var3.j;
            int[] iArr6 = (int[]) ko2Var2.b;
            int[] iArr7 = (int[]) ko2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = jo2Var3.a; i24 <= jo2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            d88 d88Var = new d88(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!G(d88Var.b())) {
                arrayList.add(d88Var);
            }
        }
        this.d = arrayList;
    }

    public static void J(ko2 ko2Var, z0g z0gVar) {
        o0g K;
        byte b = z0gVar.e;
        if (b == 2 && ((o0g) ko2Var.e) != null) {
            ko2Var.L();
        }
        if (b == 2) {
            K = new o0g((jpe) ko2Var.b, (String) ko2Var.d);
            ko2Var.e = K;
        } else {
            K = ko2Var.K();
            ko2Var.e = K;
        }
        raf.h(K);
        z0gVar.d = K.h;
        K.b.add(z0gVar);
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
            ei8 ei8Var = new ei8(2, false, false, null);
            ei8Var.F = false;
            ei8Var.Y = new wh8(this, (byte) 29);
            wallpapersListActivity.presentFragment(ei8Var);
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
                    gpf.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        gpf.a(sb2.toString());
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
                    gpf.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        gpf.a("String array is empty and is ignored by put method.");
    }

    public final Task D() {
        Task forException;
        int i;
        boolean r = r();
        if (r && ((on7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new xz7("Firebase-Messaging-Network-Io"));
            return ((km4) ((lm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final ko2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ko2 ko2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dm4 dm4Var = (dm4) ko2Var.c;
                            dm4Var.a();
                            sm4 sm4Var = dm4Var.c;
                            String str3 = sm4Var.a;
                            dm4Var.a();
                            uj9 uj9Var = new uj9(on7.b(dm4Var), sm4Var.b, str3, str, str2);
                            ne4 ne4Var = (ne4) ko2Var.b;
                            kwb b2 = lwb.b();
                            b2.c = new vb4[]{f3e.a};
                            b2.a = new awb(ne4Var, uj9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return ne4Var.e(0, b2.a()).continueWith(executorService, new vd4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            return ((km4) ((lm4) ko2Var.d)).e().continueWithTask(executorService, new vd4(ko2Var, ((ib0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final ko2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ko2 ko2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dm4 dm4Var = (dm4) ko2Var.c;
                            dm4Var.a();
                            sm4 sm4Var = dm4Var.c;
                            String str3 = sm4Var.a;
                            dm4Var.a();
                            uj9 uj9Var = new uj9(on7.b(dm4Var), sm4Var.b, str3, str, str2);
                            ne4 ne4Var = (ne4) ko2Var.b;
                            kwb b2 = lwb.b();
                            b2.c = new vb4[]{f3e.a};
                            b2.a = new awb(ne4Var, uj9Var, false, (byte) 16);
                            b2.d = (char) 39001;
                            return ne4Var.e(0, b2.a()).continueWith(executorService, new vd4(str, (byte) 1));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            return ((km4) ((lm4) ko2Var.d)).e().continueWithTask(executorService, new vd4(ko2Var, ((ib0) task.getResult()).a));
                    }
                }
            });
        }
        eq eqVar = (eq) this.e;
        String b = on7.b((dm4) eqVar.a);
        Bundle bundle = new Bundle();
        try {
            eqVar.k(b, bundle, r);
            p0a p0aVar = (p0a) eqVar.c;
            qr3 qr3Var = qr3.d;
            b0g b0gVar = p0aVar.c;
            if (b0gVar.b() < 12000000) {
                if (b0gVar.a() != 0) {
                    forException = p0aVar.d(bundle).continueWithTask(qr3Var, new zob(p0aVar, bundle, false, (byte) 26));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                kzf t = kzf.t(p0aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new guf(i, 1, bundle, (byte) 1)).continueWith(qr3Var, kpd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc((byte) 1), new nm4(eqVar));
    }

    public final void E() {
        td3 td3Var = (td3) this.b;
        synchronized (td3Var) {
            td3Var.d = true;
        }
    }

    public final Set F(Class cls) {
        return c(kb9.a(cls));
    }

    public final boolean G(float[] fArr) {
        b88[] b88VarArr = (b88[]) this.e;
        if (b88VarArr != null && b88VarArr.length > 0) {
            for (b88 b88Var : b88VarArr) {
                b88Var.getClass();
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

    public final void H(Uri uri) {
        cie cieVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            I();
        } else if (!uri.equals((Uri) this.d)) {
            I();
            this.d = uri;
            et5 et5Var = (et5) this.c;
            int i2 = et5Var.b;
            if (i2 != 0 && (i = et5Var.c) != 0) {
                cieVar = new cie(context, i2, i, this);
                this.e = cieVar;
            } else {
                cieVar = new cie(context, 0, 0, this);
                this.e = cieVar;
            }
            Uri uri2 = (Uri) this.d;
            raf.h(uri2);
            cieVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void I() {
        cie cieVar = (cie) this.e;
        if (cieVar != null) {
            cieVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final o0g K() {
        if (((o0g) this.e) == null) {
            o0g o0gVar = new o0g((jpe) this.b, (String) this.d);
            this.e = o0gVar;
            o0gVar.b(1);
        }
        return (o0g) this.e;
    }

    public final void L() {
        int i;
        zmf zmfVar;
        int i2;
        int i3;
        long j;
        o0g o0gVar = (o0g) this.e;
        if (o0gVar != null) {
            Map map = o0gVar.e;
            List<osf> list = o0gVar.d;
            List<tod> list2 = o0gVar.c;
            List<z0g> list3 = o0gVar.b;
            we1 we1Var = o0gVar.j;
            if (we1Var != null) {
                we1Var.l = null;
                o0gVar.j = null;
            }
            long j2 = o0gVar.i;
            zmf m = bnf.m();
            m.c();
            bnf.t((bnf) m.b, j2);
            String str = o0gVar.l;
            if (str != null) {
                m.c();
                bnf.y((bnf) m.b, str);
            }
            String str2 = o0gVar.m;
            if (str2 != null) {
                m.c();
                bnf.u((bnf) m.b, str2);
            }
            imf l = lmf.l();
            String str3 = o0g.o;
            l.c();
            lmf.n((lmf) l.b, str3);
            String str4 = o0gVar.g;
            l.c();
            lmf.m((lmf) l.b, str4);
            m.c();
            bnf.r((bnf) m.b, (lmf) l.a());
            gz2 gz2Var = o0gVar.a;
            lnf l2 = nnf.l();
            Object zza = gz2Var.zza();
            if (zza != null) {
                hpf l3 = jpf.l();
                l3.c();
                jpf.m((jpf) l3.b, (String) zza);
                l2.c();
                nnf.m((nnf) l2.b, (jpf) l3.a());
            }
            String str5 = o0gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ql6 ql6Var = o0g.n;
                    Log.w(ql6Var.a, ql6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                nnf.n((nnf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (z0g z0gVar : list3) {
                    z0gVar.getClass();
                    hnf l4 = jnf.l();
                    byte b = z0gVar.e;
                    l4.c();
                    jnf.p((jnf) l4.b, b);
                    l4.c();
                    jnf.m((jnf) l4.b, (int) (z0gVar.b - z0gVar.d));
                    Integer num = z0gVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        jnf.n((jnf) l4.b, intValue);
                    }
                    Boolean bool = z0gVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        jnf.o((jnf) l4.b, booleanValue);
                    }
                    arrayList.add((jnf) l4.a());
                }
                l2.c();
                nnf.o((nnf) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (tod todVar : list2) {
                    todVar.getClass();
                    unf l5 = wnf.l();
                    l5.c();
                    wnf.m((wnf) l5.b, (int) (todVar.b - todVar.c));
                    byte b2 = todVar.a;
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
                    wnf.n((wnf) l5.b, i3);
                    arrayList2.add((wnf) l5.a());
                }
                i = 1;
                l2.c();
                nnf.q((nnf) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (osf osfVar : list) {
                    String str6 = osfVar.a;
                    enf l6 = fnf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5);
                                int i6 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52);
                                int i62 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522);
                                int i622 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222);
                                int i6222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222);
                                int i62222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222);
                                int i622222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222);
                                int i6222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222222);
                                int i62222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222222);
                                int i622222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222222);
                                int i6222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222222222);
                                int i62222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222222222);
                                int i622222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222222222);
                                int i6222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222222222222);
                                int i62222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222222222222);
                                int i622222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222222222222);
                                int i6222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222222222222222);
                                int i62222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222222222222222);
                                int i622222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222222222222222);
                                int i6222222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i52222222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i52222222222222222222);
                                int i62222222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i62222222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i72222222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i72222222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i522222222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i522222222222222222222);
                                int i622222222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i622222222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i722222222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i722222222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                fnf.q((fnf) l6.b, i2);
                                int i5222222222222222222222 = (int) osfVar.b;
                                l6.c();
                                fnf.m((fnf) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = osfVar.c;
                                l6.c();
                                fnf.n((fnf) l6.b, i6222222222222222222222);
                                l6.c();
                                fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                                int i7222222222222222222222 = (int) (osfVar.e - osfVar.f);
                                l6.c();
                                fnf.p((fnf) l6.b, i7222222222222222222222);
                                arrayList3.add((fnf) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    fnf.q((fnf) l6.b, i2);
                    int i52222222222222222222222 = (int) osfVar.b;
                    l6.c();
                    fnf.m((fnf) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = osfVar.c;
                    l6.c();
                    fnf.n((fnf) l6.b, i62222222222222222222222);
                    l6.c();
                    fnf.o((fnf) l6.b, (int) (osfVar.d - osfVar.f));
                    int i72222222222222222222222 = (int) (osfVar.e - osfVar.f);
                    l6.c();
                    fnf.p((fnf) l6.b, i72222222222222222222222);
                    arrayList3.add((fnf) l6.a());
                    m = m;
                    i4 = 2;
                }
                zmfVar = m;
                l2.c();
                nnf.p((nnf) l2.b, arrayList3);
            } else {
                zmfVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (fpd fpdVar : map.values()) {
                    fpdVar.getClass();
                    pnf l7 = rnf.l();
                    byte b3 = fpdVar.e;
                    l7.c();
                    rnf.p((rnf) l7.b, b3);
                    int i8 = fpdVar.d.get();
                    l7.c();
                    rnf.m((rnf) l7.b, i8);
                    int i9 = (int) (fpdVar.a - fpdVar.c);
                    l7.c();
                    rnf.n((rnf) l7.b, i9);
                    l7.c();
                    rnf.o((rnf) l7.b, (int) (fpdVar.b - fpdVar.c));
                    arrayList4.add((rnf) l7.a());
                }
                l2.c();
                nnf.r((nnf) l2.b, arrayList4);
            }
            zmfVar.c();
            bnf.q((bnf) zmfVar.b, (nnf) l2.a());
            o0gVar.f.a((bnf) zmfVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = spc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object b(Class cls) {
        if (((Set) this.b).contains(kb9.a(cls))) {
            Object b = ((zs2) this.f).b(cls);
            if (!cls.equals(e99.class)) {
                return b;
            }
            e99 e99Var = (e99) b;
            return new Object();
        }
        ze8.j(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set c(kb9 kb9Var) {
        if (((Set) this.e).contains(kb9Var)) {
            return ((zs2) this.f).c(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final x79 d(Class cls) {
        return i(kb9.a(cls));
    }

    @Override
    public final long e(int i) {
        return ((long[]) this.c)[i];
    }

    @Override
    public final List f(long j) {
        fh3[] fh3VarArr;
        njc njcVar = (njc) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        njcVar.g(j, njcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        njcVar.i(j, false, njcVar.h, treeMap);
        njcVar.h(j, (Map) this.d, hashMap, njcVar.h, treeMap);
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
                qjc qjcVar = (qjc) hashMap.get(pair.first);
                qjcVar.getClass();
                arrayList2.add(new c73(null, null, null, decodeByteArray, qjcVar.c, 0, qjcVar.e, qjcVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, qjcVar.f, qjcVar.g, false, -16777216, qjcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            qjc qjcVar2 = (qjc) hashMap.get(entry.getKey());
            qjcVar2.getClass();
            b73 b73Var = (b73) entry.getValue();
            CharSequence charSequence = b73Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (fh3 fh3Var : (fh3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fh3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(fh3Var), spannableStringBuilder.getSpanEnd(fh3Var), (CharSequence) "");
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
            float f = qjcVar2.c;
            int i10 = qjcVar2.d;
            b73Var.e = f;
            b73Var.f = i10;
            b73Var.g = qjcVar2.e;
            b73Var.h = qjcVar2.b;
            b73Var.l = qjcVar2.f;
            float f2 = qjcVar2.i;
            int i11 = qjcVar2.h;
            b73Var.k = f2;
            b73Var.j = i11;
            b73Var.p = qjcVar2.j;
            arrayList2.add(b73Var.a());
        }
        return arrayList2;
    }

    @Override
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 3:
                return new jf3((Executor) ((w79) this.b).mo8get(), (qn7) ((w79) this.c).mo8get(), (ue3) ((on9) this.d).mo8get(), (w2a) ((w79) this.e).mo8get(), (w2a) ((w79) this.f).mo8get());
            case 8:
                return new xk9((q4c) ((v79) this.b).mo8get(), (lm4) ((kx5) this.c).a, (rs) ((v79) this.d).mo8get(), (zk9) ((v79) this.e).mo8get(), (fna) ((v79) this.f).mo8get());
            default:
                return new cla((dm4) ((kx5) this.b).a, (lm4) ((kx5) this.c).a, (hma) ((v79) this.d).mo8get(), (u74) ((v79) this.e).mo8get(), (a03) ((kx5) this.f).a);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final d48 h(kb9 kb9Var) {
        if (((Set) this.d).contains(kb9Var)) {
            return ((zs2) this.f).h(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final x79 i(kb9 kb9Var) {
        if (((Set) this.c).contains(kb9Var)) {
            return ((zs2) this.f).i(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object j(kb9 kb9Var) {
        if (((Set) this.b).contains(kb9Var)) {
            return ((zs2) this.f).j(kb9Var);
        }
        ze8.j(kb9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = xad.b;
        BigInteger bigInteger3 = xad.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = xad.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = xad.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = xad.d(b2, bArr2, bArr3);
                byte[] d2 = xad.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                zf4.b("wear-auth: built answer; session " + xad.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            vi6.i("peer pubkey out of range");
            return null;
        }
        cub.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final void l(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((y3a) this.f).d;
        a4a a4aVar = (a4a) this.e;
        a4a a4aVar2 = (a4a) this.c;
        a4a a4aVar3 = (a4a) this.d;
        boolean isAttachedToWindow = ((q9a) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = o40.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            a4aVar2.e(false, isAttachedToWindow);
            a4aVar3.e(false, isAttachedToWindow);
            a4aVar.e(true, isAttachedToWindow);
            bm.X3(a4aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            a4aVar2.e(true, isAttachedToWindow);
            a4aVar3.e(false, isAttachedToWindow);
            a4aVar.e(false, isAttachedToWindow);
            bm.X3(a4aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            a4aVar3.c(wi6.a0("UpToFileSize", null, 2131743300, bm.j0(j, true, false)), false, true);
            a4aVar2.e(false, isAttachedToWindow);
            a4aVar3.e(true, isAttachedToWindow);
            a4aVar.e(false, isAttachedToWindow);
            bm.X3(a4aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = j;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final l0e m() {
        String str;
        String str2;
        raf.i((String) this.f, "setActionToken is required before calling build().");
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
        raf.i((String) this.c, "setObject is required before calling build().");
        raf.i((String) this.d, "setObject is required before calling build().");
        return new l0e("AssistAction", (String) this.c, (String) this.d, null, new qud(), (String) this.e, (Bundle) this.b);
    }

    @Override
    public final int m0() {
        return 0;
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

    public final d48 o(Class cls) {
        return h(kb9.a(cls));
    }

    public final void p(dw2 dw2Var) {
        k9a k9aVar = (k9a) this.b;
        f75 f75Var = new f75(this, dw2Var);
        k9aVar.getClass();
        raf.e("getMapAsync() must be called on the main thread");
        gt2 gt2Var = (gt2) k9aVar.b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var != null) {
            on9Var.C(f75Var);
        } else {
            ((ArrayList) gt2Var.h).add(f75Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        dm4 dm4Var = (dm4) this.c;
        dm4Var.a();
        Context context = dm4Var.a;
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

    public final zrb s(int i) {
        zrb zrbVar;
        HashMap hashMap = (HashMap) this.c;
        zrb zrbVar2 = (zrb) hashMap.get(Integer.valueOf(i));
        if (zrbVar2 != null) {
            return zrbVar2;
        }
        final vj2 vj2Var = (vj2) this.e;
        vj2Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            zrbVar = new zrb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    vj2 vj2Var2 = vj2Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return bf3.e((Class) obj, vj2Var2);
                                        case 1:
                                            return bf3.e((Class) obj, vj2Var2);
                                        case 2:
                                            return bf3.e((Class) obj, vj2Var2);
                                        default:
                                            return new f79(vj2Var2, (td3) ((ko2) obj).b);
                                    }
                                }
                            };
                        } else {
                            vi6.i(nu9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        zrbVar = new ze3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(e77.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(e77.class);
                    zrbVar = new zrb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            vj2 vj2Var2 = vj2Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return bf3.e((Class) obj, vj2Var2);
                                case 1:
                                    return bf3.e((Class) obj, vj2Var2);
                                case 2:
                                    return bf3.e((Class) obj, vj2Var2);
                                default:
                                    return new f79(vj2Var2, (td3) ((ko2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(e77.class);
                zrbVar = new zrb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        vj2 vj2Var2 = vj2Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return bf3.e((Class) obj, vj2Var2);
                            case 1:
                                return bf3.e((Class) obj, vj2Var2);
                            case 2:
                                return bf3.e((Class) obj, vj2Var2);
                            default:
                                return new f79(vj2Var2, (td3) ((ko2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(e77.class);
            zrbVar = new zrb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    vj2 vj2Var2 = vj2Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return bf3.e((Class) obj, vj2Var2);
                        case 1:
                            return bf3.e((Class) obj, vj2Var2);
                        case 2:
                            return bf3.e((Class) obj, vj2Var2);
                        default:
                            return new f79(vj2Var2, (td3) ((ko2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), zrbVar);
        return zrbVar;
    }

    public final void v(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko2.v(int, int, android.content.Intent):void");
    }

    public final void w() {
        k9a k9aVar = (k9a) this.b;
        gt2 gt2Var = (gt2) k9aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            gt2Var.getClass();
            gt2Var.w(new hld(gt2Var, (byte) 0));
            if (((on9) gt2Var.a) == null) {
                gt2.v(k9aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void x() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var != null) {
            try {
                mff mffVar = (mff) on9Var.c;
                mffVar.V(mffVar.R(), 5);
                return;
            } catch (RemoteException e) {
                hed.g(e);
                return;
            }
        }
        while (!((LinkedList) gt2Var.b).isEmpty() && ((hld) ((LinkedList) gt2Var.b).getLast()).a() >= 1) {
            ((LinkedList) gt2Var.b).removeLast();
        }
    }

    public final void y() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var != null) {
            try {
                mff mffVar = (mff) on9Var.c;
                mffVar.V(mffVar.R(), 4);
                return;
            } catch (RemoteException e) {
                hed.g(e);
                return;
            }
        }
        while (!((LinkedList) gt2Var.b).isEmpty() && ((hld) ((LinkedList) gt2Var.b).getLast()).a() >= 5) {
            ((LinkedList) gt2Var.b).removeLast();
        }
    }

    public final void z() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        gt2Var.getClass();
        gt2Var.w(new hld(gt2Var, (byte) 1));
    }

    @Override
    public final void A() {
    }

    public ko2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ko2(jpe jpeVar, upd updVar, String str) {
        this.a = (byte) 22;
        this.b = jpeVar;
        this.c = updVar;
        this.d = str;
        this.f = new rdd(this, (byte) 14);
    }

    public ko2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = ps3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public ko2(Context context) {
        this(context, new et5(-1, 0, 0));
        this.a = (byte) 18;
    }

    public ko2(Context context, dm4 dm4Var, lm4 lm4Var, eq eqVar, on7 on7Var) {
        this.a = (byte) 4;
        this.b = new n65(context, ne4.t, xo.g, m65.c);
        this.c = dm4Var;
        this.d = lm4Var;
        this.e = eqVar;
        this.f = on7Var;
    }

    public ko2(Context context, et5 et5Var) {
        this.a = (byte) 18;
        this.b = context;
        this.c = et5Var;
        I();
    }

    public ko2(os2 os2Var, zs2 zs2Var) {
        this.a = (byte) 9;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ih3> set = os2Var.c;
        Set set2 = os2Var.g;
        for (ih3 ih3Var : set) {
            byte b = ih3Var.c;
            byte b2 = ih3Var.b;
            boolean z = b == 0;
            kb9 kb9Var = ih3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(kb9Var);
                } else {
                    hashSet.add(kb9Var);
                }
            } else if (b == 2) {
                hashSet3.add(kb9Var);
            } else if (b2 == 2) {
                hashSet5.add(kb9Var);
            } else {
                hashSet2.add(kb9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(kb9.a(e99.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = zs2Var;
    }

    public ko2(njc njcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 14;
        this.b = njcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        njcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ko2(Activity activity, WallpapersListActivity wallpapersListActivity, cad cadVar) {
        this.a = (byte) 15;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = cadVar;
    }

    public ko2(byte b, boolean z) {
        this.a = b;
    }

    public ko2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 16;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public ko2(int i) {
        this.a = (byte) 17;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ko2(y3a y3aVar, q9a q9aVar, a4a a4aVar, a4a a4aVar2, a4a a4aVar3) {
        this.a = (byte) 11;
        this.f = y3aVar;
        this.b = q9aVar;
        this.c = a4aVar;
        this.d = a4aVar2;
        this.e = a4aVar3;
    }

    public ko2(td3 td3Var, gxf gxfVar) {
        this.a = (byte) 2;
        this.b = td3Var;
        this.f = gxfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
