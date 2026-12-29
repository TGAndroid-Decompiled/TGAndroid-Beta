package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class ni3 extends veb {
    public final c57 M;

    public ni3(Context context, long j, c57 c57Var) {
        super(context);
        this.M = c57Var;
        this.a = new RectF();
        this.f = 0.0f;
        uo uoVar = new uo(false, true, true);
        this.r = uoVar;
        uo uoVar2 = new uo(false, true, false);
        this.s = uoVar2;
        uoVar.setCallback(this);
        uoVar2.setCallback(this);
        this.n = Long.valueOf(j);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = fj6.M0(2131752590, null);
            sd0Var.f(14);
            imageReceiver.S(null, sd0Var, null);
            return;
        }
        String G = gj3.G(imageReceiver, sd0Var, mk7.w1(t9f.w0).f2(j));
        this.w = G;
        this.w = oz3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        c57 c57Var = this.M;
        t81 t81Var = (t81) c57Var.c;
        t81Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((m81) c57Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        t81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
