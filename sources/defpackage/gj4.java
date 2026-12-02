package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.view.View;
import java.io.EOFException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class gj4 implements dc9, skc, uoc, mn5, tn5, w70, ta4, d29, e28, r40, vi4, q22, sd9, f2d, byb, o7, ir5 {
    public final byte a;
    public Object b;

    public gj4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = js5.p();
                return;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 25:
                this.b = new Paint(2);
                return;
            default:
                this.b = new ju4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A() {
        x84 x84Var = ((jq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a.j0 = true;
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new i40(aj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean B(int i) {
        return false;
    }

    @Override
    public final void B0(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null && (arrayList = wdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((wdb) tr8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C(long j, boolean z) {
        tr8 tr8Var = (tr8) this.b;
        if (!z) {
            tr8Var.m(j);
            return;
        }
        mlc mlcVar = tr8Var.e;
        if (mlcVar != null) {
            mlcVar.p0(j, true);
        } else if (tr8Var.i()) {
            tr8Var.F.m(j, true);
        } else {
            mlc mlcVar2 = tr8Var.E;
            if (mlcVar2 != null) {
                mlcVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((za6) this.b).h(f);
    }

    @Override
    public final void E1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.E = f;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(t1dVar.a);
        canvas.save();
        canvas.concat(t1dVar.c);
        canvas.drawBitmap(t1dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void G(float f, int i) {
        ((za6) this.b).h(f);
    }

    @Override
    public final void H0(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.P = f;
        tr8Var.b();
    }

    @Override
    public final void I(wi4 wi4Var, boolean z) {
        is1 is1Var = ((xq7) this.b).x;
        if (is1Var != null) {
            is1Var.D(wi4Var.a);
        }
    }

    @Override
    public final void K(kj5 kj5Var) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, kj5Var, (byte) 1));
        }
    }

    @Override
    public final void M(float f) {
        switch (this.a) {
            case 14:
                jh8 jh8Var = (jh8) this.b;
                ac8.e(jh8Var.a).k("-1", f);
                jh8Var.e.setBrushSize(f);
                return;
            default:
                sgb sgbVar = (sgb) this.b;
                ac8.e(sgbVar.z1).k(String.valueOf(t11.a.indexOf(sgbVar.I0.getCurrentBrush())), f);
                emb embVar = sgbVar.u1;
                embVar.c = f;
                sgbVar.F0(embVar, null, false);
                return;
        }
    }

    @Override
    public final void N(int i, int i2) {
        sg5 sg5Var = (sg5) this.b;
        sg5Var.X = i;
        ol.W3(sg5Var.b);
    }

    public final android.view.ViewGroup O(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj4.O(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null && (arrayList = wdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((wdb) tr8Var.d.T.get(i)).W = f;
        }
    }

    public final void P() {
        ((bs4) this.b).d.R();
    }

    @Override
    public final void P1(float f) {
        wdb wdbVar = ((tr8) this.b).d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.a0 = f;
        wdbVar.j = true;
    }

    public final void S(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        g59 g59Var = ((c59) this.b).e;
        if (g59Var != null && g59Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (g59Var.c.d && i == 2) {
                b = 1;
            }
            g59Var.d = b;
            SharedPreferences.Editor edit = g59Var.f().edit();
            if (g59Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = g59Var.d;
            if (b2 == 0) {
                if (g59Var.n != 0) {
                    ConnectionsManager.getInstance(g59Var.a).cancelRequest(g59Var.n, true);
                    g59Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = g59Var.c()) != null) {
                g59Var.f = c;
                g59Var.b.setFreeLink(g59Var.d(c));
            }
            if (g59Var.d != 1) {
                z2 = false;
            }
            g59Var.n(false, z2);
        }
    }

    @Override
    public final void S1() {
        ((tr8) this.b).p(null);
    }

    @Override
    public final void V() {
        tr8 tr8Var = (tr8) this.b;
        tr8Var.s(null, null, true);
        ohb ohbVar = ((dhb) tr8Var).D0;
        dhb dhbVar = ohbVar.Y0;
        if (dhbVar != null) {
            dhbVar.s(null, null, true);
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            sgbVar.p0();
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null) {
            ehbVar.setHasRoundVideo(false);
        }
        wdb wdbVar = ohbVar.L1;
        if (wdbVar != null) {
            File file = wdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                wdbVar = ohbVar.L1;
                wdbVar.o0 = null;
            }
            if (wdbVar.p0 != null) {
                try {
                    new File(ohbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ohbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void X(boolean z, float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null) {
            wdbVar.Z = f;
            wdbVar.j = true;
            mlc mlcVar = tr8Var.e;
            if (mlcVar != null && mlcVar.U() != -9223372036854775807L) {
                tr8Var.m(f * ((float) tr8Var.e.U()));
            }
        }
    }

    @Override
    public final void Y() {
        ((jq6) this.b).u();
    }

    @Override
    public final void Z() {
        RectF rectF = ProfileActivity.Z6;
        wz9.d(new rn8((ProfileActivity) this.b, (byte) 4));
    }

    @Override
    public final void Z1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.t0 = f;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    @Override
    public final void a(float f) {
        byte b = this.a;
    }

    public final byte a0() {
        int read = ((g61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return !((xq7) this.b).N;
        }
    }

    @Override
    public final void b0() {
        ol.u1(((b68) this.b).fragmentView.findFocus());
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null && (arrayList = wdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((wdb) tr8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(int i, boolean z) {
        h15 h15Var = (h15) this.b;
        if (h15Var.h2 == i) {
            return;
        }
        h15Var.h2 = i;
        h15Var.Z1.g();
        h15Var.P1.O(true);
    }

    public final int c0() {
        return ((a0() & 255) << 24) | ((a0() & 255) << 16) | ((a0() & 255) << 8) | (a0() & 255);
    }

    @Override
    public final void c1(long j) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.r0 = j;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    public final int d0() {
        return ((a0() & Byte.MAX_VALUE) << 21) | ((a0() & Byte.MAX_VALUE) << 14) | ((a0() & Byte.MAX_VALUE) << 7) | (a0() & Byte.MAX_VALUE);
    }

    @Override
    public final void dismiss() {
        ((sg5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((xq7) this.b).v();
    }

    @Override
    public final void e1(boolean z) {
        zu9 zu9Var;
        ohb ohbVar = ((dhb) ((tr8) this.b)).D0;
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            zu9 zu9Var2 = null;
            if (!z) {
                if (sgbVar.getSelectedEntity() instanceof zu9) {
                    ohbVar.w1.E0(null, true);
                }
            } else if (!(sgbVar.getSelectedEntity() instanceof zu9)) {
                x18 x18Var = ohbVar.w1.L0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < x18Var.getChildCount()) {
                        View childAt = x18Var.getChildAt(i2);
                        if (childAt instanceof zu9) {
                            zu9Var = (zu9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        zu9Var = null;
                        break;
                    }
                }
                if (zu9Var != null) {
                    sgb sgbVar2 = ohbVar.w1;
                    x18 x18Var2 = sgbVar2.L0;
                    while (true) {
                        if (i >= x18Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = x18Var2.getChildAt(i);
                        if (childAt2 instanceof zu9) {
                            zu9Var2 = (zu9) childAt2;
                            break;
                        }
                        i++;
                    }
                    sgbVar2.E0(zu9Var2, true);
                }
            }
        }
    }

    @Override
    public final void f(int i) {
        gm6 gm6Var;
        jq6 jq6Var = (jq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (gm6Var = jq6Var.d1) != null) {
            gm6Var.d(i);
        }
        aj2 aj2Var = jq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new ge(aj2Var, i, (byte) 4));
        }
    }

    @Override
    public final void g() {
        ((uj4) this.b).j0.finish();
    }

    @Override
    public final void g0(Exception exc) {
        bmd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void g2(long j) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.D = j;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 14:
                jh8 jh8Var = (jh8) this.b;
                t11 currentBrush = jh8Var.e.getCurrentBrush();
                int i = jh8Var.a;
                if (currentBrush == null) {
                    return ac8.e(i).i;
                }
                return ac8.e(i).f("-1", currentBrush.c());
            default:
                sgb sgbVar = (sgb) this.b;
                t11 currentBrush2 = sgbVar.I0.getCurrentBrush();
                int i2 = sgbVar.z1;
                if (currentBrush2 == null) {
                    return ac8.e(i2).i;
                }
                return ac8.e(i2).f(String.valueOf(t11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        uj4 uj4Var = (uj4) this.b;
        if (view instanceof oka) {
            uj4Var.f(((oka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof rka) {
            uj4Var.f(((rka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof kka) {
            uj4Var.f(((kka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof sy2) {
            uj4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof mh3) {
                if (!uj4Var.p0.x0()) {
                    mh3 mh3Var = (mh3) view;
                    if (mh3Var.b0(f)) {
                        uj4Var.j0.k(mh3Var);
                        return true;
                    }
                }
                uj4Var.f(((mh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    public final void h0(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((g61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void i(boolean z) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new xgc((byte) 3, aj2Var, z));
        }
    }

    @Override
    public final void invalidate() {
        ((qo4) this.b).o.invalidate();
    }

    @Override
    public final void j(int i) {
        bn2 bn2Var = ((tr8) this.b).F;
        if (bn2Var != null) {
            ArrayList arrayList = bn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                an2 an2Var = (an2) obj;
                if (an2Var.a == i) {
                    an2Var.b.e(true, 1.0f);
                    bn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void j0() {
        ((jq6) this.b).l1 = true;
    }

    @Override
    public final boolean k(yi4 yi4Var) {
        return false;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((ke8) this.b).Y && (view instanceof dd8)) {
            dd8 dd8Var = (dd8) view;
            dd8Var.y.d(dd8Var);
        }
    }

    @Override
    public final void l(float f) {
        ((uj4) this.b).j0.j(f);
    }

    @Override
    public final void m(long j) {
        jq6 jq6Var = (jq6) this.b;
        jq6Var.o1 = true;
        aj2 aj2Var = jq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new vt(aj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.s0 = f;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p1(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null && (arrayList = wdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((wdb) tr8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void q(boolean z) {
        ke8 ke8Var = (ke8) this.b;
        ke8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            ke8.a0(ke8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        ke8Var.L.i1(true);
    }

    @Override
    public final void s(kj5 kj5Var) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, kj5Var, (byte) 0));
        }
    }

    @Override
    public final boolean s0(int i) {
        Object obj;
        ke8 ke8Var = (ke8) this.b;
        bs6 bs6Var = ke8Var.K;
        if (bs6Var != null) {
            obj = Integer.valueOf(((ls6) bs6Var.e.get(i)).C);
        } else {
            obj = ((ps6) ke8Var.f.get(i)).B;
        }
        return ke8Var.b.containsKey(obj);
    }

    @Override
    public final void s1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.F = f;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override
    public final void t(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.u0 = f;
        wdbVar.j = true;
        tr8Var.b();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        b68 b68Var = (b68) this.b;
        if (b68Var.getParentActivity() != null && (w22Var = b68Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    w22Var.W(true);
                } else {
                    w22Var.Y(i);
                    b68Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = b68Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = b68Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    ls6 ls6Var = (ls6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = ls6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = ls6Var.I;
                    }
                    arrayList.add(obj);
                    ls6Var.e();
                }
                b68Var.J1(arrayList);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                vib vibVar = vib.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final int u(int i) {
        return 0;
    }

    @Override
    public final void u0() {
        x84 x84Var = ((jq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override
    public final boolean v(int i) {
        if (((ke8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void v0(boolean z) {
        tr8 tr8Var = (tr8) this.b;
        if (tr8Var.i()) {
            tr8Var.F.getClass();
        }
        tr8Var.x(-4, z);
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        ky8 ky8Var = ((ny8) this.b).h.H0;
        if (ky8Var != null) {
            ky8Var.d();
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.G = f;
        wdbVar.j = true;
        tr8Var.b();
    }

    @Override
    public final void z() {
        ((jq6) this.b).n1 = true;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    private final void T(float f) {
    }

    private final void W(float f) {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p(int i) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void r(int i, int i2) {
    }

    public gj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public gj4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final Object mo11get() {
        return new af6((Context) ((ju5) this.b).a);
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
