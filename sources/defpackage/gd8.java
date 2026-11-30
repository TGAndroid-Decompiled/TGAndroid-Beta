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
public final class gd8 implements o7, lg8 {
    public final PhotoViewer a;

    public gd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void A() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final boolean E() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean E0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean G(boolean z, float f, n1a n1aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, n1aVar);
            return true;
        }
        bic bicVar = photoViewer.G2;
        if (bicVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(bicVar, z, f, photoViewer.u1, n1aVar);
        return true;
    }

    @Override
    public final boolean H() {
        return this.a.c4.rewinding;
    }

    @Override
    public final void J(Rect rect) {
        af8 af8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Y8;
        if (photoViewer.Z8 && (af8Var = photoViewer.f0) != null && af8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View P() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean Q() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.j9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.J3 && !photoViewer2.W8 && (zVar = photoViewer2.h0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.B3 && photoViewer3.m4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void R(pg8 pg8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.W8 = true;
        if (photoViewer.E2) {
            bic bicVar = photoViewer.G2;
            if (bicVar != null) {
                bicVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(pg8Var);
            }
        } else if (photoViewer.C2 != null) {
            bic bicVar2 = photoViewer.G2;
            if (bicVar2 != null) {
                bicVar2.z0(null);
            }
            gl.C2(photoViewer.C2);
            bic bicVar3 = photoViewer.G2;
            if (bicVar3 != null) {
                bicVar3.z0(pg8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final void T() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int U() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        de8 de8Var = photoViewer.z2;
        if (de8Var != null && de8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void V(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final void W() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            gl.r(photoViewer.y2);
        }
    }

    @Override
    public final boolean X() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && i() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s4 && photoViewer.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final fi8 a0() {
        bic bicVar;
        if (!a() && (bicVar = this.a.G2) != null) {
            return bicVar.d;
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
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            bicVar.f0();
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void g(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            bicVar.o0(j);
        }
    }

    @Override
    public final void g0() {
        this.a.U8 = null;
        PhotoViewer photoViewer = PhotoViewer.k9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.z().K0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.j9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.W8) {
                photoViewer4.W8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.E.getSystemService("window")).addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            return bicVar.U();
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
        bic bicVar = photoViewer.G2;
        if (bicVar != null && bicVar.c0()) {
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
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            bicVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            return bicVar.S();
        }
        return 0L;
    }

    @Override
    public final void p0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.j9 != null) {
            PhotoViewer.j9.A(false, true);
        }
        ne8 ne8Var = photoViewer.g0;
        if (ne8Var != null && ne8Var.f != null) {
            if (a.x) {
                try {
                    ne8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
            }
            ne8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) ne8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(ne8Var.f);
            }
            ne8Var.addView(ne8Var.f, 0, que.e(-1, -1, 51));
            og8 og8Var = ne8Var.b.U8;
            if (og8Var != null) {
                og8Var.a(new bm0((byte) 20));
            }
        }
        PhotoViewer.j9 = PhotoViewer.k9;
        PhotoViewer.k9 = null;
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
                yc4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                i89 t0 = photoViewer.t0(false);
                float f = t0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(t0.a);
                photoViewer.x3.setTranslationY(t0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(t0.a - photoViewer.z2.getX());
                view.setTranslationY(t0.b - photoViewer.z2.getY());
                ze8 ze8Var = photoViewer.F2;
                if (ze8Var != null) {
                    ze8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ud8 ud8Var = new ud8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ud8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ud8Var);
                photoViewer.x3.setClipToOutline(true);
                ze8 ze8Var2 = photoViewer.F2;
                if (ze8Var2 != null) {
                    ze8Var2.setOutlineProvider(ud8Var);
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
            ff8 ff8Var = photoViewer.c5;
            if (ff8Var != null && !ff8Var.s) {
                ff8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (photoViewer.E2) {
            b74 b74Var = photoViewer.G2.d;
            if (b74Var != null) {
                b74Var.s1(null);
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
    public final int q() {
        return 0;
    }

    @Override
    public final int q0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        de8 de8Var = photoViewer.z2;
        if (de8Var != null && de8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final float r0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        bic bicVar = photoViewer.G2;
        if (bicVar != null && bicVar.U() > 0) {
            return Math.max(photoViewer.V8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.V8;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.W8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        boolean z = photoViewer.E2;
        bic bicVar = photoViewer.G2;
        if (z) {
            if (bicVar != null) {
                bicVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (bicVar != null) {
            bicVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            gl.C2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, que.e(-1, -1, 17));
            bic bicVar2 = photoViewer.G2;
            if (bicVar2 != null) {
                bicVar2.z0(photoViewer.C2);
                if (bitmap != null && !photoViewer.G2.c0() && photoViewer.x3 != null && photoViewer.z2 != null) {
                    Bitmap bitmap2 = photoViewer.C3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.C3 = bitmap;
                    photoViewer.X8 = true;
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
    public final void G0(int i) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void o0(View view) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }
}
