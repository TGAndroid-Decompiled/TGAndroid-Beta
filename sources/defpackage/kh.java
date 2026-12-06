package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class kh implements sw7, xr5, p01, xj7, vj, rd9, rp3, pc6, hh6, td, nd9, ov2, lkc {
    public final byte a;
    public final int b;
    public final Object c;

    public kh(vr1 vr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = vr1Var;
        this.b = i;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                ul.f3(new tt(i, i3, (ie2) obj, (byte) 3), 16L);
                return;
            default:
                ul.f3(new tt(i, i3, (be2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.a(float[], long, int):void");
    }

    @Override
    public final void accept(Object obj) {
        g76 g76Var;
        g76 g76Var2;
        l17 l17Var = (l17) this.c;
        int i = this.b;
        try {
            try {
                g76Var2 = (g76) ((lc6) obj).get();
                u4f.l(g76Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                vnd.g("MediaSessionStub", "Library operation failed", e);
                String str = g76.d;
                yga ygaVar = new yga("no error message provided", -1, Bundle.EMPTY);
                g76Var = new g76(ygaVar.a, SystemClock.elapsedRealtime(), ygaVar);
                g76Var2 = g76Var;
                k17 k17Var = l17Var.e;
                k17Var.getClass();
                k17Var.d(i, g76Var2);
            } catch (CancellationException e2) {
                vnd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = g76.d;
                yga ygaVar2 = new yga("no error message provided", 1, Bundle.EMPTY);
                g76Var = new g76(ygaVar2.a, SystemClock.elapsedRealtime(), ygaVar2);
                g76Var2 = g76Var;
                k17 k17Var2 = l17Var.e;
                k17Var2.getClass();
                k17Var2.d(i, g76Var2);
            } catch (ExecutionException e3) {
                e = e3;
                vnd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = g76.d;
                yga ygaVar3 = new yga("no error message provided", -1, Bundle.EMPTY);
                g76Var = new g76(ygaVar3.a, SystemClock.elapsedRealtime(), ygaVar3);
                g76Var2 = g76Var;
                k17 k17Var22 = l17Var.e;
                k17Var22.getClass();
                k17Var22.d(i, g76Var2);
            }
            k17 k17Var222 = l17Var.e;
            k17Var222.getClass();
            k17Var222.d(i, g76Var2);
        } catch (RemoteException e4) {
            vnd.g("MediaSessionStub", "Failed to send result to browser " + l17Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            k97 k97Var = (k97) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            vea.B(this.b).q0(tea.d(messageMedia2, k97.B0(k97Var.k), k97Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                return;
            default:
                in7 in7Var = (in7) obj;
                fn7 fn7Var = in7Var.P1;
                HashSet hashSet = in7Var.U1;
                if (view instanceof haa) {
                    TLRPC.User user = ((haa) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        in7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = fg6.G(in7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        hy0 hy0Var = in7Var.c;
                        new h41(hy0Var, in7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            hy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    fn7Var.b(true, hashSet, new bn7(in7Var, (byte) 2), null);
                    in7Var.W0(true, false);
                    if (!TextUtils.isEmpty(in7Var.a2)) {
                        in7Var.a2 = null;
                        fn7Var.setText("");
                        ul.r(in7Var.k2);
                        in7Var.V0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((m11) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final String d(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) == i2) {
            fg6 D0 = fg6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = fg6.k(D0.O0(2131742266, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return fg6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return ((rr7) this.c).c1(this.b, yfcVar, view);
    }

    @Override
    public final void i(boolean z) {
        gw1 gw1Var = ((vr1) this.c).b;
        int i = this.b;
        if (i == 15 && se2.T(gw1Var.e)) {
            TLRPC.Chat chat = gw1Var.e;
            if (!chat.megagroup || se2.t0(chat)) {
                gw1Var.getMessagesController().V(2, gw1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            yt7 notificationCenter = gw1Var.getNotificationCenter();
            int i2 = yt7.s;
            notificationCenter.n(gw1Var, i2);
            gw1Var.getNotificationCenter().k(i2, new Object[0]);
            gw1Var.finishFragment();
            gw1Var.getNotificationCenter().k(yt7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
            return;
        }
        gw1Var.Ha(gw1Var.s4, z);
    }

    @Override
    public final void invoke(Object obj) {
        vm8 vm8Var = (vm8) obj;
        vm8Var.r(this.b, (tx6) this.c);
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    qh7.s1(i2).I3("spambot", (e) f10.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                im6 im6Var = ((hm6) obj).h0;
                if (uic.t0 != i2) {
                    ((LaunchActivity) im6Var.getParentActivity()).N0(i2);
                }
                im6Var.finishFragment();
                return;
            case 17:
                r78 r78Var = ((c78) obj).a;
                r78Var.C1(r78Var.Z[i2]);
                return;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().m2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.p4();
                profileActivity.d.r(i2);
                return;
        }
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ed6) obj).c.g1(i, ul.M(60.0f));
                return i;
            default:
                return ((jwa) obj).a.H1(i);
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        b30 b30Var = (b30) this.c;
        if (this.b == b30Var.b) {
            l30 l30Var = b30Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = ul.M(64.0f);
            } else {
                i = 0;
            }
            c30 c30Var = l30Var.y1;
            ValueAnimator valueAnimator = l30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                l30Var.I2 = null;
            }
            if (c30Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(c30Var.getCustomPaddingRight(), i);
                l30Var.I2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    l30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                l30Var.I2.setInterpolator(new DecelerateInterpolator());
                l30Var.I2.addUpdateListener(new g0(l30Var, (byte) 10));
                l30Var.I2.start();
            }
            if (l30Var.X1.getTag() != null) {
                l30Var.Y1.setImageBitmap(n);
            }
        }
    }

    public kh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public kh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
