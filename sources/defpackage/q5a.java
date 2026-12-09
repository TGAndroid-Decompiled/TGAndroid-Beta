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
public final class q5a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public q5a(WalletEngine2 walletEngine2, byte[] bArr, la5 la5Var, String str, la5 la5Var2, zkc zkcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = la5Var;
        this.e = str;
        this.f = la5Var2;
        this.b = zkcVar;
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
        int i10 = 0;
        switch (this.a) {
            case 0:
                t5a t5aVar = (t5a) this.c;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                t5aVar.n = false;
                if (!((Activity) this.d).isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        mf4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t5aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = gi3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = t5aVar.getConnectionsManager().getCurrentTime();
                t5aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                t5aVar.getMessagesController().y.add(tL_dialog);
                t5aVar.getMessagesController().i5(null);
                ml7 messagesStorage = t5aVar.getMessagesStorage();
                messagesStorage.a.b(new g47(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                t5aVar.getNotificationCenter().k(3, new Object[0]);
                t5aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ku9(t5aVar, (byte) 15));
                return;
            case 1:
                final aaa aaaVar = (aaa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (aaaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aaaVar.a2);
                                if (we2.V(aaaVar.O1)) {
                                    i9 = 2131751280;
                                } else {
                                    i9 = 2131751273;
                                }
                                alertDialog$Builder.a.S = kh6.M0(i9, null);
                                alertDialog$Builder.a.U = bm.V2(kh6.a0(null, null, 2131751250, aaaVar.O1.title, bkc.k(user2, true)));
                                alertDialog$Builder.j(kh6.M0(2131751254, null), new v7a(aaaVar, user2, (byte) 2));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new vd() {
                                    @Override
                                    public final void m(de deVar2, int i11) {
                                        byte b = r2;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    aaaVar2.dismiss();
                                                    S2.presentFragment(new fgc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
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
                                ConnectionsManager.getInstance(aaaVar.a).sendRequest(new TL_account.getPassword(), new ov8(aaaVar, twoStepVerificationActivity, user2, (byte) 8), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (aaaVar.a2 != null && !njc.h(k5.a(aaaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new fa6(5, aaaVar.a, null, aaaVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    aaaVar.dismiss();
                                    S3.presentFragment(new p5c(1));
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
                                    dk.e0(tL_error, S4, we2.V(aaaVar.O1), we2.Y(aaaVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(aaaVar.a2);
                            alertDialog$Builder2.a.S = kh6.M0(2131751255, null);
                            LinearLayout linearLayout = new LinearLayout(aaaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(aaaVar.a2);
                            int i11 = nwb.j5;
                            lxb.X(textView, i11, null);
                            textView.setTextSize(1, 16.0f);
                            if (kh6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (we2.V(aaaVar.O1)) {
                                op9.r(null, null, 2131751241, new Object[]{bkc.k(user2, true)}, textView);
                            } else {
                                op9.r(null, null, 2131751259, new Object[]{bkc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, k1f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(aaaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(aaaVar.a2);
                            imageView.setImageResource(2131231630);
                            if (kh6.a0) {
                                i3 = bm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = bm.M(9.0f);
                            if (kh6.a0) {
                                M = 0;
                            } else {
                                M = bm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            lxb.s(imageView, i11, null, mode);
                            TextView textView2 = new TextView(aaaVar.a2);
                            lxb.X(textView2, i11, null);
                            textView2.setTextSize(1, 16.0f);
                            if (kh6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(bm.V2(kh6.M0(2131751258, null)));
                            if (kh6.a0) {
                                linearLayout2.addView(textView2, k1f.o(-1, -2));
                                linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, k1f.o(-2, -2));
                                linearLayout2.addView(textView2, k1f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(aaaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(aaaVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (kh6.a0) {
                                i5 = bm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = bm.M(9.0f);
                            if (kh6.a0) {
                                M2 = 0;
                            } else {
                                M2 = bm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            lxb.s(imageView2, i11, null, mode);
                            TextView textView3 = new TextView(aaaVar.a2);
                            lxb.X(textView3, i11, null);
                            textView3.setTextSize(1, 16.0f);
                            if (kh6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(bm.V2(kh6.M0(2131751257, null)));
                            if (kh6.a0) {
                                linearLayout3.addView(textView3, k1f.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, k1f.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, k1f.o(-2, -2));
                                linearLayout3.addView(textView3, k1f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(kh6.M0(2131751249, null), new vd() {
                                    @Override
                                    public final void m(de deVar2, int i112) {
                                        byte b = r2;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), new vd() {
                                    @Override
                                    public final void m(de deVar2, int i112) {
                                        byte b = r2;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(aaaVar.a2);
                                lxb.X(textView4, i11, null);
                                textView4.setTextSize(1, 16.0f);
                                if (kh6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                op9.q(textView4, i8 | 48, null, 2131751256);
                                linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(kh6.M0(2131747497, null), new vd() {
                                    @Override
                                    public final void m(de deVar2, int i112) {
                                        byte b = r2;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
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
                    be beVar = aaaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    aaaVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 2:
                qfa qfaVar = (qfa) this.c;
                String str3 = (String) this.e;
                ArrayList arrayList = (ArrayList) this.h;
                pcb pcbVar = (pcb) this.b;
                lfa lfaVar = new lfa(qfaVar);
                lfaVar.f = (String) this.d;
                lfaVar.e = str3;
                lfaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                while (i10 < size) {
                    jfa jfaVar = (jfa) arrayList.get(i10);
                    File file = new File(jfaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            lfaVar.h += length;
                            lfaVar.d.add(jfaVar);
                            lfaVar.a.put(jfaVar.a, jfaVar);
                            hashMap.put(jfaVar.a, lfaVar);
                            i10++;
                            j = 0;
                        }
                    }
                    if (i10 == 0) {
                        bm.f3(new ku9(pcbVar, (byte) 29));
                        return;
                    } else {
                        i10++;
                        j = 0;
                    }
                }
                bm.f3(new ww7(qfaVar, lfaVar, hashMap, str3, pcbVar, (byte) 24));
                return;
            case 3:
                qfa qfaVar2 = (qfa) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                pa7 pa7Var = (pa7) this.e;
                File file2 = (File) this.f;
                cfa cfaVar = (cfa) this.h;
                String str4 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = pa7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(pa7Var.k);
                    qfaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, pa7Var.r1 ? 1 : 0, 0L);
                    qfaVar2.getNotificationCenter().k(51, pa7Var.k);
                    cfaVar.g = (TLRPC.PhotoSize) k10.g(1, tL_photo.sizes);
                    cfaVar.h = tL_photo;
                    cfaVar.l = null;
                    if (cfaVar.e == 4) {
                        cfaVar.p = true;
                        qfaVar2.L(cfaVar, cfaVar.x.indexOf(pa7Var));
                        return;
                    }
                    qfaVar2.L(cfaVar, -1);
                    return;
                }
                if (o21.a) {
                    StringBuilder p = js8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    mf4.d(p.toString());
                }
                cfaVar.c();
                return;
            case 4:
                qfa qfaVar3 = (qfa) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                cfa cfaVar2 = (cfa) this.e;
                String str5 = (String) this.h;
                pa7 pa7Var2 = (pa7) this.b;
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
                    cfaVar2.j = null;
                    cfaVar2.i = null;
                    HashMap hashMap2 = cfaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = cfaVar2.x.indexOf(pa7Var2);
                    ArrayList arrayList3 = cfaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) cfaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = cfaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) cfaVar2.E.get(str5 + "_t");
                        }
                    }
                    cfaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        cfaVar2.p = true;
                        qfaVar3.L(cfaVar2, indexOf);
                        return;
                    }
                    qfaVar3.s0(cfaVar2, false);
                    return;
                }
                cfaVar2.c();
                return;
            case 5:
                h3b h3bVar = (h3b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                d25[] d25VarArr = (d25[]) this.d;
                Long l = (Long) this.e;
                zt9 zt9Var = (zt9) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    xi7.s1(h3bVar.a).k4(tL_users_userFull.users, false);
                    xi7.s1(h3bVar.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        k10.v(kh6.a0(null, null, 2131743330, gi3.s(l.longValue())), new m41(d25VarArr[0].c, h3bVar.H0), 2131624012, 36);
                        return;
                    } else {
                        zt9Var.run();
                        return;
                    }
                }
                e41 Z = h3bVar.j().Z(tL_error2);
                Z.u = true;
                Z.j();
                return;
            case 6:
                final h3b h3bVar2 = (h3b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                h3bVar2.getClass();
                if (tLObject4 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject4;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i12);
                        i12++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(h3bVar2.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b = n9f.b(h3bVar2.getContext(), 16.0f, nwb.j5, false, null);
                    b.setText(kh6.M0(2131749992, null));
                    linearLayout4.addView(b, k1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    urb urbVar = new urb(h3bVar2.getContext(), h3bVar2.H0);
                    srb b2 = urbVar.b(charSequence);
                    b2.setFilled(true);
                    dya dyaVar = (dya) b2.getChildAt(0);
                    dyaVar.setTextSize(1, 12.0f);
                    dyaVar.setGravity(17);
                    linearLayout4.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h3bVar2.H0, h3bVar2.getContext());
                    alertDialog$Builder3.a.S = kh6.M0(2131749991, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(y7b.T0(kh6.a0(null, null, 2131749993, Integer.valueOf((int) j))), new vd() {
                        @Override
                        public final void m(de deVar2, int i13) {
                            h3b h3bVar3 = h3b.this;
                            h3bVar3.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(h3bVar3.a).sendRequest(tL_payments_sendStarsForm, new yj3(h3bVar3, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error3 != null) {
                    h3bVar2.j().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 7:
                s5b s5bVar = (s5b) this.c;
                List list = (List) this.e;
                pg2 pg2Var = (pg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                pj0 pj0Var = (pj0) this.b;
                Activity activity = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new m4b(pg2Var, (byte) 0));
                    return;
                }
                xw8 xw8Var = (xw8) list.get(0);
                if (xw8Var.a() == null) {
                    bm.f3(new m4b(pg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(s5bVar.a).sendRequest(tL_payments_canPurchaseStore, new uo0(xw8Var, pj0Var, (zkc) pg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 8:
                ((boolean[]) this.d)[0] = true;
                ((s5b) this.c).Y((pa7) this.e, (TLRPC.InputInvoice) this.f, (TLRPC.TL_payments_paymentFormStars) this.h, new j82((glc) this.b, (byte) 5));
                return;
            case 9:
                s5b s5bVar2 = (s5b) this.c;
                Runnable runnable = (Runnable) this.d;
                pa7 pa7Var3 = (pa7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                glc glcVar = (glc) this.b;
                if (!s5bVar2.e) {
                    s5b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                s5bVar2.X(pa7Var3, inputInvoice, tL_payments_paymentFormStars, runnable, glcVar);
                return;
            case 10:
                s5b s5bVar3 = (s5b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                pa7 pa7Var4 = (pa7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                wj1 wj1Var = (wj1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    s5bVar3.X(pa7Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, wj1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    s5b.c(str);
                }
                wj1Var.run();
                return;
            case 11:
                i5b i5bVar = (i5b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                j5b j5bVar = (j5b) this.e;
                glc glcVar2 = (glc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = i5bVar.b;
                int i13 = i5bVar.a;
                HashMap hashMap4 = i5bVar.h;
                ArrayList arrayList5 = i5bVar.e;
                i5bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i14 = tL_starGiftCollection2.collection_id;
                    j5bVar.d = i14;
                    hashMap4.put(Integer.valueOf(i14), j5bVar);
                    i5bVar.j();
                    dv7.f(i13).k(235, Long.valueOf(j3), i5bVar);
                    glcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    m41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                i5bVar.j();
                dv7.f(i13).k(235, Long.valueOf(j3), i5bVar);
                return;
            case 12:
                fdb fdbVar = (fdb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    fdbVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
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
                keb kebVar = (keb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) kebVar.e);
                sb.append("{");
                sb.append(kebVar.d);
                sb.append("} preloadCache {");
                sb.append(reb.k0(arrayList6));
                op9.s("}", sb);
                ArrayList arrayList7 = kebVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) this.e);
                kebVar.t = false;
                int i15 = kebVar.c;
                xi7.s1(i15).k4((ArrayList) this.f, true);
                xi7.s1(i15).d4((ArrayList) this.h, true);
                if (kebVar.v) {
                    kebVar.v = false;
                    kebVar.y = null;
                    kebVar.j();
                    return;
                }
                kebVar.m.addAll(hashSet);
                kebVar.k.clear();
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    kebVar.t((pa7) arrayList6.get(i16), true);
                }
                kebVar.d(false);
                jeb jebVar = kebVar.y;
                if (jebVar != null) {
                    jebVar.a(0);
                    kebVar.y = null;
                }
                dv7.f(i15).k(332, kebVar);
                return;
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                return;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (la5) this.d, (String) this.e, (la5) this.f, (zkc) this.b);
                return;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (zkc) this.b);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.f;
                xi7 xi7Var = (xi7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                y5d y5dVar = (y5d) this.h;
                x62 x62Var = (x62) this.b;
                ((int[]) this.c)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    xi7Var.k4(tL_contacts_resolvedPeer.users, false);
                    xi7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = xi7Var.X1(Long.valueOf(gi3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        y5dVar.run();
                        return;
                    }
                }
                x62Var.a(null);
                return;
        }
    }

    public q5a(s5b s5bVar, List list, pg2 pg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, pj0 pj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = s5bVar;
        this.e = list;
        this.f = pg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = pj0Var;
        this.d = activity;
    }

    public q5a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public q5a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public q5a(aaa aaaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = aaaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
