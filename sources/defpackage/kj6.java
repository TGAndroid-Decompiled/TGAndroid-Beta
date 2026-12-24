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
public final class kj6 implements wq5, mq5, vd, yq5, xh0 {
    public final byte a;
    public final ck6 b;

    public kj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, g75 g75Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ck6Var.E0();
                if (ck6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-ck6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = g75Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (ck6Var.J0 == null && ck6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = ck6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ck6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        ck6Var.s0.playTogether(ObjectAnimator.ofFloat(ck6Var.U, View.TRANSLATION_Y, ck6Var.B0 - bm.M(10.0f)));
                        ck6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = ck6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        ck6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        ck6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        ck6Var.s0.playTogether(ObjectAnimator.ofFloat(ck6Var.U, View.TRANSLATION_Y, ck6Var.B0));
                        ck6Var.s0.start();
                        ck6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!ck6Var.K0) {
                            ImageView imageView = ck6Var.a;
                            int i = p0c.dj;
                            r1c.s(imageView, i, ck6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            ck6Var.a.setTag(Integer.valueOf(i));
                            ck6Var.K0 = true;
                        }
                        d75 d75Var = ck6Var.F;
                        if (d75Var != null && (location = ck6Var.A0) != null) {
                            location.setLatitude(((xq5) d75Var.d().b).a);
                            ck6Var.A0.setLongitude(((xq5) ck6Var.F.d().b).b);
                        }
                        ck6Var.Q.L(ck6Var.A0);
                    }
                }
                return g75Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        ck6 ck6Var = this.b;
        ck6Var.w0 = false;
        ck6Var.P0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        cj9 W;
        int M;
        ck6 ck6Var = this.b;
        byte b = ck6Var.N0;
        if (i == 1) {
            ck6Var.q0 = -1L;
            if (ck6Var.r0) {
                ck6Var.r0 = false;
                ck6Var.S0();
            }
            if (!ck6Var.N) {
                if ((b == 0 || b == 1) && ck6Var.R.getChildCount() > 0 && (childAt = ck6Var.R.getChildAt(0)) != null) {
                    cv cvVar = ck6Var.R;
                    View I = cvVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = cvVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = bm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            r15 d = ck6Var.F.d();
                            ck6Var.I = ((lif) a.j()).newCameraUpdateLatLngZoom((xq5) d.b, d.a);
                            ck6Var.R.C0(0, top + M, null);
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
        ck6 ck6Var = this.b;
        ck6Var.F0(location);
        ck6Var.getLocationController().n(location, ck6Var.l0);
        ck6Var.l0 = false;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 4:
                if (ck6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        ck6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (ck6Var.getParentActivity() != null) {
                    try {
                        ck6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
