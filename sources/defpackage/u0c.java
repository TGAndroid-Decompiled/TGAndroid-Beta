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
public final class u0c extends cg9 {
    public final Context c;
    public final w0c d;

    public u0c(w0c w0cVar, Context context) {
        this.d = w0cVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(eh9 eh9Var, int i) {
        BlendMode blendMode;
        ha8 ha8Var = (ha8) eh9Var.a;
        w0c w0cVar = this.d;
        ha8Var.setPattern((TLRPC.TL_wallPaper) w0cVar.W0.get(i));
        ha8Var.getImageReceiver().p1 = new PorterDuffColorFilter(w0cVar.l1, w0cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (w0cVar.b == 1) {
                int B0 = cyb.B0(cyb.Ae);
                long j = w0cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = B0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (w0cVar.D1 instanceof z6d) {
                i2 = w0cVar.e1;
            }
            if (i2 != 0 && w0cVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = w0cVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            ha8Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        t0c t0cVar = new t0c(this);
        ?? mf0Var = new mf0(this.c);
        mf0Var.H = new RectF();
        int i3 = dlc.t0;
        mf0Var.K = i3;
        mf0Var.setRoundRadius(bm.M(6.0f));
        mf0Var.V = i2;
        mf0Var.U = t0cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(mf0Var, null);
        mf0Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        mf0Var.R = new Paint(3);
        mf0Var.T = kt3.q(i3).k();
        mf0Var.setOutlineProvider(new sj((byte) 7));
        mf0Var.setClipToOutline(true);
        return new eh9(mf0Var);
    }
}
