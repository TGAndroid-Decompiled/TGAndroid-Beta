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
public final class ug implements vd, ym7, bg3, uo3, bk7, jic {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ug(qgb qgbVar, vpc vpcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = qgbVar;
        this.e = vpcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.g7;
        return ((ProfileActivity) this.c).R2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(Exception exc) {
        qm9 qm9Var = (qm9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        m90 m90Var = (m90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new yc9(qm9Var, countDownLatch, (byte) 9)).start();
            ExecutorService executorService = hqc.a;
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
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        cq3 cq3Var = (cq3) this.c;
        vo3 vo3Var = (vo3) this.d;
        vo3 vo3Var2 = (vo3) this.e;
        if (cq3Var.r != 4) {
            return;
        }
        if (str == null) {
            cq3Var.J(3);
            cq3Var.K = vo3Var;
            cq3Var.F.f(false);
            cq3Var.l(0L, 240L);
            if (!this.b) {
                cq3Var.J = null;
            }
            cq3Var.w.e(vo3Var.a(), false);
            sq3 sq3Var = cq3Var.w;
            if (cq3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            sq3Var.setRevert(z);
            cq3Var.G(false);
            cq3.K(tL_error);
            return;
        }
        bm.h3(new n13(cq3Var, str, vo3Var2, (byte) 10), Math.max(0L, (cq3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final gk9 k(int i, sec secVar, int[] iArr) {
        eg3 eg3Var = (eg3) this.c;
        zf3 zf3Var = (zf3) this.d;
        eg3Var.getClass();
        tf3 tf3Var = new tf3(eg3Var, zf3Var);
        int i2 = ((int[]) this.e)[i];
        iv5 p = lv5.p();
        for (int i3 = 0; i3 < secVar.a; i3++) {
            p.c(new vf3(i, secVar, i3, zf3Var, iArr[i3], this.b, tf3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void run(long j) {
        zp2 zp2Var = (zp2) this.c;
        String str = (String) this.e;
        ((de) this.d).dismiss();
        if (j == 0) {
            return;
        }
        zp2Var.b = -j;
        zp2Var.c = zp2Var.getMessagesController().M0(Long.valueOf(j));
        zp2Var.Z(str, this.b);
    }

    @Override
    public final void u(de deVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        n83 n83Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                dw2 dw2Var = (dw2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                dw2Var.accept(Boolean.TRUE);
                return;
            case 1:
                zv1 zv1Var = (zv1) this.c;
                boolean z2 = this.b;
                zv1Var.getClass();
                ((pk7) this.d).B2 = 1;
                pk7.e1().edit().putInt("secretWebpage2", zv1Var.getMessagesController().B2).commit();
                zv1Var.a6 = null;
                zv1Var.tb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                sj7 sj7Var = (sj7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                et9 et9Var = (et9) this.e;
                int i2 = et9Var.b;
                if (!z3) {
                    sj7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = et9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = et9Var.d();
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
                        et9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                qgb qgbVar = (qgb) this.d;
                vpc vpcVar = (vpc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = qgbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.M3(trim2.toString()))) {
                    bm.x1(qgbVar);
                    if (!z4) {
                        n83Var = new n83();
                    }
                    de deVar2 = new de(3, n83Var, context2);
                    deVar2.r(250L);
                    vpcVar.a(trim2, new dv7(deVar2, deVar, qgbVar, (byte) 15));
                    return;
                }
                qgbVar.setErrorText(".");
                bm.E3(-6.0f, qgbVar, null);
                cy0.APP_ERROR.a();
                bm.I3(qgbVar);
                return;
        }
    }

    public ug(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ug(e eVar, tw7 tw7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = tw7Var;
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
