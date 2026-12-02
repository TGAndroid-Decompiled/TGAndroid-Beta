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
public final class nt0 implements bdc, qf3, md, NativeLifecycleLock.NativePointerCallable, bc9, ng7, lx9, omb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public nt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        ol.d3(new st0((mw8) this.c, this.b, tL_chatAdminRights, str, z, (rl3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((di6) this.d).a;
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
            sQLiteDatabase.execSQL(op8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yt0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.Z6;
        profileActivity.y2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void i(f29 f29Var) {
        ((w03) f29Var.get()).d((String) this.c, this.b, (lb0) this.d);
    }

    @Override
    public final Object m() {
        ya0 ya0Var = (ya0) this.c;
        nx9 nx9Var = (nx9) ya0Var.c;
        long e = ((el2) ya0Var.g).e() + this.b;
        nx9Var.getClass();
        nx9Var.c(new h12(e, (qb0) this.d));
        return null;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                v33 v33Var = (v33) obj2;
                a61 a61Var = (a61) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = zg7.s1(v33Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(v33Var.a).sendRequest(getgroupcallstreamrtmpurl, new t33(v33Var, a61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ko1 ko1Var = new ko1(eVar, this.b, twoStepVerificationActivity, (ot0) obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ko1Var;
                twoStepVerificationActivity.x0(new z45(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                ed5 ed5Var = (ed5) obj2;
                e eVar2 = (e) ed5Var.X1.N().getFragmentStack().get(ed5Var.X1.N().getFragmentStack().size() - 1);
                zg7.s1(ed5Var.j1.a).k(ed5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new vt(ed5Var, j, (byte) 16), null);
                return;
            case 9:
                q0b q0bVar = (q0b) obj2;
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(q0bVar.a).sendRequest(deletestargift, new sc7(q0bVar, g, this.b, (byte) 16));
                return;
            default:
                nfb nfbVar = (nfb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                nfbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    nfbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                nfbVar.j(true);
                nfbVar.f(true);
                nfbVar.g(true);
                pdVar.dismiss();
                nfbVar.y.M = true;
                return;
        }
    }

    public nt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
