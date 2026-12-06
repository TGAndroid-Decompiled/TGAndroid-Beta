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
public final class hyb extends be9 {
    public final Context c;
    public final jyb d;

    public hyb(jyb jybVar, Context context) {
        this.d = jybVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        BlendMode blendMode;
        h88 h88Var = (h88) ef9Var.a;
        jyb jybVar = this.d;
        h88Var.setPattern((TLRPC.TL_wallPaper) jybVar.W0.get(i));
        h88Var.getImageReceiver().p1 = new PorterDuffColorFilter(jybVar.l1, jybVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (jybVar.b == 1) {
                int D0 = svb.D0(svb.Ge);
                long j = jybVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = D0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (jybVar.D1 instanceof k4d) {
                i2 = jybVar.e1;
            }
            if (i2 != 0 && jybVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = jybVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            h88Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        gyb gybVar = new gyb(this);
        ?? gf0Var = new gf0(this.c);
        gf0Var.H = new RectF();
        int i3 = uic.t0;
        gf0Var.K = i3;
        gf0Var.setRoundRadius(ul.M(6.0f));
        gf0Var.V = i2;
        gf0Var.U = gybVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(gf0Var, null);
        gf0Var.I = radialProgress2;
        radialProgress2.p(ul.M(30.0f), ul.M(30.0f), ul.M(70.0f), ul.M(70.0f));
        gf0Var.R = new Paint(3);
        gf0Var.T = ss3.q(i3).k();
        gf0Var.setOutlineProvider(new mj((byte) 7));
        gf0Var.setClipToOutline(true);
        return new ef9(gf0Var);
    }
}
