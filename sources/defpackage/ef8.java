package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoAds;
import org.telegram.ui.PhotoViewer;
public final class ef8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public ef8(PhotoViewer photoViewer, byte b) {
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
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.p2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                pd8 pd8Var = photoViewer2.G1;
                c43 c43Var = pd8Var.c;
                c43Var.b(0.0f);
                c43Var.setMirrored(false);
                c43Var.setRotated(false);
                pd8Var.b.l(true);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer3.G1(true, 0, 0, false, true, false);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                photoViewer4.G1(true, 0, 0, false, false, false);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                photoViewer5.G1(false, 0, 0, true, false, false);
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer6.j2();
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer7.G1(false, 0, 0, false, false, false);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                if (photoViewer8.W4.isPopupShown()) {
                    VideoAds videoAds = photoViewer8.W4;
                    bof bofVar = photoViewer8.J2;
                    if (bofVar != null) {
                        z2 = bofVar.c0();
                    }
                    videoAds.videoWasPlaying = z2;
                    bof bofVar2 = photoViewer8.J2;
                    if (bofVar2 != null) {
                        bofVar2.f0();
                        return;
                    }
                    return;
                }
                bof bofVar3 = photoViewer8.J2;
                if (bofVar3 != null && photoViewer8.W4.videoWasPlaying) {
                    bofVar3.g0();
                    return;
                }
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                photoViewer9.e();
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer10.q2(1, false);
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer11.q2(-1, false);
                return;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer12.r5.c0 = false;
                return;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.m9;
                photoViewer13.I0();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.m9;
                photoViewer14.s5.b.setLoading(false);
                photoViewer14.p2(0);
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.m9;
                photoViewer15.s5.b.setLoading(false);
                photoViewer15.p2(0);
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.m9;
                photoViewer16.A4.setBackground(null);
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.m9;
                photoViewer17.l7 = null;
                photoViewer17.e();
                photoViewer17.p2(0);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.m9;
                photoViewer18.r(false);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.m9;
                photoViewer19.s5.b.setLoading(false);
                photoViewer19.p2(0);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.m9;
                photoViewer20.s5.b.setLoading(false);
                photoViewer20.p2(0);
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.m9;
                if (photoViewer21.J3 == 2) {
                    photoViewer21.r(false);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.m9;
                photoViewer22.p2(0);
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.m9;
                photoViewer23.c();
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.m9;
                photoViewer24.E2();
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.m9;
                photoViewer25.z2(true);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.m9;
                if (photoViewer26.z0.isEnabled()) {
                    Activity activity = photoViewer26.H;
                    Typeface typeface = pm.a;
                    if (Settings.canDrawOverlays(activity) && gd3.c().a() == null && photoViewer26.S3) {
                        if (photoViewer26.v4) {
                            uh8 uh8Var = photoViewer26.j0;
                            if (uh8Var != null) {
                                if ((!uh8Var.y || !"inapp".equals((String) gg7.w1(uh8Var.a).r4.a1.g)) && photoViewer26.j0.c()) {
                                    photoViewer26.N3 = false;
                                    if (PhotoViewer.t9 != null) {
                                        PhotoViewer.t9.K();
                                    }
                                    photoViewer26.M3 = true;
                                    PhotoViewer.t9 = PhotoViewer.s9;
                                    PhotoViewer.s9 = null;
                                    photoViewer26.e = false;
                                    li8 li8Var = photoViewer26.f5;
                                    if (li8Var != null) {
                                        ImageReceiver imageReceiver = li8Var.a;
                                        if (!imageReceiver.U0) {
                                            imageReceiver.t0(true, true);
                                        }
                                    }
                                    photoViewer26.o6 = 1.0f;
                                    photoViewer26.i0.invalidate();
                                    photoViewer26.N();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        photoViewer26.N3 = false;
                        photoViewer26.s2();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.m9;
                if (photoViewer27.e && photoViewer27.p4 == 0) {
                    photoViewer27.I2(photoViewer27.N);
                    return;
                }
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.m9;
                photoViewer28.H0();
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.m9;
                photoViewer29.N2();
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                bof bofVar4 = photoViewer30.J2;
                if (bofVar4 != null && photoViewer30.c6 <= 1.35f) {
                    long S = bofVar4.S();
                    long U = photoViewer30.J2.U();
                    if (S != -9223372036854775807L && U >= 8000) {
                        float f = photoViewer30.S7;
                        int h0 = photoViewer30.h0(photoViewer30.w4);
                        if (U > 180000) {
                            int i = h0 / 3;
                            if (f < (i << 1)) {
                                if (f < i) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            }
                            photoViewer30.d4.startRewind(photoViewer30.J2, z2, photoViewer30.x1);
                            return;
                        }
                        if (f > h0 / 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        photoViewer30.f4.startRewind(photoViewer30.J2, z, photoViewer30.S7, photoViewer30.x1, photoViewer30.E1);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
