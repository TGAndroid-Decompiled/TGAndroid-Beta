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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public final class eu6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public eu6(uv2 uv2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = uv2Var;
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
                cw6 cw6Var = (cw6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                ArrayList arrayList3 = (ArrayList) this.h;
                bm6 bm6Var = (bm6) this.n;
                bm6 bm6Var2 = (bm6) this.r;
                cw6Var.getMessagesController().o4((ArrayList) this.d, z7);
                cw6Var.getMessagesController().h4((ArrayList) this.e, z7);
                int size = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    fac facVar = (fac) arrayList2.get(i4);
                    if ((z77.s1(facVar) instanceof rfc) || (z77.s1(facVar) instanceof fgc)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = cw6Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList3.add(new z77(i7, facVar, bm6Var, bm6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                pm.h3(new ru6(cw6Var, arrayList3, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                uv2 uv2Var = (uv2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList4 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                uv2Var.d0 = (HashMap) this.e;
                uv2Var.c0 = (HashMap) this.f;
                uv2Var.e = false;
                uv2Var.r = true;
                if (z8) {
                    uv2Var.h = true;
                }
                if (!uv2Var.x.isEmpty() && uv2Var.h) {
                    uv2Var.c(uv2Var.x, null, null, null);
                    uv2Var.x.clear();
                }
                pm.h3(new gv2(uv2Var, hashMap, arrayList4, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new yu2(uv2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                k61 k61Var = (k61) this.c;
                c cVar = (c) this.d;
                aa5 aa5Var = cVar.g;
                u1d u1dVar = (u1d) this.e;
                w95 w95Var = (w95) this.f;
                TextView textView = (TextView) this.h;
                wf0 wf0Var = (wf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    k61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || k61Var.U) ? false : false);
                    return;
                }
                ArrayList arrayList5 = aa5Var.d;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList5.get(i8);
                        i8++;
                        u1d u1dVar2 = (u1d) obj;
                        if (u1dVar2.id == u1dVar.id) {
                            w95Var.e = u1dVar2;
                        }
                    }
                }
                u1d u1dVar3 = w95Var.e;
                if (u1dVar3.manifest != null && u1dVar3.manifest_error == null && !u1dVar3.closed && !u1dVar3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !w95Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                k61Var.setEnabled(z3);
                r1d r1dVar = u1dVar3.manifest;
                if (r1dVar != null) {
                    str = null;
                    textView.setText(rf6.V(null, null, 2131742566, r1dVar.name));
                    ocd ocdVar = u1dVar3.manifest.icon;
                    if (ocdVar != null) {
                        wf0Var.q(tq5.p(o6g.c(ocdVar)), "76_76", null, u1dVar3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = u1dVar3.manifest_error;
                if (num != null) {
                    textView2.setText(rf6.a0(str, str, 2131742325, num));
                    return;
                } else if (!z2) {
                    if (!u1dVar3.closed && !u1dVar3.closing) {
                        i2 = 2131748415;
                    } else {
                        i2 = 2131742315;
                    }
                    textView2.setText(rf6.M0(i2, str));
                    return;
                } else {
                    aa5Var.getClass();
                    if (aa5.w(w95Var)) {
                        i = 2131742567;
                    } else {
                        i = 2131742569;
                    }
                    textView2.setText(rf6.M0(i, str));
                    return;
                }
            case 4:
                d57 d57Var = (d57) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                s8d s8dVar = (s8d) this.f;
                String str5 = (String) this.h;
                wi7 wi7Var = (wi7) this.n;
                String str6 = (String) this.r;
                nw3 nw3Var = d57Var.Z;
                if (str4.equals(d57Var.v0)) {
                    d57Var.y0 = 0;
                    if (z10 && tLObject == null) {
                        d57Var.T(false, s8dVar, str4, str5);
                    } else if (nw3Var != null) {
                        nw3Var.U(false);
                    }
                    if (tLObject instanceof lld) {
                        kld kldVar = (kld) tLObject;
                        if (!z10 && kldVar.cache_time != 0) {
                            wi7Var.B1(str6, kldVar);
                        }
                        d57Var.w0 = kldVar.next_offset;
                        if (d57Var.X == null) {
                            d57Var.X = kldVar.switch_pm;
                        }
                        d57Var.Y = kldVar.switch_webview;
                        int i9 = 0;
                        while (i9 < kldVar.results.size()) {
                            pmb pmbVar = kldVar.results.get(i9);
                            if (!(pmbVar.document instanceof TLRPC.TL_document) && !(pmbVar.photo instanceof TLRPC.TL_photo) && !"game".equals(pmbVar.type) && pmbVar.content == null && (pmbVar.send_message instanceof bmb)) {
                                kldVar.results.remove(i9);
                                i9--;
                            }
                            pmbVar.query_id = kldVar.query_id;
                            i9++;
                        }
                        if (d57Var.V != null && str5.length() != 0) {
                            d57Var.V.addAll(kldVar.results);
                            if (kldVar.results.isEmpty()) {
                                d57Var.w0 = "";
                            }
                            z4 = true;
                        } else {
                            d57Var.V = kldVar.results;
                            d57Var.B0 = kldVar.gallery;
                            z4 = false;
                        }
                        dk6 dk6Var = d57Var.t0;
                        if (dk6Var != null) {
                            pm.r(dk6Var);
                            r2 = 0;
                            d57Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        d57Var.M = r2;
                        d57Var.E0 = r2;
                        d57Var.y = r2;
                        d57Var.H = r2;
                        d57Var.N = r2;
                        d57Var.U = r2;
                        d57Var.Q = r2;
                        d57Var.R = r2;
                        d57Var.O = r2;
                        d57Var.T = r2;
                        d57Var.s0 = false;
                        if (d57Var.V.isEmpty() && d57Var.X == null && d57Var.Y == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        nw3Var.T(z5);
                        if (z4) {
                            if (d57Var.X == null && d57Var.Y == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            d57Var.g(((d57Var.V.size() - kldVar.results.size()) + i3) - 1);
                            d57Var.p((d57Var.V.size() - kldVar.results.size()) + i3, kldVar.results.size());
                            return;
                        }
                        d57Var.f();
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
                wx5 wx5Var = (wx5) this.h;
                wue wueVar = (wue) this.n;
                lr7 lr7Var = (lr7) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList p = ecf.p();
                if (lowerCase3.isEmpty()) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(str7);
                    if (z11) {
                        int size3 = p.size();
                        int i10 = 0;
                        str2 = null;
                        while (i10 < size3) {
                            Object obj2 = p.get(i10);
                            i10++;
                            xbf xbfVar = (xbf) obj2;
                            if (hashSet.contains(xbfVar.a) && !arrayList6.contains(xbfVar.a)) {
                                arrayList6.add(xbfVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList q = ecf.q(str2);
                    int size4 = q.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = q.get(i11);
                        i11++;
                        xbf xbfVar2 = (xbf) obj3;
                        ArrayList arrayList7 = q;
                        String str8 = xbfVar2.a;
                        if (str8 != null && !arrayList6.contains(str8)) {
                            arrayList6.add(xbfVar2.a);
                        }
                        q = arrayList7;
                    }
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList6.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        String I0 = paf.I0(str9);
                        if (I0 == null) {
                            I0 = str9;
                            arrayList = arrayList6;
                            str3 = I0;
                        } else {
                            ArrayList arrayList8 = arrayList6;
                            str3 = str9;
                            arrayList = arrayList8;
                        }
                        b5i.a(wx5Var, linearLayout, wueVar, str3, I0, z11, hashSet, str7, lr7Var);
                        hashSet2.add(str3);
                        arrayList6 = arrayList;
                    }
                    if (!arrayList6.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), wueVar), g2i.o(-1, 8));
                    }
                }
                int size6 = p.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj5 = p.get(i13);
                    i13++;
                    xbf xbfVar3 = (xbf) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(xbfVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = xbfVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = xbfVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = xbfVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        b5i.a(wx5Var, linearLayout, wueVar, xbfVar3.a, xbfVar3.b, z11, hashSet, str7, lr7Var);
                    }
                }
                return;
            default:
                hba hbaVar = (hba) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                z77 z77Var = (z77) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                wu1 wu1Var = (wu1) this.r;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject2;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    hbaVar.m0(z12, z77Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, wu1Var);
                    return;
                }
                return;
        }
    }

    public eu6(hba hbaVar, jxb jxbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wu1 wu1Var) {
        this.a = (byte) 6;
        this.c = hbaVar;
        this.d = jxbVar;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = z77Var;
        this.n = keyboardButtonProto;
        this.r = wu1Var;
    }

    public eu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public eu6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public eu6(boolean z, k61 k61Var, c cVar, u1d u1dVar, w95 w95Var, TextView textView, wf0 wf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = k61Var;
        this.d = cVar;
        this.e = u1dVar;
        this.f = w95Var;
        this.h = textView;
        this.n = wf0Var;
        this.r = textView2;
    }
}
