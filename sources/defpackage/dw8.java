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
public class dw8 implements rjd, k2d, ao0, hwb, y3d, yga, cl, uw9, ox9, zwa, x78, aqa, z0b, ob3, zd8, m07, cha, xf2, of7 {
    public final byte a;
    public final Object b;

    public dw8(JSONArray jSONArray) {
        this.a = (byte) 2;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new z59(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        qca qcaVar = (qca) this.b;
        qcaVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        qcaVar.s.requestLayout();
        return rqd.b;
    }

    public final eua A2(JSONObject jSONObject) {
        wua o7gVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            o7gVar = new vrf((byte) 18);
        } else {
            o7gVar = new o7g((byte) 26);
        }
        return o7gVar.k1((sye) this.b, jSONObject);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.E0(i, i2, z);
        fk7 fk7Var = ly9Var.S0;
        if (fk7Var != null) {
            fk7Var.g();
            ly9Var.S0 = null;
        }
    }

    @Override
    public final long B0(long j, long j2) {
        return 0L;
    }

    @Override
    public final int B1() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.B1();
        }
        return 0;
    }

    public final void B2(vp9 vp9Var, gi9 gi9Var, gi9 gi9Var2) {
        int i;
        int i2;
        boolean z;
        vp9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(vp9Var);
        recyclerView.h(vp9Var);
        vp9Var.q(false);
        n5b n5bVar = (n5b) recyclerView.g0;
        n5bVar.getClass();
        int i4 = gi9Var.b;
        int i5 = gi9Var.c;
        View view = vp9Var.a;
        if (gi9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = gi9Var2.b;
            i = gi9Var2.c;
            i2 = i6;
        }
        if (!vp9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = n5bVar.r(vp9Var, gi9Var, i4, i5, i2, i);
        } else {
            int i7 = vp9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            vp9Var.i = (vp9Var.h - i8) + (i8 * 1000);
            n5bVar.s(vp9Var, gi9Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final int C(View view) {
        return gp9.w(view) - ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).leftMargin;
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
    public final c8 D0(String str) {
        c8 g = ((g76) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final void D1(Location location) {
        eqa eqaVar = (eqa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = cn.c0(location.getLongitude());
        HashMap hashMap = eqaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            fi7 fi7Var = (fi7) entry.getValue();
            eqaVar.q0(cqa.d(tL_messageMediaGeo, fi7.E0(fi7Var.k), fi7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    public final void D2(vp9 vp9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        gp9 gp9Var = recyclerView.y;
        View view = vp9Var.a;
        em2 em2Var = recyclerView.b;
        bb7 bb7Var = gp9Var.a;
        eg9 eg9Var = (eg9) bb7Var.b;
        int indexOfChild = ((RecyclerView) eg9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((pl2) bb7Var.c).H(indexOfChild)) {
                bb7Var.E0(view);
            }
            eg9Var.j0(indexOfChild);
        }
        em2Var.h(view);
    }

    @Override
    public final m6c E0() {
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null) {
            return ((xz9) q0aVar).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
        mbc mbcVar = (mbc) this.b;
        vub vubVar = mbcVar.I;
        if (mbcVar.a()) {
            mbcVar.H = 0;
            eg2Var.invalidate();
            cn.r(vubVar);
            cn.h3(vubVar, 5000L);
        }
    }

    @Override
    public final int F0() {
        ao0 j2 = j2();
        if (j2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return j2.F0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void F1(px9 px9Var) {
        nn0 nn0Var;
        b3a b3aVar = (b3a) this.b;
        z2a z2aVar = b3aVar.s;
        if (z2aVar != null && (nn0Var = b3aVar.a) != null) {
            b0a b0aVar = ((iz9) z2aVar).a;
            ArrayList arrayList = b0aVar.w3;
            long j = nn0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((nn0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = nn0Var.k;
                    ArrayList arrayList3 = nn0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        rl4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, nn0Var2);
                    b0aVar.B4();
                    b0aVar.j3.O(false);
                    py9 py9Var2 = b0aVar.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    b0aVar.post(new wy9(b0aVar, nn0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H0(float f) {
        fi7 fi7Var = ((lw9) this.b).T;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J() {
        byte b = this.a;
    }

    @Override
    public final float J0() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.J0();
        }
        return -1.0f;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final long K(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final float K0() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.K0();
        }
        return -1.0f;
    }

    @Override
    public final void K1(float f) {
        ((bnb) this.b).setOutlineWidth(f);
    }

    @Override
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override
    public final View L1(int i) {
        return ((gp9) this.b).q(i);
    }

    @Override
    public final ik9 M(long j) {
        return (ik9) this.b;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null) {
            xz9 xz9Var = (xz9) q0aVar;
            if (charSequence != null && charSequence.length() > 0) {
                xz9Var.a.C4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final long O1() {
        return 0L;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final void P1(qf7 qf7Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var != null && e9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
        while (it.hasNext()) {
            ((az4) it.next()).a.t();
        }
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final int U0() {
        gp9 gp9Var = (gp9) this.b;
        return gp9Var.m - gp9Var.D();
    }

    @Override
    public final int U1(View view) {
        return gp9.x(view) + ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final l6c W0() {
        return (s0a) this.b;
    }

    @Override
    public final long W1(long j) {
        return 1L;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final c8 X1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        g76 g76Var = (g76) this.b;
        int A = g76Var.A();
        g76Var.b(i, str, new f57(runnable, z2, g76Var, (byte) 24), z);
        View z3 = g76Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final long Y1(long j, long j2) {
        return 1L;
    }

    @Override
    public final void Z(float f) {
        lw9 lw9Var = (lw9) this.b;
        fi7 fi7Var = lw9Var.T;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(lw9Var.T, f);
    }

    @Override
    public final void a(px9 px9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                q0a q0aVar = ((s0a) obj).K;
                if (q0aVar != null) {
                    b0a b0aVar = ((xz9) q0aVar).a;
                    b0aVar.q4(px9Var);
                    b0aVar.s3.B(px9Var, true);
                    return;
                }
                return;
            default:
                z2a z2aVar = ((b3a) obj).s;
                if (z2aVar != null) {
                    b0a b0aVar2 = ((iz9) z2aVar).a;
                    b0aVar2.q4(px9Var);
                    b0aVar2.s3.B(px9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0(long j, int i, tm8 tm8Var) {
        int i2 = ProfileStoriesView.w0;
        ((t79) this.b).f(true, false);
        tm8Var.run();
    }

    @Override
    public final nn0 a1() {
        return ((s0a) this.b).a;
    }

    @Override
    public final boolean b() {
        return ((mbc) this.b).a();
    }

    @Override
    public final boolean b0() {
        return ((mbc) this.b).a();
    }

    @Override
    public final boolean b1() {
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null && ((xz9) q0aVar).a.d5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, i93 i93Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, i93Var.i, j, i2);
    }

    @Override
    public final void c2() {
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null) {
            ((xz9) q0aVar).a.e4();
        }
    }

    @Override
    public final long d(long j) {
        return 0L;
    }

    @Override
    public final void e(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final boolean e1() {
        return false;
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
    public final int f0() {
        g9c g9cVar = (g9c) this.b;
        return g9cVar.d - g9cVar.c;
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        if (i == ((mbc) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final float get() {
        return ((bnb) this.b).J;
    }

    @Override
    public final CharSequence getContentDescription() {
        g9c g9cVar = (g9c) this.b;
        byte b = g9cVar.c;
        return String.valueOf(Math.round((g9cVar.b.getProgress() * (g9cVar.d - b)) + b));
    }

    @Override
    public final int h0() {
        return ((gp9) this.b).C();
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final int i() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.i();
        }
        return l8c.u0(l8c.A8, ((ProfileActivity) this.b).D0);
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    public final ao0 j2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        if (ProfileActivity.j0(profileActivity) != null) {
            return ProfileActivity.k0(profileActivity).getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int k0() {
        ao0 j2 = j2();
        if (j2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return j2.k0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void k1(int i, int i2) {
        py9 py9Var;
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null && (py9Var = ((xz9) q0aVar).a.U3) != null) {
            py9Var.f(i, i2);
        }
    }

    public final void k2() {
        ds9 ds9Var = ((fs9) this.b).d;
        if (ds9Var != null) {
            cs9 cs9Var = ds9Var.s;
            if (cs9Var != null) {
                ds9Var.cancelRunnable(cs9Var);
                ds9Var.s = null;
            }
            cs9 cs9Var2 = new cs9(ds9Var, (byte) 2);
            ds9Var.s = cs9Var2;
            ds9Var.postRunnable(cs9Var2, 1L);
        }
    }

    @Override
    public final float l1() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.l1();
        }
        return 0.0f;
    }

    @Override
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int m1() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.m1();
        }
        return 0;
    }

    @Override
    public final void n(boolean z, float f) {
        g9c g9cVar = (g9c) this.b;
        ThemeActivity themeActivity = g9cVar.L;
        byte b = g9cVar.c;
        themeActivity.M0(Math.round(((g9cVar.d - b) * f) + b));
    }

    @Override
    public final void n1() {
        eqa eqaVar = (eqa) this.b;
        HashMap hashMap = eqaVar.n;
        eqaVar.getNotificationCenter().k(j38.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public void n2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
        mbc mbcVar = (mbc) this.b;
        vub vubVar = mbcVar.I;
        if (mbcVar.a()) {
            mbcVar.H = 2;
            eg2Var.invalidate();
            cn.r(vubVar);
            cn.h3(vubVar, 5000L);
        }
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                return;
            default:
                cn.g3(new hy9(this, (byte) 24));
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
                s39 s39Var = (s39) obj;
                q39 q39Var = s39Var.P;
                cn.r(q39Var);
                m2d m2dVar = s39Var.H;
                if (m2dVar != null && m2dVar.c0()) {
                    cn.g3(q39Var);
                    return;
                }
                return;
            default:
                pga pgaVar = (pga) obj;
                if (i == 4) {
                    pgaVar.dismiss();
                    return;
                }
                cn.r(pgaVar.e0);
                cn.h3(pgaVar.e0, 16L);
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
                ((s39) this.b).h();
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
        s0a s0aVar = (s0a) this.b;
        q0a q0aVar = s0aVar.K;
        if (q0aVar != null) {
            ((xz9) q0aVar).a.b4(s0aVar.a);
        }
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                if (cn.G3()) {
                    ((f9a) obj).M.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                w51 k = ((meb) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        mbc mbcVar = (mbc) this.b;
        vub vubVar = mbcVar.I;
        if (mbcVar.a()) {
            mbcVar.H = 2;
            cn.r(vubVar);
            cn.h3(vubVar, 5000L);
        }
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        ImageReceiver imageReceiver;
        zc9 zc9Var;
        zc9 zc9Var2;
        zc9 zc9Var3;
        zc9 zc9Var4;
        iwbVar.b = null;
        iwbVar.c = null;
        t79 t79Var = (t79) this.b;
        q79 q79Var = t79Var.h;
        ArrayList arrayList = t79Var.x;
        if (t79Var.R < 0.2f) {
            iwbVar.b = q79Var.getImageReceiver();
            iwbVar.c = null;
            iwbVar.a = q79Var;
            iwbVar.h = 0.0f;
            iwbVar.i = cn.q.y;
            iwbVar.g = (View) t79Var.getParent();
            iwbVar.d = t79Var.H;
            iwbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                zc9 zc9Var5 = (zc9) arrayList.get(i4);
                if (zc9Var5.e >= 1.0f && zc9Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        zc9Var3 = (zc9) arrayList.get(i5);
                    } else {
                        zc9Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        zc9Var4 = (zc9) arrayList.get(i6);
                    } else {
                        zc9Var4 = null;
                    }
                    zc9 d = ProfileStoriesView.d(zc9Var3, zc9Var4, zc9Var5);
                    imageReceiver = zc9Var5.b;
                    zc9Var2 = d;
                    zc9Var = zc9Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                zc9Var = null;
                zc9Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        iwbVar.c = imageReceiver;
        iwbVar.b = null;
        iwbVar.a = t79Var;
        iwbVar.h = 0.0f;
        iwbVar.i = cn.q.y;
        iwbVar.g = (View) t79Var.getParent();
        if (zc9Var != null && zc9Var2 != null) {
            iwbVar.f = new si(this, new RectF(zc9Var.m), zc9Var, new RectF(zc9Var2.m), zc9Var2);
            return true;
        }
        iwbVar.f = null;
        return true;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final long u(long j, long j2) {
        return 0L;
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(fjdVar.a);
        canvas.save();
        canvas.concat(fjdVar.c);
        canvas.drawBitmap(fjdVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override
    public final void v1(Editable editable) {
        ((b3a) this.b).h();
    }

    @Override
    public final boolean w1() {
        return true;
    }

    @Override
    public final void x(px9 px9Var, int i, int i2) {
        z2a z2aVar;
        m6c textSelectionHelper;
        b3a b3aVar = (b3a) this.b;
        if (!b3aVar.x && i != i2 && (z2aVar = b3aVar.s) != null && (textSelectionHelper = ((iz9) z2aVar).a.getTextSelectionHelper()) != null) {
            px9Var.post(new g21(this, px9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final int y0() {
        ao0 j2 = j2();
        if (j2 != null) {
            return j2.y0();
        }
        return 0;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final void z0() {
        ((g76) this.b).k();
    }

    @Override
    public final void z1() {
        q0a q0aVar = ((s0a) this.b).K;
        if (q0aVar != null) {
            b0a b0aVar = ((xz9) q0aVar).a;
            py9 py9Var = b0aVar.U3;
            if (py9Var != null) {
                py9Var.g();
            }
            b0aVar.s3.onContentChanged();
        }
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
    public final void R0() {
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
    public final void i1() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o0() {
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
    public final void w() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void x1() {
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
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void Y0(CharSequence charSequence) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    private final void o2(m2d m2dVar, Exception exc) {
    }

    private final void p2(m2d m2dVar, Exception exc) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final long l(long j, long j2) {
        return j2;
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void t(int i, int i2) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    public dw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dw8() {
        this.a = (byte) 0;
        this.b = new Paint(2);
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f, float f2) {
    }

    private final void y2(int i, int i2, float f, int i3) {
    }

    private final void z2(int i, int i2, float f, int i3) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
