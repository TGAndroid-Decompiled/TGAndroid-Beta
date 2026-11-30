package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class lub extends qa9 {
    public final Context c;
    public final nub d;

    public lub(nub nubVar, Context context) {
        this.d = nubVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        BlendMode blendMode;
        w48 w48Var = (w48) ub9Var.a;
        nub nubVar = this.d;
        w48Var.setPattern((TLRPC.TL_wallPaper) nubVar.W0.get(i));
        w48Var.getImageReceiver().p1 = new PorterDuffColorFilter(nubVar.l1, nubVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (nubVar.b == 1) {
                int C0 = xrb.C0(xrb.Ge);
                long j = nubVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (nubVar.D1 instanceof l0d) {
                i2 = nubVar.e1;
            }
            if (i2 != 0 && nubVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = nubVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            w48Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        kub kubVar = new kub(this);
        ?? de0Var = new de0(this.c);
        de0Var.H = new RectF();
        int i3 = wec.t0;
        de0Var.K = i3;
        de0Var.setRoundRadius(hl.M(6.0f));
        de0Var.V = i2;
        de0Var.U = kubVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(de0Var, null);
        de0Var.I = radialProgress2;
        radialProgress2.p(hl.M(30.0f), hl.M(30.0f), hl.M(70.0f), hl.M(70.0f));
        de0Var.R = new Paint(3);
        de0Var.T = yq3.q(i3).k();
        de0Var.setOutlineProvider(new yi((byte) 7));
        de0Var.setClipToOutline(true);
        return new ub9(de0Var);
    }
}
