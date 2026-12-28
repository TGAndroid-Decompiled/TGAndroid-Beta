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
public final class mg2 implements d8f {
    public final byte a;
    public final Object b;

    public mg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        o4f o4fVar;
        int[] iArr;
        String str;
        Editable editable;
        pxb pxbVar;
        qzc b2;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        o4f o4fVar2;
        byte b = this.a;
        String str2 = "";
        nm0 nm0Var = null;
        vrb vrbVar = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sg2 sg2Var = (sg2) obj2;
                List<wwb> list = (List) obj;
                if (list != null) {
                    for (wwb wwbVar : list) {
                        sg2Var.e.put(wwbVar.gift.slug, new x24(sg2Var.currentAccount, wwbVar));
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
                xa7 xa7Var = (xa7) obj2;
                ved vedVar = (ved) obj;
                TLRPC.MessageMedia messageMedia = xa7Var.k.media;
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
                long j = xa7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b3 = xo0.b(xa7Var);
                    tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-xa7Var.d1()));
                    if (O0 != null && pe2.V(O0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u31 u31Var = new u31(R.getParentActivity(), R.getResourceProvider());
                    if (vedVar instanceof xed) {
                        u31Var.g(2131623982, 30, 30, new String[0]);
                        u31Var.b.setText(ki6.M0(2131753326, null));
                    } else if (vedVar instanceof wed) {
                        if (((wed) vedVar).participating) {
                            u31Var.g(2131624029, 30, 30, new String[0]);
                            u31Var.b.setText(ki6.M0(2131753324, null));
                        } else {
                            u31Var.g(2131623982, 30, 30, new String[0]);
                            u31Var.b.setText(ki6.M0(2131753325, null));
                        }
                    }
                    u31Var.b.setSingleLine(false);
                    u31Var.b.setMaxLines(2);
                    l41 l41Var = new l41(R.getResourceProvider(), R.getParentActivity(), true);
                    l41Var.e(ki6.M0(2131748649, null));
                    l41Var.b = new gh7(vedVar, z, b3, j, tL_messageMediaGiveaway2, R);
                    u31Var.setButton(l41Var);
                    n41.g(R, u31Var, 2750).j();
                    return;
                }
                return;
            case 6:
                rq0 rq0Var = (rq0) obj2;
                ArrayList arrayList = rq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                t4f t4fVar = rq0Var.a;
                if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                    o4fVar.O(true);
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
                cx0 cx0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                cx0Var.c(sb.toString());
                return;
            case 9:
                x51 x51Var = (x51) obj2;
                if (((Integer) obj).intValue() <= nm.M(20.0f)) {
                    z4 = false;
                }
                if (x51Var.J != z4) {
                    x51Var.J = z4;
                    if (!z4) {
                        x51Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((ed1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                zc1 zc1Var = ((id1) obj2).f;
                zc1Var.setText(charSequence);
                zc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((ud1) obj2).K0(((Long) obj).longValue());
                return;
            case 13:
                nm.h3(new z11((gi1) obj2, (ahd) obj, (byte) 25));
                return;
            case 14:
                nm.h3(new nj1((yk1) obj2, (ahd) obj, (byte) 1));
                return;
            case 15:
                sm4 sm4Var = (sm4) obj2;
                wkf wkfVar = (wkf) obj;
                float f = ChatActivityEnterView.s9;
                if (wkfVar != null) {
                    str = wkfVar.a;
                    iArr = wkfVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!sm4Var.b) {
                    sm4Var.b = true;
                    sm4Var.c = str;
                    sm4Var.e = iArr;
                    lb5 lb5Var = (lb5) sm4Var.d;
                    sm4Var.d = null;
                    if (lb5Var != null) {
                        lb5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((blf) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((tkf) obj2).a((gp3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((g72) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                nm.e0(((t82) obj2).O, new ao0((byte) 6));
                return;
            case 20:
                dq9 dq9Var = (dq9) obj2;
                ylc ylcVar = (ylc) obj;
                int i = dq9Var.b;
                int i2 = dq9Var.a;
                mq9 mq9Var = dq9Var.e;
                if (ylcVar != null) {
                    ArrayList arrayList3 = mq9Var.w3;
                    ArrayList arrayList4 = mq9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        bp9 bp9Var = mq9Var.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                        }
                        aq9 aq9Var = mq9Var.y3;
                        if (aq9Var != null) {
                            aq9Var.e(false);
                        }
                        nm0 nm0Var2 = (nm0) arrayList4.get(i2);
                        nm0 nm0Var3 = (nm0) arrayList4.get(i);
                        if (!mq9.F3(nm0Var2.b)) {
                            editable = "";
                        } else {
                            editable = mq9Var.Y4(nm0Var2);
                        }
                        Editable editable2 = str2;
                        if (mq9.F3(nm0Var3.b)) {
                            editable2 = mq9Var.Y4(nm0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(dq9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(dq9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        mq9.b3(arrayList5, ylcVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            hu9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new nm0(pageblockparagraph, nm0Var2.c, nm0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                nm0 nm0Var4 = (nm0) arrayList5.get(0);
                                if (mq9.F3(nm0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) hu9.z(nm0Var4.b));
                                    hu9.b(nm0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    hu9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new nm0(pageblockparagraph2, nm0Var2.c, nm0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                nm0 nm0Var5 = (nm0) h50.g(1, arrayList5);
                                if (mq9.F3(nm0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(hu9.z(nm0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    hu9.b(nm0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    hu9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new nm0(pageblockparagraph3, nm0Var3.c, nm0Var3.d));
                                }
                            }
                        }
                        ylc ylcVar2 = mq9Var.v3;
                        if (ylcVar2 == null) {
                            mq9Var.v3 = ylcVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = ylcVar.photos;
                            if (arrayList6 != null) {
                                ylcVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = ylcVar.documents;
                            if (arrayList7 != null) {
                                mq9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            mq9Var.F4((nm0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        mq9Var.C4();
                        mq9Var.j3.O(false);
                        bp9 bp9Var2 = mq9Var.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                        }
                        mq9Var.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            nm0Var = (nm0) h50.g(1, arrayList5);
                        }
                        mq9Var.post(new e89(dq9Var, nm0Var, (byte) 29));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((h92) ((pp6) obj2).b).N.Z1((ylc) obj);
                return;
            case 22:
                ((kf2) obj2).e.W = (String) obj;
                return;
            case 23:
                uh2 uh2Var = ((qh2) obj2).d;
                uh2Var.D1 = ((Integer) obj).intValue();
                nm.Z3(uh2Var.u0, uh2Var.c);
                return;
            case 24:
                hi2 hi2Var = (hi2) obj2;
                e3d e3dVar = (e3d) obj;
                hi2Var.K = e3dVar;
                if (e3dVar != null && !e3dVar.connected_bots.isEmpty()) {
                    pxbVar = hi2Var.K.connected_bots.get(0);
                } else {
                    pxbVar = null;
                }
                hi2Var.L = pxbVar;
                if (pxbVar == null) {
                    b2 = null;
                } else {
                    b2 = hi2Var.getMessagesController().b2(Long.valueOf(hi2Var.L.bot_id));
                }
                hi2Var.Q = b2;
                pxb pxbVar2 = hi2Var.L;
                if (pxbVar2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(pxbVar2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                hi2Var.N = makeDefault;
                pxb pxbVar3 = hi2Var.L;
                if (pxbVar3 != null) {
                    z2 = pxbVar3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                hi2Var.M = z2;
                k61 k61Var = hi2Var.w;
                if (k61Var != null) {
                    if (pxbVar3 != null) {
                        vrbVar = pxbVar3.recipients;
                    }
                    k61Var.i(vrbVar);
                }
                t4f t4fVar2 = hi2Var.c;
                if (t4fVar2 != null && (o4fVar2 = t4fVar2.j3) != null) {
                    o4fVar2.O(true);
                }
                hi2Var.i0(true);
                hi2Var.X = true;
                return;
            case 25:
                en2 en2Var = (en2) obj2;
                en2Var.n0.n.P = ((Float) obj).floatValue();
                dn2 dn2Var = en2Var.n0;
                cn2 cn2Var = dn2Var.d;
                if (cn2Var != null) {
                    cn2Var.setVolume(dn2Var.n.P);
                    return;
                }
                return;
            case 26:
                mp2 mp2Var = (mp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = mp2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                mp2Var.n = arrayList8;
                t4f t4fVar3 = mp2Var.f;
                if (t4fVar3 != null) {
                    t4fVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((bw2) obj2).k0((gqb) obj);
                return;
            case 28:
                ((m03) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((xi3) obj2).l0(true);
                return;
        }
    }
}
