package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class mk3 extends vmb {
    public final yk2 M;

    public mk3(Context context, long j, yk2 yk2Var) {
        super(context);
        this.M = yk2Var;
        this.a = new RectF();
        this.f = 0.0f;
        jo joVar = new jo(false, true, true);
        this.r = joVar;
        jo joVar2 = new jo(false, true, false);
        this.s = joVar2;
        joVar.setCallback(this);
        joVar2.setCallback(this);
        this.n = Long.valueOf(j);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.o0(this);
        if (j == Long.MAX_VALUE) {
            this.w = on6.M0(2131752622, null);
            ld0Var.f(14);
            imageReceiver.T(null, ld0Var, null);
            return;
        }
        String G = gl3.G(imageReceiver, ld0Var, ep7.s1(ztc.w0).b2(j));
        this.w = G;
        this.w = m14.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        yk2 yk2Var = this.M;
        c91 c91Var = (c91) yk2Var.c;
        c91Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((w81) yk2Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        c91Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
