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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pq1 implements bl, ik3, nbe, ve, d06, srb, f75, v0c {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pq1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((rx1) obj3).c9((ArrayList) obj2, this.b, (ica) obj, z, i);
                return;
            default:
                m18 m18Var = (m18) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                ica icaVar = (ica) obj;
                if (z) {
                    wpa B = wpa.B(m18Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    an.i3(new k18(m18Var, j, (byte) 2), 400L);
                    icaVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        geb gebVar = (geb) this.c;
        g75 g75Var = (g75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (g75Var.F1) {
            return;
        }
        gebVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, g75Var);
    }

    @Override
    public final ScheduledFuture b(hk3 hk3Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        gk3 gk3Var = (gk3) this.c;
        switch (b) {
            case 1:
                return gk3Var.b.schedule(new ek3(gk3Var, (Runnable) obj2, hk3Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return gk3Var.b.schedule(new fk3(gk3Var, (Callable) obj2, hk3Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        rx1 rx1Var = (rx1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        ?? tLMethod = new TLMethod();
        if (inputFile != null) {
            tLMethod.file = inputFile;
            tLMethod.flags |= 1;
        }
        if (inputFile2 != null) {
            tLMethod.video = inputFile2;
            int i = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i | 6;
        }
        if (videoSize != null) {
            tLMethod.video_emoji_markup = videoSize;
            tLMethod.flags |= 16;
        }
        rx1Var.getConnectionsManager().sendRequest(tLMethod, new iw2(rx1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final void e(d4c d4cVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        iv0 iv0Var = (iv0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = nd5.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        nd5.b(eVar, this.b, d4cVar, twoStepVerificationActivity, iv0Var, null);
    }

    @Override
    public final Object f() {
        tc0 tc0Var = (tc0) this.c;
        Iterable iterable = (Iterable) this.d;
        ld0 ld0Var = (ld0) this.e;
        w9a w9aVar = (w9a) tc0Var.c;
        w9aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(w9a.j(iterable));
            SQLiteDatabase a = w9aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    w9aVar.f(i, fr6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        w9aVar.d(new e32(((xn2) tc0Var.g).t() + this.b, ld0Var));
        return null;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        n39 n39Var = (n39) this.c;
        urb urbVar = (urb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (urbVar.K) {
            String str2 = urbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(n39Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                n39Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                wg2 wg2Var = (wg2) obj3;
                Runnable runnable = (Runnable) obj;
                al2 al2Var = ((al2[]) obj2)[0];
                if (al2Var != null && al2Var.b()) {
                    z = true;
                }
                pl5.m1(wg2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((i89) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = sw2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (zp3) obj2, null, null)) {
                    rx1 rx1Var = new rx1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, rx1Var, true, null, null);
                    profileActivity.presentFragment(rx1Var, true);
                    return;
                }
                return;
        }
    }

    public pq1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public pq1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
    public final void L(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
