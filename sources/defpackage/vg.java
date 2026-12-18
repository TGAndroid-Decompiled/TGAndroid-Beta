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
public final class vg implements wd, mr7, ci3, ir3, qo7, joc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vg(omb ombVar, rvc rvcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ombVar;
        this.e = rvcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.v7;
        return ((ProfileActivity) this.c).W2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(Exception exc) {
        sr9 sr9Var = (sr9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        x90 x90Var = (x90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new of9(sr9Var, countDownLatch, (byte) 17)).start();
            ExecutorService executorService = dwc.a;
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
        taskCompletionSource.trySetResult(x90Var);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        boolean z;
        ns3 ns3Var = (ns3) this.c;
        jr3 jr3Var = (jr3) this.d;
        jr3 jr3Var2 = (jr3) this.e;
        if (ns3Var.r != 4) {
            return;
        }
        if (str == null) {
            ns3Var.J(3);
            ns3Var.N = jr3Var;
            ns3Var.I.f(false);
            ns3Var.j(0L, 240L);
            if (!this.b) {
                ns3Var.M = null;
            }
            ns3Var.w.e(jr3Var.a(), false);
            dt3 dt3Var = ns3Var.w;
            if (ns3Var.M != null) {
                z = true;
            } else {
                z = false;
            }
            dt3Var.setRevert(z);
            ns3Var.G(false);
            ns3.K(tL_error);
            return;
        }
        cm.g3(new l43(ns3Var, str, jr3Var2, (byte) 9), Math.max(0L, (ns3Var.Z + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final hp9 e(int i, nkc nkcVar, int[] iArr) {
        fi3 fi3Var = (fi3) this.c;
        ai3 ai3Var = (ai3) this.d;
        fi3Var.getClass();
        uh3 uh3Var = new uh3(fi3Var, ai3Var);
        int i2 = ((int[]) this.e)[i];
        sz5 p = uz5.p();
        for (int i3 = 0; i3 < nkcVar.a; i3++) {
            p.c(new wh3(i, nkcVar, i3, ai3Var, iArr[i3], this.b, uh3Var, i2));
        }
        return p.g();
    }

    @Override
    public final void p(ee eeVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        y93 y93Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                lx2 lx2Var = (lx2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                lx2Var.accept(Boolean.TRUE);
                return;
            case 1:
                zw1 zw1Var = (zw1) this.c;
                boolean z2 = this.b;
                zw1Var.getClass();
                ((ep7) this.d).E2 = 1;
                ep7.e1().edit().putInt("secretWebpage2", zw1Var.getMessagesController().E2).commit();
                zw1Var.c6 = null;
                zw1Var.yb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                ho7 ho7Var = (ho7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                hy9 hy9Var = (hy9) this.e;
                int i2 = hy9Var.b;
                if (!z3) {
                    ho7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = hy9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = hy9Var.d();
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
                        hy9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                omb ombVar = (omb) this.d;
                rvc rvcVar = (rvc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ombVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(cm.L3(trim2.toString()))) {
                    cm.w1(ombVar);
                    if (!z4) {
                        y93Var = new y93();
                    }
                    ee eeVar2 = new ee(3, y93Var, context2);
                    eeVar2.r(250L);
                    rvcVar.a(trim2, new a08(eeVar2, eeVar, ombVar, (byte) 12));
                    return;
                }
                ombVar.setErrorText(".");
                cm.D3(-6.0f, ombVar, null);
                uy0.APP_ERROR.a();
                cm.H3(ombVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        gr2 gr2Var = (gr2) this.c;
        String str = (String) this.e;
        ((ee) this.d).dismiss();
        if (j == 0) {
            return;
        }
        gr2Var.b = -j;
        gr2Var.c = gr2Var.getMessagesController().M0(Long.valueOf(j));
        gr2Var.g0(str, this.b);
    }

    public vg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public vg(e eVar, r18 r18Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = r18Var;
        this.e = charSequence;
        this.b = z;
    }

    public vg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
