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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
public final class n59 implements soc, jm9, mp9, dn9, ka4, cnc, t2a, w5a, xr5, OnCompleteListener, oy4, g9, hd8, rg9, OnSuccessListener {
    public final byte a;
    public Object b;

    public n59(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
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
                        N();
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
    public final void B() {
        ((ka4) this.b).B();
    }

    @Override
    public final void C(np9 np9Var, View view) {
        yn9 yn9Var = (yn9) this.b;
        sy5 K = sy5.K(yn9Var, view);
        K.h0 = true;
        yn9Var.getParentActivity();
        yn9Var.getResourceProvider();
        yn9Var.y0 = bq9.b(K, yn9Var, np9Var, false);
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final ttb D0() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var == null) {
                    return null;
                }
                return ip9Var.a.getTextSelectionHelper();
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var == null) {
                    return null;
                }
                return hp9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final boolean E(en9 en9Var) {
        return false;
    }

    @Override
    public final void G() {
        yn9 yn9Var = (yn9) this.b;
        int i = 0;
        yn9Var.z0(false, true);
        int i2 = yn9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        yn9Var.C0(i, true);
    }

    @Override
    public final sy5 H(View view) {
        return sy5.K((yn9) this.b, view);
    }

    @Override
    public final int I() {
        pe9 pe9Var = (pe9) this.b;
        return pe9Var.n - pe9Var.B();
    }

    @Override
    public final void I0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null && charSequence != null && charSequence.length() > 0) {
                    ip9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null && charSequence != null && charSequence.length() > 0) {
                    hp9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(CharSequence charSequence) {
        wo9 wo9Var = ((ws9) this.b).F;
        if (wo9Var != null && charSequence != null && charSequence.length() > 0) {
            wo9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void K() {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.E0();
        hk3 hk3Var = yn9Var.z0;
        if (hk3Var == null) {
            return;
        }
        hk3Var.setLocked(yn9Var.j0());
    }

    @Override
    public final void L(lp9 lp9Var, View view) {
        yn9 yn9Var = (yn9) this.b;
        sy5 K = sy5.K(yn9Var, view);
        K.h0 = true;
        yn9Var.y0 = bq9.c(K, yn9Var, yn9Var.getParentActivity(), yn9Var.getResourceProvider(), lp9Var, false);
    }

    @Override
    public final stb L0() {
        switch (this.a) {
            case 5:
                return (zl9) this.b;
            default:
                return (lq9) this.b;
        }
    }

    @Override
    public final void M(Editable editable) {
        ws9 ws9Var = (ws9) this.b;
        ql0 ql0Var = ws9Var.a;
        if (ql0Var != null) {
            ql0Var.s = true;
            ql0Var.r = ws9Var.r.r2;
        }
        ws9Var.w();
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            wo9Var.a();
        }
    }

    public final synchronized void N() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    public final void O(ou9 ou9Var) {
        j5c j5cVar = (j5c) this.b;
        j5cVar.b = ou9Var;
        Iterator it = ((LinkedList) j5cVar.c).iterator();
        while (it.hasNext()) {
            ((gfd) it.next()).b();
        }
        ((LinkedList) j5cVar.c).clear();
    }

    @Override
    public final View Q(int i) {
        return ((pe9) this.b).q(i);
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    public final void S(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final int T(View view) {
        return pe9.v(view) + ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final ql0 U0() {
        switch (this.a) {
            case 5:
                return ((zl9) this.b).a;
            default:
                return ((lq9) this.b).a;
        }
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final boolean Z0() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var == null || !ip9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var == null || !hp9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        yn9 yn9Var = (yn9) this.b;
        FrameLayout frameLayout = yn9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        yn9Var.z0(z, true);
        return z;
    }

    @Override
    public final p9c a0(int i, int i2) {
        p9c a0 = ((ka4) this.b).a0(i, i2);
        if (i2 != 1) {
            return a0;
        }
        return new cs4(a0);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sgd sgdVar = new sgd((TaskCompletionSource) obj2);
        phd phdVar = (phd) ((vgd) obj).k();
        Parcel e = phdVar.e();
        int i = ahd.a;
        e.writeStrongBinder(sgdVar);
        ahd.c(e, (li0) this.b);
        phdVar.f(e, 1);
    }

    @Override
    public final void b(kt9 kt9Var, String str) {
        yn9 yn9Var = (yn9) this.b;
        j5c j5cVar = yn9Var.A0;
        if (j5cVar == null) {
            j5cVar = new j5c(new am9(this, (byte) 2), yn9Var.getResourceProvider());
            yn9Var.A0 = j5cVar;
        }
        j5cVar.e(kt9Var, str);
    }

    @Override
    public final void c(int i) {
        ((yn9) this.b).q0(74, i);
    }

    @Override
    public final void d(en9 en9Var) {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    op9 op9Var = ip9Var.a;
                    op9Var.p4(en9Var);
                    op9Var.q3.k(en9Var, true);
                    return;
                }
                return;
            case 6:
            default:
                wo9 wo9Var = ((ws9) this.b).F;
                if (wo9Var != null) {
                    op9 op9Var2 = wo9Var.a;
                    op9Var2.p4(en9Var);
                    op9Var2.q3.k(en9Var, true);
                    return;
                }
                return;
            case 7:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    op9 op9Var3 = hp9Var.a;
                    op9Var3.p4(en9Var);
                    op9Var3.q3.k(en9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e() {
        int i;
        yn9 yn9Var = (yn9) this.b;
        cp9 cp9Var = yn9Var.Q.w3;
        if (cp9Var != null && cp9Var.w() && yn9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        yn9Var.C0(i, true);
        yn9Var.D0();
        yn9Var.B0();
    }

    @Override
    public final Object e0(kl9 kl9Var) {
        vz9 vz9Var = (vz9) this.b;
        vz9Var.a = kl9Var;
        return vz9Var;
    }

    @Override
    public final void e2() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    ip9Var.a.d4();
                    return;
                }
                return;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    hp9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f() {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.J0 = yn9Var.L0;
        yn9Var.z0(false, false);
        yn9Var.C0(2, true);
    }

    public final void g(ig9 ig9Var) {
        for (int i = 0; i < ig9Var.d; i++) {
            ((HashSet) this.b).add(new mga(((Integer) ig9Var.get(i)).intValue()));
        }
    }

    @Override
    public final void g1(int i, int i2) {
        co9 co9Var;
        co9 co9Var2;
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null && (co9Var = ip9Var.a.S3) != null) {
                    co9Var.f(i, i2);
                    return;
                }
                return;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null && (co9Var2 = hp9Var.a.S3) != null) {
                    co9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        gkc gkcVar;
        pua puaVar = (pua) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(puaVar.s)) {
                sb.append(puaVar.s);
            }
            oua ouaVar = puaVar.r;
            if (ouaVar != null && (gkcVar = ouaVar.e) != null) {
                CharSequence charSequence = (CharSequence) gkcVar.f(0, Integer.valueOf(puaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) puaVar.r.e.f(-1, Integer.valueOf(puaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) puaVar.r.e.f(1, Integer.valueOf(puaVar.r.a()));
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
            if4.g(th, true);
            return puaVar.s;
        }
    }

    @Override
    public final boolean h() {
        if (((n5a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h0() {
        oua ouaVar = ((pua) this.b).r;
        if (ouaVar == null) {
            return 0;
        }
        int[] iArr = ouaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * ouaVar.d;
        }
        return ouaVar.a() - ouaVar.b();
    }

    @Override
    public final boolean i() {
        ws9 ws9Var = (ws9) this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            return wo9Var.a.c5();
        }
        return false;
    }

    public final defpackage.uo3 j(defpackage.fj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n59.j(fj2):uo3");
    }

    @Override
    public final void l0(c6a c6aVar) {
        ((ka4) this.b).l0(c6aVar);
    }

    @Override
    public final void m(int i, int i2) {
        co9 co9Var;
        ws9 ws9Var = (ws9) this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null && (co9Var = wo9Var.a.S3) != null) {
            co9Var.f(i, i2);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        pua puaVar = (pua) this.b;
        oua ouaVar = puaVar.r;
        if (ouaVar != null && puaVar.n != null) {
            if (ouaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), puaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), puaVar.r.c.length - 1, 0);
                int[] iArr2 = puaVar.r.c;
                round = Math.round(ul.W1(Math.round(((float) (length - Math.floor(length))) * puaVar.r.d) / puaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((puaVar.r.a() - puaVar.r.b()) * f) + ouaVar.b());
            }
            int i = puaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = puaVar.f;
            if (i2 != round) {
                if (puaVar.c(i2) != puaVar.c(round)) {
                    ul.Y3(puaVar.e);
                }
                puaVar.f = round;
                puaVar.e(round, true);
                mkc mkcVar = puaVar.n;
                if (mkcVar != null) {
                    mkcVar.a(Integer.valueOf(puaVar.f));
                }
            }
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 5:
                zl9 zl9Var = (zl9) this.b;
                ip9 ip9Var = zl9Var.P;
                if (ip9Var != null) {
                    ip9Var.a.a4(zl9Var.a);
                    return;
                }
                return;
            default:
                lq9 lq9Var = (lq9) this.b;
                hp9 hp9Var = lq9Var.O;
                if (hp9Var != null) {
                    hp9Var.a.a4(lq9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        bc1 bc1Var = (bc1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                bc1Var.m(null);
                return;
            } else {
                bc1Var.resumeWith(task.getResult());
                return;
            }
        }
        bc1Var.resumeWith(new il9(exception));
    }

    @Override
    public final void onContentChanged() {
        yn9 yn9Var = (yn9) this.b;
        if (yn9Var.z0 != null) {
            boolean p3 = yn9Var.Q.p3();
            yn9Var.M0 = p3;
            yn9Var.z0.h(p3);
            yn9Var.z0.invalidate();
        }
        hk3 hk3Var = yn9Var.z0;
        if (hk3Var != null) {
            hk3Var.setLocked(yn9Var.j0());
        }
        Runnable runnable = yn9Var.N0;
        ul.r(runnable);
        ul.f3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((jyb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jyb jybVar = (jyb) this.b;
        Scroller scroller = jybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            jybVar.c.fling((int) jybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) jybVar.Y1, 0, Integer.MAX_VALUE);
            jybVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jyb jybVar = (jyb) this.b;
        Scroller scroller = jybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        jybVar.Z1 = Utilities.i(jybVar.Z1 + f, jybVar.Y1, 0.0f);
        jybVar.X0();
        jybVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        drd drdVar = (drd) this.b;
        drdVar.h = (mha) obj;
        za1 za1Var = drdVar.g;
        if (za1Var != null) {
            za1Var.a();
        }
    }

    @Override
    public final void p(int i) {
        nla nlaVar = (nla) this.b;
        qla qlaVar = nlaVar.L;
        nlaVar.s = i;
        if (nlaVar.w != i) {
            nlaVar.d.clear();
        }
        int i2 = nlaVar.K;
        if (nlaVar.b() == 0 && !nlaVar.e.e() && !nlaVar.J) {
            qlaVar.H1.e(false, true);
        } else {
            qlaVar.o2.b(i2);
        }
        nlaVar.f();
        int i3 = qla.P2;
        qlaVar.y0(true);
    }

    @Override
    public final void q(en9 en9Var, int i, int i2) {
        wo9 wo9Var;
        ttb textSelectionHelper;
        ws9 ws9Var = (ws9) this.b;
        if (!ws9Var.H && i != i2 && (wo9Var = ws9Var.F) != null && (textSelectionHelper = wo9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != ws9Var) {
                ws9Var.post(new l01(this, en9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final int r(View view) {
        return pe9.y(view) - ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void r1() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    op9 op9Var = ip9Var.a;
                    co9 co9Var = op9Var.S3;
                    if (co9Var != null) {
                        co9Var.g();
                    }
                    op9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    op9 op9Var2 = hp9Var.a;
                    co9 co9Var2 = op9Var2.S3;
                    if (co9Var2 != null) {
                        co9Var2.g();
                    }
                    op9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(boolean z, float[] fArr) {
        ((n5a) this.b).W.d(z, fArr);
    }

    @Override
    public final boolean s1(int i) {
        if (i == ((nla) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final void u(ql0 ql0Var) {
        yn9 yn9Var = (yn9) this.b;
        if (ql0Var != null && (ql0Var.b instanceof TL_iv.pageBlockMap) && ul.J1(yn9Var)) {
            b32 b32Var = new b32(yn9Var.getParentActivity(), yn9Var, false, false, false, yn9Var.getResourceProvider());
            b32Var.d3 = new esf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new db8(yn9Var, ql0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        d99 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.J(0, false, false);
            ul.e3(new gm1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final int z() {
        return ((pe9) this.b).F();
    }

    @Override
    public final void A() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void P(en9 en9Var) {
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void v(int i) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void k(en9 en9Var, boolean z) {
    }

    public n59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public n59(ugd ugdVar, li0 li0Var) {
        this.a = (byte) 28;
        this.b = li0Var;
    }

    public n59(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new HashSet();
                return;
            default:
                this.b = new bu9((byte) 20);
                return;
        }
    }

    public n59(byte b, boolean z) {
        this.a = b;
    }
}
