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
public final class d7a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public d7a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
                final n7a n7aVar = (n7a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (n7aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(n7aVar.a2);
                                if (oe2.V(n7aVar.O1)) {
                                    i8 = 2131751279;
                                } else {
                                    i8 = 2131751272;
                                }
                                String M0 = qf6.M0(i8, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = pl.U2(qf6.a0(null, null, 2131751249, n7aVar.O1.title, mhc.k(user, true)));
                                alertDialog$Builder.j(qf6.M0(2131751253, null), new k2a(n7aVar, user, (byte) 3));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i9) {
                                        byte b2 = r2;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b2) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    n7aVar2.dismiss();
                                                    S2.presentFragment(new pdc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(n7aVar.a).sendRequest(new TL_account.getPassword(), new ts8(n7aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (n7aVar.a2 != null && !ygc.h(k5.a(n7aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new k86(5, n7aVar.a, null, n7aVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    n7aVar.dismiss();
                                    S3.presentFragment(new a3c(1));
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
                                    rj.e0(tL_error, S4, oe2.V(n7aVar.O1), oe2.Y(n7aVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(n7aVar.a2);
                            alertDialog$Builder2.a.S = qf6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(n7aVar.a2);
                            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(n7aVar.a2);
                            int i9 = wtb.j5;
                            uub.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            if (qf6.a0) {
                                i = 5;
                            } else {
                                i = 3;
                            }
                            textView.setGravity(i | 48);
                            if (oe2.V(n7aVar.O1)) {
                                ep9.q(null, null, 2131751240, new Object[]{mhc.k(user, true)}, textView);
                            } else {
                                ep9.q(null, null, 2131751258, new Object[]{mhc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, sye.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(n7aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(n7aVar.a2);
                            imageView.setImageResource(2131231630);
                            if (qf6.a0) {
                                i2 = pl.M(11.0f);
                            } else {
                                i2 = 0;
                            }
                            int M3 = pl.M(9.0f);
                            if (qf6.a0) {
                                M = 0;
                            } else {
                                M = pl.M(11.0f);
                            }
                            imageView.setPadding(i2, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            uub.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(n7aVar.a2);
                            uub.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            if (qf6.a0) {
                                i3 = 5;
                            } else {
                                i3 = 3;
                            }
                            textView2.setGravity(i3 | 48);
                            textView2.setText(pl.U2(qf6.M0(2131751257, null)));
                            if (qf6.a0) {
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, sye.o(-2, -2));
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(n7aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(n7aVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (qf6.a0) {
                                i4 = pl.M(11.0f);
                            } else {
                                i4 = 0;
                            }
                            int M4 = pl.M(9.0f);
                            if (qf6.a0) {
                                M2 = 0;
                            } else {
                                M2 = pl.M(11.0f);
                            }
                            imageView2.setPadding(i4, M4, M2, 0);
                            uub.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(n7aVar.a2);
                            uub.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            if (qf6.a0) {
                                i5 = 5;
                            } else {
                                i5 = 3;
                            }
                            textView3.setGravity(i5 | 48);
                            textView3.setText(pl.U2(qf6.M0(2131751256, null)));
                            if (qf6.a0) {
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                                i6 = 5;
                                linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
                            } else {
                                i6 = 5;
                                linearLayout3.addView(imageView2, sye.o(-2, -2));
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(qf6.M0(2131751248, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i92) {
                                        byte b2 = r2;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b2) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(qf6.M0(2131752562, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i92) {
                                        byte b2 = r2;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b2) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(n7aVar.a2);
                                uub.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                if (qf6.a0) {
                                    i7 = i6;
                                } else {
                                    i7 = 3;
                                }
                                ep9.p(textView4, i7 | 48, null, 2131751255);
                                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(qf6.M0(2131747545, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i92) {
                                        byte b2 = r2;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b2) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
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
                    he heVar = n7aVar.Q1;
                    if (heVar != null) {
                        heVar.run();
                    }
                    n7aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 1:
                dda ddaVar = (dda) obj6;
                String str3 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                y9b y9bVar = (y9b) obj;
                yca ycaVar = new yca(ddaVar);
                ycaVar.f = (String) obj5;
                ycaVar.e = str3;
                ycaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    wca wcaVar = (wca) arrayList.get(i10);
                    File file = new File(wcaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            ycaVar.h += length;
                            ycaVar.d.add(wcaVar);
                            ycaVar.a.put(wcaVar.a, wcaVar);
                            hashMap.put(wcaVar.a, ycaVar);
                        }
                    }
                    if (i10 == 0) {
                        pl.e3(new d1a(y9bVar, (byte) 19));
                        return;
                    }
                }
                pl.e3(new zt7(ddaVar, ycaVar, hashMap, str3, y9bVar, (byte) 22));
                return;
            case 2:
                dda ddaVar2 = (dda) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                u87 u87Var = (u87) obj4;
                File file2 = (File) obj3;
                pca pcaVar = (pca) obj2;
                String str4 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = u87Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(u87Var.k);
                    ddaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, u87Var.r1 ? 1 : 0, 0L);
                    ddaVar2.getNotificationCenter().k(49, u87Var.k);
                    pcaVar.g = (TLRPC.PhotoSize) a10.g(1, tL_photo.sizes);
                    pcaVar.h = tL_photo;
                    pcaVar.l = null;
                    if (pcaVar.e == 4) {
                        pcaVar.p = true;
                        ddaVar2.L(pcaVar, pcaVar.x.indexOf(u87Var));
                        return;
                    }
                    ddaVar2.L(pcaVar, -1);
                    return;
                }
                if (e21.a) {
                    StringBuilder p = op8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    ve4.d(p.toString());
                }
                pcaVar.c();
                return;
            case 3:
                dda ddaVar3 = (dda) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                pca pcaVar2 = (pca) obj3;
                String str5 = (String) obj2;
                u87 u87Var2 = (u87) obj;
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
                    pcaVar2.j = null;
                    pcaVar2.i = null;
                    HashMap hashMap2 = pcaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = pcaVar2.x.indexOf(u87Var2);
                    ArrayList arrayList3 = pcaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) pcaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = pcaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) pcaVar2.E.get(str5 + "_t");
                        }
                    }
                    pcaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        pcaVar2.p = true;
                        ddaVar3.L(pcaVar2, indexOf);
                        return;
                    }
                    ddaVar3.s0(pcaVar2, false);
                    return;
                }
                pcaVar2.c();
                return;
            case 4:
                final q0b q0bVar = (q0b) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                q0bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(q0bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
                    TextView b2 = t6f.b(q0bVar.getContext(), 16.0f, wtb.j5, false, null);
                    b2.setText(qf6.M0(2131749991, null));
                    linearLayout4.addView(b2, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    epb epbVar = new epb(q0bVar.getContext(), q0bVar.H0);
                    cpb b3 = epbVar.b(charSequence);
                    b3.setFilled(true);
                    lva lvaVar = (lva) b3.getChildAt(0);
                    lvaVar.setTextSize(1, 12.0f);
                    lvaVar.setGravity(17);
                    linearLayout4.addView(epbVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                    alertDialog$Builder3.a.S = qf6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(qf6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(f5b.T0(qf6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new nd() {
                        @Override
                        public final void n(qd qdVar2, int i12) {
                            q0b q0bVar2 = q0b.this;
                            q0bVar2.getClass();
                            k11 g = qdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(q0bVar2.a).sendRequest(tL_payments_sendStarsForm, new pj3(q0bVar2, g, qdVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    q0bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 5:
                q0b q0bVar2 = (q0b) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                l05[] l05VarArr = (l05[]) obj3;
                Long l = (Long) obj2;
                is9 is9Var = (is9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    ah7.s1(q0bVar2.a).k4(tL_users_userFull.users, false);
                    ah7.s1(q0bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        a10.v(qf6.a0(null, null, 2131743381, vh3.s(l.longValue())), new c41(l05VarArr[0].c, q0bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        is9Var.run();
                        return;
                    }
                }
                u31 Z = q0bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 6:
                c3b c3bVar = (c3b) obj6;
                List list = (List) obj5;
                hg2 hg2Var = (hg2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                fj0 fj0Var = (fj0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    pl.e3(new v1b(hg2Var, (byte) 0));
                    return;
                }
                gu8 gu8Var = (gu8) list.get(0);
                if (gu8Var.a() == null) {
                    pl.e3(new v1b(hg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(c3bVar.a).sendRequest(tL_payments_canPurchaseStore, new ko0(gu8Var, fj0Var, (jic) hg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((c3b) obj6).Y((u87) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new b82((qic) obj, (byte) 5));
                return;
            case 8:
                c3b c3bVar2 = (c3b) obj6;
                Runnable runnable = (Runnable) obj5;
                u87 u87Var3 = (u87) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                qic qicVar = (qic) obj;
                if (!c3bVar2.e) {
                    c3b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                c3bVar2.X(u87Var3, inputInvoice, tL_payments_paymentFormStars, runnable, qicVar);
                return;
            case 9:
                c3b c3bVar3 = (c3b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                u87 u87Var4 = (u87) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                cp1 cp1Var = (cp1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    c3bVar3.X(u87Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, cp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    c3b.c(str);
                }
                cp1Var.run();
                return;
            case 10:
                s2b s2bVar = (s2b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                t2b t2bVar = (t2b) obj2;
                qic qicVar2 = (qic) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = s2bVar.b;
                int i12 = s2bVar.a;
                HashMap hashMap4 = s2bVar.h;
                ArrayList arrayList5 = s2bVar.e;
                s2bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    t2bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), t2bVar);
                    s2bVar.j();
                    es7.f(i12).k(233, Long.valueOf(j2), s2bVar);
                    qicVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    c41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                s2bVar.j();
                es7.f(i12).k(233, Long.valueOf(j2), s2bVar);
                return;
            case 11:
                nab nabVar = (nab) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView5 = (TextView) obj3;
                TextView textView6 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if ((tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    nabVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), pl.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 12:
                qbb qbbVar = (qbb) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) qbbVar.e);
                sb.append("{");
                sb.append(qbbVar.d);
                sb.append("} preloadCache {");
                sb.append(xbb.k0(arrayList6));
                ep9.r("}", sb);
                ArrayList arrayList7 = qbbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                qbbVar.t = false;
                int i14 = qbbVar.c;
                ah7.s1(i14).k4((ArrayList) obj3, true);
                ah7.s1(i14).d4((ArrayList) obj2, true);
                if (qbbVar.v) {
                    qbbVar.v = false;
                    qbbVar.y = null;
                    qbbVar.j();
                    return;
                }
                qbbVar.m.addAll(hashSet);
                qbbVar.k.clear();
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    qbbVar.t((u87) arrayList6.get(i15), true);
                }
                qbbVar.d(false);
                pbb pbbVar = qbbVar.y;
                if (pbbVar != null) {
                    pbbVar.a(0);
                    qbbVar.y = null;
                }
                es7.f(i14).k(330, qbbVar);
                return;
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                return;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (s85) obj4, (String) obj3, (s85) obj2, (jic) obj);
                return;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (jic) obj);
                return;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                ah7 ah7Var = (ah7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                h3d h3dVar = (h3d) obj2;
                p62 p62Var = (p62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    ah7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ah7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ah7Var.X1(Long.valueOf(vh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        h3dVar.run();
                        return;
                    }
                }
                p62Var.a(null);
                return;
        }
    }

    public d7a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
