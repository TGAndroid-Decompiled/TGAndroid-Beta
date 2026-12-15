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
public final class fp1 implements bk, xg3, chc, vd, fu5, uhb, x15, mqb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fp1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((gw1) obj3).O8((ArrayList) obj2, this.b, (g3a) obj, z, i);
                return;
            default:
                yt7 yt7Var = (yt7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                g3a g3aVar = (g3a) obj;
                if (z) {
                    nga B = nga.B(yt7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    bm.g3(new wt7(yt7Var, j, (byte) 2), 400L);
                    g3aVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gw1 gw1Var = (gw1) this.c;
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
        gw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new hu2(gw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final ui9 ui9Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final wg3 wg3Var = (wg3) this.c;
        switch (b) {
            case 1:
                return wg3Var.b.schedule(new ug3(wg3Var, (Runnable) obj2, ui9Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return wg3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return wg3.this.a.submit(new ty2(callable, ui9Var, (byte) 28));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p4b p4bVar = (p4b) this.c;
        y15 y15Var = (y15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (y15Var.B1) {
            return;
        }
        p4bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, y15Var);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        gv8 gv8Var = (gv8) this.c;
        whb whbVar = (whb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (whbVar.K) {
            String str2 = whbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(gv8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                gv8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final vl8 getCloseIntoObject() {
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
        zt0 zt0Var = (zt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = s75.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        s75.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, zt0Var, null);
    }

    @Override
    public final Object m() {
        kb0 kb0Var = (kb0) this.c;
        Iterable iterable = (Iterable) this.d;
        cc0 cc0Var = (cc0) this.e;
        x0a x0aVar = (x0a) kb0Var.c;
        x0aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(x0a.g(iterable));
            SQLiteDatabase a = x0aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    x0aVar.e(i, tk6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        x0aVar.c(new m12(((zl2) kb0Var.g).c() + this.b, cc0Var));
        return null;
    }

    @Override
    public final void o(de deVar, int i) {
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
                sf5.l1(ze2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((a09) obj3).b;
                profileActivity.N1 = true;
                Bundle j2 = zu2.j("scrollToTopOnResume", true);
                long j3 = -j;
                j2.putLong("chat_id", j3);
                if (profileActivity.getMessagesController().C(j2, (nm3) obj2, null, null)) {
                    gw1 gw1Var = new gw1(j2);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j3, user, null, gw1Var, true, null, null);
                    profileActivity.presentFragment(gw1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public fp1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public fp1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
