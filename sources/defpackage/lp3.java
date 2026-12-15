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
public final class lp3 implements z59, ILocationServiceProvider, sw5, vw4, jm1, aj7, i7a, tpc, mg8, lk9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public lp3(wl4 wl4Var, hoc hocVar, wm7 wm7Var) {
        gn7 gn7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 23;
        this.d = wl4Var;
        this.b = new ArrayList();
        wm7 wm7Var2 = wm7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            gn7Var = gn7.ECI;
            if (wm7Var2 == null) {
                break;
            }
            int i4 = wm7Var2.c;
            int i5 = b2 + wm7Var2.d;
            wm7 wm7Var3 = wm7Var2.e;
            int i6 = i3;
            gn7 gn7Var2 = wm7Var2.a;
            if ((gn7Var2 == gn7.BYTE && wm7Var3 == null && i4 != 0) || (wm7Var3 != null && i4 != wm7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (wm7Var3 != null && wm7Var3.a == gn7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.b).add(0, new xm7(this, gn7Var2, wm7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new xm7(this, gn7Var, wm7Var2.b, wm7Var2.c, 0));
            }
            i3 = i;
            wm7Var2 = wm7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = wl4Var.a;
        r74 r74Var = (r74) wl4Var.d;
        if (z2) {
            xm7 xm7Var = (xm7) ((ArrayList) this.b).get(0);
            if (xm7Var != null && xm7Var.a != gn7Var && i7 != 0) {
                ((ArrayList) this.b).add(0, new xm7(this, gn7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((xm7) ((ArrayList) this.b).get(0)).a == gn7Var ? 1 : 0, new xm7(this, gn7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = hocVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = dt8.F(i2);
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
        int w = w(hocVar);
        while (i8 < i9 && !l64.d(w, hoc.c(i8), r74Var)) {
            i8++;
        }
        while (i8 > i && l64.d(w, hoc.c(i8 - 1), r74Var)) {
            i8--;
        }
        this.c = hoc.c(i8);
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
                    sb2.append(wf8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) lp3Var.b).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(wf8.g().f((String) ((ArrayList) lp3Var.b).get(i4)));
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
        h95.p();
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
        nv8 nv8Var = cc0Var.c;
        adler32.update(allocate.putInt(ov8.a(nv8Var)).array());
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
                        b4f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((b1a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ov8.a(nv8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(nv8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(nv8Var)).c;
            Long l2 = l;
            if (set.contains(c3a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(c3a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(c3a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ov8.a(nv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(ub0Var.a(nv8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = b4f.c("JobInfoScheduler");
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
    public final void b(t68 t68Var) {
        long d;
        long j;
        ((e3c) this.c).getClass();
        String str = pmc.a;
        e3c e3cVar = (e3c) this.c;
        synchronized (e3cVar) {
            long j2 = e3cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + e3cVar.b;
            } else {
                d = e3cVar.d();
            }
            j = d;
        }
        long e = ((e3c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            is4 is4Var = (is4) this.b;
            if (e != is4Var.y) {
                hs4 a = is4Var.a();
                a.x = e;
                is4 is4Var2 = new is4(a);
                this.b = is4Var2;
                ((fcc) this.d).g(is4Var2);
            }
            int a2 = t68Var.a();
            ((fcc) this.d).e(a2, t68Var);
            ((fcc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
        this.c = e3cVar;
        vgcVar.a();
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 5);
        this.d = m0;
        m0.g((is4) this.b);
    }

    @Override
    public final void checkLocationSettings(aq5 aq5Var, fw2 fw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((p65) aq5Var).a);
        qe4 qe4Var = (qe4) this.c;
        hk6 hk6Var = new hk6(arrayList, false, false);
        qe4Var.getClass();
        aub b = bub.b();
        b.a = new cjd(hk6Var, (byte) 4);
        b.d = (char) 2426;
        qe4Var.e(0, b.a()).addOnCompleteListener(new m65(fw2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        zmc zmcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (zmcVar = (zmc) this.c) != null) {
            zArr[0] = true;
            zmcVar.a(Boolean.TRUE);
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
            str = ((qga) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new gy8(str2, (anc) this.b, (e) this.c, (zmc) this.d, (byte) 8));
    }

    @Override
    public final Object mo22get() {
        Context context = (Context) ((yw5) this.b).a;
        d03 d03Var = (d03) ((yw5) this.c).a;
        via viaVar = (via) ((z59) this.d).mo22get();
        context.getClass();
        d03Var.getClass();
        viaVar.getClass();
        return in4.a(viaVar, new lx8(new a2(viaVar, (byte) 4), (byte) 7), xpe.a(d03Var), new hn4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(fw2 fw2Var) {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        aub b = bub.b();
        b.a = wle.d;
        b.d = (char) 2414;
        qe4Var.e(0, b.a()).addOnCompleteListener(new m65(fw2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        ap apVar = gk6.a;
        ap apVar2 = qe4.r;
        c65 c65Var = c65.c;
        wo woVar = xo.g;
        this.b = new d65(context, apVar2, woVar, c65Var);
        this.c = new d65(context, apVar2, woVar, c65Var);
    }

    @Override
    public final Object j() {
        return null;
    }

    @Override
    public final void l(Throwable th) {
        v47 v47Var = (v47) this.d;
        pt ptVar = v47Var.h;
        w47 w47Var = (w47) this.b;
        Future future = (Future) ptVar.remove(w47Var);
        v47Var.i.remove(w47Var);
    }

    @Override
    public final void m(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        w37 w37Var = (w37) this.b;
        if (w37Var != null) {
            int i = ((w55) this.d).n.d;
            j37 j37Var = (j37) w37Var.b;
            j37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            j37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final aq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final bq5 onCreateLocationServicesAPI(Context context, xp5 xp5Var, final yp5 yp5Var) {
        List list;
        boolean z;
        mva mvaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? mvaVar2 = new mva(0);
        ?? mvaVar3 = new mva(0);
        Object obj = e65.d;
        by5 by5Var = fid.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = gk6.a;
        l7f.i(apVar, "Api must not be null");
        bq5 bq5Var = null;
        mvaVar3.put(apVar, null);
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
        arrayList.add(new o65(xp5Var));
        arrayList2.add(new h65() {
            @Override
            public final void onConnectionFailed(mv2 mv2Var) {
                ck6 ck6Var = (ck6) yp5.this;
                if (!ck6Var.M) {
                    ck6Var.L = Boolean.FALSE;
                    if (ck6Var.E) {
                        ck6Var.E = false;
                        ck6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        l7f.a("must call addApi() to add at least one API", !mvaVar3.isEmpty());
        lua luaVar = lua.a;
        ap apVar2 = fid.b;
        if (mvaVar3.containsKey(apVar2)) {
            luaVar = (lua) mvaVar3.get(apVar2);
        }
        hh4 hh4Var = new hh4(hashSet, mvaVar2, packageName, name, luaVar);
        Map map = (Map) hh4Var.d;
        mva mvaVar4 = new mva(0);
        mva mvaVar5 = new mva(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) mvaVar3.keySet()).iterator();
        ap apVar3 = null;
        mva mvaVar6 = mvaVar4;
        mva mvaVar7 = mvaVar3;
        while (true) {
            mt mtVar = (mt) it;
            if (mtVar.hasNext()) {
                bq5 bq5Var2 = bq5Var;
                ap apVar4 = (ap) mtVar.next();
                Object obj2 = mvaVar7.get(apVar4);
                if (map.get(apVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                mvaVar6.put(apVar4, Boolean.valueOf(z));
                mva mvaVar8 = mvaVar5;
                ajd ajdVar = new ajd(apVar4, z);
                arrayList3.add(ajdVar);
                Map map2 = map;
                hh4 hh4Var2 = hh4Var;
                Looper looper = mainLooper;
                ap apVar5 = apVar3;
                mva mvaVar9 = mvaVar6;
                mva mvaVar10 = mvaVar7;
                z55 a = apVar4.a.a(context2, looper, hh4Var2, obj2, ajdVar, ajdVar);
                mvaVar8.put(apVar4.b, a);
                z55 z55Var = a;
                z55Var.getClass();
                if (z55Var instanceof tjd) {
                    if (apVar5 == null) {
                        mainLooper = looper;
                        hh4Var = hh4Var2;
                        mvaVar5 = mvaVar8;
                        apVar3 = apVar4;
                        map = map2;
                        mvaVar = mvaVar9;
                        z2 = false;
                        z3 = true;
                        bq5Var = bq5Var2;
                    } else {
                        String str = apVar4.c;
                        String str2 = apVar5.c;
                        trb.b(e37.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return bq5Var2;
                    }
                } else {
                    bq5Var = bq5Var2;
                    mainLooper = looper;
                    hh4Var = hh4Var2;
                    mvaVar5 = mvaVar8;
                    apVar3 = apVar5;
                    map = map2;
                    mvaVar = mvaVar9;
                    z2 = false;
                    z3 = true;
                }
                mvaVar7 = mvaVar10;
                mvaVar6 = mvaVar;
            } else {
                hh4 hh4Var3 = hh4Var;
                pt ptVar = mvaVar6;
                pt ptVar2 = mvaVar5;
                ap apVar6 = apVar3;
                bq5 bq5Var3 = bq5Var;
                Looper looper2 = mainLooper;
                if (apVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = apVar6.c;
                    if (!equals) {
                        trb.b(jo4.x("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return bq5Var3;
                    }
                }
                ehd ehdVar = new ehd(context2, new ReentrantLock(), looper2, hh4Var3, ptVar, arrayList, arrayList2, ptVar2, ehd.i(ptVar2.values(), true), arrayList3);
                Set set = i65.a;
                synchronized (set) {
                    set.add(ehdVar);
                }
                yl4 yl4Var = new yl4((byte) 6, false);
                yl4Var.b = ehdVar;
                return yl4Var;
            }
        }
    }

    @Override
    public final void onError(vpc vpcVar, Exception exc) {
        gkb gkbVar = ((kv8) this.d).O;
        if (gkbVar != null) {
            gkbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        gib gibVar = (gib) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        kv8 kv8Var = (kv8) this.d;
        v10 v10Var = kv8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = kv8Var.f;
            int i2 = kv8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            hy4 hy4Var = (hy4) v10Var.c;
            if (hy4Var != null) {
                hy4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            kv8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = kv8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (gibVar.M0 == kv8Var.a) {
                    gibVar.M0 = null;
                }
                kv8Var.a = null;
                kv8Var.invalidate();
                return;
            }
            return;
        }
        voc vocVar = kv8Var.n;
        if (vocVar != null) {
            if (v10Var == null || !v10Var.g) {
                vocVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new fl8(this, gibVar, (byte) 11)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        kv8 kv8Var = (kv8) this.d;
        vpc vpcVar = kv8Var.e;
        if (vpcVar == null) {
            return;
        }
        boolean c0 = vpcVar.c0();
        iv8 iv8Var = kv8Var.L;
        if (c0) {
            bm.f3(iv8Var);
        } else {
            bm.r(iv8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        z27 z27Var = (z27) obj;
        Future future = (Future) ((v47) this.d).h.remove((w47) this.b);
        List<u47> list = (List) ((v47) this.d).i.remove((w47) this.b);
        if (!((v47) this.d).j.i() && z27Var != null) {
            w37 w37Var = ((v47) this.d).g;
            b37 b37Var = (b37) this.c;
            w37Var.d(b37Var.a, b37Var, z27Var.a, z27Var.b);
            e47 e47Var = ((v47) this.d).j;
            b37 b37Var2 = (b37) this.c;
            if (!e47Var.x || !e47.j(b37Var2)) {
                e47Var.e.getClass();
            }
            v47 v47Var = (v47) this.d;
            d1 d1Var = v47Var.m;
            b37 b37Var3 = (b37) this.c;
            long j = v47Var.t;
            d1Var.removeMessages(1001, b37Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, b37Var3), j);
            if (list != null) {
                for (u47 u47Var : list) {
                    try {
                        u47Var.a((b37) this.c);
                    } catch (RemoteException e) {
                        lqd.g("MediaSessionLegacyStub", "Exception in " + ((b37) this.c), e);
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
        ((kv8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        kv8 kv8Var = (kv8) this.d;
        gib gibVar = (gib) this.b;
        if (gibVar != null) {
            fib V = kv8Var.e.V(gibVar.d1);
            gibVar.d1 = V;
            voc vocVar = kv8Var.n;
            if (vocVar != null) {
                vocVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        kv8Var.f = i4;
        int i5 = (int) (i2 * f);
        kv8Var.h = i5;
        if (gibVar != null && (gibVar.k0 != i4 || gibVar.l0 != i5)) {
            gibVar.k0 = i4;
            gibVar.l0 = i5;
            gibVar.z();
        }
        kv8Var.a();
        voc vocVar2 = kv8Var.n;
        if (vocVar2 != null) {
            int i6 = kv8Var.f;
            int i7 = kv8Var.h;
            vocVar2.d = i6;
            vocVar2.e = i7;
            sj4 sj4Var = vocVar2.b;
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

    public final zo5 r() {
        HttpsURLConnection httpsURLConnection;
        w37.w();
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
                return new zo5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override
    public final synchronized void removeLocationUpdates(zp5 zp5Var) {
        n65 n65Var = (n65) ((HashMap) this.d).remove(zp5Var);
        if (n65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = n65.class.getSimpleName();
            l7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new pe6(n65Var, simpleName), 2418).continueWith(nr3.c, in7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(aq5 aq5Var, zp5 zp5Var) {
        n65 n65Var = (n65) ((HashMap) this.d).remove(zp5Var);
        if (n65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = n65.class.getSimpleName();
            l7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new pe6(n65Var, simpleName), 2418).continueWith(nr3.c, in7.e);
        }
        n65 n65Var2 = new n65(zp5Var);
        ((HashMap) this.d).put(zp5Var, n65Var2);
        ((qe4) this.b).j(((p65) aq5Var).a, n65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final qp5 t(rp5 rp5Var) {
        InflaterInputStream inflaterInputStream;
        int i = rp5Var.c;
        InputStream inputStream = (pb9) this.b;
        if (rp5Var.d) {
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
        if (!rp5Var.f) {
            if (rp5Var.e) {
                i = rp5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new qp5(inflaterInputStream, rp5Var.b, i, (tp5) this.c, rp5Var);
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
                pb9 pb9Var = (pb9) this.b;
                sb.append(pb9Var.b);
                sb.append(", ");
                sb.append(pb9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 23:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                xm7 xm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xm7 xm7Var2 = (xm7) obj;
                    if (xm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(xm7Var2.toString());
                    xm7Var = xm7Var2;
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

    public final int w(hoc hocVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xm7 xm7Var = (xm7) obj;
            int i3 = xm7Var.d;
            gn7 gn7Var = xm7Var.a;
            int a = gn7Var.a(hocVar);
            int i4 = a + 4;
            int ordinal = gn7Var.ordinal();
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
                        i4 += xm7Var.a() << 3;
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

    public lp3(InputStream inputStream, long j, int i, tp5 tp5Var) {
        this.a = (byte) 11;
        pb9 pb9Var = new pb9(inputStream, j, i);
        this.b = pb9Var;
        this.d = new yl4(pb9Var, (byte) 9);
        this.c = tp5Var;
    }

    public lp3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public lp3(FirebaseMessagingService firebaseMessagingService, uz6 uz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = uz6Var;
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
                hs4Var.r = um7.n("video/mp2t");
                hs4Var.s = um7.n(str);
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

    public lp3(v47 v47Var, w47 w47Var, t47 t47Var, b37 b37Var) {
        this.a = (byte) 18;
        this.d = v47Var;
        this.b = w47Var;
        this.c = b37Var;
    }
}
