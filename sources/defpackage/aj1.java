package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class aj1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final tr5 r;

    public aj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (tr5) eVar;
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
        tr5 tr5Var = this.r;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) tr5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ij1Var.E = fileLocation;
                    ij1Var.F = photoSize.location;
                    ij1Var.f.n(er5.e(fileLocation), "50_50", ij1Var.w, null);
                    ij1Var.j0(true, false);
                    return;
                }
                ij1Var.n0 = inputFile2;
                ij1Var.o0 = inputFile;
                ij1Var.p0 = videoSize;
                ij1Var.q0 = str;
                ij1Var.r0 = d;
                if (ij1Var.s0) {
                    qd qdVar = ij1Var.w0;
                    if (qdVar != null) {
                        try {
                            qdVar.dismiss();
                            ij1Var.w0 = null;
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                    ij1Var.m0(false);
                    ij1Var.t0 = false;
                    ij1Var.a.performClick();
                }
                ij1Var.j0(false, true);
                ij1Var.n.setImageDrawable(null);
                return;
            case 1:
                va2 va2Var = (va2) tr5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                va2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    kc0 kc0Var = va2Var.e;
                    er5 e2 = er5.e(fileLocation2);
                    pc0 pc0Var = va2Var.r;
                    Object obj = va2Var.D0;
                    if (obj == null) {
                        obj = va2Var.x0;
                    }
                    kc0Var.n(e2, "50_50", pc0Var, obj);
                    va2Var.c0.o(2131232055, qf6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (va2Var.S0 == null) {
                        va2Var.S0 = new l79(2131623965, pl.M(50.0f), pl.M(50.0f), false, null);
                    }
                    va2Var.c0.e.setTranslationX(-pl.M(8.0f));
                    va2Var.c0.e.setAnimation(va2Var.S0);
                    va2Var.s0(true, false);
                    return;
                }
                int i = (va2Var.C0 > 0L ? 1 : (va2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = va2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = va2Var.D0.photo;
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
                        va2Var.getMessagesController().j4(va2Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = va2Var.getMessagesController().q1(va2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    va2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new oa2(va2Var, (byte) 1));
                } else {
                    va2Var.getMessagesController().z(va2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (va2Var.N0) {
                    try {
                        qd qdVar2 = va2Var.b;
                        if (qdVar2 != null && qdVar2.isShowing()) {
                            va2Var.b.dismiss();
                            va2Var.b = null;
                        }
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                    }
                    va2Var.O0 = false;
                    va2Var.a.performClick();
                }
                va2Var.s0(false, true);
                return;
            case 2:
                op2 op2Var = (op2) tr5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                op2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    op2Var.x.n(er5.e(fileLocation3), "50_50", op2Var.F, op2Var.J);
                    op2Var.f0(true, false);
                } else {
                    op2Var.getMessagesController().z(op2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    op2Var.f0(false, true);
                }
                op2Var.e.g3.O(true);
                return;
            case 3:
                pc5 pc5Var = (pc5) tr5Var;
                long j2 = pc5Var.e;
                fd5 fd5Var = pc5Var.f;
                k5 k5Var = fd5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    pc5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    pc5Var.b = fileLocation4;
                    er5 e4 = er5.e(fileLocation4);
                    pc5Var.d = e4;
                    fd5Var.h1.A(e4, er5.e(pc5Var.c));
                    pl.X3(fd5Var.F1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new qy3(pc5Var, str2, (byte) 9));
                    return;
                }
                ah7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new vl4(pc5Var, (byte) 29));
                return;
            case 4:
                tg5 tg5Var = (tg5) tr5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    tg5Var.E = fileLocation5;
                    tg5Var.F = photoSize.location;
                    tg5Var.d.n(er5.e(fileLocation5), "50_50", tg5Var.r, null);
                    tg5Var.e0(true, false);
                    return;
                }
                tg5Var.G = inputFile2;
                tg5Var.H = inputFile;
                tg5Var.I = videoSize;
                tg5Var.J = str;
                tg5Var.K = d;
                if (tg5Var.M) {
                    tg5Var.getMessagesController().S(tg5Var.c.getText().toString(), tg5Var.L, null, tg5Var.Q, tg5Var.T, tg5Var.V, tg5Var.U, tg5Var.X, tg5Var);
                }
                tg5Var.e0(false, true);
                tg5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) tr5Var).C2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((gha) tr5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public aj1(op2 op2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = op2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public aj1(tr5 tr5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = tr5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public aj1(va2 va2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = va2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
