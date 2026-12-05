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
public final class oo3 implements k39, ILocationServiceProvider, ku5, xv4, zg7, e5a, zmc, de8, zh9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public oo3(bl4 bl4Var, nlc nlcVar, wk7 wk7Var) {
        gl7 gl7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = bl4Var;
        this.d = new ArrayList();
        wk7 wk7Var2 = wk7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            gl7Var = gl7.ECI;
            if (wk7Var2 == null) {
                break;
            }
            int i4 = wk7Var2.c;
            int i5 = b2 + wk7Var2.d;
            wk7 wk7Var3 = wk7Var2.e;
            int i6 = i3;
            gl7 gl7Var2 = wk7Var2.a;
            if ((gl7Var2 == gl7.BYTE && wk7Var3 == null && i4 != 0) || (wk7Var3 != null && i4 != wk7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (wk7Var3 != null && wk7Var3.a == gl7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var2, wk7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var, wk7Var2.b, wk7Var2.c, 0));
            }
            i3 = i;
            wk7Var2 = wk7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = bl4Var.a;
        t64 t64Var = (t64) bl4Var.d;
        if (z2) {
            xk7 xk7Var = (xk7) ((ArrayList) this.d).get(0);
            if (xk7Var != null && xk7Var.a != gl7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((xk7) ((ArrayList) this.d).get(0)).a == gl7Var ? 1 : 0, new xk7(this, gl7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = nlcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = xq8.F(i2);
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
        int x = x(nlcVar);
        while (i8 < i9 && !o54.d(x, nlc.c(i8), t64Var)) {
            i8++;
        }
        while (i8 > i && o54.d(x, nlc.c(i8 - 1), t64Var)) {
            i8--;
        }
        this.b = nlc.c(i8);
    }

    public static StringBuilder C(String str) {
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
                ef4.g(e, true);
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
                    sb2.append(nd8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) oo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(nd8.g().f((String) ((ArrayList) oo3Var.d).get(i4)));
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
        return wx6.o(str, "?", sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String B() {
        if (z()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        ea5.o();
        return null;
    }

    public final void D(al9 al9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(al9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) al9Var, (al9) serializable);
    }

    public final void E(rb0 rb0Var, int i, boolean z) {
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
        gt8 gt8Var = rb0Var.c;
        adler32.update(allocate.putInt(ht8.a(gt8Var)).array());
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
                        b1f.a(rb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((uy9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ht8.a(gt8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(jb0Var.a(gt8Var, longValue, i));
            Set set = ((kb0) jb0Var.b.get(gt8Var)).c;
            Long l2 = l;
            if (set.contains(v0a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(v0a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(v0a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ht8.a(gt8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(jb0Var.a(gt8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = rb0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = b1f.c("JobInfoScheduler");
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
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    @Override
    public final void b(l48 l48Var) {
        long d;
        long j;
        ((h0c) this.c).getClass();
        String str = wjc.a;
        h0c h0cVar = (h0c) this.c;
        synchronized (h0cVar) {
            long j2 = h0cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + h0cVar.b;
            } else {
                d = h0cVar.d();
            }
            j = d;
        }
        long e = ((h0c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            mr4 mr4Var = (mr4) this.b;
            if (e != mr4Var.y) {
                lr4 a = mr4Var.a();
                a.x = e;
                mr4 mr4Var2 = new mr4(a);
                this.b = mr4Var2;
                ((j9c) this.d).g(mr4Var2);
            }
            int a2 = l48Var.a();
            ((j9c) this.d).e(a2, l48Var);
            ((j9c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.c = h0cVar;
        ydcVar.a();
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 5);
        this.d = e0;
        e0.g((mr4) this.b);
    }

    @Override
    public final void checkLocationSettings(tn5 tn5Var, lv2 lv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((m45) tn5Var).a);
        sd4 sd4Var = (sd4) this.c;
        zh6 zh6Var = new zh6(arrayList, false, false);
        sd4Var.getClass();
        grb b = hrb.b();
        b.a = new hkd(zh6Var, (byte) 2);
        b.d = (char) 2426;
        sd4Var.e(0, b.a()).addOnCompleteListener(new j45(lv2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        fkc fkcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (fkcVar = (fkc) this.c) != null) {
            zArr[0] = true;
            fkcVar.a(Boolean.TRUE);
        }
        pl.f3(new i((c41) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo4get() {
        Context context = (Context) ((ru5) this.b).a;
        jz2 jz2Var = (jz2) ((ru5) this.c).a;
        jga jgaVar = (jga) ((k39) this.d).mo4get();
        context.getClass();
        jz2Var.getClass();
        jgaVar.getClass();
        return lm4.a(jgaVar, new e59(new a2(jgaVar, (byte) 4), (byte) 4), wme.a(jz2Var), new km4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(lv2 lv2Var) {
        sd4 sd4Var = (sd4) this.b;
        sd4Var.getClass();
        grb b = hrb.b();
        b.a = aje.d;
        b.d = (char) 2414;
        sd4Var.e(0, b.a()).addOnCompleteListener(new j45(lv2Var, (byte) 0));
    }

    @Override
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override
    public final void i(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((jea) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new bw8(str2, (gkc) this.b, (e) this.c, (fkc) this.d, (byte) 7));
    }

    @Override
    public final void init(Context context) {
        no noVar = yh6.a;
        no noVar2 = sd4.r;
        z35 z35Var = z35.c;
        jo joVar = ko.g;
        this.b = new a45(context, noVar2, joVar, z35Var);
        this.c = new a45(context, noVar2, joVar, z35Var);
    }

    @Override
    public final void j(Throwable th) {
        y27 y27Var = (y27) this.d;
        ct ctVar = y27Var.h;
        z27 z27Var = (z27) this.b;
        Future future = (Future) ctVar.remove(z27Var);
        y27Var.i.remove(z27Var);
    }

    @Override
    public final Object k() {
        return null;
    }

    @Override
    public final void l(boolean z) {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    public final void o() {
        z17 z17Var = (z17) this.b;
        if (z17Var != null) {
            int i = ((t35) this.d).n.d;
            m17 m17Var = (m17) z17Var.b;
            m17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            m17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final tn5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final un5 onCreateLocationServicesAPI(Context context, qn5 qn5Var, final rn5 rn5Var) {
        List list;
        boolean z;
        xsa xsaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? xsaVar2 = new xsa(0);
        ?? xsaVar3 = new xsa(0);
        Object obj = b45.d;
        vv5 vv5Var = kfd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        no noVar = yh6.a;
        n4f.i(noVar, "Api must not be null");
        un5 un5Var = null;
        xsaVar3.put(noVar, null);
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
        arrayList.add(new l45(qn5Var));
        arrayList2.add(new e45() {
            @Override
            public final void onConnectionFailed(su2 su2Var) {
                uh6 uh6Var = (uh6) rn5.this;
                if (!uh6Var.M) {
                    uh6Var.L = Boolean.FALSE;
                    if (uh6Var.E) {
                        uh6Var.E = false;
                        uh6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        n4f.a("must call addApi() to add at least one API", !xsaVar3.isEmpty());
        wra wraVar = wra.a;
        no noVar2 = kfd.b;
        if (xsaVar3.containsKey(noVar2)) {
            wraVar = (wra) xsaVar3.get(noVar2);
        }
        jg4 jg4Var = new jg4(hashSet, xsaVar2, packageName, name, wraVar);
        Map map = (Map) jg4Var.d;
        xsa xsaVar4 = new xsa(0);
        xsa xsaVar5 = new xsa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((at) xsaVar3.keySet()).iterator();
        no noVar3 = null;
        xsa xsaVar6 = xsaVar4;
        xsa xsaVar7 = xsaVar3;
        while (true) {
            zs zsVar = (zs) it;
            if (zsVar.hasNext()) {
                un5 un5Var2 = un5Var;
                no noVar4 = (no) zsVar.next();
                Object obj2 = xsaVar7.get(noVar4);
                if (map.get(noVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                xsaVar6.put(noVar4, Boolean.valueOf(z));
                xsa xsaVar8 = xsaVar5;
                fgd fgdVar = new fgd(noVar4, z);
                arrayList3.add(fgdVar);
                Map map2 = map;
                jg4 jg4Var2 = jg4Var;
                Looper looper = mainLooper;
                no noVar5 = noVar3;
                xsa xsaVar9 = xsaVar6;
                xsa xsaVar10 = xsaVar7;
                w35 a = noVar4.a.a(context2, looper, jg4Var2, obj2, fgdVar, fgdVar);
                xsaVar8.put(noVar4.b, a);
                w35 w35Var = a;
                w35Var.getClass();
                if (w35Var instanceof xgd) {
                    if (noVar5 == null) {
                        mainLooper = looper;
                        jg4Var = jg4Var2;
                        xsaVar5 = xsaVar8;
                        noVar3 = noVar4;
                        map = map2;
                        xsaVar = xsaVar9;
                        z2 = false;
                        z3 = true;
                        un5Var = un5Var2;
                    } else {
                        String str = noVar4.c;
                        String str2 = noVar5.c;
                        xob.c(wx6.p(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return un5Var2;
                    }
                } else {
                    un5Var = un5Var2;
                    mainLooper = looper;
                    jg4Var = jg4Var2;
                    xsaVar5 = xsaVar8;
                    noVar3 = noVar5;
                    map = map2;
                    xsaVar = xsaVar9;
                    z2 = false;
                    z3 = true;
                }
                xsaVar7 = xsaVar10;
                xsaVar6 = xsaVar;
            } else {
                jg4 jg4Var3 = jg4Var;
                ct ctVar = xsaVar6;
                ct ctVar2 = xsaVar5;
                no noVar6 = noVar3;
                un5 un5Var3 = un5Var;
                Looper looper2 = mainLooper;
                if (noVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = noVar6.c;
                    if (!equals) {
                        xob.c(wx6.o("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return un5Var3;
                    }
                }
                jed jedVar = new jed(context2, new ReentrantLock(), looper2, jg4Var3, ctVar, arrayList, arrayList2, ctVar2, jed.f(ctVar2.values(), true), arrayList3);
                Set set = f45.a;
                synchronized (set) {
                    set.add(jedVar);
                }
                qj4 qj4Var = new qj4((byte) 5, false);
                qj4Var.b = jedVar;
                return qj4Var;
            }
        }
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
        khb khbVar = ((dt8) this.d).O;
        if (khbVar != null) {
            khbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        lfb lfbVar = (lfb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        dt8 dt8Var = (dt8) this.d;
        m10 m10Var = dt8Var.I;
        if (m10Var != null && m10Var.g) {
            int i = dt8Var.f;
            int i2 = dt8Var.h;
            m10Var.d = true;
            m10Var.e = i;
            m10Var.f = i2;
            ix4 ix4Var = (ix4) m10Var.c;
            if (ix4Var != null) {
                ix4Var.a(Integer.valueOf(i), Integer.valueOf(m10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            dt8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = dt8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (lfbVar.M0 == dt8Var.a) {
                    lfbVar.M0 = null;
                }
                dt8Var.a = null;
                dt8Var.invalidate();
                return;
            }
            return;
        }
        amc amcVar = dt8Var.n;
        if (amcVar != null) {
            if (m10Var == null || !m10Var.g) {
                amcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new ro8(this, lfbVar, (byte) 7)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.d;
        bnc bncVar = dt8Var.e;
        if (bncVar == null) {
            return;
        }
        boolean c0 = bncVar.c0();
        bt8 bt8Var = dt8Var.L;
        if (c0) {
            pl.e3(bt8Var);
        } else {
            pl.r(bt8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        d17 d17Var = (d17) obj;
        Future future = (Future) ((y27) this.d).h.remove((z27) this.b);
        List<x27> list = (List) ((y27) this.d).i.remove((z27) this.b);
        if (!((y27) this.d).j.i() && d17Var != null) {
            z17 z17Var = ((y27) this.d).g;
            f17 f17Var = (f17) this.c;
            z17Var.e(f17Var.a, f17Var, d17Var.a, d17Var.b);
            g27 g27Var = ((y27) this.d).j;
            f17 f17Var2 = (f17) this.c;
            if (!g27Var.x || !g27.j(f17Var2)) {
                g27Var.e.getClass();
            }
            y27 y27Var = (y27) this.d;
            d1 d1Var = y27Var.m;
            f17 f17Var3 = (f17) this.c;
            long j = y27Var.t;
            d1Var.removeMessages(1001, f17Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, f17Var3), j);
            if (list != null) {
                for (x27 x27Var : list) {
                    try {
                        x27Var.a((f17) this.c);
                    } catch (RemoteException e) {
                        qnd.g("MediaSessionLegacyStub", "Exception in " + ((f17) this.c), e);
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
        ((dt8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        dt8 dt8Var = (dt8) this.d;
        lfb lfbVar = (lfb) this.b;
        if (lfbVar != null) {
            kfb V = dt8Var.e.V(lfbVar.d1);
            lfbVar.d1 = V;
            amc amcVar = dt8Var.n;
            if (amcVar != null) {
                amcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        dt8Var.f = i4;
        int i5 = (int) (i2 * f);
        dt8Var.h = i5;
        if (lfbVar != null && (lfbVar.k0 != i4 || lfbVar.l0 != i5)) {
            lfbVar.k0 = i4;
            lfbVar.l0 = i5;
            lfbVar.z();
        }
        dt8Var.a();
        amc amcVar2 = dt8Var.n;
        if (amcVar2 != null) {
            int i6 = dt8Var.f;
            int i7 = dt8Var.h;
            amcVar2.d = i6;
            amcVar2.e = i7;
            vi4 vi4Var = amcVar2.b;
            if (vi4Var != null) {
                vi4Var.postRunnable(new si4(vi4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(sn5 sn5Var) {
        k45 k45Var = (k45) ((HashMap) this.d).remove(sn5Var);
        if (k45Var != null) {
            sd4 sd4Var = (sd4) this.b;
            sd4Var.getClass();
            String simpleName = k45.class.getSimpleName();
            n4f.g(simpleName, "Listener type must not be empty");
            sd4Var.c(new hc6(k45Var, simpleName), 2418).continueWith(pq3.c, il7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(tn5 tn5Var, sn5 sn5Var) {
        k45 k45Var = (k45) ((HashMap) this.d).remove(sn5Var);
        if (k45Var != null) {
            sd4 sd4Var = (sd4) this.b;
            sd4Var.getClass();
            String simpleName = k45.class.getSimpleName();
            n4f.g(simpleName, "Listener type must not be empty");
            sd4Var.c(new hc6(k45Var, simpleName), 2418).continueWith(pq3.c, il7.e);
        }
        k45 k45Var2 = new k45(sn5Var);
        ((HashMap) this.d).put(sn5Var, k45Var2);
        ((sd4) this.b).j(((m45) tn5Var).a, k45Var2, Looper.getMainLooper());
    }

    public final sm5 s() {
        HttpsURLConnection httpsURLConnection;
        z17.z();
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
                return new sm5(responseCode, sb);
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
                f99 f99Var = (f99) this.b;
                sb.append(f99Var.b);
                sb.append(", ");
                sb.append(f99Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((yj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                xk7 xk7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xk7 xk7Var2 = (xk7) obj;
                    if (xk7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(xk7Var2.toString());
                    xk7Var = xk7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                cq4 cq4Var = (cq4) this.b;
                String str = "";
                while (true) {
                    cq4Var = (cq4) cq4Var.c;
                    if (cq4Var != null) {
                        Object obj2 = cq4Var.b;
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

    public final jn5 u(kn5 kn5Var) {
        InflaterInputStream inflaterInputStream;
        int i = kn5Var.c;
        InputStream inputStream = (f99) this.b;
        if (kn5Var.d) {
            qj4 qj4Var = (qj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((h61) qj4Var.b).read(bArr, i2, i - i2);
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
        if (!kn5Var.f) {
            if (kn5Var.e) {
                i = kn5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new jn5(inflaterInputStream, kn5Var.b, i, (mn5) this.c, kn5Var);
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

    public final int x(nlc nlcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xk7 xk7Var = (xk7) obj;
            int i3 = xk7Var.d;
            gl7 gl7Var = xk7Var.a;
            int a = gl7Var.a(nlcVar);
            int i4 = a + 4;
            int ordinal = gl7Var.ordinal();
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
                        i4 += xk7Var.a() << 3;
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
    public final void G() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void m() {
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
                this.d = yj2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public oo3(InputStream inputStream, long j, int i, mn5 mn5Var) {
        this.a = (byte) 11;
        f99 f99Var = new f99(inputStream, j, i);
        this.b = f99Var;
        this.d = new qj4(f99Var, (byte) 8);
        this.c = mn5Var;
    }

    public oo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public oo3(String str, bl9[] bl9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = bl9VarArr;
        this.d = null;
    }

    public oo3(FirebaseMessagingService firebaseMessagingService, xx6 xx6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = xx6Var;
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
                lr4 lr4Var = new lr4();
                lr4Var.r = uk7.n("video/mp2t");
                lr4Var.s = uk7.n(str);
                this.b = new mr4(lr4Var);
                return;
            default:
                cq4 cq4Var = new cq4((byte) 12);
                this.b = cq4Var;
                this.d = cq4Var;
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

    public oo3(y27 y27Var, z27 z27Var, v27 v27Var, f17 f17Var) {
        this.a = (byte) 18;
        this.d = y27Var;
        this.b = z27Var;
        this.c = f17Var;
    }
}
