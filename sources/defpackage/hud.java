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
public final class hud extends no9 {
    public final Context c;
    public final jud d;

    public hud(jud judVar, Context context) {
        this.d = judVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(pp9 pp9Var, int i) {
        BlendMode blendMode;
        ii8 ii8Var = (ii8) pp9Var.a;
        jud judVar = this.d;
        ii8Var.setPattern((TLRPC.TL_wallPaper) judVar.Z0.get(i));
        ii8Var.getImageReceiver().r1 = new PorterDuffColorFilter(judVar.o1, judVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (judVar.b == 1) {
                int C0 = ord.C0(ord.Ae);
                long j = judVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (judVar.G1 instanceof g3f) {
                i2 = judVar.h1;
            }
            if (i2 != 0 && judVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = judVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            ii8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        gud gudVar = new gud(this);
        ?? vg0Var = new vg0(this.c);
        vg0Var.K = new RectF();
        int i3 = mfe.w0;
        vg0Var.N = i3;
        vg0Var.setRoundRadius(an.M(6.0f));
        vg0Var.b0 = i2;
        vg0Var.a0 = gudVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(vg0Var, null);
        vg0Var.L = radialProgress2;
        radialProgress2.o(an.M(30.0f), an.M(30.0f), an.M(70.0f), an.M(70.0f));
        vg0Var.U = new Paint(3);
        vg0Var.W = cx3.q(i3).k();
        vg0Var.setOutlineProvider(new sk((byte) 5));
        vg0Var.setClipToOutline(true);
        return new pp9(vg0Var);
    }
}
