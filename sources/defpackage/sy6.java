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
public final class sy6 implements View.OnClickListener {
    public final byte a;
    public final xy6 b;

    public sy6(xy6 xy6Var, byte b) {
        this.a = b;
        this.b = xy6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        xy6 xy6Var = this.b;
        switch (b) {
            case 0:
                Context context = xy6Var.s;
                AccessibilityManager accessibilityManager = xy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        sp4 sp4Var = xy6Var.j0;
                        if (sp4Var != null && (playbackStateCompat = xy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    sp4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    sp4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                sp4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(sy6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        xy6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (xy6Var.r.g()) {
                    h07 h07Var = xy6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    h07Var.getClass();
                    h07.j(i2);
                }
                xy6Var.dismiss();
                return;
            case 1:
                xy6Var.dismiss();
                return;
            case 2:
                sp4 sp4Var2 = xy6Var.j0;
                if (sp4Var2 != null && (sessionActivity = ((a) sp4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        xy6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = xy6Var.v0;
                xy6Var.v0 = !z;
                if (!z) {
                    xy6Var.V.setVisibility(0);
                }
                if (xy6Var.v0) {
                    interpolator = xy6Var.C0;
                } else {
                    interpolator = xy6Var.D0;
                }
                xy6Var.B0 = interpolator;
                xy6Var.t(true);
                return;
        }
    }
}
