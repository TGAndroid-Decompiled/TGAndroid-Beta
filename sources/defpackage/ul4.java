package defpackage;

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
public final class ul4 implements OnFailureListener, ts2, lua, mua, px4, zx4, py4, Continuation, r85, p85, q85 {
    public final byte a;

    public ul4(dq dqVar) {
        this.a = (byte) 23;
    }

    public static void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void f(Object obj, Object obj2) {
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

    public static void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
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
        gp4 gp4Var = (gp4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = gp4Var.f;
                gp4Var.E = f;
                layoutParams.x = (int) f;
                gp4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = gp4Var.f;
                gp4Var.F = f;
                layoutParams2.y = (int) f;
                gp4Var.v();
                return;
        }
    }

    @Override
    public final void c(Object obj, xx4 xx4Var, int[] iArr) {
        mx4.d((mx4) obj, xx4Var);
    }

    @Override
    public final boolean d(hu6 hu6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        bm4 lambda$getComponents$0;
        im4 components$lambda$0;
        pm4 components$lambda$02;
        sm4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(ao2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(ao2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(ao2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(ao2Var);
                return components$lambda$02;
        }
    }

    @Override
    public final float get(Object obj) {
        gp4 gp4Var = (gp4) obj;
        switch (this.a) {
            case 8:
                return gp4Var.E;
            default:
                return gp4Var.F;
        }
    }

    @Override
    public final Object h(Object obj) {
        Integer num = (Integer) obj;
        xt6 xt6Var = mx4.m0;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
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
                    hu3.d(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                hu3.d("SERVICE_NOT_AVAILABLE");
                return null;
            }
            hu3.d("INSTANCE_ID_RESET");
            return null;
        }
        hu3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public ul4(byte b) {
        this.a = b;
    }

    @Override
    public final String mo24a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
