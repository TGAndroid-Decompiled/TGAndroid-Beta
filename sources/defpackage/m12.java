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
public final class m12 implements vj, td, eo3, xr5, hh6, d47, bo6, dz9, ek7, ug5, xj7, j93 {
    public final byte a;
    public final long b;
    public final Object c;

    public m12(long j, wb0 wb0Var) {
        this.a = (byte) 11;
        this.b = j;
        this.c = wb0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        b32 b32Var = (b32) this.c;
        p22 p22Var = b32Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        long j = this.b;
        if (p22Var != chatAttachAlertPhotoLayout && p22Var != b32Var.w1) {
            if (!p22Var.W(z, i, i2, j, b32Var.w0())) {
                b32Var.F4 = true;
                b32Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = b32Var.R0(z, i, i2, j, b32Var.w0());
        }
        vy1 vy1Var = b32Var.m1;
        if (vy1Var != null) {
            vy1Var.f(!R0);
            b32Var.m1 = null;
        }
    }

    @Override
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        jhb jhbVar = (jhb) this.c;
        qh7.s1(jhbVar.a0.a).O1().q(this.b, str, new bhb(jhbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        wb0 wb0Var = (wb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = wb0Var.a;
        mt8 mt8Var = wb0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(nt8.a(mt8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(nt8.a(mt8Var)));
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
                vea.B(((yh6) obj).h.K1).q0(tea.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                vea.B(((int[]) obj)[0]).q0(tea.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(co6 co6Var, boolean z) {
        fkc fkcVar = (fkc) this.c;
        if (z) {
            fkcVar.a(Long.valueOf(this.b), co6Var);
            return true;
        }
        return true;
    }

    @Override
    public final l93 createDataSource() {
        return new enc(((inc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        mkc mkcVar = (mkc) this.c;
        if (str == null) {
            ip3.K(tL_error);
        }
        ul.f3(new fp3(mkcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        x6c x6cVar = (x6c) this.c;
        e eVar = x6cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            qh7 messagesController = eVar.getMessagesController();
            uc ucVar = new uc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, ucVar, null, new kh1(x6cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void i(boolean z) {
        gw1 gw1Var = ((d9c) this.c).s;
        if (er8.A(gw1Var)) {
            gw1Var.Ha(this.b, false);
        }
    }

    @Override
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        try {
            return m27Var.o(l17Var, ys5.u(tx6.a(l17Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return yve.b(e);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                j4a j4aVar = ((xl3) obj).D0.e0;
                vn3 vn3Var = (vn3) j4aVar.y0.f(j);
                if (vn3Var != null) {
                    j4aVar.y0.l(j);
                    j4aVar.u0.remove(vn3Var);
                    j4aVar.w0.remove(vn3Var);
                    j4aVar.v0.remove(vn3Var);
                    j4aVar.f();
                    gk7.a0(j4aVar.t0).a.b(new bu(j4aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((gl3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                l11 l11Var = (l11) this.c;
                long j = this.b;
                vr5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    l11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                vr5 p2 = imageReceiver.p();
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
                        Utilities.e.b(new rg2(j2, bitmap2, (byte) 1));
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

    public m12(ip3 ip3Var, long j, mkc mkcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = mkcVar;
    }

    public m12(Object obj, long j, byte b) {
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

    private final void h(int i, Drawable drawable) {
    }
}
