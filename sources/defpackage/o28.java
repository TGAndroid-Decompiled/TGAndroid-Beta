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
public final class o28 implements lgc, NativeLifecycleLock.NativePointerCallable, o76, sc8, ub8, OnSuccessListener, fd, zk0, d94, l8, qu7, hgc, tl6, i16, d69, ha9 {
    public final byte a;
    public final Object b;

    public o28(kf3 kf3Var, uc9 uc9Var) {
        this.a = (byte) 28;
        this.b = kf3Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ik8 ik8Var = (ik8) this.b;
        xpa xpaVar = ik8Var.f;
        br4.d(xpaVar, ik8Var.I.e);
        int i2 = xrb.A6;
        cv1 cv1Var = ik8Var.d;
        xpaVar.setTextColor(fn2.f(ik8Var.J.e, xrb.v0(i2, cv1Var.getResourceProvider()), xrb.v0(xrb.p7, cv1Var.getResourceProvider())));
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                os5 I0 = hl.I0(a7dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, hl.M(48.0f) + premiumPreviewFragment.p0.d);
                ra9 ra9Var = premiumPreviewFragment.a;
                os5 os5Var = premiumPreviewFragment.p0;
                hl.w3(ra9Var, os5Var.a, 0, os5Var.c, 0);
                ep8 ep8Var = premiumPreviewFragment.V;
                os5 os5Var2 = premiumPreviewFragment.p0;
                ep8Var.setPadding(os5Var2.a, 0, os5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = hl.M(14.0f);
                    os5 os5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, os5Var3.c, os5Var3.d);
                }
                return a7d.b;
            default:
                hz8 hz8Var = (hz8) obj;
                hz8Var.I = a7dVar.a.f(647);
                hz8Var.h.requestLayout();
                return a7d.b;
        }
    }

    @Override
    public final boolean a(ul6 ul6Var, boolean z) {
        ir8 ir8Var = (ir8) this.b;
        if (z) {
            ir8Var.d.Y((Long) ul6Var.getTag(), ul6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void c() {
        ((ul8) this.b).e();
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(int i, View view) {
        b79 b79Var;
        c79 c79Var = (c79) this.b;
        ArrayList arrayList = c79Var.n;
        if (c79Var.f.d(i) == 0 && (b79Var = c79Var.G) != null) {
            b79Var.h(a77.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((ba8) this.b).E0(true);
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
                ((PasskeysActivity) obj3).c0((acc) obj, (View) obj2);
                return;
            case 13:
                xm8 xm8Var = (xm8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((acc) obj).H;
                if (obj4 instanceof a77) {
                    a77 a77Var = (a77) obj4;
                    Bundle bundle = new Bundle();
                    int i = (a77.B0(a77Var.k) > 0L ? 1 : (a77.B0(a77Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = a77Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", a77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a77.B0(message));
                    }
                    bundle.putInt("message_id", a77Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    e eVar = xm8Var.a;
                    gk3.B3(cv1Var, a77Var);
                    eVar.presentFragment(cv1Var);
                    return;
                }
                return;
            case 27:
                ((ra9) obj3).R0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            default:
                df9 df9Var = (df9) obj3;
                acc accVar = (acc) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ef9 ef9Var = df9Var.w;
                if (accVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = df9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(accVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = ef9.v1;
                            ef9Var.L0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = df9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(accVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = ef9.v1;
                            ef9Var.L0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = df9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = ef9.v1;
                            ef9Var.L0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = accVar.m;
                    int i5 = ef9.v1;
                    ef9Var.L0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((zq8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    gn2 gn2Var = new gn2(2131232251, 0);
                    gn2Var.r = hl.M(2.0f);
                    gn2Var.s = hl.M(1.0f);
                    spannableString.setSpan(gn2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) xd6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return xd6.H(',', "Stars", num2.intValue());
        }
        return xd6.E(num2.intValue(), ',');
    }

    @Override
    public final void j(int i, int i2) {
        hc8 hc8Var = (hc8) ((s20) this.b).e;
        if (i == hc8Var.b) {
            hc8Var.H = i2;
        } else if (i == hc8Var.r) {
            hc8Var.Q = i2;
        } else if (i == hc8Var.d) {
            hc8Var.J = i2;
        } else if (i == hc8Var.c) {
            hc8Var.I = i2;
        } else if (i == hc8Var.f) {
            hc8Var.K = i2;
        } else if (i == hc8Var.e) {
            hc8Var.L = i2;
        } else if (i == hc8Var.w) {
            hc8Var.S = i2;
        } else if (i == hc8Var.s) {
            hc8Var.R = i2;
        } else if (i == hc8Var.x) {
            hc8Var.T = i2;
        } else if (i == hc8Var.y) {
            hc8Var.V = i2;
        } else if (i == hc8Var.h) {
            hc8Var.M = i2;
        } else if (i == hc8Var.n) {
            hc8Var.N = i2;
        }
        ug4 ug4Var = hc8Var.m0;
        if (ug4Var != null) {
            ug4Var.b(true, false, false);
        }
        hc8Var.e();
    }

    @Override
    public final void n(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        ed4.e("mlkit: failed to detect language in selection", exc);
        ((rt) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        cd8 cd8Var = (cd8) this.b;
        zhb zhbVar = (zhb) obj;
        cd8Var.E0 = true;
        cd8Var.D0 = false;
    }

    @Override
    public final void p(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((gh8) obj).j(canvas, i);
                return;
            default:
                w49 w49Var = (w49) obj;
                canvas.save();
                RectF rectF = w49Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + hl.M(30.0f));
                w49Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((o31) obj).c;
                try {
                    hl.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.z(false, false);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 9:
                ((hl8) obj).finishFragment();
                return;
            case 10:
                ((bl8) obj).a.S.p();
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
                    ed4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.Z6;
                ((rs8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((u18) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    qia.i((pia) obj2);
                }
                if (qia.x1 == null) {
                    proxyListActivity.d = false;
                }
                lq7.e().n(proxyListActivity, 281);
                lq7.e().k(281, new Object[0]);
                lq7.e().b(proxyListActivity, 281);
                proxyListActivity.g0(true);
                s20 s20Var = proxyListActivity.a;
                if (s20Var != null) {
                    if (qia.x1 == null) {
                        s20Var.h(ProxyListActivity.Z(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                l49 l49Var = (l49) ((fr8) obj).b;
                p49 f = p49.f(l49.b0(l49Var));
                ArrayList arrayList2 = l49Var.b;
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
                        o49 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new hf2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = ef7.s1(i4).Y1(wec.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                uh7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = ef7.s1(i4).Y1(wec.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                uh7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    uh7 a0 = uh7.a0(i4);
                    a0.a.c(new r41(a0, arrayList2, (byte) 24));
                    lq7.f(i4).k(122, new Object[0]);
                }
                l49Var.d0();
                return;
        }
    }

    public o28(Object obj, byte b) {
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
    public final void X(float f, int i) {
    }
}
