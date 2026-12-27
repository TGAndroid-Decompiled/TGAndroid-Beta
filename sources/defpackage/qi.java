package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class qi implements y58, tz5, e21, rs7, bl, do9, jg3, bl6, tp6, zn9, yt3, ve, fy2, phe {
    public final byte a;
    public final int b;
    public final Object c;

    public qi(it1 it1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = it1Var;
        this.b = i;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                an.i3(new av(i, i3, (og2) obj, (byte) 3), 16L);
                return;
            default:
                an.i3(new av(i, i3, (ig2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        ku kuVar = ka4.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType((String) this.c).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override
    public final void accept(Object obj) {
        rf6 rf6Var;
        rf6 rf6Var2;
        z97 z97Var = (z97) this.c;
        int i = this.b;
        try {
            try {
                rf6Var2 = (rf6) ((xk6) obj).get();
                i4h.l(rf6Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                rmf.h("MediaSessionStub", "Library operation failed", e);
                String str = rf6.d;
                hsa hsaVar = new hsa("no error message provided", -1, Bundle.EMPTY);
                rf6Var = new rf6(hsaVar.a, SystemClock.elapsedRealtime(), hsaVar);
                rf6Var2 = rf6Var;
                y97 y97Var = z97Var.e;
                y97Var.getClass();
                y97Var.d(i, rf6Var2);
            } catch (CancellationException e2) {
                rmf.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = rf6.d;
                hsa hsaVar2 = new hsa("no error message provided", 1, Bundle.EMPTY);
                rf6Var = new rf6(hsaVar2.a, SystemClock.elapsedRealtime(), hsaVar2);
                rf6Var2 = rf6Var;
                y97 y97Var2 = z97Var.e;
                y97Var2.getClass();
                y97Var2.d(i, rf6Var2);
            } catch (ExecutionException e3) {
                e = e3;
                rmf.h("MediaSessionStub", "Library operation failed", e);
                String str3 = rf6.d;
                hsa hsaVar3 = new hsa("no error message provided", -1, Bundle.EMPTY);
                rf6Var = new rf6(hsaVar3.a, SystemClock.elapsedRealtime(), hsaVar3);
                rf6Var2 = rf6Var;
                y97 y97Var22 = z97Var.e;
                y97Var22.getClass();
                y97Var22.d(i, rf6Var2);
            }
            y97 y97Var222 = z97Var.e;
            y97Var222.getClass();
            y97Var222.d(i, rf6Var2);
        } catch (RemoteException e4) {
            rmf.h("MediaSessionStub", "Failed to send result to browser " + z97Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.I1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            vh7 vh7Var = (vh7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            wpa.B(this.b).q0(upa.d(messageMedia2, vh7.E0(vh7Var.k), vh7Var, null, null, null, true, 0));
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
            qo6 D0 = qo6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = qo6.k(D0.O0(2131742112, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return qo6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((c31) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).s0(view, i2, i);
                return;
            default:
                gw7 gw7Var = (gw7) obj;
                dw7 dw7Var = gw7Var.S1;
                HashSet hashSet = gw7Var.X1;
                if (view instanceof jla) {
                    TLRPC.User user = ((jla) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        gw7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = qo6.G(gw7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        uz0 uz0Var = gw7Var.c;
                        new x51(uz0Var, gw7Var.K0).Q(2131623982, 36, G).k(true);
                        try {
                            uz0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    dw7Var.b(true, hashSet, new aw7(gw7Var, (byte) 2), null);
                    gw7Var.X0(true, false);
                    if (!TextUtils.isEmpty(gw7Var.d2)) {
                        gw7Var.d2 = null;
                        dw7Var.setText("");
                        an.r(gw7Var.n2);
                        gw7Var.W0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return ((y08) this.c).j1(this.b, lceVar, view);
    }

    @Override
    public final void f(int i, long j, float[] fArr) {
        tl6 tl6Var = (tl6) this.c;
        tl6Var.x.b.add(new u90(tl6Var, this.b, fArr, i, j));
    }

    @Override
    public final void invoke(Object obj) {
        xw8 xw8Var = (xw8) obj;
        xw8Var.s(this.b, (l67) this.c);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                xu6 xu6Var = ((wu6) obj).m0;
                if (mfe.w0 != i2) {
                    ((LaunchActivity) xu6Var.getParentActivity()).P0(i2);
                }
                xu6Var.finishFragment();
                return;
            case 18:
                rh8 rh8Var = ((ch8) obj).a;
                rh8Var.K1(rh8Var.c0[i2]);
                return;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                TLRPC.UserFull c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                if (c2 != null) {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                    profileActivity.getMessagesStorage().q2(c2, true);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                tLMethod.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tLMethod, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                return;
            default:
                geb gebVar = (geb) obj;
                pxe.Y0(i2, gebVar.K0, gebVar.getContext());
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        rx1 rx1Var = ((it1) this.c).b;
        int i = this.b;
        if (i == 15 && yg2.T(rx1Var.e)) {
            TLRPC.Chat chat = rx1Var.e;
            if (!chat.megagroup || yg2.t0(chat)) {
                rx1Var.getMessagesController().V(2, rx1Var.q6, z);
                return;
            }
        }
        if (i != 15) {
            e38 notificationCenter = rx1Var.getNotificationCenter();
            int i2 = e38.s;
            notificationCenter.n(rx1Var, i2);
            rx1Var.getNotificationCenter().k(i2, new Object[0]);
            rx1Var.finishFragment();
            rx1Var.getNotificationCenter().k(e38.L2, Long.valueOf(rx1Var.q6), rx1Var.f, rx1Var.e, Boolean.valueOf(z));
            return;
        }
        rx1Var.Sa(rx1Var.w4, z);
    }

    @Override
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ql6) obj).c.g1(i, an.M(60.0f));
                return i;
            default:
                return ((z7b) obj).a.J1(i);
        }
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        o40 o40Var = (o40) this.c;
        if (this.b == o40Var.b) {
            y40 y40Var = o40Var.e;
            Bitmap m = imageReceiver.m();
            if ((m != null && imageReceiver.B()) || imageReceiver.A()) {
                i = an.M(64.0f);
            } else {
                i = 0;
            }
            p40 p40Var = y40Var.B1;
            ValueAnimator valueAnimator = y40Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                y40Var.L2 = null;
            }
            if (p40Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(p40Var.getCustomPaddingRight(), i);
                y40Var.L2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    y40Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                y40Var.L2.setInterpolator(new DecelerateInterpolator());
                y40Var.L2.addUpdateListener(new f0(y40Var, (byte) 12));
                y40Var.L2.start();
            }
            if (y40Var.a2.getTag() != null) {
                y40Var.b2.setImageBitmap(m);
            }
        }
    }

    public qi(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public qi(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
