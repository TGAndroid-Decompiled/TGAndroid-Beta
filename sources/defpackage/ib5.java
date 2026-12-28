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
public final class ib5 {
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
                    intent = keyguardManager.createConfirmDeviceCredentialIntent(ki6.M0(2131742330, null), null);
                }
                if (intent == null) {
                    c("AUTH_UNAVAILABLE");
                    return;
                }
                int i = zmh.a;
                int i2 = i + 1;
                zmh.a = i2;
                this.g = i;
                if (i2 > 22399) {
                    zmh.a = 22336;
                }
                this.e.startActivityForResult(intent, i);
            } catch (Exception e) {
                tg4.g(e, true);
                c("AUTH_UNAVAILABLE");
            }
        }
    }

    public final void b() {
        FingerprintManager fingerprintManager = (FingerprintManager) this.e.getSystemService("fingerprint");
        if (fingerprintManager != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints()) {
            this.h = new CancellationSignal();
            this.i = new AlertDialog.Builder(this.e).setTitle(ki6.M0(2131742330, null)).setMessage(ki6.M0(2131742349, null)).setNegativeButton(ki6.M0(2131752532, null), new DialogInterface.OnClickListener(this) {
                public final ib5 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(DialogInterface dialogInterface, int i) {
                    byte b = r2;
                    ib5 ib5Var = this.b;
                    switch (b) {
                        case 0:
                            ib5Var.c("AUTH_CANCELED");
                            return;
                        default:
                            ib5Var.a();
                            return;
                    }
                }
            }).setPositiveButton(ki6.M0(2131742311, null), new DialogInterface.OnClickListener(this) {
                public final ib5 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(DialogInterface dialogInterface, int i) {
                    byte b = r2;
                    ib5 ib5Var = this.b;
                    switch (b) {
                        case 0:
                            ib5Var.c("AUTH_CANCELED");
                            return;
                        default:
                            ib5Var.a();
                            return;
                    }
                }
            }).setOnCancelListener(new vt0(this, (byte) 10)).show();
            fingerprintManager.authenticate(null, this.h, 0, new hb5(this), new Handler(Looper.getMainLooper()));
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
        new BiometricPrompt.Builder(this.e).setTitle(ki6.M0(2131742330, null)).setAllowedAuthenticators(32783).build().authenticate(this.h, this.e.getMainExecutor(), new gb5(this));
    }

    public final void e() {
        try {
            CancellationSignal cancellationSignal = this.h;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            AlertDialog alertDialog = this.i;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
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
