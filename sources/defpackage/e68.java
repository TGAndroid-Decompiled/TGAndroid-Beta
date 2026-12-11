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
public final class e68 implements ny4, vkc, NativeLifecycleLock.NativePointerCallable, ab6, xg8, zf8, OnSuccessListener, ud, hm0, za4, n8, ty7, rkc, hp6, s46, na9, oe9 {
    public final byte a;
    public final Object b;

    public e68(gh3 gh3Var, zg9 zg9Var) {
        this.a = (byte) 29;
        this.b = gh3Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                xv5 I0 = am.I0(kbdVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, am.M(48.0f) + premiumPreviewFragment.p0.d);
                ye9 ye9Var = premiumPreviewFragment.a;
                xv5 xv5Var = premiumPreviewFragment.p0;
                am.y3(ye9Var, xv5Var.a, 0, xv5Var.c, 0);
                jt8 jt8Var = premiumPreviewFragment.V;
                xv5 xv5Var2 = premiumPreviewFragment.p0;
                jt8Var.setPadding(xv5Var2.a, 0, xv5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = am.M(14.0f);
                    xv5 xv5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, xv5Var3.c, xv5Var3.d);
                }
                return kbd.b;
            default:
                s39 s39Var = (s39) obj;
                s39Var.I = kbdVar.a.f(647);
                s39Var.h.requestLayout();
                return kbd.b;
        }
    }

    @Override
    public final void b() {
        ((aq8) this.b).e();
    }

    @Override
    public final boolean c(ip6 ip6Var, boolean z) {
        nv8 nv8Var = (nv8) this.b;
        if (z) {
            nv8Var.d.a0((Long) ip6Var.getTag(), ip6Var);
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(int i, View view) {
        lb9 lb9Var;
        mb9 mb9Var = (mb9) this.b;
        ArrayList arrayList = mb9Var.n;
        if (mb9Var.f.d(i) == 0 && (lb9Var = mb9Var.G) != null) {
            lb9Var.i(ca7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((he8) this.b).y0(true);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((gv8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    wo2 wo2Var = new wo2(2131232253, 0);
                    wo2Var.r = am.M(2.0f);
                    wo2Var.s = am.M(1.0f);
                    spannableString.setSpan(wo2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) jh6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return jh6.H(',', "Stars", num2.intValue());
        }
        return jh6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).e0((ggc) obj, (View) obj2);
                return;
            case 14:
                dr8 dr8Var = (dr8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((ggc) obj).H;
                if (obj4 instanceof ca7) {
                    ca7 ca7Var = (ca7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (ca7.B0(ca7Var.k) > 0L ? 1 : (ca7.B0(ca7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = ca7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", ca7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ca7.B0(message));
                    }
                    bundle.putInt("message_id", ca7Var.f1());
                    hw1 hw1Var = new hw1(bundle);
                    e eVar = dr8Var.a;
                    am3.C3(hw1Var, ca7Var);
                    eVar.presentFragment(hw1Var);
                    return;
                }
                return;
            default:
                ye9.T0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((ye9) obj3).o2);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        xm7 xm7Var = (xm7) obj;
        return Float.valueOf(((eo4) this.b).a / 100.0f);
    }

    @Override
    public final void k(int i, int i2) {
        ng8 ng8Var = (ng8) ((t82) this.b).e;
        if (i == ng8Var.b) {
            ng8Var.H = i2;
        } else if (i == ng8Var.r) {
            ng8Var.Q = i2;
        } else if (i == ng8Var.d) {
            ng8Var.J = i2;
        } else if (i == ng8Var.c) {
            ng8Var.I = i2;
        } else if (i == ng8Var.f) {
            ng8Var.K = i2;
        } else if (i == ng8Var.e) {
            ng8Var.L = i2;
        } else if (i == ng8Var.w) {
            ng8Var.S = i2;
        } else if (i == ng8Var.s) {
            ng8Var.R = i2;
        } else if (i == ng8Var.x) {
            ng8Var.T = i2;
        } else if (i == ng8Var.y) {
            ng8Var.V = i2;
        } else if (i == ng8Var.h) {
            ng8Var.M = i2;
        } else if (i == ng8Var.n) {
            ng8Var.N = i2;
        }
        cj4 cj4Var = ng8Var.m0;
        if (cj4Var != null) {
            cj4Var.b(true, false, false);
        }
        ng8Var.e();
    }

    @Override
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((nl8) obj).j(canvas, i);
                return;
            default:
                g99 g99Var = (g99) obj;
                canvas.save();
                RectF rectF = g99Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + am.M(30.0f));
                g99Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        hh8 hh8Var = (hh8) this.b;
        kmb kmbVar = (kmb) obj;
        hh8Var.E0 = true;
        hh8Var.D0 = false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    am.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 10:
                ((np8) obj).finishFragment();
                return;
            case 11:
                ((hp8) obj).a.S.p();
                return;
            case 13:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((uw8) obj).a(1);
                return;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((z58) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    uma.i((tma) obj2);
                }
                if (uma.w1 == null) {
                    proxyListActivity.d = false;
                }
                ru7.e().n(proxyListActivity, 283);
                ru7.e().k(283, new Object[0]);
                ru7.e().b(proxyListActivity, 283);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (uma.w1 == null) {
                        t82Var.h(ProxyListActivity.b0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                v89 v89Var = (v89) ((mv8) obj).b;
                z89 f = z89.f(v89.d0(v89Var));
                ArrayList arrayList2 = v89Var.b;
                int i4 = f.a;
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i5)).intValue()) == null) {
                        arrayList2.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        y89 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new vg2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = li7.s1(i4).Y1(djc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                zk7.a0(i4).m2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = li7.s1(i4).Y1(djc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                zk7.a0(i4).m2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    zk7 a0 = zk7.a0(i4);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    ru7.f(i4).k(124, new Object[0]);
                }
                v89Var.f0();
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        oo8 oo8Var = (oo8) this.b;
        kua kuaVar = oo8Var.f;
        gt4.d(kuaVar, oo8Var.I.e);
        int i2 = jwb.A6;
        hw1 hw1Var = oo8Var.d;
        kuaVar.setTextColor(vo2.f(oo8Var.J.e, jwb.w0(i2, hw1Var.getResourceProvider()), jwb.w0(jwb.p7, hw1Var.getResourceProvider())));
    }

    @Override
    public final void r(Exception exc) {
        RectF rectF = ProfileActivity.s7;
        lf4.e("mlkit: failed to detect language in selection", exc);
        ((ou) this.b).run();
    }

    public e68(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void I(float f, int i) {
    }
}
