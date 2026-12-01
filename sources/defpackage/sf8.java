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
import org.telegram.ui.z;
public final class sf8 implements o7, xi8 {
    public final PhotoViewer a;

    public sf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean B() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean B0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean C(boolean z, float f, w3a w3aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, w3aVar);
            return true;
        }
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(okcVar, z, f, photoViewer.u1, w3aVar);
        return true;
    }

    @Override
    public final boolean D() {
        return this.a.c4.rewinding;
    }

    @Override
    public final void E(Rect rect) {
        mh8 mh8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (photoViewer.a9 && (mh8Var = photoViewer.f0) != null && mh8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View L() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean M() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.k9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.J3 && !photoViewer2.X8 && (zVar = photoViewer2.h0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.B3 && photoViewer3.m4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void N(bj8 bj8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            okc okcVar = photoViewer.G2;
            if (okcVar != null) {
                okcVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(bj8Var);
            }
        } else if (photoViewer.C2 != null) {
            okc okcVar2 = photoViewer.G2;
            if (okcVar2 != null) {
                okcVar2.z0(null);
            }
            gl.C2(photoViewer.C2);
            okc okcVar3 = photoViewer.G2;
            if (okcVar3 != null) {
                okcVar3.z0(bj8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final void Q() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int R() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        pg8 pg8Var = photoViewer.z2;
        if (pg8Var != null && pg8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void S(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final boolean T() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && g() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final rk8 Y() {
        okc okcVar;
        if (!a() && (okcVar = this.a.G2) != null) {
            return okcVar.d;
        }
        return null;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s4 && photoViewer.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            okcVar.f0();
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void d(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            okcVar.o0(j);
        }
    }

    @Override
    public final void d0() {
        this.a.V8 = null;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.z().J0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.k9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.X8) {
                photoViewer4.X8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.E.getSystemService("window")).addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null && okcVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            return okcVar.U();
        }
        return 0L;
    }

    @Override
    public final void h2() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            gl.r(photoViewer.y2);
        }
    }

    @Override
    public final void j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            okcVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            return okcVar.S();
        }
        return 0L;
    }

    @Override
    public final void m0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.k9 != null) {
            PhotoViewer.k9.A(false, true);
        }
        zg8 zg8Var = photoViewer.g0;
        if (zg8Var != null && zg8Var.f != null) {
            if (a.x) {
                try {
                    zg8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
            }
            zg8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) zg8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(zg8Var.f);
            }
            zg8Var.addView(zg8Var.f, 0, uxe.e(-1, -1, 51));
            aj8 aj8Var = zg8Var.b.V8;
            if (aj8Var != null) {
                aj8Var.a(new mm0((byte) 20));
            }
        }
        PhotoViewer.k9 = PhotoViewer.l9;
        PhotoViewer.l9 = null;
        if (photoViewer.g0 == null) {
            photoViewer.L3 = true;
            Bitmap bitmap = photoViewer.C3;
            if (bitmap != null) {
                bitmap.recycle();
                photoViewer.C3 = null;
            }
            photoViewer.F3 = true;
        }
        photoViewer.J3 = false;
        if (photoViewer.E2) {
            view = photoViewer.D2;
        } else {
            view = photoViewer.C2;
        }
        if (photoViewer.g0 == null && view != null) {
            gl.C2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                ae4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                qa9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                lh8 lh8Var = photoViewer.F2;
                if (lh8Var != null) {
                    lh8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                gg8 gg8Var = new gg8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(gg8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(gg8Var);
                photoViewer.x3.setClipToOutline(true);
                lh8 lh8Var2 = photoViewer.F2;
                if (lh8Var2 != null) {
                    lh8Var2.setOutlineProvider(gg8Var);
                    photoViewer.F2.setClipToOutline(true);
                }
            }
        } else {
            photoViewer.l6 = 0.0f;
        }
        try {
            photoViewer.e = true;
            photoViewer.f = true;
            ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            Activity activity = photoViewer.E;
            if (activity instanceof LaunchActivity) {
                ((LaunchActivity) activity).a1.add(photoViewer.t1);
            }
            rh8 rh8Var = photoViewer.c5;
            if (rh8Var != null && !rh8Var.s) {
                rh8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (photoViewer.E2) {
            z74 z74Var = photoViewer.G2.d;
            if (z74Var != null) {
                z74Var.s1(null);
            }
            photoViewer.G2.y0(photoViewer.D2);
            photoViewer.D2.setVisibility(4);
            photoViewer.G3 = (byte) 2;
            photoViewer.F3 = false;
            photoViewer.f0.invalidate();
        }
        photoViewer.v3 = 4;
    }

    @Override
    public final int n0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        pg8 pg8Var = photoViewer.z2;
        if (pg8Var != null && pg8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final float o0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        okc okcVar = photoViewer.G2;
        if (okcVar != null && okcVar.U() > 0) {
            return Math.max(photoViewer.W8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.W8;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        boolean z = photoViewer.E2;
        okc okcVar = photoViewer.G2;
        if (z) {
            if (okcVar != null) {
                okcVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (okcVar != null) {
            okcVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            gl.C2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, uxe.e(-1, -1, 17));
            okc okcVar2 = photoViewer.G2;
            if (okcVar2 != null) {
                okcVar2.z0(photoViewer.C2);
                if (bitmap != null && !photoViewer.G2.c0() && photoViewer.x3 != null && photoViewer.z2 != null) {
                    Bitmap bitmap2 = photoViewer.C3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.C3 = bitmap;
                    photoViewer.Y8 = true;
                    photoViewer.x3.setScaleX(1.0f);
                    photoViewer.x3.setScaleY(1.0f);
                    photoViewer.x3.setTranslationX(photoViewer.z2.getX());
                    photoViewer.x3.setTranslationY(photoViewer.z2.getY());
                    photoViewer.x3.setImageBitmap(bitmap);
                    photoViewer.x3.setVisibility(0);
                }
            }
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void g0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }
}
