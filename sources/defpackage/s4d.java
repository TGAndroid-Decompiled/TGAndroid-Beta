package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class s4d implements Runnable {
    public final byte a;
    public final z4d b;

    public s4d(z4d z4dVar, byte b) {
        this.a = b;
        this.b = z4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z4d z4dVar = this.b;
        switch (b) {
            case 0:
                v4d v4dVar = z4dVar.g0;
                mlc mlcVar = z4dVar.a;
                if (mlcVar != null && mlcVar.c0()) {
                    v4dVar.c((int) (mlcVar.S() / 1000));
                    v4dVar.x = (int) (mlcVar.N() / 1000);
                    v4dVar.invalidate();
                    ol.e3(z4dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                v4d v4dVar2 = z4dVar.g0;
                ImageView imageView = z4dVar.e;
                TextureView textureView = z4dVar.d;
                z4dVar.a0 = false;
                Bitmap bitmap = z4dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    z4dVar.h = null;
                }
                z4dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = ld1.a(width, height);
                        z4dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = z4dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            z4dVar.h = null;
                        }
                        ve4.g(th, true);
                    }
                    if (z4dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(z4dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                z4dVar.V = true;
                z4dVar.n();
                z4dVar.o();
                z4dVar.k();
                z4dVar.m();
                ViewGroup viewGroup = (ViewGroup) v4dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(v4dVar2);
                }
                w4d w4dVar = z4dVar.w;
                v4d v4dVar3 = z4dVar.g0;
                boolean z = z4dVar.V;
                int i = z4dVar.h0;
                int i2 = z4dVar.i0;
                z4dVar.c.getVideoRotation();
                TextureView f = w4dVar.f(v4dVar3, z, i, i2, z4dVar.J);
                z4dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                v4dVar2.d(false, false);
                return;
        }
    }
}
