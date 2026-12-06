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
public final class kz6 implements View.OnClickListener {
    public final byte a;
    public final pz6 b;

    public kz6(pz6 pz6Var, byte b) {
        this.a = b;
        this.b = pz6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        pz6 pz6Var = this.b;
        switch (b) {
            case 0:
                Context context = pz6Var.s;
                AccessibilityManager accessibilityManager = pz6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        et4 et4Var = pz6Var.j0;
                        if (et4Var != null && (playbackStateCompat = pz6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    et4Var.E().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    et4Var.E().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                et4Var.E().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(kz6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        pz6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (pz6Var.r.g()) {
                    z07 z07Var = pz6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    z07Var.getClass();
                    z07.j(i2);
                }
                pz6Var.dismiss();
                return;
            case 1:
                pz6Var.dismiss();
                return;
            case 2:
                et4 et4Var2 = pz6Var.j0;
                if (et4Var2 != null && (sessionActivity = ((a) et4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        pz6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = pz6Var.v0;
                pz6Var.v0 = !z;
                if (!z) {
                    pz6Var.V.setVisibility(0);
                }
                if (pz6Var.v0) {
                    interpolator = pz6Var.C0;
                } else {
                    interpolator = pz6Var.D0;
                }
                pz6Var.B0 = interpolator;
                pz6Var.t(true);
                return;
        }
    }
}
