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
public final class tg implements ud, tk7, rf3, go3, wh7, qdc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tg(ddb ddbVar, qkc qkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ddbVar;
        this.e = qkcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final void a(Exception exc) {
        oj9 oj9Var = (oj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        l90 l90Var = (l90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new yi9(oj9Var, countDownLatch, (byte) 3)).start();
            ExecutorService executorService = clc.a;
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
        return ((ProfileActivity) this.c).P2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        kp3 kp3Var = (kp3) this.c;
        ho3 ho3Var = (ho3) this.d;
        ho3 ho3Var2 = (ho3) this.e;
        if (kp3Var.r != 4) {
            return;
        }
        if (str == null) {
            kp3Var.J(3);
            kp3Var.K = ho3Var;
            kp3Var.F.f(false);
            kp3Var.l(0L, 240L);
            if (!this.b) {
                kp3Var.J = null;
            }
            kp3Var.w.e(ho3Var.a(), false);
            zp3 zp3Var = kp3Var.w;
            if (kp3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            zp3Var.setRevert(z);
            kp3Var.G(false);
            kp3.K(tL_error);
            return;
        }
        am.g3(new d13(kp3Var, str, ho3Var2, (byte) 10), Math.max(0L, (kp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final dh9 f(int i, z9c z9cVar, int[] iArr) {
        uf3 uf3Var = (uf3) this.c;
        pf3 pf3Var = (pf3) this.d;
        uf3Var.getClass();
        jf3 jf3Var = new jf3(uf3Var, pf3Var);
        int i2 = ((int[]) this.e)[i];
        yt5 p = bu5.p();
        for (int i3 = 0; i3 < z9cVar.a; i3++) {
            p.c(new lf3(i, z9cVar, i3, pf3Var, iArr[i3], this.b, jf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void p(ce ceVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        e83 e83Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                tv2 tv2Var = (tv2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                tv2Var.accept(Boolean.TRUE);
                return;
            case 1:
                hw1 hw1Var = (hw1) this.c;
                boolean z2 = this.b;
                hw1Var.getClass();
                ((li7) this.d).B2 = 1;
                li7.e1().edit().putInt("secretWebpage2", hw1Var.getMessagesController().B2).commit();
                hw1Var.Z5 = null;
                hw1Var.vb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                nh7 nh7Var = (nh7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                zp9 zp9Var = (zp9) this.e;
                int i2 = zp9Var.b;
                if (!z3) {
                    nh7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = zp9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = zp9Var.d();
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
                        zp9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                ddb ddbVar = (ddb) this.d;
                qkc qkcVar = (qkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ddbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(am.L3(trim2.toString()))) {
                    am.w1(ddbVar);
                    if (!z4) {
                        e83Var = new e83();
                    }
                    ce ceVar2 = new ce(3, e83Var, context2);
                    ceVar2.r(250L);
                    qkcVar.a(trim2, new xs7(ceVar2, ceVar, ddbVar, (byte) 12));
                    return;
                }
                ddbVar.setErrorText(".");
                am.D3(-6.0f, ddbVar, null);
                gy0.APP_ERROR.a();
                am.H3(ddbVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        pp2 pp2Var = (pp2) this.c;
        String str = (String) this.e;
        ((ce) this.d).dismiss();
        if (j == 0) {
            return;
        }
        pp2Var.b = -j;
        pp2Var.c = pp2Var.getMessagesController().M0(Long.valueOf(j));
        pp2Var.a0(str, this.b);
    }

    public tg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public tg(e eVar, nu7 nu7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = nu7Var;
        this.e = charSequence;
        this.b = z;
    }

    public tg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
