package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qab extends AnimatorListenerAdapter {
    public final byte a;
    public final lb8 b;
    public final pcb c;

    public qab(pcb pcbVar, int i, lb8 lb8Var) {
        this.c = pcbVar;
        this.a = i;
        this.b = lb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        pcb pcbVar = this.c;
        pcbVar.M1();
        xab xabVar = pcbVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        xabVar.setVisibility(i);
        xab xabVar2 = pcbVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        xabVar2.setVisibility(i2);
        xab xabVar3 = pcbVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        xabVar3.setVisibility(i3);
        xab xabVar4 = pcbVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        xabVar4.setVisibility(i4);
        pcbVar.B2();
        pcbVar.b3 = null;
        lb8 lb8Var = this.b;
        if (lb8Var != null) {
            lb8Var.run();
        }
    }
}
