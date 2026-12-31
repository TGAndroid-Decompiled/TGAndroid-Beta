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
public final class ixe extends qb9 {
    public final Context c;
    public final kxe d;

    public ixe(kxe kxeVar, Context context) {
        this.d = kxeVar;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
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
    public final void t(rc9 rc9Var, int i) {
        BlendMode blendMode;
        m78 m78Var = (m78) rc9Var.a;
        kxe kxeVar = this.d;
        m78Var.setPattern((mbd) kxeVar.Z0.get(i));
        m78Var.getImageReceiver().r1 = new PorterDuffColorFilter(kxeVar.o1, kxeVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (kxeVar.b == 1) {
                int C0 = ave.C0(ave.Ae);
                long j = kxeVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (kxeVar.G1 instanceof g5g) {
                i2 = kxeVar.h1;
            }
            if (i2 != 0 && kxeVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = kxeVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            m78Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        je8 je8Var = new je8(this, (byte) 26);
        ?? wf0Var = new wf0(this.c);
        wf0Var.K = new RectF();
        int i3 = zhf.w0;
        wf0Var.N = i3;
        wf0Var.setRoundRadius(pm.M(6.0f));
        wf0Var.b0 = i2;
        wf0Var.a0 = je8Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(wf0Var, null);
        wf0Var.L = radialProgress2;
        radialProgress2.o(pm.M(30.0f), pm.M(30.0f), pm.M(70.0f), pm.M(70.0f));
        wf0Var.U = new Paint(3);
        wf0Var.W = ls3.q(i3).k();
        wf0Var.setOutlineProvider(new jk((byte) 6));
        wf0Var.setClipToOutline(true);
        return new rc9(wf0Var);
    }
}
