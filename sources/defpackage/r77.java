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
public final class r77 implements View.OnClickListener {
    public final byte a;
    public final w77 b;

    public r77(w77 w77Var, byte b) {
        this.a = b;
        this.b = w77Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        w77 w77Var = this.b;
        switch (b) {
            case 0:
                Context context = w77Var.s;
                AccessibilityManager accessibilityManager = w77Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        yi4 yi4Var = w77Var.m0;
                        if (yi4Var != null && (playbackStateCompat = w77Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    yi4Var.o().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    yi4Var.o().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                yi4Var.o().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(r77.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        w77Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (w77Var.r.g()) {
                    g97 g97Var = w77Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    g97Var.getClass();
                    g97.j(i2);
                }
                w77Var.dismiss();
                return;
            case 1:
                w77Var.dismiss();
                return;
            case 2:
                yi4 yi4Var2 = w77Var.m0;
                if (yi4Var2 != null && (sessionActivity = ((a) yi4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        w77Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = w77Var.y0;
                w77Var.y0 = !z;
                if (!z) {
                    w77Var.Y.setVisibility(0);
                }
                if (w77Var.y0) {
                    interpolator = w77Var.F0;
                } else {
                    interpolator = w77Var.G0;
                }
                w77Var.E0 = interpolator;
                w77Var.t(true);
                return;
        }
    }
}
