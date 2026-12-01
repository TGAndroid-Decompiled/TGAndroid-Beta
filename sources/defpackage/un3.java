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
public final class un3 implements m19, ILocationServiceProvider, ht5, uu4, uf7, g3a, pkc, fc8, eg9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public un3(wj4 wj4Var, ejc ejcVar, rj7 rj7Var) {
        bk7 bk7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = wj4Var;
        this.d = new ArrayList();
        rj7 rj7Var2 = rj7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            bk7Var = bk7.ECI;
            if (rj7Var2 == null) {
                break;
            }
            int i4 = rj7Var2.c;
            int i5 = b2 + rj7Var2.d;
            rj7 rj7Var3 = rj7Var2.e;
            int i6 = i3;
            bk7 bk7Var2 = rj7Var2.a;
            if ((bk7Var2 == bk7.BYTE && rj7Var3 == null && i4 != 0) || (rj7Var3 != null && i4 != rj7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (rj7Var3 != null && rj7Var3.a == bk7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var2, rj7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var, rj7Var2.b, rj7Var2.c, 0));
            }
            i3 = i;
            rj7Var2 = rj7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = wj4Var.a;
        y54 y54Var = (y54) wj4Var.d;
        if (z2) {
            sj7 sj7Var = (sj7) ((ArrayList) this.d).get(0);
            if (sj7Var != null && sj7Var.a != bk7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((sj7) ((ArrayList) this.d).get(0)).a == bk7Var ? 1 : 0, new sj7(this, bk7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = ejcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = zo8.F(i2);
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
        int y = y(ejcVar);
        while (i8 < i9 && !s44.d(y, ejc.c(i8), y54Var)) {
            i8++;
        }
        while (i8 > i && s44.d(y, ejc.c(i8 - 1), y54Var)) {
            i8--;
        }
        this.b = ejc.c(i8);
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
            un3 un3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            un3Var = new un3((byte) 20, z2);
                            un3Var.d = new ArrayList();
                            un3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && un3Var != null) {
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
                        if (strArr.length >= 2 && un3Var != null) {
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
                                un3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = gl.I(gl.h1((String) un3Var.c))) != null && I.length != 0) {
                                    un3Var.c = new String(I, str4);
                                }
                                un3Var.c = ((String) un3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) un3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) un3Var.d).add(str5);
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
                zd4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) un3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) un3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(pb8.f().e(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) un3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(pb8.f().e((String) ((ArrayList) un3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) un3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) un3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String r(String str, HashMap hashMap) {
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
        return rw6.o(str, "?", sb2);
    }

    public final boolean A() {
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

    public final void B(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String C() {
        if (A()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        a95.m();
        return null;
    }

    public final void E(ej9 ej9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(ej9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) ej9Var, (ej9) serializable);
    }

    public final void F(db0 db0Var, int i, boolean z) {
        Long l;
        char c;
        va0 va0Var = (va0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = db0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        hr8 hr8Var = db0Var.c;
        adler32.update(allocate.putInt(ir8.a(hr8Var)).array());
        byte[] bArr = db0Var.b;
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
                        nye.a(db0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((xw9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ir8.a(hr8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(va0Var.a(hr8Var, longValue, i));
            Set set = ((wa0) va0Var.b.get(hr8Var)).c;
            Long l2 = l;
            if (set.contains(yy9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(yy9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(yy9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ir8.a(hr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(va0Var.a(hr8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = db0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = nye.c("JobInfoScheduler");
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
        ((rq1) this.b).c(false);
        ((e) this.c).presentFragment(new ov1((Bundle) this.d));
    }

    @Override
    public final void b(n28 n28Var) {
        long d;
        long j;
        ((zxb) this.c).getClass();
        String str = mhc.a;
        zxb zxbVar = (zxb) this.c;
        synchronized (zxbVar) {
            long j2 = zxbVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + zxbVar.b;
            } else {
                d = zxbVar.d();
            }
            j = d;
        }
        long e = ((zxb) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            jq4 jq4Var = (jq4) this.b;
            if (e != jq4Var.y) {
                iq4 a = jq4Var.a();
                a.x = e;
                jq4 jq4Var2 = new jq4(a);
                this.b = jq4Var2;
                ((c7c) this.d).g(jq4Var2);
            }
            int a2 = n28Var.a();
            ((c7c) this.d).e(a2, n28Var);
            ((c7c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(zxb zxbVar, m94 m94Var, qbc qbcVar) {
        this.c = zxbVar;
        qbcVar.a();
        qbcVar.b();
        c7c c0 = m94Var.c0(qbcVar.d, 5);
        this.d = c0;
        c0.g((jq4) this.b);
    }

    @Override
    public final void checkLocationSettings(qm5 qm5Var, su2 su2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((i35) qm5Var).a);
        nc4 nc4Var = (nc4) this.c;
        tg6 tg6Var = new tg6(arrayList, false, false);
        nc4Var.getClass();
        apb b = bpb.b();
        b.a = new osd(tg6Var, (byte) 0);
        b.d = (char) 2426;
        nc4Var.e(0, b.a()).addOnCompleteListener(new f35(su2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((nca) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.c(new eu8(str2, (whc) this.b, (e) this.c, (vhc) this.d, (byte) 7));
    }

    @Override
    public final void e() {
        vhc vhcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (vhcVar = (vhc) this.c) != null) {
            zArr[0] = true;
            vhcVar.a(Boolean.TRUE);
        }
        gl.e3(new i((p31) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo14get() {
        Context context = (Context) ((eo3) this.b).b;
        qy2 qy2Var = (qy2) ((eo3) this.c).b;
        nea neaVar = (nea) ((m19) this.d).mo14get();
        context.getClass();
        qy2Var.getClass();
        neaVar.getClass();
        return hl4.a(neaVar, new bc9(new a2(neaVar, (byte) 4), (byte) 2), jke.a(qy2Var), new gl4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(su2 su2Var) {
        nc4 nc4Var = (nc4) this.b;
        nc4Var.getClass();
        apb b = bpb.b();
        b.a = nge.d;
        b.d = (char) 2414;
        nc4Var.e(0, b.a()).addOnCompleteListener(new f35(su2Var, (byte) 0));
    }

    @Override
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        yn ynVar = sg6.a;
        yn ynVar2 = nc4.r;
        v25 v25Var = v25.c;
        un unVar = vn.g;
        this.b = new w25(context, ynVar2, unVar, v25Var);
        this.c = new w25(context, ynVar2, unVar, v25Var);
    }

    @Override
    public final void j(Throwable th) {
        t17 t17Var = (t17) this.d;
        os osVar = t17Var.h;
        u17 u17Var = (u17) this.b;
        Future future = (Future) osVar.remove(u17Var);
        t17Var.i.remove(u17Var);
    }

    @Override
    public final Object k() {
        return null;
    }

    @Override
    public final void l(boolean z) {
        ((rq1) this.b).c(false);
        ((e) this.c).presentFragment(new ov1((Bundle) this.d));
    }

    public final void o() {
        u07 u07Var = (u07) this.b;
        if (u07Var != null) {
            int i = ((p25) this.d).n.d;
            h07 h07Var = (h07) u07Var.b;
            h07Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            h07Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final qm5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final rm5 onCreateLocationServicesAPI(Context context, nm5 nm5Var, final om5 om5Var) {
        List list;
        boolean z;
        vqa vqaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? vqaVar2 = new vqa(0);
        ?? vqaVar3 = new vqa(0);
        Object obj = x25.d;
        ru5 ru5Var = xcd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        yn ynVar = sg6.a;
        x1f.i(ynVar, "Api must not be null");
        rm5 rm5Var = null;
        vqaVar3.put(ynVar, null);
        switch (ynVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new h35(nm5Var));
        arrayList2.add(new a35() {
            @Override
            public final void onConnectionFailed(zt2 zt2Var) {
                og6 og6Var = (og6) om5.this;
                if (!og6Var.M) {
                    og6Var.L = Boolean.FALSE;
                    if (og6Var.E) {
                        og6Var.E = false;
                        og6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        x1f.a("must call addApi() to add at least one API", !vqaVar3.isEmpty());
        aqa aqaVar = aqa.a;
        yn ynVar2 = xcd.b;
        if (vqaVar3.containsKey(ynVar2)) {
            aqaVar = (aqa) vqaVar3.get(ynVar2);
        }
        df4 df4Var = new df4(hashSet, vqaVar2, packageName, name, aqaVar);
        Map map = (Map) df4Var.d;
        vqa vqaVar4 = new vqa(0);
        vqa vqaVar5 = new vqa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ms) vqaVar3.keySet()).iterator();
        yn ynVar3 = null;
        vqa vqaVar6 = vqaVar4;
        vqa vqaVar7 = vqaVar3;
        while (true) {
            ls lsVar = (ls) it;
            if (lsVar.hasNext()) {
                rm5 rm5Var2 = rm5Var;
                yn ynVar4 = (yn) lsVar.next();
                Object obj2 = vqaVar7.get(ynVar4);
                if (map.get(ynVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                vqaVar6.put(ynVar4, Boolean.valueOf(z));
                vqa vqaVar8 = vqaVar5;
                rdd rddVar = new rdd(ynVar4, z);
                arrayList3.add(rddVar);
                Map map2 = map;
                df4 df4Var2 = df4Var;
                Looper looper = mainLooper;
                yn ynVar5 = ynVar3;
                vqa vqaVar9 = vqaVar6;
                vqa vqaVar10 = vqaVar7;
                s25 a = ynVar4.a.a(context2, looper, df4Var2, obj2, rddVar, rddVar);
                vqaVar8.put(ynVar4.b, a);
                s25 s25Var = a;
                s25Var.getClass();
                if (s25Var instanceof jed) {
                    if (ynVar5 == null) {
                        mainLooper = looper;
                        df4Var = df4Var2;
                        vqaVar5 = vqaVar8;
                        ynVar3 = ynVar4;
                        map = map2;
                        vqaVar = vqaVar9;
                        z2 = false;
                        z3 = true;
                        rm5Var = rm5Var2;
                    } else {
                        String str = ynVar4.c;
                        String str2 = ynVar5.c;
                        rmb.g(rw6.p(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return rm5Var2;
                    }
                } else {
                    rm5Var = rm5Var2;
                    mainLooper = looper;
                    df4Var = df4Var2;
                    vqaVar5 = vqaVar8;
                    ynVar3 = ynVar5;
                    map = map2;
                    vqaVar = vqaVar9;
                    z2 = false;
                    z3 = true;
                }
                vqaVar7 = vqaVar10;
                vqaVar6 = vqaVar;
            } else {
                df4 df4Var3 = df4Var;
                os osVar = vqaVar6;
                os osVar2 = vqaVar5;
                yn ynVar6 = ynVar3;
                rm5 rm5Var3 = rm5Var;
                Looper looper2 = mainLooper;
                if (ynVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = ynVar6.c;
                    if (!equals) {
                        rmb.g(rw6.o("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return rm5Var3;
                    }
                }
                wbd wbdVar = new wbd(context2, new ReentrantLock(), looper2, df4Var3, osVar, arrayList, arrayList2, osVar2, wbd.f(osVar2.values(), true), arrayList3);
                Set set = b35.a;
                synchronized (set) {
                    set.add(wbdVar);
                }
                li4 li4Var = new li4((byte) 5, false);
                li4Var.b = wbdVar;
                return li4Var;
            }
        }
    }

    @Override
    public final void onError(rkc rkcVar, Exception exc) {
        efb efbVar = ((er8) this.d).O;
        if (efbVar != null) {
            efbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        ddb ddbVar = (ddb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        er8 er8Var = (er8) this.d;
        y00 y00Var = er8Var.I;
        if (y00Var != null && y00Var.g) {
            int i = er8Var.f;
            int i2 = er8Var.h;
            y00Var.d = true;
            y00Var.e = i;
            y00Var.f = i2;
            ew4 ew4Var = (ew4) y00Var.c;
            if (ew4Var != null) {
                ew4Var.a(Integer.valueOf(i), Integer.valueOf(y00Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            er8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = er8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (ddbVar.M0 == er8Var.a) {
                    ddbVar.M0 = null;
                }
                er8Var.a = null;
                er8Var.invalidate();
                return;
            }
            return;
        }
        rjc rjcVar = er8Var.n;
        if (rjcVar != null) {
            if (y00Var == null || !y00Var.g) {
                rjcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new n68(this, ddbVar, (byte) 27)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        er8 er8Var = (er8) this.d;
        rkc rkcVar = er8Var.e;
        if (rkcVar == null) {
            return;
        }
        boolean c0 = rkcVar.c0();
        dr8 dr8Var = er8Var.L;
        if (c0) {
            gl.d3(dr8Var);
        } else {
            gl.r(dr8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        yz6 yz6Var = (yz6) obj;
        Future future = (Future) ((t17) this.d).h.remove((u17) this.b);
        List<s17> list = (List) ((t17) this.d).i.remove((u17) this.b);
        if (!((t17) this.d).j.i() && yz6Var != null) {
            u07 u07Var = ((t17) this.d).g;
            a07 a07Var = (a07) this.c;
            u07Var.f(a07Var.a, a07Var, yz6Var.a, yz6Var.b);
            b17 b17Var = ((t17) this.d).j;
            a07 a07Var2 = (a07) this.c;
            if (!b17Var.x || !b17.j(a07Var2)) {
                b17Var.e.getClass();
            }
            t17 t17Var = (t17) this.d;
            d1 d1Var = t17Var.m;
            a07 a07Var3 = (a07) this.c;
            long j = t17Var.t;
            d1Var.removeMessages(1001, a07Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, a07Var3), j);
            if (list != null) {
                for (s17 s17Var : list) {
                    try {
                        s17Var.a((a07) this.c);
                    } catch (RemoteException e) {
                        bld.g("MediaSessionLegacyStub", "Exception in " + ((a07) this.c), e);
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
        ((er8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        er8 er8Var = (er8) this.d;
        ddb ddbVar = (ddb) this.b;
        if (ddbVar != null) {
            cdb V = er8Var.e.V(ddbVar.d1);
            ddbVar.d1 = V;
            rjc rjcVar = er8Var.n;
            if (rjcVar != null) {
                rjcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        er8Var.f = i4;
        int i5 = (int) (i2 * f);
        er8Var.h = i5;
        if (ddbVar != null && (ddbVar.k0 != i4 || ddbVar.l0 != i5)) {
            ddbVar.k0 = i4;
            ddbVar.l0 = i5;
            ddbVar.z();
        }
        er8Var.a();
        rjc rjcVar2 = er8Var.n;
        if (rjcVar2 != null) {
            int i6 = er8Var.f;
            int i7 = er8Var.h;
            rjcVar2.d = i6;
            rjcVar2.e = i7;
            qh4 qh4Var = rjcVar2.b;
            if (qh4Var != null) {
                qh4Var.postRunnable(new mh4(qh4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void q(Canvas canvas, RectF rectF, float f) {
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

    @Override
    public final synchronized void removeLocationUpdates(pm5 pm5Var) {
        g35 g35Var = (g35) ((HashMap) this.d).remove(pm5Var);
        if (g35Var != null) {
            nc4 nc4Var = (nc4) this.b;
            nc4Var.getClass();
            String simpleName = g35.class.getSimpleName();
            x1f.g(simpleName, "Listener type must not be empty");
            nc4Var.c(new cb6(g35Var, simpleName), 2418).continueWith(tp3.c, dk7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(qm5 qm5Var, pm5 pm5Var) {
        g35 g35Var = (g35) ((HashMap) this.d).remove(pm5Var);
        if (g35Var != null) {
            nc4 nc4Var = (nc4) this.b;
            nc4Var.getClass();
            String simpleName = g35.class.getSimpleName();
            x1f.g(simpleName, "Listener type must not be empty");
            nc4Var.c(new cb6(g35Var, simpleName), 2418).continueWith(tp3.c, dk7.e);
        }
        g35 g35Var2 = new g35(pm5Var);
        ((HashMap) this.d).put(pm5Var, g35Var2);
        ((nc4) this.b).j(((i35) qm5Var).a, g35Var2, Looper.getMainLooper());
    }

    public final void s(Canvas canvas, RectF rectF, int i, float f) {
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

    public final pl5 t() {
        HttpsURLConnection httpsURLConnection;
        u07.z();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String r = r((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(r);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(r).openConnection();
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
                return new pl5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((sn3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                e79 e79Var = (e79) this.b;
                sb.append(e79Var.b);
                sb.append(", ");
                sb.append(e79Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((lj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                sj7 sj7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sj7 sj7Var2 = (sj7) obj;
                    if (sj7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(sj7Var2.toString());
                    sj7Var = sj7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                zo4 zo4Var = (zo4) this.b;
                String str = "";
                while (true) {
                    zo4Var = (zo4) zo4Var.c;
                    if (zo4Var != null) {
                        Object obj2 = zo4Var.b;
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

    public final String u() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final gm5 v(hm5 hm5Var) {
        InflaterInputStream inflaterInputStream;
        int i = hm5Var.c;
        InputStream inputStream = (e79) this.b;
        if (hm5Var.d) {
            li4 li4Var = (li4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u51) li4Var.b).read(bArr, i2, i - i2);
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
        if (!hm5Var.f) {
            if (hm5Var.e) {
                i = hm5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new gm5(inflaterInputStream, hm5Var.b, i, (jm5) this.c, hm5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final ByteBuffer w() {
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

    public final Paint x(float f, int i) {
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

    public final int y(ejc ejcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sj7 sj7Var = (sj7) obj;
            int i3 = sj7Var.d;
            bk7 bk7Var = sj7Var.a;
            int a = bk7Var.a(ejcVar);
            int i4 = a + 4;
            int ordinal = bk7Var.ordinal();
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
                        i4 += sj7Var.a() << 3;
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

    public final boolean z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un3.z():boolean");
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    public un3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public un3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public un3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public un3(byte b) {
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
                this.d = lj2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public un3(InputStream inputStream, long j, int i, jm5 jm5Var) {
        this.a = (byte) 11;
        e79 e79Var = new e79(inputStream, j, i);
        this.b = e79Var;
        this.d = new li4(e79Var, (byte) 8);
        this.c = jm5Var;
    }

    public un3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public un3(String str, fj9[] fj9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = fj9VarArr;
        this.d = null;
    }

    public un3(FirebaseMessagingService firebaseMessagingService, sw6 sw6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = sw6Var;
    }

    public un3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public un3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                iq4 iq4Var = new iq4();
                iq4Var.r = pj7.n("video/mp2t");
                iq4Var.s = pj7.n(str);
                this.b = new jq4(iq4Var);
                return;
            default:
                zo4 zo4Var = new zo4((byte) 12);
                this.b = zo4Var;
                this.d = zo4Var;
                this.c = str;
                return;
        }
    }

    public un3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public un3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public un3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public un3(byte b, boolean z) {
        this.a = b;
    }

    public un3(t17 t17Var, u17 u17Var, q17 q17Var, a07 a07Var) {
        this.a = (byte) 18;
        this.d = t17Var;
        this.b = u17Var;
        this.c = a07Var;
    }
}
