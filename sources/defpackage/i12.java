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
public final class i12 implements pj, nd, zn3, jr5, sg6, n37, lx9, nj7, hg5, gj7, f93 {
    public final byte a;
    public final long b;
    public final Object c;

    public i12(long j, rb0 rb0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = rb0Var;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                g11 g11Var = (g11) this.c;
                long j = this.b;
                hr5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    g11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                hr5 p2 = imageReceiver.p();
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
                        Utilities.e.b(new ng2(j2, bitmap2, (byte) 1));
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
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        nfb nfbVar = (nfb) this.c;
        ah7.s1(nfbVar.a0.a).O1().q(this.b, str, new efb(nfbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        rb0 rb0Var = (rb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = rb0Var.a;
        wr8 wr8Var = rb0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(xr8.a(wr8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(xr8.a(wr8Var)));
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
                dda.B(((jh6) obj).h.K1).q0(bda.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                dda.B(((int[]) obj)[0]).q0(bda.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        qic qicVar = (qic) this.c;
        if (str == null) {
            dp3.K(tL_error);
        }
        pl.f3(new zo3(qicVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final h93 createDataSource() {
        return new ilc(((mlc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        c5c c5cVar = (c5c) this.c;
        e eVar = c5cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            ah7 messagesController = eVar.getMessagesController();
            sc scVar = new sc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, scVar, null, new fh1(c5cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void i(boolean z) {
        cw1 cw1Var = ((j7c) this.c).s;
        if (op8.A(cw1Var)) {
            cw1Var.Ha(this.b, false);
        }
    }

    @Override
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        try {
            return w17Var.o(u07Var, ks5.u(dx6.a(u07Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return due.b(e);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                s2a s2aVar = ((sl3) obj).D0.e0;
                qn3 qn3Var = (qn3) s2aVar.y0.f(j);
                if (qn3Var != null) {
                    s2aVar.y0.l(j);
                    s2aVar.u0.remove(qn3Var);
                    s2aVar.w0.remove(qn3Var);
                    s2aVar.v0.remove(qn3Var);
                    s2aVar.f();
                    pj7.a0(s2aVar.t0).a.b(new wt(s2aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((bl3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        x22 x22Var = (x22) this.c;
        l22 l22Var = x22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
        long j = this.b;
        if (l22Var != chatAttachAlertPhotoLayout && l22Var != x22Var.w1) {
            if (!l22Var.W(z, i, i2, j, x22Var.w0())) {
                x22Var.F4 = true;
                x22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = x22Var.R0(z, i, i2, j, x22Var.w0());
        }
        ry1 ry1Var = x22Var.m1;
        if (ry1Var != null) {
            ry1Var.f(!R0);
            x22Var.m1 = null;
        }
    }

    public i12(dp3 dp3Var, long j, qic qicVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = qicVar;
    }

    public i12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }
}
