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
import org.telegram.tlgen.TLMethod_contacts_updateContactNote;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class qh implements qz7, ku5, r01, vm7, bk, qh9, gf6, yj6, mh9, mq3, vd, cw2, bqc {
    public final byte a;
    public final int b;
    public final Object c;

    public qh(qr1 qr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qr1Var;
        this.b = i;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                bm.h3(new au(i, i3, (re2) obj, (byte) 3), 16L);
                return;
            default:
                bm.h3(new au(i, i3, (ke2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final void a(float[] fArr, long j, int i) {
        yf6 yf6Var = (yf6) this.c;
        yf6Var.x.b.add(new l80(yf6Var, this.b, fArr, i, j));
    }

    @Override
    public final void accept(Object obj) {
        y96 y96Var;
        y96 y96Var2;
        g47 g47Var = (g47) this.c;
        int i = this.b;
        try {
            try {
                y96Var2 = (y96) ((cf6) obj).get();
                uaf.l(y96Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                rtd.g("MediaSessionStub", "Library operation failed", e);
                String str = y96.d;
                xka xkaVar = new xka("no error message provided", -1, Bundle.EMPTY);
                y96Var = new y96(xkaVar.a, SystemClock.elapsedRealtime(), xkaVar);
                y96Var2 = y96Var;
                f47 f47Var = g47Var.e;
                f47Var.getClass();
                f47Var.d(i, y96Var2);
            } catch (CancellationException e2) {
                rtd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = y96.d;
                xka xkaVar2 = new xka("no error message provided", 1, Bundle.EMPTY);
                y96Var = new y96(xkaVar2.a, SystemClock.elapsedRealtime(), xkaVar2);
                y96Var2 = y96Var;
                f47 f47Var2 = g47Var.e;
                f47Var2.getClass();
                f47Var2.d(i, y96Var2);
            } catch (ExecutionException e3) {
                e = e3;
                rtd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = y96.d;
                xka xkaVar3 = new xka("no error message provided", -1, Bundle.EMPTY);
                y96Var = new y96(xkaVar3.a, SystemClock.elapsedRealtime(), xkaVar3);
                y96Var2 = y96Var;
                f47 f47Var22 = g47Var.e;
                f47Var22.getClass();
                f47Var22.d(i, y96Var2);
            }
            f47 f47Var222 = g47Var.e;
            f47Var222.getClass();
            f47Var222.d(i, y96Var2);
        } catch (RemoteException e4) {
            rtd.g("MediaSessionStub", "Failed to send result to browser " + g47Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.G1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            fc7 fc7Var = (fc7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            pia.B(this.b).q0(nia.d(messageMedia2, fc7.E0(fc7Var.k), fc7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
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
            wi6 D0 = wi6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = wi6.k(D0.O0(2131742140, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return wi6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((o11) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return ((su7) this.c).c1(this.b, ykcVar, view);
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
                gq7 gq7Var = (gq7) obj;
                cq7 cq7Var = gq7Var.P1;
                HashSet hashSet = gq7Var.U1;
                if (view instanceof aea) {
                    TLRPC.User user = ((aea) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        gq7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = wi6.G(gq7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        iy0 iy0Var = gq7Var.c;
                        new j41(iy0Var, gq7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            iy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    cq7Var.b(true, hashSet, new zp7(gq7Var, (byte) 2), null);
                    gq7Var.X0(true, false);
                    if (!TextUtils.isEmpty(gq7Var.a2)) {
                        gq7Var.a2 = null;
                        cq7Var.setText("");
                        bm.r(gq7Var.k2);
                        gq7Var.W0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        oq8 oq8Var = (oq8) obj;
        oq8Var.r(this.b, (p07) this.c);
    }

    @Override
    public final void p(boolean z) {
        zv1 zv1Var = ((qr1) this.c).b;
        int i = this.b;
        if (i == 15 && bf2.T(zv1Var.e)) {
            TLRPC.Chat chat = zv1Var.e;
            if (!chat.megagroup || bf2.t0(chat)) {
                zv1Var.getMessagesController().V(2, zv1Var.m6, z);
                return;
            }
        }
        if (i != 15) {
            xw7 notificationCenter = zv1Var.getNotificationCenter();
            int i2 = xw7.s;
            notificationCenter.n(zv1Var, i2);
            zv1Var.getNotificationCenter().k(i2, new Object[0]);
            zv1Var.finishFragment();
            zv1Var.getNotificationCenter().k(xw7.L2, Long.valueOf(zv1Var.m6), zv1Var.f, zv1Var.e, Boolean.valueOf(z));
            return;
        }
        zv1Var.Ga(zv1Var.t4, z);
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                ((vf6) obj).c.g1(i, bm.M(60.0f));
                return i;
            default:
                return ((m0b) obj).a.I1(i);
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                cp6 cp6Var = ((bp6) obj).j0;
                if (znc.t0 != i2) {
                    ((LaunchActivity) cp6Var.getParentActivity()).P0(i2);
                }
                cp6Var.finishFragment();
                return;
            case 12:
            case 13:
            case 14:
            default:
                o6b o6bVar = (o6b) obj;
                s4d.P0(i2, o6bVar.H0, o6bVar.getContext());
                return;
            case 15:
                jb8 jb8Var = ((ua8) obj).a;
                jb8Var.D1(jb8Var.Z[i2]);
                return;
            case 16:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                TLRPC.UserFull a2 = profileActivity.getMessagesController().a2(profileActivity.e1);
                if (a2 != null) {
                    a2.flags2 &= -4194305;
                    a2.note = null;
                    profileActivity.getMessagesStorage().p2(a2, true);
                }
                TLMethod_contacts_updateContactNote tLMethod_contacts_updateContactNote = new TLMethod_contacts_updateContactNote();
                tLMethod_contacts_updateContactNote.id = profileActivity.getMessagesController().q1(profileActivity.e1);
                tLMethod_contacts_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_contacts_updateContactNote, null);
                profileActivity.s4();
                profileActivity.d.s(i2);
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        f30 f30Var = (f30) this.c;
        if (this.b == f30Var.b) {
            p30 p30Var = f30Var.e;
            Bitmap m = imageReceiver.m();
            if ((m != null && imageReceiver.B()) || imageReceiver.A()) {
                i = bm.M(64.0f);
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
                p30Var.Y1.setImageBitmap(m);
            }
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
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
