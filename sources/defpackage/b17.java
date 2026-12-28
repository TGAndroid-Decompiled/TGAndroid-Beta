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
public final class b17 implements View.OnClickListener {
    public final byte a;
    public final g17 b;

    public b17(g17 g17Var, byte b) {
        this.a = b;
        this.b = g17Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        g17 g17Var = this.b;
        switch (b) {
            case 0:
                Context context = g17Var.s;
                AccessibilityManager accessibilityManager = g17Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        jf4 jf4Var = g17Var.m0;
                        if (jf4Var != null && (playbackStateCompat = g17Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    jf4Var.L().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    jf4Var.L().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                jf4Var.L().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(b17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        g17Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (g17Var.r.g()) {
                    q27 q27Var = g17Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    q27Var.getClass();
                    q27.j(i2);
                }
                g17Var.dismiss();
                return;
            case 1:
                g17Var.dismiss();
                return;
            case 2:
                jf4 jf4Var2 = g17Var.m0;
                if (jf4Var2 != null && (sessionActivity = ((a) jf4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        g17Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = g17Var.y0;
                g17Var.y0 = !z;
                if (!z) {
                    g17Var.Y.setVisibility(0);
                }
                if (g17Var.y0) {
                    interpolator = g17Var.F0;
                } else {
                    interpolator = g17Var.G0;
                }
                g17Var.E0 = interpolator;
                g17Var.t(true);
                return;
        }
    }
}
