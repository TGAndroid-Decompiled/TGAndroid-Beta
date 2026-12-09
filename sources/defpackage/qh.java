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
public final class qh implements xx7, bt5, u01, dl7, bk, we9, up3, ud6, mi6, vd, se9, uv2, flc {
    public final byte a;
    public final int b;
    public final Object c;

    public qh(as1 as1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = as1Var;
        this.b = i;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                bm.g3(new zt(i, i3, (me2) obj, (byte) 3), 16L);
                return;
            default:
                bm.g3(new zt(i, i3, (ge2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh.a(float[], long, int):void");
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        g30 g30Var = (g30) this.c;
        if (this.b == g30Var.b) {
            q30 q30Var = g30Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = bm.M(64.0f);
            } else {
                i = 0;
            }
            h30 h30Var = q30Var.y1;
            ValueAnimator valueAnimator = q30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                q30Var.I2 = null;
            }
            if (h30Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(h30Var.getCustomPaddingRight(), i);
                q30Var.I2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    q30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                q30Var.I2.setInterpolator(new DecelerateInterpolator());
                q30Var.I2.addUpdateListener(new g0(q30Var, (byte) 11));
                q30Var.I2.start();
            }
            if (q30Var.X1.getTag() != null) {
                q30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        n86 n86Var;
        n86 n86Var2;
        p27 p27Var = (p27) this.c;
        int i = this.b;
        try {
            try {
                n86Var2 = (n86) ((qd6) obj).get();
                p5f.l(n86Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                ood.g("MediaSessionStub", "Library operation failed", e);
                String str = n86.d;
                tha thaVar = new tha("no error message provided", -1, Bundle.EMPTY);
                n86Var = new n86(thaVar.a, SystemClock.elapsedRealtime(), thaVar);
                n86Var2 = n86Var;
                o27 o27Var = p27Var.e;
                o27Var.getClass();
                o27Var.d(i, n86Var2);
            } catch (CancellationException e2) {
                ood.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = n86.d;
                tha thaVar2 = new tha("no error message provided", 1, Bundle.EMPTY);
                n86Var = new n86(thaVar2.a, SystemClock.elapsedRealtime(), thaVar2);
                n86Var2 = n86Var;
                o27 o27Var2 = p27Var.e;
                o27Var2.getClass();
                o27Var2.d(i, n86Var2);
            } catch (ExecutionException e3) {
                e = e3;
                ood.g("MediaSessionStub", "Library operation failed", e);
                String str3 = n86.d;
                tha thaVar3 = new tha("no error message provided", -1, Bundle.EMPTY);
                n86Var = new n86(thaVar3.a, SystemClock.elapsedRealtime(), thaVar3);
                n86Var2 = n86Var;
                o27 o27Var22 = p27Var.e;
                o27Var22.getClass();
                o27Var22.d(i, n86Var2);
            }
            o27 o27Var222 = p27Var.e;
            o27Var222.getClass();
            o27Var222.d(i, n86Var2);
        } catch (RemoteException e4) {
            ood.g("MediaSessionStub", "Failed to send result to browser " + p27Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            pa7 pa7Var = (pa7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            qfa.B(this.b).q0(ofa.d(messageMedia2, pa7.B0(pa7Var.k), pa7Var, null, null, null, z, i2));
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
                po7 po7Var = (po7) obj;
                lo7 lo7Var = po7Var.P1;
                HashSet hashSet = po7Var.U1;
                if (view instanceof cba) {
                    TLRPC.User user = ((cba) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        po7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = kh6.G(po7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        my0 my0Var = po7Var.c;
                        new m41(my0Var, po7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            my0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    lo7Var.b(true, hashSet, new ho7(po7Var, (byte) 2), null);
                    po7Var.W0(true, false);
                    if (!TextUtils.isEmpty(po7Var.a2)) {
                        po7Var.a2 = null;
                        lo7Var.setText("");
                        bm.r(po7Var.k2);
                        po7Var.V0(true, true);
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
            kh6 D0 = kh6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = kh6.k(D0.O0(2131742257, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return kh6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void g(boolean z) {
        kw1 kw1Var = ((as1) this.c).b;
        int i = this.b;
        if (i == 15 && we2.T(kw1Var.e)) {
            TLRPC.Chat chat = kw1Var.e;
            if (!chat.megagroup || we2.t0(chat)) {
                kw1Var.getMessagesController().V(2, kw1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            dv7 notificationCenter = kw1Var.getNotificationCenter();
            int i2 = dv7.s;
            notificationCenter.n(kw1Var, i2);
            kw1Var.getNotificationCenter().k(i2, new Object[0]);
            kw1Var.finishFragment();
            kw1Var.getNotificationCenter().k(dv7.L2, Long.valueOf(kw1Var.l6), kw1Var.f, kw1Var.e, Boolean.valueOf(z));
            return;
        }
        kw1Var.Ha(kw1Var.s4, z);
    }

    @Override
    public final void invoke(Object obj) {
        co8 co8Var = (co8) obj;
        co8Var.r(this.b, (yy6) this.c);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return ((zs7) this.c).e1(this.b, sgcVar, view);
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    xi7.s1(i2).I3("spambot", (e) k10.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                nn6 nn6Var = ((mn6) obj).h0;
                if (njc.t0 != i2) {
                    ((LaunchActivity) nn6Var.getParentActivity()).N0(i2);
                }
                nn6Var.finishFragment();
                return;
            case 17:
                w88 w88Var = ((h88) obj).a;
                w88Var.C1(w88Var.Z[i2]);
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
                profileActivity.d.s(i2);
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((je6) obj).c.g1(i, bm.M(60.0f));
                return i;
            default:
                return ((fxa) obj).a.H1(i);
        }
    }

    public qh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public qh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
