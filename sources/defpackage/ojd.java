package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class ojd implements Runnable {
    public final byte a;
    public final vjd b;

    public ojd(vjd vjdVar, byte b) {
        this.a = b;
        this.b = vjdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vjd vjdVar = this.b;
        switch (b) {
            case 0:
                rjd rjdVar = vjdVar.j0;
                b0d b0dVar = vjdVar.a;
                if (b0dVar != null && b0dVar.c0()) {
                    rjdVar.c((int) (b0dVar.S() / 1000));
                    rjdVar.x = (int) (b0dVar.J() / 1000);
                    rjdVar.invalidate();
                    cm.g3(vjdVar.m0, 1000L);
                    return;
                }
                return;
            default:
                rjd rjdVar2 = vjdVar.j0;
                ImageView imageView = vjdVar.e;
                TextureView textureView = vjdVar.d;
                vjdVar.d0 = false;
                Bitmap bitmap = vjdVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    vjdVar.h = null;
                }
                vjdVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = qe1.a(width, height);
                        vjdVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = vjdVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            vjdVar.h = null;
                        }
                        pj4.g(th, true);
                    }
                    if (vjdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(vjdVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                vjdVar.b0 = true;
                vjdVar.n();
                vjdVar.o();
                vjdVar.k();
                vjdVar.m();
                ViewGroup viewGroup = (ViewGroup) rjdVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(rjdVar2);
                }
                sjd sjdVar = vjdVar.w;
                rjd rjdVar3 = vjdVar.j0;
                boolean z = vjdVar.b0;
                int i = vjdVar.k0;
                int i2 = vjdVar.l0;
                vjdVar.c.getVideoRotation();
                TextureView f = sjdVar.f(rjdVar3, z, i, i2, vjdVar.M);
                vjdVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                rjdVar2.d(false, false);
                return;
        }
    }
}
