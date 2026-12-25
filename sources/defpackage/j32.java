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
public final class j32 implements cl, we, ks3, xz5, xp6, kc7, vw6, b9a, os7, uo5, hs7, ic3 {
    public final byte a;
    public final long b;
    public final Object c;

    public j32(long j, nd0 nd0Var) {
        this.a = (byte) 12;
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
        y42 y42Var = (y42) this.c;
        m42 m42Var = y42Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        long j = this.b;
        if (m42Var != chatAttachAlertPhotoLayout && m42Var != y42Var.z1) {
            if (!m42Var.W(z, i, i2, j, y42Var.w0())) {
                y42Var.I4 = true;
                y42Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = y42Var.R0(z, i, i2, j, y42Var.w0());
        }
        r02 r02Var = y42Var.p1;
        if (r02Var != null) {
            r02Var.f(!R0);
            y42Var.p1 = null;
        }
    }

    @Override
    public final void a(String str) {
        ssb ssbVar = (ssb) this.c;
        cq7.w1(ssbVar.d0.a).S1().q(this.b, str, new ksb(ssbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        nd0 nd0Var = (nd0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = nd0Var.a;
        v29 v29Var = nd0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(w29.a(v29Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(w29.a(v29Var)));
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
                epa.B(((oq6) obj).h.K1).q0(cpa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.I1;
                epa.B(((int[]) obj)[0]).q0(cpa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(ww6 ww6Var, boolean z) {
        vwc vwcVar = (vwc) this.c;
        if (z) {
            vwcVar.a(Long.valueOf(this.b), ww6Var);
            return true;
        }
        return true;
    }

    @Override
    public final kc3 createDataSource() {
        return new w0d(((a1d) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        cxc cxcVar = (cxc) this.c;
        if (str == null) {
            st3.K(tL_error);
        }
        cn.h3(new pt3(cxcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        sic sicVar = (sic) this.c;
        e eVar = sicVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            cq7 messagesController = eVar.getMessagesController();
            wd wdVar = new wd((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, wdVar, null, new fj1(sicVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        try {
            return ta7Var.o(s97Var, x06.u(d67.a(s97Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return vaf.b(e);
        }
    }

    public final void l(long j, Bitmap bitmap) {
        ap8 ap8Var = ((c4a) this.c).k;
        ((f6a) ap8Var.b).i.post(new dp6(ap8Var, this.b + j, bitmap, (byte) 28));
    }

    @Override
    public final void p(boolean z) {
        wx1 wx1Var = ((ykc) this.c).s;
        if (k09.B(wx1Var)) {
            wx1Var.Pa(this.b, false);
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
                e31 e31Var = (e31) this.c;
                long j = this.b;
                vz5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    e31Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                vz5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new ij2(j2, bitmap2, (byte) 1));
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
                lea leaVar = ((eq3) obj).G0.h0;
                bs3 bs3Var = (bs3) leaVar.B0.f(j);
                if (bs3Var != null) {
                    leaVar.B0.l(j);
                    leaVar.x0.remove(bs3Var);
                    leaVar.z0.remove(bs3Var);
                    leaVar.y0.remove(bs3Var);
                    leaVar.f();
                    qs7.a0(leaVar.w0).a.b(new jv(leaVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((np3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    public j32(st3 st3Var, long j, cxc cxcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = cxcVar;
    }

    public j32(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    private final void g(int i, Drawable drawable) {
    }

    private final void h(int i, Drawable drawable) {
    }
}
