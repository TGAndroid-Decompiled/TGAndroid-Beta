package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.StringReader;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.ui.ActionBar.e;
public final class oo3 implements d29, ILocationServiceProvider, du5, pv4, pg7, w3a, klc, vc8, ug9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public oo3(qk4 qk4Var, yjc yjcVar, lk7 lk7Var) {
        vk7 vk7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = qk4Var;
        this.d = new ArrayList();
        lk7 lk7Var2 = lk7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            vk7Var = vk7.ECI;
            if (lk7Var2 == null) {
                break;
            }
            int i4 = lk7Var2.c;
            int i5 = b2 + lk7Var2.d;
            lk7 lk7Var3 = lk7Var2.e;
            int i6 = i3;
            vk7 vk7Var2 = lk7Var2.a;
            if ((vk7Var2 == vk7.BYTE && lk7Var3 == null && i4 != 0) || (lk7Var3 != null && i4 != lk7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (lk7Var3 != null && lk7Var3.a == vk7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var2, lk7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var, lk7Var2.b, lk7Var2.c, 0));
            }
            i3 = i;
            lk7Var2 = lk7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = qk4Var.a;
        u64 u64Var = (u64) qk4Var.d;
        if (z2) {
            mk7 mk7Var = (mk7) ((ArrayList) this.d).get(0);
            if (mk7Var != null && mk7Var.a != vk7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((mk7) ((ArrayList) this.d).get(0)).a == vk7Var ? 1 : 0, new mk7(this, vk7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = yjcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = op8.F(i2);
        if (F != 0) {
            if (F != 1) {
                i = 27;
                i9 = 40;
            } else {
                i = 10;
            }
        } else {
            i9 = 9;
        }
        int x = x(yjcVar);
        while (i8 < i9 && !o54.d(x, yjc.c(i8), u64Var)) {
            i8++;
        }
        while (i8 > i && o54.d(x, yjc.c(i8 - 1), u64Var)) {
            i8--;
        }
        this.b = yjc.c(i8);
    }

    public static StringBuilder D(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            oo3 oo3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            oo3Var = new oo3((byte) 20, z2);
                            oo3Var.d = new ArrayList();
                            oo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && oo3Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        if (indexOf >= 0) {
                            strArr = new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()};
                        } else {
                            strArr = new String[]{readLine.trim()};
                        }
                        if (strArr.length >= 2 && oo3Var != null) {
                            if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                                String[] split = strArr[z2 ? 1 : 0].split(";");
                                int length = split.length;
                                int i = z2 ? 1 : 0;
                                String str3 = null;
                                String str4 = null;
                                char c2 = z2;
                                while (i < length) {
                                    String[] split2 = split[i].split("=");
                                    sb = null;
                                    try {
                                        if (split2.length != 2) {
                                            c = c2;
                                        } else {
                                            c = c2;
                                            if (split2[c2].equals("CHARSET")) {
                                                str4 = split2[1];
                                            } else if (split2[c].equals("ENCODING")) {
                                                str3 = split2[1];
                                            }
                                        }
                                        i++;
                                        c2 = c;
                                    } catch (Throwable unused) {
                                        return sb;
                                    }
                                }
                                z = c2;
                                oo3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = pl.I(pl.i1((String) oo3Var.c))) != null && I.length != 0) {
                                    oo3Var.c = new String(I, str4);
                                }
                                oo3Var.c = ((String) oo3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) oo3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) oo3Var.d).add(str5);
                                            z = r17;
                                        }
                                    }
                                }
                            }
                        } else {
                            z = z2 ? 1 : 0;
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) oo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) oo3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(fc8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) oo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(fc8.g().f((String) ((ArrayList) oo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) oo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) oo3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String q(String str, HashMap hashMap) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        if (entry.getValue() == null) {
            str2 = "";
        } else {
            str2 = URLEncoder.encode((String) entry.getValue(), "UTF-8");
        }
        sb.append(str2);
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            if (entry2.getValue() == null) {
                str3 = "";
            } else {
                str3 = URLEncoder.encode((String) entry2.getValue(), "UTF-8");
            }
            sb.append(str3);
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (str.contains("?")) {
            if (!str.endsWith("&")) {
                sb2 = "&".concat(sb2);
            }
            return str.concat(sb2);
        }
        return en4.x(str, "?", sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String C() {
        if (z()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        w95.o();
        return null;
    }

    public final void E(uj9 uj9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(uj9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) uj9Var, (uj9) serializable);
    }

    public final void F(rb0 rb0Var, int i, boolean z) {
        Long l;
        char c;
        jb0 jb0Var = (jb0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = rb0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        wr8 wr8Var = rb0Var.c;
        adler32.update(allocate.putInt(xr8.a(wr8Var)).array());
        byte[] bArr = rb0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        kze.a(rb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((nx9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(xr8.a(wr8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(jb0Var.a(wr8Var, longValue, i));
            Set set = ((kb0) jb0Var.b.get(wr8Var)).c;
            Long l2 = l;
            if (set.contains(oz9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(oz9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(oz9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", xr8.a(wr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(jb0Var.a(wr8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = rb0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = kze.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override
    public final void a() {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new cw1((Bundle) this.d));
    }

    @Override
    public final void b(d38 d38Var) {
        long d;
        long j;
        ((ryb) this.c).getClass();
        String str = hic.a;
        ryb rybVar = (ryb) this.c;
        synchronized (rybVar) {
            long j2 = rybVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + rybVar.b;
            } else {
                d = rybVar.d();
            }
            j = d;
        }
        long e = ((ryb) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            er4 er4Var = (er4) this.b;
            if (e != er4Var.y) {
                dr4 a = er4Var.a();
                a.x = e;
                er4 er4Var2 = new er4(a);
                this.b = er4Var2;
                ((v7c) this.d).g(er4Var2);
            }
            int a2 = d38Var.a();
            ((v7c) this.d).e(a2, d38Var);
            ((v7c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(ryb rybVar, ha4 ha4Var, jcc jccVar) {
        this.c = rybVar;
        jccVar.a();
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 5);
        this.d = e0;
        e0.g((er4) this.b);
    }

    @Override
    public final void checkLocationSettings(mn5 mn5Var, mv2 mv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((e45) mn5Var).a);
        jd4 jd4Var = (jd4) this.c;
        ph6 ph6Var = new ph6(arrayList, false, false);
        jd4Var.getClass();
        tpb b = upb.b();
        b.a = new v59(ph6Var, (byte) 27);
        b.d = (char) 2426;
        jd4Var.e(0, b.a()).addOnCompleteListener(new b45(mv2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((cda) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new uu8(str2, (ric) this.b, (e) this.c, (qic) this.d, (byte) 7));
    }

    @Override
    public final void e() {
        qic qicVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (qicVar = (qic) this.c) != null) {
            zArr[0] = true;
            qicVar.a(Boolean.TRUE);
        }
        pl.f3(new i((c41) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo11get() {
        Context context = (Context) ((ku5) this.b).a;
        kz2 kz2Var = (kz2) ((ku5) this.c).a;
        cfa cfaVar = (cfa) ((d29) this.d).mo11get();
        context.getClass();
        kz2Var.getClass();
        cfaVar.getClass();
        return cm4.a(cfaVar, new gw8(new a2(cfaVar, (byte) 4), (byte) 5), hle.a(kz2Var), new bm4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(mv2 mv2Var) {
        jd4 jd4Var = (jd4) this.b;
        jd4Var.getClass();
        tpb b = upb.b();
        b.a = khe.d;
        b.d = (char) 2414;
        jd4Var.e(0, b.a()).addOnCompleteListener(new b45(mv2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        no noVar = oh6.a;
        no noVar2 = jd4.r;
        r35 r35Var = r35.c;
        jo joVar = ko.g;
        this.b = new s35(context, noVar2, joVar, r35Var);
        this.c = new s35(context, noVar2, joVar, r35Var);
    }

    @Override
    public final void k(Throwable th) {
        o27 o27Var = (o27) this.d;
        ct ctVar = o27Var.h;
        p27 p27Var = (p27) this.b;
        Future future = (Future) ctVar.remove(p27Var);
        o27Var.i.remove(p27Var);
    }

    @Override
    public final Object l() {
        return null;
    }

    @Override
    public final void m(boolean z) {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new cw1((Bundle) this.d));
    }

    public final void o() {
        p17 p17Var = (p17) this.b;
        if (p17Var != null) {
            int i = ((l35) this.d).n.d;
            c17 c17Var = (c17) p17Var.b;
            c17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            c17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final mn5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final nn5 onCreateLocationServicesAPI(Context context, jn5 jn5Var, final kn5 kn5Var) {
        List list;
        boolean z;
        lra lraVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? lraVar2 = new lra(0);
        ?? lraVar3 = new lra(0);
        Object obj = t35.d;
        nv5 nv5Var = vdd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        no noVar = oh6.a;
        u2f.i(noVar, "Api must not be null");
        nn5 nn5Var = null;
        lraVar3.put(noVar, null);
        switch (noVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new d45(jn5Var));
        arrayList2.add(new w35() {
            @Override
            public final void onConnectionFailed(su2 su2Var) {
                kh6 kh6Var = (kh6) kn5.this;
                if (!kh6Var.M) {
                    kh6Var.L = Boolean.FALSE;
                    if (kh6Var.E) {
                        kh6Var.E = false;
                        kh6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        u2f.a("must call addApi() to add at least one API", !lraVar3.isEmpty());
        qqa qqaVar = qqa.a;
        no noVar2 = vdd.b;
        if (lraVar3.containsKey(noVar2)) {
            qqaVar = (qqa) lraVar3.get(noVar2);
        }
        ag4 ag4Var = new ag4(hashSet, lraVar2, packageName, name, qqaVar);
        Map map = (Map) ag4Var.d;
        lra lraVar4 = new lra(0);
        lra lraVar5 = new lra(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((at) lraVar3.keySet()).iterator();
        no noVar3 = null;
        lra lraVar6 = lraVar4;
        lra lraVar7 = lraVar3;
        while (true) {
            zs zsVar = (zs) it;
            if (zsVar.hasNext()) {
                nn5 nn5Var2 = nn5Var;
                no noVar4 = (no) zsVar.next();
                Object obj2 = lraVar7.get(noVar4);
                if (map.get(noVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                lraVar6.put(noVar4, Boolean.valueOf(z));
                lra lraVar8 = lraVar5;
                ped pedVar = new ped(noVar4, z);
                arrayList3.add(pedVar);
                Map map2 = map;
                ag4 ag4Var2 = ag4Var;
                Looper looper = mainLooper;
                no noVar5 = noVar3;
                lra lraVar9 = lraVar6;
                lra lraVar10 = lraVar7;
                o35 a = noVar4.a.a(context2, looper, ag4Var2, obj2, pedVar, pedVar);
                lraVar8.put(noVar4.b, a);
                o35 o35Var = a;
                o35Var.getClass();
                if (o35Var instanceof ifd) {
                    if (noVar5 == null) {
                        mainLooper = looper;
                        ag4Var = ag4Var2;
                        lraVar5 = lraVar8;
                        noVar3 = noVar4;
                        map = map2;
                        lraVar = lraVar9;
                        z2 = false;
                        z3 = true;
                        nn5Var = nn5Var2;
                    } else {
                        String str = noVar4.c;
                        String str2 = noVar5.c;
                        knb.g(x07.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return nn5Var2;
                    }
                } else {
                    nn5Var = nn5Var2;
                    mainLooper = looper;
                    ag4Var = ag4Var2;
                    lraVar5 = lraVar8;
                    noVar3 = noVar5;
                    map = map2;
                    lraVar = lraVar9;
                    z2 = false;
                    z3 = true;
                }
                lraVar7 = lraVar10;
                lraVar6 = lraVar;
            } else {
                ag4 ag4Var3 = ag4Var;
                ct ctVar = lraVar6;
                ct ctVar2 = lraVar5;
                no noVar6 = noVar3;
                nn5 nn5Var3 = nn5Var;
                Looper looper2 = mainLooper;
                if (noVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = noVar6.c;
                    if (!equals) {
                        knb.g(en4.x("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return nn5Var3;
                    }
                }
                ucd ucdVar = new ucd(context2, new ReentrantLock(), looper2, ag4Var3, ctVar, arrayList, arrayList2, ctVar2, ucd.g(ctVar2.values(), true), arrayList3);
                Set set = x35.a;
                synchronized (set) {
                    set.add(ucdVar);
                }
                gj4 gj4Var = new gj4((byte) 5, false);
                gj4Var.b = ucdVar;
                return gj4Var;
            }
        }
    }

    @Override
    public final void onError(mlc mlcVar, Exception exc) {
        xfb xfbVar = ((tr8) this.d).O;
        if (xfbVar != null) {
            xfbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        wdb wdbVar = (wdb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        tr8 tr8Var = (tr8) this.d;
        m10 m10Var = tr8Var.I;
        if (m10Var != null && m10Var.g) {
            int i = tr8Var.f;
            int i2 = tr8Var.h;
            m10Var.d = true;
            m10Var.e = i;
            m10Var.f = i2;
            ax4 ax4Var = (ax4) m10Var.c;
            if (ax4Var != null) {
                ax4Var.a(Integer.valueOf(i), Integer.valueOf(m10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            tr8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = tr8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (wdbVar.M0 == tr8Var.a) {
                    wdbVar.M0 = null;
                }
                tr8Var.a = null;
                tr8Var.invalidate();
                return;
            }
            return;
        }
        lkc lkcVar = tr8Var.n;
        if (lkcVar != null) {
            if (m10Var == null || !m10Var.g) {
                lkcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new d78(this, wdbVar, (byte) 27)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        tr8 tr8Var = (tr8) this.d;
        mlc mlcVar = tr8Var.e;
        if (mlcVar == null) {
            return;
        }
        boolean c0 = mlcVar.c0();
        sr8 sr8Var = tr8Var.L;
        if (c0) {
            pl.e3(sr8Var);
        } else {
            pl.r(sr8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        s07 s07Var = (s07) obj;
        Future future = (Future) ((o27) this.d).h.remove((p27) this.b);
        List<n27> list = (List) ((o27) this.d).i.remove((p27) this.b);
        if (!((o27) this.d).j.i() && s07Var != null) {
            p17 p17Var = ((o27) this.d).g;
            u07 u07Var = (u07) this.c;
            p17Var.a(u07Var.a, u07Var, s07Var.a, s07Var.b);
            w17 w17Var = ((o27) this.d).j;
            u07 u07Var2 = (u07) this.c;
            if (!w17Var.x || !w17.j(u07Var2)) {
                w17Var.e.getClass();
            }
            o27 o27Var = (o27) this.d;
            d1 d1Var = o27Var.m;
            u07 u07Var3 = (u07) this.c;
            long j = o27Var.t;
            d1Var.removeMessages(1001, u07Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, u07Var3), j);
            if (list != null) {
                for (n27 n27Var : list) {
                    try {
                        n27Var.a((u07) this.c);
                    } catch (RemoteException e) {
                        amd.g("MediaSessionLegacyStub", "Exception in " + ((u07) this.c), e);
                    }
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((tr8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        tr8 tr8Var = (tr8) this.d;
        wdb wdbVar = (wdb) this.b;
        if (wdbVar != null) {
            vdb V = tr8Var.e.V(wdbVar.d1);
            wdbVar.d1 = V;
            lkc lkcVar = tr8Var.n;
            if (lkcVar != null) {
                lkcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        tr8Var.f = i4;
        int i5 = (int) (i2 * f);
        tr8Var.h = i5;
        if (wdbVar != null && (wdbVar.k0 != i4 || wdbVar.l0 != i5)) {
            wdbVar.k0 = i4;
            wdbVar.l0 = i5;
            wdbVar.z();
        }
        tr8Var.a();
        lkc lkcVar2 = tr8Var.n;
        if (lkcVar2 != null) {
            int i6 = tr8Var.f;
            int i7 = tr8Var.h;
            lkcVar2.d = i6;
            lkcVar2.e = i7;
            mi4 mi4Var = lkcVar2.b;
            if (mi4Var != null) {
                mi4Var.postRunnable(new ii4(mi4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void p(Canvas canvas, RectF rectF, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[0] == null) {
            Paint paint = new Paint(1);
            paintArr[0] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[0].setShader((LinearGradient) this.c);
        paintArr[0].setAlpha((int) (f * 255.0f));
        canvas.drawRect(rectF, paintArr[0]);
    }

    public final void r(Canvas canvas, RectF rectF, int i, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        Matrix matrix = (Matrix) this.d;
        if (f <= 0.0f) {
            return;
        }
        if (((LinearGradient) this.c) == null) {
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-65536, 16711680}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader((LinearGradient) this.c);
        matrix.reset();
        if (i == 0) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(-90.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 1) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 2) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(90.0f);
            matrix.postTranslate(rectF.right, rectF.top);
        } else if (i == 3) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(rectF.left, rectF.bottom);
        }
        ((LinearGradient) this.c).setLocalMatrix(matrix);
        paintArr[i].setAlpha((int) (255.0f * f));
        canvas.drawRect(rectF, paintArr[i]);
    }

    @Override
    public final synchronized void removeLocationUpdates(ln5 ln5Var) {
        c45 c45Var = (c45) ((HashMap) this.d).remove(ln5Var);
        if (c45Var != null) {
            jd4 jd4Var = (jd4) this.b;
            jd4Var.getClass();
            String simpleName = c45.class.getSimpleName();
            u2f.g(simpleName, "Listener type must not be empty");
            jd4Var.c(new xb6(c45Var, simpleName), 2418).continueWith(pq3.c, xk7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(mn5 mn5Var, ln5 ln5Var) {
        c45 c45Var = (c45) ((HashMap) this.d).remove(ln5Var);
        if (c45Var != null) {
            jd4 jd4Var = (jd4) this.b;
            jd4Var.getClass();
            String simpleName = c45.class.getSimpleName();
            u2f.g(simpleName, "Listener type must not be empty");
            jd4Var.c(new xb6(c45Var, simpleName), 2418).continueWith(pq3.c, xk7.e);
        }
        c45 c45Var2 = new c45(ln5Var);
        ((HashMap) this.d).put(ln5Var, c45Var2);
        ((jd4) this.b).j(((e45) mn5Var).a, c45Var2, Looper.getMainLooper());
    }

    public final lm5 s() {
        HttpsURLConnection httpsURLConnection;
        p17.z();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String q = q((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(q);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(q).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new lm5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String t() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((mo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                w79 w79Var = (w79) this.b;
                sb.append(w79Var.b);
                sb.append(", ");
                sb.append(w79Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((zj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                mk7 mk7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mk7 mk7Var2 = (mk7) obj;
                    if (mk7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(mk7Var2.toString());
                    mk7Var = mk7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                up4 up4Var = (up4) this.b;
                String str = "";
                while (true) {
                    up4Var = (up4) up4Var.c;
                    if (up4Var != null) {
                        Object obj2 = up4Var.b;
                        sb3.append(str);
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb3.append(obj2);
                        }
                        str = ", ";
                    } else {
                        sb3.append('}');
                        return sb3.toString();
                    }
                }
                break;
            case 28:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final cn5 u(dn5 dn5Var) {
        InflaterInputStream inflaterInputStream;
        int i = dn5Var.c;
        InputStream inputStream = (w79) this.b;
        if (dn5Var.d) {
            gj4 gj4Var = (gj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((h61) gj4Var.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            int i3 = 0;
            boolean z = false;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (!z || b != 0) {
                    bArr[i3] = b;
                    i3++;
                }
                if (b == -1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            inputStream = new ByteArrayInputStream(bArr, 0, i3);
            i = i3;
        }
        if (!dn5Var.f) {
            if (dn5Var.e) {
                i = dn5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new cn5(inflaterInputStream, dn5Var.b, i, (fn5) this.c, dn5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final ByteBuffer v() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap != null) {
            if (bitmap == null) {
                return null;
            }
            int width = bitmap.getWidth();
            int height = ((Bitmap) this.d).getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            ((Bitmap) this.d).getPixels(iArr, 0, width, 0, 0, width, height);
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) ((Color.blue(iArr[i2]) * 0.114f) + (Color.green(iArr[i2]) * 0.587f) + (Color.red(iArr[i2]) * 0.299f));
            }
            return ByteBuffer.wrap(bArr);
        }
        return (ByteBuffer) this.c;
    }

    public final Paint w(float f, int i) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader(null);
        paintArr[i].setColor(-65536);
        paintArr[i].setAlpha((int) (f * 255.0f));
        return paintArr[i];
    }

    public final int x(yjc yjcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mk7 mk7Var = (mk7) obj;
            int i3 = mk7Var.d;
            vk7 vk7Var = mk7Var.a;
            int a = vk7Var.a(yjcVar);
            int i4 = a + 4;
            int ordinal = vk7Var.ordinal();
            int i5 = 4;
            if (ordinal != 1) {
                int i6 = 6;
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                i4 += i3 * 13;
                            }
                        } else {
                            i4 = a + 12;
                        }
                    } else {
                        i4 += mk7Var.a() << 3;
                    }
                } else {
                    int i7 = ((i3 / 2) * 11) + i4;
                    if (i3 % 2 != 1) {
                        i6 = 0;
                    }
                    i4 = i7 + i6;
                }
            } else {
                int i8 = ((i3 / 3) * 10) + i4;
                int i9 = i3 % 3;
                if (i9 != 1) {
                    if (i9 == 2) {
                        i5 = 7;
                    } else {
                        i5 = 0;
                    }
                }
                i4 = i8 + i5;
            }
            i += i4;
        }
        return i;
    }

    public final boolean y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo3.y():boolean");
    }

    public final boolean z() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (((String) this.c) != null) {
            return true;
        }
        if (!arrayDeque.isEmpty()) {
            String str = (String) arrayDeque.poll();
            str.getClass();
            this.c = str;
            return true;
        }
        do {
            String readLine = ((BufferedReader) this.b).readLine();
            this.c = readLine;
            if (readLine != null) {
                trim = readLine.trim();
                this.c = trim;
            } else {
                return false;
            }
        } while (trim.isEmpty());
        return true;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    public oo3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public oo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public oo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public oo3(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new HashMap();
                return;
            case 8:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 14:
                this.c = "    ";
                this.b = "type";
                this.d = zj2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public oo3(InputStream inputStream, long j, int i, fn5 fn5Var) {
        this.a = (byte) 11;
        w79 w79Var = new w79(inputStream, j, i);
        this.b = w79Var;
        this.d = new gj4(w79Var, (byte) 8);
        this.c = fn5Var;
    }

    public oo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public oo3(String str, vj9[] vj9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = vj9VarArr;
        this.d = null;
    }

    public oo3(FirebaseMessagingService firebaseMessagingService, mx6 mx6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = mx6Var;
    }

    public oo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public oo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                dr4 dr4Var = new dr4();
                dr4Var.r = jk7.n("video/mp2t");
                dr4Var.s = jk7.n(str);
                this.b = new er4(dr4Var);
                return;
            default:
                up4 up4Var = new up4((byte) 12);
                this.b = up4Var;
                this.d = up4Var;
                this.c = str;
                return;
        }
    }

    public oo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public oo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public oo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public oo3(byte b, boolean z) {
        this.a = b;
    }

    public oo3(o27 o27Var, p27 p27Var, l27 l27Var, u07 u07Var) {
        this.a = (byte) 18;
        this.d = o27Var;
        this.b = p27Var;
        this.c = u07Var;
    }
}
