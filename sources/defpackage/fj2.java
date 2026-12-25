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
public final class fj2 implements cxc {
    public final byte a;
    public final Object b;

    public fj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        jtc jtcVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User b2;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        jtc jtcVar2;
        byte b = this.a;
        String str2 = "";
        mn0 mn0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mj2 mj2Var = (mj2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        mj2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new f64(mj2Var.currentAccount, tL_chatThemeUniqueGift));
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
                HashMap hashMap = ((jp0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                qh7 qh7Var = (qh7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = qh7Var.k.media;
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
                long j = qh7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b3 = wp0.b(qh7Var);
                    TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-qh7Var.d1()));
                    if (O0 != null && fh2.V(O0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b51 b51Var = new b51(R.getParentActivity(), R.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        b51Var.g(2131623982, 30, 30, new String[0]);
                        b51Var.b.setText(uo6.M0(2131753326, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            b51Var.g(2131624029, 30, 30, new String[0]);
                            b51Var.b.setText(uo6.M0(2131753324, null));
                        } else {
                            b51Var.g(2131623982, 30, 30, new String[0]);
                            b51Var.b.setText(uo6.M0(2131753325, null));
                        }
                    }
                    b51Var.b.setSingleLine(false);
                    b51Var.b.setMaxLines(2);
                    s51 s51Var = new s51(R.getResourceProvider(), R.getParentActivity(), true);
                    s51Var.e(uo6.M0(2131748649, null));
                    s51Var.b = new bo7(payments_giveawayinfo, z, b3, j, tL_messageMediaGiveaway2, R);
                    b51Var.setButton(s51Var);
                    u51.g(R, b51Var, 2750).j();
                    return;
                }
                return;
            case 6:
                tr0 tr0Var = (tr0) obj2;
                ArrayList arrayList = tr0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                ptc ptcVar = tr0Var.a;
                if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                    jtcVar.O(true);
                    return;
                }
                return;
            case 7:
                gu0 gu0Var = (gu0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = gu0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    gu0Var.i(true);
                }
                cn.h3(new a30(gu0Var, str3, (byte) 18), 120L);
                return;
            case 8:
                gy0 gy0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                gy0Var.c(sb.toString());
                return;
            case 9:
                e71 e71Var = (e71) obj2;
                if (((Integer) obj).intValue() <= cn.M(20.0f)) {
                    z4 = false;
                }
                if (e71Var.J != z4) {
                    e71Var.J = z4;
                    if (!z4) {
                        e71Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((re1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                le1 le1Var = ((ve1) obj2).f;
                le1Var.setText(charSequence);
                le1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((hf1) obj2).y0(((Long) obj).longValue());
                return;
            case 13:
                cn.g3(new f31((vj1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 25));
                return;
            case 14:
                cn.g3(new bl1((nm1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 1));
                return;
            case 15:
                j17 j17Var = (j17) obj2;
                s9d s9dVar = (s9d) obj;
                float f = ChatActivityEnterView.s9;
                if (s9dVar != null) {
                    str = s9dVar.a;
                    iArr = s9dVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!j17Var.a) {
                    j17Var.a = true;
                    j17Var.b = str;
                    j17Var.c = iArr;
                    tf5 tf5Var = j17Var.d;
                    j17Var.d = null;
                    if (tf5Var != null) {
                        tf5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((x9d) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((p9d) obj2).a((ls3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((l92) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                cn.e0(((ya2) obj2).O, new zo0((byte) 6));
                return;
            case 20:
                ry9 ry9Var = (ry9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = ry9Var.b;
                int i2 = ry9Var.a;
                az9 az9Var = ry9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = az9Var.w3;
                    ArrayList arrayList4 = az9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        ox9 ox9Var = az9Var.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                        }
                        ny9 ny9Var = az9Var.y3;
                        if (ny9Var != null) {
                            ny9Var.e(false);
                        }
                        mn0 mn0Var2 = (mn0) arrayList4.get(i2);
                        mn0 mn0Var3 = (mn0) arrayList4.get(i);
                        if (!az9.F3(mn0Var2.b)) {
                            editable = "";
                        } else {
                            editable = az9Var.Y4(mn0Var2);
                        }
                        Editable editable2 = str2;
                        if (az9.F3(mn0Var3.b)) {
                            editable2 = az9Var.Y4(mn0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(ry9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(ry9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        az9.b3(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            v2a.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new mn0(pageblockparagraph, mn0Var2.c, mn0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                mn0 mn0Var4 = (mn0) arrayList5.get(0);
                                if (az9.F3(mn0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) v2a.z(mn0Var4.b));
                                    v2a.b(mn0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    v2a.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new mn0(pageblockparagraph2, mn0Var2.c, mn0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                mn0 mn0Var5 = (mn0) y50.g(1, arrayList5);
                                if (az9.F3(mn0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(v2a.z(mn0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    v2a.b(mn0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    v2a.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new mn0(pageblockparagraph3, mn0Var3.c, mn0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = az9Var.v3;
                        if (richMessage2 == null) {
                            az9Var.v3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                az9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            az9Var.F4((mn0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        az9Var.C4();
                        az9Var.j3.O(false);
                        ox9 ox9Var2 = az9Var.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                        }
                        az9Var.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            mn0Var = (mn0) y50.g(1, arrayList5);
                        }
                        az9Var.post(new qy9(ry9Var, mn0Var, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((kb2) obj2).a.N.Z1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((ai2) obj2).e.W = (String) obj;
                return;
            case 23:
                ok2 ok2Var = ((kk2) obj2).d;
                ok2Var.D1 = ((Integer) obj).intValue();
                cn.Y3(ok2Var.u0, ok2Var.c);
                return;
            case 24:
                bl2 bl2Var = (bl2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                bl2Var.K = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = bl2Var.K.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                bl2Var.L = tL_connectedBot;
                if (tL_connectedBot == null) {
                    b2 = null;
                } else {
                    b2 = bl2Var.getMessagesController().b2(Long.valueOf(bl2Var.L.bot_id));
                }
                bl2Var.Q = b2;
                TL_account.TL_connectedBot tL_connectedBot2 = bl2Var.L;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                bl2Var.N = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = bl2Var.L;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                bl2Var.M = z2;
                s71 s71Var = bl2Var.w;
                if (s71Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    s71Var.i(tL_businessBotRecipients);
                }
                ptc ptcVar2 = bl2Var.c;
                if (ptcVar2 != null && (jtcVar2 = ptcVar2.j3) != null) {
                    jtcVar2.O(true);
                }
                bl2Var.h0(true);
                bl2Var.X = true;
                return;
            case 25:
                zp2 zp2Var = (zp2) obj2;
                zp2Var.n0.n.P = ((Float) obj).floatValue();
                yp2 yp2Var = zp2Var.n0;
                xp2 xp2Var = yp2Var.d;
                if (xp2Var != null) {
                    xp2Var.setVolume(yp2Var.n.P);
                    return;
                }
                return;
            case 26:
                hs2 hs2Var = (hs2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = hs2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                hs2Var.n = arrayList8;
                ptc ptcVar3 = hs2Var.f;
                if (ptcVar3 != null) {
                    ptcVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((zy2) obj2).j0((TL_account.TL_birthday) obj);
                return;
            case 28:
                ((n33) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((am3) obj2).i0(true);
                return;
        }
    }
}
