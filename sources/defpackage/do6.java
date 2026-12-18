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
public final class do6 implements dv5, tu5, wd, fv5, ji0 {
    public final byte a;
    public final vo6 b;

    public do6(vo6 vo6Var, byte b) {
        this.a = b;
        this.b = vo6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, mb5 mb5Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        vo6 vo6Var = this.b;
        switch (b) {
            case 0:
                vo6Var.L0();
                if (vo6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-vo6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = mb5Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (vo6Var.M0 == null && vo6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = vo6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vo6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        vo6Var.v0.playTogether(ObjectAnimator.ofFloat(vo6Var.X, View.TRANSLATION_Y, vo6Var.E0 - cm.M(10.0f)));
                        vo6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = vo6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        vo6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        vo6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        vo6Var.v0.playTogether(ObjectAnimator.ofFloat(vo6Var.X, View.TRANSLATION_Y, vo6Var.E0));
                        vo6Var.v0.start();
                        vo6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!vo6Var.N0) {
                            ImageView imageView = vo6Var.a;
                            int i = j6c.dj;
                            m7c.s(imageView, i, vo6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            vo6Var.a.setTag(Integer.valueOf(i));
                            vo6Var.N0 = true;
                        }
                        jb5 jb5Var = vo6Var.I;
                        if (jb5Var != null && (location = vo6Var.D0) != null) {
                            location.setLatitude(((ev5) jb5Var.d().b).a);
                            vo6Var.D0.setLongitude(((ev5) vo6Var.I.d().b).b);
                        }
                        vo6Var.T.L(vo6Var.D0);
                    }
                }
                return mb5Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        vo6 vo6Var = this.b;
        vo6Var.z0 = false;
        vo6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        co9 W;
        int M;
        vo6 vo6Var = this.b;
        byte b = vo6Var.Q0;
        if (i == 1) {
            vo6Var.t0 = -1L;
            if (vo6Var.u0) {
                vo6Var.u0 = false;
                vo6Var.Z0();
            }
            if (!vo6Var.Q) {
                if ((b == 0 || b == 1) && vo6Var.U.getChildCount() > 0 && (childAt = vo6Var.U.getChildAt(0)) != null) {
                    ev evVar = vo6Var.U;
                    View I = evVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = evVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = cm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            l55 d = vo6Var.I.d();
                            vo6Var.L = ((ewe) a.j()).newCameraUpdateLatLngZoom((ev5) d.b, d.a);
                            vo6Var.U.C0(0, top + M, null);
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
        vo6 vo6Var = this.b;
        vo6Var.M0(location);
        vo6Var.getLocationController().n(location, vo6Var.o0);
        vo6Var.o0 = false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        vo6 vo6Var = this.b;
        switch (b) {
            case 4:
                if (vo6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        vo6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (vo6Var.getParentActivity() != null) {
                    try {
                        vo6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
