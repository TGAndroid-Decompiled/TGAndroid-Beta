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
public final class e43 {
    public final Context a;

    public e43(c57 c57Var) {
        this.a = (Context) c57Var.b;
    }

    public static cb4 c(et4 et4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String et4Var2 = et4Var.toString();
        String str2 = et4Var.t;
        str2.getClass();
        return cb4.c(illegalArgumentException, 3003, new i64(et4Var2, (String) null, xn7.m(str2), true));
    }

    public final vc3 a(MediaFormat mediaFormat, et4 et4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        et4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(yu6.g(et4Var, false, false));
            Collections.sort(arrayList, new b11(new tu6(context, et4Var, (byte) 1), (byte) 7));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        pu6 pu6Var = (pu6) arrayList.get(i);
                        if (!pu6Var.g) {
                            arrayList2.add(pu6Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((pu6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    vz.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (pu6 pu6Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", pu6Var2.c);
                    try {
                        vc3 vc3Var = new vc3(context2, et4Var, mediaFormat, pu6Var2.a, true, surface);
                        vc3Var.c();
                        return vc3Var;
                    } catch (cb4 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((cb4) arrayList3.get(0));
            }
            throw c(et4Var, "No decoders for format");
        } catch (vu6 e2) {
            tgg.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw c(et4Var, "Querying codecs failed");
        }
    }

    public final Object b(Context context, p33 p33Var, ba8 ba8Var) {
        mc1 mc1Var = new mc1(1, ish.a(ba8Var));
        mc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mc1Var.u(new c43(cancellationSignal, (byte) 0));
        sw9 sw9Var = new sw9(mc1Var, (byte) 26);
        lc lcVar = new lc((byte) 1);
        context.getClass();
        h43 b = t43.b(new t43(this.a, (byte) 0), p33Var);
        if (b == null) {
            sw9Var.r(new s23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            sw9Var.r(new s23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, p33Var, cancellationSignal, lcVar, sw9Var);
        }
        return mc1Var.q();
    }

    public final void d(Context context, t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        executor.getClass();
        h43 b = t43.b(new t43(context, (byte) 0), t05Var);
        if (b == null) {
            d43Var.r(new q05("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, t05Var, cancellationSignal, executor, d43Var);
        }
    }

    public e43(Context context) {
        context.getClass();
        this.a = context;
    }
}
