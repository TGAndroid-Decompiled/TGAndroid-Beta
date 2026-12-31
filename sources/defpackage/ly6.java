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
public final class ly6 implements View.OnClickListener {
    public final byte a;
    public final qy6 b;

    public ly6(qy6 qy6Var, byte b) {
        this.a = b;
        this.b = qy6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                Context context = qy6Var.s;
                AccessibilityManager accessibilityManager = qy6Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        nw3 nw3Var = qy6Var.m0;
                        if (nw3Var != null && (playbackStateCompat = qy6Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    nw3Var.P().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    nw3Var.P().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                nw3Var.P().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ly6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        qy6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (qy6Var.r.g()) {
                    zz6 zz6Var = qy6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    zz6Var.getClass();
                    zz6.j(i2);
                }
                qy6Var.dismiss();
                return;
            case 1:
                qy6Var.dismiss();
                return;
            case 2:
                nw3 nw3Var2 = qy6Var.m0;
                if (nw3Var2 != null && (sessionActivity = ((a) nw3Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        qy6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = qy6Var.y0;
                qy6Var.y0 = !z;
                if (!z) {
                    qy6Var.Y.setVisibility(0);
                }
                if (qy6Var.y0) {
                    interpolator = qy6Var.F0;
                } else {
                    interpolator = qy6Var.G0;
                }
                qy6Var.E0 = interpolator;
                qy6Var.t(true);
                return;
        }
    }
}
