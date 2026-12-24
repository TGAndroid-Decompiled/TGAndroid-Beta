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
public final class fbc extends to9 {
    public final Context c;
    public final hbc d;

    public fbc(hbc hbcVar, Context context) {
        this.d = hbcVar;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
    public final void t(vp9 vp9Var, int i) {
        BlendMode blendMode;
        ni8 ni8Var = (ni8) vp9Var.a;
        hbc hbcVar = this.d;
        ni8Var.setPattern((TLRPC.TL_wallPaper) hbcVar.Z0.get(i));
        ni8Var.getImageReceiver().r1 = new PorterDuffColorFilter(hbcVar.o1, hbcVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (hbcVar.b == 1) {
                int C0 = l8c.C0(l8c.Ae);
                long j = hbcVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (hbcVar.G1 instanceof zjd) {
                i2 = hbcVar.h1;
            }
            if (i2 != 0 && hbcVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = hbcVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            ni8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        ebc ebcVar = new ebc(this);
        ?? yg0Var = new yg0(this.c);
        yg0Var.K = new RectF();
        int i3 = hwc.w0;
        yg0Var.N = i3;
        yg0Var.setRoundRadius(cn.M(6.0f));
        yg0Var.b0 = i2;
        yg0Var.a0 = ebcVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(yg0Var, null);
        yg0Var.L = radialProgress2;
        radialProgress2.o(cn.M(30.0f), cn.M(30.0f), cn.M(70.0f), cn.M(70.0f));
        yg0Var.U = new Paint(3);
        yg0Var.W = ix3.q(i3).k();
        yg0Var.setOutlineProvider(new tk((byte) 5));
        yg0Var.setClipToOutline(true);
        return new vp9(yg0Var);
    }
}
