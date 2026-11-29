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
public final class h12 implements hk, fe, in3, jp5, pe6, m17, uu9, lh7, fe5, fh7, n83 {
    public final byte a;
    public final long b;
    public final Object c;

    public h12(long j, tb0 tb0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = tb0Var;
    }

    @Override
    public final void A(boolean z) {
        zv1 zv1Var = ((m4c) this.c).s;
        if (um8.A(zv1Var)) {
            zv1Var.Ia(this.b, false);
        }
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        rcb rcbVar = (rcb) this.c;
        ye7.t1(rcbVar.a0.a).P1().q(this.b, str, new icb(rcbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        tb0 tb0Var = (tb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = tb0Var.a;
        dp8 dp8Var = tb0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ep8.a(dp8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(ep8.a(dp8Var)));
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
                float[] fArr = FragmentContextView.W0;
                jaa.B(((gf6) obj).h.K1).q0(haa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                jaa.B(((int[]) obj)[0]).q0(haa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        rfc rfcVar = (rfc) this.c;
        if (str == null) {
            io3.K(tL_error);
        }
        hm.d3(new fo3(rfcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final p83 createDataSource() {
        return new iic(((mic) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        f2c f2cVar = (f2c) this.c;
        e eVar = f2cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            ye7 messagesController = eVar.getMessagesController();
            kd kdVar = new kd((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, kdVar, null, new dh1(f2cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        try {
            return vz6Var.o(uy6Var, kq5.u(dv6.a(uy6Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return pqe.b(e);
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                a0a a0aVar = ((bl3) obj).D0.e0;
                zm3 zm3Var = (zm3) a0aVar.y0.f(j);
                if (zm3Var != null) {
                    a0aVar.y0.l(j);
                    a0aVar.u0.remove(zm3Var);
                    a0aVar.w0.remove(zm3Var);
                    a0aVar.v0.remove(zm3Var);
                    a0aVar.f();
                    nh7.a0(a0aVar.t0).a.c(new ju(a0aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((jk3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                h11 h11Var = (h11) this.c;
                long j = this.b;
                hp5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    h11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                hp5 p2 = imageReceiver.p();
                if (z && p2 != null && !p2.c.isRecycled()) {
                    Bitmap bitmap2 = p2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = p2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 != null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.c(new cg2(j2, bitmap2, (byte) 1));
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
    public final void y(int i, int i2, boolean z) {
        boolean q1;
        o22 o22Var = (o22) this.c;
        g22 g22Var = o22Var.v2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        long j = this.b;
        if (g22Var != chatAttachAlertPhotoLayout && g22Var != o22Var.k2) {
            if (!g22Var.K(z, i, i2, j, o22Var.b1())) {
                o22Var.A4 = true;
                o22Var.dismiss();
            }
            q1 = false;
        } else {
            q1 = o22Var.q1(z, i, i2, j, o22Var.b1());
        }
        py1 py1Var = o22Var.b2;
        if (py1Var != null) {
            py1Var.f(!q1);
            o22Var.b2 = null;
        }
    }

    public h12(io3 io3Var, long j, rfc rfcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = rfcVar;
    }

    public h12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }
}
