package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class ah3 extends wab {
    public final n17 J;

    public ah3(Context context, long j, n17 n17Var) {
        super(context);
        this.J = n17Var;
        this.a = new RectF();
        this.f = 0.0f;
        tn tnVar = new tn(false, true, true);
        this.r = tnVar;
        tn tnVar2 = new tn(false, true, false);
        this.s = tnVar2;
        tnVar.setCallback(this);
        tnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = pf6.M0(2131752620, null);
            oc0Var.f(14);
            imageReceiver.U(null, oc0Var, null);
            return;
        }
        String G = uh3.G(imageReceiver, oc0Var, zg7.s1(ygc.t0).b2(j));
        this.w = G;
        this.w = sx3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        n17 n17Var = this.J;
        x71 x71Var = (x71) n17Var.c;
        x71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((r71) n17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        x71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
