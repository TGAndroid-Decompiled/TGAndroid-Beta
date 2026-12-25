package defpackage;

import android.hardware.Camera;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public final class j37 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public j37(h03 h03Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = h03Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        int i2;
        boolean z4;
        ?? r2;
        boolean z5;
        int i3;
        String lowerCase;
        String lowerCase2;
        String str2;
        String str3;
        ArrayList arrayList;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                i57 i57Var = (i57) this.c;
                boolean z7 = this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                ArrayList arrayList3 = (ArrayList) this.h;
                jv6 jv6Var = (jv6) this.n;
                jv6 jv6Var2 = (jv6) this.r;
                i57Var.getMessagesController().p4((ArrayList) this.d, z7);
                i57Var.getMessagesController().i4((ArrayList) this.e, z7);
                int size = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i4);
                    if ((qh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = i57Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList3.add(new qh7(i7, message, jv6Var, jv6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                cn.g3(new u37(i57Var, arrayList3, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                h03 h03Var = (h03) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList4 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                h03Var.d0 = (HashMap) this.e;
                h03Var.c0 = (HashMap) this.f;
                h03Var.e = false;
                h03Var.r = true;
                if (z8) {
                    h03Var.h = true;
                }
                if (!h03Var.x.isEmpty() && h03Var.h) {
                    h03Var.c(h03Var.x, null, null, null);
                    h03Var.x.clear();
                }
                cn.g3(new uz2(h03Var, hashMap, arrayList4, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new mz2(h03Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                d81 d81Var = (d81) this.c;
                c cVar = (c) this.d;
                bh5 bh5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                wg5 wg5Var = (wg5) this.f;
                TextView textView = (TextView) this.h;
                yg0 yg0Var = (yg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    d81Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || d81Var.U) ? false : false);
                    return;
                }
                ArrayList arrayList5 = bh5Var.d;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList5.get(i8);
                        i8++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            wg5Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = wg5Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !wg5Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d81Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(uo6.V(null, null, 2131742603, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        yg0Var.q(tz5.p(bkd.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(uo6.a0(str, str, 2131742362, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748418;
                    } else {
                        i2 = 2131742352;
                    }
                    textView2.setText(uo6.M0(i2, str));
                    return;
                } else {
                    bh5Var.getClass();
                    if (bh5.w(wg5Var)) {
                        i = 2131742604;
                    } else {
                        i = 2131742606;
                    }
                    textView2.setText(uo6.M0(i, str));
                    return;
                }
            case 4:
                ne7 ne7Var = (ne7) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                qs7 qs7Var = (qs7) this.n;
                String str6 = (String) this.r;
                se7 se7Var = ne7Var.Z;
                if (str4.equals(ne7Var.v0)) {
                    ne7Var.y0 = 0;
                    if (z10 && tLObject == null) {
                        ne7Var.T(false, user, str4, str5);
                    } else if (se7Var != null) {
                        se7Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            qs7Var.z1(str6, tL_messages_botResults);
                        }
                        ne7Var.w0 = tL_messages_botResults.next_offset;
                        if (ne7Var.X == null) {
                            ne7Var.X = tL_messages_botResults.switch_pm;
                        }
                        ne7Var.Y = tL_messages_botResults.switch_webview;
                        int i9 = 0;
                        while (i9 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i9);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i9);
                                i9--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i9++;
                        }
                        if (ne7Var.V != null && str5.length() != 0) {
                            ne7Var.V.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                ne7Var.w0 = "";
                            }
                            z4 = true;
                        } else {
                            ne7Var.V = tL_messages_botResults.results;
                            ne7Var.B0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        vt6 vt6Var = ne7Var.t0;
                        if (vt6Var != null) {
                            cn.r(vt6Var);
                            r2 = 0;
                            ne7Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        ne7Var.M = r2;
                        ne7Var.E0 = r2;
                        ne7Var.y = r2;
                        ne7Var.H = r2;
                        ne7Var.N = r2;
                        ne7Var.U = r2;
                        ne7Var.Q = r2;
                        ne7Var.R = r2;
                        ne7Var.O = r2;
                        ne7Var.T = r2;
                        ne7Var.s0 = false;
                        if (ne7Var.V.isEmpty() && ne7Var.X == null && ne7Var.Y == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        se7Var.a(z5);
                        if (z4) {
                            if (ne7Var.X == null && ne7Var.Y == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            ne7Var.g(((ne7Var.V.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            ne7Var.p((ne7Var.V.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        ne7Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                LinearLayout linearLayout = (LinearLayout) this.c;
                String str7 = (String) this.e;
                boolean z11 = this.b;
                HashSet hashSet = (HashSet) this.f;
                d76 d76Var = (d76) this.h;
                z6c z6cVar = (z6c) this.n;
                j18 j18Var = (j18) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = yoc.n();
                if (lowerCase3.isEmpty()) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(str7);
                    if (z11) {
                        int size3 = n.size();
                        int i10 = 0;
                        str2 = null;
                        while (i10 < size3) {
                            Object obj2 = n.get(i10);
                            i10++;
                            qoc qocVar = (qoc) obj2;
                            if (hashSet.contains(qocVar.a) && !arrayList6.contains(qocVar.a)) {
                                arrayList6.add(qocVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = yoc.o(str2);
                    int size4 = o.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = o.get(i11);
                        i11++;
                        qoc qocVar2 = (qoc) obj3;
                        ArrayList arrayList7 = o;
                        String str8 = qocVar2.a;
                        if (str8 != null && !arrayList6.contains(str8)) {
                            arrayList6.add(qocVar2.a);
                        }
                        o = arrayList7;
                    }
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList6.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        String H0 = onc.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList6;
                            str3 = H0;
                        } else {
                            ArrayList arrayList8 = arrayList6;
                            str3 = str9;
                            arrayList = arrayList8;
                        }
                        whf.a(d76Var, linearLayout, z6cVar, str3, H0, z11, hashSet, str7, j18Var);
                        hashSet2.add(str3);
                        arrayList6 = arrayList;
                    }
                    if (!arrayList6.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), z6cVar), eff.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj5 = n.get(i13);
                    i13++;
                    qoc qocVar3 = (qoc) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(qocVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = qocVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = qocVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = qocVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        whf.a(d76Var, linearLayout, z6cVar, qocVar3.a, qocVar3.b, z11, hashSet, str7, j18Var);
                    }
                }
                return;
            default:
                epa epaVar = (epa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                qh7 qh7Var = (qh7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                wx1 wx1Var = (wx1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    epaVar.m0(z12, qh7Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, wx1Var);
                    return;
                }
                return;
        }
    }

    public j37(epa epaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, qh7 qh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wx1 wx1Var) {
        this.a = (byte) 6;
        this.c = epaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = qh7Var;
        this.n = keyboardButtonProto;
        this.r = wx1Var;
    }

    public j37(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = serializable;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable2;
        this.n = obj4;
        this.r = obj5;
    }

    public j37(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = serializable;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }

    public j37(boolean z, d81 d81Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, wg5 wg5Var, TextView textView, yg0 yg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = d81Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = wg5Var;
        this.h = textView;
        this.n = yg0Var;
        this.r = textView2;
    }
}
