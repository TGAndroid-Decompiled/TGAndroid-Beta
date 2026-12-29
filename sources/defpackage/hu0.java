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
public final class hu0 implements y5f, ch3, re, NativeLifecycleLock.NativePointerCallable, rg9, ak7, y1a, frb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public hu0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        nm.h3(new mu0((h19) this.c, this.b, tL_chatAdminRights, str, z, (an3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((tl6) this.d).a;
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
            sQLiteDatabase.execSQL(nu8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final void e(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void f(p5c p5cVar) {
        ((ru0) this.c).x0(true, this.b, p5cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void g(f79 f79Var) {
        ((w03) f79Var.get()).d((String) this.c, this.b, (qc0) this.d);
    }

    @Override
    public final Object h() {
        dc0 dc0Var = (dc0) this.c;
        a2a a2aVar = (a2a) dc0Var.c;
        long f = ((jl2) dc0Var.g).f() + this.b;
        a2aVar.getClass();
        a2aVar.d(new k12(f, (vc0) this.d));
        return null;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                u33 u33Var = (u33) obj2;
                w61 w61Var = (w61) obj;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = mk7.w1(u33Var.a).n1(j);
                    tLMethod.revoke = true;
                    ConnectionsManager.getInstance(u33Var.a).sendRequest(tLMethod, new s33(u33Var, w61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fp1 fp1Var = new fp1(eVar, this.b, twoStepVerificationActivity, (iu0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = fp1Var;
                twoStepVerificationActivity.F0(new d95(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                og5 og5Var = (og5) obj2;
                e eVar2 = (e) og5Var.a2.O().getFragmentStack().get(og5Var.a2.O().getFragmentStack().size() - 1);
                mk7.w1(og5Var.m1.a).k(og5Var.V0(), (k2d) obj, null, eVar2, false, new tu(og5Var, j, (byte) 16), null);
                return;
            case 9:
                v4b v4bVar = (v4b) obj2;
                e21 h = zeVar.h(-1, true, true);
                h.d();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stargift = (w9c) obj;
                ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod2, new eg7(v4bVar, h, this.b, (byte) 16));
                return;
            default:
                sjb sjbVar = (sjb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                sjbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    sjbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                sjbVar.j(true);
                sjbVar.f(true);
                sjbVar.g(true);
                zeVar.dismiss();
                sjbVar.y.P = true;
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public hu0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
