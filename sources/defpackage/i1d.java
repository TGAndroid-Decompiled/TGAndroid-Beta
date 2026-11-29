package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class i1d implements Runnable {
    public final byte a;
    public final p1d b;

    public i1d(p1d p1dVar, byte b) {
        this.a = b;
        this.b = p1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p1d p1dVar = this.b;
        switch (b) {
            case 0:
                l1d l1dVar = p1dVar.g0;
                mic micVar = p1dVar.a;
                if (micVar != null && micVar.c0()) {
                    l1dVar.c((int) (micVar.S() / 1000));
                    l1dVar.x = (int) (micVar.N() / 1000);
                    l1dVar.invalidate();
                    hm.d3(p1dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                l1d l1dVar2 = p1dVar.g0;
                ImageView imageView = p1dVar.e;
                TextureView textureView = p1dVar.d;
                p1dVar.a0 = false;
                Bitmap bitmap = p1dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    p1dVar.h = null;
                }
                p1dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = nd1.a(width, height);
                        p1dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = p1dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            p1dVar.h = null;
                        }
                        fd4.g(th, true);
                    }
                    if (p1dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p1dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                p1dVar.V = true;
                p1dVar.n();
                p1dVar.o();
                p1dVar.k();
                p1dVar.m();
                ViewGroup viewGroup = (ViewGroup) l1dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(l1dVar2);
                }
                m1d m1dVar = p1dVar.w;
                l1d l1dVar3 = p1dVar.g0;
                boolean z = p1dVar.V;
                int i = p1dVar.h0;
                int i2 = p1dVar.i0;
                p1dVar.c.getVideoRotation();
                TextureView f = m1dVar.f(l1dVar3, z, i, i2, p1dVar.J);
                p1dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                l1dVar2.d(false, false);
                return;
        }
    }
}
