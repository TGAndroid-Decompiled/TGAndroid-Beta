package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
public final class e59 implements loc, yl9, bp9, sm9, ga4, vmc, i2a, m5a, qr5, iy4, f9, ad8, hg9, OnSuccessListener {
    public final byte a;
    public Object b;

    public e59(Context context) {
        boolean isEmpty;
        this.a = (byte) 18;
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
                        K();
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
        return ((fe9) this.b).F();
    }

    @Override
    public final void B() {
        ((ga4) this.b).B();
    }

    @Override
    public final ny5 C(View view) {
        return ny5.K((nn9) this.b, view);
    }

    @Override
    public final void C1() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    dp9 dp9Var = xo9Var.a;
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.g();
                    }
                    dp9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    dp9 dp9Var2 = wo9Var.a;
                    rn9 rn9Var2 = dp9Var2.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.g();
                    }
                    dp9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final Object D(zk9 zk9Var) {
        kz9 kz9Var = (kz9) this.b;
        kz9Var.a = zk9Var;
        return kz9Var;
    }

    @Override
    public final boolean D1(int i) {
        if (i == ((cla) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.E0();
        bk3 bk3Var = nn9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(nn9Var.j0());
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        return false;
    }

    @Override
    public final mtb F0() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var == null) {
                    return null;
                }
                return xo9Var.a.getTextSelectionHelper();
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var == null) {
                    return null;
                }
                return wo9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void H(ap9 ap9Var, View view) {
        nn9 nn9Var = (nn9) this.b;
        ny5 K = ny5.K(nn9Var, view);
        K.g0 = true;
        nn9Var.y0 = qp9.c(K, nn9Var, nn9Var.getParentActivity(), nn9Var.getResourceProvider(), ap9Var, false);
    }

    @Override
    public final int I() {
        fe9 fe9Var = (fe9) this.b;
        return fe9Var.n - fe9Var.B();
    }

    @Override
    public final void J(CharSequence charSequence) {
        lo9 lo9Var = ((ls9) this.b).F;
        if (lo9Var != null && charSequence != null && charSequence.length() > 0) {
            lo9Var.a.A4(charSequence.toString());
        }
    }

    public final synchronized void K() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void M(Editable editable) {
        ls9 ls9Var = (ls9) this.b;
        kl0 kl0Var = ls9Var.a;
        if (kl0Var != null) {
            kl0Var.s = true;
            kl0Var.r = ls9Var.r.r2;
        }
        ls9Var.w();
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            lo9Var.a();
        }
    }

    @Override
    public final void M0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null && charSequence != null && charSequence.length() > 0) {
                    xo9Var.a.A4(charSequence.toString());
                    return;
                }
                return;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null && charSequence != null && charSequence.length() > 0) {
                    wo9Var.a.A4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    public final void N(du9 du9Var) {
        c5c c5cVar = (c5c) this.b;
        c5cVar.b = du9Var;
        Iterator it = ((LinkedList) c5cVar.c).iterator();
        while (it.hasNext()) {
            ((afd) it.next()).b();
        }
        ((LinkedList) c5cVar.c).clear();
    }

    public final void O(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final View Q(int i) {
        return ((fe9) this.b).q(i);
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final int T(View view) {
        return fe9.v(view) + ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final ltb V0() {
        switch (this.a) {
            case 5:
                return (ol9) this.b;
            default:
                return (aq9) this.b;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        nn9 nn9Var = (nn9) this.b;
        FrameLayout frameLayout = nn9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        nn9Var.z0(z, true);
        return z;
    }

    @Override
    public final kl0 a1() {
        switch (this.a) {
            case 5:
                return ((ol9) this.b).a;
            default:
                return ((aq9) this.b).a;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        mgd mgdVar = new mgd((TaskCompletionSource) obj2);
        jhd jhdVar = (jhd) ((pgd) obj).k();
        Parcel e = jhdVar.e();
        int i = ugd.a;
        e.writeStrongBinder(mgdVar);
        ugd.c(e, (gi0) this.b);
        jhdVar.f(e, 1);
    }

    @Override
    public final void b(zs9 zs9Var, String str) {
        nn9 nn9Var = (nn9) this.b;
        c5c c5cVar = nn9Var.A0;
        if (c5cVar == null) {
            c5cVar = new c5c(new pl9(this, (byte) 2), nn9Var.getResourceProvider());
            nn9Var.A0 = c5cVar;
        }
        c5cVar.e(zs9Var, str);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u89 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.J(0, false, false);
            pl.e3(new am1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void c(int i) {
        ((nn9) this.b).q0(74, i);
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void d() {
        int i;
        nn9 nn9Var = (nn9) this.b;
        ro9 ro9Var = nn9Var.Q.v3;
        if (ro9Var != null && ro9Var.w() && nn9Var.Q.K4()) {
            i = 1;
        } else {
            i = 0;
        }
        nn9Var.C0(i, true);
        nn9Var.D0();
        nn9Var.B0();
    }

    @Override
    public final void e(tm9 tm9Var) {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    dp9 dp9Var = xo9Var.a;
                    dp9Var.o4(tm9Var);
                    dp9Var.p3.g(tm9Var, true);
                    return;
                }
                return;
            case 6:
            default:
                lo9 lo9Var = ((ls9) this.b).F;
                if (lo9Var != null) {
                    dp9 dp9Var2 = lo9Var.a;
                    dp9Var2.o4(tm9Var);
                    dp9Var2.p3.g(tm9Var, true);
                    return;
                }
                return;
            case 7:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    dp9 dp9Var3 = wo9Var.a;
                    dp9Var3.o4(tm9Var);
                    dp9Var3.p3.g(tm9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final j9c e0(int i, int i2) {
        j9c e0 = ((ga4) this.b).e0(i, i2);
        if (i2 != 1) {
            return e0;
        }
        return new as4(e0);
    }

    @Override
    public final boolean e1() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var == null || !xo9Var.a.b5()) {
                    return false;
                }
                return true;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var == null || !wo9Var.a.b5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void f() {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.J0 = nn9Var.L0;
        nn9Var.z0(false, false);
        nn9Var.C0(2, true);
    }

    @Override
    public final CharSequence getContentDescription() {
        zjc zjcVar;
        gua guaVar = (gua) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(guaVar.s)) {
                sb.append(guaVar.s);
            }
            fua fuaVar = guaVar.r;
            if (fuaVar != null && (zjcVar = fuaVar.e) != null) {
                CharSequence charSequence = (CharSequence) zjcVar.g(0, Integer.valueOf(guaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) guaVar.r.e.g(-1, Integer.valueOf(guaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) guaVar.r.e.g(1, Integer.valueOf(guaVar.r.a()));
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
            ef4.g(th, true);
            return guaVar.s;
        }
    }

    @Override
    public final void h2() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    xo9Var.a.c4();
                    return;
                }
                return;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    wo9Var.a.c4();
                    return;
                }
                return;
        }
    }

    public final void i(yf9 yf9Var) {
        for (int i = 0; i < yf9Var.d; i++) {
            ((HashSet) this.b).add(new bga(((Integer) yf9Var.get(i)).intValue()));
        }
    }

    @Override
    public final int i0() {
        fua fuaVar = ((gua) this.b).r;
        if (fuaVar == null) {
            return 0;
        }
        int[] iArr = fuaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * fuaVar.d;
        }
        return fuaVar.a() - fuaVar.b();
    }

    @Override
    public final boolean j() {
        ls9 ls9Var = (ls9) this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            return lo9Var.a.b5();
        }
        return false;
    }

    @Override
    public final boolean k() {
        if (((d5a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(kl0 kl0Var) {
        nn9 nn9Var = (nn9) this.b;
        if (kl0Var != null && (kl0Var.b instanceof TL_iv.pageBlockMap) && pl.J1(nn9Var)) {
            w22 w22Var = new w22(nn9Var.getParentActivity(), nn9Var, false, false, false, nn9Var.getResourceProvider());
            w22Var.d3 = new yrf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new wa8(nn9Var, kl0Var, w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override
    public final void m0(s5a s5aVar) {
        ((ga4) this.b).m0(s5aVar);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        gua guaVar = (gua) this.b;
        fua fuaVar = guaVar.r;
        if (fuaVar != null && guaVar.n != null) {
            if (fuaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), guaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), guaVar.r.c.length - 1, 0);
                int[] iArr2 = guaVar.r.c;
                round = Math.round(pl.W1(Math.round(((float) (length - Math.floor(length))) * guaVar.r.d) / guaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((guaVar.r.a() - guaVar.r.b()) * f) + fuaVar.b());
            }
            int i = guaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = guaVar.f;
            if (i2 != round) {
                if (guaVar.c(i2) != guaVar.c(round)) {
                    pl.Y3(guaVar.e);
                }
                guaVar.f = round;
                guaVar.e(round, true);
                fkc fkcVar = guaVar.n;
                if (fkcVar != null) {
                    fkcVar.a(Integer.valueOf(guaVar.f));
                }
            }
        }
    }

    @Override
    public final void o(int i) {
        cla claVar = (cla) this.b;
        fla flaVar = claVar.L;
        claVar.s = i;
        if (claVar.w != i) {
            claVar.d.clear();
        }
        int i2 = claVar.K;
        if (claVar.b() == 0 && !claVar.e.e() && !claVar.J) {
            flaVar.H1.e(false, true);
        } else {
            flaVar.o2.b(i2);
        }
        claVar.f();
        int i3 = fla.P2;
        flaVar.y0(true);
    }

    @Override
    public final void onContentChanged() {
        nn9 nn9Var = (nn9) this.b;
        if (nn9Var.z0 != null) {
            boolean o3 = nn9Var.Q.o3();
            nn9Var.M0 = o3;
            nn9Var.z0.h(o3);
            nn9Var.z0.invalidate();
        }
        bk3 bk3Var = nn9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(nn9Var.j0());
        }
        Runnable runnable = nn9Var.N0;
        pl.r(runnable);
        pl.f3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((cyb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cyb cybVar = (cyb) this.b;
        Scroller scroller = cybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            cybVar.c.fling((int) cybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) cybVar.Y1, 0, Integer.MAX_VALUE);
            cybVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cyb cybVar = (cyb) this.b;
        Scroller scroller = cybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        cybVar.Z1 = Utilities.i(cybVar.Z1 + f, cybVar.Y1, 0.0f);
        cybVar.X0();
        cybVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        yqd yqdVar = (yqd) this.b;
        yqdVar.h = (bha) obj;
        ua1 ua1Var = yqdVar.g;
        if (ua1Var != null) {
            ua1Var.a();
        }
    }

    @Override
    public final void p(int i, int i2) {
        rn9 rn9Var;
        ls9 ls9Var = (ls9) this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null && (rn9Var = lo9Var.a.R3) != null) {
            rn9Var.f(i, i2);
        }
    }

    @Override
    public final void p1(int i, int i2) {
        rn9 rn9Var;
        rn9 rn9Var2;
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null && (rn9Var = xo9Var.a.R3) != null) {
                    rn9Var.f(i, i2);
                    return;
                }
                return;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null && (rn9Var2 = wo9Var.a.R3) != null) {
                    rn9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 5:
                ol9 ol9Var = (ol9) this.b;
                xo9 xo9Var = ol9Var.P;
                if (xo9Var != null) {
                    xo9Var.a.Z3(ol9Var.a);
                    return;
                }
                return;
            default:
                aq9 aq9Var = (aq9) this.b;
                wo9 wo9Var = aq9Var.O;
                if (wo9Var != null) {
                    wo9Var.a.Z3(aq9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final int r(View view) {
        return fe9.y(view) - ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void s(tm9 tm9Var, int i, int i2) {
        lo9 lo9Var;
        mtb textSelectionHelper;
        ls9 ls9Var = (ls9) this.b;
        if (!ls9Var.H && i != i2 && (lo9Var = ls9Var.F) != null && (textSelectionHelper = lo9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != ls9Var) {
                ls9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void u(cp9 cp9Var, View view) {
        nn9 nn9Var = (nn9) this.b;
        ny5 K = ny5.K(nn9Var, view);
        K.g0 = true;
        nn9Var.getParentActivity();
        nn9Var.getResourceProvider();
        nn9Var.y0 = qp9.b(K, nn9Var, cp9Var, false);
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        ((d5a) this.b).W.d(z, fArr);
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    public final defpackage.oo3 y(defpackage.aj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e59.y(aj2):oo3");
    }

    @Override
    public final void z() {
        nn9 nn9Var = (nn9) this.b;
        int i = 0;
        nn9Var.z0(false, true);
        int i2 = nn9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        nn9Var.C0(i, true);
    }

    @Override
    public final void G() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void P(tm9 tm9Var) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void g(tm9 tm9Var, boolean z) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    public e59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public e59(ogd ogdVar, gi0 gi0Var) {
        this.a = (byte) 27;
        this.b = gi0Var;
    }

    public e59(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new HashSet();
                return;
            default:
                this.b = new p35((byte) 23);
                return;
        }
    }

    public e59(byte b, boolean z) {
        this.a = b;
    }

    public e59(ArrayList arrayList) {
        this.a = (byte) 16;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
