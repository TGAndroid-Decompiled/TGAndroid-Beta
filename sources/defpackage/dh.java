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
public final class dh implements bv7, ir5, j01, gj7, oj, bc9, lp3, zb6, rg6, md, xb9, kv2, pic {
    public final byte a;
    public final int b;
    public final Object c;

    public dh(pr1 pr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = pr1Var;
        this.b = i;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        v20 v20Var = (v20) this.c;
        if (this.b == v20Var.b) {
            f30 f30Var = v20Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = ol.M(64.0f);
            } else {
                i = 0;
            }
            w20 w20Var = f30Var.y1;
            ValueAnimator valueAnimator = f30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                f30Var.I2 = null;
            }
            if (w20Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(w20Var.getCustomPaddingRight(), i);
                f30Var.I2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    f30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                f30Var.I2.setInterpolator(new DecelerateInterpolator());
                f30Var.I2.addUpdateListener(new g0(f30Var, (byte) 10));
                f30Var.I2.start();
            }
            if (f30Var.X1.getTag() != null) {
                f30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(float[] r9, long r10, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh.a(float[], long, int):void");
    }

    @Override
    public final void accept(Object obj) {
        r66 r66Var;
        r66 r66Var2;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        try {
            try {
                r66Var2 = (r66) ((vb6) obj).get();
                w2f.l(r66Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                bmd.g("MediaSessionStub", "Library operation failed", e);
                String str = r66.d;
                gfa gfaVar = new gfa("no error message provided", -1, Bundle.EMPTY);
                r66Var = new r66(gfaVar.a, SystemClock.elapsedRealtime(), gfaVar);
                r66Var2 = r66Var;
                t07 t07Var = u07Var.e;
                t07Var.getClass();
                t07Var.d(i, r66Var2);
            } catch (CancellationException e2) {
                bmd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = r66.d;
                gfa gfaVar2 = new gfa("no error message provided", 1, Bundle.EMPTY);
                r66Var = new r66(gfaVar2.a, SystemClock.elapsedRealtime(), gfaVar2);
                r66Var2 = r66Var;
                t07 t07Var2 = u07Var.e;
                t07Var2.getClass();
                t07Var2.d(i, r66Var2);
            } catch (ExecutionException e3) {
                e = e3;
                bmd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = r66.d;
                gfa gfaVar3 = new gfa("no error message provided", -1, Bundle.EMPTY);
                r66Var = new r66(gfaVar3.a, SystemClock.elapsedRealtime(), gfaVar3);
                r66Var2 = r66Var;
                t07 t07Var22 = u07Var.e;
                t07Var22.getClass();
                t07Var22.d(i, r66Var2);
            }
            t07 t07Var222 = u07Var.e;
            t07Var222.getClass();
            t07Var222.d(i, r66Var2);
        } catch (RemoteException e4) {
            bmd.g("MediaSessionStub", "Failed to send result to browser " + u07Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            t87 t87Var = (t87) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            dda.B(this.b).q0(bda.d(messageMedia2, t87.B0(t87Var.k), t87Var, null, null, null, true, 0));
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
            pf6 D0 = pf6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = pf6.k(D0.O0(2131742310, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return pf6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((g11) this.c).a).cancelRequest(this.b, true);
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
                        String G = pf6.G(rm7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        by0 by0Var = rm7Var.c;
                        new b41(by0Var, rm7Var.H0).Q(2131623982, 36, G).k(true);
                        try {
                            by0Var.performHapticFeedback(3, 2);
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
                        ol.r(rm7Var.k2);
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
            es7 notificationCenter = bw1Var.getNotificationCenter();
            int i2 = es7.s;
            notificationCenter.n(bw1Var, i2);
            bw1Var.getNotificationCenter().k(i2, new Object[0]);
            bw1Var.finishFragment();
            bw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
            return;
        }
        bw1Var.Ha(bw1Var.s4, z);
    }

    @Override
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.r(this.b, (cx6) this.c);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    zg7.s1(i2).G3("spambot", (e) z00.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                sl6 sl6Var = ((rl6) obj).h0;
                if (ygc.t0 != i2) {
                    ((LaunchActivity) sl6Var.getParentActivity()).N0(i2);
                }
                sl6Var.finishFragment();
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
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().l2(Y1, true);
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
                ((oc6) obj).c.g1(i, ol.M(60.0f));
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
                ol.e3(new nt(i, i3, (de2) obj, (byte) 3), 16L);
                return;
            default:
                ol.e3(new nt(i, i3, (wd2) obj, (byte) 4), 16L);
                return;
        }
    }

    public dh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public dh(Object obj, int i, byte b) {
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
