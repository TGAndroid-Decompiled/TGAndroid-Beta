package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class i5f implements Runnable {
    public final byte a;
    public final p5f b;

    public i5f(p5f p5fVar, byte b) {
        this.a = b;
        this.b = p5fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p5f p5fVar = this.b;
        switch (b) {
            case 0:
                l5f l5fVar = p5fVar.j0;
                rle rleVar = p5fVar.a;
                if (rleVar != null && rleVar.c0()) {
                    l5fVar.c((int) (rleVar.S() / 1000));
                    l5fVar.x = (int) (rleVar.J() / 1000);
                    l5fVar.invalidate();
                    an.i3(p5fVar.m0, 1000L);
                    return;
                }
                return;
            default:
                l5f l5fVar2 = p5fVar.j0;
                ImageView imageView = p5fVar.e;
                TextureView textureView = p5fVar.d;
                p5fVar.d0 = false;
                Bitmap bitmap = p5fVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    p5fVar.h = null;
                }
                p5fVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = y33.a(width, height);
                        p5fVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = p5fVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            p5fVar.h = null;
                        }
                        mk4.g(th, true);
                    }
                    if (p5fVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p5fVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                p5fVar.b0 = true;
                p5fVar.n();
                p5fVar.o();
                p5fVar.k();
                p5fVar.m();
                ViewGroup viewGroup = (ViewGroup) l5fVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(l5fVar2);
                }
                m5f m5fVar = p5fVar.w;
                l5f l5fVar3 = p5fVar.j0;
                boolean z = p5fVar.b0;
                int i = p5fVar.k0;
                int i2 = p5fVar.l0;
                p5fVar.c.getVideoRotation();
                TextureView f = m5fVar.f(l5fVar3, z, i, i2, p5fVar.M);
                p5fVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                l5fVar2.d(false, false);
                return;
        }
    }
}
