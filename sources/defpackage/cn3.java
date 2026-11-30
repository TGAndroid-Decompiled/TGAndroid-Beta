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
public final class cn3 implements i09, ILocationServiceProvider, ls5, yt4, te7, d2a, hjc, ab8, af9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public cn3(zi4 zi4Var, whc whcVar, qi7 qi7Var) {
        aj7 aj7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = zi4Var;
        this.d = new ArrayList();
        qi7 qi7Var2 = qi7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            aj7Var = aj7.ECI;
            if (qi7Var2 == null) {
                break;
            }
            int i4 = qi7Var2.c;
            int i5 = b2 + qi7Var2.d;
            qi7 qi7Var3 = qi7Var2.e;
            int i6 = i3;
            aj7 aj7Var2 = qi7Var2.a;
            if ((aj7Var2 == aj7.BYTE && qi7Var3 == null && i4 != 0) || (qi7Var3 != null && i4 != qi7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (qi7Var3 != null && qi7Var3.a == aj7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new ri7(this, aj7Var2, qi7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new ri7(this, aj7Var, qi7Var2.b, qi7Var2.c, 0));
            }
            i3 = i;
            qi7Var2 = qi7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = zi4Var.a;
        d54 d54Var = (d54) zi4Var.d;
        if (z2) {
            ri7 ri7Var = (ri7) ((ArrayList) this.d).get(0);
            if (ri7Var != null && ri7Var.a != aj7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new ri7(this, aj7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((ri7) ((ArrayList) this.d).get(0)).a == aj7Var ? 1 : 0, new ri7(this, aj7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = whcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = tn8.F(i2);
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
        int x = x(whcVar);
        while (i8 < i9 && !w34.d(x, whc.c(i8), d54Var)) {
            i8++;
        }
        while (i8 > i && w34.d(x, whc.c(i8 - 1), d54Var)) {
            i8--;
        }
        this.b = whc.c(i8);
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
            cn3 cn3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            cn3Var = new cn3((byte) 20, z2);
                            cn3Var.d = new ArrayList();
                            cn3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && cn3Var != null) {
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
                        if (strArr.length >= 2 && cn3Var != null) {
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
                                cn3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = hl.I(hl.h1((String) cn3Var.c))) != null && I.length != 0) {
                                    cn3Var.c = new String(I, str4);
                                }
                                cn3Var.c = ((String) cn3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) cn3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) cn3Var.d).add(str5);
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
                ed4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) cn3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) cn3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(ka8.f().e(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) cn3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ka8.f().e((String) ((ArrayList) cn3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) cn3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) cn3Var.c);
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
        return uv6.o(str, "?", sb2);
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
        d85.m();
        return null;
    }

    public final void D(ai9 ai9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(ai9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) ai9Var, (ai9) serializable);
    }

    public final void E(ta0 ta0Var, int i, boolean z) {
        Long l;
        char c;
        la0 la0Var = (la0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = ta0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        cq8 cq8Var = ta0Var.c;
        adler32.update(allocate.putInt(dq8.a(cq8Var)).array());
        byte[] bArr = ta0Var.b;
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
                        jxe.a(ta0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((uv9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(dq8.a(cq8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(la0Var.a(cq8Var, longValue, i));
            Set set = ((ma0) la0Var.b.get(cq8Var)).c;
            Long l2 = l;
            if (set.contains(vx9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(vx9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(vx9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", dq8.a(cq8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(la0Var.a(cq8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = ta0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = jxe.c("JobInfoScheduler");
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
        ((fq1) this.b).c(false);
        ((e) this.c).presentFragment(new cv1((Bundle) this.d));
    }

    @Override
    public final void b(i18 i18Var) {
        long d;
        long j;
        ((rwb) this.c).getClass();
        String str = egc.a;
        rwb rwbVar = (rwb) this.c;
        synchronized (rwbVar) {
            long j2 = rwbVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + rwbVar.b;
            } else {
                d = rwbVar.d();
            }
            j = d;
        }
        long e = ((rwb) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            np4 np4Var = (np4) this.b;
            if (e != np4Var.y) {
                mp4 a = np4Var.a();
                a.x = e;
                np4 np4Var2 = new np4(a);
                this.b = np4Var2;
                ((v5c) this.d).g(np4Var2);
            }
            int a2 = i18Var.a();
            ((v5c) this.d).e(a2, i18Var);
            ((v5c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
        this.c = rwbVar;
        iacVar.a();
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 5);
        this.d = e0;
        e0.g((np4) this.b);
    }

    @Override
    public final void checkLocationSettings(tl5 tl5Var, yt2 yt2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((k25) tl5Var).a);
        sb4 sb4Var = (sb4) this.c;
        wf6 wf6Var = new wf6(arrayList, false, false);
        sb4Var.getClass();
        tnb b = unb.b();
        b.a = new d39(wf6Var, (byte) 28);
        b.d = (char) 2426;
        sb4Var.e(0, b.a()).addOnCompleteListener(new h25(yt2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        ngc ngcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (ngcVar = (ngc) this.c) != null) {
            zArr[0] = true;
            ngcVar.a(Boolean.TRUE);
        }
        hl.e3(new i((e31) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo8get() {
        Context context = (Context) ((h44) this.b).b;
        xx2 xx2Var = (xx2) ((h44) this.c).b;
        ida idaVar = (ida) ((i09) this.d).mo8get();
        context.getClass();
        xx2Var.getClass();
        idaVar.getClass();
        return lk4.a(idaVar, new eb9(new a2(idaVar, (byte) 4), (byte) 1), yie.a(xx2Var), new kk4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(yt2 yt2Var) {
        sb4 sb4Var = (sb4) this.b;
        sb4Var.getClass();
        tnb b = unb.b();
        b.a = jfe.d;
        b.d = (char) 2414;
        sb4Var.e(0, b.a()).addOnCompleteListener(new h25(yt2Var, (byte) 0));
    }

    @Override
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        zn znVar = vf6.a;
        zn znVar2 = sb4.r;
        x15 x15Var = x15.c;
        vn vnVar = wn.g;
        this.b = new y15(context, znVar2, vnVar, x15Var);
        this.c = new y15(context, znVar2, vnVar, x15Var);
    }

    @Override
    public final void j(Throwable th) {
        v07 v07Var = (v07) this.d;
        ps psVar = v07Var.h;
        w07 w07Var = (w07) this.b;
        Future future = (Future) psVar.remove(w07Var);
        v07Var.i.remove(w07Var);
    }

    @Override
    public final Object k() {
        return null;
    }

    @Override
    public final void l(boolean z) {
        ((fq1) this.b).c(false);
        ((e) this.c).presentFragment(new cv1((Bundle) this.d));
    }

    @Override
    public final void m(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((jba) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.c(new at8(str2, (ogc) this.b, (e) this.c, (ngc) this.d, (byte) 7));
    }

    public final void o() {
        wz6 wz6Var = (wz6) this.b;
        if (wz6Var != null) {
            int i = ((s15) this.d).n.d;
            jz6 jz6Var = (jz6) wz6Var.b;
            jz6Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            jz6Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final tl5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final ul5 onCreateLocationServicesAPI(Context context, ql5 ql5Var, final rl5 rl5Var) {
        List list;
        boolean z;
        npa npaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? npaVar2 = new npa(0);
        ?? npaVar3 = new npa(0);
        Object obj = z15.d;
        ut5 ut5Var = tbd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zn znVar = vf6.a;
        r0f.i(znVar, "Api must not be null");
        ul5 ul5Var = null;
        npaVar3.put(znVar, null);
        switch (znVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new j25(ql5Var));
        arrayList2.add(new c25() {
            @Override
            public final void onConnectionFailed(gt2 gt2Var) {
                rf6 rf6Var = (rf6) rl5.this;
                if (!rf6Var.M) {
                    rf6Var.L = Boolean.FALSE;
                    if (rf6Var.E) {
                        rf6Var.E = false;
                        rf6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        r0f.a("must call addApi() to add at least one API", !npaVar3.isEmpty());
        soa soaVar = soa.a;
        zn znVar2 = tbd.b;
        if (npaVar3.containsKey(znVar2)) {
            soaVar = (soa) npaVar3.get(znVar2);
        }
        ie4 ie4Var = new ie4(hashSet, npaVar2, packageName, name, soaVar);
        Map map = (Map) ie4Var.d;
        npa npaVar4 = new npa(0);
        npa npaVar5 = new npa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ns) npaVar3.keySet()).iterator();
        zn znVar3 = null;
        npa npaVar6 = npaVar4;
        npa npaVar7 = npaVar3;
        while (true) {
            ms msVar = (ms) it;
            if (msVar.hasNext()) {
                ul5 ul5Var2 = ul5Var;
                zn znVar4 = (zn) msVar.next();
                Object obj2 = npaVar7.get(znVar4);
                if (map.get(znVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                npaVar6.put(znVar4, Boolean.valueOf(z));
                npa npaVar8 = npaVar5;
                ncd ncdVar = new ncd(znVar4, z);
                arrayList3.add(ncdVar);
                Map map2 = map;
                ie4 ie4Var2 = ie4Var;
                Looper looper = mainLooper;
                zn znVar5 = znVar3;
                npa npaVar9 = npaVar6;
                npa npaVar10 = npaVar7;
                v15 a = znVar4.a.a(context2, looper, ie4Var2, obj2, ncdVar, ncdVar);
                npaVar8.put(znVar4.b, a);
                v15 v15Var = a;
                v15Var.getClass();
                if (v15Var instanceof gdd) {
                    if (znVar5 == null) {
                        mainLooper = looper;
                        ie4Var = ie4Var2;
                        npaVar5 = npaVar8;
                        znVar3 = znVar4;
                        map = map2;
                        npaVar = npaVar9;
                        z2 = false;
                        z3 = true;
                        ul5Var = ul5Var2;
                    } else {
                        String str = znVar4.c;
                        String str2 = znVar5.c;
                        llb.g(uv6.p(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return ul5Var2;
                    }
                } else {
                    ul5Var = ul5Var2;
                    mainLooper = looper;
                    ie4Var = ie4Var2;
                    npaVar5 = npaVar8;
                    znVar3 = znVar5;
                    map = map2;
                    npaVar = npaVar9;
                    z2 = false;
                    z3 = true;
                }
                npaVar7 = npaVar10;
                npaVar6 = npaVar;
            } else {
                ie4 ie4Var3 = ie4Var;
                ps psVar = npaVar6;
                ps psVar2 = npaVar5;
                zn znVar6 = znVar3;
                ul5 ul5Var3 = ul5Var;
                Looper looper2 = mainLooper;
                if (znVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = znVar6.c;
                    if (!equals) {
                        llb.g(uv6.o("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ul5Var3;
                    }
                }
                sad sadVar = new sad(context2, new ReentrantLock(), looper2, ie4Var3, psVar, arrayList, arrayList2, psVar2, sad.f(psVar2.values(), true), arrayList3);
                Set set = d25.a;
                synchronized (set) {
                    set.add(sadVar);
                }
                h44 h44Var = new h44((byte) 7, false);
                h44Var.b = sadVar;
                return h44Var;
            }
        }
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
        zdb zdbVar = ((zp8) this.d).O;
        if (zdbVar != null) {
            zdbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        zbb zbbVar = (zbb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        zp8 zp8Var = (zp8) this.d;
        n00 n00Var = zp8Var.I;
        if (n00Var != null && n00Var.g) {
            int i = zp8Var.f;
            int i2 = zp8Var.h;
            n00Var.d = true;
            n00Var.e = i;
            n00Var.f = i2;
            iv4 iv4Var = (iv4) n00Var.c;
            if (iv4Var != null) {
                iv4Var.a(Integer.valueOf(i), Integer.valueOf(n00Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            zp8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = zp8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (zbbVar.M0 == zp8Var.a) {
                    zbbVar.M0 = null;
                }
                zp8Var.a = null;
                zp8Var.invalidate();
                return;
            }
            return;
        }
        jic jicVar = zp8Var.n;
        if (jicVar != null) {
            if (n00Var == null || !n00Var.g) {
                jicVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new i58(this, zbbVar, (byte) 26)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        zp8 zp8Var = (zp8) this.d;
        jjc jjcVar = zp8Var.e;
        if (jjcVar == null) {
            return;
        }
        boolean c0 = jjcVar.c0();
        yp8 yp8Var = zp8Var.L;
        if (c0) {
            hl.d3(yp8Var);
        } else {
            hl.r(yp8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        az6 az6Var = (az6) obj;
        Future future = (Future) ((v07) this.d).h.remove((w07) this.b);
        List<u07> list = (List) ((v07) this.d).i.remove((w07) this.b);
        if (!((v07) this.d).j.i() && az6Var != null) {
            wz6 wz6Var = ((v07) this.d).g;
            cz6 cz6Var = (cz6) this.c;
            wz6Var.i(cz6Var.a, cz6Var, az6Var.a, az6Var.b);
            d07 d07Var = ((v07) this.d).j;
            cz6 cz6Var2 = (cz6) this.c;
            if (!d07Var.x || !d07.j(cz6Var2)) {
                d07Var.e.getClass();
            }
            v07 v07Var = (v07) this.d;
            d1 d1Var = v07Var.m;
            cz6 cz6Var3 = (cz6) this.c;
            long j = v07Var.t;
            d1Var.removeMessages(1001, cz6Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, cz6Var3), j);
            if (list != null) {
                for (u07 u07Var : list) {
                    try {
                        u07Var.a((cz6) this.c);
                    } catch (RemoteException e) {
                        xjd.g("MediaSessionLegacyStub", "Exception in " + ((cz6) this.c), e);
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
        ((zp8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        zp8 zp8Var = (zp8) this.d;
        zbb zbbVar = (zbb) this.b;
        if (zbbVar != null) {
            ybb V = zp8Var.e.V(zbbVar.d1);
            zbbVar.d1 = V;
            jic jicVar = zp8Var.n;
            if (jicVar != null) {
                jicVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        zp8Var.f = i4;
        int i5 = (int) (i2 * f);
        zp8Var.h = i5;
        if (zbbVar != null && (zbbVar.k0 != i4 || zbbVar.l0 != i5)) {
            zbbVar.k0 = i4;
            zbbVar.l0 = i5;
            zbbVar.z();
        }
        zp8Var.a();
        jic jicVar2 = zp8Var.n;
        if (jicVar2 != null) {
            int i6 = zp8Var.f;
            int i7 = zp8Var.h;
            jicVar2.d = i6;
            jicVar2.e = i7;
            ug4 ug4Var = jicVar2.b;
            if (ug4Var != null) {
                ug4Var.postRunnable(new rg4(ug4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(sl5 sl5Var) {
        i25 i25Var = (i25) ((HashMap) this.d).remove(sl5Var);
        if (i25Var != null) {
            sb4 sb4Var = (sb4) this.b;
            sb4Var.getClass();
            String simpleName = i25.class.getSimpleName();
            r0f.g(simpleName, "Listener type must not be empty");
            sb4Var.c(new ea6(i25Var, simpleName), 2418).continueWith(ap3.c, cj7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(tl5 tl5Var, sl5 sl5Var) {
        i25 i25Var = (i25) ((HashMap) this.d).remove(sl5Var);
        if (i25Var != null) {
            sb4 sb4Var = (sb4) this.b;
            sb4Var.getClass();
            String simpleName = i25.class.getSimpleName();
            r0f.g(simpleName, "Listener type must not be empty");
            sb4Var.c(new ea6(i25Var, simpleName), 2418).continueWith(ap3.c, cj7.e);
        }
        i25 i25Var2 = new i25(sl5Var);
        ((HashMap) this.d).put(sl5Var, i25Var2);
        ((sb4) this.b).j(((k25) tl5Var).a, i25Var2, Looper.getMainLooper());
    }

    public final sk5 s() {
        HttpsURLConnection httpsURLConnection;
        wz6.x();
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
                return new sk5(responseCode, sb);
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
                return ((an3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                a69 a69Var = (a69) this.b;
                sb.append(a69Var.b);
                sb.append(", ");
                sb.append(a69Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((si2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                ri7 ri7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ri7 ri7Var2 = (ri7) obj;
                    if (ri7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(ri7Var2.toString());
                    ri7Var = ri7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                wn4 wn4Var = (wn4) this.b;
                String str = "";
                while (true) {
                    wn4Var = (wn4) wn4Var.c;
                    if (wn4Var != null) {
                        Object obj2 = wn4Var.b;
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

    public final jl5 u(kl5 kl5Var) {
        InflaterInputStream inflaterInputStream;
        int i = kl5Var.c;
        InputStream inputStream = (a69) this.b;
        if (kl5Var.d) {
            yj3 yj3Var = (yj3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((j51) yj3Var.b).read(bArr, i2, i - i2);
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
        if (!kl5Var.f) {
            if (kl5Var.e) {
                i = kl5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new jl5(inflaterInputStream, kl5Var.b, i, (ml5) this.c, kl5Var);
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

    public final int x(whc whcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ri7 ri7Var = (ri7) obj;
            int i3 = ri7Var.d;
            aj7 aj7Var = ri7Var.a;
            int a = aj7Var.a(whcVar);
            int i4 = a + 4;
            int ordinal = aj7Var.ordinal();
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
                        i4 += ri7Var.a() << 3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn3.y():boolean");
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
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    public cn3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public cn3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public cn3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cn3(byte b) {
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
                this.d = si2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public cn3(InputStream inputStream, long j, int i, ml5 ml5Var) {
        this.a = (byte) 11;
        a69 a69Var = new a69(inputStream, j, i);
        this.b = a69Var;
        this.d = new yj3(a69Var, (byte) 11);
        this.c = ml5Var;
    }

    public cn3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public cn3(String str, bi9[] bi9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = bi9VarArr;
        this.d = null;
    }

    public cn3(FirebaseMessagingService firebaseMessagingService, vv6 vv6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = vv6Var;
    }

    public cn3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public cn3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                mp4 mp4Var = new mp4();
                mp4Var.r = oi7.n("video/mp2t");
                mp4Var.s = oi7.n(str);
                this.b = new np4(mp4Var);
                return;
            default:
                wn4 wn4Var = new wn4((byte) 13);
                this.b = wn4Var;
                this.d = wn4Var;
                this.c = str;
                return;
        }
    }

    public cn3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public cn3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public cn3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public cn3(byte b, boolean z) {
        this.a = b;
    }

    public cn3(v07 v07Var, w07 w07Var, s07 s07Var, cz6 cz6Var) {
        this.a = (byte) 18;
        this.d = v07Var;
        this.b = w07Var;
        this.c = cz6Var;
    }
}
