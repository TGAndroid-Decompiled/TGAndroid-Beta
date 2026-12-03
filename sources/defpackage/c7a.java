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
public final class c7a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public c7a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
                final m7a m7aVar = (m7a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (m7aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m7aVar.a2);
                                if (ne2.V(m7aVar.O1)) {
                                    i8 = 2131751279;
                                } else {
                                    i8 = 2131751272;
                                }
                                String M0 = of6.M0(i8, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = ol.T2(of6.a0(null, null, 2131751249, m7aVar.O1.title, lhc.k(user, true)));
                                alertDialog$Builder.j(of6.M0(2131751253, null), new j2a(m7aVar, user, (byte) 3));
                                alertDialog$Builder.g(of6.M0(2131752562, null), new md() {
                                    @Override
                                    public final void n(pd pdVar2, int i9) {
                                        byte b2 = r2;
                                        m7a m7aVar2 = m7aVar;
                                        switch (b2) {
                                            case 0:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    m7aVar2.dismiss();
                                                    S2.presentFragment(new odc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                m7aVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(m7aVar.a).sendRequest(new TL_account.getPassword(), new ss8(m7aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (m7aVar.a2 != null && !xgc.h(k5.a(m7aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new i86(5, m7aVar.a, null, m7aVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    m7aVar.dismiss();
                                    S3.presentFragment(new z2c(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.t0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    qj.e0(tL_error, S4, ne2.V(m7aVar.O1), ne2.Y(m7aVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m7aVar.a2);
                            alertDialog$Builder2.a.S = of6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(m7aVar.a2);
                            linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(m7aVar.a2);
                            int i9 = wtb.j5;
                            uub.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            if (of6.a0) {
                                i = 5;
                            } else {
                                i = 3;
                            }
                            textView.setGravity(i | 48);
                            if (ne2.V(m7aVar.O1)) {
                                cn9.r(null, null, 2131751240, new Object[]{lhc.k(user, true)}, textView);
                            } else {
                                cn9.r(null, null, 2131751258, new Object[]{lhc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, sye.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(m7aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(m7aVar.a2);
                            imageView.setImageResource(2131231630);
                            if (of6.a0) {
                                i2 = ol.M(11.0f);
                            } else {
                                i2 = 0;
                            }
                            int M3 = ol.M(9.0f);
                            if (of6.a0) {
                                M = 0;
                            } else {
                                M = ol.M(11.0f);
                            }
                            imageView.setPadding(i2, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            uub.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(m7aVar.a2);
                            uub.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            if (of6.a0) {
                                i3 = 5;
                            } else {
                                i3 = 3;
                            }
                            textView2.setGravity(i3 | 48);
                            textView2.setText(ol.T2(of6.M0(2131751257, null)));
                            if (of6.a0) {
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, sye.o(-2, -2));
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(m7aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(m7aVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (of6.a0) {
                                i4 = ol.M(11.0f);
                            } else {
                                i4 = 0;
                            }
                            int M4 = ol.M(9.0f);
                            if (of6.a0) {
                                M2 = 0;
                            } else {
                                M2 = ol.M(11.0f);
                            }
                            imageView2.setPadding(i4, M4, M2, 0);
                            uub.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(m7aVar.a2);
                            uub.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            if (of6.a0) {
                                i5 = 5;
                            } else {
                                i5 = 3;
                            }
                            textView3.setGravity(i5 | 48);
                            textView3.setText(ol.T2(of6.M0(2131751256, null)));
                            if (of6.a0) {
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                                i6 = 5;
                                linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
                            } else {
                                i6 = 5;
                                linearLayout3.addView(imageView2, sye.o(-2, -2));
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(of6.M0(2131751248, null), new md() {
                                    @Override
                                    public final void n(pd pdVar2, int i92) {
                                        byte b2 = r2;
                                        m7a m7aVar2 = m7aVar;
                                        switch (b2) {
                                            case 0:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    m7aVar2.dismiss();
                                                    S22.presentFragment(new odc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(of6.M0(2131752562, null), new md() {
                                    @Override
                                    public final void n(pd pdVar2, int i92) {
                                        byte b2 = r2;
                                        m7a m7aVar2 = m7aVar;
                                        switch (b2) {
                                            case 0:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    m7aVar2.dismiss();
                                                    S22.presentFragment(new odc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(m7aVar.a2);
                                uub.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                if (of6.a0) {
                                    i7 = i6;
                                } else {
                                    i7 = 3;
                                }
                                cn9.q(textView4, i7 | 48, null, 2131751255);
                                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(of6.M0(2131747545, null), new md() {
                                    @Override
                                    public final void n(pd pdVar2, int i92) {
                                        byte b2 = r2;
                                        m7a m7aVar2 = m7aVar;
                                        switch (b2) {
                                            case 0:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    m7aVar2.dismiss();
                                                    S22.presentFragment(new odc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                m7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                m7aVar2.Y1.setLoading(false);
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
                    ge geVar = m7aVar.Q1;
                    if (geVar != null) {
                        geVar.run();
                    }
                    m7aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 1:
                cda cdaVar = (cda) obj6;
                String str3 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                x9b x9bVar = (x9b) obj;
                xca xcaVar = new xca(cdaVar);
                xcaVar.f = (String) obj5;
                xcaVar.e = str3;
                xcaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    vca vcaVar = (vca) arrayList.get(i10);
                    File file = new File(vcaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            xcaVar.h += length;
                            xcaVar.d.add(vcaVar);
                            xcaVar.a.put(vcaVar.a, vcaVar);
                            hashMap.put(vcaVar.a, xcaVar);
                        }
                    }
                    if (i10 == 0) {
                        ol.d3(new e1a(x9bVar, (byte) 18));
                        return;
                    }
                }
                ol.d3(new yt7(cdaVar, xcaVar, hashMap, str3, x9bVar, (byte) 22));
                return;
            case 2:
                cda cdaVar2 = (cda) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                s87 s87Var = (s87) obj4;
                File file2 = (File) obj3;
                oca ocaVar = (oca) obj2;
                String str4 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = s87Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s87Var.k);
                    cdaVar2.getMessagesStorage().k1(arrayList2, false, true, false, 0, false, s87Var.r1 ? 1 : 0, 0L);
                    cdaVar2.getNotificationCenter().k(49, s87Var.k);
                    ocaVar.g = (TLRPC.PhotoSize) z00.g(1, tL_photo.sizes);
                    ocaVar.h = tL_photo;
                    ocaVar.l = null;
                    if (ocaVar.e == 4) {
                        ocaVar.p = true;
                        cdaVar2.L(ocaVar, ocaVar.x.indexOf(s87Var));
                        return;
                    }
                    cdaVar2.L(ocaVar, -1);
                    return;
                }
                if (d21.a) {
                    StringBuilder p = np8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    ue4.d(p.toString());
                }
                ocaVar.c();
                return;
            case 3:
                cda cdaVar3 = (cda) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                oca ocaVar2 = (oca) obj3;
                String str5 = (String) obj2;
                s87 s87Var2 = (s87) obj;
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
                    ocaVar2.j = null;
                    ocaVar2.i = null;
                    HashMap hashMap2 = ocaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = ocaVar2.x.indexOf(s87Var2);
                    ArrayList arrayList3 = ocaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) ocaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = ocaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) ocaVar2.E.get(str5 + "_t");
                        }
                    }
                    ocaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        ocaVar2.p = true;
                        cdaVar3.L(ocaVar2, indexOf);
                        return;
                    }
                    cdaVar3.s0(ocaVar2, false);
                    return;
                }
                ocaVar2.c();
                return;
            case 4:
                final p0b p0bVar = (p0b) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                p0bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(p0bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
                    TextView b2 = t6f.b(p0bVar.getContext(), 16.0f, wtb.j5, false, null);
                    b2.setText(of6.M0(2131749991, null));
                    linearLayout4.addView(b2, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    dpb dpbVar = new dpb(p0bVar.getContext(), p0bVar.H0);
                    bpb b3 = dpbVar.b(charSequence);
                    b3.setFilled(true);
                    kva kvaVar = (kva) b3.getChildAt(0);
                    kvaVar.setTextSize(1, 12.0f);
                    kvaVar.setGravity(17);
                    linearLayout4.addView(dpbVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
                    alertDialog$Builder3.a.S = of6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(e5b.T0(of6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new md() {
                        @Override
                        public final void n(pd pdVar2, int i12) {
                            p0b p0bVar2 = p0b.this;
                            p0bVar2.getClass();
                            j11 g = pdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(p0bVar2.a).sendRequest(tL_payments_sendStarsForm, new oj3(p0bVar2, g, pdVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    p0bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 5:
                p0b p0bVar2 = (p0b) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                j05[] j05VarArr = (j05[]) obj3;
                Long l = (Long) obj2;
                hs9 hs9Var = (hs9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    yg7.s1(p0bVar2.a).i4(tL_users_userFull.users, false);
                    yg7.s1(p0bVar2.a).b4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        z00.v(of6.a0(null, null, 2131743383, uh3.s(l.longValue())), new b41(j05VarArr[0].c, p0bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        hs9Var.run();
                        return;
                    }
                }
                t31 Z = p0bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 6:
                b3b b3bVar = (b3b) obj6;
                List list = (List) obj5;
                gg2 gg2Var = (gg2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                ej0 ej0Var = (ej0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ol.d3(new u1b(gg2Var, (byte) 0));
                    return;
                }
                fu8 fu8Var = (fu8) list.get(0);
                if (fu8Var.a() == null) {
                    ol.d3(new u1b(gg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(b3bVar.a).sendRequest(tL_payments_canPurchaseStore, new jo0(fu8Var, ej0Var, (iic) gg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((b3b) obj6).Y((s87) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new a82((pic) obj, (byte) 5));
                return;
            case 8:
                b3b b3bVar2 = (b3b) obj6;
                Runnable runnable = (Runnable) obj5;
                s87 s87Var3 = (s87) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                pic picVar = (pic) obj;
                if (!b3bVar2.e) {
                    b3b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                b3bVar2.X(s87Var3, inputInvoice, tL_payments_paymentFormStars, runnable, picVar);
                return;
            case 9:
                b3b b3bVar3 = (b3b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                s87 s87Var4 = (s87) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                ap1 ap1Var = (ap1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    b3bVar3.X(s87Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, ap1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    b3b.c(str);
                }
                ap1Var.run();
                return;
            case 10:
                r2b r2bVar = (r2b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                s2b s2bVar = (s2b) obj2;
                pic picVar2 = (pic) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = r2bVar.b;
                int i12 = r2bVar.a;
                HashMap hashMap4 = r2bVar.h;
                ArrayList arrayList5 = r2bVar.e;
                r2bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    s2bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), s2bVar);
                    r2bVar.j();
                    ds7.f(i12).k(233, Long.valueOf(j2), r2bVar);
                    picVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    b41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                r2bVar.j();
                ds7.f(i12).k(233, Long.valueOf(j2), r2bVar);
                return;
            case 11:
                mab mabVar = (mab) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView5 = (TextView) obj3;
                TextView textView6 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if ((tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    mabVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), ol.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 12:
                pbb pbbVar = (pbb) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) pbbVar.e);
                sb.append("{");
                sb.append(pbbVar.d);
                sb.append("} preloadCache {");
                sb.append(wbb.k0(arrayList6));
                cn9.s("}", sb);
                ArrayList arrayList7 = pbbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                pbbVar.t = false;
                int i14 = pbbVar.c;
                yg7.s1(i14).i4((ArrayList) obj3, true);
                yg7.s1(i14).b4((ArrayList) obj2, true);
                if (pbbVar.v) {
                    pbbVar.v = false;
                    pbbVar.y = null;
                    pbbVar.j();
                    return;
                }
                pbbVar.m.addAll(hashSet);
                pbbVar.k.clear();
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    pbbVar.t((s87) arrayList6.get(i15), true);
                }
                pbbVar.d(false);
                obb obbVar = pbbVar.y;
                if (obbVar != null) {
                    obbVar.a(0);
                    pbbVar.y = null;
                }
                ds7.f(i14).k(330, pbbVar);
                return;
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                return;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (q85) obj4, (String) obj3, (q85) obj2, (iic) obj);
                return;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (iic) obj);
                return;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                yg7 yg7Var = (yg7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                g3d g3dVar = (g3d) obj2;
                o62 o62Var = (o62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    yg7Var.i4(tL_contacts_resolvedPeer.users, false);
                    yg7Var.b4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = yg7Var.X1(Long.valueOf(uh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        g3dVar.run();
                        return;
                    }
                }
                o62Var.a(null);
                return;
        }
    }

    public c7a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
