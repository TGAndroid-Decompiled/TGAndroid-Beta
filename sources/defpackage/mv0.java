package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_deleteStarGift;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class mv0 implements jsc, fk3, we, NativeLifecycleLock.NativePointerCallable, jo9, dq7, baa, c1c {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public mv0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        cn.g3(new rv0((k89) this.c, this.b, tL_chatAdminRights, str, z, (gq3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((mr6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            if (rawQuery.getCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            rawQuery.close();
            long j = this.b;
            if (!z) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("log_source", str);
                contentValues.put("reason", Integer.valueOf(b));
                contentValues.put("events_dropped_count", Long.valueOf(j));
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                return null;
            }
            sQLiteDatabase.execSQL(j19.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((wv0) this.c).x0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(ne9 ne9Var) {
        ((y33) ne9Var.get()).d((String) this.c, this.b, (id0) this.d);
    }

    @Override
    public final Object n() {
        vc0 vc0Var = (vc0) this.c;
        daa daaVar = (daa) vc0Var.c;
        long u = ((fo2) vc0Var.g).u() + this.b;
        daaVar.getClass();
        daaVar.d(new l32(u, (nd0) this.d));
        return null;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                y63 y63Var = (y63) obj2;
                f81 f81Var = (f81) obj;
                if (!f81Var.U) {
                    f81Var.setLoading(true);
                    TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                    tLMethod_phone_getGroupCallStreamRtmpUrl.peer = pq7.v1(y63Var.a).m1(j);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(y63Var.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new w63(y63Var, f81Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                vq1 vq1Var = new vq1(eVar, this.b, twoStepVerificationActivity, (nv0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = vq1Var;
                twoStepVerificationActivity.F0(new ld5(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                yl5 yl5Var = (yl5) obj2;
                e eVar2 = (e) yl5Var.a2.O().getFragmentStack().get(yl5Var.a2.O().getFragmentStack().size() - 1);
                pq7.v1(yl5Var.m1.a).k(yl5Var.V0(), (TLRPC.User) obj, null, eVar2, false, new jv(yl5Var, j, (byte) 17), null);
                return;
            case 9:
                meb mebVar = (meb) obj2;
                l31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_payments_deleteStarGift tLMethod_payments_deleteStarGift = new TLMethod_payments_deleteStarGift();
                tLMethod_payments_deleteStarGift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_deleteStarGift, new im7(mebVar, h, this.b, (byte) 16));
                return;
            default:
                rtb rtbVar = (rtb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                rtbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    rtbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                rtbVar.j(true);
                rtbVar.f(true);
                rtbVar.g(true);
                efVar.dismiss();
                rtbVar.y.P = true;
                return;
        }
    }

    public mv0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
