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
public final class i48 implements oic, NativeLifecycleLock.NativePointerCallable, f96, me8, od8, OnSuccessListener, md, wl0, ta4, l8, lw7, kic, kn6, a36, z79, cc9 {
    public final byte a;
    public final Object b;

    public i48(wg3 wg3Var, pe9 pe9Var) {
        this.a = (byte) 28;
        this.b = wg3Var;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        dm8 dm8Var = (dm8) this.b;
        ura uraVar = dm8Var.f;
        rs4.d(uraVar, dm8Var.I.e);
        int i2 = xtb.A6;
        bw1 bw1Var = dm8Var.d;
        uraVar.setTextColor(lo2.f(dm8Var.J.e, xtb.v0(i2, bw1Var.getResourceProvider()), xtb.v0(xtb.p7, bw1Var.getResourceProvider())));
    }

    @Override
    public final boolean a(ln6 ln6Var, boolean z) {
        ct8 ct8Var = (ct8) this.b;
        if (z) {
            ct8Var.d.Z((Long) ln6Var.getTag(), ln6Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c(int i, View view) {
        x89 x89Var;
        y89 y89Var = (y89) this.b;
        ArrayList arrayList = y89Var.n;
        if (y89Var.f.d(i) == 0 && (x89Var = y89Var.G) != null) {
            x89Var.k(t87.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final void d() {
        ((pn8) this.b).e();
    }

    @Override
    public final void e() {
        ((wb8) this.b).y0(true);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).d0((cec) obj, (View) obj2);
                return;
            case 13:
                so8 so8Var = (so8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((cec) obj).H;
                if (obj4 instanceof t87) {
                    t87 t87Var = (t87) obj4;
                    Bundle bundle = new Bundle();
                    int i = (t87.B0(t87Var.k) > 0L ? 1 : (t87.B0(t87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = t87Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", t87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -t87.B0(message));
                    }
                    bundle.putInt("message_id", t87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    e eVar = so8Var.a;
                    rl3.C3(bw1Var, t87Var);
                    eVar.presentFragment(bw1Var);
                    return;
                }
                return;
            case 27:
                ((mc9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            default:
                xg9 xg9Var = (xg9) obj3;
                cec cecVar = (cec) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                yg9 yg9Var = xg9Var.w;
                if (cecVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = xg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(cecVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = yg9.r1;
                            yg9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = xg9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(cecVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = yg9.r1;
                            yg9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = xg9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = yg9.r1;
                            yg9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = cecVar.m;
                    int i5 = yg9.r1;
                    yg9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((us8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    mo2 mo2Var = new mo2(2131232251, 0);
                    mo2Var.r = ol.M(2.0f);
                    mo2Var.s = ol.M(1.0f);
                    spannableString.setSpan(mo2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) pf6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return pf6.H(',', "Stars", num2.intValue());
        }
        return pf6.E(num2.intValue(), ',');
    }

    @Override
    public final void k(int i, int i2) {
        ce8 ce8Var = (ce8) ((p30) this.b).e;
        if (i == ce8Var.b) {
            ce8Var.H = i2;
        } else if (i == ce8Var.r) {
            ce8Var.Q = i2;
        } else if (i == ce8Var.d) {
            ce8Var.J = i2;
        } else if (i == ce8Var.c) {
            ce8Var.I = i2;
        } else if (i == ce8Var.f) {
            ce8Var.K = i2;
        } else if (i == ce8Var.e) {
            ce8Var.L = i2;
        } else if (i == ce8Var.w) {
            ce8Var.S = i2;
        } else if (i == ce8Var.s) {
            ce8Var.R = i2;
        } else if (i == ce8Var.x) {
            ce8Var.T = i2;
        } else if (i == ce8Var.y) {
            ce8Var.V = i2;
        } else if (i == ce8Var.h) {
            ce8Var.M = i2;
        } else if (i == ce8Var.n) {
            ce8Var.N = i2;
        }
        mi4 mi4Var = ce8Var.m0;
        if (mi4Var != null) {
            mi4Var.b(true, false, false);
        }
        ce8Var.d();
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        ve4.e("mlkit: failed to detect language in selection", exc);
        ((du) this.b).run();
    }

    @Override
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((bj8) obj).j(canvas, i);
                return;
            default:
                s69 s69Var = (s69) obj;
                canvas.save();
                RectF rectF = s69Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + ol.M(30.0f));
                s69Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((l41) obj).c;
                try {
                    ol.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.z(false, false);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 9:
                ((cn8) obj).finishFragment();
                return;
            case 10:
                ((wm8) obj).a.S.p();
                return;
            case 12:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.Z6;
                ((mu8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((o38) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    mka.i((lka) obj2);
                }
                if (mka.w1 == null) {
                    proxyListActivity.d = false;
                }
                es7.e().n(proxyListActivity, 281);
                es7.e().k(281, new Object[0]);
                es7.e().b(proxyListActivity, 281);
                proxyListActivity.h0(true);
                p30 p30Var = proxyListActivity.a;
                if (p30Var != null) {
                    if (mka.w1 == null) {
                        p30Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                h69 h69Var = (h69) ((bt8) obj).b;
                l69 f = l69.f(h69.c0(h69Var));
                ArrayList arrayList2 = h69Var.b;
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
                        k69 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new ng2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = zg7.s1(i4).Y1(ygc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                pj7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = zg7.s1(i4).Y1(ygc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                pj7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    pj7 a0 = pj7.a0(i4);
                    a0.a.c(new o51(a0, arrayList2, (byte) 24));
                    es7.f(i4).k(122, new Object[0]);
                }
                h69Var.e0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        we8 we8Var = (we8) this.b;
        yjb yjbVar = (yjb) obj;
        we8Var.E0 = true;
        we8Var.D0 = false;
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                fu5 I0 = ol.I0(e9dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, ol.M(48.0f) + premiumPreviewFragment.p0.d);
                mc9 mc9Var = premiumPreviewFragment.a;
                fu5 fu5Var = premiumPreviewFragment.p0;
                ol.w3(mc9Var, fu5Var.a, 0, fu5Var.c, 0);
                yq8 yq8Var = premiumPreviewFragment.V;
                fu5 fu5Var2 = premiumPreviewFragment.p0;
                yq8Var.setPadding(fu5Var2.a, 0, fu5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = ol.M(14.0f);
                    fu5 fu5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, fu5Var3.c, fu5Var3.d);
                }
                return e9d.b;
            default:
                c19 c19Var = (c19) obj;
                c19Var.I = e9dVar.a.f(647);
                c19Var.h.requestLayout();
                return e9d.b;
        }
    }

    public i48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void G(float f, int i) {
    }
}
