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
public final class bzb extends gf9 {
    public final Context c;
    public final dzb d;

    public bzb(dzb dzbVar, Context context) {
        this.d = dzbVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        BlendMode blendMode;
        m98 m98Var = (m98) ig9Var.a;
        dzb dzbVar = this.d;
        m98Var.setPattern((TLRPC.TL_wallPaper) dzbVar.W0.get(i));
        m98Var.getImageReceiver().p1 = new PorterDuffColorFilter(dzbVar.l1, dzbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (dzbVar.b == 1) {
                int D0 = nwb.D0(nwb.Ge);
                long j = dzbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = D0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (dzbVar.D1 instanceof g5d) {
                i2 = dzbVar.e1;
            }
            if (i2 != 0 && dzbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = dzbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            m98Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        azb azbVar = new azb(this);
        ?? lf0Var = new lf0(this.c);
        lf0Var.H = new RectF();
        int i3 = njc.t0;
        lf0Var.K = i3;
        lf0Var.setRoundRadius(bm.M(6.0f));
        lf0Var.V = i2;
        lf0Var.U = azbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(lf0Var, null);
        lf0Var.I = radialProgress2;
        radialProgress2.p(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        lf0Var.R = new Paint(3);
        lf0Var.T = ws3.q(i3).k();
        lf0Var.setOutlineProvider(new sj((byte) 7));
        lf0Var.setClipToOutline(true);
        return new ig9(lf0Var);
    }
}
