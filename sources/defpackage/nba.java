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
public final class nba implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public nba(eqa eqaVar, String str, String str2, String str3, ArrayList arrayList, unb unbVar) {
        this.a = (byte) 4;
        this.b = eqaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = unbVar;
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
        e T;
        String str2;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                qba qbaVar = (qba) this.b;
                oba obaVar = (oba) this.h;
                qbaVar.k = false;
                qbaVar.l = true;
                int i10 = qbaVar.a;
                pq7.v1(i10).o4((ArrayList) this.c, true);
                pq7.v1(i10).h4((ArrayList) this.d, true);
                rn.g(i10).d((ArrayList) this.e);
                ArrayList arrayList = qbaVar.c;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.f);
                qbaVar.l();
                if (!qbaVar.m) {
                    obaVar.run();
                    return;
                }
                return;
            case 1:
                qba qbaVar2 = (qba) this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                mv6 mv6Var = (mv6) this.h;
                ArrayList arrayList3 = qbaVar2.c;
                ArrayList arrayList4 = qbaVar2.i;
                int i11 = qbaVar2.a;
                pq7.v1(i11).o4((ArrayList) this.c, true);
                pq7.v1(i11).h4((ArrayList) this.d, true);
                rn.g(i11).d((ArrayList) this.e);
                for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                    qbaVar2.i(((Long) arrayList2.get(i12)).longValue());
                }
                for (int i13 = 0; i13 < mv6Var.m(); i13++) {
                    long j2 = mv6Var.j(i13);
                    fi7 fi7Var = new fi7(qbaVar2.a, (TLRPC.Message) mv6Var.n(i13), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        pba pbaVar = (pba) arrayList4.get(i14);
                        if (pbaVar.a == j2) {
                            pbaVar.c = fi7Var.i1();
                            pbaVar.d = fi7Var;
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        pba pbaVar2 = (pba) arrayList3.get(i15);
                        if (pbaVar2.a == j2) {
                            pbaVar2.c = fi7Var.i1();
                            pbaVar2.d = fi7Var;
                        }
                    }
                }
                qbaVar2.k();
                return;
            case 2:
                bga bgaVar = (bga) this.b;
                ef efVar = (ef) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                bgaVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        tk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                bgaVar.getMessagesController().k4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = km3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = bgaVar.getConnectionsManager().getCurrentTime();
                bgaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bgaVar.getMessagesController().y.add(tL_dialog);
                bgaVar.getMessagesController().m5(null);
                et7 messagesStorage = bgaVar.getMessagesStorage();
                messagesStorage.a.b(new yb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                bgaVar.getNotificationCenter().k(3, new Object[0]);
                bgaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new hy9(bgaVar, (byte) 22));
                return;
            case 3:
                final nka nkaVar = (nka) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (nkaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nkaVar.d2);
                                if (hh2.V(nkaVar.R1)) {
                                    i9 = 2131751245;
                                } else {
                                    i9 = 2131751238;
                                }
                                alertDialog$Builder.a.V = xo6.M0(i9, null);
                                alertDialog$Builder.a.X = cn.W2(xo6.a0(null, null, 2131751215, nkaVar.R1.title, uwc.k(user2, true)));
                                alertDialog$Builder.j(xo6.M0(2131751219, null), new l9a(nkaVar, user2, (byte) 6));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i16) {
                                        byte b = r2;
                                        nka nkaVar2 = nkaVar;
                                        switch (b) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    nkaVar2.dismiss();
                                                    T2.presentFragment(new usc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                nkaVar2.b2.setLoading(false);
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
                                ConnectionsManager.getInstance(nkaVar.a).sendRequest(new TLMethod_account_getPassword(), new zi8(nkaVar, twoStepVerificationActivity, user2, (byte) 11), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (nkaVar.d2 != null && !hwc.h(k5.a(nkaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new rh6(5, nkaVar.a, null, nkaVar.d2, T2);
                                        return;
                                    }
                                    return;
                                }
                                e T3 = LaunchActivity.T();
                                if (T3 != null) {
                                    nkaVar.dismiss();
                                    T3.presentFragment(new aic(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.B0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    el.e0(tL_error, T4, hh2.V(nkaVar.R1), hh2.Y(nkaVar.R1), tLMethod_channels_editCreator_layer222);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nkaVar.d2);
                            alertDialog$Builder2.a.V = xo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(nkaVar.d2);
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(nkaVar.d2);
                            int i16 = l8c.d5;
                            n9c.X(textView, i16, null);
                            textView.setTextSize(1, 16.0f);
                            if (xo6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (hh2.V(nkaVar.R1)) {
                                dg9.r(null, null, 2131751206, new Object[]{uwc.k(user2, true)}, textView);
                            } else {
                                dg9.r(null, null, 2131751224, new Object[]{uwc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, mgf.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(nkaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(nkaVar.d2);
                            imageView.setImageResource(2131231633);
                            if (xo6.a0) {
                                i3 = cn.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = cn.M(9.0f);
                            if (xo6.a0) {
                                M = 0;
                            } else {
                                M = cn.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            n9c.s(imageView, i16, null, mode);
                            TextView textView2 = new TextView(nkaVar.d2);
                            n9c.X(textView2, i16, null);
                            textView2.setTextSize(1, 16.0f);
                            if (xo6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(cn.W2(xo6.M0(2131751223, null)));
                            if (xo6.a0) {
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                                linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, mgf.o(-2, -2));
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(nkaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(nkaVar.d2);
                            imageView2.setImageResource(2131231633);
                            if (xo6.a0) {
                                i5 = cn.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = cn.M(9.0f);
                            if (xo6.a0) {
                                M2 = 0;
                            } else {
                                M2 = cn.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            n9c.s(imageView2, i16, null, mode);
                            TextView textView3 = new TextView(nkaVar.d2);
                            n9c.X(textView3, i16, null);
                            textView3.setTextSize(1, 16.0f);
                            if (xo6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(cn.W2(xo6.M0(2131751222, null)));
                            if (xo6.a0) {
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, mgf.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, mgf.o(-2, -2));
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(xo6.M0(2131751214, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i162) {
                                        byte b = r2;
                                        nka nkaVar2 = nkaVar;
                                        switch (b) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i162) {
                                        byte b = r2;
                                        nka nkaVar2 = nkaVar;
                                        switch (b) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(nkaVar.d2);
                                n9c.X(textView4, i16, null);
                                textView4.setTextSize(1, 16.0f);
                                if (xo6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                dg9.q(textView4, i8 | 48, null, 2131751221);
                                linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(xo6.M0(2131747393, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i162) {
                                        byte b = r2;
                                        nka nkaVar2 = nkaVar;
                                        switch (b) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                nkaVar2.b2.setLoading(false);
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
                    cf cfVar = nkaVar.T1;
                    if (cfVar != null) {
                        cfVar.run();
                    }
                    nkaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 4:
                eqa eqaVar = (eqa) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList5 = (ArrayList) this.c;
                unb unbVar = (unb) this.h;
                zpa zpaVar = new zpa(eqaVar);
                zpaVar.f = (String) this.d;
                zpaVar.e = str3;
                zpaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList5.size();
                for (int i17 = 0; i17 < size; i17++) {
                    xpa xpaVar = (xpa) arrayList5.get(i17);
                    File file = new File(xpaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            zpaVar.h += length;
                            zpaVar.d.add(xpaVar);
                            zpaVar.a.put(xpaVar.a, xpaVar);
                            hashMap.put(xpaVar.a, zpaVar);
                        }
                    }
                    if (i17 == 0) {
                        cn.g3(new fka(unbVar, (byte) 6));
                        return;
                    }
                }
                cn.g3(new tz7(eqaVar, zpaVar, hashMap, str3, unbVar, (byte) 24));
                return;
            case 5:
                eqa eqaVar2 = (eqa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                fi7 fi7Var2 = (fi7) this.d;
                File file2 = (File) this.e;
                qpa qpaVar = (qpa) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = fi7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(fi7Var2.k);
                    eqaVar2.getMessagesStorage().n1(arrayList6, false, true, false, 0, false, fi7Var2.r1 ? 1 : 0, 0L);
                    eqaVar2.getNotificationCenter().k(51, fi7Var2.k);
                    qpaVar.g = (TLRPC.PhotoSize) y50.g(1, tL_photo.sizes);
                    qpaVar.h = tL_photo;
                    qpaVar.l = null;
                    if (qpaVar.e == 4) {
                        qpaVar.p = true;
                        eqaVar2.L(qpaVar, qpaVar.x.indexOf(fi7Var2));
                        return;
                    }
                    eqaVar2.L(qpaVar, -1);
                    return;
                }
                if (g41.a) {
                    StringBuilder p = j19.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    tk4.d(p.toString());
                }
                qpaVar.c();
                return;
            case 6:
                eqa eqaVar3 = (eqa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                qpa qpaVar2 = (qpa) this.e;
                String str5 = (String) this.f;
                fi7 fi7Var3 = (fi7) this.h;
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
                    qpaVar2.j = null;
                    qpaVar2.i = null;
                    HashMap hashMap2 = qpaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = qpaVar2.x.indexOf(fi7Var3);
                    ArrayList arrayList7 = qpaVar2.A;
                    if (arrayList7 != null && indexOf >= 0 && indexOf < arrayList7.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) qpaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = qpaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) qpaVar2.E.get(str5 + "_t");
                        }
                    }
                    qpaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        qpaVar2.p = true;
                        eqaVar3.L(qpaVar2, indexOf);
                        return;
                    }
                    eqaVar3.s0(qpaVar2, false);
                    return;
                }
                qpaVar2.c();
                return;
            case 7:
                final meb mebVar = (meb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                mebVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList8 = paymentForm.invoice.prices;
                    int size2 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList8.get(i18);
                        i18++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(mebVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    TextView b = lpf.b(mebVar.getContext(), 16.0f, l8c.d5, false, null);
                    b.setText(xo6.M0(2131749919, null));
                    linearLayout4.addView(b, mgf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    r3c r3cVar = new r3c(mebVar.getContext(), mebVar.K0);
                    p3c b2 = r3cVar.b(charSequence);
                    b2.setFilled(true);
                    e9b e9bVar = (e9b) b2.getChildAt(0);
                    e9bVar.setTextSize(1, 12.0f);
                    e9bVar.setGravity(17);
                    linearLayout4.addView(r3cVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                    alertDialog$Builder3.a.V = xo6.M0(2131749918, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(djb.b1(xo6.a0(null, null, 2131749920, Integer.valueOf((int) j))), new we() {
                        @Override
                        public final void y(ef efVar2, int i19) {
                            meb mebVar2 = meb.this;
                            mebVar2.getClass();
                            l31 h = efVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(mebVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new do3(mebVar2, h, efVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    mebVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 8:
                meb mebVar2 = (meb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                g85[] g85VarArr = (g85[]) this.d;
                Long l = (Long) this.e;
                sta staVar = (sta) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    pq7.v1(mebVar2.a).o4(tL_users_userFull.users, false);
                    pq7.v1(mebVar2.a).h4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        y50.w(xo6.a0(null, null, 2131743188, km3.s(l.longValue())), new d61(g85VarArr[0].c, mebVar2.K0), 2131624012, 36);
                        return;
                    } else {
                        staVar.run();
                        return;
                    }
                }
                w51 Z = mebVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 9:
                ygb ygbVar = (ygb) this.b;
                List list = (List) this.c;
                ej2 ej2Var = (ej2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                bl0 bl0Var = (bl0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    cn.g3(new rfb(ej2Var, (byte) 0));
                    return;
                }
                b69 b69Var = (b69) list.get(0);
                if (b69Var.a() == null) {
                    cn.g3(new rfb(ej2Var, (byte) 1));
                    return;
                }
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(ygbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new lq0(b69Var, bl0Var, (dyc) ej2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                return;
            case 10:
                ((boolean[]) this.c)[0] = true;
                ((ygb) this.b).Y((fi7) this.d, (TLRPC.InputInvoice) this.e, (TLRPC.TL_payments_paymentFormStars) this.f, new ga2((kyc) this.h, (byte) 5));
                return;
            case 11:
                ygb ygbVar2 = (ygb) this.b;
                Runnable runnable = (Runnable) this.c;
                fi7 fi7Var4 = (fi7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                kyc kycVar = (kyc) this.h;
                if (!ygbVar2.e) {
                    ygb.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                ygbVar2.X(fi7Var4, inputInvoice, tL_payments_paymentFormStars, runnable, kycVar);
                return;
            case 12:
                ygb ygbVar3 = (ygb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                fi7 fi7Var5 = (fi7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                zq1 zq1Var = (zq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    ygbVar3.X(fi7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, zq1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    ygb.c(str);
                }
                zq1Var.run();
                return;
            case 13:
                ogb ogbVar = (ogb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                pgb pgbVar = (pgb) this.e;
                kyc kycVar2 = (kyc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = ogbVar.b;
                int i19 = ogbVar.a;
                HashMap hashMap4 = ogbVar.h;
                ArrayList arrayList9 = ogbVar.e;
                ogbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList9.remove(tL_starGiftCollection);
                    arrayList9.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i20 = tL_starGiftCollection2.collection_id;
                    pgbVar.d = i20;
                    hashMap4.put(Integer.valueOf(i20), pgbVar);
                    ogbVar.j();
                    j38.f(i19).k(238, Long.valueOf(j4), ogbVar);
                    kycVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                    d61.b0(T).g0(tL_error5, false);
                }
                arrayList9.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                ogbVar.j();
                j38.f(i19).k(238, Long.valueOf(j4), ogbVar);
                return;
            case 14:
                iob iobVar = (iob) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    iobVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), cn.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 15:
                mpb mpbVar = (mpb) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) mpbVar.e);
                sb.append("{");
                sb.append(mpbVar.d);
                sb.append("} preloadCache {");
                sb.append(upb.k0(arrayList10));
                dg9.s("}", sb);
                ArrayList arrayList11 = mpbVar.g;
                arrayList11.clear();
                arrayList11.addAll((ArrayList) this.d);
                mpbVar.t = false;
                int i21 = mpbVar.c;
                pq7.v1(i21).o4((ArrayList) this.e, true);
                pq7.v1(i21).h4((ArrayList) this.f, true);
                if (mpbVar.v) {
                    mpbVar.v = false;
                    mpbVar.y = null;
                    mpbVar.j();
                    return;
                }
                mpbVar.m.addAll(hashSet);
                mpbVar.k.clear();
                for (int i22 = 0; i22 < arrayList10.size(); i22++) {
                    mpbVar.t((fi7) arrayList10.get(i22), true);
                }
                mpbVar.d(false);
                lpb lpbVar = mpbVar.y;
                if (lpbVar != null) {
                    lpbVar.a(0);
                    mpbVar.y = null;
                }
                j38.f(i21).k(336, mpbVar);
                return;
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (eh5) this.d, (String) this.e, (eh5) this.f, (dyc) this.h);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (dyc) this.h);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.c;
                pq7 pq7Var = (pq7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                rkd rkdVar = (rkd) this.f;
                t82 t82Var = (t82) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    pq7Var.o4(tL_contacts_resolvedPeer.users, false);
                    pq7Var.h4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User a2 = pq7Var.a2(Long.valueOf(km3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = a2;
                    if (a2 != null) {
                        rkdVar.run();
                        return;
                    }
                }
                t82Var.a(null);
                return;
        }
    }

    public nba(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
