package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.Rating;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.m;
public final class fx6 implements uhb, li4, i38, m12, q88, vy1, ne8, hd8, x4g, znf, rpf, q2a, qk, jj2, fk9, kv9, to4, vnf, cz9 {
    public final byte a;
    public Object b;

    public fx6(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new h48();
                return;
            case 12:
                this.b = new Paint();
                return;
            case 15:
                this.b = new tm6((byte) 25);
                return;
            default:
                this.b = new Bundle();
                return;
        }
    }

    @Override
    public final void A0() {
        pm.x1(((x68) this.b).fragmentView.findFocus());
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((zk9) this.b).D0(i, i2, z);
    }

    @Override
    public final void B0() {
        byte b = this.a;
    }

    @Override
    public final void C(id8 id8Var) {
        boolean z;
        int intValue = ((Integer) id8Var.getTag()).intValue();
        pe8 pe8Var = (pe8) ((st) this.b).e;
        ur6 ur6Var = pe8Var.N;
        int i = -1;
        int i2 = 1;
        if (ur6Var != null) {
            ds6 ds6Var = (ds6) ur6Var.e.get(intValue);
            boolean containsKey = pe8Var.b.containsKey(Integer.valueOf(ds6Var.C));
            z = !containsKey;
            if (!containsKey && pe8Var.L > 0 && pe8Var.b.size() >= pe8Var.L) {
                j1();
                return;
            }
            if (pe8Var.e && !containsKey) {
                i = pe8Var.c.size();
            }
            id8Var.e(i, z, true);
            pe8Var.i0(intValue, ds6Var);
        } else {
            pm.x1(pe8Var.getParentActivity().getCurrentFocus());
            hs6 hs6Var = (hs6) pe8Var.f.get(intValue);
            boolean containsKey2 = pe8Var.b.containsKey(hs6Var.B);
            z = !containsKey2;
            if (!containsKey2 && pe8Var.L > 0 && pe8Var.b.size() >= pe8Var.L) {
                j1();
                return;
            }
            if (pe8Var.e && !containsKey2) {
                i = pe8Var.c.size();
            }
            id8Var.e(i, z, true);
            pe8Var.i0(intValue, hs6Var);
        }
        if (!z) {
            i2 = 2;
        }
        pe8Var.u0(i2);
        pe8Var.w0.w();
    }

    @Override
    public final void C0(mi4 mi4Var, boolean z) {
        tr1 tr1Var = ((rq7) this.b).x;
        if (tr1Var != null) {
            tr1Var.C(mi4Var.a);
        }
    }

    @Override
    public final void D() {
        byte b = this.a;
    }

    @Override
    public final int D0() {
        cc9 cc9Var = (cc9) this.b;
        return cc9Var.n - cc9Var.B();
    }

    @Override
    public final void E(gk9 gk9Var, int i, int i2) {
        yl9 yl9Var;
        ate textSelectionHelper;
        cq9 cq9Var = (cq9) this.b;
        if (!cq9Var.J && i != i2 && (yl9Var = cq9Var.H) != null && (textSelectionHelper = yl9Var.a.getTextSelectionHelper()) != null) {
            cq9Var.post(new o01(this, gk9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final void E0() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).requestLayout();
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean F0(float f, float f2) {
        do9 do9Var = (do9) this.b;
        co9 j0 = do9Var.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        do9Var.g0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void G0(fje fjeVar) {
        m mVar = (m) this.b;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override
    public final boolean G1() {
        return false;
    }

    @Override
    public final int H(View view) {
        return cc9.y(view) - ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void H0(View view, CharSequence charSequence, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void I() {
        byte b = this.a;
    }

    @Override
    public final void J(float f, float f2) {
        fp9 fp9Var;
        ac2 ac2Var;
        do9 do9Var = (do9) this.b;
        co9 co9Var = do9Var.g0;
        if (co9Var != null && (ac2Var = (fp9Var = do9Var.a).F) != null) {
            ac2Var.L0(fp9Var.E, co9Var.c);
        }
    }

    @Override
    public final void J0(CharSequence charSequence) {
        yl9 yl9Var = ((cq9) this.b).H;
        if (yl9Var != null && charSequence != null && charSequence.length() > 0) {
            yl9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2 = false;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.k2) {
                    pm.i3(new uu(this, j, (byte) 24), 200L);
                    return;
                }
                if (j <= 0) {
                    z2 = true;
                }
                xb8Var.U(z2);
                return;
            default:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                ArrayList arrayList = popupNotificationActivity.e0;
                if (popupNotificationActivity.U != null) {
                    int i3 = popupNotificationActivity.W;
                    if (i3 >= 0 && i3 < arrayList.size()) {
                        arrayList.remove(popupNotificationActivity.W);
                    }
                    gg7.w1(popupNotificationActivity.U.K1).u3(z77.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.j1(), Math.max(0, popupNotificationActivity.U.j1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
                    popupNotificationActivity.U = null;
                    popupNotificationActivity.f();
                    return;
                }
                return;
        }
    }

    @Override
    public final khd L() {
        id6 id6Var;
        boolean z;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (!xb8Var.s1.f) {
                    return null;
                }
                efb efbVar = xb8Var.n0;
                if (efbVar != null && (id6Var = efbVar.E0) != null) {
                    tyb tybVar = id6Var.s;
                    if (tybVar == null) {
                        z = false;
                    } else {
                        z = !tybVar.messages_enabled;
                    }
                    if (z) {
                        return null;
                    }
                }
                return xb8Var.r3;
            default:
                return null;
        }
    }

    @Override
    public final void L0(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean M(gk9 gk9Var) {
        hm0 hm0Var;
        ClipData primaryClip;
        int indexOf;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && (hm0Var = cq9Var.y) != null) {
            om9 om9Var = yl9Var.a;
            ClipboardManager clipboardManager = (ClipboardManager) om9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = om9Var.G4(vm9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !om9.K3((hm0) G4.get(0))) && (indexOf = om9Var.w3.indexOf(hm0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(gk9Var.getSelectionStart(), gk9Var.getSelectionEnd()));
                                boolean U4 = om9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(gk9Var.getSelectionStart(), gk9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    om9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final boolean M0() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void N(float f, int i) {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar != null) {
                    sVar.n(f, i);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        do9 do9Var = (do9) this.b;
        if (do9Var.g0 != null) {
            co9 j0 = do9Var.j0(f, f2);
            co9 co9Var = do9Var.g0;
            if (j0 == co9Var) {
                fp9 fp9Var = do9Var.a;
                ac2 ac2Var = fp9Var.F;
                if (ac2Var != null) {
                    ac2Var.k0(fp9Var.E, co9Var.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void O() {
        byte b = this.a;
    }

    @Override
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        boolean z;
        v43 a;
        boolean z2;
        h48 h48Var = (h48) this.b;
        h48Var.L(i2 + i, bArr);
        h48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (h48Var.a() > 0) {
            if (h48Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            a7i.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = h48Var.m() - 8;
            if (h48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                u43 u43Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a7i.e("Incomplete vtt cue box header found.", z2);
                    int m2 = h48Var.m();
                    int m3 = h48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = h48Var.a;
                    int i4 = h48Var.b;
                    String str = pjf.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    h48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        v8g v8gVar = new v8g();
                        w8g.e(str2, v8gVar);
                        u43Var = v8gVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = w8g.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (u43Var != null) {
                    u43Var.a = charSequence;
                    u43Var.b = null;
                    a = u43Var.a();
                } else {
                    Pattern pattern = w8g.a;
                    v8g v8gVar2 = new v8g();
                    v8gVar2.c = charSequence;
                    a = v8gVar2.a().a();
                }
                arrayList.add(a);
            } else {
                h48Var.O(m);
            }
        }
        zt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final boolean O1(int i, View view) {
        t8d t8dVar;
        lqc lqcVar;
        tla tlaVar = (tla) this.b;
        e eVar = tlaVar.k1;
        if (eVar != null) {
            boolean q0 = tlaVar.q0();
            if (tla.a0(i, q0) != null) {
                if (q0) {
                    if (gd2.w(5, eVar.getMessagesController().O0(Long.valueOf(tlaVar.W0.id)))) {
                        lqcVar = tlaVar.W0.main_tab;
                        if (lqcVar != null || (i != tla.b0(lqcVar) && tlaVar.I1 != i)) {
                            wx5 K = wx5.K(eVar, view);
                            K.Z(ave.Z(pm.M(24.0f), ave.u0(ave.X5, tlaVar.u1)));
                            K.b(2131232813, rf6.M0(2131746153, null), new f84(this, q0, i, (byte) 5), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (tlaVar.c1 == eVar.getUserConfig().e() && (t8dVar = tlaVar.X0) != null) {
                    lqcVar = t8dVar.main_tab;
                    if (lqcVar != null) {
                    }
                    wx5 K2 = wx5.K(eVar, view);
                    K2.Z(ave.Z(pm.M(24.0f), ave.u0(ave.X5, tlaVar.u1)));
                    K2.b(2131232813, rf6.M0(2131746153, null), new f84(this, q0, i, (byte) 5), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void P(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void P0() {
        byte b = this.a;
    }

    @Override
    public final void Q0() {
        switch (this.a) {
            case 9:
                return;
            default:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                z77 z77Var = popupNotificationActivity.U;
                if (z77Var != null) {
                    gg7.w1(z77Var.K1).U4(0, popupNotificationActivity.O, z77.E0(popupNotificationActivity.U.k), 0L, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    @Override
    public final void R0(Editable editable) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.y != null) {
            cq9Var.D(editable);
            cq9Var.K();
            cq9.b(cq9Var.y.b, editable);
            cq9Var.B();
            cq9Var.G();
            int i = 0;
            if (cq9Var.m() && !cq9Var.j()) {
                ((dkc) cq9Var.y.b).collapsed = false;
            }
            cq9Var.H();
            yl9 yl9Var = cq9Var.H;
            if (yl9Var != null) {
                om9 om9Var = yl9Var.a;
                dl9 dl9Var = om9Var.U3;
                if (dl9Var != null) {
                    dl9Var.g();
                }
                om9Var.s3.onContentChanged();
            }
            yl9 yl9Var2 = cq9Var.H;
            if (yl9Var2 != null) {
                yl9Var2.a.s3.o(cq9Var, cq9.E(editable.toString()));
            }
            String obj = editable.toString();
            hm0 hm0Var2 = cq9Var.y;
            if (hm0Var2 != null && obj != null && hm0Var2.c == 0 && (hm0Var2.b instanceof ilc) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && cq9Var.H != null) {
                cq9Var.post(new he4(this, cq9Var.y, i, (byte) 14));
            } else {
                h86 r = cq9.r(cq9Var.y, editable.toString());
                if (r != null && cq9Var.H != null) {
                    cq9Var.post(new yy8(this, cq9Var.y, r, (byte) 12));
                }
            }
            if (!cq9Var.c0 && ((hm0Var = cq9Var.y) == null || !(hm0Var.b instanceof mlc))) {
                return;
            }
            cq9Var.invalidate();
        }
    }

    @Override
    public final boolean T() {
        if (((i2a) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void T0(gk9 gk9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        wjc wjcVar;
        byte b;
        int i;
        gk9 editText;
        Editable text;
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.H != null && cq9Var.y != null) {
            String obj = gk9Var.getText().toString();
            cq9Var.H.a.s3.o(cq9Var, null);
            String E = cq9.E(obj);
            if (E != null) {
                ArrayList a = rj9.a(E);
                if (!a.isEmpty()) {
                    cq9Var.C((rj9) a.get(0));
                    return;
                }
            }
            int p = cq9.p(gk9Var.getText().toString());
            if (p != 0) {
                cq9Var.H.c(cq9Var.y, p);
                return;
            }
            h86 q = cq9.q(cq9Var.y, gk9Var.getText().toString());
            if (q != null) {
                cq9Var.H.d(cq9Var.y, (wjc) q.f, q.b, q.c, q.d, q.e);
            } else if ((cq9Var.y.b instanceof mlc) && cq9Var.f.length() > 0) {
                cq9Var.g();
            } else {
                yl9 yl9Var = cq9Var.H;
                hm0 hm0Var = cq9Var.y;
                om9 om9Var = yl9Var.a;
                ArrayList arrayList = om9Var.A4;
                kgf kgfVar = om9Var.j3;
                ArrayList arrayList2 = om9Var.w3;
                int indexOf = arrayList2.indexOf(hm0Var);
                if (indexOf >= 0) {
                    dl9 dl9Var = om9Var.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    View L1 = om9Var.L1(hm0Var);
                    boolean z3 = L1 instanceof cq9;
                    if (z3) {
                        gk9 editText2 = ((cq9) L1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = cq9.z(hm0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!hm0Var.k.isEmpty()) {
                            ArrayList arrayList3 = hm0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            om9Var.C4();
                            kgfVar.O(false);
                            dl9 dl9Var2 = om9Var.U3;
                            if (dl9Var2 != null) {
                                dl9Var2.h();
                            }
                            om9Var.post(new kl9(om9Var, hm0Var, (byte) 27));
                            return;
                        } else if (hm0Var.c > 0) {
                            om9Var.y2(indexOf);
                            om9Var.C4();
                            kgfVar.O(false);
                            dl9 dl9Var3 = om9Var.U3;
                            if (dl9Var3 != null) {
                                dl9Var3.h();
                            }
                            om9Var.post(new kl9(om9Var, hm0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    wjc wjcVar2 = hm0Var.b;
                    ArrayList arrayList4 = hm0Var.k;
                    if (wjcVar2 instanceof dkc) {
                        long a2 = tj9.a();
                        urc urcVar = ((dkc) hm0Var.b).caption_text;
                        if (urcVar != null && !(urcVar instanceof isc)) {
                            z = true;
                            om9Var.x3.put(Long.valueOf(a2), urcVar);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        ?? tLObject = new TLObject();
                        hm0Var.b = tLObject;
                        z2 = z;
                        wjcVar = tLObject;
                    } else {
                        z = true;
                        z2 = false;
                        wjcVar = wjcVar2;
                    }
                    cq9.b(wjcVar, subSequence);
                    ?? tLObject2 = new TLObject();
                    cq9.b(tLObject2, subSequence2);
                    int i2 = hm0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    hm0 hm0Var2 = new hm0(tLObject2, hm0Var.c, i2);
                    hm0Var2.e = hm0Var.e;
                    hm0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, hm0Var2);
                    om9Var.C4();
                    if (z2) {
                        kgfVar.O(false);
                        dl9 dl9Var4 = om9Var.U3;
                        if (dl9Var4 != null) {
                            dl9Var4.h();
                        }
                        om9Var.post(new kl9(om9Var, hm0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((cq9) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    kgfVar.T();
                    om9Var.z4(i3);
                    int indexOf2 = arrayList.indexOf(hm0Var2);
                    if (indexOf2 < 0) {
                        kgfVar.f();
                    } else {
                        ac9 itemAnimator = om9Var.getItemAnimator();
                        om9Var.setItemAnimator(null);
                        kgfVar.i(indexOf2);
                        if (hm0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            kgfVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        om9Var.post(new ll9(om9Var, itemAnimator, b));
                    }
                    dl9 dl9Var5 = om9Var.U3;
                    if (dl9Var5 != null) {
                        dl9Var5.h();
                    }
                    om9Var.post(new tl9(om9Var, hm0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final View U0(int i) {
        return ((cc9) this.b).q(i);
    }

    @Override
    public final void V0() {
        byte b = this.a;
    }

    @Override
    public final void W() {
        byte b = this.a;
    }

    @Override
    public final boolean W0(boolean z) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && (hm0Var = cq9Var.y) != null) {
            return yl9Var.a.e4(hm0Var, z);
        }
        return false;
    }

    @Override
    public final nu1 X() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void X0(int i) {
        byte b = this.a;
    }

    @Override
    public final void Y0() {
        String str;
        int i;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.i1) {
                    xb8Var.S0();
                    return;
                }
                if (xb8Var.A2 == null) {
                    xj5 xj5Var = new xj5(9, xb8Var.f0, xb8Var.getContext(), false);
                    xb8Var.A2 = xj5Var;
                    xj5Var.setVisibility(8);
                    xb8Var.addView(xb8Var.A2, g2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                int i2 = (xb8Var.f1 > 0L ? 1 : (xb8Var.f1 == 0L ? 0 : -1));
                int i3 = xb8Var.g2;
                if (i2 >= 0) {
                    str = iif.k(gg7.w1(i3).b2(Long.valueOf(xb8Var.f1)), true);
                } else {
                    iqb O0 = gg7.w1(i3).O0(Long.valueOf(-xb8Var.f1));
                    if (O0 != null) {
                        str = O0.title;
                    } else {
                        str = "";
                    }
                }
                xj5 xj5Var2 = xb8Var.A2;
                if (xb8Var.F1.g1) {
                    i = 2131743007;
                } else {
                    i = 2131742929;
                }
                xj5Var2.setText(pm.X2(rf6.a0(null, null, i, str)));
                xb8Var.A2.c(xb8Var.F1.getAudioVideoButtonContainer());
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final int Z0(View view) {
        return cc9.v(view) + ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void a(float f) {
        wka wkaVar;
        int i;
        int i2;
        wka wkaVar2;
        switch (this.a) {
            case 4:
                return;
            default:
                tla tlaVar = (tla) this.b;
                t7 t7Var = tlaVar.e0;
                wka[] wkaVarArr = tlaVar.b0;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 != 0 || wkaVarArr[1].getVisibility() == 0) {
                    if (tlaVar.a1) {
                        wkaVarArr[0].setTranslationX((-f) * wkaVar2.getMeasuredWidth());
                        wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() - (wkaVarArr[0].getMeasuredWidth() * f));
                    } else {
                        wkaVarArr[0].setTranslationX(wkaVar.getMeasuredWidth() * f);
                        wkaVarArr[1].setTranslationX((wkaVarArr[0].getMeasuredWidth() * f) - wkaVarArr[0].getMeasuredWidth());
                    }
                    tlaVar.a1(tlaVar.getTabProgress());
                    float W = tlaVar.W(f);
                    tlaVar.g0 = W;
                    ImageView imageView = tlaVar.i0;
                    int i4 = 4;
                    if (W != 0.0f && tlaVar.q() && !tlaVar.o0()) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView.setVisibility(i);
                    if (t7Var != null && !tlaVar.q()) {
                        if (tlaVar.z0()) {
                            i2 = 8;
                        } else {
                            i2 = 4;
                        }
                        tla.e(tlaVar, i2);
                        tlaVar.f0 = 0.0f;
                    } else {
                        tlaVar.f0 = tlaVar.X(f);
                        tlaVar.R1();
                    }
                    tlaVar.M1(false);
                    if (i3 == 0) {
                        wka wkaVar3 = wkaVarArr[0];
                        wkaVarArr[0] = wkaVarArr[1];
                        wkaVarArr[1] = wkaVar3;
                        wkaVar3.setVisibility(8);
                        if (t7Var != null && tlaVar.o0 == 2) {
                            if (tlaVar.z0()) {
                                i4 = 8;
                            }
                            tla.e(tlaVar, i4);
                        }
                        tlaVar.o0 = (byte) 0;
                        tlaVar.w1();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final int a0() {
        return ((cc9) this.b).F();
    }

    @Override
    public final void a1(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void b(int i, boolean z) {
        tla tlaVar = (tla) this.b;
        tlaVar.R0 = true;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr[0].y == i) {
            return;
        }
        uja ujaVar = tlaVar.P;
        if (ujaVar != null && i == 8) {
            ujaVar.b.h(1.0f, 0);
        }
        wka wkaVar = wkaVarArr[1];
        wkaVar.y = i;
        wkaVar.setVisibility(0);
        tlaVar.k0();
        tlaVar.E1(true);
        tlaVar.a1 = z;
        tlaVar.Z0();
        tlaVar.m(!tlaVar.w0(i));
        tlaVar.M1(true);
    }

    @Override
    public final void b0() {
        byte b = this.a;
    }

    @Override
    public final int b1() {
        return 2;
    }

    @Override
    public final boolean c() {
        return !((rq7) this.b).Q;
    }

    @Override
    public final void c0() {
        do9 do9Var = (do9) this.b;
        do9Var.m0(do9Var.g0);
    }

    @Override
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                boolean z2 = false;
                if (xb8Var.n2 == null && CameraView.isCameraAllowed()) {
                    xb8Var.n2 = new s(xb8Var.getContext(), new ab8(xb8Var), xb8Var.f0, false);
                    xb8Var.addView(xb8Var.n2, Math.min(xb8Var.indexOfChild(xb8Var.F1.getRecordCircle()), xb8Var.indexOfChild(xb8Var.F1.G2)), g2i.e(-1, -1, 51));
                }
                s sVar = xb8Var.n2;
                if (sVar != null) {
                    if (i == 0) {
                        sVar.O();
                        return;
                    } else if (i != 1 && i != 3 && i != 4) {
                        if (i != 2) {
                            if (i != 5) {
                                return;
                            }
                        } else {
                            z2 = true;
                        }
                        sVar.l(z2);
                        return;
                    } else {
                        sVar.K(i, i2, i3, j, j2, z);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void d(gk9 gk9Var) {
        yl9 yl9Var = ((cq9) this.b).H;
        if (yl9Var != null) {
            om9 om9Var = yl9Var.a;
            om9Var.r4(gk9Var);
            om9Var.s3.D(gk9Var, true);
        }
    }

    @Override
    public final void d0(int i, boolean z, boolean z2) {
        ad8 ad8Var = (ad8) this.b;
        ad8Var.removeSelfFromStack();
        if (!z) {
            ad8Var.f0(ad8Var.b, ad8Var.c, z2, i);
        }
    }

    @Override
    public final boolean d1() {
        return true;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void e1() {
        byte b = this.a;
    }

    @Override
    public final void f() {
        int a;
        int K0;
        switch (this.a) {
            case 4:
                ((rq7) this.b).v();
                return;
            default:
                tla tlaVar = (tla) this.b;
                tlaVar.R0 = true;
                tlaVar.w();
                wka[] wkaVarArr = tlaVar.b0;
                int i = wkaVarArr[0].y;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    a = pm.M(58.0f);
                                } else {
                                    a = pm.M(60.0f);
                                }
                            }
                        } else {
                            a = pm.M(100.0f);
                        }
                    }
                    a = pm.M(56.0f);
                } else {
                    a = xla.a(1);
                }
                wka wkaVar = wkaVarArr[0];
                int i2 = wkaVar.y;
                wja wjaVar = wkaVar.s;
                if (i2 == 0) {
                    K0 = (wjaVar.K0() / tlaVar.f1[0]) * a;
                } else {
                    K0 = wjaVar.K0() * a;
                }
                if (K0 >= wkaVarArr[0].h.getMeasuredHeight() * 1.2f) {
                    vz6 vz6Var = wkaVarArr[0].x;
                    vz6Var.b = 1;
                    vz6Var.d(0, 0, false, false);
                    return;
                }
                wkaVarArr[0].h.E0(0);
                return;
        }
    }

    @Override
    public final void f0() {
        byte b = this.a;
    }

    @Override
    public final void f1() {
        byte b = this.a;
    }

    @Override
    public final void g(float f) {
        fj9 fj9Var = (fj9) this.b;
        z77 z77Var = fj9Var.T;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(fj9Var.T, f);
    }

    @Override
    public final khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override
    public final void g1() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).D0();
                return;
            default:
                return;
        }
    }

    @Override
    public final float get() {
        sdb sdbVar = (sdb) this.b;
        c21 currentBrush = sdbVar.s0.getCurrentBrush();
        int i = sdbVar.l1;
        if (currentBrush == null) {
            return jc8.e(i).i;
        }
        return jc8.e(i).f(String.valueOf(c21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(float f) {
        z77 z77Var = ((fj9) this.b).T;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
    }

    @Override
    public final void h0() {
        byte b = this.a;
    }

    @Override
    public final void i() {
        byte b = this.a;
    }

    @Override
    public final void i0() {
        do9 do9Var = (do9) this.b;
        do9Var.m0(null);
        do9Var.g0 = null;
    }

    @Override
    public final void j() {
        byte b = this.a;
    }

    @Override
    public final boolean j0(gk9 gk9Var) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || (hm0Var = cq9Var.y) == null) {
            return false;
        }
        return yl9Var.a.d4(hm0Var, false);
    }

    public final void j1() {
        wu1 wu1Var;
        iqb iqbVar;
        pe8 pe8Var = (pe8) ((st) this.b).e;
        if (pe8Var.M && (wu1Var = pe8Var.Y) != null && (iqbVar = wu1Var.e) != null && !gd2.N(iqbVar) && iqbVar.slowmode_enabled && pe8Var.a0 != 2) {
            sk.r0(pe8Var, rf6.M0(2131744802, null), rf6.M0(2131744795, null), null);
            if (pe8Var.a0 == 1) {
                pe8Var.a0 = (byte) 2;
            }
        }
    }

    @Override
    public final boolean k(oi4 oi4Var) {
        return false;
    }

    @Override
    public final void k0() {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && (hm0Var = cq9Var.y) != null) {
            yl9Var.a.d4(hm0Var, true);
        }
    }

    public final defpackage.c27 k1(defpackage.e17 r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx6.k1(e17):c27");
    }

    @Override
    public final boolean l() {
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && cq9Var.y != null) {
            return yl9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void l0() {
        byte b = this.a;
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        x68 x68Var = (x68) this.b;
        if (x68Var.getParentActivity() != null && (s12Var = x68Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    s12Var.V(true);
                } else {
                    s12Var.X(i);
                    x68Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = x68Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = x68Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = ds6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = ds6Var.I;
                    }
                    arrayList.add(obj);
                    ds6Var.e();
                }
                x68Var.R1(arrayList);
            }
        }
    }

    @Override
    public final void m0(int i) {
        byte b = this.a;
    }

    @Override
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    @Override
    public final java.lang.Object o(defpackage.uo4 r5, defpackage.hx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx6.o(uo4, hx2):java.lang.Object");
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(l4gVar.j);
        paint.setAlpha(l4gVar.a);
        canvas.drawRect(l4gVar.b, paint);
    }

    public final xea o2(JSONObject jSONObject) {
        ofa qciVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            qciVar = new wii((byte) 18);
        } else {
            qciVar = new qci((byte) 27);
        }
        return qciVar.d((hsi) this.b, jSONObject);
    }

    @Override
    public final void onRejoinRequested() {
        pm.h3(new jj9(this, (byte) 14));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ur8 ur8Var = (ur8) this.b;
        bof bofVar = ur8Var.y;
        if (bofVar == null) {
            return;
        }
        boolean c0 = bofVar.c0();
        tr8 tr8Var = ur8Var.Q;
        if (c0) {
            pm.h3(tr8Var);
        } else {
            pm.r(tr8Var);
        }
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pm.h3(new cj9(this, arrayList, (byte) 19));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        wt9 wt9Var = ((ur8) this.b).x;
        if (wt9Var != null) {
            float f2 = i / i2;
            if (Math.abs(wt9Var.D0 - f2) >= 1.0E-4f) {
                wt9Var.D0 = f2;
                wt9Var.requestLayout();
            }
        }
    }

    @Override
    public final void p(float f, float f2) {
        do9 do9Var = (do9) this.b;
        co9 j0 = do9Var.j0(f, f2);
        co9 co9Var = do9Var.g0;
        if (j0 != co9Var) {
            co9Var = null;
        }
        do9Var.m0(co9Var);
    }

    @Override
    public final int q0() {
        switch (this.a) {
            case 9:
                return ((xb8) this.b).getHeight();
            default:
                return 0;
        }
    }

    @Override
    public final int r() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final e0d r0() {
        switch (this.a) {
            case 9:
                return ((xb8) this.b).s1.a;
            default:
                return null;
        }
    }

    public final void r2(String str, Bitmap bitmap) {
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 2) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void s(int i, int i2) {
        dl9 dl9Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && cq9Var.y != null && (dl9Var = yl9Var.a.U3) != null) {
            dl9Var.f(i, i2);
        }
    }

    @Override
    public final boolean s0(long j) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                wb8 wb8Var = xb8Var.s1;
                e0d e0dVar = wb8Var.a;
                if (e0dVar != null && (e0dVar.media instanceof ngc)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = ((ngc) wb8Var.a.media).call;
                    tLMethod.send_as = gg7.w1(xb8Var.g2).n1(j);
                    ConnectionsManager.getInstance(xb8Var.g2).sendRequest(tLMethod, null);
                    id6 id6Var = xb8Var.n0.E0;
                    if (id6Var != null) {
                        bnc C1 = gg7.w1(xb8Var.g2).C1(j);
                        tyb tybVar = id6Var.s;
                        if (tybVar != null) {
                            tybVar.flags = TLObject.setFlag(tybVar.flags, 2097152, true);
                            id6Var.s.default_send_as = C1;
                        }
                    }
                    xb8Var.b0(true);
                    xb8Var.F1.Q2(true);
                    xb8Var.F1.R(true);
                    xb8Var.W0(false);
                }
                return true;
            default:
                return false;
        }
    }

    public final void s2(long j, String str) {
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 0) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    @Override
    public final bnc t() {
        id6 id6Var;
        boolean z;
        switch (this.a) {
            case 9:
                efb efbVar = ((xb8) this.b).n0;
                if (efbVar == null || (id6Var = efbVar.E0) == null) {
                    return null;
                }
                tyb tybVar = id6Var.s;
                if (tybVar == null) {
                    z = false;
                } else {
                    z = !tybVar.messages_enabled;
                }
                if (z) {
                    return null;
                }
                return id6Var.l();
            default:
                return null;
        }
    }

    @Override
    public final void t0(boolean z, float[] fArr) {
        ((i2a) this.b).a0.d(z, fArr);
    }

    public final void t2(String str, u79 u79Var) {
        Rating rating;
        float f = u79Var.b;
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 3) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = u79Var.c;
        if (rating2 == null) {
            boolean b = u79Var.b();
            int i = u79Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        u79Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        u79Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, u79Var.a());
                        u79Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && u79Var.b()) ? -1.0f : -1.0f);
                        u79Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            u79Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final void u() {
        byte b = this.a;
    }

    @Override
    public final int u0(int i) {
        return 0;
    }

    public final void u2(String str, String str2) {
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 1) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final void v(float f) {
        byte b = this.a;
    }

    @Override
    public final boolean v0() {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar == null || !sVar.z()) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public final void v2(CharSequence charSequence, String str) {
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 1) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void w() {
        ad8 ad8Var = (ad8) this.b;
        int size = ad8Var.b.size();
        wb wbVar = ad8Var.W;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            ad8Var.W.setPivotY(0.0f);
            ad8Var.i0(false);
            return;
        }
        wbVar.invalidate();
        ad8Var.i0(true);
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.H2 == null) {
                    xa8 xa8Var = new xa8(xb8Var, xb8Var.getContext(), xb8Var.f1, xb8Var.n0.f, xb8Var.f0);
                    xb8Var.H2 = xa8Var;
                    xa8Var.p(new ya8(xb8Var));
                    xb8Var.addView(xb8Var.H2, g2i.e(-1, -1, 83));
                }
                if (xb8Var.H2.getAdapter() != null) {
                    xb8Var.H2.setDialogId(xb8Var.f1);
                    boolean z3 = xb8Var.s1.f;
                    xa8 xa8Var2 = xb8Var.H2;
                    if (z3) {
                        d57 adapter = xa8Var2.getAdapter();
                        if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                            adapter.A0 = null;
                            adapter.J = null;
                            ArrayList arrayList = adapter.E0;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            ArrayList arrayList2 = adapter.V;
                            if (arrayList2 != null) {
                                arrayList2.clear();
                            }
                            adapter.X = null;
                            adapter.Y = null;
                            ArrayList arrayList3 = adapter.y;
                            if (arrayList3 != null) {
                                arrayList3.clear();
                            }
                            ArrayList arrayList4 = adapter.M;
                            if (arrayList4 != null) {
                                arrayList4.clear();
                            }
                            ArrayList arrayList5 = adapter.N;
                            if (arrayList5 != null) {
                                arrayList5.clear();
                            }
                            ArrayList arrayList6 = adapter.Q;
                            if (arrayList6 != null) {
                                arrayList6.clear();
                            }
                            ArrayList arrayList7 = adapter.R;
                            if (arrayList7 != null) {
                                arrayList7.clear();
                            }
                            adapter.f();
                        }
                    } else {
                        d57 adapter2 = xa8Var2.getAdapter();
                        gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1));
                        iqb O0 = gg7.w1(xb8Var.g2).O0(Long.valueOf(-xb8Var.f1));
                        adapter2.getClass();
                        adapter2.p0 = O0;
                        xb8Var.H2.getAdapter().U(charSequence, xb8Var.F1.getCursorPosition(), null, false, false);
                    }
                }
                xb8Var.invalidate();
                return;
            default:
                return;
        }
    }

    public final void w2(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void x0() {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar != null) {
                    sVar.Z();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x1(float f) {
        sdb sdbVar = (sdb) this.b;
        jc8.e(sdbVar.l1).k(String.valueOf(c21.a.indexOf(sdbVar.s0.getCurrentBrush())), f);
        kjb kjbVar = sdbVar.g1;
        kjbVar.c = f;
        sdbVar.y0(kjbVar, null, false);
    }

    @Override
    public final void y(Editable editable) {
        ad8 ad8Var = (ad8) this.b;
        jw3 jw3Var = ad8Var.S;
        ad8Var.a = editable;
        jw3Var.setText(editable);
    }

    @Override
    public final boolean y0() {
        s8d b2;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.f1 < 0 || (b2 = gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1))) == null || iif.D(b2) || b2.bot) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final void z(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void z0() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).B0();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void A1() {
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void F1() {
    }

    private final void H1() {
    }

    private final void I1() {
    }

    private final void J1() {
    }

    private final void K1() {
    }

    private final void L1() {
    }

    private final void M1() {
    }

    private final void N1() {
    }

    private final void P1() {
    }

    private final void Q1() {
    }

    private final void S1() {
    }

    private final void T1() {
    }

    private final void U1() {
    }

    private final void V1() {
    }

    private final void W1() {
    }

    private final void c2() {
    }

    private final void d2() {
    }

    private final void m1() {
    }

    private final void m2() {
    }

    private final void n1() {
    }

    private final void n2() {
    }

    private final void o1() {
    }

    private final void p1() {
    }

    private final void p2() {
    }

    private final void q2() {
    }

    private final void r1() {
    }

    private final void s1() {
    }

    private final void w1() {
    }

    private final void x2() {
    }

    private final void y1() {
    }

    private final void y2() {
    }

    private final void z1() {
    }

    private final void z2() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void reset() {
    }

    private final void R1(float f) {
    }

    private final void X1(boolean z) {
    }

    private final void Y1(boolean z) {
    }

    private final void Z1(boolean z) {
    }

    private final void a2(boolean z) {
    }

    private final void e2(CharSequence charSequence) {
    }

    private final void f2(CharSequence charSequence) {
    }

    private final void g2(boolean z) {
    }

    private final void h1(float f) {
    }

    private final void h2(boolean z) {
    }

    private final void i1(float f) {
    }

    private final void k2(int i) {
    }

    private final void l2(int i) {
    }

    private final void t1(int i) {
    }

    private final void u1(int i) {
    }

    @Override
    public final void G(int i) {
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void Y(led ledVar) {
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override
    public final void onSeekFinished(cl clVar) {
    }

    @Override
    public final void onSeekStarted(cl clVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private final void q1(float f, int i) {
    }

    @Override
    public final void onError(bof bofVar, Exception exc) {
    }

    @Override
    public final void p0(int i, int i2) {
    }

    public fx6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fx6(byte b, boolean z) {
        this.a = b;
    }

    private final void b2(CharSequence charSequence, boolean z, boolean z2) {
    }

    private final void i2(View view, CharSequence charSequence, boolean z) {
    }

    private final void j2(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void S0(View view, float f, float f2) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    private final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
