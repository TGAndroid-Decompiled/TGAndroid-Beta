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
public final class d07 implements View.OnClickListener {
    public final byte a;
    public final i07 b;

    public d07(i07 i07Var, byte b) {
        this.a = b;
        this.b = i07Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        i07 i07Var = this.b;
        switch (b) {
            case 0:
                Context context = i07Var.s;
                AccessibilityManager accessibilityManager = i07Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        it4 it4Var = i07Var.j0;
                        if (it4Var != null && (playbackStateCompat = i07Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    it4Var.D().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    it4Var.D().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                it4Var.D().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(d07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        i07Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (i07Var.r.g()) {
                    r17 r17Var = i07Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    r17Var.getClass();
                    r17.j(i2);
                }
                i07Var.dismiss();
                return;
            case 1:
                i07Var.dismiss();
                return;
            case 2:
                it4 it4Var2 = i07Var.j0;
                if (it4Var2 != null && (sessionActivity = ((a) it4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        i07Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = i07Var.v0;
                i07Var.v0 = !z;
                if (!z) {
                    i07Var.V.setVisibility(0);
                }
                if (i07Var.v0) {
                    interpolator = i07Var.C0;
                } else {
                    interpolator = i07Var.D0;
                }
                i07Var.B0 = interpolator;
                i07Var.t(true);
                return;
        }
    }
}
