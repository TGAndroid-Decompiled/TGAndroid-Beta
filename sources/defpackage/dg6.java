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
public final class dg6 implements un5, kn5, md, wn5, lh0 {
    public final byte a;
    public final vg6 b;

    public dg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, k45 k45Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.D0();
                if (vg6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-vg6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = k45Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (vg6Var.J0 == null && vg6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = vg6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vg6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        vg6Var.s0.playTogether(ObjectAnimator.ofFloat(vg6Var.U, View.TRANSLATION_Y, vg6Var.B0 - ol.M(10.0f)));
                        vg6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = vg6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        vg6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        vg6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        vg6Var.s0.playTogether(ObjectAnimator.ofFloat(vg6Var.U, View.TRANSLATION_Y, vg6Var.B0));
                        vg6Var.s0.start();
                        vg6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!vg6Var.K0) {
                            ImageView imageView = vg6Var.a;
                            int i = xtb.lj;
                            vub.s(imageView, i, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            vg6Var.a.setTag(Integer.valueOf(i));
                            vg6Var.K0 = true;
                        }
                        h45 h45Var = vg6Var.F;
                        if (h45Var != null && (location = vg6Var.A0) != null) {
                            location.setLatitude(((vn5) h45Var.d().b).a);
                            vg6Var.A0.setLongitude(((vn5) vg6Var.F.d().b).b);
                        }
                        vg6Var.Q.L(vg6Var.A0);
                    }
                }
                return k45Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        vg6 vg6Var = this.b;
        vg6Var.w0 = false;
        vg6Var.O0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        pd9 U;
        int M;
        vg6 vg6Var = this.b;
        byte b = vg6Var.N0;
        if (i == 1) {
            vg6Var.q0 = -1L;
            if (vg6Var.r0) {
                vg6Var.r0 = false;
                vg6Var.R0();
            }
            if (!vg6Var.N) {
                if ((b == 0 || b == 1) && vg6Var.R.getChildCount() > 0 && (childAt = vg6Var.R.getChildAt(0)) != null) {
                    ru ruVar = vg6Var.R;
                    View G = ruVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = ruVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = ol.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            g26 d = vg6Var.F.d();
                            vg6Var.I = ((raf) a.j()).newCameraUpdateLatLngZoom((vn5) d.b, d.c);
                            vg6Var.R.A0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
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
                        ve4.g(e, true);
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

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        vg6 vg6Var = this.b;
        vg6Var.E0(location);
        vg6Var.getLocationController().n(location, vg6Var.l0);
        vg6Var.l0 = false;
    }
}
