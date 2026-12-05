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
public final class m4a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m4a(WalletEngine2 walletEngine2, byte[] bArr, a95 a95Var, String str, a95 a95Var2, yjc yjcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = a95Var;
        this.e = str;
        this.f = a95Var2;
        this.b = yjcVar;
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
                p4a p4aVar = (p4a) this.c;
                qd qdVar = (qd) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                p4aVar.n = false;
                if (!((Activity) this.d).isFinishing()) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        ef4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                p4aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = uh3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = p4aVar.getConnectionsManager().getCurrentTime();
                p4aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                p4aVar.getMessagesController().y.add(tL_dialog);
                p4aVar.getMessagesController().i5(null);
                ak7 messagesStorage = p4aVar.getMessagesStorage();
                messagesStorage.a.b(new w27(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                p4aVar.getNotificationCenter().k(3, new Object[0]);
                p4aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ax9(p4aVar, (byte) 9));
                return;
            case 1:
                final u8a u8aVar = (u8a) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (u8aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8aVar.a2);
                                if (ne2.V(u8aVar.O1)) {
                                    i9 = 2131751279;
                                } else {
                                    i9 = 2131751272;
                                }
                                alertDialog$Builder.a.S = ag6.M0(i9, null);
                                alertDialog$Builder.a.U = pl.U2(ag6.a0(null, null, 2131751249, u8aVar.O1.title, bjc.k(user2, true)));
                                alertDialog$Builder.j(ag6.M0(2131751253, null), new q3a(u8aVar, user2, (byte) 3));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i10) {
                                        byte b = r2;
                                        u8a u8aVar2 = u8aVar;
                                        switch (b) {
                                            case 0:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    u8aVar2.dismiss();
                                                    S2.presentFragment(new efc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                u8aVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(u8aVar.a).sendRequest(new TL_account.getPassword(), new du8(u8aVar, twoStepVerificationActivity, user2, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (u8aVar.a2 != null && !nic.h(k5.a(u8aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new u86(5, u8aVar.a, null, u8aVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    u8aVar.dismiss();
                                    S3.presentFragment(new o4c(1));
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
                                    rj.e0(tL_error, S4, ne2.V(u8aVar.O1), ne2.Y(u8aVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u8aVar.a2);
                            alertDialog$Builder2.a.S = ag6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(u8aVar.a2);
                            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(u8aVar.a2);
                            int i10 = lvb.j5;
                            jwb.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            if (ag6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (ne2.V(u8aVar.O1)) {
                                io9.q(null, null, 2131751240, new Object[]{bjc.k(user2, true)}, textView);
                            } else {
                                io9.q(null, null, 2131751258, new Object[]{bjc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, j0f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(u8aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(u8aVar.a2);
                            imageView.setImageResource(2131231630);
                            if (ag6.a0) {
                                i3 = pl.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = pl.M(9.0f);
                            if (ag6.a0) {
                                M = 0;
                            } else {
                                M = pl.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            jwb.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(u8aVar.a2);
                            jwb.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            if (ag6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(pl.U2(ag6.M0(2131751257, null)));
                            if (ag6.a0) {
                                linearLayout2.addView(textView2, j0f.o(-1, -2));
                                linearLayout2.addView(imageView, j0f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, j0f.o(-2, -2));
                                linearLayout2.addView(textView2, j0f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(u8aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(u8aVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (ag6.a0) {
                                i5 = pl.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = pl.M(9.0f);
                            if (ag6.a0) {
                                M2 = 0;
                            } else {
                                M2 = pl.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            jwb.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(u8aVar.a2);
                            jwb.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            if (ag6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(pl.U2(ag6.M0(2131751256, null)));
                            if (ag6.a0) {
                                linearLayout3.addView(textView3, j0f.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, j0f.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, j0f.o(-2, -2));
                                linearLayout3.addView(textView3, j0f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(ag6.M0(2131751248, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i102) {
                                        byte b = r2;
                                        u8a u8aVar2 = u8aVar;
                                        switch (b) {
                                            case 0:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u8aVar2.dismiss();
                                                    S22.presentFragment(new efc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i102) {
                                        byte b = r2;
                                        u8a u8aVar2 = u8aVar;
                                        switch (b) {
                                            case 0:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u8aVar2.dismiss();
                                                    S22.presentFragment(new efc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(u8aVar.a2);
                                jwb.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                if (ag6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                io9.p(textView4, i8 | 48, null, 2131751255);
                                linearLayout.addView(textView4, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ag6.M0(2131747505, null), new nd() {
                                    @Override
                                    public final void n(qd qdVar2, int i102) {
                                        byte b = r2;
                                        u8a u8aVar2 = u8aVar;
                                        switch (b) {
                                            case 0:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    u8aVar2.dismiss();
                                                    S22.presentFragment(new efc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                u8aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                u8aVar2.Y1.setLoading(false);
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
                    he heVar = u8aVar.Q1;
                    if (heVar != null) {
                        heVar.run();
                    }
                    u8aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 2:
                kea keaVar = (kea) this.c;
                String str3 = (String) this.e;
                ArrayList arrayList = (ArrayList) this.h;
                lbb lbbVar = (lbb) this.b;
                fea feaVar = new fea(keaVar);
                feaVar.f = (String) this.d;
                feaVar.e = str3;
                feaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    dea deaVar = (dea) arrayList.get(i11);
                    File file = new File(deaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            feaVar.h += length;
                            feaVar.d.add(deaVar);
                            feaVar.a.put(deaVar.a, deaVar);
                            hashMap.put(deaVar.a, feaVar);
                        }
                    }
                    if (i11 == 0) {
                        pl.e3(new ax9(lbbVar, (byte) 23));
                        return;
                    }
                }
                pl.e3(new kv7(keaVar, feaVar, hashMap, str3, lbbVar, (byte) 22));
                return;
            case 3:
                kea keaVar2 = (kea) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                e97 e97Var = (e97) this.e;
                File file2 = (File) this.f;
                wda wdaVar = (wda) this.h;
                String str4 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = e97Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(e97Var.k);
                    keaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, e97Var.r1 ? 1 : 0, 0L);
                    keaVar2.getNotificationCenter().k(51, e97Var.k);
                    wdaVar.g = (TLRPC.PhotoSize) a10.g(1, tL_photo.sizes);
                    wdaVar.h = tL_photo;
                    wdaVar.l = null;
                    if (wdaVar.e == 4) {
                        wdaVar.p = true;
                        keaVar2.L(wdaVar, wdaVar.x.indexOf(e97Var));
                        return;
                    }
                    keaVar2.L(wdaVar, -1);
                    return;
                }
                if (e21.a) {
                    StringBuilder p = xq8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    ef4.d(p.toString());
                }
                wdaVar.c();
                return;
            case 4:
                kea keaVar3 = (kea) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                wda wdaVar2 = (wda) this.e;
                String str5 = (String) this.h;
                e97 e97Var2 = (e97) this.b;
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
                    wdaVar2.j = null;
                    wdaVar2.i = null;
                    HashMap hashMap2 = wdaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = wdaVar2.x.indexOf(e97Var2);
                    ArrayList arrayList3 = wdaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) wdaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = wdaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) wdaVar2.E.get(str5 + "_t");
                        }
                    }
                    wdaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        wdaVar2.p = true;
                        keaVar3.L(wdaVar2, indexOf);
                        return;
                    }
                    keaVar3.s0(wdaVar2, false);
                    return;
                }
                wdaVar2.c();
                return;
            case 5:
                final d2b d2bVar = (d2b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                d2bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(d2bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
                    TextView b = n8f.b(d2bVar.getContext(), 16.0f, lvb.j5, false, null);
                    b.setText(ag6.M0(2131749991, null));
                    linearLayout4.addView(b, j0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    rqb rqbVar = new rqb(d2bVar.getContext(), d2bVar.H0);
                    pqb b2 = rqbVar.b(charSequence);
                    b2.setFilled(true);
                    ywa ywaVar = (ywa) b2.getChildAt(0);
                    ywaVar.setTextSize(1, 12.0f);
                    ywaVar.setGravity(17);
                    linearLayout4.addView(rqbVar, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                    alertDialog$Builder3.a.S = ag6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(t6b.T0(ag6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new nd() {
                        @Override
                        public final void n(qd qdVar2, int i13) {
                            d2b d2bVar2 = d2b.this;
                            d2bVar2.getClass();
                            k11 g = qdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(d2bVar2.a).sendRequest(tL_payments_sendStarsForm, new oj3(d2bVar2, g, qdVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    d2bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 6:
                d2b d2bVar2 = (d2b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                t05[] t05VarArr = (t05[]) this.d;
                Long l = (Long) this.e;
                ts9 ts9Var = (ts9) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    kh7.s1(d2bVar2.a).k4(tL_users_userFull.users, false);
                    kh7.s1(d2bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        a10.v(ag6.a0(null, null, 2131743338, uh3.s(l.longValue())), new c41(t05VarArr[0].c, d2bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        ts9Var.run();
                        return;
                    }
                }
                u31 Z = d2bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 7:
                o4b o4bVar = (o4b) this.c;
                List list = (List) this.e;
                gg2 gg2Var = (gg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                fj0 fj0Var = (fj0) this.b;
                Activity activity = (Activity) this.d;
                if (list.isEmpty()) {
                    pl.e3(new i3b(gg2Var, (byte) 0));
                    return;
                }
                nv8 nv8Var = (nv8) list.get(0);
                if (nv8Var.a() == null) {
                    pl.e3(new i3b(gg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(o4bVar.a).sendRequest(tL_payments_canPurchaseStore, new ko0(nv8Var, fj0Var, (yjc) gg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 8:
                ((boolean[]) this.d)[0] = true;
                ((o4b) this.c).Y((e97) this.e, (TLRPC.InputInvoice) this.f, (TLRPC.TL_payments_paymentFormStars) this.h, new a82((fkc) this.b, (byte) 5));
                return;
            case 9:
                o4b o4bVar2 = (o4b) this.c;
                Runnable runnable = (Runnable) this.d;
                e97 e97Var3 = (e97) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                fkc fkcVar = (fkc) this.b;
                if (!o4bVar2.e) {
                    o4b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                o4bVar2.X(e97Var3, inputInvoice, tL_payments_paymentFormStars, runnable, fkcVar);
                return;
            case 10:
                o4b o4bVar3 = (o4b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                e97 e97Var4 = (e97) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                bp1 bp1Var = (bp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    o4bVar3.X(e97Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, bp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    o4b.c(str);
                }
                bp1Var.run();
                return;
            case 11:
                e4b e4bVar = (e4b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                f4b f4bVar = (f4b) this.e;
                fkc fkcVar2 = (fkc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = e4bVar.b;
                int i13 = e4bVar.a;
                HashMap hashMap4 = e4bVar.h;
                ArrayList arrayList5 = e4bVar.e;
                e4bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i14 = tL_starGiftCollection2.collection_id;
                    f4bVar.d = i14;
                    hashMap4.put(Integer.valueOf(i14), f4bVar);
                    e4bVar.j();
                    rt7.f(i13).k(235, Long.valueOf(j3), e4bVar);
                    fkcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    c41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                e4bVar.j();
                rt7.f(i13).k(235, Long.valueOf(j3), e4bVar);
                return;
            case 12:
                zbb zbbVar = (zbb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    zbbVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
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
            case 13:
                fdb fdbVar = (fdb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) fdbVar.e);
                sb.append("{");
                sb.append(fdbVar.d);
                sb.append("} preloadCache {");
                sb.append(mdb.k0(arrayList6));
                io9.r("}", sb);
                ArrayList arrayList7 = fdbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) this.e);
                fdbVar.t = false;
                int i15 = fdbVar.c;
                kh7.s1(i15).k4((ArrayList) this.f, true);
                kh7.s1(i15).d4((ArrayList) this.h, true);
                if (fdbVar.v) {
                    fdbVar.v = false;
                    fdbVar.y = null;
                    fdbVar.j();
                    return;
                }
                fdbVar.m.addAll(hashSet);
                fdbVar.k.clear();
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    fdbVar.t((e97) arrayList6.get(i16), true);
                }
                fdbVar.d(false);
                edb edbVar = fdbVar.y;
                if (edbVar != null) {
                    edbVar.a(0);
                    fdbVar.y = null;
                }
                rt7.f(i15).k(332, fdbVar);
                return;
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                return;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (a95) this.d, (String) this.e, (a95) this.f, (yjc) this.b);
                return;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (yjc) this.b);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.f;
                kh7 kh7Var = (kh7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                w4d w4dVar = (w4d) this.h;
                o62 o62Var = (o62) this.b;
                ((int[]) this.c)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    kh7Var.k4(tL_contacts_resolvedPeer.users, false);
                    kh7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = kh7Var.X1(Long.valueOf(uh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        w4dVar.run();
                        return;
                    }
                }
                o62Var.a(null);
                return;
        }
    }

    public m4a(o4b o4bVar, List list, gg2 gg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, fj0 fj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = o4bVar;
        this.e = list;
        this.f = gg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = fj0Var;
        this.d = activity;
    }

    public m4a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public m4a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public m4a(u8a u8aVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = u8aVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
