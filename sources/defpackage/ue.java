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
                ((oy7) obj2).setValue(i3);
                ((se) obj).run();
                return;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                sbb sbbVar = (sbb) obj;
                kk1 kk1Var = vk1Var.G0;
                if (view.isEnabled() && !kk1Var.R && !vk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (vk1Var.B0 > currentTime) {
                        vk1Var.P0 = m41.b0(sbbVar).Q(2131624290, 36, bm.V2(hi6.a0(null, null, 2131752927, ju0.y0(vk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (vk1Var.N0 < lj7.s1(i3).n4.z2.f()) {
                        m41.b0(sbbVar).M(vk1Var.getContext().getResources().getDrawable(2131232786).mutate(), bm.Q2(hi6.G((int) lj7.s1(i3).n4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ak1(vk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.Z = (byte) 1;
                        twoStepVerificationActivity.b0 = bk1Var;
                        kk1Var.setLoading(true);
                        twoStepVerificationActivity.y0(new ck1(vk1Var, sbbVar, twoStepVerificationActivity, (byte) 2));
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
                ((o15) obj2).c(new be((zxc) obj, i3, (byte) 24));
                return;
            case 5:
                u52 u52Var = (u52) obj2;
                yxb yxbVar = (yxb) obj;
                s06 I = s06.I(u52Var, yxbVar, u52Var.O);
                I.h0 = true;
                I.b(2131232054, hi6.M0(2131742690, null), new pl7(u52Var, i3, yxbVar, (byte) 15), false);
                I.b(2131231786, hi6.M0(2131742758, null), new j52(u52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
            case 6:
                hh3 hh3Var = (hh3) obj2;
                rjc rjcVar = (rjc) obj;
                if (hh3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                    String M0 = hi6.M0(2131743277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131743276, null);
                    alertDialog$Builder.j(hi6.M0(2131747473, null), null);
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
                rjcVar.O(true);
                return;
            case 7:
                ((om3) obj2).W3(i3, (s06) obj);
                return;
            case 8:
                io5 io5Var = (io5) obj2;
                io5Var.n = i3;
                io5Var.b.e(false, view.getLeft());
                io5Var.c.e(false, view.getRight());
                ((sl7) obj).a(i3);
                io5Var.invalidate();
                return;
            case 9:
                ((yp6) obj2).p0(i3, (s06) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                lb9[] lb9VarArr = (lb9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    lb9 lb9Var = lb9VarArr[i4];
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
                    lb9Var.c.a(z3, true);
                }
                return;
            case 11:
                d48 d48Var = (d48) obj2;
                d48Var.a(i3);
                d48Var.b.w().i(i3 - 1, true);
                d48Var.b.s((e21) obj);
                return;
            case 12:
                hg8 hg8Var = (hg8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = hg8Var.C1;
                e eVar = hg8Var.o1;
                int i5 = hg8Var.v1;
                if (i3 >= i5 && i3 < hg8Var.w1) {
                    amVar = (am) arrayList2.get(i3 - i5);
                } else {
                    int i6 = hg8Var.x1;
                    if (i3 >= i6 && i3 < hg8Var.y1) {
                        amVar = (am) hg8Var.B1.get(i3 - i6);
                    } else {
                        amVar = null;
                    }
                }
                if (amVar != null) {
                    if (hg8Var.z1) {
                        int i7 = amVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + amVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                bg4.g(e, true);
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
                            alertDialog$Builder2.e(new CharSequence[]{hi6.M0(2131751726, null)}, new ii(hg8Var, amVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    amVar.d = !amVar.d;
                    if (i3 >= hg8Var.v1 && i3 < hg8Var.w1) {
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
                        hg8Var.n1.setEnabled(z4);
                        hg8Var.y0();
                    }
                    ((fg8) viewGroup).setChecked(amVar.d);
                    return;
                }
                return;
            case 13:
                lpa lpaVar = (lpa) obj2;
                e eVar2 = (e) obj;
                yi2 yi2Var = lpaVar.H;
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
                b0.P(i, hi6.M0(i2, null)).j();
                lpaVar.d.h = Boolean.valueOf(z7);
                if (lpaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(lpaVar.J, true);
                    lpaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = lj7.s1(i3).j1(lpaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new cs7(lpaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d2a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                c44 c44Var = (c44) obj;
                maa maaVar = ((k9a) obj2).c;
                if (!c44Var.e && !dlc.h(maaVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new rt8(maaVar.d1, maaVar.getContext(), maaVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    i9a i9aVar = maaVar.i0;
                    if (i9 < i9aVar.getChildCount()) {
                        if ((i9aVar.getChildAt(i9) instanceof p9a) && (T = RecyclerView.T((view2 = i9aVar.getChildAt(i9)))) >= 0 && maaVar.z0.get(T) == i3) {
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
                    maaVar.h(num.intValue(), view2);
                }
                l14.z0(null, c44Var.b, false, null, null);
                maaVar.C0.add(Long.valueOf(c44Var.b.id));
                maaVar.B(true, true, true);
                return;
            case 16:
                bra braVar = (bra) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                qsa qsaVar = braVar.f;
                e eVar3 = qsaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                braVar.E(false);
                braVar.s(i3);
                if (braVar.d.isEmpty()) {
                    qsaVar.S1(true);
                    qsaVar.z();
                }
                eVar3.getNotificationCenter().k(205, Long.valueOf(-qsaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new ara(braVar, chat, (byte) 0), null);
                return;
            case 17:
                iva ivaVar = (iva) obj;
                bva bvaVar = ((hva) obj2).a;
                if (ivaVar.t()) {
                    d6 d6Var = bvaVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        ivaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (ivaVar.D0) {
                    bvaVar.setSearchItem(ivaVar);
                    bvaVar.U(true, true);
                    return;
                } else {
                    d6 d6Var2 = bvaVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                v11.u((Context) obj2, "https://" + lj7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((ba5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                cjc cjcVar = (cjc) obj2;
                cjcVar.e.a(true, true);
                lj7.s1(i3).R1().f(false, (ArrayList) obj, new sr0(cjcVar, i3, (byte) 6));
                return;
            case 21:
                ((q3d) obj).a(Integer.valueOf(i3));
                ((d1d) obj2).setSelected(i3);
                return;
            case 22:
                ((b6d) obj2).a(i3, ((a6d) obj).h);
                return;
            case 23:
                o61 o61Var = (o61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!o61Var.R) {
                    mo2 mo2Var = m7d.d;
                    if (mo2Var != null && ((byte[]) mo2Var.f) != null) {
                        o61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new ka5(o61Var, vy0Var, i10, view, mo2Var));
                        return;
                    }
                    bg4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                goa.l0 = i3;
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.putInt("searchEngineType", goa.l0);
                edit.apply();
                ((wub) ((View) obj2)).w(y4a.a().a, true);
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
