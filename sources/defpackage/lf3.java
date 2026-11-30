package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class lf3 extends r7b {
    public final uy6 J;

    public lf3(Context context, long j, uy6 uy6Var) {
        super(context);
        this.J = uy6Var;
        this.a = new RectF();
        this.f = 0.0f;
        gn gnVar = new gn(false, true, true);
        this.r = gnVar;
        gn gnVar2 = new gn(false, true, false);
        this.s = gnVar2;
        gnVar.setCallback(this);
        gnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = sc6.M0(2131752620, null);
            rb0Var.f(14);
            imageReceiver.U(null, rb0Var, null);
            return;
        }
        String G = fg3.G(imageReceiver, rb0Var, ce7.s1(pdc.t0).b2(j));
        this.w = G;
        this.w = yv3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        uy6 uy6Var = this.J;
        a71 a71Var = (a71) uy6Var.c;
        a71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((u61) uy6Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        a71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
