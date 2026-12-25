package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class el1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final h06 r;

    public el1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (h06) eVar;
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
        h06 h06Var = this.r;
        switch (b) {
            case 0:
                jl1 jl1Var = (jl1) h06Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    jl1Var.y = fileLocation;
                    jl1Var.H = photoSize.location;
                    jl1Var.e.m(tz5.e(fileLocation), "50_50", jl1Var.s, null);
                    jl1Var.p0(true, false);
                    return;
                }
                jl1Var.p0 = inputFile2;
                jl1Var.q0 = inputFile;
                jl1Var.r0 = videoSize;
                jl1Var.s0 = str;
                jl1Var.t0 = d;
                if (jl1Var.u0) {
                    ef efVar = jl1Var.y0;
                    if (efVar != null) {
                        try {
                            efVar.dismiss();
                            jl1Var.y0 = null;
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                    jl1Var.s0(false);
                    jl1Var.v0 = false;
                    jl1Var.o0();
                }
                jl1Var.p0(false, true);
                jl1Var.h.setImageDrawable(null);
                return;
            case 1:
                id2 id2Var = (id2) h06Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                id2Var.z0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    ge0 ge0Var = id2Var.e;
                    tz5 e2 = tz5.e(fileLocation2);
                    le0 le0Var = id2Var.r;
                    Object obj = id2Var.H0;
                    if (obj == null) {
                        obj = id2Var.B0;
                    }
                    ge0Var.m(e2, "50_50", le0Var, obj);
                    id2Var.g0.o(2131232062, uo6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (id2Var.W0 == null) {
                        id2Var.W0 = new vi9(2131623965, cn.M(50.0f), cn.M(50.0f), false, null);
                    }
                    id2Var.g0.e.setTranslationX(-cn.M(8.0f));
                    id2Var.g0.e.setAnimation(id2Var.W0);
                    id2Var.A0(true, false);
                    return;
                }
                int i = (id2Var.G0 > 0L ? 1 : (id2Var.G0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = id2Var.H0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = id2Var.H0.photo;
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
                        id2Var.getMessagesController().o4(id2Var.H0, true, false);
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
                    tLMethod_photos_uploadProfilePhoto.bot = id2Var.getMessagesController().u1(id2Var.H0);
                    tLMethod_photos_uploadProfilePhoto.flags |= 32;
                    id2Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new zc2(id2Var, (byte) 1));
                } else {
                    id2Var.getMessagesController().z(id2Var.A0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (id2Var.R0) {
                    try {
                        ef efVar2 = id2Var.b;
                        if (efVar2 != null && efVar2.isShowing()) {
                            id2Var.b.dismiss();
                            id2Var.b = null;
                        }
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                    }
                    id2Var.S0 = false;
                    id2Var.a.performClick();
                }
                id2Var.A0(false, true);
                return;
            case 2:
                os2 os2Var = (os2) h06Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                os2Var.K = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    os2Var.x.m(tz5.e(fileLocation3), "50_50", os2Var.I, os2Var.M);
                    os2Var.m0(true, false);
                } else {
                    os2Var.getMessagesController().z(os2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    os2Var.m0(false, true);
                }
                os2Var.e.j3.O(true);
                return;
            case 3:
                fl5 fl5Var = (fl5) h06Var;
                long j2 = fl5Var.e;
                ul5 ul5Var = fl5Var.f;
                k5 k5Var = ul5Var.m1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    fl5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    fl5Var.b = fileLocation4;
                    tz5 e4 = tz5.e(fileLocation4);
                    fl5Var.d = e4;
                    ul5Var.k1.A(e4, tz5.e(fl5Var.c));
                    cn.Z3(ul5Var.I1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_photos_uploadProfilePhoto2, new o34(fl5Var, str2, (byte) 10));
                    return;
                }
                cq7.w1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new w85(fl5Var, (byte) 11));
                return;
            case 4:
                fp5 fp5Var = (fp5) h06Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    fp5Var.x = fileLocation5;
                    fp5Var.y = photoSize.location;
                    fp5Var.d.m(tz5.e(fileLocation5), "50_50", fp5Var.r, null);
                    fp5Var.l0(true, false);
                    return;
                }
                fp5Var.H = inputFile2;
                fp5Var.I = inputFile;
                fp5Var.J = videoSize;
                fp5Var.K = str;
                fp5Var.L = d;
                if (fp5Var.N) {
                    fp5Var.getMessagesController().S(fp5Var.c.getText().toString(), fp5Var.M, null, fp5Var.R, fp5Var.U, fp5Var.W, fp5Var.V, fp5Var.Y, fp5Var);
                }
                fp5Var.l0(false, true);
                fp5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) h06Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((rta) h06Var).m0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public el1(os2 os2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = os2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public el1(fl5 fl5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = fl5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public el1(id2 id2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = id2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public el1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (h06) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
