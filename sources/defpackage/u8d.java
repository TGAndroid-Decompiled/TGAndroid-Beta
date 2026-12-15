package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class u8d implements Runnable {
    public final byte a;
    public final b9d b;

    public u8d(b9d b9dVar, byte b) {
        this.a = b;
        this.b = b9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b9d b9dVar = this.b;
        switch (b) {
            case 0:
                x8d x8dVar = b9dVar.g0;
                mpc mpcVar = b9dVar.a;
                if (mpcVar != null && mpcVar.c0()) {
                    x8dVar.c((int) (mpcVar.S() / 1000));
                    x8dVar.x = (int) (mpcVar.N() / 1000);
                    x8dVar.invalidate();
                    bm.g3(b9dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                x8d x8dVar2 = b9dVar.g0;
                ImageView imageView = b9dVar.e;
                TextureView textureView = b9dVar.d;
                b9dVar.a0 = false;
                Bitmap bitmap = b9dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    b9dVar.h = null;
                }
                b9dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        b9dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = b9dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            b9dVar.h = null;
                        }
                        zf4.g(th, true);
                    }
                    if (b9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(b9dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                b9dVar.V = true;
                b9dVar.n();
                b9dVar.o();
                b9dVar.k();
                b9dVar.m();
                ViewGroup viewGroup = (ViewGroup) x8dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(x8dVar2);
                }
                y8d y8dVar = b9dVar.w;
                x8d x8dVar3 = b9dVar.g0;
                boolean z = b9dVar.V;
                int i = b9dVar.h0;
                int i2 = b9dVar.i0;
                b9dVar.c.getVideoRotation();
                TextureView f = y8dVar.f(x8dVar3, z, i, i2, b9dVar.J);
                b9dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                x8dVar2.d(false, false);
                return;
        }
    }
}
