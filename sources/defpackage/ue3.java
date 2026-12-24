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
public final class ue3 implements v79, ILocationServiceProvider, ex5, cx4, gm1, ek7, f9a, atc, di8, im9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public ue3(sl4 sl4Var, nrc nrcVar, ao7 ao7Var) {
        ko7 ko7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 24;
        this.d = sl4Var;
        this.b = new ArrayList();
        ao7 ao7Var2 = ao7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            ko7Var = ko7.ECI;
            if (ao7Var2 == null) {
                break;
            }
            int i4 = ao7Var2.c;
            int i5 = b2 + ao7Var2.d;
            ao7 ao7Var3 = ao7Var2.e;
            int i6 = i3;
            ko7 ko7Var2 = ao7Var2.a;
            if ((ko7Var2 == ko7.BYTE && ao7Var3 == null && i4 != 0) || (ao7Var3 != null && i4 != ao7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (ao7Var3 != null && ao7Var3.a == ko7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var2, ao7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var, ao7Var2.b, ao7Var2.c, 0));
            }
            i3 = i;
            ao7Var2 = ao7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = sl4Var.a;
        o74 o74Var = (o74) sl4Var.d;
        if (z2) {
            bo7 bo7Var = (bo7) ((ArrayList) this.b).get(0);
            if (bo7Var != null && bo7Var.a != ko7Var && i7 != 0) {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((bo7) ((ArrayList) this.b).get(0)).a == ko7Var ? 1 : 0, new bo7(this, ko7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = nrcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = vu8.F(i2);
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
        int w = w(nrcVar);
        while (i8 < i9 && !j64.d(w, nrc.c(i8), o74Var)) {
            i8++;
        }
        while (i8 > i && j64.d(w, nrc.c(i8 - 1), o74Var)) {
            i8--;
        }
        this.c = nrc.c(i8);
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
            ue3 ue3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            ue3Var = new ue3((byte) 22, z2);
                            ue3Var.c = new ArrayList();
                            ue3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && ue3Var != null) {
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
                        if (strArr.length >= 2 && ue3Var != null) {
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
                                ue3Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.k1((String) ue3Var.b))) != null && I.length != 0) {
                                    ue3Var.b = new String(I, str4);
                                }
                                ue3Var.b = ((String) ue3Var.b).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) ue3Var.d).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) ue3Var.c).add(str5);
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
            for (int i3 = i2; i3 < ((ArrayList) ue3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) ue3Var.d).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(mh8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) ue3Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(mh8.g().f((String) ((ArrayList) ue3Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) ue3Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) ue3Var.b);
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
        return ho4.x(str, "?", sb2);
    }

    public final String A() {
        if (y()) {
            String str = (String) this.d;
            this.d = null;
            return str;
        }
        ad5.n();
        return null;
    }

    public final void C(hk hkVar) {
        vq8 vq8Var = (vq8) ((HashMap) this.b).remove(hkVar);
        vq8Var.getClass();
        ve3 ve3Var = (ve3) ((we3) this.d).o.get(vq8Var);
        if (ve3Var != null) {
            synchronized (ve3Var) {
                ve3Var.d--;
            }
        }
    }

    public final void D(cc0 cc0Var, int i, boolean z) {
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
        fx8 fx8Var = cc0Var.c;
        adler32.update(allocate.putInt(gx8.a(fx8Var)).array());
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
                        f7f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((w2a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(gx8.a(fx8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(fx8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(fx8Var)).c;
            Long l2 = l;
            if (set.contains(y4a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(y4a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(y4a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", gx8.a(fx8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(ub0Var.a(fx8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = f7f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void E() {
        ((we3) this.d).c.E();
    }

    @Override
    public final void a() {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override
    public final void b(m88 m88Var) {
        long d;
        long j;
        ((w5c) this.c).getClass();
        String str = spc.a;
        w5c w5cVar = (w5c) this.c;
        synchronized (w5cVar) {
            long j2 = w5cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + w5cVar.b;
            } else {
                d = w5cVar.d();
            }
            j = d;
        }
        long e = ((w5c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            is4 is4Var = (is4) this.b;
            if (e != is4Var.y) {
                hs4 a = is4Var.a();
                a.x = e;
                is4 is4Var2 = new is4(a);
                this.b = is4Var2;
                ((wec) this.d).g(is4Var2);
            }
            int a2 = m88Var.a();
            ((wec) this.d).e(a2, m88Var);
            ((wec) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
        this.c = w5cVar;
        ljcVar.a();
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 5);
        this.d = r0;
        r0.g((is4) this.b);
    }

    @Override
    public final void checkLocationSettings(nq5 nq5Var, dw2 dw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((z65) nq5Var).a);
        ne4 ne4Var = (ne4) this.d;
        vk6 vk6Var = new vk6(arrayList, false, false);
        ne4Var.getClass();
        kwb b = lwb.b();
        b.a = new rdd(vk6Var, (byte) 7);
        b.d = (char) 2426;
        ne4Var.e(0, b.a()).addOnCompleteListener(new w65(dw2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        cqc cqcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (cqcVar = (cqc) this.c) != null) {
            zArr[0] = true;
            cqcVar.a(Boolean.TRUE);
        }
        bm.h3(new i((j41) this.d, (byte) 1), 200L);
    }

    @Override
    public final void e() {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo8get() {
        Context context = (Context) ((kx5) this.b).a;
        a03 a03Var = (a03) ((kx5) this.c).a;
        tka tkaVar = (tka) ((v79) this.d).mo8get();
        context.getClass();
        a03Var.getClass();
        tkaVar.getClass();
        return cn4.a(tkaVar, new wh8(new a2(tkaVar, (byte) 4), (byte) 8), use.a(a03Var), new bn4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(dw2 dw2Var) {
        ne4 ne4Var = (ne4) this.c;
        ne4Var.getClass();
        kwb b = lwb.b();
        b.a = gpe.d;
        b.d = (char) 2414;
        ne4Var.e(0, b.a()).addOnCompleteListener(new w65(dw2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        ap apVar = uk6.a;
        ap apVar2 = ne4.r;
        m65 m65Var = m65.c;
        wo woVar = xo.g;
        this.c = new n65(context, apVar2, woVar, m65Var);
        this.d = new n65(context, apVar2, woVar, m65Var);
    }

    @Override
    public final void j(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((oia) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new zz8(str2, (dqc) this.b, (e) this.c, (cqc) this.d, (byte) 6));
    }

    @Override
    public final Object k() {
        return null;
    }

    @Override
    public final void m(Throwable th) {
        z57 z57Var = (z57) this.d;
        pt ptVar = z57Var.h;
        a67 a67Var = (a67) this.b;
        Future future = (Future) ptVar.remove(a67Var);
        z57Var.i.remove(a67Var);
    }

    public final void o() {
        b57 b57Var = (b57) this.b;
        if (b57Var != null) {
            int i = ((h65) this.d).n.d;
            o47 o47Var = (o47) b57Var.b;
            o47Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            o47Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final nq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final oq5 onCreateLocationServicesAPI(Context context, kq5 kq5Var, final lq5 lq5Var) {
        List list;
        boolean z;
        nxa nxaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? nxaVar2 = new nxa(0);
        ?? nxaVar3 = new nxa(0);
        Object obj = o65.d;
        oy5 oy5Var = rld.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = uk6.a;
        raf.i(apVar, "Api must not be null");
        oq5 oq5Var = null;
        nxaVar3.put(apVar, null);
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
        arrayList.add(new y65(kq5Var));
        arrayList2.add(new r65() {
            @Override
            public final void onConnectionFailed(kv2 kv2Var) {
                qk6 qk6Var = (qk6) lq5.this;
                if (!qk6Var.M) {
                    qk6Var.L = Boolean.FALSE;
                    if (qk6Var.E) {
                        qk6Var.E = false;
                        qk6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        raf.a("must call addApi() to add at least one API", !nxaVar3.isEmpty());
        ewa ewaVar = ewa.a;
        ap apVar2 = rld.b;
        if (nxaVar3.containsKey(apVar2)) {
            ewaVar = (ewa) nxaVar3.get(apVar2);
        }
        eh4 eh4Var = new eh4(hashSet, nxaVar2, packageName, name, ewaVar);
        Map map = (Map) eh4Var.d;
        nxa nxaVar4 = new nxa(0);
        nxa nxaVar5 = new nxa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) nxaVar3.keySet()).iterator();
        ap apVar3 = null;
        nxa nxaVar6 = nxaVar4;
        nxa nxaVar7 = nxaVar3;
        while (true) {
            mt mtVar = (mt) it;
            if (mtVar.hasNext()) {
                oq5 oq5Var2 = oq5Var;
                ap apVar4 = (ap) mtVar.next();
                Object obj2 = nxaVar7.get(apVar4);
                if (map.get(apVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                nxaVar6.put(apVar4, Boolean.valueOf(z));
                nxa nxaVar8 = nxaVar5;
                lmd lmdVar = new lmd(apVar4, z);
                arrayList3.add(lmdVar);
                Map map2 = map;
                eh4 eh4Var2 = eh4Var;
                Looper looper = mainLooper;
                ap apVar5 = apVar3;
                nxa nxaVar9 = nxaVar6;
                nxa nxaVar10 = nxaVar7;
                k65 a = apVar4.a.a(context2, looper, eh4Var2, obj2, lmdVar, lmdVar);
                nxaVar8.put(apVar4.b, a);
                k65 k65Var = a;
                k65Var.getClass();
                if (k65Var instanceof dnd) {
                    if (apVar5 == null) {
                        mainLooper = looper;
                        eh4Var = eh4Var2;
                        nxaVar5 = nxaVar8;
                        apVar3 = apVar4;
                        map = map2;
                        nxaVar = nxaVar9;
                        z2 = false;
                        z3 = true;
                        oq5Var = oq5Var2;
                    } else {
                        String str = apVar4.c;
                        String str2 = apVar5.c;
                        cub.b(j47.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return oq5Var2;
                    }
                } else {
                    oq5Var = oq5Var2;
                    mainLooper = looper;
                    eh4Var = eh4Var2;
                    nxaVar5 = nxaVar8;
                    apVar3 = apVar5;
                    map = map2;
                    nxaVar = nxaVar9;
                    z2 = false;
                    z3 = true;
                }
                nxaVar7 = nxaVar10;
                nxaVar6 = nxaVar;
            } else {
                eh4 eh4Var3 = eh4Var;
                pt ptVar = nxaVar6;
                pt ptVar2 = nxaVar5;
                ap apVar6 = apVar3;
                oq5 oq5Var3 = oq5Var;
                Looper looper2 = mainLooper;
                if (apVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = apVar6.c;
                    if (!equals) {
                        cub.b(ho4.x("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return oq5Var3;
                    }
                }
                qkd qkdVar = new qkd(context2, new ReentrantLock(), looper2, eh4Var3, ptVar, arrayList, arrayList2, ptVar2, qkd.g(ptVar2.values(), true), arrayList3);
                Set set = s65.a;
                synchronized (set) {
                    set.add(qkdVar);
                }
                gm3 gm3Var = new gm3((byte) 9, false);
                gm3Var.b = qkdVar;
                return gm3Var;
            }
        }
    }

    @Override
    public final void onError(ctc ctcVar, Exception exc) {
        gmb gmbVar = ((cx8) this.d).O;
        if (gmbVar != null) {
            gmbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        hkb hkbVar = (hkb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        cx8 cx8Var = (cx8) this.d;
        v10 v10Var = cx8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = cx8Var.f;
            int i2 = cx8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            ny4 ny4Var = (ny4) v10Var.c;
            if (ny4Var != null) {
                ny4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            cx8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = cx8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (hkbVar.M0 == cx8Var.a) {
                    hkbVar.M0 = null;
                }
                cx8Var.a = null;
                cx8Var.invalidate();
                return;
            }
            return;
        }
        bsc bscVar = cx8Var.n;
        if (bscVar != null) {
            if (v10Var == null || !v10Var.g) {
                bscVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new vk8(this, hkbVar, (byte) 16)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        cx8 cx8Var = (cx8) this.d;
        ctc ctcVar = cx8Var.e;
        if (ctcVar == null) {
            return;
        }
        boolean c0 = ctcVar.c0();
        bx8 bx8Var = cx8Var.L;
        if (c0) {
            bm.g3(bx8Var);
        } else {
            bm.r(bx8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        e47 e47Var = (e47) obj;
        Future future = (Future) ((z57) this.d).h.remove((a67) this.b);
        List<y57> list = (List) ((z57) this.d).i.remove((a67) this.b);
        if (!((z57) this.d).j.i() && e47Var != null) {
            b57 b57Var = ((z57) this.d).g;
            g47 g47Var = (g47) this.c;
            b57Var.a(g47Var.a, g47Var, e47Var.a, e47Var.b);
            i57 i57Var = ((z57) this.d).j;
            g47 g47Var2 = (g47) this.c;
            if (!i57Var.x || !i57.j(g47Var2)) {
                i57Var.e.getClass();
            }
            z57 z57Var = (z57) this.d;
            d1 d1Var = z57Var.m;
            g47 g47Var3 = (g47) this.c;
            long j = z57Var.t;
            d1Var.removeMessages(1001, g47Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, g47Var3), j);
            if (list != null) {
                for (y57 y57Var : list) {
                    try {
                        y57Var.a((g47) this.c);
                    } catch (RemoteException e) {
                        rtd.g("MediaSessionLegacyStub", "Exception in " + ((g47) this.c), e);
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
        ((cx8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        cx8 cx8Var = (cx8) this.d;
        hkb hkbVar = (hkb) this.b;
        if (hkbVar != null) {
            gkb V = cx8Var.e.V(hkbVar.d1);
            hkbVar.d1 = V;
            bsc bscVar = cx8Var.n;
            if (bscVar != null) {
                bscVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        cx8Var.f = i4;
        int i5 = (int) (i2 * f);
        cx8Var.h = i5;
        if (hkbVar != null && (hkbVar.k0 != i4 || hkbVar.l0 != i5)) {
            hkbVar.k0 = i4;
            hkbVar.l0 = i5;
            hkbVar.z();
        }
        cx8Var.a();
        bsc bscVar2 = cx8Var.n;
        if (bscVar2 != null) {
            int i6 = cx8Var.f;
            int i7 = cx8Var.h;
            bscVar2.d = i6;
            bscVar2.e = i7;
            oj4 oj4Var = bscVar2.b;
            if (oj4Var != null) {
                oj4Var.postRunnable(new lj4(oj4Var, i6, i7, (byte) 0));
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

    public final mp5 r() {
        HttpsURLConnection httpsURLConnection;
        b57.v();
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
                return new mp5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override
    public final synchronized void removeLocationUpdates(mq5 mq5Var) {
        x65 x65Var = (x65) ((HashMap) this.b).remove(mq5Var);
        if (x65Var != null) {
            ne4 ne4Var = (ne4) this.c;
            ne4Var.getClass();
            String simpleName = x65.class.getSimpleName();
            raf.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new df6(x65Var, simpleName), 2418).continueWith(qr3.c, mo7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(nq5 nq5Var, mq5 mq5Var) {
        x65 x65Var = (x65) ((HashMap) this.b).remove(mq5Var);
        if (x65Var != null) {
            ne4 ne4Var = (ne4) this.c;
            ne4Var.getClass();
            String simpleName = x65.class.getSimpleName();
            raf.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new df6(x65Var, simpleName), 2418).continueWith(qr3.c, mo7.e);
        }
        x65 x65Var2 = new x65(mq5Var);
        ((HashMap) this.b).put(mq5Var, x65Var2);
        ((ne4) this.c).j(((z65) nq5Var).a, x65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final dq5 t(eq5 eq5Var) {
        InflaterInputStream inflaterInputStream;
        int i = eq5Var.c;
        InputStream inputStream = (nd9) this.b;
        if (eq5Var.d) {
            gm3 gm3Var = (gm3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) gm3Var.b).read(bArr, i2, i - i2);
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
        if (!eq5Var.f) {
            if (eq5Var.e) {
                i = eq5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new dq5(inflaterInputStream, eq5Var.b, i, (gq5) this.c, eq5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 1:
                return ((np3) this.b).a + ":" + ((String) this.c);
            case 12:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                nd9 nd9Var = (nd9) this.b;
                sb.append(nd9Var.b);
                sb.append(", ");
                sb.append(nd9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 15:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 24:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                bo7 bo7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bo7 bo7Var2 = (bo7) obj;
                    if (bo7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(bo7Var2.toString());
                    bo7Var = bo7Var2;
                }
                return sb2.toString();
            case 25:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                xq4 xq4Var = (xq4) this.c;
                String str = "";
                while (true) {
                    xq4Var = (xq4) xq4Var.c;
                    if (xq4Var != null) {
                        Object obj2 = xq4Var.b;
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

    public final int w(nrc nrcVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bo7 bo7Var = (bo7) obj;
            int i3 = bo7Var.d;
            ko7 ko7Var = bo7Var.a;
            int a = ko7Var.a(nrcVar);
            int i4 = a + 4;
            int ordinal = ko7Var.ordinal();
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
                        i4 += bo7Var.a() << 3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue3.x():boolean");
    }

    public final boolean y() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) != null) {
            return true;
        }
        if (!arrayDeque.isEmpty()) {
            String str = (String) arrayDeque.poll();
            str.getClass();
            this.d = str;
            return true;
        }
        do {
            String readLine = ((BufferedReader) this.b).readLine();
            this.d = readLine;
            if (readLine != null) {
                trim = readLine.trim();
                this.d = trim;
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
    public final void f0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l() {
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

    public ue3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ue3(Object obj, Object obj2, Object obj3, byte b, byte b2) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ue3(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj3;
        this.c = obj;
        this.d = obj2;
    }

    public ue3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new HashMap();
                return;
            case 9:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 15:
                this.b = "    ";
                this.c = "type";
                this.d = tk2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public ue3(InputStream inputStream, long j, int i, gq5 gq5Var) {
        this.a = (byte) 12;
        nd9 nd9Var = new nd9(inputStream, j, i);
        this.b = nd9Var;
        this.d = new gm3(nd9Var, (byte) 12);
        this.c = gq5Var;
    }

    public ue3(String str, HashMap hashMap) {
        this.a = (byte) 11;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public ue3(Runnable runnable) {
        this.a = (byte) 20;
        this.d = new CopyOnWriteArrayList();
        this.b = new HashMap();
        this.c = runnable;
    }

    public ue3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 26:
                hs4 hs4Var = new hs4();
                hs4Var.r = yn7.n("video/mp2t");
                hs4Var.s = yn7.n(str);
                this.b = new is4(hs4Var);
                return;
            default:
                xq4 xq4Var = new xq4((byte) 12);
                this.c = xq4Var;
                this.d = xq4Var;
                this.b = str;
                return;
        }
    }

    public ue3(Signature signature) {
        this.a = (byte) 3;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public ue3(Cipher cipher) {
        this.a = (byte) 3;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public ue3(Mac mac) {
        this.a = (byte) 3;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public ue3(byte b, boolean z) {
        this.a = b;
    }

    public ue3(we3 we3Var, vq8 vq8Var) {
        this.a = (byte) 0;
        this.d = we3Var;
        this.b = new HashMap();
        this.c = vq8Var;
    }

    public ue3(z57 z57Var, a67 a67Var, x57 x57Var, g47 g47Var) {
        this.a = (byte) 19;
        this.d = z57Var;
        this.b = a67Var;
        this.c = g47Var;
    }

    public ue3(h65 h65Var, b57 b57Var) {
        this.a = (byte) 7;
        this.d = h65Var;
        this.b = b57Var;
    }

    public ue3(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 10;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
