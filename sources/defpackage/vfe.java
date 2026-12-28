package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vfe extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final xfe c;

    public vfe(xfe xfeVar, int i, byte b) {
        this.a = b;
        this.c = xfeVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        xfe xfeVar = this.c;
        switch (b) {
            case 0:
                xfeVar.r = 0;
                xfeVar.setBackgroundColor(i);
                xfeVar.invalidate();
                return;
            default:
                xfeVar.setBackgroundColor(i);
                xfeVar.r = 0;
                xfeVar.invalidate();
                return;
        }
    }
}
