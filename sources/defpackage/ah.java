package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class ah implements fe, ih7, re3, in3, ke7, j8c {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ah(s7b s7bVar, kfc kfcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = s7bVar;
        this.e = kfcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.e7;
        return ((ProfileActivity) this.c).G2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        io3 io3Var = (io3) this.c;
        jn3 jn3Var = (jn3) this.d;
        jn3 jn3Var2 = (jn3) this.e;
        if (io3Var.r != 4) {
            return;
        }
        if (str == null) {
            io3Var.J(3);
            io3Var.K = jn3Var;
            io3Var.F.f(false);
            io3Var.l(0L, 240L);
            if (!this.b) {
                io3Var.J = null;
            }
            io3Var.w.e(jn3Var.a(), false);
            yo3 yo3Var = io3Var.w;
            if (io3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            yo3Var.setRevert(z);
            io3Var.G(false);
            io3.K(tL_error);
            return;
        }
        hm.d3(new iw2(io3Var, str, jn3Var2, (byte) 12), Math.max(0L, (io3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        le9 le9Var = (le9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        d90 d90Var = (d90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new d29(le9Var, countDownLatch, (byte) 16)).start();
            ExecutorService executorService = wfc.a;
            boolean z2 = false;
            try {
                long j = 2000000000;
                long nanoTime = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(j, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            j = nanoTime - System.nanoTime();
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(d90Var);
    }

    @Override
    public final bc9 f(int i, u4c u4cVar, int[] iArr) {
        ue3 ue3Var = (ue3) this.c;
        pe3 pe3Var = (pe3) this.d;
        ue3Var.getClass();
        je3 je3Var = new je3(ue3Var, pe3Var);
        int i2 = ((int[]) this.e)[i];
        hq5 p = kq5.p();
        for (int i3 = 0; i3 < u4cVar.a; i3++) {
            p.c(new le3(i, u4cVar, i3, pe3Var, iArr[i3], this.b, je3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void run(long j) {
        wo2 wo2Var = (wo2) this.c;
        String str = (String) this.e;
        ((ie) this.d).dismiss();
        if (j == 0) {
            return;
        }
        wo2Var.b = -j;
        wo2Var.c = wo2Var.getMessagesController().N0(Long.valueOf(j));
        wo2Var.Z(str, this.b);
    }

    @Override
    public final void v(ie ieVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        f73 f73Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                uu2 uu2Var = (uu2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                uu2Var.accept(Boolean.TRUE);
                return;
            case 1:
                zv1 zv1Var = (zv1) this.c;
                boolean z2 = this.b;
                zv1Var.getClass();
                ((ye7) this.d).z2 = 1;
                ye7.f1().edit().putInt("secretWebpage2", zv1Var.getMessagesController().z2).commit();
                zv1Var.Z5 = null;
                zv1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                pd7 pd7Var = (pd7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                el9 el9Var = (el9) this.e;
                int i2 = el9Var.b;
                if (!z3) {
                    pd7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = el9Var.d();
                    if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
                        pageButton = d.buttons.get(i2);
                    } else {
                        pageButton = null;
                    }
                    if (pageButton == null) {
                        inlineButtonType = null;
                    } else {
                        inlineButtonType = pageButton.type;
                    }
                    long j2 = 0;
                    if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                        j = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id;
                    } else {
                        j = 0;
                    }
                    if (j > 0) {
                        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                        TL_iv.pageBlockButtonRow d2 = el9Var.d();
                        if (d2 != null && i2 >= 0 && i2 < d2.buttons.size()) {
                            pageButton2 = d2.buttons.get(i2);
                        } else {
                            pageButton2 = null;
                        }
                        if (pageButton2 != null) {
                            inlineButtonType2 = pageButton2.type;
                        }
                        if (inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                            j2 = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id;
                        }
                        tL_inlineButtonTypeUserProfile.user_id = j2;
                        el9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                s7b s7bVar = (s7b) this.d;
                kfc kfcVar = (kfc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = s7bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(hm.I3(trim2.toString()))) {
                    hm.t1(s7bVar);
                    if (!z4) {
                        f73Var = new f73();
                    }
                    ie ieVar2 = new ie(3, f73Var, context2);
                    ieVar2.q(250L);
                    kfcVar.a(trim2, new e88(ieVar2, ieVar, s7bVar, (byte) 10));
                    return;
                }
                s7bVar.setErrorText(".");
                hm.A3(-6.0f, s7bVar, null);
                xx0.APP_ERROR.a();
                hm.E3(s7bVar);
                return;
        }
    }

    public ah(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ah(e eVar, kp7 kp7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = kp7Var;
        this.e = charSequence;
        this.b = z;
    }

    public ah(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
