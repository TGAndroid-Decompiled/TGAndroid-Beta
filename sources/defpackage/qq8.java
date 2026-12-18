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
public final class qq8 implements q7, wt8 {
    public final PhotoViewer a;

    public qq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean A() {
        return this.a.f4.rewinding;
    }

    @Override
    public final void C(Rect rect) {
        ls8 ls8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (photoViewer.e9 && (ls8Var = photoViewer.i0) != null && ls8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.i0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final View L() {
        if (b()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean M() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.M3 && !photoViewer2.b9 && (zVar = photoViewer2.k0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.E3 && photoViewer3.p4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void P(au8 au8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            b0d b0dVar = photoViewer.J2;
            if (b0dVar != null) {
                b0dVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(au8Var);
            }
        } else if (photoViewer.F2 != null) {
            b0d b0dVar2 = photoViewer.J2;
            if (b0dVar2 != null) {
                b0dVar2.z0(null);
            }
            cm.E2(photoViewer.F2);
            b0d b0dVar3 = photoViewer.J2;
            if (b0dVar3 != null) {
                b0dVar3.z0(au8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final int Q() {
        return 0;
    }

    @Override
    public final void T() {
        this.a.f4.cancelRewind();
    }

    @Override
    public final void U() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            cm.r(photoViewer.B2);
        }
    }

    @Override
    public final int V() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedWidth();
        }
        nr8 nr8Var = photoViewer.C2;
        if (nr8Var != null && nr8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.Y;
    }

    @Override
    public final void W(float f) {
        this.a.f4.setX(f);
    }

    @Override
    public final boolean X() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v2 && g() && !photoViewer.v4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final rv8 Z() {
        b0d b0dVar;
        if (!b() && (b0dVar = this.a.J2) != null) {
            return b0dVar.d;
        }
        return null;
    }

    @Override
    public final void a() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.e();
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.f0();
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final boolean b() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v4 && photoViewer.j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(long j) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.i(j);
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.o0(j);
        }
    }

    @Override
    public final void e0() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.K();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.o9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.b9) {
                photoViewer4.b9 = false;
                try {
                    z zVar = photoViewer4.k0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.H.getSystemService("window")).addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override
    public final boolean g() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.K;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null && b0dVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getVideoDuration();
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            return b0dVar.U();
        }
        return 0L;
    }

    @Override
    public final void h0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.M3) {
            return;
        }
        if (PhotoViewer.o9 != null) {
            PhotoViewer.o9.A(false, true);
        }
        yr8 yr8Var = photoViewer.j0;
        if (yr8Var != null && yr8Var.f != null) {
            if (a.x) {
                try {
                    yr8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            yr8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) yr8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(yr8Var.f);
            }
            yr8Var.addView(yr8Var.f, 0, zdf.e(-1, -1, 51));
            zt8 zt8Var = yr8Var.b.Z8;
            if (zt8Var != null) {
                zt8Var.a(new ao0((byte) 19));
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
            cm.E2(view);
            view.setVisibility(4);
            photoViewer.C2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.H.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                pj4.g(th2, true);
            }
        }
        if (photoViewer.j0 == null) {
            if (view != null) {
                photoViewer.E3 = true;
                yl9 t0 = photoViewer.t0(false);
                float f = t0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(t0.a);
                photoViewer.A3.setTranslationY(t0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(t0.a - photoViewer.C2.getX());
                view.setTranslationY(t0.b - photoViewer.C2.getY());
                ks8 ks8Var = photoViewer.I2;
                if (ks8Var != null) {
                    ks8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                er8 er8Var = new er8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(er8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(er8Var);
                photoViewer.A3.setClipToOutline(true);
                ks8 ks8Var2 = photoViewer.I2;
                if (ks8Var2 != null) {
                    ks8Var2.setOutlineProvider(er8Var);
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
            qs8 qs8Var = photoViewer.f5;
            if (qs8Var != null && !qs8Var.s) {
                qs8Var.a.u0(false, false);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (photoViewer.H2) {
            vc4 vc4Var = photoViewer.J2.d;
            if (vc4Var != null) {
                vc4Var.v1(null);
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
    public final void i() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.f();
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.g0();
        }
    }

    @Override
    public final int i0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedHeight();
        }
        nr8 nr8Var = photoViewer.C2;
        if (nr8Var != null && nr8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.Z;
    }

    @Override
    public final long k() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getCurrentPosition();
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        return 0L;
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float p0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getBufferedPosition();
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null && b0dVar.U() > 0) {
            return Math.max(photoViewer.a9, ((float) photoViewer.J2.J()) / ((float) photoViewer.J2.U()));
        }
        return photoViewer.a9;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        boolean z = photoViewer.H2;
        b0d b0dVar = photoViewer.J2;
        if (z) {
            if (b0dVar != null) {
                b0dVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (b0dVar != null) {
            b0dVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView != null && photoViewer.C2 != null) {
            cm.E2(textureView);
            photoViewer.C2.addView(photoViewer.F2, 0, zdf.e(-1, -1, 17));
            b0d b0dVar2 = photoViewer.J2;
            if (b0dVar2 != null) {
                b0dVar2.z0(photoViewer.F2);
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
    public final boolean t() {
        if (b() && this.a.j0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final void w() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.A1();
        }
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, vfaVar);
            return true;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(b0dVar, z, f, photoViewer.x1, vfaVar);
        return true;
    }

    @Override
    public final boolean y0() {
        if (b() && !this.a.j0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void f0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }
}
