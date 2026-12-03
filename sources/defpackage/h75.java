package defpackage;

import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.LaunchActivity;
public final class h75 {
    public final CountDownLatch a = new CountDownLatch(1);
    public volatile boolean b;
    public String c;
    public String d;
    public LaunchActivity e;
    public boolean f;
    public int g;
    public CancellationSignal h;
    public AlertDialog i;

    public final void a() {
        if (!this.f && f()) {
            this.f = true;
            e();
            try {
                KeyguardManager keyguardManager = (KeyguardManager) this.e.getSystemService("keyguard");
                Intent intent = null;
                if (keyguardManager != null) {
                    intent = keyguardManager.createConfirmDeviceCredentialIntent(of6.M0(2131742528, null), null);
                }
                if (intent == null) {
                    c("AUTH_UNAVAILABLE");
                    return;
                }
                int i = xue.a;
                int i2 = i + 1;
                xue.a = i2;
                this.g = i;
                if (i2 > 22399) {
                    xue.a = 22336;
                }
                this.e.startActivityForResult(intent, i);
            } catch (Exception e) {
                ue4.g(e, true);
                c("AUTH_UNAVAILABLE");
            }
        }
    }

    public final void b() {
        FingerprintManager fingerprintManager = (FingerprintManager) this.e.getSystemService("fingerprint");
        if (fingerprintManager != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints()) {
            this.h = new CancellationSignal();
            this.i = new AlertDialog.Builder(this.e).setTitle(of6.M0(2131742528, null)).setMessage(of6.M0(2131742547, null)).setNegativeButton(of6.M0(2131752562, null), new DialogInterface.OnClickListener(this) {
                public final h75 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(DialogInterface dialogInterface, int i) {
                    byte b = r2;
                    h75 h75Var = this.b;
                    switch (b) {
                        case 0:
                            h75Var.c("AUTH_CANCELED");
                            return;
                        default:
                            h75Var.a();
                            return;
                    }
                }
            }).setPositiveButton(of6.M0(2131742509, null), new DialogInterface.OnClickListener(this) {
                public final h75 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(DialogInterface dialogInterface, int i) {
                    byte b = r2;
                    h75 h75Var = this.b;
                    switch (b) {
                        case 0:
                            h75Var.c("AUTH_CANCELED");
                            return;
                        default:
                            h75Var.a();
                            return;
                    }
                }
            }).setOnCancelListener(new at0(this, (byte) 10)).show();
            fingerprintManager.authenticate(null, this.h, 0, new g75(this), new Handler(Looper.getMainLooper()));
            return;
        }
        a();
    }

    public final void c(String str) {
        CountDownLatch countDownLatch = this.a;
        if (countDownLatch.getCount() == 0) {
            return;
        }
        this.c = str;
        countDownLatch.countDown();
    }

    public final void d() {
        this.h = new CancellationSignal();
        new BiometricPrompt.Builder(this.e).setTitle(of6.M0(2131742528, null)).setAllowedAuthenticators(32783).build().authenticate(this.h, this.e.getMainExecutor(), new f75(this));
    }

    public final void e() {
        try {
            CancellationSignal cancellationSignal = this.h;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            AlertDialog alertDialog = this.i;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
        this.i = null;
    }

    public final boolean f() {
        if (!this.b && this.a.getCount() != 0) {
            return true;
        }
        return false;
    }
}
