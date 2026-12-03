package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.location.Location;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.a;
public final class eg6 implements vn5, ln5, nd, xn5, mh0 {
    public final byte a;
    public final wg6 b;

    public eg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, l45 l45Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.D0();
                if (wg6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-wg6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = l45Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (wg6Var.J0 == null && wg6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = wg6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wg6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        wg6Var.s0.playTogether(ObjectAnimator.ofFloat(wg6Var.U, View.TRANSLATION_Y, wg6Var.B0 - pl.M(10.0f)));
                        wg6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = wg6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        wg6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        wg6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        wg6Var.s0.playTogether(ObjectAnimator.ofFloat(wg6Var.U, View.TRANSLATION_Y, wg6Var.B0));
                        wg6Var.s0.start();
                        wg6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!wg6Var.K0) {
                            ImageView imageView = wg6Var.a;
                            int i = wtb.lj;
                            uub.s(imageView, i, wg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            wg6Var.a.setTag(Integer.valueOf(i));
                            wg6Var.K0 = true;
                        }
                        i45 i45Var = wg6Var.F;
                        if (i45Var != null && (location = wg6Var.A0) != null) {
                            location.setLatitude(((wn5) i45Var.d().b).a);
                            wg6Var.A0.setLongitude(((wn5) wg6Var.F.d().b).b);
                        }
                        wg6Var.Q.L(wg6Var.A0);
                    }
                }
                return l45Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        wg6 wg6Var = this.b;
        wg6Var.w0 = false;
        wg6Var.O0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        pd9 U;
        int M;
        wg6 wg6Var = this.b;
        byte b = wg6Var.N0;
        if (i == 1) {
            wg6Var.q0 = -1L;
            if (wg6Var.r0) {
                wg6Var.r0 = false;
                wg6Var.R0();
            }
            if (!wg6Var.N) {
                if ((b == 0 || b == 1) && wg6Var.R.getChildCount() > 0 && (childAt = wg6Var.R.getChildAt(0)) != null) {
                    su suVar = wg6Var.R;
                    View G = suVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = suVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = pl.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            h26 d = wg6Var.F.d();
                            wg6Var.I = ((qaf) a.j()).newCameraUpdateLatLngZoom((wn5) d.b, d.c);
                            wg6Var.R.A0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 4:
                if (wg6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        wg6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (wg6Var.getParentActivity() != null) {
                    try {
                        wg6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        wg6 wg6Var = this.b;
        wg6Var.E0(location);
        wg6Var.getLocationController().n(location, wg6Var.l0);
        wg6Var.l0 = false;
    }
}
