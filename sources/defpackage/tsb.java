package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class tsb extends ye8 {
    public final rp6 a;
    public final usb b;

    public tsb(usb usbVar, rp6 rp6Var) {
        this.b = usbVar;
        this.a = rp6Var;
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        ftb ftbVar = this.b.a;
        rp6 rp6Var = this.a;
        if (rp6Var.h != null) {
            File A = tc4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point c1 = gl.c1();
            Bitmap G = ho5.G(rp6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(rp6Var.h);
            ftbVar.D1 = new vyc(file2, file2, "");
            ftbVar.E1 = G;
            ftbVar.d2 = 0;
            ftbVar.z0.requestLayout();
            ftbVar.f1(false);
            ftbVar.y1 = null;
            ftbVar.m1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
