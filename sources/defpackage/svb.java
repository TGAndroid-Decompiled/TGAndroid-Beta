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
public final class svb extends tb9 {
    public final Context c;
    public final uvb d;

    public svb(uvb uvbVar, Context context) {
        this.d = uvbVar;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
    public final void t(zc9 zc9Var, int i) {
        BlendMode blendMode;
        b68 b68Var = (b68) zc9Var.a;
        uvb uvbVar = this.d;
        b68Var.setPattern((TLRPC.TL_wallPaper) uvbVar.W0.get(i));
        b68Var.getImageReceiver().p1 = new PorterDuffColorFilter(uvbVar.l1, uvbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (uvbVar.b == 1) {
                int C0 = etb.C0(etb.Ge);
                long j = uvbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (uvbVar.D1 instanceof p1d) {
                i2 = uvbVar.e1;
            }
            if (i2 != 0 && uvbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = uvbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            b68Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        rvb rvbVar = new rvb(this);
        ?? ne0Var = new ne0(this.c);
        ne0Var.H = new RectF();
        int i3 = dgc.t0;
        ne0Var.K = i3;
        ne0Var.setRoundRadius(gl.M(6.0f));
        ne0Var.V = i2;
        ne0Var.U = rvbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ne0Var, null);
        ne0Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        ne0Var.R = new Paint(3);
        ne0Var.T = sr3.q(i3).k();
        ne0Var.setOutlineProvider(new xi((byte) 7));
        ne0Var.setClipToOutline(true);
        return new zc9(ne0Var);
    }
}
