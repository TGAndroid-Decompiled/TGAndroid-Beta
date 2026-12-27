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
public final class ar4 implements OnFailureListener, ev2, d5b, e5b, f35, q35, g45, za5, Continuation, af5 {
    public final byte a;

    public ar4(dr drVar) {
        this.a = (byte) 27;
    }

    public static void e(Object obj, Object obj2) {
        throw new AndroidRuntimeException("Fragment " + obj + obj2);
    }

    public static void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void h(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static void i(String str) {
        throw new RuntimeException(str);
    }

    public static void j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, ayb.B(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final long a(yqc yqcVar) {
        return -(yqcVar.value - 1000000000);
    }

    @Override
    public final void b(Object obj, float f) {
        mu4 mu4Var = (mu4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = mu4Var.g;
                mu4Var.F = f;
                layoutParams.x = (int) f;
                mu4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = mu4Var.g;
                mu4Var.G = f;
                layoutParams2.y = (int) f;
                mu4Var.v();
                return;
        }
    }

    @Override
    public final void c(Object obj, o35 o35Var, int[] iArr) {
        c35.d((c35) obj, o35Var);
    }

    @Override
    public final boolean d(t17 t17Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final long g() {
        return 0L;
    }

    @Override
    public final float get(Object obj) {
        mu4 mu4Var = (mu4) obj;
        switch (this.a) {
            case 12:
                return mu4Var.F;
            default:
                return mu4Var.G;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        j17 j17Var = c35.p0;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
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
                    po6.o(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                po6.o("SERVICE_NOT_AVAILABLE");
                return null;
            }
            po6.o("INSTANCE_ID_RESET");
            return null;
        }
        po6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        hr4 lambda$getComponents$0;
        or4 components$lambda$0;
        vr4 components$lambda$02;
        yr4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(jq2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(jq2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(jq2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(jq2Var);
                return components$lambda$02;
        }
    }

    public ar4(byte b) {
        this.a = b;
    }
}
