package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class vj1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        iqb iqbVar;
        int[] iArr;
        ei5 ei5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat N0;
        sx1 sx1Var;
        byte b = this.a;
        s67 s67Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 1:
                mk1 mk1Var = (mk1) obj2;
                lk1 lk1Var = (lk1) obj;
                bd2 bd2Var = mk1Var.a;
                lk1 lk1Var2 = mk1Var.E;
                if (lk1Var == lk1Var2) {
                    lk1Var2.n.c(false);
                    lk1 lk1Var3 = mk1Var.E;
                    if (lk1Var3.g) {
                        if (bd2Var.getDelegate() != null) {
                            bd2Var.getDelegate().k2();
                        }
                    } else {
                        TLObject tLObject = lk1Var3.o;
                        bd2 bd2Var2 = mk1Var.a;
                        if (bd2Var2.getDelegate() != null) {
                            bd2Var2.getDelegate().F1(bd2Var2, tLObject, true);
                        }
                    }
                }
                mk1Var.E = null;
                mk1Var.F = null;
                mk1Var.A = false;
                mk1Var.z = false;
                mk1Var.x.c(false);
                VelocityTracker velocityTracker = mk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    mk1Var.C = null;
                    return;
                }
                return;
            case 2:
                dm1 dm1Var = (dm1) obj2;
                dm1Var.g1.l(dm1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 3:
                dm1 dm1Var2 = (dm1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = dm1Var2.getMessageObject().e1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(dm1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new wf2(dm1Var2, (e) obj, (byte) 6));
                return;
            case 4:
                d41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                return;
            case 5:
                zv1 zv1Var = (zv1) obj2;
                iqb[] iqbVarArr = (iqb[]) obj;
                if (!zv1Var.ac && (iqbVar = iqbVarArr[0]) != null) {
                    iqbVarArr[0] = null;
                    if (zv1Var.y0 == iqbVar) {
                        zv1Var.y0 = null;
                    }
                    hm.B2(iqbVar);
                    return;
                }
                return;
            case 6:
                zv1 zv1Var2 = (zv1) obj2;
                bd2 bd2Var3 = (bd2) obj;
                bd2Var3.getLocationInWindow(new int[2]);
                zv1Var2.O1.setTranslationY(bd2Var3.getTimeY() + ((iArr[1] - ei5Var.getTop()) - hm.L(120.0f)));
                zv1Var2.O1.p(0.0f, ((((-hm.L(16.0f)) + iArr[0]) + bd2Var3.P9) + bd2Var3.N9) - (bd2Var3.Q9 / 2.0f));
                zv1Var2.O1.w();
                return;
            case 7:
                zv1 zv1Var3 = (zv1) obj2;
                zv1Var3.getClass();
                zv1Var3.presentFragment(ProfileActivity.S2(((TLRPC.User[]) obj)[0].id));
                return;
            case 8:
                ((zv1) obj2).r9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 9:
                ((hv0) obj2).a((TLRPC.User) obj);
                return;
            case 10:
                zv1 zv1Var4 = (zv1) obj2;
                Activity parentActivity = zv1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (zv1Var4.x8 != 0) {
                    z = false;
                }
                m11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 11:
                ((zv1) obj2).Ea((bw5) obj);
                return;
            case 12:
                ((zv1) obj2).w9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 13:
                zv1 zv1Var5 = (zv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                zv1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    jk.t0(nd6.M0(2131744998, null), zv1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    jk.t0(nd6.M0(2131753916, null), zv1Var5);
                    return;
                } else {
                    jk.t0(tL_error.text, zv1Var5);
                    return;
                }
            case 14:
                ((zv1) obj2).z6((ip1) obj);
                return;
            case 15:
                zv1 zv1Var6 = (zv1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    zv1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 16:
                ((zv1) obj2).Ba((TLRPC.Chat) obj);
                return;
            case 17:
                zj6 zj6Var = (zj6) obj2;
                p pVar = (p) obj;
                if (zj6Var.m() == 1 && zj6Var.n(0) != null && ((ArrayList) zj6Var.n(0)).size() == 1) {
                    s67Var = (s67) ((ArrayList) zj6Var.n(0)).get(0);
                }
                if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < s67Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = s67Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            hm.c3(new vj1(pVar, s67Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                hm.c3(new zo1(pVar, (byte) 3));
                return;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 19:
                zv1 zv1Var7 = (zv1) obj2;
                View view = (View) obj;
                if (zv1Var7.getParentActivity() != null) {
                    zv1Var7.Z0.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                    zv1Var7.Z0.l(zv1Var7.L);
                    zv1Var7.Z0.r(16.0f);
                    zv1Var7.Z0.q(true);
                    zv1Var7.Z0.u(nd6.M0(2131753063, null));
                    zv1Var7.Z0.o(0.0f, 96.0f);
                    zv1Var7.Z0.setTranslationY(hm.L(10.0f) + ((view.getTop() - zv1Var7.Ya) - zv1Var7.m1.getHeight()));
                    zv1Var7.m1.addView(zv1Var7.Z0, dve.e(-1, 100, 87));
                    ei5 ei5Var2 = zv1Var7.Z0;
                    ei5Var2.r0 = new mz(zv1Var7, (byte) 28);
                    ei5Var2.w();
                    gi5.x.b();
                    return;
                }
                return;
            case 20:
                ((zv1) obj2).m1.removeView((gt1) obj);
                return;
            case 21:
                s67 s67Var2 = (s67) obj;
                zv1 zv1Var8 = ((yq1) obj2).s;
                SparseArray[] sparseArrayArr = zv1Var8.G6;
                s67 s67Var3 = (s67) sparseArrayArr[0].get(s67Var2.e1());
                if (s67Var3 != null && s67Var3 != s67Var2) {
                    s67 s67Var4 = (s67) sparseArrayArr[0].get(s67Var2.e1());
                    s67Var4.k.reactions = s67Var2.k.reactions;
                    s67Var2 = s67Var4;
                }
                zv1Var8.Zc(s67Var2, true);
                h79.f();
                return;
            case 22:
                dm1 dm1Var3 = (dm1) obj;
                zv1 zv1Var9 = ((du1) ((cv1) obj2).f).a.R;
                int i2 = zv1.Dd;
                zv1Var9.hb();
                dm1Var3.getMessageObject().r = false;
                dm1Var3.invalidate();
                return;
            case 23:
                ei5 ei5Var3 = (ei5) obj;
                zv1 zv1Var10 = ((jv1) obj2).a;
                zv1Var10.m1.removeView(ei5Var3);
                if (ei5Var3 == zv1Var10.P1) {
                    zv1Var10.P1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                zv1 zv1Var11 = ((dv1) obj2).V2.a;
                if (l.longValue() < 0 && (N0 = zv1Var11.getMessagesController().N0(Long.valueOf(-l.longValue()))) != null) {
                    str = N0.title;
                } else {
                    str = "";
                }
                d41 b0 = d41.b0(zv1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = nd6.M0(2131745877, null);
                } else {
                    a0 = nd6.a0(null, null, 2131745878, str);
                }
                b10.v(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.f8;
                ((ow1) obj).run();
                f2f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.f8;
                if (chatActivityEnterView2.Q3 == tL_document && (sx1Var = chatActivityEnterView2.f1) != null && sx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.D1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.f8;
                jk.J(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new jcd((ex1) obj, (byte) 18), chatActivityEnterView3.K4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                bw5 bw5Var = (bw5) obj;
                int i6 = ChatActivityEnterView.f8;
                if (chatActivityEnterView4.F7 == bw5Var) {
                    chatActivityEnterView4.F7 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.f8;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
        }
    }
}
