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
public final class n0c extends zf9 {
    public final Context c;
    public final p0c d;

    public n0c(p0c p0cVar, Context context) {
        this.d = p0cVar;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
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
    public final void t(bh9 bh9Var, int i) {
        BlendMode blendMode;
        ea8 ea8Var = (ea8) bh9Var.a;
        p0c p0cVar = this.d;
        ea8Var.setPattern((TLRPC.TL_wallPaper) p0cVar.W0.get(i));
        ea8Var.getImageReceiver().p1 = new PorterDuffColorFilter(p0cVar.l1, p0cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (p0cVar.b == 1) {
                int B0 = vxb.B0(vxb.Ae);
                long j = p0cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = B0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (p0cVar.D1 instanceof p6d) {
                i2 = p0cVar.e1;
            }
            if (i2 != 0 && p0cVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = p0cVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            ea8Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        m0c m0cVar = new m0c(this);
        ?? mf0Var = new mf0(this.c);
        mf0Var.H = new RectF();
        int i3 = wkc.t0;
        mf0Var.K = i3;
        mf0Var.setRoundRadius(bm.M(6.0f));
        mf0Var.V = i2;
        mf0Var.U = m0cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(mf0Var, null);
        mf0Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        mf0Var.R = new Paint(3);
        mf0Var.T = it3.q(i3).k();
        mf0Var.setOutlineProvider(new sj((byte) 7));
        mf0Var.setClipToOutline(true);
        return new bh9(mf0Var);
    }
}
