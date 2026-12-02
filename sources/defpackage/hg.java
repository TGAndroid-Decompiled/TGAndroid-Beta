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
public final class hg implements md, jj7, if3, yn3, lg7, hbc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hg(qab qabVar, jic jicVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = qabVar;
        this.e = jicVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.Z6;
        return ((ProfileActivity) this.c).E2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        cp3 cp3Var = (cp3) this.c;
        zn3 zn3Var = (zn3) this.d;
        zn3 zn3Var2 = (zn3) this.e;
        if (cp3Var.r != 4) {
            return;
        }
        if (str == null) {
            cp3Var.J(3);
            cp3Var.K = zn3Var;
            cp3Var.F.f(false);
            cp3Var.l(0L, 240L);
            if (!this.b) {
                cp3Var.J = null;
            }
            cp3Var.w.e(zn3Var.a(), false);
            rp3 rp3Var = cp3Var.w;
            if (cp3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            rp3Var.setRevert(z);
            cp3Var.G(false);
            cp3.K(tL_error);
            return;
        }
        ol.e3(new dx2(cp3Var, str, zn3Var2, (byte) 11), Math.max(0L, (cp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        ch9 ch9Var = (ch9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        a90 a90Var = (a90) this.e;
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
        taskCompletionSource.trySetResult(a90Var);
    }

    @Override
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        lf3 lf3Var = (lf3) this.c;
        gf3 gf3Var = (gf3) this.d;
        lf3Var.getClass();
        af3 af3Var = new af3(lf3Var, gf3Var);
        int i2 = ((int[]) this.e)[i];
        gs5 p = js5.p();
        for (int i3 = 0; i3 < r7cVar.a; i3++) {
            p.c(new cf3(i, r7cVar, i3, gf3Var, iArr[i3], this.b, af3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void n(pd pdVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        w73 w73Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                lv2 lv2Var = (lv2) this.e;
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
                lv2Var.accept(Boolean.TRUE);
                return;
            case 1:
                bw1 bw1Var = (bw1) this.c;
                boolean z2 = this.b;
                bw1Var.getClass();
                ((zg7) this.d).z2 = 1;
                zg7.e1().edit().putInt("secretWebpage2", bw1Var.getMessagesController().z2).commit();
                bw1Var.Z5 = null;
                bw1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                qf7 qf7Var = (qf7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                vn9 vn9Var = (vn9) this.e;
                int i2 = vn9Var.b;
                if (!z3) {
                    qf7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = vn9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = vn9Var.d();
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
                        vn9Var.a(trim, tL_inlineButtonTypeUserProfile);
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
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(ol.J3(trim2.toString()))) {
                    ol.u1(qabVar);
                    if (!z4) {
                        w73Var = new w73();
                    }
                    pd pdVar2 = new pd(3, w73Var, context2);
                    pdVar2.q(250L);
                    jicVar.a(trim2, new cr7(pdVar2, pdVar, qabVar, (byte) 12));
                    return;
                }
                qabVar.setErrorText(".");
                ol.B3(-6.0f, qabVar, null);
                vx0.APP_ERROR.a();
                ol.F3(qabVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        gp2 gp2Var = (gp2) this.c;
        String str = (String) this.e;
        ((pd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        gp2Var.b = -j;
        gp2Var.c = gp2Var.getMessagesController().M0(Long.valueOf(j));
        gp2Var.Z(str, this.b);
    }

    public hg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public hg(e eVar, as7 as7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = as7Var;
        this.e = charSequence;
        this.b = z;
    }

    public hg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
