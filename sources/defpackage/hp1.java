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
public final class hp1 implements ak, lg3, jfc, ud, kt5, igb, i15, bpb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hp1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hw1 hw1Var = (hw1) this.c;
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
        hw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new vt2(hw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final a55 a55Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final kg3 kg3Var = (kg3) this.c;
        switch (b) {
            case 1:
                return kg3Var.b.schedule(new ig3(kg3Var, (Runnable) obj2, a55Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return kg3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return kg3.this.a.submit(new fg3(callable, a55Var, (byte) 0));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d3b d3bVar = (d3b) this.c;
        j15 j15Var = (j15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (j15Var.B1) {
            return;
        }
        d3bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, j15Var);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final vk8 getCloseIntoObject() {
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
        boolean[] zArr = c75.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        c75.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, zt0Var, null);
    }

    @Override
    public final Object j() {
        jb0 jb0Var = (jb0) this.c;
        Iterable iterable = (Iterable) this.d;
        bc0 bc0Var = (bc0) this.e;
        rz9 rz9Var = (rz9) jb0Var.c;
        rz9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(rz9.g(iterable));
            SQLiteDatabase a = rz9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    rz9Var.e(i, xj6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        rz9Var.c(new m12(((nl2) jb0Var.g).d() + this.b, bc0Var));
        return null;
    }

    @Override
    public final Bitmap k(BitmapFactory.Options options) {
        gu8 gu8Var = (gu8) this.c;
        kgb kgbVar = (kgb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (kgbVar.K) {
            String str2 = kgbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(gu8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                gu8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                te2 te2Var = (te2) obj3;
                Runnable runnable = (Runnable) obj;
                ri2 ri2Var = ((ri2[]) obj2)[0];
                if (ri2Var != null && ri2Var.b()) {
                    z = true;
                }
                xe5.l1(te2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((zy8) obj3).b;
                profileActivity.N1 = true;
                Bundle k = ku2.k("scrollToTopOnResume", true);
                long j2 = -j;
                k.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(k, (am3) obj2, null, null)) {
                    hw1 hw1Var = new hw1(k);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, hw1Var, true, null, null);
                    profileActivity.presentFragment(hw1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((hw1) obj3).S8((ArrayList) obj2, this.b, (a2a) obj, z, i);
                return;
            default:
                bt7 bt7Var = (bt7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                a2a a2aVar = (a2a) obj;
                if (z) {
                    ifa B = ifa.B(bt7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    am.g3(new zs7(bt7Var, j, (byte) 2), 400L);
                    a2aVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public hp1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public hp1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
