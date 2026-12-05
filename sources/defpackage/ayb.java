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
public final class ayb extends sd9 {
    public final Context c;
    public final cyb d;

    public ayb(cyb cybVar, Context context) {
        this.d = cybVar;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(ue9 ue9Var, int i) {
        BlendMode blendMode;
        a88 a88Var = (a88) ue9Var.a;
        cyb cybVar = this.d;
        a88Var.setPattern((TLRPC.TL_wallPaper) cybVar.W0.get(i));
        a88Var.getImageReceiver().p1 = new PorterDuffColorFilter(cybVar.l1, cybVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (cybVar.b == 1) {
                int C0 = lvb.C0(lvb.Ge);
                long j = cybVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (cybVar.D1 instanceof d4d) {
                i2 = cybVar.e1;
            }
            if (i2 != 0 && cybVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = cybVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            a88Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        zxb zxbVar = new zxb(this);
        ?? bf0Var = new bf0(this.c);
        bf0Var.H = new RectF();
        int i3 = nic.t0;
        bf0Var.K = i3;
        bf0Var.setRoundRadius(pl.M(6.0f));
        bf0Var.V = i2;
        bf0Var.U = zxbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(bf0Var, null);
        bf0Var.I = radialProgress2;
        radialProgress2.p(pl.M(30.0f), pl.M(30.0f), pl.M(70.0f), pl.M(70.0f));
        bf0Var.R = new Paint(3);
        bf0Var.T = os3.q(i3).k();
        bf0Var.setOutlineProvider(new gj((byte) 7));
        bf0Var.setClipToOutline(true);
        return new ue9(bf0Var);
    }
}
