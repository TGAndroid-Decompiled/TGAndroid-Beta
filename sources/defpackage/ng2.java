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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class ng2 implements ubf {
    public final byte a;
    public final Object b;

    public ng2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        f8f f8fVar;
        int[] iArr;
        String str;
        Editable editable;
        xzb xzbVar;
        k2d b2;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        f8f f8fVar2;
        byte b = this.a;
        String str2 = "";
        nm0 nm0Var = null;
        dub dubVar = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tg2 tg2Var = (tg2) obj2;
                List<ezb> list = (List) obj;
                if (list != null) {
                    for (ezb ezbVar : list) {
                        tg2Var.e.put(ezbVar.gift.slug, new y24(tg2Var.currentAccount, ezbVar));
                    }
                    return;
                }
                return;
            case 1:
                w7 w7Var = (w7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = w7Var.J;
                w7Var.d0 = false;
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
                int[] iArr2 = w7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
                w7Var.h.setLocalMatrix(w7Var.n);
                paint.setShader(w7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                return;
            case 2:
                Object[] objArr = (Object[]) obj;
                ((xe) obj2).run();
                return;
            case 3:
                l lVar = ((ay) obj2).O;
                if (((Integer) obj).intValue() - nm.n > nm.M(20.0f)) {
                    z3 = true;
                }
                lVar.s0 = z3;
                return;
            case 4:
                HashMap hashMap = ((ko0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                dc7 dc7Var = (dc7) obj2;
                phd phdVar = (phd) obj;
                TLRPC.MessageMedia messageMedia = dc7Var.k.media;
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
                long j = dc7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b3 = xo0.b(dc7Var);
                    bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-dc7Var.d1()));
                    if (O0 != null && qe2.V(O0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v31 v31Var = new v31(R.getParentActivity(), R.getResourceProvider());
                    if (phdVar instanceof rhd) {
                        v31Var.g(2131623982, 30, 30, new String[0]);
                        v31Var.b.setText(fj6.M0(2131753326, null));
                    } else if (phdVar instanceof qhd) {
                        if (((qhd) phdVar).participating) {
                            v31Var.g(2131624029, 30, 30, new String[0]);
                            v31Var.b.setText(fj6.M0(2131753324, null));
                        } else {
                            v31Var.g(2131623982, 30, 30, new String[0]);
                            v31Var.b.setText(fj6.M0(2131753325, null));
                        }
                    }
                    v31Var.b.setSingleLine(false);
                    v31Var.b.setMaxLines(2);
                    m41 m41Var = new m41(R.getResourceProvider(), R.getParentActivity(), true);
                    m41Var.e(fj6.M0(2131748646, null));
                    m41Var.b = new li7(phdVar, z, b3, j, tL_messageMediaGiveaway2, R);
                    v31Var.setButton(m41Var);
                    o41.g(R, v31Var, 2750).j();
                    return;
                }
                return;
            case 6:
                rq0 rq0Var = (rq0) obj2;
                ArrayList arrayList = rq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                l8f l8fVar = rq0Var.a;
                if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
                    f8fVar.O(true);
                    return;
                }
                return;
            case 7:
                ft0 ft0Var = (ft0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = ft0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    ft0Var.i(true);
                }
                nm.i3(new j20(ft0Var, str3, (byte) 18), 120L);
                return;
            case 8:
                dx0 dx0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                dx0Var.c(sb.toString());
                return;
            case 9:
                y51 y51Var = (y51) obj2;
                if (((Integer) obj).intValue() <= nm.M(20.0f)) {
                    z4 = false;
                }
                if (y51Var.J != z4) {
                    y51Var.J = z4;
                    if (!z4) {
                        y51Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((fd1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                ad1 ad1Var = ((jd1) obj2).f;
                ad1Var.setText(charSequence);
                ad1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((vd1) obj2).L0(((Long) obj).longValue());
                return;
            case 13:
                nm.h3(new a21((hi1) obj2, (ujd) obj, (byte) 25));
                return;
            case 14:
                nm.h3(new oj1((zk1) obj2, (ujd) obj, (byte) 1));
                return;
            case 15:
                tm4 tm4Var = (tm4) obj2;
                qof qofVar = (qof) obj;
                float f = ChatActivityEnterView.s9;
                if (qofVar != null) {
                    str = qofVar.a;
                    iArr = qofVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!tm4Var.b) {
                    tm4Var.b = true;
                    tm4Var.c = str;
                    tm4Var.e = iArr;
                    nb5 nb5Var = (nb5) tm4Var.d;
                    tm4Var.d = null;
                    if (nb5Var != null) {
                        nb5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((vof) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((nof) obj2).a((hp3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((h72) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                nm.e0(((u82) obj2).O, new ao0((byte) 6));
                return;
            case 20:
                wr9 wr9Var = (wr9) obj2;
                qoc qocVar = (qoc) obj;
                int i = wr9Var.b;
                int i2 = wr9Var.a;
                fs9 fs9Var = wr9Var.e;
                if (qocVar != null) {
                    ArrayList arrayList3 = fs9Var.w3;
                    ArrayList arrayList4 = fs9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        uq9 uq9Var = fs9Var.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                        }
                        tr9 tr9Var = fs9Var.y3;
                        if (tr9Var != null) {
                            tr9Var.e(false);
                        }
                        nm0 nm0Var2 = (nm0) arrayList4.get(i2);
                        nm0 nm0Var3 = (nm0) arrayList4.get(i);
                        if (!fs9.F3(nm0Var2.b)) {
                            editable = "";
                        } else {
                            editable = fs9Var.Y4(nm0Var2);
                        }
                        Editable editable2 = str2;
                        if (fs9.F3(nm0Var3.b)) {
                            editable2 = fs9Var.Y4(nm0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(wr9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(wr9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        fs9.b3(arrayList5, qocVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            bw9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new nm0(pageblockparagraph, nm0Var2.c, nm0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                nm0 nm0Var4 = (nm0) arrayList5.get(0);
                                if (fs9.F3(nm0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) bw9.z(nm0Var4.b));
                                    bw9.b(nm0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    bw9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new nm0(pageblockparagraph2, nm0Var2.c, nm0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                nm0 nm0Var5 = (nm0) h50.g(1, arrayList5);
                                if (fs9.F3(nm0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(bw9.z(nm0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    bw9.b(nm0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    bw9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new nm0(pageblockparagraph3, nm0Var3.c, nm0Var3.d));
                                }
                            }
                        }
                        qoc qocVar2 = fs9Var.v3;
                        if (qocVar2 == null) {
                            fs9Var.v3 = qocVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = qocVar.photos;
                            if (arrayList6 != null) {
                                qocVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = qocVar.documents;
                            if (arrayList7 != null) {
                                fs9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            fs9Var.F4((nm0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        fs9Var.C4();
                        fs9Var.j3.O(false);
                        uq9 uq9Var2 = fs9Var.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                        }
                        fs9Var.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            nm0Var = (nm0) h50.g(1, arrayList5);
                        }
                        fs9Var.post(new po9(wr9Var, nm0Var, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((i92) ((kq6) obj2).b).N.Z1((qoc) obj);
                return;
            case 22:
                ((lf2) obj2).e.W = (String) obj;
                return;
            case 23:
                vh2 vh2Var = ((rh2) obj2).d;
                vh2Var.D1 = ((Integer) obj).intValue();
                nm.Z3(vh2Var.u0, vh2Var.c);
                return;
            case 24:
                ii2 ii2Var = (ii2) obj2;
                y5d y5dVar = (y5d) obj;
                ii2Var.K = y5dVar;
                if (y5dVar != null && !y5dVar.connected_bots.isEmpty()) {
                    xzbVar = ii2Var.K.connected_bots.get(0);
                } else {
                    xzbVar = null;
                }
                ii2Var.L = xzbVar;
                if (xzbVar == null) {
                    b2 = null;
                } else {
                    b2 = ii2Var.getMessagesController().b2(Long.valueOf(ii2Var.L.bot_id));
                }
                ii2Var.Q = b2;
                xzb xzbVar2 = ii2Var.L;
                if (xzbVar2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(xzbVar2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                ii2Var.N = makeDefault;
                xzb xzbVar3 = ii2Var.L;
                if (xzbVar3 != null) {
                    z2 = xzbVar3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                ii2Var.M = z2;
                l61 l61Var = ii2Var.w;
                if (l61Var != null) {
                    if (xzbVar3 != null) {
                        dubVar = xzbVar3.recipients;
                    }
                    l61Var.i(dubVar);
                }
                l8f l8fVar2 = ii2Var.c;
                if (l8fVar2 != null && (f8fVar2 = l8fVar2.j3) != null) {
                    f8fVar2.O(true);
                }
                ii2Var.i0(true);
                ii2Var.X = true;
                return;
            case 25:
                fn2 fn2Var = (fn2) obj2;
                fn2Var.n0.n.P = ((Float) obj).floatValue();
                en2 en2Var = fn2Var.n0;
                dn2 dn2Var = en2Var.d;
                if (dn2Var != null) {
                    dn2Var.setVolume(en2Var.n.P);
                    return;
                }
                return;
            case 26:
                np2 np2Var = (np2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = np2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                np2Var.n = arrayList8;
                l8f l8fVar3 = np2Var.f;
                if (l8fVar3 != null) {
                    l8fVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((cw2) obj2).k0((osb) obj);
                return;
            case 28:
                ((o03) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((yi3) obj2).l0(true);
                return;
        }
    }
}
