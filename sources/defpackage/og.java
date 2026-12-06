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
public final class og implements td, ak7, of3, eo3, ch7, bdc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public og(lcb lcbVar, fkc fkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = lcbVar;
        this.e = fkcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final void a(Exception exc) {
        ti9 ti9Var = (ti9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        g90 g90Var = (g90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            boolean z2 = false;
            new Thread(new si9(ti9Var, countDownLatch, (byte) 0)).start();
            ExecutorService executorService = rkc.a;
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
        taskCompletionSource.trySetResult(g90Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.s7;
        return ((ProfileActivity) this.c).O2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        ip3 ip3Var = (ip3) this.c;
        fo3 fo3Var = (fo3) this.d;
        fo3 fo3Var2 = (fo3) this.e;
        if (ip3Var.r != 4) {
            return;
        }
        if (str == null) {
            ip3Var.J(3);
            ip3Var.K = fo3Var;
            ip3Var.F.f(false);
            ip3Var.l(0L, 240L);
            if (!this.b) {
                ip3Var.J = null;
            }
            ip3Var.w.e(fo3Var.a(), false);
            xp3 xp3Var = ip3Var.w;
            if (ip3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            xp3Var.setRevert(z);
            ip3Var.G(false);
            ip3.K(tL_error);
            return;
        }
        ul.f3(new ix2(ip3Var, str, fo3Var2, (byte) 11), Math.max(0L, (ip3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final ig9 i(int i, l9c l9cVar, int[] iArr) {
        rf3 rf3Var = (rf3) this.c;
        mf3 mf3Var = (mf3) this.d;
        rf3Var.getClass();
        gf3 gf3Var = new gf3(rf3Var, mf3Var);
        int i2 = ((int[]) this.e)[i];
        vs5 p = ys5.p();
        for (int i3 = 0; i3 < l9cVar.a; i3++) {
            p.c(new if3(i, l9cVar, i3, mf3Var, iArr[i3], this.b, gf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void r(wd wdVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        b83 b83Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                pv2 pv2Var = (pv2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                pv2Var.accept(Boolean.TRUE);
                return;
            case 1:
                gw1 gw1Var = (gw1) this.c;
                boolean z2 = this.b;
                gw1Var.getClass();
                ((qh7) this.d).B2 = 1;
                qh7.e1().edit().putInt("secretWebpage2", gw1Var.getMessagesController().B2).commit();
                gw1Var.Z5 = null;
                gw1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                hg7 hg7Var = (hg7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                lp9 lp9Var = (lp9) this.e;
                int i2 = lp9Var.b;
                if (!z3) {
                    hg7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = lp9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = lp9Var.d();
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
                        lp9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                lcb lcbVar = (lcb) this.d;
                fkc fkcVar = (fkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = lcbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(ul.K3(trim2.toString()))) {
                    ul.v1(lcbVar);
                    if (!z4) {
                        b83Var = new b83();
                    }
                    wd wdVar2 = new wd(3, b83Var, context2);
                    wdVar2.t(250L);
                    fkcVar.a(trim2, new ds7(wdVar2, wdVar, lcbVar, (byte) 12));
                    return;
                }
                lcbVar.setErrorText(".");
                ul.C3(-6.0f, lcbVar, null);
                by0.APP_ERROR.a();
                ul.G3(lcbVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        lp2 lp2Var = (lp2) this.c;
        String str = (String) this.e;
        ((wd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        lp2Var.b = -j;
        lp2Var.c = lp2Var.getMessagesController().M0(Long.valueOf(j));
        lp2Var.Z(str, this.b);
    }

    public og(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public og(e eVar, ut7 ut7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ut7Var;
        this.e = charSequence;
        this.b = z;
    }

    public og(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
