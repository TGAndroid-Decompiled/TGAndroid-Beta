package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
public final class eb9 implements tkc, yi9, cm9, sj9, r84, djc, iz9, l2a, rp5, iw4, e9, x98, hd9, OnSuccessListener, r9 {
    public final byte a;
    public Object b;

    public eb9(Context context) {
        boolean isEmpty;
        this.a = (byte) 15;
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
                        d();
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
    public final int A() {
        return ((fb9) this.b).F();
    }

    @Override
    public final void B(mk0 mk0Var) {
        nk9 nk9Var = (nk9) this.b;
        if (mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockMap) && hl.I1(nk9Var)) {
            s12 s12Var = new s12(nk9Var.getParentActivity(), nk9Var, false, false, false, nk9Var.getResourceProvider());
            s12Var.W3 = new hof((byte) 24);
            s12Var.J1 = true;
            s12Var.u3.setVisibility(8);
            s12Var.t4 = new u78(nk9Var, mk0Var, s12Var, (byte) 6);
            s12Var.a1();
            s12Var.show();
        }
    }

    @Override
    public final void B1() {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var != null) {
                    em9 em9Var = yl9Var.a;
                    rk9 rk9Var = em9Var.R3;
                    if (rk9Var != null) {
                        rk9Var.g();
                    }
                    em9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var != null) {
                    em9 em9Var2 = xl9Var.a;
                    rk9 rk9Var2 = em9Var2.R3;
                    if (rk9Var2 != null) {
                        rk9Var2.g();
                    }
                    em9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void C() {
        ((r84) this.b).C();
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((aia) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        return false;
    }

    @Override
    public final ypb E0() {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var == null) {
                    return null;
                }
                return yl9Var.a.getTextSelectionHelper();
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var == null) {
                    return null;
                }
                return xl9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final int I() {
        fb9 fb9Var = (fb9) this.b;
        return fb9Var.n - fb9Var.B();
    }

    @Override
    public final void J(dm9 dm9Var, View view) {
        nk9 nk9Var = (nk9) this.b;
        jw5 K = jw5.K(nk9Var, view);
        K.b0 = true;
        nk9Var.getParentActivity();
        nk9Var.getResourceProvider();
        nk9Var.y0 = rm9.b(K, nk9Var, dm9Var, false);
    }

    @Override
    public final void K(CharSequence charSequence) {
        ml9 ml9Var = ((np9) this.b).F;
        if (ml9Var != null && charSequence != null && charSequence.length() > 0) {
            ml9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final void L() {
        nk9 nk9Var = (nk9) this.b;
        int i = 0;
        nk9Var.y0(false, true);
        int i2 = nk9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        nk9Var.B0(i, true);
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var != null && charSequence != null && charSequence.length() > 0) {
                    yl9Var.a.x4(charSequence.toString());
                    return;
                }
                return;
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var != null && charSequence != null && charSequence.length() > 0) {
                    xl9Var.a.x4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(Editable editable) {
        np9 np9Var = (np9) this.b;
        mk0 mk0Var = np9Var.a;
        if (mk0Var != null) {
            mk0Var.s = true;
            mk0Var.r = np9Var.r.r2;
        }
        np9Var.w();
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            ml9Var.a();
        }
    }

    @Override
    public final jw5 N(View view) {
        return jw5.K((nk9) this.b, view);
    }

    @Override
    public final void O() {
        nk9 nk9Var = (nk9) this.b;
        nk9Var.D0();
        pi3 pi3Var = nk9Var.z0;
        if (pi3Var == null) {
            return;
        }
        pi3Var.setLocked(nk9Var.i0());
    }

    @Override
    public final void P(bm9 bm9Var, View view) {
        nk9 nk9Var = (nk9) this.b;
        jw5 K = jw5.K(nk9Var, view);
        K.b0 = true;
        nk9Var.y0 = rm9.c(K, nk9Var, nk9Var.getParentActivity(), nk9Var.getResourceProvider(), bm9Var, false);
    }

    @Override
    public final View R(int i) {
        return ((fb9) this.b).q(i);
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final xpb S0() {
        switch (this.a) {
            case 2:
                return (oi9) this.b;
            default:
                return (bn9) this.b;
        }
    }

    public final void T(int i, Object obj, hke hkeVar) {
        y0e y0eVar = (y0e) obj;
        i5e i5eVar = (i5e) this.b;
        i5eVar.o((i << 3) | 2);
        i5eVar.o(y0eVar.b(hkeVar));
        hkeVar.e(y0eVar, i5eVar.a);
    }

    @Override
    public final int U(View view) {
        return fb9.v(view) + ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final Object V(zh9 zh9Var) {
        kw9 kw9Var = (kw9) this.b;
        kw9Var.a = zh9Var;
        return kw9Var;
    }

    @Override
    public final mk0 X0() {
        switch (this.a) {
            case 2:
                return ((oi9) this.b).a;
            default:
                return ((bn9) this.b).a;
        }
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        nk9 nk9Var = (nk9) this.b;
        FrameLayout frameLayout = nk9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        nk9Var.y0(z, true);
        return z;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 24:
                vcd vcdVar = new vcd((TaskCompletionSource) obj2);
                sdd sddVar = (sdd) ((ycd) obj).k();
                Parcel e = sddVar.e();
                int i = ddd.a;
                e.writeStrongBinder(vcdVar);
                ddd.c(e, (ih0) this.b);
                sddVar.f(e, 1);
                return;
            default:
                zve zveVar = new zve((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = eqd.a;
                obtain.writeStrongBinder(zveVar);
                obtain.writeInt(1);
                ((x54) this.b).writeToParcel(obtain, 0);
                ((v7e) ((f9f) obj).k()).a(obtain, 2);
                return;
        }
    }

    @Override
    public final void b(aq9 aq9Var, String str) {
        nk9 nk9Var = (nk9) this.b;
        m1c m1cVar = nk9Var.A0;
        if (m1cVar == null) {
            m1cVar = new m1c(new pi9(this, (byte) 2), nk9Var.getResourceProvider());
            nk9Var.A0 = m1cVar;
        }
        m1cVar.e(aq9Var, str);
    }

    public final void c(yc9 yc9Var) {
        for (int i = 0; i < yc9Var.d; i++) {
            ((HashSet) this.b).add(new ada(((Integer) yc9Var.get(i)).intValue()));
        }
    }

    public final synchronized void d() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final boolean d1() {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var == null || !yl9Var.a.Y4()) {
                    return false;
                }
                return true;
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var == null || !xl9Var.a.Y4()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(tj9 tj9Var) {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var != null) {
                    em9 em9Var = yl9Var.a;
                    em9Var.l4(tj9Var);
                    em9Var.p3.u(tj9Var, true);
                    return;
                }
                return;
            case 3:
            default:
                ml9 ml9Var = ((np9) this.b).F;
                if (ml9Var != null) {
                    em9 em9Var2 = ml9Var.a;
                    em9Var2.l4(tj9Var);
                    em9Var2.p3.u(tj9Var, true);
                    return;
                }
                return;
            case 4:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var != null) {
                    em9 em9Var3 = xl9Var.a;
                    em9Var3.l4(tj9Var);
                    em9Var3.p3.u(tj9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final v5c e0(int i, int i2) {
        v5c e0 = ((r84) this.b).e0(i, i2);
        if (i2 != 1) {
            return e0;
        }
        return new bq4(e0);
    }

    @Override
    public final void f(int i) {
        ((nk9) this.b).p0(74, i);
    }

    @Override
    public final void f2() {
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var != null) {
                    yl9Var.a.Z3();
                    return;
                }
                return;
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var != null) {
                    xl9Var.a.Z3();
                    return;
                }
                return;
        }
    }

    public final void g(er9 er9Var) {
        m1c m1cVar = (m1c) this.b;
        m1cVar.b = er9Var;
        Iterator it = ((LinkedList) m1cVar.c).iterator();
        while (it.hasNext()) {
            ((jbd) it.next()).b();
        }
        ((LinkedList) m1cVar.c).clear();
    }

    @Override
    public final CharSequence getContentDescription() {
        hgc hgcVar;
        wqa wqaVar = (wqa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(wqaVar.s)) {
                sb.append(wqaVar.s);
            }
            vqa vqaVar = wqaVar.r;
            if (vqaVar != null && (hgcVar = vqaVar.e) != null) {
                CharSequence charSequence = (CharSequence) hgcVar.g(0, Integer.valueOf(wqaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) wqaVar.r.e.g(-1, Integer.valueOf(wqaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) wqaVar.r.e.g(1, Integer.valueOf(wqaVar.r.a()));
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
            ed4.g(th, true);
            return wqaVar.s;
        }
    }

    @Override
    public final boolean h() {
        np9 np9Var = (np9) this.b;
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            return ml9Var.a.Y4();
        }
        return false;
    }

    @Override
    public final void i() {
        int i;
        nk9 nk9Var = (nk9) this.b;
        sl9 sl9Var = nk9Var.Q.v3;
        if (sl9Var != null && sl9Var.w() && nk9Var.Q.H4()) {
            i = 1;
        } else {
            i = 0;
        }
        nk9Var.B0(i, true);
        nk9Var.C0();
        nk9Var.A0();
    }

    @Override
    public final int i0() {
        vqa vqaVar = ((wqa) this.b).r;
        if (vqaVar == null) {
            return 0;
        }
        int[] iArr = vqaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * vqaVar.d;
        }
        return vqaVar.a() - vqaVar.b();
    }

    public final void j(int i, Object obj, hke hkeVar) {
        i5e i5eVar = (i5e) this.b;
        i5eVar.m(i, 3);
        hkeVar.e((y0e) obj, i5eVar.a);
        i5eVar.m(i, 4);
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = dqd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            dqd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final boolean l() {
        if (((c2a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rk9 rk9Var;
        np9 np9Var = (np9) this.b;
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null && (rk9Var = ml9Var.a.R3) != null) {
            rk9Var.f(i, i2);
        }
    }

    @Override
    public final void m0(r2a r2aVar) {
        ((r84) this.b).m0(r2aVar);
    }

    @Override
    public final void n() {
        switch (this.a) {
            case 2:
                oi9 oi9Var = (oi9) this.b;
                yl9 yl9Var = oi9Var.P;
                if (yl9Var != null) {
                    yl9Var.a.W3(oi9Var.a);
                    return;
                }
                return;
            default:
                bn9 bn9Var = (bn9) this.b;
                xl9 xl9Var = bn9Var.O;
                if (xl9Var != null) {
                    xl9Var.a.W3(bn9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(boolean z, float f) {
        int[] iArr;
        int round;
        wqa wqaVar = (wqa) this.b;
        vqa vqaVar = wqaVar.r;
        if (vqaVar != null && wqaVar.n != null) {
            if (vqaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), wqaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), wqaVar.r.c.length - 1, 0);
                int[] iArr2 = wqaVar.r.c;
                round = Math.round(hl.V1(Math.round(((float) (length - Math.floor(length))) * wqaVar.r.d) / wqaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((wqaVar.r.a() - wqaVar.r.b()) * f) + vqaVar.b());
            }
            int i = wqaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = wqaVar.f;
            if (i2 != round) {
                if (wqaVar.c(i2) != wqaVar.c(round)) {
                    hl.X3(wqaVar.e);
                }
                wqaVar.f = round;
                wqaVar.e(round, true);
                ngc ngcVar = wqaVar.n;
                if (ngcVar != null) {
                    ngcVar.a(Integer.valueOf(wqaVar.f));
                }
            }
        }
    }

    @Override
    public final void o1(int i, int i2) {
        rk9 rk9Var;
        rk9 rk9Var2;
        switch (this.a) {
            case 2:
                yl9 yl9Var = ((oi9) this.b).P;
                if (yl9Var != null && (rk9Var = yl9Var.a.R3) != null) {
                    rk9Var.f(i, i2);
                    return;
                }
                return;
            default:
                xl9 xl9Var = ((bn9) this.b).O;
                if (xl9Var != null && (rk9Var2 = xl9Var.a.R3) != null) {
                    rk9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onContentChanged() {
        nk9 nk9Var = (nk9) this.b;
        if (nk9Var.z0 != null) {
            boolean l3 = nk9Var.Q.l3();
            nk9Var.M0 = l3;
            nk9Var.z0.h(l3);
            nk9Var.z0.invalidate();
        }
        pi3 pi3Var = nk9Var.z0;
        if (pi3Var != null) {
            pi3Var.setLocked(nk9Var.i0());
        }
        Runnable runnable = nk9Var.N0;
        hl.r(runnable);
        hl.e3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((nub) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nub nubVar = (nub) this.b;
        Scroller scroller = nubVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            nubVar.c.fling((int) nubVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) nubVar.Y1, 0, Integer.MAX_VALUE);
            nubVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nub nubVar = (nub) this.b;
        Scroller scroller = nubVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        nubVar.Z1 = Utilities.i(nubVar.Z1 + f, nubVar.Y1, 0.0f);
        nubVar.W0();
        nubVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        end endVar = (end) this.b;
        endVar.h = (aea) obj;
        v91 v91Var = endVar.g;
        if (v91Var != null) {
            v91Var.a();
        }
    }

    @Override
    public final void p(int i) {
        aia aiaVar = (aia) this.b;
        dia diaVar = aiaVar.L;
        aiaVar.s = i;
        if (aiaVar.w != i) {
            aiaVar.d.clear();
        }
        int i2 = aiaVar.K;
        if (aiaVar.b() == 0 && !aiaVar.e.e() && !aiaVar.J) {
            diaVar.L1.e(false, true);
        } else {
            diaVar.s2.b(i2);
        }
        aiaVar.f();
        int i3 = dia.T2;
        diaVar.E0(true);
    }

    @Override
    public final void q(tj9 tj9Var, int i, int i2) {
        ml9 ml9Var;
        ypb textSelectionHelper;
        np9 np9Var = (np9) this.b;
        if (!np9Var.H && i != i2 && (ml9Var = np9Var.F) != null && (textSelectionHelper = ml9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != np9Var) {
                np9Var.post(new iz0(this, tj9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final int r(View view) {
        return fb9.y(view) - ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void s() {
        nk9 nk9Var = (nk9) this.b;
        nk9Var.J0 = nk9Var.L0;
        nk9Var.y0(false, false);
        nk9Var.B0(2, true);
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p59 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.I(0, false, false);
            hl.d3(new bl1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void y(boolean z, float[] fArr) {
        ((c2a) this.b).W.d(z, fArr);
    }

    @Override
    public final void F() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void D(int i) {
    }

    @Override
    public final void Q(tj9 tj9Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void u(tj9 tj9Var, boolean z) {
    }

    public eb9(xcd xcdVar, ih0 ih0Var) {
        this.a = (byte) 24;
        this.b = ih0Var;
    }

    public eb9(i5e i5eVar) {
        this.a = (byte) 28;
        Charset charset = oce.a;
        this.b = i5eVar;
        i5eVar.a = this;
    }

    public eb9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                return;
            default:
                this.b = new HashSet();
                return;
        }
    }

    public eb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public eb9(ArrayList arrayList) {
        this.a = (byte) 13;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
