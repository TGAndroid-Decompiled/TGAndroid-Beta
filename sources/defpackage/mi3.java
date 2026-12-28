package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class mi3 extends cdb {
    public final v37 M;

    public mi3(Context context, long j, v37 v37Var) {
        super(context);
        this.M = v37Var;
        this.a = new RectF();
        this.f = 0.0f;
        uo uoVar = new uo(false, true, true);
        this.r = uoVar;
        uo uoVar2 = new uo(false, true, false);
        this.s = uoVar2;
        uoVar.setCallback(this);
        uoVar2.setCallback(this);
        this.n = Long.valueOf(j);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = ki6.M0(2131752590, null);
            sd0Var.f(14);
            imageReceiver.S(null, sd0Var, null);
            return;
        }
        String G = fj3.G(imageReceiver, sd0Var, gj7.w1(b6f.w0).f2(j));
        this.w = G;
        this.w = nz3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        v37 v37Var = this.M;
        s81 s81Var = (s81) v37Var.c;
        s81Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((l81) v37Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        s81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
