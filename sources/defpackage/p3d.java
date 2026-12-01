package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class p3d implements Runnable {
    public final byte a;
    public final w3d b;

    public p3d(w3d w3dVar, byte b) {
        this.a = b;
        this.b = w3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w3d w3dVar = this.b;
        switch (b) {
            case 0:
                s3d s3dVar = w3dVar.g0;
                lkc lkcVar = w3dVar.a;
                if (lkcVar != null && lkcVar.c0()) {
                    s3dVar.c((int) (lkcVar.S() / 1000));
                    s3dVar.x = (int) (lkcVar.N() / 1000);
                    s3dVar.invalidate();
                    gl.e3(w3dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                s3d s3dVar2 = w3dVar.g0;
                ImageView imageView = w3dVar.e;
                TextureView textureView = w3dVar.d;
                w3dVar.a0 = false;
                Bitmap bitmap = w3dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    w3dVar.h = null;
                }
                w3dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zc1.a(width, height);
                        w3dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = w3dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            w3dVar.h = null;
                        }
                        zd4.g(th, true);
                    }
                    if (w3dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(w3dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                w3dVar.V = true;
                w3dVar.n();
                w3dVar.o();
                w3dVar.k();
                w3dVar.m();
                ViewGroup viewGroup = (ViewGroup) s3dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(s3dVar2);
                }
                t3d t3dVar = w3dVar.w;
                s3d s3dVar3 = w3dVar.g0;
                boolean z = w3dVar.V;
                int i = w3dVar.h0;
                int i2 = w3dVar.i0;
                w3dVar.c.getVideoRotation();
                TextureView f = t3dVar.f(s3dVar3, z, i, i2, w3dVar.J);
                w3dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                s3dVar2.d(false, false);
                return;
        }
    }
}
