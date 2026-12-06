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
public final class tg6 implements io5, yn5, td, ko5, qh0 {
    public final byte a;
    public final lh6 b;

    public tg6(lh6 lh6Var, byte b) {
        this.a = b;
        this.b = lh6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, z45 z45Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        lh6 lh6Var = this.b;
        switch (b) {
            case 0:
                lh6Var.D0();
                if (lh6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-lh6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = z45Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (lh6Var.J0 == null && lh6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = lh6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        lh6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        lh6Var.s0.playTogether(ObjectAnimator.ofFloat(lh6Var.U, View.TRANSLATION_Y, lh6Var.B0 - ul.M(10.0f)));
                        lh6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = lh6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        lh6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        lh6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        lh6Var.s0.playTogether(ObjectAnimator.ofFloat(lh6Var.U, View.TRANSLATION_Y, lh6Var.B0));
                        lh6Var.s0.start();
                        lh6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!lh6Var.K0) {
                            ImageView imageView = lh6Var.a;
                            int i = svb.jj;
                            qwb.s(imageView, i, lh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            lh6Var.a.setTag(Integer.valueOf(i));
                            lh6Var.K0 = true;
                        }
                        w45 w45Var = lh6Var.F;
                        if (w45Var != null && (location = lh6Var.A0) != null) {
                            location.setLatitude(((jo5) w45Var.d().b).a);
                            lh6Var.A0.setLongitude(((jo5) lh6Var.F.d().b).b);
                        }
                        lh6Var.Q.L(lh6Var.A0);
                    }
                }
                return z45Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        lh6 lh6Var = this.b;
        lh6Var.w0 = false;
        lh6Var.O0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ef9 U;
        int M;
        lh6 lh6Var = this.b;
        byte b = lh6Var.N0;
        if (i == 1) {
            lh6Var.q0 = -1L;
            if (lh6Var.r0) {
                lh6Var.r0 = false;
                lh6Var.R0();
            }
            if (!lh6Var.N) {
                if ((b == 0 || b == 1) && lh6Var.R.getChildCount() > 0 && (childAt = lh6Var.R.getChildAt(0)) != null) {
                    xu xuVar = lh6Var.R;
                    View G = xuVar.G(childAt);
                    if (G == null) {
                        U = null;
                    } else {
                        U = xuVar.U(G);
                    }
                    if (U != null && U.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = ul.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            v26 d = lh6Var.F.d();
                            lh6Var.I = ((lcf) a.j()).newCameraUpdateLatLngZoom((jo5) d.b, d.c);
                            lh6Var.R.A0(0, top + M, null);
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
        lh6 lh6Var = this.b;
        lh6Var.E0(location);
        lh6Var.getLocationController().n(location, lh6Var.l0);
        lh6Var.l0 = false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        lh6 lh6Var = this.b;
        switch (b) {
            case 4:
                if (lh6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        lh6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (lh6Var.getParentActivity() != null) {
                    try {
                        lh6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
