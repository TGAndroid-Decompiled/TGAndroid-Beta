package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public final class l32 implements cl, we, ms3, b06, aq6, ay6, zc7, xw6, baa, ct7, yo5, vs7, kc3 {
    public final byte a;
    public final long b;
    public final Object c;

    public l32(long j, nd0 nd0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = nd0Var;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        a52 a52Var = (a52) this.c;
        o42 o42Var = a52Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
        long j = this.b;
        if (o42Var != chatAttachAlertPhotoLayout && o42Var != a52Var.z1) {
            if (!o42Var.W(z, i, i2, j, a52Var.w0())) {
                a52Var.I4 = true;
                a52Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = a52Var.R0(z, i, i2, j, a52Var.w0());
        }
        t02 t02Var = a52Var.p1;
        if (t02Var != null) {
            t02Var.f(!R0);
            a52Var.p1 = null;
        }
    }

    @Override
    public final void a(String str) {
        rtb rtbVar = (rtb) this.c;
        pq7.v1(rtbVar.d0.a).R1().q(this.b, str, new jtb(rtbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        nd0 nd0Var = (nd0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = nd0Var.a;
        v39 v39Var = nd0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(w39.a(v39Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(w39.a(v39Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                eqa.B(((rq6) obj).h.K1).q0(cqa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.J1;
                eqa.B(((int[]) obj)[0]).q0(cqa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(yw6 yw6Var, boolean z) {
        dyc dycVar = (dyc) this.c;
        if (z) {
            dycVar.a(Long.valueOf(this.b), yw6Var);
            return true;
        }
        return true;
    }

    @Override
    public final mc3 createDataSource() {
        return new i2d(((m2d) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        kyc kycVar = (kyc) this.c;
        if (str == null) {
            ut3.K(tL_error);
        }
        cn.h3(new rt3(kycVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final TLRPC.Document e(TLRPC.Document document) {
        hy6 hy6Var = (hy6) this.c;
        long j = this.b;
        synchronized (hy6Var) {
            hy6Var.e.remove(Long.valueOf(j));
        }
        return hy6Var.i(j);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        ckc ckcVar = (ckc) this.c;
        e eVar = ckcVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            pq7 messagesController = eVar.getMessagesController();
            wd wdVar = new wd((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, wdVar, null, new hj1(ckcVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    public final void l(long j, Bitmap bitmap) {
        zp8 zp8Var = ((d5a) this.c).k;
        ((f7a) zp8Var.b).i.post(new gp6(zp8Var, this.b + j, bitmap, (byte) 28));
    }

    @Override
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        try {
            return ib7Var.o(ha7Var, b16.u(s67.a(ha7Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return ybf.b(e);
        }
    }

    @Override
    public final void p(boolean z) {
        yx1 yx1Var = ((imc) this.c).s;
        if (j19.B(yx1Var)) {
            yx1Var.Oa(this.b, false);
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                g31 g31Var = (g31) this.c;
                long j = this.b;
                zz5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    g31Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                zz5 o2 = imageReceiver.o();
                if (z && o2 != null && !o2.c.isRecycled()) {
                    Bitmap bitmap2 = o2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = o2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 != null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.b(new kj2(j2, bitmap2, (byte) 1));
                        return;
                    } else if (resultCallback != null) {
                        resultCallback.onComplete(null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                lfa lfaVar = ((gq3) obj).G0.h0;
                ds3 ds3Var = (ds3) lfaVar.B0.f(j);
                if (ds3Var != null) {
                    lfaVar.B0.l(j);
                    lfaVar.x0.remove(ds3Var);
                    lfaVar.z0.remove(ds3Var);
                    lfaVar.y0.remove(ds3Var);
                    lfaVar.f();
                    et7.a0(lfaVar.w0).a.b(new jv(lfaVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((pp3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    public l32(ut3 ut3Var, long j, kyc kycVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = kycVar;
    }

    public l32(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    private final void g(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
