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
public final class l02 implements gj, ed, lm3, no5, ud6, t07, ku9, pg7, jd5, jg7, o73 {
    public final byte a;
    public final long b;
    public final Object c;

    public l02(long j, ta0 ta0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = ta0Var;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = ((c4c) this.c).s;
        if (km8.A(cv1Var)) {
            cv1Var.Ha(this.b, false);
        }
    }

    @Override
    public final void a(String str) {
        jcb jcbVar = (jcb) this.c;
        ce7.s1(jcbVar.a0.a).O1().q(this.b, str, new bcb(jcbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        ta0 ta0Var = (ta0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = ta0Var.a;
        uo8 uo8Var = ta0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(vo8.a(uo8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(vo8.a(uo8Var)));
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
                eaa.B(((le6) obj).h.K1).q0(caa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                eaa.B(((int[]) obj)[0]).q0(caa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        gfc gfcVar = (gfc) this.c;
        if (str == null) {
            ln3.K(tL_error);
        }
        gl.e3(new in3(gfcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final q73 createDataSource() {
        return new xhc(((bic) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        u1c u1cVar = (u1c) this.c;
        e eVar = u1cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            ce7 messagesController = eVar.getMessagesController();
            jc jcVar = new jc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, jcVar, null, new fg1(u1cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        try {
            return cz6Var.o(by6Var, op5.u(ju6.a(by6Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return cqe.b(e);
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                i01 i01Var = (i01) this.c;
                long j = this.b;
                lo5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    i01Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                lo5 p2 = imageReceiver.p();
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
                        Utilities.e.c(new ff2(j2, bitmap2, (byte) 1));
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
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                sz9 sz9Var = ((dk3) obj).D0.e0;
                cm3 cm3Var = (cm3) sz9Var.y0.f(j);
                if (cm3Var != null) {
                    sz9Var.y0.l(j);
                    sz9Var.u0.remove(cm3Var);
                    sz9Var.w0.remove(cm3Var);
                    sz9Var.v0.remove(cm3Var);
                    sz9Var.f();
                    rg7.a0(sz9Var.t0).a.c(new jt(sz9Var, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((mj3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean q1;
        s12 s12Var = (s12) this.c;
        k12 k12Var = s12Var.v2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        long j = this.b;
        if (k12Var != chatAttachAlertPhotoLayout && k12Var != s12Var.k2) {
            if (!k12Var.L(z, i, i2, j, s12Var.b1())) {
                s12Var.A4 = true;
                s12Var.dismiss();
            }
            q1 = false;
        } else {
            q1 = s12Var.q1(z, i, i2, j, s12Var.b1());
        }
        rx1 rx1Var = s12Var.b2;
        if (rx1Var != null) {
            rx1Var.f(!q1);
            s12Var.b2 = null;
        }
    }

    @Override
    public final void z(int i, Drawable drawable) {
        byte b = this.a;
    }

    public l02(ln3 ln3Var, long j, gfc gfcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = gfcVar;
    }

    public l02(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    @Override
    public final void d(TLRPC.User user) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
