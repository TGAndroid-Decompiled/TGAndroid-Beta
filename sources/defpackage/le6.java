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
public final class le6 implements cm5, sl5, fd, em5, ng0 {
    public final byte a;
    public final df6 b;

    public le6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                df6Var.C0();
                if (df6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-df6Var.K) / 2.0f);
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
                if (df6Var.J0 == null && df6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = df6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        df6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        df6Var.s0.playTogether(ObjectAnimator.ofFloat(df6Var.U, View.TRANSLATION_Y, df6Var.B0 - hl.M(10.0f)));
                        df6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = df6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        df6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        df6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        df6Var.s0.playTogether(ObjectAnimator.ofFloat(df6Var.U, View.TRANSLATION_Y, df6Var.B0));
                        df6Var.s0.start();
                        df6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!df6Var.K0) {
                            ImageView imageView = df6Var.a;
                            int i = xrb.lj;
                            vsb.s(imageView, i, df6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            df6Var.a.setTag(Integer.valueOf(i));
                            df6Var.K0 = true;
                        }
                        p25 p25Var = df6Var.F;
                        if (p25Var != null && (location = df6Var.A0) != null) {
                            location.setLatitude(((dm5) p25Var.d().b).a);
                            df6Var.A0.setLongitude(((dm5) df6Var.F.d().b).b);
                        }
                        df6Var.Q.L(df6Var.A0);
                    }
                }
                return s25Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        df6 df6Var = this.b;
        df6Var.w0 = false;
        df6Var.N0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ub9 U;
        int M;
        df6 df6Var = this.b;
        byte b = df6Var.N0;
        if (i == 1) {
            df6Var.q0 = -1L;
            if (df6Var.r0) {
                df6Var.r0 = false;
                df6Var.Q0();
            }
            if (!df6Var.N) {
                if ((b == 0 || b == 1) && df6Var.R.getChildCount() > 0 && (childAt = df6Var.R.getChildAt(0)) != null) {
                    fu fuVar = df6Var.R;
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
                            M = hl.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            o06 d = df6Var.F.d();
                            df6Var.I = ((o8f) a.j()).newCameraUpdateLatLngZoom((dm5) d.b, d.c);
                            df6Var.R.z0(0, top + M, null);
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
        df6 df6Var = this.b;
        df6Var.D0(location);
        df6Var.getLocationController().n(location, df6Var.l0);
        df6Var.l0 = false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 4:
                if (df6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        df6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (df6Var.getParentActivity() != null) {
                    try {
                        df6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
