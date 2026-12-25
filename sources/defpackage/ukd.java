package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class ukd implements Runnable {
    public final byte a;
    public final bld b;

    public ukd(bld bldVar, byte b) {
        this.a = b;
        this.b = bldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bld bldVar = this.b;
        switch (b) {
            case 0:
                xkd xkdVar = bldVar.j0;
                a1d a1dVar = bldVar.a;
                if (a1dVar != null && a1dVar.c0()) {
                    xkdVar.c((int) (a1dVar.S() / 1000));
                    xkdVar.x = (int) (a1dVar.J() / 1000);
                    xkdVar.invalidate();
                    cn.h3(bldVar.m0, 1000L);
                    return;
                }
                return;
            default:
                xkd xkdVar2 = bldVar.j0;
                ImageView imageView = bldVar.e;
                TextureView textureView = bldVar.d;
                bldVar.d0 = false;
                Bitmap bitmap = bldVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    bldVar.h = null;
                }
                bldVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = of1.a(width, height);
                        bldVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = bldVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            bldVar.h = null;
                        }
                        rk4.g(th, true);
                    }
                    if (bldVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(bldVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                bldVar.b0 = true;
                bldVar.n();
                bldVar.o();
                bldVar.k();
                bldVar.m();
                ViewGroup viewGroup = (ViewGroup) xkdVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(xkdVar2);
                }
                ykd ykdVar = bldVar.w;
                xkd xkdVar3 = bldVar.j0;
                boolean z = bldVar.b0;
                int i = bldVar.k0;
                int i2 = bldVar.l0;
                bldVar.c.getVideoRotation();
                TextureView f = ykdVar.f(xkdVar3, z, i, i2, bldVar.M);
                bldVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                xkdVar2.d(false, false);
                return;
        }
    }
}
