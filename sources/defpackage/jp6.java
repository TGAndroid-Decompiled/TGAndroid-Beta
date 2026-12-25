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
public final class jp6 implements gw5, wv5, we, iw5, jj0 {
    public final byte a;
    public final bq6 b;

    public jp6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, sc5 sc5Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                bq6Var.L0();
                if (bq6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-bq6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = sc5Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (bq6Var.M0 == null && bq6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = bq6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        bq6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        bq6Var.v0.playTogether(ObjectAnimator.ofFloat(bq6Var.X, View.TRANSLATION_Y, bq6Var.E0 - cn.M(10.0f)));
                        bq6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = bq6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        bq6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        bq6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        bq6Var.v0.playTogether(ObjectAnimator.ofFloat(bq6Var.X, View.TRANSLATION_Y, bq6Var.E0));
                        bq6Var.v0.start();
                        bq6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!bq6Var.N0) {
                            ImageView imageView = bq6Var.a;
                            int i = d7c.dj;
                            f8c.s(imageView, i, bq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            bq6Var.a.setTag(Integer.valueOf(i));
                            bq6Var.N0 = true;
                        }
                        pc5 pc5Var = bq6Var.I;
                        if (pc5Var != null && (location = bq6Var.D0) != null) {
                            location.setLatitude(((hw5) pc5Var.d().b).a);
                            bq6Var.D0.setLongitude(((hw5) bq6Var.I.d().b).b);
                        }
                        bq6Var.T.L(bq6Var.D0);
                    }
                }
                return sc5Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        bq6 bq6Var = this.b;
        bq6Var.z0 = false;
        bq6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        vo9 W;
        int M;
        bq6 bq6Var = this.b;
        byte b = bq6Var.Q0;
        if (i == 1) {
            bq6Var.t0 = -1L;
            if (bq6Var.u0) {
                bq6Var.u0 = false;
                bq6Var.Z0();
            }
            if (!bq6Var.Q) {
                if ((b == 0 || b == 1) && bq6Var.U.getChildCount() > 0 && (childAt = bq6Var.U.getChildAt(0)) != null) {
                    ew ewVar = bq6Var.U;
                    View I = ewVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = ewVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = cn.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            p65 d = bq6Var.I.d();
                            bq6Var.L = ((jxe) a.j()).newCameraUpdateLatLngZoom((hw5) d.b, d.a);
                            bq6Var.U.C0(0, top + M, null);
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
        bq6 bq6Var = this.b;
        bq6Var.M0(location);
        bq6Var.getLocationController().n(location, bq6Var.o0);
        bq6Var.o0 = false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        bq6 bq6Var = this.b;
        switch (b) {
            case 4:
                if (bq6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bq6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (bq6Var.getParentActivity() != null) {
                    try {
                        bq6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
