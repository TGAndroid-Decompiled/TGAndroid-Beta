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
public final class b73 implements le9, ILocationServiceProvider, w26, e25, do1, eq7 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public b73(vq4 vq4Var, vzc vzcVar, bu7 bu7Var) {
        lu7 lu7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 28;
        this.d = vq4Var;
        this.b = new ArrayList();
        bu7 bu7Var2 = bu7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            lu7Var = lu7.ECI;
            if (bu7Var2 == null) {
                break;
            }
            int i4 = bu7Var2.c;
            int i5 = b2 + bu7Var2.d;
            bu7 bu7Var3 = bu7Var2.e;
            int i6 = i3;
            lu7 lu7Var2 = bu7Var2.a;
            if ((lu7Var2 == lu7.BYTE && bu7Var3 == null && i4 != 0) || (bu7Var3 != null && i4 != bu7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (bu7Var3 != null && bu7Var3.a == lu7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.b).add(0, new cu7(this, lu7Var2, bu7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new cu7(this, lu7Var, bu7Var2.b, bu7Var2.c, 0));
            }
            i3 = i;
            bu7Var2 = bu7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = vq4Var.a;
        tb4 tb4Var = (tb4) vq4Var.d;
        if (z2) {
            cu7 cu7Var = (cu7) ((ArrayList) this.b).get(0);
            if (cu7Var != null && cu7Var.a != lu7Var && i7 != 0) {
                ((ArrayList) this.b).add(0, new cu7(this, lu7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((cu7) ((ArrayList) this.b).get(0)).a == lu7Var ? 1 : 0, new cu7(this, lu7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = vzcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = j19.F(i2);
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
        int t = t(vzcVar);
        while (i8 < i9 && !ma4.d(t, vzc.c(i8), tb4Var)) {
            i8++;
        }
        while (i8 > i && ma4.d(t, vzc.c(i8 - 1), tb4Var)) {
            i8--;
        }
        this.c = vzc.c(i8);
    }

    public static lg3 j(k67 k67Var) {
        String uri;
        boolean z;
        boolean z2;
        vq4 vq4Var = new vq4((byte) 5);
        byte[] bArr = null;
        vq4Var.d = null;
        Uri uri2 = k67Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = k67Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        obj.b = vq4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        fvc n = k67Var.c.entrySet().n();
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
        int i = r81.a;
        ?? obj2 = new Object();
        UUID uuid = k67Var.a;
        uuid.getClass();
        boolean z4 = k67Var.d;
        boolean z5 = k67Var.e;
        int[] f = oef.f(k67Var.g);
        for (int i2 : f) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            alf.f(z2);
        }
        lg3 lg3Var = new lg3(uuid, obj, hashMap, z4, (int[]) f.clone(), z5, obj2);
        byte[] bArr2 = k67Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        alf.q(lg3Var.x.isEmpty());
        lg3Var.O = bArr;
        return lg3Var;
    }

    public static String k(String str, HashMap hashMap) {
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
        return yz6.m(str, "?", sb2);
    }

    public static StringBuilder y(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            b73 b73Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            b73Var = new b73((byte) 26, z2);
                            b73Var.c = new ArrayList();
                            b73Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && b73Var != null) {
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
                        if (strArr.length >= 2 && b73Var != null) {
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
                                b73Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = cn.I(cn.k1((String) b73Var.b))) != null && I.length != 0) {
                                    b73Var.b = new String(I, str4);
                                }
                                b73Var.b = ((String) b73Var.b).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) b73Var.d).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) b73Var.c).add(str5);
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
                tk4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) b73Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) b73Var.d).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(ao8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) b73Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ao8.g().f((String) ((ArrayList) b73Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) b73Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) b73Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void A(nd0 nd0Var, int i, boolean z) {
        Long l;
        char c;
        fd0 fd0Var = (fd0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nd0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        v39 v39Var = nd0Var.c;
        adler32.update(allocate.putInt(w39.a(v39Var)).array());
        byte[] bArr = nd0Var.b;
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
                        dhf.a(nd0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((daa) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(w39.a(v39Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(fd0Var.a(v39Var, longValue, i));
            Set set = ((gd0) fd0Var.b.get(v39Var)).c;
            Long l2 = l;
            if (set.contains(ica.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(ica.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(ica.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", w39.a(v39Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(fd0Var.a(v39Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = nd0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = dhf.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void B() {
        ((yh3) this.d).c.E();
    }

    @Override
    public final void a() {
        ((dt1) this.b).c(false);
        ((e) this.c).presentFragment(new yx1((Bundle) this.d));
    }

    @Override
    public final Uri b() {
        return (Uri) this.b;
    }

    @Override
    public final void checkLocationSettings(bw5 bw5Var, oy2 oy2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((oc5) bw5Var).a);
        hj4 hj4Var = (hj4) this.c;
        xq6 xq6Var = new xq6(arrayList, false, false);
        hj4Var.getClass();
        f4c b = g4c.b();
        b.a = new jxd(xq6Var, (byte) 3);
        b.d = (char) 2426;
        hj4Var.e(0, b.a()).addOnCompleteListener(new kc5(oy2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final Uri d() {
        return (Uri) this.d;
    }

    @Override
    public final Object e() {
        return null;
    }

    @Override
    public final void f(boolean z) {
        ((dt1) this.b).c(false);
        ((e) this.c).presentFragment(new yx1((Bundle) this.d));
    }

    @Override
    public final void g(Throwable th) {
        ac7 ac7Var = (ac7) this.d;
        ru ruVar = ac7Var.h;
        bc7 bc7Var = (bc7) this.b;
        Future future = (Future) ruVar.remove(bc7Var);
        ac7Var.i.remove(bc7Var);
    }

    @Override
    public final Object mo24get() {
        Context context = (Context) ((up4) this.b).b;
        k23 k23Var = (k23) ((up4) this.c).b;
        lsa lsaVar = (lsa) ((le9) this.d).mo24get();
        context.getClass();
        k23Var.getClass();
        lsaVar.getClass();
        return gs4.a(lsaVar, new eg9(new z1(lsaVar, (byte) 4), (byte) 4), v3f.a(k23Var), new fs4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(oy2 oy2Var) {
        hj4 hj4Var = (hj4) this.b;
        hj4Var.getClass();
        f4c b = g4c.b();
        b.a = wuf.f;
        b.d = (char) 2414;
        hj4Var.e(0, b.a()).addOnCompleteListener(new kc5(oy2Var, (byte) 0));
    }

    public final void i() {
        bb7 bb7Var = (bb7) this.b;
        if (bb7Var != null) {
            int i = ((vb5) this.d).n.d;
            oa7 oa7Var = (oa7) bb7Var.b;
            oa7Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            oa7Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final void init(Context context) {
        bq bqVar = wq6.a;
        bq bqVar2 = hj4.r;
        ac5 ac5Var = ac5.c;
        xp xpVar = yp.g;
        this.b = new bc5(context, bqVar2, xpVar, ac5Var);
        this.c = new bc5(context, bqVar2, xpVar, ac5Var);
    }

    public final void l(Canvas canvas, RectF rectF, int i, float f) {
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

    public final void m(zq9 zq9Var, u95 u95Var) {
        float[] fArr;
        b73 b73Var = this;
        zq9 zq9Var2 = zq9Var;
        kc0 kc0Var = (kc0) b73Var.c;
        float[] fArr2 = (float[]) kc0Var.h;
        float[] fArr3 = (float[]) kc0Var.g;
        float[] fArr4 = (float[]) kc0Var.d;
        float[] fArr5 = (float[]) kc0Var.e;
        float[] fArr6 = (float[]) kc0Var.a;
        float[] fArr7 = (float[]) kc0Var.b;
        float[] fArr8 = (float[]) kc0Var.f;
        float[] fArr9 = (float[]) kc0Var.c;
        float[] fArr10 = (float[]) kc0Var.i;
        if (((bh0) b73Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                bh0 bh0Var = new bh0((Context) b73Var.b, 2131624343, 2131624031);
                b73Var.d = bh0Var;
                bh0Var.f("aFramePosition", q2e.r());
                ((bh0) b73Var.d).h("uTexTransformationMatrix", q2e.g());
            } catch (IOException e) {
                throw new v0d(e);
            }
        }
        int i = u95Var.b;
        int i2 = u95Var.d;
        int i3 = u95Var.c;
        q2e.n(i, i3, i2);
        kc0Var.j = new d6b(i3, i2);
        q2e.f();
        bh0 bh0Var2 = (bh0) b73Var.d;
        bh0Var2.getClass();
        GLES20.glUseProgram(bh0Var2.a);
        q2e.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        q2e.d();
        int i5 = zq9Var2.d - 1;
        while (i5 >= 0) {
            bh0 bh0Var3 = (bh0) b73Var.d;
            bh0Var3.getClass();
            u95 u95Var2 = ((l95) zq9Var2.get(i5)).a;
            int i6 = i4;
            bh0Var3.j(u95Var2.a, 0, "uTexSampler");
            d6b d6bVar = new d6b(u95Var2.c, u95Var2.d);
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
            Pair pair = db8.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((d6b) kc0Var.j).getClass();
            float f = d6bVar.a;
            d6b d6bVar2 = (d6b) kc0Var.j;
            float f2 = d6bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / d6bVar2.a, f2 / d6bVar2.b, 1.0f);
            Pair pair2 = db8.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = db8.B;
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
            bh0Var3.h("uTransformationMatrix", fArr11);
            bh0Var3.g("uAlphaScale", 1.0f);
            bh0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            q2e.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            b73Var = this;
            zq9Var2 = zq9Var;
        }
        GLES20.glDisable(i4);
        q2e.d();
    }

    public final av5 n() {
        HttpsURLConnection httpsURLConnection;
        bb7.r();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(k);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(k).openConnection();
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
                return new av5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String o() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    @Override
    public final bw5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final cw5 onCreateLocationServicesAPI(Context context, yv5 yv5Var, final zv5 zv5Var) {
        List list;
        boolean z;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ?? f5bVar = new f5b(0);
        Object f5bVar2 = new f5b(0);
        Object obj = cc5.d;
        n46 n46Var = hvd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        bq bqVar = wq6.a;
        zkf.i(bqVar, "Api must not be null");
        cw5 cw5Var = null;
        f5bVar2.put(bqVar, null);
        switch (bqVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new mc5(yv5Var));
        arrayList2.add(new fc5() {
            @Override
            public final void onConnectionFailed(vx2 vx2Var) {
                sq6 sq6Var = (sq6) zv5.this;
                if (!sq6Var.P) {
                    sq6Var.O = Boolean.FALSE;
                    if (sq6Var.H) {
                        sq6Var.H = false;
                        sq6Var.p();
                    }
                }
            }
        });
        boolean z2 = true;
        zkf.a("must call addApi() to add at least one API", !f5bVar2.isEmpty());
        v3b v3bVar = v3b.a;
        bq bqVar2 = hvd.b;
        if (f5bVar2.containsKey(bqVar2)) {
            v3bVar = (v3b) f5bVar2.get(bqVar2);
        }
        am4 am4Var = new am4(hashSet, f5bVar, packageName, name, v3bVar);
        Map map = (Map) am4Var.d;
        f5b f5bVar3 = new f5b(0);
        f5b f5bVar4 = new f5b(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((pu) f5bVar2.keySet()).iterator();
        bq bqVar3 = null;
        while (true) {
            ou ouVar = (ou) it;
            if (ouVar.hasNext()) {
                cw5 cw5Var2 = cw5Var;
                bq bqVar4 = (bq) ouVar.next();
                Object obj2 = f5bVar2.get(bqVar4);
                if (map.get(bqVar4) != null) {
                    z = z2;
                } else {
                    z = false;
                }
                f5bVar3.put(bqVar4, Boolean.valueOf(z));
                f5b f5bVar5 = f5bVar4;
                Looper looper = mainLooper;
                cwd cwdVar = new cwd(bqVar4, z);
                arrayList3.add(cwdVar);
                ArrayList arrayList4 = arrayList3;
                Map map2 = map;
                am4 am4Var2 = am4Var;
                Object obj3 = f5bVar2;
                f5b f5bVar6 = f5bVar3;
                yb5 a = bqVar4.a.a(context2, looper, am4Var2, obj2, cwdVar, cwdVar);
                f5bVar5.put(bqVar4.b, a);
                yb5 yb5Var = a;
                yb5Var.getClass();
                if (yb5Var instanceof wwd) {
                    if (bqVar3 == null) {
                        mainLooper = looper;
                        am4Var = am4Var2;
                        f5bVar4 = f5bVar5;
                        bqVar3 = bqVar4;
                        map = map2;
                        f5bVar3 = f5bVar6;
                        f5bVar2 = obj3;
                        arrayList3 = arrayList4;
                        z2 = true;
                        cw5Var = cw5Var2;
                    } else {
                        String str = bqVar4.c;
                        String str2 = bqVar3.c;
                        w5c.h(yz6.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return cw5Var2;
                    }
                } else {
                    cw5Var = cw5Var2;
                    mainLooper = looper;
                    am4Var = am4Var2;
                    f5bVar4 = f5bVar5;
                    map = map2;
                    f5bVar3 = f5bVar6;
                    f5bVar2 = obj3;
                    arrayList3 = arrayList4;
                    z2 = true;
                }
            } else {
                am4 am4Var3 = am4Var;
                ?? r17 = f5bVar3;
                ?? r11 = f5bVar4;
                ArrayList arrayList5 = arrayList3;
                cw5 cw5Var3 = cw5Var;
                Looper looper2 = mainLooper;
                if (bqVar3 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = bqVar3.c;
                    if (!equals) {
                        w5c.h(yz6.m("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return cw5Var3;
                    }
                }
                gud gudVar = new gud(context2, new ReentrantLock(), looper2, am4Var3, r17, arrayList, arrayList2, r11, gud.g(r11.values(), true), arrayList5);
                Set set = gc5.a;
                synchronized (set) {
                    set.add(gudVar);
                }
                ?? obj4 = new Object();
                obj4.a = gudVar;
                return obj4;
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        fa7 fa7Var = (fa7) obj;
        Future future = (Future) ((ac7) this.d).h.remove((bc7) this.b);
        List<zb7> list = (List) ((ac7) this.d).i.remove((bc7) this.b);
        if (!((ac7) this.d).j.i() && fa7Var != null) {
            bb7 bb7Var = ((ac7) this.d).g;
            ha7 ha7Var = (ha7) this.c;
            bb7Var.e(ha7Var.a, ha7Var, fa7Var.a, fa7Var.b);
            ib7 ib7Var = ((ac7) this.d).j;
            ha7 ha7Var2 = (ha7) this.c;
            if (!ib7Var.x || !ib7.j(ha7Var2)) {
                ib7Var.e.getClass();
            }
            ac7 ac7Var = (ac7) this.d;
            c1 c1Var = ac7Var.m;
            ha7 ha7Var3 = (ha7) this.c;
            long j = ac7Var.t;
            c1Var.removeMessages(1001, ha7Var3);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, ha7Var3), j);
            if (list != null) {
                for (zb7 zb7Var : list) {
                    try {
                        zb7Var.a((ha7) this.c);
                    } catch (RemoteException e) {
                        j3e.h("MediaSessionLegacyStub", "Exception in " + ((ha7) this.c), e);
                    }
                }
            }
        }
    }

    public final rv5 p(sv5 sv5Var) {
        InflaterInputStream inflaterInputStream;
        int i = sv5Var.c;
        InputStream inputStream = (hk9) this.b;
        if (sv5Var.d) {
            oo4 oo4Var = (oo4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((l81) oo4Var.b).read(bArr, i2, i - i2);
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
        if (!sv5Var.f) {
            if (sv5Var.e) {
                i = sv5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new rv5(inflaterInputStream, sv5Var.b, i, (uv5) this.c, sv5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final ly3 q(s67 s67Var) {
        lg3 lg3Var;
        s67Var.b.getClass();
        k67 k67Var = s67Var.b.c;
        if (k67Var == null) {
            return ly3.u;
        }
        synchronized (this.b) {
            if (!k67Var.equals((k67) this.c)) {
                this.c = k67Var;
                this.d = j(k67Var);
            }
            lg3Var = (lg3) this.d;
            lg3Var.getClass();
        }
        return lg3Var;
    }

    public final ByteBuffer r() {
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

    @Override
    public final synchronized void removeLocationUpdates(aw5 aw5Var) {
        lc5 lc5Var = (lc5) ((HashMap) this.d).remove(aw5Var);
        if (lc5Var != null) {
            hj4 hj4Var = (hj4) this.b;
            hj4Var.getClass();
            String simpleName = lc5.class.getSimpleName();
            zkf.g(simpleName, "Listener type must not be empty");
            hj4Var.c(new el6(lc5Var, simpleName), 2418).continueWith(jv3.c, vrf.f);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(bw5 bw5Var, aw5 aw5Var) {
        lc5 lc5Var = (lc5) ((HashMap) this.d).remove(aw5Var);
        if (lc5Var != null) {
            hj4 hj4Var = (hj4) this.b;
            hj4Var.getClass();
            String simpleName = lc5.class.getSimpleName();
            zkf.g(simpleName, "Listener type must not be empty");
            hj4Var.c(new el6(lc5Var, simpleName), 2418).continueWith(jv3.c, vrf.f);
        }
        lc5 lc5Var2 = new lc5(aw5Var);
        ((HashMap) this.d).put(aw5Var, lc5Var2);
        ((hj4) this.b).j(((oc5) bw5Var).a, lc5Var2, Looper.getMainLooper());
    }

    public final Paint s(float f, int i) {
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

    public final int t(vzc vzcVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cu7 cu7Var = (cu7) obj;
            int i3 = cu7Var.d;
            lu7 lu7Var = cu7Var.a;
            int a = lu7Var.a(vzcVar);
            int i4 = a + 4;
            int ordinal = lu7Var.ordinal();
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
                        i4 += cu7Var.a() << 3;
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

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                return ((ft3) this.b).a + ":" + ((String) this.c);
            case 16:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                hk9 hk9Var = (hk9) this.b;
                sb.append(hk9Var.b);
                sb.append(", ");
                sb.append(hk9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 19:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((zm2) this.d) + ')';
            case 28:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                cu7 cu7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cu7 cu7Var2 = (cu7) obj;
                    if (cu7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(cu7Var2.toString());
                    cu7Var = cu7Var2;
                }
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                aj4 aj4Var = (aj4) this.c;
                String str = "";
                while (true) {
                    aj4Var = (aj4) aj4Var.c;
                    if (aj4Var != null) {
                        Object obj2 = aj4Var.b;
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

    public final boolean u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b73.u():boolean");
    }

    public final boolean v() {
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

    public final void w(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String x() {
        if (v()) {
            String str = (String) this.d;
            this.d = null;
            return str;
        }
        ff5.o();
        return null;
    }

    public final void z(il ilVar) {
        jx8 jx8Var = (jx8) ((HashMap) this.b).remove(ilVar);
        jx8Var.getClass();
        xh3 xh3Var = (xh3) ((yh3) this.d).p.get(jx8Var);
        if (xh3Var != null) {
            synchronized (xh3Var) {
                xh3Var.d--;
            }
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void h() {
    }

    public b73(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public b73(InputStream inputStream, long j, int i, uv5 uv5Var) {
        this.a = (byte) 16;
        hk9 hk9Var = new hk9(inputStream, j, i);
        this.b = hk9Var;
        this.d = new oo4(hk9Var, (byte) 9);
        this.c = uv5Var;
    }

    public b73(String str, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public b73(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
            case 12:
                this.d = new HashMap();
                return;
            case 13:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 19:
                this.b = "    ";
                this.c = "type";
                this.d = zm2.a;
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public b73(Context context) {
        this.a = (byte) 2;
        this.b = context;
        ?? obj = new Object();
        obj.b = q2e.g();
        obj.a = q2e.g();
        obj.e = q2e.g();
        obj.f = q2e.g();
        obj.c = q2e.g();
        obj.d = q2e.g();
        obj.g = q2e.g();
        obj.h = q2e.g();
        obj.i = q2e.g();
        this.c = obj;
    }

    public b73(FirebaseMessagingService firebaseMessagingService, lo4 lo4Var, ExecutorService executorService) {
        this.a = (byte) 6;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = lo4Var;
    }

    public b73(Runnable runnable) {
        this.a = (byte) 24;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public b73(String str) {
        this.a = (byte) 29;
        aj4 aj4Var = new aj4((byte) 15, false);
        this.c = aj4Var;
        this.d = aj4Var;
        this.b = str;
    }

    public b73(h50[] h50VarArr) {
        this.a = (byte) 1;
        ?? zh0Var = new zh0();
        zh0Var.m = 0;
        zh0Var.o = 0;
        zh0Var.p = 0;
        byte[] bArr = ayc.b;
        zh0Var.n = bArr;
        zh0Var.q = bArr;
        r7b r7bVar = new r7b(false);
        h50[] h50VarArr2 = new h50[h50VarArr.length + 2];
        this.b = h50VarArr2;
        System.arraycopy(h50VarArr, 0, h50VarArr2, 0, h50VarArr.length);
        this.c = zh0Var;
        this.d = r7bVar;
        h50VarArr2[h50VarArr.length] = zh0Var;
        h50VarArr2[h50VarArr.length + 1] = r7bVar;
    }

    public b73(Signature signature) {
        this.a = (byte) 7;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public b73(Cipher cipher) {
        this.a = (byte) 7;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public b73(Mac mac) {
        this.a = (byte) 7;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public b73(byte b, boolean z) {
        this.a = b;
    }

    public b73(lh7 lh7Var, TextPaint textPaint, xo0 xo0Var) {
        this.a = (byte) 25;
        this.d = lh7Var;
        this.b = textPaint;
        this.c = xo0Var;
    }

    public b73(yh3 yh3Var, jx8 jx8Var) {
        this.a = (byte) 4;
        this.d = yh3Var;
        this.b = new HashMap();
        this.c = jx8Var;
    }

    public b73(ac7 ac7Var, bc7 bc7Var, xb7 xb7Var, ha7 ha7Var) {
        this.a = (byte) 23;
        this.d = ac7Var;
        this.b = bc7Var;
        this.c = ha7Var;
    }

    public b73(vb5 vb5Var, bb7 bb7Var) {
        this.a = (byte) 11;
        this.d = vb5Var;
        this.b = bb7Var;
    }

    public b73(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 14;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
