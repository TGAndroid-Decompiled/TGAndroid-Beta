package defpackage;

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
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.ThemeActivity;
public class it8 implements z31, i68, zzc, gub, o1d, ifa, ck, cv9, xv9, jva, joa, kza, ka3, kc8, bz6, mfa, ve2, be7 {
    public final byte a;
    public Object b;

    public it8() {
        this.a = (byte) 29;
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void A0() {
        ((y56) this.b).k();
    }

    @Override
    public final void A1() {
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null) {
            ky9 ky9Var = ((gy9) zy9Var).a;
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.g();
            }
            ky9Var.t3.onContentChanged();
        }
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.E0(i, i2, z);
        ui7 ui7Var = tw9Var.S0;
        if (ui7Var != null) {
            ui7Var.g();
            tw9Var.S0 = null;
        }
    }

    public final void B1() {
        lq9 lq9Var = ((nq9) this.b).d;
        if (lq9Var != null) {
            kq9 kq9Var = lq9Var.s;
            if (kq9Var != null) {
                lq9Var.cancelRunnable(kq9Var);
                lq9Var.s = null;
            }
            kq9 kq9Var2 = new kq9(lq9Var, (byte) 2);
            lq9Var.s = kq9Var2;
            lq9Var.postRunnable(kq9Var2, 1L);
        }
    }

    @Override
    public final long C(long j, long j2) {
        return 0L;
    }

    @Override
    public final void C0(a41 a41Var, k31 k31Var, l31 l31Var, fx fxVar) {
        ((jt8) this.b).g(false, k31Var, l31Var, fxVar);
    }

    @Override
    public final c8 E0(String str) {
        c8 g = ((y56) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final void F(yv9 yv9Var, int i, int i2) {
        j1a j1aVar;
        k4c textSelectionHelper;
        l1a l1aVar = (l1a) this.b;
        if (!l1aVar.x && i != i2 && (j1aVar = l1aVar.s) != null && (textSelectionHelper = ((qx9) j1aVar).a.getTextSelectionHelper()) != null) {
            yv9Var.post(new g11(this, yv9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final k4c F0() {
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null) {
            return ((gy9) zy9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void F1(yv9 yv9Var) {
        mm0 mm0Var;
        l1a l1aVar = (l1a) this.b;
        j1a j1aVar = l1aVar.s;
        if (j1aVar != null && (mm0Var = l1aVar.a) != null) {
            ky9 ky9Var = ((qx9) j1aVar).a;
            ArrayList arrayList = ky9Var.x3;
            long j = mm0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((mm0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    xw9 xw9Var = ky9Var.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = mm0Var.k;
                    ArrayList arrayList3 = mm0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        nk4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, mm0Var2);
                    ky9Var.A4();
                    ky9Var.k3.O(false);
                    xw9 xw9Var2 = ky9Var.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    ky9Var.post(new ex9(ky9Var, mm0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final int G(View view) {
        return nn9.w(view) - ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final boolean G0() {
        return true;
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
        k9c k9cVar = (k9c) this.b;
        stb stbVar = k9cVar.I;
        if (k9cVar.a()) {
            k9cVar.H = 0;
            bf2Var.invalidate();
            cm.r(stbVar);
            cm.g3(stbVar, 5000L);
        }
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        switch (this.a) {
            case 1:
                xx8 xx8Var = (xx8) this.b;
                u16 g = codVar.a.g(519);
                xx8Var.r = g;
                xx8Var.d.setPadding(g.a, g.b, g.c, g.d);
                xx8Var.c.requestLayout();
                return cod.b;
            default:
                u16 I0 = cm.I0(codVar, false);
                cba cbaVar = (cba) this.b;
                cbaVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                cbaVar.s.requestLayout();
                return cod.b;
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K0(Location location) {
        noa noaVar = (noa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = cm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = cm.c0(location.getLongitude());
        HashMap hashMap = noaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            ug7 ug7Var = (ug7) entry.getValue();
            noaVar.q0(loa.d(tL_messageMediaGeo, ug7.B0(ug7Var.k), ug7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final void L() {
        byte b = this.a;
    }

    @Override
    public final View L1(int i) {
        return ((nn9) this.b).q(i);
    }

    @Override
    public final long M(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null) {
            gy9 gy9Var = (gy9) zy9Var;
            if (charSequence != null && charSequence.length() > 0) {
                gy9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final oi9 O(long j) {
        return (oi9) this.b;
    }

    @Override
    public final long O0() {
        return 0L;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    public void S1() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final int T1(View view) {
        return nn9.x(view) + ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final int V0() {
        nn9 nn9Var = (nn9) this.b;
        return nn9Var.m - nn9Var.D();
    }

    @Override
    public final j4c X0() {
        return (bz9) this.b;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void Z1() {
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null) {
            ((gy9) zy9Var).a.d4();
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        switch (this.a) {
            case 10:
                zy9 zy9Var = ((bz9) this.b).K;
                if (zy9Var != null) {
                    ky9 ky9Var = ((gy9) zy9Var).a;
                    ky9Var.p4(yv9Var);
                    ky9Var.t3.x(yv9Var, true);
                    return;
                }
                return;
            default:
                j1a j1aVar = ((l1a) this.b).s;
                if (j1aVar != null) {
                    ky9 ky9Var2 = ((qx9) j1aVar).a;
                    ky9Var2.p4(yv9Var);
                    ky9Var2.t3.x(yv9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return ((k9c) this.b).a();
    }

    @Override
    public final void b0(long j, int i, hl8 hl8Var) {
        int i2 = ProfileStoriesView.w0;
        ((g69) this.b).f(true, false);
        hl8Var.run();
    }

    @Override
    public final mm0 b1() {
        return ((bz9) this.b).a;
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final void c(int i, e83 e83Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, e83Var.i, j, i2);
    }

    @Override
    public final boolean c0() {
        return ((k9c) this.b).a();
    }

    @Override
    public final void c1(de7 de7Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var != null && e9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
        while (it.hasNext()) {
            ((wx4) it.next()).a.t();
        }
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final long d(long j) {
        return 0L;
    }

    @Override
    public final void d1(float f) {
        ((dlb) this.b).setOutlineWidth(f);
    }

    @Override
    public final void e(float f) {
        tu9 tu9Var = (tu9) this.b;
        ug7 ug7Var = tu9Var.T;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(tu9Var.T, f);
    }

    @Override
    public final boolean e1() {
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null && ((gy9) zy9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final void f(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void g(float f) {
        ug7 ug7Var = ((tu9) this.b).T;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
    }

    @Override
    public final int g0() {
        f7c f7cVar = (f7c) this.b;
        return f7cVar.d - f7cVar.c;
    }

    @Override
    public final float get() {
        return ((dlb) this.b).J;
    }

    @Override
    public final CharSequence getContentDescription() {
        f7c f7cVar = (f7c) this.b;
        byte b = f7cVar.c;
        return String.valueOf(Math.round((f7cVar.b.getProgress() * (f7cVar.d - b)) + b));
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int i0() {
        return ((nn9) this.b).C();
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final void j(a41 a41Var, k31 k31Var, rt0 rt0Var, r72 r72Var) {
        ((jt8) this.b).g(true, k31Var, rt0Var, r72Var);
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        if (i == ((k9c) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void m1(int i, int i2) {
        xw9 xw9Var;
        zy9 zy9Var = ((bz9) this.b).K;
        if (zy9Var != null && (xw9Var = ((gy9) zy9Var).a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        f7c f7cVar = (f7c) this.b;
        ThemeActivity themeActivity = f7cVar.L;
        byte b = f7cVar.c;
        themeActivity.M0(Math.round(((f7cVar.d - b) * f) + b));
    }

    @Override
    public final long n0(long j, long j2) {
        return 0L;
    }

    @Override
    public final long n1(long j) {
        return 1L;
    }

    @Override
    public final long o1(long j, long j2) {
        return 1L;
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 2:
                return;
            default:
                cm.f3(new w0a(this, (byte) 20));
                return;
        }
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 2:
                f29 f29Var = (f29) this.b;
                b0d b0dVar = f29Var.y;
                if (b0dVar != null) {
                    boolean c0 = b0dVar.c0();
                    d29 d29Var = f29Var.Q;
                    if (c0) {
                        cm.f3(d29Var);
                        return;
                    } else {
                        cm.r(d29Var);
                        return;
                    }
                }
                return;
            default:
                zea zeaVar = (zea) this.b;
                if (i == 4) {
                    zeaVar.dismiss();
                    return;
                }
                cm.r(zeaVar.e0);
                cm.g3(zeaVar.e0, 16L);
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
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 2:
                d6a d6aVar = ((f29) this.b).x;
                if (d6aVar != null) {
                    float f2 = i / i2;
                    if (Math.abs(d6aVar.D0 - f2) >= 1.0E-4f) {
                        d6aVar.D0 = f2;
                        d6aVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
        k9c k9cVar = (k9c) this.b;
        stb stbVar = k9cVar.I;
        if (k9cVar.a()) {
            k9cVar.H = 2;
            bf2Var.invalidate();
            cm.r(stbVar);
            cm.g3(stbVar, 5000L);
        }
    }

    @Override
    public final void q() {
        bz9 bz9Var = (bz9) this.b;
        zy9 zy9Var = bz9Var.K;
        if (zy9Var != null) {
            ((gy9) zy9Var).a.a4(bz9Var.a);
        }
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean r0() {
        switch (this.a) {
            case 12:
                if (cm.F3()) {
                    ((r7a) this.b).M.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                w41 k = ((pcb) this.b).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        k9c k9cVar = (k9c) this.b;
        stb stbVar = k9cVar.I;
        if (k9cVar.a()) {
            k9cVar.H = 2;
            cm.r(stbVar);
            cm.g3(stbVar, 5000L);
        }
    }

    public final nsa r2(JSONObject jSONObject) {
        fta c5gVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            c5gVar = new ipf((byte) 18);
        } else {
            c5gVar = new c5g((byte) 26);
        }
        return c5gVar.e1((ewe) this.b, jSONObject);
    }

    @Override
    public final boolean s(long j, int i, int i2, int i3, hub hubVar) {
        ImageReceiver imageReceiver;
        ib9 ib9Var;
        ib9 ib9Var2;
        ib9 ib9Var3;
        ib9 ib9Var4;
        hubVar.b = null;
        hubVar.c = null;
        g69 g69Var = (g69) this.b;
        d69 d69Var = g69Var.h;
        ArrayList arrayList = g69Var.x;
        if (g69Var.R < 0.2f) {
            hubVar.b = d69Var.getImageReceiver();
            hubVar.c = null;
            hubVar.a = d69Var;
            hubVar.h = 0.0f;
            hubVar.i = cm.q.y;
            hubVar.g = (View) g69Var.getParent();
            hubVar.d = g69Var.H;
            hubVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                ib9 ib9Var5 = (ib9) arrayList.get(i4);
                if (ib9Var5.e >= 1.0f && ib9Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        ib9Var3 = (ib9) arrayList.get(i5);
                    } else {
                        ib9Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        ib9Var4 = (ib9) arrayList.get(i6);
                    } else {
                        ib9Var4 = null;
                    }
                    ib9 d = ProfileStoriesView.d(ib9Var3, ib9Var4, ib9Var5);
                    imageReceiver = ib9Var5.b;
                    ib9Var2 = d;
                    ib9Var = ib9Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                ib9Var = null;
                ib9Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        hubVar.c = imageReceiver;
        hubVar.b = null;
        hubVar.a = g69Var;
        hubVar.h = 0.0f;
        hubVar.i = cm.q.y;
        hubVar.g = (View) g69Var.getParent();
        if (ib9Var != null && ib9Var2 != null) {
            hubVar.f = new sh(this, new RectF(ib9Var.m), ib9Var, new RectF(ib9Var2.m), ib9Var2);
            return true;
        }
        hubVar.f = null;
        return true;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    public final void s2(co9 co9Var, mg9 mg9Var, mg9 mg9Var2) {
        int i;
        int i2;
        boolean z;
        co9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(co9Var);
        recyclerView.h(co9Var);
        co9Var.q(false);
        r3b r3bVar = (r3b) recyclerView.g0;
        r3bVar.getClass();
        int i4 = mg9Var.b;
        int i5 = mg9Var.c;
        View view = co9Var.a;
        if (mg9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = mg9Var2.b;
            i = mg9Var2.c;
            i2 = i6;
        }
        if (!co9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = r3bVar.r(co9Var, mg9Var, i4, i5, i2, i);
        } else {
            int i7 = co9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            co9Var.i = (co9Var.h - i8) + (i8 * 1000);
            r3bVar.s(co9Var, mg9Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    public void t2() {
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
                view.post(new gd(view, (byte) 6));
            }
        }
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    public final void u2(co9 co9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        nn9 nn9Var = recyclerView.y;
        View view = co9Var.a;
        bl2 bl2Var = recyclerView.b;
        p97 p97Var = nn9Var.a;
        kf8 kf8Var = (kf8) p97Var.b;
        int indexOfChild = ((RecyclerView) kf8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((mk2) p97Var.c).H(indexOfChild)) {
                p97Var.D0(view);
            }
            kf8Var.W(indexOfChild);
        }
        bl2Var.h(view);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void w1(Editable editable) {
        ((l1a) this.b).g();
    }

    @Override
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final c8 x1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        y56 y56Var = (y56) this.b;
        int A = y56Var.A();
        y56Var.b(i, str, new w37(runnable, z2, y56Var, (byte) 24), z);
        View z3 = y56Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z0() {
        noa noaVar = (noa) this.b;
        HashMap hashMap = noaVar.n;
        noaVar.getNotificationCenter().k(v18.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    public it8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
        byte b = this.a;
    }

    private final void C1() {
    }

    private final void I1() {
    }

    private final void h2() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void y1() {
    }

    private final void i2(pk pkVar) {
    }

    private final void j2(pk pkVar) {
    }

    private final void k2(pk pkVar) {
    }

    private final void l2(pk pkVar) {
    }

    private final void m2(pk pkVar) {
    }

    private final void n2(pk pkVar) {
    }

    private final void o2(SurfaceTexture surfaceTexture) {
    }

    private final void p2(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void Z0(CharSequence charSequence) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    private final void V1(b0d b0dVar, Exception exc) {
    }

    private final void g2(b0d b0dVar, Exception exc) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final long o(long j, long j2) {
        return j2;
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void u(int i, int i2) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    private final void q2(int i, int i2, float f, int i3) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
