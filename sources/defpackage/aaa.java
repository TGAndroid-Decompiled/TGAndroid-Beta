package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class aaa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public aaa(noa noaVar, String str, String str2, String str3, ArrayList arrayList, wlb wlbVar) {
        this.a = (byte) 3;
        this.b = noaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = wlbVar;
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
        e S;
        String str2;
        long j = 0;
        int i8 = 5;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                caa caaVar = (caa) this.b;
                ArrayList arrayList = (ArrayList) this.f;
                cu6 cu6Var = (cu6) this.h;
                ArrayList arrayList2 = caaVar.c;
                ArrayList arrayList3 = caaVar.i;
                int i9 = caaVar.a;
                ep7.s1(i9).k4((ArrayList) this.c, true);
                ep7.s1(i9).d4((ArrayList) this.d, true);
                rm.g(i9).d((ArrayList) this.e);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    caaVar.i(((Long) arrayList.get(i10)).longValue());
                }
                for (int i11 = 0; i11 < cu6Var.m(); i11++) {
                    long j2 = cu6Var.j(i11);
                    ug7 ug7Var = new ug7(caaVar.a, (TLRPC.Message) cu6Var.n(i11), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        baa baaVar = (baa) arrayList3.get(i12);
                        if (baaVar.a == j2) {
                            baaVar.c = ug7Var.f1();
                            baaVar.d = ug7Var;
                        }
                    }
                    for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                        baa baaVar2 = (baa) arrayList2.get(i13);
                        if (baaVar2.a == j2) {
                            baaVar2.c = ug7Var.f1();
                            baaVar2.d = ug7Var;
                        }
                    }
                }
                caaVar.k();
                return;
            case 1:
                lea leaVar = (lea) this.b;
                ee eeVar = (ee) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                leaVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        eeVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        pj4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                leaVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = gl3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = leaVar.getConnectionsManager().getCurrentTime();
                leaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                leaVar.getMessagesController().y.add(tL_dialog);
                leaVar.getMessagesController().i5(null);
                sr7 messagesStorage = leaVar.getMessagesStorage();
                messagesStorage.a.b(new j37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 12));
                leaVar.getNotificationCenter().k(3, new Object[0]);
                leaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new w0a(leaVar, (byte) 18));
                return;
            case 2:
                final wia wiaVar = (wia) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (wiaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wiaVar.d2);
                                if (dg2.V(wiaVar.R1)) {
                                    i7 = 2131751281;
                                } else {
                                    i7 = 2131751274;
                                }
                                alertDialog$Builder.a.V = on6.M0(i7, null);
                                alertDialog$Builder.a.X = cm.V2(on6.a0(null, null, 2131751251, wiaVar.R1.title, muc.k(user2, true)));
                                alertDialog$Builder.j(on6.M0(2131751255, null), new g8a(wiaVar, user2, (byte) 5));
                                alertDialog$Builder.g(on6.M0(2131752564, null), new wd() {
                                    @Override
                                    public final void p(ee eeVar2, int i14) {
                                        byte b = r2;
                                        wia wiaVar2 = wiaVar;
                                        switch (b) {
                                            case 0:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    wiaVar2.dismiss();
                                                    S2.presentFragment(new mqc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                wiaVar2.b2.setLoading(false);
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
                                ConnectionsManager.getInstance(wiaVar.a).sendRequest(new TL_account.getPassword(), new nh8(wiaVar, twoStepVerificationActivity, user2, (byte) 11), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (wiaVar.d2 != null && !ztc.h(k5.a(wiaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new ig6(5, wiaVar.a, null, wiaVar.d2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    wiaVar.dismiss();
                                    S3.presentFragment(new ufc(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.B0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    ek.e0(tL_error, S4, dg2.V(wiaVar.R1), dg2.Y(wiaVar.R1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wiaVar.d2);
                            alertDialog$Builder2.a.V = on6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(wiaVar.d2);
                            linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(wiaVar.d2);
                            int i14 = j6c.d5;
                            m7c.X(textView, i14, null);
                            textView.setTextSize(1, 16.0f);
                            if (on6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (dg2.V(wiaVar.R1)) {
                                le9.r(null, null, 2131751242, new Object[]{muc.k(user2, true)}, textView);
                            } else {
                                le9.r(null, null, 2131751260, new Object[]{muc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, zdf.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(wiaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(wiaVar.d2);
                            imageView.setImageResource(2131231632);
                            if (on6.a0) {
                                i3 = cm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = cm.M(9.0f);
                            if (on6.a0) {
                                M = 0;
                            } else {
                                M = cm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            m7c.s(imageView, i14, null, mode);
                            TextView textView2 = new TextView(wiaVar.d2);
                            m7c.X(textView2, i14, null);
                            textView2.setTextSize(1, 16.0f);
                            if (on6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(cm.V2(on6.M0(2131751259, null)));
                            if (on6.a0) {
                                linearLayout2.addView(textView2, zdf.o(-1, -2));
                                linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, zdf.o(-2, -2));
                                linearLayout2.addView(textView2, zdf.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(wiaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(wiaVar.d2);
                            imageView2.setImageResource(2131231632);
                            if (on6.a0) {
                                i5 = cm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = cm.M(9.0f);
                            if (on6.a0) {
                                M2 = 0;
                            } else {
                                M2 = cm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            m7c.s(imageView2, i14, null, mode);
                            TextView textView3 = new TextView(wiaVar.d2);
                            m7c.X(textView3, i14, null);
                            textView3.setTextSize(1, 16.0f);
                            if (on6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(cm.V2(on6.M0(2131751258, null)));
                            if (on6.a0) {
                                linearLayout3.addView(textView3, zdf.o(-1, -2));
                                linearLayout3.addView(imageView2, zdf.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, zdf.o(-2, -2));
                                linearLayout3.addView(textView3, zdf.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(on6.M0(2131751250, null), new wd() {
                                    @Override
                                    public final void p(ee eeVar2, int i142) {
                                        byte b = r2;
                                        wia wiaVar2 = wiaVar;
                                        switch (b) {
                                            case 0:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    wiaVar2.dismiss();
                                                    S22.presentFragment(new mqc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(on6.M0(2131752564, null), new wd() {
                                    @Override
                                    public final void p(ee eeVar2, int i142) {
                                        byte b = r2;
                                        wia wiaVar2 = wiaVar;
                                        switch (b) {
                                            case 0:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    wiaVar2.dismiss();
                                                    S22.presentFragment(new mqc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(wiaVar.d2);
                                m7c.X(textView4, i14, null);
                                textView4.setTextSize(1, 16.0f);
                                if (!on6.a0) {
                                    i8 = 3;
                                }
                                le9.q(textView4, i8 | 48, null, 2131751257);
                                linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(on6.M0(2131747437, null), new wd() {
                                    @Override
                                    public final void p(ee eeVar2, int i142) {
                                        byte b = r2;
                                        wia wiaVar2 = wiaVar;
                                        switch (b) {
                                            case 0:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    wiaVar2.dismiss();
                                                    S22.presentFragment(new mqc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                wiaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                wiaVar2.b2.setLoading(false);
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
                    ce ceVar = wiaVar.T1;
                    if (ceVar != null) {
                        ceVar.run();
                    }
                    wiaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 3:
                noa noaVar = (noa) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                wlb wlbVar = (wlb) this.h;
                ioa ioaVar = new ioa(noaVar);
                ioaVar.f = (String) this.d;
                ioaVar.e = str3;
                ioaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList4.size();
                for (int i15 = 0; i15 < size; i15++) {
                    goa goaVar = (goa) arrayList4.get(i15);
                    File file = new File(goaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            ioaVar.h += length;
                            ioaVar.d.add(goaVar);
                            ioaVar.a.put(goaVar.a, goaVar);
                            hashMap.put(goaVar.a, ioaVar);
                        }
                    }
                    if (i15 == 0) {
                        cm.f3(new cla(wlbVar, (byte) 2));
                        return;
                    }
                }
                cm.f3(new uf8(noaVar, ioaVar, hashMap, str3, wlbVar, (byte) 22));
                return;
            case 4:
                noa noaVar2 = (noa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                ug7 ug7Var2 = (ug7) this.d;
                File file2 = (File) this.e;
                zna znaVar = (zna) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = ug7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ug7Var2.k);
                    noaVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, ug7Var2.r1 ? 1 : 0, 0L);
                    noaVar2.getNotificationCenter().k(51, ug7Var2.k);
                    znaVar.g = (TLRPC.PhotoSize) y40.g(1, tL_photo.sizes);
                    znaVar.h = tL_photo;
                    znaVar.l = null;
                    if (znaVar.e == 4) {
                        znaVar.p = true;
                        noaVar2.L(znaVar, znaVar.x.indexOf(ug7Var2));
                        return;
                    }
                    noaVar2.L(znaVar, -1);
                    return;
                }
                if (g31.a) {
                    StringBuilder p = wz8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    pj4.d(p.toString());
                }
                znaVar.c();
                return;
            case 5:
                noa noaVar3 = (noa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                zna znaVar2 = (zna) this.e;
                String str5 = (String) this.f;
                ug7 ug7Var3 = (ug7) this.h;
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
                    znaVar2.j = null;
                    znaVar2.i = null;
                    HashMap hashMap2 = znaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = znaVar2.x.indexOf(ug7Var3);
                    ArrayList arrayList6 = znaVar2.A;
                    if (arrayList6 != null && indexOf >= 0 && indexOf < arrayList6.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) znaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = znaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) znaVar2.E.get(str5 + "_t");
                        }
                    }
                    znaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        znaVar2.p = true;
                        noaVar3.L(znaVar2, indexOf);
                        return;
                    }
                    noaVar3.s0(znaVar2, false);
                    return;
                }
                znaVar2.c();
                return;
            case 6:
                pcb pcbVar = (pcb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                y65[] y65VarArr = (y65[]) this.d;
                Long l = (Long) this.e;
                eza ezaVar = (eza) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    ep7.s1(pcbVar.a).k4(tL_users_userFull.users, false);
                    ep7.s1(pcbVar.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        y40.w(on6.a0(null, null, 2131743264, gl3.s(l.longValue())), new d51(y65VarArr[0].c, pcbVar.K0), 2131624012, 36);
                        return;
                    } else {
                        ezaVar.run();
                        return;
                    }
                }
                w41 Z = pcbVar.j().Z(tL_error2);
                Z.u = true;
                Z.j();
                return;
            case 7:
                final pcb pcbVar2 = (pcb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                pcbVar2.getClass();
                if (tLObject4 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject4;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList7 = paymentForm.invoice.prices;
                    int size2 = arrayList7.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList7.get(i16);
                        i16++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(pcbVar2.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
                    TextView b = ymf.b(pcbVar2.getContext(), 16.0f, j6c.d5, false, null);
                    b.setText(on6.M0(2131749965, null));
                    linearLayout4.addView(b, zdf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    q1c q1cVar = new q1c(pcbVar2.getContext(), pcbVar2.K0);
                    o1c b2 = q1cVar.b(charSequence);
                    b2.setFilled(true);
                    h7b h7bVar = (h7b) b2.getChildAt(0);
                    h7bVar.setTextSize(1, 12.0f);
                    h7bVar.setGravity(17);
                    linearLayout4.addView(q1cVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, pcbVar2.K0, pcbVar2.getContext());
                    alertDialog$Builder3.a.V = on6.M0(2131749964, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(fhb.b1(on6.a0(null, null, 2131749966, Integer.valueOf((int) j))), new wd() {
                        @Override
                        public final void p(ee eeVar2, int i17) {
                            pcb pcbVar3 = pcb.this;
                            pcbVar3.getClass();
                            k21 h = eeVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(pcbVar3.a).sendRequest(tL_payments_sendStarsForm, new ym3(pcbVar3, h, eeVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error3 != null) {
                    pcbVar2.j().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 8:
                afb afbVar = (afb) this.b;
                List list = (List) this.c;
                ai2 ai2Var = (ai2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                bk0 bk0Var = (bk0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    cm.f3(new udb(ai2Var, (byte) 0));
                    return;
                }
                n49 n49Var = (n49) list.get(0);
                if (n49Var.a() == null) {
                    cm.f3(new udb(ai2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(afbVar.a).sendRequest(tL_payments_canPurchaseStore, new lp0(n49Var, bk0Var, (rvc) ai2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 9:
                ((boolean[]) this.c)[0] = true;
                ((afb) this.b).Y((ug7) this.d, (TLRPC.InputInvoice) this.e, (TLRPC.TL_payments_paymentFormStars) this.f, new j92((yvc) this.h, (byte) 5));
                return;
            case 10:
                afb afbVar2 = (afb) this.b;
                Runnable runnable = (Runnable) this.c;
                ug7 ug7Var4 = (ug7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                yvc yvcVar = (yvc) this.h;
                if (!afbVar2.e) {
                    afb.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                afbVar2.X(ug7Var4, inputInvoice, tL_payments_paymentFormStars, runnable, yvcVar);
                return;
            case 11:
                afb afbVar3 = (afb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ug7 ug7Var5 = (ug7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                fq1 fq1Var = (fq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    afbVar3.X(ug7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, fq1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    afb.c(str);
                }
                fq1Var.run();
                return;
            case 12:
                qeb qebVar = (qeb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                reb rebVar = (reb) this.e;
                yvc yvcVar2 = (yvc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = qebVar.b;
                int i17 = qebVar.a;
                HashMap hashMap4 = qebVar.h;
                ArrayList arrayList8 = qebVar.e;
                qebVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList8.remove(tL_starGiftCollection);
                    arrayList8.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i18 = tL_starGiftCollection2.collection_id;
                    rebVar.d = i18;
                    hashMap4.put(Integer.valueOf(i18), rebVar);
                    qebVar.j();
                    v18.f(i17).k(235, Long.valueOf(j4), qebVar);
                    yvcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    d51.b0(S).g0(tL_error5, false);
                }
                arrayList8.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                qebVar.j();
                v18.f(i17).k(235, Long.valueOf(j4), qebVar);
                return;
            case 13:
                lmb lmbVar = (lmb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    lmbVar.y0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), cm.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 14:
                onb onbVar = (onb) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) onbVar.e);
                sb.append("{");
                sb.append(onbVar.d);
                sb.append("} preloadCache {");
                sb.append(vnb.k0(arrayList9));
                le9.s("}", sb);
                ArrayList arrayList10 = onbVar.g;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.d);
                onbVar.t = false;
                int i19 = onbVar.c;
                ep7.s1(i19).k4((ArrayList) this.e, true);
                ep7.s1(i19).d4((ArrayList) this.f, true);
                if (onbVar.v) {
                    onbVar.v = false;
                    onbVar.y = null;
                    onbVar.j();
                    return;
                }
                onbVar.m.addAll(hashSet);
                onbVar.k.clear();
                for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                    onbVar.t((ug7) arrayList9.get(i20), true);
                }
                onbVar.d(false);
                nnb nnbVar = onbVar.y;
                if (nnbVar != null) {
                    nnbVar.a(0);
                    onbVar.y = null;
                }
                v18.f(i19).k(332, onbVar);
                return;
            case 15:
                TLObject tLObject8 = (TLObject) this.b;
                Context context = (Context) this.c;
                String str6 = (String) this.d;
                f6c f6cVar = (f6c) this.e;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.h;
                if (tLObject8 instanceof TL_fragment.TL_collectibleInfo) {
                    jz0 b3 = cz4.b(context, str6, (TL_fragment.TL_collectibleInfo) tLObject8, f6cVar);
                    if (spannableStringBuilder != null) {
                        new d51(b3.c, f6cVar).Q(2131623990, 36, spannableStringBuilder).j();
                        return;
                    }
                    return;
                }
                d51.e0(tL_error6);
                return;
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (vf5) this.d, (String) this.e, (vf5) this.f, (rvc) this.h);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (rvc) this.h);
                return;
            default:
                TLObject tLObject9 = (TLObject) this.c;
                ep7 ep7Var = (ep7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                did didVar = (did) this.f;
                w72 w72Var = (w72) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    ep7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ep7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ep7Var.X1(Long.valueOf(gl3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        didVar.run();
                        return;
                    }
                }
                w72Var.a(null);
                return;
        }
    }

    public aaa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
