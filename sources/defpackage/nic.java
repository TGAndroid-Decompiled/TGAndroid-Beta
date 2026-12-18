package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class nic implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nic(ekc ekcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 1;
        this.b = ekcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        int i = 2;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        switch (this.a) {
            case 0:
                sic sicVar = ((oic) this.b).b.a;
                sicVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
                sicVar.h0();
                return;
            case 1:
                ekc ekcVar = (ekc) this.b;
                ep7.s1(ekcVar.e).m4.d((ArrayList) this.c, -ekcVar.f);
                return;
            case 2:
                ep7.s1(((ekc) this.b).e).e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 3:
                ve2 ve2Var = (ve2) this.b;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) this.c;
                if (ve2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    ve2Var.Y(i);
                    return;
                }
                return;
            case 4:
                v18 v18Var = (v18) this.b;
                klc klcVar = (klc) this.c;
                v18Var.n(klcVar, 145);
                v18Var.n(klcVar, 146);
                return;
            case 5:
                ylc ylcVar = (ylc) this.b;
                y2a y2aVar = ylcVar.e;
                hp9 g = ((sz5) this.c).g();
                p97 p97Var = ylcVar.d;
                sf3 sf3Var = (sf3) y2aVar.b;
                ud4 ud4Var = sf3Var.o;
                d7f.a(ud4Var, g, (String) p97Var.c, (String) p97Var.d);
                d99 d99Var = sf3Var.h;
                wd4 a = ud4Var.a();
                ulc ulcVar = (ulc) d99Var.b;
                ulcVar.c();
                ulcVar.f.e(-1, new t6c(d99Var, a));
                if (ulcVar.a()) {
                    n04 n04Var = ulcVar.s;
                    n04Var.getClass();
                    n04Var.g(a);
                }
                ulcVar.o = null;
                return;
            case 6:
                rmc rmcVar = (rmc) this.b;
                TLObject tLObject = (TLObject) this.c;
                uz9 uz9Var = rmcVar.r1;
                rmcVar.k1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        rmcVar.N1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (uz9Var != null) {
                            uz9Var.set(richMessage);
                            rmcVar.G1.D(uz9Var);
                            return;
                        }
                        return;
                    }
                }
                if (rmcVar.N1) {
                    rmcVar.dismiss();
                    v18.e().k(298, 1, on6.M0(2131743468, null));
                    return;
                }
                cyb.v(null, 2131743468, new d51((FrameLayout) rmcVar.b, rmcVar.K0), null);
                mmc mmcVar = rmcVar.v1.e;
                String str = rmcVar.u1;
                rmcVar.t1 = str;
                mmcVar.setText(rmc.F0(str, null, null, false));
                return;
            case 7:
                au1 au1Var = (au1) this.b;
                ((o8) this.c).d(true);
                fnc.a(au1Var.getContext(), au1Var.d);
                return;
            case 8:
                ((boc) this.c).K(((au1) this.b).b, false, false);
                return;
            case 9:
                ((TwoStepVerificationActivity) this.b).q0((TL_account.updatePasswordSettings) this.c);
                return;
            case 10:
                ((TwoStepVerificationActivity) this.b).x0((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((TwoStepVerificationActivity) this.b).y0((byte[]) this.c);
                return;
            case 12:
                ((mqc) this.b).u0((String) this.c);
                return;
            case 13:
                Runnable runnable = (Runnable) this.c;
                for (co2 co2Var : ((mqc) this.b).s.f) {
                    co2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 14:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = UndoView.m0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 15:
                ((zqc) this.b).E.onClick((e3c) this.c);
                return;
            case 16:
                vsc vscVar = (vsc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                wsc wscVar = vscVar.g;
                vscVar.f = -1;
                vscVar.d = false;
                if (tLObject3 instanceof TL_stars.unlistedStarGifts) {
                    TL_stars.unlistedStarGifts unlistedstargifts = (TL_stars.unlistedStarGifts) tLObject3;
                    ep7.s1(wscVar.a).k4(unlistedstargifts.users, false);
                    ep7.s1(wscVar.a).d4(unlistedstargifts.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList = unlistedstargifts.gifts;
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.StarGift starGift = arrayList.get(i5);
                        i5++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_savedStarGift tL_savedStarGift = new TL_stars.TL_savedStarGift();
                            tL_savedStarGift.gift = starGift2;
                            tL_savedStarGift.name_hidden = true;
                            vscVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str2 = unlistedstargifts.next_offset;
                    vscVar.c = str2;
                    vscVar.e = (TextUtils.isEmpty(str2) || unlistedstargifts.gifts.isEmpty()) ? true : true;
                } else {
                    vscVar.e = true;
                }
                wscVar.V1.O(true);
                cm.g3(new noc(wscVar, (byte) 4), 150L);
                return;
            case 17:
                ztc ztcVar = (ztc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ztcVar.getClass();
                if (tLObject4 != null) {
                    ztcVar.t0 = ((TLRPC.TL_defaultHistoryTTL) tLObject4).period / 60;
                    ztcVar.getNotificationCenter().k(327, new Object[0]);
                    ztcVar.u0 = false;
                    ztcVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 18:
                duc ducVar = (duc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList2 = ducVar.e;
                ArrayList arrayList3 = ducVar.d;
                if (tLObject5 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject5).chats);
                }
                ep7.s1(ducVar.a).d4(arrayList3, false);
                ducVar.c = false;
                ducVar.b = true;
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 19:
                tuc tucVar = (tuc) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList arrayList4 = tucVar.d2;
                arrayList4.clear();
                tucVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    ep7 s1 = ep7.s1(tucVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size3 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        TLRPC.Peer peer = arrayList5.get(i6);
                        i6++;
                        long n = gl3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList4.add(b22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size4 = arrayList6.size();
                    while (i2 < size4) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = gl3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                tucVar.b1(true, true);
                return;
            case 20:
                yuc yucVar = (yuc) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TL_fragment.TL_assignUsername tL_assignUsername = new TL_fragment.TL_assignUsername();
                tL_assignUsername.username = yucVar.d;
                tL_assignUsername.peer = ep7.k1(tLObject7);
                ConnectionsManager.getInstance(yucVar.b).sendRequest(tL_assignUsername, new u5c(yucVar, "@" + yucVar.d, tLObject7, (byte) 3));
                return;
            case 21:
                yuc yucVar2 = (yuc) this.b;
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) this.c;
                c D = c.D(yucVar2.b);
                String str3 = "@" + yucVar2.d;
                long A = D.A();
                long j = tL_assignUsernameResultWallet.amount;
                if (A < j) {
                    yucVar2.m.t(on6.a0(null, null, 2131749519, c.r(j, false)), null).j();
                    return;
                } else {
                    D.t0(new nd5(tL_assignUsernameResultWallet.nft_address, j, tL_assignUsernameResultWallet.payload, null, 3), new nx9(yucVar2, (byte) 25), new nx9(str3, (byte) 26), new nic(yucVar2, str3, (byte) 22));
                    return;
                }
            case 22:
                String str4 = (String) this.c;
                Runnable runnable2 = ((yuc) this.b).l;
                if (runnable2 != null) {
                    runnable2.run();
                }
                y40.w(on6.a0(null, null, 2131750453, str4), d51.Y(), 2131623990, 36);
                return;
            case 23:
                uj6 uj6Var = (uj6) this.c;
                if (((msa) this.b).a instanceof h2) {
                    uj6Var.cancel(false);
                    return;
                }
                return;
            case 24:
                ((VideoAds) this.b).lambda$showPremium$19((m09) this.c);
                return;
            case 25:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 26:
                ((VideoAds) this.b).lambda$show$16((yvc) this.c);
                return;
            case 27:
                bp5.U0((Context) this.b, null, (x93) this.c, null);
                return;
            case 28:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            default:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
        }
    }

    public nic(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
