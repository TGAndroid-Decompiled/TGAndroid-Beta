package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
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
public final class m38 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public m38(Object obj, Object obj2, byte b) {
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
        e41 Q;
        String str;
        la8 la8Var;
        la8 la8Var2;
        long j;
        int i7;
        int i8;
        akb akbVar;
        tkb tkbVar;
        ws1 ws1Var;
        String str2 = "";
        int i9 = 0;
        switch (this.a) {
            case 0:
                m48 m48Var = (m48) this.b;
                View view = (View) this.c;
                if (view instanceof p64) {
                    p64 p64Var = (p64) view;
                    p64Var.m();
                    m48Var.x0(p64Var, true);
                    return;
                }
                return;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, jh6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                x48 x48Var = (x48) this.b;
                x48Var.v = true;
                RectF f = x48Var.f();
                Object obj = x48Var.a.b;
                x48Var.w = new ny((ByteBuffer) x48Var.h(x48Var.f(), true, false, false).c, 0, f);
                x48Var.a(false);
                ((ei9) this.c).run();
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                nm2[] nm2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = nm2VarArr.length;
                while (i9 < length) {
                    nm2VarArr[i9].E(0.0f);
                    i9++;
                }
                runnable.run();
                return;
            case 4:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((z58) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747311;
                } else {
                    i = 2131747312;
                }
                c8Var.setText(jh6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232286;
                } else {
                    i2 = 2131232304;
                }
                c8Var.setIcon(i2);
                passcodeActivity.y0();
                if (passcodeActivity.r0()) {
                    passcodeActivity.h.setInputType(524417);
                    am.W3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 5:
                ((PasskeysActivity) this.b).a0((TL_account.Passkey) this.c);
                return;
            case 6:
                ((qkc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 7:
                m88 m88Var = (m88) this.b;
                rn7 rn7Var = (rn7) this.c;
                int[] iArr = m88Var.y;
                byte b = rn7Var.a;
                if (b == 2) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = m88Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) m88Var.H.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    m88Var.G = tL_secureRequiredType;
                                    m88Var.U1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = m88Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    m88Var.G = tL_secureRequiredType2;
                                    m88Var.U1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = m88Var.H.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    m88Var.G = tL_secureRequiredType3;
                                    m88Var.U1();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(m88Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = m88Var.H.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                m88Var.G = tL_secureRequiredType4;
                                m88Var.U1();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.b)) {
                    m88Var.Z[0].setText(rn7Var.b);
                }
                if (!TextUtils.isEmpty(rn7Var.d)) {
                    m88Var.Z[1].setText(rn7Var.d);
                }
                if (!TextUtils.isEmpty(rn7Var.c)) {
                    m88Var.Z[2].setText(rn7Var.c);
                }
                if (!TextUtils.isEmpty(rn7Var.e)) {
                    m88Var.Z[7].setText(rn7Var.e);
                }
                int i14 = rn7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            m88Var.x = "female";
                            m88Var.Z[4].setText(jh6.M0(2131747227, null));
                        }
                    } else {
                        m88Var.x = "male";
                        m88Var.Z[4].setText(jh6.M0(2131747166, null));
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.m)) {
                    String str3 = rn7Var.m;
                    m88Var.s = str3;
                    String str4 = (String) m88Var.Z0.get(str3);
                    if (str4 != null) {
                        m88Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.l)) {
                    String str5 = rn7Var.l;
                    m88Var.w = str5;
                    String str6 = (String) m88Var.Z0.get(str5);
                    if (str6 != null) {
                        m88Var.Z[6].setText(str6);
                    }
                }
                int i15 = rn7Var.k;
                if (i15 > 0 && rn7Var.j > 0 && rn7Var.i > 0) {
                    m88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(rn7Var.j), Integer.valueOf(rn7Var.i)));
                }
                int i16 = rn7Var.h;
                if (i16 > 0 && (i3 = rn7Var.g) > 0 && (i4 = rn7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    m88Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(rn7Var.g), Integer.valueOf(rn7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                m88Var.Z[8].setText(jh6.M0(2131747152, null));
                return;
            case 8:
                m88 m88Var2 = (m88) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    m88Var2.K = password;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        ck.u0(m88Var2.getParentActivity(), jh6.M0(2131743394, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.g0(m88Var2.K);
                    m88Var2.W1();
                    if (m88Var2.a0[0].getVisibility() == 0) {
                        m88Var2.Z[0].requestFocus();
                        am.H3(m88Var2.Z[0]);
                    }
                    if (m88Var2.O0 == 1) {
                        m88Var2.F1(true);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                m88 m88Var3 = (m88) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    m88Var3.g1 = true;
                    m88Var3.O0(true);
                    m88Var3.finishFragment();
                    return;
                }
                m88Var3.R1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ck.u0(m88Var3.getParentActivity(), jh6.M0(2131743394, null), true);
                    return;
                } else {
                    m88Var3.Q1(jh6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 10:
                ((h88) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 11:
                ((p) this.b).K0(false);
                ((View) this.c).callOnClick();
                return;
            case 12:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.O0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        i98 i98Var = pVar.e0;
                        if (i98Var != null) {
                            am.r(i98Var);
                            pVar.e0 = null;
                        }
                        pVar.j0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    xw3 xw3Var = pVar.T;
                    try {
                        xw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    am.D3(2.5f, xw3Var, null);
                    xw3 xw3Var2 = pVar.T;
                    xw3Var2.a.setText("");
                    xw3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = jh6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.M0(jh6.M0(2131689472, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    pVar.M0(jh6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 13:
                ((p) this.b).w0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 14:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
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
                    if (!z3 && (la8Var2 = pVar2.a1) != null) {
                        la8Var2.d(1);
                    }
                    pVar2.j0();
                    if (z3 && (la8Var = pVar2.a1) != null) {
                        la8Var.d(pVar2.g1);
                    }
                    long g0 = pVar2.g0();
                    int i17 = (g0 > 0L ? 1 : (g0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = rjc.l(pVar2.getMessagesController().X1(Long.valueOf(g0)));
                    } else if (i17 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                        str2 = M0.title;
                    }
                    long f0 = pVar2.f0();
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
                            i6 = 2131744668;
                        } else if (z) {
                            i6 = 2131744676;
                        } else {
                            i6 = 2131744735;
                        }
                        M02 = jh6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = jh6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = jh6.K(str, (int) f0, ',', str2);
                        }
                    } else {
                        a0 = jh6.a0(null, null, 2131747059, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder V2 = am.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, V2, jh6.M0(2131743123, null), new z47((byte) 2, g0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, V2);
                            } else {
                                Q = b0.Q(i18, 36, V2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            l93 l93Var = new l93(pVar2, Q, z, messageArr, (byte) 4);
                            i31 i31Var = Q.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(l93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                xkc xkcVar = pVar3.e1;
                if (xkcVar != null) {
                    xkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.K0(false);
                pVar3.A0 = true;
                pVar3.O0(true, true);
                az2 az2Var = pVar3.r;
                if (az2Var != null) {
                    az2Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new jw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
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
                la8 la8Var3 = pVar3.a1;
                if (la8Var3 != null) {
                    la8Var3.d(3);
                    return;
                }
                return;
            case 16:
                sb8 sb8Var = (sb8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i9 < size5) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    li7 messagesController = sb8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    sb8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new wc7(messagesController, (byte) 26));
                }
                return;
            case 17:
                zd8 zd8Var = (zd8) this.b;
                xl5 xl5Var = (xl5) this.c;
                zd8Var.removeView(xl5Var);
                if (zd8Var.D1 == xl5Var) {
                    zd8Var.D1 = null;
                    return;
                }
                return;
            case 18:
                zd8 zd8Var2 = (zd8) this.b;
                bkb D = bkb.D((Activity) this.c, zd8Var2.c2);
                k40 k40Var = zd8Var2.m2;
                if (k40Var != null && (tkbVar = (tkb) k40Var.c) != null) {
                    j = tkbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f2 = zd8Var2.o1.f();
                TL_stories.StoryItem storyItem = zd8Var2.o1.a;
                kgb kgbVar = new kgb();
                kgbVar.n = true;
                kgbVar.t = storyItem.media;
                int i19 = kgbVar.a;
                kgbVar.q = li7.s1(i19).y1(storyItem.dialogId);
                kgbVar.r = storyItem.id;
                kgbVar.s = storyItem.caption;
                kgbVar.L = f2;
                kgbVar.M = false;
                kgbVar.k0 = 720;
                kgbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    kgbVar.K = false;
                    if (f2 != null) {
                        kgbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    kgbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i20);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    kgbVar.k0 = documentAttribute.w;
                                    kgbVar.l0 = documentAttribute.h;
                                    kgbVar.i = documentAttribute.duration;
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
                            kgbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i21 = 0; i21 < storyItem.media.document.thumbs.size(); i21++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i21);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    kgbVar.O = us5.B(null, photoSize.bytes);
                                } else {
                                    gf4.H(i19);
                                    File L = gf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        kgbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                kgbVar.z();
                kgbVar.e(storyItem);
                ujb d = wjb.d(zd8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i22 = D.c;
                if (!D.d) {
                    if (li7.s1(i22).x2()) {
                        i5.b(i22);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (akbVar = D.n) != null && akbVar.getParent() == null) {
                            am.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = kgbVar;
                        gib.a(i22, kgbVar);
                        kgb kgbVar2 = D.L1;
                        if (kgbVar2 != null && kgbVar2.K) {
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
                            Point point = am.q;
                            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
                            D.H = am.M(8.0f);
                        }
                        D.r.c();
                        ojb ojbVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        ojbVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        am.h2(D.b);
                        kgb kgbVar3 = D.L1;
                        if (kgbVar3 != null) {
                            D.d1.setText(kgbVar3.C0);
                        }
                        D.K(new jib(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new gc8(zd8Var2, (byte) 12);
                D.S = new p75(zd8Var2, D, (byte) 1);
                return;
            case 19:
                ((lkb) ((ud8) this.b).x.q1).h(new os8(((ukb) this.c).f, 14, false));
                return;
            case 20:
                ((hh8) this.b).s((Bitmap) this.c);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                jj5.U0(photoViewer.F, photoViewer.l4, (e83) this.c, null);
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                gj8 gj8Var = (gj8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (gj8Var.getWindow() != null) {
                    gj8Var.r0(true);
                    hw1 hw1Var = photoViewer2.k4;
                    if (hw1Var != null && (ws1Var = hw1Var.a0) != null) {
                        ws1Var.M0(false);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                ((xcc) this.b).a((Bitmap) this.c);
                return;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                uj8 uj8Var = (uj8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                uj8Var.e.h();
                uj8Var.c.postRunnable(new km6((byte) 2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 25:
                en enVar = (en) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = enVar.h;
                bn bnVar = enVar.n;
                if (bnVar != null) {
                    arrayList2.add(bnVar);
                }
                bn bnVar2 = enVar.r;
                if (bnVar2 != null) {
                    arrayList2.add(bnVar2);
                }
                bn bnVar3 = enVar.s;
                if (bnVar3 != null) {
                    arrayList2.add(bnVar3);
                }
                enVar.n = new bn(bitmap);
                enVar.r = null;
                enVar.s = null;
                enVar.t();
                return;
            case 26:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((jj8) this.b).c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                pk8 pk8Var = photoViewer4.F2;
                if (pk8Var != null) {
                    pk8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 27:
                qj8 qj8Var = (qj8) this.b;
                tnc tncVar = (tnc) this.c;
                if (tncVar.U() > 0 && tncVar.S() >= tncVar.U() - 590) {
                    qj8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 28:
                s sVar = (s) this.b;
                uj8 uj8Var2 = (uj8) this.c;
                uj8Var2.e.h();
                uj8Var2.c.postRunnable(new km6((byte) 2));
                try {
                    sVar.b.f0.removeView(uj8Var2);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
        }
    }
}
