package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vq1 implements cl, qk3, jsc, we, l06, zrb, l75, c1c {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vq1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((yx1) obj3).Y8((ArrayList) obj2, this.b, (qca) obj, z, i);
                return;
            default:
                r18 r18Var = (r18) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                qca qcaVar = (qca) obj;
                if (z) {
                    eqa B = eqa.B(r18Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    cn.h3(new p18(r18Var, j, (byte) 2), 400L);
                    qcaVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        meb mebVar = (meb) this.c;
        m75 m75Var = (m75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (m75Var.E1) {
            return;
        }
        mebVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, m75Var);
    }

    @Override
    public final ScheduledFuture b(ew6 ew6Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        pk3 pk3Var = (pk3) this.c;
        switch (b) {
            case 1:
                return pk3Var.b.schedule(new nk3(pk3Var, (Runnable) obj2, ew6Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return pk3Var.b.schedule(new ok3(pk3Var, (Callable) obj2, ew6Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        yx1 yx1Var = (yx1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
        if (inputFile != null) {
            tLMethod_photos_uploadProfilePhoto.file = inputFile;
            tLMethod_photos_uploadProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tLMethod_photos_uploadProfilePhoto.video = inputFile2;
            int i = tLMethod_photos_uploadProfilePhoto.flags;
            tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
            tLMethod_photos_uploadProfilePhoto.flags = i | 6;
        }
        if (videoSize != null) {
            tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
            tLMethod_photos_uploadProfilePhoto.flags |= 16;
        }
        yx1Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new qw2(yx1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        nv0 nv0Var = (nv0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = ud5.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        ud5.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, nv0Var, null);
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        s39 s39Var = (s39) this.c;
        bsb bsbVar = (bsb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (bsbVar.K) {
            String str2 = bsbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(s39Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                s39Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object n() {
        vc0 vc0Var = (vc0) this.c;
        Iterable iterable = (Iterable) this.d;
        nd0 nd0Var = (nd0) this.e;
        daa daaVar = (daa) vc0Var.c;
        daaVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(daa.j(iterable));
            SQLiteDatabase a = daaVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    daaVar.f(i, mr6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        daaVar.d(new l32(((fo2) vc0Var.g).u() + this.b, nd0Var));
        return null;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                fh2 fh2Var = (fh2) obj3;
                Runnable runnable = (Runnable) obj;
                jl2 jl2Var = ((jl2[]) obj2)[0];
                if (jl2Var != null && jl2Var.b()) {
                    z = true;
                }
                yl5.m1(fh2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((k89) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = ax2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (gq3) obj2, null, null)) {
                    yx1 yx1Var = new yx1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, yx1Var, true, null, null);
                    profileActivity.presentFragment(yx1Var, true);
                    return;
                }
                return;
        }
    }

    public vq1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public vq1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
