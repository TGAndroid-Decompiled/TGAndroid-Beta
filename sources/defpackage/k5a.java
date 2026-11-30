package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class k5a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public k5a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        String str;
        e S;
        String str2;
        byte b = this.a;
        TLRPC.PhotoSize photoSize = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                final u5a u5aVar = (u5a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (u5aVar.e2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u5aVar.e2);
                                if (gd2.V(u5aVar.S1)) {
                                    i8 = 2131751279;
                                } else {
                                    i8 = 2131751272;
                                }
                                String M0 = xd6.M0(i8, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M0;
                                idVar.U = hl.T2(xd6.a0(null, null, 2131751249, u5aVar.S1.title, jfc.k(user, true)));
                                alertDialog$Builder.j(xd6.M0(2131751253, null), new r0a(u5aVar, user, (byte) 3));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), new fd() {
                                    @Override
                                    public final void u(id idVar2, int i9) {
                                        byte b2 = r2;
                                        u5a u5aVar2 = u5aVar;
                                        switch (b2) {
                                            case 0:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    u5aVar2.dismiss();
                                                    S2.presentFragment(new nbc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            default:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                return;
                            }
                            return;
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(u5aVar.a).sendRequest(new TL_account.getPassword(), new yq8(u5aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (u5aVar.e2 != null && !wec.h(k5.a(u5aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new s66(5, u5aVar.a, null, u5aVar.e2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    u5aVar.dismiss();
                                    S3.presentFragment(new y0c(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.s0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    jj.e0(tL_error, S4, gd2.V(u5aVar.S1), gd2.Y(u5aVar.S1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.s0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u5aVar.e2);
                            alertDialog$Builder2.a.S = xd6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(u5aVar.e2);
                            linearLayout.setPadding(hl.M(24.0f), hl.M(2.0f), hl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(u5aVar.e2);
                            int i9 = xrb.j5;
                            vsb.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            if (xd6.a0) {
                                i = 5;
                            } else {
                                i = 3;
                            }
                            textView.setGravity(i | 48);
                            if (gd2.V(u5aVar.S1)) {
                                jl9.q(null, null, 2131751240, new Object[]{jfc.k(user, true)}, textView);
                            } else {
                                jl9.q(null, null, 2131751258, new Object[]{jfc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, rwe.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(u5aVar.e2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(u5aVar.e2);
                            imageView.setImageResource(2131231630);
                            if (xd6.a0) {
                                i2 = hl.M(11.0f);
                            } else {
                                i2 = 0;
                            }
                            int M3 = hl.M(9.0f);
                            if (xd6.a0) {
                                M = 0;
                            } else {
                                M = hl.M(11.0f);
                            }
                            imageView.setPadding(i2, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            vsb.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(u5aVar.e2);
                            vsb.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            if (xd6.a0) {
                                i3 = 5;
                            } else {
                                i3 = 3;
                            }
                            textView2.setGravity(i3 | 48);
                            textView2.setText(hl.T2(xd6.M0(2131751257, null)));
                            if (xd6.a0) {
                                linearLayout2.addView(textView2, rwe.o(-1, -2));
                                linearLayout2.addView(imageView, rwe.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, rwe.o(-2, -2));
                                linearLayout2.addView(textView2, rwe.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(u5aVar.e2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(u5aVar.e2);
                            imageView2.setImageResource(2131231630);
                            if (xd6.a0) {
                                i4 = hl.M(11.0f);
                            } else {
                                i4 = 0;
                            }
                            int M4 = hl.M(9.0f);
                            if (xd6.a0) {
                                M2 = 0;
                            } else {
                                M2 = hl.M(11.0f);
                            }
                            imageView2.setPadding(i4, M4, M2, 0);
                            vsb.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(u5aVar.e2);
                            vsb.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            if (xd6.a0) {
                                i5 = 5;
                            } else {
                                i5 = 3;
                            }
                            textView3.setGravity(i5 | 48);
                            textView3.setText(hl.T2(xd6.M0(2131751256, null)));
                            if (xd6.a0) {
                                linearLayout3.addView(textView3, rwe.o(-1, -2));
                                i6 = 5;
                                linearLayout3.addView(imageView2, rwe.r(-2, -2, 5));
                            } else {
                                i6 = 5;
                                linearLayout3.addView(imageView2, rwe.o(-2, -2));
                                linearLayout3.addView(textView3, rwe.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(xd6.M0(2131751248, null), new fd() {
                                    @Override
                                    public final void u(id idVar2, int i92) {
                                        byte b2 = r2;
                                        u5a u5aVar2 = u5aVar;
                                        switch (b2) {
                                            case 0:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u5aVar2.dismiss();
                                                    S22.presentFragment(new nbc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            default:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(xd6.M0(2131752562, null), new fd() {
                                    @Override
                                    public final void u(id idVar2, int i92) {
                                        byte b2 = r2;
                                        u5a u5aVar2 = u5aVar;
                                        switch (b2) {
                                            case 0:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u5aVar2.dismiss();
                                                    S22.presentFragment(new nbc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            default:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(u5aVar.e2);
                                vsb.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                if (xd6.a0) {
                                    i7 = i6;
                                } else {
                                    i7 = 3;
                                }
                                jl9.p(textView4, i7 | 48, null, 2131751255);
                                linearLayout.addView(textView4, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(xd6.M0(2131747550, null), new fd() {
                                    @Override
                                    public final void u(id idVar2, int i92) {
                                        byte b2 = r2;
                                        u5a u5aVar2 = u5aVar;
                                        switch (b2) {
                                            case 0:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u5aVar2.dismiss();
                                                    S22.presentFragment(new nbc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                            default:
                                                u5aVar2.c2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    return;
                } else if (tL_inputCheckPasswordSRP != null) {
                    zd zdVar = u5aVar.U1;
                    if (zdVar != null) {
                        zdVar.run();
                    }
                    u5aVar.dismiss();
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 1:
                kba kbaVar = (kba) obj6;
                String str3 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                z7b z7bVar = (z7b) obj;
                fba fbaVar = new fba(kbaVar);
                fbaVar.f = (String) obj5;
                fbaVar.e = str3;
                fbaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    dba dbaVar = (dba) arrayList.get(i10);
                    File file = new File(dbaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            fbaVar.h += length;
                            fbaVar.d.add(dbaVar);
                            fbaVar.a.put(dbaVar.a, dbaVar);
                            hashMap.put(dbaVar.a, fbaVar);
                        }
                    }
                    if (i10 == 0) {
                        hl.d3(new q0a(z7bVar, (byte) 15));
                        return;
                    }
                }
                hl.d3(new fs7(kbaVar, fbaVar, hashMap, str3, z7bVar, (byte) 22));
                return;
            case 2:
                kba kbaVar2 = (kba) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                a77 a77Var = (a77) obj4;
                File file2 = (File) obj3;
                vaa vaaVar = (vaa) obj2;
                String str4 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = a77Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(a77Var.k);
                    kbaVar2.getMessagesStorage().k1(arrayList2, false, true, false, 0, false, a77Var.r1 ? 1 : 0, 0L);
                    kbaVar2.getNotificationCenter().k(49, a77Var.k);
                    vaaVar.g = (TLRPC.PhotoSize) b00.g(1, tL_photo.sizes);
                    vaaVar.h = tL_photo;
                    vaaVar.l = null;
                    if (vaaVar.e == 4) {
                        vaaVar.p = true;
                        kbaVar2.L(vaaVar, vaaVar.x.indexOf(a77Var));
                        return;
                    }
                    kbaVar2.L(vaaVar, -1);
                    return;
                }
                if (g11.a) {
                    StringBuilder p = tn8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    ed4.d(p.toString());
                }
                vaaVar.c();
                return;
            case 3:
                kba kbaVar3 = (kba) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                vaa vaaVar2 = (vaa) obj3;
                String str5 = (String) obj2;
                a77 a77Var2 = (a77) obj;
                if (tLObject instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    tL_inputPhoto.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = tL_inputPhoto;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = tL_inputPhoto;
                    }
                    vaaVar2.j = null;
                    vaaVar2.i = null;
                    HashMap hashMap2 = vaaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = vaaVar2.x.indexOf(a77Var2);
                    ArrayList arrayList3 = vaaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) vaaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = vaaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) vaaVar2.E.get(str5 + "_t");
                        }
                    }
                    vaaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        vaaVar2.p = true;
                        kbaVar3.L(vaaVar2, indexOf);
                        return;
                    }
                    kbaVar3.s0(vaaVar2, false);
                    return;
                }
                vaaVar2.c();
                return;
            case 4:
                final sya syaVar = (sya) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                syaVar.getClass();
                if (tLObject2 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i11 = 0;
                    final long j = 0;
                    while (i11 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i11);
                        i11++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(syaVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(hl.M(23.0f), 0, hl.M(23.0f), 0);
                    TextView b2 = r4f.b(syaVar.getContext(), 16.0f, xrb.j5, false, null);
                    b2.setText(xd6.M0(2131749991, null));
                    linearLayout4.addView(b2, rwe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    fnb fnbVar = new fnb(syaVar.getContext(), syaVar.J0);
                    dnb b3 = fnbVar.b(charSequence);
                    b3.setFilled(true);
                    nta ntaVar = (nta) b3.getChildAt(0);
                    ntaVar.setTextSize(1, 12.0f);
                    ntaVar.setGravity(17);
                    linearLayout4.addView(fnbVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                    alertDialog$Builder3.a.S = xd6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(h3b.S0(xd6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new fd() {
                        @Override
                        public final void u(id idVar2, int i12) {
                            sya syaVar2 = sya.this;
                            syaVar2.getClass();
                            m01 g = idVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(syaVar2.a).sendRequest(tL_payments_sendStarsForm, new ci3(syaVar2, g, idVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    syaVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 5:
                sya syaVar2 = (sya) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                ty4[] ty4VarArr = (ty4[]) obj3;
                Long l = (Long) obj2;
                oq9 oq9Var = (oq9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    ef7.s1(syaVar2.a).j4(tL_users_userFull.users, false);
                    ef7.s1(syaVar2.a).c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        b00.v(xd6.a0(null, null, 2131743389, ig3.s(l.longValue())), new e31(ty4VarArr[0].c, syaVar2.J0), 2131624012, 36);
                        return;
                    } else {
                        oq9Var.run();
                        return;
                    }
                }
                w21 Z = syaVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 6:
                e1b e1bVar = (e1b) obj6;
                List list = (List) obj5;
                af2 af2Var = (af2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                gi0 gi0Var = (gi0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    hl.d3(new xza(af2Var, (byte) 0));
                    return;
                }
                ls8 ls8Var = (ls8) list.get(0);
                if (ls8Var.a() == null) {
                    hl.d3(new xza(af2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(e1bVar.a).sendRequest(tL_payments_canPurchaseStore, new mn0(ls8Var, gi0Var, (ggc) af2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((e1b) obj6).Y((a77) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new t62((ngc) obj, (byte) 5));
                return;
            case 8:
                e1b e1bVar2 = (e1b) obj6;
                Runnable runnable = (Runnable) obj5;
                a77 a77Var3 = (a77) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                ngc ngcVar = (ngc) obj;
                if (!e1bVar2.e) {
                    e1b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                e1bVar2.X(a77Var3, inputInvoice, tL_payments_paymentFormStars, runnable, ngcVar);
                return;
            case 9:
                e1b e1bVar3 = (e1b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                a77 a77Var4 = (a77) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                io1 io1Var = (io1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    e1bVar3.X(a77Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, io1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    e1b.c(str);
                }
                io1Var.run();
                return;
            case 10:
                t0b t0bVar = (t0b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                v0b v0bVar = (v0b) obj2;
                ngc ngcVar2 = (ngc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = t0bVar.b;
                int i12 = t0bVar.a;
                HashMap hashMap4 = t0bVar.h;
                ArrayList arrayList5 = t0bVar.e;
                t0bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    v0bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), v0bVar);
                    t0bVar.j();
                    lq7.f(i12).k(233, Long.valueOf(j2), t0bVar);
                    ngcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    e31.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                t0bVar.j();
                lq7.f(i12).k(233, Long.valueOf(j2), t0bVar);
                return;
            case 11:
                p8b p8bVar = (p8b) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView5 = (TextView) obj3;
                TextView textView6 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if ((tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    p8bVar.F0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), hl.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 12:
                s9b s9bVar = (s9b) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) s9bVar.e);
                sb.append("{");
                sb.append(s9bVar.d);
                sb.append("} preloadCache {");
                sb.append(z9b.k0(arrayList6));
                jl9.r("}", sb);
                ArrayList arrayList7 = s9bVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                s9bVar.t = false;
                int i14 = s9bVar.c;
                ef7.s1(i14).j4((ArrayList) obj3, true);
                ef7.s1(i14).c4((ArrayList) obj2, true);
                if (s9bVar.v) {
                    s9bVar.v = false;
                    s9bVar.y = null;
                    s9bVar.j();
                    return;
                }
                s9bVar.m.addAll(hashSet);
                s9bVar.k.clear();
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    s9bVar.t((a77) arrayList6.get(i15), true);
                }
                s9bVar.d(false);
                r9b r9bVar = s9bVar.y;
                if (r9bVar != null) {
                    r9bVar.a(0);
                    s9bVar.y = null;
                }
                lq7.f(i14).k(330, s9bVar);
                return;
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                return;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (z65) obj4, (String) obj3, (z65) obj2, (ggc) obj);
                return;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (ggc) obj);
                return;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                ef7 ef7Var = (ef7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                e1d e1dVar = (e1d) obj2;
                j52 j52Var = (j52) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    ef7Var.j4(tL_contacts_resolvedPeer.users, false);
                    ef7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ef7Var.X1(Long.valueOf(ig3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        e1dVar.run();
                        return;
                    }
                }
                j52Var.a(null);
                return;
        }
    }

    public k5a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
