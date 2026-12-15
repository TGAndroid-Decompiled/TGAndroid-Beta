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
public final class a17 implements View.OnClickListener {
    public final byte a;
    public final f17 b;

    public a17(f17 f17Var, byte b) {
        this.a = b;
        this.b = f17Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        f17 f17Var = this.b;
        switch (b) {
            case 0:
                Context context = f17Var.s;
                AccessibilityManager accessibilityManager = f17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        xt4 xt4Var = f17Var.j0;
                        if (xt4Var != null && (playbackStateCompat = f17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    xt4Var.M().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    xt4Var.M().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                xt4Var.M().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(a17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        f17Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (f17Var.r.g()) {
                    o27 o27Var = f17Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    o27Var.getClass();
                    o27.j(i2);
                }
                f17Var.dismiss();
                return;
            case 1:
                f17Var.dismiss();
                return;
            case 2:
                xt4 xt4Var2 = f17Var.j0;
                if (xt4Var2 != null && (sessionActivity = ((a) xt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        f17Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = f17Var.v0;
                f17Var.v0 = !z;
                if (!z) {
                    f17Var.V.setVisibility(0);
                }
                if (f17Var.v0) {
                    interpolator = f17Var.C0;
                } else {
                    interpolator = f17Var.D0;
                }
                f17Var.B0 = interpolator;
                f17Var.t(true);
                return;
        }
    }
}
