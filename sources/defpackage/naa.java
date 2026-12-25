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
public final class naa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public naa(epa epaVar, String str, String str2, String str3, ArrayList arrayList, vmb vmbVar) {
        this.a = (byte) 4;
        this.b = epaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = vmbVar;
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
        int i10 = 0;
        switch (this.a) {
            case 0:
                qaa qaaVar = (qaa) this.b;
                oaa oaaVar = (oaa) this.h;
                qaaVar.k = false;
                qaaVar.l = true;
                int i11 = qaaVar.a;
                cq7.w1(i11).p4((ArrayList) this.c, true);
                cq7.w1(i11).i4((ArrayList) this.d, true);
                rn.g(i11).d((ArrayList) this.e);
                ArrayList arrayList = qaaVar.c;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.f);
                qaaVar.l();
                if (!qaaVar.m) {
                    oaaVar.run();
                    return;
                }
                return;
            case 1:
                qaa qaaVar2 = (qaa) this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                jv6 jv6Var = (jv6) this.h;
                ArrayList arrayList3 = qaaVar2.c;
                ArrayList arrayList4 = qaaVar2.i;
                int i12 = qaaVar2.a;
                cq7.w1(i12).p4((ArrayList) this.c, true);
                cq7.w1(i12).i4((ArrayList) this.d, true);
                rn.g(i12).d((ArrayList) this.e);
                for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                    qaaVar2.i(((Long) arrayList2.get(i13)).longValue());
                }
                for (int i14 = 0; i14 < jv6Var.m(); i14++) {
                    long j2 = jv6Var.j(i14);
                    qh7 qh7Var = new qh7(qaaVar2.a, (TLRPC.Message) jv6Var.n(i14), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        paa paaVar = (paa) arrayList4.get(i15);
                        if (paaVar.a == j2) {
                            paaVar.c = qh7Var.i1();
                            paaVar.d = qh7Var;
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        paa paaVar2 = (paa) arrayList3.get(i16);
                        if (paaVar2.a == j2) {
                            paaVar2.c = qh7Var.i1();
                            paaVar2.d = qh7Var;
                        }
                    }
                }
                qaaVar2.k();
                return;
            case 2:
                bfa bfaVar = (bfa) this.b;
                ef efVar = (ef) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                bfaVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        rk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                bfaVar.getMessagesController().l4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = im3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = bfaVar.getConnectionsManager().getCurrentTime();
                bfaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bfaVar.getMessagesController().y.add(tL_dialog);
                bfaVar.getMessagesController().n5(null);
                qs7 messagesStorage = bfaVar.getMessagesStorage();
                messagesStorage.a.b(new jb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                bfaVar.getNotificationCenter().k(3, new Object[0]);
                bfaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ov9(bfaVar, (byte) 24));
                return;
            case 3:
                final mja mjaVar = (mja) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (mjaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mjaVar.d2);
                                if (fh2.V(mjaVar.R1)) {
                                    i9 = 2131751245;
                                } else {
                                    i9 = 2131751238;
                                }
                                alertDialog$Builder.a.V = uo6.M0(i9, null);
                                alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131751215, mjaVar.R1.title, lvc.k(user2, true)));
                                alertDialog$Builder.j(uo6.M0(2131751219, null), new l8a(mjaVar, user2, (byte) 6));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i17) {
                                        byte b = r2;
                                        mja mjaVar2 = mjaVar;
                                        switch (b) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    mjaVar2.dismiss();
                                                    T2.presentFragment(new lrc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                mjaVar2.b2.setLoading(false);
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
                                ConnectionsManager.getInstance(mjaVar.a).sendRequest(new TLMethod_account_getPassword(), new q39(mjaVar, twoStepVerificationActivity, user2, (byte) 8), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (mjaVar.d2 != null && !yuc.h(k5.a(mjaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new ph6(5, mjaVar.a, null, mjaVar.d2, T2);
                                        return;
                                    }
                                    return;
                                }
                                e T3 = LaunchActivity.T();
                                if (T3 != null) {
                                    mjaVar.dismiss();
                                    T3.presentFragment(new qgc(1));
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
                                    el.e0(tL_error, T4, fh2.V(mjaVar.R1), fh2.Y(mjaVar.R1), tLMethod_channels_editCreator_layer222);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mjaVar.d2);
                            alertDialog$Builder2.a.V = uo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(mjaVar.d2);
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(mjaVar.d2);
                            int i17 = d7c.d5;
                            f8c.X(textView, i17, null);
                            textView.setTextSize(1, 16.0f);
                            if (uo6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (fh2.V(mjaVar.R1)) {
                                hd9.q(null, null, 2131751206, new Object[]{lvc.k(user2, true)}, textView);
                            } else {
                                hd9.q(null, null, 2131751224, new Object[]{lvc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, eff.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(mjaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(mjaVar.d2);
                            imageView.setImageResource(2131231633);
                            if (uo6.a0) {
                                i3 = cn.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = cn.M(9.0f);
                            if (uo6.a0) {
                                M = 0;
                            } else {
                                M = cn.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            f8c.s(imageView, i17, null, mode);
                            TextView textView2 = new TextView(mjaVar.d2);
                            f8c.X(textView2, i17, null);
                            textView2.setTextSize(1, 16.0f);
                            if (uo6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(cn.W2(uo6.M0(2131751223, null)));
                            if (uo6.a0) {
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                                linearLayout2.addView(imageView, eff.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, eff.o(-2, -2));
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(mjaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(mjaVar.d2);
                            imageView2.setImageResource(2131231633);
                            if (uo6.a0) {
                                i5 = cn.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = cn.M(9.0f);
                            if (uo6.a0) {
                                M2 = 0;
                            } else {
                                M2 = cn.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            f8c.s(imageView2, i17, null, mode);
                            TextView textView3 = new TextView(mjaVar.d2);
                            f8c.X(textView3, i17, null);
                            textView3.setTextSize(1, 16.0f);
                            if (uo6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(cn.W2(uo6.M0(2131751222, null)));
                            if (uo6.a0) {
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, eff.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, eff.o(-2, -2));
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(uo6.M0(2131751214, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i172) {
                                        byte b = r2;
                                        mja mjaVar2 = mjaVar;
                                        switch (b) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i172) {
                                        byte b = r2;
                                        mja mjaVar2 = mjaVar;
                                        switch (b) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(mjaVar.d2);
                                f8c.X(textView4, i17, null);
                                textView4.setTextSize(1, 16.0f);
                                if (uo6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                hd9.p(textView4, i8 | 48, null, 2131751221);
                                linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(uo6.M0(2131747396, null), new we() {
                                    @Override
                                    public final void y(ef efVar2, int i172) {
                                        byte b = r2;
                                        mja mjaVar2 = mjaVar;
                                        switch (b) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                mjaVar2.b2.setLoading(false);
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
                    cf cfVar = mjaVar.T1;
                    if (cfVar != null) {
                        cfVar.run();
                    }
                    mjaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 4:
                epa epaVar = (epa) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList5 = (ArrayList) this.c;
                vmb vmbVar = (vmb) this.h;
                zoa zoaVar = new zoa(epaVar);
                zoaVar.f = (String) this.d;
                zoaVar.e = str3;
                zoaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList5.size();
                while (i10 < size) {
                    xoa xoaVar = (xoa) arrayList5.get(i10);
                    File file = new File(xoaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            zoaVar.h += length;
                            zoaVar.d.add(xoaVar);
                            zoaVar.a.put(xoaVar.a, xoaVar);
                            hashMap.put(xoaVar.a, zoaVar);
                            i10++;
                            j = 0;
                        }
                    }
                    if (i10 == 0) {
                        cn.g3(new kia(vmbVar, (byte) 8));
                        return;
                    } else {
                        i10++;
                        j = 0;
                    }
                }
                cn.g3(new fz7(epaVar, zoaVar, hashMap, str3, vmbVar, (byte) 24));
                return;
            case 5:
                epa epaVar2 = (epa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                qh7 qh7Var2 = (qh7) this.d;
                File file2 = (File) this.e;
                qoa qoaVar = (qoa) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = qh7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(qh7Var2.k);
                    epaVar2.getMessagesStorage().n1(arrayList6, false, true, false, 0, false, qh7Var2.r1 ? 1 : 0, 0L);
                    epaVar2.getNotificationCenter().k(51, qh7Var2.k);
                    qoaVar.g = (TLRPC.PhotoSize) y50.g(1, tL_photo.sizes);
                    qoaVar.h = tL_photo;
                    qoaVar.l = null;
                    if (qoaVar.e == 4) {
                        qoaVar.p = true;
                        epaVar2.L(qoaVar, qoaVar.x.indexOf(qh7Var2));
                        return;
                    }
                    epaVar2.L(qoaVar, -1);
                    return;
                }
                if (e41.a) {
                    StringBuilder p = k09.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    rk4.d(p.toString());
                }
                qoaVar.c();
                return;
            case 6:
                epa epaVar3 = (epa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                qoa qoaVar2 = (qoa) this.e;
                String str5 = (String) this.f;
                qh7 qh7Var3 = (qh7) this.h;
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
                    qoaVar2.j = null;
                    qoaVar2.i = null;
                    HashMap hashMap2 = qoaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = qoaVar2.x.indexOf(qh7Var3);
                    ArrayList arrayList7 = qoaVar2.A;
                    if (arrayList7 != null && indexOf >= 0 && indexOf < arrayList7.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) qoaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = qoaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) qoaVar2.E.get(str5 + "_t");
                        }
                    }
                    qoaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        qoaVar2.p = true;
                        epaVar3.L(qoaVar2, indexOf);
                        return;
                    }
                    epaVar3.s0(qoaVar2, false);
                    return;
                }
                qoaVar2.c();
                return;
            case 7:
                final ndb ndbVar = (ndb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ndbVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(ndbVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    TextView b = eof.b(ndbVar.getContext(), 16.0f, d7c.d5, false, null);
                    b.setText(uo6.M0(2131749918, null));
                    linearLayout4.addView(b, eff.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    l2c l2cVar = new l2c(ndbVar.getContext(), ndbVar.K0);
                    j2c b2 = l2cVar.b(charSequence);
                    b2.setFilled(true);
                    f8b f8bVar = (f8b) b2.getChildAt(0);
                    f8bVar.setTextSize(1, 12.0f);
                    f8bVar.setGravity(17);
                    linearLayout4.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                    alertDialog$Builder3.a.V = uo6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(eib.b1(uo6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new we() {
                        @Override
                        public final void y(ef efVar2, int i19) {
                            ndb ndbVar2 = ndb.this;
                            ndbVar2.getClass();
                            j31 h = efVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(ndbVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new bo3(ndbVar2, h, efVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    ndbVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 8:
                ndb ndbVar2 = (ndb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                e85[] e85VarArr = (e85[]) this.d;
                Long l = (Long) this.e;
                pxa pxaVar = (pxa) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    cq7.w1(ndbVar2.a).p4(tL_users_userFull.users, false);
                    cq7.w1(ndbVar2.a).i4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        y50.w(uo6.a0(null, null, 2131743191, im3.s(l.longValue())), new b61(e85VarArr[0].c, ndbVar2.K0), 2131624012, 36);
                        return;
                    } else {
                        pxaVar.run();
                        return;
                    }
                }
                u51 Z = ndbVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 9:
                zfb zfbVar = (zfb) this.b;
                List list = (List) this.c;
                cj2 cj2Var = (cj2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                bl0 bl0Var = (bl0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    cn.g3(new seb(cj2Var, (byte) 0));
                    return;
                }
                c59 c59Var = (c59) list.get(0);
                if (c59Var.a() == null) {
                    cn.g3(new seb(cj2Var, (byte) 1));
                    return;
                }
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(zfbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new kq0(c59Var, bl0Var, (vwc) cj2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                return;
            case 10:
                ((boolean[]) this.c)[0] = true;
                ((zfb) this.b).Y((qh7) this.d, (TLRPC.InputInvoice) this.e, (TLRPC.TL_payments_paymentFormStars) this.f, new ea2((cxc) this.h, (byte) 5));
                return;
            case 11:
                zfb zfbVar2 = (zfb) this.b;
                Runnable runnable = (Runnable) this.c;
                qh7 qh7Var4 = (qh7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                cxc cxcVar = (cxc) this.h;
                if (!zfbVar2.e) {
                    zfb.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                zfbVar2.X(qh7Var4, inputInvoice, tL_payments_paymentFormStars, runnable, cxcVar);
                return;
            case 12:
                zfb zfbVar3 = (zfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                qh7 qh7Var5 = (qh7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                xq1 xq1Var = (xq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    zfbVar3.X(qh7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, xq1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    zfb.c(str);
                }
                xq1Var.run();
                return;
            case 13:
                pfb pfbVar = (pfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                qfb qfbVar = (qfb) this.e;
                cxc cxcVar2 = (cxc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = pfbVar.b;
                int i19 = pfbVar.a;
                HashMap hashMap4 = pfbVar.h;
                ArrayList arrayList9 = pfbVar.e;
                pfbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList9.remove(tL_starGiftCollection);
                    arrayList9.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i20 = tL_starGiftCollection2.collection_id;
                    qfbVar.d = i20;
                    hashMap4.put(Integer.valueOf(i20), qfbVar);
                    pfbVar.j();
                    v28.f(i19).k(238, Long.valueOf(j4), pfbVar);
                    cxcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                    b61.b0(T).g0(tL_error5, false);
                }
                arrayList9.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                pfbVar.j();
                v28.f(i19).k(238, Long.valueOf(j4), pfbVar);
                return;
            case 14:
                jnb jnbVar = (jnb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    jnbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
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
                nob nobVar = (nob) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) nobVar.e);
                sb.append("{");
                sb.append(nobVar.d);
                sb.append("} preloadCache {");
                sb.append(uob.k0(arrayList10));
                hd9.r("}", sb);
                ArrayList arrayList11 = nobVar.g;
                arrayList11.clear();
                arrayList11.addAll((ArrayList) this.d);
                nobVar.t = false;
                int i21 = nobVar.c;
                cq7.w1(i21).p4((ArrayList) this.e, true);
                cq7.w1(i21).i4((ArrayList) this.f, true);
                if (nobVar.v) {
                    nobVar.v = false;
                    nobVar.y = null;
                    nobVar.j();
                    return;
                }
                nobVar.m.addAll(hashSet);
                nobVar.k.clear();
                for (int i22 = 0; i22 < arrayList10.size(); i22++) {
                    nobVar.t((qh7) arrayList10.get(i22), true);
                }
                nobVar.d(false);
                mob mobVar = nobVar.y;
                if (mobVar != null) {
                    mobVar.a(0);
                    nobVar.y = null;
                }
                v28.f(i21).k(336, nobVar);
                return;
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (ah5) this.d, (String) this.e, (ah5) this.f, (vwc) this.h);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (vwc) this.h);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.c;
                cq7 cq7Var = (cq7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                ijd ijdVar = (ijd) this.f;
                r82 r82Var = (r82) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    cq7Var.p4(tL_contacts_resolvedPeer.users, false);
                    cq7Var.i4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User b22 = cq7Var.b2(Long.valueOf(im3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = b22;
                    if (b22 != null) {
                        ijdVar.run();
                        return;
                    }
                }
                r82Var.a(null);
                return;
        }
    }

    public naa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
