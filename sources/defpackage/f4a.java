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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class f4a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public f4a(pia piaVar, String str, String str2, String str3, ArrayList arrayList, zfb zfbVar) {
        this.a = (byte) 3;
        this.b = piaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = zfbVar;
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
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        String str;
        e T;
        String str2;
        long j = 0;
        int i8 = 5;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                h4a h4aVar = (h4a) this.b;
                ArrayList arrayList = (ArrayList) this.f;
                kp6 kp6Var = (kp6) this.h;
                ArrayList arrayList2 = h4aVar.c;
                ArrayList arrayList3 = h4aVar.i;
                int i9 = h4aVar.a;
                pk7.u1(i9).m4((ArrayList) this.c, true);
                pk7.u1(i9).f4((ArrayList) this.d, true);
                qm.g(i9).d((ArrayList) this.e);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    h4aVar.i(((Long) arrayList.get(i10)).longValue());
                }
                for (int i11 = 0; i11 < kp6Var.m(); i11++) {
                    long j2 = kp6Var.j(i11);
                    fc7 fc7Var = new fc7(h4aVar.a, (TLRPC.Message) kp6Var.n(i11), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        g4a g4aVar = (g4a) arrayList3.get(i12);
                        if (g4aVar.a == j2) {
                            g4aVar.c = fc7Var.i1();
                            g4aVar.d = fc7Var;
                        }
                    }
                    for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                        g4a g4aVar2 = (g4a) arrayList2.get(i13);
                        if (g4aVar2.a == j2) {
                            g4aVar2.c = fc7Var.i1();
                            g4aVar2.d = fc7Var;
                        }
                    }
                }
                h4aVar.k();
                return;
            case 1:
                q8a q8aVar = (q8a) this.b;
                de deVar = (de) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                q8aVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        zf4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                q8aVar.getMessagesController().i4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = qi3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = q8aVar.getConnectionsManager().getCurrentTime();
                q8aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                q8aVar.getMessagesController().y.add(tL_dialog);
                q8aVar.getMessagesController().k5(null);
                en7 messagesStorage = q8aVar.getMessagesStorage();
                messagesStorage.a.b(new h67(messagesStorage, encryptedChat, user, tL_dialog, (byte) 9));
                q8aVar.getNotificationCenter().k(3, new Object[0]);
                q8aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new gx9(q8aVar, (byte) 15));
                return;
            case 2:
                final yca ycaVar = (yca) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (ycaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ycaVar.a2);
                                if (bf2.V(ycaVar.O1)) {
                                    i7 = 2131751278;
                                } else {
                                    i7 = 2131751271;
                                }
                                alertDialog$Builder.a.S = wi6.M0(i7, null);
                                alertDialog$Builder.a.U = bm.W2(wi6.a0(null, null, 2131751248, ycaVar.O1.title, moc.k(user2, true)));
                                alertDialog$Builder.j(wi6.M0(2131751252, null), new n2a(ycaVar, user2, (byte) 5));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void u(de deVar2, int i14) {
                                        byte b = r2;
                                        yca ycaVar2 = ycaVar;
                                        switch (b) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    ycaVar2.dismiss();
                                                    T2.presentFragment(new lkc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(ycaVar.a).sendRequest(new TLMethod_account_getPassword(), new lc8(ycaVar, twoStepVerificationActivity, user2, (byte) 11), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (ycaVar.a2 != null && !znc.h(k5.a(ycaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new qb6(5, ycaVar.a, null, ycaVar.a2, T2);
                                        return;
                                    }
                                    return;
                                }
                                e T3 = LaunchActivity.T();
                                if (T3 != null) {
                                    ycaVar.dismiss();
                                    T3.presentFragment(new cac(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.u0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    dk.e0(tL_error, T4, bf2.V(ycaVar.O1), bf2.Y(ycaVar.O1), tLMethod_channels_editCreator_layer222);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ycaVar.a2);
                            alertDialog$Builder2.a.S = wi6.M0(2131751253, null);
                            LinearLayout linearLayout = new LinearLayout(ycaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ycaVar.a2);
                            int i14 = p0c.d5;
                            r1c.X(textView, i14, null);
                            textView.setTextSize(1, 16.0f);
                            if (wi6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (bf2.V(ycaVar.O1)) {
                                nu9.r(null, null, 2131751239, new Object[]{moc.k(user2, true)}, textView);
                            } else {
                                nu9.r(null, null, 2131751257, new Object[]{moc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, o6f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ycaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ycaVar.a2);
                            imageView.setImageResource(2131231632);
                            if (wi6.a0) {
                                i3 = bm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = bm.M(9.0f);
                            if (wi6.a0) {
                                M = 0;
                            } else {
                                M = bm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            r1c.s(imageView, i14, null, mode);
                            TextView textView2 = new TextView(ycaVar.a2);
                            r1c.X(textView2, i14, null);
                            textView2.setTextSize(1, 16.0f);
                            if (wi6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(bm.W2(wi6.M0(2131751256, null)));
                            if (wi6.a0) {
                                linearLayout2.addView(textView2, o6f.o(-1, -2));
                                linearLayout2.addView(imageView, o6f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, o6f.o(-2, -2));
                                linearLayout2.addView(textView2, o6f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ycaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ycaVar.a2);
                            imageView2.setImageResource(2131231632);
                            if (wi6.a0) {
                                i5 = bm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = bm.M(9.0f);
                            if (wi6.a0) {
                                M2 = 0;
                            } else {
                                M2 = bm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            r1c.s(imageView2, i14, null, mode);
                            TextView textView3 = new TextView(ycaVar.a2);
                            r1c.X(textView3, i14, null);
                            textView3.setTextSize(1, 16.0f);
                            if (wi6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(bm.W2(wi6.M0(2131751255, null)));
                            if (wi6.a0) {
                                linearLayout3.addView(textView3, o6f.o(-1, -2));
                                linearLayout3.addView(imageView2, o6f.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, o6f.o(-2, -2));
                                linearLayout3.addView(textView3, o6f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(wi6.M0(2131751247, null), new vd() {
                                    @Override
                                    public final void u(de deVar2, int i142) {
                                        byte b = r2;
                                        yca ycaVar2 = ycaVar;
                                        switch (b) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), new vd() {
                                    @Override
                                    public final void u(de deVar2, int i142) {
                                        byte b = r2;
                                        yca ycaVar2 = ycaVar;
                                        switch (b) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(ycaVar.a2);
                                r1c.X(textView4, i14, null);
                                textView4.setTextSize(1, 16.0f);
                                if (!wi6.a0) {
                                    i8 = 3;
                                }
                                nu9.q(textView4, i8 | 48, null, 2131751254);
                                linearLayout.addView(textView4, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(wi6.M0(2131747424, null), new vd() {
                                    @Override
                                    public final void u(de deVar2, int i142) {
                                        byte b = r2;
                                        yca ycaVar2 = ycaVar;
                                        switch (b) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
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
                    be beVar = ycaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    ycaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 3:
                pia piaVar = (pia) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                zfb zfbVar = (zfb) this.h;
                kia kiaVar = new kia(piaVar);
                kiaVar.f = (String) this.d;
                kiaVar.e = str3;
                kiaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList4.size();
                for (int i15 = 0; i15 < size; i15++) {
                    iia iiaVar = (iia) arrayList4.get(i15);
                    File file = new File(iiaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            kiaVar.h += length;
                            kiaVar.d.add(iiaVar);
                            kiaVar.a.put(iiaVar.a, iiaVar);
                            hashMap.put(iiaVar.a, kiaVar);
                        }
                    }
                    if (i15 == 0) {
                        bm.g3(new gx9(zfbVar, (byte) 29));
                        return;
                    }
                }
                bm.g3(new ht7(piaVar, kiaVar, hashMap, str3, zfbVar, (byte) 24));
                return;
            case 4:
                pia piaVar2 = (pia) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                fc7 fc7Var2 = (fc7) this.d;
                File file2 = (File) this.e;
                bia biaVar = (bia) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = fc7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(fc7Var2.k);
                    piaVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, fc7Var2.r1 ? 1 : 0, 0L);
                    piaVar2.getNotificationCenter().k(51, fc7Var2.k);
                    biaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    biaVar.h = tL_photo;
                    biaVar.l = null;
                    if (biaVar.e == 4) {
                        biaVar.p = true;
                        piaVar2.L(biaVar, biaVar.x.indexOf(fc7Var2));
                        return;
                    }
                    piaVar2.L(biaVar, -1);
                    return;
                }
                if (l21.a) {
                    StringBuilder p = vu8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    zf4.d(p.toString());
                }
                biaVar.c();
                return;
            case 5:
                pia piaVar3 = (pia) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                bia biaVar2 = (bia) this.e;
                String str5 = (String) this.f;
                fc7 fc7Var3 = (fc7) this.h;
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
                    biaVar2.j = null;
                    biaVar2.i = null;
                    HashMap hashMap2 = biaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = biaVar2.x.indexOf(fc7Var3);
                    ArrayList arrayList6 = biaVar2.A;
                    if (arrayList6 != null && indexOf >= 0 && indexOf < arrayList6.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) biaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = biaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) biaVar2.E.get(str5 + "_t");
                        }
                    }
                    biaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        biaVar2.p = true;
                        piaVar3.L(biaVar2, indexOf);
                        return;
                    }
                    piaVar3.s0(biaVar2, false);
                    return;
                }
                biaVar2.c();
                return;
            case 6:
                final o6b o6bVar = (o6b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                o6bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList7 = paymentForm.invoice.prices;
                    int size2 = arrayList7.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList7.get(i16);
                        i16++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(o6bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b = tef.b(o6bVar.getContext(), 16.0f, p0c.d5, false, null);
                    b.setText(wi6.M0(2131749952, null));
                    linearLayout4.addView(b, o6f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    vvb vvbVar = new vvb(o6bVar.getContext(), o6bVar.H0);
                    tvb b2 = vvbVar.b(charSequence);
                    b2.setFilled(true);
                    j1b j1bVar = (j1b) b2.getChildAt(0);
                    j1bVar.setTextSize(1, 12.0f);
                    j1bVar.setGravity(17);
                    linearLayout4.addView(vvbVar, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                    alertDialog$Builder3.a.S = wi6.M0(2131749951, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(fbb.U0(wi6.a0(null, null, 2131749953, Integer.valueOf((int) j))), new vd() {
                        @Override
                        public final void u(de deVar2, int i17) {
                            o6b o6bVar2 = o6b.this;
                            o6bVar2.getClass();
                            r11 h = deVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(o6bVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new kk3(o6bVar2, h, deVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    o6bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 7:
                o6b o6bVar2 = (o6b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                e35[] e35VarArr = (e35[]) this.d;
                Long l = (Long) this.e;
                dra draVar = (dra) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    pk7.u1(o6bVar2.a).m4(tL_users_userFull.users, false);
                    pk7.u1(o6bVar2.a).f4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(wi6.a0(null, null, 2131743219, qi3.s(l.longValue())), new j41(e35VarArr[0].c, o6bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        draVar.run();
                        return;
                    }
                }
                b41 Z = o6bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 8:
                a9b a9bVar = (a9b) this.b;
                List list = (List) this.c;
                xg2 xg2Var = (xg2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                pj0 pj0Var = (pj0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    bm.g3(new u7b(xg2Var, (byte) 0));
                    return;
                }
                jz8 jz8Var = (jz8) list.get(0);
                if (jz8Var.a() == null) {
                    bm.g3(new u7b(xg2Var, (byte) 1));
                    return;
                }
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(a9bVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new to0(jz8Var, pj0Var, (vpc) xg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                return;
            case 9:
                ((boolean[]) this.c)[0] = true;
                ((a9b) this.b).Y((fc7) this.d, (TLRPC.InputInvoice) this.e, (TLRPC.TL_payments_paymentFormStars) this.f, new b82((cqc) this.h, (byte) 5));
                return;
            case 10:
                a9b a9bVar2 = (a9b) this.b;
                Runnable runnable = (Runnable) this.c;
                fc7 fc7Var4 = (fc7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                cqc cqcVar = (cqc) this.h;
                if (!a9bVar2.e) {
                    a9b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                a9bVar2.X(fc7Var4, inputInvoice, tL_payments_paymentFormStars, runnable, cqcVar);
                return;
            case 11:
                a9b a9bVar3 = (a9b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                fc7 fc7Var5 = (fc7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                ep1 ep1Var = (ep1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    a9bVar3.X(fc7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, ep1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    a9b.c(str);
                }
                ep1Var.run();
                return;
            case 12:
                q8b q8bVar = (q8b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                r8b r8bVar = (r8b) this.e;
                cqc cqcVar2 = (cqc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = q8bVar.b;
                int i17 = q8bVar.a;
                HashMap hashMap4 = q8bVar.h;
                ArrayList arrayList8 = q8bVar.e;
                q8bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList8.remove(tL_starGiftCollection);
                    arrayList8.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i18 = tL_starGiftCollection2.collection_id;
                    r8bVar.d = i18;
                    hashMap4.put(Integer.valueOf(i18), r8bVar);
                    q8bVar.j();
                    xw7.f(i17).k(238, Long.valueOf(j4), q8bVar);
                    cqcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                    j41.b0(T).g0(tL_error5, false);
                }
                arrayList8.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                q8bVar.j();
                xw7.f(i17).k(238, Long.valueOf(j4), q8bVar);
                return;
            case 13:
                ngb ngbVar = (ngb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    ngbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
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
            case 14:
                rhb rhbVar = (rhb) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) rhbVar.e);
                sb.append("{");
                sb.append(rhbVar.d);
                sb.append("} preloadCache {");
                sb.append(yhb.k0(arrayList9));
                nu9.s("}", sb);
                ArrayList arrayList10 = rhbVar.g;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.d);
                rhbVar.t = false;
                int i19 = rhbVar.c;
                pk7.u1(i19).m4((ArrayList) this.e, true);
                pk7.u1(i19).f4((ArrayList) this.f, true);
                if (rhbVar.v) {
                    rhbVar.v = false;
                    rhbVar.y = null;
                    rhbVar.j();
                    return;
                }
                rhbVar.m.addAll(hashSet);
                rhbVar.k.clear();
                for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                    rhbVar.t((fc7) arrayList9.get(i20), true);
                }
                rhbVar.d(false);
                qhb qhbVar = rhbVar.y;
                if (qhbVar != null) {
                    qhbVar.a(0);
                    rhbVar.y = null;
                }
                xw7.f(i19).k(335, rhbVar);
                return;
            case 15:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 16:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (ob5) this.d, (String) this.e, (ob5) this.f, (vpc) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (vpc) this.h);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.c;
                pk7 pk7Var = (pk7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                dbd dbdVar = (dbd) this.f;
                o62 o62Var = (o62) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    pk7Var.m4(tL_contacts_resolvedPeer.users, false);
                    pk7Var.f4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(qi3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = Z1;
                    if (Z1 != null) {
                        dbdVar.run();
                        return;
                    }
                }
                o62Var.a(null);
                return;
        }
    }

    public f4a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
