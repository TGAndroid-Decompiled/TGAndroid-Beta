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
public final class oe implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public oe(int i, View view, AtomicReference atomicReference) {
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
        tl tlVar;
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
                ((ww7) obj2).setValue(i3);
                ((le) obj).run();
                return;
            case 1:
                pk1 pk1Var = (pk1) obj2;
                l9b l9bVar = (l9b) obj;
                ek1 ek1Var = pk1Var.G0;
                if (view.isEnabled() && !ek1Var.R && !pk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (pk1Var.B0 > currentTime) {
                        pk1Var.P0 = h41.b0(l9bVar).Q(2131624290, 36, ul.U2(fg6.a0(null, null, 2131752926, eu0.x0(pk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (pk1Var.N0 < qh7.s1(i3).n4.B2.f()) {
                        h41.b0(l9bVar).M(pk1Var.getContext().getResources().getDrawable(2131232783).mutate(), ul.P2(fg6.G((int) qh7.s1(i3).n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vj1(pk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        wj1 wj1Var = new wj1(pk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = wj1Var;
                        ek1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new xj1(pk1Var, l9bVar, twoStepVerificationActivity, (byte) 2));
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
                    gw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((xz4) obj2).c(new ne((nvc) obj, i3, (byte) 23));
                return;
            case 5:
                u52 u52Var = (u52) obj2;
                nvb nvbVar = (nvb) obj;
                sy5 I = sy5.I(u52Var, nvbVar, u52Var.O);
                I.h0 = true;
                I.b(2131232052, fg6.M0(2131742730, null), new wj7(u52Var, i3, nvbVar, (byte) 15), false);
                I.b(2131231785, fg6.M0(2131742798, null), new j52(u52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -ul.M(48.0f));
                I.c0();
                return;
            case 6:
                rg3 rg3Var = (rg3) obj2;
                hhc hhcVar = (hhc) obj;
                if (rg3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg3Var.getContext());
                    String M0 = fg6.M0(2131743316, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131743315, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    wdVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = rg3Var.n2;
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
                rg3Var.X0();
                hhcVar.O(true);
                return;
            case 7:
                ((xl3) obj2).V3(i3, (sy5) obj);
                return;
            case 8:
                im5 im5Var = (im5) obj2;
                im5Var.n = i3;
                im5Var.b.e(false, view.getLeft());
                im5Var.c.e(false, view.getRight());
                ((zj7) obj).a(i3);
                im5Var.invalidate();
                return;
            case 9:
                ((wn6) obj2).o0(i3, (sy5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                l99[] l99VarArr = (l99[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    l99 l99Var = l99VarArr[i4];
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
                    l99Var.c.a(z3, true);
                }
                return;
            case 11:
                c28 c28Var = (c28) obj2;
                c28Var.a(i3);
                c28Var.b.w().i(i3 - 1, true);
                c28Var.b.s((z11) obj);
                return;
            case 12:
                ge8 ge8Var = (ge8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = ge8Var.C1;
                e eVar = ge8Var.o1;
                int i5 = ge8Var.v1;
                if (i3 >= i5 && i3 < ge8Var.w1) {
                    tlVar = (tl) arrayList2.get(i3 - i5);
                } else {
                    int i6 = ge8Var.x1;
                    if (i3 >= i6 && i3 < ge8Var.y1) {
                        tlVar = (tl) ge8Var.B1.get(i3 - i6);
                    } else {
                        tlVar = null;
                    }
                }
                if (tlVar != null) {
                    if (ge8Var.z1) {
                        int i7 = tlVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + tlVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                if4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            q11.u(eVar.getParentActivity(), "mailto:" + tlVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = tlVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            q11.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{fg6.M0(2131751725, null)}, new ci(ge8Var, tlVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    tlVar.d = !tlVar.d;
                    if (i3 >= ge8Var.v1 && i3 < ge8Var.w1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((tl) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        ge8Var.n1.setEnabled(z4);
                        ge8Var.y0();
                    }
                    ((ee8) viewGroup).setChecked(tlVar.d);
                    return;
                }
                return;
            case 13:
                mna mnaVar = (mna) obj2;
                e eVar2 = (e) obj;
                ii2 ii2Var = mnaVar.H;
                ii2Var.a(!ii2Var.a.q, true);
                boolean z7 = ii2Var.a.q;
                h41 b0 = h41.b0(eVar2);
                if (z7) {
                    i = 2131624192;
                    i2 = 2131750208;
                } else {
                    i = 2131624191;
                    i2 = 2131750207;
                }
                b0.P(i, fg6.M0(i2, null)).j();
                mnaVar.d.h = Boolean.valueOf(z7);
                if (mnaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(mnaVar.J, true);
                    mnaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = qh7.s1(i3).j1(mnaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new iq7(mnaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((i0a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                k34 k34Var = (k34) obj;
                r8a r8aVar = ((q7a) obj2).c;
                if (!k34Var.e && !uic.h(r8aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new tr8(r8aVar.d1, r8aVar.getContext(), r8aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    o7a o7aVar = r8aVar.i0;
                    if (i9 < o7aVar.getChildCount()) {
                        if ((o7aVar.getChildAt(i9) instanceof v7a) && (S = RecyclerView.S((view2 = o7aVar.getChildAt(i9)))) >= 0 && r8aVar.z0.get(S) == i3) {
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
                    r8aVar.h(num.intValue(), view2);
                }
                t04.z0(null, k34Var.b, false, null, null);
                r8aVar.C0.add(Long.valueOf(k34Var.b.id));
                r8aVar.B(true, true, true);
                return;
            case 16:
                apa apaVar = (apa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                oqa oqaVar = apaVar.f;
                e eVar3 = oqaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                apaVar.E(false);
                apaVar.r(i3);
                if (apaVar.d.isEmpty()) {
                    oqaVar.S1(true);
                    oqaVar.z();
                }
                eVar3.getNotificationCenter().k(205, Long.valueOf(-oqaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new b4a(apaVar, chat, (byte) 21), null);
                return;
            case 17:
                hta htaVar = (hta) obj;
                ata ataVar = ((gta) obj2).a;
                if (htaVar.t()) {
                    d6 d6Var = ataVar.k0;
                    if (d6Var == null || d6Var.a()) {
                        htaVar.U(null, null);
                        return;
                    }
                    return;
                } else if (htaVar.D0) {
                    ataVar.setSearchItem(htaVar);
                    ataVar.V(true, true);
                    return;
                } else {
                    d6 d6Var2 = ataVar.k0;
                    if (d6Var2 != null) {
                        d6Var2.b(i3);
                        return;
                    }
                    return;
                }
            case 18:
                q11.u((Context) obj2, "https://" + qh7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((e85) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                tgc tgcVar = (tgc) obj2;
                tgcVar.e.a(true, true);
                qh7.s1(i3).R1().f(false, (ArrayList) obj, new mr0(tgcVar, i3, (byte) 5));
                return;
            case 21:
                ((ax9) obj).a(Integer.valueOf(i3));
                ((ryc) obj2).setSelected(i3);
                return;
            case 22:
                ((n3d) obj2).a(i3, ((m3d) obj).h);
                return;
            case 23:
                g61 g61Var = (g61) obj2;
                qy0 qy0Var = (qy0) obj;
                if (!g61Var.R) {
                    vn2 vn2Var = x4d.d;
                    if (vn2Var != null && ((byte[]) vn2Var.f) != null) {
                        g61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new sc((byte) 0), new n85(g61Var, qy0Var, i10, view, vn2Var));
                        return;
                    }
                    if4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                fma.l0 = i3;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putInt("searchEngineType", fma.l0);
                edit.apply();
                ((ksb) ((View) obj2)).w(d3a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public oe(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public oe(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
