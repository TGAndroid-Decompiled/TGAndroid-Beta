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
public final class i3c extends ai9 {
    public final Context c;
    public final k3c d;

    public i3c(k3c k3cVar, Context context) {
        this.d = k3cVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
    public final void t(cj9 cj9Var, int i) {
        BlendMode blendMode;
        zb8 zb8Var = (zb8) cj9Var.a;
        k3c k3cVar = this.d;
        zb8Var.setPattern((TLRPC.TL_wallPaper) k3cVar.W0.get(i));
        zb8Var.getImageReceiver().o1 = new PorterDuffColorFilter(k3cVar.l1, k3cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (k3cVar.b == 1) {
                int C0 = p0c.C0(p0c.Ae);
                long j = k3cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (k3cVar.D1 instanceof kad) {
                i2 = k3cVar.e1;
            }
            if (i2 != 0 && k3cVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = k3cVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            zb8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        h3c h3cVar = new h3c(this);
        ?? mf0Var = new mf0(this.c);
        mf0Var.H = new RectF();
        int i3 = znc.t0;
        mf0Var.K = i3;
        mf0Var.setRoundRadius(bm.M(6.0f));
        mf0Var.V = i2;
        mf0Var.U = h3cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(mf0Var, null);
        mf0Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        mf0Var.R = new Paint(3);
        mf0Var.T = ot3.q(i3).k();
        mf0Var.setOutlineProvider(new sj((byte) 7));
        mf0Var.setClipToOutline(true);
        return new cj9(mf0Var);
    }
}
