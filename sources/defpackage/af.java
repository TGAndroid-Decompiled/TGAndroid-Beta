package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class af implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public af(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 23;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        gm gmVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int S;
        byte b = this.a;
        boolean z4 = false;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ns7) obj2).setValue(i3);
                ((xe) obj).run();
                return;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                q4b q4bVar = (q4b) obj;
                yj1 yj1Var = jk1Var.G0;
                if (view.isEnabled() && !yj1Var.R && !jk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jk1Var.B0 > currentTime) {
                        jk1Var.P0 = d41.b0(q4bVar).Q(2131624287, 36, hm.S2(nd6.a0(null, null, 2131752901, au0.x0(jk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (jk1Var.N0 < ye7.t1(i3).m4.y2.f()) {
                        d41.b0(q4bVar).M(jk1Var.getContext().getResources().getDrawable(2131232776).mutate(), hm.N2(nd6.G((int) ye7.t1(i3).m4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new oj1(jk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        pj1 pj1Var = new pj1(jk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = pj1Var;
                        yj1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new qj1(jk1Var, q4bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                zv1 zv1Var = (zv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (zv1Var.m1 != null && zv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                zv1 zv1Var2 = (zv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zv1Var2.v5 != null && i3 < arrayList.size()) {
                    zv1Var2.Ua(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((rx4) obj2).c(new ze((rqc) obj, i3, (byte) 23));
                return;
            case 5:
                i52 i52Var = (i52) obj2;
                wqb wqbVar = (wqb) obj;
                bw5 G = bw5.G(i52Var, wqbVar, i52Var.y);
                G.W = true;
                G.b(2131232050, nd6.M0(2131742756, null), new eh7(i52Var, i3, wqbVar, (byte) 15), false);
                G.b(2131231783, nd6.M0(2131742824, null), new b52(i52Var, (byte) 0), false);
                G.s = (short) 0;
                G.b0(0.0f, -hm.L(48.0f));
                G.a0();
                return;
            case 6:
                vf3 vf3Var = (vf3) obj2;
                ncc nccVar = (ncc) obj;
                if (vf3Var.Z0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf3Var.getContext());
                    String M0 = nd6.M0(2131743342, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131743341, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    ieVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = vf3Var.r2;
                boolean z5 = !z4;
                tL_chatBannedRights.send_media = z5;
                tL_chatBannedRights.send_photos = z5;
                tL_chatBannedRights.send_videos = z5;
                tL_chatBannedRights.send_stickers = z5;
                tL_chatBannedRights.send_gifs = z5;
                tL_chatBannedRights.send_inline = z5;
                tL_chatBannedRights.send_games = z5;
                tL_chatBannedRights.send_audios = z5;
                tL_chatBannedRights.send_docs = z5;
                tL_chatBannedRights.send_voices = z5;
                tL_chatBannedRights.send_roundvideos = z5;
                tL_chatBannedRights.embed_links = z5;
                tL_chatBannedRights.send_polls = z5;
                tL_chatBannedRights.send_reactions = z5;
                vf3Var.d1();
                nccVar.O(true);
                return;
            case 7:
                ((bl3) obj2).V3(i3, (bw5) obj);
                return;
            case 8:
                tj5 tj5Var = (tj5) obj2;
                tj5Var.n = i3;
                tj5Var.b.e(false, view.getLeft());
                tj5Var.c.e(false, view.getRight());
                ((hh7) obj).a(i3);
                tj5Var.invalidate();
                return;
            case 9:
                ((fl6) obj2).o0(i3, (bw5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                y49[] y49VarArr = (y49[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    y49 y49Var = y49VarArr[i4];
                    boolean z6 = zArr[0];
                    if (i4 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    y49Var.c.a(z3, true);
                }
                return;
            case 11:
                xx7 xx7Var = (xx7) obj2;
                xx7Var.a(i3);
                xx7Var.b.w().i(i3 - 1, true);
                xx7Var.b.s((v11) obj);
                return;
            case 12:
                aa8 aa8Var = (aa8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = aa8Var.G1;
                e eVar = aa8Var.s1;
                int i5 = aa8Var.z1;
                if (i3 >= i5 && i3 < aa8Var.A1) {
                    gmVar = (gm) arrayList2.get(i3 - i5);
                } else {
                    int i6 = aa8Var.B1;
                    if (i3 >= i6 && i3 < aa8Var.C1) {
                        gmVar = (gm) aa8Var.F1.get(i3 - i6);
                    } else {
                        gmVar = null;
                    }
                }
                if (gmVar != null) {
                    if (aa8Var.D1) {
                        int i7 = gmVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + gmVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                fd4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            m11.u(eVar.getParentActivity(), "mailto:" + gmVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = gmVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            m11.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{nd6.M0(2131751700, null)}, new oi(aa8Var, gmVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    gmVar.d = !gmVar.d;
                    if (i3 >= aa8Var.z1 && i3 < aa8Var.A1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((gm) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        aa8Var.r1.setEnabled(z4);
                        aa8Var.E0();
                    }
                    ((y98) viewGroup).setChecked(gmVar.d);
                    return;
                }
                return;
            case 13:
                xia xiaVar = (xia) obj2;
                e eVar2 = (e) obj;
                vh2 vh2Var = xiaVar.G;
                vh2Var.a(!vh2Var.a.q, true);
                boolean z7 = vh2Var.a.q;
                d41 b0 = d41.b0(eVar2);
                if (z7) {
                    i = 2131624189;
                    i2 = 2131750183;
                } else {
                    i = 2131624188;
                    i2 = 2131750182;
                }
                b0.P(i, nd6.M0(i2, null)).j();
                xiaVar.d.h = Boolean.valueOf(z7);
                if (xiaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(xiaVar.I, true);
                    xiaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ye7.t1(i3).k1(xiaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new un7(xiaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((zv9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                h24 h24Var = (h24) obj;
                g4a g4aVar = ((f3a) obj2).c;
                if (!h24Var.e && !aec.h(g4aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new jn8(g4aVar.d1, g4aVar.getContext(), g4aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    d3a d3aVar = g4aVar.i0;
                    if (i9 < d3aVar.getChildCount()) {
                        if ((d3aVar.getChildAt(i9) instanceof k3a) && (S = RecyclerView.S((view2 = d3aVar.getChildAt(i9)))) >= 0 && g4aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    } else {
                        num = null;
                        view2 = null;
                    }
                }
                if (num != null) {
                    g4aVar.h(num.intValue(), view2);
                }
                qz3.F0(null, h24Var.b, false, null, null);
                g4aVar.C0.add(Long.valueOf(h24Var.b.id));
                g4aVar.B(true, true, true);
                return;
            case 16:
                lka lkaVar = (lka) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                zla zlaVar = lkaVar.f;
                e eVar3 = zlaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                lkaVar.E(false);
                lkaVar.s(i3);
                if (lkaVar.d.isEmpty()) {
                    zlaVar.N1(true);
                    zlaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-zlaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new naa(lkaVar, chat, (byte) 7), null);
                return;
            case 17:
                m11.u((Context) obj2, "https://" + ye7.t1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 18:
                ((p55) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 19:
                zbc zbcVar = (zbc) obj2;
                zbcVar.e.a(true, true);
                ye7.t1(i3).S1().f(false, (ArrayList) obj, new jr0(zbcVar, i3, (byte) 5));
                return;
            case 20:
                ((kk9) obj).a(Integer.valueOf(i3));
                ((ttc) obj2).setSelected(i3);
                return;
            case 21:
                ((jyc) obj2).a(i3, ((iyc) obj).h);
                return;
            case 22:
                c61 c61Var = (c61) obj2;
                my0 my0Var = (my0) obj;
                if (!c61Var.R) {
                    hn2 hn2Var = szc.d;
                    if (hn2Var != null && ((byte[]) hn2Var.f) != null) {
                        c61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new lc((byte) 0), new y55(c61Var, my0Var, i10, view, hn2Var));
                        return;
                    }
                    fd4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                rha.m0 = i3;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putInt("searchEngineType", rha.m0);
                edit.apply();
                ((tnb) ((View) obj2)).w(ty9.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public af(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public af(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
