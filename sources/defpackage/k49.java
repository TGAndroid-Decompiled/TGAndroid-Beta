package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaExtractor;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Looper;
import android.os.PowerManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k49 implements p59, m12, w19, v19, ib9, nab, ac2, c09, j7b, lx7, uhb, ka4, fe9, xmg, v44 {
    public final byte a;
    public Object b;
    public Object c;

    public k49(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new h48();
                this.c = new p8g();
                return;
            case 23:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 26:
                return;
            case 28:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.c = new HashMap();
                return;
        }
    }

    public static k49 L(char c) {
        return new k49(new uv9(new zk1(c, (byte) 0), (byte) 16));
    }

    @Override
    public final boolean B0(long j) {
        return ((sqe) this.c).s;
    }

    @Override
    public final void C(String str, long j, int i, shf shfVar, long j2, long j3) {
        ((qmg) this.c).g = null;
        xmg xmgVar = (xmg) this.b;
        if (xmgVar != null) {
            xmgVar.C(str, j, i, shfVar, j2, j3);
        }
    }

    public final int C0(Context context, w45 w45Var) {
        z6i.h(context);
        z6i.h(w45Var);
        int i = 0;
        if (!w45Var.v()) {
            return 0;
        }
        int i2 = w45Var.i();
        int D0 = D0(i2);
        if (D0 != -1) {
            return D0;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((b55) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int D0(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final boolean E(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            ed9 ed9Var = (ed9) ((HashMap) this.c).get(l);
            if (ed9Var != null && !ed9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override
    public final void F(String str, long j, long j2, long j3) {
        xmg xmgVar = (xmg) this.b;
        if (xmgVar != null) {
            xmgVar.F(str, j, j2, j3);
        }
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.G0(float, int):void");
    }

    @Override
    public final boolean G1() {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    public final void H0(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new pp(status));
            }
        }
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    public final boolean I(View view) {
        o12 o12Var = (o12) this.c;
        rpf rpfVar = (rpf) this.b;
        int a0 = rpfVar.a0();
        int D0 = rpfVar.D0();
        int H = rpfVar.H(view);
        int Z0 = rpfVar.Z0(view);
        o12Var.b = a0;
        o12Var.c = D0;
        o12Var.d = H;
        o12Var.e = Z0;
        o12Var.a = 24579;
        return o12Var.a();
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return ((sqe) this.c).r;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final void O0(byte[] r19, int r20, int r21, defpackage.thb r22, defpackage.zt2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.O0(byte[], int, int, thb, zt2):void");
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ybg ybgVar = (ybg) this.c;
        ybgVar.c.a(f);
        ybgVar.d.a(f);
        ybgVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    public final void T(int i) {
        y01[] y01VarArr = (y01[]) this.b;
        y01 y01Var = y01VarArr[i];
        Integer num = (Integer) y01Var.e;
        if (num != null) {
            int i2 = i << 1;
            p(y01VarArr[i2], num.intValue());
            p(y01VarArr[i2 + 1], ((Integer) y01Var.e).intValue());
            y01Var.e = null;
        }
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        erf erfVar = (erf) this.c;
        qbg i = fqf.i(view, qbgVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = erfVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            qbg b = fqf.b(erfVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final v44 a(Class cls, lw7 lw7Var) {
        ((HashMap) this.b).put(cls, lw7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    public final long a0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return h0(1, i, i2);
    }

    @Override
    public final void accept(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.accept(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final void b(o59 o59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            o59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            o59Var.close();
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final int b1() {
        return 1;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final boolean mo11e(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.mo11e(float, float, int, android.view.View):boolean");
    }

    public final void f(int i, int i2, int i3) {
        y01[] y01VarArr = (y01[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        y01VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        y01 y01Var = y01VarArr[i];
        y01 y01Var2 = y01VarArr[i4];
        y01Var2.getClass();
        y01 y01Var3 = y01VarArr[i6];
        y01Var3.getClass();
        y01Var.getClass();
        y01Var.a = Math.max(y01Var2.a, y01Var3.a);
        y01VarArr[i].b = Math.min(y01VarArr[i4].b, y01VarArr[i6].b);
    }

    @Override
    public final void g() {
        e eVar = ((tla) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 5:
                ?? obj = new Object();
                ?? obj2 = new Object();
                iy9 iy9Var = (iy9) ((j23) this.b).mo4get();
                return new cw9(obj, obj2, pb0.f, iy9Var, (w19) this.c);
            default:
                return new rea((qfa) ((v19) this.b).mo4get(), (qfa) ((v19) this.c).mo4get());
        }
    }

    @Override
    public final void h(float f) {
        e eVar = ((tla) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }

    public final long h0(int i, int i2, int i3) {
        y01 y01Var = ((y01[]) this.b)[i];
        Integer num = (Integer) y01Var.e;
        if (num != null) {
            int i4 = y01Var.c;
            int i5 = y01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = y01Var.c;
        int i7 = y01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return y01Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            T(i);
            int i8 = i << 1;
            return Math.max(h0(i8, i2, i3), h0(i8 + 1, i2, i3));
        }
        return 0L;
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
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final void k() {
        fyb fybVar = (fyb) this.b;
        ((o6f) ((qf1) this.c).b).e0(fybVar.id);
        pm.i3(new mwe(this, fybVar, (byte) 10), 300L);
    }

    @Override
    public final void l() {
        q6c q6cVar = (q6c) this.b;
        edf edfVar = (edf) this.c;
        vb9 adapter = edfVar.n.getAdapter();
        ddf ddfVar = edfVar.s;
        int i = 0;
        if (adapter == ddfVar) {
            while (i < ddfVar.e.size()) {
                szc szcVar = (szc) ddfVar.e.get(i);
                if (szcVar.set.id == q6cVar.id) {
                    ddfVar.F(szcVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        p7b p7bVar = edfVar.w;
        ArrayList arrayList = p7bVar.I;
        while (i < arrayList.size()) {
            szc szcVar2 = (szc) arrayList.get(i);
            if (szcVar2.set.id == q6cVar.id) {
                p7bVar.F(szcVar2, null);
                return;
            }
            i++;
        }
    }

    public final long l0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return o0(1, i, i2);
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        zk9 zk9Var = (zk9) this.c;
        s12 s12Var = (s12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            om9 om9Var = zk9Var.T;
            hm0 hm0Var = om9Var.m4;
            om9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ds6) {
                    om9 om9Var2 = zk9Var.T;
                    if (hm0Var != null) {
                        om9Var2.Y1(hm0Var, (ds6) obj);
                    } else {
                        om9Var2.j2((ds6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        zk9Var.T.m4 = null;
        s12Var.V(true);
    }

    @Override
    public final String n() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    public final long o0(int i, int i2, int i3) {
        y01 y01Var = ((y01[]) this.b)[i];
        Integer num = (Integer) y01Var.e;
        if (num != null) {
            int i4 = y01Var.c;
            int i5 = y01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = y01Var.c;
        int i7 = y01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return y01Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            T(i);
            int i8 = i << 1;
            return Math.min(o0(i8, i2, i3), o0(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final void p(y01 y01Var, int i) {
        y01Var.e = Integer.valueOf(i);
        int i2 = y01Var.c;
        long j = i;
        y01Var.a = j;
        y01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final List p0(CharSequence charSequence) {
        charSequence.getClass();
        lsa lsaVar = new lsa(this, charSequence, (zk1) ((uv9) this.c).b);
        ArrayList arrayList = new ArrayList();
        while (lsaVar.hasNext()) {
            arrayList.add((String) lsaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    public final sy r(tw3 tw3Var, Looper looper, ry ryVar, qy qyVar) {
        if (tw3.d(tw3Var.a)) {
            return new wba((yba) this.c, tw3Var.d);
        }
        va3 va3Var = (va3) this.b;
        ww6 ww6Var = tw3Var.a;
        Context context = va3Var.a;
        String a = qdi.a(context, ww6Var);
        if (a != null && rj7.k(a)) {
            sw6 sw6Var = ww6Var.b;
            sw6Var.getClass();
            if (sw6Var.h != -9223372036854775807L) {
                nw3 nw3Var = va3Var.e;
                if (nw3Var == null) {
                    nw3Var = new nw3(context, va3Var.c, (byte) 12);
                    va3Var.e = nw3Var;
                }
                return new pp5((Context) nw3Var.b, tw3Var, ryVar, (v73) nw3Var.c, qyVar.b);
            }
        }
        q74 q74Var = va3Var.f;
        if (q74Var == null) {
            q74Var = new q74(context, va3Var.b, va3Var.d);
            va3Var.f = q74Var;
        }
        Context context2 = q74Var.a;
        tw3Var.getClass();
        fc3 fc3Var = new fc3();
        synchronized (fc3Var) {
        }
        fc3Var.b();
        kd3 kd3Var = new kd3(context2, fc3Var);
        kd3Var.d = true;
        wk0 wk0Var = q74Var.b;
        int i = qyVar.a;
        ge3 ge3Var = q74Var.c;
        LogSessionId logSessionId = q74Var.d;
        fd3 fd3Var = (fd3) q74Var.e.get();
        ?? obj = new Object();
        obj.c = context2;
        obj.d = tw3Var;
        f17 f17Var = new f17(wk0Var, (byte) 17);
        obj.e = f17Var;
        obj.g = kd3Var;
        le3 le3Var = ge3Var.a;
        qe3 qe3Var = new qe3(context2);
        qe3Var.m(le3Var);
        o74 o74Var = new o74(context2, new s74(tw3Var, f17Var, i, ryVar, logSessionId));
        a7i.q(!o74Var.A);
        o74Var.d = new id3(kd3Var, (byte) 2);
        o74Var.d(qe3Var);
        o74Var.c(fd3Var);
        a7i.q(!o74Var.A);
        looper.getClass();
        o74Var.i = looper;
        a7i.q(!o74Var.A);
        o74Var.v = Integer.MAX_VALUE;
        a7i.q(!o74Var.A);
        o74Var.w = Integer.MAX_VALUE;
        a7i.q(!o74Var.A);
        o74Var.x = Integer.MAX_VALUE;
        a7i.q(!o74Var.A);
        o74Var.z = false;
        o74Var.b();
        e84 a2 = o74Var.a();
        obj.f = a2;
        a2.m.a(new r74(obj, ryVar, (byte) 0));
        obj.a = (byte) 0;
        obj.b = -9223372036854775807L;
        return obj;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    public final cn t0(s8d s8dVar, iqb iqbVar, int i, boolean z) {
        cn cnVar = (cn) this.b;
        if (iqbVar != null) {
            if (iqbVar.verified) {
                in2 in2Var = (in2) this.c;
                if (in2Var == null) {
                    in2Var = new in2(ave.c1, ave.g1);
                }
                this.c = in2Var;
                cnVar.g(in2Var, z);
                cnVar.k(null);
                return cnVar;
            } else if (nth.f(iqbVar.emoji_status) != 0) {
                cnVar.j(nth.f(iqbVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        if (s8dVar != null) {
            if (s8dVar.verified) {
                in2 in2Var2 = (in2) this.c;
                if (in2Var2 == null) {
                    in2Var2 = new in2(ave.c1, ave.g1);
                }
                this.c = in2Var2;
                cnVar.g(in2Var2, z);
                cnVar.k(null);
                return cnVar;
            } else if (nth.f(s8dVar.emoji_status) != 0) {
                cnVar.j(nth.f(s8dVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            } else if (s8dVar.premium) {
                cnVar.g(kq8.d().e, z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        cnVar.g(null, z);
        cnVar.k(null);
        return cnVar;
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((sqe) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final View v(int i, int i2, int i3, int i4) {
        int i5;
        o12 o12Var = (o12) this.c;
        rpf rpfVar = (rpf) this.b;
        int a0 = rpfVar.a0();
        int D0 = rpfVar.D0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View U0 = rpfVar.U0(i);
            int H = rpfVar.H(U0);
            int Z0 = rpfVar.Z0(U0);
            o12Var.b = a0;
            o12Var.c = D0;
            o12Var.d = H;
            o12Var.e = Z0;
            if (i3 != 0) {
                o12Var.a = i3;
                if (o12Var.a()) {
                    return U0;
                }
            }
            if (i4 != 0) {
                o12Var.a = i4;
                if (o12Var.a()) {
                    view = U0;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(o1 o1Var) {
        ws7.f(((zk9) this.c).getCurrentAccount()).d(o1Var);
    }

    @Override
    public final int x0() {
        return 0;
    }

    public final String y(String str) {
        Resources resources = (Resources) this.c;
        int identifier = resources.getIdentifier(str, "string", (String) this.b);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final cn y0(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof s8d) {
            return t0((s8d) tLObject, null, i, z);
        }
        if (tLObject instanceof iqb) {
            return t0(null, (iqb) tLObject, i, z);
        }
        return t0(null, null, i, z);
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final Closeable z(MediaExtractor mediaExtractor) {
        oab oabVar = new oab(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(oabVar);
        return oabVar;
    }

    public final synchronized void z0(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    log.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    log.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d(iv7 iv7Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public k49(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public k49(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = context;
                return;
            default:
                z6i.h(context);
                Resources resources = context.getResources();
                this.c = resources;
                this.b = resources.getResourcePackageName(2131689567);
                return;
        }
    }

    public k49(b55 b55Var) {
        this.a = (byte) 24;
        this.b = new SparseIntArray();
        z6i.h(b55Var);
        this.c = b55Var;
    }

    public k49(long[] jArr) {
        this.a = (byte) 6;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new y01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public k49(FrameLayout frameLayout) {
        this(18, frameLayout);
        this.a = (byte) 11;
    }

    public k49(int i, View view) {
        this.a = (byte) 11;
        this.b = new cn(pm.M(i), view);
    }

    public k49(ExecutorService executorService) {
        this.a = (byte) 3;
        this.c = new zoa(0);
        this.b = executorService;
    }

    public k49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public k49(uv9 uv9Var) {
        this.a = (byte) 10;
        wk1 wk1Var = wk1.f;
        this.c = uv9Var;
        this.b = wk1Var;
    }

    public k49(rpf rpfVar) {
        this.a = (byte) 17;
        this.b = rpfVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public k49(erf erfVar) {
        this.a = (byte) 18;
        this.c = erfVar;
        this.b = new Rect();
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
