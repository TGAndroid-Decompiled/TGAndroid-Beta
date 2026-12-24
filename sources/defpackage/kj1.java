package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kj1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final uu5 r;

    public kj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (uu5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        uu5 uu5Var = this.r;
        switch (b) {
            case 0:
                pj1 pj1Var = (pj1) uu5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    pj1Var.y = fileLocation;
                    pj1Var.E = photoSize.location;
                    pj1Var.e.n(gu5.e(fileLocation), "50_50", pj1Var.s, null);
                    pj1Var.i0(true, false);
                    return;
                }
                pj1Var.m0 = inputFile2;
                pj1Var.n0 = inputFile;
                pj1Var.o0 = videoSize;
                pj1Var.p0 = str;
                pj1Var.q0 = d;
                if (pj1Var.r0) {
                    de deVar = pj1Var.v0;
                    if (deVar != null) {
                        try {
                            deVar.dismiss();
                            pj1Var.v0 = null;
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                    pj1Var.l0(false);
                    pj1Var.s0 = false;
                    pj1Var.h0();
                }
                pj1Var.i0(false, true);
                pj1Var.h.setImageDrawable(null);
                return;
            case 1:
                eb2 eb2Var = (eb2) uu5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                eb2Var.w0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    vc0 vc0Var = eb2Var.e;
                    gu5 e2 = gu5.e(fileLocation2);
                    ad0 ad0Var = eb2Var.r;
                    Object obj = eb2Var.E0;
                    if (obj == null) {
                        obj = eb2Var.y0;
                    }
                    vc0Var.n(e2, "50_50", ad0Var, obj);
                    eb2Var.d0.o(2131232061, wi6.M0(2131752169, "ChatSetNewPhoto"), true);
                    if (eb2Var.T0 == null) {
                        eb2Var.T0 = new cd9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                    }
                    eb2Var.d0.e.setTranslationX(-bm.M(8.0f));
                    eb2Var.d0.e.setAnimation(eb2Var.T0);
                    eb2Var.t0(true, false);
                    return;
                }
                int i = (eb2Var.D0 > 0L ? 1 : (eb2Var.D0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = eb2Var.E0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = eb2Var.E0.photo;
                        if (inputFile3 != null) {
                            j = inputFile3.id;
                        } else if (inputFile4 != null) {
                            j = inputFile4.id;
                        } else {
                            j = 0;
                        }
                        userProfilePhoto.photo_id = j;
                        userProfilePhoto.photo_big = photoSize.location;
                        userProfilePhoto.photo_small = photoSize2.location;
                        eb2Var.getMessagesController().l4(eb2Var.E0, true, false);
                    }
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d2;
                        tLMethod_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tLMethod_photos_uploadProfilePhoto.bot = eb2Var.getMessagesController().s1(eb2Var.E0);
                    tLMethod_photos_uploadProfilePhoto.flags |= 32;
                    eb2Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new wa2(eb2Var, (byte) 1));
                } else {
                    eb2Var.getMessagesController().z(eb2Var.x0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (eb2Var.O0) {
                    try {
                        de deVar2 = eb2Var.b;
                        if (deVar2 != null && deVar2.isShowing()) {
                            eb2Var.b.dismiss();
                            eb2Var.b = null;
                        }
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                    }
                    eb2Var.P0 = false;
                    eb2Var.a.performClick();
                }
                eb2Var.t0(false, true);
                return;
            case 2:
                gq2 gq2Var = (gq2) uu5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                gq2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    gq2Var.x.n(gu5.e(fileLocation3), "50_50", gq2Var.F, gq2Var.J);
                    gq2Var.f0(true, false);
                } else {
                    gq2Var.getMessagesController().z(gq2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    gq2Var.f0(false, true);
                }
                gq2Var.e.g3.O(true);
                return;
            case 3:
                tf5 tf5Var = (tf5) uu5Var;
                long j2 = tf5Var.e;
                jg5 jg5Var = tf5Var.f;
                k5 k5Var = jg5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    tf5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    tf5Var.b = fileLocation4;
                    gu5 e4 = gu5.e(fileLocation4);
                    tf5Var.d = e4;
                    jg5Var.h1.A(e4, gu5.e(tf5Var.c));
                    bm.Z3(jg5Var.F1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto2 = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tLMethod_photos_uploadProfilePhoto2.file = inputFile7;
                        tLMethod_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tLMethod_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tLMethod_photos_uploadProfilePhoto2.flags;
                        tLMethod_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tLMethod_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tLMethod_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tLMethod_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_photos_uploadProfilePhoto2, new oz3(tf5Var, str2, (byte) 10));
                    return;
                }
                pk7.u1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new ya5(tf5Var, (byte) 3));
                return;
            case 4:
                uj5 uj5Var = (uj5) uu5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    uj5Var.x = fileLocation5;
                    uj5Var.y = photoSize.location;
                    uj5Var.d.n(gu5.e(fileLocation5), "50_50", uj5Var.r, null);
                    uj5Var.e0(true, false);
                    return;
                }
                uj5Var.E = inputFile2;
                uj5Var.F = inputFile;
                uj5Var.G = videoSize;
                uj5Var.H = str;
                uj5Var.I = d;
                if (uj5Var.K) {
                    uj5Var.getMessagesController().S(uj5Var.c.getText().toString(), uj5Var.J, null, uj5Var.O, uj5Var.R, uj5Var.T, uj5Var.S, uj5Var.V, uj5Var);
                }
                uj5Var.e0(false, true);
                uj5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) uu5Var).P2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((bna) uu5Var).f0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public kj1(gq2 gq2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = gq2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public kj1(tf5 tf5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = tf5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public kj1(eb2 eb2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = eb2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public kj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (uu5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
