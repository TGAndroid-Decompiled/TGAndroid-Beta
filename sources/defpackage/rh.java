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
public final class rh implements re, rl7, dg3, fp3, ti7, q0f {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rh(vcb vcbVar, w7f w7fVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = vcbVar;
        this.e = w7fVar;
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
        yj9 yj9Var = (yj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        fa0 fa0Var = (fa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new e89(yj9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = i8f.a;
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
        taskCompletionSource.trySetResult(fa0Var);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        mq3 mq3Var = (mq3) this.c;
        gp3 gp3Var = (gp3) this.d;
        gp3 gp3Var2 = (gp3) this.e;
        if (mq3Var.r != 4) {
            return;
        }
        if (str == null) {
            mq3Var.H(3);
            mq3Var.N = gp3Var;
            mq3Var.I.f(false);
            mq3Var.f(0L, 240L);
            if (!this.b) {
                mq3Var.M = null;
            }
            mq3Var.w.e(gp3Var.a(), false);
            dr3 dr3Var = mq3Var.w;
            if (mq3Var.M != null) {
                z = true;
            } else {
                z = false;
            }
            dr3Var.setRevert(z);
            mq3Var.E(false);
            mq3.J(tL_error);
            return;
        }
        nm.i3(new u03(mq3Var, str, gp3Var2, (byte) 10), Math.max(0L, (mq3Var.Z + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final oh9 g(int i, wwe wweVar, int[] iArr) {
        gg3 gg3Var = (gg3) this.c;
        bg3 bg3Var = (bg3) this.d;
        gg3Var.getClass();
        vf3 vf3Var = new vf3(gg3Var, bg3Var);
        int i2 = ((int[]) this.e)[i];
        bv5 p = dv5.p();
        for (int i3 = 0; i3 < wweVar.a; i3++) {
            p.c(new xf3(i, wweVar, i3, bg3Var, iArr[i3], this.b, vf3Var, i2));
        }
        return p.g();
    }

    @Override
    public final void run(long j) {
        mp2 mp2Var = (mp2) this.c;
        String str = (String) this.e;
        ((ze) this.d).dismiss();
        if (j == 0) {
            return;
        }
        mp2Var.b = -j;
        mp2Var.c = mp2Var.getMessagesController().O0(Long.valueOf(j));
        mp2Var.h0(str, this.b);
    }

    @Override
    public final void u(ze zeVar, int i) {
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
                ov2 ov2Var = (ov2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                ov2Var.accept(Boolean.TRUE);
                return;
            case 1:
                yv1 yv1Var = (yv1) this.c;
                boolean z2 = this.b;
                yv1Var.getClass();
                ((gj7) this.d).E2 = 1;
                gj7.g1().edit().putInt("secretWebpage2", yv1Var.getMessagesController().E2).commit();
                yv1Var.e6 = null;
                yv1Var.Fb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                ki7 ki7Var = (ki7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                jq9 jq9Var = (jq9) this.e;
                int i2 = jq9Var.b;
                if (!z3) {
                    ki7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = jq9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = jq9Var.d();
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
                        jq9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                vcb vcbVar = (vcb) this.d;
                w7f w7fVar = (w7f) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = vcbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(nm.N3(trim2.toString()))) {
                    nm.x1(vcbVar);
                    if (!z4) {
                        x73Var = new x73();
                    }
                    ze zeVar2 = new ze(3, x73Var, context2);
                    zeVar2.r(250L);
                    w7fVar.a(trim2, new bg7(zeVar2, zeVar, vcbVar, (byte) 16));
                    return;
                }
                vcbVar.setErrorText(".");
                nm.F3(-6.0f, vcbVar, null);
                oy0.APP_ERROR.a();
                nm.J3(vcbVar);
                return;
        }
    }

    public rh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public rh(e eVar, uv7 uv7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = uv7Var;
        this.e = charSequence;
        this.b = z;
    }

    public rh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
