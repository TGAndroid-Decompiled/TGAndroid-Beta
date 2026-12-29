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
import org.telegram.ui.Components.RadialProgress2;
public final class moe extends bh9 {
    public final Context c;
    public final ooe d;

    public moe(ooe ooeVar, Context context) {
        this.d = ooeVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d.Z0;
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
    public final void t(ci9 ci9Var, int i) {
        BlendMode blendMode;
        cc8 cc8Var = (cc8) ci9Var.a;
        ooe ooeVar = this.d;
        cc8Var.setPattern((q4d) ooeVar.Z0.get(i));
        cc8Var.getImageReceiver().r1 = new PorterDuffColorFilter(ooeVar.o1, ooeVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (ooeVar.b == 1) {
                int C0 = yle.C0(yle.Ae);
                long j = ooeVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (ooeVar.G1 instanceof mxf) {
                i2 = ooeVar.h1;
            }
            if (i2 != 0 && ooeVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = ooeVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            cc8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        h39 h39Var = new h39(this, (byte) 20);
        ?? cg0Var = new cg0(this.c);
        cg0Var.K = new RectF();
        int i3 = t9f.w0;
        cg0Var.N = i3;
        cg0Var.setRoundRadius(nm.M(6.0f));
        cg0Var.b0 = i2;
        cg0Var.a0 = h39Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(cg0Var, null);
        cg0Var.L = radialProgress2;
        radialProgress2.o(nm.M(30.0f), nm.M(30.0f), nm.M(70.0f), nm.M(70.0f));
        cg0Var.U = new Paint(3);
        cg0Var.W = bu3.q(i3).k();
        cg0Var.setOutlineProvider(new hk((byte) 6));
        cg0Var.setClipToOutline(true);
        return new ci9(cg0Var);
    }
}
