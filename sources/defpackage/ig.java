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
public final class ig implements nd, uj7, if3, yn3, wg7, wcc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ig(ccb ccbVar, yjc yjcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ccbVar;
        this.e = yjcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final void a(Exception exc) {
        ii9 ii9Var = (ii9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        b90 b90Var = (b90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            boolean z2 = false;
            new Thread(new hi9(ii9Var, countDownLatch, (byte) 0)).start();
            ExecutorService executorService = kkc.a;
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
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.a7;
        return ((ProfileActivity) this.c).E2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        dp3 dp3Var = (dp3) this.c;
        zn3 zn3Var = (zn3) this.d;
        zn3 zn3Var2 = (zn3) this.e;
        if (dp3Var.r != 4) {
            return;
        }
        if (str == null) {
            dp3Var.J(3);
            dp3Var.K = zn3Var;
            dp3Var.F.f(false);
            dp3Var.l(0L, 240L);
            if (!this.b) {
                dp3Var.J = null;
            }
            dp3Var.w.e(zn3Var.a(), false);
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
        pl.f3(new dx2(dp3Var, str, zn3Var2, (byte) 11), Math.max(0L, (dp3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final yf9 k(int i, f9c f9cVar, int[] iArr) {
        lf3 lf3Var = (lf3) this.c;
        gf3 gf3Var = (gf3) this.d;
        lf3Var.getClass();
        af3 af3Var = new af3(lf3Var, gf3Var);
        int i2 = ((int[]) this.e)[i];
        os5 p = rs5.p();
        for (int i3 = 0; i3 < f9cVar.a; i3++) {
            p.c(new cf3(i, f9cVar, i3, gf3Var, iArr[i3], this.b, af3Var, i2));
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
                        ef4.g(e, true);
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
                ((kh7) this.d).B2 = 1;
                kh7.e1().edit().putInt("secretWebpage2", bw1Var.getMessagesController().B2).commit();
                bw1Var.Z5 = null;
                bw1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                ag7 ag7Var = (ag7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                ap9 ap9Var = (ap9) this.e;
                int i2 = ap9Var.b;
                if (!z3) {
                    ag7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = ap9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = ap9Var.d();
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
                        ap9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                ccb ccbVar = (ccb) this.d;
                yjc yjcVar = (yjc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ccbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(pl.K3(trim2.toString()))) {
                    pl.v1(ccbVar);
                    if (!z4) {
                        w73Var = new w73();
                    }
                    qd qdVar2 = new qd(3, w73Var, context2);
                    qdVar2.q(250L);
                    yjcVar.a(trim2, new xr7(qdVar2, qdVar, ccbVar, (byte) 12));
                    return;
                }
                ccbVar.setErrorText(".");
                pl.C3(-6.0f, ccbVar, null);
                wx0.APP_ERROR.a();
                pl.G3(ccbVar);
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

    public ig(e eVar, nt7 nt7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = nt7Var;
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
