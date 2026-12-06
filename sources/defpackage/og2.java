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
public final class og2 implements mkc {
    public final byte a;
    public final Object b;

    public og2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        hhc hhcVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        hhc hhcVar2;
        byte b = this.a;
        String str = "";
        ql0 ql0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vg2 vg2Var = (vg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        vg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new m14(vg2Var.currentAccount, tL_chatThemeUniqueGift));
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
                ul.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                wd wdVar = (wd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    m35 m35Var = new m35();
                    wdVar.D0 = m35Var;
                    m35Var.b(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = ul.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + ul.m) + ul.n) / bitmap2.getHeight());
                    wdVar.D0.b.set(matrix3);
                    m35 m35Var2 = wdVar.D0;
                    nm0 nm0Var = new nm0(m35Var2, m35Var2, m35Var2);
                    qd qdVar = wdVar.Y0;
                    rm0 rm0Var = new rm0(wdVar.P0);
                    rm0Var.e = new fd(wdVar);
                    rm0Var.b(0, 0);
                    rm0Var.d(0, 0);
                    rm0Var.c(0, 0);
                    wdVar.E0 = nm0Var.c(qdVar, rm0Var, false);
                    wdVar.Y0.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((ne) obj2).run();
                return;
            case 4:
                o oVar = ((kx) obj2).L;
                if (((Integer) obj).intValue() - ul.n > ul.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((nn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                k97 k97Var = (k97) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = k97Var.k.media;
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
                long j = k97Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = bo0.b(k97Var);
                    TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(-k97Var.a1()));
                    if (M0 != null && se2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g31 g31Var = new g31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        g31Var.g(2131623982, 30, 30, new String[0]);
                        g31Var.b.setText(fg6.M0(2131753357, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            g31Var.g(2131624029, 30, 30, new String[0]);
                            g31Var.b.setText(fg6.M0(2131753355, null));
                        } else {
                            g31Var.g(2131623982, 30, 30, new String[0]);
                            g31Var.b.setText(fg6.M0(2131753356, null));
                        }
                    }
                    g31Var.b.setSingleLine(false);
                    g31Var.b.setMaxLines(2);
                    x31 x31Var = new x31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    x31Var.e(fg6.M0(2131748754, null));
                    x31Var.b = new pf7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    g31Var.setButton(x31Var);
                    z31.g(Q, g31Var, 2750).j();
                    return;
                }
                return;
            case 7:
                yp0 yp0Var = (yp0) obj2;
                ArrayList arrayList = yp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                mhc mhcVar = yp0Var.a;
                if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                    hhcVar.O(true);
                    return;
                }
                return;
            case 8:
                ns0 ns0Var = (ns0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = ns0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    ns0Var.i(true);
                }
                ul.f3(new c40(ns0Var, str2, (byte) 15), 120L);
                return;
            case 9:
                qw0 qw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                qw0Var.c(sb.toString());
                return;
            case 10:
                k51 k51Var = (k51) obj2;
                if (((Integer) obj).intValue() <= ul.M(20.0f)) {
                    z4 = false;
                }
                if (k51Var.G != z4) {
                    k51Var.G = z4;
                    if (!z4) {
                        k51Var.a.C0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((vc1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                pc1 pc1Var = ((zc1) obj2).f;
                pc1Var.setText(charSequence);
                pc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((kd1) obj2).P(((Long) obj).longValue());
                return;
            case 14:
                ul.e3(new d41((ai1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                return;
            case 15:
                ul.e3(new d41((pk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                return;
            case 16:
                ((ax9) obj2).a((fo3) obj);
                return;
            case 17:
                ((vvc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((m72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                ul.e0(((y82) obj2).L, new en0((byte) 6));
                return;
            case 20:
                fp9 fp9Var = (fp9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = fp9Var.b;
                int i2 = fp9Var.a;
                op9 op9Var = fp9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = op9Var.u3;
                    ArrayList arrayList4 = op9Var.u3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        co9 co9Var = op9Var.S3;
                        if (co9Var != null) {
                            co9Var.d();
                        }
                        cp9 cp9Var = op9Var.w3;
                        if (cp9Var != null) {
                            cp9Var.e(false);
                        }
                        ql0 ql0Var2 = (ql0) arrayList4.get(i2);
                        ql0 ql0Var3 = (ql0) arrayList4.get(i);
                        if (!op9.D3(ql0Var2.b)) {
                            editable = "";
                        } else {
                            editable = op9Var.W4(ql0Var2);
                        }
                        Editable editable2 = str;
                        if (op9.D3(ql0Var3.b)) {
                            editable2 = op9Var.W4(ql0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(fp9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(fp9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        op9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            kt9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new ql0(pageblockparagraph, ql0Var2.c, ql0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                ql0 ql0Var4 = (ql0) arrayList5.get(0);
                                if (op9.D3(ql0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) kt9.z(ql0Var4.b));
                                    kt9.b(ql0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    kt9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new ql0(pageblockparagraph2, ql0Var2.c, ql0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                ql0 ql0Var5 = (ql0) f10.g(1, arrayList5);
                                if (op9.D3(ql0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(kt9.z(ql0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    kt9.b(ql0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    kt9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new ql0(pageblockparagraph3, ql0Var3.c, ql0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = op9Var.t3;
                        if (richMessage2 == null) {
                            op9Var.t3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                op9Var.t3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            op9Var.D4((ql0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        op9Var.A4();
                        op9Var.h3.O(false);
                        co9 co9Var2 = op9Var.S3;
                        if (co9Var2 != null) {
                            co9Var2.h();
                        }
                        op9Var.q3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            ql0Var = (ql0) f10.g(1, arrayList5);
                        }
                        op9Var.post(new si9(fp9Var, ql0Var, (byte) 8));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((k92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((kf2) obj2).e.T = (String) obj;
                return;
            case 23:
                wh2 wh2Var = ((sh2) obj2).d;
                wh2Var.A1 = ((Integer) obj).intValue();
                ul.W3(wh2Var.r0, wh2Var.c);
                return;
            case 24:
                gi2 gi2Var = (gi2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                gi2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = gi2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                gi2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = gi2Var.getMessagesController().X1(Long.valueOf(gi2Var.I.bot_id));
                }
                gi2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = gi2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                gi2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = gi2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                gi2Var.J = z2;
                y51 y51Var = gi2Var.w;
                if (y51Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    y51Var.i(tL_businessBotRecipients);
                }
                mhc mhcVar2 = gi2Var.c;
                if (mhcVar2 != null && (hhcVar2 = mhcVar2.h3) != null) {
                    hhcVar2.O(true);
                }
                gi2Var.a0(true);
                gi2Var.U = true;
                return;
            case 25:
                fn2 fn2Var = (fn2) obj2;
                fn2Var.k0.n.P = ((Float) obj).floatValue();
                en2 en2Var = fn2Var.k0;
                dn2 dn2Var = en2Var.d;
                if (dn2Var != null) {
                    dn2Var.setVolume(en2Var.n.P);
                    return;
                }
                return;
            case 26:
                lp2 lp2Var = (lp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = lp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                lp2Var.n = arrayList8;
                mhc mhcVar3 = lp2Var.f;
                if (mhcVar3 != null) {
                    mhcVar3.h3.O(z3);
                    return;
                }
                return;
            case 27:
                ((dw2) obj2).c0((TL_account.TL_birthday) obj);
                return;
            case 28:
                ((t03) obj2).V0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((sh3) obj2).l0(true);
                return;
        }
    }
}
