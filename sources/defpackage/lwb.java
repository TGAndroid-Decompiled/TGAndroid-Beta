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
public final class lwb extends lc9 {
    public final Context c;
    public final nwb d;

    public lwb(nwb nwbVar, Context context) {
        this.d = nwbVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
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
    public final void t(pd9 pd9Var, int i) {
        BlendMode blendMode;
        r68 r68Var = (r68) pd9Var.a;
        nwb nwbVar = this.d;
        r68Var.setPattern((TLRPC.TL_wallPaper) nwbVar.W0.get(i));
        r68Var.getImageReceiver().p1 = new PorterDuffColorFilter(nwbVar.l1, nwbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (nwbVar.b == 1) {
                int C0 = xtb.C0(xtb.Ge);
                long j = nwbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (nwbVar.D1 instanceof o2d) {
                i2 = nwbVar.e1;
            }
            if (i2 != 0 && nwbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = nwbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            r68Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        kwb kwbVar = new kwb(this);
        ?? af0Var = new af0(this.c);
        af0Var.H = new RectF();
        int i3 = ygc.t0;
        af0Var.K = i3;
        af0Var.setRoundRadius(ol.M(6.0f));
        af0Var.V = i2;
        af0Var.U = kwbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(af0Var, null);
        af0Var.I = radialProgress2;
        radialProgress2.p(ol.M(30.0f), ol.M(30.0f), ol.M(70.0f), ol.M(70.0f));
        af0Var.R = new Paint(3);
        af0Var.T = ms3.q(i3).k();
        af0Var.setOutlineProvider(new fj((byte) 7));
        af0Var.setClipToOutline(true);
        return new pd9(af0Var);
    }
}
