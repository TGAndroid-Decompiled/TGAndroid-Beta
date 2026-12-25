package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class js8 extends Transition {
    public final byte a;
    public final Object b;

    public js8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void captureEndValues(TransitionValues transitionValues) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (transitionValues.view == photoViewer.U1) {
                    transitionValues.values.put("translationY", Integer.valueOf(photoViewer.X1.getPendingMarginTopDiff()));
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                if (transitionValues.view == secretMediaViewer.b0) {
                    transitionValues.values.put("translationY", Integer.valueOf(secretMediaViewer.c0.getPendingMarginTopDiff()));
                    return;
                }
                return;
            default:
                transitionValues.values.put("start", Boolean.FALSE);
                jnb jnbVar = (jnb) obj;
                transitionValues.values.put("offset", Integer.valueOf(jnbVar.b.getTop() + jnbVar.X1));
                return;
        }
    }

    @Override
    public final void captureStartValues(TransitionValues transitionValues) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                View view = transitionValues.view;
                gs8 gs8Var = ((PhotoViewer) obj).X1;
                if (view == gs8Var) {
                    transitionValues.values.put("scrollY", Integer.valueOf(gs8Var.getScrollY()));
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                View view2 = transitionValues.view;
                gs8 gs8Var2 = ((SecretMediaViewer) obj).c0;
                if (view2 == gs8Var2) {
                    transitionValues.values.put("scrollY", Integer.valueOf(gs8Var2.getScrollY()));
                    return;
                }
                return;
            default:
                transitionValues.values.put("start", Boolean.TRUE);
                jnb jnbVar = (jnb) obj;
                transitionValues.values.put("offset", Integer.valueOf(jnbVar.b.getTop() + jnbVar.X1));
                return;
        }
    }

    @Override
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int intValue;
        int intValue2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (transitionValues.view == photoViewer.X1) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(((Integer) transitionValues.values.get("scrollY")).intValue(), 0);
                    ofInt.addListener(new is8(this, (byte) 0));
                    ofInt.addUpdateListener(new qg6(this, (byte) 19));
                    return ofInt;
                } else if (transitionValues2.view != photoViewer.U1 || (intValue = ((Integer) transitionValues2.values.get("translationY")).intValue()) == 0) {
                    return null;
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(photoViewer.U1, View.TRANSLATION_Y, 0.0f, intValue);
                    ofFloat.addListener(new is8(this, (byte) 1));
                    return ofFloat;
                }
            case 1:
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new j69(this, (byte) 24));
                return ofFloat2;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                if (transitionValues.view == secretMediaViewer.c0) {
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(((Integer) transitionValues.values.get("scrollY")).intValue(), 0);
                    ofInt2.addListener(new gfa(this, (byte) 0));
                    ofInt2.addUpdateListener(new j69(this, (byte) 29));
                    return ofInt2;
                } else if (transitionValues2.view != secretMediaViewer.b0 || (intValue2 = ((Integer) transitionValues2.values.get("translationY")).intValue()) == 0) {
                    return null;
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(secretMediaViewer.b0, View.TRANSLATION_Y, 0.0f, intValue2);
                    ofFloat3.addListener(new gfa(this, (byte) 1));
                    return ofFloat3;
                }
            default:
                int i = ((jnb) obj).X1;
                int intValue3 = ((Integer) transitionValues.values.get("offset")).intValue() - ((Integer) transitionValues2.values.get("offset")).intValue();
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat4.setDuration(250L);
                ofFloat4.addUpdateListener(new ep(this, intValue3, i, (byte) 5));
                return ofFloat4;
        }
    }

    private final void a(TransitionValues transitionValues) {
    }

    private final void b(TransitionValues transitionValues) {
    }
}
