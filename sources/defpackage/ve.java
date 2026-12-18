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
public final class ve implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ve(int i, View view, AtomicReference atomicReference) {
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
        bm bmVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int U;
        byte b = this.a;
        boolean z4 = false;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((s48) obj2).setValue(i3);
                ((te) obj).run();
                return;
            case 1:
                rl1 rl1Var = (rl1) obj2;
                njb njbVar = (njb) obj;
                gl1 gl1Var = rl1Var.J0;
                if (view.isEnabled() && !gl1Var.U && !rl1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (rl1Var.E0 > currentTime) {
                        rl1Var.S0 = d51.b0(njbVar).Q(2131624303, 36, cm.V2(on6.a0(null, null, 2131752927, xu0.F0(rl1Var.E0 - currentTime)))).j();
                        return;
                    } else if (rl1Var.Q0 < ep7.s1(i3).q4.A2.f()) {
                        d51.b0(njbVar).M(rl1Var.getContext().getResources().getDrawable(2131232790).mutate(), cm.Q2(on6.G((int) ep7.s1(i3).q4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new wk1(rl1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        xk1 xk1Var = new xk1(rl1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = xk1Var;
                        gl1Var.setLoading(true);
                        twoStepVerificationActivity.F0(new yk1(rl1Var, njbVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                zw1 zw1Var = (zw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (zw1Var.p1 != null && zw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                zw1 zw1Var2 = (zw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zw1Var2.y5 != null && i3 < arrayList.size()) {
                    zw1Var2.Xa(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((s55) obj2).c(new ce((m8d) obj, i3, (byte) 24));
                return;
            case 5:
                w62 w62Var = (w62) obj2;
                f6c f6cVar = (f6c) obj;
                y56 I = y56.I(w62Var, f6cVar, w62Var.R);
                I.h0 = true;
                I.b(2131232058, on6.M0(2131742653, null), new ir7(w62Var, i3, f6cVar, (byte) 15), false);
                I.b(2131231790, on6.M0(2131742722, null), new l62(w62Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -cm.M(48.0f));
                I.c0();
                return;
            case 6:
                wj3 wj3Var = (wj3) obj2;
                ksc kscVar = (ksc) obj;
                if (wj3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wj3Var.getContext());
                    String M0 = on6.M0(2131743241, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131743240, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    eeVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = wj3Var.q2;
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
                wj3Var.X0();
                kscVar.O(true);
                return;
            case 7:
                ((bp3) obj2).d4(i3, (y56) obj);
                return;
            case 8:
                dt5 dt5Var = (dt5) obj2;
                dt5Var.n = i3;
                dt5Var.b.e(false, view.getLeft());
                dt5Var.c.e(false, view.getRight());
                ((lr7) obj).a(i3);
                dt5Var.invalidate();
                return;
            case 9:
                ((iv6) obj2).v0(i3, (y56) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                ji9[] ji9VarArr = (ji9[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    ji9 ji9Var = ji9VarArr[i4];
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
                    ji9Var.c.a(z3, true);
                }
                return;
            case 11:
                ta8 ta8Var = (ta8) obj2;
                ta8Var.a(i3);
                ta8Var.b.w().i(i3 - 1, true);
                ta8Var.b.s((v21) obj);
                return;
            case 12:
                an8 an8Var = (an8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = an8Var.F1;
                e eVar = an8Var.r1;
                int i5 = an8Var.y1;
                if (i3 >= i5 && i3 < an8Var.z1) {
                    bmVar = (bm) arrayList2.get(i3 - i5);
                } else {
                    int i6 = an8Var.A1;
                    if (i3 >= i6 && i3 < an8Var.B1) {
                        bmVar = (bm) an8Var.E1.get(i3 - i6);
                    } else {
                        bmVar = null;
                    }
                }
                if (bmVar != null) {
                    if (an8Var.C1) {
                        int i7 = bmVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bmVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                pj4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            l21.u(eVar.getParentActivity(), "mailto:" + bmVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = bmVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            l21.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{on6.M0(2131751726, null)}, new ji(an8Var, bmVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    bmVar.d = !bmVar.d;
                    if (i3 >= an8Var.y1 && i3 < an8Var.z1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((bm) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        an8Var.q1.setEnabled(z4);
                        an8Var.x0();
                    }
                    ((ym8) viewGroup).setChecked(bmVar.d);
                    return;
                }
                return;
            case 13:
                mxa mxaVar = (mxa) obj2;
                e eVar2 = (e) obj;
                ck2 ck2Var = mxaVar.K;
                ck2Var.a(!ck2Var.a.q, true);
                boolean z7 = ck2Var.a.q;
                d51 b0 = d51.b0(eVar2);
                if (z7) {
                    i = 2131624205;
                    i2 = 2131750181;
                } else {
                    i = 2131624204;
                    i2 = 2131750180;
                }
                b0.P(i, on6.M0(i2, null)).j();
                mxaVar.d.h = Boolean.valueOf(z7);
                if (mxaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(mxaVar.M, true);
                    mxaVar.M = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ep7.s1(i3).j1(mxaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new ym7(mxaVar, eVar2, (byte) 17));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((u9a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                w64 w64Var = (w64) obj;
                iia iiaVar = ((hha) obj2).c;
                if (!w64Var.e && !ztc.h(iiaVar.c0).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new m09(iiaVar.g1, iiaVar.getContext(), iiaVar.c0, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    fha fhaVar = iiaVar.l0;
                    if (i9 < fhaVar.getChildCount()) {
                        if ((fhaVar.getChildAt(i9) instanceof mha) && (U = RecyclerView.U((view2 = fhaVar.getChildAt(i9)))) >= 0 && iiaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    } else {
                        num = null;
                        view2 = null;
                    }
                }
                if (num != null) {
                    iiaVar.g(num.intValue(), view2);
                }
                h44.y0(null, w64Var.b, false, null, null);
                iiaVar.F0.add(Long.valueOf(w64Var.b.id));
                iiaVar.A(true, true, true);
                return;
            case 16:
                xya xyaVar = (xya) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                m0b m0bVar = xyaVar.f;
                e eVar3 = m0bVar.i1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                xyaVar.E(false);
                xyaVar.s(i3);
                if (xyaVar.d.isEmpty()) {
                    m0bVar.R1(true);
                    m0bVar.z();
                }
                eVar3.getNotificationCenter().k(205, Long.valueOf(-m0bVar.a1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new gka(xyaVar, chat, (byte) 14), null);
                return;
            case 17:
                g3b g3bVar = (g3b) obj;
                z2b z2bVar = ((f3b) obj2).a;
                if (g3bVar.t()) {
                    d6 d6Var = z2bVar.n0;
                    if (d6Var == null || d6Var.a()) {
                        g3bVar.U(null, null);
                        return;
                    }
                    return;
                } else if (g3bVar.G0) {
                    z2bVar.setSearchItem(g3bVar);
                    z2bVar.T(true, true);
                    return;
                } else {
                    d6 d6Var2 = z2bVar.n0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                l21.u((Context) obj2, "https://" + ep7.s1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((se5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                vrc vrcVar = (vrc) obj2;
                vrcVar.e.a(true, true);
                ep7.s1(i3).R1().f(false, (ArrayList) obj, new is0(vrcVar, i3, (byte) 6));
                return;
            case 21:
                ((pdd) obj).a(Integer.valueOf(i3));
                ((qbd) obj2).setSelected(i3);
                return;
            case 22:
                ((ngd) obj2).a(i3, ((mgd) obj).h);
                return;
            case 23:
                f71 f71Var = (f71) obj2;
                jz0 jz0Var = (jz0) obj;
                if (!f71Var.U) {
                    pp2 pp2Var = xhd.d;
                    if (pp2Var != null && ((byte[]) pp2Var.f) != null) {
                        f71Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new bf5(f71Var, jz0Var, i10, view, pp2Var));
                        return;
                    }
                    pj4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                hwa.l0 = i3;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putInt("searchEngineType", hwa.l0);
                edit.apply();
                ((b3c) ((View) obj2)).w(sca.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public ve(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ve(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
