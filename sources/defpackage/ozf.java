package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class ozf implements Runnable {
    public final byte a;
    public final vzf b;

    public ozf(vzf vzfVar, byte b) {
        this.a = b;
        this.b = vzfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vzf vzfVar = this.b;
        switch (b) {
            case 0:
                rzf rzfVar = vzfVar.j0;
                yff yffVar = vzfVar.a;
                if (yffVar != null && yffVar.c0()) {
                    rzfVar.c((int) (yffVar.S() / 1000));
                    rzfVar.x = (int) (yffVar.J() / 1000);
                    rzfVar.invalidate();
                    nm.i3(vzfVar.m0, 1000L);
                    return;
                }
                return;
            default:
                rzf rzfVar2 = vzfVar.j0;
                ImageView imageView = vzfVar.e;
                TextureView textureView = vzfVar.d;
                vzfVar.d0 = false;
                Bitmap bitmap = vzfVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    vzfVar.h = null;
                }
                vzfVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = e13.a(width, height);
                        vzfVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = vzfVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            vzfVar.h = null;
                        }
                        ug4.g(th, true);
                    }
                    if (vzfVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(vzfVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                vzfVar.b0 = true;
                vzfVar.n();
                vzfVar.o();
                vzfVar.k();
                vzfVar.m();
                ViewGroup viewGroup = (ViewGroup) rzfVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(rzfVar2);
                }
                szf szfVar = vzfVar.w;
                rzf rzfVar3 = vzfVar.j0;
                boolean z = vzfVar.b0;
                int i = vzfVar.k0;
                int i2 = vzfVar.l0;
                vzfVar.c.getVideoRotation();
                TextureView f = szfVar.f(rzfVar3, z, i, i2, vzfVar.M);
                vzfVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                rzfVar2.d(false, false);
                return;
        }
    }
}
