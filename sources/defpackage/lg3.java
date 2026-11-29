package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class lg3 extends y7b {
    public final si2 J;

    public lg3(Context context, long j, si2 si2Var) {
        super(context);
        this.J = si2Var;
        this.a = new RectF();
        this.f = 0.0f;
        io ioVar = new io(false, true, true);
        this.r = ioVar;
        io ioVar2 = new io(false, true, false);
        this.s = ioVar2;
        ioVar.setCallback(this);
        ioVar2.setCallback(this);
        this.n = Long.valueOf(j);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = nd6.M0(2131752596, null);
            rc0Var.f(14);
            imageReceiver.U(null, rc0Var, null);
            return;
        }
        String G = fh3.G(imageReceiver, rc0Var, ye7.t1(aec.t0).c2(j));
        this.w = G;
        this.w = uw3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        si2 si2Var = this.J;
        z71 z71Var = (z71) si2Var.c;
        z71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((t71) si2Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        z71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
