package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class ah3 extends lcb {
    public final y17 J;

    public ah3(Context context, long j, y17 y17Var) {
        super(context);
        this.J = y17Var;
        this.a = new RectF();
        this.f = 0.0f;
        un unVar = new un(false, true, true);
        this.r = unVar;
        un unVar2 = new un(false, true, false);
        this.s = unVar2;
        unVar.setCallback(this);
        unVar2.setCallback(this);
        this.n = Long.valueOf(j);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = ag6.M0(2131752620, null);
            pc0Var.f(14);
            imageReceiver.U(null, pc0Var, null);
            return;
        }
        String G = uh3.G(imageReceiver, pc0Var, kh7.s1(nic.t0).b2(j));
        this.w = G;
        this.w = ux3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        y17 y17Var = this.J;
        y71 y71Var = (y71) y17Var.c;
        y71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((s71) y17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        y71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
