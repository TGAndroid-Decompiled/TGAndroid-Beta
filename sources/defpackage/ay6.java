package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
public final class ay6 implements View.OnClickListener {
    public final byte a;
    public final fy6 b;

    public ay6(fy6 fy6Var, byte b) {
        this.a = b;
        this.b = fy6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        fy6 fy6Var = this.b;
        switch (b) {
            case 0:
                Context context = fy6Var.s;
                AccessibilityManager accessibilityManager = fy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        ap4 ap4Var = fy6Var.j0;
                        if (ap4Var != null && (playbackStateCompat = fy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    ap4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    ap4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                ap4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ay6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        fy6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (fy6Var.r.g()) {
                    pz6 pz6Var = fy6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    pz6Var.getClass();
                    pz6.j(i2);
                }
                fy6Var.dismiss();
                return;
            case 1:
                fy6Var.dismiss();
                return;
            case 2:
                ap4 ap4Var2 = fy6Var.j0;
                if (ap4Var2 != null && (sessionActivity = ((a) ap4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        fy6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = fy6Var.v0;
                fy6Var.v0 = !z;
                if (!z) {
                    fy6Var.V.setVisibility(0);
                }
                if (fy6Var.v0) {
                    interpolator = fy6Var.C0;
                } else {
                    interpolator = fy6Var.D0;
                }
                fy6Var.B0 = interpolator;
                fy6Var.t(true);
                return;
        }
    }
}
