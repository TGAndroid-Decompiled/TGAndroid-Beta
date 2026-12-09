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
public final class q12 implements bk, vd, ho3, bt5, mi6, h57, ip6, yz9, kl7, yh5, dl7, o93 {
    public final byte a;
    public final long b;
    public final Object c;

    public q12(long j, bc0 bc0Var) {
        this.a = (byte) 11;
        this.b = j;
        this.c = bc0Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        boolean R0;
        f32 f32Var = (f32) this.c;
        t22 t22Var = f32Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        long j = this.b;
        if (t22Var != chatAttachAlertPhotoLayout && t22Var != f32Var.w1) {
            if (!t22Var.W(z, i, i2, j, f32Var.w0())) {
                f32Var.F4 = true;
                f32Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = f32Var.R0(z, i, i2, j, f32Var.w0());
        }
        az1 az1Var = f32Var.m1;
        if (az1Var != null) {
            az1Var.f(!R0);
            f32Var.m1 = null;
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        fib fibVar = (fib) this.c;
        xi7.s1(fibVar.a0.a).O1().q(this.b, str, new xhb(fibVar, (byte) 2));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                q11 q11Var = (q11) this.c;
                long j = this.b;
                zs5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    q11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                zs5 p2 = imageReceiver.p();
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
                        Utilities.e.b(new vg2(j2, bitmap2, (byte) 1));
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
    public final Object apply(Object obj) {
        bc0 bc0Var = (bc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = bc0Var.a;
        su8 su8Var = bc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(tu8.a(su8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(tu8.a(su8Var)));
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
                qfa.B(((dj6) obj).h.K1).q0(ofa.d(messageMedia, this.b, null, null, null, null, z, i2));
                return;
            default:
                String str = LaunchActivity.C1;
                qfa.B(((int[]) obj)[0]).q0(ofa.d(messageMedia, this.b, null, null, null, null, z, i2));
                return;
        }
    }

    @Override
    public final boolean c(jp6 jp6Var, boolean z) {
        zkc zkcVar = (zkc) this.c;
        if (z) {
            zkcVar.a(Long.valueOf(this.b), jp6Var);
            return true;
        }
        return true;
    }

    @Override
    public final q93 createDataSource() {
        return new znc(((doc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        glc glcVar = (glc) this.c;
        if (str == null) {
            lp3.K(tL_error);
        }
        bm.g3(new ip3(glcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void g(boolean z) {
        kw1 kw1Var = ((x9c) this.c).s;
        if (js8.A(kw1Var)) {
            kw1Var.Ha(this.b, false);
        }
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        r7c r7cVar = (r7c) this.c;
        e eVar = r7cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            xi7 messagesController = eVar.getMessagesController();
            vc vcVar = new vc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, vcVar, null, new oh1(r7cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                d5a d5aVar = ((bm3) obj).D0.e0;
                yn3 yn3Var = (yn3) d5aVar.y0.f(j);
                if (yn3Var != null) {
                    d5aVar.y0.l(j);
                    d5aVar.u0.remove(yn3Var);
                    d5aVar.w0.remove(yn3Var);
                    d5aVar.v0.remove(yn3Var);
                    d5aVar.f();
                    ml7.a0(d5aVar.t0).a.b(new gu(d5aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((kl3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        try {
            return q37Var.o(p27Var, cu5.u(yy6.a(p27Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return rwe.b(e);
        }
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    public q12(lp3 lp3Var, long j, glc glcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = glcVar;
    }

    public q12(Object obj, long j, byte b) {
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

    private final void e(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
