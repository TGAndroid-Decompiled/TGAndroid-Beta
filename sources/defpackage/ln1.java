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
public final class ln1 implements gj, le3, s9c, ed, xo5, pab, dx4, ijb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ln1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cv1 cv1Var = (cv1) this.c;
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
        cv1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new as2(cv1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final wbd wbdVar) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final ke3 ke3Var = (ke3) this.c;
        switch (b) {
            case 1:
                return ke3Var.b.schedule(new ie3(ke3Var, (Runnable) obj2, wbdVar, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return ke3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return ke3.this.a.submit(new fe3(callable, wbdVar, (byte) 0));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        kxa kxaVar = (kxa) this.c;
        ex4 ex4Var = (ex4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kxaVar.getClass();
        if (ex4Var.F1) {
            return;
        }
        kxaVar.e1(tL_starGiftUnique, this.b, tL_textWithEntities, z, ex4Var);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        ro8 ro8Var = (ro8) this.c;
        rab rabVar = (rab) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (rabVar.K) {
            String str2 = rabVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(ro8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                ro8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final ff8 getCloseIntoObject() {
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
        qs0 qs0Var = (qs0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = w25.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        w25.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, qs0Var, null);
    }

    @Override
    public final Object j() {
        ba0 ba0Var = (ba0) this.c;
        Iterable iterable = (Iterable) this.d;
        ta0 ta0Var = (ta0) this.e;
        mu9 mu9Var = (mu9) ba0Var.c;
        mu9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(mu9.g(iterable));
            SQLiteDatabase a = mu9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    mu9Var.e(i, gf6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        mu9Var.c(new l02(((xj2) ba0Var.g).e() + this.b, ta0Var));
        return null;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                dd2 dd2Var = (dd2) obj3;
                Runnable runnable = (Runnable) obj;
                bh2 bh2Var = ((bh2[]) obj2)[0];
                if (bh2Var != null && bh2Var.b()) {
                    z = true;
                }
                ha5.r1(dd2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((it8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = ks2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (dk3) obj2, null, null)) {
                    cv1 cv1Var = new cv1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, cv1Var, true, null, null);
                    profileActivity.presentFragment(cv1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((cv1) obj3).R8((ArrayList) obj2, this.b, (ww9) obj, z, i);
                return;
            default:
                go7 go7Var = (go7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                ww9 ww9Var = (ww9) obj;
                if (z) {
                    eaa B = eaa.B(go7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    gl.e3(new eo7(go7Var, j, (byte) 2), 400L);
                    ww9Var.dismiss();
                    return;
                }
                return;
        }
    }

    public ln1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ln1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void G(float f) {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}
