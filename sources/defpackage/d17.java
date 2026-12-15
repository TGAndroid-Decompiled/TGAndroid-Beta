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
public final class d17 implements View.OnClickListener {
    public final byte a;
    public final i17 b;

    public d17(i17 i17Var, byte b) {
        this.a = b;
        this.b = i17Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        i17 i17Var = this.b;
        switch (b) {
            case 0:
                Context context = i17Var.s;
                AccessibilityManager accessibilityManager = i17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        yt4 yt4Var = i17Var.j0;
                        if (yt4Var != null && (playbackStateCompat = i17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    yt4Var.M().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    yt4Var.M().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                yt4Var.M().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(d17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        i17Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (i17Var.r.g()) {
                    r27 r27Var = i17Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    r27Var.getClass();
                    r27.j(i2);
                }
                i17Var.dismiss();
                return;
            case 1:
                i17Var.dismiss();
                return;
            case 2:
                yt4 yt4Var2 = i17Var.j0;
                if (yt4Var2 != null && (sessionActivity = ((a) yt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        i17Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = i17Var.v0;
                i17Var.v0 = !z;
                if (!z) {
                    i17Var.V.setVisibility(0);
                }
                if (i17Var.v0) {
                    interpolator = i17Var.C0;
                } else {
                    interpolator = i17Var.D0;
                }
                i17Var.B0 = interpolator;
                i17Var.t(true);
                return;
        }
    }
}
