package defpackage;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class ez7 implements fe, fw4, pfc, NativeLifecycleLock.NativePointerCallable, f76, ub8, xa8, OnSuccessListener, zl0, v94, l8, st7, lfc, kl6, a16, e59, k99 {
    public final byte a;
    public final Object b;

    public ez7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        jj8 jj8Var = (jj8) this.b;
        yoa yoaVar = jj8Var.f;
        br4.d(yoaVar, jj8Var.I.e);
        int i2 = brb.A6;
        zv1 zv1Var = jj8Var.d;
        yoaVar.setTextColor(co2.f(jj8Var.J.e, brb.v0(i2, zv1Var.getResourceProvider()), brb.v0(brb.p7, zv1Var.getResourceProvider())));
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                gs5 H0 = hm.H0(t5dVar, false);
                premiumPreviewFragment.p0 = H0;
                premiumPreviewFragment.a.setPadding(0, H0.b, 0, hm.L(48.0f) + premiumPreviewFragment.p0.d);
                u99 u99Var = premiumPreviewFragment.a;
                gs5 gs5Var = premiumPreviewFragment.p0;
                hm.v3(u99Var, gs5Var.a, 0, gs5Var.c, 0);
                eo8 eo8Var = premiumPreviewFragment.V;
                gs5 gs5Var2 = premiumPreviewFragment.p0;
                eo8Var.setPadding(gs5Var2.a, 0, gs5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int L = hm.L(14.0f);
                    gs5 gs5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, L, gs5Var3.c, gs5Var3.d);
                }
                return t5d.b;
            default:
                hy8 hy8Var = (hy8) obj;
                hy8Var.I = t5dVar.a.f(647);
                hy8Var.h.requestLayout();
                return t5d.b;
        }
    }

    @Override
    public final boolean a(ll6 ll6Var, boolean z) {
        hq8 hq8Var = (hq8) this.b;
        if (z) {
            hq8Var.d.Z((Long) ll6Var.getTag(), ll6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void c() {
        ((vk8) this.b).e();
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(int i, View view) {
        d69 d69Var;
        e69 e69Var = (e69) this.b;
        ArrayList arrayList = e69Var.n;
        if (e69Var.f.d(i) == 0 && (d69Var = e69Var.G) != null) {
            d69Var.i(s67.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((f98) this.b).E0(true);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((zp8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    do2 do2Var = new do2(2131232249, 0);
                    do2Var.r = hm.L(2.0f);
                    do2Var.s = hm.L(1.0f);
                    spannableString.setSpan(do2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) nd6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return nd6.H(',', "Stars", num2.intValue());
        }
        return nd6.E(num2.intValue(), ',');
    }

    @Override
    public final Object j(Object obj) {
        lj7 lj7Var = (lj7) obj;
        return Float.valueOf(((bm4) this.b).a / 100.0f);
    }

    @Override
    public final void k(int i, int i2) {
        kb8 kb8Var = (kb8) ((s30) this.b).e;
        if (i == kb8Var.b) {
            kb8Var.H = i2;
        } else if (i == kb8Var.r) {
            kb8Var.Q = i2;
        } else if (i == kb8Var.d) {
            kb8Var.J = i2;
        } else if (i == kb8Var.c) {
            kb8Var.I = i2;
        } else if (i == kb8Var.f) {
            kb8Var.K = i2;
        } else if (i == kb8Var.e) {
            kb8Var.L = i2;
        } else if (i == kb8Var.w) {
            kb8Var.S = i2;
        } else if (i == kb8Var.s) {
            kb8Var.R = i2;
        } else if (i == kb8Var.x) {
            kb8Var.T = i2;
        } else if (i == kb8Var.y) {
            kb8Var.V = i2;
        } else if (i == kb8Var.h) {
            kb8Var.M = i2;
        } else if (i == kb8Var.n) {
            kb8Var.N = i2;
        }
        vg4 vg4Var = kb8Var.m0;
        if (vg4Var != null) {
            vg4Var.b(true, false, false);
        }
        kb8Var.e();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).d0((ebc) obj, (View) obj2);
                return;
            default:
                yl8 yl8Var = (yl8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((ebc) obj).H;
                if (obj4 instanceof s67) {
                    s67 s67Var = (s67) obj4;
                    Bundle bundle = new Bundle();
                    int i = (s67.B0(s67Var.k) > 0L ? 1 : (s67.B0(s67Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = s67Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", s67.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s67.B0(message));
                    }
                    bundle.putInt("message_id", s67Var.e1());
                    zv1 zv1Var = new zv1(bundle);
                    e eVar = yl8Var.a;
                    bl3.C3(zv1Var, s67Var);
                    eVar.presentFragment(zv1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(Exception exc) {
        RectF rectF = ProfileActivity.e7;
        fd4.e("mlkit: failed to detect language in selection", exc);
        ((ru) this.b).run();
    }

    @Override
    public final void o(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((hg8) obj).j(canvas, i);
                return;
            default:
                x39 x39Var = (x39) obj;
                canvas.save();
                RectF rectF = x39Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + hm.L(30.0f));
                x39Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        ec8 ec8Var = (ec8) this.b;
        chb chbVar = (chb) obj;
        ec8Var.E0 = true;
        ec8Var.D0 = false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz7) obj).a.j2.p();
                return;
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                rha.r = "";
                rha.w = false;
                rha.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i2);
                        if (childAt instanceof rpb) {
                            asb.X(((rpb) childAt).getTextView(), brb.E6, null);
                        } else {
                            i2++;
                        }
                    }
                }
                op7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) ((n41) obj).c;
                try {
                    hm.r2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.z(false, false);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 12:
                ((ik8) obj).finishFragment();
                return;
            case 13:
                ((ck8) obj).a.S.p();
                return;
            case 15:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i3 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 21:
                RectF rectF = ProfileActivity.e7;
                ((rr8) obj).a(1);
                return;
            case 25:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((y08) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    rha.i((qha) obj2);
                }
                if (rha.x1 == null) {
                    proxyListActivity.d = false;
                }
                op7.e().n(proxyListActivity, 281);
                op7.e().k(281, new Object[0]);
                op7.e().b(proxyListActivity, 281);
                proxyListActivity.h0(true);
                s30 s30Var = proxyListActivity.a;
                if (s30Var != null) {
                    if (rha.x1 == null) {
                        s30Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                m39 m39Var = (m39) ((eq8) obj).b;
                q39 f = q39.f(m39.c0(m39Var));
                ArrayList arrayList2 = m39Var.b;
                int i5 = f.a;
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i6)).intValue()) == null) {
                        arrayList2.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        p39 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(tL_messages_deleteQuickReplyShortcut, new dg2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Z1 = ye7.t1(i5).Z1(aec.h(i5).e());
                            if (Z1 != null) {
                                Z1.flags2 &= -5;
                                Z1.business_greeting_message = null;
                                nh7.a0(i5).l2(Z1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Z12 = ye7.t1(i5).Z1(aec.h(i5).e());
                            if (Z12 != null) {
                                Z12.flags2 &= -9;
                                Z12.business_away_message = null;
                                nh7.a0(i5).l2(Z12, true);
                            }
                        }
                    }
                    f.l();
                    nh7 a0 = nh7.a0(i5);
                    a0.a.c(new q51(a0, arrayList2, (byte) 24));
                    op7.f(i5).k(122, new Object[0]);
                }
                m39Var.e0();
                return;
        }
    }

    @Override
    public final void b() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void X(float f, int i) {
    }
}
