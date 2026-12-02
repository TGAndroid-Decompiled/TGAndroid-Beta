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
public final class jg2 implements qic {
    public final byte a;
    public final Object b;

    public jg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        lfc lfcVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        lfc lfcVar2;
        byte b = this.a;
        String str = "";
        jl0 jl0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qg2 qg2Var = (qg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        qg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new h14(qg2Var.currentAccount, tL_chatThemeUniqueGift));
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
                ol.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                return;
            case 2:
                pd pdVar = (pd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (pdVar.G0 == null) {
                        pdVar.G0 = new Paint(1);
                    }
                    pdVar.D0 = bitmap2;
                    Bitmap bitmap3 = pdVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    pdVar.F0 = bitmapShader;
                    pdVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    pdVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = pdVar.E0;
                    int[] iArr2 = pdVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    pdVar.F0.setLocalMatrix(pdVar.E0);
                    pdVar.b1.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((ge) obj2).run();
                return;
            case 4:
                o oVar = ((ex) obj2).L;
                if (((Integer) obj).intValue() - ol.n > ol.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((hn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                t87 t87Var = (t87) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = t87Var.k.media;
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
                long j = t87Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = vn0.b(t87Var);
                    TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(-t87Var.Z0()));
                    if (M0 != null && ne2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a31 a31Var = new a31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        a31Var.g(2131623982, 30, 30, new String[0]);
                        a31Var.b.setText(pf6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            a31Var.g(2131624029, 30, 30, new String[0]);
                            a31Var.b.setText(pf6.M0(2131753354, null));
                        } else {
                            a31Var.g(2131623982, 30, 30, new String[0]);
                            a31Var.b.setText(pf6.M0(2131753355, null));
                        }
                    }
                    a31Var.b.setSingleLine(false);
                    a31Var.b.setMaxLines(2);
                    r31 r31Var = new r31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    r31Var.e(pf6.M0(2131748753, null));
                    r31Var.b = new ze7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    a31Var.setButton(r31Var);
                    t31.g(Q, a31Var, 2750).j();
                    return;
                }
                return;
            case 7:
                sp0 sp0Var = (sp0) obj2;
                ArrayList arrayList = sp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                qfc qfcVar = sp0Var.a;
                if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
                    lfcVar.O(true);
                    return;
                }
                return;
            case 8:
                hs0 hs0Var = (hs0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = hs0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    hs0Var.i(true);
                }
                ol.e3(new w30(hs0Var, str2, (byte) 15), 120L);
                return;
            case 9:
                kw0 kw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                kw0Var.c(sb.toString());
                return;
            case 10:
                e51 e51Var = (e51) obj2;
                if (((Integer) obj).intValue() <= ol.M(20.0f)) {
                    z4 = false;
                }
                if (e51Var.G != z4) {
                    e51Var.G = z4;
                    if (!z4) {
                        e51Var.a.C0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((pc1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                jc1 jc1Var = ((tc1) obj2).f;
                jc1Var.setText(charSequence);
                jc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((ed1) obj2).M(((Long) obj).longValue());
                return;
            case 14:
                ol.d3(new x31((uh1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                return;
            case 15:
                ol.d3(new x31((jk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                return;
            case 16:
                ((bn9) obj2).a((zn3) obj);
                return;
            case 17:
                ((ztc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((h72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                ol.e0(((t82) obj2).L, new ym0((byte) 6));
                return;
            case 20:
                pn9 pn9Var = (pn9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = pn9Var.b;
                int i2 = pn9Var.a;
                yn9 yn9Var = pn9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = yn9Var.t3;
                    ArrayList arrayList4 = yn9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        lm9 lm9Var = yn9Var.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
                        }
                        mn9 mn9Var = yn9Var.v3;
                        if (mn9Var != null) {
                            mn9Var.e(false);
                        }
                        jl0 jl0Var2 = (jl0) arrayList4.get(i2);
                        jl0 jl0Var3 = (jl0) arrayList4.get(i);
                        if (!yn9.D3(jl0Var2.b)) {
                            editable = "";
                        } else {
                            editable = yn9Var.W4(jl0Var2);
                        }
                        Editable editable2 = str;
                        if (yn9.D3(jl0Var3.b)) {
                            editable2 = yn9Var.W4(jl0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(pn9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(pn9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        yn9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            ur9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new jl0(pageblockparagraph, jl0Var2.c, jl0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                jl0 jl0Var4 = (jl0) arrayList5.get(0);
                                if (yn9.D3(jl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) ur9.z(jl0Var4.b));
                                    ur9.b(jl0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    ur9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new jl0(pageblockparagraph2, jl0Var2.c, jl0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                jl0 jl0Var5 = (jl0) z00.g(1, arrayList5);
                                if (yn9.D3(jl0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(ur9.z(jl0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    ur9.b(jl0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    ur9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new jl0(pageblockparagraph3, jl0Var3.c, jl0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = yn9Var.s3;
                        if (richMessage2 == null) {
                            yn9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                yn9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            yn9Var.D4((jl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        yn9Var.A4();
                        yn9Var.g3.O(false);
                        lm9 lm9Var2 = yn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        yn9Var.p3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            jl0Var = (jl0) z00.g(1, arrayList5);
                        }
                        yn9Var.post(new s49(pn9Var, jl0Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((f92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((ff2) obj2).e.T = (String) obj;
                return;
            case 23:
                rh2 rh2Var = ((nh2) obj2).d;
                rh2Var.A1 = ((Integer) obj).intValue();
                ol.V3(rh2Var.r0, rh2Var.c);
                return;
            case 24:
                bi2 bi2Var = (bi2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                bi2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = bi2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                bi2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = bi2Var.getMessagesController().X1(Long.valueOf(bi2Var.I.bot_id));
                }
                bi2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = bi2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                bi2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = bi2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                bi2Var.J = z2;
                s51 s51Var = bi2Var.w;
                if (s51Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    s51Var.i(tL_businessBotRecipients);
                }
                qfc qfcVar2 = bi2Var.c;
                if (qfcVar2 != null && (lfcVar2 = qfcVar2.g3) != null) {
                    lfcVar2.O(true);
                }
                bi2Var.a0(true);
                bi2Var.U = true;
                return;
            case 25:
                bn2 bn2Var = (bn2) obj2;
                bn2Var.k0.n.P = ((Float) obj).floatValue();
                an2 an2Var = bn2Var.k0;
                zm2 zm2Var = an2Var.d;
                if (zm2Var != null) {
                    zm2Var.setVolume(an2Var.n.P);
                    return;
                }
                return;
            case 26:
                gp2 gp2Var = (gp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = gp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                gp2Var.n = arrayList8;
                qfc qfcVar3 = gp2Var.f;
                if (qfcVar3 != null) {
                    qfcVar3.g3.O(z3);
                    return;
                }
                return;
            case 27:
                ((yv2) obj2).c0((TL_account.TL_birthday) obj);
                return;
            default:
                ((o03) obj2).V0((Pair) obj);
                return;
        }
    }
}
