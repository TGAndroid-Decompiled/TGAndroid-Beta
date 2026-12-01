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
public final class if6 implements zm5, pm5, ed, bn5, yg0 {
    public final byte a;
    public final ag6 b;

    public if6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, p35 p35Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.D0();
                if (ag6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-ag6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = p35Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (ag6Var.J0 == null && ag6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = ag6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ag6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        ag6Var.s0.playTogether(ObjectAnimator.ofFloat(ag6Var.U, View.TRANSLATION_Y, ag6Var.B0 - gl.M(10.0f)));
                        ag6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = ag6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        ag6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        ag6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        ag6Var.s0.playTogether(ObjectAnimator.ofFloat(ag6Var.U, View.TRANSLATION_Y, ag6Var.B0));
                        ag6Var.s0.start();
                        ag6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!ag6Var.K0) {
                            ImageView imageView = ag6Var.a;
                            int i = etb.lj;
                            cub.s(imageView, i, ag6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            ag6Var.a.setTag(Integer.valueOf(i));
                            ag6Var.K0 = true;
                        }
                        m35 m35Var = ag6Var.F;
                        if (m35Var != null && (location = ag6Var.A0) != null) {
                            location.setLatitude(((an5) m35Var.d().b).a);
                            ag6Var.A0.setLongitude(((an5) ag6Var.F.d().b).b);
                        }
                        ag6Var.Q.L(ag6Var.A0);
                    }
                }
                return p35Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        ag6 ag6Var = this.b;
        ag6Var.w0 = false;
        ag6Var.O0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        zc9 U;
        int M;
        ag6 ag6Var = this.b;
        byte b = ag6Var.N0;
        if (i == 1) {
            ag6Var.q0 = -1L;
            if (ag6Var.r0) {
                ag6Var.r0 = false;
                ag6Var.R0();
            }
            if (!ag6Var.N) {
                if ((b == 0 || b == 1) && ag6Var.R.getChildCount() > 0 && (childAt = ag6Var.R.getChildAt(0)) != null) {
                    eu euVar = ag6Var.R;
                    View G = euVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = euVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = gl.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            l16 d = ag6Var.F.d();
                            ag6Var.I = ((r9f) a.j()).newCameraUpdateLatLngZoom((an5) d.b, d.c);
                            ag6Var.R.A0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ag6 ag6Var = this.b;
        ag6Var.E0(location);
        ag6Var.getLocationController().n(location, ag6Var.l0);
        ag6Var.l0 = false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ag6 ag6Var = this.b;
        switch (b) {
            case 4:
                if (ag6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        ag6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (ag6Var.getParentActivity() != null) {
                    try {
                        ag6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
