package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class svf implements Runnable {
    public final byte a;
    public final awf b;

    public svf(awf awfVar, byte b) {
        this.a = b;
        this.b = awfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        awf awfVar = this.b;
        switch (b) {
            case 0:
                wvf wvfVar = awfVar.j0;
                ccf ccfVar = awfVar.a;
                if (ccfVar != null && ccfVar.c0()) {
                    wvfVar.c((int) (ccfVar.S() / 1000));
                    wvfVar.x = (int) (ccfVar.J() / 1000);
                    wvfVar.invalidate();
                    nm.i3(awfVar.m0, 1000L);
                    return;
                }
                return;
            default:
                wvf wvfVar2 = awfVar.j0;
                ImageView imageView = awfVar.e;
                TextureView textureView = awfVar.d;
                awfVar.d0 = false;
                Bitmap bitmap = awfVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    awfVar.h = null;
                }
                awfVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = d13.a(width, height);
                        awfVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = awfVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            awfVar.h = null;
                        }
                        tg4.g(th, true);
                    }
                    if (awfVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(awfVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                awfVar.b0 = true;
                awfVar.n();
                awfVar.o();
                awfVar.k();
                awfVar.m();
                ViewGroup viewGroup = (ViewGroup) wvfVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(wvfVar2);
                }
                xvf xvfVar = awfVar.w;
                wvf wvfVar3 = awfVar.j0;
                boolean z = awfVar.b0;
                int i = awfVar.k0;
                int i2 = awfVar.l0;
                awfVar.c.getVideoRotation();
                TextureView f = xvfVar.f(wvfVar3, z, i, i2, awfVar.M);
                awfVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                wvfVar2.d(false, false);
                return;
        }
    }
}
