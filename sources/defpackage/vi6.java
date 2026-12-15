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
public final class vi6 implements iq5, yp5, vd, kq5, xh0 {
    public final byte a;
    public final nj6 b;

    public vi6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, v65 v65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                nj6Var.E0();
                if (nj6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-nj6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = v65Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (nj6Var.J0 == null && nj6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = nj6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        nj6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        nj6Var.s0.playTogether(ObjectAnimator.ofFloat(nj6Var.U, View.TRANSLATION_Y, nj6Var.B0 - bm.M(10.0f)));
                        nj6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = nj6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        nj6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        nj6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        nj6Var.s0.playTogether(ObjectAnimator.ofFloat(nj6Var.U, View.TRANSLATION_Y, nj6Var.B0));
                        nj6Var.s0.start();
                        nj6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!nj6Var.K0) {
                            ImageView imageView = nj6Var.a;
                            int i = cyb.dj;
                            ezb.s(imageView, i, nj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            nj6Var.a.setTag(Integer.valueOf(i));
                            nj6Var.K0 = true;
                        }
                        s65 s65Var = nj6Var.F;
                        if (s65Var != null && (location = nj6Var.A0) != null) {
                            location.setLatitude(((jq5) s65Var.d().b).a);
                            nj6Var.A0.setLongitude(((jq5) nj6Var.F.d().b).b);
                        }
                        nj6Var.Q.L(nj6Var.A0);
                    }
                }
                return v65Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        nj6 nj6Var = this.b;
        nj6Var.w0 = false;
        nj6Var.P0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        eh9 V;
        int M;
        nj6 nj6Var = this.b;
        byte b = nj6Var.N0;
        if (i == 1) {
            nj6Var.q0 = -1L;
            if (nj6Var.r0) {
                nj6Var.r0 = false;
                nj6Var.S0();
            }
            if (!nj6Var.N) {
                if ((b == 0 || b == 1) && nj6Var.R.getChildCount() > 0 && (childAt = nj6Var.R.getChildAt(0)) != null) {
                    cv cvVar = nj6Var.R;
                    View H = cvVar.H(childAt);
                    if (H == null) {
                        V = null;
                    } else {
                        V = cvVar.V(H);
                    }
                    if (V != null && V.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = bm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            h15 d = nj6Var.F.d();
                            nj6Var.I = ((yef) a.j()).newCameraUpdateLatLngZoom((jq5) d.b, d.a);
                            nj6Var.R.B0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 4:
                if (nj6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        nj6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (nj6Var.getParentActivity() != null) {
                    try {
                        nj6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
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
        nj6 nj6Var = this.b;
        nj6Var.F0(location);
        nj6Var.getLocationController().n(location, nj6Var.l0);
        nj6Var.l0 = false;
    }
}
