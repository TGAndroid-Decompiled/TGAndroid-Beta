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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class kx9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public kx9(hba hbaVar, String str, String str2, String str3, ArrayList arrayList, y6b y6bVar) {
        this.a = (byte) 4;
        this.b = hbaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = y6bVar;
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
        ivb ivbVar;
        String str;
        e T;
        String str2;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        int i10 = 0;
        switch (this.a) {
            case 0:
                px9 px9Var = (px9) this.b;
                lx9 lx9Var = (lx9) this.h;
                px9Var.k = false;
                px9Var.l = true;
                int i11 = px9Var.a;
                gg7.w1(i11).o4((ArrayList) this.c, true);
                gg7.w1(i11).h4((ArrayList) this.d, true);
                en.g(i11).d((ArrayList) this.e);
                ArrayList arrayList = px9Var.c;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.f);
                px9Var.l();
                if (!px9Var.m) {
                    lx9Var.run();
                    return;
                }
                return;
            case 1:
                px9 px9Var2 = (px9) this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                bm6 bm6Var = (bm6) this.h;
                ArrayList arrayList3 = px9Var2.c;
                ArrayList arrayList4 = px9Var2.i;
                int i12 = px9Var2.a;
                gg7.w1(i12).o4((ArrayList) this.c, true);
                gg7.w1(i12).h4((ArrayList) this.d, true);
                en.g(i12).d((ArrayList) this.e);
                for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                    px9Var2.i(((Long) arrayList2.get(i13)).longValue());
                }
                for (int i14 = 0; i14 < bm6Var.m(); i14++) {
                    long j2 = bm6Var.j(i14);
                    z77 z77Var = new z77(px9Var2.a, (fac) bm6Var.n(i14), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        ox9 ox9Var = (ox9) arrayList4.get(i15);
                        if (ox9Var.a == j2) {
                            ox9Var.c = z77Var.j1();
                            ox9Var.d = z77Var;
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ox9 ox9Var2 = (ox9) arrayList3.get(i16);
                        if (ox9Var2.a == j2) {
                            ox9Var2.c = z77Var.j1();
                            ox9Var2.d = z77Var;
                        }
                    }
                }
                px9Var2.k();
                return;
            case 2:
                t1a t1aVar = (t1a) this.b;
                bf bfVar = (bf) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                s8d s8dVar = (s8d) this.h;
                t1aVar.n = false;
                if (!((Activity) this.c).isFinishing()) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        qe4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t1aVar.getMessagesController().k4(encryptedChat, false);
                ?? tLObject2 = new TLObject();
                tLObject2.id = nth.E(encryptedChat.id);
                tLObject2.unread_count = 0;
                tLObject2.top_message = 0;
                tLObject2.last_message_date = t1aVar.getConnectionsManager().getCurrentTime();
                t1aVar.getMessagesController().W.k(tLObject2.id, tLObject2);
                t1aVar.getMessagesController().y.add(tLObject2);
                t1aVar.getMessagesController().m5(null);
                wi7 messagesStorage = t1aVar.getMessagesStorage();
                messagesStorage.a.b(new h17(messagesStorage, encryptedChat, s8dVar, tLObject2, (byte) 11));
                t1aVar.getNotificationCenter().k(3, new Object[0]);
                t1aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new jj9(t1aVar, (byte) 24));
                return;
            case 3:
                final y5a y5aVar = (y5a) this.b;
                jxb jxbVar = (jxb) this.c;
                t0c t0cVar = (t0c) this.d;
                s8d s8dVar2 = (s8d) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                j2e j2eVar = (j2e) this.h;
                if (jxbVar != null) {
                    if (y5aVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(jxbVar.text)) {
                            if (t0cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y5aVar.d2);
                                if (gd2.V(y5aVar.R1)) {
                                    i9 = 2131751245;
                                } else {
                                    i9 = 2131751238;
                                }
                                alertDialog$Builder.a.V = rf6.M0(i9, null);
                                alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, 2131751215, y5aVar.R1.title, iif.k(s8dVar2, true)));
                                alertDialog$Builder.j(rf6.M0(2131751219, null), new zs9(y5aVar, s8dVar2, (byte) 7));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new te() {
                                    @Override
                                    public final void q(bf bfVar2, int i17) {
                                        byte b = r2;
                                        y5a y5aVar2 = y5aVar;
                                        switch (b) {
                                            case 0:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    y5aVar2.dismiss();
                                                    T2.presentFragment(new nef(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                return;
                            }
                            return;
                        } else if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                                ConnectionsManager.getInstance(y5aVar.a).sendRequest(new TLMethod<>(), new z78(y5aVar, twoStepVerificationActivity, s8dVar2, (byte) 10), 8);
                                return;
                            } else if (jxbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                if (y5aVar.d2 != null && !zhf.h(l5.a(y5aVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new z76(5, y5aVar.a, null, y5aVar.d2, T2);
                                        return;
                                    }
                                    return;
                                }
                                e T3 = LaunchActivity.T();
                                if (T3 != null) {
                                    y5aVar.dismiss();
                                    T3.presentFragment(new a4f(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.A0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    sk.e0(jxbVar, T4, gd2.V(y5aVar.R1), gd2.Y(y5aVar.R1), j2eVar);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.A0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(y5aVar.d2);
                            alertDialog$Builder2.a.V = rf6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(y5aVar.d2);
                            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(y5aVar.d2);
                            int i17 = ave.d5;
                            bwe.X(textView, i17, null);
                            textView.setTextSize(1, 16.0f);
                            if (rf6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (gd2.V(y5aVar.R1)) {
                                dd8.p(null, null, 2131751206, new Object[]{iif.k(s8dVar2, true)}, textView);
                            } else {
                                dd8.p(null, null, 2131751224, new Object[]{iif.k(s8dVar2, true)}, textView);
                            }
                            linearLayout.addView(textView, g2i.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(y5aVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(y5aVar.d2);
                            imageView.setImageResource(2131231633);
                            if (rf6.a0) {
                                i3 = pm.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = pm.M(9.0f);
                            if (rf6.a0) {
                                M = 0;
                            } else {
                                M = pm.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            bwe.s(imageView, i17, null, mode);
                            TextView textView2 = new TextView(y5aVar.d2);
                            bwe.X(textView2, i17, null);
                            textView2.setTextSize(1, 16.0f);
                            if (rf6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(pm.X2(rf6.M0(2131751223, null)));
                            if (rf6.a0) {
                                linearLayout2.addView(textView2, g2i.o(-1, -2));
                                linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, g2i.o(-2, -2));
                                linearLayout2.addView(textView2, g2i.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(y5aVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(y5aVar.d2);
                            imageView2.setImageResource(2131231633);
                            if (rf6.a0) {
                                i5 = pm.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = pm.M(9.0f);
                            if (rf6.a0) {
                                M2 = 0;
                            } else {
                                M2 = pm.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            bwe.s(imageView2, i17, null, mode);
                            TextView textView3 = new TextView(y5aVar.d2);
                            bwe.X(textView3, i17, null);
                            textView3.setTextSize(1, 16.0f);
                            if (rf6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(pm.X2(rf6.M0(2131751222, null)));
                            if (rf6.a0) {
                                linearLayout3.addView(textView3, g2i.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, g2i.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, g2i.o(-2, -2));
                                linearLayout3.addView(textView3, g2i.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(jxbVar.text)) {
                                alertDialog$Builder2.j(rf6.M0(2131751214, null), new te() {
                                    @Override
                                    public final void q(bf bfVar2, int i172) {
                                        byte b = r2;
                                        y5a y5aVar2 = y5aVar;
                                        switch (b) {
                                            case 0:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    y5aVar2.dismiss();
                                                    T22.presentFragment(new nef(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), new te() {
                                    @Override
                                    public final void q(bf bfVar2, int i172) {
                                        byte b = r2;
                                        y5a y5aVar2 = y5aVar;
                                        switch (b) {
                                            case 0:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    y5aVar2.dismiss();
                                                    T22.presentFragment(new nef(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(y5aVar.d2);
                                bwe.X(textView4, i17, null);
                                textView4.setTextSize(1, 16.0f);
                                if (rf6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                dd8.o(textView4, i8 | 48, null, 2131751221);
                                linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(rf6.M0(2131747363, null), new te() {
                                    @Override
                                    public final void q(bf bfVar2, int i172) {
                                        byte b = r2;
                                        y5a y5aVar2 = y5aVar;
                                        switch (b) {
                                            case 0:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    y5aVar2.dismiss();
                                                    T22.presentFragment(new nef(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                y5aVar2.b2.setLoading(false);
                                                return;
                                            default:
                                                y5aVar2.b2.setLoading(false);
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
                } else if (t0cVar != null) {
                    ze zeVar = y5aVar.T1;
                    if (zeVar != null) {
                        zeVar.run();
                    }
                    y5aVar.dismiss();
                    twoStepVerificationActivity.A0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 4:
                hba hbaVar = (hba) this.b;
                String str3 = (String) this.e;
                ArrayList arrayList5 = (ArrayList) this.c;
                y6b y6bVar = (y6b) this.h;
                cba cbaVar = new cba(hbaVar);
                cbaVar.f = (String) this.d;
                cbaVar.e = str3;
                cbaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList5.size();
                while (i10 < size) {
                    bba bbaVar = (bba) arrayList5.get(i10);
                    File file = new File(bbaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            cbaVar.h += length;
                            cbaVar.d.add(bbaVar);
                            cbaVar.a.put(bbaVar.a, bbaVar);
                            hashMap.put(bbaVar.a, cbaVar);
                            i10++;
                            j = 0;
                        }
                    }
                    if (i10 == 0) {
                        pm.h3(new d5a(y6bVar, (byte) 8));
                        return;
                    } else {
                        i10++;
                        j = 0;
                    }
                }
                pm.h3(new li7(hbaVar, cbaVar, hashMap, str3, y6bVar, (byte) 25));
                return;
            case 5:
                hba hbaVar2 = (hba) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                z77 z77Var2 = (z77) this.d;
                File file2 = (File) this.e;
                waa waaVar = (waa) this.f;
                String str4 = (String) this.h;
                if (tL_photo != null) {
                    fac facVar = z77Var2.k;
                    facVar.media.photo = tL_photo;
                    facVar.attachPath = file2.toString();
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(z77Var2.k);
                    hbaVar2.getMessagesStorage().p1(arrayList6, false, true, false, 0, false, z77Var2.r1 ? 1 : 0, 0L);
                    hbaVar2.getNotificationCenter().k(51, z77Var2.k);
                    waaVar.g = (TLRPC.PhotoSize) c50.g(1, tL_photo.sizes);
                    waaVar.h = tL_photo;
                    waaVar.l = null;
                    if (waaVar.e == 4) {
                        waaVar.p = true;
                        hbaVar2.L(waaVar, waaVar.x.indexOf(z77Var2));
                        return;
                    }
                    hbaVar2.L(waaVar, -1);
                    return;
                }
                if (n21.a) {
                    StringBuilder p = qp8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    qe4.d(p.toString());
                }
                waaVar.c();
                return;
            case 6:
                hba hbaVar3 = (hba) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                v2c v2cVar = (v2c) this.d;
                waa waaVar2 = (waa) this.e;
                String str5 = (String) this.f;
                z77 z77Var3 = (z77) this.h;
                if (tLObject3 instanceof fgc) {
                    TLRPC.Photo photo = ((fgc) tLObject3).photo;
                    x4c x4cVar = new x4c((byte) 0);
                    x4cVar.id = photo.id;
                    x4cVar.access_hash = photo.access_hash;
                    x4cVar.file_reference = photo.file_reference;
                    if (v2cVar instanceof n3c) {
                        v2cVar.flags |= 64;
                        v2cVar.video_cover = x4cVar;
                    } else if (v2cVar instanceof y2c) {
                        v2cVar.flags |= 8;
                        v2cVar.video_cover = x4cVar;
                    }
                    waaVar2.j = null;
                    waaVar2.i = null;
                    HashMap hashMap2 = waaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = waaVar2.x.indexOf(z77Var3);
                    ArrayList arrayList7 = waaVar2.A;
                    if (arrayList7 != null && indexOf >= 0 && indexOf < arrayList7.size()) {
                        v2c v2cVar2 = (v2c) waaVar2.A.get(indexOf);
                        if (v2cVar2 instanceof n3c) {
                            v2cVar2.flags |= 64;
                            v2cVar2.video_cover = x4cVar;
                        }
                    }
                    HashMap hashMap3 = waaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) waaVar2.E.get(str5 + "_t");
                        }
                    }
                    waaVar2.g = photoSize;
                    if (v2cVar.thumb == null && photoSize != null && photoSize.location != null) {
                        waaVar2.p = true;
                        hbaVar3.L(waaVar2, indexOf);
                        return;
                    }
                    hbaVar3.s0(waaVar2, false);
                    return;
                }
                waaVar2.c();
                return;
            case 7:
                zxa zxaVar = (zxa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                i15[] i15VarArr = (i15[]) this.d;
                Long l = (Long) this.e;
                lea leaVar = (lea) this.f;
                jxb jxbVar2 = (jxb) this.h;
                if (tLObject4 instanceof kud) {
                    kud kudVar = (kud) tLObject4;
                    gg7.w1(zxaVar.a).o4(kudVar.users, false);
                    gg7.w1(zxaVar.a).h4(kudVar.chats, false);
                    t8d t8dVar = kudVar.full_user;
                    if (t8dVar != null && (ivbVar = t8dVar.disallowed_stargifts) != null && ivbVar.disallow_unique_stargifts) {
                        c50.w(rf6.a0(null, null, 2131743155, nth.s(l.longValue())), new j41(i15VarArr[0].c, zxaVar.K0), 2131624012, 36);
                        return;
                    } else {
                        leaVar.run();
                        return;
                    }
                }
                c41 Z = zxaVar.j().Z(jxbVar2);
                Z.u = true;
                Z.j();
                return;
            case 8:
                final zxa zxaVar2 = (zxa) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final nxc nxcVar = (nxc) this.e;
                final p2c p2cVar = (p2c) this.f;
                jxb jxbVar3 = (jxb) this.h;
                zxaVar2.getClass();
                if (tLObject5 instanceof hqd) {
                    final hqd hqdVar = (hqd) tLObject5;
                    ArrayList<i9c> arrayList8 = hqdVar.invoice.prices;
                    int size2 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size2) {
                        i9c i9cVar = arrayList8.get(i18);
                        i18++;
                        j += i9cVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(zxaVar2.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                    TextView b = nci.b(zxaVar2.getContext(), 16.0f, ave.d5, false, null);
                    b.setText(rf6.M0(2131749918, null));
                    linearLayout4.addView(b, g2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    mqe mqeVar = new mqe(zxaVar2.getContext(), zxaVar2.K0);
                    kqe b2 = mqeVar.b(charSequence);
                    b2.setFilled(true);
                    ysa ysaVar = (ysa) b2.getChildAt(0);
                    ysaVar.setTextSize(1, 12.0f);
                    ysaVar.setGravity(17);
                    linearLayout4.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, zxaVar2.K0, zxaVar2.getContext());
                    alertDialog$Builder3.a.V = rf6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(n2b.c1(rf6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new te() {
                        @Override
                        public final void q(bf bfVar2, int i19) {
                            zxa zxaVar3 = zxa.this;
                            zxaVar3.getClass();
                            t11 h = bfVar2.h(-1, true, true);
                            h.d();
                            ?? tLMethod = new TLMethod();
                            tLMethod.form_id = hqdVar.form_id;
                            tLMethod.invoice = p2cVar;
                            ConnectionsManager.getInstance(zxaVar3.a).sendRequest(tLMethod, new ij3(zxaVar3, h, bfVar2, nxcVar, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (jxbVar3 != null) {
                    zxaVar2.j().f0(jxbVar3, false);
                    return;
                } else {
                    return;
                }
            case 9:
                l0b l0bVar = (l0b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                z77 z77Var4 = (z77) this.d;
                i2c i2cVar = (i2c) this.e;
                ro1 ro1Var = (ro1) this.f;
                jxb jxbVar4 = (jxb) this.h;
                if (tLObject6 instanceof kqd) {
                    l0bVar.X(z77Var4, i2cVar, (kqd) tLObject6, ro1Var, null);
                } else {
                    if (jxbVar4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = jxbVar4.text;
                    }
                    l0b.c(str);
                }
                ro1Var.run();
                return;
            case 10:
                l0b l0bVar2 = (l0b) this.b;
                List list = (List) this.c;
                ye2 ye2Var = (ye2) this.d;
                o7c o7cVar = (o7c) this.e;
                zj0 zj0Var = (zj0) this.f;
                Activity activity = (Activity) this.h;
                if (list.isEmpty()) {
                    pm.h3(new zya(ye2Var, (byte) 0));
                    return;
                }
                zt8 zt8Var = (zt8) list.get(0);
                if (zt8Var.a() == null) {
                    pm.h3(new zya(ye2Var, (byte) 1));
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = o7cVar;
                ConnectionsManager.getInstance(l0bVar2.a).sendRequest(tLMethod, new bp0(zt8Var, zj0Var, (rjf) ye2Var, activity, (h7c) o7cVar, list, (byte) 5));
                return;
            case 11:
                ((boolean[]) this.c)[0] = true;
                ((l0b) this.b).Y((z77) this.d, (g2c) this.e, (kqd) this.f, new v62((yjf) this.h, (byte) 5));
                return;
            case 12:
                l0b l0bVar3 = (l0b) this.b;
                Runnable runnable = (Runnable) this.c;
                z77 z77Var5 = (z77) this.d;
                g2c g2cVar = (g2c) this.e;
                kqd kqdVar = (kqd) this.f;
                yjf yjfVar = (yjf) this.h;
                if (!l0bVar3.e) {
                    l0b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                l0bVar3.X(z77Var5, g2cVar, kqdVar, runnable, yjfVar);
                return;
            case 13:
                b0b b0bVar = (b0b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                kxc kxcVar = (kxc) this.d;
                c0b c0bVar = (c0b) this.e;
                yjf yjfVar2 = (yjf) this.f;
                jxb jxbVar5 = (jxb) this.h;
                long j4 = b0bVar.b;
                int i19 = b0bVar.a;
                HashMap hashMap4 = b0bVar.h;
                ArrayList arrayList9 = b0bVar.e;
                b0bVar.k = false;
                if (tLObject7 instanceof kxc) {
                    kxc kxcVar2 = (kxc) tLObject7;
                    arrayList9.remove(kxcVar);
                    arrayList9.add(kxcVar2);
                    hashMap4.remove(-1);
                    int i20 = kxcVar2.collection_id;
                    c0bVar.d = i20;
                    hashMap4.put(Integer.valueOf(i20), c0bVar);
                    b0bVar.j();
                    ws7.f(i19).k(238, Long.valueOf(j4), b0bVar);
                    yjfVar2.a(kxcVar2);
                    return;
                }
                if (jxbVar5 != null && (T = LaunchActivity.T()) != null) {
                    j41.b0(T).f0(jxbVar5, false);
                }
                arrayList9.remove(kxcVar);
                hashMap4.remove(-1);
                b0bVar.j();
                ws7.f(i19).k(238, Long.valueOf(j4), b0bVar);
                return;
            case 14:
                l7b l7bVar = (l7b) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if ((tLObject8 instanceof wsd) && (str2 = ((wsd) tLObject8).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    l7bVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), pm.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 15:
                l8b l8bVar = (l8b) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) l8bVar.e);
                sb.append("{");
                sb.append(l8bVar.d);
                sb.append("} preloadCache {");
                sb.append(t8b.k0(arrayList10));
                dd8.q("}", sb);
                ArrayList arrayList11 = l8bVar.g;
                arrayList11.clear();
                arrayList11.addAll((ArrayList) this.d);
                l8bVar.t = false;
                int i21 = l8bVar.c;
                gg7.w1(i21).o4((ArrayList) this.e, true);
                gg7.w1(i21).h4((ArrayList) this.f, true);
                if (l8bVar.v) {
                    l8bVar.v = false;
                    l8bVar.y = null;
                    l8bVar.j();
                    return;
                }
                l8bVar.m.addAll(hashSet);
                l8bVar.k.clear();
                for (int i22 = 0; i22 < arrayList10.size(); i22++) {
                    l8bVar.t((z77) arrayList10.get(i22), true);
                }
                l8bVar.d(false);
                k8b k8bVar = l8bVar.y;
                if (k8bVar != null) {
                    k8bVar.a(0);
                    l8bVar.y = null;
                }
                ws7.f(i21).k(336, l8bVar);
                return;
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (z95) this.d, (String) this.e, (z95) this.f, (rjf) this.h);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (rjf) this.h);
                return;
            default:
                TLObject tLObject9 = (TLObject) this.c;
                gg7 gg7Var = (gg7) this.d;
                s8d[] s8dVarArr = (s8d[]) this.e;
                y5g y5gVar = (y5g) this.f;
                j52 j52Var = (j52) this.h;
                ((int[]) this.b)[0] = 0;
                if (tLObject9 instanceof hid) {
                    hid hidVar = (hid) tLObject9;
                    gg7Var.o4(hidVar.users, false);
                    gg7Var.h4(hidVar.chats, false);
                    s8d b22 = gg7Var.b2(Long.valueOf(nth.n(hidVar.peer)));
                    s8dVarArr[0] = b22;
                    if (b22 != null) {
                        y5gVar.run();
                        return;
                    }
                }
                j52Var.a(null);
                return;
        }
    }

    public kx9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
