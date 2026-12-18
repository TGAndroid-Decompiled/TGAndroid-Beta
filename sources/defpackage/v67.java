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
public final class v67 implements View.OnClickListener {
    public final byte a;
    public final a77 b;

    public v67(a77 a77Var, byte b) {
        this.a = b;
        this.b = a77Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                Context context = a77Var.s;
                AccessibilityManager accessibilityManager = a77Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        bb4 bb4Var = a77Var.m0;
                        if (bb4Var != null && (playbackStateCompat = a77Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    bb4Var.v().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    bb4Var.v().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                bb4Var.v().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(v67.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        a77Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (a77Var.r.g()) {
                    j87 j87Var = a77Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    j87Var.getClass();
                    j87.j(i2);
                }
                a77Var.dismiss();
                return;
            case 1:
                a77Var.dismiss();
                return;
            case 2:
                bb4 bb4Var2 = a77Var.m0;
                if (bb4Var2 != null && (sessionActivity = ((a) bb4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        a77Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = a77Var.y0;
                a77Var.y0 = !z;
                if (!z) {
                    a77Var.Y.setVisibility(0);
                }
                if (a77Var.y0) {
                    interpolator = a77Var.F0;
                } else {
                    interpolator = a77Var.G0;
                }
                a77Var.E0 = interpolator;
                a77Var.t(true);
                return;
        }
    }
}
