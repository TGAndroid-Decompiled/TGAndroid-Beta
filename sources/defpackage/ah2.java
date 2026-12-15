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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class ah2 implements xmc {
    public final byte a;
    public final Object b;

    public ah2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        rjc rjcVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        rjc rjcVar2;
        byte b = this.a;
        String str2 = "";
        wl0 wl0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hh2 hh2Var = (hh2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        hh2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new e24(hh2Var.currentAccount, tL_chatThemeUniqueGift));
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
                int[] iArr2 = y7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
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
                    h55 h55Var = new h55();
                    deVar.C0 = h55Var;
                    h55Var.c(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = bm.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + bm.m) + bm.n) / bitmap2.getHeight());
                    deVar.C0.d(matrix3);
                    deVar.D0.set(matrix3);
                    h55 h55Var2 = deVar.C0;
                    tm0 tm0Var = new tm0(h55Var2, h55Var2, h55Var2);
                    pd pdVar = deVar.Y0;
                    xm0 xm0Var = new xm0(deVar.P0);
                    xm0Var.e = new hd(deVar);
                    xm0Var.b(0, 0);
                    xm0Var.d(0, 0);
                    xm0Var.c(0, 0);
                    deVar.E0 = tm0Var.c(pdVar, xm0Var, false);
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
                HashMap hashMap = ((tn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                ab7 ab7Var = (ab7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = ab7Var.k.media;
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
                long j = ab7Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = ho0.b(ab7Var);
                    TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(-ab7Var.a1()));
                    if (M0 != null && bf2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l31 l31Var = new l31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        l31Var.g(2131623982, 30, 30, new String[0]);
                        l31Var.b.setText(hi6.M0(2131753358, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            l31Var.g(2131624029, 30, 30, new String[0]);
                            l31Var.b.setText(hi6.M0(2131753356, null));
                        } else {
                            l31Var.g(2131623982, 30, 30, new String[0]);
                            l31Var.b.setText(hi6.M0(2131753357, null));
                        }
                    }
                    l31Var.b.setSingleLine(false);
                    l31Var.b.setMaxLines(2);
                    c41 c41Var = new c41(Q.getResourceProvider(), Q.getParentActivity(), true);
                    c41Var.e(hi6.M0(2131748728, null));
                    c41Var.b = new ih7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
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
                wjc wjcVar = eq0Var.a;
                if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
                    rjcVar.O(true);
                    return;
                }
                return;
            case 8:
                ts0 ts0Var = (ts0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = ts0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    ts0Var.i(true);
                }
                bm.g3(new d40(ts0Var, str3, (byte) 16), 120L);
                return;
            case 9:
                uw0 uw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                uw0Var.c(sb.toString());
                return;
            case 10:
                p51 p51Var = (p51) obj2;
                if (((Integer) obj).intValue() <= bm.M(20.0f)) {
                    z4 = false;
                }
                if (p51Var.G != z4) {
                    p51Var.G = z4;
                    if (!z4) {
                        p51Var.a.D0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((dd1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                xc1 xc1Var = ((hd1) obj2).f;
                xc1Var.setText(charSequence);
                xc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((sd1) obj2).d0(((Long) obj).longValue());
                return;
            case 14:
                bm.f3(new i41((fi1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                return;
            case 15:
                bm.f3(new i41((vk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                return;
            case 16:
                ru6 ru6Var = (ru6) obj2;
                dyc dycVar = (dyc) obj;
                int i = ChatActivityEnterView.U7;
                if (dycVar != null) {
                    str = dycVar.a;
                    iArr = dycVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!ru6Var.a) {
                    ru6Var.a = true;
                    ru6Var.b = str;
                    ru6Var.c = iArr;
                    vc5 vc5Var = ru6Var.d;
                    ru6Var.d = null;
                    if (vc5Var != null) {
                        vc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((hp9) obj2).a((uo3) obj);
                return;
            case 18:
                ((iyc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((n72) obj2).y;
                chatAttachAlertPhotoLayout.R0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 20:
                Object[] objArr2 = (Object[]) obj;
                bm.e0(((a92) obj2).L, new jn0((byte) 6));
                return;
            case 21:
                ar9 ar9Var = (ar9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i2 = ar9Var.b;
                int i3 = ar9Var.a;
                jr9 jr9Var = ar9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = jr9Var.u3;
                    ArrayList arrayList4 = jr9Var.u3;
                    if (i3 < arrayList3.size() && i2 < arrayList4.size()) {
                        xp9 xp9Var = jr9Var.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
                        }
                        xq9 xq9Var = jr9Var.w3;
                        if (xq9Var != null) {
                            xq9Var.e(false);
                        }
                        wl0 wl0Var2 = (wl0) arrayList4.get(i3);
                        wl0 wl0Var3 = (wl0) arrayList4.get(i2);
                        if (!jr9.D3(wl0Var2.b)) {
                            editable = "";
                        } else {
                            editable = jr9Var.W4(wl0Var2);
                        }
                        Editable editable2 = str2;
                        if (jr9.D3(wl0Var3.b)) {
                            editable2 = jr9Var.W4(wl0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(ar9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(ar9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        jr9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            fv9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new wl0(pageblockparagraph, wl0Var2.c, wl0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                wl0 wl0Var4 = (wl0) arrayList5.get(0);
                                if (jr9.D3(wl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) fv9.z(wl0Var4.b));
                                    fv9.b(wl0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    fv9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new wl0(pageblockparagraph2, wl0Var2.c, wl0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                wl0 wl0Var5 = (wl0) o40.h(1, arrayList5);
                                if (jr9.D3(wl0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(fv9.z(wl0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    fv9.b(wl0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    fv9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new wl0(pageblockparagraph3, wl0Var3.c, wl0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = jr9Var.t3;
                        if (richMessage2 == null) {
                            jr9Var.t3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                jr9Var.t3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                            jr9Var.D4((wl0) arrayList5.get(i4));
                        }
                        while (i2 >= i3) {
                            arrayList4.remove(i2);
                            i2--;
                        }
                        arrayList4.addAll(i3, arrayList5);
                        jr9Var.A4();
                        jr9Var.h3.O(false);
                        xp9 xp9Var2 = jr9Var.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                        }
                        jr9Var.q3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            wl0Var = (wl0) o40.h(1, arrayList5);
                        }
                        jr9Var.post(new dk9(ar9Var, wl0Var, (byte) 17));
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((m92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                return;
            case 23:
                ((wf2) obj2).e.T = (String) obj;
                return;
            case 24:
                ji2 ji2Var = ((fi2) obj2).d;
                ji2Var.A1 = ((Integer) obj).intValue();
                bm.X3(ji2Var.r0, ji2Var.c);
                return;
            case 25:
                wi2 wi2Var = (wi2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                wi2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = wi2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                wi2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = wi2Var.getMessagesController().X1(Long.valueOf(wi2Var.I.bot_id));
                }
                wi2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = wi2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                wi2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = wi2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                wi2Var.J = z2;
                d61 d61Var = wi2Var.w;
                if (d61Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    d61Var.i(tL_businessBotRecipients);
                }
                wjc wjcVar2 = wi2Var.c;
                if (wjcVar2 != null && (rjcVar2 = wjcVar2.h3) != null) {
                    rjcVar2.O(true);
                }
                wi2Var.b0(true);
                wi2Var.U = true;
                return;
            case 26:
                wn2 wn2Var = (wn2) obj2;
                wn2Var.k0.n.P = ((Float) obj).floatValue();
                vn2 vn2Var = wn2Var.k0;
                un2 un2Var = vn2Var.d;
                if (un2Var != null) {
                    un2Var.setVolume(vn2Var.n.P);
                    return;
                }
                return;
            case 27:
                bq2 bq2Var = (bq2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = bq2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                bq2Var.n = arrayList8;
                wjc wjcVar3 = bq2Var.f;
                if (wjcVar3 != null) {
                    wjcVar3.h3.O(z3);
                    return;
                }
                return;
            case 28:
                ((tw2) obj2).d0((TL_account.TL_birthday) obj);
                return;
            default:
                ((i13) obj2).V0((Pair) obj);
                return;
        }
    }
}
