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
public final class hj2 implements kyc {
    public final byte a;
    public final Object b;

    public hj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        suc sucVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User a2;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        suc sucVar2;
        byte b = this.a;
        String str2 = "";
        nn0 nn0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                oj2 oj2Var = (oj2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        oj2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new h64(oj2Var.currentAccount, tL_chatThemeUniqueGift));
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
                cn.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                Object[] objArr = (Object[]) obj;
                ((cf) obj2).run();
                return;
            case 3:
                o oVar = ((sy) obj2).O;
                if (((Integer) obj).intValue() - cn.n > cn.M(20.0f)) {
                    z3 = true;
                }
                oVar.s0 = z3;
                return;
            case 4:
                HashMap hashMap = ((kp0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                fi7 fi7Var = (fi7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = fi7Var.k.media;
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
                long j = fi7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b2 = xp0.b(fi7Var);
                    TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-fi7Var.d1()));
                    if (N0 != null && hh2.V(N0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d51 d51Var = new d51(R.getParentActivity(), R.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        d51Var.g(2131623982, 30, 30, new String[0]);
                        d51Var.b.setText(xo6.M0(2131753326, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            d51Var.g(2131624029, 30, 30, new String[0]);
                            d51Var.b.setText(xo6.M0(2131753324, null));
                        } else {
                            d51Var.g(2131623982, 30, 30, new String[0]);
                            d51Var.b.setText(xo6.M0(2131753325, null));
                        }
                    }
                    d51Var.b.setSingleLine(false);
                    d51Var.b.setMaxLines(2);
                    u51 u51Var = new u51(R.getResourceProvider(), R.getParentActivity(), true);
                    u51Var.e(xo6.M0(2131748646, null));
                    u51Var.b = new oo7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, R);
                    d51Var.setButton(u51Var);
                    w51.g(R, d51Var, 2750).j();
                    return;
                }
                return;
            case 6:
                ur0 ur0Var = (ur0) obj2;
                ArrayList arrayList = ur0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                yuc yucVar = ur0Var.a;
                if (yucVar != null && (sucVar = yucVar.j3) != null) {
                    sucVar.O(true);
                    return;
                }
                return;
            case 7:
                hu0 hu0Var = (hu0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = hu0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    hu0Var.i(true);
                }
                cn.h3(new a30(hu0Var, str3, (byte) 18), 120L);
                return;
            case 8:
                hy0 hy0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                hy0Var.c(sb.toString());
                return;
            case 9:
                g71 g71Var = (g71) obj2;
                if (((Integer) obj).intValue() <= cn.M(20.0f)) {
                    z4 = false;
                }
                if (g71Var.J != z4) {
                    g71Var.J = z4;
                    if (!z4) {
                        g71Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((te1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                ne1 ne1Var = ((xe1) obj2).f;
                ne1Var.setText(charSequence);
                ne1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((jf1) obj2).y0(((Long) obj).longValue());
                return;
            case 13:
                cn.g3(new h31((xj1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 25));
                return;
            case 14:
                cn.g3(new dl1((pm1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 1));
                return;
            case 15:
                y17 y17Var = (y17) obj2;
                cbd cbdVar = (cbd) obj;
                float f = ChatActivityEnterView.s9;
                if (cbdVar != null) {
                    str = cbdVar.a;
                    iArr = cbdVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!y17Var.a) {
                    y17Var.a = true;
                    y17Var.b = str;
                    y17Var.c = iArr;
                    xf5 xf5Var = y17Var.d;
                    y17Var.d = null;
                    if (xf5Var != null) {
                        xf5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((hbd) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((x8d) obj2).a((ns3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((n92) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                cn.e0(((ab2) obj2).O, new ap0((byte) 6));
                return;
            case 20:
                sz9 sz9Var = (sz9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = sz9Var.b;
                int i2 = sz9Var.a;
                b0a b0aVar = sz9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = b0aVar.w3;
                    ArrayList arrayList4 = b0aVar.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        py9 py9Var = b0aVar.U3;
                        if (py9Var != null) {
                            py9Var.d();
                        }
                        pz9 pz9Var = b0aVar.y3;
                        if (pz9Var != null) {
                            pz9Var.e(false);
                        }
                        nn0 nn0Var2 = (nn0) arrayList4.get(i2);
                        nn0 nn0Var3 = (nn0) arrayList4.get(i);
                        if (!b0a.E3(nn0Var2.b)) {
                            editable = "";
                        } else {
                            editable = b0aVar.X4(nn0Var2);
                        }
                        Editable editable2 = str2;
                        if (b0a.E3(nn0Var3.b)) {
                            editable2 = b0aVar.X4(nn0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(sz9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(sz9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        b0a.a3(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            w3a.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new nn0(pageblockparagraph, nn0Var2.c, nn0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                nn0 nn0Var4 = (nn0) arrayList5.get(0);
                                if (b0a.E3(nn0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) w3a.z(nn0Var4.b));
                                    w3a.b(nn0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    w3a.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new nn0(pageblockparagraph2, nn0Var2.c, nn0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                nn0 nn0Var5 = (nn0) y50.g(1, arrayList5);
                                if (b0a.E3(nn0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(w3a.z(nn0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    w3a.b(nn0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    w3a.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new nn0(pageblockparagraph3, nn0Var3.c, nn0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = b0aVar.v3;
                        if (richMessage2 == null) {
                            b0aVar.v3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                b0aVar.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            b0aVar.E4((nn0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        b0aVar.B4();
                        b0aVar.j3.O(false);
                        py9 py9Var2 = b0aVar.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        b0aVar.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            nn0Var = (nn0) y50.g(1, arrayList5);
                        }
                        b0aVar.post(new hw9(sz9Var, nn0Var, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((mb2) obj2).a.N.Y1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((ci2) obj2).e.W = (String) obj;
                return;
            case 23:
                qk2 qk2Var = ((mk2) obj2).d;
                qk2Var.D1 = ((Integer) obj).intValue();
                cn.Y3(qk2Var.u0, qk2Var.c);
                return;
            case 24:
                dl2 dl2Var = (dl2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                dl2Var.K = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = dl2Var.K.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                dl2Var.L = tL_connectedBot;
                if (tL_connectedBot == null) {
                    a2 = null;
                } else {
                    a2 = dl2Var.getMessagesController().a2(Long.valueOf(dl2Var.L.bot_id));
                }
                dl2Var.Q = a2;
                TL_account.TL_connectedBot tL_connectedBot2 = dl2Var.L;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                dl2Var.N = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = dl2Var.L;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                dl2Var.M = z2;
                u71 u71Var = dl2Var.w;
                if (u71Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    u71Var.i(tL_businessBotRecipients);
                }
                yuc yucVar2 = dl2Var.c;
                if (yucVar2 != null && (sucVar2 = yucVar2.j3) != null) {
                    sucVar2.O(true);
                }
                dl2Var.h0(true);
                dl2Var.X = true;
                return;
            case 25:
                bq2 bq2Var = (bq2) obj2;
                bq2Var.n0.n.P = ((Float) obj).floatValue();
                aq2 aq2Var = bq2Var.n0;
                zp2 zp2Var = aq2Var.d;
                if (zp2Var != null) {
                    zp2Var.setVolume(aq2Var.n.P);
                    return;
                }
                return;
            case 26:
                js2 js2Var = (js2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = js2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                js2Var.n = arrayList8;
                yuc yucVar3 = js2Var.f;
                if (yucVar3 != null) {
                    yucVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((bz2) obj2).j0((TL_account.TL_birthday) obj);
                return;
            case 28:
                ((p33) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((cm3) obj2).i0(true);
                return;
        }
    }
}
