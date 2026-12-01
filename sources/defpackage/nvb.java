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
public final class nvb extends pb9 {
    public final Context c;
    public final pvb d;

    public nvb(pvb pvbVar, Context context) {
        this.d = pvbVar;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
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
    public final void t(vc9 vc9Var, int i) {
        BlendMode blendMode;
        x58 x58Var = (x58) vc9Var.a;
        pvb pvbVar = this.d;
        x58Var.setPattern((TLRPC.TL_wallPaper) pvbVar.W0.get(i));
        x58Var.getImageReceiver().p1 = new PorterDuffColorFilter(pvbVar.l1, pvbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (pvbVar.b == 1) {
                int C0 = zsb.C0(zsb.Ge);
                long j = pvbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (pvbVar.D1 instanceof l1d) {
                i2 = pvbVar.e1;
            }
            if (i2 != 0 && pvbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = pvbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            x58Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        mvb mvbVar = new mvb(this);
        ?? ne0Var = new ne0(this.c);
        ne0Var.H = new RectF();
        int i3 = yfc.t0;
        ne0Var.K = i3;
        ne0Var.setRoundRadius(gl.M(6.0f));
        ne0Var.V = i2;
        ne0Var.U = mvbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ne0Var, null);
        ne0Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        ne0Var.R = new Paint(3);
        ne0Var.T = sr3.q(i3).k();
        ne0Var.setOutlineProvider(new xi((byte) 7));
        ne0Var.setClipToOutline(true);
        return new vc9(ne0Var);
    }
}
