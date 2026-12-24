package defpackage;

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
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class b08 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public b08(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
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
        b41 Q;
        String str;
        id8 id8Var;
        id8 id8Var2;
        long j2;
        int i7;
        int i8;
        wnb wnbVar;
        pob pobVar;
        ps1 ps1Var;
        String str2 = "";
        int i9 = 0;
        switch (this.a) {
            case 0:
                ((ry0[]) this.b)[0] = null;
                h08.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 1:
                fc7 fc7Var = (fc7) this.c;
                da2 da2Var = ((u08) this.b).a;
                if (da2Var.getMessageObject() == fc7Var) {
                    da2Var.d0(fc7Var, true);
                    da2Var.requestLayout();
                    return;
                }
                return;
            case 2:
                j41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 3:
                y08 y08Var = (y08) this.b;
                bs6 bs6Var = (bs6) this.c;
                y08Var.c = bs6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(bs6Var.b);
                sb.append(", ");
                y08Var.e = nu9.l(sb, ((long[]) bs6Var.d).length, " packs");
                y08Var.Z();
                return;
            case 4:
                y08 y08Var2 = (y08) this.b;
                File[] listFiles = ((fs6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    j = 0;
                    while (i9 < length) {
                        File file = listFiles[i9];
                        if (file.getName().endsWith(".bin") || file.getName().contains(".mask")) {
                            file.delete();
                            j = file.length() + j;
                        }
                        i9++;
                    }
                } else {
                    j = 0;
                }
                bm.g3(new hu(y08Var2, j, (byte) 23));
                return;
            case 5:
                ((y38) this.b).Z(((ykc) this.c).d);
                return;
            case 6:
                l78 l78Var = (l78) this.b;
                View view = (View) this.c;
                if (view instanceof e74) {
                    e74 e74Var = (e74) view;
                    e74Var.m();
                    l78Var.x0(e74Var, true);
                    return;
                }
                return;
            case 7:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, wi6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 8:
                v78 v78Var = (v78) this.b;
                v78Var.v = true;
                RectF f = v78Var.f();
                Object obj = v78Var.a.b;
                v78Var.w = new oy((ByteBuffer) v78Var.h(v78Var.f(), true, false, false).c, 0, f);
                v78Var.a(false);
                ((hl9) this.c).run();
                return;
            case 9:
                Runnable runnable = (Runnable) this.c;
                ym2[] ym2VarArr = ((PasscodeActivity) this.b).n.f;
                int length2 = ym2VarArr.length;
                while (i9 < length2) {
                    ym2VarArr[i9].E(0.0f);
                    i9++;
                }
                runnable.run();
                return;
            case 10:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((x88) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747246;
                } else {
                    i = 2131747247;
                }
                c8Var.setText(wi6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232290;
                } else {
                    i2 = 2131232308;
                }
                c8Var.setIcon(i2);
                passcodeActivity.y0();
                if (passcodeActivity.r0()) {
                    passcodeActivity.h.setInputType(524417);
                    bm.X3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 11:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 12:
                ((vpc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 13:
                jb8 jb8Var = (jb8) this.b;
                wp7 wp7Var = (wp7) this.c;
                int[] iArr = jb8Var.y;
                byte b = wp7Var.a;
                if (b == 2) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = jb8Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    jb8Var.G = tL_secureRequiredType;
                                    jb8Var.U1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = jb8Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    jb8Var.G = tL_secureRequiredType2;
                                    jb8Var.U1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = jb8Var.H.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    jb8Var.G = tL_secureRequiredType3;
                                    jb8Var.U1();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = jb8Var.H.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                jb8Var.G = tL_secureRequiredType4;
                                jb8Var.U1();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.b)) {
                    jb8Var.Z[0].setText(wp7Var.b);
                }
                if (!TextUtils.isEmpty(wp7Var.d)) {
                    jb8Var.Z[1].setText(wp7Var.d);
                }
                if (!TextUtils.isEmpty(wp7Var.c)) {
                    jb8Var.Z[2].setText(wp7Var.c);
                }
                if (!TextUtils.isEmpty(wp7Var.e)) {
                    jb8Var.Z[7].setText(wp7Var.e);
                }
                int i14 = wp7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            jb8Var.x = "female";
                            jb8Var.Z[4].setText(wi6.M0(2131747162, null));
                        }
                    } else {
                        jb8Var.x = "male";
                        jb8Var.Z[4].setText(wi6.M0(2131747101, null));
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.m)) {
                    String str3 = wp7Var.m;
                    jb8Var.s = str3;
                    String str4 = (String) jb8Var.Z0.get(str3);
                    if (str4 != null) {
                        jb8Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.l)) {
                    String str5 = wp7Var.l;
                    jb8Var.w = str5;
                    String str6 = (String) jb8Var.Z0.get(str5);
                    if (str6 != null) {
                        jb8Var.Z[6].setText(str6);
                    }
                }
                int i15 = wp7Var.k;
                if (i15 > 0 && wp7Var.j > 0 && wp7Var.i > 0) {
                    jb8Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(wp7Var.j), Integer.valueOf(wp7Var.i)));
                }
                int i16 = wp7Var.h;
                if (i16 > 0 && (i3 = wp7Var.g) > 0 && (i4 = wp7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    jb8Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(wp7Var.g), Integer.valueOf(wp7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                jb8Var.Z[8].setText(wi6.M0(2131747087, null));
                return;
            case 14:
                jb8 jb8Var2 = (jb8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    jb8Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        dk.u0(jb8Var2.getParentActivity(), wi6.M0(2131743297, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(jb8Var2.K);
                    jb8Var2.W1();
                    if (jb8Var2.a0[0].getVisibility() == 0) {
                        jb8Var2.Z[0].requestFocus();
                        bm.I3(jb8Var2.Z[0]);
                    }
                    if (jb8Var2.O0 == 1) {
                        jb8Var2.F1(true);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                jb8 jb8Var3 = (jb8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    jb8Var3.g1 = true;
                    jb8Var3.O0(true);
                    jb8Var3.finishFragment();
                    return;
                }
                jb8Var3.R1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(jb8Var3.getParentActivity(), wi6.M0(2131743297, null), true);
                    return;
                } else {
                    jb8Var3.Q1(wi6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 16:
                ((eb8) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 17:
                ((p) this.b).K0(false);
                ((View) this.c).callOnClick();
                return;
            case 18:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.O0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        fc8 fc8Var = pVar.e0;
                        if (fc8Var != null) {
                            bm.r(fc8Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    px3 px3Var = pVar.T;
                    try {
                        px3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.E3(2.5f, px3Var, null);
                    px3 px3Var2 = pVar.T;
                    px3Var2.a.setText("");
                    px3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = wi6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.M0(wi6.M0(2131689472, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
                    return;
                } else {
                    pVar.M0(wi6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 19:
                ((p) this.b).w0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 20:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.L1;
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
                    if (!z3 && (id8Var2 = pVar2.a1) != null) {
                        id8Var2.c(1);
                    }
                    pVar2.i0();
                    if (z3 && (id8Var = pVar2.a1) != null) {
                        id8Var.c(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    int i17 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = moc.l(pVar2.getMessagesController().Z1(Long.valueOf(f0)));
                    } else if (i17 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str2 = M0.title;
                    }
                    long e0 = pVar2.e0();
                    if (z3) {
                        if (!z && !z2) {
                            i5 = 2131624225;
                        } else {
                            i5 = 2131624224;
                        }
                    } else {
                        i5 = 2131624119;
                    }
                    int i18 = i5;
                    if (!z3) {
                        M02 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744573;
                        } else if (z) {
                            i6 = 2131744581;
                        } else {
                            i6 = 2131744640;
                        }
                        M02 = wi6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = wi6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = wi6.K(str, (int) e0, ',', str2);
                        }
                    } else {
                        a0 = wi6.a0(null, null, 2131746994, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder W2 = bm.W2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        j41 b0 = j41.b0(T);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, W2, wi6.M0(2131743026, null), new d77((byte) 2, f0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, W2);
                            } else {
                                Q = b0.Q(i18, 36, W2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            u93 u93Var = new u93(pVar2, Q, z, messageArr, (byte) 4);
                            f31 f31Var = Q.e;
                            if (f31Var != null) {
                                f31Var.setOnClickListener(u93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                cqc cqcVar = pVar3.e1;
                if (cqcVar != null) {
                    cqcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.K0(false);
                pVar3.A0 = true;
                pVar3.O0(true, true);
                kz2 kz2Var = pVar3.r;
                if (kz2Var != null) {
                    kz2Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new tw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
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
                id8 id8Var3 = pVar3.a1;
                if (id8Var3 != null) {
                    id8Var3.c(3);
                    return;
                }
                return;
            case 22:
                oe8 oe8Var = (oe8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i9 < size5) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    pk7 messagesController = oe8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    oe8Var.getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj2, new ye7(messagesController, (byte) 27));
                }
                return;
            case 23:
                vg8 vg8Var = (vg8) this.b;
                in5 in5Var = (in5) this.c;
                vg8Var.removeView(in5Var);
                if (vg8Var.E1 == in5Var) {
                    vg8Var.E1 = null;
                    return;
                }
                return;
            case 24:
                vg8 vg8Var2 = (vg8) this.b;
                xnb D = xnb.D((Activity) this.c, vg8Var2.d2);
                k40 k40Var = vg8Var2.n2;
                if (k40Var != null && (pobVar = (pob) k40Var.c) != null) {
                    j2 = pobVar.currentPosition;
                } else {
                    j2 = 0;
                }
                File f2 = vg8Var2.p1.f();
                TL_stories.StoryItem storyItem = vg8Var2.p1.a;
                hkb hkbVar = new hkb();
                hkbVar.n = true;
                hkbVar.t = storyItem.media;
                int i19 = hkbVar.a;
                hkbVar.q = pk7.u1(i19).A1(storyItem.dialogId);
                hkbVar.r = storyItem.id;
                hkbVar.s = storyItem.caption;
                hkbVar.L = f2;
                hkbVar.M = false;
                hkbVar.k0 = 720;
                hkbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    hkbVar.K = false;
                    if (f2 != null) {
                        hkbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    hkbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i20);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    hkbVar.k0 = documentAttribute.w;
                                    hkbVar.l0 = documentAttribute.h;
                                    hkbVar.i = documentAttribute.duration;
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
                            hkbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i21 = 0; i21 < storyItem.media.document.thumbs.size(); i21++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i21);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    hkbVar.O = fu5.B(null, photoSize.bytes);
                                } else {
                                    uf4.I(i19);
                                    File M = uf4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        hkbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                hkbVar.z();
                hkbVar.e(storyItem);
                rnb d = tnb.d(vg8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i22 = D.c;
                if (!D.d) {
                    if (pk7.u1(i22).y2()) {
                        i5.b(i22);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (wnbVar = D.n) != null && wnbVar.getParent() == null) {
                            bm.w3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = hkbVar;
                        dmb.a(i22, hkbVar);
                        hkb hkbVar2 = D.L1;
                        if (hkbVar2 != null && hkbVar2.K) {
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
                        knb knbVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        knbVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.i2(D.b);
                        hkb hkbVar3 = D.L1;
                        if (hkbVar3 != null) {
                            D.d1.setText(hkbVar3.C0);
                        }
                        D.K(new gmb(D, (byte) 19), j2);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new cf8(vg8Var2, (byte) 12);
                D.S = new s85(vg8Var2, D, (byte) 1);
                return;
            case 25:
                ((hob) ((qg8) this.b).x.r1).h(new lv8(((qob) this.c).f, 14, false));
                return;
            case 26:
                ((dk8) this.b).s((Bitmap) this.c);
                return;
            case 27:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                uk5.V0(photoViewer.F, photoViewer.l4, (n83) this.c, null);
                return;
            case 28:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                dm8 dm8Var = (dm8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (dm8Var.getWindow() != null) {
                    dm8Var.s0(true);
                    zv1 zv1Var = photoViewer2.k4;
                    if (zv1Var != null && (ps1Var = zv1Var.b0) != null) {
                        ps1Var.N0(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                ((qhc) this.b).a((Bitmap) this.c);
                return;
        }
    }
}
