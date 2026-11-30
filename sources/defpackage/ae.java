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
public final class ae implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ae(int i, View view, AtomicReference atomicReference) {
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
        gl glVar;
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
                ((kt7) obj2).setValue(i3);
                ((xd) obj).run();
                return;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                q5b q5bVar = (q5b) obj;
                zi1 zi1Var = kj1Var.G0;
                if (view.isEnabled() && !zi1Var.R && !kj1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (kj1Var.B0 > currentTime) {
                        kj1Var.P0 = e31.b0(q5bVar).Q(2131624289, 36, hl.T2(xd6.a0(null, null, 2131752925, at0.w0(kj1Var.B0 - currentTime)))).j();
                        return;
                    } else if (kj1Var.N0 < ef7.s1(i3).l4.z2.f()) {
                        e31.b0(q5bVar).M(kj1Var.getContext().getResources().getDrawable(2131232778).mutate(), hl.O2(xd6.G((int) ef7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qi1(kj1Var, i3, (byte) 1), null)).j();
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 2);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = ri1Var;
                        zi1Var.setLoading(true);
                        twoStepVerificationActivity.w0(new si1(kj1Var, q5bVar, twoStepVerificationActivity, (byte) 2));
                        return;
                    }
                }
                return;
            case 2:
                cv1 cv1Var = (cv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (cv1Var.m1 != null && cv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    return;
                }
                return;
            case 3:
                cv1 cv1Var2 = (cv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (cv1Var2.v5 != null && i3 < arrayList.size()) {
                    cv1Var2.Sa(((Integer) arrayList.get(i3)).intValue());
                    return;
                }
                return;
            case 4:
                ((rx4) obj2).c(new zd((rrc) obj, i3, (byte) 23));
                return;
            case 5:
                m42 m42Var = (m42) obj2;
                trb trbVar = (trb) obj;
                jw5 I = jw5.I(m42Var, trbVar, m42Var.y);
                I.b0 = true;
                I.b(2131232052, xd6.M0(2131742780, null), new lh7(m42Var, i3, trbVar, (byte) 15), false);
                I.b(2131231785, xd6.M0(2131742848, null), new f42(m42Var, (byte) 0), false);
                I.s = (short) 0;
                I.d0(0.0f, -hl.M(48.0f));
                I.c0();
                return;
            case 6:
                ye3 ye3Var = (ye3) obj2;
                jdc jdcVar = (jdc) obj;
                if (ye3Var.Z0()) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ye3Var.getContext());
                    String M0 = xd6.M0(2131743366, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131743365, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                    idVar.show();
                    return;
                }
                if (i3 <= 0) {
                    z4 = true;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ye3Var.r2;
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
                ye3Var.d1();
                jdcVar.O(true);
                return;
            case 7:
                ((gk3) obj2).U3(i3, (jw5) obj);
                return;
            case 8:
                ck5 ck5Var = (ck5) obj2;
                ck5Var.n = i3;
                ck5Var.b.e(false, view.getLeft());
                ck5Var.c.e(false, view.getRight());
                ((oh7) obj).a(i3);
                ck5Var.invalidate();
                return;
            case 9:
                ((ol6) obj2).n0(i3, (jw5) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                x59[] x59VarArr = (x59[]) obj;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                for (int i4 = 0; i4 < 2; i4++) {
                    x59 x59Var = x59VarArr[i4];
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
                    x59Var.c.a(z3, true);
                }
                return;
            case 11:
                ty7 ty7Var = (ty7) obj2;
                ty7Var.a(i3);
                ty7Var.b.w().i(i3 - 1, true);
                ty7Var.b.s((w01) obj);
                return;
            case 12:
                wa8 wa8Var = (wa8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = wa8Var.G1;
                e eVar = wa8Var.s1;
                int i5 = wa8Var.z1;
                if (i3 >= i5 && i3 < wa8Var.A1) {
                    glVar = (gl) arrayList2.get(i3 - i5);
                } else {
                    int i6 = wa8Var.B1;
                    if (i3 >= i6 && i3 < wa8Var.C1) {
                        glVar = (gl) wa8Var.F1.get(i3 - i6);
                    } else {
                        glVar = null;
                    }
                }
                if (glVar != null) {
                    if (wa8Var.D1) {
                        int i7 = glVar.c;
                        if (i7 == 0) {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + glVar.c(false)));
                                intent.addFlags(268435456);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                return;
                            } catch (Exception e) {
                                ed4.g(e, true);
                                return;
                            }
                        } else if (i7 == 1) {
                            n01.u(eVar.getParentActivity(), "mailto:" + glVar.c(false));
                            return;
                        } else if (i7 == 3) {
                            String c = glVar.c(false);
                            if (!c.startsWith("http")) {
                                c = "http://".concat(c);
                            }
                            n01.u(eVar.getParentActivity(), c);
                            return;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                            alertDialog$Builder2.e(new CharSequence[]{xd6.M0(2131751724, null)}, new oh(wa8Var, glVar, (byte) 8));
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    glVar.d = !glVar.d;
                    if (i3 >= wa8Var.z1 && i3 < wa8Var.A1) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                if (((gl) arrayList2.get(i8)).d) {
                                    z4 = true;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        wa8Var.r1.setEnabled(z4);
                        wa8Var.E0();
                    }
                    ((ua8) viewGroup).setChecked(glVar.d);
                    return;
                }
                return;
            case 13:
                wja wjaVar = (wja) obj2;
                e eVar2 = (e) obj;
                yg2 yg2Var = wjaVar.G;
                yg2Var.a(!yg2Var.a.q, true);
                boolean z7 = yg2Var.a.q;
                e31 b0 = e31.b0(eVar2);
                if (z7) {
                    i = 2131624191;
                    i2 = 2131750207;
                } else {
                    i = 2131624190;
                    i2 = 2131750206;
                }
                b0.P(i, xd6.M0(i2, null)).j();
                wjaVar.d.h = Boolean.valueOf(z7);
                if (wjaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(wjaVar.I, true);
                    wjaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ef7.s1(i3).j1(wjaVar.c);
                togglechatstargiftnotifications.enabled = z7;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new bo7(wjaVar, eVar2, (byte) 16));
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xw9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt("type", saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            case 15:
                o14 o14Var = (o14) obj;
                f5a f5aVar = ((e4a) obj2).c;
                if (!o14Var.e && !wec.h(f5aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new io8(f5aVar.d1, f5aVar.getContext(), f5aVar.W, 11, false));
                        return;
                    }
                    return;
                }
                int i9 = 0;
                while (true) {
                    c4a c4aVar = f5aVar.i0;
                    if (i9 < c4aVar.getChildCount()) {
                        if ((c4aVar.getChildAt(i9) instanceof j4a) && (S = RecyclerView.S((view2 = c4aVar.getChildAt(i9)))) >= 0 && f5aVar.z0.get(S) == i3) {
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
                    f5aVar.h(num.intValue(), view2);
                }
                xy3.F0(null, o14Var.b, false, null, null);
                f5aVar.C0.add(Long.valueOf(o14Var.b.id));
                f5aVar.B(true, true, true);
                return;
            case 16:
                kla klaVar = (kla) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                yma ymaVar = klaVar.f;
                e eVar3 = ymaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                klaVar.E(false);
                klaVar.s(i3);
                if (klaVar.d.isEmpty()) {
                    ymaVar.N1(true);
                    ymaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-ymaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new yaa(klaVar, chat, (byte) 10), null);
                return;
            case 17:
                n01.u((Context) obj2, "https://" + ef7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                return;
            case 18:
                ((x55) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 19:
                vcc vccVar = (vcc) obj2;
                vccVar.e.a(true, true);
                ef7.s1(i3).R1().f(false, (ArrayList) obj, new jq0(vccVar, i3, (byte) 5));
                return;
            case 20:
                ((hl9) obj).a(Integer.valueOf(i3));
                ((uuc) obj2).setSelected(i3);
                return;
            case 21:
                ((rzc) obj2).a(i3, ((qzc) obj).h);
                return;
            case 22:
                d51 d51Var = (d51) obj2;
                nx0 nx0Var = (nx0) obj;
                if (!d51Var.R) {
                    km2 km2Var = y0d.d;
                    if (km2Var != null && ((byte[]) km2Var.f) != null) {
                        d51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new ic((byte) 0), new g65(d51Var, nx0Var, i10, view, km2Var));
                        return;
                    }
                    ed4.b("wear-auth: login pressed with no session/key");
                    return;
                }
                return;
            default:
                qia.m0 = i3;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putInt("searchEngineType", qia.m0);
                edit.apply();
                ((pob) ((View) obj2)).w(sz9.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                return;
        }
    }

    public ae(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ae(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
