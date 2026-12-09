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
public final class p07 implements View.OnClickListener {
    public final byte a;
    public final u07 b;

    public p07(u07 u07Var, byte b) {
        this.a = b;
        this.b = u07Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        u07 u07Var = this.b;
        switch (b) {
            case 0:
                Context context = u07Var.s;
                AccessibilityManager accessibilityManager = u07Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        kt4 kt4Var = u07Var.j0;
                        if (kt4Var != null && (playbackStateCompat = u07Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    kt4Var.D().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    kt4Var.D().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                kt4Var.D().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(p07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        u07Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (u07Var.r.g()) {
                    d27 d27Var = u07Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    d27Var.getClass();
                    d27.j(i2);
                }
                u07Var.dismiss();
                return;
            case 1:
                u07Var.dismiss();
                return;
            case 2:
                kt4 kt4Var2 = u07Var.j0;
                if (kt4Var2 != null && (sessionActivity = ((a) kt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        u07Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = u07Var.v0;
                u07Var.v0 = !z;
                if (!z) {
                    u07Var.V.setVisibility(0);
                }
                if (u07Var.v0) {
                    interpolator = u07Var.C0;
                } else {
                    interpolator = u07Var.D0;
                }
                u07Var.B0 = interpolator;
                u07Var.t(true);
                return;
        }
    }
}
