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
public final class ip1 implements ok, mh3, g2f, re, nu5, igb, e35, xob {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ip1(Object obj, long j, e eVar, Object obj2, byte b) {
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
                ((yv1) obj3).c9((ArrayList) obj2, this.b, (q2a) obj, z, i);
                return;
            default:
                gu7 gu7Var = (gu7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                q2a q2aVar = (q2a) obj;
                if (z) {
                    vfa B = vfa.B(gu7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    nm.i3(new eu7(gu7Var, j, (byte) 2), 400L);
                    q2aVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final ScheduledFuture a(ae3 ae3Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        lh3 lh3Var = (lh3) this.c;
        switch (b) {
            case 1:
                return lh3Var.b.schedule(new jh3(lh3Var, (Runnable) obj2, ae3Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return lh3Var.b.schedule(new kh3(lh3Var, (Callable) obj2, ae3Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        c3b c3bVar = (c3b) this.c;
        f35 f35Var = (f35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (f35Var.F1) {
            return;
        }
        c3bVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, f35Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void f(y2c y2cVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        iu0 iu0Var = (iu0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = k95.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        k95.b(eVar, this.b, y2cVar, twoStepVerificationActivity, iu0Var, null);
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        av8 av8Var = (av8) this.c;
        kgb kgbVar = (kgb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (kgbVar.K) {
            String str2 = kgbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(av8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                av8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final ol8 getCloseIntoObject() {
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
        h0a h0aVar = (h0a) dc0Var.c;
        h0aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(h0a.j(iterable));
            SQLiteDatabase a = h0aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    h0aVar.f(i, yk6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        h0aVar.d(new j12(((il2) dc0Var.g).f() + this.b, vc0Var));
        return null;
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        yv1 yv1Var = (yv1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (p3cVar == null && p3cVar2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        ?? tLMethod = new TLMethod();
        if (p3cVar != null) {
            tLMethod.file = p3cVar;
            tLMethod.flags |= 1;
        }
        if (p3cVar2 != null) {
            tLMethod.video = p3cVar2;
            int i = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i | 6;
        }
        if (videoSize != null) {
            tLMethod.video_emoji_markup = videoSize;
            tLMethod.flags |= 16;
        }
        yv1Var.getConnectionsManager().sendRequest(tLMethod, new tt2(yv1Var, fileLocationArr, str, fileLocationArr2, this.b));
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
                ne2 ne2Var = (ne2) obj3;
                Runnable runnable = (Runnable) obj;
                ni2 ni2Var = ((ni2[]) obj2)[0];
                if (ni2Var != null && ni2Var.b()) {
                    z = true;
                }
                mg5.m1(ne2Var, z, j, runnable);
                return;
            default:
                qzc qzcVar = (qzc) obj;
                ProfileActivity profileActivity = ((qz8) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = du2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (zm3) obj2, null, null)) {
                    yv1 yv1Var = new yv1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, qzcVar, null, yv1Var, true, null, null);
                    profileActivity.presentFragment(yv1Var, true);
                    return;
                }
                return;
        }
    }

    public ip1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ip1(Object obj, Object obj2, Object obj3, long j, byte b) {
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
    public final void V(boolean z, boolean z2) {
    }
}
