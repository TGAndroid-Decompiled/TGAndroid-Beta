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
public final class uw6 implements View.OnClickListener {
    public final byte a;
    public final zw6 b;

    public uw6(zw6 zw6Var, byte b) {
        this.a = b;
        this.b = zw6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        zw6 zw6Var = this.b;
        switch (b) {
            case 0:
                Context context = zw6Var.s;
                AccessibilityManager accessibilityManager = zw6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        do4 do4Var = zw6Var.j0;
                        if (do4Var != null && (playbackStateCompat = zw6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    do4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    do4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                do4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(uw6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        zw6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (zw6Var.r.g()) {
                    iy6 iy6Var = zw6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    iy6Var.getClass();
                    iy6.j(i2);
                }
                zw6Var.dismiss();
                return;
            case 1:
                zw6Var.dismiss();
                return;
            case 2:
                do4 do4Var2 = zw6Var.j0;
                if (do4Var2 != null && (sessionActivity = ((a) do4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        zw6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = zw6Var.v0;
                zw6Var.v0 = !z;
                if (!z) {
                    zw6Var.V.setVisibility(0);
                }
                if (zw6Var.v0) {
                    interpolator = zw6Var.C0;
                } else {
                    interpolator = zw6Var.D0;
                }
                zw6Var.B0 = interpolator;
                zw6Var.t(true);
                return;
        }
    }
}
