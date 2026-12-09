package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class sg2 implements glc {
    public final byte a;
    public final Object b;

    public sg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        bic bicVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        bic bicVar2;
        byte b = this.a;
        String str = "";
        vl0 vl0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zg2 zg2Var = (zg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        zg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new r14(zg2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    return;
                }
                return;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.G;
                y7Var.a0 = false;
                y7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                y7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = y7Var.n;
                if (matrix == null) {
                    y7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                y7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = y7Var.n;
                int[] iArr = y7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                de deVar = (de) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    r45 r45Var = new r45();
                    deVar.C0 = r45Var;
                    r45Var.b(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = bm.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + bm.m) + bm.n) / bitmap2.getHeight());
                    deVar.C0.b.set(matrix3);
                    deVar.D0.set(matrix3);
                    r45 r45Var2 = deVar.C0;
                    sm0 sm0Var = new sm0(r45Var2, r45Var2, r45Var2);
                    pd pdVar = deVar.Y0;
                    wm0 wm0Var = new wm0(deVar.P0);
                    wm0Var.e = new hd(deVar);
                    wm0Var.b(0, 0);
                    wm0Var.d(0, 0);
                    wm0Var.c(0, 0);
                    deVar.E0 = sm0Var.c(pdVar, wm0Var, false);
                    deVar.Y0.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((be) obj2).run();
                return;
            case 4:
                o oVar = ((px) obj2).L;
                if (((Integer) obj).intValue() - bm.n > bm.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((sn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                pa7 pa7Var = (pa7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = pa7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
                    TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia;
                    tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                    tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                    tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                    tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                    tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                    tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                    if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                        tL_messageMediaGiveaway.flags |= 32;
                        tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                    }
                } else {
                    tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia;
                }
                TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
                long j = pa7Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = go0.b(pa7Var);
                    TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-pa7Var.a1()));
                    if (M0 != null && we2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l31 l31Var = new l31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        l31Var.g(2131623982, 30, 30, new String[0]);
                        l31Var.b.setText(kh6.M0(2131753357, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            l31Var.g(2131624029, 30, 30, new String[0]);
                            l31Var.b.setText(kh6.M0(2131753355, null));
                        } else {
                            l31Var.g(2131623982, 30, 30, new String[0]);
                            l31Var.b.setText(kh6.M0(2131753356, null));
                        }
                    }
                    l31Var.b.setSingleLine(false);
                    l31Var.b.setMaxLines(2);
                    c41 c41Var = new c41(Q.getResourceProvider(), Q.getParentActivity(), true);
                    c41Var.e(kh6.M0(2131748745, null));
                    c41Var.b = new vg7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    l31Var.setButton(c41Var);
                    e41.g(Q, l31Var, 2750).j();
                    return;
                }
                return;
            case 7:
                dq0 dq0Var = (dq0) obj2;
                ArrayList arrayList = dq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                gic gicVar = dq0Var.a;
                if (gicVar != null && (bicVar = gicVar.h3) != null) {
                    bicVar.O(true);
                    return;
                }
                return;
            case 8:
                ss0 ss0Var = (ss0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = ss0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    ss0Var.i(true);
                }
                bm.g3(new f40(ss0Var, str2, (byte) 16), 120L);
                return;
            case 9:
                vw0 vw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                vw0Var.c(sb.toString());
                return;
            case 10:
                p51 p51Var = (p51) obj2;
                if (((Integer) obj).intValue() <= bm.M(20.0f)) {
                    z4 = false;
                }
                if (p51Var.G != z4) {
                    p51Var.G = z4;
                    if (!z4) {
                        p51Var.a.C0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((ad1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                uc1 uc1Var = ((ed1) obj2).f;
                uc1Var.setText(charSequence);
                uc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((pd1) obj2).T(((Long) obj).longValue());
                return;
            case 14:
                bm.f3(new i41((ei1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                return;
            case 15:
                bm.f3(new i41((vk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                return;
            case 16:
                ((xx9) obj2).a((io3) obj);
                return;
            case 17:
                ((pwc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((q72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                bm.e0(((c92) obj2).L, new jn0((byte) 6));
                return;
            case 20:
                aq9 aq9Var = (aq9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = aq9Var.b;
                int i2 = aq9Var.a;
                jq9 jq9Var = aq9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = jq9Var.u3;
                    ArrayList arrayList4 = jq9Var.u3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        wo9 wo9Var = jq9Var.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
                        }
                        xp9 xp9Var = jq9Var.w3;
                        if (xp9Var != null) {
                            xp9Var.e(false);
                        }
                        vl0 vl0Var2 = (vl0) arrayList4.get(i2);
                        vl0 vl0Var3 = (vl0) arrayList4.get(i);
                        if (!jq9.D3(vl0Var2.b)) {
                            editable = "";
                        } else {
                            editable = jq9Var.W4(vl0Var2);
                        }
                        Editable editable2 = str;
                        if (jq9.D3(vl0Var3.b)) {
                            editable2 = jq9Var.W4(vl0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(aq9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(aq9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        jq9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            fu9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new vl0(pageblockparagraph, vl0Var2.c, vl0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                vl0 vl0Var4 = (vl0) arrayList5.get(0);
                                if (jq9.D3(vl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) fu9.z(vl0Var4.b));
                                    fu9.b(vl0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    fu9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new vl0(pageblockparagraph2, vl0Var2.c, vl0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                vl0 vl0Var5 = (vl0) k10.g(1, arrayList5);
                                if (jq9.D3(vl0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(fu9.z(vl0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    fu9.b(vl0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    fu9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new vl0(pageblockparagraph3, vl0Var3.c, vl0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = jq9Var.t3;
                        if (richMessage2 == null) {
                            jq9Var.t3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                jq9Var.t3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            jq9Var.D4((vl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        jq9Var.A4();
                        jq9Var.h3.O(false);
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                        }
                        jq9Var.q3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            vl0Var = (vl0) k10.g(1, arrayList5);
                        }
                        jq9Var.post(new hj9(aq9Var, vl0Var, (byte) 16));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((o92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((of2) obj2).e.T = (String) obj;
                return;
            case 23:
                ai2 ai2Var = ((wh2) obj2).d;
                ai2Var.A1 = ((Integer) obj).intValue();
                bm.X3(ai2Var.r0, ai2Var.c);
                return;
            case 24:
                ki2 ki2Var = (ki2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                ki2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = ki2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                ki2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = ki2Var.getMessagesController().X1(Long.valueOf(ki2Var.I.bot_id));
                }
                ki2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = ki2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                ki2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = ki2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                ki2Var.J = z2;
                d61 d61Var = ki2Var.w;
                if (d61Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    d61Var.i(tL_businessBotRecipients);
                }
                gic gicVar2 = ki2Var.c;
                if (gicVar2 != null && (bicVar2 = gicVar2.h3) != null) {
                    bicVar2.O(true);
                }
                ki2Var.a0(true);
                ki2Var.U = true;
                return;
            case 25:
                kn2 kn2Var = (kn2) obj2;
                kn2Var.k0.n.P = ((Float) obj).floatValue();
                jn2 jn2Var = kn2Var.k0;
                in2 in2Var = jn2Var.d;
                if (in2Var != null) {
                    in2Var.setVolume(jn2Var.n.P);
                    return;
                }
                return;
            case 26:
                qp2 qp2Var = (qp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = qp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                qp2Var.n = arrayList8;
                gic gicVar3 = qp2Var.f;
                if (gicVar3 != null) {
                    gicVar3.h3.O(z3);
                    return;
                }
                return;
            case 27:
                ((iw2) obj2).c0((TL_account.TL_birthday) obj);
                return;
            default:
                ((y03) obj2).V0((Pair) obj);
                return;
        }
    }
}
