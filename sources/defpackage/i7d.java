package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class i7d implements Runnable {
    public final byte a;
    public final p7d b;

    public i7d(p7d p7dVar, byte b) {
        this.a = b;
        this.b = p7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p7d p7dVar = this.b;
        switch (b) {
            case 0:
                l7d l7dVar = p7dVar.g0;
                doc docVar = p7dVar.a;
                if (docVar != null && docVar.c0()) {
                    l7dVar.c((int) (docVar.S() / 1000));
                    l7dVar.x = (int) (docVar.N() / 1000);
                    l7dVar.invalidate();
                    bm.g3(p7dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                l7d l7dVar2 = p7dVar.g0;
                ImageView imageView = p7dVar.e;
                TextureView textureView = p7dVar.d;
                p7dVar.a0 = false;
                Bitmap bitmap = p7dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    p7dVar.h = null;
                }
                p7dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        p7dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = p7dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            p7dVar.h = null;
                        }
                        mf4.g(th, true);
                    }
                    if (p7dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p7dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                p7dVar.V = true;
                p7dVar.n();
                p7dVar.o();
                p7dVar.k();
                p7dVar.m();
                ViewGroup viewGroup = (ViewGroup) l7dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(l7dVar2);
                }
                m7d m7dVar = p7dVar.w;
                l7d l7dVar3 = p7dVar.g0;
                boolean z = p7dVar.V;
                int i = p7dVar.h0;
                int i2 = p7dVar.i0;
                p7dVar.c.getVideoRotation();
                TextureView f = m7dVar.f(l7dVar3, z, i, i2, p7dVar.J);
                p7dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                l7dVar2.d(false, false);
                return;
        }
    }
}
