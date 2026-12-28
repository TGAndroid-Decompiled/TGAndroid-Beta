package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;
public final class qj8 implements o7, um8 {
    public final PhotoViewer a;

    public qj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void B(Rect rect) {
        jl8 jl8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (photoViewer.e9 && (jl8Var = photoViewer.i0) != null && jl8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.i0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final View G() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean H() {
        w wVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.M3 && !photoViewer2.b9 && (wVar = photoViewer2.k0) != null && wVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.E3 && photoViewer3.p4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void I(ym8 ym8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            ccf ccfVar = photoViewer.J2;
            if (ccfVar != null) {
                ccfVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(ym8Var);
            }
        } else if (photoViewer.F2 != null) {
            ccf ccfVar2 = photoViewer.J2;
            if (ccfVar2 != null) {
                ccfVar2.z0(null);
            }
            nm.F2(photoViewer.F2);
            ccf ccfVar3 = photoViewer.J2;
            if (ccfVar3 != null) {
                ccfVar3.z0(ym8Var);
            }
        }
        try {
            w wVar = photoViewer.k0;
            if (wVar != null && wVar.getParent() != null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final void K() {
        this.a.f4.cancelRewind();
    }

    @Override
    public final int L() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        nk8 nk8Var = photoViewer.C2;
        if (nk8Var != null && nk8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.Y;
    }

    @Override
    public final void N(float f) {
        this.a.f4.setX(f);
    }

    @Override
    public final void O() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            nm.r(photoViewer.B2);
        }
    }

    @Override
    public final boolean P() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v2 && g() && !photoViewer.v4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final po8 S() {
        ccf ccfVar;
        if (!a() && (ccfVar = this.a.J2) != null) {
            return ccfVar.d;
        }
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.o9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.b9) {
                photoViewer4.b9 = false;
                try {
                    w wVar = photoViewer4.k0;
                    if (wVar != null && wVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.H.getSystemService("window")).addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override
    public final void Y() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.M3) {
            return;
        }
        if (PhotoViewer.o9 != null) {
            PhotoViewer.o9.A(false, true);
        }
        xk8 xk8Var = photoViewer.j0;
        if (xk8Var != null && xk8Var.f != null) {
            if (a.x) {
                try {
                    xk8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            xk8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) xk8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(xk8Var.f);
            }
            xk8Var.addView(xk8Var.f, 0, nqh.e(-1, -1, 51));
            xm8 xm8Var = xk8Var.b.Z8;
            if (xm8Var != null) {
                xm8Var.a(new ao0((byte) 19));
            }
        }
        PhotoViewer.o9 = PhotoViewer.p9;
        PhotoViewer.p9 = null;
        if (photoViewer.j0 == null) {
            photoViewer.O3 = true;
            Bitmap bitmap = photoViewer.F3;
            if (bitmap != null) {
                bitmap.recycle();
                photoViewer.F3 = null;
            }
            photoViewer.I3 = true;
        }
        photoViewer.M3 = false;
        if (photoViewer.H2) {
            view = photoViewer.G2;
        } else {
            view = photoViewer.F2;
        }
        if (photoViewer.j0 == null && view != null) {
            nm.F2(view);
            view.setVisibility(4);
            photoViewer.C2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.H.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                tg4.g(th2, true);
            }
        }
        if (photoViewer.j0 == null) {
            if (view != null) {
                photoViewer.E3 = true;
                ie9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                il8 il8Var = photoViewer.I2;
                if (il8Var != null) {
                    il8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                ek8 ek8Var = new ek8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ek8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(ek8Var);
                photoViewer.A3.setClipToOutline(true);
                il8 il8Var2 = photoViewer.I2;
                if (il8Var2 != null) {
                    il8Var2.setOutlineProvider(ek8Var);
                    photoViewer.I2.setClipToOutline(true);
                }
            }
        } else {
            photoViewer.o6 = 0.0f;
        }
        try {
            photoViewer.e = true;
            photoViewer.f = true;
            ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            Activity activity = photoViewer.H;
            if (activity instanceof LaunchActivity) {
                ((LaunchActivity) activity).d1.add(photoViewer.w1);
            }
            ol8 ol8Var = photoViewer.f5;
            if (ol8Var != null && !ol8Var.s) {
                ol8Var.a.t0(false, false);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (photoViewer.H2) {
            ea4 ea4Var = photoViewer.J2.d;
            if (ea4Var != null) {
                ea4Var.v1(null);
            }
            photoViewer.J2.y0(photoViewer.G2);
            photoViewer.G2.setVisibility(4);
            photoViewer.J3 = (byte) 2;
            photoViewer.I3 = false;
            photoViewer.i0.invalidate();
        }
        photoViewer.y3 = 4;
    }

    @Override
    public final int Z() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        nk8 nk8Var = photoViewer.C2;
        if (nk8Var != null && nk8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.Z;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v4 && photoViewer.j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.d();
            return;
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            ccfVar.f0();
        }
    }

    @Override
    public final float b0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null && ccfVar.U() > 0) {
            return Math.max(photoViewer.a9, ((float) photoViewer.J2.J()) / ((float) photoViewer.J2.U()));
        }
        return photoViewer.a9;
    }

    @Override
    public final void d(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.h(j);
            return;
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            ccfVar.o0(j);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null && ccfVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            return ccfVar.U();
        }
        return 0L;
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            ccfVar.g0();
        }
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        return 0L;
    }

    @Override
    public final boolean k0() {
        if (a() && !this.a.j0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void m() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            w wVar = photoViewer.k0;
            if (wVar != null && wVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        boolean z = photoViewer.H2;
        ccf ccfVar = photoViewer.J2;
        if (z) {
            if (ccfVar != null) {
                ccfVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (ccfVar != null) {
            ccfVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView != null && photoViewer.C2 != null) {
            nm.F2(textureView);
            photoViewer.C2.addView(photoViewer.F2, 0, nqh.e(-1, -1, 17));
            ccf ccfVar2 = photoViewer.J2;
            if (ccfVar2 != null) {
                ccfVar2.z0(photoViewer.F2);
                if (bitmap != null && !photoViewer.J2.c0() && photoViewer.A3 != null && photoViewer.C2 != null) {
                    Bitmap bitmap2 = photoViewer.F3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.F3 = bitmap;
                    photoViewer.c9 = true;
                    photoViewer.A3.setScaleX(1.0f);
                    photoViewer.A3.setScaleY(1.0f);
                    photoViewer.A3.setTranslationX(photoViewer.C2.getX());
                    photoViewer.A3.setTranslationY(photoViewer.C2.getY());
                    photoViewer.A3.setImageBitmap(bitmap);
                    photoViewer.A3.setVisibility(0);
                }
            }
        }
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean u() {
        if (a()) {
            xk8 xk8Var = this.a.j0;
            if (xk8Var.y && "inapp".equals((String) gj7.w1(xk8Var.a).r4.Y0.g)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, j7aVar);
            return true;
        }
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(ccfVar, z, f, photoViewer.x1, j7aVar);
        return true;
    }

    @Override
    public final boolean z() {
        return this.a.f4.rewinding;
    }

    @Override
    public final void D(View view) {
    }

    @Override
    public final void F(View view) {
    }

    @Override
    public final void X(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(int i) {
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
    }
}
