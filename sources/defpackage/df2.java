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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class df2 implements ngc {
    public final byte a;
    public final Object b;

    public df2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        jdc jdcVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        jdc jdcVar2;
        byte b = this.a;
        String str = "";
        mk0 mk0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kf2 kf2Var = (kf2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        kf2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new qz3(kf2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    return;
                }
                return;
            case 1:
                w7 w7Var = (w7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = w7Var.G;
                w7Var.a0 = false;
                w7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                w7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = w7Var.n;
                if (matrix == null) {
                    w7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                w7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = w7Var.n;
                int[] iArr = w7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                w7Var.h.setLocalMatrix(w7Var.n);
                paint.setShader(w7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                return;
            case 2:
                id idVar = (id) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (idVar.G0 == null) {
                        idVar.G0 = new Paint(1);
                    }
                    idVar.D0 = bitmap2;
                    Bitmap bitmap3 = idVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    idVar.F0 = bitmapShader;
                    idVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    idVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = idVar.E0;
                    int[] iArr2 = idVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    idVar.F0.setLocalMatrix(idVar.E0);
                    idVar.b1.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((zd) obj2).run();
                return;
            case 4:
                o oVar = ((sw) obj2).L;
                if (((Integer) obj).intValue() - hl.n > hl.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((km0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                a77 a77Var = (a77) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = a77Var.k.media;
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
                long j = a77Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = ym0.b(a77Var);
                    TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(-a77Var.Z0()));
                    if (M0 != null && gd2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d21 d21Var = new d21(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        d21Var.g(2131623982, 30, 30, new String[0]);
                        d21Var.b.setText(xd6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            d21Var.g(2131624029, 30, 30, new String[0]);
                            d21Var.b.setText(xd6.M0(2131753354, null));
                        } else {
                            d21Var.g(2131623982, 30, 30, new String[0]);
                            d21Var.b.setText(xd6.M0(2131753355, null));
                        }
                    }
                    d21Var.b.setSingleLine(false);
                    d21Var.b.setMaxLines(2);
                    u21 u21Var = new u21(Q.getResourceProvider(), Q.getParentActivity(), true);
                    u21Var.e(xd6.M0(2131748756, null));
                    u21Var.b = new fd7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    d21Var.setButton(u21Var);
                    w21.g(Q, d21Var, 2750).j();
                    return;
                }
                return;
            case 7:
                vo0 vo0Var = (vo0) obj2;
                ArrayList arrayList = vo0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                odc odcVar = vo0Var.a;
                if (odcVar != null && (jdcVar = odcVar.g3) != null) {
                    jdcVar.O(true);
                    return;
                }
                return;
            case 8:
                kr0 kr0Var = (kr0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = kr0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    kr0Var.i(true);
                }
                hl.e3(new z20(kr0Var, str2, (byte) 15), 120L);
                return;
            case 9:
                nv0 nv0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                nv0Var.c(sb.toString());
                return;
            case 10:
                h41 h41Var = (h41) obj2;
                if (((Integer) obj).intValue() <= hl.M(20.0f)) {
                    z4 = false;
                }
                if (h41Var.G != z4) {
                    h41Var.G = z4;
                    if (!z4) {
                        h41Var.a.B0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((sb1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                mb1 mb1Var = ((wb1) obj2).f;
                mb1Var.setText(charSequence);
                mb1Var.w(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((hc1) obj2).K(((Long) obj).longValue());
                return;
            case 14:
                hl.d3(new a31((vg1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                return;
            case 15:
                hl.d3(new a31((kj1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                return;
            case 16:
                ((hl9) obj2).a((om3) obj);
                return;
            case 17:
                ((zrc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b62) obj2).w;
                chatAttachAlertPhotoLayout.v0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.b.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                hl.e0(((m72) obj2).s, new bm0((byte) 6));
                return;
            case 20:
                vl9 vl9Var = (vl9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = vl9Var.b;
                int i2 = vl9Var.a;
                em9 em9Var = vl9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = em9Var.t3;
                    ArrayList arrayList4 = em9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        rk9 rk9Var = em9Var.R3;
                        if (rk9Var != null) {
                            rk9Var.d();
                        }
                        sl9 sl9Var = em9Var.v3;
                        if (sl9Var != null) {
                            sl9Var.e(false);
                        }
                        mk0 mk0Var2 = (mk0) arrayList4.get(i2);
                        mk0 mk0Var3 = (mk0) arrayList4.get(i);
                        if (!em9.z3(mk0Var2.b)) {
                            editable = "";
                        } else {
                            editable = em9Var.S4(mk0Var2);
                        }
                        Editable editable2 = str;
                        if (em9.z3(mk0Var3.b)) {
                            editable2 = em9Var.S4(mk0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(vl9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(vl9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        em9.V2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            aq9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new mk0(pageblockparagraph, mk0Var2.c, mk0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                mk0 mk0Var4 = (mk0) arrayList5.get(0);
                                if (em9.z3(mk0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) aq9.z(mk0Var4.b));
                                    aq9.b(mk0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    aq9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new mk0(pageblockparagraph2, mk0Var2.c, mk0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                mk0 mk0Var5 = (mk0) b00.g(1, arrayList5);
                                if (em9.z3(mk0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(aq9.z(mk0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    aq9.b(mk0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    aq9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new mk0(pageblockparagraph3, mk0Var3.c, mk0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = em9Var.s3;
                        if (richMessage2 == null) {
                            em9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                em9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            em9Var.z4((mk0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        em9Var.w4();
                        em9Var.g3.O(false);
                        rk9 rk9Var2 = em9Var.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.h();
                        }
                        em9Var.p3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            mk0Var = (mk0) b00.g(1, arrayList5);
                        }
                        em9Var.post(new c39(vl9Var, mk0Var, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((y72) obj2).a.r.T1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((yd2) obj2).e.T = (String) obj;
                return;
            case 23:
                lg2 lg2Var = ((hg2) obj2).d;
                lg2Var.A1 = ((Integer) obj).intValue();
                hl.V3(lg2Var.r0, lg2Var.c);
                return;
            case 24:
                wg2 wg2Var = (wg2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                wg2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = wg2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                wg2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = wg2Var.getMessagesController().X1(Long.valueOf(wg2Var.I.bot_id));
                }
                wg2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = wg2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                wg2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = wg2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                wg2Var.J = z2;
                v41 v41Var = wg2Var.w;
                if (v41Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    v41Var.i(tL_businessBotRecipients);
                }
                odc odcVar2 = wg2Var.c;
                if (odcVar2 != null && (jdcVar2 = odcVar2.g3) != null) {
                    jdcVar2.O(true);
                }
                wg2Var.Z(true);
                wg2Var.U = true;
                return;
            case 25:
                ul2 ul2Var = (ul2) obj2;
                ul2Var.k0.n.P = ((Float) obj).floatValue();
                tl2 tl2Var = ul2Var.k0;
                sl2 sl2Var = tl2Var.d;
                if (sl2Var != null) {
                    sl2Var.setVolume(tl2Var.n.P);
                    return;
                }
                return;
            case 26:
                ao2 ao2Var = (ao2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = ao2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                ao2Var.n = arrayList8;
                odc odcVar3 = ao2Var.f;
                if (odcVar3 != null) {
                    odcVar3.g3.O(z3);
                    return;
                }
                return;
            case 27:
                ((mu2) obj2).b0((TL_account.TL_birthday) obj);
                return;
            default:
                ((cz2) obj2).b1((Pair) obj);
                return;
        }
    }
}
