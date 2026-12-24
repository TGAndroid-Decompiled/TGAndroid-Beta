package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoAds;
import org.telegram.ui.PhotoViewer;
public final class gk8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public gk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.O2();
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer2.p2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer3.E1.b(photoViewer3.J2, photoViewer3.K2, photoViewer3.L2, photoViewer3.P2, photoViewer3.R2, photoViewer3.O2, photoViewer3.A1(true), photoViewer3.A1(true), photoViewer3.M2, photoViewer3.N2, 0.0f, 0.0f, photoViewer3.Q2);
                photoViewer3.p2(0);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                if (photoViewer4.T4.isPopupShown()) {
                    VideoAds videoAds = photoViewer4.T4;
                    ctc ctcVar = photoViewer4.G2;
                    if (ctcVar != null) {
                        z2 = ctcVar.c0();
                    }
                    videoAds.videoWasPlaying = z2;
                    ctc ctcVar2 = photoViewer4.G2;
                    if (ctcVar2 != null) {
                        ctcVar2.f0();
                        return;
                    }
                    return;
                }
                ctc ctcVar3 = photoViewer4.G2;
                if (ctcVar3 != null && photoViewer4.T4.videoWasPlaying) {
                    ctcVar3.g0();
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                photoViewer5.p5.b.setLoading(false);
                photoViewer5.p2(0);
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer6.p5.b.setLoading(false);
                photoViewer6.p2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer7.e();
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer8.q2(1, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                photoViewer9.q2(-1, false);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer10.o5.W = false;
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.f9;
                photoViewer11.J0();
                return;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.f9;
                photoViewer12.x4.setBackground(null);
                return;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.f9;
                photoViewer13.i7 = null;
                photoViewer13.e();
                photoViewer13.p2(0);
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.f9;
                photoViewer14.p2(0);
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.f9;
                photoViewer15.r(false);
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.f9;
                photoViewer16.p5.b.setLoading(false);
                photoViewer16.p2(0);
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.f9;
                photoViewer17.p5.b.setLoading(false);
                photoViewer17.p2(0);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.f9;
                if (photoViewer18.G3 == 2) {
                    photoViewer18.r(false);
                    return;
                }
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.f9;
                photoViewer19.c();
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.f9;
                photoViewer20.E2();
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.f9;
                photoViewer21.z2(true);
                return;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.f9;
                if (photoViewer22.w0.isEnabled()) {
                    Activity activity = photoViewer22.E;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(activity) && xe3.c().a() == null && photoViewer22.P3) {
                        if (photoViewer22.s4) {
                            ym8 ym8Var = photoViewer22.g0;
                            if (ym8Var != null && !ym8Var.c() && photoViewer22.g0.d()) {
                                photoViewer22.K3 = false;
                                if (PhotoViewer.m9 != null) {
                                    PhotoViewer.m9.M();
                                }
                                photoViewer22.J3 = true;
                                PhotoViewer.m9 = PhotoViewer.l9;
                                PhotoViewer.l9 = null;
                                photoViewer22.e = false;
                                rn8 rn8Var = photoViewer22.c5;
                                if (rn8Var != null) {
                                    ImageReceiver imageReceiver = rn8Var.a;
                                    if (!imageReceiver.R0) {
                                        imageReceiver.t0(true, true);
                                    }
                                }
                                photoViewer22.l6 = 1.0f;
                                photoViewer22.f0.invalidate();
                                photoViewer22.P();
                                return;
                            }
                            return;
                        }
                        photoViewer22.K3 = false;
                        photoViewer22.s2();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.f9;
                if (photoViewer23.e && photoViewer23.m4 == 0) {
                    photoViewer23.I2(photoViewer23.K);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.f9;
                photoViewer24.I0();
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.f9;
                photoViewer25.M2();
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                ctc ctcVar4 = photoViewer26.G2;
                if (ctcVar4 != null && photoViewer26.Z5 <= 1.35f) {
                    long S = ctcVar4.S();
                    long U = photoViewer26.G2.U();
                    if (S != -9223372036854775807L && U >= 8000) {
                        float f = photoViewer26.L7;
                        int i0 = photoViewer26.i0(photoViewer26.t4);
                        if (U > 180000) {
                            int i = i0 / 3;
                            if (f < (i << 1)) {
                                if (f < i) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            }
                            photoViewer26.a4.startRewind(photoViewer26.G2, z2, photoViewer26.u1);
                            return;
                        }
                        if (f > i0 / 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        photoViewer26.c4.startRewind(photoViewer26.G2, z, photoViewer26.L7, photoViewer26.u1, photoViewer26.B1);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.f9;
                photoViewer27.c9 = false;
                photoViewer27.J0();
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.f9;
                si8 si8Var = photoViewer28.D1;
                j63 j63Var = si8Var.c;
                j63Var.b(0.0f);
                j63Var.setMirrored(false);
                j63Var.setRotated(false);
                si8Var.b.l(true);
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.f9;
                photoViewer29.G1(true, 0, 0, false, true, false);
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.f9;
                photoViewer30.G1(true, 0, 0, false, false, false);
                return;
        }
    }
}
