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
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextPaint;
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
import java.lang.ref.WeakReference;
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
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
public final class cl2 implements d79, ILocationServiceProvider, ax5, zx4, nm1 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public cl2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new Object();
                return;
            case 12:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
            case 16:
                this.d = new HashMap();
                return;
            case 17:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 23:
                this.c = "    ";
                this.d = "type";
                this.b = ek2.a;
                return;
            default:
                this.b = new HashMap();
                this.c = new HashSet();
                this.d = new ArrayList();
                return;
        }
    }

    public static hd3 j(m07 m07Var) {
        String uri;
        tm4 tm4Var = new tm4((byte) 6);
        byte[] bArr = null;
        tm4Var.e = null;
        Uri uri2 = m07Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        tm4 tm4Var2 = new tm4(uri, m07Var.f, tm4Var);
        s8f n = m07Var.c.entrySet().n();
        while (n.hasNext()) {
            Map.Entry entry = (Map.Entry) n.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) tm4Var2.e)) {
                ((HashMap) tm4Var2.e).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = i71.a;
        d8i d8iVar = new d8i((byte) 18);
        UUID uuid = m07Var.a;
        uuid.getClass();
        boolean z = m07Var.d;
        boolean z2 = m07Var.e;
        int[] f = xsh.f(m07Var.g);
        for (int i2 : f) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            wyh.f(z3);
        }
        hd3 hd3Var = new hd3(uuid, tm4Var2, hashMap, z, (int[]) f.clone(), z2, d8iVar);
        byte[] bArr2 = m07Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        wyh.q(hd3Var.x.isEmpty());
        hd3Var.O = bArr;
        return hd3Var;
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
        return zt6.o(str, "?", sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final boolean B(j47 j47Var) {
        K();
        if (((bu) this.c).get(j47Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean C(j47 j47Var, int i) {
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        l57 l57Var = (l57) ((WeakReference) this.d).get();
        if (uu2Var != null && uu2Var.e.a(i) && l57Var != null) {
            l57Var.t();
            if (l57Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean D(j47 j47Var, int i) {
        boolean z;
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        if (uu2Var != null) {
            ija ijaVar = uu2Var.d;
            ijaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.e("Use contains(Command) for custom command", z);
            for (hja hjaVar : ijaVar.a) {
                if (hjaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E(j47 j47Var, hja hjaVar) {
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        if (uu2Var != null) {
            rv5 rv5Var = uu2Var.d.a;
            hjaVar.getClass();
            if (rv5Var.contains(hjaVar) || yo2.i(hjaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String F() {
        if (z()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        wa5.o();
        return null;
    }

    public final void G(tk tkVar) {
        mq8 mq8Var = (mq8) ((HashMap) this.b).remove(tkVar);
        mq8Var.getClass();
        ve3 ve3Var = (ve3) ((we3) this.d).p.get(mq8Var);
        if (ve3Var != null) {
            synchronized (ve3Var) {
                ve3Var.d--;
            }
        }
    }

    public final void H(j47 j47Var) {
        ArrayList arrayList;
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).remove(j47Var);
        if (uu2Var != null) {
            ((bu) this.b).remove(uu2Var.a);
            l01 l01Var = uu2Var.b;
            synchronized (l01Var.d) {
                l01Var.b = true;
                arrayList = new ArrayList(((bu) l01Var.e).values());
                ((bu) l01Var.e).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jia) obj).o();
            }
            l57 l57Var = (l57) ((WeakReference) this.d).get();
            if (l57Var != null && !l57Var.i()) {
                lbf.c0(l57Var.l, new ru2(l57Var, j47Var, (byte) 0));
            }
        }
    }

    public final void I(vc0 vc0Var, int i, boolean z) {
        Long l;
        char c;
        nc0 nc0Var = (nc0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = vc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        ww8 ww8Var = vc0Var.c;
        adler32.update(allocate.putInt(xw8.a(ww8Var)).array());
        byte[] bArr = vc0Var.b;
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
                        wuh.a(vc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((a2a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(xw8.a(ww8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(nc0Var.a(ww8Var, longValue, i));
            Set set = ((oc0) nc0Var.b.get(ww8Var)).c;
            Long l2 = l;
            if (set.contains(d4a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(d4a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(d4a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", xw8.a(ww8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(nc0Var.a(ww8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = vc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = wuh.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void J() {
        ((we3) this.d).c.E();
    }

    public final void K() {
        boolean z;
        l57 l57Var = (l57) ((WeakReference) this.d).get();
        if (l57Var != null) {
            if (Looper.myLooper() == l57Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
        }
    }

    @Override
    public final Uri a() {
        return (Uri) this.b;
    }

    @Override
    public final Uri c() {
        return (Uri) this.d;
    }

    @Override
    public final void checkLocationSettings(fq5 fq5Var, pv2 pv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((g85) fq5Var).a);
        if4 if4Var = (if4) this.c;
        el6 el6Var = new el6(arrayList, false, false);
        if4Var.getClass();
        the b = uhe.b();
        b.a = new q8b(el6Var, (byte) 17);
        b.d = (char) 2426;
        if4Var.e(0, b.a()).addOnCompleteListener(new d85(pv2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final Object d() {
        return null;
    }

    public final void f(Object obj, j47 j47Var, ija ijaVar, dq8 dq8Var) {
        bu buVar = (bu) this.c;
        K();
        j47 u = u(obj);
        if (u == null) {
            ((bu) this.b).put(obj, j47Var);
            dqe dqeVar = dqe.a;
            l0f l0fVar = l0f.b;
            l57 l57Var = (l57) ((WeakReference) this.d).get();
            if (l57Var != null) {
                l57Var.t();
                sq8 sq8Var = l57Var.t;
                dqeVar = sq8Var.T0();
                if (sq8Var.m0(30)) {
                    l0fVar = sq8Var.f0();
                }
            }
            buVar.put(j47Var, new uu2(obj, new l01((byte) 5), ijaVar, dq8Var, dqeVar, l0fVar));
            return;
        }
        uu2 uu2Var = (uu2) buVar.get(u);
        uu2Var.getClass();
        uu2Var.d = ijaVar;
        uu2Var.e = dq8Var;
    }

    public final void g(j47 j47Var, int i, tu2 tu2Var) {
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        if (uu2Var != null) {
            dq8 dq8Var = uu2Var.g;
            dq8Var.getClass();
            cq8 cq8Var = new cq8(dq8Var);
            cq8Var.a.c(i);
            uu2Var.g = cq8Var.b();
            uu2Var.c.add(tu2Var);
        }
    }

    @Override
    public final Object mo6get() {
        Context context = (Context) ((zd3) this.b).b;
        jz2 jz2Var = (jz2) ((zd3) this.c).b;
        pja pjaVar = (pja) ((d79) this.d).mo6get();
        context.getClass();
        jz2Var.getClass();
        pjaVar.getClass();
        return do4.a(pjaVar, new xa8(new z1(pjaVar, (byte) 4), (byte) 13), pih.a(jz2Var), new co4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(pv2 pv2Var) {
        if4 if4Var = (if4) this.b;
        if4Var.getClass();
        the b = uhe.b();
        b.a = d8i.f;
        b.d = (char) 2414;
        if4Var.e(0, b.a()).addOnCompleteListener(new d85(pv2Var, (byte) 0));
    }

    @Override
    public final void h(Throwable th) {
        d67 d67Var = (d67) this.d;
        bu buVar = d67Var.h;
        e67 e67Var = (e67) this.b;
        Future future = (Future) buVar.remove(e67Var);
        d67Var.i.remove(e67Var);
    }

    public final void i() {
        d57 d57Var = (d57) this.b;
        if (d57Var != null) {
            int i = ((n75) this.d).n.d;
            q47 q47Var = (q47) d57Var.b;
            q47Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            q47Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final void init(Context context) {
        mp mpVar = dl6.a;
        mp mpVar2 = if4.r;
        t75 t75Var = t75.c;
        ip ipVar = jp.g;
        this.b = new u75(context, mpVar2, ipVar, t75Var);
        this.c = new u75(context, mpVar2, ipVar, t75Var);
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

    public final void m(gj9 gj9Var, n55 n55Var) {
        float[] fArr;
        cl2 cl2Var = this;
        gj9 gj9Var2 = gj9Var;
        sb0 sb0Var = (sb0) cl2Var.c;
        float[] fArr2 = (float[]) sb0Var.h;
        float[] fArr3 = (float[]) sb0Var.g;
        float[] fArr4 = (float[]) sb0Var.d;
        float[] fArr5 = (float[]) sb0Var.e;
        float[] fArr6 = (float[]) sb0Var.a;
        float[] fArr7 = (float[]) sb0Var.b;
        float[] fArr8 = (float[]) sb0Var.f;
        float[] fArr9 = (float[]) sb0Var.c;
        float[] fArr10 = (float[]) sb0Var.i;
        if (((fg0) cl2Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                fg0 fg0Var = new fg0((Context) cl2Var.b, 2131624343, 2131624031);
                cl2Var.d = fg0Var;
                fg0Var.f("aFramePosition", agg.r());
                ((fg0) cl2Var.d).h("uTexTransformationMatrix", agg.g());
            } catch (IOException e) {
                throw new hef(e);
            }
        }
        int i = n55Var.b;
        int i2 = n55Var.d;
        int i3 = n55Var.c;
        agg.n(i, i3, i2);
        sb0Var.j = new pwa(i3, i2);
        agg.f();
        fg0 fg0Var2 = (fg0) cl2Var.d;
        fg0Var2.getClass();
        GLES20.glUseProgram(fg0Var2.a);
        agg.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        agg.d();
        int i5 = gj9Var2.d - 1;
        while (i5 >= 0) {
            fg0 fg0Var3 = (fg0) cl2Var.d;
            fg0Var3.getClass();
            n55 n55Var2 = ((e55) gj9Var2.get(i5)).a;
            int i6 = i4;
            fg0Var3.j(n55Var2.a, 0, "uTexSampler");
            pwa pwaVar = new pwa(n55Var2.c, n55Var2.d);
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
            Pair pair = z48.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((pwa) sb0Var.j).getClass();
            float f = pwaVar.a;
            pwa pwaVar2 = (pwa) sb0Var.j;
            float f2 = pwaVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / pwaVar2.a, f2 / pwaVar2.b, 1.0f);
            Pair pair2 = z48.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = z48.B;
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
            fg0Var3.h("uTransformationMatrix", fArr11);
            fg0Var3.g("uAlphaScale", 1.0f);
            fg0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            agg.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            cl2Var = this;
            gj9Var2 = gj9Var;
        }
        GLES20.glDisable(i4);
        agg.d();
    }

    public final ep5 n() {
        HttpsURLConnection httpsURLConnection;
        d57.x();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.c, (HashMap) this.b);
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
                return new ep5(responseCode, sb);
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
    public final fq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final gq5 onCreateLocationServicesAPI(Context context, cq5 cq5Var, final dq5 dq5Var) {
        List list;
        boolean z;
        qva qvaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? qvaVar2 = new qva(0);
        ?? qvaVar3 = new qva(0);
        Object obj = v75.d;
        sy5 sy5Var = r8g.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        mp mpVar = dl6.a;
        ryh.i(mpVar, "Api must not be null");
        gq5 gq5Var = null;
        qvaVar3.put(mpVar, null);
        switch (mpVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new f85(cq5Var));
        arrayList2.add(new y75() {
            @Override
            public final void onConnectionFailed(wu2 wu2Var) {
                zk6 zk6Var = (zk6) dq5.this;
                if (!zk6Var.P) {
                    zk6Var.O = Boolean.FALSE;
                    if (zk6Var.H) {
                        zk6Var.H = false;
                        zk6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        ryh.a("must call addApi() to add at least one API", !qvaVar3.isEmpty());
        iua iuaVar = iua.a;
        mp mpVar2 = r8g.b;
        if (qvaVar3.containsKey(mpVar2)) {
            iuaVar = (iua) qvaVar3.get(mpVar2);
        }
        bi4 bi4Var = new bi4(hashSet, qvaVar2, packageName, name, iuaVar);
        Map map = (Map) bi4Var.d;
        qva qvaVar4 = new qva(0);
        qva qvaVar5 = new qva(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((zt) qvaVar3.keySet()).iterator();
        mp mpVar3 = null;
        qva qvaVar6 = qvaVar4;
        qva qvaVar7 = qvaVar3;
        while (true) {
            yt ytVar = (yt) it;
            if (ytVar.hasNext()) {
                gq5 gq5Var2 = gq5Var;
                mp mpVar4 = (mp) ytVar.next();
                Object obj2 = qvaVar7.get(mpVar4);
                if (map.get(mpVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                qvaVar6.put(mpVar4, Boolean.valueOf(z));
                qva qvaVar8 = qvaVar5;
                m9g m9gVar = new m9g(mpVar4, z);
                arrayList3.add(m9gVar);
                Map map2 = map;
                bi4 bi4Var2 = bi4Var;
                Looper looper = mainLooper;
                mp mpVar5 = mpVar3;
                qva qvaVar9 = qvaVar6;
                qva qvaVar10 = qvaVar7;
                q75 a = mpVar4.a.a(context2, looper, bi4Var2, obj2, m9gVar, m9gVar);
                qvaVar8.put(mpVar4.b, a);
                q75 q75Var = a;
                q75Var.getClass();
                if (q75Var instanceof fag) {
                    if (mpVar5 == null) {
                        mainLooper = looper;
                        bi4Var = bi4Var2;
                        qvaVar5 = qvaVar8;
                        mpVar3 = mpVar4;
                        map = map2;
                        qvaVar = qvaVar9;
                        z2 = false;
                        z3 = true;
                        gq5Var = gq5Var2;
                    } else {
                        String str = mpVar4.c;
                        String str2 = mpVar5.c;
                        rfe.b(zt6.q(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return gq5Var2;
                    }
                } else {
                    gq5Var = gq5Var2;
                    mainLooper = looper;
                    bi4Var = bi4Var2;
                    qvaVar5 = qvaVar8;
                    mpVar3 = mpVar5;
                    map = map2;
                    qvaVar = qvaVar9;
                    z2 = false;
                    z3 = true;
                }
                qvaVar7 = qvaVar10;
                qvaVar6 = qvaVar;
            } else {
                bi4 bi4Var3 = bi4Var;
                bu buVar = qvaVar6;
                bu buVar2 = qvaVar5;
                mp mpVar6 = mpVar3;
                gq5 gq5Var3 = gq5Var;
                Looper looper2 = mainLooper;
                if (mpVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = mpVar6.c;
                    if (!equals) {
                        rfe.b(zt6.o("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return gq5Var3;
                    }
                }
                q7g q7gVar = new q7g(context2, new ReentrantLock(), looper2, bi4Var3, buVar, arrayList, arrayList2, buVar2, q7g.f(buVar2.values(), true), arrayList3);
                Set set = z75.a;
                synchronized (set) {
                    set.add(q7gVar);
                }
                cf3 cf3Var = new cf3((byte) 10, false);
                cf3Var.b = q7gVar;
                return cf3Var;
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        h47 h47Var = (h47) obj;
        Future future = (Future) ((d67) this.d).h.remove((e67) this.b);
        List<c67> list = (List) ((d67) this.d).i.remove((e67) this.b);
        if (!((d67) this.d).j.i() && h47Var != null) {
            cl2 cl2Var = ((d67) this.d).g;
            j47 j47Var = (j47) this.c;
            cl2Var.f(j47Var.a, j47Var, h47Var.a, h47Var.b);
            l57 l57Var = ((d67) this.d).j;
            j47 j47Var2 = (j47) this.c;
            if (!l57Var.x || !l57.j(j47Var2)) {
                l57Var.e.getClass();
            }
            d67 d67Var = (d67) this.d;
            c1 c1Var = d67Var.m;
            j47 j47Var3 = (j47) this.c;
            long j = d67Var.t;
            c1Var.removeMessages(1001, j47Var3);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, j47Var3), j);
            if (list != null) {
                for (c67 c67Var : list) {
                    try {
                        c67Var.a((j47) this.c);
                    } catch (RemoteException e) {
                        tgg.h("MediaSessionLegacyStub", "Exception in " + ((j47) this.c), e);
                    }
                }
            }
        }
    }

    public final void p(uu2 uu2Var) {
        we6 we6Var;
        l57 l57Var = (l57) ((WeakReference) this.d).get();
        if (l57Var == null) {
            return;
        }
        K();
        do {
            tu2 tu2Var = (tu2) uu2Var.c.poll();
            if (tu2Var == null) {
                uu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            u(uu2Var.a);
            atomicReference.set(tu2Var.run());
            we6Var = (we6) atomicReference.get();
        } while (we6Var.isDone());
        we6Var.b(new ip1(this, l57Var, uu2Var, (byte) 26), cs3.a);
    }

    public final void q(final j47 j47Var) {
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        if (uu2Var != null) {
            final dq8 dq8Var = uu2Var.g;
            uu2Var.g = dq8.b;
            uu2Var.c.add(new tu2(j47Var, dq8Var) {
                public final j47 b;

                @Override
                public final we6 run() {
                    l57 l57Var = (l57) ((WeakReference) cl2.this.d).get();
                    if (l57Var != null) {
                        l57Var.n(this.b);
                    }
                    return uu5.b;
                }
            });
            if (uu2Var.f) {
                return;
            }
            uu2Var.f = true;
            p(uu2Var);
        }
    }

    public final vp5 r(wp5 wp5Var) {
        InflaterInputStream inflaterInputStream;
        int i = wp5Var.c;
        InputStream inputStream = (uc9) this.b;
        if (wp5Var.d) {
            nk4 nk4Var = (nk4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((c71) nk4Var.a).read(bArr, i2, i - i2);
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
        if (!wp5Var.f) {
            if (wp5Var.e) {
                i = wp5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new vp5(inflaterInputStream, wp5Var.b, i, (yp5) this.c, wp5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    @Override
    public final synchronized void removeLocationUpdates(eq5 eq5Var) {
        e85 e85Var = (e85) ((HashMap) this.d).remove(eq5Var);
        if (e85Var != null) {
            if4 if4Var = (if4) this.b;
            if4Var.getClass();
            String simpleName = e85.class.getSimpleName();
            ryh.g(simpleName, "Listener type must not be empty");
            if4Var.c(new xe6(e85Var, simpleName), 2418).continueWith(ds3.c, d5i.f);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(fq5 fq5Var, eq5 eq5Var) {
        e85 e85Var = (e85) ((HashMap) this.d).remove(eq5Var);
        if (e85Var != null) {
            if4 if4Var = (if4) this.b;
            if4Var.getClass();
            String simpleName = e85.class.getSimpleName();
            ryh.g(simpleName, "Listener type must not be empty");
            if4Var.c(new xe6(e85Var, simpleName), 2418).continueWith(ds3.c, d5i.f);
        }
        e85 e85Var2 = new e85(eq5Var);
        ((HashMap) this.d).put(eq5Var, e85Var2);
        ((if4) this.b).j(((g85) fq5Var).a, e85Var2, Looper.getMainLooper());
    }

    public final fv3 s(u07 u07Var) {
        hd3 hd3Var;
        u07Var.b.getClass();
        m07 m07Var = u07Var.b.c;
        if (m07Var == null) {
            return fv3.u;
        }
        synchronized (this.b) {
            if (!m07Var.equals((m07) this.c)) {
                this.c = m07Var;
                this.d = j(m07Var);
            }
            hd3Var = (hd3) this.d;
            hd3Var.getClass();
        }
        return hd3Var;
    }

    public final fv5 t() {
        K();
        return fv5.q(((bu) this.b).values());
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((yp3) this.b).a + ":" + ((String) this.c);
            case 20:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                uc9 uc9Var = (uc9) this.b;
                sb.append(uc9Var.b);
                sb.append(", ");
                sb.append(uc9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 23:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.d) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((ek2) this.b) + ')';
            default:
                return super.toString();
        }
    }

    public final j47 u(Object obj) {
        K();
        return (j47) ((bu) this.b).get(obj);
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

    public final l01 x(j47 j47Var) {
        K();
        uu2 uu2Var = (uu2) ((bu) this.c).get(j47Var);
        if (uu2Var != null) {
            return uu2Var.b;
        }
        return null;
    }

    public final boolean y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl2.y():boolean");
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
    public final void b() {
    }

    @Override
    public final void e() {
    }

    public cl2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public cl2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cl2(byte b, boolean z) {
        this.a = b;
    }

    public cl2(InputStream inputStream, long j, int i, yp5 yp5Var) {
        this.a = (byte) 20;
        uc9 uc9Var = new uc9(inputStream, j, i);
        this.b = uc9Var;
        this.d = new nk4(uc9Var);
        this.c = yp5Var;
    }

    public cl2(String str, HashMap hashMap) {
        this.a = (byte) 19;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public cl2(Context context) {
        this.a = (byte) 5;
        this.b = context;
        ?? obj = new Object();
        obj.b = agg.g();
        obj.a = agg.g();
        obj.e = agg.g();
        obj.f = agg.g();
        obj.c = agg.g();
        obj.d = agg.g();
        obj.g = agg.g();
        obj.h = agg.g();
        obj.i = agg.g();
        this.c = obj;
    }

    public cl2(FirebaseMessagingService firebaseMessagingService, d17 d17Var, ExecutorService executorService) {
        this.a = (byte) 9;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = d17Var;
    }

    public cl2(Runnable runnable) {
        this.a = (byte) 28;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public cl2(l57 l57Var) {
        this.a = (byte) 2;
        this.b = new qva(0);
        this.c = new qva(0);
        this.d = new WeakReference(l57Var);
    }

    public cl2(q40[] q40VarArr) {
        this.a = (byte) 4;
        ?? dh0Var = new dh0();
        dh0Var.m = 0;
        dh0Var.o = 0;
        dh0Var.p = 0;
        byte[] bArr = lbf.b;
        dh0Var.n = bArr;
        dh0Var.q = bArr;
        dya dyaVar = new dya(false);
        q40[] q40VarArr2 = new q40[q40VarArr.length + 2];
        this.b = q40VarArr2;
        System.arraycopy(q40VarArr, 0, q40VarArr2, 0, q40VarArr.length);
        this.c = dh0Var;
        this.d = dyaVar;
        q40VarArr2[q40VarArr.length] = dh0Var;
        q40VarArr2[q40VarArr.length + 1] = dyaVar;
    }

    public cl2(Signature signature) {
        this.a = (byte) 10;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public cl2(Cipher cipher) {
        this.a = (byte) 10;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public cl2(Mac mac) {
        this.a = (byte) 10;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public cl2(jb7 jb7Var, TextPaint textPaint, xn0 xn0Var) {
        this.a = (byte) 29;
        this.d = jb7Var;
        this.b = textPaint;
        this.c = xn0Var;
    }

    public cl2(we3 we3Var, mq8 mq8Var) {
        this.a = (byte) 7;
        this.d = we3Var;
        this.b = new HashMap();
        this.c = mq8Var;
    }

    public cl2(d67 d67Var, e67 e67Var, b67 b67Var, j47 j47Var) {
        this.a = (byte) 27;
        this.d = d67Var;
        this.b = e67Var;
        this.c = j47Var;
    }
}
