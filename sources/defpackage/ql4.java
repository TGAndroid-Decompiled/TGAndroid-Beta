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
public final class ql4 implements OnFailureListener, os2, ota, pta, kx4, vx4, ly4, Continuation, m75, k75, l75 {
    public final byte a;

    public ql4(wp wpVar) {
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
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override
    public final void b(Object obj, tx4 tx4Var, int[] iArr) {
        hx4.d((hx4) obj, tx4Var);
    }

    @Override
    public final void c(Object obj, float f) {
        ap4 ap4Var = (ap4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = ap4Var.f;
                ap4Var.E = f;
                layoutParams.x = (int) f;
                ap4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = ap4Var.f;
                ap4Var.F = f;
                layoutParams2.y = (int) f;
                ap4Var.v();
                return;
        }
    }

    @Override
    public final boolean d(ct6 ct6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        xl4 lambda$getComponents$0;
        em4 components$lambda$0;
        lm4 components$lambda$02;
        om4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(vn2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(vn2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(vn2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(vn2Var);
                return components$lambda$02;
        }
    }

    @Override
    public final float get(Object obj) {
        ap4 ap4Var = (ap4) obj;
        switch (this.a) {
            case 8:
                return ap4Var.E;
            default:
                return ap4Var.F;
        }
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        ss6 ss6Var = hx4.m0;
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
                    du3.d(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                du3.d("SERVICE_NOT_AVAILABLE");
                return null;
            }
            du3.d("INSTANCE_ID_RESET");
            return null;
        }
        du3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public ql4(byte b) {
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
