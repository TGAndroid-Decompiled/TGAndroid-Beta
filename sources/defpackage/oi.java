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
public final class oi implements yz7, fu5, d11, tm7, ok, rg9, nd3, af6, hk6, ng9, yq3, re, ov2, tbf {
    public final byte a;
    public final int b;
    public final Object c;

    public oi(xr1 xr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = xr1Var;
        this.b = i;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        z30 z30Var = (z30) this.c;
        if (this.b == z30Var.b) {
            j40 j40Var = z30Var.e;
            Bitmap m = imageReceiver.m();
            if ((m != null && imageReceiver.B()) || imageReceiver.A()) {
                i = nm.M(64.0f);
            } else {
                i = 0;
            }
            a40 a40Var = j40Var.B1;
            ValueAnimator valueAnimator = j40Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                j40Var.L2 = null;
            }
            if (a40Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(a40Var.getCustomPaddingRight(), i);
                j40Var.L2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    j40Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                j40Var.L2.setInterpolator(new DecelerateInterpolator());
                j40Var.L2.addUpdateListener(new f0(j40Var, (byte) 12));
                j40Var.L2.start();
            }
            if (j40Var.a2.getTag() != null) {
                j40Var.b2.setImageBitmap(m);
            }
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                nm.i3(new mu(i, i3, (he2) obj, (byte) 3), 16L);
                return;
            default:
                nm.i3(new mu(i, i3, (be2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        wt wtVar = v64.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType((String) this.c).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override
    public final void accept(Object obj) {
        t96 t96Var;
        t96 t96Var2;
        j47 j47Var = (j47) this.c;
        int i = this.b;
        try {
            try {
                t96Var2 = (t96) ((we6) obj).get();
                wyh.l(t96Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                tgg.h("MediaSessionStub", "Library operation failed", e);
                String str = t96.d;
                tja tjaVar = new tja("no error message provided", -1, Bundle.EMPTY);
                t96Var = new t96(tjaVar.a, SystemClock.elapsedRealtime(), tjaVar);
                t96Var2 = t96Var;
                i47 i47Var = j47Var.e;
                i47Var.getClass();
                i47Var.d(i, t96Var2);
            } catch (CancellationException e2) {
                tgg.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = t96.d;
                tja tjaVar2 = new tja("no error message provided", 1, Bundle.EMPTY);
                t96Var = new t96(tjaVar2.a, SystemClock.elapsedRealtime(), tjaVar2);
                t96Var2 = t96Var;
                i47 i47Var2 = j47Var.e;
                i47Var2.getClass();
                i47Var2.d(i, t96Var2);
            } catch (ExecutionException e3) {
                e = e3;
                tgg.h("MediaSessionStub", "Library operation failed", e);
                String str3 = t96.d;
                tja tjaVar3 = new tja("no error message provided", -1, Bundle.EMPTY);
                t96Var = new t96(tjaVar3.a, SystemClock.elapsedRealtime(), tjaVar3);
                t96Var2 = t96Var;
                i47 i47Var22 = j47Var.e;
                i47Var22.getClass();
                i47Var22.d(i, t96Var2);
            }
            i47 i47Var222 = j47Var.e;
            i47Var222.getClass();
            i47Var222.d(i, t96Var2);
        } catch (RemoteException e4) {
            tgg.h("MediaSessionStub", "Failed to send result to browser " + j47Var, e4);
        }
    }

    @Override
    public final String b(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) == i2) {
            fj6 D0 = fj6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = fj6.k(D0.O0(2131742077, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return fj6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.I1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            dc7 dc7Var = (dc7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            oha.B(this.b).q0(mha.e(messageMedia2, dc7.E0(dc7Var.k), dc7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((b21) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final void d(int i, long j, float[] fArr) {
        rf6 rf6Var = (rf6) this.c;
        rf6Var.x.b.add(new e90(rf6Var, this.b, fArr, i, j));
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).s0(view, i2, i);
                return;
            default:
                hq7 hq7Var = (hq7) obj;
                eq7 eq7Var = hq7Var.S1;
                HashSet hashSet = hq7Var.X1;
                if (view instanceof bda) {
                    k2d user = ((bda) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        hq7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = fj6.G(hq7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        uy0 uy0Var = hq7Var.c;
                        new v41(uy0Var, hq7Var.K0).Q(2131623982, 36, G).k(true);
                        try {
                            uy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    eq7Var.b(true, hashSet, new bq7(hq7Var, (byte) 2), null);
                    hq7Var.X0(true, false);
                    if (!TextUtils.isEmpty(hq7Var.d2)) {
                        hq7Var.d2 = null;
                        eq7Var.setText("");
                        nm.r(hq7Var.n2);
                        hq7Var.W0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return ((xu7) this.c).j1(this.b, v6fVar, view);
    }

    @Override
    public final void invoke(Object obj) {
        fq8 fq8Var = (fq8) obj;
        fq8Var.r(this.b, (u07) this.c);
    }

    @Override
    public final void n(boolean z) {
        yv1 yv1Var = ((xr1) this.c).b;
        int i = this.b;
        if (i == 15 && qe2.T(yv1Var.e)) {
            bxb bxbVar = yv1Var.e;
            if (!bxbVar.megagroup || qe2.t0(bxbVar)) {
                yv1Var.getMessagesController().V(2, yv1Var.q6, z);
                return;
            }
        }
        if (i != 15) {
            ex7 notificationCenter = yv1Var.getNotificationCenter();
            int i2 = ex7.s;
            notificationCenter.n(yv1Var, i2);
            yv1Var.getNotificationCenter().k(i2, new Object[0]);
            yv1Var.finishFragment();
            yv1Var.getNotificationCenter().k(ex7.L2, Long.valueOf(yv1Var.q6), yv1Var.f, yv1Var.e, Boolean.valueOf(z));
            return;
        }
        yv1Var.Sa(yv1Var.w4, z);
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((of6) obj).c.g1(i, nm.M(60.0f));
                return i;
            case 21:
                return ((sya) obj).a.J1(i);
            case 23:
                return ((ske) obj).a.J1(i);
            default:
                return ((a4f) obj).a.J1(i);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                kp6 kp6Var = ((jp6) obj).m0;
                if (t9f.w0 != i2) {
                    ((LaunchActivity) kp6Var.getParentActivity()).P0(i2);
                }
                kp6Var.finishFragment();
                return;
            case 18:
                mb8 mb8Var = ((ya8) obj).a;
                mb8Var.K1(mb8Var.c0[i2]);
                return;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                l2d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                if (c2 != null) {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                    profileActivity.getMessagesStorage().r2(c2, true);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                tLMethod.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tLMethod, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                return;
            default:
                v4b v4bVar = (v4b) obj;
                wrf.Y0(i2, v4bVar.K0, v4bVar.getContext());
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public oi(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public oi(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
