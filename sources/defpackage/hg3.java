package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class hg3 extends cab {
    public final u07 J;

    public hg3(Context context, long j, u07 u07Var) {
        super(context);
        this.J = u07Var;
        this.a = new RectF();
        this.f = 0.0f;
        gn gnVar = new gn(false, true, true);
        this.r = gnVar;
        gn gnVar2 = new gn(false, true, false);
        this.s = gnVar2;
        gnVar.setCallback(this);
        gnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = ve6.M0(2131752620, null);
            bc0Var.f(14);
            imageReceiver.U(null, bc0Var, null);
            return;
        }
        String G = bh3.G(imageReceiver, bc0Var, fg7.s1(bgc.t0).b2(j));
        this.w = G;
        this.w = zw3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        u07 u07Var = this.J;
        l71 l71Var = (l71) u07Var.c;
        l71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((f71) u07Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        l71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
