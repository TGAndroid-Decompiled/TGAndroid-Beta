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
public final class ie implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ie(int i, View view, AtomicReference atomicReference) {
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
        ol olVar;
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
                ((fv7) obj2).setValue(i3);
                ((fe) obj).run();
                return;
            case 1:
                kk1 kk1Var = (kk1) obj2;
                p7b p7bVar = (p7b) obj;
                zj1 zj1Var = kk1Var.G0;
                if (view.isEnabled() && !zj1Var.R && !kk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (kk1Var.B0 > currentTime) {
                        kk1Var.P0 = c41.b0(p7bVar).Q(2131624289, 36, pl.U2(qf6.a0(null, null, 2131752925, zt0.x0(kk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (kk1Var.N0 < ah7.s1(i3).n4.A2.f()) {
                        c41.b0(p7bVar).M(kk1Var.getContext().getResources().getDrawable(2131232779).mutate(), pl.P2(qf6.G((int) ah7.s1(i3).n4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qj1(kk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        rj1 rj1Var = new rj1(kk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = rj1Var;
                        zj1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new sj1(kk1Var, p7bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                cw1 cw1Var = (cw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (cw1Var.m1 != null && cw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                cw1 cw1Var2 = (cw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (cw1Var2.v5 != null && i3 < arrayList.size()) {
                    cw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((jz4) obj2).c(new he((rtc) obj, i3, (byte) 23));
                return;
            case 5:
                q52 q52Var = (q52) obj2;
                stb stbVar = (stb) obj;
                dy5 I = dy5.I(q52Var, stbVar, q52Var.O);
                I.b0 = true;
                I.b(2131232052, qf6.M0(2131742772, null), new fj7(q52Var, i3, stbVar, (byte) 15), false);
                I.b(2131231785, qf6.M0(2131742840, null), new f52(q52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -pl.M(48.0f));
                I.c0();
                return;
            case 6:
                mg3 mg3Var = (mg3) obj2;
                lfc lfcVar = (lfc) obj;
                if (mg3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mg3Var.getContext());
                    String M0 = qf6.M0(2131743358, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131743357, null);
                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                    qdVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = mg3Var.n2;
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
                mg3Var.X0();
                lfcVar.O(true);
                return;
            case 7:
                ((sl3) obj2).V3(i3, (dy5) obj);
                return;
            case 8:
                vl5 vl5Var = (vl5) obj2;
                vl5Var.n = i3;
                vl5Var.b.e(false, view.getLeft());
                vl5Var.c.e(false, view.getRight());
                ((ij7) obj).a(i3);
                vl5Var.invalidate();
                return;
            case 9:
                ((gn6) obj2).o0(i3, (dy5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                t79[] t79VarArr = (t79[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    t79 t79Var = t79VarArr[i4];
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
                    t79Var.c.a(z3, true);
                }
                return;
            case 11:
                o08 o08Var = (o08) obj2;
                o08Var.a(i3);
                o08Var.b.w().i(i3 - 1, true);
                o08Var.b.s((u11) obj);
                return;
            case 12:
                rc8 rc8Var = (rc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = rc8Var.C1;
                e eVar = rc8Var.o1;
                int i5 = rc8Var.v1;
                if (i3 >= i5 && i3 < rc8Var.w1) {
                    olVar = (ol) arrayList2.get(i3 - i5);
                } else {
                    int i6 = rc8Var.x1;
                    if (i3 >= i6 && i3 < rc8Var.y1) {
                        olVar = (ol) rc8Var.B1.get(i3 - i6);
                    } else {
                        olVar = null;
                    }
                }
                if (olVar != null) {
                    if (rc8Var.z1) {
                        int i7 = olVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + olVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                ve4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            l11.u(eVar.getParentActivity(), "mailto:" + olVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = olVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            l11.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{qf6.M0(2131751724, null)}, new wh(rc8Var, olVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    olVar.d = !olVar.d;
                    if (i3 >= rc8Var.v1 && i3 < rc8Var.w1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((ol) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        rc8Var.n1.setEnabled(z4);
                        rc8Var.y0();
                    }
                    ((pc8) viewGroup).setChecked(olVar.d);
                    return;
                }
                return;
            case 13:
                sla slaVar = (sla) obj2;
                e eVar2 = (e) obj;
                ei2 ei2Var = slaVar.G;
                ei2Var.a(!ei2Var.a.q, true);
                boolean z7 = ei2Var.a.q;
                c41 b0 = c41.b0(eVar2);
                if (z7) {
                    i = 2131624191;
                    i2 = 2131750207;
                } else {
                    i = 2131624190;
                    i2 = 2131750206;
                }
                b0.P(i, qf6.M0(i2, null)).j();
                slaVar.d.h = Boolean.valueOf(z7);
                if (slaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(slaVar.I, true);
                    slaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ah7.s1(i3).j1(slaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new rp7(slaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((qy9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                g34 g34Var = (g34) obj;
                y6a y6aVar = ((x5a) obj2).c;
                if (!g34Var.e && !ygc.h(y6aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new dq8(y6aVar.d1, y6aVar.getContext(), y6aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    v5a v5aVar = y6aVar.i0;
                    if (i9 < v5aVar.getChildCount()) {
                        if ((v5aVar.getChildAt(i9) instanceof c6a) && (S = RecyclerView.S((view2 = v5aVar.getChildAt(i9)))) >= 0 && y6aVar.z0.get(S) == i3) {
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
                    y6aVar.h(num.intValue(), view2);
                }
                p04.z0(null, g34Var.b, false, null, null);
                y6aVar.C0.add(Long.valueOf(g34Var.b.id));
                y6aVar.B(true, true, true);
                return;
            case 16:
                gna gnaVar = (gna) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                uoa uoaVar = gnaVar.f;
                e eVar3 = uoaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                gnaVar.E(false);
                gnaVar.s(i3);
                if (gnaVar.d.isEmpty()) {
                    uoaVar.S1(true);
                    uoaVar.z();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-uoaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new kca(gnaVar, chat, (byte) 11), null);
                return;
            case 17:
                ira iraVar = (ira) obj;
                bra braVar = ((hra) obj2).a;
                if (iraVar.t()) {
                    d6 d6Var = braVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        iraVar.U(null, null);
                        return;
                    }
                    return;
                } else if (iraVar.D0) {
                    braVar.setSearchItem(iraVar);
                    braVar.U(true, true);
                    return;
                } else {
                    d6 d6Var2 = braVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                l11.u((Context) obj2, "https://" + ah7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((q75) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                xec xecVar = (xec) obj2;
                xecVar.e.a(true, true);
                ah7.s1(i3).R1().f(false, (ArrayList) obj, new hr0(xecVar, i3, (byte) 5));
                return;
            case 21:
                ((bn9) obj).a(Integer.valueOf(i3));
                ((twc) obj2).setSelected(i3);
                return;
            case 22:
                ((q1d) obj2).a(i3, ((p1d) obj).h);
                return;
            case 23:
                b61 b61Var = (b61) obj2;
                ly0 ly0Var = (ly0) obj;
                if (!b61Var.R) {
                    sn2 sn2Var = b3d.d;
                    if (sn2Var != null && ((byte[]) sn2Var.f) != null) {
                        b61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new qc((byte) 0), new z75(b61Var, ly0Var, i10, view, sn2Var));
                        return;
                    }
                    ve4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                mka.l0 = i3;
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putInt("searchEngineType", mka.l0);
                edit.apply();
                ((qqb) ((View) obj2)).w(m1a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public ie(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ie(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
