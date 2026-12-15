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
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.InputStreamReader;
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
public final class jp3 implements v59, ILocationServiceProvider, pw5, sw4, jm1, wi7, e7a, kpc, ig8, hk9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public jp3(tl4 tl4Var, ync yncVar, sm7 sm7Var) {
        cn7 cn7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 23;
        this.c = tl4Var;
        this.d = new ArrayList();
        sm7 sm7Var2 = sm7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            cn7Var = cn7.ECI;
            if (sm7Var2 == null) {
                break;
            }
            int i4 = sm7Var2.c;
            int i5 = b2 + sm7Var2.d;
            sm7 sm7Var3 = sm7Var2.e;
            int i6 = i3;
            cn7 cn7Var2 = sm7Var2.a;
            if ((cn7Var2 == cn7.BYTE && sm7Var3 == null && i4 != 0) || (sm7Var3 != null && i4 != sm7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (sm7Var3 != null && sm7Var3.a == cn7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new tm7(this, cn7Var2, sm7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new tm7(this, cn7Var, sm7Var2.b, sm7Var2.c, 0));
            }
            i3 = i;
            sm7Var2 = sm7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = tl4Var.a;
        o74 o74Var = (o74) tl4Var.d;
        if (z2) {
            tm7 tm7Var = (tm7) ((ArrayList) this.d).get(0);
            if (tm7Var != null && tm7Var.a != cn7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new tm7(this, cn7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((tm7) ((ArrayList) this.d).get(0)).a == cn7Var ? 1 : 0, new tm7(this, cn7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = yncVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = zs8.F(i2);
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
        int w = w(yncVar);
        while (i8 < i9 && !i64.d(w, ync.c(i8), o74Var)) {
            i8++;
        }
        while (i8 > i && i64.d(w, ync.c(i8 - 1), o74Var)) {
            i8--;
        }
        this.b = ync.c(i8);
    }

    public static StringBuilder B(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            jp3 jp3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            jp3Var = new jp3((byte) 21, z2);
                            jp3Var.d = new ArrayList();
                            jp3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && jp3Var != null) {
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
                        if (strArr.length >= 2 && jp3Var != null) {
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
                                jp3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.j1((String) jp3Var.c))) != null && I.length != 0) {
                                    jp3Var.c = new String(I, str4);
                                }
                                jp3Var.c = ((String) jp3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) jp3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) jp3Var.d).add(str5);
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
                zf4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) jp3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) jp3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(sf8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) jp3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(sf8.g().f((String) ((ArrayList) jp3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) jp3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) jp3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String p(String str, HashMap hashMap) {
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
        return go4.x(str, "?", sb2);
    }

    public final String A() {
        if (y()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        e95.p();
        return null;
    }

    public final void C(cc0 cc0Var, int i, boolean z) {
        Long l;
        char c;
        ub0 ub0Var = (ub0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = cc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        jv8 jv8Var = cc0Var.c;
        adler32.update(allocate.putInt(kv8.a(jv8Var)).array());
        byte[] bArr = cc0Var.b;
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
                        p3f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((x0a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(kv8.a(jv8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(jv8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(jv8Var)).c;
            Long l2 = l;
            if (set.contains(y2a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(y2a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(y2a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", kv8.a(jv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(ub0Var.a(jv8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = p3f.c("JobInfoScheduler");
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
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    @Override
    public final void b(p68 p68Var) {
        long d;
        long j;
        ((u2c) this.c).getClass();
        String str = gmc.a;
        u2c u2cVar = (u2c) this.c;
        synchronized (u2cVar) {
            long j2 = u2cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + u2cVar.b;
            } else {
                d = u2cVar.d();
            }
            j = d;
        }
        long e = ((u2c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            fs4 fs4Var = (fs4) this.b;
            if (e != fs4Var.y) {
                es4 a = fs4Var.a();
                a.x = e;
                fs4 fs4Var2 = new fs4(a);
                this.b = fs4Var2;
                ((wbc) this.d).g(fs4Var2);
            }
            int a2 = p68Var.a();
            ((wbc) this.d).e(a2, p68Var);
            ((wbc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(u2c u2cVar, bb4 bb4Var, mgc mgcVar) {
        this.c = u2cVar;
        mgcVar.a();
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 5);
        this.d = m0;
        m0.g((fs4) this.b);
    }

    @Override
    public final void checkLocationSettings(xp5 xp5Var, fw2 fw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((m65) xp5Var).a);
        ne4 ne4Var = (ne4) this.c;
        ek6 ek6Var = new ek6(arrayList, false, false);
        ne4Var.getClass();
        qtb b = rtb.b();
        b.a = new rid(ek6Var, (byte) 4);
        b.d = (char) 2426;
        ne4Var.e(0, b.a()).addOnCompleteListener(new j65(fw2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        qmc qmcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (qmcVar = (qmc) this.c) != null) {
            zArr[0] = true;
            qmcVar.a(Boolean.TRUE);
        }
        bm.g3(new i((m41) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final void f(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((mga) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new cy8(str2, (rmc) this.b, (e) this.c, (qmc) this.d, (byte) 8));
    }

    @Override
    public final Object mo21get() {
        Context context = (Context) ((vw5) this.b).a;
        d03 d03Var = (d03) ((vw5) this.c).a;
        ria riaVar = (ria) ((v59) this.d).mo21get();
        context.getClass();
        d03Var.getClass();
        riaVar.getClass();
        return fn4.a(riaVar, new hx8(new a2(riaVar, (byte) 4), (byte) 7), lpe.a(d03Var), new en4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(fw2 fw2Var) {
        ne4 ne4Var = (ne4) this.b;
        ne4Var.getClass();
        qtb b = rtb.b();
        b.a = kle.d;
        b.d = (char) 2414;
        ne4Var.e(0, b.a()).addOnCompleteListener(new j65(fw2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        ap apVar = dk6.a;
        ap apVar2 = ne4.r;
        z55 z55Var = z55.c;
        wo woVar = xo.g;
        this.b = new a65(context, apVar2, woVar, z55Var);
        this.c = new a65(context, apVar2, woVar, z55Var);
    }

    @Override
    public final void k(Throwable th) {
        r47 r47Var = (r47) this.d;
        pt ptVar = r47Var.h;
        s47 s47Var = (s47) this.b;
        Future future = (Future) ptVar.remove(s47Var);
        r47Var.i.remove(s47Var);
    }

    @Override
    public final Object l() {
        return null;
    }

    @Override
    public final void m(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        s37 s37Var = (s37) this.b;
        if (s37Var != null) {
            int i = ((t55) this.d).n.d;
            f37 f37Var = (f37) s37Var.b;
            f37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            f37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final xp5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final yp5 onCreateLocationServicesAPI(Context context, up5 up5Var, final vp5 vp5Var) {
        List list;
        boolean z;
        iva ivaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? ivaVar2 = new iva(0);
        ?? ivaVar3 = new iva(0);
        Object obj = b65.d;
        yx5 yx5Var = uhd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = dk6.a;
        z6f.i(apVar, "Api must not be null");
        yp5 yp5Var = null;
        ivaVar3.put(apVar, null);
        switch (apVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new l65(up5Var));
        arrayList2.add(new e65() {
            @Override
            public final void onConnectionFailed(mv2 mv2Var) {
                zj6 zj6Var = (zj6) vp5.this;
                if (!zj6Var.M) {
                    zj6Var.L = Boolean.FALSE;
                    if (zj6Var.E) {
                        zj6Var.E = false;
                        zj6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        z6f.a("must call addApi() to add at least one API", !ivaVar3.isEmpty());
        hua huaVar = hua.a;
        ap apVar2 = uhd.b;
        if (ivaVar3.containsKey(apVar2)) {
            huaVar = (hua) ivaVar3.get(apVar2);
        }
        eh4 eh4Var = new eh4(hashSet, ivaVar2, packageName, name, huaVar);
        Map map = (Map) eh4Var.d;
        iva ivaVar4 = new iva(0);
        iva ivaVar5 = new iva(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) ivaVar3.keySet()).iterator();
        ap apVar3 = null;
        iva ivaVar6 = ivaVar4;
        iva ivaVar7 = ivaVar3;
        while (true) {
            mt mtVar = (mt) it;
            if (mtVar.hasNext()) {
                yp5 yp5Var2 = yp5Var;
                ap apVar4 = (ap) mtVar.next();
                Object obj2 = ivaVar7.get(apVar4);
                if (map.get(apVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                ivaVar6.put(apVar4, Boolean.valueOf(z));
                iva ivaVar8 = ivaVar5;
                pid pidVar = new pid(apVar4, z);
                arrayList3.add(pidVar);
                Map map2 = map;
                eh4 eh4Var2 = eh4Var;
                Looper looper = mainLooper;
                ap apVar5 = apVar3;
                iva ivaVar9 = ivaVar6;
                iva ivaVar10 = ivaVar7;
                w55 a = apVar4.a.a(context2, looper, eh4Var2, obj2, pidVar, pidVar);
                ivaVar8.put(apVar4.b, a);
                w55 w55Var = a;
                w55Var.getClass();
                if (w55Var instanceof ijd) {
                    if (apVar5 == null) {
                        mainLooper = looper;
                        eh4Var = eh4Var2;
                        ivaVar5 = ivaVar8;
                        apVar3 = apVar4;
                        map = map2;
                        ivaVar = ivaVar9;
                        z2 = false;
                        z3 = true;
                        yp5Var = yp5Var2;
                    } else {
                        String str = apVar4.c;
                        String str2 = apVar5.c;
                        irb.b(a37.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return yp5Var2;
                    }
                } else {
                    yp5Var = yp5Var2;
                    mainLooper = looper;
                    eh4Var = eh4Var2;
                    ivaVar5 = ivaVar8;
                    apVar3 = apVar5;
                    map = map2;
                    ivaVar = ivaVar9;
                    z2 = false;
                    z3 = true;
                }
                ivaVar7 = ivaVar10;
                ivaVar6 = ivaVar;
            } else {
                eh4 eh4Var3 = eh4Var;
                pt ptVar = ivaVar6;
                pt ptVar2 = ivaVar5;
                ap apVar6 = apVar3;
                yp5 yp5Var3 = yp5Var;
                Looper looper2 = mainLooper;
                if (apVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = apVar6.c;
                    if (!equals) {
                        irb.b(go4.x("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return yp5Var3;
                    }
                }
                tgd tgdVar = new tgd(context2, new ReentrantLock(), looper2, eh4Var3, ptVar, arrayList, arrayList2, ptVar2, tgd.i(ptVar2.values(), true), arrayList3);
                Set set = f65.a;
                synchronized (set) {
                    set.add(tgdVar);
                }
                vl4 vl4Var = new vl4((byte) 6, false);
                vl4Var.b = tgdVar;
                return vl4Var;
            }
        }
    }

    @Override
    public final void onError(mpc mpcVar, Exception exc) {
        wjb wjbVar = ((gv8) this.d).O;
        if (wjbVar != null) {
            wjbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        whb whbVar = (whb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        gv8 gv8Var = (gv8) this.d;
        v10 v10Var = gv8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = gv8Var.f;
            int i2 = gv8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            ey4 ey4Var = (ey4) v10Var.c;
            if (ey4Var != null) {
                ey4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            gv8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = gv8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (whbVar.M0 == gv8Var.a) {
                    whbVar.M0 = null;
                }
                gv8Var.a = null;
                gv8Var.invalidate();
                return;
            }
            return;
        }
        moc mocVar = gv8Var.n;
        if (mocVar != null) {
            if (v10Var == null || !v10Var.g) {
                mocVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new bl8(this, whbVar, (byte) 10)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        gv8 gv8Var = (gv8) this.d;
        mpc mpcVar = gv8Var.e;
        if (mpcVar == null) {
            return;
        }
        boolean c0 = mpcVar.c0();
        ev8 ev8Var = gv8Var.L;
        if (c0) {
            bm.f3(ev8Var);
        } else {
            bm.r(ev8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        v27 v27Var = (v27) obj;
        Future future = (Future) ((r47) this.d).h.remove((s47) this.b);
        List<q47> list = (List) ((r47) this.d).i.remove((s47) this.b);
        if (!((r47) this.d).j.i() && v27Var != null) {
            s37 s37Var = ((r47) this.d).g;
            x27 x27Var = (x27) this.c;
            s37Var.d(x27Var.a, x27Var, v27Var.a, v27Var.b);
            a47 a47Var = ((r47) this.d).j;
            x27 x27Var2 = (x27) this.c;
            if (!a47Var.x || !a47.j(x27Var2)) {
                a47Var.e.getClass();
            }
            r47 r47Var = (r47) this.d;
            d1 d1Var = r47Var.m;
            x27 x27Var3 = (x27) this.c;
            long j = r47Var.t;
            d1Var.removeMessages(1001, x27Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, x27Var3), j);
            if (list != null) {
                for (q47 q47Var : list) {
                    try {
                        q47Var.a((x27) this.c);
                    } catch (RemoteException e) {
                        zpd.g("MediaSessionLegacyStub", "Exception in " + ((x27) this.c), e);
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
        ((gv8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gv8 gv8Var = (gv8) this.d;
        whb whbVar = (whb) this.b;
        if (whbVar != null) {
            vhb V = gv8Var.e.V(whbVar.d1);
            whbVar.d1 = V;
            moc mocVar = gv8Var.n;
            if (mocVar != null) {
                mocVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        gv8Var.f = i4;
        int i5 = (int) (i2 * f);
        gv8Var.h = i5;
        if (whbVar != null && (whbVar.k0 != i4 || whbVar.l0 != i5)) {
            whbVar.k0 = i4;
            whbVar.l0 = i5;
            whbVar.z();
        }
        gv8Var.a();
        moc mocVar2 = gv8Var.n;
        if (mocVar2 != null) {
            int i6 = gv8Var.f;
            int i7 = gv8Var.h;
            mocVar2.d = i6;
            mocVar2.e = i7;
            pj4 pj4Var = mocVar2.b;
            if (pj4Var != null) {
                pj4Var.postRunnable(new lj4(pj4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void q(Canvas canvas, RectF rectF, int i, float f) {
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

    public final wo5 r() {
        HttpsURLConnection httpsURLConnection;
        s37.w();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String p = p((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(p);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(p).openConnection();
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
                return new wo5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override
    public final synchronized void removeLocationUpdates(wp5 wp5Var) {
        k65 k65Var = (k65) ((HashMap) this.d).remove(wp5Var);
        if (k65Var != null) {
            ne4 ne4Var = (ne4) this.b;
            ne4Var.getClass();
            String simpleName = k65.class.getSimpleName();
            z6f.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new me6(k65Var, simpleName), 2418).continueWith(kr3.c, en7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(xp5 xp5Var, wp5 wp5Var) {
        k65 k65Var = (k65) ((HashMap) this.d).remove(wp5Var);
        if (k65Var != null) {
            ne4 ne4Var = (ne4) this.b;
            ne4Var.getClass();
            String simpleName = k65.class.getSimpleName();
            z6f.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new me6(k65Var, simpleName), 2418).continueWith(kr3.c, en7.e);
        }
        k65 k65Var2 = new k65(wp5Var);
        ((HashMap) this.d).put(wp5Var, k65Var2);
        ((ne4) this.b).j(((m65) xp5Var).a, k65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final np5 t(op5 op5Var) {
        InflaterInputStream inflaterInputStream;
        int i = op5Var.c;
        InputStream inputStream = (lb9) this.b;
        if (op5Var.d) {
            vl4 vl4Var = (vl4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u61) vl4Var.b).read(bArr, i2, i - i2);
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
        if (!op5Var.f) {
            if (op5Var.e) {
                i = op5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new np5(inflaterInputStream, op5Var.b, i, (qp5) this.c, op5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((hp3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                lb9 lb9Var = (lb9) this.b;
                sb.append(lb9Var.b);
                sb.append(", ");
                sb.append(lb9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 23:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                tm7 tm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tm7 tm7Var2 = (tm7) obj;
                    if (tm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(tm7Var2.toString());
                    tm7Var = tm7Var2;
                }
                return sb2.toString();
            case 24:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                vt4 vt4Var = (vt4) this.b;
                String str = "";
                while (true) {
                    vt4Var = (vt4) vt4Var.c;
                    if (vt4Var != null) {
                        Object obj2 = vt4Var.b;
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
            default:
                return super.toString();
        }
    }

    public final ByteBuffer u() {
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

    public final Paint v(float f, int i) {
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

    public final int w(ync yncVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tm7 tm7Var = (tm7) obj;
            int i3 = tm7Var.d;
            cn7 cn7Var = tm7Var.a;
            int a = cn7Var.a(yncVar);
            int i4 = a + 4;
            int ordinal = cn7Var.ordinal();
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
                        i4 += tm7Var.a() << 3;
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

    public final boolean x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp3.x():boolean");
    }

    public final boolean y() {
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

    public final void z(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    @Override
    public final void N() {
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
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public jp3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public jp3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public jp3(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public jp3(byte b) {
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
                this.d = tk2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public jp3(InputStream inputStream, long j, int i, qp5 qp5Var) {
        this.a = (byte) 11;
        lb9 lb9Var = new lb9(inputStream, j, i);
        this.b = lb9Var;
        this.d = new vl4(lb9Var, (byte) 9);
        this.c = qp5Var;
    }

    public jp3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public jp3(FirebaseMessagingService firebaseMessagingService, qz6 qz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = qz6Var;
    }

    public jp3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public jp3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                es4 es4Var = new es4();
                es4Var.r = qm7.n("video/mp2t");
                es4Var.s = qm7.n(str);
                this.b = new fs4(es4Var);
                return;
            default:
                vt4 vt4Var = new vt4((byte) 11, false);
                this.b = vt4Var;
                this.d = vt4Var;
                this.c = str;
                return;
        }
    }

    public jp3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public jp3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public jp3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public jp3(byte b, boolean z) {
        this.a = b;
    }

    public jp3(r47 r47Var, s47 s47Var, p47 p47Var, x27 x27Var) {
        this.a = (byte) 18;
        this.d = r47Var;
        this.b = s47Var;
        this.c = x27Var;
    }
}
