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
public final class fn4 implements OnFailureListener, ps2, cua, dua, fz4, pz4, f05, x65, Continuation {
    public final byte a;

    public fn4(qq qqVar) {
        this.a = (byte) 28;
    }

    public static void d(Object obj, Object obj2) {
        throw new AndroidRuntimeException("Fragment " + obj + obj2);
    }

    public static void e(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void f(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static void g(String str) {
        throw new RuntimeException(str);
    }

    public static void h(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final long B() {
        return 0L;
    }

    @Override
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, emb.B(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final void a(Object obj, nz4 nz4Var, int[] iArr) {
        cz4.d((cz4) obj, nz4Var);
    }

    @Override
    public final boolean b(uu6 uu6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void c(Object obj, float f) {
        oq4 oq4Var = (oq4) obj;
        switch (this.a) {
            case 14:
                WindowManager.LayoutParams layoutParams = oq4Var.g;
                oq4Var.F = f;
                layoutParams.x = (int) f;
                oq4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = oq4Var.g;
                oq4Var.G = f;
                layoutParams2.y = (int) f;
                oq4Var.v();
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        oq4 oq4Var = (oq4) obj;
        switch (this.a) {
            case 13:
                return oq4Var.F;
            default:
                return oq4Var.G;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        lu6 lu6Var = cz4.p0;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override
    public final Object r0(un2 un2Var) {
        mn4 lambda$getComponents$0;
        tn4 components$lambda$0;
        ao4 components$lambda$02;
        do4 components$lambda$1;
        switch (this.a) {
            case 6:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(un2Var);
                return lambda$getComponents$0;
            case 7:
            case 9:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(un2Var);
                return components$lambda$1;
            case 8:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(un2Var);
                return components$lambda$0;
            case 10:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(un2Var);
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
                    as3.d(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                as3.d("SERVICE_NOT_AVAILABLE");
                return null;
            }
            as3.d("INSTANCE_ID_RESET");
            return null;
        }
        as3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public fn4(byte b) {
        this.a = b;
    }
}
