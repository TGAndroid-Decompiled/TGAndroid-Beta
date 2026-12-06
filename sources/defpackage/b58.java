package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;
public final class b58 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public b58(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        boolean z;
        boolean z2;
        TLRPC.Chat M0;
        int i5;
        int i6;
        String M02;
        String a0;
        z31 Q;
        String str;
        p98 p98Var;
        p98 p98Var2;
        long j;
        int i7;
        int i8;
        jjb jjbVar;
        ckb ckbVar;
        ts1 ts1Var;
        String str2 = "";
        int i9 = 0;
        switch (this.a) {
            case 0:
                Runnable runnable = (Runnable) this.c;
                jm2[] jm2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = jm2VarArr.length;
                while (i9 < length) {
                    jm2VarArr[i9].E(0.0f);
                    i9++;
                }
                runnable.run();
                return;
            case 1:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((d58) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747328;
                } else {
                    i = 2131747329;
                }
                c8Var.setText(fg6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                c8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    ul.V3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 2:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 3:
                ((fkc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 4:
                r78 r78Var = (r78) this.b;
                ym7 ym7Var = (ym7) this.c;
                int[] iArr = r78Var.y;
                byte b = ym7Var.a;
                if (b == 2) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = r78Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) r78Var.H.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    r78Var.G = tL_secureRequiredType;
                                    r78Var.T1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = r78Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    r78Var.G = tL_secureRequiredType2;
                                    r78Var.T1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = r78Var.H.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    r78Var.G = tL_secureRequiredType3;
                                    r78Var.T1();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(r78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = r78Var.H.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                r78Var.G = tL_secureRequiredType4;
                                r78Var.T1();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.b)) {
                    r78Var.Z[0].setText(ym7Var.b);
                }
                if (!TextUtils.isEmpty(ym7Var.d)) {
                    r78Var.Z[1].setText(ym7Var.d);
                }
                if (!TextUtils.isEmpty(ym7Var.c)) {
                    r78Var.Z[2].setText(ym7Var.c);
                }
                if (!TextUtils.isEmpty(ym7Var.e)) {
                    r78Var.Z[7].setText(ym7Var.e);
                }
                int i14 = ym7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            r78Var.x = "female";
                            r78Var.Z[4].setText(fg6.M0(2131747244, null));
                        }
                    } else {
                        r78Var.x = "male";
                        r78Var.Z[4].setText(fg6.M0(2131747183, null));
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.m)) {
                    String str3 = ym7Var.m;
                    r78Var.s = str3;
                    String str4 = (String) r78Var.Z0.get(str3);
                    if (str4 != null) {
                        r78Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.l)) {
                    String str5 = ym7Var.l;
                    r78Var.w = str5;
                    String str6 = (String) r78Var.Z0.get(str5);
                    if (str6 != null) {
                        r78Var.Z[6].setText(str6);
                    }
                }
                int i15 = ym7Var.k;
                if (i15 > 0 && ym7Var.j > 0 && ym7Var.i > 0) {
                    r78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(ym7Var.j), Integer.valueOf(ym7Var.i)));
                }
                int i16 = ym7Var.h;
                if (i16 > 0 && (i3 = ym7Var.g) > 0 && (i4 = ym7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    r78Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(ym7Var.g), Integer.valueOf(ym7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                r78Var.Z[8].setText(fg6.M0(2131747169, null));
                return;
            case 5:
                r78 r78Var2 = (r78) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    r78Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        xj.u0(r78Var2.getParentActivity(), fg6.M0(2131743417, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(r78Var2.K);
                    r78Var2.V1();
                    if (r78Var2.a0[0].getVisibility() == 0) {
                        r78Var2.Z[0].requestFocus();
                        ul.G3(r78Var2.Z[0]);
                    }
                    if (r78Var2.O0 == 1) {
                        r78Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                r78 r78Var3 = (r78) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    r78Var3.g1 = true;
                    r78Var3.N0(true);
                    r78Var3.finishFragment();
                    return;
                }
                r78Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    xj.u0(r78Var3.getParentActivity(), fg6.M0(2131743417, null), true);
                    return;
                } else {
                    r78Var3.P1(fg6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 7:
                ((m78) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 8:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
            case 9:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        n88 n88Var = pVar.e0;
                        if (n88Var != null) {
                            ul.r(n88Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    vw3 vw3Var = pVar.T;
                    try {
                        vw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ul.C3(2.5f, vw3Var, null);
                    vw3 vw3Var2 = pVar.T;
                    vw3Var2.a.setText("");
                    vw3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = fg6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.L0(fg6.M0(2131689472, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                    return;
                } else {
                    pVar.L0(fg6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 10:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 11:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity != null) {
                    pVar2.b1 = true;
                    pVar2.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar2.c1;
                    boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z3 && (p98Var2 = pVar2.a1) != null) {
                        p98Var2.d(1);
                    }
                    pVar2.i0();
                    if (z3 && (p98Var = pVar2.a1) != null) {
                        p98Var.d(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    int i17 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = ijc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (i17 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str2 = M0.title;
                    }
                    long e0 = pVar2.e0();
                    if (z3) {
                        if (!z && !z2) {
                            i5 = 2131624224;
                        } else {
                            i5 = 2131624223;
                        }
                    } else {
                        i5 = 2131624118;
                    }
                    int i18 = i5;
                    if (!z3) {
                        M02 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744691;
                        } else if (z) {
                            i6 = 2131744699;
                        } else {
                            i6 = 2131744758;
                        }
                        M02 = fg6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = fg6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = fg6.K(str, (int) e0, ',', str2);
                        }
                    } else {
                        a0 = fg6.a0(null, null, 2131747076, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder U2 = ul.U2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        h41 b0 = h41.b0(S);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, U2, fg6.M0(2131743146, null), new h47((byte) 2, f0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, U2);
                            } else {
                                Q = b0.Q(i18, 36, U2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            i93 i93Var = new i93(pVar2, Q, z, messageArr, (byte) 4);
                            d31 d31Var = Q.e;
                            if (d31Var != null) {
                                d31Var.setOnClickListener(i93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                mkc mkcVar = pVar3.e1;
                if (mkcVar != null) {
                    mkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                yy2 yy2Var = pVar3.r;
                if (yy2Var != null) {
                    yy2Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new gw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str8 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str8;
                    webView2.loadUrl(str8);
                }
                pVar3.b1 = true;
                pVar3.g1 = 3;
                p98 p98Var3 = pVar3.a1;
                if (p98Var3 != null) {
                    p98Var3.d(3);
                    return;
                }
                return;
            case 13:
                wa8 wa8Var = (wa8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i9 < size5) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    qh7 messagesController = wa8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    wa8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj, new dc7(messagesController, (byte) 26));
                }
                return;
            case 14:
                dd8 dd8Var = (dd8) this.b;
                uk5 uk5Var = (uk5) this.c;
                dd8Var.removeView(uk5Var);
                if (dd8Var.D1 == uk5Var) {
                    dd8Var.D1 = null;
                    return;
                }
                return;
            case 15:
                dd8 dd8Var2 = (dd8) this.b;
                kjb D = kjb.D((Activity) this.c, dd8Var2.c2);
                f40 f40Var = dd8Var2.m2;
                if (f40Var != null && (ckbVar = (ckb) f40Var.c) != null) {
                    j = ckbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f = dd8Var2.o1.f();
                TL_stories.StoryItem storyItem = dd8Var2.o1.a;
                ufb ufbVar = new ufb();
                ufbVar.n = true;
                ufbVar.t = storyItem.media;
                int i19 = ufbVar.a;
                ufbVar.q = qh7.s1(i19).y1(storyItem.dialogId);
                ufbVar.r = storyItem.id;
                ufbVar.s = storyItem.caption;
                ufbVar.L = f;
                ufbVar.M = false;
                ufbVar.k0 = 720;
                ufbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    ufbVar.K = false;
                    if (f != null) {
                        ufbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    ufbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i20);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    ufbVar.k0 = documentAttribute.w;
                                    ufbVar.l0 = documentAttribute.h;
                                    ufbVar.i = documentAttribute.duration;
                                } else {
                                    i20++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str9 = storyItem.firstFramePath;
                        if (str9 != null) {
                            ufbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i21 = 0; i21 < storyItem.media.document.thumbs.size(); i21++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i21);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    ufbVar.O = rr5.B(null, photoSize.bytes);
                                } else {
                                    df4.H(i19);
                                    File L = df4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        ufbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                ufbVar.z();
                ufbVar.e(storyItem);
                djb d = fjb.d(dd8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i22 = D.c;
                if (!D.d) {
                    if (qh7.s1(i22).x2()) {
                        i5.b(i22);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (jjbVar = D.n) != null && jjbVar.getParent() == null) {
                            ul.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = ufbVar;
                        qhb.a(i22, ufbVar);
                        ufb ufbVar2 = D.L1;
                        if (ufbVar2 != null && ufbVar2.K) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        D.P1 = i7;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            Point point = ul.q;
                            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
                            D.H = ul.M(8.0f);
                        }
                        D.r.c();
                        xib xibVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        xibVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        ul.g2(D.b);
                        ufb ufbVar3 = D.L1;
                        if (ufbVar3 != null) {
                            D.d1.setText(ufbVar3.C0);
                        }
                        D.K(new thb(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new kb8(dd8Var2, (byte) 12);
                D.S = new l65(dd8Var2, D, (byte) 1);
                return;
            case 16:
                ((ujb) ((yc8) this.b).x.q1).h(new tr8(((dkb) this.c).f, 14, false));
                return;
            case 17:
                ((lg8) this.b).s((Bitmap) this.c);
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                gi5.U0(photoViewer.F, photoViewer.l4, (b83) this.c, null);
                return;
            case 19:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ki8 ki8Var = (ki8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (ki8Var.getWindow() != null) {
                    ki8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ts1Var = gw1Var.a0) != null) {
                        ts1Var.M0(false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                ((jcc) this.b).a((Bitmap) this.c);
                return;
            case 21:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                yi8 yi8Var = (yi8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                yi8Var.e.h();
                yi8Var.c.postRunnable(new hl6((byte) 1));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 22:
                ym ymVar = (ym) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList2 = ymVar.h;
                vm vmVar = ymVar.n;
                if (vmVar != null) {
                    arrayList2.add(vmVar);
                }
                vm vmVar2 = ymVar.r;
                if (vmVar2 != null) {
                    arrayList2.add(vmVar2);
                }
                vm vmVar3 = ymVar.s;
                if (vmVar3 != null) {
                    arrayList2.add(vmVar3);
                }
                ymVar.n = new vm(bitmap);
                ymVar.r = null;
                ymVar.s = null;
                ymVar.t();
                return;
            case 23:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((ni8) this.b).c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                rj8 rj8Var = photoViewer4.F2;
                if (rj8Var != null) {
                    rj8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 24:
                ui8 ui8Var = (ui8) this.b;
                inc incVar = (inc) this.c;
                if (incVar.U() > 0 && incVar.S() >= incVar.U() - 590) {
                    ui8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 25:
                s sVar = (s) this.b;
                yi8 yi8Var2 = (yi8) this.c;
                yi8Var2.e.h();
                yi8Var2.c.postRunnable(new hl6((byte) 1));
                try {
                    sVar.b.f0.removeView(yi8Var2);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 26:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 27:
                xj8 xj8Var = (xj8) this.c;
                ((v) this.b).r.r4 = false;
                if (!xj8Var.s) {
                    xj8Var.a.v0(false, true);
                    return;
                }
                return;
            case 28:
                Runnable runnable2 = (Runnable) this.c;
                if (((oi8) this.b).b.o4 == runnable2) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                hl8 hl8Var = (hl8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (hl8Var.a == surfaceTexture && hl8Var.getSurfaceTexture() == null) {
                    hl8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
        }
    }
}
