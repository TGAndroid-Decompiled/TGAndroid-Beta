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
public final class fp1 implements ok, nh3, y5f, re, pu5, dib, f35, frb {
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
    public final boolean B() {
        return false;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((yv1) obj3).c9((ArrayList) obj2, this.b, (l4a) obj, z, i);
                return;
            default:
                ov7 ov7Var = (ov7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                l4a l4aVar = (l4a) obj;
                if (z) {
                    oha B = oha.B(ov7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    nm.i3(new iv7(ov7Var, j, (byte) 0), 400L);
                    l4aVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final ScheduledFuture a(be3 be3Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        mh3 mh3Var = (mh3) this.c;
        switch (b) {
            case 1:
                return mh3Var.b.schedule(new kh3(mh3Var, (Runnable) obj2, be3Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return mh3Var.b.schedule(new lh3(mh3Var, (Callable) obj2, be3Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        v4b v4bVar = (v4b) this.c;
        g35 g35Var = (g35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (g35Var.F1) {
            return;
        }
        v4bVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, g35Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void f(p5c p5cVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        iu0 iu0Var = (iu0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = l95.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        l95.b(eVar, this.b, p5cVar, twoStepVerificationActivity, iu0Var, null);
    }

    @Override
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Object h() {
        dc0 dc0Var = (dc0) this.c;
        Iterable iterable = (Iterable) this.d;
        vc0 vc0Var = (vc0) this.e;
        a2a a2aVar = (a2a) dc0Var.c;
        a2aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(a2a.j(iterable));
            SQLiteDatabase a = a2aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    a2aVar.f(i, tl6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        a2aVar.d(new k12(((jl2) dc0Var.g).f() + this.b, vc0Var));
        return null;
    }

    @Override
    public final Bitmap k(BitmapFactory.Options options) {
        tw8 tw8Var = (tw8) this.c;
        fib fibVar = (fib) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (fibVar.K) {
            String str2 = fibVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(tw8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                tw8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        yv1 yv1Var = (yv1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        ?? tLMethod = new TLMethod();
        if (g6cVar != null) {
            tLMethod.file = g6cVar;
            tLMethod.flags |= 1;
        }
        if (g6cVar2 != null) {
            tLMethod.video = g6cVar2;
            int i = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i | 6;
        }
        if (videoSize != null) {
            tLMethod.video_emoji_markup = videoSize;
            tLMethod.flags |= 16;
        }
        yv1Var.getConnectionsManager().sendRequest(tLMethod, new ut2(yv1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                oe2 oe2Var = (oe2) obj3;
                Runnable runnable = (Runnable) obj;
                oi2 oi2Var = ((oi2[]) obj2)[0];
                if (oi2Var != null && oi2Var.b()) {
                    z = true;
                }
                og5.m1(oe2Var, z, j, runnable);
                return;
            default:
                k2d k2dVar = (k2d) obj;
                ProfileActivity profileActivity = ((h19) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = eu2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (an3) obj2, null, null)) {
                    yv1 yv1Var = new yv1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, k2dVar, null, yv1Var, true, null, null);
                    profileActivity.presentFragment(yv1Var, true);
                    return;
                }
                return;
        }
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
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void W(boolean z, boolean z2) {
    }
}
