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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class qt0 implements cac, af3, fe, NativeLifecycleLock.NativePointerCallable, j99, me7, uu9, sjb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public qt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        hm.c3(new vt0((rt8) this.c, this.b, tL_chatAdminRights, str, z, (bl3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((bg6) this.d).a;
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
            sQLiteDatabase.execSQL(um8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final void g(kz8 kz8Var) {
        ((f03) kz8Var.get()).d((String) this.c, this.b, (ob0) this.d);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.e7;
        profileActivity.A2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((au0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object k() {
        bb0 bb0Var = (bb0) this.c;
        wu9 wu9Var = (wu9) bb0Var.c;
        long e = ((wk2) bb0Var.g).e() + this.b;
        wu9Var.getClass();
        wu9Var.c(new h12(e, (tb0) this.d));
        return null;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                e33 e33Var = (e33) obj2;
                c61 c61Var = (c61) obj;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = ye7.t1(e33Var.a).k1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(e33Var.a).sendRequest(getgroupcallstreamrtmpurl, new c33(e33Var, c61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                jo1 jo1Var = new jo1(eVar, this.b, twoStepVerificationActivity, (rt0) obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = jo1Var;
                twoStepVerificationActivity.x0(new h35(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                db5 db5Var = (db5) obj2;
                e eVar2 = (e) db5Var.b2.N().getFragmentStack().get(db5Var.b2.N().getFragmentStack().size() - 1);
                ye7.t1(db5Var.n1.a).k(db5Var.a1(), (TLRPC.User) obj, null, eVar2, false, new ju(db5Var, j, (byte) 16), null);
                return;
            case 9:
                sxa sxaVar = (sxa) obj2;
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(sxaVar.a).sendRequest(deletestargift, new ta7(sxaVar, g, this.b, (byte) 16));
                return;
            default:
                rcb rcbVar = (rcb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                rcbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    rcbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                rcbVar.j(true);
                rcbVar.f(true);
                rcbVar.g(true);
                ieVar.dismiss();
                rcbVar.y.M = true;
                return;
        }
    }

    public qt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
