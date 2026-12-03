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
public final class fj4 implements cc9, rkc, toc, ln5, sn5, w70, sa4, c29, d28, r40, ui4, q22, rd9, e2d, ayb, o7, hr5 {
    public final byte a;
    public Object b;

    public fj4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = is5.p();
                return;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 25:
                this.b = new Paint(2);
                return;
            default:
                this.b = new iu4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A() {
        x84 x84Var = ((iq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a.j0 = true;
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        aj2 aj2Var = ((iq6) this.b).b1;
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
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar != null && (arrayList = vdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((vdb) sr8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C(long j, boolean z) {
        sr8 sr8Var = (sr8) this.b;
        if (!z) {
            sr8Var.m(j);
            return;
        }
        llc llcVar = sr8Var.e;
        if (llcVar != null) {
            llcVar.p0(j, true);
        } else if (sr8Var.i()) {
            sr8Var.F.m(j, true);
        } else {
            llc llcVar2 = sr8Var.E;
            if (llcVar2 != null) {
                llcVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        ((ya6) this.b).h(f);
    }

    @Override
    public final void E1(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.E = f;
        vdbVar.j = true;
        sr8Var.w(true);
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(s1dVar.a);
        canvas.save();
        canvas.concat(s1dVar.c);
        canvas.drawBitmap(s1dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void G(float f, int i) {
        ((ya6) this.b).h(f);
    }

    @Override
    public final void H0(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.P = f;
        sr8Var.b();
    }

    @Override
    public final void I(vi4 vi4Var, boolean z) {
        is1 is1Var = ((wq7) this.b).x;
        if (is1Var != null) {
            is1Var.D(vi4Var.a);
        }
    }

    @Override
    public final void K(jj5 jj5Var) {
        aj2 aj2Var = ((iq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, jj5Var, (byte) 1));
        }
    }

    @Override
    public final void M(float f) {
        switch (this.a) {
            case 14:
                ih8 ih8Var = (ih8) this.b;
                zb8.e(ih8Var.a).k("-1", f);
                ih8Var.e.setBrushSize(f);
                return;
            default:
                rgb rgbVar = (rgb) this.b;
                zb8.e(rgbVar.z1).k(String.valueOf(t11.a.indexOf(rgbVar.I0.getCurrentBrush())), f);
                dmb dmbVar = rgbVar.u1;
                dmbVar.c = f;
                rgbVar.F0(dmbVar, null, false);
                return;
        }
    }

    @Override
    public final void N(int i, int i2) {
        rg5 rg5Var = (rg5) this.b;
        rg5Var.X = i;
        ol.W3(rg5Var.b);
    }

    public final android.view.ViewGroup O(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj4.O(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar != null && (arrayList = vdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((vdb) sr8Var.d.T.get(i)).W = f;
        }
    }

    public final void P() {
        ((as4) this.b).d.R();
    }

    @Override
    public final void P1(float f) {
        vdb vdbVar = ((sr8) this.b).d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.a0 = f;
        vdbVar.j = true;
    }

    public final void S(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        f59 f59Var = ((b59) this.b).e;
        if (f59Var != null && f59Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (f59Var.c.d && i == 2) {
                b = 1;
            }
            f59Var.d = b;
            SharedPreferences.Editor edit = f59Var.f().edit();
            if (f59Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = f59Var.d;
            if (b2 == 0) {
                if (f59Var.n != 0) {
                    ConnectionsManager.getInstance(f59Var.a).cancelRequest(f59Var.n, true);
                    f59Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = f59Var.c()) != null) {
                f59Var.f = c;
                f59Var.b.setFreeLink(f59Var.d(c));
            }
            if (f59Var.d != 1) {
                z2 = false;
            }
            f59Var.n(false, z2);
        }
    }

    @Override
    public final void S1() {
        ((sr8) this.b).p(null);
    }

    @Override
    public final void V() {
        sr8 sr8Var = (sr8) this.b;
        sr8Var.s(null, null, true);
        nhb nhbVar = ((chb) sr8Var).D0;
        chb chbVar = nhbVar.Y0;
        if (chbVar != null) {
            chbVar.s(null, null, true);
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            rgbVar.p0();
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null) {
            dhbVar.setHasRoundVideo(false);
        }
        vdb vdbVar = nhbVar.L1;
        if (vdbVar != null) {
            File file = vdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                vdbVar = nhbVar.L1;
                vdbVar.o0 = null;
            }
            if (vdbVar.p0 != null) {
                try {
                    new File(nhbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                nhbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void X(boolean z, float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar != null) {
            vdbVar.Z = f;
            vdbVar.j = true;
            llc llcVar = sr8Var.e;
            if (llcVar != null && llcVar.U() != -9223372036854775807L) {
                sr8Var.m(f * ((float) sr8Var.e.U()));
            }
        }
    }

    @Override
    public final void Y() {
        ((iq6) this.b).u();
    }

    @Override
    public final void Z() {
        RectF rectF = ProfileActivity.Z6;
        vz9.d(new qn8((ProfileActivity) this.b, (byte) 4));
    }

    @Override
    public final void Z1(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.t0 = f;
        vdbVar.j = true;
        sr8Var.y(true);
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
                return !((wq7) this.b).N;
        }
    }

    @Override
    public final void b0() {
        ol.u1(((a68) this.b).fragmentView.findFocus());
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar != null && (arrayList = vdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((vdb) sr8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(int i, boolean z) {
        g15 g15Var = (g15) this.b;
        if (g15Var.h2 == i) {
            return;
        }
        g15Var.h2 = i;
        g15Var.Z1.g();
        g15Var.P1.O(true);
    }

    public final int c0() {
        return ((a0() & 255) << 24) | ((a0() & 255) << 16) | ((a0() & 255) << 8) | (a0() & 255);
    }

    @Override
    public final void c1(long j) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.r0 = j;
        vdbVar.j = true;
        sr8Var.y(true);
    }

    public final int d0() {
        return ((a0() & Byte.MAX_VALUE) << 21) | ((a0() & Byte.MAX_VALUE) << 14) | ((a0() & Byte.MAX_VALUE) << 7) | (a0() & Byte.MAX_VALUE);
    }

    @Override
    public final void dismiss() {
        ((rg5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((wq7) this.b).v();
    }

    @Override
    public final void e1(boolean z) {
        yu9 yu9Var;
        nhb nhbVar = ((chb) ((sr8) this.b)).D0;
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            yu9 yu9Var2 = null;
            if (!z) {
                if (rgbVar.getSelectedEntity() instanceof yu9) {
                    nhbVar.w1.E0(null, true);
                }
            } else if (!(rgbVar.getSelectedEntity() instanceof yu9)) {
                w18 w18Var = nhbVar.w1.L0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < w18Var.getChildCount()) {
                        View childAt = w18Var.getChildAt(i2);
                        if (childAt instanceof yu9) {
                            yu9Var = (yu9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        yu9Var = null;
                        break;
                    }
                }
                if (yu9Var != null) {
                    rgb rgbVar2 = nhbVar.w1;
                    w18 w18Var2 = rgbVar2.L0;
                    while (true) {
                        if (i >= w18Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = w18Var2.getChildAt(i);
                        if (childAt2 instanceof yu9) {
                            yu9Var2 = (yu9) childAt2;
                            break;
                        }
                        i++;
                    }
                    rgbVar2.E0(yu9Var2, true);
                }
            }
        }
    }

    @Override
    public final void f(int i) {
        fm6 fm6Var;
        iq6 iq6Var = (iq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (fm6Var = iq6Var.d1) != null) {
            fm6Var.d(i);
        }
        aj2 aj2Var = iq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new ge(aj2Var, i, (byte) 4));
        }
    }

    @Override
    public final void g() {
        ((tj4) this.b).j0.finish();
    }

    @Override
    public final void g0(Exception exc) {
        amd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((iq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void g2(long j) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.D = j;
        vdbVar.j = true;
        sr8Var.w(true);
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 14:
                ih8 ih8Var = (ih8) this.b;
                t11 currentBrush = ih8Var.e.getCurrentBrush();
                int i = ih8Var.a;
                if (currentBrush == null) {
                    return zb8.e(i).i;
                }
                return zb8.e(i).f("-1", currentBrush.c());
            default:
                rgb rgbVar = (rgb) this.b;
                t11 currentBrush2 = rgbVar.I0.getCurrentBrush();
                int i2 = rgbVar.z1;
                if (currentBrush2 == null) {
                    return zb8.e(i2).i;
                }
                return zb8.e(i2).f(String.valueOf(t11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        tj4 tj4Var = (tj4) this.b;
        if (view instanceof nka) {
            tj4Var.f(((nka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof qka) {
            tj4Var.f(((qka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof jka) {
            tj4Var.f(((jka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof sy2) {
            tj4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof mh3) {
                if (!tj4Var.p0.x0()) {
                    mh3 mh3Var = (mh3) view;
                    if (mh3Var.b0(f)) {
                        tj4Var.j0.k(mh3Var);
                        return true;
                    }
                }
                tj4Var.f(((mh3) view).getMessage(), view, 0);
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
        aj2 aj2Var = ((iq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new wgc((byte) 3, aj2Var, z));
        }
    }

    @Override
    public final void invalidate() {
        ((po4) this.b).o.invalidate();
    }

    @Override
    public final void j(int i) {
        bn2 bn2Var = ((sr8) this.b).F;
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
        ((iq6) this.b).l1 = true;
    }

    @Override
    public final boolean k(xi4 xi4Var) {
        return false;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((je8) this.b).Y && (view instanceof cd8)) {
            cd8 cd8Var = (cd8) view;
            cd8Var.y.d(cd8Var);
        }
    }

    @Override
    public final void l(float f) {
        ((tj4) this.b).j0.j(f);
    }

    @Override
    public final void m(long j) {
        iq6 iq6Var = (iq6) this.b;
        iq6Var.o1 = true;
        aj2 aj2Var = iq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new vt(aj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.s0 = f;
        vdbVar.j = true;
        sr8Var.y(true);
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
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar != null && (arrayList = vdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((vdb) sr8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void q(boolean z) {
        je8 je8Var = (je8) this.b;
        je8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            je8.a0(je8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        je8Var.L.i1(true);
    }

    @Override
    public final void s(jj5 jj5Var) {
        aj2 aj2Var = ((iq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, jj5Var, (byte) 0));
        }
    }

    @Override
    public final boolean s0(int i) {
        Object obj;
        je8 je8Var = (je8) this.b;
        as6 as6Var = je8Var.K;
        if (as6Var != null) {
            obj = Integer.valueOf(((ks6) as6Var.e.get(i)).C);
        } else {
            obj = ((os6) je8Var.f.get(i)).B;
        }
        return je8Var.b.containsKey(obj);
    }

    @Override
    public final void s1(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.F = f;
        vdbVar.j = true;
        sr8Var.w(true);
    }

    @Override
    public final void t(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.u0 = f;
        vdbVar.j = true;
        sr8Var.b();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        a68 a68Var = (a68) this.b;
        if (a68Var.getParentActivity() != null && (w22Var = a68Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    w22Var.W(true);
                } else {
                    w22Var.Y(i);
                    a68Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = a68Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = a68Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    ks6 ks6Var = (ks6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = ks6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = ks6Var.I;
                    }
                    arrayList.add(obj);
                    ks6Var.e();
                }
                a68Var.J1(arrayList);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                uib uibVar = uib.e;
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
        x84 x84Var = ((iq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override
    public final boolean v(int i) {
        if (((je8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void v0(boolean z) {
        sr8 sr8Var = (sr8) this.b;
        if (sr8Var.i()) {
            sr8Var.F.getClass();
        }
        sr8Var.x(-4, z);
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        jy8 jy8Var = ((my8) this.b).h.H0;
        if (jy8Var != null) {
            jy8Var.d();
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(float f) {
        sr8 sr8Var = (sr8) this.b;
        vdb vdbVar = sr8Var.d;
        if (vdbVar == null) {
            return;
        }
        vdbVar.G = f;
        vdbVar.j = true;
        sr8Var.b();
    }

    @Override
    public final void z() {
        ((iq6) this.b).n1 = true;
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

    public fj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fj4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final Object mo11get() {
        return new ze6((Context) ((iu5) this.b).a);
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
