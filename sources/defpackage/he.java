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
public final class he implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public he(int i, View view, AtomicReference atomicReference) {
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
        nl nlVar;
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
                ((ee) obj).run();
                return;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                p7b p7bVar = (p7b) obj;
                yj1 yj1Var = jk1Var.G0;
                if (view.isEnabled() && !yj1Var.R && !jk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jk1Var.B0 > currentTime) {
                        jk1Var.P0 = b41.b0(p7bVar).Q(2131624289, 36, ol.T2(pf6.a0(null, null, 2131752925, yt0.x0(jk1Var.B0 - currentTime)))).j();
                        return;
                    } else if (jk1Var.N0 < zg7.s1(i3).l4.z2.f()) {
                        b41.b0(p7bVar).M(jk1Var.getContext().getResources().getDrawable(2131232779).mutate(), ol.O2(pf6.G((int) zg7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new pj1(jk1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = qj1Var;
                        yj1Var.setLoading(true);
                        twoStepVerificationActivity.x0(new rj1(jk1Var, p7bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                bw1 bw1Var = (bw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (bw1Var.m1 != null && bw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                bw1 bw1Var2 = (bw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (bw1Var2.v5 != null && i3 < arrayList.size()) {
                    bw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((iz4) obj2).c(new ge((rtc) obj, i3, (byte) 23));
                return;
            case 5:
                p52 p52Var = (p52) obj2;
                stb stbVar = (stb) obj;
                cy5 I = cy5.I(p52Var, stbVar, p52Var.O);
                I.b0 = true;
                I.b(2131232052, pf6.M0(2131742774, null), new fj7(p52Var, i3, stbVar, (byte) 15), false);
                I.b(2131231785, pf6.M0(2131742842, null), new e52(p52Var, (byte) 1), false);
                I.s = (short) 0;
                I.d0(0.0f, -ol.M(48.0f));
                I.c0();
                return;
            case 6:
                lg3 lg3Var = (lg3) obj2;
                lfc lfcVar = (lfc) obj;
                if (lg3Var.T0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg3Var.getContext());
                    String M0 = pf6.M0(2131743360, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131743359, null);
                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                    pdVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = lg3Var.n2;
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
                lg3Var.X0();
                lfcVar.O(true);
                return;
            case 7:
                ((rl3) obj2).V3(i3, (cy5) obj);
                return;
            case 8:
                ul5 ul5Var = (ul5) obj2;
                ul5Var.n = i3;
                ul5Var.b.e(false, view.getLeft());
                ul5Var.c.e(false, view.getRight());
                ((ij7) obj).a(i3);
                ul5Var.invalidate();
                return;
            case 9:
                ((fn6) obj2).o0(i3, (cy5) obj);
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
                o08Var.b.s((t11) obj);
                return;
            case 12:
                rc8 rc8Var = (rc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = rc8Var.C1;
                e eVar = rc8Var.o1;
                int i5 = rc8Var.v1;
                if (i3 >= i5 && i3 < rc8Var.w1) {
                    nlVar = (nl) arrayList2.get(i3 - i5);
                } else {
                    int i6 = rc8Var.x1;
                    if (i3 >= i6 && i3 < rc8Var.y1) {
                        nlVar = (nl) rc8Var.B1.get(i3 - i6);
                    } else {
                        nlVar = null;
                    }
                }
                if (nlVar != null) {
                    if (rc8Var.z1) {
                        int i7 = nlVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + nlVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                ve4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            k11.u(eVar.getParentActivity(), "mailto:" + nlVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = nlVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            k11.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{pf6.M0(2131751724, null)}, new vh(rc8Var, nlVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    nlVar.d = !nlVar.d;
                    if (i3 >= rc8Var.v1 && i3 < rc8Var.w1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((nl) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        rc8Var.n1.setEnabled(z4);
                        rc8Var.y0();
                    }
                    ((pc8) viewGroup).setChecked(nlVar.d);
                    return;
                }
                return;
            case 13:
                rla rlaVar = (rla) obj2;
                e eVar2 = (e) obj;
                di2 di2Var = rlaVar.G;
                di2Var.a(!di2Var.a.q, true);
                boolean z7 = di2Var.a.q;
                b41 b0 = b41.b0(eVar2);
                if (z7) {
                    i = 2131624191;
                    i2 = 2131750207;
                } else {
                    i = 2131624190;
                    i2 = 2131750206;
                }
                b0.P(i, pf6.M0(i2, null)).j();
                rlaVar.d.h = Boolean.valueOf(z7);
                if (rlaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(rlaVar.I, true);
                    rlaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = zg7.s1(i3).j1(rlaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new rp7(rlaVar, eVar2, (byte) 16));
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
                f34 f34Var = (f34) obj;
                y6a y6aVar = ((x5a) obj2).c;
                if (!f34Var.e && !ygc.h(y6aVar.W).p()) {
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
                o04.z0(null, f34Var.b, false, null, null);
                y6aVar.C0.add(Long.valueOf(f34Var.b.id));
                y6aVar.B(true, true, true);
                return;
            case 16:
                fna fnaVar = (fna) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                uoa uoaVar = fnaVar.f;
                e eVar3 = uoaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                fnaVar.E(false);
                fnaVar.s(i3);
                if (fnaVar.d.isEmpty()) {
                    uoaVar.N1(true);
                    uoaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-uoaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new kca(fnaVar, chat, (byte) 11), null);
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
                    braVar.V(true, true);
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
                k11.u((Context) obj2, "https://" + zg7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 19:
                ((p75) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 20:
                xec xecVar = (xec) obj2;
                xecVar.e.a(true, true);
                zg7.s1(i3).R1().f(false, (ArrayList) obj, new gr0(xecVar, i3, (byte) 5));
                return;
            case 21:
                ((bn9) obj).a(Integer.valueOf(i3));
                ((twc) obj2).setSelected(i3);
                return;
            case 22:
                ((q1d) obj2).a(i3, ((p1d) obj).h);
                return;
            case 23:
                a61 a61Var = (a61) obj2;
                ky0 ky0Var = (ky0) obj;
                if (!a61Var.R) {
                    rn2 rn2Var = b3d.d;
                    if (rn2Var != null && ((byte[]) rn2Var.f) != null) {
                        a61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new pc((byte) 0), new y75(a61Var, ky0Var, i10, view, rn2Var));
                        return;
                    }
                    ve4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                mka.l0 = i3;
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putInt("searchEngineType", mka.l0);
                edit.apply();
                ((qqb) ((View) obj2)).w(m1a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public he(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public he(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
