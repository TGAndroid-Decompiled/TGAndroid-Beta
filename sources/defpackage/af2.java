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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class af2 implements yjf {
    public final byte a;
    public final Object b;

    public af2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        agc agcVar;
        boolean z;
        kgf kgfVar;
        int[] iArr;
        String str;
        Editable editable;
        hub hubVar;
        s8d b2;
        knb knbVar;
        boolean z2;
        kgf kgfVar2;
        byte b = this.a;
        String str2 = "";
        hm0 hm0Var = null;
        jnb jnbVar = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gf2 gf2Var = (gf2) obj2;
                List<ftb> list = (List) obj;
                if (list != null) {
                    for (ftb ftbVar : list) {
                        gf2Var.e.put(ftbVar.gift.slug, new e14(gf2Var.currentAccount, ftbVar));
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
                pm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                Object[] objArr = (Object[]) obj;
                ((ze) obj2).run();
                return;
            case 3:
                l lVar = ((wx) obj2).O;
                if (((Integer) obj).intValue() - pm.n > pm.M(20.0f)) {
                    z3 = true;
                }
                lVar.s0 = z3;
                return;
            case 4:
                HashMap hashMap = ((eo0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                z77 z77Var = (z77) obj2;
                eqd eqdVar = (eqd) obj;
                mfc mfcVar = z77Var.k.media;
                if (mfcVar instanceof bgc) {
                    bgc bgcVar = (bgc) mfcVar;
                    agcVar = new agc();
                    agcVar.prize_description = bgcVar.prize_description;
                    agcVar.months = bgcVar.months;
                    agcVar.quantity = bgcVar.winners_count + bgcVar.unclaimed_count;
                    agcVar.only_new_subscribers = bgcVar.only_new_subscribers;
                    agcVar.until_date = bgcVar.until_date;
                    if ((bgcVar.flags & 32) != 0) {
                        agcVar.flags |= 32;
                        agcVar.stars = bgcVar.stars;
                    }
                } else {
                    agcVar = (agc) mfcVar;
                }
                agc agcVar2 = agcVar;
                long j = z77Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b3 = x3h.b(z77Var);
                    iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-z77Var.d1()));
                    if (O0 != null && gd2.V(O0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j31 j31Var = new j31(R.getParentActivity(), R.getResourceProvider());
                    if (eqdVar instanceof gqd) {
                        j31Var.g(2131623982, 30, 30, new String[0]);
                        j31Var.b.setText(rf6.M0(2131753326, null));
                    } else if (eqdVar instanceof fqd) {
                        if (((fqd) eqdVar).participating) {
                            j31Var.g(2131624029, 30, 30, new String[0]);
                            j31Var.b.setText(rf6.M0(2131753324, null));
                        } else {
                            j31Var.g(2131623982, 30, 30, new String[0]);
                            j31Var.b.setText(rf6.M0(2131753325, null));
                        }
                    }
                    j31Var.b.setSingleLine(false);
                    j31Var.b.setMaxLines(2);
                    a41 a41Var = new a41(R.getResourceProvider(), R.getParentActivity(), true);
                    a41Var.e(rf6.M0(2131748646, null));
                    a41Var.b = new sd7(eqdVar, z, b3, j, agcVar2, R);
                    j31Var.setButton(a41Var);
                    c41.g(R, j31Var, 2750).j();
                    return;
                }
                return;
            case 6:
                jq0 jq0Var = (jq0) obj2;
                ArrayList arrayList = jq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                pgf pgfVar = jq0Var.a;
                if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                    kgfVar.O(true);
                    return;
                }
                return;
            case 7:
                us0 us0Var = (us0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = us0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    us0Var.i(true);
                }
                pm.i3(new e20(us0Var, str3, (byte) 18), 120L);
                return;
            case 8:
                sw0 sw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                sw0Var.c(sb.toString());
                return;
            case 9:
                m51 m51Var = (m51) obj2;
                if (((Integer) obj).intValue() <= pm.M(20.0f)) {
                    z4 = false;
                }
                if (m51Var.J != z4) {
                    m51Var.J = z4;
                    if (!z4) {
                        m51Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((qc1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                lc1 lc1Var = ((uc1) obj2).f;
                lc1Var.setText(charSequence);
                lc1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((gd1) obj2).s0(((Long) obj).longValue());
                return;
            case 13:
                pm.h3(new p11((sh1) obj2, (osd) obj, (byte) 25));
                return;
            case 14:
                pm.h3(new xi1((gk1) obj2, (osd) obj, (byte) 1));
                return;
            case 15:
                gk4 gk4Var = (gk4) obj2;
                twf twfVar = (twf) obj;
                float f = ChatActivityEnterView.s9;
                if (twfVar != null) {
                    str = twfVar.a;
                    iArr = twfVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!gk4Var.b) {
                    gk4Var.b = true;
                    gk4Var.c = str;
                    gk4Var.e = iArr;
                    t85 t85Var = (t85) gk4Var.d;
                    gk4Var.d = null;
                    if (t85Var != null) {
                        t85Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((ywf) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((qwf) obj2).a((rn3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((c62) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                pm.e0(((n72) obj2).O, new un0((byte) 6));
                return;
            case 20:
                fm9 fm9Var = (fm9) obj2;
                trc trcVar = (trc) obj;
                int i = fm9Var.b;
                int i2 = fm9Var.a;
                om9 om9Var = fm9Var.e;
                if (trcVar != null) {
                    ArrayList arrayList3 = om9Var.w3;
                    ArrayList arrayList4 = om9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        dl9 dl9Var = om9Var.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        cm9 cm9Var = om9Var.y3;
                        if (cm9Var != null) {
                            cm9Var.e(false);
                        }
                        hm0 hm0Var2 = (hm0) arrayList4.get(i2);
                        hm0 hm0Var3 = (hm0) arrayList4.get(i);
                        if (!om9.F3(hm0Var2.b)) {
                            editable = "";
                        } else {
                            editable = om9Var.Y4(hm0Var2);
                        }
                        Editable editable2 = str2;
                        if (om9.F3(hm0Var3.b)) {
                            editable2 = om9Var.Y4(hm0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(fm9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(fm9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        om9.b3(arrayList5, trcVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            ?? tLObject = new TLObject();
                            cq9.b(tLObject, spannableStringBuilder3);
                            arrayList5.add(new hm0(tLObject, hm0Var2.c, hm0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                hm0 hm0Var4 = (hm0) arrayList5.get(0);
                                if (om9.F3(hm0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) cq9.z(hm0Var4.b));
                                    cq9.b(hm0Var4.b, spannableStringBuilder4);
                                } else {
                                    ?? tLObject2 = new TLObject();
                                    cq9.b(tLObject2, spannableStringBuilder);
                                    arrayList5.add(0, new hm0(tLObject2, hm0Var2.c, hm0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                hm0 hm0Var5 = (hm0) c50.g(1, arrayList5);
                                if (om9.F3(hm0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(cq9.z(hm0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    cq9.b(hm0Var5.b, spannableStringBuilder5);
                                } else {
                                    ?? tLObject3 = new TLObject();
                                    cq9.b(tLObject3, spannableStringBuilder2);
                                    arrayList5.add(new hm0(tLObject3, hm0Var3.c, hm0Var3.d));
                                }
                            }
                        }
                        trc trcVar2 = om9Var.v3;
                        if (trcVar2 == null) {
                            om9Var.v3 = trcVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = trcVar.photos;
                            if (arrayList6 != null) {
                                trcVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = trcVar.documents;
                            if (arrayList7 != null) {
                                om9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            om9Var.F4((hm0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        om9Var.C4();
                        om9Var.j3.O(false);
                        dl9 dl9Var2 = om9Var.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                        }
                        om9Var.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            hm0Var = (hm0) c50.g(1, arrayList5);
                        }
                        om9Var.post(new cj9(fm9Var, hm0Var, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((b82) ((jt2) obj2).b).N.Z1((trc) obj);
                return;
            case 22:
                ((be2) obj2).e.W = (String) obj;
                return;
            case 23:
                ig2 ig2Var = ((eg2) obj2).d;
                ig2Var.D1 = ((Integer) obj).intValue();
                pm.Z3(ig2Var.u0, ig2Var.c);
                return;
            case 24:
                vg2 vg2Var = (vg2) obj2;
                aed aedVar = (aed) obj;
                vg2Var.K = aedVar;
                if (aedVar != null && !aedVar.connected_bots.isEmpty()) {
                    hubVar = vg2Var.K.connected_bots.get(0);
                } else {
                    hubVar = null;
                }
                vg2Var.L = hubVar;
                if (hubVar == null) {
                    b2 = null;
                } else {
                    b2 = vg2Var.getMessagesController().b2(Long.valueOf(vg2Var.L.bot_id));
                }
                vg2Var.Q = b2;
                hub hubVar2 = vg2Var.L;
                if (hubVar2 != null) {
                    knb knbVar2 = hubVar2.rights;
                    ?? tLObject4 = new TLObject();
                    tLObject4.reply = knbVar2.reply;
                    tLObject4.read_messages = knbVar2.read_messages;
                    tLObject4.delete_sent_messages = knbVar2.delete_sent_messages;
                    tLObject4.delete_received_messages = knbVar2.delete_received_messages;
                    tLObject4.edit_name = knbVar2.edit_name;
                    tLObject4.edit_bio = knbVar2.edit_bio;
                    tLObject4.edit_profile_photo = knbVar2.edit_profile_photo;
                    tLObject4.edit_username = knbVar2.edit_username;
                    tLObject4.view_gifts = knbVar2.view_gifts;
                    tLObject4.sell_gifts = knbVar2.sell_gifts;
                    tLObject4.change_gift_settings = knbVar2.change_gift_settings;
                    tLObject4.transfer_and_upgrade_gifts = knbVar2.transfer_and_upgrade_gifts;
                    tLObject4.transfer_stars = knbVar2.transfer_stars;
                    tLObject4.manage_stories = knbVar2.manage_stories;
                    knbVar = tLObject4;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.reply = true;
                    tLObject5.read_messages = true;
                    tLObject5.delete_sent_messages = true;
                    tLObject5.delete_received_messages = true;
                    knbVar = tLObject5;
                }
                vg2Var.N = knbVar;
                hub hubVar3 = vg2Var.L;
                if (hubVar3 != null) {
                    z2 = hubVar3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                vg2Var.M = z2;
                z51 z51Var = vg2Var.w;
                if (z51Var != null) {
                    if (hubVar3 != null) {
                        jnbVar = hubVar3.recipients;
                    }
                    z51Var.i(jnbVar);
                }
                pgf pgfVar2 = vg2Var.c;
                if (pgfVar2 != null && (kgfVar2 = pgfVar2.j3) != null) {
                    kgfVar2.O(true);
                }
                vg2Var.f0(true);
                vg2Var.X = true;
                return;
            case 25:
                rl2 rl2Var = (rl2) obj2;
                rl2Var.n0.n.P = ((Float) obj).floatValue();
                ql2 ql2Var = rl2Var.n0;
                bx bxVar = ql2Var.d;
                if (bxVar != null) {
                    bxVar.setVolume(ql2Var.n.P);
                    return;
                }
                return;
            case 26:
                zn2 zn2Var = (zn2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = zn2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                zn2Var.n = arrayList8;
                pgf pgfVar3 = zn2Var.f;
                if (pgfVar3 != null) {
                    pgfVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((nu2) obj2).j0((elb) obj);
                return;
            case 28:
                ((zy2) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((hh3) obj2).j0(true);
                return;
        }
    }
}
