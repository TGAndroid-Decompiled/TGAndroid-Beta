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
public final class cp1 implements bk, ug3, bkc, vd, uu5, fkb, j25, ftb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cp1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((zv1) obj3).Q8((ArrayList) obj2, this.b, (g5a) obj, z, i);
                return;
            default:
                hv7 hv7Var = (hv7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                g5a g5aVar = (g5a) obj;
                if (z) {
                    pia B = pia.B(hv7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    bm.h3(new fv7(hv7Var, j, (byte) 2), 400L);
                    g5aVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        zv1 zv1Var = (zv1) this.c;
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
        zv1Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new fu2(zv1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(mnd mndVar) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        tg3 tg3Var = (tg3) this.c;
        switch (b) {
            case 1:
                return tg3Var.b.schedule(new rg3(tg3Var, (Runnable) obj2, mndVar, (byte) 1), j, (TimeUnit) obj);
            default:
                return tg3Var.b.schedule(new sg3(tg3Var, (Callable) obj2, mndVar, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        o6b o6bVar = (o6b) this.c;
        k25 k25Var = (k25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (k25Var.B1) {
            return;
        }
        o6bVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, k25Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final rn8 getCloseIntoObject() {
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
        vt0 vt0Var = (vt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = f85.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        f85.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, vt0Var, null);
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        cx8 cx8Var = (cx8) this.c;
        hkb hkbVar = (hkb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (hkbVar.K) {
            String str2 = hkbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(cx8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                cx8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object n() {
        kb0 kb0Var = (kb0) this.c;
        Iterable iterable = (Iterable) this.d;
        cc0 cc0Var = (cc0) this.e;
        w2a w2aVar = (w2a) kb0Var.c;
        w2aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(w2a.h(iterable));
            SQLiteDatabase a = w2aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    w2aVar.f(i, kl6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        w2aVar.d(new f12(((zl2) kb0Var.g).d() + this.b, cc0Var));
        return null;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                ze2 ze2Var = (ze2) obj3;
                Runnable runnable = (Runnable) obj;
                dj2 dj2Var = ((dj2[]) obj2)[0];
                if (dj2Var != null && dj2Var.b()) {
                    z = true;
                }
                jg5.m1(ze2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((t19) obj3).b;
                profileActivity.N1 = true;
                Bundle j2 = xu2.j("scrollToTopOnResume", true);
                long j3 = -j;
                j2.putLong("chat_id", j3);
                if (profileActivity.getMessagesController().C(j2, (om3) obj2, null, null)) {
                    zv1 zv1Var = new zv1(j2);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j3, user, null, zv1Var, true, null, null);
                    profileActivity.presentFragment(zv1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    public cp1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public cp1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
