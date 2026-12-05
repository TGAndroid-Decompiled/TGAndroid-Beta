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
public final class qh8 implements p7, wk8 {
    public final PhotoViewer a;

    public qh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean A(boolean z, float f, v5a v5aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, v5aVar);
            return true;
        }
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(bncVar, z, f, photoViewer.u1, v5aVar);
        return true;
    }

    @Override
    public final boolean B() {
        return this.a.c4.rewinding;
    }

    @Override
    public final boolean B0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void E(Rect rect) {
        kj8 kj8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (photoViewer.a9 && (kj8Var = photoViewer.f0) != null && kj8Var.isAttachedToWindow()) {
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
    public final View K() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean L() {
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
    public final void M(al8 al8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            bnc bncVar = photoViewer.G2;
            if (bncVar != null) {
                bncVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(al8Var);
            }
        } else if (photoViewer.C2 != null) {
            bnc bncVar2 = photoViewer.G2;
            if (bncVar2 != null) {
                bncVar2.z0(null);
            }
            pl.D2(photoViewer.C2);
            bnc bncVar3 = photoViewer.G2;
            if (bncVar3 != null) {
                bncVar3.z0(al8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void P() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int Q() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        ni8 ni8Var = photoViewer.z2;
        if (ni8Var != null && ni8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void R(float f) {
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
    public final qm8 Y() {
        bnc bncVar;
        if (!a() && (bncVar = this.a.G2) != null) {
            return bncVar.d;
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
    public final boolean a0() {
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
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            bncVar.f0();
        }
    }

    @Override
    public final void c0() {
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
                    ef4.g(e, true);
                }
            }
            this.a.B(false, false);
        }
    }

    @Override
    public final void d(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            bncVar.o0(j);
        }
    }

    @Override
    public final void f2() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            pl.r(photoViewer.y2);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        bnc bncVar = photoViewer.G2;
        if (bncVar != null && bncVar.c0()) {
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
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            return bncVar.U();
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
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            bncVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            return bncVar.S();
        }
        return 0L;
    }

    @Override
    public final void l0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.k9 != null) {
            PhotoViewer.k9.B(false, true);
        }
        xi8 xi8Var = photoViewer.g0;
        if (xi8Var != null && xi8Var.f != null) {
            if (a.x) {
                try {
                    xi8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
            }
            xi8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) xi8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(xi8Var.f);
            }
            xi8Var.addView(xi8Var.f, 0, j0f.e(-1, -1, 51));
            zk8 zk8Var = xi8Var.b.V8;
            if (zk8Var != null) {
                zk8Var.a(new zm0((byte) 20));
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
                ef4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                rc9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                jj8 jj8Var = photoViewer.F2;
                if (jj8Var != null) {
                    jj8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ei8 ei8Var = new ei8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ei8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ei8Var);
                photoViewer.x3.setClipToOutline(true);
                jj8 jj8Var2 = photoViewer.F2;
                if (jj8Var2 != null) {
                    jj8Var2.setOutlineProvider(ei8Var);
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
            pj8 pj8Var = photoViewer.c5;
            if (pj8Var != null && !pj8Var.s) {
                pj8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (photoViewer.E2) {
            t84 t84Var = photoViewer.G2.d;
            if (t84Var != null) {
                t84Var.s1(null);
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
        ni8 ni8Var = photoViewer.z2;
        if (ni8Var != null && ni8Var.getAspectRatio() > 0.0f) {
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
        bnc bncVar = photoViewer.G2;
        if (bncVar != null && bncVar.U() > 0) {
            return Math.max(photoViewer.W8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.W8;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        boolean z = photoViewer.E2;
        bnc bncVar = photoViewer.G2;
        if (z) {
            if (bncVar != null) {
                bncVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (bncVar != null) {
            bncVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            pl.D2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, j0f.e(-1, -1, 17));
            bnc bncVar2 = photoViewer.G2;
            if (bncVar2 != null) {
                bncVar2.z0(photoViewer.C2);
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
    public final boolean s() {
        return false;
    }

    @Override
    public final void u0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final void x0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final boolean z() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void j0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void s0(int i, ArrayList arrayList) {
    }
}
