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
        int T;
        byte b = this.a;
        boolean z4 = false;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ly7) obj2).setValue(i3);
                ((se) obj).run();
                return;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                pbb pbbVar = (pbb) obj;
                kk1 kk1Var = vk1Var.G0;
                if (view.isEnabled() && !kk1Var.R && !vk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (vk1Var.B0 > currentTime) {
                        vk1Var.P0 = m41.b0(pbbVar).Q(2131624290, 36, bm.V2(fi6.a0(null, null, 2131752927, ju0.y0(vk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (vk1Var.N0 < ij7.s1(i3).n4.z2.f()) {
                        m41.b0(pbbVar).M(vk1Var.getContext().getResources().getDrawable(2131232786).mutate(), bm.Q2(fi6.G((int) ij7.s1(i3).n4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ak1(vk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.Z = (byte) 1;
                        twoStepVerificationActivity.b0 = bk1Var;
                        kk1Var.setLoading(true);
                        twoStepVerificationActivity.y0(new ck1(vk1Var, pbbVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                gw1 gw1Var = (gw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (gw1Var.m1 != null && gw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                gw1 gw1Var2 = (gw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (gw1Var2.v5 != null && i3 < arrayList.size()) {
                    gw1Var2.Qa(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((m15) obj2).c(new be((rxc) obj, i3, (byte) 24));
                return;
            case 5:
                u52 u52Var = (u52) obj2;
                rxb rxbVar = (rxb) obj;
                q06 I = q06.I(u52Var, rxbVar, u52Var.O);
                I.h0 = true;
                I.b(2131232054, fi6.M0(2131742690, null), new ml7(u52Var, i3, rxbVar, (byte) 15), false);
                I.b(2131231786, fi6.M0(2131742758, null), new j52(u52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
            case 6:
                hh3 hh3Var = (hh3) obj2;
                kjc kjcVar = (kjc) obj;
                if (hh3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                    String M0 = fi6.M0(2131743277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131743276, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                    deVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = hh3Var.n2;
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
                hh3Var.X0();
                kjcVar.O(true);
                return;
            case 7:
                ((nm3) obj2).W3(i3, (q06) obj);
                return;
            case 8:
                go5 go5Var = (go5) obj2;
                go5Var.n = i3;
                go5Var.b.e(false, view.getLeft());
                go5Var.c.e(false, view.getRight());
                ((pl7) obj).a(i3);
                go5Var.invalidate();
                return;
            case 9:
                ((wp6) obj2).p0(i3, (q06) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                ib9[] ib9VarArr = (ib9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    ib9 ib9Var = ib9VarArr[i4];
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
                    ib9Var.c.a(z3, true);
                }
                return;
            case 11:
                z38 z38Var = (z38) obj2;
                z38Var.a(i3);
                z38Var.b.w().i(i3 - 1, true);
                z38Var.b.s((e21) obj);
                return;
            case 12:
                eg8 eg8Var = (eg8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = eg8Var.C1;
                e eVar = eg8Var.o1;
                int i5 = eg8Var.v1;
                if (i3 >= i5 && i3 < eg8Var.w1) {
                    amVar = (am) arrayList2.get(i3 - i5);
                } else {
                    int i6 = eg8Var.x1;
                    if (i3 >= i6 && i3 < eg8Var.y1) {
                        amVar = (am) eg8Var.B1.get(i3 - i6);
                    } else {
                        amVar = null;
                    }
                }
                if (amVar != null) {
                    if (eg8Var.z1) {
                        int i7 = amVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + amVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                zf4.g(e, true);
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
                            alertDialog$Builder2.e(new CharSequence[]{fi6.M0(2131751726, null)}, new ii(eg8Var, amVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    amVar.d = !amVar.d;
                    if (i3 >= eg8Var.v1 && i3 < eg8Var.w1) {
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
                        eg8Var.n1.setEnabled(z4);
                        eg8Var.y0();
                    }
                    ((cg8) viewGroup).setChecked(amVar.d);
                    return;
                }
                return;
            case 13:
                ipa ipaVar = (ipa) obj2;
                e eVar2 = (e) obj;
                yi2 yi2Var = ipaVar.H;
                yi2Var.a(!yi2Var.a.q, true);
                boolean z7 = yi2Var.a.q;
                m41 b0 = m41.b0(eVar2);
                if (z7) {
                    i = 2131624192;
                    i2 = 2131750205;
                } else {
                    i = 2131624191;
                    i2 = 2131750204;
                }
                b0.P(i, fi6.M0(i2, null)).j();
                ipaVar.d.h = Boolean.valueOf(z7);
                if (ipaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(ipaVar.J, true);
                    ipaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ij7.s1(i3).j1(ipaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new zr7(ipaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((a2a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                a44 a44Var = (a44) obj;
                jaa jaaVar = ((h9a) obj2).c;
                if (!a44Var.e && !wkc.h(jaaVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new ot8(jaaVar.d1, jaaVar.getContext(), jaaVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    f9a f9aVar = jaaVar.i0;
                    if (i9 < f9aVar.getChildCount()) {
                        if ((f9aVar.getChildAt(i9) instanceof m9a) && (T = RecyclerView.T((view2 = f9aVar.getChildAt(i9)))) >= 0 && jaaVar.z0.get(T) == i3) {
                            num = Integer.valueOf(T);
                        } else {
                            i9++;
                        }
                    } else {
                        num = null;
                        view2 = null;
                    }
                }
                if (num != null) {
                    jaaVar.h(num.intValue(), view2);
                }
                j14.z0(null, a44Var.b, false, null, null);
                jaaVar.C0.add(Long.valueOf(a44Var.b.id));
                jaaVar.B(true, true, true);
                return;
            case 16:
                xqa xqaVar = (xqa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                nsa nsaVar = xqaVar.f;
                e eVar3 = nsaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                xqaVar.E(false);
                xqaVar.s(i3);
                if (xqaVar.d.isEmpty()) {
                    nsaVar.S1(true);
                    nsaVar.z();
                }
                eVar3.getNotificationCenter().k(205, Long.valueOf(-nsaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new ty9(xqaVar, chat, (byte) 29), null);
                return;
            case 17:
                fva fvaVar = (fva) obj;
                yua yuaVar = ((eva) obj2).a;
                if (fvaVar.t()) {
                    d6 d6Var = yuaVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        fvaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (fvaVar.D0) {
                    yuaVar.setSearchItem(fvaVar);
                    yuaVar.U(true, true);
                    return;
                } else {
                    d6 d6Var2 = yuaVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                v11.u((Context) obj2, "https://" + ij7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((z95) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                vic vicVar = (vic) obj2;
                vicVar.e.a(true, true);
                ij7.s1(i3).R1().f(false, (ArrayList) obj, new sr0(vicVar, i3, (byte) 6));
                return;
            case 21:
                ((kq9) obj).a(Integer.valueOf(i3));
                ((u0d) obj2).setSelected(i3);
                return;
            case 22:
                ((r5d) obj2).a(i3, ((q5d) obj).h);
                return;
            case 23:
                o61 o61Var = (o61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!o61Var.R) {
                    mo2 mo2Var = c7d.d;
                    if (mo2Var != null && ((byte[]) mo2Var.f) != null) {
                        o61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new ia5(o61Var, vy0Var, i10, view, mo2Var));
                        return;
                    }
                    zf4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                doa.l0 = i3;
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putInt("searchEngineType", doa.l0);
                edit.apply();
                ((pub) ((View) obj2)).w(v4a.a().a, true);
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
