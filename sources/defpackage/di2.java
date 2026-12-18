package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class di2 implements yvc {
    public final byte a;
    public final Object b;

    public di2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        ksc kscVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        ksc kscVar2;
        byte b = this.a;
        String str2 = "";
        mm0 mm0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ki2 ki2Var = (ki2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        ki2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new a54(ki2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    return;
                }
                return;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.J;
                y7Var.d0 = false;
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
                int[] iArr2 = y7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                Object[] objArr = (Object[]) obj;
                ((ce) obj2).run();
                return;
            case 3:
                o oVar = ((rx) obj2).O;
                if (((Integer) obj).intValue() - cm.n > cm.M(20.0f)) {
                    z3 = true;
                }
                oVar.s0 = z3;
                return;
            case 4:
                HashMap hashMap = ((ko0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                ug7 ug7Var = (ug7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = ug7Var.k.media;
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
                long j = ug7Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = xo0.b(ug7Var);
                    TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-ug7Var.a1()));
                    if (M0 != null && dg2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d41 d41Var = new d41(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        d41Var.g(2131623982, 30, 30, new String[0]);
                        d41Var.b.setText(on6.M0(2131753358, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            d41Var.g(2131624029, 30, 30, new String[0]);
                            d41Var.b.setText(on6.M0(2131753356, null));
                        } else {
                            d41Var.g(2131623982, 30, 30, new String[0]);
                            d41Var.b.setText(on6.M0(2131753357, null));
                        }
                    }
                    d41Var.b.setSingleLine(false);
                    d41Var.b.setMaxLines(2);
                    u41 u41Var = new u41(Q.getResourceProvider(), Q.getParentActivity(), true);
                    u41Var.e(on6.M0(2131748692, null));
                    u41Var.b = new bn7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    d41Var.setButton(u41Var);
                    w41.g(Q, d41Var, 2750).j();
                    return;
                }
                return;
            case 6:
                uq0 uq0Var = (uq0) obj2;
                ArrayList arrayList = uq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                qsc qscVar = uq0Var.a;
                if (qscVar != null && (kscVar = qscVar.k3) != null) {
                    kscVar.O(true);
                    return;
                }
                return;
            case 7:
                ht0 ht0Var = (ht0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = ht0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    ht0Var.i(true);
                }
                cm.g3(new n40(ht0Var, str3, (byte) 17), 120L);
                return;
            case 8:
                ix0 ix0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                ix0Var.c(sb.toString());
                return;
            case 9:
                g61 g61Var = (g61) obj2;
                if (((Integer) obj).intValue() <= cm.M(20.0f)) {
                    z4 = false;
                }
                if (g61Var.J != z4) {
                    g61Var.J = z4;
                    if (!z4) {
                        g61Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((ud1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                od1 od1Var = ((yd1) obj2).f;
                od1Var.setText(charSequence);
                od1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((je1) obj2).v0(((Long) obj).longValue());
                return;
            case 13:
                cm.f3(new m21((zi1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 24));
                return;
            case 14:
                cm.f3(new bl1((rl1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 0));
                return;
            case 15:
                n07 n07Var = (n07) obj2;
                q8d q8dVar = (q8d) obj;
                float f = ChatActivityEnterView.j9;
                if (q8dVar != null) {
                    str = q8dVar.a;
                    iArr = q8dVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!n07Var.a) {
                    n07Var.a = true;
                    n07Var.b = str;
                    n07Var.c = iArr;
                    rh5 rh5Var = n07Var.d;
                    n07Var.d = null;
                    if (rh5Var != null) {
                        rh5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((v8d) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((nx9) obj2).a((jr3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((q82) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                cm.e0(((da2) obj2).O, new ao0((byte) 6));
                return;
            case 20:
                by9 by9Var = (by9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = by9Var.b;
                int i2 = by9Var.a;
                ky9 ky9Var = by9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = ky9Var.x3;
                    ArrayList arrayList4 = ky9Var.x3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        xw9 xw9Var = ky9Var.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                        }
                        xx9 xx9Var = ky9Var.z3;
                        if (xx9Var != null) {
                            xx9Var.e(false);
                        }
                        mm0 mm0Var2 = (mm0) arrayList4.get(i2);
                        mm0 mm0Var3 = (mm0) arrayList4.get(i);
                        if (!ky9.D3(mm0Var2.b)) {
                            editable = "";
                        } else {
                            editable = ky9Var.W4(mm0Var2);
                        }
                        Editable editable2 = str2;
                        if (ky9.D3(mm0Var3.b)) {
                            editable2 = ky9Var.W4(mm0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(by9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(by9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        ky9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            g2a.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new mm0(pageblockparagraph, mm0Var2.c, mm0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                mm0 mm0Var4 = (mm0) arrayList5.get(0);
                                if (ky9.D3(mm0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) g2a.z(mm0Var4.b));
                                    g2a.b(mm0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    g2a.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new mm0(pageblockparagraph2, mm0Var2.c, mm0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                mm0 mm0Var5 = (mm0) y40.g(1, arrayList5);
                                if (ky9.D3(mm0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(g2a.z(mm0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    g2a.b(mm0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    g2a.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new mm0(pageblockparagraph3, mm0Var3.c, mm0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = ky9Var.w3;
                        if (richMessage2 == null) {
                            ky9Var.w3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                ky9Var.w3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            ky9Var.D4((mm0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        ky9Var.A4();
                        ky9Var.k3.O(false);
                        xw9 xw9Var2 = ky9Var.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                        }
                        ky9Var.t3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            mm0Var = (mm0) y40.g(1, arrayList5);
                        }
                        ky9Var.post(new ay9(by9Var, mm0Var, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((pa2) obj2).a.N.X1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((zg2) obj2).e.W = (String) obj;
                return;
            case 23:
                mj2 mj2Var = ((ij2) obj2).d;
                mj2Var.D1 = ((Integer) obj).intValue();
                cm.X3(mj2Var.u0, mj2Var.c);
                return;
            case 24:
                zj2 zj2Var = (zj2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                zj2Var.K = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = zj2Var.K.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                zj2Var.L = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = zj2Var.getMessagesController().X1(Long.valueOf(zj2Var.L.bot_id));
                }
                zj2Var.Q = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = zj2Var.L;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                zj2Var.N = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = zj2Var.L;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                zj2Var.M = z2;
                u61 u61Var = zj2Var.w;
                if (u61Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    u61Var.i(tL_businessBotRecipients);
                }
                qsc qscVar2 = zj2Var.c;
                if (qscVar2 != null && (kscVar2 = qscVar2.k3) != null) {
                    kscVar2.O(true);
                }
                zj2Var.h0(true);
                zj2Var.X = true;
                return;
            case 25:
                zo2 zo2Var = (zo2) obj2;
                zo2Var.n0.n.P = ((Float) obj).floatValue();
                yo2 yo2Var = zo2Var.n0;
                xo2 xo2Var = yo2Var.d;
                if (xo2Var != null) {
                    xo2Var.setVolume(yo2Var.n.P);
                    return;
                }
                return;
            case 26:
                gr2 gr2Var = (gr2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = gr2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                gr2Var.n = arrayList8;
                qsc qscVar3 = gr2Var.f;
                if (qscVar3 != null) {
                    qscVar3.k3.O(z3);
                    return;
                }
                return;
            case 27:
                ((yx2) obj2).j0((TL_account.TL_birthday) obj);
                return;
            case 28:
                ((n23) obj2).V0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((yk3) obj2).j0(true);
                return;
        }
    }
}
