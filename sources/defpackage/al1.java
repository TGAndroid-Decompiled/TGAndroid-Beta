package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class al1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final d06 r;

    public al1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (d06) eVar;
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
        d06 d06Var = this.r;
        switch (b) {
            case 0:
                fl1 fl1Var = (fl1) d06Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    fl1Var.y = fileLocation;
                    fl1Var.H = photoSize.location;
                    fl1Var.e.m(oz5.e(fileLocation), "50_50", fl1Var.s, null);
                    fl1Var.q0(true, false);
                    return;
                }
                fl1Var.p0 = inputFile2;
                fl1Var.q0 = inputFile;
                fl1Var.r0 = videoSize;
                fl1Var.s0 = str;
                fl1Var.t0 = d;
                if (fl1Var.u0) {
                    df dfVar = fl1Var.y0;
                    if (dfVar != null) {
                        try {
                            dfVar.dismiss();
                            fl1Var.y0 = null;
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                    fl1Var.t0(false);
                    fl1Var.v0 = false;
                    fl1Var.p0();
                }
                fl1Var.q0(false, true);
                fl1Var.h.setImageDrawable(null);
                return;
            case 1:
                cd2 cd2Var = (cd2) d06Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                cd2Var.z0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    ee0 ee0Var = cd2Var.e;
                    oz5 e2 = oz5.e(fileLocation2);
                    je0 je0Var = cd2Var.r;
                    Object obj = cd2Var.H0;
                    if (obj == null) {
                        obj = cd2Var.B0;
                    }
                    ee0Var.m(e2, "50_50", je0Var, obj);
                    cd2Var.g0.o(2131232062, qo6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (cd2Var.W0 == null) {
                        cd2Var.W0 = new qj9(2131623965, an.M(50.0f), an.M(50.0f), false, null);
                    }
                    cd2Var.g0.e.setTranslationX(-an.M(8.0f));
                    cd2Var.g0.e.setAnimation(cd2Var.W0);
                    cd2Var.A0(true, false);
                    return;
                }
                int i = (cd2Var.G0 > 0L ? 1 : (cd2Var.G0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = cd2Var.H0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = cd2Var.H0.photo;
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
                        cd2Var.getMessagesController().p4(cd2Var.H0, true, false);
                    }
                    ?? tLMethod = new TLMethod();
                    if (inputFile3 != null) {
                        tLMethod.file = inputFile3;
                        tLMethod.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod.video = inputFile4;
                        int i2 = tLMethod.flags;
                        tLMethod.video_start_ts = d2;
                        tLMethod.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod.video_emoji_markup = videoSize2;
                        tLMethod.flags |= 16;
                    }
                    tLMethod.bot = cd2Var.getMessagesController().u1(cd2Var.H0);
                    tLMethod.flags |= 32;
                    cd2Var.getConnectionsManager().sendRequest(tLMethod, new tc2(cd2Var, (byte) 1));
                } else {
                    cd2Var.getMessagesController().z(cd2Var.A0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (cd2Var.R0) {
                    try {
                        df dfVar2 = cd2Var.b;
                        if (dfVar2 != null && dfVar2.isShowing()) {
                            cd2Var.b.dismiss();
                            cd2Var.b = null;
                        }
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                    }
                    cd2Var.S0 = false;
                    cd2Var.a.performClick();
                }
                cd2Var.A0(false, true);
                return;
            case 2:
                is2 is2Var = (is2) d06Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                is2Var.K = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    is2Var.x.m(oz5.e(fileLocation3), "50_50", is2Var.I, is2Var.M);
                    is2Var.n0(true, false);
                } else {
                    is2Var.getMessagesController().z(is2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    is2Var.n0(false, true);
                }
                is2Var.e.j3.O(true);
                return;
            case 3:
                al5 al5Var = (al5) d06Var;
                long j2 = al5Var.e;
                pl5 pl5Var = al5Var.f;
                k5 k5Var = pl5Var.m1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    al5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    al5Var.b = fileLocation4;
                    oz5 e4 = oz5.e(fileLocation4);
                    al5Var.d = e4;
                    pl5Var.k1.A(e4, oz5.e(al5Var.c));
                    an.a4(pl5Var.I1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    ?? tLMethod2 = new TLMethod();
                    if (inputFile7 != null) {
                        tLMethod2.file = inputFile7;
                        tLMethod2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tLMethod2.video = inputFile8;
                        int i4 = tLMethod2.flags;
                        tLMethod2.video_start_ts = d3;
                        tLMethod2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tLMethod2.video_emoji_markup = videoSize4;
                        tLMethod2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod2, new l34(al5Var, str2, (byte) 10));
                    return;
                }
                kq7.w1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new lb5(al5Var, (byte) 9));
                return;
            case 4:
                ap5 ap5Var = (ap5) d06Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    ap5Var.x = fileLocation5;
                    ap5Var.y = photoSize.location;
                    ap5Var.d.m(oz5.e(fileLocation5), "50_50", ap5Var.r, null);
                    ap5Var.m0(true, false);
                    return;
                }
                ap5Var.H = inputFile2;
                ap5Var.I = inputFile;
                ap5Var.J = videoSize;
                ap5Var.K = str;
                ap5Var.L = d;
                if (ap5Var.N) {
                    ap5Var.getMessagesController().S(ap5Var.c.getText().toString(), ap5Var.M, null, ap5Var.R, ap5Var.U, ap5Var.W, ap5Var.V, ap5Var.Y, ap5Var);
                }
                ap5Var.m0(false, true);
                ap5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) d06Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((jua) d06Var).n0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public al1(is2 is2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = is2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public al1(al5 al5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = al5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public al1(cd2 cd2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = cd2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public al1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (d06) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
