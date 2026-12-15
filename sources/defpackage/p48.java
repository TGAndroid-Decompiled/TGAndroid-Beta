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
public final class p48 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public p48(Object obj, Object obj2, byte b) {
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
        nb8 nb8Var;
        nb8 nb8Var2;
        long j;
        int i7;
        int i8;
        mlb mlbVar;
        fmb fmbVar;
        ws1 ws1Var;
        String str2 = "";
        int i9 = 0;
        switch (this.a) {
            case 0:
                o58 o58Var = (o58) this.b;
                View view = (View) this.c;
                if (view instanceof e74) {
                    e74 e74Var = (e74) view;
                    e74Var.m();
                    o58Var.x0(e74Var, true);
                    return;
                }
                return;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, fi6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                y58 y58Var = (y58) this.b;
                y58Var.v = true;
                RectF f = y58Var.f();
                Object obj = y58Var.a.b;
                y58Var.w = new oy((ByteBuffer) y58Var.h(y58Var.f(), true, false, false).c, 0, f);
                y58Var.a(false);
                ((gj9) this.c).run();
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                zm2[] zm2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = zm2VarArr.length;
                while (i9 < length) {
                    zm2VarArr[i9].E(0.0f);
                    i9++;
                }
                runnable.run();
                return;
            case 4:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((a78) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747295;
                } else {
                    i = 2131747296;
                }
                c8Var.setText(fi6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232286;
                } else {
                    i2 = 2131232304;
                }
                c8Var.setIcon(i2);
                passcodeActivity.y0();
                if (passcodeActivity.r0()) {
                    passcodeActivity.h.setInputType(524417);
                    bm.W3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 5:
                ((PasskeysActivity) this.b).a0((TL_account.Passkey) this.c);
                return;
            case 6:
                ((jmc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 7:
                o98 o98Var = (o98) this.b;
                oo7 oo7Var = (oo7) this.c;
                int[] iArr = o98Var.y;
                byte b = oo7Var.a;
                if (b == 2) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = o98Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) o98Var.H.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    o98Var.G = tL_secureRequiredType;
                                    o98Var.U1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = o98Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    o98Var.G = tL_secureRequiredType2;
                                    o98Var.U1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = o98Var.H.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    o98Var.G = tL_secureRequiredType3;
                                    o98Var.U1();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(o98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = o98Var.H.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                o98Var.G = tL_secureRequiredType4;
                                o98Var.U1();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.b)) {
                    o98Var.Z[0].setText(oo7Var.b);
                }
                if (!TextUtils.isEmpty(oo7Var.d)) {
                    o98Var.Z[1].setText(oo7Var.d);
                }
                if (!TextUtils.isEmpty(oo7Var.c)) {
                    o98Var.Z[2].setText(oo7Var.c);
                }
                if (!TextUtils.isEmpty(oo7Var.e)) {
                    o98Var.Z[7].setText(oo7Var.e);
                }
                int i14 = oo7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            o98Var.x = "female";
                            o98Var.Z[4].setText(fi6.M0(2131747211, null));
                        }
                    } else {
                        o98Var.x = "male";
                        o98Var.Z[4].setText(fi6.M0(2131747150, null));
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.m)) {
                    String str3 = oo7Var.m;
                    o98Var.s = str3;
                    String str4 = (String) o98Var.Z0.get(str3);
                    if (str4 != null) {
                        o98Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.l)) {
                    String str5 = oo7Var.l;
                    o98Var.w = str5;
                    String str6 = (String) o98Var.Z0.get(str5);
                    if (str6 != null) {
                        o98Var.Z[6].setText(str6);
                    }
                }
                int i15 = oo7Var.k;
                if (i15 > 0 && oo7Var.j > 0 && oo7Var.i > 0) {
                    o98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(oo7Var.j), Integer.valueOf(oo7Var.i)));
                }
                int i16 = oo7Var.h;
                if (i16 > 0 && (i3 = oo7Var.g) > 0 && (i4 = oo7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    o98Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(oo7Var.g), Integer.valueOf(oo7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                o98Var.Z[8].setText(fi6.M0(2131747136, null));
                return;
            case 8:
                o98 o98Var2 = (o98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    o98Var2.K = password;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(o98Var2.getParentActivity(), fi6.M0(2131743378, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.g0(o98Var2.K);
                    o98Var2.W1();
                    if (o98Var2.a0[0].getVisibility() == 0) {
                        o98Var2.Z[0].requestFocus();
                        bm.H3(o98Var2.Z[0]);
                    }
                    if (o98Var2.O0 == 1) {
                        o98Var2.F1(true);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                o98 o98Var3 = (o98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    o98Var3.g1 = true;
                    o98Var3.O0(true);
                    o98Var3.finishFragment();
                    return;
                }
                o98Var3.R1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(o98Var3.getParentActivity(), fi6.M0(2131743378, null), true);
                    return;
                } else {
                    o98Var3.Q1(fi6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 10:
                ((j98) this.b).a.L = ((TLRPC.TL_error) this.c).text;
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
                        ka8 ka8Var = pVar.e0;
                        if (ka8Var != null) {
                            bm.r(ka8Var);
                            pVar.e0 = null;
                        }
                        pVar.j0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    lx3 lx3Var = pVar.T;
                    try {
                        lx3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(2.5f, lx3Var, null);
                    lx3 lx3Var2 = pVar.T;
                    lx3Var2.a.setText("");
                    lx3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = fi6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.M0(fi6.M0(2131689472, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    pVar.M0(fi6.M0(2131689472, null), tL_error2.text);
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
                    if (!z3 && (nb8Var2 = pVar2.a1) != null) {
                        nb8Var2.c(1);
                    }
                    pVar2.j0();
                    if (z3 && (nb8Var = pVar2.a1) != null) {
                        nb8Var.c(pVar2.g1);
                    }
                    long g0 = pVar2.g0();
                    int i17 = (g0 > 0L ? 1 : (g0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = klc.l(pVar2.getMessagesController().X1(Long.valueOf(g0)));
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
                            i6 = 2131744652;
                        } else if (z) {
                            i6 = 2131744660;
                        } else {
                            i6 = 2131744719;
                        }
                        M02 = fi6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = fi6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = fi6.K(str, (int) f0, ',', str2);
                        }
                    } else {
                        a0 = fi6.a0(null, null, 2131747043, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, V2, fi6.M0(2131743107, null), new u57((byte) 2, g0));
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
                            z93 z93Var = new z93(pVar2, Q, z, messageArr, (byte) 4);
                            i31 i31Var = Q.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(z93Var);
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
                qmc qmcVar = pVar3.e1;
                if (qmcVar != null) {
                    qmcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.K0(false);
                pVar3.A0 = true;
                pVar3.O0(true, true);
                nz2 nz2Var = pVar3.r;
                if (nz2Var != null) {
                    nz2Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new ww2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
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
                nb8 nb8Var3 = pVar3.a1;
                if (nb8Var3 != null) {
                    nb8Var3.c(3);
                    return;
                }
                return;
            case 16:
                uc8 uc8Var = (uc8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i9 < size5) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    ij7 messagesController = uc8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    uc8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new td7(messagesController, (byte) 26));
                }
                return;
            case 17:
                bf8 bf8Var = (bf8) this.b;
                sm5 sm5Var = (sm5) this.c;
                bf8Var.removeView(sm5Var);
                if (bf8Var.E1 == sm5Var) {
                    bf8Var.E1 = null;
                    return;
                }
                return;
            case 18:
                bf8 bf8Var2 = (bf8) this.b;
                nlb D = nlb.D((Activity) this.c, bf8Var2.d2);
                k40 k40Var = bf8Var2.n2;
                if (k40Var != null && (fmbVar = (fmb) k40Var.c) != null) {
                    j = fmbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f2 = bf8Var2.p1.f();
                TL_stories.StoryItem storyItem = bf8Var2.p1.a;
                whb whbVar = new whb();
                whbVar.n = true;
                whbVar.t = storyItem.media;
                int i19 = whbVar.a;
                whbVar.q = ij7.s1(i19).y1(storyItem.dialogId);
                whbVar.r = storyItem.id;
                whbVar.s = storyItem.caption;
                whbVar.L = f2;
                whbVar.M = false;
                whbVar.k0 = 720;
                whbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    whbVar.K = false;
                    if (f2 != null) {
                        whbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    whbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i20);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    whbVar.k0 = documentAttribute.w;
                                    whbVar.l0 = documentAttribute.h;
                                    whbVar.i = documentAttribute.duration;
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
                            whbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i21 = 0; i21 < storyItem.media.document.thumbs.size(); i21++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i21);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    whbVar.O = pt5.B(null, photoSize.bytes);
                                } else {
                                    uf4.H(i19);
                                    File L = uf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        whbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                whbVar.z();
                whbVar.e(storyItem);
                glb d = ilb.d(bf8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i22 = D.c;
                if (!D.d) {
                    if (ij7.s1(i22).x2()) {
                        i5.b(i22);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (mlbVar = D.n) != null && mlbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = whbVar;
                        tjb.a(i22, whbVar);
                        whb whbVar2 = D.L1;
                        if (whbVar2 != null && whbVar2.K) {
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
                            Point point = bm.q;
                            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                        }
                        D.r.c();
                        alb albVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        albVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        whb whbVar3 = D.L1;
                        if (whbVar3 != null) {
                            D.d1.setText(whbVar3.C0);
                        }
                        D.K(new wjb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new id8(bf8Var2, (byte) 12);
                D.S = new f85(bf8Var2, D, (byte) 1);
                return;
            case 19:
                ((xlb) ((we8) this.b).x.r1).h(new ot8(((gmb) this.c).f, 14, false));
                return;
            case 20:
                ((ii8) this.b).s((Bitmap) this.c);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                ek5.U0(photoViewer.F, photoViewer.l4, (s83) this.c, null);
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                hk8 hk8Var = (hk8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (hk8Var.getWindow() != null) {
                    hk8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                        ws1Var.M0(false);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                ((qec) this.b).a((Bitmap) this.c);
                return;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                uk8 uk8Var = (uk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                uk8Var.e.h();
                uk8Var.c.postRunnable(new in6((byte) 1));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 25:
                fn fnVar = (fn) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = fnVar.h;
                cn cnVar = fnVar.n;
                if (cnVar != null) {
                    arrayList2.add(cnVar);
                }
                cn cnVar2 = fnVar.r;
                if (cnVar2 != null) {
                    arrayList2.add(cnVar2);
                }
                cn cnVar3 = fnVar.s;
                if (cnVar3 != null) {
                    arrayList2.add(cnVar3);
                }
                fnVar.n = new cn(bitmap);
                fnVar.r = null;
                fnVar.s = null;
                fnVar.t();
                return;
            case 26:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((jk8) this.b).c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                pl8 pl8Var = photoViewer4.F2;
                if (pl8Var != null) {
                    pl8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 27:
                qk8 qk8Var = (qk8) this.b;
                mpc mpcVar = (mpc) this.c;
                if (mpcVar.U() > 0 && mpcVar.S() >= mpcVar.U() - 590) {
                    qk8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 28:
                s sVar = (s) this.b;
                uk8 uk8Var2 = (uk8) this.c;
                uk8Var2.e.h();
                uk8Var2.c.postRunnable(new in6((byte) 1));
                try {
                    sVar.b.f0.removeView(uk8Var2);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
        }
    }
}
