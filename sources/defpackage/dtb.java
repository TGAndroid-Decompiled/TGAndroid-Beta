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
public final class dtb extends k99 {
    public final Context c;
    public final ftb d;

    public dtb(ftb ftbVar, Context context) {
        this.d = ftbVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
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
    public final void t(na9 na9Var, int i) {
        BlendMode blendMode;
        p38 p38Var = (p38) na9Var.a;
        ftb ftbVar = this.d;
        p38Var.setPattern((TLRPC.TL_wallPaper) ftbVar.W0.get(i));
        p38Var.getImageReceiver().p1 = new PorterDuffColorFilter(ftbVar.l1, ftbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (ftbVar.b == 1) {
                int C0 = pqb.C0(pqb.Ge);
                long j = ftbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (ftbVar.D1 instanceof uyc) {
                i2 = ftbVar.e1;
            }
            if (i2 != 0 && ftbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = ftbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            p38Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        ctb ctbVar = new ctb(this);
        ?? de0Var = new de0(this.c);
        de0Var.H = new RectF();
        int i3 = pdc.t0;
        de0Var.K = i3;
        de0Var.setRoundRadius(gl.M(6.0f));
        de0Var.V = i2;
        de0Var.U = ctbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(de0Var, null);
        de0Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        de0Var.R = new Paint(3);
        de0Var.T = vq3.q(i3).k();
        de0Var.setOutlineProvider(new xi((byte) 7));
        de0Var.setClipToOutline(true);
        return new na9(de0Var);
    }
}
