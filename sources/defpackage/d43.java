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
public final class d43 {
    public final Context a;

    public d43(v37 v37Var) {
        this.a = (Context) v37Var.b;
    }

    public static bb4 c(dt4 dt4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String dt4Var2 = dt4Var.toString();
        String str2 = dt4Var.t;
        str2.getClass();
        return bb4.c(illegalArgumentException, 3003, new h64(dt4Var2, (String) null, sm7.m(str2), true));
    }

    public final uc3 a(MediaFormat mediaFormat, dt4 dt4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        dt4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(rt6.g(dt4Var, false, false));
            Collections.sort(arrayList, new a11(new mt6(context, dt4Var, (byte) 1), (byte) 7));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        it6 it6Var = (it6) arrayList.get(i);
                        if (!it6Var.g) {
                            arrayList2.add(it6Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((it6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    vz.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (it6 it6Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", it6Var2.c);
                    try {
                        uc3 uc3Var = new uc3(context2, dt4Var, mediaFormat, it6Var2.a, true, surface);
                        uc3Var.c();
                        return uc3Var;
                    } catch (bb4 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((bb4) arrayList3.get(0));
            }
            throw c(dt4Var, "No decoders for format");
        } catch (ot6 e2) {
            cdg.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw c(dt4Var, "Querying codecs failed");
        }
    }

    public final Object b(Context context, o33 o33Var, j88 j88Var) {
        lc1 lc1Var = new lc1(1, dph.a(j88Var));
        lc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        lc1Var.u(new b43(cancellationSignal, (byte) 0));
        yu9 yu9Var = new yu9(lc1Var, (byte) 26);
        lc lcVar = new lc((byte) 1);
        context.getClass();
        g43 b = s43.b(new s43(this.a, (byte) 0), o33Var);
        if (b == null) {
            yu9Var.r(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            yu9Var.r(new r23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, o33Var, cancellationSignal, lcVar, yu9Var);
        }
        return lc1Var.q();
    }

    public final void d(Context context, s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        executor.getClass();
        g43 b = s43.b(new s43(context, (byte) 0), s05Var);
        if (b == null) {
            c43Var.r(new p05("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, s05Var, cancellationSignal, executor, c43Var);
        }
    }

    public d43(Context context) {
        context.getClass();
        this.a = context;
    }
}
