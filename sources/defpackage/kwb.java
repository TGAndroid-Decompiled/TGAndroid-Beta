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
public final class kwb extends lc9 {
    public final Context c;
    public final mwb d;

    public kwb(mwb mwbVar, Context context) {
        this.d = mwbVar;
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
        mwb mwbVar = this.d;
        r68Var.setPattern((TLRPC.TL_wallPaper) mwbVar.W0.get(i));
        r68Var.getImageReceiver().p1 = new PorterDuffColorFilter(mwbVar.l1, mwbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (mwbVar.b == 1) {
                int C0 = wtb.C0(wtb.Ge);
                long j = mwbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (mwbVar.D1 instanceof o2d) {
                i2 = mwbVar.e1;
            }
            if (i2 != 0 && mwbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = mwbVar.z0.getImageReceiver();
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
        jwb jwbVar = new jwb(this);
        ?? bf0Var = new bf0(this.c);
        bf0Var.H = new RectF();
        int i3 = ygc.t0;
        bf0Var.K = i3;
        bf0Var.setRoundRadius(pl.M(6.0f));
        bf0Var.V = i2;
        bf0Var.U = jwbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(bf0Var, null);
        bf0Var.I = radialProgress2;
        radialProgress2.p(pl.M(30.0f), pl.M(30.0f), pl.M(70.0f), pl.M(70.0f));
        bf0Var.R = new Paint(3);
        bf0Var.T = ns3.q(i3).k();
        bf0Var.setOutlineProvider(new gj((byte) 7));
        bf0Var.setClipToOutline(true);
        return new pd9(bf0Var);
    }
}
