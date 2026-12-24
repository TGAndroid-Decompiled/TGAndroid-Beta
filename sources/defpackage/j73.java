package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class j73 implements j44 {
    public final Context a;

    public j73(Context context, byte b) {
        switch (b) {
            case 2:
                this.a = context.getApplicationContext();
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static xe4 d(ix4 ix4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String ix4Var2 = ix4Var.toString();
        String str2 = ix4Var.t;
        str2.getClass();
        return xe4.c(illegalArgumentException, 3003, new da4(ix4Var2, (String) null, zt7.m(str2), true));
    }

    @Override
    public final void a(n8f n8fVar) {
        kw2 kw2Var = new kw2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), kw2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new x33(this, n8fVar, threadPoolExecutor, (byte) 19));
    }

    public final zf3 b(MediaFormat mediaFormat, ix4 ix4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        ix4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(x07.g(ix4Var, false, false));
            Collections.sort(arrayList, new i21(new s07(context, ix4Var, (byte) 1), (byte) 6));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        o07 o07Var = (o07) arrayList.get(i);
                        if (!o07Var.g) {
                            arrayList2.add(o07Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((o07) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    m00.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (o07 o07Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", o07Var2.c);
                    try {
                        zf3 zf3Var = new zf3(context2, ix4Var, mediaFormat, o07Var2.a, true, surface);
                        zf3Var.c();
                        return zf3Var;
                    } catch (xe4 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((xe4) arrayList3.get(0));
            }
            throw d(ix4Var, "No decoders for format");
        } catch (u07 e2) {
            j3e.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw d(ix4Var, "Querying codecs failed");
        }
    }

    public final Object c(Context context, t63 t63Var, jg8 jg8Var) {
        zd1 zd1Var = new zd1(1, jef.a(jg8Var));
        zd1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        zd1Var.u(new h73(cancellationSignal, (byte) 0));
        n4a n4aVar = new n4a(zd1Var, (byte) 26);
        oc ocVar = new oc((byte) 1);
        context.getClass();
        m73 a = rm0.a(new rm0(this.a, (byte) 1), t63Var);
        if (a == null) {
            n4aVar.b(new u53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            n4aVar.b(new u53("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, t63Var, cancellationSignal, ocVar, n4aVar);
        }
        return zd1Var.q();
    }

    public final void e(Context context, y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        executor.getClass();
        m73 a = rm0.a(new rm0(context, (byte) 1), y45Var);
        if (a == null) {
            i73Var.b(new v45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, y45Var, cancellationSignal, executor, i73Var);
        }
    }

    public j73(bm2 bm2Var) {
        this.a = (Context) bm2Var.b;
    }
}
