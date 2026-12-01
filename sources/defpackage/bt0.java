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
public final class bt0 implements bcc, xe3, ed, NativeLifecycleLock.NativePointerCallable, fb9, tf7, rw9, rlb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public bt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        gl.d3(new gt0((rv8) this.c, this.b, tL_chatAdminRights, str, z, (yk3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((ih6) this.d).a;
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
            sQLiteDatabase.execSQL(vo8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final void f(k19 k19Var) {
        ((d03) k19Var.get()).d((String) this.c, this.b, (ya0) this.d);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mt0) this.c).o0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.Z6;
        profileActivity.x2(context, this.b, view, i, f, f2);
    }

    @Override
    public final Object n() {
        la0 la0Var = (la0) this.c;
        tw9 tw9Var = (tw9) la0Var.c;
        long e = ((rk2) la0Var.g).e() + this.b;
        tw9Var.getClass();
        tw9Var.c(new u02(e, (db0) this.d));
        return null;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                c33 c33Var = (c33) obj2;
                o51 o51Var = (o51) obj;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = fg7.s1(c33Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(c33Var.a).sendRequest(getgroupcallstreamrtmpurl, new a33(c33Var, o51Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                xn1 xn1Var = new xn1(eVar, this.b, twoStepVerificationActivity, (ct0) obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = xn1Var;
                twoStepVerificationActivity.w0(new e45(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                jc5 jc5Var = (jc5) obj2;
                e eVar2 = (e) jc5Var.X1.N().getFragmentStack().get(jc5Var.X1.N().getFragmentStack().size() - 1);
                fg7.s1(jc5Var.j1.a).k(jc5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new ht(jc5Var, j, (byte) 16), null);
                return;
            case 9:
                tza tzaVar = (tza) obj2;
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(tzaVar.a).sendRequest(deletestargift, new zb7(tzaVar, g, this.b, (byte) 16));
                return;
            default:
                qeb qebVar = (qeb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                qebVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    qebVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                qebVar.j(true);
                qebVar.f(true);
                qebVar.g(true);
                hdVar.dismiss();
                qebVar.y.M = true;
                return;
        }
    }

    public bt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
