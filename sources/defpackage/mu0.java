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
public final class mu0 implements cqc, aj3, wd, NativeLifecycleLock.NativePointerCallable, qm9, so7, n8a, azb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public mu0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        cm.f3(new ru0((z69) this.c, this.b, tL_chatAdminRights, str, z, (bp3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((dq6) this.d).a;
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
            sQLiteDatabase.execSQL(wz8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
        RectF rectF = ProfileActivity.v7;
        profileActivity.Q2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void g(vc9 vc9Var) {
        ((v23) vc9Var.get()).d((String) this.c, this.b, (ic0) this.d);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((xu0) this.c).w0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object i() {
        vb0 vb0Var = (vb0) this.c;
        p8a p8aVar = (p8a) vb0Var.c;
        long u = ((cn2) vb0Var.g).u() + this.b;
        p8aVar.getClass();
        p8aVar.c(new o22(u, (nc0) this.d));
        return null;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                v53 v53Var = (v53) obj2;
                f71 f71Var = (f71) obj;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = ep7.s1(v53Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(v53Var.a).sendRequest(getgroupcallstreamrtmpurl, new t53(v53Var, f71Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                yp1 yp1Var = new yp1(eVar, this.b, twoStepVerificationActivity, (nu0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = yp1Var;
                twoStepVerificationActivity.F0(new bc5(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                rk5 rk5Var = (rk5) obj2;
                e eVar2 = (e) rk5Var.a2.N().getFragmentStack().get(rk5Var.a2.N().getFragmentStack().size() - 1);
                ep7.s1(rk5Var.m1.a).k(rk5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new ju(rk5Var, j, (byte) 17), null);
                return;
            case 9:
                pcb pcbVar = (pcb) obj2;
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(pcbVar.a).sendRequest(deletestargift, new vk7(pcbVar, h, this.b, (byte) 16));
                return;
            default:
                prb prbVar = (prb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                prbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    prbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                prbVar.j(true);
                prbVar.f(true);
                prbVar.g(true);
                eeVar.dismiss();
                prbVar.y.P = true;
                return;
        }
    }

    public mu0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
