package defpackage;

import android.graphics.Matrix;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.WindowManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.pnv.internal.FirebasePhoneNumberVerificationRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import org.telegram.tgnet.tl.TL_wallet;
public final class nm4 implements ct2, sxa, txa, ky4, uy4, kz4, s55, Continuation, s95, q95, r95 {
    public final byte a;

    public nm4(eq eqVar) {
        this.a = (byte) 23;
    }

    public static void d(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void e(Object obj, Object obj2) {
        throw new AndroidRuntimeException("Fragment " + obj + obj2);
    }

    public static void g(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void i(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static void j(String str) {
        throw new RuntimeException(str);
    }

    public static void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override
    public final Object K(ko2 ko2Var) {
        lm4 lambda$getComponents$0;
        tm4 components$lambda$0;
        an4 components$lambda$02;
        dn4 components$lambda$1;
        switch (this.a) {
            case 0:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(ko2Var);
                return lambda$getComponents$0;
            case 1:
            case 3:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(ko2Var);
                return components$lambda$1;
            case 2:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(ko2Var);
                return components$lambda$0;
            case 4:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(ko2Var);
                return components$lambda$02;
        }
    }

    @Override
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override
    public final void b(Object obj, float f) {
        tp4 tp4Var = (tp4) obj;
        switch (this.a) {
            case 8:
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
    public final void c(Object obj, sy4 sy4Var, int[] iArr) {
        hy4.d((hy4) obj, sy4Var);
    }

    @Override
    public final boolean f(xv6 xv6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final float get(Object obj) {
        tp4 tp4Var = (tp4) obj;
        switch (this.a) {
            case 7:
                return tp4Var.E;
            default:
                return tp4Var.F;
        }
    }

    @Override
    public final long h() {
        return 0L;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        mv6 mv6Var = hy4.m0;
        return 0;
    }

    @Override
    public final TL_wallet.WalletStakingAction run() {
        switch (this.a) {
            case 26:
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
                    vi6.l(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                vi6.l("SERVICE_NOT_AVAILABLE");
                return null;
            }
            vi6.l("INSTANCE_ID_RESET");
            return null;
        }
        vi6.l("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            float f3 = i;
            float f4 = i2;
            float max = Math.max(f / f3, f2 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f3 * max)) * 0.5f, m0c.B(f4, max, f2, 0.5f));
        }
    }

    public nm4(byte b) {
        this.a = b;
    }

    @Override
    public final String mo15a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
