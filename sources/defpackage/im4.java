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
public final class im4 implements OnFailureListener, et2, nva, ova, by4, ly4, bz4, e55, Continuation, h95, f95, g95 {
    public final byte a;

    public im4(eq eqVar) {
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
        pm4 lambda$getComponents$0;
        wm4 components$lambda$0;
        dn4 components$lambda$02;
        gn4 components$lambda$1;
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
    public final String mo10a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j > 0 && j <= 1500000000) {
            return null;
        }
        return "WALLET_STAKING_PREPARED_MISMATCH";
    }

    @Override
    public final void b(Object obj, float f) {
        rp4 rp4Var = (rp4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = rp4Var.f;
                rp4Var.E = f;
                layoutParams.x = (int) f;
                rp4Var.v();
                return;
            default:
                WindowManager.LayoutParams layoutParams2 = rp4Var.f;
                rp4Var.F = f;
                layoutParams2.y = (int) f;
                rp4Var.v();
                return;
        }
    }

    @Override
    public final void c(Object obj, jy4 jy4Var, int[] iArr) {
        yx4.d((yx4) obj, jy4Var);
    }

    @Override
    public final boolean d(qu6 qu6Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final long e() {
        return 0L;
    }

    @Override
    public final float get(Object obj) {
        rp4 rp4Var = (rp4) obj;
        switch (this.a) {
            case 8:
                return rp4Var.E;
            default:
                return rp4Var.F;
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
            matrix.postTranslate((f - (f3 * max)) * 0.5f, c4c.z(f4, max, f2, 0.5f));
        }
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        gu6 gu6Var = yx4.m0;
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
                    tu3.d(string3);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                tu3.d("SERVICE_NOT_AVAILABLE");
                return null;
            }
            tu3.d("INSTANCE_ID_RESET");
            return null;
        }
        tu3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public im4(byte b) {
        this.a = b;
    }

    @Override
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        return 0L;
    }
}
