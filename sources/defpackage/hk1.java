package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hk1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final ez5 r;

    public hk1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (ez5) eVar;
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
        ez5 ez5Var = this.r;
        switch (b) {
            case 0:
                mk1 mk1Var = (mk1) ez5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    mk1Var.y = fileLocation;
                    mk1Var.H = photoSize.location;
                    mk1Var.e.m(qy5.e(fileLocation), "50_50", mk1Var.s, null);
                    mk1Var.p0(true, false);
                    return;
                }
                mk1Var.p0 = inputFile2;
                mk1Var.q0 = inputFile;
                mk1Var.r0 = videoSize;
                mk1Var.s0 = str;
                mk1Var.t0 = d;
                if (mk1Var.u0) {
                    ee eeVar = mk1Var.y0;
                    if (eeVar != null) {
                        try {
                            eeVar.dismiss();
                            mk1Var.y0 = null;
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    mk1Var.s0(false);
                    mk1Var.v0 = false;
                    mk1Var.o0();
                }
                mk1Var.p0(false, true);
                mk1Var.h.setImageDrawable(null);
                return;
            case 1:
                ic2 ic2Var = (ic2) ez5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ic2Var.y0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    gd0 gd0Var = ic2Var.e;
                    qy5 e2 = qy5.e(fileLocation2);
                    ld0 ld0Var = ic2Var.r;
                    Object obj = ic2Var.G0;
                    if (obj == null) {
                        obj = ic2Var.A0;
                    }
                    gd0Var.m(e2, "50_50", ld0Var, obj);
                    ic2Var.f0.o(2131232061, on6.M0(2131752172, "ChatSetNewPhoto"), true);
                    if (ic2Var.V0 == null) {
                        ic2Var.V0 = new bi9(2131623965, cm.M(50.0f), cm.M(50.0f), false, null);
                    }
                    ic2Var.f0.e.setTranslationX(-cm.M(8.0f));
                    ic2Var.f0.e.setAnimation(ic2Var.V0);
                    ic2Var.A0(true, false);
                    return;
                }
                int i = (ic2Var.F0 > 0L ? 1 : (ic2Var.F0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = ic2Var.G0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = ic2Var.G0.photo;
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
                        ic2Var.getMessagesController().j4(ic2Var.G0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = ic2Var.getMessagesController().q1(ic2Var.G0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    ic2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ac2(ic2Var, (byte) 1));
                } else {
                    ic2Var.getMessagesController().z(ic2Var.z0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (ic2Var.Q0) {
                    try {
                        ee eeVar2 = ic2Var.b;
                        if (eeVar2 != null && eeVar2.isShowing()) {
                            ic2Var.b.dismiss();
                            ic2Var.b = null;
                        }
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                    }
                    ic2Var.R0 = false;
                    ic2Var.a.performClick();
                }
                ic2Var.A0(false, true);
                return;
            case 2:
                nr2 nr2Var = (nr2) ez5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                nr2Var.K = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    nr2Var.x.m(qy5.e(fileLocation3), "50_50", nr2Var.I, nr2Var.M);
                    nr2Var.m0(true, false);
                } else {
                    nr2Var.getMessagesController().z(nr2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    nr2Var.m0(false, true);
                }
                nr2Var.e.k3.O(true);
                return;
            case 3:
                bk5 bk5Var = (bk5) ez5Var;
                long j2 = bk5Var.e;
                rk5 rk5Var = bk5Var.f;
                k5 k5Var = rk5Var.m1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    bk5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    bk5Var.b = fileLocation4;
                    qy5 e4 = qy5.e(fileLocation4);
                    bk5Var.d = e4;
                    rk5Var.k1.A(e4, qy5.e(bk5Var.c));
                    cm.Y3(rk5Var.I1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new i24(bk5Var, str2, (byte) 9));
                    return;
                }
                ep7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new ff5(bk5Var, (byte) 3));
                return;
            case 4:
                co5 co5Var = (co5) ez5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    co5Var.x = fileLocation5;
                    co5Var.y = photoSize.location;
                    co5Var.d.m(qy5.e(fileLocation5), "50_50", co5Var.r, null);
                    co5Var.l0(true, false);
                    return;
                }
                co5Var.H = inputFile2;
                co5Var.I = inputFile;
                co5Var.J = videoSize;
                co5Var.K = str;
                co5Var.L = d;
                if (co5Var.N) {
                    co5Var.getMessagesController().S(co5Var.c.getText().toString(), co5Var.M, null, co5Var.R, co5Var.U, co5Var.W, co5Var.V, co5Var.Y, co5Var);
                }
                co5Var.l0(false, true);
                co5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) ez5Var).U2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((ata) ez5Var).m0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public hk1(nr2 nr2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = nr2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public hk1(bk5 bk5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = bk5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public hk1(ic2 ic2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ic2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public hk1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (ez5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
