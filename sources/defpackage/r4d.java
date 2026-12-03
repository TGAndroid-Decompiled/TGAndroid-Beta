package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class r4d implements Runnable {
    public final byte a;
    public final y4d b;

    public r4d(y4d y4dVar, byte b) {
        this.a = b;
        this.b = y4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y4d y4dVar = this.b;
        switch (b) {
            case 0:
                u4d u4dVar = y4dVar.g0;
                llc llcVar = y4dVar.a;
                if (llcVar != null && llcVar.c0()) {
                    u4dVar.c((int) (llcVar.S() / 1000));
                    u4dVar.x = (int) (llcVar.N() / 1000);
                    u4dVar.invalidate();
                    ol.e3(y4dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                u4d u4dVar2 = y4dVar.g0;
                ImageView imageView = y4dVar.e;
                TextureView textureView = y4dVar.d;
                y4dVar.a0 = false;
                Bitmap bitmap = y4dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    y4dVar.h = null;
                }
                y4dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = ld1.a(width, height);
                        y4dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = y4dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            y4dVar.h = null;
                        }
                        ue4.g(th, true);
                    }
                    if (y4dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(y4dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                y4dVar.V = true;
                y4dVar.n();
                y4dVar.o();
                y4dVar.k();
                y4dVar.m();
                ViewGroup viewGroup = (ViewGroup) u4dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(u4dVar2);
                }
                v4d v4dVar = y4dVar.w;
                u4d u4dVar3 = y4dVar.g0;
                boolean z = y4dVar.V;
                int i = y4dVar.h0;
                int i2 = y4dVar.i0;
                y4dVar.c.getVideoRotation();
                TextureView f = v4dVar.f(u4dVar3, z, i, i2, y4dVar.J);
                y4dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                u4dVar2.d(false, false);
                return;
        }
    }
}
