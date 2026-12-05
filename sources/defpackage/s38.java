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
import java.nio.ByteBuffer;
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
public final class s38 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public s38(Object obj, Object obj2, byte b) {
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
        u31 Q;
        String str;
        i98 i98Var;
        i98 i98Var2;
        long j;
        int i7;
        int i8;
        ajb ajbVar;
        tjb tjbVar;
        ns1 ns1Var;
        String str2 = "";
        switch (this.a) {
            case 0:
                u38 u38Var = (u38) this.b;
                u38Var.v = true;
                RectF f = u38Var.f();
                Object obj = u38Var.a.b;
                u38Var.w = new ey((ByteBuffer) u38Var.h(u38Var.f(), true, false, false).c, 0, f);
                u38Var.a(false);
                ((zg9) this.c).run();
                return;
            case 1:
                Runnable runnable = (Runnable) this.c;
                for (em2 em2Var : ((PasscodeActivity) this.b).n.f) {
                    em2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 2:
                b8 b8Var = (b8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((w48) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747327;
                } else {
                    i = 2131747328;
                }
                b8Var.setText(ag6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                b8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    pl.V3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 3:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 4:
                ((yjc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 5:
                k78 k78Var = (k78) this.b;
                sm7 sm7Var = (sm7) this.c;
                int[] iArr = k78Var.y;
                byte b = sm7Var.a;
                if (b == 2) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = k78Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) k78Var.H.get(i9);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    k78Var.G = tL_secureRequiredType;
                                    k78Var.T1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = k78Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i10);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    k78Var.G = tL_secureRequiredType2;
                                    k78Var.T1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = k78Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i11);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    k78Var.G = tL_secureRequiredType3;
                                    k78Var.T1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(k78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = k78Var.H.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i12);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                k78Var.G = tL_secureRequiredType4;
                                k78Var.T1();
                            } else {
                                i12++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.b)) {
                    k78Var.Z[0].setText(sm7Var.b);
                }
                if (!TextUtils.isEmpty(sm7Var.d)) {
                    k78Var.Z[1].setText(sm7Var.d);
                }
                if (!TextUtils.isEmpty(sm7Var.c)) {
                    k78Var.Z[2].setText(sm7Var.c);
                }
                if (!TextUtils.isEmpty(sm7Var.e)) {
                    k78Var.Z[7].setText(sm7Var.e);
                }
                int i13 = sm7Var.n;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            k78Var.x = "female";
                            k78Var.Z[4].setText(ag6.M0(2131747243, null));
                        }
                    } else {
                        k78Var.x = "male";
                        k78Var.Z[4].setText(ag6.M0(2131747182, null));
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.m)) {
                    String str3 = sm7Var.m;
                    k78Var.s = str3;
                    String str4 = (String) k78Var.Z0.get(str3);
                    if (str4 != null) {
                        k78Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.l)) {
                    String str5 = sm7Var.l;
                    k78Var.w = str5;
                    String str6 = (String) k78Var.Z0.get(str5);
                    if (str6 != null) {
                        k78Var.Z[6].setText(str6);
                    }
                }
                int i14 = sm7Var.k;
                if (i14 > 0 && sm7Var.j > 0 && sm7Var.i > 0) {
                    k78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i14), Integer.valueOf(sm7Var.j), Integer.valueOf(sm7Var.i)));
                }
                int i15 = sm7Var.h;
                if (i15 > 0 && (i3 = sm7Var.g) > 0 && (i4 = sm7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i15;
                    k78Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(sm7Var.g), Integer.valueOf(sm7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                k78Var.Z[8].setText(ag6.M0(2131747168, null));
                return;
            case 6:
                k78 k78Var2 = (k78) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    k78Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        rj.u0(k78Var2.getParentActivity(), ag6.M0(2131743416, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(k78Var2.K);
                    k78Var2.V1();
                    if (k78Var2.a0[0].getVisibility() == 0) {
                        k78Var2.Z[0].requestFocus();
                        pl.G3(k78Var2.Z[0]);
                    }
                    if (k78Var2.O0 == 1) {
                        k78Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                k78 k78Var3 = (k78) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    k78Var3.g1 = true;
                    k78Var3.N0(true);
                    k78Var3.finishFragment();
                    return;
                }
                k78Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    rj.u0(k78Var3.getParentActivity(), ag6.M0(2131743416, null), true);
                    return;
                } else {
                    k78Var3.P1(ag6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 8:
                ((f78) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 9:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
            case 10:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        g88 g88Var = pVar.e0;
                        if (g88Var != null) {
                            pl.r(g88Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    rw3 rw3Var = pVar.T;
                    try {
                        rw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pl.C3(2.5f, rw3Var, null);
                    rw3 rw3Var2 = pVar.T;
                    rw3Var2.a.setText("");
                    rw3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = ag6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ag6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.L0(ag6.M0(2131689472, null), ag6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pVar.L0(ag6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 11:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 12:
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
                    if (!z3 && (i98Var2 = pVar2.a1) != null) {
                        i98Var2.c(1);
                    }
                    pVar2.i0();
                    if (z3 && (i98Var = pVar2.a1) != null) {
                        i98Var.c(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    int i16 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
                    if (i16 > 0) {
                        str2 = bjc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (i16 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str2 = M0.title;
                    }
                    long e0 = pVar2.e0();
                    if (z3) {
                        if (!z && !z2) {
                            i5 = 2131624223;
                        } else {
                            i5 = 2131624222;
                        }
                    } else {
                        i5 = 2131624117;
                    }
                    int i17 = i5;
                    if (!z3) {
                        M02 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744690;
                        } else if (z) {
                            i6 = 2131744698;
                        } else {
                            i6 = 2131744757;
                        }
                        M02 = ag6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = ag6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = ag6.K(str, (int) e0, ',', str2);
                        }
                    } else {
                        a0 = ag6.a0(null, null, 2131747075, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder U2 = pl.U2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        c41 b0 = c41.b0(S);
                        if (i16 != 0 && M02 != null && !z2) {
                            Q = b0.L(i17, M02, U2, ag6.M0(2131743145, null), new b47((byte) 2, f0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i17, str7, U2);
                            } else {
                                Q = b0.Q(i17, 36, U2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            d93 d93Var = new d93(pVar2, Q, z, messageArr, (byte) 4);
                            y21 y21Var = Q.e;
                            if (y21Var != null) {
                                y21Var.setOnClickListener(d93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                fkc fkcVar = pVar3.e1;
                if (fkcVar != null) {
                    fkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                ty2 ty2Var = pVar3.r;
                if (ty2Var != null) {
                    ty2Var.setVisibility(0);
                }
                s7 s7Var = pVar3.n;
                if (s7Var != null) {
                    s7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new bw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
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
                i98 i98Var3 = pVar3.a1;
                if (i98Var3 != null) {
                    i98Var3.c(3);
                    return;
                }
                return;
            case 14:
                wc8 wc8Var = (wc8) this.b;
                ok5 ok5Var = (ok5) this.c;
                wc8Var.removeView(ok5Var);
                if (wc8Var.X1 == ok5Var) {
                    wc8Var.X1 = null;
                    return;
                }
                return;
            case 15:
                wc8 wc8Var2 = (wc8) this.b;
                bjb D = bjb.D((Activity) this.c, wc8Var2.w2);
                a40 a40Var = wc8Var2.G2;
                if (a40Var != null && (tjbVar = (tjb) a40Var.c) != null) {
                    j = tjbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f2 = wc8Var2.I1.f();
                TL_stories.StoryItem storyItem = wc8Var2.I1.a;
                lfb lfbVar = new lfb();
                lfbVar.n = true;
                lfbVar.t = storyItem.media;
                int i18 = lfbVar.a;
                lfbVar.q = kh7.s1(i18).y1(storyItem.dialogId);
                lfbVar.r = storyItem.id;
                lfbVar.s = storyItem.caption;
                lfbVar.L = f2;
                lfbVar.M = false;
                lfbVar.k0 = 720;
                lfbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    lfbVar.K = false;
                    if (f2 != null) {
                        lfbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    lfbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i19);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    lfbVar.k0 = documentAttribute.w;
                                    lfbVar.l0 = documentAttribute.h;
                                    lfbVar.i = documentAttribute.duration;
                                } else {
                                    i19++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str9 = storyItem.firstFramePath;
                        if (str9 != null) {
                            lfbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i20 = 0; i20 < storyItem.media.document.thumbs.size(); i20++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i20);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    lfbVar.O = kr5.B(null, photoSize.bytes);
                                } else {
                                    ze4.H(i18);
                                    File L = ze4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        lfbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                lfbVar.z();
                lfbVar.e(storyItem);
                uib d = wib.d(wc8Var2.D0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i21 = D.c;
                if (!D.d) {
                    if (kh7.s1(i21).x2()) {
                        i5.b(i21);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (ajbVar = D.n) != null && ajbVar.getParent() == null) {
                            pl.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = lfbVar;
                        hhb.a(i21, lfbVar);
                        lfb lfbVar2 = D.L1;
                        if (lfbVar2 != null && lfbVar2.K) {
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
                            Point point = pl.q;
                            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
                            D.H = pl.M(8.0f);
                        }
                        D.r.c();
                        oib oibVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        oibVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        pl.g2(D.b);
                        lfb lfbVar3 = D.L1;
                        if (lfbVar3 != null) {
                            D.d1.setText(lfbVar3.C0);
                        }
                        D.K(new khb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new db8(wc8Var2, (byte) 12);
                D.S = new f65(wc8Var2, D, (byte) 1);
                return;
            case 16:
                ((ljb) ((rc8) this.b).x.K1).h(new mr8(((ujb) this.c).f, 14, false));
                return;
            case 17:
                ((eg8) this.b).s((Bitmap) this.c);
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                ai5.U0(photoViewer.F, photoViewer.l4, (w73) this.c, null);
                return;
            case 19:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                di8 di8Var = (di8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (di8Var.getWindow() != null) {
                    di8Var.r0(true);
                    bw1 bw1Var = photoViewer2.k4;
                    if (bw1Var != null && (ns1Var = bw1Var.a0) != null) {
                        ns1Var.M0(false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                ((dcc) this.b).a((Bitmap) this.c);
                return;
            case 21:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                qi8 qi8Var = (qi8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                qi8Var.e.h();
                qi8Var.c.postRunnable(new cl6((byte) 1));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 22:
                tm tmVar = (tm) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = tmVar.h;
                qm qmVar = tmVar.n;
                if (qmVar != null) {
                    arrayList.add(qmVar);
                }
                qm qmVar2 = tmVar.r;
                if (qmVar2 != null) {
                    arrayList.add(qmVar2);
                }
                qm qmVar3 = tmVar.s;
                if (qmVar3 != null) {
                    arrayList.add(qmVar3);
                }
                tmVar.n = new qm(bitmap);
                tmVar.r = null;
                tmVar.s = null;
                tmVar.t();
                return;
            case 23:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((fi8) this.b).c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                jj8 jj8Var = photoViewer4.F2;
                if (jj8Var != null) {
                    jj8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 24:
                mi8 mi8Var = (mi8) this.b;
                bnc bncVar = (bnc) this.c;
                if (bncVar.U() > 0 && bncVar.S() >= bncVar.U() - 590) {
                    mi8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 25:
                s sVar = (s) this.b;
                qi8 qi8Var2 = (qi8) this.c;
                qi8Var2.e.h();
                qi8Var2.c.postRunnable(new cl6((byte) 1));
                try {
                    sVar.b.f0.removeView(qi8Var2);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 26:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 27:
                pj8 pj8Var = (pj8) this.c;
                ((v) this.b).r.r4 = false;
                if (!pj8Var.s) {
                    pj8Var.a.v0(false, true);
                    return;
                }
                return;
            case 28:
                Runnable runnable2 = (Runnable) this.c;
                if (((gi8) this.b).b.o4 == runnable2) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                al8 al8Var = (al8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (al8Var.a == surfaceTexture && al8Var.getSurfaceTexture() == null) {
                    al8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
        }
    }
}
