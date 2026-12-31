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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bo1 implements qk, wf3, def, te, gr5, zab, p05, ujb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bo1(Object obj, long j, e eVar, Object obj2, byte b) {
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
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((wu1) obj3).c9((ArrayList) obj2, this.b, (ny9) obj, z, i);
                return;
            default:
                sca scaVar = (sca) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                ny9 ny9Var = (ny9) obj;
                if (z) {
                    hba B = hba.B(((e) scaVar.b).getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    pm.i3(new br7(scaVar, j, (byte) 2), 400L);
                    ny9Var.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        wu1 wu1Var = (wu1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        ?? tLMethod = new TLMethod();
        if (k1cVar != null) {
            tLMethod.file = k1cVar;
            tLMethod.flags |= 1;
        }
        if (k1cVar2 != null) {
            tLMethod.video = k1cVar2;
            int i = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i | 6;
        }
        if (dbdVar != null) {
            tLMethod.video_emoji_markup = dbdVar;
            tLMethod.flags |= 16;
        }
        wu1Var.getConnectionsManager().sendRequest(tLMethod, new ds2(wu1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(b93 b93Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        vf3 vf3Var = (vf3) this.c;
        switch (b) {
            case 1:
                return vf3Var.b.schedule(new tf3(vf3Var, (Runnable) obj2, b93Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return vf3Var.b.schedule(new uf3(vf3Var, (Callable) obj2, b93Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        zxa zxaVar = (zxa) this.c;
        q05 q05Var = (q05) this.d;
        nxc nxcVar = (nxc) this.e;
        if (q05Var.F1) {
            return;
        }
        zxaVar.a1(nxcVar, this.b, tL_textWithEntities, z, q05Var);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(t0c t0cVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        xt0 xt0Var = (xt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = q65.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        q65.b(eVar, this.b, t0cVar, twoStepVerificationActivity, xt0Var, null);
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        ur8 ur8Var = (ur8) this.c;
        bbb bbbVar = (bbb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (bbbVar.K) {
            String str2 = bbbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(ur8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                ur8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object l() {
        yb0 yb0Var = (yb0) this.c;
        Iterable iterable = (Iterable) this.d;
        qc0 qc0Var = (qc0) this.e;
        cw9 cw9Var = (cw9) yb0Var.c;
        cw9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(cw9.j(iterable));
            SQLiteDatabase a = cw9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    cw9Var.f(i, ci6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        cw9Var.d(new g02(((wj2) yb0Var.g).a() + this.b, qc0Var));
        return null;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                ed2 ed2Var = (ed2) obj3;
                Runnable runnable = (Runnable) obj;
                bh2 bh2Var = ((bh2[]) obj2)[0];
                if (bh2Var != null && bh2Var.b()) {
                    z = true;
                }
                rd5.m1(ed2Var, z, j, runnable);
                return;
            default:
                s8d s8dVar = (s8d) obj;
                ProfileActivity profileActivity = ((fw8) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = os2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (jl3) obj2, null, null)) {
                    wu1 wu1Var = new wu1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, s8dVar, null, wu1Var, true, null, null);
                    profileActivity.presentFragment(wu1Var, true);
                    return;
                }
                return;
        }
    }

    public bo1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public bo1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
