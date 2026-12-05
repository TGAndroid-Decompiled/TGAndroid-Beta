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
public final class eh implements lw7, qr5, k01, rj7, pj, id9, mp3, kc6, ch6, nd, ed9, kv2, ekc {
    public final byte a;
    public final int b;
    public final Object c;

    public eh(pr1 pr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = pr1Var;
        this.b = i;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh.a(float[], long, int):void");
    }

    @Override
    public final void accept(Object obj) {
        b76 b76Var;
        b76 b76Var2;
        f17 f17Var = (f17) this.c;
        int i = this.b;
        try {
            try {
                b76Var2 = (b76) ((gc6) obj).get();
                q4f.l(b76Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                qnd.g("MediaSessionStub", "Library operation failed", e);
                String str = b76.d;
                nga ngaVar = new nga("no error message provided", -1, Bundle.EMPTY);
                b76Var = new b76(ngaVar.a, SystemClock.elapsedRealtime(), ngaVar);
                b76Var2 = b76Var;
                e17 e17Var = f17Var.e;
                e17Var.getClass();
                e17Var.d(i, b76Var2);
            } catch (CancellationException e2) {
                qnd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = b76.d;
                nga ngaVar2 = new nga("no error message provided", 1, Bundle.EMPTY);
                b76Var = new b76(ngaVar2.a, SystemClock.elapsedRealtime(), ngaVar2);
                b76Var2 = b76Var;
                e17 e17Var2 = f17Var.e;
                e17Var2.getClass();
                e17Var2.d(i, b76Var2);
            } catch (ExecutionException e3) {
                e = e3;
                qnd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = b76.d;
                nga ngaVar3 = new nga("no error message provided", -1, Bundle.EMPTY);
                b76Var = new b76(ngaVar3.a, SystemClock.elapsedRealtime(), ngaVar3);
                b76Var2 = b76Var;
                e17 e17Var22 = f17Var.e;
                e17Var22.getClass();
                e17Var22.d(i, b76Var2);
            }
            e17 e17Var222 = f17Var.e;
            e17Var222.getClass();
            e17Var222.d(i, b76Var2);
        } catch (RemoteException e4) {
            qnd.g("MediaSessionStub", "Failed to send result to browser " + f17Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            e97 e97Var = (e97) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            kea.B(this.b).q0(iea.d(messageMedia2, e97.B0(e97Var.k), e97Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        w20 w20Var = (w20) this.c;
        if (this.b == w20Var.b) {
            g30 g30Var = w20Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = pl.M(64.0f);
            } else {
                i = 0;
            }
            x20 x20Var = g30Var.y1;
            ValueAnimator valueAnimator = g30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                g30Var.I2 = null;
            }
            if (x20Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(x20Var.getCustomPaddingRight(), i);
                g30Var.I2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    g30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                g30Var.I2.setInterpolator(new DecelerateInterpolator());
                g30Var.I2.addUpdateListener(new g0(g30Var, (byte) 10));
                g30Var.I2.start();
            }
            if (g30Var.X1.getTag() != null) {
                g30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) == i2) {
            ag6 D0 = ag6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = ag6.k(D0.O0(2131742265, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return ag6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((h11) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return ((lr7) this.c).b1(this.b, rfcVar, view);
    }

    @Override
    public final boolean e0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                return;
            default:
                cn7 cn7Var = (cn7) obj;
                zm7 zm7Var = cn7Var.P1;
                HashSet hashSet = cn7Var.U1;
                if (view instanceof w9a) {
                    TLRPC.User user = ((w9a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        cn7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = ag6.G(cn7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        cy0 cy0Var = cn7Var.c;
                        new c41(cy0Var, cn7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            cy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    zm7Var.b(true, hashSet, new vm7(cn7Var, (byte) 2), null);
                    cn7Var.W0(true, false);
                    if (!TextUtils.isEmpty(cn7Var.a2)) {
                        cn7Var.a2 = null;
                        zm7Var.setText("");
                        pl.r(cn7Var.k2);
                        cn7Var.V0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(boolean z) {
        bw1 bw1Var = ((pr1) this.c).b;
        int i = this.b;
        if (i == 15 && ne2.T(bw1Var.e)) {
            TLRPC.Chat chat = bw1Var.e;
            if (!chat.megagroup || ne2.t0(chat)) {
                bw1Var.getMessagesController().V(2, bw1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            rt7 notificationCenter = bw1Var.getNotificationCenter();
            int i2 = rt7.s;
            notificationCenter.n(bw1Var, i2);
            bw1Var.getNotificationCenter().k(i2, new Object[0]);
            bw1Var.finishFragment();
            bw1Var.getNotificationCenter().k(rt7.L2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
            return;
        }
        bw1Var.Ha(bw1Var.s4, z);
    }

    @Override
    public final void invoke(Object obj) {
        om8 om8Var = (om8) obj;
        om8Var.r(this.b, (nx6) this.c);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    kh7.s1(i2).I3("spambot", (e) a10.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                dm6 dm6Var = ((cm6) obj).h0;
                if (nic.t0 != i2) {
                    ((LaunchActivity) dm6Var.getParentActivity()).N0(i2);
                }
                dm6Var.finishFragment();
                return;
            case 17:
                k78 k78Var = ((v68) obj).a;
                k78Var.C1(k78Var.Z[i2]);
                return;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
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
                profileActivity.f4();
                profileActivity.d.s(i2);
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
                ((zc6) obj).c.g1(i, pl.M(60.0f));
                return i;
            default:
                return ((bwa) obj).a.G1(i);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                pl.f3(new ot(i, i3, (de2) obj, (byte) 3), 16L);
                return;
            default:
                pl.f3(new ot(i, i3, (wd2) obj, (byte) 4), 16L);
                return;
        }
    }

    public eh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public eh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
