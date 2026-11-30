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
public final class gd6 implements yk5, ok5, ed, al5, ng0 {
    public final byte a;
    public final yd6 b;

    public gd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, x15 x15Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                yd6Var.C0();
                if (yd6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-yd6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = x15Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (yd6Var.J0 == null && yd6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = yd6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        yd6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        yd6Var.s0.playTogether(ObjectAnimator.ofFloat(yd6Var.U, View.TRANSLATION_Y, yd6Var.B0 - gl.M(10.0f)));
                        yd6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = yd6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        yd6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        yd6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        yd6Var.s0.playTogether(ObjectAnimator.ofFloat(yd6Var.U, View.TRANSLATION_Y, yd6Var.B0));
                        yd6Var.s0.start();
                        yd6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!yd6Var.K0) {
                            ImageView imageView = yd6Var.a;
                            int i = pqb.lj;
                            nrb.s(imageView, i, yd6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            yd6Var.a.setTag(Integer.valueOf(i));
                            yd6Var.K0 = true;
                        }
                        u15 u15Var = yd6Var.F;
                        if (u15Var != null && (location = yd6Var.A0) != null) {
                            location.setLatitude(((zk5) u15Var.d().b).a);
                            yd6Var.A0.setLongitude(((zk5) yd6Var.F.d().b).b);
                        }
                        yd6Var.Q.L(yd6Var.A0);
                    }
                }
                return x15Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        yd6 yd6Var = this.b;
        yd6Var.w0 = false;
        yd6Var.N0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        na9 U;
        int M;
        yd6 yd6Var = this.b;
        byte b = yd6Var.N0;
        if (i == 1) {
            yd6Var.q0 = -1L;
            if (yd6Var.r0) {
                yd6Var.r0 = false;
                yd6Var.Q0();
            }
            if (!yd6Var.N) {
                if ((b == 0 || b == 1) && yd6Var.R.getChildCount() > 0 && (childAt = yd6Var.R.getChildAt(0)) != null) {
                    fu fuVar = yd6Var.R;
                    View G = fuVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = fuVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = gl.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            lz5 d = yd6Var.F.d();
                            yd6Var.I = ((w6f) a.j()).newCameraUpdateLatLngZoom((zk5) d.b, d.c);
                            yd6Var.R.z0(0, top + M, null);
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
        yd6 yd6Var = this.b;
        yd6Var.D0(location);
        yd6Var.getLocationController().n(location, yd6Var.l0);
        yd6Var.l0 = false;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 4:
                if (yd6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        yd6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (yd6Var.getParentActivity() != null) {
                    try {
                        yd6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
