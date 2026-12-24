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
public final class g27 implements View.OnClickListener {
    public final byte a;
    public final l27 b;

    public g27(l27 l27Var, byte b) {
        this.a = b;
        this.b = l27Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        l27 l27Var = this.b;
        switch (b) {
            case 0:
                Context context = l27Var.s;
                AccessibilityManager accessibilityManager = l27Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        xq4 xq4Var = l27Var.j0;
                        if (xq4Var != null && (playbackStateCompat = l27Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    xq4Var.f0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    xq4Var.f0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                xq4Var.f0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(g27.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        l27Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (l27Var.r.g()) {
                    u37 u37Var = l27Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    u37Var.getClass();
                    u37.j(i2);
                }
                l27Var.dismiss();
                return;
            case 1:
                l27Var.dismiss();
                return;
            case 2:
                xq4 xq4Var2 = l27Var.j0;
                if (xq4Var2 != null && (sessionActivity = ((a) xq4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        l27Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = l27Var.v0;
                l27Var.v0 = !z;
                if (!z) {
                    l27Var.V.setVisibility(0);
                }
                if (l27Var.v0) {
                    interpolator = l27Var.C0;
                } else {
                    interpolator = l27Var.D0;
                }
                l27Var.B0 = interpolator;
                l27Var.t(true);
                return;
        }
    }
}
