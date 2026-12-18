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
public final class o22 implements ck, wd, ir3, uy5, ro6, pw6, mb7, nv6, n8a, qr7, rn5, jr7, gb3 {
    public final byte a;
    public final long b;
    public final Object c;

    public o22(long j, nc0 nc0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = nc0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        d42 d42Var = (d42) this.c;
        r32 r32Var = d42Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        long j = this.b;
        if (r32Var != chatAttachAlertPhotoLayout && r32Var != d42Var.z1) {
            if (!r32Var.W(z, i, i2, j, d42Var.v0())) {
                d42Var.I4 = true;
                d42Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = d42Var.R0(z, i, i2, j, d42Var.v0());
        }
        vz1 vz1Var = d42Var.p1;
        if (vz1Var != null) {
            vz1Var.f(!R0);
            d42Var.p1 = null;
        }
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        prb prbVar = (prb) this.c;
        ep7.s1(prbVar.d0.a).O1().q(this.b, str, new hrb(prbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        nc0 nc0Var = (nc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = nc0Var.a;
        i29 i29Var = nc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(j29.a(i29Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(j29.a(i29Var)));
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
                noa.B(((ip6) obj).h.K1).q0(loa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.G1;
                noa.B(((int[]) obj)[0]).q0(loa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(ov6 ov6Var, boolean z) {
        rvc rvcVar = (rvc) this.c;
        if (z) {
            rvcVar.a(Long.valueOf(this.b), ov6Var);
            return true;
        }
        return true;
    }

    @Override
    public final ib3 createDataSource() {
        return new xzc(((b0d) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        yvc yvcVar = (yvc) this.c;
        if (str == null) {
            ns3.K(tL_error);
        }
        cm.g3(new ks3(yvcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final TLRPC.Document e(TLRPC.Document document) {
        xw6 xw6Var = (xw6) this.c;
        long j = this.b;
        synchronized (xw6Var) {
            xw6Var.e.remove(Long.valueOf(j));
        }
        return xw6Var.i(j);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        xhc xhcVar = (xhc) this.c;
        e eVar = xhcVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            ep7 messagesController = eVar.getMessagesController();
            vc vcVar = new vc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, vcVar, null, new ji1(xhcVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        try {
            return w97Var.o(v87Var, uz5.u(g57.a(v87Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return l9f.b(e);
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void m(boolean z) {
        zw1 zw1Var = ((ekc) this.c).s;
        if (wz8.B(zw1Var)) {
            zw1Var.La(this.b, false);
        }
    }

    public final void o(long j, Bitmap bitmap) {
        pf9 pf9Var = ((o3a) this.c).k;
        ((r5a) pf9Var.b).i.post(new xn6(pf9Var, this.b + j, bitmap, (byte) 28));
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                wda wdaVar = ((bp3) obj).G0.h0;
                zq3 zq3Var = (zq3) wdaVar.B0.f(j);
                if (zq3Var != null) {
                    wdaVar.B0.l(j);
                    wdaVar.x0.remove(zq3Var);
                    wdaVar.z0.remove(zq3Var);
                    wdaVar.y0.remove(zq3Var);
                    wdaVar.f();
                    sr7.a0(wdaVar.w0).a.b(new ju(wdaVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((ko3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                g21 g21Var = (g21) this.c;
                long j = this.b;
                sy5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    g21Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                sy5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new gi2(j2, bitmap2, (byte) 1));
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

    public o22(ns3 ns3Var, long j, yvc yvcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = yvcVar;
    }

    public o22(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    private final void g(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }
}
