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
public final class eh implements bv7, jr5, k01, gj7, pj, bc9, mp3, ac6, sg6, nd, xb9, lv2, pic {
    public final byte a;
    public final int b;
    public final Object c;

    public eh(qr1 qr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qr1Var;
        this.b = i;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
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
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh.a(float[], long, int):void");
    }

    @Override
    public final void accept(Object obj) {
        s66 s66Var;
        s66 s66Var2;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        try {
            try {
                s66Var2 = (s66) ((wb6) obj).get();
                v2f.l(s66Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                amd.g("MediaSessionStub", "Library operation failed", e);
                String str = s66.d;
                gfa gfaVar = new gfa("no error message provided", -1, Bundle.EMPTY);
                s66Var = new s66(gfaVar.a, SystemClock.elapsedRealtime(), gfaVar);
                s66Var2 = s66Var;
                t07 t07Var = u07Var.e;
                t07Var.getClass();
                t07Var.d(i, s66Var2);
            } catch (CancellationException e2) {
                amd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = s66.d;
                gfa gfaVar2 = new gfa("no error message provided", 1, Bundle.EMPTY);
                s66Var = new s66(gfaVar2.a, SystemClock.elapsedRealtime(), gfaVar2);
                s66Var2 = s66Var;
                t07 t07Var2 = u07Var.e;
                t07Var2.getClass();
                t07Var2.d(i, s66Var2);
            } catch (ExecutionException e3) {
                e = e3;
                amd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = s66.d;
                gfa gfaVar3 = new gfa("no error message provided", -1, Bundle.EMPTY);
                s66Var = new s66(gfaVar3.a, SystemClock.elapsedRealtime(), gfaVar3);
                s66Var2 = s66Var;
                t07 t07Var22 = u07Var.e;
                t07Var22.getClass();
                t07Var22.d(i, s66Var2);
            }
            t07 t07Var222 = u07Var.e;
            t07Var222.getClass();
            t07Var222.d(i, s66Var2);
        } catch (RemoteException e4) {
            amd.g("MediaSessionStub", "Failed to send result to browser " + u07Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            u87 u87Var = (u87) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            dda.B(this.b).q0(bda.d(messageMedia2, u87.B0(u87Var.k), u87Var, null, null, null, true, 0));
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
            qf6 D0 = qf6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = qf6.k(D0.O0(2131742308, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return qf6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((h11) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return ((xq7) this.c).N0(this.b, cecVar, view);
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).l0(view, i2, i);
                return;
            default:
                rm7 rm7Var = (rm7) obj;
                om7 om7Var = rm7Var.P1;
                HashSet hashSet = rm7Var.U1;
                if (view instanceof p8a) {
                    TLRPC.User user = ((p8a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        rm7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = qf6.G(rm7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        cy0 cy0Var = rm7Var.c;
                        new c41(cy0Var, rm7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            cy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    om7Var.b(true, hashSet, new km7(rm7Var, (byte) 2), null);
                    rm7Var.W0(true, false);
                    if (!TextUtils.isEmpty(rm7Var.a2)) {
                        rm7Var.a2 = null;
                        om7Var.setText("");
                        pl.r(rm7Var.k2);
                        rm7Var.V0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(boolean z) {
        cw1 cw1Var = ((qr1) this.c).b;
        int i = this.b;
        if (i == 15 && oe2.T(cw1Var.e)) {
            TLRPC.Chat chat = cw1Var.e;
            if (!chat.megagroup || oe2.t0(chat)) {
                cw1Var.getMessagesController().V(2, cw1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            es7 notificationCenter = cw1Var.getNotificationCenter();
            int i2 = es7.s;
            notificationCenter.n(cw1Var, i2);
            cw1Var.getNotificationCenter().k(i2, new Object[0]);
            cw1Var.finishFragment();
            cw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(cw1Var.l6), cw1Var.f, cw1Var.e, Boolean.valueOf(z));
            return;
        }
        cw1Var.Ha(cw1Var.s4, z);
    }

    @Override
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.r(this.b, (dx6) this.c);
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
                    ah7.s1(i2).I3("spambot", (e) a10.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                tl6 tl6Var = ((sl6) obj).h0;
                if (ygc.t0 != i2) {
                    ((LaunchActivity) tl6Var.getParentActivity()).N0(i2);
                }
                tl6Var.finishFragment();
                return;
            case 17:
                b68 b68Var = ((l58) obj).a;
                b68Var.C1(b68Var.Z[i2]);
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
                ((pc6) obj).c.g1(i, pl.M(60.0f));
                return i;
            default:
                return ((oua) obj).a.H1(i);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                pl.f3(new ot(i, i3, (ee2) obj, (byte) 3), 16L);
                return;
            default:
                pl.f3(new ot(i, i3, (xd2) obj, (byte) 4), 16L);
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
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
