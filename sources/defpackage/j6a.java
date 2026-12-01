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
public final class j6a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
                final t6a t6aVar = (t6a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (t6aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(t6aVar.a2);
                                if (ae2.V(t6aVar.O1)) {
                                    i8 = 2131751279;
                                } else {
                                    i8 = 2131751272;
                                }
                                String M0 = ue6.M0(i8, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = gl.T2(ue6.a0(null, null, 2131751249, t6aVar.O1.title, lgc.k(user, true)));
                                alertDialog$Builder.j(ue6.M0(2131751253, null), new q1a(t6aVar, user, (byte) 3));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new ed() {
                                    @Override
                                    public final void r(hd hdVar2, int i9) {
                                        byte b2 = r2;
                                        t6a t6aVar2 = t6aVar;
                                        switch (b2) {
                                            case 0:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    t6aVar2.dismiss();
                                                    S2.presentFragment(new pcc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                t6aVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(t6aVar.a).sendRequest(new TL_account.getPassword(), new zr8(t6aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (t6aVar.a2 != null && !yfc.h(k5.a(t6aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new o76(5, t6aVar.a, null, t6aVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    t6aVar.dismiss();
                                    S3.presentFragment(new c2c(1));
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
                                    ij.e0(tL_error, S4, ae2.V(t6aVar.O1), ae2.Y(t6aVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.s0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(t6aVar.a2);
                            alertDialog$Builder2.a.S = ue6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(t6aVar.a2);
                            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(t6aVar.a2);
                            int i9 = zsb.j5;
                            xtb.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            if (ue6.a0) {
                                i = 5;
                            } else {
                                i = 3;
                            }
                            textView.setGravity(i | 48);
                            if (ae2.V(t6aVar.O1)) {
                                jm9.q(null, null, 2131751240, new Object[]{lgc.k(user, true)}, textView);
                            } else {
                                jm9.q(null, null, 2131751258, new Object[]{lgc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, rxe.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(t6aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, rxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(t6aVar.a2);
                            imageView.setImageResource(2131231630);
                            if (ue6.a0) {
                                i2 = gl.M(11.0f);
                            } else {
                                i2 = 0;
                            }
                            int M3 = gl.M(9.0f);
                            if (ue6.a0) {
                                M = 0;
                            } else {
                                M = gl.M(11.0f);
                            }
                            imageView.setPadding(i2, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            xtb.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(t6aVar.a2);
                            xtb.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            if (ue6.a0) {
                                i3 = 5;
                            } else {
                                i3 = 3;
                            }
                            textView2.setGravity(i3 | 48);
                            textView2.setText(gl.T2(ue6.M0(2131751257, null)));
                            if (ue6.a0) {
                                linearLayout2.addView(textView2, rxe.o(-1, -2));
                                linearLayout2.addView(imageView, rxe.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, rxe.o(-2, -2));
                                linearLayout2.addView(textView2, rxe.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(t6aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, rxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(t6aVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (ue6.a0) {
                                i4 = gl.M(11.0f);
                            } else {
                                i4 = 0;
                            }
                            int M4 = gl.M(9.0f);
                            if (ue6.a0) {
                                M2 = 0;
                            } else {
                                M2 = gl.M(11.0f);
                            }
                            imageView2.setPadding(i4, M4, M2, 0);
                            xtb.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(t6aVar.a2);
                            xtb.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            if (ue6.a0) {
                                i5 = 5;
                            } else {
                                i5 = 3;
                            }
                            textView3.setGravity(i5 | 48);
                            textView3.setText(gl.T2(ue6.M0(2131751256, null)));
                            if (ue6.a0) {
                                linearLayout3.addView(textView3, rxe.o(-1, -2));
                                i6 = 5;
                                linearLayout3.addView(imageView2, rxe.r(-2, -2, 5));
                            } else {
                                i6 = 5;
                                linearLayout3.addView(imageView2, rxe.o(-2, -2));
                                linearLayout3.addView(textView3, rxe.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(ue6.M0(2131751248, null), new ed() {
                                    @Override
                                    public final void r(hd hdVar2, int i92) {
                                        byte b2 = r2;
                                        t6a t6aVar2 = t6aVar;
                                        switch (b2) {
                                            case 0:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    t6aVar2.dismiss();
                                                    S22.presentFragment(new pcc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), new ed() {
                                    @Override
                                    public final void r(hd hdVar2, int i92) {
                                        byte b2 = r2;
                                        t6a t6aVar2 = t6aVar;
                                        switch (b2) {
                                            case 0:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    t6aVar2.dismiss();
                                                    S22.presentFragment(new pcc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(t6aVar.a2);
                                xtb.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                if (ue6.a0) {
                                    i7 = i6;
                                } else {
                                    i7 = 3;
                                }
                                jm9.p(textView4, i7 | 48, null, 2131751255);
                                linearLayout.addView(textView4, rxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ue6.M0(2131747550, null), new ed() {
                                    @Override
                                    public final void r(hd hdVar2, int i92) {
                                        byte b2 = r2;
                                        t6a t6aVar2 = t6aVar;
                                        switch (b2) {
                                            case 0:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    t6aVar2.dismiss();
                                                    S22.presentFragment(new pcc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                t6aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                t6aVar2.Y1.setLoading(false);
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
                    yd ydVar = t6aVar.Q1;
                    if (ydVar != null) {
                        ydVar.run();
                    }
                    t6aVar.dismiss();
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 1:
                kca kcaVar = (kca) obj6;
                String str3 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                b9b b9bVar = (b9b) obj;
                fca fcaVar = new fca(kcaVar);
                fcaVar.f = (String) obj5;
                fcaVar.e = str3;
                fcaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    dca dcaVar = (dca) arrayList.get(i10);
                    File file = new File(dcaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            fcaVar.h += length;
                            fcaVar.d.add(dcaVar);
                            fcaVar.a.put(dcaVar.a, dcaVar);
                            hashMap.put(dcaVar.a, fcaVar);
                        }
                    }
                    if (i10 == 0) {
                        gl.d3(new j0a(b9bVar, (byte) 19));
                        return;
                    }
                }
                gl.d3(new ft7(kcaVar, fcaVar, hashMap, str3, b9bVar, (byte) 22));
                return;
            case 2:
                kca kcaVar2 = (kca) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                z77 z77Var = (z77) obj4;
                File file2 = (File) obj3;
                vba vbaVar = (vba) obj2;
                String str4 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = z77Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(z77Var.k);
                    kcaVar2.getMessagesStorage().k1(arrayList2, false, true, false, 0, false, z77Var.r1 ? 1 : 0, 0L);
                    kcaVar2.getNotificationCenter().k(49, z77Var.k);
                    vbaVar.g = (TLRPC.PhotoSize) m00.g(1, tL_photo.sizes);
                    vbaVar.h = tL_photo;
                    vbaVar.l = null;
                    if (vbaVar.e == 4) {
                        vbaVar.p = true;
                        kcaVar2.L(vbaVar, vbaVar.x.indexOf(z77Var));
                        return;
                    }
                    kcaVar2.L(vbaVar, -1);
                    return;
                }
                if (r11.a) {
                    StringBuilder p = vo8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    zd4.d(p.toString());
                }
                vbaVar.c();
                return;
            case 3:
                kca kcaVar3 = (kca) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                vba vbaVar2 = (vba) obj3;
                String str5 = (String) obj2;
                z77 z77Var2 = (z77) obj;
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
                    vbaVar2.j = null;
                    vbaVar2.i = null;
                    HashMap hashMap2 = vbaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = vbaVar2.x.indexOf(z77Var2);
                    ArrayList arrayList3 = vbaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) vbaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = vbaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) vbaVar2.E.get(str5 + "_t");
                        }
                    }
                    vbaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        vbaVar2.p = true;
                        kcaVar3.L(vbaVar2, indexOf);
                        return;
                    }
                    kcaVar3.s0(vbaVar2, false);
                    return;
                }
                vbaVar2.c();
                return;
            case 4:
                final tza tzaVar = (tza) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                tzaVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(tzaVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                    TextView b2 = r5f.b(tzaVar.getContext(), 16.0f, zsb.j5, false, null);
                    b2.setText(ue6.M0(2131749991, null));
                    linearLayout4.addView(b2, rxe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    hob hobVar = new hob(tzaVar.getContext(), tzaVar.H0);
                    fob b3 = hobVar.b(charSequence);
                    b3.setFilled(true);
                    oua ouaVar = (oua) b3.getChildAt(0);
                    ouaVar.setTextSize(1, 12.0f);
                    ouaVar.setGravity(17);
                    linearLayout4.addView(hobVar, rxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, tzaVar.H0, tzaVar.getContext());
                    alertDialog$Builder3.a.S = ue6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(i4b.S0(ue6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new ed() {
                        @Override
                        public final void r(hd hdVar2, int i12) {
                            tza tzaVar2 = tza.this;
                            tzaVar2.getClass();
                            x01 g = hdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(tzaVar2.a).sendRequest(tL_payments_sendStarsForm, new vi3(tzaVar2, g, hdVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    tzaVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 5:
                tza tzaVar2 = (tza) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                pz4[] pz4VarArr = (pz4[]) obj3;
                Long l = (Long) obj2;
                ls9 ls9Var = (ls9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    fg7.s1(tzaVar2.a).j4(tL_users_userFull.users, false);
                    fg7.s1(tzaVar2.a).c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        m00.v(ue6.a0(null, null, 2131743389, bh3.s(l.longValue())), new p31(pz4VarArr[0].c, tzaVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        ls9Var.run();
                        return;
                    }
                }
                h31 Z = tzaVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 6:
                f2b f2bVar = (f2b) obj6;
                List list = (List) obj5;
                tf2 tf2Var = (tf2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                ri0 ri0Var = (ri0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    gl.d3(new y0b(tf2Var, (byte) 0));
                    return;
                }
                lt8 lt8Var = (lt8) list.get(0);
                if (lt8Var.a() == null) {
                    gl.d3(new y0b(tf2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(f2bVar.a).sendRequest(tL_payments_canPurchaseStore, new xn0(lt8Var, ri0Var, (ihc) tf2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((f2b) obj6).Y((z77) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new n72((phc) obj, (byte) 5));
                return;
            case 8:
                f2b f2bVar2 = (f2b) obj6;
                Runnable runnable = (Runnable) obj5;
                z77 z77Var3 = (z77) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                phc phcVar = (phc) obj;
                if (!f2bVar2.e) {
                    f2b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                f2bVar2.X(z77Var3, inputInvoice, tL_payments_paymentFormStars, runnable, phcVar);
                return;
            case 9:
                f2b f2bVar3 = (f2b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                z77 z77Var4 = (z77) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                no1 no1Var = (no1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    f2bVar3.X(z77Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, no1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    f2b.c(str);
                }
                no1Var.run();
                return;
            case 10:
                u1b u1bVar = (u1b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                w1b w1bVar = (w1b) obj2;
                phc phcVar2 = (phc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = u1bVar.b;
                int i12 = u1bVar.a;
                HashMap hashMap4 = u1bVar.h;
                ArrayList arrayList5 = u1bVar.e;
                u1bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    w1bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), w1bVar);
                    u1bVar.j();
                    kr7.f(i12).k(233, Long.valueOf(j2), u1bVar);
                    phcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    p31.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                u1bVar.j();
                kr7.f(i12).k(233, Long.valueOf(j2), u1bVar);
                return;
            case 11:
                q9b q9bVar = (q9b) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView5 = (TextView) obj3;
                TextView textView6 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if ((tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    q9bVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), gl.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 12:
                tab tabVar = (tab) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) tabVar.e);
                sb.append("{");
                sb.append(tabVar.d);
                sb.append("} preloadCache {");
                sb.append(abb.k0(arrayList6));
                jm9.r("}", sb);
                ArrayList arrayList7 = tabVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                tabVar.t = false;
                int i14 = tabVar.c;
                fg7.s1(i14).j4((ArrayList) obj3, true);
                fg7.s1(i14).c4((ArrayList) obj2, true);
                if (tabVar.v) {
                    tabVar.v = false;
                    tabVar.y = null;
                    tabVar.j();
                    return;
                }
                tabVar.m.addAll(hashSet);
                tabVar.k.clear();
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    tabVar.t((z77) arrayList6.get(i15), true);
                }
                tabVar.d(false);
                sab sabVar = tabVar.y;
                if (sabVar != null) {
                    sabVar.a(0);
                    tabVar.y = null;
                }
                kr7.f(i14).k(330, tabVar);
                return;
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                return;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (w75) obj4, (String) obj3, (w75) obj2, (ihc) obj);
                return;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (ihc) obj);
                return;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                fg7 fg7Var = (fg7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                e2d e2dVar = (e2d) obj2;
                b62 b62Var = (b62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    fg7Var.j4(tL_contacts_resolvedPeer.users, false);
                    fg7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = fg7Var.X1(Long.valueOf(bh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        e2dVar.run();
                        return;
                    }
                }
                b62Var.a(null);
                return;
        }
    }

    public j6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
