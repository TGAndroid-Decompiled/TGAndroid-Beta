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
public final class jo4 implements lo4, n68, nw4, u9, zk6, ypa, hf1, fg4, zc8, o60, rzc, f33, er9, ep8, fca, w1d, sbc {
    public final byte a;
    public Object b;

    public jo4(byte b) {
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
    public final nf1 A() {
        return ((fs8) this.b).W();
    }

    @Override
    public final boolean A0() {
        return !((n17) this.b).p.r();
    }

    @Override
    public final void B0(hb4 hb4Var) {
        ((fs8) this.b).n0(hb4Var);
    }

    @Override
    public final void C() {
        ce4 ce4Var = ((wz6) this.b).b0;
        if (ce4Var != null) {
            ce4Var.a.m0 = true;
        }
    }

    @Override
    public final void C0(int i, int i2) {
        ((zn9) this.b).q(i, i2);
    }

    @Override
    public final void D() {
        wb wbVar = ((ytb) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void D0(long j) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.D = j;
        crbVar.j = true;
        s29Var.w(true);
    }

    @Override
    public final void E() {
        ytb ytbVar = (ytb) this.b;
        if (ytbVar.G0) {
            ytbVar.G0 = false;
            return;
        }
        ytbVar.O0.b(1);
        ytbVar.s((t31) t31.a.get(0));
    }

    public final void E0(StringBuilder sb, Iterator it) {
        jy2 jy2Var = (jy2) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(jy2.b(entry.getKey()));
            sb.append("=");
            sb.append(jy2.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) jy2Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(jy2.b(entry2.getKey()));
                sb.append("=");
                sb.append(jy2.b(entry2.getValue()));
            }
        }
    }

    @Override
    public final nf1 F() {
        qb6 qb6Var = ((fs8) this.b).D0;
        for (int i = 0; i < qb6Var.getChildCount(); i++) {
            if (qb6Var.getChildAt(i) instanceof nf1) {
                return (nf1) qb6Var.getChildAt(i);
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
        s29 s29Var = (s29) this.b;
        s29Var.s(null, null, true);
        uub uubVar = ((jub) s29Var).G0;
        jub jubVar = uubVar.b1;
        if (jubVar != null) {
            jubVar.s(null, null, true);
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            ytbVar.h0();
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null) {
            kubVar.setHasRoundVideo(false);
        }
        crb crbVar = uubVar.O1;
        if (crbVar != null) {
            File file = crbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                crbVar = uubVar.O1;
                crbVar.o0 = null;
            }
            if (crbVar.p0 != null) {
                try {
                    new File(uubVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                uubVar.O1.p0 = null;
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
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar != null) {
            crbVar.Z = f;
            crbVar.j = true;
            a1d a1dVar = s29Var.e;
            if (a1dVar != null && a1dVar.U() != -9223372036854775807L) {
                s29Var.m(f * ((float) s29Var.e.U()));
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
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.s0 = f;
        crbVar.j = true;
        s29Var.y(true);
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
    public final void J1(float f) {
        es8 es8Var = (es8) this.b;
        vm8.e(es8Var.a).k("-1", f);
        es8Var.e.setBrushSize(f);
    }

    @Override
    public final long K() {
        return ((fs8) this.b).getCaptionsVideoPosition();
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
    public final void L(int i, boolean z, boolean z2) {
        rn8 rn8Var = (rn8) this.b;
        rn8Var.removeSelfFromStack();
        if (!z) {
            rn8Var.h0(rn8Var.b, rn8Var.c, z2, i);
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
        ((zn9) this.b).p(i, i2);
    }

    @Override
    public final boolean N() {
        boolean z;
        ytb ytbVar = (ytb) this.b;
        if (ytbVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ytbVar.x0(null, true);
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
            el.t0(uo6.M0(2131746969, null), pVar);
        }
    }

    @Override
    public final void O(boolean z) {
        s29 s29Var = (s29) this.b;
        if (s29Var.i()) {
            s29Var.I.getClass();
        }
        s29Var.x(-4, z);
    }

    public final void O0() {
        cu5[] cu5VarArr;
        cu5[] cu5VarArr2;
        dt5 dt5Var = (dt5) this.b;
        int i = dt5Var.L - 1;
        dt5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (cu5 cu5Var : dt5Var.N) {
            cu5Var.g();
            i2 += cu5Var.c0.a;
        }
        hlc[] hlcVarArr = new hlc[i2];
        int i3 = 0;
        for (cu5 cu5Var2 : dt5Var.N) {
            cu5Var2.g();
            int i4 = cu5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                cu5Var2.g();
                hlcVarArr[i3] = cu5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        dt5Var.M = new ilc(hlcVarArr);
        dt5Var.K.r(dt5Var);
    }

    @Override
    public final void P(float f, int i) {
        ArrayList arrayList;
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar != null && (arrayList = crbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((crb) s29Var.d.T.get(i)).P = f;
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
    public final void Q(jxe jxeVar) {
        la7 la7Var = ((wz6) this.b).e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new f60(la7Var, jxeVar, (byte) 1));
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
    public final void R(zpa zpaVar) {
        cu5 cu5Var = (cu5) zpaVar;
        dt5 dt5Var = (dt5) this.b;
        dt5Var.K.R(dt5Var);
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
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.P = f;
        s29Var.b();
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
        n17 n17Var = (n17) this.b;
        n17Var.p.c();
        return (ByteBuffer) n17Var.p.f;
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
        return (fs8) this.b;
    }

    @Override
    public final void V0(int i, int i2) {
        ((zn9) this.b).n(i, i2, null);
    }

    @Override
    public final void W() {
        ((rw7) this.b).b();
    }

    @Override
    public final long X() {
        return ((fs8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final boolean X0(int i, View view) {
        return false;
    }

    @Override
    public final void Y() {
        ((wz6) this.b).u();
    }

    @Override
    public final void Z(long j) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.r0 = j;
        crbVar.j = true;
        s29Var.y(true);
    }

    @Override
    public final void a(float f) {
        op8 op8Var = (op8) this.b;
        np8[] np8VarArr = op8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || np8VarArr[1].getVisibility() == 0) {
            if (op8Var.w) {
                np8 np8Var = np8VarArr[0];
                np8Var.setTranslationX((-f) * np8Var.getMeasuredWidth());
                np8VarArr[1].setTranslationX(np8VarArr[0].getMeasuredWidth() - (f * np8VarArr[0].getMeasuredWidth()));
            } else {
                np8 np8Var2 = np8VarArr[0];
                np8Var2.setTranslationX(np8Var2.getMeasuredWidth() * f);
                np8VarArr[1].setTranslationX((f * np8VarArr[0].getMeasuredWidth()) - np8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                np8 np8Var3 = np8VarArr[0];
                np8VarArr[0] = np8VarArr[1];
                np8VarArr[1] = np8Var3;
                np8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void a0(boolean z) {
        r6a r6aVar;
        uub uubVar = ((jub) ((s29) this.b)).G0;
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            r6a r6aVar2 = null;
            if (!z) {
                if (ytbVar.getSelectedEntity() instanceof r6a) {
                    uubVar.z1.x0(null, true);
                }
            } else if (!(ytbVar.getSelectedEntity() instanceof r6a)) {
                tc8 tc8Var = uubVar.z1.v0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < tc8Var.getChildCount()) {
                        View childAt = tc8Var.getChildAt(i2);
                        if (childAt instanceof r6a) {
                            r6aVar = (r6a) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        r6aVar = null;
                        break;
                    }
                }
                if (r6aVar != null) {
                    ytb ytbVar2 = uubVar.z1;
                    tc8 tc8Var2 = ytbVar2.v0;
                    while (true) {
                        if (i >= tc8Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = tc8Var2.getChildAt(i);
                        if (childAt2 instanceof r6a) {
                            r6aVar2 = (r6a) childAt2;
                            break;
                        }
                        i++;
                    }
                    ytbVar2.x0(r6aVar2, true);
                }
            }
        }
    }

    @Override
    public final void b(a2d a2dVar) {
        Iterator it = ((yv8) this.b).h.iterator();
        while (it.hasNext()) {
            vv8 vv8Var = (vv8) it.next();
            vv8Var.i.execute(new vk8(vv8Var.h, a2dVar, (byte) 16));
        }
    }

    @Override
    public final void b0(Exception exc) {
        b2e.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        la7 la7Var = ((wz6) this.b).e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new c60(la7Var, exc, (byte) 1));
        }
    }

    @Override
    public final void c(jzc jzcVar) {
        rw7 rw7Var = (rw7) this.b;
        rw7Var.e.execute(new wq7(rw7Var, jzcVar, (byte) 14));
    }

    @Override
    public final void c0(float f, int i) {
        ArrayList arrayList;
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar != null && (arrayList = crbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((crb) s29Var.d.T.get(i)).V = f;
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
        op8 op8Var = (op8) this.b;
        np8[] np8VarArr = op8Var.n;
        if (np8VarArr[0].e == i) {
            return;
        }
        if (i == op8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        op8Var.e = z2;
        np8 np8Var = np8VarArr[1];
        np8Var.e = i;
        np8Var.setVisibility(0);
        op8Var.w0(true);
        op8Var.w = z;
        t7 t7Var = op8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(uo6.M0(2131745323, null));
        } else {
            t7Var.setSearchFieldHint(uo6.M0(2131745326, null));
        }
    }

    @Override
    public final void d0() {
        ((wz6) this.b).o1 = true;
    }

    @Override
    public final void e0() {
        ((rw7) this.b).e.execute(new r17(this, (byte) 17));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void f0(float f) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.F = f;
        crbVar.j = true;
        s29Var.w(true);
    }

    @Override
    public final void g(int i, int i2) {
        ((rw7) this.b).e.execute(new cv(this, i, i2, (byte) 13));
    }

    @Override
    public final void g0(jxe jxeVar) {
        la7 la7Var = ((wz6) this.b).e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new f60(la7Var, jxeVar, (byte) 0));
        }
    }

    @Override
    public final float get() {
        es8 es8Var = (es8) this.b;
        t31 currentBrush = es8Var.e.getCurrentBrush();
        int i = es8Var.a;
        if (currentBrush == null) {
            return vm8.e(i).i;
        }
        return vm8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((n17) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((n17) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((n17) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((n17) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((n17) this.b).n;
    }

    @Override
    public final float getContrastValue() {
        return y50.B(((n17) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((n17) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((n17) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((n17) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((n17) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return y50.A(((n17) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((n17) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return y50.A(((n17) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return y50.B(((n17) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((n17) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((n17) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((n17) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((n17) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((n17) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((n17) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((n17) this.b).e / 100.0f;
    }

    @Override
    public final void h(int i) {
        pv6 pv6Var;
        wz6 wz6Var = (wz6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (pv6Var = wz6Var.g1) != null) {
            pv6Var.d(i);
        }
        la7 la7Var = wz6Var.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new cf(la7Var, i, (byte) 5));
        }
    }

    @Override
    public final void h0() {
        Iterator it = ((yv8) this.b).h.iterator();
        while (it.hasNext()) {
            vv8 vv8Var = (vv8) it.next();
            vv8Var.i.execute(new uv8(vv8Var.h, (byte) 1));
        }
    }

    @Override
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((rw7) this.b).t = true;
        }
        rw7 rw7Var = (rw7) this.b;
        rw7Var.s = j;
        rw7Var.e.execute(new ut2(this, j, z, (byte) 1));
    }

    @Override
    public final void i0(float f) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.E = f;
        crbVar.j = true;
        s29Var.w(true);
    }

    @Override
    public final void j(boolean z) {
        la7 la7Var = ((wz6) this.b).e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new xuc((byte) 3, la7Var, z));
        }
    }

    @Override
    public final void j0() {
        ytb ytbVar = (ytb) this.b;
        ytbVar.h0.a.a();
        ytbVar.H0.setViewHidden(false);
    }

    @Override
    public final void j1(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo4.j1(java.lang.Object):void");
    }

    @Override
    public final void k(float f) {
        ((rw7) this.b).e.execute(new iv(this, f, (byte) 3));
    }

    @Override
    public final void k0(y1d y1dVar) {
        Iterator it = ((yv8) this.b).h.iterator();
        while (it.hasNext()) {
            vv8 vv8Var = (vv8) it.next();
            jzc a = jzc.a(y1dVar, -9223372036854775807L);
            vv8Var.i.execute(new m98(vv8Var, vv8Var.h, a, (byte) 18));
        }
    }

    @Override
    public final void l(long j) {
        wz6 wz6Var = (wz6) this.b;
        wz6Var.r1 = true;
        la7 la7Var = wz6Var.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new jv(la7Var, j, (byte) 2));
        }
    }

    @Override
    public final void m(int i) {
        zp2 zp2Var = ((s29) this.b).I;
        if (zp2Var != null) {
            ArrayList arrayList = zp2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yp2 yp2Var = (yp2) obj;
                if (yp2Var.a == i) {
                    yp2Var.b.f(true, 1.0f);
                    zp2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final long m0() {
        return ((fs8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void n() {
        rn8 rn8Var = (rn8) this.b;
        int size = rn8Var.b.size();
        wb wbVar = rn8Var.W;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            rn8Var.W.setPivotY(0.0f);
            rn8Var.i0(false);
            return;
        }
        wbVar.invalidate();
        rn8Var.i0(true);
    }

    @Override
    public final void n0(c33 c33Var) {
        hz7 hz7Var = (hz7) this.b;
        hz7Var.w1 = true;
        String str = c33Var.c;
        hz7Var.G1.setText(str);
        hz7Var.C0(str, c33Var);
        hz7Var.w1 = false;
        cn.h3(new r17(this, (byte) 22), 300L);
        hz7Var.I1.requestFocus();
        gz7 gz7Var = hz7Var.I1;
        gz7Var.setSelection(gz7Var.length());
    }

    @Override
    public final void o(boolean z) {
        fs8 fs8Var = (fs8) this.b;
        PhotoViewer photoViewer = fs8Var.Y1;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            if (z) {
                if (a1dVar.c0()) {
                    fs8Var.X1 = true;
                    photoViewer.o();
                    photoViewer.J2.f0();
                }
            } else if (fs8Var.X1) {
                fs8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.U0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final void o0(nf1 nf1Var) {
        ((fs8) this.b).U(nf1Var);
    }

    @Override
    public final void onFirstFrameRendered() {
        Iterator it = ((yv8) this.b).h.iterator();
        while (it.hasNext()) {
            vv8 vv8Var = (vv8) it.next();
            vv8Var.i.execute(new uv8(vv8Var.h, (byte) 2));
        }
    }

    @Override
    public final void p(float f) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.u0 = f;
        crbVar.j = true;
        s29Var.b();
    }

    @Override
    public final void p0(float f, int i) {
        ArrayList arrayList;
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar != null && (arrayList = crbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((crb) s29Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void q(Object obj) {
        t9 t9Var = (t9) obj;
        fz4 fz4Var = (fz4) this.b;
        bz4 bz4Var = (bz4) fz4Var.F.pollLast();
        if (bz4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = bz4Var.a;
        int i = bz4Var.b;
        cy4 u = fz4Var.c.u(str);
        if (u == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        u.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void q0(float f) {
        crb crbVar = ((s29) this.b).d;
        if (crbVar == null) {
            return;
        }
        crbVar.a0 = f;
        crbVar.j = true;
    }

    @Override
    public final void r0() {
        ((s29) this.b).p(null);
    }

    @Override
    public final void s(Editable editable) {
        rn8 rn8Var = (rn8) this.b;
        e14 e14Var = rn8Var.S;
        rn8Var.a = editable;
        e14Var.setText(editable);
    }

    @Override
    public final void s0() {
        ce4 ce4Var = ((wz6) this.b).b0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override
    public final FrameLayout t() {
        return ((fs8) this.b).Y1.i0;
    }

    @Override
    public final void t0() {
        ytb ytbVar = (ytb) this.b;
        if (ytbVar.n0 != null) {
            ytbVar.x0(null, true);
        }
        ytbVar.H0.setViewHidden(true);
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
    public final z6c u() {
        return ((fs8) this.b).v1;
    }

    @Override
    public final void u0(float f, int i) {
        ((fk6) this.b).c(f);
    }

    @Override
    public final void v(float f) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.G = f;
        crbVar.j = true;
        s29Var.b();
    }

    @Override
    public final void v0(long j, int i, long j2) {
        la7 la7Var = ((wz6) this.b).e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new e60(la7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        ((fk6) this.b).c(f);
    }

    @Override
    public final void w0(float f) {
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar == null) {
            return;
        }
        crbVar.t0 = f;
        crbVar.j = true;
        s29Var.y(true);
    }

    @Override
    public final void x(int i, int i2) {
        ((zn9) this.b).j(i, i2);
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void y(long j, boolean z) {
        s29 s29Var = (s29) this.b;
        if (!z) {
            s29Var.m(j);
            return;
        }
        a1d a1dVar = s29Var.e;
        if (a1dVar != null) {
            a1dVar.p0(j, true);
        } else if (s29Var.i()) {
            s29Var.I.m(j, true);
        } else {
            a1d a1dVar2 = s29Var.H;
            if (a1dVar2 != null) {
                a1dVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void y0(long j) {
        yd4 yd4Var;
        PhotoViewer photoViewer = ((fs8) this.b).Y1;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null && (yd4Var = a1dVar.d) != null && yd4Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    @Override
    public final void z() {
        ((wz6) this.b).q1 = true;
    }

    @Override
    public final void z0(int i, long j) {
        ArrayList arrayList;
        s29 s29Var = (s29) this.b;
        crb crbVar = s29Var.d;
        if (crbVar != null && (arrayList = crbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((crb) s29Var.d.T.get(i)).X = j;
        }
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
    public final void l0() {
    }

    public jo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jo4(byte b, boolean z) {
        this.a = b;
    }

    public jo4(Bundle bundle) {
        this.a = (byte) 23;
        this.b = new Bundle(bundle);
    }

    public jo4(int i) {
        this.a = (byte) 6;
        this.b = cq7.w1(i).d4;
    }

    public jo4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 5;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public jo4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
