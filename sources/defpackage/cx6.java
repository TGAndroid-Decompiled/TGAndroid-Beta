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
public final class cx6 implements View.OnClickListener {
    public final byte a;
    public final hx6 b;

    public cx6(hx6 hx6Var, byte b) {
        this.a = b;
        this.b = hx6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        hx6 hx6Var = this.b;
        switch (b) {
            case 0:
                Context context = hx6Var.s;
                AccessibilityManager accessibilityManager = hx6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        wn4 wn4Var = hx6Var.j0;
                        if (wn4Var != null && (playbackStateCompat = hx6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    wn4Var.Y().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    wn4Var.Y().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                wn4Var.Y().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(cx6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        hx6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (hx6Var.r.g()) {
                    qy6 qy6Var = hx6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    qy6Var.getClass();
                    qy6.j(i2);
                }
                hx6Var.dismiss();
                return;
            case 1:
                hx6Var.dismiss();
                return;
            case 2:
                wn4 wn4Var2 = hx6Var.j0;
                if (wn4Var2 != null && (sessionActivity = ((a) wn4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        hx6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = hx6Var.v0;
                hx6Var.v0 = !z;
                if (!z) {
                    hx6Var.V.setVisibility(0);
                }
                if (hx6Var.v0) {
                    interpolator = hx6Var.C0;
                } else {
                    interpolator = hx6Var.D0;
                }
                hx6Var.B0 = interpolator;
                hx6Var.t(true);
                return;
        }
    }
}
