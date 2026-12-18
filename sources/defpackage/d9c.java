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
public final class d9c extends an9 {
    public final Context c;
    public final f9c d;

    public d9c(f9c f9cVar, Context context) {
        this.d = f9cVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(co9 co9Var, int i) {
        BlendMode blendMode;
        bh8 bh8Var = (bh8) co9Var.a;
        f9c f9cVar = this.d;
        bh8Var.setPattern((TLRPC.TL_wallPaper) f9cVar.Z0.get(i));
        bh8Var.getImageReceiver().r1 = new PorterDuffColorFilter(f9cVar.o1, f9cVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (f9cVar.b == 1) {
                int B0 = j6c.B0(j6c.Ae);
                long j = f9cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = B0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (f9cVar.G1 instanceof lhd) {
                i2 = f9cVar.h1;
            }
            if (i2 != 0 && f9cVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = f9cVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            bh8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        c9c c9cVar = new c9c(this);
        ?? xf0Var = new xf0(this.c);
        xf0Var.K = new RectF();
        int i3 = ztc.w0;
        xf0Var.N = i3;
        xf0Var.setRoundRadius(cm.M(6.0f));
        xf0Var.b0 = i2;
        xf0Var.a0 = c9cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(xf0Var, null);
        xf0Var.L = radialProgress2;
        radialProgress2.o(cm.M(30.0f), cm.M(30.0f), cm.M(70.0f), cm.M(70.0f));
        xf0Var.U = new Paint(3);
        xf0Var.W = bw3.q(i3).k();
        xf0Var.setOutlineProvider(new tj((byte) 5));
        xf0Var.setClipToOutline(true);
        return new co9(xf0Var);
    }
}
