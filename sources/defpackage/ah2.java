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
public final class ah2 implements cqc {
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
        jmc jmcVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User Z1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        jmc jmcVar2;
        byte b = this.a;
        String str2 = "";
        vl0 vl0Var = null;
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
                    t55 t55Var = new t55();
                    deVar.C0 = t55Var;
                    t55Var.b(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = bm.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + bm.m) + bm.n) / bitmap2.getHeight());
                    deVar.C0.c(matrix3);
                    deVar.D0.set(matrix3);
                    t55 t55Var2 = deVar.C0;
                    sm0 sm0Var = new sm0(t55Var2, t55Var2, t55Var2);
                    pd pdVar = deVar.Y0;
                    vm0 vm0Var = new vm0(deVar.P0);
                    vm0Var.e = new hd(deVar);
                    vm0Var.d(0, 0);
                    vm0Var.f(0, 0);
                    vm0Var.e(0, 0);
                    deVar.E0 = sm0Var.c(pdVar, vm0Var, false);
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
                HashMap hashMap = ((rn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                fc7 fc7Var = (fc7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = fc7Var.k.media;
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
                long j = fc7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b2 = fo0.b(fc7Var);
                    TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(-fc7Var.d1()));
                    if (M0 != null && bf2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i31 i31Var = new i31(R.getParentActivity(), R.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        i31Var.g(2131623982, 30, 30, new String[0]);
                        i31Var.b.setText(wi6.M0(2131753358, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            i31Var.g(2131624029, 30, 30, new String[0]);
                            i31Var.b.setText(wi6.M0(2131753356, null));
                        } else {
                            i31Var.g(2131623982, 30, 30, new String[0]);
                            i31Var.b.setText(wi6.M0(2131753357, null));
                        }
                    }
                    i31Var.b.setSingleLine(false);
                    i31Var.b.setMaxLines(2);
                    z31 z31Var = new z31(R.getResourceProvider(), R.getParentActivity(), true);
                    z31Var.e(wi6.M0(2131748679, null));
                    z31Var.b = new oi7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, R);
                    i31Var.setButton(z31Var);
                    b41.g(R, i31Var, 2750).j();
                    return;
                }
                return;
            case 7:
                cq0 cq0Var = (cq0) obj2;
                ArrayList arrayList = cq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                pmc pmcVar = cq0Var.a;
                if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                    jmcVar.O(true);
                    return;
                }
                return;
            case 8:
                ps0 ps0Var = (ps0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = ps0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    ps0Var.i(true);
                }
                bm.h3(new d40(ps0Var, str3, (byte) 16), 120L);
                return;
            case 9:
                qw0 qw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                qw0Var.c(sb.toString());
                return;
            case 10:
                m51 m51Var = (m51) obj2;
                if (((Integer) obj).intValue() <= bm.M(20.0f)) {
                    z4 = false;
                }
                if (m51Var.G != z4) {
                    m51Var.G = z4;
                    if (!z4) {
                        m51Var.a.E0(0);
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
                ((pd1) obj2).r0(((Long) obj).longValue());
                return;
            case 14:
                bm.g3(new f41((ci1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                return;
            case 15:
                bm.g3(new f41((sk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                return;
            case 16:
                vv6 vv6Var = (vv6) obj2;
                o1d o1dVar = (o1d) obj;
                int i = ChatActivityEnterView.V7;
                if (o1dVar != null) {
                    str = o1dVar.a;
                    iArr = o1dVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!vv6Var.a) {
                    vv6Var.a = true;
                    vv6Var.b = str;
                    vv6Var.c = iArr;
                    ga5 ga5Var = vv6Var.d;
                    vv6Var.d = null;
                    if (ga5Var != null) {
                        ga5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((wxc) obj2).a((vo3) obj);
                return;
            case 18:
                ((t1d) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((i72) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 20:
                Object[] objArr2 = (Object[]) obj;
                bm.e0(((v82) obj2).L, new hn0((byte) 6));
                return;
            case 21:
                ys9 ys9Var = (ys9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i2 = ys9Var.b;
                int i3 = ys9Var.a;
                ht9 ht9Var = ys9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = ht9Var.t3;
                    ArrayList arrayList4 = ht9Var.t3;
                    if (i3 < arrayList3.size() && i2 < arrayList4.size()) {
                        wr9 wr9Var = ht9Var.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                        }
                        vs9 vs9Var = ht9Var.v3;
                        if (vs9Var != null) {
                            vs9Var.e(false);
                        }
                        vl0 vl0Var2 = (vl0) arrayList4.get(i3);
                        vl0 vl0Var3 = (vl0) arrayList4.get(i2);
                        if (!ht9.E3(vl0Var2.b)) {
                            editable = "";
                        } else {
                            editable = ht9Var.X4(vl0Var2);
                        }
                        Editable editable2 = str2;
                        if (ht9.E3(vl0Var3.b)) {
                            editable2 = ht9Var.X4(vl0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(ys9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(ys9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        ht9.a3(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            dx9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new vl0(pageblockparagraph, vl0Var2.c, vl0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                vl0 vl0Var4 = (vl0) arrayList5.get(0);
                                if (ht9.E3(vl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) dx9.z(vl0Var4.b));
                                    dx9.b(vl0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    dx9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new vl0(pageblockparagraph2, vl0Var2.c, vl0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                vl0 vl0Var5 = (vl0) o40.h(1, arrayList5);
                                if (ht9.E3(vl0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(dx9.z(vl0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    dx9.b(vl0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    dx9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new vl0(pageblockparagraph3, vl0Var3.c, vl0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = ht9Var.s3;
                        if (richMessage2 == null) {
                            ht9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                ht9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                            ht9Var.E4((vl0) arrayList5.get(i4));
                        }
                        while (i2 >= i3) {
                            arrayList4.remove(i2);
                            i2--;
                        }
                        arrayList4.addAll(i3, arrayList5);
                        ht9Var.B4();
                        ht9Var.g3.O(false);
                        wr9 wr9Var2 = ht9Var.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        ht9Var.p3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            vl0Var = (vl0) o40.h(1, arrayList5);
                        }
                        ht9Var.post(new yc9(ys9Var, vl0Var, (byte) 22));
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((h92) obj2).a.K.Y1((TL_iv.RichMessage) obj);
                return;
            case 23:
                ((wf2) obj2).e.T = (String) obj;
                return;
            case 24:
                ji2 ji2Var = ((fi2) obj2).d;
                ji2Var.A1 = ((Integer) obj).intValue();
                bm.Y3(ji2Var.r0, ji2Var.c);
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
                    Z1 = null;
                } else {
                    Z1 = wi2Var.getMessagesController().Z1(Long.valueOf(wi2Var.I.bot_id));
                }
                wi2Var.N = Z1;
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
                a61 a61Var = wi2Var.w;
                if (a61Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    a61Var.i(tL_businessBotRecipients);
                }
                pmc pmcVar2 = wi2Var.c;
                if (pmcVar2 != null && (jmcVar2 = pmcVar2.g3) != null) {
                    jmcVar2.O(true);
                }
                wi2Var.a0(true);
                wi2Var.U = true;
                return;
            case 26:
                un2 un2Var = (un2) obj2;
                un2Var.k0.n.P = ((Float) obj).floatValue();
                tn2 tn2Var = un2Var.k0;
                sn2 sn2Var = tn2Var.d;
                if (sn2Var != null) {
                    sn2Var.setVolume(tn2Var.n.P);
                    return;
                }
                return;
            case 27:
                zp2 zp2Var = (zp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = zp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                zp2Var.n = arrayList8;
                pmc pmcVar3 = zp2Var.f;
                if (pmcVar3 != null) {
                    pmcVar3.g3.O(z3);
                    return;
                }
                return;
            case 28:
                ((qw2) obj2).c0((TL_account.TL_birthday) obj);
                return;
            default:
                ((f13) obj2).W0((Pair) obj);
                return;
        }
    }
}
