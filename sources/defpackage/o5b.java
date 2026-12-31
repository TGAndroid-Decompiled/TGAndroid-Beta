package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class o5b extends ImageReceiver {
    public final byte Q1 = 0;
    public final Object R1;
    public final Object S1;

    public o5b(p5b p5bVar, wue wueVar) {
        super(null);
        this.S1 = p5bVar;
        this.R1 = wueVar;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        byte b = this.Q1;
        Object obj = this.S1;
        Object obj2 = this.R1;
        switch (b) {
            case 0:
                wue wueVar = (wue) obj2;
                p5b p5bVar = (p5b) obj;
                ImageView imageView = p5bVar.N;
                if ((drawable instanceof BitmapDrawable) && p5bVar.O == 0) {
                    int K0 = pm.K0(((BitmapDrawable) drawable).getBitmap());
                    p5bVar.O = K0;
                    if (K0 != -1 && K0 != 0) {
                        imageView.setBackground(ave.Z(pm.M(12.0f), p5bVar.O));
                    } else {
                        int i3 = ave.k5;
                        p5bVar.O = ave.u0(i3, wueVar);
                        bwe.B(imageView, ave.Z(pm.M(12.0f), p5bVar.O), bwe.M(i3), wueVar);
                    }
                    invalidate();
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    pm.r(runnable);
                    ((q8b) ((uw0) obj).d).run();
                }
                pm.h3(new jva(this, (byte) 23));
                return f0;
        }
    }

    public o5b(Runnable[] runnableArr, uw0 uw0Var) {
        super(null);
        this.R1 = runnableArr;
        this.S1 = uw0Var;
    }
}
