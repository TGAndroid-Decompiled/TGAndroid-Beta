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
public final class qo1 implements pj, cg3, bdc, nd, tr5, udb, qz4, omb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qo1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cw1 cw1Var = (cw1) this.c;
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
        cw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new nt2(cw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final vu2 vu2Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final bg3 bg3Var = (bg3) this.c;
        switch (b) {
            case 1:
                return bg3Var.b.schedule(new zf3(bg3Var, (Runnable) obj2, vu2Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return bg3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return bg3.this.a.submit(new zw2(callable, vu2Var, (byte) 29));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q0b q0bVar = (q0b) this.c;
        rz4 rz4Var = (rz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        q0bVar.getClass();
        if (rz4Var.B1) {
            return;
        }
        q0bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, rz4Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        pt0 pt0Var = (pt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = k55.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        k55.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, pt0Var, null);
    }

    @Override
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        tr8 tr8Var = (tr8) this.c;
        wdb wdbVar = (wdb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (wdbVar.K) {
            String str2 = wdbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(tr8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                tr8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object m() {
        za0 za0Var = (za0) this.c;
        Iterable iterable = (Iterable) this.d;
        rb0 rb0Var = (rb0) this.e;
        nx9 nx9Var = (nx9) za0Var.c;
        nx9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(nx9.g(iterable));
            SQLiteDatabase a = nx9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    nx9Var.e(i, ei6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        nx9Var.c(new i12(((fl2) za0Var.g).e() + this.b, rb0Var));
        return null;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                me2 me2Var = (me2) obj3;
                Runnable runnable = (Runnable) obj;
                ji2 ji2Var = ((ji2[]) obj2)[0];
                if (ji2Var != null && ji2Var.b()) {
                    z = true;
                }
                fd5.l1(me2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((mw8) obj3).b;
                profileActivity.N1 = true;
                Bundle k = zt2.k("scrollToTopOnResume", true);
                long j2 = -j;
                k.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(k, (sl3) obj2, null, null)) {
                    cw1 cw1Var = new cw1(k);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, cw1Var, true, null, null);
                    profileActivity.presentFragment(cw1Var, true);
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
                ((cw1) obj3).R8((ArrayList) obj2, this.b, (wz9) obj, z, i);
                return;
            default:
                gr7 gr7Var = (gr7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                wz9 wz9Var = (wz9) obj;
                if (z) {
                    dda B = dda.B(gr7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    pl.f3(new er7(gr7Var, j, (byte) 2), 400L);
                    wz9Var.dismiss();
                    return;
                }
                return;
        }
    }

    public qo1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public qo1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
