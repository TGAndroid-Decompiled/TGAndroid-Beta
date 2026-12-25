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
public final class lv0 implements arc, dk3, we, NativeLifecycleLock.NativePointerCallable, jn9, qp7, b9a, vzb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public lv0(Object obj, long j, Object obj2, byte b) {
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
        cn.g3(new qv0((n79) this.c, this.b, tL_chatAdminRights, str, z, (eq3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((jr6) this.d).a;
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
            sQLiteDatabase.execSQL(k09.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
        ((vv0) this.c).x0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(od9 od9Var) {
        ((w33) od9Var.get()).d((String) this.c, this.b, (id0) this.d);
    }

    @Override
    public final Object n() {
        vc0 vc0Var = (vc0) this.c;
        d9a d9aVar = (d9a) vc0Var.c;
        long u = ((do2) vc0Var.g).u() + this.b;
        d9aVar.getClass();
        d9aVar.d(new j32(u, (nd0) this.d));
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
                w63 w63Var = (w63) obj2;
                d81 d81Var = (d81) obj;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                    tLMethod_phone_getGroupCallStreamRtmpUrl.peer = cq7.w1(w63Var.a).n1(j);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(w63Var.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new u63(w63Var, d81Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                tq1 tq1Var = new tq1(eVar, this.b, twoStepVerificationActivity, (mv0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = tq1Var;
                twoStepVerificationActivity.F0(new id5(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                ul5 ul5Var = (ul5) obj2;
                e eVar2 = (e) ul5Var.a2.O().getFragmentStack().get(ul5Var.a2.O().getFragmentStack().size() - 1);
                cq7.w1(ul5Var.m1.a).k(ul5Var.V0(), (TLRPC.User) obj, null, eVar2, false, new jv(ul5Var, j, (byte) 17), null);
                return;
            case 9:
                ndb ndbVar = (ndb) obj2;
                j31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_payments_deleteStarGift tLMethod_payments_deleteStarGift = new TLMethod_payments_deleteStarGift();
                tLMethod_payments_deleteStarGift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_deleteStarGift, new rl7(ndbVar, h, this.b, (byte) 16));
                return;
            default:
                ssb ssbVar = (ssb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ssbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ssbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                ssbVar.j(true);
                ssbVar.f(true);
                ssbVar.g(true);
                efVar.dismiss();
                ssbVar.y.P = true;
                return;
        }
    }

    public lv0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
