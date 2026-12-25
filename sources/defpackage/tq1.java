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
public final class tq1 implements cl, ok3, arc, we, h06, arb, i75, vzb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tq1(Object obj, long j, e eVar, Object obj2, byte b) {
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
                ((wx1) obj3).Z8((ArrayList) obj2, this.b, (qba) obj, z, i);
                return;
            default:
                d18 d18Var = (d18) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                qba qbaVar = (qba) obj;
                if (z) {
                    epa B = epa.B(d18Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    cn.h3(new b18(d18Var, j, (byte) 2), 400L);
                    qbaVar.dismiss();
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
        ndb ndbVar = (ndb) this.c;
        j75 j75Var = (j75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (j75Var.F1) {
            return;
        }
        ndbVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, j75Var);
    }

    @Override
    public final ScheduledFuture b(bw6 bw6Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        nk3 nk3Var = (nk3) this.c;
        switch (b) {
            case 1:
                return nk3Var.b.schedule(new lk3(nk3Var, (Runnable) obj2, bw6Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return nk3Var.b.schedule(new mk3(nk3Var, (Callable) obj2, bw6Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        wx1 wx1Var = (wx1) this.c;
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
        wx1Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ow2(wx1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final dt8 getCloseIntoObject() {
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
        mv0 mv0Var = (mv0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = qd5.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        qd5.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, mv0Var, null);
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        s29 s29Var = (s29) this.c;
        crb crbVar = (crb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (crbVar.K) {
            String str2 = crbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(s29Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                s29Var.invalidate();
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
        d9a d9aVar = (d9a) vc0Var.c;
        d9aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(d9a.j(iterable));
            SQLiteDatabase a = d9aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    d9aVar.f(i, jr6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        d9aVar.d(new j32(((do2) vc0Var.g).u() + this.b, nd0Var));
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
                dh2 dh2Var = (dh2) obj3;
                Runnable runnable = (Runnable) obj;
                hl2 hl2Var = ((hl2[]) obj2)[0];
                if (hl2Var != null && hl2Var.b()) {
                    z = true;
                }
                ul5.m1(dh2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((n79) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = yw2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (eq3) obj2, null, null)) {
                    wx1 wx1Var = new wx1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, wx1Var, true, null, null);
                    profileActivity.presentFragment(wx1Var, true);
                    return;
                }
                return;
        }
    }

    public tq1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public tq1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
