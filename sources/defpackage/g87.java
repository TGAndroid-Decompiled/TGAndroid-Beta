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
public final class g87 implements View.OnClickListener {
    public final byte a;
    public final l87 b;

    public g87(l87 l87Var, byte b) {
        this.a = b;
        this.b = l87Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        l87 l87Var = this.b;
        switch (b) {
            case 0:
                Context context = l87Var.s;
                AccessibilityManager accessibilityManager = l87Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        aj4 aj4Var = l87Var.m0;
                        if (aj4Var != null && (playbackStateCompat = l87Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    aj4Var.o().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    aj4Var.o().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                aj4Var.o().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(g87.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        l87Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (l87Var.r.g()) {
                    v97 v97Var = l87Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    v97Var.getClass();
                    v97.j(i2);
                }
                l87Var.dismiss();
                return;
            case 1:
                l87Var.dismiss();
                return;
            case 2:
                aj4 aj4Var2 = l87Var.m0;
                if (aj4Var2 != null && (sessionActivity = ((a) aj4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        l87Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = l87Var.y0;
                l87Var.y0 = !z;
                if (!z) {
                    l87Var.Y.setVisibility(0);
                }
                if (l87Var.y0) {
                    interpolator = l87Var.F0;
                } else {
                    interpolator = l87Var.G0;
                }
                l87Var.E0 = interpolator;
                l87Var.t(true);
                return;
        }
    }
}
