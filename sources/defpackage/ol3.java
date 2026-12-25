package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class ol3 extends tnb {
    public final la7 M;

    public ol3(Context context, long j, la7 la7Var) {
        super(context);
        this.M = la7Var;
        this.a = new RectF();
        this.f = 0.0f;
        jp jpVar = new jp(false, true, true);
        this.r = jpVar;
        jp jpVar2 = new jp(false, true, false);
        this.s = jpVar2;
        jpVar.setCallback(this);
        jpVar2.setCallback(this);
        this.n = Long.valueOf(j);
        le0 le0Var = new le0((z6c) null);
        le0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.o0(this);
        if (j == Long.MAX_VALUE) {
            this.w = uo6.M0(2131752590, null);
            le0Var.f(14);
            imageReceiver.T(null, le0Var, null);
            return;
        }
        String G = im3.G(imageReceiver, le0Var, cq7.w1(yuc.w0).f2(j));
        this.w = G;
        this.w = s24.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        la7 la7Var = this.M;
        ba1 ba1Var = (ba1) la7Var.c;
        ba1Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((u91) la7Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        ba1Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
