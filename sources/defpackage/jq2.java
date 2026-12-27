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
public final class jq2 implements je9, zv5, ie9, bv2, uga, jyb {
    public static final r77 h = new r77((byte) 4);
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jq2(int[] iArr, int i, ie8[] ie8VarArr) {
        iq2 iq2Var;
        int i2;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = ie8VarArr;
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
                gr2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new ke8(Color.rgb(r((i10 >> 10) & 31, 5, 8), r((i10 >> 5) & 31, 5, 8), r(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new iq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (iq2Var = (iq2) priorityQueue.poll()) != null) {
            int i11 = iq2Var.b;
            int i12 = iq2Var.a;
            if ((i11 + 1) - i12 <= 1) {
                break;
            }
            jq2 jq2Var = iq2Var.j;
            if ((i11 + 1) - i12 > 1) {
                int i13 = iq2Var.e - iq2Var.d;
                int i14 = iq2Var.g - iq2Var.f;
                int i15 = iq2Var.i - iq2Var.h;
                if (i13 >= i14 && i13 >= i15) {
                    i2 = -3;
                } else if (i14 >= i13 && i14 >= i15) {
                    i2 = -2;
                } else {
                    i2 = -1;
                }
                int[] iArr4 = (int[]) jq2Var.b;
                int[] iArr5 = (int[]) jq2Var.c;
                q(i2, i12, i11, iArr4);
                Arrays.sort(iArr4, i12, iq2Var.b + 1);
                q(i2, i12, iq2Var.b, iArr4);
                int i16 = iq2Var.c / 2;
                int i17 = 0;
                int i18 = i12;
                while (true) {
                    int i19 = iq2Var.b;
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
                iq2 iq2Var2 = new iq2(jq2Var, i12 + 1, iq2Var.b);
                iq2Var.b = i12;
                iq2Var.a();
                priorityQueue.offer(iq2Var2);
                priorityQueue.offer(iq2Var);
            } else {
                dld.b("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            iq2 iq2Var3 = (iq2) it.next();
            jq2 jq2Var2 = iq2Var3.j;
            int[] iArr6 = (int[]) jq2Var2.b;
            int[] iArr7 = (int[]) jq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = iq2Var3.a; i24 <= iq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            ke8 ke8Var = new ke8(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!H(ke8Var.b())) {
                arrayList.add(ke8Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(jq2 jq2Var, qth qthVar) {
        fth L;
        byte b = qthVar.e;
        if (b == 2 && ((fth) jq2Var.e) != null) {
            jq2Var.M();
        }
        if (b == 2) {
            L = new fth((big) jq2Var.b, (String) jq2Var.d);
            jq2Var.e = L;
        } else {
            L = jq2Var.L();
            jq2Var.e = L;
        }
        g4h.h(L);
        qthVar.d = L.h;
        L.b.add(qthVar);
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

    public final synchronized void A(y6e y6eVar) {
        boolean z;
        boolean z2 = false;
        if (((AtomicInteger) this.e).getAndDecrement() > 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        hs a = ((y6e) this.f).a();
        if (!Objects.equals(y6eVar.b, ((y6e) this.d).b)) {
            String n = vt7.n(y6eVar.b);
            if (n == null || vt7.i(n)) {
                z2 = true;
            }
            i4h.h(z2, "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(y6eVar.c, ((y6e) this.d).c)) {
            a.t(y6eVar.c);
        }
        int i = y6eVar.a;
        y6e y6eVar2 = (y6e) this.d;
        if (i != y6eVar2.a) {
            a.a = i;
        }
        int i2 = y6eVar.d;
        if (i2 != y6eVar2.d) {
            a.b = i2;
        }
        y6e e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((y6e) this.d).equals((y6e) this.f)) {
            ((a1c) this.c).f(new e34(this, e, (byte) 15));
        }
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
            no8 no8Var = new no8(2, false, false, null);
            no8Var.I = false;
            no8Var.b0 = new qs8(this, (byte) 25);
            wallpapersListActivity.presentFragment(no8Var);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        ((Activity) this.c).startActivityForResult(intent, 11);
    }

    @Override
    public final List C(long j) {
        uk3[] uk3VarArr;
        xae xaeVar = (xae) this.b;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        xaeVar.g(j, xaeVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        xaeVar.i(j, false, xaeVar.h, treeMap);
        xaeVar.h(j, (Map) this.d, hashMap, xaeVar.h, treeMap);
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
                abe abeVar = (abe) hashMap.get(pair.first);
                abeVar.getClass();
                arrayList2.add(new f93(null, null, null, decodeByteArray, abeVar.c, 0, abeVar.e, abeVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, abeVar.f, abeVar.g, false, -16777216, abeVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            abe abeVar2 = (abe) hashMap.get(entry.getKey());
            abeVar2.getClass();
            e93 e93Var = (e93) entry.getValue();
            CharSequence charSequence = e93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (uk3 uk3Var : (uk3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uk3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(uk3Var), spannableStringBuilder.getSpanEnd(uk3Var), (CharSequence) "");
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
            float f = abeVar2.c;
            int i10 = abeVar2.d;
            e93Var.e = f;
            e93Var.f = i10;
            e93Var.g = abeVar2.e;
            e93Var.h = abeVar2.b;
            e93Var.l = abeVar2.f;
            float f2 = abeVar2.i;
            int i11 = abeVar2.h;
            e93Var.k = f2;
            e93Var.j = i11;
            e93Var.p = abeVar2.j;
            arrayList2.add(e93Var.a());
        }
        return arrayList2;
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
                    vih.a(sb.toString());
                } else {
                    int i3 = 20000;
                    if (str2.length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        vih.a(sb2.toString());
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
                    vih.a("Input Array of elements is too big, cutting off.");
                    objArr = Arrays.copyOf(objArr, 100);
                }
                bundle.putStringArray(str, (String[]) objArr);
                return;
            }
            return;
        }
        vih.a("String array is empty and is ignored by put method.");
    }

    public final Task E() {
        Task forException;
        int i;
        boolean n = n();
        if (n && ((lt7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new f68("Firebase-Messaging-Network-Io"));
            return ((gr4) ((hr4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final jq2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    jq2 jq2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            yq4 yq4Var = (yq4) jq2Var.c;
                            yq4Var.a();
                            nr4 nr4Var = yq4Var.c;
                            String str3 = nr4Var.a;
                            yq4Var.a();
                            hq9 hq9Var = new hq9(lt7.b(yq4Var), nr4Var.b, str3, str, str2);
                            aj4 aj4Var = (aj4) jq2Var.b;
                            knd b2 = lnd.b();
                            b2.c = new ig4[]{pwf.a};
                            b2.a = new x5b(aj4Var, hq9Var, (byte) 20);
                            b2.d = (char) 39001;
                            return aj4Var.e(0, b2.a()).continueWith(executorService, new hg3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            return ((gr4) ((hr4) jq2Var.d)).e().continueWithTask(executorService, new hg3(jq2Var, ((rc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) {
                public final jq2 b;

                {
                    this.b = this;
                }

                @Override
                public final Object then(Task task) {
                    byte b = r3;
                    ExecutorService executorService = newSingleThreadExecutor;
                    jq2 jq2Var = this.b;
                    switch (b) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            yq4 yq4Var = (yq4) jq2Var.c;
                            yq4Var.a();
                            nr4 nr4Var = yq4Var.c;
                            String str3 = nr4Var.a;
                            yq4Var.a();
                            hq9 hq9Var = new hq9(lt7.b(yq4Var), nr4Var.b, str3, str, str2);
                            aj4 aj4Var = (aj4) jq2Var.b;
                            knd b2 = lnd.b();
                            b2.c = new ig4[]{pwf.a};
                            b2.a = new x5b(aj4Var, hq9Var, (byte) 20);
                            b2.d = (char) 39001;
                            return aj4Var.e(0, b2.a()).continueWith(executorService, new hg3(str, (byte) 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            return ((gr4) ((hr4) jq2Var.d)).e().continueWithTask(executorService, new hg3(jq2Var, ((rc0) task.getResult()).a));
                    }
                }
            });
        }
        dr drVar = (dr) this.e;
        String b = lt7.b((yq4) drVar.a);
        Bundle bundle = new Bundle();
        try {
            drVar.k(b, bundle, n);
            p7a p7aVar = (p7a) drVar.c;
            dv3 dv3Var = dv3.d;
            ssh sshVar = p7aVar.c;
            if (sshVar.b() < 12000000) {
                if (sshVar.a() != 0) {
                    forException = p7aVar.d(bundle).continueWithTask(dv3Var, new l8b(p7aVar, bundle, (byte) 29));
                } else {
                    forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
                }
            } else {
                bsh t = bsh.t(p7aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new wmh(i, 1, bundle, (byte) 1)).continueWith(dv3Var, q7f.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc((byte) 1), new ar4(drVar));
    }

    public final void F() {
        qg3 qg3Var = (qg3) this.b;
        synchronized (qg3Var) {
            qg3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(yh9.a(cls));
    }

    public final boolean H(float[] fArr) {
        ie8[] ie8VarArr = (ie8[]) this.e;
        if (ie8VarArr != null && ie8VarArr.length > 0) {
            for (ie8 ie8Var : ie8VarArr) {
                ie8Var.getClass();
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
        uag uagVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            J();
        } else if (!uri.equals((Uri) this.d)) {
            J();
            this.d = uri;
            my5 my5Var = (my5) this.c;
            int i2 = my5Var.b;
            if (i2 != 0 && (i = my5Var.c) != 0) {
                uagVar = new uag(context, i2, i, this);
                this.e = uagVar;
            } else {
                uagVar = new uag(context, 0, 0, this);
                this.e = uagVar;
            }
            Uri uri2 = (Uri) this.d;
            g4h.h(uri2);
            uagVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
        }
    }

    public final void J() {
        uag uagVar = (uag) this.e;
        if (uagVar != null) {
            uagVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final fth L() {
        if (((fth) this.e) == null) {
            fth fthVar = new fth((big) this.b, (String) this.d);
            this.e = fthVar;
            fthVar.b(1);
        }
        return (fth) this.e;
    }

    public final void M() {
        int i;
        qfh qfhVar;
        int i2;
        int i3;
        long j;
        fth fthVar = (fth) this.e;
        if (fthVar != null) {
            Map map = fthVar.e;
            List<flh> list = fthVar.d;
            List<thf> list2 = fthVar.c;
            List<qth> list3 = fthVar.b;
            lg1 lg1Var = fthVar.j;
            if (lg1Var != null) {
                lg1Var.l = null;
                fthVar.j = null;
            }
            long j2 = fthVar.i;
            qfh m = sfh.m();
            m.c();
            sfh.t((sfh) m.b, j2);
            String str = fthVar.l;
            if (str != null) {
                m.c();
                sfh.y((sfh) m.b, str);
            }
            String str2 = fthVar.m;
            if (str2 != null) {
                m.c();
                sfh.u((sfh) m.b, str2);
            }
            zeh l = cfh.l();
            String str3 = fth.o;
            l.c();
            cfh.n((cfh) l.b, str3);
            String str4 = fthVar.g;
            l.c();
            cfh.m((cfh) l.b, str4);
            m.c();
            sfh.r((sfh) m.b, (cfh) l.a());
            i13 i13Var = fthVar.a;
            dgh l2 = fgh.l();
            Object zza = i13Var.zza();
            if (zza != null) {
                zhh l3 = aih.l();
                l3.c();
                aih.m((aih) l3.b, (String) zza);
                l2.c();
                fgh.m((fgh) l2.b, (aih) l3.a());
            }
            String str5 = fthVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    lr6 lr6Var = fth.n;
                    Log.w(lr6Var.a, lr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                fgh.n((fgh) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (qth qthVar : list3) {
                    qthVar.getClass();
                    zfh l4 = bgh.l();
                    byte b = qthVar.e;
                    l4.c();
                    bgh.p((bgh) l4.b, b);
                    l4.c();
                    bgh.m((bgh) l4.b, (int) (qthVar.b - qthVar.d));
                    Integer num = qthVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        bgh.n((bgh) l4.b, intValue);
                    }
                    Boolean bool = qthVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        bgh.o((bgh) l4.b, booleanValue);
                    }
                    arrayList.add((bgh) l4.a());
                }
                l2.c();
                fgh.o((fgh) l2.b, arrayList);
            }
            int i4 = 2;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (thf thfVar : list2) {
                    thfVar.getClass();
                    mgh l5 = ogh.l();
                    l5.c();
                    ogh.m((ogh) l5.b, (int) (thfVar.b - thfVar.c));
                    byte b2 = thfVar.a;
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
                    ogh.n((ogh) l5.b, i3);
                    arrayList2.add((ogh) l5.a());
                }
                i = 1;
                l2.c();
                fgh.q((fgh) l2.b, arrayList2);
            } else {
                i = 1;
            }
            if (!list.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (flh flhVar : list) {
                    String str6 = flhVar.a;
                    vfh l6 = xfh.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5);
                                int i6 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52);
                                int i62 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522);
                                int i622 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222);
                                int i6222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222);
                                int i62222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222);
                                int i622222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222);
                                int i6222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222222);
                                int i62222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222222);
                                int i622222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222222);
                                int i6222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222222222);
                                int i62222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222222222);
                                int i622222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222222222);
                                int i6222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222222222222);
                                int i62222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222222222222);
                                int i622222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222222222222);
                                int i6222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222222222222222);
                                int i62222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222222222222222);
                                int i622222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222222222222222);
                                int i6222222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i52222222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i52222222222222222222);
                                int i62222222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i62222222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i72222222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i72222222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i522222222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i522222222222222222222);
                                int i622222222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i622222222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i722222222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i722222222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                continue;
                                l6.c();
                                xfh.q((xfh) l6.b, i2);
                                int i5222222222222222222222 = (int) flhVar.b;
                                l6.c();
                                xfh.m((xfh) l6.b, i5222222222222222222222);
                                int i6222222222222222222222 = flhVar.c;
                                l6.c();
                                xfh.n((xfh) l6.b, i6222222222222222222222);
                                l6.c();
                                xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                                int i7222222222222222222222 = (int) (flhVar.e - flhVar.f);
                                l6.c();
                                xfh.p((xfh) l6.b, i7222222222222222222222);
                                arrayList3.add((xfh) l6.a());
                                m = m;
                                i4 = 2;
                            }
                            break;
                    }
                    i2 = i;
                    l6.c();
                    xfh.q((xfh) l6.b, i2);
                    int i52222222222222222222222 = (int) flhVar.b;
                    l6.c();
                    xfh.m((xfh) l6.b, i52222222222222222222222);
                    int i62222222222222222222222 = flhVar.c;
                    l6.c();
                    xfh.n((xfh) l6.b, i62222222222222222222222);
                    l6.c();
                    xfh.o((xfh) l6.b, (int) (flhVar.d - flhVar.f));
                    int i72222222222222222222222 = (int) (flhVar.e - flhVar.f);
                    l6.c();
                    xfh.p((xfh) l6.b, i72222222222222222222222);
                    arrayList3.add((xfh) l6.a());
                    m = m;
                    i4 = 2;
                }
                qfhVar = m;
                l2.c();
                fgh.p((fgh) l2.b, arrayList3);
            } else {
                qfhVar = m;
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (eif eifVar : map.values()) {
                    eifVar.getClass();
                    hgh l7 = jgh.l();
                    byte b3 = eifVar.e;
                    l7.c();
                    jgh.p((jgh) l7.b, b3);
                    int i8 = eifVar.d.get();
                    l7.c();
                    jgh.m((jgh) l7.b, i8);
                    int i9 = (int) (eifVar.a - eifVar.c);
                    l7.c();
                    jgh.n((jgh) l7.b, i9);
                    l7.c();
                    jgh.o((jgh) l7.b, (int) (eifVar.b - eifVar.c));
                    arrayList4.add((jgh) l7.a());
                }
                l2.c();
                fgh.r((fgh) l2.b, arrayList4);
            }
            qfhVar.c();
            sfh.q((sfh) qfhVar.b, (fgh) l2.a());
            fthVar.f.a((sfh) qfhVar.a(), 233);
            this.e = null;
        }
    }

    @Override
    public final int Q() {
        return ((long[]) this.c).length;
    }

    @Override
    public final Object a(Class cls) {
        if (((Set) this.b).contains(yh9.a(cls))) {
            Object a = ((bv2) this.f).a(cls);
            if (!cls.equals(rf9.class)) {
                return a;
            }
            rf9 rf9Var = (rf9) a;
            return new Object();
        }
        jv9.b(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Set b(yh9 yh9Var) {
        if (((Set) this.e).contains(yh9Var)) {
            return ((bv2) this.f).b(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override
    public final ke9 c(Class cls) {
        return f(yh9.a(cls));
    }

    @Override
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = ghe.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final ma8 e(yh9 yh9Var) {
        if (((Set) this.d).contains(yh9Var)) {
            return ((bv2) this.f).e(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override
    public final ke9 f(yh9 yh9Var) {
        if (((Set) this.c).contains(yh9Var)) {
            return ((bv2) this.f).f(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override
    public final Object g(yh9 yh9Var) {
        if (((Set) this.b).contains(yh9Var)) {
            return ((bv2) this.f).g(yh9Var);
        }
        jv9.b(yh9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 4:
                return new ei3((Executor) ((je9) this.b).mo11get(), (nt7) ((je9) this.c).mo11get(), (t63) ((sh8) this.d).mo11get(), (w9a) ((je9) this.e).mo11get(), (w9a) ((je9) this.f).mo11get());
            case 11:
                return new kr9((rvd) ((ie9) this.b).mo11get(), (hr4) ((zo4) this.c).b, (rt) ((ie9) this.d).mo11get(), (mr9) ((ie9) this.e).mo11get(), (nua) ((ie9) this.f).mo11get());
            default:
                return new msa((yq4) ((zo4) this.b).b, (hr4) ((zo4) this.c).b, (rta) ((ie9) this.d).mo11get(), (tb4) ((ie9) this.e).mo11get(), (c23) ((zo4) this.f).b);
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
        BigInteger bigInteger2 = s3f.b;
        BigInteger bigInteger3 = s3f.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) > 0 && modPow.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
            byte[] b = s3f.b(modPow);
            BigInteger bigInteger5 = new BigInteger(1, bArr);
            if (bigInteger5.compareTo(bigInteger4) > 0 && bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) < 0) {
                byte[] b2 = s3f.b(bigInteger5.modPow(bigInteger, bigInteger3));
                byte[] bArr3 = new byte[16];
                secureRandom.nextBytes(bArr3);
                byte[] d = s3f.d(b2, bArr2, bArr3);
                byte[] d2 = s3f.d(b2, bArr);
                this.f = d;
                String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    int i2 = i << 3;
                    arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
                }
                this.d = arrayList;
                mk4.b("wear-auth: built answer; session " + s3f.c(bArr2) + " emojis=" + ((ArrayList) this.d));
                byte[] bArr4 = new byte[288];
                System.arraycopy(bArr2, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 0, bArr4, 16, 16);
                System.arraycopy(b, 0, bArr4, 32, 256);
                return bArr4;
            }
            po6.j("peer pubkey out of range");
            return null;
        }
        dld.b("our pubkey invalid (extremely unlikely)");
        return null;
    }

    @Override
    public final int h0() {
        return 0;
    }

    public final dtf i() {
        String str;
        String str2;
        g4h.i((String) this.f, "setActionToken is required before calling build().");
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
        g4h.i((String) this.c, "setObject is required before calling build().");
        g4h.i((String) this.d, "setObject is required before calling build().");
        return new dtf("AssistAction", (String) this.c, (String) this.d, null, new lnf(), (String) this.e, (Bundle) this.b);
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

    public final ma8 k(Class cls) {
        return e(yh9.a(cls));
    }

    public final void l(gy2 gy2Var) {
        pga pgaVar = (pga) this.b;
        oc5 oc5Var = new oc5(this, gy2Var);
        pgaVar.getClass();
        g4h.e("getMapAsync() must be called on the main thread");
        iv2 iv2Var = (iv2) pgaVar.b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var != null) {
            sh8Var.O(oc5Var);
        } else {
            ((ArrayList) iv2Var.h).add(oc5Var);
        }
    }

    public final boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        yq4 yq4Var = (yq4) this.c;
        yq4Var.a();
        Context context = yq4Var.a;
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
    public final void o(boolean z, float f) {
        float B;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((zaa) this.f).d;
        bba bbaVar = (bba) this.e;
        bba bbaVar2 = (bba) this.c;
        bba bbaVar3 = (bba) this.d;
        boolean isAttachedToWindow = ((vga) this.b).isAttachedToWindow();
        if (f > 0.7f) {
            B = (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f;
        } else {
            B = w50.B(f, 0.7f, 1.0433331E8f, 524288.0f);
        }
        long j = B;
        if (f >= 1.0f) {
            bbaVar2.e(false, isAttachedToWindow);
            bbaVar3.e(false, isAttachedToWindow);
            bbaVar.e(true, isAttachedToWindow);
            an.Y3(bbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            bbaVar2.e(true, isAttachedToWindow);
            bbaVar3.e(false, isAttachedToWindow);
            bbaVar.e(false, isAttachedToWindow);
            an.Y3(bbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            bbaVar3.c(qo6.a0("UpToFileSize", null, 2131743272, an.j0(j, true, false)), false, true);
            bbaVar2.e(false, isAttachedToWindow);
            bbaVar3.e(true, isAttachedToWindow);
            bbaVar.e(false, isAttachedToWindow);
            an.Y3(bbaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.k0().c = j;
            saveToGallerySettingsActivity.l0();
        }
    }

    public final ozb p(int i) {
        ozb ozbVar;
        HashMap hashMap = (HashMap) this.c;
        ozb ozbVar2 = (ozb) hashMap.get(Integer.valueOf(i));
        if (ozbVar2 != null) {
            return ozbVar2;
        }
        final sa7 sa7Var = (sa7) this.e;
        sa7Var.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ozbVar = new ozb() {
                                @Override
                                public final Object get() {
                                    byte b = r3;
                                    sa7 sa7Var2 = sa7Var;
                                    Object obj = this;
                                    switch (b) {
                                        case 0:
                                            return vh3.e((Class) obj, sa7Var2);
                                        case 1:
                                            return vh3.e((Class) obj, sa7Var2);
                                        case 2:
                                            return vh3.e((Class) obj, sa7Var2);
                                        default:
                                            return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                                    }
                                }
                            };
                        } else {
                            po6.j(ayb.i(i, "Unrecognized contentType: "));
                            return null;
                        }
                    } else {
                        ozbVar = new th3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(wc7.class), (byte) 0);
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(wc7.class);
                    ozbVar = new ozb() {
                        @Override
                        public final Object get() {
                            byte b = r3;
                            sa7 sa7Var2 = sa7Var;
                            Object obj = asSubclass;
                            switch (b) {
                                case 0:
                                    return vh3.e((Class) obj, sa7Var2);
                                case 1:
                                    return vh3.e((Class) obj, sa7Var2);
                                case 2:
                                    return vh3.e((Class) obj, sa7Var2);
                                default:
                                    return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(wc7.class);
                ozbVar = new ozb() {
                    @Override
                    public final Object get() {
                        byte b = r3;
                        sa7 sa7Var2 = sa7Var;
                        Object obj = asSubclass2;
                        switch (b) {
                            case 0:
                                return vh3.e((Class) obj, sa7Var2);
                            case 1:
                                return vh3.e((Class) obj, sa7Var2);
                            case 2:
                                return vh3.e((Class) obj, sa7Var2);
                            default:
                                return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(wc7.class);
            ozbVar = new ozb() {
                @Override
                public final Object get() {
                    byte b = r3;
                    sa7 sa7Var2 = sa7Var;
                    Object obj = asSubclass3;
                    switch (b) {
                        case 0:
                            return vh3.e((Class) obj, sa7Var2);
                        case 1:
                            return vh3.e((Class) obj, sa7Var2);
                        case 2:
                            return vh3.e((Class) obj, sa7Var2);
                        default:
                            return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), ozbVar);
        return ozbVar;
    }

    public final void s(int r9, int r10, android.content.Intent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq2.s(int, int, android.content.Intent):void");
    }

    public final void t() {
        pga pgaVar = (pga) this.b;
        iv2 iv2Var = (iv2) pgaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            iv2Var.getClass();
            iv2Var.v(new def(iv2Var, (byte) 0));
            if (((sh8) iv2Var.a) == null) {
                iv2.t(pgaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    public final void v() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var != null) {
            try {
                e8h e8hVar = (e8h) sh8Var.c;
                e8hVar.V(e8hVar.R(), 5);
                return;
            } catch (RemoteException e) {
                yaf.j(e);
                return;
            }
        }
        while (!((LinkedList) iv2Var.b).isEmpty() && ((def) ((LinkedList) iv2Var.b).getLast()).a() >= 1) {
            ((LinkedList) iv2Var.b).removeLast();
        }
    }

    public final void w() {
        if (((rj3) this.f).x) {
            ((Executor) this.b).execute(new bg3((ike) this.c, (byte) 4));
            je3.c();
            return;
        }
        ((fke) this.d).f(new kj3((rj3) this.f, (byte) 3), true);
    }

    public final void y() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var != null) {
            try {
                e8h e8hVar = (e8h) sh8Var.c;
                e8hVar.V(e8hVar.R(), 4);
                return;
            } catch (RemoteException e) {
                yaf.j(e);
                return;
            }
        }
        while (!((LinkedList) iv2Var.b).isEmpty() && ((def) ((LinkedList) iv2Var.b).getLast()).a() >= 5) {
            ((LinkedList) iv2Var.b).removeLast();
        }
    }

    public final void z() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        iv2Var.getClass();
        iv2Var.v(new def(iv2Var, (byte) 1));
    }

    @Override
    public final void x() {
    }

    public jq2(byte b, boolean z) {
        this.a = b;
    }

    public jq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public jq2(big bigVar, rif rifVar, String str) {
        this.a = (byte) 25;
        this.b = bigVar;
        this.c = rifVar;
        this.d = str;
        this.f = new tee(this, (byte) 16);
    }

    public jq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = cw3.p;
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    public jq2(Context context) {
        this(context, new my5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public jq2(Context context, yq4 yq4Var, hr4 hr4Var, dr drVar, lt7 lt7Var) {
        this.a = (byte) 7;
        this.b = new vb5(context, aj4.t, wp.g, ub5.c);
        this.c = yq4Var;
        this.d = hr4Var;
        this.e = drVar;
        this.f = lt7Var;
    }

    public jq2(Context context, my5 my5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = my5Var;
        J();
    }

    public jq2(qu2 qu2Var, bv2 bv2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<xk3> set = qu2Var.c;
        Set set2 = qu2Var.g;
        for (xk3 xk3Var : set) {
            byte b = xk3Var.c;
            byte b2 = xk3Var.b;
            boolean z = b == 0;
            yh9 yh9Var = xk3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(yh9Var);
                } else {
                    hashSet.add(yh9Var);
                }
            } else if (b == 2) {
                hashSet3.add(yh9Var);
            } else if (b2 == 2) {
                hashSet5.add(yh9Var);
            } else {
                hashSet2.add(yh9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(yh9.a(rf9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = bv2Var;
    }

    public jq2(xae xaeVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = xaeVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        xaeVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public jq2(vv2 vv2Var, el6 el6Var, a1c a1cVar, y6e y6eVar) {
        this.a = (byte) 6;
        this.b = el6Var;
        this.c = a1cVar;
        this.d = y6eVar;
        this.f = y6eVar;
        this.e = new AtomicInteger();
    }

    public jq2(Activity activity, WallpapersListActivity wallpapersListActivity, z2f z2fVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = z2fVar;
    }

    public jq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public jq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public jq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public jq2(qg3 qg3Var, ceh cehVar) {
        this.a = (byte) 3;
        this.b = qg3Var;
        this.f = cehVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
