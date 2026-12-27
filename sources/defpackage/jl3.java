package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class jl3 extends lob {
    public final sa7 M;

    public jl3(Context context, long j, sa7 sa7Var) {
        super(context);
        this.M = sa7Var;
        this.a = new RectF();
        this.f = 0.0f;
        hp hpVar = new hp(false, true, true);
        this.r = hpVar;
        hp hpVar2 = new hp(false, true, false);
        this.s = hpVar2;
        hpVar.setCallback(this);
        hpVar2.setCallback(this);
        this.n = Long.valueOf(j);
        je0 je0Var = new je0((krd) null);
        je0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.o0(this);
        if (j == Long.MAX_VALUE) {
            this.w = qo6.M0(2131752590, null);
            je0Var.f(14);
            imageReceiver.T(null, je0Var, null);
            return;
        }
        String G = dm3.G(imageReceiver, je0Var, kq7.w1(mfe.w0).f2(j));
        this.w = G;
        this.w = p24.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        sa7 sa7Var = this.M;
        x91 x91Var = (x91) sa7Var.c;
        x91Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((q91) sa7Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        x91Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
