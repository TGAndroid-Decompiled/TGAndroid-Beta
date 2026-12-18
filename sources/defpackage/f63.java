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
public final class f63 implements b34 {
    public final Context a;

    public f63(Context context, byte b) {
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

    public static td4 d(ew4 ew4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String ew4Var2 = ew4Var.toString();
        String str2 = ew4Var.t;
        str2.getClass();
        return td4.c(illegalArgumentException, 3003, new w84(ew4Var2, (String) null, ns7.m(str2), true));
    }

    @Override
    public final void a(a6f a6fVar) {
        hv2 hv2Var = new hv2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), hv2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new l43(this, a6fVar, threadPoolExecutor, (byte) 18));
    }

    public final we3 b(MediaFormat mediaFormat, ew4 ew4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        ew4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(mz6.g(ew4Var, false, false));
            Collections.sort(arrayList, new i11(new hz6(context, ew4Var, (byte) 1), (byte) 6));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        dz6 dz6Var = (dz6) arrayList.get(i);
                        if (!dz6Var.g) {
                            arrayList2.add(dz6Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((dz6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    kz.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (dz6 dz6Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", dz6Var2.c);
                    try {
                        we3 we3Var = new we3(context2, ew4Var, mediaFormat, dz6Var2.a, true, surface);
                        we3Var.c();
                        return we3Var;
                    } catch (td4 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((td4) arrayList3.get(0));
            }
            throw d(ew4Var, "No decoders for format");
        } catch (jz6 e2) {
            v0e.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw d(ew4Var, "Querying codecs failed");
        }
    }

    public final Object c(Context context, q53 q53Var, ve8 ve8Var) {
        ad1 ad1Var = new ad1(1, wbf.a(ve8Var));
        ad1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        ad1Var.u(new d63(cancellationSignal, (byte) 0));
        y2a y2aVar = new y2a(ad1Var, (byte) 26);
        tc tcVar = new tc((byte) 1);
        context.getClass();
        i63 b = rl0.b(new rl0(this.a, (byte) 1), q53Var);
        if (b == null) {
            y2aVar.b(new s43("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            y2aVar.b(new s43("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, q53Var, cancellationSignal, tcVar, y2aVar);
        }
        return ad1Var.q();
    }

    public final void e(Context context, u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        executor.getClass();
        i63 b = rl0.b(new rl0(context, (byte) 1), u35Var);
        if (b == null) {
            e63Var.b(new r35("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, u35Var, cancellationSignal, executor, e63Var);
        }
    }

    public f63(o97 o97Var) {
        this.a = (Context) o97Var.a;
    }
}
