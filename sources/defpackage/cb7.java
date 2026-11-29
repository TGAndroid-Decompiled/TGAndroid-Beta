package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public cb7(i37 i37Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ye7 ye7Var, nh7 nh7Var) {
        this.a = (byte) 17;
        this.c = i37Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ye7Var;
        this.f = nh7Var;
    }

    private final void a() {
        gw9 gw9Var = (gw9) this.b;
        ew9 ew9Var = (ew9) this.h;
        gw9Var.k = false;
        gw9Var.l = true;
        int i = gw9Var.a;
        ye7.t1(i).k4((ArrayList) this.c, true);
        ye7.t1(i).d4((ArrayList) this.d, true);
        wm.g(i).d((ArrayList) this.e);
        ArrayList arrayList = gw9Var.c;
        arrayList.clear();
        arrayList.addAll((ArrayList) this.f);
        gw9Var.l();
        if (!gw9Var.m) {
            ew9Var.run();
        }
    }

    private final void b() {
        gw9 gw9Var = (gw9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        zj6 zj6Var = (zj6) this.h;
        ArrayList arrayList2 = gw9Var.c;
        ArrayList arrayList3 = gw9Var.i;
        int i = gw9Var.a;
        ye7.t1(i).k4((ArrayList) this.c, true);
        ye7.t1(i).d4((ArrayList) this.d, true);
        wm.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gw9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < zj6Var.m(); i3++) {
            long j = zj6Var.j(i3);
            s67 s67Var = new s67(gw9Var.a, (TLRPC.Message) zj6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                fw9 fw9Var = (fw9) arrayList3.get(i4);
                if (fw9Var.a == j) {
                    fw9Var.c = s67Var.e1();
                    fw9Var.d = s67Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                fw9 fw9Var2 = (fw9) arrayList2.get(i5);
                if (fw9Var2.a == j) {
                    fw9Var2.c = s67Var.e1();
                    fw9Var2.d = s67Var;
                }
            }
        }
        gw9Var.k();
    }

    private final void c() {
        p0a p0aVar = (p0a) this.b;
        ie ieVar = (ie) this.d;
        TLObject tLObject = (TLObject) this.e;
        byte[] bArr = (byte[]) this.f;
        TLRPC.User user = (TLRPC.User) this.h;
        p0aVar.n = false;
        if (!((Activity) this.c).isFinishing()) {
            try {
                ieVar.dismiss();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
        encryptedChat.user_id = encryptedChat.participant_id;
        encryptedChat.seq_in = -2;
        encryptedChat.seq_out = 1;
        encryptedChat.a_or_b = bArr;
        p0aVar.getMessagesController().g4(encryptedChat, false);
        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
        tL_dialog.id = fh3.E(encryptedChat.id);
        tL_dialog.unread_count = 0;
        tL_dialog.top_message = 0;
        tL_dialog.last_message_date = p0aVar.getConnectionsManager().getCurrentTime();
        p0aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
        p0aVar.getMessagesController().y.add(tL_dialog);
        p0aVar.getMessagesController().i5(null);
        nh7 messagesStorage = p0aVar.getMessagesStorage();
        messagesStorage.a.c(new l07(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
        p0aVar.getNotificationCenter().k(op7.r, new Object[0]);
        p0aVar.getNotificationCenter().k(op7.a0, encryptedChat);
        Utilities.d.c(new xy9(p0aVar, (byte) 2));
    }

    private final void d() {
        int i;
        int i2;
        int L;
        int i3;
        int i4;
        int L2;
        int i5;
        int i6;
        int i7;
        int i8;
        final u4a u4aVar = (u4a) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
        TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
        if (tL_error != null) {
            if (u4aVar.e2 != null) {
                if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                    if (tL_inputCheckPasswordSRP == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u4aVar.e2);
                        if (de2.V(u4aVar.S1)) {
                            i8 = 2131751255;
                        } else {
                            i8 = 2131751248;
                        }
                        String M0 = nd6.M0(i8, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = hm.S2(nd6.a0(null, null, 2131751225, u4aVar.S1.title, nec.k(user, true)));
                        alertDialog$Builder.j(nd6.M0(2131751229, null), new sz9(u4aVar, user, (byte) 3));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() {
                            @Override
                            public final void v(ie ieVar2, int i9) {
                                byte b = r2;
                                u4a u4aVar2 = u4aVar;
                                switch (b) {
                                    case 0:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            u4aVar2.dismiss();
                                            S.presentFragment(new rac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder.o();
                    }
                } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(u4aVar.a).sendRequest(new TL_account.getPassword(), new dq8(u4aVar, twoStepVerificationActivity, user, (byte) 6), 8);
                    } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                        if (u4aVar.e2 != null && !aec.h(k5.a(u4aVar.a).a).p()) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                new j66(5, u4aVar.a, null, u4aVar.e2, S);
                                return;
                            }
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            u4aVar.dismiss();
                            S2.presentFragment(new b0c(1));
                        }
                    } else {
                        if (twoStepVerificationActivity != null) {
                            twoStepVerificationActivity.t0();
                            twoStepVerificationActivity.finishFragment();
                        }
                        e S3 = LaunchActivity.S();
                        if (S3 != null) {
                            jk.e0(tL_error, S3, de2.V(u4aVar.S1), de2.Y(u4aVar.S1), tL_channels_editCreator);
                        }
                    }
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.t0();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u4aVar.e2);
                    alertDialog$Builder2.a.S = nd6.M0(2131751230, null);
                    LinearLayout linearLayout = new LinearLayout(u4aVar.e2);
                    linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
                    linearLayout.setOrientation(1);
                    alertDialog$Builder2.n(linearLayout);
                    TextView textView = new TextView(u4aVar.e2);
                    int i9 = brb.j5;
                    asb.X(textView, i9, null);
                    textView.setTextSize(1, 16.0f);
                    if (nd6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    if (de2.V(u4aVar.S1)) {
                        mk9.r(null, null, 2131751216, new Object[]{nec.k(user, true)}, textView);
                    } else {
                        mk9.r(null, null, 2131751234, new Object[]{nec.k(user, true)}, textView);
                    }
                    linearLayout.addView(textView, dve.o(-1, -2));
                    LinearLayout linearLayout2 = new LinearLayout(u4aVar.e2);
                    linearLayout2.setOrientation(0);
                    linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView = new ImageView(u4aVar.e2);
                    imageView.setImageResource(2131231628);
                    if (nd6.a0) {
                        i2 = hm.L(11.0f);
                    } else {
                        i2 = 0;
                    }
                    int L3 = hm.L(9.0f);
                    if (nd6.a0) {
                        L = 0;
                    } else {
                        L = hm.L(11.0f);
                    }
                    imageView.setPadding(i2, L3, L, 0);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    asb.s(imageView, i9, null, mode);
                    TextView textView2 = new TextView(u4aVar.e2);
                    asb.X(textView2, i9, null);
                    textView2.setTextSize(1, 16.0f);
                    if (nd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 48);
                    textView2.setText(hm.S2(nd6.M0(2131751233, null)));
                    if (nd6.a0) {
                        linearLayout2.addView(textView2, dve.o(-1, -2));
                        linearLayout2.addView(imageView, dve.r(-2, -2, 5));
                    } else {
                        linearLayout2.addView(imageView, dve.o(-2, -2));
                        linearLayout2.addView(textView2, dve.o(-1, -2));
                    }
                    LinearLayout linearLayout3 = new LinearLayout(u4aVar.e2);
                    linearLayout3.setOrientation(0);
                    linearLayout.addView(linearLayout3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView2 = new ImageView(u4aVar.e2);
                    imageView2.setImageResource(2131231628);
                    if (nd6.a0) {
                        i4 = hm.L(11.0f);
                    } else {
                        i4 = 0;
                    }
                    int L4 = hm.L(9.0f);
                    if (nd6.a0) {
                        L2 = 0;
                    } else {
                        L2 = hm.L(11.0f);
                    }
                    imageView2.setPadding(i4, L4, L2, 0);
                    asb.s(imageView2, i9, null, mode);
                    TextView textView3 = new TextView(u4aVar.e2);
                    asb.X(textView3, i9, null);
                    textView3.setTextSize(1, 16.0f);
                    if (nd6.a0) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    textView3.setGravity(i5 | 48);
                    textView3.setText(hm.S2(nd6.M0(2131751232, null)));
                    if (nd6.a0) {
                        linearLayout3.addView(textView3, dve.o(-1, -2));
                        i6 = 5;
                        linearLayout3.addView(imageView2, dve.r(-2, -2, 5));
                    } else {
                        i6 = 5;
                        linearLayout3.addView(imageView2, dve.o(-2, -2));
                        linearLayout3.addView(textView3, dve.o(-1, -2));
                    }
                    if ("PASSWORD_MISSING".equals(tL_error.text)) {
                        alertDialog$Builder2.j(nd6.M0(2131751224, null), new fe() {
                            @Override
                            public final void v(ie ieVar2, int i92) {
                                byte b = r2;
                                u4a u4aVar2 = u4aVar;
                                switch (b) {
                                    case 0:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            u4aVar2.dismiss();
                                            S4.presentFragment(new rac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder2.g(nd6.M0(2131752538, null), new fe() {
                            @Override
                            public final void v(ie ieVar2, int i92) {
                                byte b = r2;
                                u4a u4aVar2 = u4aVar;
                                switch (b) {
                                    case 0:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            u4aVar2.dismiss();
                                            S4.presentFragment(new rac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                    } else {
                        TextView textView4 = new TextView(u4aVar.e2);
                        asb.X(textView4, i9, null);
                        textView4.setTextSize(1, 16.0f);
                        if (nd6.a0) {
                            i7 = i6;
                        } else {
                            i7 = 3;
                        }
                        mk9.q(textView4, i7 | 48, null, 2131751231);
                        linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                        alertDialog$Builder2.g(nd6.M0(2131747526, null), new fe() {
                            @Override
                            public final void v(ie ieVar2, int i92) {
                                byte b = r2;
                                u4a u4aVar2 = u4aVar;
                                switch (b) {
                                    case 0:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            u4aVar2.dismiss();
                                            S4.presentFragment(new rac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        u4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                    }
                    alertDialog$Builder2.o();
                }
            }
        } else if (tL_inputCheckPasswordSRP != null) {
            ze zeVar = u4aVar.U1;
            if (zeVar != null) {
                zeVar.run();
            }
            u4aVar.dismiss();
            twoStepVerificationActivity.t0();
            twoStepVerificationActivity.finishFragment();
        }
    }

    private final void e() {
        jaa jaaVar = (jaa) this.b;
        String str = (String) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        a7b a7bVar = (a7b) this.f;
        eaa eaaVar = new eaa(jaaVar);
        eaaVar.f = (String) this.h;
        eaaVar.e = str;
        eaaVar.g = (String) this.d;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            caa caaVar = (caa) arrayList.get(i);
            File file = new File(caaVar.a);
            if (file.exists()) {
                long length = file.length();
                if (length != 0) {
                    eaaVar.h += length;
                    eaaVar.d.add(caaVar);
                    eaaVar.a.put(caaVar.a, caaVar);
                    hashMap.put(caaVar.a, eaaVar);
                }
            }
            if (i == 0) {
                hm.c3(new xy9(a7bVar, (byte) 16));
                return;
            }
        }
        hm.c3(new hr7(jaaVar, eaaVar, hashMap, str, a7bVar, (byte) 22));
    }

    private final void f() {
        jaa jaaVar = (jaa) this.b;
        TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
        s67 s67Var = (s67) this.d;
        File file = (File) this.f;
        v9a v9aVar = (v9a) this.e;
        String str = (String) this.h;
        if (tL_photo != null) {
            TLRPC.Message message = s67Var.k;
            message.media.photo = tL_photo;
            message.attachPath = file.toString();
            ArrayList arrayList = new ArrayList();
            arrayList.add(s67Var.k);
            jaaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, s67Var.r1 ? 1 : 0, 0L);
            jaaVar.getNotificationCenter().k(op7.l0, s67Var.k);
            v9aVar.g = (TLRPC.PhotoSize) b10.g(1, tL_photo.sizes);
            v9aVar.h = tL_photo;
            v9aVar.l = null;
            if (v9aVar.e == 4) {
                v9aVar.p = true;
                jaaVar.L(v9aVar, v9aVar.x.indexOf(s67Var));
                return;
            }
            jaaVar.L(v9aVar, -1);
            return;
        }
        if (f21.a) {
            StringBuilder p = um8.p("can't load image ", str, " to file ");
            p.append(file.toString());
            fd4.d(p.toString());
        }
        v9aVar.c();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb7.run():void");
    }

    public cb7(qw0 qw0Var, File file, ie ieVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = qw0Var;
        this.f = file;
        this.c = ieVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public cb7(kp7 kp7Var, Object obj, Object obj2, String str, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = kp7Var;
        this.c = obj;
        this.d = obj2;
        this.h = str;
        this.e = tLObject;
        this.f = obj3;
    }

    public cb7(j38 j38Var, TLRPC.TL_error tL_error, String str, r28 r28Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 20;
        this.b = j38Var;
        this.c = tL_error;
        this.h = str;
        this.d = r28Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public cb7(jaa jaaVar, TLObject tLObject, TLRPC.InputMedia inputMedia, v9a v9aVar, String str, s67 s67Var) {
        this.a = (byte) 29;
        this.b = jaaVar;
        this.c = tLObject;
        this.d = inputMedia;
        this.e = v9aVar;
        this.h = str;
        this.f = s67Var;
    }

    public cb7(jaa jaaVar, TLRPC.TL_photo tL_photo, s67 s67Var, File file, v9a v9aVar, String str) {
        this.a = (byte) 28;
        this.b = jaaVar;
        this.c = tL_photo;
        this.d = s67Var;
        this.f = file;
        this.e = v9aVar;
        this.h = str;
    }

    public cb7(File file, File file2, boolean[] zArr, rfc rfcVar, ie ieVar, boolean[] zArr2) {
        this.a = (byte) 16;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = rfcVar;
        this.e = ieVar;
        this.h = zArr2;
    }

    public cb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public cb7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
