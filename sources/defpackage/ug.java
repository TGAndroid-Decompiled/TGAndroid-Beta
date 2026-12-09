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
public final class ug implements vd, gl7, sf3, ho3, ji7, vdc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ug(idb idbVar, zkc zkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = idbVar;
        this.e = zkcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final void a(Exception exc) {
        xj9 xj9Var = (xj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        l90 l90Var = (l90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new hj9(xj9Var, countDownLatch, (byte) 3)).start();
            ExecutorService executorService = llc.a;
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
        taskCompletionSource.trySetResult(l90Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.s7;
        return ((ProfileActivity) this.c).O2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        lp3 lp3Var = (lp3) this.c;
        io3 io3Var = (io3) this.d;
        io3 io3Var2 = (io3) this.e;
        if (lp3Var.r != 4) {
            return;
        }
        if (str == null) {
            lp3Var.J(3);
            lp3Var.K = io3Var;
            lp3Var.F.f(false);
            lp3Var.l(0L, 240L);
            if (!this.b) {
                lp3Var.J = null;
            }
            lp3Var.w.e(io3Var.a(), false);
            aq3 aq3Var = lp3Var.w;
            if (lp3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            aq3Var.setRevert(z);
            lp3Var.G(false);
            lp3.K(tL_error);
            return;
        }
        bm.g3(new nx2(lp3Var, str, io3Var2, (byte) 11), Math.max(0L, (lp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final mh9 j(int i, fac facVar, int[] iArr) {
        vf3 vf3Var = (vf3) this.c;
        qf3 qf3Var = (qf3) this.d;
        vf3Var.getClass();
        lf3 lf3Var = new lf3(vf3Var, qf3Var);
        int i2 = ((int[]) this.e)[i];
        zt5 p = cu5.p();
        for (int i3 = 0; i3 < facVar.a; i3++) {
            p.c(new mf3(i, facVar, i3, qf3Var, iArr[i3], this.b, lf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void m(de deVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        g83 g83Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                vv2 vv2Var = (vv2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                vv2Var.accept(Boolean.TRUE);
                return;
            case 1:
                kw1 kw1Var = (kw1) this.c;
                boolean z2 = this.b;
                kw1Var.getClass();
                ((xi7) this.d).B2 = 1;
                xi7.e1().edit().putInt("secretWebpage2", kw1Var.getMessagesController().B2).commit();
                kw1Var.Z5 = null;
                kw1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                nh7 nh7Var = (nh7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                gq9 gq9Var = (gq9) this.e;
                int i2 = gq9Var.b;
                if (!z3) {
                    nh7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = gq9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = gq9Var.d();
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
                        gq9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                idb idbVar = (idb) this.d;
                zkc zkcVar = (zkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = idbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.L3(trim2.toString()))) {
                    bm.w1(idbVar);
                    if (!z4) {
                        g83Var = new g83();
                    }
                    de deVar2 = new de(3, g83Var, context2);
                    deVar2.r(250L);
                    zkcVar.a(trim2, new cg7(deVar2, deVar, idbVar, (byte) 13));
                    return;
                }
                idbVar.setErrorText(".");
                bm.D3(-6.0f, idbVar, null);
                gy0.APP_ERROR.a();
                bm.H3(idbVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        qp2 qp2Var = (qp2) this.c;
        String str = (String) this.e;
        ((de) this.d).dismiss();
        if (j == 0) {
            return;
        }
        qp2Var.b = -j;
        qp2Var.c = qp2Var.getMessagesController().M0(Long.valueOf(j));
        qp2Var.Z(str, this.b);
    }

    public ug(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ug(e eVar, zu7 zu7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = zu7Var;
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
