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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class th implements te, qi7, ne3, qn3, sf7, pcf {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public th(yc ycVar, rjf rjfVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ycVar;
        this.e = rjfVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final wd9 b(int i, i8f i8fVar, int[] iArr) {
        qe3 qe3Var = (qe3) this.c;
        le3 le3Var = (le3) this.d;
        qe3Var.getClass();
        fe3 fe3Var = new fe3(qe3Var, le3Var);
        int i2 = ((int[]) this.e)[i];
        tr5 p = vr5.p();
        for (int i3 = 0; i3 < i8fVar.a; i3++) {
            p.c(new he3(i, i8fVar, i3, le3Var, iArr[i3], this.b, fe3Var, i2));
        }
        return p.g();
    }

    @Override
    public final void c(Exception exc) {
        fg9 fg9Var = (fg9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        aa0 aa0Var = (aa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new e49(fg9Var, countDownLatch, (byte) 23)).start();
            ExecutorService executorService = dkf.a;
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
        taskCompletionSource.trySetResult(aa0Var);
    }

    @Override
    public final void f(jxb jxbVar, String str) {
        boolean z;
        xo3 xo3Var = (xo3) this.c;
        rn3 rn3Var = (rn3) this.d;
        rn3 rn3Var2 = (rn3) this.e;
        if (xo3Var.r != 4) {
            return;
        }
        if (str == null) {
            xo3Var.K(3);
            xo3Var.N = rn3Var;
            xo3Var.I.f(false);
            xo3Var.j(0L, 240L);
            if (!this.b) {
                xo3Var.M = null;
            }
            xo3Var.w.e(rn3Var.a(), false);
            op3 op3Var = xo3Var.w;
            if (xo3Var.M != null) {
                z = true;
            } else {
                z = false;
            }
            op3Var.setRevert(z);
            xo3Var.H(false);
            xo3.L(jxbVar);
            return;
        }
        pm.i3(new ov2(xo3Var, str, rn3Var2, (byte) 11), Math.max(0L, (xo3Var.Z + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final boolean i(jxb jxbVar) {
        RectF rectF = ProfileActivity.o7;
        return ((ProfileActivity) this.c).a3((boolean[]) this.d, this.b, (e) this.e, jxbVar);
    }

    @Override
    public final void q(bf bfVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        j63 j63Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                au2 au2Var = (au2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                au2Var.accept(Boolean.TRUE);
                return;
            case 1:
                wu1 wu1Var = (wu1) this.c;
                boolean z2 = this.b;
                wu1Var.getClass();
                ((gg7) this.d).E2 = 1;
                gg7.g1().edit().putInt("secretWebpage2", wu1Var.getMessagesController().E2).commit();
                wu1Var.e6 = null;
                wu1Var.Fb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                jf7 jf7Var = (jf7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                lm9 lm9Var = (lm9) this.e;
                int i2 = lm9Var.b;
                if (!z3) {
                    jf7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    hkc d = lm9Var.d();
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
                        hkc d2 = lm9Var.d();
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
                        lm9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                yc ycVar = (yc) this.d;
                rjf rjfVar = (rjf) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ycVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(pm.N3(trim2.toString()))) {
                    pm.x1(ycVar);
                    if (!z4) {
                        j63Var = new j63();
                    }
                    bf bfVar2 = new bf(3, j63Var, context2);
                    bfVar2.r(250L);
                    rjfVar.a(trim2, new av6(bfVar2, bfVar, ycVar, (byte) 18));
                    return;
                }
                ycVar.setErrorText(".");
                pm.F3(-6.0f, ycVar, null);
                dy0.APP_ERROR.a();
                pm.J3(ycVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        zn2 zn2Var = (zn2) this.c;
        String str = (String) this.e;
        ((bf) this.d).dismiss();
        if (j == 0) {
            return;
        }
        zn2Var.b = -j;
        zn2Var.c = zn2Var.getMessagesController().O0(Long.valueOf(j));
        zn2Var.e0(str, this.b);
    }

    public th(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public th(e eVar, ss7 ss7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ss7Var;
        this.e = charSequence;
        this.b = z;
    }

    public th(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
