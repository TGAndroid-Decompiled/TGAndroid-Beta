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
public final class jg8 implements o7, oj8 {
    public final PhotoViewer a;

    public jg8(PhotoViewer photoViewer) {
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
    public final boolean C(boolean z, float f, n4a n4aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, n4aVar);
            return true;
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(mlcVar, z, f, photoViewer.u1, n4aVar);
        return true;
    }

    @Override
    public final boolean D() {
        return this.a.c4.rewinding;
    }

    @Override
    public final void F(Rect rect) {
        di8 di8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (photoViewer.a9 && (di8Var = photoViewer.f0) != null && di8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final void J() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final View M() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean N() {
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
    public final void O(tj8 tj8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            mlc mlcVar = photoViewer.G2;
            if (mlcVar != null) {
                mlcVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(tj8Var);
            }
        } else if (photoViewer.C2 != null) {
            mlc mlcVar2 = photoViewer.G2;
            if (mlcVar2 != null) {
                mlcVar2.z0(null);
            }
            pl.D2(photoViewer.C2);
            mlc mlcVar3 = photoViewer.G2;
            if (mlcVar3 != null) {
                mlcVar3.z0(tj8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final void R() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int S() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        gh8 gh8Var = photoViewer.z2;
        if (gh8Var != null && gh8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void T(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final boolean W() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && g() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void Z() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            pl.r(photoViewer.y2);
        }
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s4 && photoViewer.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final jl8 a0() {
        mlc mlcVar;
        if (!a() && (mlcVar = this.a.G2) != null) {
            return mlcVar.d;
        }
        return null;
    }

    @Override
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            mlcVar.f0();
        }
    }

    @Override
    public final boolean c0() {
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
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            mlcVar.o0(j);
        }
    }

    @Override
    public final void e0() {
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
                    ve4.g(e, true);
                }
            }
            this.a.z(false, false);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null && mlcVar.c0()) {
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
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            return mlcVar.U();
        }
        return 0L;
    }

    @Override
    public final void j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            mlcVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            return mlcVar.S();
        }
        return 0L;
    }

    @Override
    public final void n0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.k9 != null) {
            PhotoViewer.k9.z(false, true);
        }
        qh8 qh8Var = photoViewer.g0;
        if (qh8Var != null && qh8Var.f != null) {
            if (a.x) {
                try {
                    qh8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            qh8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) qh8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(qh8Var.f);
            }
            qh8Var.addView(qh8Var.f, 0, sye.e(-1, -1, 51));
            sj8 sj8Var = qh8Var.b.V8;
            if (sj8Var != null) {
                sj8Var.a(new zm0((byte) 20));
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
            pl.D2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                ve4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                jb9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                ci8 ci8Var = photoViewer.F2;
                if (ci8Var != null) {
                    ci8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                xg8 xg8Var = new xg8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(xg8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(xg8Var);
                photoViewer.x3.setClipToOutline(true);
                ci8 ci8Var2 = photoViewer.F2;
                if (ci8Var2 != null) {
                    ci8Var2.setOutlineProvider(xg8Var);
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
            ii8 ii8Var = photoViewer.c5;
            if (ii8Var != null && !ii8Var.s) {
                ii8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (photoViewer.E2) {
            u84 u84Var = photoViewer.G2.d;
            if (u84Var != null) {
                u84Var.s1(null);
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
    public final int o0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        gh8 gh8Var = photoViewer.z2;
        if (gh8Var != null && gh8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float q0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null && mlcVar.U() > 0) {
            return Math.max(photoViewer.W8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.W8;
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
            ve4.g(e, true);
        }
        boolean z = photoViewer.E2;
        mlc mlcVar = photoViewer.G2;
        if (z) {
            if (mlcVar != null) {
                mlcVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (mlcVar != null) {
            mlcVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            pl.D2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, sye.e(-1, -1, 17));
            mlc mlcVar2 = photoViewer.G2;
            if (mlcVar2 != null) {
                mlcVar2.z0(photoViewer.C2);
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
    public final boolean x0() {
        return true;
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void H(View view) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(View view) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }
}
