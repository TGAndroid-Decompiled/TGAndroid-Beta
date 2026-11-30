package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ai1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final bq5 r;

    public ai1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (bq5) eVar;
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
        bq5 bq5Var = this.r;
        switch (b) {
            case 0:
                ii1 ii1Var = (ii1) bq5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ii1Var.E = fileLocation;
                    ii1Var.F = photoSize.location;
                    ii1Var.f.n(mp5.e(fileLocation), "50_50", ii1Var.w, null);
                    ii1Var.i0(true, false);
                    return;
                }
                ii1Var.n0 = inputFile2;
                ii1Var.o0 = inputFile;
                ii1Var.p0 = videoSize;
                ii1Var.q0 = str;
                ii1Var.r0 = d;
                if (ii1Var.s0) {
                    id idVar = ii1Var.w0;
                    if (idVar != null) {
                        try {
                            idVar.dismiss();
                            ii1Var.w0 = null;
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                    ii1Var.l0(false);
                    ii1Var.t0 = false;
                    ii1Var.a.performClick();
                }
                ii1Var.i0(false, true);
                ii1Var.n.setImageDrawable(null);
                return;
            case 1:
                n92 n92Var = (n92) bq5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                n92Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    mb0 mb0Var = n92Var.e;
                    mp5 e2 = mp5.e(fileLocation2);
                    rb0 rb0Var = n92Var.r;
                    Object obj = n92Var.D0;
                    if (obj == null) {
                        obj = n92Var.x0;
                    }
                    mb0Var.n(e2, "50_50", rb0Var, obj);
                    n92Var.c0.o(2131232055, xd6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (n92Var.S0 == null) {
                        n92Var.S0 = new p59(2131623965, hl.M(50.0f), hl.M(50.0f), false, null);
                    }
                    n92Var.c0.e.setTranslationX(-hl.M(8.0f));
                    n92Var.c0.e.setAnimation(n92Var.S0);
                    n92Var.r0(true, false);
                    return;
                }
                int i = (n92Var.C0 > 0L ? 1 : (n92Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = n92Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = n92Var.D0.photo;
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
                        n92Var.getMessagesController().i4(n92Var.D0, true, false);
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d2;
                        tL_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tL_photos_uploadProfilePhoto.bot = n92Var.getMessagesController().q1(n92Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    n92Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new g92(n92Var, (byte) 1));
                } else {
                    n92Var.getMessagesController().z(n92Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (n92Var.N0) {
                    try {
                        id idVar2 = n92Var.b;
                        if (idVar2 != null && idVar2.isShowing()) {
                            n92Var.b.dismiss();
                            n92Var.b = null;
                        }
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                    }
                    n92Var.O0 = false;
                    n92Var.a.performClick();
                }
                n92Var.r0(false, true);
                return;
            case 2:
                ho2 ho2Var = (ho2) bq5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                ho2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    ho2Var.x.n(mp5.e(fileLocation3), "50_50", ho2Var.F, ho2Var.J);
                    ho2Var.e0(true, false);
                } else {
                    ho2Var.getMessagesController().z(ho2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    ho2Var.e0(false, true);
                }
                ho2Var.e.g3.O(true);
                return;
            case 3:
                wa5 wa5Var = (wa5) bq5Var;
                long j2 = wa5Var.e;
                lb5 lb5Var = wa5Var.f;
                k5 k5Var = lb5Var.n1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    wa5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    wa5Var.b = fileLocation4;
                    mp5 e4 = mp5.e(fileLocation4);
                    wa5Var.d = e4;
                    lb5Var.l1.A(e4, mp5.e(wa5Var.c));
                    hl.W3(lb5Var.J1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto2 = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tL_photos_uploadProfilePhoto2.file = inputFile7;
                        tL_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tL_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tL_photos_uploadProfilePhoto2.flags;
                        tL_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tL_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tL_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tL_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new yw3(wa5Var, str2, (byte) 9));
                    return;
                }
                ef7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new qm4(wa5Var, (byte) 27));
                return;
            case 4:
                ze5 ze5Var = (ze5) bq5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    ze5Var.E = fileLocation5;
                    ze5Var.F = photoSize.location;
                    ze5Var.d.n(mp5.e(fileLocation5), "50_50", ze5Var.r, null);
                    ze5Var.d0(true, false);
                    return;
                }
                ze5Var.G = inputFile2;
                ze5Var.H = inputFile;
                ze5Var.I = videoSize;
                ze5Var.J = str;
                ze5Var.K = d;
                if (ze5Var.M) {
                    ze5Var.getMessagesController().S(ze5Var.c.getText().toString(), ze5Var.L, null, ze5Var.Q, ze5Var.T, ze5Var.V, ze5Var.U, ze5Var.X, ze5Var);
                }
                ze5Var.d0(false, true);
                ze5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) bq5Var).B2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((mfa) bq5Var).e0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public ai1(ho2 ho2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = ho2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public ai1(bq5 bq5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = bq5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public ai1(n92 n92Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = n92Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
