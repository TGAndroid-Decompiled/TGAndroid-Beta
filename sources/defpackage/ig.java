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
public final class ig implements nd, jj7, jf3, zn3, mg7, hbc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ig(qab qabVar, jic jicVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = qabVar;
        this.e = jicVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.a7;
        return ((ProfileActivity) this.c).E2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        dp3 dp3Var = (dp3) this.c;
        ao3 ao3Var = (ao3) this.d;
        ao3 ao3Var2 = (ao3) this.e;
        if (dp3Var.r != 4) {
            return;
        }
        if (str == null) {
            dp3Var.J(3);
            dp3Var.K = ao3Var;
            dp3Var.F.f(false);
            dp3Var.l(0L, 240L);
            if (!this.b) {
                dp3Var.J = null;
            }
            dp3Var.w.e(ao3Var.a(), false);
            sp3 sp3Var = dp3Var.w;
            if (dp3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            sp3Var.setRevert(z);
            dp3Var.G(false);
            dp3.K(tL_error);
            return;
        }
        pl.f3(new ex2(dp3Var, str, ao3Var2, (byte) 11), Math.max(0L, (dp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        ch9 ch9Var = (ch9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        b90 b90Var = (b90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new s49(ch9Var, countDownLatch, (byte) 20)).start();
            ExecutorService executorService = vic.a;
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
        taskCompletionSource.trySetResult(b90Var);
    }

    @Override
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        mf3 mf3Var = (mf3) this.c;
        hf3 hf3Var = (hf3) this.d;
        mf3Var.getClass();
        bf3 bf3Var = new bf3(mf3Var, hf3Var);
        int i2 = ((int[]) this.e)[i];
        hs5 p = ks5.p();
        for (int i3 = 0; i3 < r7cVar.a; i3++) {
            p.c(new df3(i, r7cVar, i3, hf3Var, iArr[i3], this.b, bf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void n(qd qdVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        x73 x73Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                mv2 mv2Var = (mv2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                mv2Var.accept(Boolean.TRUE);
                return;
            case 1:
                cw1 cw1Var = (cw1) this.c;
                boolean z2 = this.b;
                cw1Var.getClass();
                ((ah7) this.d).B2 = 1;
                ah7.e1().edit().putInt("secretWebpage2", cw1Var.getMessagesController().B2).commit();
                cw1Var.Z5 = null;
                cw1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                rf7 rf7Var = (rf7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                un9 un9Var = (un9) this.e;
                int i2 = un9Var.b;
                if (!z3) {
                    rf7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = un9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = un9Var.d();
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
                        un9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                qab qabVar = (qab) this.d;
                jic jicVar = (jic) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = qabVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(pl.K3(trim2.toString()))) {
                    pl.v1(qabVar);
                    if (!z4) {
                        x73Var = new x73();
                    }
                    qd qdVar2 = new qd(3, x73Var, context2);
                    qdVar2.q(250L);
                    jicVar.a(trim2, new cr7(qdVar2, qdVar, qabVar, (byte) 12));
                    return;
                }
                qabVar.setErrorText(".");
                pl.C3(-6.0f, qabVar, null);
                wx0.APP_ERROR.a();
                pl.G3(qabVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        hp2 hp2Var = (hp2) this.c;
        String str = (String) this.e;
        ((qd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        hp2Var.b = -j;
        hp2Var.c = hp2Var.getMessagesController().M0(Long.valueOf(j));
        hp2Var.Z(str, this.b);
    }

    public ig(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ig(e eVar, as7 as7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = as7Var;
        this.e = charSequence;
        this.b = z;
    }

    public ig(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
