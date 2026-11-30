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
public final class ag implements fd, ph7, ud3, nm3, qe7, g9c {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ag(s8b s8bVar, ggc ggcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = s8bVar;
        this.e = ggcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.Z6;
        return ((ProfileActivity) this.c).D2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        on3 on3Var = (on3) this.c;
        om3 om3Var = (om3) this.d;
        om3 om3Var2 = (om3) this.e;
        if (on3Var.r != 4) {
            return;
        }
        if (str == null) {
            on3Var.J(3);
            on3Var.K = om3Var;
            on3Var.F.f(false);
            on3Var.l(0L, 240L);
            if (!this.b) {
                on3Var.J = null;
            }
            on3Var.w.e(om3Var.a(), false);
            eo3 eo3Var = on3Var.w;
            if (on3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            eo3Var.setRevert(z);
            on3Var.G(false);
            on3.K(tL_error);
            return;
        }
        hl.e3(new nv2(on3Var, str, om3Var2, (byte) 12), Math.max(0L, (on3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        if9 if9Var = (if9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        d80 d80Var = (d80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new c39(if9Var, countDownLatch, (byte) 19)).start();
            ExecutorService executorService = sgc.a;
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
        taskCompletionSource.trySetResult(d80Var);
    }

    @Override
    public final yc9 k(int i, r5c r5cVar, int[] iArr) {
        xd3 xd3Var = (xd3) this.c;
        sd3 sd3Var = (sd3) this.d;
        xd3Var.getClass();
        nd3 nd3Var = new nd3(xd3Var, sd3Var);
        int i2 = ((int[]) this.e)[i];
        pq5 p = sq5.p();
        for (int i3 = 0; i3 < r5cVar.a; i3++) {
            p.c(new od3(i, r5cVar, i3, sd3Var, iArr[i3], this.b, nd3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void run(long j) {
        ao2 ao2Var = (ao2) this.c;
        String str = (String) this.e;
        ((id) this.d).dismiss();
        if (j == 0) {
            return;
        }
        ao2Var.b = -j;
        ao2Var.c = ao2Var.getMessagesController().M0(Long.valueOf(j));
        ao2Var.Y(str, this.b);
    }

    @Override
    public final void u(id idVar, int i) {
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
                yt2 yt2Var = (yt2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                yt2Var.accept(Boolean.TRUE);
                return;
            case 1:
                cv1 cv1Var = (cv1) this.c;
                boolean z2 = this.b;
                cv1Var.getClass();
                ((ef7) this.d).z2 = 1;
                ef7.e1().edit().putInt("secretWebpage2", cv1Var.getMessagesController().z2).commit();
                cv1Var.Z5 = null;
                cv1Var.tb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                vd7 vd7Var = (vd7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                bm9 bm9Var = (bm9) this.e;
                int i2 = bm9Var.b;
                if (!z3) {
                    vd7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = bm9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = bm9Var.d();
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
                        bm9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                s8b s8bVar = (s8b) this.d;
                ggc ggcVar = (ggc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = s8bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(hl.J3(trim2.toString()))) {
                    hl.u1(s8bVar);
                    if (!z4) {
                        j63Var = new j63();
                    }
                    id idVar2 = new id(3, j63Var, context2);
                    idVar2.q(250L);
                    ggcVar.a(trim2, new jp7(idVar2, idVar, s8bVar, (byte) 12));
                    return;
                }
                s8bVar.setErrorText(".");
                hl.B3(-6.0f, s8bVar, null);
                yw0.APP_ERROR.a();
                hl.F3(s8bVar);
                return;
        }
    }

    public ag(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ag(e eVar, hq7 hq7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = hq7Var;
        this.e = charSequence;
        this.b = z;
    }

    public ag(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
