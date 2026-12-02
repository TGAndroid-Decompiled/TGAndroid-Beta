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
public final class ty6 implements View.OnClickListener {
    public final byte a;
    public final yy6 b;

    public ty6(yy6 yy6Var, byte b) {
        this.a = b;
        this.b = yy6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        yy6 yy6Var = this.b;
        switch (b) {
            case 0:
                Context context = yy6Var.s;
                AccessibilityManager accessibilityManager = yy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        tp4 tp4Var = yy6Var.j0;
                        if (tp4Var != null && (playbackStateCompat = yy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    tp4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    tp4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                tp4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ty6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        yy6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (yy6Var.r.g()) {
                    i07 i07Var = yy6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    i07Var.getClass();
                    i07.j(i2);
                }
                yy6Var.dismiss();
                return;
            case 1:
                yy6Var.dismiss();
                return;
            case 2:
                tp4 tp4Var2 = yy6Var.j0;
                if (tp4Var2 != null && (sessionActivity = ((a) tp4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        yy6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = yy6Var.v0;
                yy6Var.v0 = !z;
                if (!z) {
                    yy6Var.V.setVisibility(0);
                }
                if (yy6Var.v0) {
                    interpolator = yy6Var.C0;
                } else {
                    interpolator = yy6Var.D0;
                }
                yy6Var.B0 = interpolator;
                yy6Var.t(true);
                return;
        }
    }
}
