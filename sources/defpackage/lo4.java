package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
public final class lo4 implements no4, b78, pw4, u9, bl6, yqa, jf1, hg4, zd8, o60, d1d, h33, es9, eq8, fda, h3d, ddc {
    public final byte a;
    public Object b;

    public lo4(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    public static boolean M0(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return false;
        }
        return true;
    }

    public static String T0(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    @Override
    public final pf1 A() {
        return ((ft8) this.b).W();
    }

    @Override
    public final void A0(long j) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.D = j;
        bsbVar.j = true;
        s39Var.w(true);
    }

    @Override
    public final void B0(jb4 jb4Var) {
        ((ft8) this.b).m0(jb4Var);
    }

    @Override
    public final void C() {
        ee4 ee4Var = ((l07) this.b).b0;
        if (ee4Var != null) {
            ee4Var.a.m0 = true;
        }
    }

    @Override
    public final boolean C0() {
        return !((c27) this.b).p.r();
    }

    @Override
    public final void D() {
        wb wbVar = ((xub) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void D0(int i, int i2) {
        ((zo9) this.b).q(i, i2);
    }

    @Override
    public final void E() {
        xub xubVar = (xub) this.b;
        if (xubVar.G0) {
            xubVar.G0 = false;
            return;
        }
        xubVar.O0.b(1);
        xubVar.s((v31) v31.a.get(0));
    }

    public final void E0(StringBuilder sb, Iterator it) {
        ly2 ly2Var = (ly2) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ly2.b(entry.getKey()));
            sb.append("=");
            sb.append(ly2.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ly2Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ly2.b(entry2.getKey()));
                sb.append("=");
                sb.append(ly2.b(entry2.getValue()));
            }
        }
    }

    @Override
    public final pf1 F() {
        tb6 tb6Var = ((ft8) this.b).D0;
        for (int i = 0; i < tb6Var.getChildCount(); i++) {
            if (tb6Var.getChildAt(i) instanceof pf1) {
                return (pf1) tb6Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void F0(long j) {
        HashMap G0 = G0();
        Integer num = (Integer) G0.get(Long.valueOf(j));
        Long valueOf = Long.valueOf(j);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        G0.put(valueOf, Integer.valueOf(i));
        S0(G0);
    }

    @Override
    public final void G() {
        s39 s39Var = (s39) this.b;
        s39Var.s(null, null, true);
        svb svbVar = ((ivb) s39Var).G0;
        ivb ivbVar = svbVar.b1;
        if (ivbVar != null) {
            ivbVar.s(null, null, true);
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            xubVar.h0();
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null) {
            jvbVar.setHasRoundVideo(false);
        }
        bsb bsbVar = svbVar.O1;
        if (bsbVar != null) {
            File file = bsbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bsbVar = svbVar.O1;
                bsbVar.o0 = null;
            }
            if (bsbVar.p0 != null) {
                try {
                    new File(svbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                svbVar.O1.p0 = null;
            }
        }
    }

    public final HashMap G0() {
        String[] split;
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    @Override
    public final void H(boolean z, float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar != null) {
            bsbVar.Z = f;
            bsbVar.j = true;
            m2d m2dVar = s39Var.e;
            if (m2dVar != null && m2dVar.U() != -9223372036854775807L) {
                s39Var.m(f * ((float) s39Var.e.U()));
            }
        }
    }

    public final boolean H0(String str) {
        String L0 = L0(str);
        if (!"1".equals(L0) && !Boolean.parseBoolean(L0)) {
            return false;
        }
        return true;
    }

    public final Integer I0(String str) {
        String L0 = L0(str);
        if (!TextUtils.isEmpty(L0)) {
            try {
                return Integer.valueOf(Integer.parseInt(L0));
            } catch (NumberFormatException unused) {
                Log.w("NotificationParams", "Couldn't parse value of " + T0(str) + "(" + L0 + ") into an int");
                return null;
            }
        }
        return null;
    }

    @Override
    public final void J(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.s0 = f;
        bsbVar.j = true;
        s39Var.y(true);
    }

    public final JSONArray J0(String str) {
        String L0 = L0(str);
        if (!TextUtils.isEmpty(L0)) {
            try {
                return new JSONArray(L0);
            } catch (JSONException unused) {
                Log.w("NotificationParams", "Malformed JSON for key " + T0(str) + ": " + L0 + ", falling back to default");
                return null;
            }
        }
        return null;
    }

    @Override
    public final long K() {
        return ((ft8) this.b).getCaptionsVideoPosition();
    }

    public final String K0(Resources resources, String str, String str2) {
        String[] strArr;
        String L0 = L0(str2);
        if (!TextUtils.isEmpty(L0)) {
            return L0;
        }
        String L02 = L0(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(L02)) {
            return null;
        }
        int identifier = resources.getIdentifier(L02, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", T0(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray J0 = J0(str2.concat("_loc_args"));
        if (J0 == null) {
            strArr = null;
        } else {
            int length = J0.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = J0.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + T0(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e);
            return null;
        }
    }

    @Override
    public final void K1(float f) {
        et8 et8Var = (et8) this.b;
        vn8.e(et8Var.a).k("-1", f);
        et8Var.e.setBrushSize(f);
    }

    @Override
    public final void L(int i, boolean z, boolean z2) {
        ro8 ro8Var = (ro8) this.b;
        ro8Var.removeSelfFromStack();
        if (!z) {
            ro8Var.h0(ro8Var.b, ro8Var.c, z2, i);
        }
    }

    public final String L0(String str) {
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
    public final void M(int i, int i2) {
        ((zo9) this.b).p(i, i2);
    }

    @Override
    public final boolean N() {
        boolean z;
        xub xubVar = (xub) this.b;
        if (xubVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            xubVar.x0(null, true);
        }
        return z;
    }

    public final void N0(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.U0) {
            return;
        }
        pVar.V0(true, false);
        pVar.R0(false);
        if (!(exc instanceof e1) && !(exc instanceof f1)) {
            el.t0(exc.getMessage(), pVar);
        } else {
            el.t0(xo6.M0(2131746966, null), pVar);
        }
    }

    @Override
    public final void O(boolean z) {
        s39 s39Var = (s39) this.b;
        if (s39Var.i()) {
            s39Var.I.getClass();
        }
        s39Var.x(-4, z);
    }

    public final void O0() {
        gu5[] gu5VarArr;
        gu5[] gu5VarArr2;
        ht5 ht5Var = (ht5) this.b;
        int i = ht5Var.L - 1;
        ht5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (gu5 gu5Var : ht5Var.N) {
            gu5Var.g();
            i2 += gu5Var.c0.a;
        }
        rmc[] rmcVarArr = new rmc[i2];
        int i3 = 0;
        for (gu5 gu5Var2 : ht5Var.N) {
            gu5Var2.g();
            int i4 = gu5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                gu5Var2.g();
                rmcVarArr[i3] = gu5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ht5Var.M = new smc(rmcVarArr);
        ht5Var.K.r(ht5Var);
    }

    @Override
    public final void P(float f, int i) {
        ArrayList arrayList;
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar != null && (arrayList = bsbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bsb) s39Var.d.T.get(i)).P = f;
        }
    }

    public final Bundle P0() {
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
    public final void Q(sye syeVar) {
        ab7 ab7Var = ((l07) this.b).e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new f60(ab7Var, syeVar, (byte) 1));
        }
    }

    public final ArrayList Q0() {
        String[] split;
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void R(zqa zqaVar) {
        gu5 gu5Var = (gu5) zqaVar;
        ht5 ht5Var = (ht5) this.b;
        ht5Var.K.R(ht5Var);
    }

    public final void R0(String str) {
        ArrayList Q0 = Q0();
        boolean z = false;
        for (int size = Q0.size() - 1; size >= 0; size--) {
            if (((String) Q0.get(size)).equalsIgnoreCase(str)) {
                Q0.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", Q0)).apply();
        }
    }

    @Override
    public final void S(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.P = f;
        s39Var.b();
    }

    public final void S0(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override
    public final ByteBuffer T() {
        c27 c27Var = (c27) this.b;
        c27Var.p.c();
        return (ByteBuffer) c27Var.p.f;
    }

    @Override
    public final Cursor U(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final FrameLayout V() {
        return (ft8) this.b;
    }

    @Override
    public final void W() {
        ((fx7) this.b).b();
    }

    @Override
    public final void W0(int i, int i2) {
        ((zo9) this.b).n(i, i2, null);
    }

    @Override
    public final long X() {
        return ((ft8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void Y() {
        ((l07) this.b).u();
    }

    @Override
    public final boolean Y0(int i, View view) {
        return false;
    }

    @Override
    public final void Z(long j) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.r0 = j;
        bsbVar.j = true;
        s39Var.y(true);
    }

    @Override
    public final void a(float f) {
        oq8 oq8Var = (oq8) this.b;
        nq8[] nq8VarArr = oq8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || nq8VarArr[1].getVisibility() == 0) {
            if (oq8Var.w) {
                nq8 nq8Var = nq8VarArr[0];
                nq8Var.setTranslationX((-f) * nq8Var.getMeasuredWidth());
                nq8VarArr[1].setTranslationX(nq8VarArr[0].getMeasuredWidth() - (f * nq8VarArr[0].getMeasuredWidth()));
            } else {
                nq8 nq8Var2 = nq8VarArr[0];
                nq8Var2.setTranslationX(nq8Var2.getMeasuredWidth() * f);
                nq8VarArr[1].setTranslationX((f * nq8VarArr[0].getMeasuredWidth()) - nq8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                nq8 nq8Var3 = nq8VarArr[0];
                nq8VarArr[0] = nq8VarArr[1];
                nq8VarArr[1] = nq8Var3;
                nq8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void a0(boolean z) {
        r7a r7aVar;
        svb svbVar = ((ivb) ((s39) this.b)).G0;
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            r7a r7aVar2 = null;
            if (!z) {
                if (xubVar.getSelectedEntity() instanceof r7a) {
                    svbVar.z1.x0(null, true);
                }
            } else if (!(xubVar.getSelectedEntity() instanceof r7a)) {
                td8 td8Var = svbVar.z1.v0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < td8Var.getChildCount()) {
                        View childAt = td8Var.getChildAt(i2);
                        if (childAt instanceof r7a) {
                            r7aVar = (r7a) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        r7aVar = null;
                        break;
                    }
                }
                if (r7aVar != null) {
                    xub xubVar2 = svbVar.z1;
                    td8 td8Var2 = xubVar2.v0;
                    while (true) {
                        if (i >= td8Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = td8Var2.getChildAt(i);
                        if (childAt2 instanceof r7a) {
                            r7aVar2 = (r7a) childAt2;
                            break;
                        }
                        i++;
                    }
                    xubVar2.x0(r7aVar2, true);
                }
            }
        }
    }

    @Override
    public final void b(l3d l3dVar) {
        Iterator it = ((yw8) this.b).h.iterator();
        while (it.hasNext()) {
            vw8 vw8Var = (vw8) it.next();
            vw8Var.i.execute(new bj8(vw8Var.h, l3dVar, (byte) 19));
        }
    }

    @Override
    public final void b0(Exception exc) {
        j3e.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        ab7 ab7Var = ((l07) this.b).e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new c60(ab7Var, exc, (byte) 1));
        }
    }

    @Override
    public final void c(v0d v0dVar) {
        fx7 fx7Var = (fx7) this.b;
        fx7Var.e.execute(new ar7(fx7Var, v0dVar, (byte) 15));
    }

    @Override
    public final void c0(float f, int i) {
        ArrayList arrayList;
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar != null && (arrayList = bsbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bsb) s39Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d(int i, boolean z) {
        boolean z2;
        oq8 oq8Var = (oq8) this.b;
        nq8[] nq8VarArr = oq8Var.n;
        if (nq8VarArr[0].e == i) {
            return;
        }
        if (i == oq8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        oq8Var.e = z2;
        nq8 nq8Var = nq8VarArr[1];
        nq8Var.e = i;
        nq8Var.setVisibility(0);
        oq8Var.w0(true);
        oq8Var.w = z;
        t7 t7Var = oq8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(xo6.M0(2131745320, null));
        } else {
            t7Var.setSearchFieldHint(xo6.M0(2131745323, null));
        }
    }

    @Override
    public final void d0() {
        ((l07) this.b).o1 = true;
    }

    @Override
    public final void e0(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.F = f;
        bsbVar.j = true;
        s39Var.w(true);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void f0() {
        ((fx7) this.b).e.execute(new j57(this, (byte) 15));
    }

    @Override
    public final void g(int i, int i2) {
        ((fx7) this.b).e.execute(new cv(this, i, i2, (byte) 13));
    }

    @Override
    public final void g0() {
        Iterator it = ((yw8) this.b).h.iterator();
        while (it.hasNext()) {
            vw8 vw8Var = (vw8) it.next();
            vw8Var.i.execute(new uw8(vw8Var.h, (byte) 1));
        }
    }

    @Override
    public final float get() {
        et8 et8Var = (et8) this.b;
        v31 currentBrush = et8Var.e.getCurrentBrush();
        int i = et8Var.a;
        if (currentBrush == null) {
            return vn8.e(i).i;
        }
        return vn8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((c27) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((c27) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((c27) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((c27) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((c27) this.b).n;
    }

    @Override
    public final float getContrastValue() {
        return y50.B(((c27) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((c27) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((c27) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((c27) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((c27) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return y50.A(((c27) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((c27) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return y50.A(((c27) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return y50.B(((c27) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((c27) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((c27) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((c27) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((c27) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((c27) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((c27) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((c27) this.b).e / 100.0f;
    }

    @Override
    public final void h(int i) {
        sv6 sv6Var;
        l07 l07Var = (l07) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (sv6Var = l07Var.g1) != null) {
            sv6Var.d(i);
        }
        ab7 ab7Var = l07Var.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new cf(ab7Var, i, (byte) 5));
        }
    }

    @Override
    public final void h0(sye syeVar) {
        ab7 ab7Var = ((l07) this.b).e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new f60(ab7Var, syeVar, (byte) 0));
        }
    }

    @Override
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((fx7) this.b).t = true;
        }
        fx7 fx7Var = (fx7) this.b;
        fx7Var.s = j;
        fx7Var.e.execute(new wt2(this, j, z, (byte) 1));
    }

    @Override
    public final void i0(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.E = f;
        bsbVar.j = true;
        s39Var.w(true);
    }

    @Override
    public final void j(boolean z) {
        ab7 ab7Var = ((l07) this.b).e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new gwc((byte) 3, ab7Var, z));
        }
    }

    @Override
    public final void j0() {
        xub xubVar = (xub) this.b;
        xubVar.h0.a.g();
        xubVar.H0.setViewHidden(false);
    }

    @Override
    public final void k(float f) {
        ((fx7) this.b).e.execute(new iv(this, f, (byte) 3));
    }

    @Override
    public final long k0() {
        return ((ft8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void k1(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo4.k1(java.lang.Object):void");
    }

    @Override
    public final void l(long j) {
        l07 l07Var = (l07) this.b;
        l07Var.r1 = true;
        ab7 ab7Var = l07Var.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new jv(ab7Var, j, (byte) 2));
        }
    }

    @Override
    public final void l0(j3d j3dVar) {
        Iterator it = ((yw8) this.b).h.iterator();
        while (it.hasNext()) {
            vw8 vw8Var = (vw8) it.next();
            v0d a = v0d.a(j3dVar, -9223372036854775807L);
            vw8Var.i.execute(new r98(vw8Var, vw8Var.h, a, (byte) 19));
        }
    }

    @Override
    public final void m(int i) {
        bq2 bq2Var = ((s39) this.b).I;
        if (bq2Var != null) {
            ArrayList arrayList = bq2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                aq2 aq2Var = (aq2) obj;
                if (aq2Var.a == i) {
                    aq2Var.b.f(true, 1.0f);
                    bq2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void n() {
        ro8 ro8Var = (ro8) this.b;
        int size = ro8Var.b.size();
        wb wbVar = ro8Var.W;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            ro8Var.W.setPivotY(0.0f);
            ro8Var.i0(false);
            return;
        }
        wbVar.invalidate();
        ro8Var.i0(true);
    }

    @Override
    public final void n0(e33 e33Var) {
        vz7 vz7Var = (vz7) this.b;
        vz7Var.w1 = true;
        String str = e33Var.c;
        vz7Var.G1.setText(str);
        vz7Var.C0(str, e33Var);
        vz7Var.w1 = false;
        cn.h3(new j57(this, (byte) 20), 300L);
        vz7Var.I1.requestFocus();
        uz7 uz7Var = vz7Var.I1;
        uz7Var.setSelection(uz7Var.length());
    }

    @Override
    public final void o(boolean z) {
        ft8 ft8Var = (ft8) this.b;
        PhotoViewer photoViewer = ft8Var.Y1;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            if (z) {
                if (m2dVar.c0()) {
                    ft8Var.X1 = true;
                    photoViewer.o();
                    photoViewer.J2.f0();
                }
            } else if (ft8Var.X1) {
                ft8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.U0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final void o0(pf1 pf1Var) {
        ((ft8) this.b).U(pf1Var);
    }

    @Override
    public final void onFirstFrameRendered() {
        Iterator it = ((yw8) this.b).h.iterator();
        while (it.hasNext()) {
            vw8 vw8Var = (vw8) it.next();
            vw8Var.i.execute(new uw8(vw8Var.h, (byte) 2));
        }
    }

    @Override
    public final void p(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.u0 = f;
        bsbVar.j = true;
        s39Var.b();
    }

    @Override
    public final void p0(float f, int i) {
        ArrayList arrayList;
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar != null && (arrayList = bsbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bsb) s39Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void q(Object obj) {
        t9 t9Var = (t9) obj;
        hz4 hz4Var = (hz4) this.b;
        dz4 dz4Var = (dz4) hz4Var.F.pollLast();
        if (dz4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = dz4Var.a;
        int i = dz4Var.b;
        ey4 u = hz4Var.c.u(str);
        if (u == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        u.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void q0(float f) {
        bsb bsbVar = ((s39) this.b).d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.a0 = f;
        bsbVar.j = true;
    }

    @Override
    public final void r0() {
        ((s39) this.b).p(null);
    }

    @Override
    public final void s(Editable editable) {
        ro8 ro8Var = (ro8) this.b;
        g14 g14Var = ro8Var.S;
        ro8Var.a = editable;
        g14Var.setText(editable);
    }

    @Override
    public final void s0() {
        ee4 ee4Var = ((l07) this.b).b0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override
    public final FrameLayout t() {
        return ((ft8) this.b).Y1.i0;
    }

    @Override
    public final void t0(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.t0 = f;
        bsbVar.j = true;
        s39Var.y(true);
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final h8c u() {
        return ((ft8) this.b).v1;
    }

    @Override
    public final void u0() {
        xub xubVar = (xub) this.b;
        if (xubVar.n0 != null) {
            xubVar.x0(null, true);
        }
        xubVar.H0.setViewHidden(true);
    }

    @Override
    public final void v(float f) {
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar == null) {
            return;
        }
        bsbVar.G = f;
        bsbVar.j = true;
        s39Var.b();
    }

    @Override
    public final void v0(float f, int i) {
        ((hk6) this.b).c(f);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((hk6) this.b).c(f);
    }

    @Override
    public final void w0(long j, int i, long j2) {
        ab7 ab7Var = ((l07) this.b).e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new e60(ab7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void x(int i, int i2) {
        ((zo9) this.b).j(i, i2);
    }

    @Override
    public final void x0(int i, long j) {
        ArrayList arrayList;
        s39 s39Var = (s39) this.b;
        bsb bsbVar = s39Var.d;
        if (bsbVar != null && (arrayList = bsbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bsb) s39Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void y(long j, boolean z) {
        s39 s39Var = (s39) this.b;
        if (!z) {
            s39Var.m(j);
            return;
        }
        m2d m2dVar = s39Var.e;
        if (m2dVar != null) {
            m2dVar.p0(j, true);
        } else if (s39Var.i()) {
            s39Var.I.m(j, true);
        } else {
            m2d m2dVar2 = s39Var.H;
            if (m2dVar2 != null) {
                m2dVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void y0(long j) {
        ae4 ae4Var;
        PhotoViewer photoViewer = ((ft8) this.b).Y1;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null && (ae4Var = m2dVar.d) != null && ae4Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    @Override
    public final void z() {
        ((l07) this.b).q1 = true;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void m0() {
    }

    public lo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lo4(byte b, boolean z) {
        this.a = b;
    }

    public lo4(Bundle bundle) {
        this.a = (byte) 23;
        this.b = new Bundle(bundle);
    }

    public lo4(int i) {
        this.a = (byte) 6;
        this.b = pq7.v1(i).d4;
    }

    public lo4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 5;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public lo4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
