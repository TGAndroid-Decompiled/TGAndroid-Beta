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
public final class qd8 implements o7, ug8 {
    public final PhotoViewer a;

    public qd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean D() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, v1a v1aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, v1aVar);
            return true;
        }
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(micVar, z, f, photoViewer.u1, v1aVar);
        return true;
    }

    @Override
    public final boolean G() {
        return this.a.c4.rewinding;
    }

    @Override
    public final void I(Rect rect) {
        kf8 kf8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (photoViewer.a9 && (kf8Var = photoViewer.f0) != null && kf8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final void L() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            hm.r(photoViewer.y2);
        }
    }

    @Override
    public final View O() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean P() {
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
    public final void Q(yg8 yg8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            mic micVar = photoViewer.G2;
            if (micVar != null) {
                micVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(yg8Var);
            }
        } else if (photoViewer.C2 != null) {
            mic micVar2 = photoViewer.G2;
            if (micVar2 != null) {
                micVar2.z0(null);
            }
            hm.B2(photoViewer.C2);
            mic micVar3 = photoViewer.G2;
            if (micVar3 != null) {
                micVar3.z0(yg8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final void S() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int T() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        ne8 ne8Var = photoViewer.z2;
        if (ne8Var != null && ne8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void U(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final boolean W() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && i() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final oi8 Z() {
        mic micVar;
        if (!a() && (micVar = this.a.G2) != null) {
            return micVar.d;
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
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.f0();
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void e0() {
        this.a.V8 = null;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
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
                    fd4.g(e, true);
                }
            }
            this.a.z(false, false);
        }
    }

    @Override
    public final void g(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.o0(j);
        }
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            return micVar.U();
        }
        return 0L;
    }

    @Override
    public final boolean i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null && micVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            return micVar.S();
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
        xe8 xe8Var = photoViewer.g0;
        if (xe8Var != null && xe8Var.f != null) {
            if (a.x) {
                try {
                    xe8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
            xe8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) xe8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(xe8Var.f);
            }
            xe8Var.addView(xe8Var.f, 0, dve.e(-1, -1, 51));
            xg8 xg8Var = xe8Var.b.V8;
            if (xg8Var != null) {
                xg8Var.a(new bn0((byte) 20));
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
            hm.B2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                fd4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                p89 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                jf8 jf8Var = photoViewer.F2;
                if (jf8Var != null) {
                    jf8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ee8 ee8Var = new ee8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ee8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ee8Var);
                photoViewer.x3.setClipToOutline(true);
                jf8 jf8Var2 = photoViewer.F2;
                if (jf8Var2 != null) {
                    jf8Var2.setOutlineProvider(ee8Var);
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
            pf8 pf8Var = photoViewer.c5;
            if (pf8Var != null && !pf8Var.s) {
                pf8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (photoViewer.E2) {
            v74 v74Var = photoViewer.G2.d;
            if (v74Var != null) {
                v74Var.s1(null);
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
        ne8 ne8Var = photoViewer.z2;
        if (ne8Var != null && ne8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final float p0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        mic micVar = photoViewer.G2;
        if (micVar != null && micVar.U() > 0) {
            return Math.max(photoViewer.W8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.W8;
    }

    @Override
    public final int q() {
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
            fd4.g(e, true);
        }
        boolean z = photoViewer.E2;
        mic micVar = photoViewer.G2;
        if (z) {
            if (micVar != null) {
                micVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (micVar != null) {
            micVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            hm.B2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, dve.e(-1, -1, 17));
            mic micVar2 = photoViewer.G2;
            if (micVar2 != null) {
                micVar2.z0(photoViewer.C2);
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
    public final boolean v() {
        return false;
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final boolean z0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void B0(int i) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void m0(View view) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }
}
