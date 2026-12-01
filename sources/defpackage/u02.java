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
public final class u02 implements gj, ed, gn3, oq5, xf6, t27, uw9, ti7, mf5, ni7, l83 {
    public final byte a;
    public final long b;
    public final Object c;

    public u02(long j, db0 db0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = db0Var;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        teb tebVar = (teb) this.c;
        fg7.s1(tebVar.a0.a).O1().q(this.b, str, new keb(tebVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        db0 db0Var = (db0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = db0Var.a;
        gr8 gr8Var = db0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(hr8.a(gr8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(hr8.a(gr8Var)));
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
                nca.B(((og6) obj).h.K1).q0(lca.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                nca.B(((int[]) obj)[0]).q0(lca.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                t01 t01Var = (t01) this.c;
                long j = this.b;
                mq5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    t01Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                mq5 p2 = imageReceiver.p();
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
                        Utilities.e.c(new zf2(j2, bitmap2, (byte) 1));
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
    public final void c(TLRPC.TL_error tL_error, String str) {
        shc shcVar = (shc) this.c;
        if (str == null) {
            io3.K(tL_error);
        }
        gl.e3(new eo3(shcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final n83 createDataSource() {
        return new kkc(((okc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        h4c h4cVar = (h4c) this.c;
        e eVar = h4cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            fg7 messagesController = eVar.getMessagesController();
            jc jcVar = new jc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, jcVar, null, new rg1(h4cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void i(boolean z) {
        ov1 ov1Var = ((o6c) this.c).s;
        if (yo8.A(ov1Var)) {
            ov1Var.Ga(this.b, false);
        }
    }

    @Override
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        try {
            return c17Var.o(b07Var, pr5.u(jw6.a(b07Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return ete.b(e);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                b2a b2aVar = ((yk3) obj).D0.e0;
                xm3 xm3Var = (xm3) b2aVar.y0.f(j);
                if (xm3Var != null) {
                    b2aVar.y0.l(j);
                    b2aVar.u0.remove(xm3Var);
                    b2aVar.w0.remove(xm3Var);
                    b2aVar.v0.remove(xm3Var);
                    b2aVar.f();
                    vi7.a0(b2aVar.t0).a.c(new ht(b2aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((hk3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        j22 j22Var = (j22) this.c;
        x12 x12Var = j22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        long j = this.b;
        if (x12Var != chatAttachAlertPhotoLayout && x12Var != j22Var.w1) {
            if (!x12Var.W(z, i, i2, j, j22Var.w0())) {
                j22Var.F4 = true;
                j22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = j22Var.R0(z, i, i2, j, j22Var.w0());
        }
        dy1 dy1Var = j22Var.m1;
        if (dy1Var != null) {
            dy1Var.f(!R0);
            j22Var.m1 = null;
        }
    }

    public u02(io3 io3Var, long j, shc shcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = shcVar;
    }

    public u02(Object obj, long j, byte b) {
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
