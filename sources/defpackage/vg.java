package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class vg implements yr7, no5, mz0, jg7, gj, a99, vn3, e96, ud6, ed, w89, xt2, ffc {
    public final byte a;
    public final int b;
    public final Object c;

    public vg(qq1 qq1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qq1Var;
        this.b = i;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = ((qq1) this.c).b;
        int i = this.b;
        if (i == 15 && fd2.T(cv1Var.e)) {
            TLRPC.Chat chat = cv1Var.e;
            if (!chat.megagroup || fd2.t0(chat)) {
                cv1Var.getMessagesController().V(2, cv1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            ep7 notificationCenter = cv1Var.getNotificationCenter();
            int i2 = ep7.s;
            notificationCenter.n(cv1Var, i2);
            cv1Var.getNotificationCenter().k(i2, new Object[0]);
            cv1Var.finishFragment();
            cv1Var.getNotificationCenter().k(ep7.K2, Long.valueOf(cv1Var.l6), cv1Var.f, cv1Var.e, Boolean.valueOf(z));
            return;
        }
        cv1Var.Ha(cv1Var.s4, z);
    }

    @Override
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(float[] fArr, long j, int i) {
        Object obj;
        switch (this.a) {
            case 7:
                mo3 mo3Var = (mo3) this.c;
                int i2 = this.b;
                if (!mo3Var.h && i2 == mo3Var.p) {
                    if (fArr != null && DictationAsr.E()) {
                        mo3Var.c.d(DictationLid.d, fArr, i);
                    }
                    wn3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    zm3 zm3Var = null;
                    if (l != null) {
                        if (l.c) {
                            String str = l.a;
                            zm3 zm3Var2 = mo3Var.l;
                            xm3 M = DictationAsr.M(str, zm3Var2, false, false);
                            if (M != null) {
                                zm3Var = new zm3(M, str, (ArrayList) zm3Var2.d, (byte) 0);
                            }
                            if (zm3Var != null) {
                                DictationLid.j(l.a);
                                mo3Var.k(l.a);
                            }
                        } else {
                            zm3Var = DictationAsr.Y(DictationLid.d, fArr, mo3Var.l, false);
                            if (zm3Var != null) {
                                mo3Var.k(zm3Var.t());
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder("tinyasr stop: tinylid ");
                    sb.append(i);
                    sb.append(" ms speech in ");
                    sb.append(j);
                    sb.append(" ms: ");
                    sb.append(l);
                    sb.append(" → ");
                    if (zm3Var != null) {
                        obj = zm3Var;
                    } else {
                        obj = "-";
                    }
                    sb.append(obj);
                    Log.d("Dictation", sb.toString());
                    if (zm3Var != null) {
                        xm3 xm3Var = (xm3) zm3Var.b;
                        zm3 zm3Var3 = mo3Var.l;
                        if (xm3Var != ((xm3) zm3Var3.b) || !((String) zm3Var.c).equals((String) zm3Var3.c)) {
                            mo3Var.i(zm3Var);
                            return;
                        }
                    }
                    mo3Var.e();
                    return;
                }
                return;
            default:
                w96 w96Var = (w96) this.c;
                w96Var.x.b.add(new c70(w96Var, this.b, fArr, i, j));
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        w36 w36Var;
        w36 w36Var2;
        by6 by6Var = (by6) this.c;
        int i = this.b;
        try {
            try {
                w36Var2 = (w36) ((a96) obj).get();
                yye.l(w36Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                bid.g("MediaSessionStub", "Library operation failed", e);
                String str = w36.d;
                gca gcaVar = new gca("no error message provided", -1, Bundle.EMPTY);
                w36Var = new w36(gcaVar.a, SystemClock.elapsedRealtime(), gcaVar);
                w36Var2 = w36Var;
                ay6 ay6Var = by6Var.e;
                ay6Var.getClass();
                ay6Var.d(i, w36Var2);
            } catch (CancellationException e2) {
                bid.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = w36.d;
                gca gcaVar2 = new gca("no error message provided", 1, Bundle.EMPTY);
                w36Var = new w36(gcaVar2.a, SystemClock.elapsedRealtime(), gcaVar2);
                w36Var2 = w36Var;
                ay6 ay6Var2 = by6Var.e;
                ay6Var2.getClass();
                ay6Var2.d(i, w36Var2);
            } catch (ExecutionException e3) {
                e = e3;
                bid.g("MediaSessionStub", "Library operation failed", e);
                String str3 = w36.d;
                gca gcaVar3 = new gca("no error message provided", -1, Bundle.EMPTY);
                w36Var = new w36(gcaVar3.a, SystemClock.elapsedRealtime(), gcaVar3);
                w36Var2 = w36Var;
                ay6 ay6Var22 = by6Var.e;
                ay6Var22.getClass();
                ay6Var22.d(i, w36Var2);
            }
            ay6 ay6Var222 = by6Var.e;
            ay6Var222.getClass();
            ay6Var222.d(i, w36Var2);
        } catch (RemoteException e4) {
            bid.g("MediaSessionStub", "Failed to send result to browser " + by6Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            y57 y57Var = (y57) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            eaa.B(this.b).q0(caa.d(messageMedia2, y57.B0(y57Var.k), y57Var, null, null, null, true, 0));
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
            sc6 D0 = sc6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = sc6.k(D0.O0(2131742389, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return sc6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((j01) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).j0(view, i2, i);
                return;
            default:
                zj7 zj7Var = (zj7) obj;
                wj7 wj7Var = zj7Var.T1;
                HashSet hashSet = zj7Var.Y1;
                if (view instanceof p5a) {
                    TLRPC.User user = ((p5a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        zj7Var.d2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = sc6.G(zj7Var.k2, "BotMultiContactsSelectorLimit", new Object[0]);
                        ex0 ex0Var = zj7Var.c;
                        new e31(ex0Var, zj7Var.J0).Q(2131623982, 36, G).k(true);
                        try {
                            ex0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    wj7Var.b(true, hashSet, new rj7(zj7Var, (byte) 2), null);
                    zj7Var.c1(true, false);
                    if (!TextUtils.isEmpty(zj7Var.e2)) {
                        zj7Var.e2 = null;
                        wj7Var.setText("");
                        gl.r(zj7Var.o2);
                        zj7Var.b1(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return ((zn7) this.c).y0(this.b, tacVar, view);
    }

    @Override
    public final void invoke(Object obj) {
        di8 di8Var = (di8) obj;
        di8Var.r(this.b, (ju6) this.c);
    }

    @Override
    public final int run() {
        a66 a66Var = ((t96) this.c).c;
        int M = gl.M(60.0f);
        int i = this.b;
        a66Var.g1(i, M);
        return i;
    }

    @Override
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        y10 y10Var = (y10) this.c;
        if (this.b == y10Var.b) {
            i20 i20Var = y10Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = gl.M(64.0f);
            } else {
                i = 0;
            }
            z10 z10Var = i20Var.C1;
            ValueAnimator valueAnimator = i20Var.M2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i20Var.M2 = null;
            }
            if (z10Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(z10Var.getCustomPaddingRight(), i);
                i20Var.M2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    i20Var.M2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                i20Var.M2.setInterpolator(new DecelerateInterpolator());
                i20Var.M2.addUpdateListener(new g0(i20Var, (byte) 9));
                i20Var.M2.start();
            }
            if (i20Var.b2.getTag() != null) {
                i20Var.c2.setImageBitmap(n);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    ce7.s1(i2).H3("spambot", (e) b00.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                vi6 vi6Var = ((ui6) obj).h0;
                if (pdc.t0 != i2) {
                    ((LaunchActivity) vi6Var.getParentActivity()).N0(i2);
                }
                vi6Var.finishFragment();
                return;
            case 17:
                z28 z28Var = ((k28) obj).a;
                z28Var.B1(z28Var.Z[i2]);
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
                profileActivity.e4();
                profileActivity.d.s(i2);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                gl.e3(new at(i, i3, (vc2) obj, (byte) 3), 16L);
                return;
            default:
                gl.e3(new at(i, i3, (pc2) obj, (byte) 4), 16L);
                return;
        }
    }

    public vg(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public vg(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
