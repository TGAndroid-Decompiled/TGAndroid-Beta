package defpackage;

import android.content.ComponentName;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
public final class kc5 implements vk6, qqa, df1, ag4, ud8, m60, ike, z23, yr9, zp8, xca, nme, hwd, ene, nw9, sz9, hx9 {
    public final byte a;
    public Object b;

    public kc5() {
        this.a = (byte) 21;
        this.b = new g4a((byte) 28);
    }

    public static boolean W0(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return false;
        }
        return true;
    }

    public static String h1(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    @Override
    public final FrameLayout A() {
        return ((bt8) this.b).Y1.i0;
    }

    @Override
    public final void A0() {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.M0();
        jo3 jo3Var = ey9Var.C0;
        if (jo3Var == null) {
            return;
        }
        jo3Var.setLocked(ey9Var.r0());
    }

    @Override
    public final krd B() {
        return ((bt8) this.b).v1;
    }

    @Override
    public final void B0() {
        qub qubVar = (qub) this.b;
        qubVar.h0.a.g();
        qubVar.H0.setViewHidden(false);
    }

    @Override
    public final void C(long j, boolean z) {
        n39 n39Var = (n39) this.b;
        if (!z) {
            n39Var.m(j);
            return;
        }
        rle rleVar = n39Var.e;
        if (rleVar != null) {
            rleVar.p0(j, true);
        } else if (n39Var.i()) {
            n39Var.I.m(j, true);
        } else {
            rle rleVar2 = n39Var.H;
            if (rleVar2 != null) {
                rleVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void C0(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null && (arrayList = urbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((urb) n39Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C1() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    uz9 uz9Var = oz9Var.a;
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.g();
                    }
                    uz9Var.s3.onContentChanged();
                    return;
                }
                return;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    uz9 uz9Var2 = nz9Var.a;
                    iy9 iy9Var2 = uz9Var2.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.g();
                    }
                    uz9Var2.s3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void D() {
        ((d07) this.b).q1 = true;
    }

    @Override
    public final void D0(w23 w23Var) {
        rz7 rz7Var = (rz7) this.b;
        rz7Var.w1 = true;
        String str = w23Var.c;
        rz7Var.G1.setText(str);
        rz7Var.C0(str, w23Var);
        rz7Var.w1 = false;
        an.i3(new c57(this, (byte) 20), 300L);
        rz7Var.I1.requestFocus();
        qz7 qz7Var = rz7Var.I1;
        qz7Var.setSelection(qz7Var.length());
    }

    @Override
    public final void D1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.E = f;
        urbVar.j = true;
        n39Var.w(true);
    }

    @Override
    public final jf1 E() {
        return ((bt8) this.b).W();
    }

    @Override
    public final void E0(rz9 rz9Var, View view) {
        ey9 ey9Var = (ey9) this.b;
        y66 K = y66.K(ey9Var, view);
        K.h0 = true;
        ey9Var.B0 = h0a.c(K, ey9Var, ey9Var.getParentActivity(), ey9Var.getResourceProvider(), rz9Var, false);
    }

    @Override
    public final qpd F0() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var == null) {
                    return null;
                }
                return oz9Var.a.getTextSelectionHelper();
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var == null) {
                    return null;
                }
                return nz9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void G(ix9 ix9Var, int i, int i2) {
        cz9 cz9Var;
        qpd textSelectionHelper;
        c3a c3aVar = (c3a) this.b;
        if (!c3aVar.K && i != i2 && (cz9Var = c3aVar.I) != null && (textSelectionHelper = cz9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != c3aVar) {
                c3aVar.post(new a21(this, ix9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void G0(int i, int i2) {
        ((to9) this.b).q(i, i2);
    }

    @Override
    public final void G1(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null && (arrayList = urbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((urb) n39Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void H() {
        wb wbVar = ((qub) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void H0(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.P = f;
        n39Var.b();
    }

    @Override
    public final int I(View view) {
        return ap9.y(view) - ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void I0() {
        xd4 xd4Var = ((d07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override
    public final void J() {
        qub qubVar = (qub) this.b;
        if (qubVar.G0) {
            qubVar.G0 = false;
            return;
        }
        qubVar.O0.b(1);
        qubVar.s((p31) p31.a.get(0));
    }

    @Override
    public final void J0(long j) {
        td4 td4Var;
        PhotoViewer photoViewer = ((bt8) this.b).Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar != null && (td4Var = rleVar.d) != null && td4Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    @Override
    public final void K() {
        xd4 xd4Var = ((d07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a.m0 = true;
        }
    }

    @Override
    public final void K0(db4 db4Var) {
        ((bt8) this.b).n0(db4Var);
    }

    @Override
    public final void L(int i) {
        ((ey9) this.b).y0(74, i);
    }

    @Override
    public final void L0() {
        qub qubVar = (qub) this.b;
        if (qubVar.n0 != null) {
            qubVar.x0(null, true);
        }
        qubVar.H0.setViewHidden(true);
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override
    public final void M0(long j, int i, long j2) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new c60(sa7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final jf1 N() {
        lb6 lb6Var = ((bt8) this.b).D0;
        for (int i = 0; i < lb6Var.getChildCount(); i++) {
            if (lb6Var.getChildAt(i) instanceof jf1) {
                return (jf1) lb6Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null && charSequence != null && charSequence.length() > 0) {
                    oz9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null && charSequence != null && charSequence.length() > 0) {
                    nz9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void N1(float f) {
        at8 at8Var = (at8) this.b;
        rn8.e(at8Var.a).k("-1", f);
        at8Var.e.setBrushSize(f);
    }

    @Override
    public final void O() {
        int i;
        ey9 ey9Var = (ey9) this.b;
        iz9 iz9Var = ey9Var.T.y3;
        if (iz9Var != null && iz9Var.w() && ey9Var.T.N4()) {
            i = 1;
        } else {
            i = 0;
        }
        ey9Var.K0(i, true);
        ey9Var.L0();
        ey9Var.J0();
    }

    public final void O0(StringBuilder sb, Iterator it) {
        dw3 dw3Var = (dw3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(dw3.c(entry.getKey()));
            sb.append("=");
            sb.append(dw3.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) dw3Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(dw3.c(entry2.getKey()));
                sb.append("=");
                sb.append(dw3.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final View O1(int i) {
        return ((ap9) this.b).q(i);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ((bk6) this.b).c(f);
    }

    public final defpackage.sh8 P0(defpackage.sa7 r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.P0(sa7):sh8");
    }

    public final boolean Q0(String str) {
        String U0 = U0(str);
        if (!"1".equals(U0) && !Boolean.parseBoolean(U0)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override
    public final long R() {
        return ((bt8) this.b).getCaptionsVideoPosition();
    }

    public final Integer R0(String str) {
        String U0 = U0(str);
        if (!TextUtils.isEmpty(U0)) {
            try {
                return Integer.valueOf(Integer.parseInt(U0));
            } catch (NumberFormatException unused) {
                Log.w("NotificationParams", "Couldn't parse value of " + h1(str) + "(" + U0 + ") into an int");
                return null;
            }
        }
        return null;
    }

    @Override
    public final void R1(float f) {
        urb urbVar = ((n39) this.b).d;
        if (urbVar == null) {
            return;
        }
        urbVar.a0 = f;
        urbVar.j = true;
    }

    @Override
    public final void S() {
        n39 n39Var = (n39) this.b;
        n39Var.s(null, null, true);
        lvb lvbVar = ((bvb) n39Var).G0;
        bvb bvbVar = lvbVar.b1;
        if (bvbVar != null) {
            bvbVar.s(null, null, true);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            qubVar.h0();
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            cvbVar.setHasRoundVideo(false);
        }
        urb urbVar = lvbVar.O1;
        if (urbVar != null) {
            File file = urbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                urbVar = lvbVar.O1;
                urbVar.o0 = null;
            }
            if (urbVar.p0 != null) {
                try {
                    new File(lvbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                lvbVar.O1.p0 = null;
            }
        }
    }

    public final JSONArray S0(String str) {
        String U0 = U0(str);
        if (!TextUtils.isEmpty(U0)) {
            try {
                return new JSONArray(U0);
            } catch (JSONException unused) {
                Log.w("NotificationParams", "Malformed JSON for key " + h1(str) + ": " + U0 + ", falling back to default");
                return null;
            }
        }
        return null;
    }

    @Override
    public final boolean T() {
        boolean z;
        qub qubVar = (qub) this.b;
        if (qubVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            qubVar.x0(null, true);
        }
        return z;
    }

    public final String T0(Resources resources, String str, String str2) {
        String[] strArr;
        String U0 = U0(str2);
        if (!TextUtils.isEmpty(U0)) {
            return U0;
        }
        String U02 = U0(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(U02)) {
            return null;
        }
        int identifier = resources.getIdentifier(U02, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", h1(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray S0 = S0(str2.concat("_loc_args"));
        if (S0 == null) {
            strArr = null;
        } else {
            int length = S0.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = S0.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + h1(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e);
            return null;
        }
    }

    @Override
    public final void T1() {
        ((n39) this.b).p(null);
    }

    @Override
    public final void U(int i, boolean z, boolean z2) {
        no8 no8Var = (no8) this.b;
        no8Var.removeSelfFromStack();
        if (!z) {
            no8Var.i0(no8Var.b, no8Var.c, z2, i);
        }
    }

    public final String U0(String str) {
        String replace;
        Bundle bundle = (Bundle) this.b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            if (!str.startsWith("gcm.n.")) {
                replace = str;
            } else {
                replace = str.replace("gcm.n.", "gcm.notification.");
            }
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    @Override
    public final void V() {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.M0 = ey9Var.O0;
        ey9Var.H0(false, false);
        ey9Var.K0(2, true);
    }

    @Override
    public final int V0() {
        ap9 ap9Var = (ap9) this.b;
        return ap9Var.n - ap9Var.B();
    }

    @Override
    public final FrameLayout W() {
        return (bt8) this.b;
    }

    @Override
    public final void X0(long j) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.r0 = j;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override
    public final int X1(View view) {
        return ap9.v(view) + ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void Y(boolean z, float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null) {
            urbVar.Z = f;
            urbVar.j = true;
            rle rleVar = n39Var.e;
            if (rleVar != null && rleVar.U() != -9223372036854775807L) {
                n39Var.m(f * ((float) n39Var.e.U()));
            }
        }
    }

    @Override
    public final ppd Y0() {
        switch (this.a) {
            case 26:
                return (ew9) this.b;
            default:
                return (r0a) this.b;
        }
    }

    @Override
    public final void Z(yhg yhgVar) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 1));
        }
    }

    public final void Z0(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.U0) {
            return;
        }
        pVar.V0(true, false);
        pVar.R0(false);
        if (!(exc instanceof e1) && !(exc instanceof f1)) {
            dl.t0(exc.getMessage(), pVar);
        } else {
            dl.t0(qo6.M0(2131746969, null), pVar);
        }
    }

    @Override
    public final void Z1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.t0 = f;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override
    public final void a(float f) {
        jq8 jq8Var = (jq8) this.b;
        iq8[] iq8VarArr = jq8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || iq8VarArr[1].getVisibility() == 0) {
            if (jq8Var.w) {
                iq8 iq8Var = iq8VarArr[0];
                iq8Var.setTranslationX((-f) * iq8Var.getMeasuredWidth());
                iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth() - (f * iq8VarArr[0].getMeasuredWidth()));
            } else {
                iq8 iq8Var2 = iq8VarArr[0];
                iq8Var2.setTranslationX(iq8Var2.getMeasuredWidth() * f);
                iq8VarArr[1].setTranslationX((f * iq8VarArr[0].getMeasuredWidth()) - iq8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                iq8 iq8Var3 = iq8VarArr[0];
                iq8VarArr[0] = iq8VarArr[1];
                iq8VarArr[1] = iq8Var3;
                iq8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final long a0() {
        return ((bt8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void a1(CharSequence charSequence) {
        cz9 cz9Var = ((c3a) this.b).I;
        if (cz9Var != null && charSequence != null && charSequence.length() > 0) {
            cz9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void b(rme rmeVar) {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new wi8(qw8Var.h, rmeVar, (byte) 19));
        }
    }

    @Override
    public final void b0(rqa rqaVar) {
        xt5 xt5Var = (xt5) rqaVar;
        ys5 ys5Var = (ys5) this.b;
        ys5Var.K.b0(ys5Var);
    }

    public final void b1() {
        xt5[] xt5VarArr;
        xt5[] xt5VarArr2;
        ys5 ys5Var = (ys5) this.b;
        int i = ys5Var.L - 1;
        ys5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (xt5 xt5Var : ys5Var.N) {
            xt5Var.b();
            i2 += xt5Var.c0.a;
        }
        v5e[] v5eVarArr = new v5e[i2];
        int i3 = 0;
        for (xt5 xt5Var2 : ys5Var.N) {
            xt5Var2.b();
            int i4 = xt5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                xt5Var2.b();
                v5eVarArr[i3] = xt5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ys5Var.M = new w5e(v5eVarArr);
        ys5Var.K.w(ys5Var);
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null && (arrayList = urbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((urb) n39Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(ake akeVar) {
        bx7 bx7Var = (bx7) this.b;
        bx7Var.e.execute(new vq7(bx7Var, akeVar, (byte) 15));
    }

    @Override
    public final void c0(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.s0 = f;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override
    public final jn0 c1() {
        switch (this.a) {
            case 26:
                return ((ew9) this.b).a;
            default:
                return ((r0a) this.b).a;
        }
    }

    @Override
    public final void d(int i, boolean z) {
        boolean z2;
        jq8 jq8Var = (jq8) this.b;
        iq8[] iq8VarArr = jq8Var.n;
        if (iq8VarArr[0].e == i) {
            return;
        }
        if (i == jq8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jq8Var.e = z2;
        iq8 iq8Var = iq8VarArr[1];
        iq8Var.e = i;
        iq8Var.setVisibility(0);
        jq8Var.w0(true);
        jq8Var.w = z;
        t7 t7Var = jq8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(qo6.M0(2131745323, null));
        } else {
            t7Var.setSearchFieldHint(qo6.M0(2131745326, null));
        }
    }

    @Override
    public final boolean d1() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var == null || !oz9Var.a.e5()) {
                    return false;
                }
                return true;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var == null || !nz9Var.a.e5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(ix9 ix9Var) {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    uz9 uz9Var = oz9Var.a;
                    uz9Var.r4(ix9Var);
                    uz9Var.s3.X(ix9Var, true);
                    return;
                }
                return;
            case 27:
            default:
                cz9 cz9Var = ((c3a) this.b).I;
                if (cz9Var != null) {
                    uz9 uz9Var2 = cz9Var.a;
                    uz9Var2.r4(ix9Var);
                    uz9Var2.s3.X(ix9Var, true);
                    return;
                }
                return;
            case 28:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    uz9 uz9Var3 = nz9Var.a;
                    uz9Var3.r4(ix9Var);
                    uz9Var3.s3.X(ix9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e0(float f, int i) {
        ((bk6) this.b).c(f);
    }

    @Override
    public final void e1(boolean z) {
        k7a k7aVar;
        lvb lvbVar = ((bvb) ((n39) this.b)).G0;
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            k7a k7aVar2 = null;
            if (!z) {
                if (qubVar.getSelectedEntity() instanceof k7a) {
                    lvbVar.z1.x0(null, true);
                }
            } else if (!(qubVar.getSelectedEntity() instanceof k7a)) {
                od8 od8Var = lvbVar.z1.v0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < od8Var.getChildCount()) {
                        View childAt = od8Var.getChildAt(i2);
                        if (childAt instanceof k7a) {
                            k7aVar = (k7a) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        k7aVar = null;
                        break;
                    }
                }
                if (k7aVar != null) {
                    qub qubVar2 = lvbVar.z1;
                    od8 od8Var2 = qubVar2.v0;
                    while (true) {
                        if (i >= od8Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = od8Var2.getChildAt(i);
                        if (childAt2 instanceof k7a) {
                            k7aVar2 = (k7a) childAt2;
                            break;
                        }
                        i++;
                    }
                    qubVar2.x0(k7aVar2, true);
                }
            }
        }
    }

    @Override
    public final void f0(jn0 jn0Var) {
        ey9 ey9Var = (ey9) this.b;
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockMap) && an.L1(ey9Var)) {
            t42 t42Var = new t42(ey9Var.getParentActivity(), ey9Var, false, false, false, ey9Var.getResourceProvider());
            t42Var.g3 = new wph((byte) 25);
            t42Var.T0 = true;
            t42Var.E2.setVisibility(8);
            t42Var.y4 = new fl8(ey9Var, jn0Var, t42Var, (byte) 6);
            t42Var.v0();
            t42Var.show();
        }
    }

    public final Bundle f1() {
        Bundle bundle = (Bundle) this.b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    @Override
    public final void f2() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    oz9Var.a.f4();
                    return;
                }
                return;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    nz9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    public final void g1(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void g2(long j) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.D = j;
        urbVar.j = true;
        n39Var.w(true);
    }

    @Override
    public final float get() {
        at8 at8Var = (at8) this.b;
        p31 currentBrush = at8Var.e.getCurrentBrush();
        int i = at8Var.a;
        if (currentBrush == null) {
            return rn8.e(i).i;
        }
        return rn8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final void h(int i) {
        lv6 lv6Var;
        d07 d07Var = (d07) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (lv6Var = d07Var.g1) != null) {
            lv6Var.d(i);
        }
        sa7 sa7Var = d07Var.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new bf(sa7Var, i, (byte) 5));
        }
    }

    @Override
    public final void h0(int i, int i2) {
        ((to9) this.b).p(i, i2);
    }

    @Override
    public final void i(int i, int i2) {
        ((bx7) this.b).e.execute(new av(this, i, i2, (byte) 12));
    }

    @Override
    public final void i0() {
        ((bx7) this.b).b();
    }

    @Override
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((bx7) this.b).t = true;
        }
        bx7 bx7Var = (bx7) this.b;
        bx7Var.s = j;
        bx7Var.e.execute(new ot2(this, j, z, (byte) 1));
    }

    @Override
    public final int j0() {
        return ((ap9) this.b).F();
    }

    @Override
    public final void k(boolean z) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new lfe((byte) 3, sa7Var, z));
        }
    }

    @Override
    public final void k0() {
        ((d07) this.b).u();
    }

    @Override
    public final void l(float f) {
        ((bx7) this.b).e.execute(new gv(this, f, (byte) 3));
    }

    @Override
    public final void l0() {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new pw8(qw8Var.h, (byte) 1));
        }
    }

    @Override
    public final void m(int i) {
        tp2 tp2Var = ((n39) this.b).I;
        if (tp2Var != null) {
            ArrayList arrayList = tp2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sp2 sp2Var = (sp2) obj;
                if (sp2Var.a == i) {
                    sp2Var.b.f(true, 1.0f);
                    tp2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void m0(tz9 tz9Var, View view) {
        ey9 ey9Var = (ey9) this.b;
        y66 K = y66.K(ey9Var, view);
        K.h0 = true;
        ey9Var.getParentActivity();
        ey9Var.getResourceProvider();
        ey9Var.B0 = h0a.b(K, ey9Var, tz9Var, false);
    }

    @Override
    public final void n(long j) {
        d07 d07Var = (d07) this.b;
        d07Var.r1 = true;
        sa7 sa7Var = d07Var.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new hv(sa7Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(Exception exc) {
        rmf.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 1));
        }
    }

    @Override
    public final void n1(int i, int i2) {
        iy9 iy9Var;
        iy9 iy9Var2;
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null && (iy9Var = oz9Var.a.U3) != null) {
                    iy9Var.f(i, i2);
                    return;
                }
                return;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null && (iy9Var2 = nz9Var.a.U3) != null) {
                    iy9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean o(float f) {
        int[] iArr;
        ey9 ey9Var = (ey9) this.b;
        FrameLayout frameLayout = ey9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        ey9Var.H0(z, true);
        return z;
    }

    @Override
    public final void o0() {
        ((d07) this.b).o1 = true;
    }

    @Override
    public final void o1(int i, int i2) {
        ((to9) this.b).n(i, i2, null);
    }

    @Override
    public final void onContentChanged() {
        ey9 ey9Var = (ey9) this.b;
        if (ey9Var.C0 != null) {
            boolean r3 = ey9Var.T.r3();
            ey9Var.P0 = r3;
            ey9Var.C0.h(r3);
            ey9Var.C0.invalidate();
        }
        jo3 jo3Var = ey9Var.C0;
        if (jo3Var != null) {
            jo3Var.setLocked(ey9Var.r0());
        }
        Runnable runnable = ey9Var.Q0;
        an.r(runnable);
        an.i3(runnable, 1000L);
    }

    @Override
    public final void onFirstFrameRendered() {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new pw8(qw8Var.h, (byte) 2));
        }
    }

    @Override
    public final boolean p() {
        c3a c3aVar = (c3a) this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null) {
            return cz9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void p0() {
        ey9 ey9Var = (ey9) this.b;
        int i = 0;
        ey9Var.H0(false, true);
        int i2 = ey9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        ey9Var.K0(i, true);
    }

    @Override
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override
    public final void q(p3a p3aVar, String str) {
        ey9 ey9Var = (ey9) this.b;
        r1e r1eVar = ey9Var.D0;
        if (r1eVar == null) {
            r1eVar = new r1e(new ui9(this, (byte) 8), ey9Var.getResourceProvider());
            ey9Var.D0 = r1eVar;
        }
        r1eVar.k(p3aVar, str);
    }

    @Override
    public final void q0() {
        ((bx7) this.b).e.execute(new c57(this, (byte) 15));
    }

    @Override
    public final void q1(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null && (arrayList = urbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((urb) n39Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void r(boolean z) {
        bt8 bt8Var = (bt8) this.b;
        PhotoViewer photoViewer = bt8Var.Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            if (z) {
                if (rleVar.c0()) {
                    bt8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                }
            } else if (bt8Var.X1) {
                bt8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.U0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final void r0(yhg yhgVar) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 0));
        }
    }

    @Override
    public final void s() {
        switch (this.a) {
            case 26:
                ew9 ew9Var = (ew9) this.b;
                oz9 oz9Var = ew9Var.S;
                if (oz9Var != null) {
                    oz9Var.a.c4(ew9Var.a);
                    return;
                }
                return;
            default:
                r0a r0aVar = (r0a) this.b;
                nz9 nz9Var = r0aVar.R;
                if (nz9Var != null) {
                    nz9Var.a.c4(r0aVar.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void s0(boolean z) {
        n39 n39Var = (n39) this.b;
        if (n39Var.i()) {
            n39Var.I.getClass();
        }
        n39Var.x(-4, z);
    }

    @Override
    public final void t(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.u0 = f;
        urbVar.j = true;
        n39Var.b();
    }

    @Override
    public final void t0(pme pmeVar) {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            ake a = ake.a(pmeVar, -9223372036854775807L);
            qw8Var.i.execute(new m98(qw8Var, qw8Var.h, a, (byte) 19));
        }
    }

    @Override
    public final void t1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.F = f;
        urbVar.j = true;
        n39Var.w(true);
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        no8 no8Var = (no8) this.b;
        int size = no8Var.b.size();
        wb wbVar = no8Var.W;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            no8Var.W.setPivotY(0.0f);
            no8Var.j0(false);
            return;
        }
        wbVar.invalidate();
        no8Var.j0(true);
    }

    @Override
    public final void v(int i, int i2) {
        iy9 iy9Var;
        c3a c3aVar = (c3a) this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null && (iy9Var = cz9Var.a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    @Override
    public final long v0() {
        return ((bt8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    @Override
    public final void x(Editable editable) {
        no8 no8Var = (no8) this.b;
        b14 b14Var = no8Var.S;
        no8Var.a = editable;
        b14Var.setText(editable);
    }

    @Override
    public final void y(int i, int i2) {
        ((to9) this.b).j(i, i2);
    }

    @Override
    public final void y0(jf1 jf1Var) {
        ((bt8) this.b).U(jf1Var);
    }

    @Override
    public final void z(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.G = f;
        urbVar.j = true;
        n39Var.b();
    }

    @Override
    public final y66 z0(View view) {
        return y66.K((ey9) this.b, view);
    }

    @Override
    public final void z1(Editable editable) {
        c3a c3aVar = (c3a) this.b;
        jn0 jn0Var = c3aVar.a;
        if (jn0Var != null) {
            jn0Var.s = true;
            jn0Var.r = c3aVar.r.u2;
        }
        c3aVar.w();
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null) {
            cz9Var.a();
        }
    }

    public kc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kc5(byte b) {
        this.a = b;
    }

    public kc5(Bundle bundle) {
        this.a = (byte) 14;
        this.b = new Bundle(bundle);
    }

    @Override
    public final void F() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void d0() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void I1(ix9 ix9Var) {
    }

    @Override
    public final void g0(int i) {
    }

    @Override
    public final void X(ix9 ix9Var, boolean z) {
    }
}
