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
public final class ug implements vd, tl7, eg3, to3, wi7, qfc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ug(teb tebVar, qmc qmcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = tebVar;
        this.e = qmcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.s7;
        return ((ProfileActivity) this.c).P2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        zp3 zp3Var = (zp3) this.c;
        uo3 uo3Var = (uo3) this.d;
        uo3 uo3Var2 = (uo3) this.e;
        if (zp3Var.r != 4) {
            return;
        }
        if (str == null) {
            zp3Var.J(3);
            zp3Var.K = uo3Var;
            zp3Var.F.f(false);
            zp3Var.j(0L, 240L);
            if (!this.b) {
                zp3Var.J = null;
            }
            zp3Var.w.e(uo3Var.a(), false);
            oq3 oq3Var = zp3Var.w;
            if (zp3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            oq3Var.setRevert(z);
            zp3Var.G(false);
            zp3.K(tL_error);
            return;
        }
        bm.g3(new g33(zp3Var, str, uo3Var2, (byte) 9), Math.max(0L, (zp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        sk9 sk9Var = (sk9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        m90 m90Var = (m90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new dk9(sk9Var, countDownLatch, (byte) 4)).start();
            ExecutorService executorService = cnc.a;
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
        taskCompletionSource.trySetResult(m90Var);
    }

    @Override
    public final void o(de deVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        s83 s83Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                fw2 fw2Var = (fw2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                fw2Var.accept(Boolean.TRUE);
                return;
            case 1:
                gw1 gw1Var = (gw1) this.c;
                boolean z2 = this.b;
                gw1Var.getClass();
                ((lj7) this.d).B2 = 1;
                lj7.e1().edit().putInt("secretWebpage2", gw1Var.getMessagesController().B2).commit();
                gw1Var.Z5 = null;
                gw1Var.rb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                ni7 ni7Var = (ni7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                gr9 gr9Var = (gr9) this.e;
                int i2 = gr9Var.b;
                if (!z3) {
                    ni7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = gr9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = gr9Var.d();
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
                        gr9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                teb tebVar = (teb) this.d;
                qmc qmcVar = (qmc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = tebVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.L3(trim2.toString()))) {
                    bm.w1(tebVar);
                    if (!z4) {
                        s83Var = new s83();
                    }
                    de deVar2 = new de(3, s83Var, context2);
                    deVar2.r(250L);
                    qmcVar.a(trim2, new xt7(deVar2, deVar, tebVar, (byte) 12));
                    return;
                }
                tebVar.setErrorText(".");
                bm.D3(-6.0f, tebVar, null);
                gy0.APP_ERROR.a();
                bm.H3(tebVar);
                return;
        }
    }

    @Override
    public final ii9 q(int i, zbc zbcVar, int[] iArr) {
        hg3 hg3Var = (hg3) this.c;
        cg3 cg3Var = (cg3) this.d;
        hg3Var.getClass();
        wf3 wf3Var = new wf3(hg3Var, cg3Var);
        int i2 = ((int[]) this.e)[i];
        vu5 p = yu5.p();
        for (int i3 = 0; i3 < zbcVar.a; i3++) {
            p.c(new yf3(i, zbcVar, i3, cg3Var, iArr[i3], this.b, wf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void run(long j) {
        bq2 bq2Var = (bq2) this.c;
        String str = (String) this.e;
        ((de) this.d).dismiss();
        if (j == 0) {
            return;
        }
        bq2Var.b = -j;
        bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
        bq2Var.a0(str, this.b);
    }

    public ug(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ug(e eVar, nv7 nv7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = nv7Var;
        this.e = charSequence;
        this.b = z;
    }

    public ug(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
