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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class i3a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public i3a(oha ohaVar, String str, String str2, String str3, ArrayList arrayList, ydb ydbVar) {
        this.a = (byte) 4;
        this.b = ohaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = ydbVar;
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
        t0c t0cVar;
        String str;
        e T;
        String str2;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        int i10 = 0;
        switch (this.a) {
            case 0:
                n3a n3aVar = (n3a) this.b;
                j3a j3aVar = (j3a) this.h;
                n3aVar.k = false;
                n3aVar.l = true;
                int i11 = n3aVar.a;
                mk7.w1(i11).o4((ArrayList) this.c, true);
                mk7.w1(i11).h4((ArrayList) this.d, true);
                cn.g(i11).d((ArrayList) this.e);
                ArrayList arrayList = n3aVar.c;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.f);
                n3aVar.l();
                if (!n3aVar.m) {
                    j3aVar.run();
                    return;
                }
                return;
            case 1:
                n3a n3aVar2 = (n3a) this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                sp6 sp6Var = (sp6) this.h;
                ArrayList arrayList3 = n3aVar2.c;
                ArrayList arrayList4 = n3aVar2.i;
                int i12 = n3aVar2.a;
                mk7.w1(i12).o4((ArrayList) this.c, true);
                mk7.w1(i12).h4((ArrayList) this.d, true);
                cn.g(i12).d((ArrayList) this.e);
                for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                    n3aVar2.i(((Long) arrayList2.get(i13)).longValue());
                }
                for (int i14 = 0; i14 < sp6Var.m(); i14++) {
                    long j2 = sp6Var.j(i14);
                    dc7 dc7Var = new dc7(n3aVar2.a, (TLRPC.Message) sp6Var.n(i14), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        m3a m3aVar = (m3a) arrayList4.get(i15);
                        if (m3aVar.a == j2) {
                            m3aVar.c = dc7Var.j1();
                            m3aVar.d = dc7Var;
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        m3a m3aVar2 = (m3a) arrayList3.get(i16);
                        if (m3aVar2.a == j2) {
                            m3aVar2.c = dc7Var.j1();
                            m3aVar2.d = dc7Var;
                        }
                    }
                }
                n3aVar2.k();
                return;
            case 2:
                t7a t7aVar = (t7a) this.b;
                ze zeVar = (ze) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                k2d k2dVar = (k2d) this.h;
                t7aVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        ug4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t7aVar.getMessagesController().k4(encryptedChat, false);
                ?? tLObject2 = new TLObject();
                tLObject2.id = gj3.E(encryptedChat.id);
                tLObject2.unread_count = 0;
                tLObject2.top_message = 0;
                tLObject2.last_message_date = t7aVar.getConnectionsManager().getCurrentTime();
                t7aVar.getMessagesController().W.k(tLObject2.id, tLObject2);
                t7aVar.getMessagesController().y.add(tLObject2);
                t7aVar.getMessagesController().m5(null);
                cn7 messagesStorage = t7aVar.getMessagesStorage();
                messagesStorage.a.b(new f57(messagesStorage, encryptedChat, k2dVar, tLObject2, (byte) 11));
                t7aVar.getNotificationCenter().k(3, new Object[0]);
                t7aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new um9(t7aVar, (byte) 27));
                return;
            case 3:
                final yba ybaVar = (yba) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                p5c p5cVar = (p5c) this.d;
                k2d k2dVar2 = (k2d) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                htd htdVar = (htd) this.h;
                if (tL_error != null) {
                    if (ybaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (p5cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybaVar.d2);
                                if (qe2.V(ybaVar.R1)) {
                                    i9 = 2131751245;
                                } else {
                                    i9 = 2131751238;
                                }
                                alertDialog$Builder.a.V = fj6.M0(i9, null);
                                alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131751215, ybaVar.R1.title, faf.k(k2dVar2, true)));
                                alertDialog$Builder.j(fj6.M0(2131751219, null), new hv9(ybaVar, k2dVar2, (byte) 8));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), new re() {
                                    @Override
                                    public final void u(ze zeVar2, int i17) {
                                        byte b = r2;
                                        yba ybaVar2 = ybaVar;
                                        switch (b) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    ybaVar2.dismiss();
                                                    T2.presentFragment(new i6f(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                ybaVar2.b2.setLoading(false);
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
                                ConnectionsManager.getInstance(ybaVar.a).sendRequest(new TLMethod<>(), new pc8(ybaVar, twoStepVerificationActivity, k2dVar2, (byte) 10), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (ybaVar.d2 != null && !t9f.h(j5.a(ybaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new kb6(5, ybaVar.a, null, ybaVar.d2, T2);
                                        return;
                                    }
                                    return;
                                }
                                e T3 = LaunchActivity.T();
                                if (T3 != null) {
                                    ybaVar.dismiss();
                                    T3.presentFragment(new eve(1));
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
                                    qk.e0(tL_error, T4, qe2.V(ybaVar.R1), qe2.Y(ybaVar.R1), htdVar);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybaVar.d2);
                            alertDialog$Builder2.a.V = fj6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(ybaVar.d2);
                            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ybaVar.d2);
                            int i17 = yle.d5;
                            ane.X(textView, i17, null);
                            textView.setTextSize(1, 16.0f);
                            if (fj6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (qe2.V(ybaVar.R1)) {
                                y69.q(null, null, 2131751206, new Object[]{faf.k(k2dVar2, true)}, textView);
                            } else {
                                y69.q(null, null, 2131751224, new Object[]{faf.k(k2dVar2, true)}, textView);
                            }
                            linearLayout.addView(textView, euh.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ybaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ybaVar.d2);
                            imageView.setImageResource(2131231633);
                            if (fj6.a0) {
                                i3 = nm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = nm.M(9.0f);
                            if (fj6.a0) {
                                M = 0;
                            } else {
                                M = nm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            ane.s(imageView, i17, null, mode);
                            TextView textView2 = new TextView(ybaVar.d2);
                            ane.X(textView2, i17, null);
                            textView2.setTextSize(1, 16.0f);
                            if (fj6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(nm.X2(fj6.M0(2131751223, null)));
                            if (fj6.a0) {
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                                linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, euh.o(-2, -2));
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ybaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ybaVar.d2);
                            imageView2.setImageResource(2131231633);
                            if (fj6.a0) {
                                i5 = nm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = nm.M(9.0f);
                            if (fj6.a0) {
                                M2 = 0;
                            } else {
                                M2 = nm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            ane.s(imageView2, i17, null, mode);
                            TextView textView3 = new TextView(ybaVar.d2);
                            ane.X(textView3, i17, null);
                            textView3.setTextSize(1, 16.0f);
                            if (fj6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(nm.X2(fj6.M0(2131751222, null)));
                            if (fj6.a0) {
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, euh.o(-2, -2));
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(fj6.M0(2131751214, null), new re() {
                                    @Override
                                    public final void u(ze zeVar2, int i172) {
                                        byte b = r2;
                                        yba ybaVar2 = ybaVar;
                                        switch (b) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), new re() {
                                    @Override
                                    public final void u(ze zeVar2, int i172) {
                                        byte b = r2;
                                        yba ybaVar2 = ybaVar;
                                        switch (b) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(ybaVar.d2);
                                ane.X(textView4, i17, null);
                                textView4.setTextSize(1, 16.0f);
                                if (fj6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                y69.p(textView4, i8 | 48, null, 2131751221);
                                linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(fj6.M0(2131747363, null), new re() {
                                    @Override
                                    public final void u(ze zeVar2, int i172) {
                                        byte b = r2;
                                        yba ybaVar2 = ybaVar;
                                        switch (b) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                ybaVar2.b2.setLoading(false);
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
                } else if (p5cVar != null) {
                    xe xeVar = ybaVar.T1;
                    if (xeVar != null) {
                        xeVar.run();
                    }
                    ybaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 4:
                oha ohaVar = (oha) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList5 = (ArrayList) this.c;
                ydb ydbVar = (ydb) this.h;
                jha jhaVar = new jha(ohaVar);
                jhaVar.f = (String) this.d;
                jhaVar.e = str3;
                jhaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList5.size();
                while (i10 < size) {
                    hha hhaVar = (hha) arrayList5.get(i10);
                    File file = new File(hhaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            jhaVar.h += length;
                            jhaVar.d.add(hhaVar);
                            jhaVar.a.put(hhaVar.a, hhaVar);
                            hashMap.put(hhaVar.a, jhaVar);
                            i10++;
                            j = 0;
                        }
                    }
                    if (i10 == 0) {
                        nm.h3(new l8a(ydbVar, (byte) 11));
                        return;
                    } else {
                        i10++;
                        j = 0;
                    }
                }
                nm.h3(new rm7(ohaVar, jhaVar, hashMap, str3, ydbVar, (byte) 24));
                return;
            case 5:
                oha ohaVar2 = (oha) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                File file2 = (File) this.e;
                aha ahaVar = (aha) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = dc7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(dc7Var2.k);
                    ohaVar2.getMessagesStorage().p1(arrayList6, false, true, false, 0, false, dc7Var2.r1 ? 1 : 0, 0L);
                    ohaVar2.getNotificationCenter().k(51, dc7Var2.k);
                    ahaVar.g = (TLRPC.PhotoSize) h50.g(1, tL_photo.sizes);
                    ahaVar.h = tL_photo;
                    ahaVar.l = null;
                    if (ahaVar.e == 4) {
                        ahaVar.p = true;
                        ohaVar2.L(ahaVar, ahaVar.x.indexOf(dc7Var2));
                        return;
                    }
                    ohaVar2.L(ahaVar, -1);
                    return;
                }
                if (z21.a) {
                    StringBuilder p = nu8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    ug4.d(p.toString());
                }
                ahaVar.c();
                return;
            case 6:
                oha ohaVar3 = (oha) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                aha ahaVar2 = (aha) this.e;
                String str5 = (String) this.f;
                dc7 dc7Var3 = (dc7) this.h;
                if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                    w8c w8cVar = new w8c((byte) 0);
                    w8cVar.id = photo.id;
                    w8cVar.access_hash = photo.access_hash;
                    w8cVar.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = w8cVar;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = w8cVar;
                    }
                    ahaVar2.j = null;
                    ahaVar2.i = null;
                    HashMap hashMap2 = ahaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = ahaVar2.x.indexOf(dc7Var3);
                    ArrayList arrayList7 = ahaVar2.A;
                    if (arrayList7 != null && indexOf >= 0 && indexOf < arrayList7.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) ahaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = w8cVar;
                        }
                    }
                    HashMap hashMap3 = ahaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) ahaVar2.E.get(str5 + "_t");
                        }
                    }
                    ahaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        ahaVar2.p = true;
                        ohaVar3.L(ahaVar2, indexOf);
                        return;
                    }
                    ohaVar3.s0(ahaVar2, false);
                    return;
                }
                ahaVar2.c();
                return;
            case 7:
                final v4b v4bVar = (v4b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final l7c l7cVar = (l7c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                v4bVar.getClass();
                if (tLObject4 instanceof shd) {
                    final shd shdVar = (shd) tLObject4;
                    ArrayList<ddc> arrayList8 = shdVar.invoice.prices;
                    int size2 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size2) {
                        ddc ddcVar = arrayList8.get(i18);
                        i18++;
                        j += ddcVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(v4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                    TextView b = s3i.b(v4bVar.getContext(), 16.0f, yle.d5, false, null);
                    b.setText(fj6.M0(2131749918, null));
                    linearLayout4.addView(b, euh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    jhe jheVar = new jhe(v4bVar.getContext(), v4bVar.K0);
                    hhe b2 = jheVar.b(charSequence);
                    b2.setFilled(true);
                    qza qzaVar = (qza) b2.getChildAt(0);
                    qzaVar.setTextSize(1, 12.0f);
                    qzaVar.setGravity(17);
                    linearLayout4.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                    alertDialog$Builder3.a.V = fj6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(l9b.b1(fj6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new re() {
                        @Override
                        public final void u(ze zeVar2, int i19) {
                            v4b v4bVar2 = v4b.this;
                            v4bVar2.getClass();
                            e21 h = zeVar2.h(-1, true, true);
                            h.d();
                            ?? tLMethod = new TLMethod();
                            tLMethod.form_id = shdVar.form_id;
                            tLMethod.invoice = l7cVar;
                            ConnectionsManager.getInstance(v4bVar2.a).sendRequest(tLMethod, new zk3(v4bVar2, h, zeVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    v4bVar.i().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 8:
                v4b v4bVar2 = (v4b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                a45[] a45VarArr = (a45[]) this.d;
                Long l = (Long) this.e;
                uka ukaVar = (uka) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof pld) {
                    pld pldVar = (pld) tLObject5;
                    mk7.w1(v4bVar2.a).o4(pldVar.users, false);
                    mk7.w1(v4bVar2.a).h4(pldVar.chats, false);
                    l2d l2dVar = pldVar.full_user;
                    if (l2dVar != null && (t0cVar = l2dVar.disallowed_stargifts) != null && t0cVar.disallow_unique_stargifts) {
                        h50.w(fj6.a0(null, null, 2131743157, gj3.s(l.longValue())), new v41(a45VarArr[0].c, v4bVar2.K0), 2131624012, 36);
                        return;
                    } else {
                        ukaVar.run();
                        return;
                    }
                }
                o41 Z = v4bVar2.i().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 9:
                h7b h7bVar = (h7b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                dc7 dc7Var4 = (dc7) this.d;
                e7c e7cVar = (e7c) this.e;
                jp1 jp1Var = (jp1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject6 instanceof vhd) {
                    h7bVar.X(dc7Var4, e7cVar, (vhd) tLObject6, jp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    h7b.c(str);
                }
                jp1Var.run();
                return;
            case 10:
                h7b h7bVar2 = (h7b) this.b;
                List list = (List) this.c;
                kg2 kg2Var = (kg2) this.d;
                kbc kbcVar = (kbc) this.e;
                fk0 fk0Var = (fk0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    nm.h3(new x5b(kg2Var, (byte) 0));
                    return;
                }
                zy8 zy8Var = (zy8) list.get(0);
                if (zy8Var.a() == null) {
                    nm.h3(new x5b(kg2Var, (byte) 1));
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = kbcVar;
                ConnectionsManager.getInstance(h7bVar2.a).sendRequest(tLMethod, new ip0(zy8Var, fk0Var, (nbf) kg2Var, activity, (dbc) kbcVar, list, (byte) 5));
                return;
            case 11:
                ((boolean[]) this.c)[0] = true;
                ((h7b) this.b).Y((dc7) this.d, (c7c) this.e, (vhd) this.f, new a82((ubf) this.h, (byte) 5));
                return;
            case 12:
                h7b h7bVar3 = (h7b) this.b;
                Runnable runnable = (Runnable) this.c;
                dc7 dc7Var5 = (dc7) this.d;
                c7c c7cVar = (c7c) this.e;
                vhd vhdVar = (vhd) this.f;
                ubf ubfVar = (ubf) this.h;
                if (!h7bVar3.e) {
                    h7b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                h7bVar3.X(dc7Var5, c7cVar, vhdVar, runnable, ubfVar);
                return;
            case 13:
                x6b x6bVar = (x6b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                atc atcVar = (atc) this.d;
                y6b y6bVar = (y6b) this.e;
                ubf ubfVar2 = (ubf) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = x6bVar.b;
                int i19 = x6bVar.a;
                HashMap hashMap4 = x6bVar.h;
                ArrayList arrayList9 = x6bVar.e;
                x6bVar.k = false;
                if (tLObject7 instanceof atc) {
                    atc atcVar2 = (atc) tLObject7;
                    arrayList9.remove(atcVar);
                    arrayList9.add(atcVar2);
                    hashMap4.remove(-1);
                    int i20 = atcVar2.collection_id;
                    y6bVar.d = i20;
                    hashMap4.put(Integer.valueOf(i20), y6bVar);
                    x6bVar.j();
                    ex7.f(i19).k(238, Long.valueOf(j4), x6bVar);
                    ubfVar2.a(atcVar2);
                    return;
                }
                if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                    v41.b0(T).g0(tL_error5, false);
                }
                arrayList9.remove(atcVar);
                hashMap4.remove(-1);
                x6bVar.j();
                ex7.f(i19).k(238, Long.valueOf(j4), x6bVar);
                return;
            case 14:
                meb mebVar = (meb) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject8 instanceof dkd) && (str2 = ((dkd) tLObject8).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    mebVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), nm.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 15:
                pfb pfbVar = (pfb) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) pfbVar.e);
                sb.append("{");
                sb.append(pfbVar.d);
                sb.append("} preloadCache {");
                sb.append(xfb.k0(arrayList10));
                y69.r("}", sb);
                ArrayList arrayList11 = pfbVar.g;
                arrayList11.clear();
                arrayList11.addAll((ArrayList) this.d);
                pfbVar.t = false;
                int i21 = pfbVar.c;
                mk7.w1(i21).o4((ArrayList) this.e, true);
                mk7.w1(i21).h4((ArrayList) this.f, true);
                if (pfbVar.v) {
                    pfbVar.v = false;
                    pfbVar.y = null;
                    pfbVar.j();
                    return;
                }
                pfbVar.m.addAll(hashSet);
                pfbVar.k.clear();
                for (int i22 = 0; i22 < arrayList10.size(); i22++) {
                    pfbVar.t((dc7) arrayList10.get(i22), true);
                }
                pfbVar.d(false);
                ofb ofbVar = pfbVar.y;
                if (ofbVar != null) {
                    ofbVar.a(0);
                    pfbVar.y = null;
                }
                ex7.f(i21).k(336, pfbVar);
                return;
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (tc5) this.d, (String) this.e, (tc5) this.f, (nbf) this.h);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (nbf) this.h);
                return;
            default:
                TLObject tLObject9 = (TLObject) this.c;
                mk7 mk7Var = (mk7) this.d;
                k2d[] k2dVarArr = (k2d[]) this.e;
                fyf fyfVar = (fyf) this.f;
                n62 n62Var = (n62) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject9 instanceof fad) {
                    fad fadVar = (fad) tLObject9;
                    mk7Var.o4(fadVar.users, false);
                    mk7Var.h4(fadVar.chats, false);
                    k2d b22 = mk7Var.b2(Long.valueOf(gj3.n(fadVar.peer)));
                    k2dVarArr[0] = b22;
                    if (b22 != null) {
                        fyfVar.run();
                        return;
                    }
                }
                n62Var.a(null);
                return;
        }
    }

    public i3a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
