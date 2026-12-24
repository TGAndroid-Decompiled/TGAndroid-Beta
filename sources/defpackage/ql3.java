package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class ql3 extends sob {
    public final ab7 M;

    public ql3(Context context, long j, ab7 ab7Var) {
        super(context);
        this.M = ab7Var;
        this.a = new RectF();
        this.f = 0.0f;
        jp jpVar = new jp(false, true, true);
        this.r = jpVar;
        jp jpVar2 = new jp(false, true, false);
        this.s = jpVar2;
        jpVar.setCallback(this);
        jpVar2.setCallback(this);
        this.n = Long.valueOf(j);
        le0 le0Var = new le0((h8c) null);
        le0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.o0(this);
        if (j == Long.MAX_VALUE) {
            this.w = xo6.M0(2131752590, null);
            le0Var.f(14);
            imageReceiver.T(null, le0Var, null);
            return;
        }
        String G = km3.G(imageReceiver, le0Var, pq7.v1(hwc.w0).e2(j));
        this.w = G;
        this.w = u24.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        ab7 ab7Var = this.M;
        da1 da1Var = (da1) ab7Var.c;
        da1Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((w91) ab7Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        da1Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
