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
public final class s6a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public s6a(WalletEngine2 walletEngine2, byte[] bArr, hb5 hb5Var, String str, hb5 hb5Var2, vmc vmcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = hb5Var;
        this.e = str;
        this.f = hb5Var2;
        this.b = vmcVar;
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
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                v6a v6aVar = (v6a) this.c;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                v6aVar.n = false;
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
                v6aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = si3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = v6aVar.getConnectionsManager().getCurrentTime();
                v6aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                v6aVar.getMessagesController().y.add(tL_dialog);
                v6aVar.getMessagesController().i5(null);
                cm7 messagesStorage = v6aVar.getMessagesStorage();
                messagesStorage.a.b(new a47(messagesStorage, encryptedChat, user, tL_dialog, (byte) 11));
                v6aVar.getNotificationCenter().k(3, new Object[0]);
                v6aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new du9(v6aVar, (byte) 17));
                return;
            case 1:
                final dba dbaVar = (dba) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (dbaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dbaVar.a2);
                                if (bf2.V(dbaVar.O1)) {
                                    i9 = 2131751281;
                                } else {
                                    i9 = 2131751274;
                                }
                                alertDialog$Builder.a.S = ki6.M0(i9, null);
                                alertDialog$Builder.a.U = bm.V2(ki6.a0(null, null, 2131751251, dbaVar.O1.title, wlc.k(user2, true)));
                                alertDialog$Builder.j(ki6.M0(2131751255, null), new a1a(dbaVar, user2, (byte) 4));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i10) {
                                        byte b = r2;
                                        dba dbaVar2 = dbaVar;
                                        switch (b) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    dbaVar2.dismiss();
                                                    S2.presentFragment(new xhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(dbaVar.a).sendRequest(new TL_account.getPassword(), new kw8(dbaVar, twoStepVerificationActivity, user2, (byte) 8), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (dbaVar.a2 != null && !ilc.h(k5.a(dbaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new eb6(5, dbaVar.a, null, dbaVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    dbaVar.dismiss();
                                    S3.presentFragment(new n7c(1));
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
                                    dk.e0(tL_error, S4, bf2.V(dbaVar.O1), bf2.Y(dbaVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dbaVar.a2);
                            alertDialog$Builder2.a.S = ki6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(dbaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(dbaVar.a2);
                            int i10 = gyb.d5;
                            izb.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            if (ki6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (bf2.V(dbaVar.O1)) {
                                ss9.q(null, null, 2131751242, new Object[]{wlc.k(user2, true)}, textView);
                            } else {
                                ss9.q(null, null, 2131751260, new Object[]{wlc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, l3f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(dbaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(dbaVar.a2);
                            imageView.setImageResource(2131231630);
                            if (ki6.a0) {
                                i3 = bm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = bm.M(9.0f);
                            if (ki6.a0) {
                                M = 0;
                            } else {
                                M = bm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            izb.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(dbaVar.a2);
                            izb.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            if (ki6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(bm.V2(ki6.M0(2131751259, null)));
                            if (ki6.a0) {
                                linearLayout2.addView(textView2, l3f.o(-1, -2));
                                linearLayout2.addView(imageView, l3f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, l3f.o(-2, -2));
                                linearLayout2.addView(textView2, l3f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(dbaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(dbaVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (ki6.a0) {
                                i5 = bm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = bm.M(9.0f);
                            if (ki6.a0) {
                                M2 = 0;
                            } else {
                                M2 = bm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            izb.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(dbaVar.a2);
                            izb.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            if (ki6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(bm.V2(ki6.M0(2131751258, null)));
                            if (ki6.a0) {
                                linearLayout3.addView(textView3, l3f.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, l3f.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, l3f.o(-2, -2));
                                linearLayout3.addView(textView3, l3f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(ki6.M0(2131751250, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        dba dbaVar2 = dbaVar;
                                        switch (b) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(ki6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        dba dbaVar2 = dbaVar;
                                        switch (b) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(dbaVar.a2);
                                izb.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                if (ki6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                ss9.p(textView4, i8 | 48, null, 2131751257);
                                linearLayout.addView(textView4, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ki6.M0(2131747473, null), new vd() {
                                    @Override
                                    public final void o(de deVar2, int i102) {
                                        byte b = r2;
                                        dba dbaVar2 = dbaVar;
                                        switch (b) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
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
                    be beVar = dbaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    dbaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 2:
                tga tgaVar = (tga) this.c;
                String str3 = (String) this.e;
                ArrayList arrayList = (ArrayList) this.h;
                eeb eebVar = (eeb) this.b;
                oga ogaVar = new oga(tgaVar);
                ogaVar.f = (String) this.d;
                ogaVar.e = str3;
                ogaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    mga mgaVar = (mga) arrayList.get(i11);
                    File file = new File(mgaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            ogaVar.h += length;
                            ogaVar.d.add(mgaVar);
                            ogaVar.a.put(mgaVar.a, mgaVar);
                            hashMap.put(mgaVar.a, ogaVar);
                        }
                    }
                    if (i11 == 0) {
                        bm.f3(new bfa(eebVar, (byte) 1));
                        return;
                    }
                }
                bm.f3(new e98(tgaVar, ogaVar, hashMap, str3, eebVar, (byte) 22));
                return;
            case 3:
                tga tgaVar2 = (tga) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                db7 db7Var = (db7) this.e;
                File file2 = (File) this.f;
                fga fgaVar = (fga) this.h;
                String str4 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = db7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(db7Var.k);
                    tgaVar2.getMessagesStorage().n1(arrayList2, false, true, false, 0, false, db7Var.r1 ? 1 : 0, 0L);
                    tgaVar2.getNotificationCenter().k(51, db7Var.k);
                    fgaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    fgaVar.h = tL_photo;
                    fgaVar.l = null;
                    if (fgaVar.e == 4) {
                        fgaVar.p = true;
                        tgaVar2.L(fgaVar, fgaVar.x.indexOf(db7Var));
                        return;
                    }
                    tgaVar2.L(fgaVar, -1);
                    return;
                }
                if (o21.a) {
                    StringBuilder p = ft8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    cg4.d(p.toString());
                }
                fgaVar.c();
                return;
            case 4:
                tga tgaVar3 = (tga) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                fga fgaVar2 = (fga) this.e;
                String str5 = (String) this.h;
                db7 db7Var2 = (db7) this.b;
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
                    fgaVar2.j = null;
                    fgaVar2.i = null;
                    HashMap hashMap2 = fgaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = fgaVar2.x.indexOf(db7Var2);
                    ArrayList arrayList3 = fgaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) fgaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = fgaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) fgaVar2.E.get(str5 + "_t");
                        }
                    }
                    fgaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        fgaVar2.p = true;
                        tgaVar3.L(fgaVar2, indexOf);
                        return;
                    }
                    tgaVar3.s0(fgaVar2, false);
                    return;
                }
                fgaVar2.c();
                return;
            case 5:
                final v4b v4bVar = (v4b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                v4bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    long j = 0;
                    while (i12 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i12);
                        i12++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(v4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b = obf.b(v4bVar.getContext(), 16.0f, gyb.d5, false, null);
                    b.setText(ki6.M0(2131749989, null));
                    linearLayout4.addView(b, l3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    ptb ptbVar = new ptb(v4bVar.getContext(), v4bVar.H0);
                    ntb b2 = ptbVar.b(charSequence);
                    b2.setFilled(true);
                    nza nzaVar = (nza) b2.getChildAt(0);
                    nzaVar.setTextSize(1, 12.0f);
                    nzaVar.setGravity(17);
                    linearLayout4.addView(ptbVar, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                    alertDialog$Builder3.a.S = ki6.M0(2131749988, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(m9b.U0(ki6.a0(null, null, 2131749990, Integer.valueOf((int) j))), new vd() {
                        @Override
                        public final void o(de deVar2, int i13) {
                            v4b v4bVar2 = v4b.this;
                            v4bVar2.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(v4bVar2.a).sendRequest(tL_payments_sendStarsForm, new lk3(v4bVar2, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    v4bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 6:
                v4b v4bVar2 = (v4b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                w25[] w25VarArr = (w25[]) this.d;
                Long l = (Long) this.e;
                mza mzaVar = (mza) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    oj7.s1(v4bVar2.a).k4(tL_users_userFull.users, false);
                    oj7.s1(v4bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(ki6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(w25VarArr[0].c, v4bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        mzaVar.run();
                        return;
                    }
                }
                e41 Z = v4bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 7:
                g7b g7bVar = (g7b) this.c;
                List list = (List) this.e;
                xg2 xg2Var = (xg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new a6b(xg2Var, (byte) 0));
                    return;
                }
                ux8 ux8Var = (ux8) list.get(0);
                if (ux8Var.a() == null) {
                    bm.f3(new a6b(xg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(g7bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(ux8Var, qj0Var, (vmc) xg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 8:
                ((boolean[]) this.d)[0] = true;
                ((g7b) this.c).Y((db7) this.e, (TLRPC.InputInvoice) this.f, (TLRPC.TL_payments_paymentFormStars) this.h, new g82((cnc) this.b, (byte) 5));
                return;
            case 9:
                g7b g7bVar2 = (g7b) this.c;
                Runnable runnable = (Runnable) this.d;
                db7 db7Var3 = (db7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                cnc cncVar = (cnc) this.b;
                if (!g7bVar2.e) {
                    g7b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                g7bVar2.X(db7Var3, inputInvoice, tL_payments_paymentFormStars, runnable, cncVar);
                return;
            case 10:
                g7b g7bVar3 = (g7b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                db7 db7Var4 = (db7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    g7bVar3.X(db7Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    g7b.c(str);
                }
                hp1Var.run();
                return;
            case 11:
                w6b w6bVar = (w6b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                x6b x6bVar = (x6b) this.e;
                cnc cncVar2 = (cnc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = w6bVar.b;
                int i13 = w6bVar.a;
                HashMap hashMap4 = w6bVar.h;
                ArrayList arrayList5 = w6bVar.e;
                w6bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i14 = tL_starGiftCollection2.collection_id;
                    x6bVar.d = i14;
                    hashMap4.put(Integer.valueOf(i14), x6bVar);
                    w6bVar.j();
                    uv7.f(i13).k(235, Long.valueOf(j3), w6bVar);
                    cncVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    m41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                w6bVar.j();
                uv7.f(i13).k(235, Long.valueOf(j3), w6bVar);
                return;
            case 12:
                seb sebVar = (seb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    sebVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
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
                xfb xfbVar = (xfb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) xfbVar.e);
                sb.append("{");
                sb.append(xfbVar.d);
                sb.append("} preloadCache {");
                sb.append(egb.k0(arrayList6));
                ss9.r("}", sb);
                ArrayList arrayList7 = xfbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) this.e);
                xfbVar.t = false;
                int i15 = xfbVar.c;
                oj7.s1(i15).k4((ArrayList) this.f, true);
                oj7.s1(i15).d4((ArrayList) this.h, true);
                if (xfbVar.v) {
                    xfbVar.v = false;
                    xfbVar.y = null;
                    xfbVar.j();
                    return;
                }
                xfbVar.m.addAll(hashSet);
                xfbVar.k.clear();
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    xfbVar.t((db7) arrayList6.get(i16), true);
                }
                xfbVar.d(false);
                wfb wfbVar = xfbVar.y;
                if (wfbVar != null) {
                    wfbVar.a(0);
                    xfbVar.y = null;
                }
                uv7.f(i15).k(332, xfbVar);
                return;
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                return;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (hb5) this.d, (String) this.e, (hb5) this.f, (vmc) this.b);
                return;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (vmc) this.b);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.f;
                oj7 oj7Var = (oj7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                w7d w7dVar = (w7d) this.h;
                u62 u62Var = (u62) this.b;
                ((int[]) this.c)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    oj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    oj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = oj7Var.X1(Long.valueOf(si3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        w7dVar.run();
                        return;
                    }
                }
                u62Var.a(null);
                return;
        }
    }

    public s6a(g7b g7bVar, List list, xg2 xg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = g7bVar;
        this.e = list;
        this.f = xg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public s6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public s6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public s6a(dba dbaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = dbaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
