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
public final class vh implements we, ks7, fj3, ks3, op7, gpc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vh(mnb mnbVar, vwc vwcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = mnbVar;
        this.e = vwcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.o7;
        return ((ProfileActivity) this.c).a3((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(Exception exc) {
        ks9 ks9Var = (ks9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        xa0 xa0Var = (xa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new jg9(ks9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = hxc.a;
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
        taskCompletionSource.trySetResult(xa0Var);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        st3 st3Var = (st3) this.c;
        ls3 ls3Var = (ls3) this.d;
        ls3 ls3Var2 = (ls3) this.e;
        if (st3Var.r != 4) {
            return;
        }
        if (str == null) {
            st3Var.J(3);
            st3Var.N = ls3Var;
            st3Var.I.f(false);
            st3Var.j(0L, 240L);
            if (!this.b) {
                st3Var.M = null;
            }
            st3Var.w.e(ls3Var.a(), false);
            iu3 iu3Var = st3Var.w;
            if (st3Var.M != null) {
                z = true;
            } else {
                z = false;
            }
            iu3Var.setRevert(z);
            st3Var.G(false);
            st3.K(tL_error);
            return;
        }
        cn.h3(new v33(st3Var, str, ls3Var2, (byte) 10), Math.max(0L, (st3Var.Z + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final zp9 e(int i, hlc hlcVar, int[] iArr) {
        ij3 ij3Var = (ij3) this.c;
        dj3 dj3Var = (dj3) this.d;
        ij3Var.getClass();
        xi3 xi3Var = new xi3(ij3Var, dj3Var);
        int i2 = ((int[]) this.e)[i];
        v06 p = x06.p();
        for (int i3 = 0; i3 < hlcVar.a; i3++) {
            p.c(new zi3(i, hlcVar, i3, dj3Var, iArr[i3], this.b, xi3Var, i2));
        }
        return p.g();
    }

    @Override
    public final void run(long j) {
        hs2 hs2Var = (hs2) this.c;
        String str = (String) this.e;
        ((ef) this.d).dismiss();
        if (j == 0) {
            return;
        }
        hs2Var.b = -j;
        hs2Var.c = hs2Var.getMessagesController().O0(Long.valueOf(j));
        hs2Var.g0(str, this.b);
    }

    @Override
    public final void y(ef efVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        ab3 ab3Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                my2 my2Var = (my2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                my2Var.accept(Boolean.TRUE);
                return;
            case 1:
                wx1 wx1Var = (wx1) this.c;
                boolean z2 = this.b;
                wx1Var.getClass();
                ((cq7) this.d).E2 = 1;
                cq7.g1().edit().putInt("secretWebpage2", wx1Var.getMessagesController().E2).commit();
                wx1Var.d6 = null;
                wx1Var.Cb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                fp7 fp7Var = (fp7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                xy9 xy9Var = (xy9) this.e;
                int i2 = xy9Var.b;
                if (!z3) {
                    fp7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = xy9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = xy9Var.d();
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
                        xy9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                mnb mnbVar = (mnb) this.d;
                vwc vwcVar = (vwc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = mnbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(cn.M3(trim2.toString()))) {
                    cn.x1(mnbVar);
                    if (!z4) {
                        ab3Var = new ab3();
                    }
                    ef efVar2 = new ef(3, ab3Var, context2);
                    efVar2.r(250L);
                    vwcVar.a(trim2, new z08(efVar2, efVar, mnbVar, (byte) 15));
                    return;
                }
                mnbVar.setErrorText(".");
                cn.E3(-6.0f, mnbVar, null);
                sz0.APP_ERROR.a();
                cn.I3(mnbVar);
                return;
        }
    }

    public vh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public vh(e eVar, r28 r28Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = r28Var;
        this.e = charSequence;
        this.b = z;
    }

    public vh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
