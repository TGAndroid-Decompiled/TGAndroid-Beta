package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class ek1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ek1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        fm1 fm1Var;
        wzb wzbVar;
        int[] iArr;
        in5 in5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        sx1 sx1Var;
        byte b = this.a;
        boolean z = true;
        fc7 fc7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                uk1 uk1Var = (uk1) obj;
                yd2 yd2Var = vk1Var.a;
                uk1 uk1Var2 = vk1Var.E;
                if (uk1Var == uk1Var2) {
                    uk1Var2.n.c(false);
                    uk1 uk1Var3 = vk1Var.E;
                    if (uk1Var3.g) {
                        if (yd2Var.getDelegate() != null) {
                            yd2Var.getDelegate().w2();
                        }
                    } else {
                        TLObject tLObject = uk1Var3.o;
                        yd2 yd2Var2 = vk1Var.a;
                        if (yd2Var2.getDelegate() != null) {
                            yd2Var2.getDelegate().Q1(yd2Var2, tLObject, true);
                        }
                    }
                }
                vk1Var.E = null;
                vk1Var.F = null;
                vk1Var.A = false;
                vk1Var.z = false;
                vk1Var.x.c(false);
                VelocityTracker velocityTracker = vk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    vk1Var.C = null;
                    return;
                }
                return;
            case 2:
                im1 im1Var = (im1) obj2;
                if (im1Var.d0 == ((fc7) obj) && (fm1Var = im1Var.l0) != null) {
                    fm1Var.I(im1Var);
                    return;
                }
                return;
            case 3:
                zv1 zv1Var = (zv1) obj2;
                wzb[] wzbVarArr = (wzb[]) obj;
                if (!zv1Var.oc && (wzbVar = wzbVarArr[0]) != null) {
                    wzbVarArr[0] = null;
                    if (zv1Var.z0 == wzbVar) {
                        zv1Var.z0 = null;
                    }
                    bm.F2(wzbVar);
                    return;
                }
                return;
            case 4:
                zv1 zv1Var2 = (zv1) obj2;
                yd2 yd2Var3 = (yd2) obj;
                yd2Var3.getLocationInWindow(new int[2]);
                zv1Var2.P1.setTranslationY(yd2Var3.getTimeY() + ((iArr[1] - in5Var.getTop()) - bm.M(120.0f)));
                zv1Var2.P1.p(0.0f, ((((-bm.M(16.0f)) + iArr[0]) + yd2Var3.U9) + yd2Var3.S9) - (yd2Var3.V9 / 2.0f));
                zv1Var2.P1.x();
                return;
            case 5:
                zv1 zv1Var3 = (zv1) obj2;
                zv1Var3.getClass();
                zv1Var3.presentFragment(ProfileActivity.d3(((TLRPC.User[]) obj)[0].id));
                return;
            case 6:
                ((zv1) obj2).p9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 7:
                ((mv0) obj2).a((TLRPC.User) obj);
                return;
            case 8:
                ((zv1) obj2).Ca((g16) obj);
                return;
            case 9:
                ((zv1) obj2).u9((TLMethod_messages_sendScheduledMessages) obj);
                return;
            case 10:
                zv1 zv1Var4 = (zv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                zv1Var4.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dk.t0(wi6.M0(2131744857, null), zv1Var4);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dk.t0(wi6.M0(2131753940, null), zv1Var4);
                    return;
                } else {
                    dk.t0(tL_error.text, zv1Var4);
                    return;
                }
            case 11:
                ((zv1) obj2).y6((ip1) obj);
                return;
            case 12:
                zv1 zv1Var5 = (zv1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    zv1Var5.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 13:
                zv1 zv1Var6 = (zv1) obj2;
                Activity parentActivity = zv1Var6.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (zv1Var6.A8 != 0) {
                    z = false;
                }
                s11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 14:
                ((zv1) obj2).za((TLRPC.Chat) obj);
                return;
            case 15:
                kp6 kp6Var = (kp6) obj2;
                p pVar = (p) obj;
                if (kp6Var.m() == 1 && kp6Var.n(0) != null && ((ArrayList) kp6Var.n(0)).size() == 1) {
                    fc7Var = (fc7) ((ArrayList) kp6Var.n(0)).get(0);
                }
                if (fc7Var != null && (message = fc7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < fc7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = fc7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            bm.g3(new ek1(pVar, fc7Var.k.media.webpage, (byte) 16));
                            return;
                        }
                    }
                }
                bm.g3(new ep1(pVar, (byte) 3));
                return;
            case 16:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 17:
                zv1 zv1Var7 = (zv1) obj2;
                View view = (View) obj;
                if (zv1Var7.getParentActivity() != null) {
                    zv1Var7.a1.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    zv1Var7.a1.l(zv1Var7.M);
                    zv1Var7.a1.r(16.0f);
                    zv1Var7.a1.q(true);
                    zv1Var7.a1.u(wi6.M0(2131753089, null));
                    zv1Var7.a1.o(0.0f, 96.0f);
                    zv1Var7.a1.setTranslationY(bm.M(10.0f) + ((view.getTop() - zv1Var7.eb) - zv1Var7.n1.getHeight()));
                    zv1Var7.n1.addView(zv1Var7.a1, n6f.e(-1, 100, 87));
                    in5 in5Var2 = zv1Var7.a1;
                    in5Var2.r0 = new yz(zv1Var7, (byte) 2);
                    in5Var2.x();
                    kn5.x.b();
                    return;
                }
                return;
            case 18:
                ((zv1) obj2).n1.removeView((gt1) obj);
                return;
            case 19:
                fc7 fc7Var2 = (fc7) obj;
                zv1 zv1Var8 = ((br1) obj2).s;
                SparseArray[] sparseArrayArr = zv1Var8.H6;
                fc7 fc7Var3 = (fc7) sparseArrayArr[0].get(fc7Var2.i1());
                if (fc7Var3 != null && fc7Var3 != fc7Var2) {
                    fc7 fc7Var4 = (fc7) sparseArrayArr[0].get(fc7Var2.i1());
                    fc7Var4.k.reactions = fc7Var2.k.reactions;
                    fc7Var2 = fc7Var4;
                }
                zv1Var8.dd(fc7Var2, true);
                rf9.f();
                return;
            case 20:
                im1 im1Var2 = (im1) obj;
                zv1 zv1Var9 = ((du1) ((au1) obj2).f).a.R;
                int i2 = zv1.Sd;
                zv1Var9.gb();
                im1Var2.getMessageObject().r = false;
                im1Var2.invalidate();
                return;
            case 21:
                in5 in5Var3 = (in5) obj;
                zv1 zv1Var10 = ((jv1) obj2).a;
                zv1Var10.n1.removeView(in5Var3);
                if (in5Var3 == zv1Var10.Q1) {
                    zv1Var10.Q1 = null;
                    return;
                }
                return;
            case 22:
                Long l = (Long) obj;
                zv1 zv1Var11 = ((dv1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = zv1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                j41 b0 = j41.b0(zv1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = wi6.M0(2131745772, null);
                } else {
                    a0 = wi6.a0(null, null, 2131745773, str);
                }
                o40.w(a0, b0, 2131623990, 36);
                return;
            case 23:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.V7;
                ((ow1) obj).run();
                ndf.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.V7;
                if (chatActivityEnterView2.Q3 == tL_document && (sx1Var = chatActivityEnterView2.f1) != null && sx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.B1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.V7;
                dk.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new mnd((cx1) obj, (byte) 17), chatActivityEnterView3.K4);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                g16 g16Var = (g16) obj;
                int i6 = ChatActivityEnterView.V7;
                if (chatActivityEnterView4.v7 == g16Var) {
                    chatActivityEnterView4.v7 = null;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.V7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
            case 28:
                ((h1d) obj2).setPillAlpha(1.0f);
                bm.F2((FrameLayout) obj);
                return;
            default:
                ((j1d) obj2).a((vo3) obj);
                return;
        }
    }
}
