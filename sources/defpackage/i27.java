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
public final class i27 implements View.OnClickListener {
    public final byte a;
    public final n27 b;

    public i27(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                Context context = n27Var.s;
                AccessibilityManager accessibilityManager = n27Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        kf4 kf4Var = n27Var.m0;
                        if (kf4Var != null && (playbackStateCompat = n27Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    kf4Var.L().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    kf4Var.L().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                kf4Var.L().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(i27.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        n27Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (n27Var.r.g()) {
                    x37 x37Var = n27Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    x37Var.getClass();
                    x37.j(i2);
                }
                n27Var.dismiss();
                return;
            case 1:
                n27Var.dismiss();
                return;
            case 2:
                kf4 kf4Var2 = n27Var.m0;
                if (kf4Var2 != null && (sessionActivity = ((a) kf4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        n27Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = n27Var.y0;
                n27Var.y0 = !z;
                if (!z) {
                    n27Var.Y.setVisibility(0);
                }
                if (n27Var.y0) {
                    interpolator = n27Var.F0;
                } else {
                    interpolator = n27Var.G0;
                }
                n27Var.E0 = interpolator;
                n27Var.t(true);
                return;
        }
    }
}
