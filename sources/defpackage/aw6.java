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
public final class aw6 implements View.OnClickListener {
    public final byte a;
    public final fw6 b;

    public aw6(fw6 fw6Var, byte b) {
        this.a = b;
        this.b = fw6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                Context context = fw6Var.s;
                AccessibilityManager accessibilityManager = fw6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        rn4 rn4Var = fw6Var.j0;
                        if (rn4Var != null && (playbackStateCompat = fw6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    rn4Var.Y().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    rn4Var.Y().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                rn4Var.Y().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(aw6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        fw6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (fw6Var.r.g()) {
                    px6 px6Var = fw6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    px6Var.getClass();
                    px6.j(i2);
                }
                fw6Var.dismiss();
                return;
            case 1:
                fw6Var.dismiss();
                return;
            case 2:
                rn4 rn4Var2 = fw6Var.j0;
                if (rn4Var2 != null && (sessionActivity = ((a) rn4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        fw6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = fw6Var.v0;
                fw6Var.v0 = !z;
                if (!z) {
                    fw6Var.V.setVisibility(0);
                }
                if (fw6Var.v0) {
                    interpolator = fw6Var.C0;
                } else {
                    interpolator = fw6Var.D0;
                }
                fw6Var.B0 = interpolator;
                fw6Var.t(true);
                return;
        }
    }
}
