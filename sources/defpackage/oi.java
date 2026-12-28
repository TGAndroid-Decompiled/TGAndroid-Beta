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
public final class oi implements sy7, du5, c11, ol7, ok, ze9, md3, we6, mj6, ve9, xq3, re, nv2, c8f {
    public final byte a;
    public final int b;
    public final Object c;

    public oi(vr1 vr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = vr1Var;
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
                nm.i3(new mu(i, i3, (ge2) obj, (byte) 3), 16L);
                return;
            default:
                nm.i3(new mu(i, i3, (ae2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        wt wtVar = u64.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType((String) this.c).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override
    public final void accept(Object obj) {
        p96 p96Var;
        p96 p96Var2;
        c37 c37Var = (c37) this.c;
        int i = this.b;
        try {
            try {
                p96Var2 = (p96) ((se6) obj).get();
                evh.l(p96Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                cdg.h("MediaSessionStub", "Library operation failed", e);
                String str = p96.d;
                zha zhaVar = new zha("no error message provided", -1, Bundle.EMPTY);
                p96Var = new p96(zhaVar.a, SystemClock.elapsedRealtime(), zhaVar);
                p96Var2 = p96Var;
                b37 b37Var = c37Var.e;
                b37Var.getClass();
                b37Var.d(i, p96Var2);
            } catch (CancellationException e2) {
                cdg.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = p96.d;
                zha zhaVar2 = new zha("no error message provided", 1, Bundle.EMPTY);
                p96Var = new p96(zhaVar2.a, SystemClock.elapsedRealtime(), zhaVar2);
                p96Var2 = p96Var;
                b37 b37Var2 = c37Var.e;
                b37Var2.getClass();
                b37Var2.d(i, p96Var2);
            } catch (ExecutionException e3) {
                e = e3;
                cdg.h("MediaSessionStub", "Library operation failed", e);
                String str3 = p96.d;
                zha zhaVar3 = new zha("no error message provided", -1, Bundle.EMPTY);
                p96Var = new p96(zhaVar3.a, SystemClock.elapsedRealtime(), zhaVar3);
                p96Var2 = p96Var;
                b37 b37Var22 = c37Var.e;
                b37Var22.getClass();
                b37Var22.d(i, p96Var2);
            }
            b37 b37Var222 = c37Var.e;
            b37Var222.getClass();
            b37Var222.d(i, p96Var2);
        } catch (RemoteException e4) {
            cdg.h("MediaSessionStub", "Failed to send result to browser " + c37Var, e4);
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
            ki6 D0 = ki6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = ki6.k(D0.O0(2131742112, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return ki6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.I1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            xa7 xa7Var = (xa7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            vfa.B(this.b).q0(tfa.e(messageMedia2, xa7.E0(xa7Var.k), xa7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((a21) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final void d(int i, long j, float[] fArr) {
        nf6 nf6Var = (nf6) this.c;
        nf6Var.x.b.add(new e90(nf6Var, this.b, fArr, i, j));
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
                cp7 cp7Var = (cp7) obj;
                zo7 zo7Var = cp7Var.S1;
                HashSet hashSet = cp7Var.X1;
                if (view instanceof hba) {
                    qzc user = ((hba) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        cp7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = ki6.G(cp7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        uy0 uy0Var = cp7Var.c;
                        new u41(uy0Var, cp7Var.K0).Q(2131623982, 36, G).k(true);
                        try {
                            uy0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    zo7Var.b(true, hashSet, new wo7(cp7Var, (byte) 2), null);
                    cp7Var.X0(true, false);
                    if (!TextUtils.isEmpty(cp7Var.d2)) {
                        cp7Var.d2 = null;
                        zo7Var.setText("");
                        nm.r(cp7Var.n2);
                        cp7Var.W0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return ((st7) this.c).j1(this.b, d3fVar, view);
    }

    @Override
    public final void invoke(Object obj) {
        no8 no8Var = (no8) obj;
        no8Var.r(this.b, (nz6) this.c);
    }

    @Override
    public final void n(boolean z) {
        yv1 yv1Var = ((vr1) this.c).b;
        int i = this.b;
        if (i == 15 && pe2.T(yv1Var.e)) {
            tub tubVar = yv1Var.e;
            if (!tubVar.megagroup || pe2.t0(tubVar)) {
                yv1Var.getMessagesController().V(2, yv1Var.q6, z);
                return;
            }
        }
        if (i != 15) {
            yv7 notificationCenter = yv1Var.getNotificationCenter();
            int i2 = yv7.s;
            notificationCenter.n(yv1Var, i2);
            yv1Var.getNotificationCenter().k(i2, new Object[0]);
            yv1Var.finishFragment();
            yv1Var.getNotificationCenter().k(yv7.L2, Long.valueOf(yv1Var.q6), yv1Var.f, yv1Var.e, Boolean.valueOf(z));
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
                ((kf6) obj).c.g1(i, nm.M(60.0f));
                return i;
            default:
                return ((xwa) obj).a.J1(i);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                po6 po6Var = ((oo6) obj).m0;
                if (b6f.w0 != i2) {
                    ((LaunchActivity) po6Var.getParentActivity()).P0(i2);
                }
                po6Var.finishFragment();
                return;
            case 18:
                u98 u98Var = ((g98) obj).a;
                u98Var.K1(u98Var.c0[i2]);
                return;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                rzc c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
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
                c3b c3bVar = (c3b) obj;
                cof.Y0(i2, c3bVar.K0, c3bVar.getContext());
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
