package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
public final class f98 implements p22, lb8, hma, o7, rh8, iaf, r31, c08, acf, rdf, w6a, ok, in9, co9, qz9, er4, wbf, u3a, jna, z6a, du5 {
    public final byte a;
    public Object b;

    public f98(Context context) {
        boolean isEmpty;
        this.a = (byte) 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        z();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pa9 x;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
            x.J(0, false, false);
            nm.h3(new h15(x, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final bhe A0() {
        return (dr9) this.b;
    }

    public final void B(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void B0() {
        nm.x1(((u98) this.b).fragmentView.findFocus());
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        xo9 xo9Var = (xo9) this.b;
        xo9Var.E0(i, i2, z);
        vc7 vc7Var = xo9Var.S0;
        if (vc7Var != null) {
            vc7Var.g();
            xo9Var.S0 = null;
        }
    }

    @Override
    public final boolean C1(boolean z) {
        return false;
    }

    @Override
    public final void D(do9 do9Var, int i, int i2) {
        lt9 lt9Var;
        che textSelectionHelper;
        nt9 nt9Var = (nt9) this.b;
        if (!nt9Var.x && i != i2 && (lt9Var = nt9Var.s) != null && (textSelectionHelper = ((tp9) lt9Var).a.getTextSelectionHelper()) != null) {
            do9Var.post(new y01(this, do9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int E() {
        return ((vf9) this.b).F();
    }

    @Override
    public final void I(s31 s31Var, c31 c31Var, d31 d31Var, px pxVar) {
        ((hm8) this.b).g(false, c31Var, d31Var, pxVar);
    }

    @Override
    public final nm0 J0() {
        return ((dr9) this.b).a;
    }

    @Override
    public final boolean K1() {
        return false;
    }

    @Override
    public final int L() {
        vf9 vf9Var = (vf9) this.b;
        return vf9Var.n - vf9Var.B();
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override
    public final void M0(boolean z, float[] fArr) {
        ((n6a) this.b).a0.d(z, fArr);
    }

    @Override
    public final void N(h7e h7eVar) {
        m mVar = (m) this.b;
        mVar.M0 = h7eVar;
        mVar.P0(h7eVar.info);
    }

    @Override
    public final void O() {
        int i;
        int i2;
        sh8 sh8Var = (sh8) this.b;
        a8 a8Var = sh8Var.U;
        if (sh8Var.c0) {
            i = 2131744902;
        } else {
            i = 2131744901;
        }
        a8Var.setText(ki6.M0(i, null));
        a8 a8Var2 = sh8Var.U;
        if (sh8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        a8Var2.setIcon(i2);
    }

    @Override
    public final View R(int i) {
        return ((vf9) this.b).q(i);
    }

    @Override
    public final boolean S(do9 do9Var) {
        return false;
    }

    @Override
    public final void T1() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            ((iq9) br9Var).a.f4();
        }
    }

    @Override
    public final boolean U() {
        if (((n6a) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null && ((iq9) br9Var).a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z0(int i, int i2) {
        bp9 bp9Var;
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null && (bp9Var = ((iq9) br9Var).a.U3) != null) {
            bp9Var.f(i, i2);
        }
    }

    @Override
    public final void a(do9 do9Var) {
        switch (this.a) {
            case 16:
                br9 br9Var = ((dr9) this.b).K;
                if (br9Var != null) {
                    mq9 mq9Var = ((iq9) br9Var).a;
                    mq9Var.r4(do9Var);
                    mq9Var.s3.L(do9Var, true);
                    return;
                }
                return;
            default:
                lt9 lt9Var = ((nt9) this.b).s;
                if (lt9Var != null) {
                    mq9 mq9Var2 = ((tp9) lt9Var).a;
                    mq9Var2.r4(do9Var);
                    mq9Var2.s3.L(do9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        ai8 ai8Var = (ai8) this.b;
        ai8Var.a.k0();
        ai8Var.b.k0();
    }

    @Override
    public final int b0(View view) {
        return vf9.v(view) + ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final boolean c() {
        return !((uqa) this.b).r1;
    }

    @Override
    public final void d(s31 s31Var, c31 c31Var, nt0 nt0Var, h62 h62Var) {
        ((hm8) this.b).g(true, c31Var, nt0Var, h62Var);
    }

    @Override
    public final void e(String str, boolean z) {
        uqa uqaVar = (uqa) this.b;
        e eVar = uqaVar.k1;
        if (z) {
            dz0 j = vs8.j(eVar.getParentActivity(), false, 1, null);
            j.R = str;
            j.S = false;
            CharSequence[] charSequenceArr = {ki6.M0(2131747382, "Open"), ki6.M0(2131751690, "Copy")};
            zi ziVar = new zi(this, str, (byte) 13);
            j.O = charSequenceArr;
            j.N = ziVar;
            eVar.showDialog(j);
            return;
        }
        uqaVar.f1(str);
    }

    @Override
    public final java.lang.Object f(defpackage.fr4 r5, defpackage.uy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f98.f(fr4, uy2):java.lang.Object");
    }

    @Override
    public final void g(float f) {
        zm9 zm9Var = (zm9) this.b;
        xa7 xa7Var = zm9Var.T;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(zm9Var.T, f);
    }

    @Override
    public final int g0() {
        dva dvaVar = ((eva) this.b).r;
        if (dvaVar == null) {
            return 0;
        }
        int[] iArr = dvaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * dvaVar.d;
        }
        return dvaVar.a() - dvaVar.b();
    }

    @Override
    public final CharSequence getContentDescription() {
        x7f x7fVar;
        eva evaVar = (eva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(evaVar.s)) {
                sb.append(evaVar.s);
            }
            dva dvaVar = evaVar.r;
            if (dvaVar != null && (x7fVar = dvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) x7fVar.h(0, Integer.valueOf(evaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) evaVar.r.e.h(-1, Integer.valueOf(evaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) evaVar.r.e.h(1, Integer.valueOf(evaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            tg4.g(th, true);
            return evaVar.s;
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void h1(Editable editable) {
        ((nt9) this.b).g();
    }

    @Override
    public final void i(float f) {
        xa7 xa7Var = ((zm9) this.b).T;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
    }

    @Override
    public final void i1() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            mq9 mq9Var = ((iq9) br9Var).a;
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.g();
            }
            mq9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override
    public final int j(View view) {
        return vf9.y(view) - ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void j0(String str) {
        ((ai8) this.b).u0(str);
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final boolean l1(int i) {
        if (i == ((oma) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final void n(j2d j2dVar, xa7 xa7Var) {
        uqa uqaVar = (uqa) this.b;
        gz3.E0(uqaVar.k1, xa7Var, uqaVar.g1, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
    }

    @Override
    public final boolean n0() {
        ((bf8) this.b).C0();
        return true;
    }

    @Override
    public final void o(boolean z, float f) {
        int[] iArr;
        int round;
        eva evaVar = (eva) this.b;
        dva dvaVar = evaVar.r;
        if (dvaVar != null && evaVar.n != null) {
            if (dvaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), evaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), evaVar.r.c.length - 1, 0);
                int[] iArr2 = evaVar.r.c;
                round = Math.round(nm.Y1(Math.round(((float) (length - Math.floor(length))) * evaVar.r.d) / evaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((evaVar.r.a() - evaVar.r.b()) * f) + dvaVar.b());
            }
            int i = evaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = evaVar.f;
            if (i2 != round) {
                if (evaVar.c(i2) != evaVar.c(round)) {
                    nm.c4(evaVar.e);
                }
                evaVar.f = round;
                evaVar.e(round, true);
                d8f d8fVar = evaVar.n;
                if (d8fVar != null) {
                    d8fVar.a(Integer.valueOf(evaVar.f));
                }
            }
        }
    }

    @Override
    public final void onRejoinRequested() {
        nm.h3(new vm9(this, (byte) 15));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        av8 av8Var = (av8) this.b;
        ccf ccfVar = av8Var.y;
        if (ccfVar == null) {
            return;
        }
        boolean c0 = ccfVar.c0();
        zu8 zu8Var = av8Var.Q;
        if (c0) {
            nm.h3(zu8Var);
        } else {
            nm.r(zu8Var);
        }
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new or9(this, arrayList, (byte) 14));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        by9 by9Var = ((av8) this.b).x;
        if (by9Var != null) {
            float f2 = i / i2;
            if (Math.abs(by9Var.D0 - f2) >= 1.0E-4f) {
                by9Var.D0 = f2;
                by9Var.requestLayout();
            }
        }
    }

    @Override
    public final void q(int i) {
        oma omaVar = (oma) this.b;
        rma rmaVar = omaVar.O;
        omaVar.s = i;
        if (omaVar.w != i) {
            omaVar.d.clear();
        }
        int i2 = omaVar.N;
        if (omaVar.b() == 0 && !omaVar.e.e() && !omaVar.M) {
            rmaVar.K1.e(false, true);
        } else {
            rmaVar.r2.b(i2);
        }
        omaVar.f();
        int i3 = rma.S2;
        rmaVar.z0(true);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        vq8 vq8Var = (vq8) this.b;
        dx5 g = g0gVar.a.g(519);
        vq8Var.r = g;
        vq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        vq8Var.c.requestLayout();
        return g0g.b;
    }

    public final void r(oh9 oh9Var) {
        for (int i = 0; i < oh9Var.d; i++) {
            ((HashSet) this.b).add(new nha(((Integer) oh9Var.get(i)).intValue()));
        }
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var;
        u98 u98Var = (u98) this.b;
        if (u98Var.getParentActivity() != null && (v22Var = u98Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    v22Var.V(true);
                } else {
                    v22Var.X(i);
                    u98Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = u98Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = u98Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = uu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = uu6Var.I;
                    }
                    arrayList.add(obj);
                    uu6Var.e();
                }
                u98Var.R1(arrayList);
            }
        }
    }

    @Override
    public final void s() {
        dr9 dr9Var = (dr9) this.b;
        br9 br9Var = dr9Var.K;
        if (br9Var != null) {
            ((iq9) br9Var).a.c4(dr9Var.a);
        }
    }

    public final defpackage.wa7 u(defpackage.v37 r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f98.u(v37):wa7");
    }

    @Override
    public final che u0() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            return ((iq9) br9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        return false;
    }

    @Override
    public final void w1(do9 do9Var) {
        nm0 nm0Var;
        nt9 nt9Var = (nt9) this.b;
        lt9 lt9Var = nt9Var.s;
        if (lt9Var != null && (nm0Var = nt9Var.a) != null) {
            mq9 mq9Var = ((tp9) lt9Var).a;
            ArrayList arrayList = mq9Var.w3;
            long j = nm0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((nm0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    bp9 bp9Var = mq9Var.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = nm0Var.k;
                    ArrayList arrayList3 = nm0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        rh4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, nm0Var2);
                    mq9Var.C4();
                    mq9Var.j3.O(false);
                    bp9 bp9Var2 = mq9Var.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    mq9Var.post(new ip9(mq9Var, nm0Var2, (byte) 26));
                }
            }
        }
    }

    public final synchronized void z() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void z0(CharSequence charSequence) {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            iq9 iq9Var = (iq9) br9Var;
            if (charSequence != null && charSequence.length() > 0) {
                iq9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void F0(CharSequence charSequence) {
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void w(p3d p3dVar) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
    }

    @Override
    public final void x(int i, int i2) {
    }

    public f98(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f98(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new HashSet();
                return;
            default:
                this.b = new u6g((byte) 25);
                return;
        }
    }

    public f98(byte b, boolean z) {
        this.a = b;
    }

    public f98(ArrayList arrayList) {
        this.a = (byte) 27;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
