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
import org.telegram.messenger.Utilities;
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
public final class q6a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public q6a(WalletEngine2 walletEngine2, byte[] bArr, eb5 eb5Var, String str, eb5 eb5Var2, smc smcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = eb5Var;
        this.e = str;
        this.f = eb5Var2;
        this.b = smcVar;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int M;
        int i4;
        int i5;
        int M2;
        int i6;
        int i7;
        int i8;
        int i9;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        String str;
        e S;
        String str2;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                t6a t6aVar = (t6a) this.c;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                t6aVar.n = false;
                if (!((Activity) this.d).isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        cg4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t6aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = si3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = t6aVar.getConnectionsManager().getCurrentTime();
                t6aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                t6aVar.getMessagesController().y.add(tL_dialog);
                t6aVar.getMessagesController().i5(null);
                am7 messagesStorage = t6aVar.getMessagesStorage();
                messagesStorage.a.b(new y37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 11));
                t6aVar.getNotificationCenter().k(3, new Object[0]);
                t6aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new jv9(t6aVar, (byte) 16));
                return;
            case 1:
                final bba bbaVar = (bba) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (bbaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bbaVar.a2);
                                if (bf2.V(bbaVar.O1)) {
                                    i9 = 2131751281;
                                } else {
                                    i9 = 2131751274;
                                }
                                alertDialog$Builder.a.S = ii6.M0(i9, null);
                                alertDialog$Builder.a.U = bm.V2(ii6.a0(null, null, 2131751251, bbaVar.O1.title, tlc.k(user2, true)));
                                alertDialog$Builder.j(ii6.M0(2131751255, null), new y0a(bbaVar, user2, (byte) 4));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i10) {
                                        byte b = r2;
                                        bba bbaVar2 = bbaVar;
                                        switch (b) {
                                            case 0:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    bbaVar2.dismiss();
                                                    S2.presentFragment(new vhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                bbaVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(bbaVar.a).sendRequest(new TL_account.getPassword(), new iw8(bbaVar, twoStepVerificationActivity, user2, (byte) 8), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (bbaVar.a2 != null && !glc.h(k5.a(bbaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new cb6(5, bbaVar.a, null, bbaVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    bbaVar.dismiss();
                                    S3.presentFragment(new l7c(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.u0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    dk.e0(tL_error, S4, bf2.V(bbaVar.O1), bf2.Y(bbaVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bbaVar.a2);
                            alertDialog$Builder2.a.S = ii6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(bbaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(bbaVar.a2);
                            int i10 = eyb.d5;
                            gzb.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            if (ii6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (bf2.V(bbaVar.O1)) {
                                qs9.q(null, null, 2131751242, new Object[]{tlc.k(user2, true)}, textView);
                            } else {
                                qs9.q(null, null, 2131751260, new Object[]{tlc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, j3f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(bbaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(bbaVar.a2);
                            imageView.setImageResource(2131231630);
                            if (ii6.a0) {
                                i3 = bm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = bm.M(9.0f);
                            if (ii6.a0) {
                                M = 0;
                            } else {
                                M = bm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            gzb.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(bbaVar.a2);
                            gzb.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            if (ii6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(bm.V2(ii6.M0(2131751259, null)));
                            if (ii6.a0) {
                                linearLayout2.addView(textView2, j3f.o(-1, -2));
                                linearLayout2.addView(imageView, j3f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, j3f.o(-2, -2));
                                linearLayout2.addView(textView2, j3f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(bbaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(bbaVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (ii6.a0) {
                                i5 = bm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = bm.M(9.0f);
                            if (ii6.a0) {
                                M2 = 0;
                            } else {
                                M2 = bm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            gzb.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(bbaVar.a2);
                            gzb.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            if (ii6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(bm.V2(ii6.M0(2131751258, null)));
                            if (ii6.a0) {
                                linearLayout3.addView(textView3, j3f.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, j3f.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, j3f.o(-2, -2));
                                linearLayout3.addView(textView3, j3f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(ii6.M0(2131751250, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        bba bbaVar2 = bbaVar;
                                        switch (b) {
                                            case 0:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    bbaVar2.dismiss();
                                                    S22.presentFragment(new vhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        bba bbaVar2 = bbaVar;
                                        switch (b) {
                                            case 0:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    bbaVar2.dismiss();
                                                    S22.presentFragment(new vhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(bbaVar.a2);
                                gzb.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                if (ii6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                qs9.p(textView4, i8 | 48, null, 2131751257);
                                linearLayout.addView(textView4, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ii6.M0(2131747473, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        bba bbaVar2 = bbaVar;
                                        switch (b) {
                                            case 0:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    bbaVar2.dismiss();
                                                    S22.presentFragment(new vhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                bbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                bbaVar2.Y1.setLoading(false);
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
                    be beVar = bbaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    bbaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 2:
                rga rgaVar = (rga) this.c;
                String str3 = (String) this.e;
                ArrayList arrayList = (ArrayList) this.h;
                ceb cebVar = (ceb) this.b;
                mga mgaVar = new mga(rgaVar);
                mgaVar.f = (String) this.d;
                mgaVar.e = str3;
                mgaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    kga kgaVar = (kga) arrayList.get(i11);
                    File file = new File(kgaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            mgaVar.h += length;
                            mgaVar.d.add(kgaVar);
                            mgaVar.a.put(kgaVar.a, kgaVar);
                            hashMap.put(kgaVar.a, mgaVar);
                            i11++;
                            j = 0;
                        }
                    }
                    if (i11 == 0) {
                        bm.f3(new afa(cebVar, (byte) 0));
                        return;
                    } else {
                        i11++;
                        j = 0;
                    }
                }
                bm.f3(new c98(rgaVar, mgaVar, hashMap, str3, cebVar, (byte) 22));
                return;
            case 3:
                rga rgaVar2 = (rga) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                bb7 bb7Var = (bb7) this.e;
                File file2 = (File) this.f;
                dga dgaVar = (dga) this.h;
                String str4 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = bb7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(bb7Var.k);
                    rgaVar2.getMessagesStorage().n1(arrayList2, false, true, false, 0, false, bb7Var.r1 ? 1 : 0, 0L);
                    rgaVar2.getNotificationCenter().k(51, bb7Var.k);
                    dgaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    dgaVar.h = tL_photo;
                    dgaVar.l = null;
                    if (dgaVar.e == 4) {
                        dgaVar.p = true;
                        rgaVar2.L(dgaVar, dgaVar.x.indexOf(bb7Var));
                        return;
                    }
                    rgaVar2.L(dgaVar, -1);
                    return;
                }
                if (o21.a) {
                    StringBuilder p = dt8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    cg4.d(p.toString());
                }
                dgaVar.c();
                return;
            case 4:
                rga rgaVar3 = (rga) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                dga dgaVar2 = (dga) this.e;
                String str5 = (String) this.h;
                bb7 bb7Var2 = (bb7) this.b;
                if (tLObject2 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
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
                    dgaVar2.j = null;
                    dgaVar2.i = null;
                    HashMap hashMap2 = dgaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = dgaVar2.x.indexOf(bb7Var2);
                    ArrayList arrayList3 = dgaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) dgaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = dgaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) dgaVar2.E.get(str5 + "_t");
                        }
                    }
                    dgaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        dgaVar2.p = true;
                        rgaVar3.L(dgaVar2, indexOf);
                        return;
                    }
                    rgaVar3.s0(dgaVar2, false);
                    return;
                }
                dgaVar2.c();
                return;
            case 5:
                final t4b t4bVar = (t4b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                t4bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i12);
                        i12++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(t4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b = mbf.b(t4bVar.getContext(), 16.0f, eyb.d5, false, null);
                    b.setText(ii6.M0(2131749989, null));
                    linearLayout4.addView(b, j3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    mtb mtbVar = new mtb(t4bVar.getContext(), t4bVar.H0);
                    ktb b2 = mtbVar.b(charSequence);
                    b2.setFilled(true);
                    lza lzaVar = (lza) b2.getChildAt(0);
                    lzaVar.setTextSize(1, 12.0f);
                    lzaVar.setGravity(17);
                    linearLayout4.addView(mtbVar, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                    alertDialog$Builder3.a.S = ii6.M0(2131749988, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ii6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(k9b.U0(ii6.a0(null, null, 2131749990, Integer.valueOf((int) j))), new vd() {
                        @Override
                        public final void o(de deVar2, int i13) {
                            t4b t4bVar2 = t4b.this;
                            t4bVar2.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(t4bVar2.a).sendRequest(tL_payments_sendStarsForm, new lk3(t4bVar2, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    t4bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 6:
                t4b t4bVar2 = (t4b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                u25[] u25VarArr = (u25[]) this.d;
                Long l = (Long) this.e;
                kza kzaVar = (kza) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    mj7.s1(t4bVar2.a).k4(tL_users_userFull.users, false);
                    mj7.s1(t4bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(ii6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(u25VarArr[0].c, t4bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        kzaVar.run();
                        return;
                    }
                }
                e41 Z = t4bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 7:
                e7b e7bVar = (e7b) this.c;
                List list = (List) this.e;
                xg2 xg2Var = (xg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new y5b(xg2Var, (byte) 0));
                    return;
                }
                sx8 sx8Var = (sx8) list.get(0);
                if (sx8Var.a() == null) {
                    bm.f3(new y5b(xg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(e7bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(sx8Var, qj0Var, (smc) xg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 8:
                ((boolean[]) this.d)[0] = true;
                ((e7b) this.c).Y((bb7) this.e, (TLRPC.InputInvoice) this.f, (TLRPC.TL_payments_paymentFormStars) this.h, new g82((zmc) this.b, (byte) 5));
                return;
            case 9:
                e7b e7bVar2 = (e7b) this.c;
                Runnable runnable = (Runnable) this.d;
                bb7 bb7Var3 = (bb7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                zmc zmcVar = (zmc) this.b;
                if (!e7bVar2.e) {
                    e7b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                e7bVar2.X(bb7Var3, inputInvoice, tL_payments_paymentFormStars, runnable, zmcVar);
                return;
            case 10:
                e7b e7bVar3 = (e7b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                bb7 bb7Var4 = (bb7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    e7bVar3.X(bb7Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    e7b.c(str);
                }
                hp1Var.run();
                return;
            case 11:
                u6b u6bVar = (u6b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                v6b v6bVar = (v6b) this.e;
                zmc zmcVar2 = (zmc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = u6bVar.b;
                int i13 = u6bVar.a;
                HashMap hashMap4 = u6bVar.h;
                ArrayList arrayList5 = u6bVar.e;
                u6bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i14 = tL_starGiftCollection2.collection_id;
                    v6bVar.d = i14;
                    hashMap4.put(Integer.valueOf(i14), v6bVar);
                    u6bVar.j();
                    sv7.f(i13).k(235, Long.valueOf(j3), u6bVar);
                    zmcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    m41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                u6bVar.j();
                sv7.f(i13).k(235, Long.valueOf(j3), u6bVar);
                return;
            case 12:
                qeb qebVar = (qeb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    qebVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 13:
                vfb vfbVar = (vfb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) vfbVar.e);
                sb.append("{");
                sb.append(vfbVar.d);
                sb.append("} preloadCache {");
                sb.append(cgb.k0(arrayList6));
                qs9.r("}", sb);
                ArrayList arrayList7 = vfbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) this.e);
                vfbVar.t = false;
                int i15 = vfbVar.c;
                mj7.s1(i15).k4((ArrayList) this.f, true);
                mj7.s1(i15).d4((ArrayList) this.h, true);
                if (vfbVar.v) {
                    vfbVar.v = false;
                    vfbVar.y = null;
                    vfbVar.j();
                    return;
                }
                vfbVar.m.addAll(hashSet);
                vfbVar.k.clear();
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    vfbVar.t((bb7) arrayList6.get(i16), true);
                }
                vfbVar.d(false);
                ufb ufbVar = vfbVar.y;
                if (ufbVar != null) {
                    ufbVar.a(0);
                    vfbVar.y = null;
                }
                sv7.f(i15).k(332, vfbVar);
                return;
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                return;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (eb5) this.d, (String) this.e, (eb5) this.f, (smc) this.b);
                return;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (smc) this.b);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.f;
                mj7 mj7Var = (mj7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                u7d u7dVar = (u7d) this.h;
                u62 u62Var = (u62) this.b;
                ((int[]) this.c)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    mj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    mj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = mj7Var.X1(Long.valueOf(si3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        u7dVar.run();
                        return;
                    }
                }
                u62Var.a(null);
                return;
        }
    }

    public q6a(e7b e7bVar, List list, xg2 xg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = e7bVar;
        this.e = list;
        this.f = xg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public q6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public q6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public q6a(bba bbaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = bbaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
