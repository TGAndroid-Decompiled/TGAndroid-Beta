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
import android.media.AudioAttributes;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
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
import java.util.UUID;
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
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.ui.ActionBar.e;
public final class re3 implements tc9, ILocationServiceProvider, p16, z05, fn1, to7, afa {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public re3(pp4 pp4Var, jxc jxcVar, ps7 ps7Var) {
        zs7 zs7Var;
        int i;
        boolean z;
        byte b;
        int i2 = 27;
        this.a = (byte) 27;
        this.d = pp4Var;
        this.b = new ArrayList();
        ps7 ps7Var2 = ps7Var;
        byte b2 = 0;
        boolean z2 = false;
        while (true) {
            zs7Var = zs7.ECI;
            if (ps7Var2 == null) {
                break;
            }
            int i3 = ps7Var2.c;
            int i4 = b2 + ps7Var2.d;
            ps7 ps7Var3 = ps7Var2.e;
            boolean z3 = z2;
            zs7 zs7Var2 = ps7Var2.a;
            if ((zs7Var2 == zs7.BYTE && ps7Var3 == null && i3 != 0) || (ps7Var3 != null && i3 != ps7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            boolean z4 = z ? true : z3;
            if (ps7Var3 != null && ps7Var3.a == zs7Var2 && !z) {
                b = i4;
            } else {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var2, ps7Var2.b, i3, i4));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var, ps7Var2.b, ps7Var2.c, 0));
            }
            z2 = z4;
            ps7Var2 = ps7Var3;
            b2 = b;
        }
        boolean z5 = z2;
        boolean z6 = pp4Var.a;
        ma4 ma4Var = (ma4) pp4Var.d;
        if (z6) {
            qs7 qs7Var = (qs7) ((ArrayList) this.b).get(0);
            if (qs7Var != null && qs7Var.a != zs7Var && z5) {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((qs7) ((ArrayList) this.b).get(0)).a == zs7Var ? 1 : 0, new qs7(this, zs7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i5 = jxcVar.a;
        int i6 = 26;
        if (i5 <= 9) {
            i = 1;
        } else if (i5 <= 26) {
            i = 2;
        } else {
            i = 3;
        }
        int F = wz8.F(i);
        if (F != 0) {
            if (F != 1) {
                i6 = 40;
            } else {
                i2 = 10;
            }
        } else {
            i6 = 9;
            i2 = 1;
        }
        int v = v(jxcVar);
        while (i5 < i6 && !f94.d(v, jxc.c(i5), ma4Var)) {
            i5++;
        }
        while (i5 > i2 && f94.d(v, jxc.c(i5 - 1), ma4Var)) {
            i5--;
        }
        this.c = jxc.c(i5);
    }

    public static StringBuilder A(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            re3 re3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            re3Var = new re3((byte) 25, z2);
                            re3Var.c = new ArrayList();
                            re3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && re3Var != null) {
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
                        if (strArr.length >= 2 && re3Var != null) {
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
                                re3Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = cm.I(cm.j1((String) re3Var.b))) != null && I.length != 0) {
                                    re3Var.b = new String(I, str4);
                                }
                                re3Var.b = ((String) re3Var.b).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) re3Var.d).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) re3Var.c).add(str5);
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
                pj4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) re3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) re3Var.d).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(om8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) re3Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(om8.g().f((String) ((ArrayList) re3Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) re3Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) re3Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static hf3 l(y47 y47Var) {
        String uri;
        boolean z;
        boolean z2;
        pp4 pp4Var = new pp4((byte) 5);
        byte[] bArr = null;
        pp4Var.d = null;
        Uri uri2 = y47Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = y47Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        obj.b = pp4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        xsc n = y47Var.c.entrySet().n();
        while (n.hasNext()) {
            Map.Entry entry = (Map.Entry) n.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) obj.d)) {
                ((HashMap) obj.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = r71.a;
        ?? obj2 = new Object();
        UUID uuid = y47Var.a;
        uuid.getClass();
        boolean z4 = y47Var.d;
        boolean z5 = y47Var.e;
        int[] f = bcf.f(y47Var.g);
        for (int i2 : f) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            nif.f(z2);
        }
        hf3 hf3Var = new hf3(uuid, obj, hashMap, z4, (int[]) f.clone(), z5, obj2);
        byte[] bArr2 = y47Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        nif.q(hf3Var.x.isEmpty());
        hf3Var.O = bArr;
        return hf3Var;
    }

    public static String m(String str, HashMap hashMap) {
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
        return ny6.m(str, "?", sb2);
    }

    public final void B(ik ikVar) {
        wv8 wv8Var = (wv8) ((HashMap) this.b).remove(ikVar);
        wv8Var.getClass();
        tg3 tg3Var = (tg3) ((ug3) this.d).p.get(wv8Var);
        if (tg3Var != null) {
            synchronized (tg3Var) {
                tg3Var.d--;
            }
        }
    }

    public final void C(nc0 nc0Var, int i, boolean z) {
        Long l;
        char c;
        fc0 fc0Var = (fc0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        i29 i29Var = nc0Var.c;
        adler32.update(allocate.putInt(j29.a(i29Var)).array());
        byte[] bArr = nc0Var.b;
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
                        qef.a(nc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((p8a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(j29.a(i29Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(fc0Var.a(i29Var, longValue, i));
            Set set = ((gc0) fc0Var.b.get(i29Var)).c;
            Long l2 = l;
            if (set.contains(uaa.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(uaa.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(uaa.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", j29.a(i29Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(fc0Var.a(i29Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = nc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = qef.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void D() {
        ((ug3) this.d).c.E();
    }

    @Override
    public final void a() {
        ((fs1) this.b).c(false);
        ((e) this.c).presentFragment(new zw1((Bundle) this.d));
    }

    @Override
    public final void b(jd8 jd8Var) {
        long d;
        long j;
        ((pbc) this.c).getClass();
        String str = ovc.a;
        pbc pbcVar = (pbc) this.c;
        synchronized (pbcVar) {
            long j2 = pbcVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + pbcVar.b;
            } else {
                d = pbcVar.d();
            }
            j = d;
        }
        long e = ((pbc) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            ew4 ew4Var = (ew4) this.b;
            if (e != ew4Var.y) {
                dw4 a = ew4Var.a();
                a.x = e;
                ew4 ew4Var2 = new ew4(a);
                this.b = ew4Var2;
                ((rkc) this.d).g(ew4Var2);
            }
            int a2 = jd8Var.a();
            ((rkc) this.d).e(a2, jd8Var);
            ((rkc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.c = pbcVar;
        mpcVar.a();
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 5);
        this.d = I1;
        I1.g((ew4) this.b);
    }

    @Override
    public final void checkLocationSettings(uu5 uu5Var, lx2 lx2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((fb5) uu5Var).a);
        di4 di4Var = (di4) this.c;
        op6 op6Var = new op6(arrayList, false, false);
        di4Var.getClass();
        e2c b = f2c.b();
        b.a = new zzb(op6Var, (byte) 13);
        b.d = (char) 2426;
        di4Var.e(0, b.a()).addOnCompleteListener(new cb5(lx2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final Uri d() {
        return (Uri) this.b;
    }

    @Override
    public final Uri f() {
        return (Uri) this.d;
    }

    @Override
    public final void g(Throwable th) {
        na7 na7Var = (na7) this.d;
        rt rtVar = na7Var.h;
        oa7 oa7Var = (oa7) this.b;
        Future future = (Future) rtVar.remove(oa7Var);
        na7Var.i.remove(oa7Var);
    }

    @Override
    public final Object mo4get() {
        Context context = (Context) ((x16) this.b).a;
        i13 i13Var = (i13) ((x16) this.c).a;
        uqa uqaVar = (uqa) ((tc9) this.d).mo4get();
        context.getClass();
        i13Var.getClass();
        uqaVar.getClass();
        return zq4.a(uqaVar, new kf8(new z1(uqaVar, (byte) 4), (byte) 14), h1f.a(i13Var), new yq4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(lx2 lx2Var) {
        di4 di4Var = (di4) this.b;
        di4Var.getClass();
        e2c b = f2c.b();
        b.a = jsf.f;
        b.d = (char) 2414;
        di4Var.e(0, b.a()).addOnCompleteListener(new cb5(lx2Var, (byte) 0));
    }

    @Override
    public final Object h() {
        return null;
    }

    @Override
    public final void i(boolean z) {
        ((fs1) this.b).c(false);
        ((e) this.c).presentFragment(new zw1((Bundle) this.d));
    }

    @Override
    public final void init(Context context) {
        bp bpVar = np6.a;
        bp bpVar2 = di4.r;
        sa5 sa5Var = sa5.c;
        xo xoVar = yo.g;
        this.b = new ta5(context, bpVar2, xoVar, sa5Var);
        this.c = new ta5(context, bpVar2, xoVar, sa5Var);
    }

    public final void k() {
        p97 p97Var = (p97) this.b;
        if (p97Var != null) {
            int i = ((la5) this.d).n.d;
            c97 c97Var = (c97) p97Var.b;
            c97Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            c97Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    public final void n(Canvas canvas, RectF rectF, int i, float f) {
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

    public final void o(hp9 hp9Var, l85 l85Var) {
        float[] fArr;
        re3 re3Var = this;
        hp9 hp9Var2 = hp9Var;
        kb0 kb0Var = (kb0) re3Var.c;
        float[] fArr2 = (float[]) kb0Var.h;
        float[] fArr3 = (float[]) kb0Var.g;
        float[] fArr4 = (float[]) kb0Var.d;
        float[] fArr5 = (float[]) kb0Var.e;
        float[] fArr6 = (float[]) kb0Var.a;
        float[] fArr7 = (float[]) kb0Var.b;
        float[] fArr8 = (float[]) kb0Var.f;
        float[] fArr9 = (float[]) kb0Var.c;
        float[] fArr10 = (float[]) kb0Var.i;
        if (((ag0) re3Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                ag0 ag0Var = new ag0((Context) re3Var.b, 2131624342, 2131624031);
                re3Var.d = ag0Var;
                ag0Var.f("aFramePosition", c0e.r());
                ((ag0) re3Var.d).h("uTexTransformationMatrix", c0e.g());
            } catch (IOException e) {
                throw new kyc(e);
            }
        }
        int i = l85Var.b;
        int i2 = l85Var.d;
        int i3 = l85Var.c;
        c0e.n(i, i3, i2);
        kb0Var.j = new h4b(i3, i2);
        c0e.f();
        ag0 ag0Var2 = (ag0) re3Var.d;
        ag0Var2.getClass();
        GLES20.glUseProgram(ag0Var2.a);
        c0e.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        c0e.d();
        int i5 = hp9Var2.d - 1;
        while (i5 >= 0) {
            ag0 ag0Var3 = (ag0) re3Var.d;
            ag0Var3.getClass();
            l85 l85Var2 = ((c85) hp9Var2.get(i5)).a;
            int i6 = i4;
            ag0Var3.j(l85Var2.a, 0, "uTexSampler");
            h4b h4bVar = new h4b(l85Var2.c, l85Var2.d);
            android.opengl.Matrix.setIdentityM(fArr7, 0);
            android.opengl.Matrix.setIdentityM(fArr6, 0);
            android.opengl.Matrix.setIdentityM(fArr5, 0);
            android.opengl.Matrix.setIdentityM(fArr9, 0);
            android.opengl.Matrix.setIdentityM(fArr4, 0);
            android.opengl.Matrix.setIdentityM(fArr8, 0);
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            android.opengl.Matrix.setIdentityM(fArr2, 0);
            float[] fArr11 = fArr;
            android.opengl.Matrix.setIdentityM(fArr11, 0);
            Pair pair = o98.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((h4b) kb0Var.j).getClass();
            float f = h4bVar.a;
            h4b h4bVar2 = (h4b) kb0Var.j;
            float f2 = h4bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / h4bVar2.a, f2 / h4bVar2.b, 1.0f);
            Pair pair2 = o98.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = o98.B;
            android.opengl.Matrix.translateM(fArr5, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            android.opengl.Matrix.rotateM(fArr8, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            float[] fArr13 = fArr8;
            android.opengl.Matrix.scaleM(fArr3, 0, f2 / f, 1.0f, 1.0f);
            android.opengl.Matrix.invertM(fArr2, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr12, 0);
            float[] fArr14 = fArr7;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr14, 0);
            float[] fArr15 = fArr9;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            float[] fArr16 = fArr5;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr16, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr4, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr13, 0);
            fArr8 = fArr13;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr2, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            ag0Var3.h("uTransformationMatrix", fArr11);
            ag0Var3.g("uAlphaScale", 1.0f);
            ag0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            c0e.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            re3Var = this;
            hp9Var2 = hp9Var;
        }
        GLES20.glDisable(i4);
        c0e.d();
    }

    @Override
    public final uu5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final vu5 onCreateLocationServicesAPI(Context context, ru5 ru5Var, final su5 su5Var) {
        List list;
        boolean z;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ?? j3bVar = new j3b(0);
        Object j3bVar2 = new j3b(0);
        Object obj = ua5.d;
        g36 g36Var = usd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        bp bpVar = np6.a;
        mif.i(bpVar, "Api must not be null");
        vu5 vu5Var = null;
        j3bVar2.put(bpVar, null);
        switch (bpVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new eb5(ru5Var));
        arrayList2.add(new xa5() {
            @Override
            public final void onConnectionFailed(sw2 sw2Var) {
                jp6 jp6Var = (jp6) su5.this;
                if (!jp6Var.P) {
                    jp6Var.O = Boolean.FALSE;
                    if (jp6Var.H) {
                        jp6Var.H = false;
                        jp6Var.p();
                    }
                }
            }
        });
        boolean z2 = true;
        mif.a("must call addApi() to add at least one API", !j3bVar2.isEmpty());
        h2b h2bVar = h2b.a;
        bp bpVar2 = usd.b;
        if (j3bVar2.containsKey(bpVar2)) {
            h2bVar = (h2b) j3bVar2.get(bpVar2);
        }
        wk4 wk4Var = new wk4(hashSet, j3bVar, packageName, name, h2bVar);
        Map map = (Map) wk4Var.d;
        j3b j3bVar3 = new j3b(0);
        j3b j3bVar4 = new j3b(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((pt) j3bVar2.keySet()).iterator();
        bp bpVar3 = null;
        while (true) {
            ot otVar = (ot) it;
            if (otVar.hasNext()) {
                vu5 vu5Var2 = vu5Var;
                bp bpVar4 = (bp) otVar.next();
                Object obj2 = j3bVar2.get(bpVar4);
                if (map.get(bpVar4) != null) {
                    z = z2;
                } else {
                    z = false;
                }
                j3bVar3.put(bpVar4, Boolean.valueOf(z));
                j3b j3bVar5 = j3bVar4;
                Looper looper = mainLooper;
                ptd ptdVar = new ptd(bpVar4, z);
                arrayList3.add(ptdVar);
                ArrayList arrayList4 = arrayList3;
                Map map2 = map;
                wk4 wk4Var2 = wk4Var;
                Object obj3 = j3bVar2;
                j3b j3bVar6 = j3bVar3;
                oa5 a = bpVar4.a.a(context2, looper, wk4Var2, obj2, ptdVar, ptdVar);
                j3bVar5.put(bpVar4.b, a);
                oa5 oa5Var = a;
                oa5Var.getClass();
                if (oa5Var instanceof jud) {
                    if (bpVar3 == null) {
                        mainLooper = looper;
                        wk4Var = wk4Var2;
                        j3bVar4 = j3bVar5;
                        bpVar3 = bpVar4;
                        map = map2;
                        j3bVar3 = j3bVar6;
                        j3bVar2 = obj3;
                        arrayList3 = arrayList4;
                        z2 = true;
                        vu5Var = vu5Var2;
                    } else {
                        String str = bpVar4.c;
                        String str2 = bpVar3.c;
                        wzb.b(ny6.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return vu5Var2;
                    }
                } else {
                    vu5Var = vu5Var2;
                    mainLooper = looper;
                    wk4Var = wk4Var2;
                    j3bVar4 = j3bVar5;
                    map = map2;
                    j3bVar3 = j3bVar6;
                    j3bVar2 = obj3;
                    arrayList3 = arrayList4;
                    z2 = true;
                }
            } else {
                wk4 wk4Var3 = wk4Var;
                ?? r17 = j3bVar3;
                ?? r11 = j3bVar4;
                ArrayList arrayList5 = arrayList3;
                vu5 vu5Var3 = vu5Var;
                Looper looper2 = mainLooper;
                if (bpVar3 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = bpVar3.c;
                    if (!equals) {
                        wzb.b(ny6.m("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return vu5Var3;
                    }
                }
                trd trdVar = new trd(context2, new ReentrantLock(), looper2, wk4Var3, r17, arrayList, arrayList2, r11, trd.h(r11.values(), true), arrayList5);
                Set set = ya5.a;
                synchronized (set) {
                    set.add(trdVar);
                }
                ?? obj4 = new Object();
                obj4.a = trdVar;
                return obj4;
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        t87 t87Var = (t87) obj;
        Future future = (Future) ((na7) this.d).h.remove((oa7) this.b);
        List<ma7> list = (List) ((na7) this.d).i.remove((oa7) this.b);
        if (!((na7) this.d).j.i() && t87Var != null) {
            p97 p97Var = ((na7) this.d).g;
            v87 v87Var = (v87) this.c;
            p97Var.e(v87Var.a, v87Var, t87Var.a, t87Var.b);
            w97 w97Var = ((na7) this.d).j;
            v87 v87Var2 = (v87) this.c;
            if (!w97Var.x || !w97.j(v87Var2)) {
                w97Var.e.getClass();
            }
            na7 na7Var = (na7) this.d;
            c1 c1Var = na7Var.m;
            v87 v87Var3 = (v87) this.c;
            long j = na7Var.t;
            c1Var.removeMessages(1001, v87Var3);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, v87Var3), j);
            if (list != null) {
                for (ma7 ma7Var : list) {
                    try {
                        ma7Var.a((v87) this.c);
                    } catch (RemoteException e) {
                        v0e.h("MediaSessionLegacyStub", "Exception in " + ((v87) this.c), e);
                    }
                }
            }
        }
    }

    public final tt5 p() {
        HttpsURLConnection httpsURLConnection;
        p97.v();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String m = m((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(m);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(m).openConnection();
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
                return new tt5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String q() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final ku5 r(lu5 lu5Var) {
        InflaterInputStream inflaterInputStream;
        int i = lu5Var.c;
        InputStream inputStream = (ni9) this.b;
        if (lu5Var.d) {
            kn4 kn4Var = (kn4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((l71) kn4Var.a).read(bArr, i2, i - i2);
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
        if (!lu5Var.f) {
            if (lu5Var.e) {
                i = lu5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new ku5(inflaterInputStream, lu5Var.b, i, (nu5) this.c, lu5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    @Override
    public final synchronized void removeLocationUpdates(tu5 tu5Var) {
        db5 db5Var = (db5) ((HashMap) this.d).remove(tu5Var);
        if (db5Var != null) {
            di4 di4Var = (di4) this.b;
            di4Var.getClass();
            String simpleName = db5.class.getSimpleName();
            mif.g(simpleName, "Listener type must not be empty");
            di4Var.c(new vj6(db5Var, simpleName), 2418).continueWith(cu3.c, ipf.f);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(uu5 uu5Var, tu5 tu5Var) {
        db5 db5Var = (db5) ((HashMap) this.d).remove(tu5Var);
        if (db5Var != null) {
            di4 di4Var = (di4) this.b;
            di4Var.getClass();
            String simpleName = db5.class.getSimpleName();
            mif.g(simpleName, "Listener type must not be empty");
            di4Var.c(new vj6(db5Var, simpleName), 2418).continueWith(cu3.c, ipf.f);
        }
        db5 db5Var2 = new db5(tu5Var);
        ((HashMap) this.d).put(tu5Var, db5Var2);
        ((di4) this.b).j(((fb5) uu5Var).a, db5Var2, Looper.getMainLooper());
    }

    public final dx3 s(g57 g57Var) {
        hf3 hf3Var;
        g57Var.b.getClass();
        y47 y47Var = g57Var.b.c;
        if (y47Var == null) {
            return dx3.u;
        }
        synchronized (this.b) {
            if (!y47Var.equals((y47) this.c)) {
                this.c = y47Var;
                this.d = l(y47Var);
            }
            hf3Var = (hf3) this.d;
            hf3Var.getClass();
        }
        return hf3Var;
    }

    public final ByteBuffer t() {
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

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 4:
                return ((yr3) this.b).a + ":" + ((String) this.c);
            case 15:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ni9 ni9Var = (ni9) this.b;
                sb.append(ni9Var.b);
                sb.append(", ");
                sb.append(ni9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 18:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((wl2) this.d) + ')';
            case 27:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                qs7 qs7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qs7 qs7Var2 = (qs7) obj;
                    if (qs7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(qs7Var2.toString());
                    qs7Var = qs7Var2;
                }
                return sb2.toString();
            case 28:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                bb4 bb4Var = (bb4) this.c;
                String str = "";
                while (true) {
                    bb4Var = (bb4) bb4Var.c;
                    if (bb4Var != null) {
                        Object obj2 = bb4Var.b;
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

    public final Paint u(float f, int i) {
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

    public final int v(jxc jxcVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qs7 qs7Var = (qs7) obj;
            int i3 = qs7Var.d;
            zs7 zs7Var = qs7Var.a;
            int a = zs7Var.a(jxcVar);
            int i4 = a + 4;
            int ordinal = zs7Var.ordinal();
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
                        i4 += qs7Var.a() << 3;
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

    public final boolean w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re3.w():boolean");
    }

    public final boolean x() {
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

    public final void y(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String z() {
        if (x()) {
            String str = (String) this.d;
            this.d = null;
            return str;
        }
        wd5.o();
        return null;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j() {
    }

    public re3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public re3(InputStream inputStream, long j, int i, nu5 nu5Var) {
        this.a = (byte) 15;
        ni9 ni9Var = new ni9(inputStream, j, i);
        this.b = ni9Var;
        this.d = new kn4(ni9Var);
        this.c = nu5Var;
    }

    public re3(String str, HashMap hashMap) {
        this.a = (byte) 14;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public re3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
            case 11:
                this.d = new HashMap();
                return;
            case 12:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 18:
                this.b = "    ";
                this.c = "type";
                this.d = wl2.a;
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public re3(Context context) {
        this.a = (byte) 1;
        this.b = context;
        ?? obj = new Object();
        obj.b = c0e.g();
        obj.a = c0e.g();
        obj.e = c0e.g();
        obj.f = c0e.g();
        obj.c = c0e.g();
        obj.d = c0e.g();
        obj.g = c0e.g();
        obj.h = c0e.g();
        obj.i = c0e.g();
        this.c = obj;
    }

    public re3(FirebaseMessagingService firebaseMessagingService, hn4 hn4Var, ExecutorService executorService) {
        this.a = (byte) 5;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = hn4Var;
    }

    public re3(Runnable runnable) {
        this.a = (byte) 23;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public re3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                dw4 dw4Var = new dw4();
                dw4Var.r = ns7.n("video/mp2t");
                dw4Var.s = ns7.n(str);
                this.b = new ew4(dw4Var);
                return;
            default:
                bb4 bb4Var = new bb4((byte) 16, false);
                this.c = bb4Var;
                this.d = bb4Var;
                this.b = str;
                return;
        }
    }

    public re3(g40[] g40VarArr) {
        this.a = (byte) 0;
        ?? yg0Var = new yg0();
        yg0Var.m = 0;
        yg0Var.o = 0;
        yg0Var.p = 0;
        byte[] bArr = ovc.b;
        yg0Var.n = bArr;
        yg0Var.q = bArr;
        v5b v5bVar = new v5b(false);
        g40[] g40VarArr2 = new g40[g40VarArr.length + 2];
        this.b = g40VarArr2;
        System.arraycopy(g40VarArr, 0, g40VarArr2, 0, g40VarArr.length);
        this.c = yg0Var;
        this.d = v5bVar;
        g40VarArr2[g40VarArr.length] = yg0Var;
        g40VarArr2[g40VarArr.length + 1] = v5bVar;
    }

    public re3(Signature signature) {
        this.a = (byte) 6;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public re3(Cipher cipher) {
        this.a = (byte) 6;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public re3(Mac mac) {
        this.a = (byte) 6;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public re3(byte b, boolean z) {
        this.a = b;
    }

    public re3(zf7 zf7Var, TextPaint textPaint, xn0 xn0Var) {
        this.a = (byte) 24;
        this.d = zf7Var;
        this.b = textPaint;
        this.c = xn0Var;
    }

    public re3(ug3 ug3Var, wv8 wv8Var) {
        this.a = (byte) 3;
        this.d = ug3Var;
        this.b = new HashMap();
        this.c = wv8Var;
    }

    public re3(na7 na7Var, oa7 oa7Var, la7 la7Var, v87 v87Var) {
        this.a = (byte) 22;
        this.d = na7Var;
        this.b = oa7Var;
        this.c = v87Var;
    }

    public re3(la5 la5Var, p97 p97Var) {
        this.a = (byte) 10;
        this.d = la5Var;
        this.b = p97Var;
    }

    public re3(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 13;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
