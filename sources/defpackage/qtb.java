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
public final class qtb extends t99 {
    public final Context c;
    public final stb d;

    public qtb(stb stbVar, Context context) {
        this.d = stbVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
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
    public final void t(xa9 xa9Var, int i) {
        BlendMode blendMode;
        z38 z38Var = (z38) xa9Var.a;
        stb stbVar = this.d;
        z38Var.setPattern((TLRPC.TL_wallPaper) stbVar.W0.get(i));
        z38Var.getImageReceiver().p1 = new PorterDuffColorFilter(stbVar.l1, stbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (stbVar.b == 1) {
                int C0 = brb.C0(brb.Ge);
                long j = stbVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (stbVar.D1 instanceof ezc) {
                i2 = stbVar.e1;
            }
            if (i2 != 0 && stbVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = stbVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            z38Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        ptb ptbVar = new ptb(this);
        ?? df0Var = new df0(this.c);
        df0Var.H = new RectF();
        int i3 = aec.t0;
        df0Var.K = i3;
        df0Var.setRoundRadius(hm.L(6.0f));
        df0Var.V = i2;
        df0Var.U = ptbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(df0Var, null);
        df0Var.I = radialProgress2;
        radialProgress2.p(hm.L(30.0f), hm.L(30.0f), hm.L(70.0f), hm.L(70.0f));
        df0Var.R = new Paint(3);
        df0Var.T = sr3.q(i3).k();
        df0Var.setOutlineProvider(new yj((byte) 7));
        df0Var.setClipToOutline(true);
        return new xa9(df0Var);
    }
}
