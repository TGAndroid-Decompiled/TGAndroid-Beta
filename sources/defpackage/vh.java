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
public final class vh implements we, ys7, hj3, ms3, bq7, pqc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vh(lob lobVar, dyc dycVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = lobVar;
        this.e = dycVar;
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
        kt9 kt9Var = (kt9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        xa0 xa0Var = (xa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new bh9(kt9Var, countDownLatch, (byte) 21)).start();
            ExecutorService executorService = pyc.a;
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
        taskCompletionSource.trySetResult(xa0Var);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        ut3 ut3Var = (ut3) this.c;
        ns3 ns3Var = (ns3) this.d;
        ns3 ns3Var2 = (ns3) this.e;
        if (ut3Var.r != 4) {
            return;
        }
        if (str == null) {
            ut3Var.J(3);
            ut3Var.N = ns3Var;
            ut3Var.I.f(false);
            ut3Var.j(0L, 240L);
            if (!this.b) {
                ut3Var.M = null;
            }
            ut3Var.w.e(ns3Var.a(), false);
            ku3 ku3Var = ut3Var.w;
            if (ut3Var.M != null) {
                z = true;
            } else {
                z = false;
            }
            ku3Var.setRevert(z);
            ut3Var.G(false);
            ut3.K(tL_error);
            return;
        }
        cn.h3(new x33(ut3Var, str, ns3Var2, (byte) 10), Math.max(0L, (ut3Var.Z + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final zq9 e(int i, rmc rmcVar, int[] iArr) {
        kj3 kj3Var = (kj3) this.c;
        fj3 fj3Var = (fj3) this.d;
        kj3Var.getClass();
        zi3 zi3Var = new zi3(kj3Var, fj3Var);
        int i2 = ((int[]) this.e)[i];
        z06 p = b16.p();
        for (int i3 = 0; i3 < rmcVar.a; i3++) {
            p.c(new bj3(i, rmcVar, i3, fj3Var, iArr[i3], this.b, zi3Var, i2));
        }
        return p.g();
    }

    @Override
    public final void run(long j) {
        js2 js2Var = (js2) this.c;
        String str = (String) this.e;
        ((ef) this.d).dismiss();
        if (j == 0) {
            return;
        }
        js2Var.b = -j;
        js2Var.c = js2Var.getMessagesController().N0(Long.valueOf(j));
        js2Var.g0(str, this.b);
    }

    @Override
    public final void y(ef efVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        cb3 cb3Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                oy2 oy2Var = (oy2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                oy2Var.accept(Boolean.TRUE);
                return;
            case 1:
                yx1 yx1Var = (yx1) this.c;
                boolean z2 = this.b;
                yx1Var.getClass();
                ((pq7) this.d).E2 = 1;
                pq7.f1().edit().putInt("secretWebpage2", yx1Var.getMessagesController().E2).commit();
                yx1Var.d6 = null;
                yx1Var.Bb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                sp7 sp7Var = (sp7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                yz9 yz9Var = (yz9) this.e;
                int i2 = yz9Var.b;
                if (!z3) {
                    sp7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = yz9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = yz9Var.d();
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
                        yz9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                lob lobVar = (lob) this.d;
                dyc dycVar = (dyc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = lobVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(cn.M3(trim2.toString()))) {
                    cn.x1(lobVar);
                    if (!z4) {
                        cb3Var = new cb3();
                    }
                    ef efVar2 = new ef(3, cb3Var, context2);
                    efVar2.r(250L);
                    dycVar.a(trim2, new n18(efVar2, efVar, lobVar, (byte) 15));
                    return;
                }
                lobVar.setErrorText(".");
                cn.E3(-6.0f, lobVar, null);
                tz0.APP_ERROR.a();
                cn.I3(lobVar);
                return;
        }
    }

    public vh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public vh(e eVar, f38 f38Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = f38Var;
        this.e = charSequence;
        this.b = z;
    }

    public vh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
