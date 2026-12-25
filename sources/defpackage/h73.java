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
public final class h73 implements h44 {
    public final Context a;

    public h73(Context context, byte b) {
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

    public static ve4 d(gx4 gx4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String gx4Var2 = gx4Var.toString();
        String str2 = gx4Var.t;
        str2.getClass();
        return ve4.c(illegalArgumentException, 3003, new ba4(gx4Var2, (String) null, lt7.m(str2), true));
    }

    @Override
    public final void a(j7f j7fVar) {
        iw2 iw2Var = new iw2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), iw2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new v33(this, j7fVar, threadPoolExecutor, (byte) 19));
    }

    public final xf3 b(MediaFormat mediaFormat, gx4 gx4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        gx4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(i07.g(gx4Var, false, false));
            Collections.sort(arrayList, new g21(new d07(context, gx4Var, (byte) 1), (byte) 7));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        zz6 zz6Var = (zz6) arrayList.get(i);
                        if (!zz6Var.g) {
                            arrayList2.add(zz6Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((zz6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    m00.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (zz6 zz6Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", zz6Var2.c);
                    try {
                        xf3 xf3Var = new xf3(context2, gx4Var, mediaFormat, zz6Var2.a, true, surface);
                        xf3Var.c();
                        return xf3Var;
                    } catch (ve4 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((ve4) arrayList3.get(0));
            }
            throw d(gx4Var, "No decoders for format");
        } catch (f07 e2) {
            b2e.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw d(gx4Var, "Querying codecs failed");
        }
    }

    public final Object c(Context context, r63 r63Var, jf8 jf8Var) {
        xd1 xd1Var = new xd1(1, fdf.a(jf8Var));
        xd1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xd1Var.u(new f73(cancellationSignal, (byte) 0));
        m3a m3aVar = new m3a(xd1Var, (byte) 26);
        oc ocVar = new oc((byte) 1);
        context.getClass();
        k73 a = rm0.a(new rm0(this.a, (byte) 1), r63Var);
        if (a == null) {
            m3aVar.b(new s53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            m3aVar.b(new s53("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, r63Var, cancellationSignal, ocVar, m3aVar);
        }
        return xd1Var.q();
    }

    public final void e(Context context, w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        executor.getClass();
        k73 a = rm0.a(new rm0(context, (byte) 1), w45Var);
        if (a == null) {
            g73Var.b(new t45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, w45Var, cancellationSignal, executor, g73Var);
        }
    }

    public h73(zl2 zl2Var) {
        this.a = (Context) zl2Var.b;
    }
}
