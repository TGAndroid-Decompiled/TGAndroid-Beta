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
public final class s38 implements thc, NativeLifecycleLock.NativePointerCallable, k86, wd8, yc8, OnSuccessListener, ed, kl0, y94, l8, vv7, phc, qm6, f26, h79, kb9 {
    public final byte a;
    public final Object b;

    public s38(dg3 dg3Var, zd9 zd9Var) {
        this.a = (byte) 28;
        this.b = dg3Var;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        ns8 ns8Var = (ns8) this.b;
        if (z) {
            ns8Var.d.Z((Long) rm6Var.getTag(), rm6Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c(int i, View view) {
        f89 f89Var;
        g89 g89Var = (g89) this.b;
        ArrayList arrayList = g89Var.n;
        if (g89Var.f.d(i) == 0 && (f89Var = g89Var.G) != null) {
            f89Var.h(z77.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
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
        ((an8) this.b).e();
    }

    @Override
    public final void e() {
        ((gb8) this.b).y0(true);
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
                ((PasskeysActivity) obj3).d0((hdc) obj, (View) obj2);
                return;
            case 13:
                do8 do8Var = (do8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((hdc) obj).H;
                if (obj4 instanceof z77) {
                    z77 z77Var = (z77) obj4;
                    Bundle bundle = new Bundle();
                    int i = (z77.B0(z77Var.k) > 0L ? 1 : (z77.B0(z77Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = z77Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", z77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -z77.B0(message));
                    }
                    bundle.putInt("message_id", z77Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    e eVar = do8Var.a;
                    yk3.C3(ov1Var, z77Var);
                    eVar.presentFragment(ov1Var);
                    return;
                }
                return;
            case 27:
                ((ub9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            default:
                hg9 hg9Var = (hg9) obj3;
                hdc hdcVar = (hdc) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ig9 ig9Var = hg9Var.w;
                if (hdcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = hg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(hdcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = ig9.r1;
                            ig9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = hg9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(hdcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = ig9.r1;
                            ig9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = hg9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = ig9.r1;
                            ig9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = hdcVar.m;
                    int i5 = ig9.r1;
                    ig9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((fs8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    zn2 zn2Var = new zn2(2131232251, 0);
                    zn2Var.r = gl.M(2.0f);
                    zn2Var.s = gl.M(1.0f);
                    spannableString.setSpan(zn2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ue6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ue6.H(',', "Stars", num2.intValue());
        }
        return ue6.E(num2.intValue(), ',');
    }

    @Override
    public final void k(int i, int i2) {
        md8 md8Var = (md8) ((c30) this.b).e;
        if (i == md8Var.b) {
            md8Var.H = i2;
        } else if (i == md8Var.r) {
            md8Var.Q = i2;
        } else if (i == md8Var.d) {
            md8Var.J = i2;
        } else if (i == md8Var.c) {
            md8Var.I = i2;
        } else if (i == md8Var.f) {
            md8Var.K = i2;
        } else if (i == md8Var.e) {
            md8Var.L = i2;
        } else if (i == md8Var.w) {
            md8Var.S = i2;
        } else if (i == md8Var.s) {
            md8Var.R = i2;
        } else if (i == md8Var.x) {
            md8Var.T = i2;
        } else if (i == md8Var.y) {
            md8Var.V = i2;
        } else if (i == md8Var.h) {
            md8Var.M = i2;
        } else if (i == md8Var.n) {
            md8Var.N = i2;
        }
        qh4 qh4Var = md8Var.m0;
        if (qh4Var != null) {
            qh4Var.b(true, false, false);
        }
        md8Var.d();
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        zd4.e("mlkit: failed to detect language in selection", exc);
        ((qt) this.b).run();
    }

    @Override
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((li8) obj).j(canvas, i);
                return;
            default:
                a69 a69Var = (a69) obj;
                canvas.save();
                RectF rectF = a69Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + gl.M(30.0f));
                a69Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        ge8 ge8Var = (ge8) this.b;
        fjb fjbVar = (fjb) obj;
        ge8Var.E0 = true;
        ge8Var.D0 = false;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                kt5 I0 = gl.I0(f8dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, gl.M(48.0f) + premiumPreviewFragment.p0.d);
                ub9 ub9Var = premiumPreviewFragment.a;
                kt5 kt5Var = premiumPreviewFragment.p0;
                gl.w3(ub9Var, kt5Var.a, 0, kt5Var.c, 0);
                jq8 jq8Var = premiumPreviewFragment.V;
                kt5 kt5Var2 = premiumPreviewFragment.p0;
                jq8Var.setPadding(kt5Var2.a, 0, kt5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = gl.M(14.0f);
                    kt5 kt5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, kt5Var3.c, kt5Var3.d);
                }
                return f8d.b;
            default:
                l09 l09Var = (l09) obj;
                l09Var.I = f8dVar.a.f(647);
                l09Var.h.requestLayout();
                return f8d.b;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((z31) obj).c;
                try {
                    gl.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 9:
                ((mm8) obj).finishFragment();
                return;
            case 10:
                ((gm8) obj).a.S.p();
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
                    zd4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.Z6;
                ((vt8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((y28) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    wja.i((vja) obj2);
                }
                if (wja.x1 == null) {
                    proxyListActivity.d = false;
                }
                or7.e().n(proxyListActivity, 281);
                or7.e().k(281, new Object[0]);
                or7.e().b(proxyListActivity, 281);
                proxyListActivity.h0(true);
                c30 c30Var = proxyListActivity.a;
                if (c30Var != null) {
                    if (wja.x1 == null) {
                        c30Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                p59 p59Var = (p59) ((ms8) obj).b;
                t59 f = t59.f(p59.c0(p59Var));
                ArrayList arrayList2 = p59Var.b;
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
                        s59 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new ag2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = fg7.s1(i4).Y1(dgc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                vi7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = fg7.s1(i4).Y1(dgc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                vi7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    vi7 a0 = vi7.a0(i4);
                    a0.a.c(new c51(a0, arrayList2, (byte) 24));
                    or7.f(i4).k(122, new Object[0]);
                }
                p59Var.e0();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        nl8 nl8Var = (nl8) this.b;
        era eraVar = nl8Var.f;
        xr4.d(eraVar, nl8Var.I.e);
        int i2 = etb.A6;
        ov1 ov1Var = nl8Var.d;
        eraVar.setTextColor(yn2.f(nl8Var.J.e, etb.v0(i2, ov1Var.getResourceProvider()), etb.v0(etb.p7, ov1Var.getResourceProvider())));
    }

    public s38(Object obj, byte b) {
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
    public final void D(float f, int i) {
    }
}
