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
public final class ue implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ue(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        am amVar;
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
                ((by7) obj2).setValue(i3);
                ((se) obj).run();
                return;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                hab habVar = (hab) obj;
                kk1 kk1Var = vk1Var.G0;
                if (view.isEnabled() && !kk1Var.R && !vk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (vk1Var.B0 > currentTime) {
                        vk1Var.P0 = m41.b0(habVar).Q(2131624290, 36, bm.V2(kh6.a0(null, null, 2131752926, ju0.x0(vk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (vk1Var.N0 < xi7.s1(i3).n4.B2.f()) {
                        m41.b0(habVar).M(vk1Var.getContext().getResources().getDrawable(2131232786).mutate(), bm.Q2(kh6.G((int) xi7.s1(i3).n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ak1(vk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = bk1Var;
                        kk1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new ck1(vk1Var, habVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                kw1 kw1Var = (kw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (kw1Var.m1 != null && kw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                kw1 kw1Var2 = (kw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (kw1Var2.v5 != null && i3 < arrayList.size()) {
                    kw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((w05) obj2).c(new be((hwc) obj, i3, (byte) 24));
                return;
            case 5:
                y52 y52Var = (y52) obj2;
                iwb iwbVar = (iwb) obj;
                wz5 I = wz5.I(y52Var, iwbVar, y52Var.O);
                I.h0 = true;
                I.b(2131232054, kh6.M0(2131742721, null), new cl7(y52Var, i3, iwbVar, (byte) 15), false);
                I.b(2131231786, kh6.M0(2131742789, null), new n52(y52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
            case 6:
                wg3 wg3Var = (wg3) obj2;
                bic bicVar = (bic) obj;
                if (wg3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg3Var.getContext());
                    String M0 = kh6.M0(2131743307, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131743306, null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                    deVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = wg3Var.n2;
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
                wg3Var.X0();
                bicVar.O(true);
                return;
            case 7:
                ((bm3) obj2).V3(i3, (wz5) obj);
                return;
            case 8:
                mn5 mn5Var = (mn5) obj2;
                mn5Var.n = i3;
                mn5Var.b.e(false, view.getLeft());
                mn5Var.c.e(false, view.getRight());
                ((fl7) obj).a(i3);
                mn5Var.invalidate();
                return;
            case 9:
                ((cp6) obj2).o0(i3, (wz5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                qa9[] qa9VarArr = (qa9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    qa9 qa9Var = qa9VarArr[i4];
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
                    qa9Var.c.a(z3, true);
                }
                return;
            case 11:
                i38 i38Var = (i38) obj2;
                i38Var.a(i3);
                i38Var.b.w().i(i3 - 1, true);
                i38Var.b.s((e21) obj);
                return;
            case 12:
                lf8 lf8Var = (lf8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = lf8Var.C1;
                e eVar = lf8Var.o1;
                int i5 = lf8Var.v1;
                if (i3 >= i5 && i3 < lf8Var.w1) {
                    amVar = (am) arrayList2.get(i3 - i5);
                } else {
                    int i6 = lf8Var.x1;
                    if (i3 >= i6 && i3 < lf8Var.y1) {
                        amVar = (am) lf8Var.B1.get(i3 - i6);
                    } else {
                        amVar = null;
                    }
                }
                if (amVar != null) {
                    if (lf8Var.z1) {
                        int i7 = amVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + amVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                mf4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            v11.u(eVar.getParentActivity(), "mailto:" + amVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = amVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            v11.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{kh6.M0(2131751725, null)}, new ii(lf8Var, amVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    amVar.d = !amVar.d;
                    if (i3 >= lf8Var.v1 && i3 < lf8Var.w1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((am) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        lf8Var.n1.setEnabled(z4);
                        lf8Var.y0();
                    }
                    ((jf8) viewGroup).setChecked(amVar.d);
                    return;
                }
                return;
            case 13:
                goa goaVar = (goa) obj2;
                e eVar2 = (e) obj;
                mi2 mi2Var = goaVar.H;
                mi2Var.a(!mi2Var.a.q, true);
                boolean z7 = mi2Var.a.q;
                m41 b0 = m41.b0(eVar2);
                if (z7) {
                    i = 2131624192;
                    i2 = 2131750208;
                } else {
                    i = 2131624191;
                    i2 = 2131750207;
                }
                b0.P(i, kh6.M0(i2, null)).j();
                goaVar.d.h = Boolean.valueOf(z7);
                if (goaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(goaVar.J, true);
                    goaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = xi7.s1(i3).j1(goaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new qr7(goaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d1a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                o34 o34Var = (o34) obj;
                m9a m9aVar = ((k8a) obj2).c;
                if (!o34Var.e && !njc.h(m9aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new ys8(m9aVar.d1, m9aVar.getContext(), m9aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    i8a i8aVar = m9aVar.i0;
                    if (i9 < i8aVar.getChildCount()) {
                        if ((i8aVar.getChildAt(i9) instanceof p8a) && (S = RecyclerView.S((view2 = i8aVar.getChildAt(i9)))) >= 0 && m9aVar.z0.get(S) == i3) {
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
                    m9aVar.h(num.intValue(), view2);
                }
                y04.z0(null, o34Var.b, false, null, null);
                m9aVar.C0.add(Long.valueOf(o34Var.b.id));
                m9aVar.B(true, true, true);
                return;
            case 16:
                vpa vpaVar = (vpa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                kra kraVar = vpaVar.f;
                e eVar3 = kraVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                vpaVar.E(false);
                vpaVar.s(i3);
                if (vpaVar.d.isEmpty()) {
                    kraVar.S1(true);
                    kraVar.z();
                }
                eVar3.getNotificationCenter().k(205, Long.valueOf(-kraVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new wx9(vpaVar, chat, (byte) 29), null);
                return;
            case 17:
                eua euaVar = (eua) obj;
                xta xtaVar = ((dua) obj2).a;
                if (euaVar.t()) {
                    d6 d6Var = xtaVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        euaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (euaVar.D0) {
                    xtaVar.setSearchItem(euaVar);
                    xtaVar.V(true, true);
                    return;
                } else {
                    d6 d6Var2 = xtaVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                v11.u((Context) obj2, "https://" + xi7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((j95) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                nhc nhcVar = (nhc) obj2;
                nhcVar.e.a(true, true);
                xi7.s1(i3).R1().f(false, (ArrayList) obj, new rr0(nhcVar, i3, (byte) 6));
                return;
            case 21:
                ((xx9) obj).a(Integer.valueOf(i3));
                ((jzc) obj2).setSelected(i3);
                return;
            case 22:
                ((i4d) obj2).a(i3, ((h4d) obj).h);
                return;
            case 23:
                l61 l61Var = (l61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!l61Var.R) {
                    ao2 ao2Var = s5d.d;
                    if (ao2Var != null && ((byte[]) ao2Var.f) != null) {
                        l61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new s95(l61Var, vy0Var, i10, view, ao2Var));
                        return;
                    }
                    mf4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                bna.l0 = i3;
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putInt("searchEngineType", bna.l0);
                edit.apply();
                ((gtb) ((View) obj2)).w(z3a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public ue(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ue(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
