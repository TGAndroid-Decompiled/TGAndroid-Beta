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
public final class ql8 implements q7, wo8 {
    public final PhotoViewer a;

    public ql8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean C() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, y9aVar);
            return true;
        }
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(ctcVar, z, f, photoViewer.u1, y9aVar);
        return true;
    }

    @Override
    public final boolean F() {
        return this.a.c4.rewinding;
    }

    @Override
    public final void H(Rect rect) {
        mn8 mn8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.a9;
        if (photoViewer.b9 && (mn8Var = photoViewer.f0) != null && mn8Var.isAttachedToWindow()) {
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
    public final void N() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            bm.r(photoViewer.y2);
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
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.J3 && !photoViewer2.Y8 && (zVar = photoViewer2.h0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.B3 && photoViewer3.m4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void R(ap8 ap8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = true;
        if (photoViewer.E2) {
            ctc ctcVar = photoViewer.G2;
            if (ctcVar != null) {
                ctcVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(ap8Var);
            }
        } else if (photoViewer.C2 != null) {
            ctc ctcVar2 = photoViewer.G2;
            if (ctcVar2 != null) {
                ctcVar2.z0(null);
            }
            bm.F2(photoViewer.C2);
            ctc ctcVar3 = photoViewer.G2;
            if (ctcVar3 != null) {
                ctcVar3.z0(ap8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final void V() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int X() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        om8 om8Var = photoViewer.z2;
        if (om8Var != null && om8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void Y(float f) {
        this.a.c4.setX(f);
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
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && i() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            ctcVar.f0();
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
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            ctcVar.o0(j);
        }
    }

    @Override
    public final qq8 d0() {
        ctc ctcVar;
        if (!a() && (ctcVar = this.a.G2) != null) {
            return ctcVar.d;
        }
        return null;
    }

    @Override
    public final void e() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.B1();
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final void g0() {
        this.a.W8 = null;
        PhotoViewer photoViewer = PhotoViewer.m9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.y().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.l9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.Y8) {
                photoViewer4.Y8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.E.getSystemService("window")).addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            this.a.C(false, false);
        }
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            return ctcVar.U();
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
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null && ctcVar.c0()) {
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
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            ctcVar.g0();
        }
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        return 0L;
    }

    @Override
    public final void k0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.l9 != null) {
            PhotoViewer.l9.C(false, true);
        }
        ym8 ym8Var = photoViewer.g0;
        if (ym8Var != null && ym8Var.f != null) {
            if (a.x) {
                try {
                    ym8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
            ym8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) ym8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(ym8Var.f);
            }
            ym8Var.addView(ym8Var.f, 0, o6f.e(-1, -1, 51));
            zo8 zo8Var = ym8Var.b.W8;
            if (zo8Var != null) {
                zo8Var.a(new hn0((byte) 19));
            }
        }
        PhotoViewer.l9 = PhotoViewer.m9;
        PhotoViewer.m9 = null;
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
            bm.F2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                zf4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                yg9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(v0.a);
                photoViewer.x3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.z2.getX());
                view.setTranslationY(v0.b - photoViewer.z2.getY());
                ln8 ln8Var = photoViewer.F2;
                if (ln8Var != null) {
                    ln8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                em8 em8Var = new em8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(em8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(em8Var);
                photoViewer.x3.setClipToOutline(true);
                ln8 ln8Var2 = photoViewer.F2;
                if (ln8Var2 != null) {
                    ln8Var2.setOutlineProvider(em8Var);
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
            rn8 rn8Var = photoViewer.c5;
            if (rn8Var != null && !rn8Var.s) {
                rn8Var.a.t0(false, false);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (photoViewer.E2) {
            o94 o94Var = photoViewer.G2.d;
            if (o94Var != null) {
                o94Var.s1(null);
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
    public final int n() {
        return 0;
    }

    @Override
    public final int n0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        om8 om8Var = photoViewer.z2;
        if (om8Var != null && om8Var.getAspectRatio() > 0.0f) {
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
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null && ctcVar.U() > 0) {
            return Math.max(photoViewer.X8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.X8;
    }

    @Override
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        boolean z = photoViewer.E2;
        ctc ctcVar = photoViewer.G2;
        if (z) {
            if (ctcVar != null) {
                ctcVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (ctcVar != null) {
            ctcVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            bm.F2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, o6f.e(-1, -1, 17));
            ctc ctcVar2 = photoViewer.G2;
            if (ctcVar2 != null) {
                ctcVar2.z0(photoViewer.C2);
                if (bitmap != null && !photoViewer.G2.c0() && photoViewer.x3 != null && photoViewer.z2 != null) {
                    Bitmap bitmap2 = photoViewer.C3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.C3 = bitmap;
                    photoViewer.Z8 = true;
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
    public final void s0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void h0(View view) {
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
