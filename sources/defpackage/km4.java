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
public final class km4 implements OnFailureListener, et2, qva, rva, dy4, ny4, dz4, g55, Continuation, j95, h95, i95 {
    public final byte a;

    public km4(eq eqVar) {
        this.a = (byte) 24;
    }

    public static void f(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void g(Object obj, Object obj2) {
        throw new AndroidRuntimeException("Fragment " + obj + obj2);
    }

    public static void h(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void i(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static void j(String str) {
        throw new RuntimeException(str);
    }

    public static void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final Object H(mo2 mo2Var) {
        rm4 lambda$getComponents$0;
        ym4 components$lambda$0;
        fn4 components$lambda$02;
        in4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(mo2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(mo2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(mo2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(mo2Var);
                return components$lambda$02;
        }
    }

    @Override
    public final String mo16a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j > 0 && j <= 1500000000) {
            return null;
        }
        return "WALLET_STAKING_PREPARED_MISMATCH";
    }

    @Override
    public final void b(Object obj, float f) {
        tp4 tp4Var = (tp4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = tp4Var.f;
                tp4Var.E = f;
                layoutParams.x = (int) f;
                tp4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = tp4Var.f;
                tp4Var.F = f;
                layoutParams2.y = (int) f;
                tp4Var.v();
                return;
        }
    }

    @Override
    public final void c(Object obj, ly4 ly4Var, int[] iArr) {
        ay4.d((ay4) obj, ly4Var);
    }

    @Override
    public final boolean d(tu6 tu6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final long e() {
        return 0L;
    }

    @Override
    public final float get(Object obj) {
        tp4 tp4Var = (tp4) obj;
        switch (this.a) {
            case 8:
                return tp4Var.E;
            default:
                return tp4Var.F;
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, j4c.z(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        iu6 iu6Var = ay4.m0;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override
    public final TL_wallet.WalletStakingAction run() {
        switch (this.a) {
            case 27:
                return new TL_wallet.walletStakingActionWithdrawPending();
            default:
                return new TL_wallet.walletStakingActionDeposit();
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
                    vu3.d(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                vu3.d("SERVICE_NOT_AVAILABLE");
                return null;
            }
            vu3.d("INSTANCE_ID_RESET");
            return null;
        }
        vu3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public km4(byte b) {
        this.a = b;
    }

    @Override
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        return 0L;
    }
}
