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
public final class uj6 implements oq5, eq5, re, qq5, ni0 {
    public final byte a;
    public final lk6 b;

    public uj6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, n85 n85Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                lk6Var.L0();
                if (lk6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-lk6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = n85Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (lk6Var.M0 == null && lk6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = lk6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        lk6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        lk6Var.v0.playTogether(ObjectAnimator.ofFloat(lk6Var.X, View.TRANSLATION_Y, lk6Var.E0 - nm.M(10.0f)));
                        lk6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = lk6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        lk6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        lk6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        lk6Var.v0.playTogether(ObjectAnimator.ofFloat(lk6Var.X, View.TRANSLATION_Y, lk6Var.E0));
                        lk6Var.v0.start();
                        lk6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!lk6Var.N0) {
                            ImageView imageView = lk6Var.a;
                            int i = yle.dj;
                            ane.s(imageView, i, lk6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            lk6Var.a.setTag(Integer.valueOf(i));
                            lk6Var.N0 = true;
                        }
                        k85 k85Var = lk6Var.I;
                        if (k85Var != null && (location = lk6Var.D0) != null) {
                            location.setLatitude(((pq5) k85Var.d().b).a);
                            lk6Var.D0.setLongitude(((pq5) lk6Var.I.d().b).b);
                        }
                        lk6Var.T.L(lk6Var.D0);
                    }
                }
                return n85Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        lk6 lk6Var = this.b;
        lk6Var.z0 = false;
        lk6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ci9 W;
        int M;
        lk6 lk6Var = this.b;
        byte b = lk6Var.Q0;
        if (i == 1) {
            lk6Var.t0 = -1L;
            if (lk6Var.u0) {
                lk6Var.u0 = false;
                lk6Var.Z0();
            }
            if (!lk6Var.Q) {
                if ((b == 0 || b == 1) && lk6Var.U.getChildCount() > 0 && (childAt = lk6Var.U.getChildAt(0)) != null) {
                    ov ovVar = lk6Var.U;
                    View I = ovVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = ovVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = nm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            m25 d = lk6Var.I.d();
                            lk6Var.L = ((jbi) a.j()).newCameraUpdateLatLngZoom((pq5) d.b, d.a);
                            lk6Var.U.C0(0, top + M, null);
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
        lk6 lk6Var = this.b;
        lk6Var.M0(location);
        lk6Var.getLocationController().n(location, lk6Var.o0);
        lk6Var.o0 = false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 4:
                if (lk6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        lk6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (lk6Var.getParentActivity() != null) {
                    try {
                        lk6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
