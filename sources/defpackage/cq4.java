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
import org.telegram.tgnet.tl.TL_wallet;
public final class cq4 implements OnFailureListener, ju2, o3b, p3b, h25, r25, h35, w95, Continuation, ae5 {
    public final byte a;

    public cq4(fq fqVar) {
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

    public static void i(String str) {
        throw new RuntimeException(str);
    }

    public static void j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, cyb.B(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j > 0 && j <= 1500000000) {
            return null;
        }
        return "WALLET_STAKING_PREPARED_MISMATCH";
    }

    @Override
    public final void b(Object obj, float f) {
        nt4 nt4Var = (nt4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = nt4Var.g;
                nt4Var.F = f;
                layoutParams.x = (int) f;
                nt4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = nt4Var.g;
                nt4Var.G = f;
                layoutParams2.y = (int) f;
                nt4Var.v();
                return;
        }
    }

    @Override
    public final void c(Object obj, p25 p25Var, int[] iArr) {
        e25.d((e25) obj, p25Var);
    }

    @Override
    public final boolean d(p07 p07Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final float get(Object obj) {
        nt4 nt4Var = (nt4) obj;
        switch (this.a) {
            case 12:
                return nt4Var.F;
            default:
                return nt4Var.G;
        }
    }

    @Override
    public final long h() {
        return 0L;
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        f07 f07Var = e25.p0;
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
                    nn6.o(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                nn6.o("SERVICE_NOT_AVAILABLE");
                return null;
            }
            nn6.o("INSTANCE_ID_RESET");
            return null;
        }
        nn6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        jq4 lambda$getComponents$0;
        qq4 components$lambda$0;
        xq4 components$lambda$02;
        ar4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(pp2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(pp2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(pp2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(pp2Var);
                return components$lambda$02;
        }
    }

    public cq4(byte b) {
        this.a = b;
    }
}
