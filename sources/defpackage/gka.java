package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
public final class gka extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public gka(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((tla) obj).E1 = null;
                return;
            case 10:
                khf khfVar = (khf) obj;
                AnimatorSet animatorSet = khfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    khfVar.m1 = null;
                    return;
                }
                return;
            case 11:
                fjf fjfVar = (fjf) obj;
                AnimatorSet animatorSet2 = fjfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fjfVar.r1 = null;
                    return;
                }
                return;
            case 13:
                h4g h4gVar = (h4g) obj;
                AnimatorSet animatorSet3 = h4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h4gVar.f = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        Drawable[] drawableArr;
        Drawable drawable;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                tla tlaVar = (tla) obj;
                if (tlaVar.E1 != null) {
                    tlaVar.E1 = null;
                    if (!z) {
                        tlaVar.s0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wla wlaVar = (wla) obj;
                ValueAnimator valueAnimator = wlaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    wlaVar.F0 = f;
                    wlaVar.E0 = null;
                    return;
                }
                return;
            case 2:
                lcb lcbVar = (lcb) obj;
                if (z) {
                    lcbVar.setVisibility(8);
                }
                lcbVar.c = null;
                return;
            case 3:
                neb nebVar = (neb) obj;
                if (!z) {
                    nebVar.Z0.setVisibility(8);
                }
                nebVar.j2 = null;
                return;
            case 4:
                efb efbVar = (efb) obj;
                efbVar.M0.e();
                if (z) {
                    f2 = efbVar.x.c;
                }
                efbVar.i0 = f2;
                xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                efbVar.w.invalidate();
                efbVar.y1 = null;
                return;
            case 5:
                super.onAnimationEnd(animator);
                vxe vxeVar = (vxe) obj;
                if (!z) {
                    f = 0.0f;
                }
                vxeVar.Q = f;
                vxeVar.invalidate();
                return;
            case 6:
                l0f l0fVar = (l0f) obj;
                if (!z) {
                    f = 0.0f;
                }
                l0fVar.H = f;
                return;
            case 7:
                z7f z7fVar = (z7f) obj;
                long j = z7fVar.f;
                if (z7fVar.h0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    z7fVar.b0 = f;
                    z7fVar.m();
                    z7fVar.c0 = false;
                    ImageView imageView = z7fVar.L;
                    int i2 = 2131231899;
                    if (z7fVar.W) {
                        i = 2131231899;
                    } else {
                        i = 2131231896;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = z7fVar.K;
                    if (!z7fVar.W) {
                        i2 = 2131231897;
                    }
                    imageView2.setImageResource(i2);
                    z7fVar.h0 = null;
                    gg7.w1(z7fVar.e).d4.edit().putBoolean(zo6.n(j, "topicssidetabs"), z7fVar.a0).putBoolean(zo6.n(j, "topicssidetabsb"), z7fVar.W).apply();
                    Boolean bool = z7fVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = z7fVar.g0.booleanValue();
                        z7fVar.g0 = null;
                        z7fVar.a(booleanValue);
                    }
                    pm.h3(new ocb(this, (byte) 29));
                    return;
                }
                return;
            case 8:
                u7f u7fVar = (u7f) obj;
                if (!z) {
                    f = 0.0f;
                }
                u7fVar.J = f;
                u7fVar.h();
                return;
            case 9:
                y7f y7fVar = (y7f) obj;
                if (!z) {
                    f = 0.0f;
                }
                y7fVar.b0 = f;
                y7fVar.h();
                y7fVar.g();
                return;
            case 10:
                khf khfVar = (khf) obj;
                AnimatorSet animatorSet = khfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        khfVar.n1.setVisibility(4);
                    }
                    khfVar.m1 = null;
                    return;
                }
                return;
            case 11:
                fjf fjfVar = (fjf) obj;
                AnimatorSet animatorSet2 = fjfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        fjfVar.q1.setVisibility(4);
                    }
                    fjfVar.r1 = null;
                    return;
                }
                return;
            case 12:
                kvf kvfVar = (kvf) obj;
                kvfVar.w = null;
                if (z) {
                    TextView[] textViewArr = kvfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!kvfVar.K && (drawable = (drawableArr = kvfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                kvfVar.K = false;
                if (!kvfVar.S) {
                    kvfVar.n = kvfVar.r;
                }
                kvfVar.s = 0.0f;
                kvfVar.invalidate();
                return;
            case 13:
                h4g h4gVar = (h4g) obj;
                AnimatorSet animatorSet3 = h4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h4gVar.f = null;
                    if (!z) {
                        h4gVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                j6g j6gVar = (j6g) obj;
                yc ycVar = j6gVar.c0;
                if (!j6gVar.a0) {
                    ycVar.setVisibility(8);
                    ycVar.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                j6gVar.b0 = f;
                ycVar.setAlpha(f);
                j6gVar.invalidate();
                if (j6gVar.a0) {
                    ycVar.requestFocus();
                    pm.J3(ycVar);
                    return;
                }
                ycVar.clearFocus();
                pm.x1(ycVar);
                return;
            default:
                gv gvVar = (gv) obj;
                yc ycVar2 = gvVar.f0;
                if (!gvVar.d0) {
                    ycVar2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                gvVar.e0 = f;
                ycVar2.setAlpha(f);
                gvVar.j(gvVar.e0);
                gvVar.V.setTranslationX(pm.M(56.0f) * gvVar.e0);
                gvVar.S.setTranslationX(pm.M(112.0f) * gvVar.e0);
                gvVar.invalidate();
                return;
        }
    }
}
