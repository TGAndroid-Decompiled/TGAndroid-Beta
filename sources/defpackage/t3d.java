package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class t3d implements Runnable {
    public final byte a;
    public final a4d b;

    public t3d(a4d a4dVar, byte b) {
        this.a = b;
        this.b = a4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a4d a4dVar = this.b;
        switch (b) {
            case 0:
                w3d w3dVar = a4dVar.g0;
                rkc rkcVar = a4dVar.a;
                if (rkcVar != null && rkcVar.c0()) {
                    w3dVar.c((int) (rkcVar.S() / 1000));
                    w3dVar.x = (int) (rkcVar.N() / 1000);
                    w3dVar.invalidate();
                    gl.e3(a4dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                w3d w3dVar2 = a4dVar.g0;
                ImageView imageView = a4dVar.e;
                TextureView textureView = a4dVar.d;
                a4dVar.a0 = false;
                Bitmap bitmap = a4dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    a4dVar.h = null;
                }
                a4dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zc1.a(width, height);
                        a4dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = a4dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            a4dVar.h = null;
                        }
                        zd4.g(th, true);
                    }
                    if (a4dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(a4dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                a4dVar.V = true;
                a4dVar.n();
                a4dVar.o();
                a4dVar.k();
                a4dVar.m();
                ViewGroup viewGroup = (ViewGroup) w3dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(w3dVar2);
                }
                x3d x3dVar = a4dVar.w;
                w3d w3dVar3 = a4dVar.g0;
                boolean z = a4dVar.V;
                int i = a4dVar.h0;
                int i2 = a4dVar.i0;
                a4dVar.c.getVideoRotation();
                TextureView f = x3dVar.f(w3dVar3, z, i, i2, a4dVar.J);
                a4dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                w3dVar2.d(false, false);
                return;
        }
    }
}
