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
public final class fp1 implements vj, hg3, xec, td, hs5, sfb, e05, job {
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
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((gw1) obj3).R8((ArrayList) obj2, this.b, (o1a) obj, z, i);
                return;
            default:
                hs7 hs7Var = (hs7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                o1a o1aVar = (o1a) obj;
                if (z) {
                    vea B = vea.B(hs7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    ul.f3(new fs7(hs7Var, j, (byte) 2), 400L);
                    o1aVar.dismiss();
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
        gw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new rt2(gw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final bu9 bu9Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final gg3 gg3Var = (gg3) this.c;
        switch (b) {
            case 1:
                return gg3Var.b.schedule(new eg3(gg3Var, (Runnable) obj2, bu9Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return gg3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return gg3.this.a.submit(new dx2(callable, bu9Var, (byte) 29));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        m2b m2bVar = (m2b) this.c;
        f05 f05Var = (f05) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        m2bVar.getClass();
        if (f05Var.B1) {
            return;
        }
        m2bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, f05Var);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final Object f() {
        eb0 eb0Var = (eb0) this.c;
        Iterable iterable = (Iterable) this.d;
        wb0 wb0Var = (wb0) this.e;
        fz9 fz9Var = (fz9) eb0Var.c;
        fz9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(fz9.g(iterable));
            SQLiteDatabase a = fz9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    fz9Var.e(i, ti6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        fz9Var.c(new m12(((jl2) eb0Var.g).d() + this.b, wb0Var));
        return null;
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        jt8 jt8Var = (jt8) this.c;
        ufb ufbVar = (ufb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (ufbVar.K) {
            String str2 = ufbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(jt8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                jt8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final xj8 getCloseIntoObject() {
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
        ut0 ut0Var = (ut0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = y55.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        y55.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, ut0Var, null);
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                qe2 qe2Var = (qe2) obj3;
                Runnable runnable = (Runnable) obj;
                ni2 ni2Var = ((ni2[]) obj2)[0];
                if (ni2Var != null && ni2Var.b()) {
                    z = true;
                }
                td5.l1(qe2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((cy8) obj3).b;
                profileActivity.N1 = true;
                Bundle k = gu2.k("scrollToTopOnResume", true);
                long j2 = -j;
                k.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(k, (xl3) obj2, null, null)) {
                    gw1 gw1Var = new gw1(k);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, gw1Var, true, null, null);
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
    public final void I(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
