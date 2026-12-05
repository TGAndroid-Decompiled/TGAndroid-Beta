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
public final class r58 implements dkc, NativeLifecycleLock.NativePointerCallable, q96, uf8, we8, OnSuccessListener, nd, xl0, sa4, m8, ux7, zjc, vn6, k36, i99, jd9 {
    public final byte a;
    public final Object b;

    public r58(wg3 wg3Var, uf9 uf9Var) {
        this.a = (byte) 28;
        this.b = wg3Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        kn8 kn8Var = (kn8) this.b;
        gta gtaVar = kn8Var.f;
        at4.d(gtaVar, kn8Var.I.e);
        int i2 = lvb.A6;
        bw1 bw1Var = kn8Var.d;
        gtaVar.setTextColor(mo2.f(kn8Var.J.e, lvb.v0(i2, bw1Var.getResourceProvider()), lvb.v0(lvb.p7, bw1Var.getResourceProvider())));
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                nu5 I0 = pl.I0(tadVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, pl.M(48.0f) + premiumPreviewFragment.p0.d);
                td9 td9Var = premiumPreviewFragment.a;
                nu5 nu5Var = premiumPreviewFragment.p0;
                pl.x3(td9Var, nu5Var.a, 0, nu5Var.c, 0);
                hs8 hs8Var = premiumPreviewFragment.V;
                nu5 nu5Var2 = premiumPreviewFragment.p0;
                hs8Var.setPadding(nu5Var2.a, 0, nu5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = pl.M(14.0f);
                    nu5 nu5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, nu5Var3.c, nu5Var3.d);
                }
                return tad.b;
            default:
                j29 j29Var = (j29) obj;
                j29Var.I = tadVar.a.f(647);
                j29Var.h.requestLayout();
                return tad.b;
        }
    }

    @Override
    public final void b() {
        ((xo8) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        fa9 fa9Var;
        ga9 ga9Var = (ga9) this.b;
        ArrayList arrayList = ga9Var.n;
        if (ga9Var.f.d(i) == 0 && (fa9Var = ga9Var.G) != null) {
            fa9Var.i(e97.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(wn6 wn6Var, boolean z) {
        lu8 lu8Var = (lu8) this.b;
        if (z) {
            lu8Var.d.Z((Long) wn6Var.getTag(), wn6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((ed8) this.b).y0(true);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((eu8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    no2 no2Var = new no2(2131232251, 0);
                    no2Var.r = pl.M(2.0f);
                    no2Var.s = pl.M(1.0f);
                    spannableString.setSpan(no2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ag6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ag6.H(',', "Stars", num2.intValue());
        }
        return ag6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        kf8 kf8Var = (kf8) ((q30) this.b).e;
        if (i == kf8Var.b) {
            kf8Var.H = i2;
        } else if (i == kf8Var.r) {
            kf8Var.Q = i2;
        } else if (i == kf8Var.d) {
            kf8Var.J = i2;
        } else if (i == kf8Var.c) {
            kf8Var.I = i2;
        } else if (i == kf8Var.f) {
            kf8Var.K = i2;
        } else if (i == kf8Var.e) {
            kf8Var.L = i2;
        } else if (i == kf8Var.w) {
            kf8Var.S = i2;
        } else if (i == kf8Var.s) {
            kf8Var.R = i2;
        } else if (i == kf8Var.x) {
            kf8Var.T = i2;
        } else if (i == kf8Var.y) {
            kf8Var.V = i2;
        } else if (i == kf8Var.h) {
            kf8Var.M = i2;
        } else if (i == kf8Var.n) {
            kf8Var.N = i2;
        }
        vi4 vi4Var = kf8Var.m0;
        if (vi4Var != null) {
            vi4Var.b(true, false, false);
        }
        kf8Var.d();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).d0((rfc) obj, (View) obj2);
                return;
            case 13:
                bq8 bq8Var = (bq8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((rfc) obj).H;
                if (obj4 instanceof e97) {
                    e97 e97Var = (e97) obj4;
                    Bundle bundle = new Bundle();
                    int i = (e97.B0(e97Var.k) > 0L ? 1 : (e97.B0(e97Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = e97Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", e97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -e97.B0(message));
                    }
                    bundle.putInt("message_id", e97Var.f1());
                    bw1 bw1Var = new bw1(bundle);
                    e eVar = bq8Var.a;
                    rl3.C3(bw1Var, e97Var);
                    eVar.presentFragment(bw1Var);
                    return;
                }
                return;
            case 27:
                ((td9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            default:
                ci9 ci9Var = (ci9) obj3;
                rfc rfcVar = (rfc) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                di9 di9Var = ci9Var.w;
                if (rfcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ci9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(rfcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = di9.r1;
                            di9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ci9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(rfcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = di9.r1;
                            di9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ci9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = di9.r1;
                            di9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = rfcVar.m;
                    int i5 = di9.r1;
                    di9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.a7;
        ef4.e("mlkit: failed to detect language in selection", exc);
        ((eu) this.b).run();
    }

    @Override
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((jk8) obj).j(canvas, i);
                return;
            default:
                b89 b89Var = (b89) obj;
                canvas.save();
                RectF rectF = b89Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + pl.M(30.0f));
                b89Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((m41) obj).c;
                try {
                    pl.t2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.B(false, false);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 9:
                ((jo8) obj).finishFragment();
                return;
            case 10:
                ((do8) obj).a.S.p();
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
                    ef4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.a7;
                ((tv8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((w48) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    tla.i((sla) obj2);
                }
                if (tla.w1 == null) {
                    proxyListActivity.d = false;
                }
                rt7.e().n(proxyListActivity, 283);
                rt7.e().k(283, new Object[0]);
                rt7.e().b(proxyListActivity, 283);
                proxyListActivity.h0(true);
                q30 q30Var = proxyListActivity.a;
                if (q30Var != null) {
                    if (tla.w1 == null) {
                        q30Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                q79 q79Var = (q79) ((ku8) obj).b;
                u79 f = u79.f(q79.c0(q79Var));
                ArrayList arrayList2 = q79Var.b;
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
                        t79 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new ng2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = kh7.s1(i4).Y1(nic.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                ak7.a0(i4).m2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = kh7.s1(i4).Y1(nic.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                ak7.a0(i4).m2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    ak7 a0 = ak7.a0(i4);
                    a0.a.b(new p51(a0, arrayList2, (byte) 24));
                    rt7.f(i4).k(124, new Object[0]);
                }
                q79Var.e0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        eg8 eg8Var = (eg8) this.b;
        llb llbVar = (llb) obj;
        eg8Var.E0 = true;
        eg8Var.D0 = false;
    }

    public r58(Object obj, byte b) {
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
    public final void J(float f, int i) {
    }
}
