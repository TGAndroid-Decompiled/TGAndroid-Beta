package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class g7g implements Runnable {
    public final byte a;
    public final n7g b;

    public g7g(n7g n7gVar, byte b) {
        this.a = b;
        this.b = n7gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n7g n7gVar = this.b;
        switch (b) {
            case 0:
                j7g j7gVar = n7gVar.j0;
                bof bofVar = n7gVar.a;
                if (bofVar != null && bofVar.c0()) {
                    j7gVar.c((int) (bofVar.S() / 1000));
                    j7gVar.x = (int) (bofVar.J() / 1000);
                    j7gVar.invalidate();
                    pm.i3(n7gVar.m0, 1000L);
                    return;
                }
                return;
            default:
                j7g j7gVar2 = n7gVar.j0;
                ImageView imageView = n7gVar.e;
                TextureView textureView = n7gVar.d;
                n7gVar.d0 = false;
                Bitmap bitmap = n7gVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    n7gVar.h = null;
                }
                n7gVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = pz2.a(width, height);
                        n7gVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = n7gVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            n7gVar.h = null;
                        }
                        qe4.g(th, true);
                    }
                    if (n7gVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(n7gVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                n7gVar.b0 = true;
                n7gVar.n();
                n7gVar.o();
                n7gVar.k();
                n7gVar.m();
                ViewGroup viewGroup = (ViewGroup) j7gVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(j7gVar2);
                }
                k7g k7gVar = n7gVar.w;
                j7g j7gVar3 = n7gVar.j0;
                boolean z = n7gVar.b0;
                int i = n7gVar.k0;
                int i2 = n7gVar.l0;
                n7gVar.c.getVideoRotation();
                TextureView f = k7gVar.f(j7gVar3, z, i, i2, n7gVar.M);
                n7gVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                j7gVar2.d(false, false);
                return;
        }
    }
}
