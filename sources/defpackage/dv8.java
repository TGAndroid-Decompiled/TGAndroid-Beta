package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.ThemeActivity;
public class dv8 implements iid, y0d, zn0, jvb, n2d, zfa, cl, uv9, ow9, zva, a78, apa, zza, mb3, zc8, xz6, cga, wf2, ze7 {
    public final byte a;
    public final Object b;

    public dv8(JSONArray jSONArray) {
        this.a = (byte) 2;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new a59(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override
    public final int A1() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.A1();
        }
        return 0;
    }

    public final eta A2(JSONObject jSONObject) {
        wta f6gVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            f6gVar = new mqf((byte) 18);
        } else {
            f6gVar = new f6g((byte) 26);
        }
        return f6gVar.j1((jxe) this.b, jSONObject);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.E0(i, i2, z);
        qj7 qj7Var = kx9Var.S0;
        if (qj7Var != null) {
            qj7Var.g();
            kx9Var.S0 = null;
        }
    }

    public final void B2(vo9 vo9Var, gh9 gh9Var, gh9 gh9Var2) {
        int i;
        int i2;
        boolean z;
        vo9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(vo9Var);
        recyclerView.h(vo9Var);
        vo9Var.q(false);
        o4b o4bVar = (o4b) recyclerView.g0;
        o4bVar.getClass();
        int i4 = gh9Var.b;
        int i5 = gh9Var.c;
        View view = vo9Var.a;
        if (gh9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = gh9Var2.b;
            i = gh9Var2.c;
            i2 = i6;
        }
        if (!vo9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = o4bVar.r(vo9Var, gh9Var, i4, i5, i2, i);
        } else {
            int i7 = vo9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            vo9Var.i = (vo9Var.h - i8) + (i8 * 1000);
            o4bVar.s(vo9Var, gh9Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final int C(View view) {
        return go9.w(view) - ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final c8 C0(String str) {
        c8 g = ((d76) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final void C1(Location location) {
        epa epaVar = (epa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = cn.c0(location.getLongitude());
        HashMap hashMap = epaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            qh7 qh7Var = (qh7) entry.getValue();
            epaVar.q0(cpa.d(tL_messageMediaGeo, qh7.E0(qh7Var.k), qh7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    public void C2() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new he(view, (byte) 6));
            }
        }
    }

    @Override
    public final f5c D0() {
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null) {
            return ((wy9) pz9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    public final void D2(vo9 vo9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        go9 go9Var = recyclerView.y;
        View view = vo9Var.a;
        cm2 cm2Var = recyclerView.b;
        ma7 ma7Var = go9Var.a;
        ef9 ef9Var = (ef9) ma7Var.b;
        int indexOfChild = ((RecyclerView) ef9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((nl2) ma7Var.c).H(indexOfChild)) {
                ma7Var.E0(view);
            }
            ef9Var.j0(indexOfChild);
        }
        cm2Var.h(view);
    }

    @Override
    public final int E0() {
        zn0 j2 = j2();
        if (j2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return j2.E0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void E1(pw9 pw9Var) {
        mn0 mn0Var;
        a2a a2aVar = (a2a) this.b;
        y1a y1aVar = a2aVar.s;
        if (y1aVar != null && (mn0Var = a2aVar.a) != null) {
            az9 az9Var = ((gy9) y1aVar).a;
            ArrayList arrayList = az9Var.w3;
            long j = mn0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((mn0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    ox9 ox9Var = az9Var.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = mn0Var.k;
                    ArrayList arrayList3 = mn0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        pl4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, mn0Var2);
                    az9Var.C4();
                    az9Var.j3.O(false);
                    ox9 ox9Var2 = az9Var.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    az9Var.post(new vx9(az9Var, mn0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
        dac dacVar = (dac) this.b;
        tsb tsbVar = dacVar.I;
        if (dacVar.a()) {
            dacVar.H = 0;
            dg2Var.invalidate();
            cn.r(tsbVar);
            cn.h3(tsbVar, 5000L);
        }
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void G0(float f) {
        qh7 qh7Var = ((kv9) this.b).T;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final float I0() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.I0();
        }
        return -1.0f;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final void J() {
        byte b = this.a;
    }

    @Override
    public final float J0() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.J0();
        }
        return -1.0f;
    }

    @Override
    public final void J1(float f) {
        ((cmb) this.b).setOutlineWidth(f);
    }

    @Override
    public final long K(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override
    public final View L1(int i) {
        return ((go9) this.b).q(i);
    }

    @Override
    public final ij9 M(long j) {
        return (ij9) this.b;
    }

    @Override
    public final void M0(CharSequence charSequence) {
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null) {
            wy9 wy9Var = (wy9) pz9Var;
            if (charSequence != null && charSequence.length() > 0) {
                wy9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final long O1() {
        return 0L;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void P1(bf7 bf7Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var != null && e9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
        while (it.hasNext()) {
            ((yy4) it.next()).a.t();
        }
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final int T0() {
        go9 go9Var = (go9) this.b;
        return go9Var.m - go9Var.D();
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final int U1(View view) {
        return go9.x(view) + ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final e5c V0() {
        return (rz9) this.b;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final long W1(long j) {
        return 1L;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final c8 X1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        d76 d76Var = (d76) this.b;
        int A = d76Var.A();
        d76Var.b(i, str, new r47(runnable, z2, d76Var, (byte) 24), z);
        View z3 = d76Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void Y(float f) {
        kv9 kv9Var = (kv9) this.b;
        qh7 qh7Var = kv9Var.T;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
        MediaController.x().f0(kv9Var.T, f);
    }

    @Override
    public final long Y1(long j, long j2) {
        return 1L;
    }

    @Override
    public final void Z(long j, int i, tl8 tl8Var) {
        int i2 = ProfileStoriesView.w0;
        ((w69) this.b).f(true, false);
        tl8Var.run();
    }

    @Override
    public final mn0 Z0() {
        return ((rz9) this.b).a;
    }

    @Override
    public final void a(pw9 pw9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                pz9 pz9Var = ((rz9) obj).K;
                if (pz9Var != null) {
                    az9 az9Var = ((wy9) pz9Var).a;
                    az9Var.r4(pw9Var);
                    az9Var.s3.B(pw9Var, true);
                    return;
                }
                return;
            default:
                y1a y1aVar = ((a2a) obj).s;
                if (y1aVar != null) {
                    az9 az9Var2 = ((gy9) y1aVar).a;
                    az9Var2.r4(pw9Var);
                    az9Var2.s3.B(pw9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean a0() {
        return ((dac) this.b).a();
    }

    @Override
    public final boolean a1() {
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null && ((wy9) pz9Var).a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return ((dac) this.b).a();
    }

    @Override
    public final void c(int i, g93 g93Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, g93Var.i, j, i2);
    }

    @Override
    public final void c2() {
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null) {
            ((wy9) pz9Var).a.f4();
        }
    }

    @Override
    public final long d(long j) {
        return 0L;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final int e0() {
        y7c y7cVar = (y7c) this.b;
        return y7cVar.d - y7cVar.c;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        if (i == ((dac) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int g0() {
        return ((go9) this.b).C();
    }

    @Override
    public final float get() {
        return ((cmb) this.b).J;
    }

    @Override
    public final CharSequence getContentDescription() {
        y7c y7cVar = (y7c) this.b;
        byte b = y7cVar.c;
        return String.valueOf(Math.round((y7cVar.b.getProgress() * (y7cVar.d - b)) + b));
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final int i() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.i();
        }
        return d7c.u0(d7c.A8, ((ProfileActivity) this.b).D0);
    }

    @Override
    public final int j0() {
        zn0 j2 = j2();
        if (j2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return j2.j0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void j1(int i, int i2) {
        ox9 ox9Var;
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null && (ox9Var = ((wy9) pz9Var).a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    public final zn0 j2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        if (ProfileActivity.j0(profileActivity) != null) {
            return ProfileActivity.k0(profileActivity).getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final float k1() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.k1();
        }
        return 0.0f;
    }

    public final void k2() {
        dr9 dr9Var = ((fr9) this.b).d;
        if (dr9Var != null) {
            cr9 cr9Var = dr9Var.s;
            if (cr9Var != null) {
                dr9Var.cancelRunnable(cr9Var);
                dr9Var.s = null;
            }
            cr9 cr9Var2 = new cr9(dr9Var, (byte) 2);
            dr9Var.s = cr9Var2;
            dr9Var.postRunnable(cr9Var2, 1L);
        }
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int l1() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.l1();
        }
        return 0;
    }

    @Override
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void m1() {
        epa epaVar = (epa) this.b;
        HashMap hashMap = epaVar.n;
        epaVar.getNotificationCenter().k(v28.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void n(boolean z, float f) {
        y7c y7cVar = (y7c) this.b;
        ThemeActivity themeActivity = y7cVar.L;
        byte b = y7cVar.c;
        themeActivity.M0(Math.round(((y7cVar.d - b) * f) + b));
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
        dac dacVar = (dac) this.b;
        tsb tsbVar = dacVar.I;
        if (dacVar.a()) {
            dacVar.H = 2;
            dg2Var.invalidate();
            cn.r(tsbVar);
            cn.h3(tsbVar, 5000L);
        }
    }

    public void n2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                return;
            default:
                cn.g3(new ov9(this, (byte) 26));
                return;
        }
    }

    @Override
    public final void onSeekFinished(pl plVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(pl plVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                s29 s29Var = (s29) obj;
                q29 q29Var = s29Var.P;
                cn.r(q29Var);
                a1d a1dVar = s29Var.H;
                if (a1dVar != null && a1dVar.c0()) {
                    cn.g3(q29Var);
                    return;
                }
                return;
            default:
                qfa qfaVar = (qfa) obj;
                if (i == 4) {
                    qfaVar.dismiss();
                    return;
                }
                cn.r(qfaVar.e0);
                cn.h3(qfaVar.e0, 16L);
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 1:
                ((s29) this.b).h();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override
    public final void p() {
        rz9 rz9Var = (rz9) this.b;
        pz9 pz9Var = rz9Var.K;
        if (pz9Var != null) {
            ((wy9) pz9Var).a.c4(rz9Var.a);
        }
    }

    @Override
    public final boolean p0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                if (cn.G3()) {
                    ((f8a) obj).M.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                u51 k = ((ndb) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        dac dacVar = (dac) this.b;
        tsb tsbVar = dacVar.I;
        if (dacVar.a()) {
            dacVar.H = 2;
            cn.r(tsbVar);
            cn.h3(tsbVar, 5000L);
        }
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, kvb kvbVar) {
        ImageReceiver imageReceiver;
        ac9 ac9Var;
        ac9 ac9Var2;
        ac9 ac9Var3;
        ac9 ac9Var4;
        kvbVar.b = null;
        kvbVar.c = null;
        w69 w69Var = (w69) this.b;
        t69 t69Var = w69Var.h;
        ArrayList arrayList = w69Var.x;
        if (w69Var.R < 0.2f) {
            kvbVar.b = t69Var.getImageReceiver();
            kvbVar.c = null;
            kvbVar.a = t69Var;
            kvbVar.h = 0.0f;
            kvbVar.i = cn.q.y;
            kvbVar.g = (View) w69Var.getParent();
            kvbVar.d = w69Var.H;
            kvbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                ac9 ac9Var5 = (ac9) arrayList.get(i4);
                if (ac9Var5.e >= 1.0f && ac9Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        ac9Var3 = (ac9) arrayList.get(i5);
                    } else {
                        ac9Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        ac9Var4 = (ac9) arrayList.get(i6);
                    } else {
                        ac9Var4 = null;
                    }
                    ac9 d = ProfileStoriesView.d(ac9Var3, ac9Var4, ac9Var5);
                    imageReceiver = ac9Var5.b;
                    ac9Var2 = d;
                    ac9Var = ac9Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                ac9Var = null;
                ac9Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        kvbVar.c = imageReceiver;
        kvbVar.b = null;
        kvbVar.a = w69Var;
        kvbVar.h = 0.0f;
        kvbVar.i = cn.q.y;
        kvbVar.g = (View) w69Var.getParent();
        if (ac9Var != null && ac9Var2 != null) {
            kvbVar.f = new si(this, new RectF(ac9Var.m), ac9Var, new RectF(ac9Var2.m), ac9Var2);
            return true;
        }
        kvbVar.f = null;
        return true;
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(vhdVar.a);
        canvas.save();
        canvas.concat(vhdVar.c);
        canvas.drawBitmap(vhdVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final long u(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override
    public final void u1(Editable editable) {
        ((a2a) this.b).h();
    }

    @Override
    public final boolean v1() {
        return true;
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        y1a y1aVar;
        f5c textSelectionHelper;
        a2a a2aVar = (a2a) this.b;
        if (!a2aVar.x && i != i2 && (y1aVar = a2aVar.s) != null && (textSelectionHelper = ((gy9) y1aVar).a.getTextSelectionHelper()) != null) {
            pw9Var.post(new e21(this, pw9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int x0() {
        zn0 j2 = j2();
        if (j2 != null) {
            return j2.x0();
        }
        return 0;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void y0() {
        ((d76) this.b).k();
    }

    @Override
    public final void y1() {
        pz9 pz9Var = ((rz9) this.b).K;
        if (pz9Var != null) {
            az9 az9Var = ((wy9) pz9Var).a;
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.g();
            }
            az9Var.s3.onContentChanged();
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        qba qbaVar = (qba) this.b;
        qbaVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        qbaVar.s.requestLayout();
        return ipd.b;
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
        byte b = this.a;
    }

    private final void l2() {
    }

    private final void m2() {
    }

    private final void q2() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void w1() {
    }

    private final void r2(pl plVar) {
    }

    private final void s2(pl plVar) {
    }

    private final void t2(pl plVar) {
    }

    private final void u2(pl plVar) {
    }

    private final void v2(pl plVar) {
    }

    private final void w2(pl plVar) {
    }

    private final void x2(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void X0(CharSequence charSequence) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    public dv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dv8() {
        this.a = (byte) 0;
        this.b = new Paint(2);
    }

    private final void o2(a1d a1dVar, Exception exc) {
    }

    private final void p2(a1d a1dVar, Exception exc) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final long l(long j, long j2) {
        return j2;
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t(int i, int i2) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    private final void y2(int i, int i2, float f, int i3) {
    }

    private final void z2(int i, int i2, float f, int i3) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
