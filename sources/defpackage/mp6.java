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
public final class mp6 implements kw5, aw5, we, mw5, jj0 {
    public final byte a;
    public final eq6 b;

    public mp6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, vc5 vc5Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                eq6Var.L0();
                if (eq6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-eq6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = vc5Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (eq6Var.M0 == null && eq6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = eq6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        eq6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        eq6Var.v0.playTogether(ObjectAnimator.ofFloat(eq6Var.X, View.TRANSLATION_Y, eq6Var.E0 - cn.M(10.0f)));
                        eq6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = eq6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        eq6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        eq6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        eq6Var.v0.playTogether(ObjectAnimator.ofFloat(eq6Var.X, View.TRANSLATION_Y, eq6Var.E0));
                        eq6Var.v0.start();
                        eq6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!eq6Var.N0) {
                            ImageView imageView = eq6Var.a;
                            int i = l8c.dj;
                            n9c.s(imageView, i, eq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            eq6Var.a.setTag(Integer.valueOf(i));
                            eq6Var.N0 = true;
                        }
                        sc5 sc5Var = eq6Var.I;
                        if (sc5Var != null && (location = eq6Var.D0) != null) {
                            location.setLatitude(((lw5) sc5Var.d().b).a);
                            eq6Var.D0.setLongitude(((lw5) eq6Var.I.d().b).b);
                        }
                        eq6Var.T.L(eq6Var.D0);
                    }
                }
                return vc5Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        eq6 eq6Var = this.b;
        eq6Var.z0 = false;
        eq6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        vp9 W;
        int M;
        eq6 eq6Var = this.b;
        byte b = eq6Var.Q0;
        if (i == 1) {
            eq6Var.t0 = -1L;
            if (eq6Var.u0) {
                eq6Var.u0 = false;
                eq6Var.Z0();
            }
            if (!eq6Var.Q) {
                if ((b == 0 || b == 1) && eq6Var.U.getChildCount() > 0 && (childAt = eq6Var.U.getChildAt(0)) != null) {
                    ew ewVar = eq6Var.U;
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
                            s65 d = eq6Var.I.d();
                            eq6Var.L = ((sye) a.j()).newCameraUpdateLatLngZoom((lw5) d.b, d.a);
                            eq6Var.U.C0(0, top + M, null);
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
        eq6 eq6Var = this.b;
        eq6Var.M0(location);
        eq6Var.getLocationController().n(location, eq6Var.o0);
        eq6Var.o0 = false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 4:
                if (eq6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        eq6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (eq6Var.getParentActivity() != null) {
                    try {
                        eq6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
