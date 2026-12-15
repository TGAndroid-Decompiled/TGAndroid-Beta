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
public final class lp3 implements b69, ILocationServiceProvider, uw5, xw4, jm1, cj7, k7a, vpc, og8, nk9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public lp3(wl4 wl4Var, koc kocVar, ym7 ym7Var) {
        in7 in7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 23;
        this.d = wl4Var;
        this.b = new ArrayList();
        ym7 ym7Var2 = ym7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            in7Var = in7.ECI;
            if (ym7Var2 == null) {
                break;
            }
            int i4 = ym7Var2.c;
            int i5 = b2 + ym7Var2.d;
            ym7 ym7Var3 = ym7Var2.e;
            int i6 = i3;
            in7 in7Var2 = ym7Var2.a;
            if ((in7Var2 == in7.BYTE && ym7Var3 == null && i4 != 0) || (ym7Var3 != null && i4 != ym7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (ym7Var3 != null && ym7Var3.a == in7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var2, ym7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var, ym7Var2.b, ym7Var2.c, 0));
            }
            i3 = i;
            ym7Var2 = ym7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = wl4Var.a;
        r74 r74Var = (r74) wl4Var.d;
        if (z2) {
            zm7 zm7Var = (zm7) ((ArrayList) this.b).get(0);
            if (zm7Var != null && zm7Var.a != in7Var && i7 != 0) {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((zm7) ((ArrayList) this.b).get(0)).a == in7Var ? 1 : 0, new zm7(this, in7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = kocVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = ft8.F(i2);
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
        int w = w(kocVar);
        while (i8 < i9 && !l64.d(w, koc.c(i8), r74Var)) {
            i8++;
        }
        while (i8 > i && l64.d(w, koc.c(i8 - 1), r74Var)) {
            i8--;
        }
        this.c = koc.c(i8);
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
            lp3 lp3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            lp3Var = new lp3((byte) 21, z2);
                            lp3Var.b = new ArrayList();
                            lp3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && lp3Var != null) {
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
                        if (strArr.length >= 2 && lp3Var != null) {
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
                                lp3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.j1((String) lp3Var.c))) != null && I.length != 0) {
                                    lp3Var.c = new String(I, str4);
                                }
                                lp3Var.c = ((String) lp3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) lp3Var.d).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) lp3Var.b).add(str5);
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
                cg4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) lp3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) lp3Var.d).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(yf8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) lp3Var.b).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(yf8.g().f((String) ((ArrayList) lp3Var.b).get(i4)));
            }
            if (!TextUtils.isEmpty((String) lp3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) lp3Var.c);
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
        return jo4.x(str, "?", sb2);
    }

    public final String A() {
        if (y()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        j95.p();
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
        pv8 pv8Var = cc0Var.c;
        adler32.update(allocate.putInt(qv8.a(pv8Var)).array());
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
                        d4f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((d1a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(qv8.a(pv8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(pv8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(pv8Var)).c;
            Long l2 = l;
            if (set.contains(e3a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(e3a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(e3a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", qv8.a(pv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(ub0Var.a(pv8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = d4f.c("JobInfoScheduler");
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
    public final void b(v68 v68Var) {
        long d;
        long j;
        ((g3c) this.c).getClass();
        String str = smc.a;
        g3c g3cVar = (g3c) this.c;
        synchronized (g3cVar) {
            long j2 = g3cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + g3cVar.b;
            } else {
                d = g3cVar.d();
            }
            j = d;
        }
        long e = ((g3c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            is4 is4Var = (is4) this.b;
            if (e != is4Var.y) {
                hs4 a = is4Var.a();
                a.x = e;
                is4 is4Var2 = new is4(a);
                this.b = is4Var2;
                ((hcc) this.d).g(is4Var2);
            }
            int a2 = v68Var.a();
            ((hcc) this.d).e(a2, v68Var);
            ((hcc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
        this.c = g3cVar;
        xgcVar.a();
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 5);
        this.d = m0;
        m0.g((is4) this.b);
    }

    @Override
    public final void checkLocationSettings(cq5 cq5Var, fw2 fw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((r65) cq5Var).a);
        qe4 qe4Var = (qe4) this.c;
        jk6 jk6Var = new jk6(arrayList, false, false);
        qe4Var.getClass();
        dub b = eub.b();
        b.a = new ejd(jk6Var, (byte) 4);
        b.d = (char) 2426;
        qe4Var.e(0, b.a()).addOnCompleteListener(new o65(fw2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        cnc cncVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (cncVar = (cnc) this.c) != null) {
            zArr[0] = true;
            cncVar.a(Boolean.TRUE);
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
            str = ((sga) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new iy8(str2, (dnc) this.b, (e) this.c, (cnc) this.d, (byte) 8));
    }

    @Override
    public final Object mo22get() {
        Context context = (Context) ((ax5) this.b).a;
        d03 d03Var = (d03) ((ax5) this.c).a;
        xia xiaVar = (xia) ((b69) this.d).mo22get();
        context.getClass();
        d03Var.getClass();
        xiaVar.getClass();
        return in4.a(xiaVar, new nx8(new a2(xiaVar, (byte) 4), (byte) 7), zpe.a(d03Var), new hn4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(fw2 fw2Var) {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        dub b = eub.b();
        b.a = yle.d;
        b.d = (char) 2414;
        qe4Var.e(0, b.a()).addOnCompleteListener(new o65(fw2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        ap apVar = ik6.a;
        ap apVar2 = qe4.r;
        e65 e65Var = e65.c;
        wo woVar = xo.g;
        this.b = new f65(context, apVar2, woVar, e65Var);
        this.c = new f65(context, apVar2, woVar, e65Var);
    }

    @Override
    public final Object j() {
        return null;
    }

    @Override
    public final void l(Throwable th) {
        x47 x47Var = (x47) this.d;
        pt ptVar = x47Var.h;
        y47 y47Var = (y47) this.b;
        Future future = (Future) ptVar.remove(y47Var);
        x47Var.i.remove(y47Var);
    }

    @Override
    public final void m(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        y37 y37Var = (y37) this.b;
        if (y37Var != null) {
            int i = ((y55) this.d).n.d;
            l37 l37Var = (l37) y37Var.b;
            l37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            l37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final cq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final dq5 onCreateLocationServicesAPI(Context context, zp5 zp5Var, final aq5 aq5Var) {
        List list;
        boolean z;
        ova ovaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? ovaVar2 = new ova(0);
        ?? ovaVar3 = new ova(0);
        Object obj = g65.d;
        dy5 dy5Var = hid.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = ik6.a;
        n7f.i(apVar, "Api must not be null");
        dq5 dq5Var = null;
        ovaVar3.put(apVar, null);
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
        arrayList.add(new q65(zp5Var));
        arrayList2.add(new j65() {
            @Override
            public final void onConnectionFailed(mv2 mv2Var) {
                ek6 ek6Var = (ek6) aq5.this;
                if (!ek6Var.M) {
                    ek6Var.L = Boolean.FALSE;
                    if (ek6Var.E) {
                        ek6Var.E = false;
                        ek6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        n7f.a("must call addApi() to add at least one API", !ovaVar3.isEmpty());
        nua nuaVar = nua.a;
        ap apVar2 = hid.b;
        if (ovaVar3.containsKey(apVar2)) {
            nuaVar = (nua) ovaVar3.get(apVar2);
        }
        hh4 hh4Var = new hh4(hashSet, ovaVar2, packageName, name, nuaVar);
        Map map = (Map) hh4Var.d;
        ova ovaVar4 = new ova(0);
        ova ovaVar5 = new ova(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) ovaVar3.keySet()).iterator();
        ap apVar3 = null;
        ova ovaVar6 = ovaVar4;
        ova ovaVar7 = ovaVar3;
        while (true) {
            mt mtVar = (mt) it;
            if (mtVar.hasNext()) {
                dq5 dq5Var2 = dq5Var;
                ap apVar4 = (ap) mtVar.next();
                Object obj2 = ovaVar7.get(apVar4);
                if (map.get(apVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                ovaVar6.put(apVar4, Boolean.valueOf(z));
                ova ovaVar8 = ovaVar5;
                cjd cjdVar = new cjd(apVar4, z);
                arrayList3.add(cjdVar);
                Map map2 = map;
                hh4 hh4Var2 = hh4Var;
                Looper looper = mainLooper;
                ap apVar5 = apVar3;
                ova ovaVar9 = ovaVar6;
                ova ovaVar10 = ovaVar7;
                b65 a = apVar4.a.a(context2, looper, hh4Var2, obj2, cjdVar, cjdVar);
                ovaVar8.put(apVar4.b, a);
                b65 b65Var = a;
                b65Var.getClass();
                if (b65Var instanceof vjd) {
                    if (apVar5 == null) {
                        mainLooper = looper;
                        hh4Var = hh4Var2;
                        ovaVar5 = ovaVar8;
                        apVar3 = apVar4;
                        map = map2;
                        ovaVar = ovaVar9;
                        z2 = false;
                        z3 = true;
                        dq5Var = dq5Var2;
                    } else {
                        String str = apVar4.c;
                        String str2 = apVar5.c;
                        vrb.b(g37.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return dq5Var2;
                    }
                } else {
                    dq5Var = dq5Var2;
                    mainLooper = looper;
                    hh4Var = hh4Var2;
                    ovaVar5 = ovaVar8;
                    apVar3 = apVar5;
                    map = map2;
                    ovaVar = ovaVar9;
                    z2 = false;
                    z3 = true;
                }
                ovaVar7 = ovaVar10;
                ovaVar6 = ovaVar;
            } else {
                hh4 hh4Var3 = hh4Var;
                pt ptVar = ovaVar6;
                pt ptVar2 = ovaVar5;
                ap apVar6 = apVar3;
                dq5 dq5Var3 = dq5Var;
                Looper looper2 = mainLooper;
                if (apVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = apVar6.c;
                    if (!equals) {
                        vrb.b(jo4.x("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return dq5Var3;
                    }
                }
                ghd ghdVar = new ghd(context2, new ReentrantLock(), looper2, hh4Var3, ptVar, arrayList, arrayList2, ptVar2, ghd.i(ptVar2.values(), true), arrayList3);
                Set set = k65.a;
                synchronized (set) {
                    set.add(ghdVar);
                }
                yl4 yl4Var = new yl4((byte) 6, false);
                yl4Var.b = ghdVar;
                return yl4Var;
            }
        }
    }

    @Override
    public final void onError(xpc xpcVar, Exception exc) {
        ikb ikbVar = ((mv8) this.d).O;
        if (ikbVar != null) {
            ikbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        iib iibVar = (iib) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        mv8 mv8Var = (mv8) this.d;
        v10 v10Var = mv8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = mv8Var.f;
            int i2 = mv8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            jy4 jy4Var = (jy4) v10Var.c;
            if (jy4Var != null) {
                jy4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            mv8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = mv8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (iibVar.M0 == mv8Var.a) {
                    iibVar.M0 = null;
                }
                mv8Var.a = null;
                mv8Var.invalidate();
                return;
            }
            return;
        }
        xoc xocVar = mv8Var.n;
        if (xocVar != null) {
            if (v10Var == null || !v10Var.g) {
                xocVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new hl8(this, iibVar, (byte) 11)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        mv8 mv8Var = (mv8) this.d;
        xpc xpcVar = mv8Var.e;
        if (xpcVar == null) {
            return;
        }
        boolean c0 = xpcVar.c0();
        kv8 kv8Var = mv8Var.L;
        if (c0) {
            bm.f3(kv8Var);
        } else {
            bm.r(kv8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        b37 b37Var = (b37) obj;
        Future future = (Future) ((x47) this.d).h.remove((y47) this.b);
        List<w47> list = (List) ((x47) this.d).i.remove((y47) this.b);
        if (!((x47) this.d).j.i() && b37Var != null) {
            y37 y37Var = ((x47) this.d).g;
            d37 d37Var = (d37) this.c;
            y37Var.d(d37Var.a, d37Var, b37Var.a, b37Var.b);
            g47 g47Var = ((x47) this.d).j;
            d37 d37Var2 = (d37) this.c;
            if (!g47Var.x || !g47.j(d37Var2)) {
                g47Var.e.getClass();
            }
            x47 x47Var = (x47) this.d;
            d1 d1Var = x47Var.m;
            d37 d37Var3 = (d37) this.c;
            long j = x47Var.t;
            d1Var.removeMessages(1001, d37Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, d37Var3), j);
            if (list != null) {
                for (w47 w47Var : list) {
                    try {
                        w47Var.a((d37) this.c);
                    } catch (RemoteException e) {
                        nqd.g("MediaSessionLegacyStub", "Exception in " + ((d37) this.c), e);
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
        ((mv8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        mv8 mv8Var = (mv8) this.d;
        iib iibVar = (iib) this.b;
        if (iibVar != null) {
            hib V = mv8Var.e.V(iibVar.d1);
            iibVar.d1 = V;
            xoc xocVar = mv8Var.n;
            if (xocVar != null) {
                xocVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        mv8Var.f = i4;
        int i5 = (int) (i2 * f);
        mv8Var.h = i5;
        if (iibVar != null && (iibVar.k0 != i4 || iibVar.l0 != i5)) {
            iibVar.k0 = i4;
            iibVar.l0 = i5;
            iibVar.z();
        }
        mv8Var.a();
        xoc xocVar2 = mv8Var.n;
        if (xocVar2 != null) {
            int i6 = mv8Var.f;
            int i7 = mv8Var.h;
            xocVar2.d = i6;
            xocVar2.e = i7;
            sj4 sj4Var = xocVar2.b;
            if (sj4Var != null) {
                sj4Var.postRunnable(new oj4(sj4Var, i6, i7, (byte) 0));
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

    public final bp5 r() {
        HttpsURLConnection httpsURLConnection;
        y37.w();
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
                return new bp5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override
    public final synchronized void removeLocationUpdates(bq5 bq5Var) {
        p65 p65Var = (p65) ((HashMap) this.d).remove(bq5Var);
        if (p65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = p65.class.getSimpleName();
            n7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new re6(p65Var, simpleName), 2418).continueWith(nr3.c, kn7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(cq5 cq5Var, bq5 bq5Var) {
        p65 p65Var = (p65) ((HashMap) this.d).remove(bq5Var);
        if (p65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = p65.class.getSimpleName();
            n7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new re6(p65Var, simpleName), 2418).continueWith(nr3.c, kn7.e);
        }
        p65 p65Var2 = new p65(bq5Var);
        ((HashMap) this.d).put(bq5Var, p65Var2);
        ((qe4) this.b).j(((r65) cq5Var).a, p65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final sp5 t(tp5 tp5Var) {
        InflaterInputStream inflaterInputStream;
        int i = tp5Var.c;
        InputStream inputStream = (rb9) this.b;
        if (tp5Var.d) {
            yl4 yl4Var = (yl4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u61) yl4Var.b).read(bArr, i2, i - i2);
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
        if (!tp5Var.f) {
            if (tp5Var.e) {
                i = tp5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new sp5(inflaterInputStream, tp5Var.b, i, (vp5) this.c, tp5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((jp3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                rb9 rb9Var = (rb9) this.b;
                sb.append(rb9Var.b);
                sb.append(", ");
                sb.append(rb9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 23:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                zm7 zm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zm7 zm7Var2 = (zm7) obj;
                    if (zm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(zm7Var2.toString());
                    zm7Var = zm7Var2;
                }
                return sb2.toString();
            case 24:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                yt4 yt4Var = (yt4) this.b;
                String str = "";
                while (true) {
                    yt4Var = (yt4) yt4Var.c;
                    if (yt4Var != null) {
                        Object obj2 = yt4Var.b;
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

    public final int w(koc kocVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zm7 zm7Var = (zm7) obj;
            int i3 = zm7Var.d;
            in7 in7Var = zm7Var.a;
            int a = in7Var.a(kocVar);
            int i4 = a + 4;
            int ordinal = in7Var.ordinal();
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
                        i4 += zm7Var.a() << 3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp3.x():boolean");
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
    public final void k() {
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

    public lp3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public lp3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public lp3(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public lp3(byte b) {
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

    public lp3(InputStream inputStream, long j, int i, vp5 vp5Var) {
        this.a = (byte) 11;
        rb9 rb9Var = new rb9(inputStream, j, i);
        this.b = rb9Var;
        this.d = new yl4(rb9Var, (byte) 9);
        this.c = vp5Var;
    }

    public lp3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public lp3(FirebaseMessagingService firebaseMessagingService, wz6 wz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = wz6Var;
    }

    public lp3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public lp3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                hs4 hs4Var = new hs4();
                hs4Var.r = wm7.n("video/mp2t");
                hs4Var.s = wm7.n(str);
                this.b = new is4(hs4Var);
                return;
            default:
                yt4 yt4Var = new yt4((byte) 11, false);
                this.b = yt4Var;
                this.d = yt4Var;
                this.c = str;
                return;
        }
    }

    public lp3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public lp3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public lp3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public lp3(byte b, boolean z) {
        this.a = b;
    }

    public lp3(x47 x47Var, y47 y47Var, v47 v47Var, d37 d37Var) {
        this.a = (byte) 18;
        this.d = x47Var;
        this.b = y47Var;
        this.c = d37Var;
    }
}
