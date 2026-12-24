package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class dmd implements Runnable {
    public final byte a;
    public final kmd b;

    public dmd(kmd kmdVar, byte b) {
        this.a = b;
        this.b = kmdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kmd kmdVar = this.b;
        switch (b) {
            case 0:
                gmd gmdVar = kmdVar.j0;
                m2d m2dVar = kmdVar.a;
                if (m2dVar != null && m2dVar.c0()) {
                    gmdVar.c((int) (m2dVar.S() / 1000));
                    gmdVar.x = (int) (m2dVar.J() / 1000);
                    gmdVar.invalidate();
                    cn.h3(kmdVar.m0, 1000L);
                    return;
                }
                return;
            default:
                gmd gmdVar2 = kmdVar.j0;
                ImageView imageView = kmdVar.e;
                TextureView textureView = kmdVar.d;
                kmdVar.d0 = false;
                Bitmap bitmap = kmdVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    kmdVar.h = null;
                }
                kmdVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = qf1.a(width, height);
                        kmdVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = kmdVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            kmdVar.h = null;
                        }
                        tk4.g(th, true);
                    }
                    if (kmdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(kmdVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                kmdVar.b0 = true;
                kmdVar.n();
                kmdVar.o();
                kmdVar.k();
                kmdVar.m();
                ViewGroup viewGroup = (ViewGroup) gmdVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(gmdVar2);
                }
                hmd hmdVar = kmdVar.w;
                gmd gmdVar3 = kmdVar.j0;
                boolean z = kmdVar.b0;
                int i = kmdVar.k0;
                int i2 = kmdVar.l0;
                kmdVar.c.getVideoRotation();
                TextureView f = hmdVar.f(gmdVar3, z, i, i2, kmdVar.M);
                kmdVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                gmdVar2.d(false, false);
                return;
        }
    }
}
