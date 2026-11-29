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
public final class be6 implements tl5, jl5, fe, vl5, oh0 {
    public final byte a;
    public final te6 b;

    public be6(te6 te6Var, byte b) {
        this.a = b;
        this.b = te6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        te6 te6Var = this.b;
        switch (b) {
            case 0:
                te6Var.D0();
                if (te6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-te6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = s25Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (te6Var.J0 == null && te6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = te6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        te6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        te6Var.s0.playTogether(ObjectAnimator.ofFloat(te6Var.U, View.TRANSLATION_Y, te6Var.B0 - hm.L(10.0f)));
                        te6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = te6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        te6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        te6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        te6Var.s0.playTogether(ObjectAnimator.ofFloat(te6Var.U, View.TRANSLATION_Y, te6Var.B0));
                        te6Var.s0.start();
                        te6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!te6Var.K0) {
                            ImageView imageView = te6Var.a;
                            int i = brb.lj;
                            asb.s(imageView, i, te6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            te6Var.a.setTag(Integer.valueOf(i));
                            te6Var.K0 = true;
                        }
                        p25 p25Var = te6Var.F;
                        if (p25Var != null && (location = te6Var.A0) != null) {
                            location.setLatitude(((ul5) p25Var.d().b).a);
                            te6Var.A0.setLongitude(((ul5) te6Var.F.d().b).b);
                        }
                        te6Var.Q.L(te6Var.A0);
                    }
                }
                return s25Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        te6 te6Var = this.b;
        te6Var.w0 = false;
        te6Var.O0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        xa9 U;
        int L;
        te6 te6Var = this.b;
        byte b = te6Var.N0;
        if (i == 1) {
            te6Var.q0 = -1L;
            if (te6Var.r0) {
                te6Var.r0 = false;
                te6Var.R0();
            }
            if (!te6Var.N) {
                if ((b == 0 || b == 1) && te6Var.R.getChildCount() > 0 && (childAt = te6Var.R.getChildAt(0)) != null) {
                    fv fvVar = te6Var.R;
                    View G = fvVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = fvVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            L = 0;
                        } else {
                            L = hm.L(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-L)) {
                            g06 d = te6Var.F.d();
                            te6Var.I = ((i7f) a.j()).newCameraUpdateLatLngZoom((ul5) d.b, d.c);
                            te6Var.R.y0(0, top + L, null);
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
        te6 te6Var = this.b;
        te6Var.E0(location);
        te6Var.getLocationController().n(location, te6Var.l0);
        te6Var.l0 = false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        te6 te6Var = this.b;
        switch (b) {
            case 4:
                if (te6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        te6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (te6Var.getParentActivity() != null) {
                    try {
                        te6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
