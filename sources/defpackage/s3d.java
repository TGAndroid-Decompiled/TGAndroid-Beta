package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class s3d implements Runnable {
    public final byte a;
    public final z3d b;

    public s3d(z3d z3dVar, byte b) {
        this.a = b;
        this.b = z3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z3d z3dVar = this.b;
        switch (b) {
            case 0:
                v3d v3dVar = z3dVar.g0;
                okc okcVar = z3dVar.a;
                if (okcVar != null && okcVar.c0()) {
                    v3dVar.c((int) (okcVar.S() / 1000));
                    v3dVar.x = (int) (okcVar.N() / 1000);
                    v3dVar.invalidate();
                    gl.e3(z3dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                v3d v3dVar2 = z3dVar.g0;
                ImageView imageView = z3dVar.e;
                TextureView textureView = z3dVar.d;
                z3dVar.a0 = false;
                Bitmap bitmap = z3dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    z3dVar.h = null;
                }
                z3dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zc1.a(width, height);
                        z3dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = z3dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            z3dVar.h = null;
                        }
                        ae4.g(th, true);
                    }
                    if (z3dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(z3dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                z3dVar.V = true;
                z3dVar.n();
                z3dVar.o();
                z3dVar.k();
                z3dVar.m();
                ViewGroup viewGroup = (ViewGroup) v3dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(v3dVar2);
                }
                w3d w3dVar = z3dVar.w;
                v3d v3dVar3 = z3dVar.g0;
                boolean z = z3dVar.V;
                int i = z3dVar.h0;
                int i2 = z3dVar.i0;
                z3dVar.c.getVideoRotation();
                TextureView f = w3dVar.f(v3dVar3, z, i, i2, z3dVar.J);
                z3dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                v3dVar2.d(false, false);
                return;
        }
    }
}
