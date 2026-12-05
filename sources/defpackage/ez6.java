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
public final class ez6 implements View.OnClickListener {
    public final byte a;
    public final jz6 b;

    public ez6(jz6 jz6Var, byte b) {
        this.a = b;
        this.b = jz6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        jz6 jz6Var = this.b;
        switch (b) {
            case 0:
                Context context = jz6Var.s;
                AccessibilityManager accessibilityManager = jz6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        cq4 cq4Var = jz6Var.j0;
                        if (cq4Var != null && (playbackStateCompat = jz6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    cq4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    cq4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                cq4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ez6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        jz6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (jz6Var.r.g()) {
                    t07 t07Var = jz6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    t07Var.getClass();
                    t07.j(i2);
                }
                jz6Var.dismiss();
                return;
            case 1:
                jz6Var.dismiss();
                return;
            case 2:
                cq4 cq4Var2 = jz6Var.j0;
                if (cq4Var2 != null && (sessionActivity = ((a) cq4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        jz6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = jz6Var.v0;
                jz6Var.v0 = !z;
                if (!z) {
                    jz6Var.V.setVisibility(0);
                }
                if (jz6Var.v0) {
                    interpolator = jz6Var.C0;
                } else {
                    interpolator = jz6Var.D0;
                }
                jz6Var.B0 = interpolator;
                jz6Var.t(true);
                return;
        }
    }
}
