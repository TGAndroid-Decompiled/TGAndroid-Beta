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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jo1 implements hk, lf3, cac, fe, tp5, xab, zx4, sjb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jo1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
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
        TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
        if (inputFile != null) {
            tL_photos_uploadProfilePhoto.file = inputFile;
            tL_photos_uploadProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadProfilePhoto.video = inputFile2;
            int i = tL_photos_uploadProfilePhoto.flags;
            tL_photos_uploadProfilePhoto.video_start_ts = d;
            tL_photos_uploadProfilePhoto.flags = i | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
            tL_photos_uploadProfilePhoto.flags |= 16;
        }
        zv1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xs2(zv1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final jcd jcdVar) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final kf3 kf3Var = (kf3) this.c;
        switch (b) {
            case 1:
                return kf3Var.b.schedule(new if3(kf3Var, (Runnable) obj2, jcdVar, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return kf3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return kf3.this.a.submit(new ye3(callable, jcdVar, (byte) 1));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sxa sxaVar = (sxa) this.c;
        ay4 ay4Var = (ay4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        sxaVar.getClass();
        if (ay4Var.F1) {
            return;
        }
        sxaVar.e1(tL_starGiftUnique, this.b, tL_textWithEntities, z, ay4Var);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        ap8 ap8Var = (ap8) this.c;
        zab zabVar = (zab) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (zabVar.K) {
            String str2 = zabVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(ap8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                ap8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        rt0 rt0Var = (rt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = r35.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        r35.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, rt0Var, null);
    }

    @Override
    public final Object k() {
        bb0 bb0Var = (bb0) this.c;
        Iterable iterable = (Iterable) this.d;
        tb0 tb0Var = (tb0) this.e;
        wu9 wu9Var = (wu9) bb0Var.c;
        wu9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(wu9.g(iterable));
            SQLiteDatabase a = wu9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    wu9Var.e(i, bg6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        wu9Var.c(new h12(((wk2) bb0Var.g).e() + this.b, tb0Var));
        return null;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                be2 be2Var = (be2) obj3;
                Runnable runnable = (Runnable) obj;
                ai2 ai2Var = ((ai2[]) obj2)[0];
                if (ai2Var != null && ai2Var.b()) {
                    z = true;
                }
                db5.r1(be2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((rt8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = ht2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (bl3) obj2, null, null)) {
                    zv1 zv1Var = new zv1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, zv1Var, true, null, null);
                    profileActivity.presentFragment(zv1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((zv1) this.c).S8((ArrayList) this.d, this.b, (ex9) this.e, z, i);
    }

    public jo1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public jo1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
    public final void H(float f) {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
