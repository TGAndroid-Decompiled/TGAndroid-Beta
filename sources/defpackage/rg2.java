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
public final class rg2 implements xkc {
    public final byte a;
    public final Object b;

    public rg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        rhc rhcVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        rhc rhcVar2;
        byte b = this.a;
        String str = "";
        wl0 wl0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yg2 yg2Var = (yg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        yg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new p14(yg2Var.currentAccount, tL_chatThemeUniqueGift));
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
                am.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                ce ceVar = (ce) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    r45 r45Var = new r45();
                    ceVar.C0 = r45Var;
                    r45Var.b(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = am.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + am.m) + am.n) / bitmap2.getHeight());
                    ceVar.C0.b.set(matrix3);
                    ceVar.D0.set(matrix3);
                    r45 r45Var2 = ceVar.C0;
                    tm0 tm0Var = new tm0(r45Var2, r45Var2, r45Var2);
                    od odVar = ceVar.Y0;
                    xm0 xm0Var = new xm0(ceVar.P0);
                    xm0Var.e = new gd(ceVar);
                    xm0Var.b(0, 0);
                    xm0Var.d(0, 0);
                    xm0Var.c(0, 0);
                    ceVar.E0 = tm0Var.c(odVar, xm0Var, false);
                    ceVar.Y0.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((ae) obj2).run();
                return;
            case 4:
                o oVar = ((ox) obj2).L;
                if (((Integer) obj).intValue() - am.n > am.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((tn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                ca7 ca7Var = (ca7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = ca7Var.k.media;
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
                long j = ca7Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = ho0.b(ca7Var);
                    TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(-ca7Var.a1()));
                    if (M0 != null && ve2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l31 l31Var = new l31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        l31Var.g(2131623982, 30, 30, new String[0]);
                        l31Var.b.setText(jh6.M0(2131753358, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            l31Var.g(2131624029, 30, 30, new String[0]);
                            l31Var.b.setText(jh6.M0(2131753356, null));
                        } else {
                            l31Var.g(2131623982, 30, 30, new String[0]);
                            l31Var.b.setText(jh6.M0(2131753357, null));
                        }
                    }
                    l31Var.b.setSingleLine(false);
                    l31Var.b.setMaxLines(2);
                    c41 c41Var = new c41(Q.getResourceProvider(), Q.getParentActivity(), true);
                    c41Var.e(jh6.M0(2131748737, null));
                    c41Var.b = new ig7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    l31Var.setButton(c41Var);
                    e41.g(Q, l31Var, 2750).j();
                    return;
                }
                return;
            case 7:
                eq0 eq0Var = (eq0) obj2;
                ArrayList arrayList = eq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                whc whcVar = eq0Var.a;
                if (whcVar != null && (rhcVar = whcVar.h3) != null) {
                    rhcVar.O(true);
                    return;
                }
                return;
            case 8:
                ts0 ts0Var = (ts0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = ts0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    ts0Var.i(true);
                }
                am.g3(new d40(ts0Var, str2, (byte) 16), 120L);
                return;
            case 9:
                uw0 uw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                uw0Var.c(sb.toString());
                return;
            case 10:
                p51 p51Var = (p51) obj2;
                if (((Integer) obj).intValue() <= am.M(20.0f)) {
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
                ((pd1) obj2).Q(((Long) obj).longValue());
                return;
            case 14:
                am.f3(new i41((ci1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                return;
            case 15:
                am.f3(new i41((sk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                return;
            case 16:
                ((ox9) obj2).a((ho3) obj);
                return;
            case 17:
                ((gwc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((n72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                am.e0(((a92) obj2).L, new jn0((byte) 6));
                return;
            case 20:
                tp9 tp9Var = (tp9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = tp9Var.b;
                int i2 = tp9Var.a;
                cq9 cq9Var = tp9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = cq9Var.u3;
                    ArrayList arrayList4 = cq9Var.u3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        oo9 oo9Var = cq9Var.S3;
                        if (oo9Var != null) {
                            oo9Var.d();
                        }
                        qp9 qp9Var = cq9Var.w3;
                        if (qp9Var != null) {
                            qp9Var.e(false);
                        }
                        wl0 wl0Var2 = (wl0) arrayList4.get(i2);
                        wl0 wl0Var3 = (wl0) arrayList4.get(i);
                        if (!cq9.D3(wl0Var2.b)) {
                            editable = "";
                        } else {
                            editable = cq9Var.W4(wl0Var2);
                        }
                        Editable editable2 = str;
                        if (cq9.D3(wl0Var3.b)) {
                            editable2 = cq9Var.W4(wl0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(tp9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(tp9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        cq9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            xt9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new wl0(pageblockparagraph, wl0Var2.c, wl0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                wl0 wl0Var4 = (wl0) arrayList5.get(0);
                                if (cq9.D3(wl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) xt9.z(wl0Var4.b));
                                    xt9.b(wl0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    xt9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new wl0(pageblockparagraph2, wl0Var2.c, wl0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                wl0 wl0Var5 = (wl0) j10.g(1, arrayList5);
                                if (cq9.D3(wl0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(xt9.z(wl0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    xt9.b(wl0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    xt9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new wl0(pageblockparagraph3, wl0Var3.c, wl0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = cq9Var.t3;
                        if (richMessage2 == null) {
                            cq9Var.t3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                cq9Var.t3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            cq9Var.D4((wl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        cq9Var.A4();
                        cq9Var.h3.O(false);
                        oo9 oo9Var2 = cq9Var.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.h();
                        }
                        cq9Var.q3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            wl0Var = (wl0) j10.g(1, arrayList5);
                        }
                        cq9Var.post(new yi9(tp9Var, wl0Var, (byte) 16));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((m92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((nf2) obj2).e.T = (String) obj;
                return;
            case 23:
                zh2 zh2Var = ((vh2) obj2).d;
                zh2Var.A1 = ((Integer) obj).intValue();
                am.X3(zh2Var.r0, zh2Var.c);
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
                whc whcVar2 = ki2Var.c;
                if (whcVar2 != null && (rhcVar2 = whcVar2.h3) != null) {
                    rhcVar2.O(true);
                }
                ki2Var.b0(true);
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
                pp2 pp2Var = (pp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = pp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                pp2Var.n = arrayList8;
                whc whcVar3 = pp2Var.f;
                if (whcVar3 != null) {
                    whcVar3.h3.O(z3);
                    return;
                }
                return;
            case 27:
                ((gw2) obj2).d0((TL_account.TL_birthday) obj);
                return;
            default:
                ((v03) obj2).V0((Pair) obj);
                return;
        }
    }
}
