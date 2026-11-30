package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ga7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ga7(o27 o27Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ce7 ce7Var, rg7 rg7Var) {
        this.a = (byte) 17;
        this.c = o27Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ce7Var;
        this.f = rg7Var;
    }

    private final void a() {
        sd9 sd9Var;
        sd9 sd9Var2;
        d51 d51Var;
        xd9 xd9Var = (xd9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        kr1 kr1Var = xd9Var.l1;
        if ((kr1Var.getCurrentView() instanceof wd9) && (d51Var = ((wd9) kr1Var.getCurrentView()).s) != null) {
            d51Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    ce7.s1(xd9Var.a).n0(false);
                    sd9 sd9Var3 = xd9Var.u1;
                    if (sd9Var3 != null) {
                        sd9Var3.f();
                        xd9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (sd9Var2 = xd9Var.u1) != null) {
                    sd9Var2.d();
                    xd9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            kr1Var.F(kr1Var.b + 1);
            wd9 wd9Var = (wd9) kr1Var.getViewPages()[1];
            if (wd9Var != null) {
                hcc hccVar = wd9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    wd9Var.b = null;
                    wd9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    wd9Var.d = null;
                    hccVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    wd9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    wd9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    wd9Var.c = null;
                    wd9Var.d = null;
                    hccVar.g3.O(false);
                }
                if (charSequence != null) {
                    jo0 jo0Var = wd9Var.h;
                    ((TextView) jo0Var.b).setText(charSequence);
                    ((TextView) jo0Var.b).getText();
                    jo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                    if (hccVar != null) {
                        hccVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!xd9Var.o1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = xd9Var.t1;
                String charSequence2 = charSequence.toString();
                int i = cv1.Bd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (fg3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new cv1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                sd9 sd9Var4 = xd9Var.u1;
                if (sd9Var4 != null) {
                    sd9Var4.i();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (sd9Var = xd9Var.u1) != null) {
                sd9Var.d();
            }
            xd9Var.dismiss();
        }
    }

    private final void b() {
        h0a h0aVar = (h0a) this.b;
        hd hdVar = (hd) this.d;
        TLObject tLObject = (TLObject) this.e;
        byte[] bArr = (byte[]) this.f;
        TLRPC.User user = (TLRPC.User) this.h;
        h0aVar.n = false;
        if (!((Activity) this.c).isFinishing()) {
            try {
                hdVar.dismiss();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
        encryptedChat.user_id = encryptedChat.participant_id;
        encryptedChat.seq_in = -2;
        encryptedChat.seq_out = 1;
        encryptedChat.a_or_b = bArr;
        h0aVar.getMessagesController().f4(encryptedChat, false);
        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
        tL_dialog.id = fg3.E(encryptedChat.id);
        tL_dialog.unread_count = 0;
        tL_dialog.top_message = 0;
        tL_dialog.last_message_date = h0aVar.getConnectionsManager().getCurrentTime();
        h0aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
        h0aVar.getMessagesController().y.add(tL_dialog);
        h0aVar.getMessagesController().h5(null);
        rg7 messagesStorage = h0aVar.getMessagesStorage();
        messagesStorage.a.c(new sz6(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
        h0aVar.getNotificationCenter().k(ep7.r, new Object[0]);
        h0aVar.getNotificationCenter().k(ep7.a0, encryptedChat);
        Utilities.d.c(new jz9(h0aVar, (byte) 1));
    }

    private final void c() {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        int i8;
        final m4a m4aVar = (m4a) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
        TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
        if (tL_error != null) {
            if (m4aVar.e2 != null) {
                if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                    if (tL_inputCheckPasswordSRP == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m4aVar.e2);
                        if (fd2.V(m4aVar.S1)) {
                            i8 = 2131751279;
                        } else {
                            i8 = 2131751272;
                        }
                        String M0 = sc6.M0(i8, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = gl.T2(sc6.a0(null, null, 2131751249, m4aVar.S1.title, cec.k(user, true)));
                        alertDialog$Builder.j(sc6.M0(2131751253, null), new kz9(m4aVar, user, (byte) 3));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() {
                            @Override
                            public final void w(hd hdVar2, int i9) {
                                byte b = r2;
                                m4a m4aVar2 = m4aVar;
                                switch (b) {
                                    case 0:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            m4aVar2.dismiss();
                                            S.presentFragment(new gac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder.o();
                    }
                } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(m4aVar.a).sendRequest(new TL_account.getPassword(), new qp8(m4aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                    } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                        if (m4aVar.e2 != null && !pdc.h(k5.a(m4aVar.a).a).p()) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                new o56(5, m4aVar.a, null, m4aVar.e2, S);
                                return;
                            }
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            m4aVar.dismiss();
                            S2.presentFragment(new rzb(1));
                        }
                    } else {
                        if (twoStepVerificationActivity != null) {
                            twoStepVerificationActivity.r0();
                            twoStepVerificationActivity.finishFragment();
                        }
                        e S3 = LaunchActivity.S();
                        if (S3 != null) {
                            ij.e0(tL_error, S3, fd2.V(m4aVar.S1), fd2.Y(m4aVar.S1), tL_channels_editCreator);
                        }
                    }
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.r0();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m4aVar.e2);
                    alertDialog$Builder2.a.S = sc6.M0(2131751254, null);
                    LinearLayout linearLayout = new LinearLayout(m4aVar.e2);
                    linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                    linearLayout.setOrientation(1);
                    alertDialog$Builder2.n(linearLayout);
                    TextView textView = new TextView(m4aVar.e2);
                    int i9 = pqb.j5;
                    nrb.X(textView, i9, null);
                    textView.setTextSize(1, 16.0f);
                    if (sc6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    if (fd2.V(m4aVar.S1)) {
                        ck9.r(null, null, 2131751240, new Object[]{cec.k(user, true)}, textView);
                    } else {
                        ck9.r(null, null, 2131751258, new Object[]{cec.k(user, true)}, textView);
                    }
                    linearLayout.addView(textView, que.o(-1, -2));
                    LinearLayout linearLayout2 = new LinearLayout(m4aVar.e2);
                    linearLayout2.setOrientation(0);
                    linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView = new ImageView(m4aVar.e2);
                    imageView.setImageResource(2131231630);
                    if (sc6.a0) {
                        i2 = gl.M(11.0f);
                    } else {
                        i2 = 0;
                    }
                    int M3 = gl.M(9.0f);
                    if (sc6.a0) {
                        M = 0;
                    } else {
                        M = gl.M(11.0f);
                    }
                    imageView.setPadding(i2, M3, M, 0);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    nrb.s(imageView, i9, null, mode);
                    TextView textView2 = new TextView(m4aVar.e2);
                    nrb.X(textView2, i9, null);
                    textView2.setTextSize(1, 16.0f);
                    if (sc6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 48);
                    textView2.setText(gl.T2(sc6.M0(2131751257, null)));
                    if (sc6.a0) {
                        linearLayout2.addView(textView2, que.o(-1, -2));
                        linearLayout2.addView(imageView, que.r(-2, -2, 5));
                    } else {
                        linearLayout2.addView(imageView, que.o(-2, -2));
                        linearLayout2.addView(textView2, que.o(-1, -2));
                    }
                    LinearLayout linearLayout3 = new LinearLayout(m4aVar.e2);
                    linearLayout3.setOrientation(0);
                    linearLayout.addView(linearLayout3, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView2 = new ImageView(m4aVar.e2);
                    imageView2.setImageResource(2131231630);
                    if (sc6.a0) {
                        i4 = gl.M(11.0f);
                    } else {
                        i4 = 0;
                    }
                    int M4 = gl.M(9.0f);
                    if (sc6.a0) {
                        M2 = 0;
                    } else {
                        M2 = gl.M(11.0f);
                    }
                    imageView2.setPadding(i4, M4, M2, 0);
                    nrb.s(imageView2, i9, null, mode);
                    TextView textView3 = new TextView(m4aVar.e2);
                    nrb.X(textView3, i9, null);
                    textView3.setTextSize(1, 16.0f);
                    if (sc6.a0) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    textView3.setGravity(i5 | 48);
                    textView3.setText(gl.T2(sc6.M0(2131751256, null)));
                    if (sc6.a0) {
                        linearLayout3.addView(textView3, que.o(-1, -2));
                        i6 = 5;
                        linearLayout3.addView(imageView2, que.r(-2, -2, 5));
                    } else {
                        i6 = 5;
                        linearLayout3.addView(imageView2, que.o(-2, -2));
                        linearLayout3.addView(textView3, que.o(-1, -2));
                    }
                    if ("PASSWORD_MISSING".equals(tL_error.text)) {
                        alertDialog$Builder2.j(sc6.M0(2131751248, null), new ed() {
                            @Override
                            public final void w(hd hdVar2, int i92) {
                                byte b = r2;
                                m4a m4aVar2 = m4aVar;
                                switch (b) {
                                    case 0:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            m4aVar2.dismiss();
                                            S4.presentFragment(new gac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder2.g(sc6.M0(2131752562, null), new ed() {
                            @Override
                            public final void w(hd hdVar2, int i92) {
                                byte b = r2;
                                m4a m4aVar2 = m4aVar;
                                switch (b) {
                                    case 0:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            m4aVar2.dismiss();
                                            S4.presentFragment(new gac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                    } else {
                        TextView textView4 = new TextView(m4aVar.e2);
                        nrb.X(textView4, i9, null);
                        textView4.setTextSize(1, 16.0f);
                        if (sc6.a0) {
                            i7 = i6;
                        } else {
                            i7 = 3;
                        }
                        ck9.q(textView4, i7 | 48, null, 2131751255);
                        linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                        alertDialog$Builder2.g(sc6.M0(2131747550, null), new ed() {
                            @Override
                            public final void w(hd hdVar2, int i92) {
                                byte b = r2;
                                m4a m4aVar2 = m4aVar;
                                switch (b) {
                                    case 0:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    case 1:
                                        e S4 = LaunchActivity.S();
                                        if (S4 != null) {
                                            m4aVar2.dismiss();
                                            S4.presentFragment(new gac(6, null));
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                    default:
                                        m4aVar2.c2.setLoading(false);
                                        return;
                                }
                            }
                        });
                    }
                    alertDialog$Builder2.o();
                }
            }
        } else if (tL_inputCheckPasswordSRP != null) {
            yd ydVar = m4aVar.U1;
            if (ydVar != null) {
                ydVar.run();
            }
            m4aVar.dismiss();
            twoStepVerificationActivity.r0();
            twoStepVerificationActivity.finishFragment();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.run():void");
    }

    public ga7(rv0 rv0Var, File file, hd hdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = rv0Var;
        this.f = file;
        this.c = hdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ga7(z28 z28Var, TLRPC.TL_error tL_error, String str, h28 h28Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 22;
        this.b = z28Var;
        this.c = tL_error;
        this.h = str;
        this.d = h28Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public ga7(File file, File file2, boolean[] zArr, gfc gfcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 16;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = gfcVar;
        this.e = hdVar;
        this.h = zArr2;
    }

    public ga7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ga7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ga7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
