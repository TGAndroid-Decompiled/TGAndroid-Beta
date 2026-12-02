package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class kk1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ftb ftbVar;
        int[] iArr;
        fk5 fk5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        tx1 tx1Var;
        byte b = this.a;
        t87 t87Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nk1 nk1Var = (nk1) obj2;
                mk1 mk1Var = (mk1) obj;
                ld2 ld2Var = nk1Var.a;
                mk1 mk1Var2 = nk1Var.E;
                if (mk1Var == mk1Var2) {
                    mk1Var2.n.c(false);
                    mk1 mk1Var3 = nk1Var.E;
                    if (mk1Var3.g) {
                        if (ld2Var.getDelegate() != null) {
                            ld2Var.getDelegate().k2();
                        }
                    } else {
                        TLObject tLObject = mk1Var3.o;
                        ld2 ld2Var2 = nk1Var.a;
                        if (ld2Var2.getDelegate() != null) {
                            ld2Var2.getDelegate().F1(ld2Var2, tLObject, true);
                        }
                    }
                }
                nk1Var.E = null;
                nk1Var.F = null;
                nk1Var.A = false;
                nk1Var.z = false;
                nk1Var.x.c(false);
                VelocityTracker velocityTracker = nk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    nk1Var.C = null;
                    return;
                }
                return;
            case 1:
                em1 em1Var = (em1) obj2;
                em1Var.g1.k(em1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 2:
                em1 em1Var2 = (em1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = em1Var2.getMessageObject().e1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(em1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new gg2(em1Var2, (e) obj, (byte) 4));
                return;
            case 3:
                b41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                return;
            case 4:
                bw1 bw1Var = (bw1) obj2;
                ftb[] ftbVarArr = (ftb[]) obj;
                if (!bw1Var.dc && (ftbVar = ftbVarArr[0]) != null) {
                    ftbVarArr[0] = null;
                    if (bw1Var.y0 == ftbVar) {
                        bw1Var.y0 = null;
                    }
                    ol.C2(ftbVar);
                    return;
                }
                return;
            case 5:
                bw1 bw1Var2 = (bw1) obj2;
                ld2 ld2Var3 = (ld2) obj;
                ld2Var3.getLocationInWindow(new int[2]);
                bw1Var2.O1.setTranslationY(ld2Var3.getTimeY() + ((iArr[1] - fk5Var.getTop()) - ol.M(120.0f)));
                bw1Var2.O1.p(0.0f, ((((-ol.M(16.0f)) + iArr[0]) + ld2Var3.S9) + ld2Var3.Q9) - (ld2Var3.T9 / 2.0f));
                bw1Var2.O1.w();
                return;
            case 6:
                bw1 bw1Var3 = (bw1) obj2;
                bw1Var3.getClass();
                bw1Var3.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) obj)[0].id));
                return;
            case 7:
                ((bw1) obj2).q9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 8:
                ((fv0) obj2).a((TLRPC.User) obj);
                return;
            case 9:
                bw1 bw1Var4 = (bw1) obj2;
                Activity parentActivity = bw1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (bw1Var4.y8 != 0) {
                    z = false;
                }
                k11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 10:
                ((bw1) obj2).Da((cy5) obj);
                return;
            case 11:
                ((bw1) obj2).v9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 12:
                bw1 bw1Var5 = (bw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                bw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    qj.t0(pf6.M0(2131745017, null), bw1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    qj.t0(pf6.M0(2131753940, null), bw1Var5);
                    return;
                } else {
                    qj.t0(tL_error.text, bw1Var5);
                    return;
                }
            case 13:
                ((bw1) obj2).z6((jp1) obj);
                return;
            case 14:
                bw1 bw1Var6 = (bw1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    bw1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((bw1) obj2).Aa((TLRPC.Chat) obj);
                return;
            case 16:
                am6 am6Var = (am6) obj2;
                p pVar = (p) obj;
                if (am6Var.m() == 1 && am6Var.n(0) != null && ((ArrayList) am6Var.n(0)).size() == 1) {
                    t87Var = (t87) ((ArrayList) am6Var.n(0)).get(0);
                }
                if (t87Var != null && (message = t87Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < t87Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = t87Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            ol.d3(new kk1(pVar, t87Var.k.media.webpage, (byte) 17));
                            return;
                        }
                    }
                }
                ol.d3(new ap1(pVar, (byte) 3));
                return;
            case 17:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 18:
                bw1 bw1Var7 = (bw1) obj2;
                View view = (View) obj;
                if (bw1Var7.getParentActivity() != null) {
                    bw1Var7.Z0.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                    bw1Var7.Z0.l(bw1Var7.L);
                    bw1Var7.Z0.r(16.0f);
                    bw1Var7.Z0.q(true);
                    bw1Var7.Z0.u(pf6.M0(2131753087, null));
                    bw1Var7.Z0.o(0.0f, 96.0f);
                    bw1Var7.Z0.setTranslationY(ol.M(10.0f) + ((view.getTop() - bw1Var7.Za) - bw1Var7.m1.getHeight()));
                    bw1Var7.m1.addView(bw1Var7.Z0, tye.e(-1, 100, 87));
                    fk5 fk5Var2 = bw1Var7.Z0;
                    fk5Var2.r0 = new lz(bw1Var7, (byte) 28);
                    fk5Var2.w();
                    hk5.x.b();
                    return;
                }
                return;
            case 19:
                ((bw1) obj2).m1.removeView((ht1) obj);
                return;
            case 20:
                t87 t87Var2 = (t87) obj;
                bw1 bw1Var8 = ((zq1) obj2).s;
                SparseArray[] sparseArrayArr = bw1Var8.G6;
                t87 t87Var3 = (t87) sparseArrayArr[0].get(t87Var2.e1());
                if (t87Var3 != null && t87Var3 != t87Var2) {
                    t87 t87Var4 = (t87) sparseArrayArr[0].get(t87Var2.e1());
                    t87Var4.k.reactions = t87Var2.k.reactions;
                    t87Var2 = t87Var4;
                }
                bw1Var8.Yc(t87Var2, true);
                ba9.f();
                return;
            case 21:
                em1 em1Var3 = (em1) obj;
                bw1 bw1Var9 = ((fu1) ((cu1) obj2).f).a.R;
                int i2 = bw1.Ed;
                bw1Var9.hb();
                em1Var3.getMessageObject().r = false;
                em1Var3.invalidate();
                return;
            case 22:
                fk5 fk5Var3 = (fk5) obj;
                bw1 bw1Var10 = ((lv1) obj2).a;
                bw1Var10.m1.removeView(fk5Var3);
                if (fk5Var3 == bw1Var10.P1) {
                    bw1Var10.P1 = null;
                    return;
                }
                return;
            case 23:
                Long l = (Long) obj;
                bw1 bw1Var11 = ((fv1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = bw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                b41 b0 = b41.b0(bw1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = pf6.M0(2131745896, null);
                } else {
                    a0 = pf6.a0(null, null, 2131745897, str);
                }
                z00.v(a0, b0, 2131623990, 36);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.Y7;
                ((ow1) obj).run();
                q5f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView2.Q3 == tL_document && (tx1Var = chatActivityEnterView2.f1) != null && tx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.B1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.Y7;
                qj.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new sfd((dx1) obj), chatActivityEnterView3.K4);
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                cy5 cy5Var = (cy5) obj;
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView4.y7 == cy5Var) {
                    chatActivityEnterView4.y7 = null;
                    return;
                }
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.Y7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
            default:
                ((otc) obj2).setPillAlpha(1.0f);
                ol.C2((FrameLayout) obj);
                return;
        }
    }
}
