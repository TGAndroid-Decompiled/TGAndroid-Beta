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
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_updateContactNote;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class ri implements d68, b06, k21, vs7, cl, jo9, rg3, hl6, aq6, fo9, eu3, we, ny2, jyc {
    public final byte a;
    public final int b;
    public final Object c;

    public ri(ot1 ot1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = ot1Var;
        this.b = i;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                cn.h3(new cv(i, i3, (xg2) obj, (byte) 3), 16L);
                return;
            default:
                cn.h3(new cv(i, i3, (rg2) obj, (byte) 4), 16L);
                return;
        }
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        mu muVar = qa4.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType((String) this.c).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override
    public final void accept(Object obj) {
        zf6 zf6Var;
        zf6 zf6Var2;
        ha7 ha7Var = (ha7) this.c;
        int i = this.b;
        try {
            try {
                zf6Var2 = (zf6) ((dl6) obj).get();
                alf.l(zf6Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                j3e.h("MediaSessionStub", "Library operation failed", e);
                String str = zf6.d;
                psa psaVar = new psa("no error message provided", -1, Bundle.EMPTY);
                zf6Var = new zf6(psaVar.a, SystemClock.elapsedRealtime(), psaVar);
                zf6Var2 = zf6Var;
                ga7 ga7Var = ha7Var.e;
                ga7Var.getClass();
                ga7Var.d(i, zf6Var2);
            } catch (CancellationException e2) {
                j3e.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = zf6.d;
                psa psaVar2 = new psa("no error message provided", 1, Bundle.EMPTY);
                zf6Var = new zf6(psaVar2.a, SystemClock.elapsedRealtime(), psaVar2);
                zf6Var2 = zf6Var;
                ga7 ga7Var2 = ha7Var.e;
                ga7Var2.getClass();
                ga7Var2.d(i, zf6Var2);
            } catch (ExecutionException e3) {
                e = e3;
                j3e.h("MediaSessionStub", "Library operation failed", e);
                String str3 = zf6.d;
                psa psaVar3 = new psa("no error message provided", -1, Bundle.EMPTY);
                zf6Var = new zf6(psaVar3.a, SystemClock.elapsedRealtime(), psaVar3);
                zf6Var2 = zf6Var;
                ga7 ga7Var22 = ha7Var.e;
                ga7Var22.getClass();
                ga7Var22.d(i, zf6Var2);
            }
            ga7 ga7Var222 = ha7Var.e;
            ga7Var222.getClass();
            ga7Var222.d(i, zf6Var2);
        } catch (RemoteException e4) {
            j3e.h("MediaSessionStub", "Failed to send result to browser " + ha7Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.J1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            fi7 fi7Var = (fi7) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            eqa.B(this.b).q0(cqa.d(messageMedia2, fi7.E0(fi7Var.k), fi7Var, null, null, null, true, 0));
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
            xo6 D0 = xo6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = xo6.k(D0.O0(2131742109, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return xo6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((i31) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final void d(int i, long j, float[] fArr) {
        zl6 zl6Var = (zl6) this.c;
        zl6Var.x.b.add(new w90(zl6Var, this.b, fArr, i, j));
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return ((c18) this.c).j1(this.b, htcVar, view);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).r0(view, i2, i);
                return;
            default:
                kw7 kw7Var = (kw7) obj;
                hw7 hw7Var = kw7Var.S1;
                HashSet hashSet = kw7Var.X1;
                if (view instanceof rla) {
                    TLRPC.User user = ((rla) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        kw7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = xo6.G(kw7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        zz0 zz0Var = kw7Var.c;
                        new d61(zz0Var, kw7Var.K0).Q(2131623982, 36, G).k(true);
                        try {
                            zz0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    hw7Var.b(true, hashSet, new ew7(kw7Var, (byte) 2), null);
                    kw7Var.X0(true, false);
                    if (!TextUtils.isEmpty(kw7Var.d2)) {
                        kw7Var.d2 = null;
                        hw7Var.setText("");
                        cn.r(kw7Var.n2);
                        kw7Var.W0(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        cx8 cx8Var = (cx8) obj;
        cx8Var.s(this.b, (s67) this.c);
    }

    @Override
    public final void p(boolean z) {
        yx1 yx1Var = ((ot1) this.c).b;
        int i = this.b;
        if (i == 15 && hh2.T(yx1Var.e)) {
            TLRPC.Chat chat = yx1Var.e;
            if (!chat.megagroup || hh2.t0(chat)) {
                yx1Var.getMessagesController().V(2, yx1Var.p6, z);
                return;
            }
        }
        if (i != 15) {
            j38 notificationCenter = yx1Var.getNotificationCenter();
            int i2 = j38.s;
            notificationCenter.n(yx1Var, i2);
            yx1Var.getNotificationCenter().k(i2, new Object[0]);
            yx1Var.finishFragment();
            yx1Var.getNotificationCenter().k(j38.L2, Long.valueOf(yx1Var.p6), yx1Var.f, yx1Var.e, Boolean.valueOf(z));
            return;
        }
        yx1Var.Oa(yx1Var.w4, z);
    }

    @Override
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((wl6) obj).c.g1(i, cn.M(60.0f));
                return i;
            default:
                return ((g8b) obj).a.I1(i);
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        q40 q40Var = (q40) this.c;
        if (this.b == q40Var.b) {
            a50 a50Var = q40Var.e;
            Bitmap m = imageReceiver.m();
            if ((m != null && imageReceiver.B()) || imageReceiver.A()) {
                i = cn.M(64.0f);
            } else {
                i = 0;
            }
            r40 r40Var = a50Var.B1;
            ValueAnimator valueAnimator = a50Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                a50Var.L2 = null;
            }
            if (r40Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(r40Var.getCustomPaddingRight(), i);
                a50Var.L2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    a50Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                a50Var.L2.setInterpolator(new DecelerateInterpolator());
                a50Var.L2.addUpdateListener(new f0(a50Var, (byte) 12));
                a50Var.L2.start();
            }
            if (a50Var.a2.getTag() != null) {
                a50Var.b2.setImageBitmap(m);
            }
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                ev6 ev6Var = ((dv6) obj).m0;
                if (hwc.w0 != i2) {
                    ((LaunchActivity) ev6Var.getParentActivity()).P0(i2);
                }
                ev6Var.finishFragment();
                return;
            case 18:
                wh8 wh8Var = ((hh8) obj).a;
                wh8Var.K1(wh8Var.c0[i2]);
                return;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                TLRPC.UserFull b2 = profileActivity.getMessagesController().b2(profileActivity.h1);
                if (b2 != null) {
                    b2.flags2 &= -4194305;
                    b2.note = null;
                    profileActivity.getMessagesStorage().p2(b2, true);
                }
                TLMethod_contacts_updateContactNote tLMethod_contacts_updateContactNote = new TLMethod_contacts_updateContactNote();
                tLMethod_contacts_updateContactNote.id = profileActivity.getMessagesController().r1(profileActivity.h1);
                tLMethod_contacts_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_contacts_updateContactNote, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                return;
            default:
                meb mebVar = (meb) obj;
                ied.W0(i2, mebVar.K0, mebVar.getContext());
                return;
        }
    }

    public ri(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public ri(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
