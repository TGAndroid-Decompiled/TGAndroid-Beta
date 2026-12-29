package defpackage;

import android.graphics.Matrix;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.WindowManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.pnv.internal.FirebasePhoneNumberVerificationRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
public final class gn4 implements OnFailureListener, qs2, wva, xva, gz4, qz4, g05, y65, Continuation, ya5 {
    public final byte a;

    public gn4(qq qqVar) {
        this.a = (byte) 27;
    }

    public static void e(Object obj, Object obj2) {
        throw new AndroidRuntimeException("Fragment " + obj + obj2);
    }

    public static void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static void h(String str) {
        throw new RuntimeException(str);
    }

    public static void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final long B() {
        return 0L;
    }

    @Override
    public final void V(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, mob.B(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final long a(bmd bmdVar) {
        return -(bmdVar.value - 1000000000);
    }

    @Override
    public final void b(Object obj, oz4 oz4Var, int[] iArr) {
        dz4.d((dz4) obj, oz4Var);
    }

    @Override
    public final void c(Object obj, float f) {
        pq4 pq4Var = (pq4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = pq4Var.g;
                pq4Var.F = f;
                layoutParams.x = (int) f;
                pq4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = pq4Var.g;
                pq4Var.G = f;
                layoutParams2.y = (int) f;
                pq4Var.v();
                return;
        }
    }

    @Override
    public final boolean d(bw6 bw6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final float get(Object obj) {
        pq4 pq4Var = (pq4) obj;
        switch (this.a) {
            case 12:
                return pq4Var.F;
            default:
                return pq4Var.G;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        rv6 rv6Var = dz4.p0;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        nn4 lambda$getComponents$0;
        un4 components$lambda$0;
        bo4 components$lambda$02;
        eo4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(vn2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(vn2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(vn2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(vn2Var);
                return components$lambda$02;
        }
    }

    @Override
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString("error");
            if (!"RST".equals(string3)) {
                if (string3 != null) {
                    ej6.n(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                ej6.n("SERVICE_NOT_AVAILABLE");
                return null;
            }
            ej6.n("INSTANCE_ID_RESET");
            return null;
        }
        ej6.n("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public gn4(byte b) {
        this.a = b;
    }
}
