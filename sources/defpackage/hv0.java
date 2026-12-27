package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class hv0 implements nbe, wj3, ve, NativeLifecycleLock.NativePointerCallable, do9, yp7, u9a, v0c {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public hv0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        an.h3(new mv0((i89) this.c, this.b, tL_chatAdminRights, str, z, (zp3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((fr6) this.d).a;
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
            sQLiteDatabase.execSQL(g19.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final void d(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void e(d4c d4cVar) {
        ((rv0) this.c).x0(true, this.b, d4cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object f() {
        tc0 tc0Var = (tc0) this.c;
        w9a w9aVar = (w9a) tc0Var.c;
        long t = ((xn2) tc0Var.g).t() + this.b;
        w9aVar.getClass();
        w9aVar.d(new e32(t, (ld0) this.d));
        return null;
    }

    @Override
    public final void g(ke9 ke9Var) {
        ((q33) ke9Var.get()).d((String) this.c, this.b, (gd0) this.d);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                q63 q63Var = (q63) obj2;
                z71 z71Var = (z71) obj;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = kq7.w1(q63Var.a).n1(j);
                    tLMethod.revoke = true;
                    ConnectionsManager.getInstance(q63Var.a).sendRequest(tLMethod, new o63(q63Var, z71Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                pq1 pq1Var = new pq1(eVar, this.b, twoStepVerificationActivity, (iv0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = pq1Var;
                twoStepVerificationActivity.F0(new fd5(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                pl5 pl5Var = (pl5) obj2;
                e eVar2 = (e) pl5Var.a2.O().getFragmentStack().get(pl5Var.a2.O().getFragmentStack().size() - 1);
                kq7.w1(pl5Var.m1.a).k(pl5Var.V0(), (TLRPC.User) obj, null, eVar2, false, new hv(pl5Var, j, (byte) 16), null);
                return;
            case 9:
                geb gebVar = (geb) obj2;
                f31 h = dfVar.h(-1, true, true);
                h.d();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stargift = (t4c) obj;
                ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod2, new zl7(gebVar, h, this.b, (byte) 16));
                return;
            default:
                ktb ktbVar = (ktb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ktbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ktbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                ktbVar.j(true);
                ktbVar.f(true);
                ktbVar.g(true);
                dfVar.dismiss();
                ktbVar.y.P = true;
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public hv0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
