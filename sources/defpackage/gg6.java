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
public final class gg6 implements in5, ym5, te, kn5, hi0 {
    public final byte a;
    public final vg6 b;

    public gg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s55 s55Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.L0();
                if (vg6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-vg6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = s55Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (vg6Var.M0 == null && vg6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = vg6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vg6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        vg6Var.v0.playTogether(ObjectAnimator.ofFloat(vg6Var.X, View.TRANSLATION_Y, vg6Var.E0 - pm.M(10.0f)));
                        vg6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = vg6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        vg6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        vg6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        vg6Var.v0.playTogether(ObjectAnimator.ofFloat(vg6Var.X, View.TRANSLATION_Y, vg6Var.E0));
                        vg6Var.v0.start();
                        vg6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!vg6Var.N0) {
                            ImageView imageView = vg6Var.a;
                            int i = ave.dj;
                            bwe.s(imageView, i, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            vg6Var.a.setTag(Integer.valueOf(i));
                            vg6Var.N0 = true;
                        }
                        p55 p55Var = vg6Var.I;
                        if (p55Var != null && (location = vg6Var.D0) != null) {
                            location.setLatitude(((jn5) p55Var.d().b).a);
                            vg6Var.D0.setLongitude(((jn5) vg6Var.I.d().b).b);
                        }
                        vg6Var.T.L(vg6Var.D0);
                    }
                }
                return s55Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        vg6 vg6Var = this.b;
        vg6Var.z0 = false;
        vg6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        rc9 W;
        int M;
        vg6 vg6Var = this.b;
        byte b = vg6Var.Q0;
        if (i == 1) {
            vg6Var.t0 = -1L;
            if (vg6Var.u0) {
                vg6Var.u0 = false;
                vg6Var.Z0();
            }
            if (!vg6Var.Q) {
                if ((b == 0 || b == 1) && vg6Var.U.getChildCount() > 0 && (childAt = vg6Var.U.getChildAt(0)) != null) {
                    pv pvVar = vg6Var.U;
                    View I = pvVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = pvVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = pm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            wz4 d = vg6Var.I.d();
                            vg6Var.L = ((wii) a.j()).newCameraUpdateLatLngZoom((jn5) d.b, d.a);
                            vg6Var.U.C0(0, top + M, null);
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
        vg6 vg6Var = this.b;
        vg6Var.M0(location);
        vg6Var.getLocationController().n(location, vg6Var.o0);
        vg6Var.o0 = false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 4:
                if (vg6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        vg6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (vg6Var.getParentActivity() != null) {
                    try {
                        vg6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
