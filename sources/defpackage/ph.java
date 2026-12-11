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
public final class ph implements kx7, at5, u01, qk7, ak, ne9, tp3, td6, ud, li6, je9, sv2, wkc {
    public final byte a;
    public final int b;
    public final Object c;

    public ph(yr1 yr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = yr1Var;
        this.b = i;
    }

    @Override
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph.a(float[], long, int):void");
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        f30 f30Var = (f30) this.c;
        if (this.b == f30Var.b) {
            p30 p30Var = f30Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = am.M(64.0f);
            } else {
                i = 0;
            }
            g30 g30Var = p30Var.y1;
            ValueAnimator valueAnimator = p30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                p30Var.I2 = null;
            }
            if (g30Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(g30Var.getCustomPaddingRight(), i);
                p30Var.I2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    p30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                p30Var.I2.setInterpolator(new DecelerateInterpolator());
                p30Var.I2.addUpdateListener(new g0(p30Var, (byte) 11));
                p30Var.I2.start();
            }
            if (p30Var.X1.getTag() != null) {
                p30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        l86 l86Var;
        l86 l86Var2;
        d27 d27Var = (d27) this.c;
        int i = this.b;
        try {
            try {
                l86Var2 = (l86) ((pd6) obj).get();
                g5f.l(l86Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                hod.g("MediaSessionStub", "Library operation failed", e);
                String str = l86.d;
                lha lhaVar = new lha("no error message provided", -1, Bundle.EMPTY);
                l86Var = new l86(lhaVar.a, SystemClock.elapsedRealtime(), lhaVar);
                l86Var2 = l86Var;
                c27 c27Var = d27Var.e;
                c27Var.getClass();
                c27Var.d(i, l86Var2);
            } catch (CancellationException e2) {
                hod.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = l86.d;
                lha lhaVar2 = new lha("no error message provided", 1, Bundle.EMPTY);
                l86Var = new l86(lhaVar2.a, SystemClock.elapsedRealtime(), lhaVar2);
                l86Var2 = l86Var;
                c27 c27Var2 = d27Var.e;
                c27Var2.getClass();
                c27Var2.d(i, l86Var2);
            } catch (ExecutionException e3) {
                e = e3;
                hod.g("MediaSessionStub", "Library operation failed", e);
                String str3 = l86.d;
                lha lhaVar3 = new lha("no error message provided", -1, Bundle.EMPTY);
                l86Var = new l86(lhaVar3.a, SystemClock.elapsedRealtime(), lhaVar3);
                l86Var2 = l86Var;
                c27 c27Var22 = d27Var.e;
                c27Var22.getClass();
                c27Var22.d(i, l86Var2);
            }
            c27 c27Var222 = d27Var.e;
            c27Var222.getClass();
            c27Var222.d(i, l86Var2);
        } catch (RemoteException e4) {
            hod.g("MediaSessionStub", "Failed to send result to browser " + d27Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.D1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            ca7 ca7Var = (ca7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            ifa.B(this.b).q0(gfa.d(messageMedia2, ca7.B0(ca7Var.k), ca7Var, null, null, null, true, 0));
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
                ((ContactsActivity) obj).l0(view, i2, i);
                return;
            default:
                co7 co7Var = (co7) obj;
                yn7 yn7Var = co7Var.P1;
                HashSet hashSet = co7Var.U1;
                if (view instanceof vaa) {
                    TLRPC.User user = ((vaa) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        co7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = jh6.G(co7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        my0 my0Var = co7Var.c;
                        new m41(my0Var, co7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            my0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    yn7Var.b(true, hashSet, new un7(co7Var, (byte) 2), null);
                    co7Var.W0(true, false);
                    if (!TextUtils.isEmpty(co7Var.a2)) {
                        co7Var.a2 = null;
                        yn7Var.setText("");
                        am.r(co7Var.k2);
                        co7Var.V0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((r11) this.c).a).cancelRequest(this.b, true);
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
            jh6 D0 = jh6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = jh6.k(D0.O0(2131742243, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return jh6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void f(boolean z) {
        hw1 hw1Var = ((yr1) this.c).b;
        int i = this.b;
        if (i == 15 && ve2.T(hw1Var.e)) {
            TLRPC.Chat chat = hw1Var.e;
            if (!chat.megagroup || ve2.t0(chat)) {
                hw1Var.getMessagesController().V(2, hw1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            ru7 notificationCenter = hw1Var.getNotificationCenter();
            int i2 = ru7.s;
            notificationCenter.n(hw1Var, i2);
            hw1Var.getNotificationCenter().k(i2, new Object[0]);
            hw1Var.finishFragment();
            hw1Var.getNotificationCenter().k(ru7.L2, Long.valueOf(hw1Var.l6), hw1Var.f, hw1Var.e, Boolean.valueOf(z));
            return;
        }
        hw1Var.Ia(hw1Var.s4, z);
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return ((ms7) this.c).g1(this.b, ggcVar, view);
    }

    @Override
    public final void invoke(Object obj) {
        sn8 sn8Var = (sn8) obj;
        sn8Var.r(this.b, (my6) this.c);
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                String str = LaunchActivity.D1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    li7.s1(i2).I3("spambot", (e) j10.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                nn6 nn6Var = ((mn6) obj).h0;
                if (djc.t0 != i2) {
                    ((LaunchActivity) nn6Var.getParentActivity()).N0(i2);
                }
                nn6Var.finishFragment();
                return;
            case 17:
                m88 m88Var = ((x78) obj).a;
                m88Var.D1(m88Var.Z[i2]);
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
                profileActivity.q4();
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
                ((ie6) obj).c.g1(i, am.M(60.0f));
                return i;
            default:
                return ((zwa) obj).a.H1(i);
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                am.g3(new zt(i, i3, (le2) obj, (byte) 3), 16L);
                return;
            default:
                am.g3(new zt(i, i3, (ee2) obj, (byte) 4), 16L);
                return;
        }
    }

    public ph(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public ph(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
