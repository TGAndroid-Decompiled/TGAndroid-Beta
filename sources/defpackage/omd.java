package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.SparseBooleanArray;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import org.telegram.ui.ActionBar.e;
public final class omd implements le9, e25, am9, ct9 {
    public static volatile omd f;
    public static final ne8 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public omd(vf6 vf6Var) {
        this.a = (byte) 7;
        LinearLayout linearLayout = new LinearLayout(vf6Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        if (vf6Var.I) {
            TextView textView = new TextView(vf6Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = cn.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(vf6Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, mgf.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        bo boVar = new bo(vf6Var.getContext());
        this.b = boVar;
        linearLayout.addView(boVar, mgf.o(-1, -2));
        textView2.setGravity(8388611);
        boVar.setGravity(8388613);
        boVar.setTypeface(cn.o());
        boVar.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 13.0f);
    }

    @Override
    public final boolean A() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void M() {
        byte b = this.a;
    }

    @Override
    public final boolean Q() {
        byte b = this.a;
        return false;
    }

    public final void a(l38 l38Var) {
        ((ArrayList) this.b).add(l38Var);
    }

    public final void b(ot7 ot7Var) {
        if (ot7Var instanceof uv7) {
            this.b = (uv7) ot7Var;
        } else if (ot7Var instanceof sv7) {
            this.c = (sv7) ot7Var;
        } else if (ot7Var instanceof vv7) {
            this.e = (vv7) ot7Var;
        } else if (ot7Var instanceof zz6) {
            ((HashSet) this.d).add((zz6) ot7Var);
        } else {
            wo6.j("Unsupported metadata");
        }
    }

    public final void c(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, cn.M(14.66f));
        RectF rectF = cn.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, cn.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (xo6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - cn.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            dm3 dm3Var = (dm3) arrayList.get(i2);
            M = j19.C(4.0f, dm3Var.g, M);
            if (M < 0) {
                break;
            }
            if (xo6.a0) {
                canvas.translate(-dm3Var.g, 0.0f);
                dm3Var.a(canvas);
                canvas.translate(-cn.M(4.0f), 0.0f);
            } else {
                dm3Var.a(canvas);
                canvas.translate(cn.M(4.0f) + dm3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            dm3 dm3Var2 = (dm3) this.e;
            if (dm3Var2 == null || dm3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                z4c z4cVar = new z4c(dg9.m(size, "+"), 10.0f, cn.o());
                z4cVar.q((cm3) this.b);
                obj.c = z4cVar;
                int M2 = cn.M(9.32f);
                z4c z4cVar2 = obj.c;
                obj.g = M2 + ((int) z4cVar2.c);
                z4cVar2.h();
                int i3 = l8c.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = l8c.v0(null, i3, false);
                this.e = obj;
                dm3Var2 = obj;
            }
            if (xo6.a0) {
                canvas.translate(-dm3Var2.g, 0.0f);
                ((dm3) this.e).a(canvas);
                canvas.translate(-cn.M(4.0f), 0.0f);
            } else {
                dm3Var2.a(canvas);
                canvas.translate(cn.M(4.0f) + ((dm3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                omd omdVar = new omd((byte) 11);
                omdVar.b = new ArrayList((ArrayList) this.b);
                omdVar.c = new ArrayList((ArrayList) this.c);
                omdVar.d = (String) this.d;
                omdVar.e = (String) this.e;
                return omdVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void e() {
        cn.h3(new ws9((yx1) this.b, (Activity) this.c, (h8c) this.d, (fi7) this.e, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        cn.h3(new hp1((yx1) this.b, (fi7) this.e, (byte) 8), 200L);
    }

    @Override
    public final void g(Throwable th) {
        ((cd7) this.e).c.remove((ha7) this.b);
        gnf.a((rw5) this.d);
    }

    @Override
    public final Object mo24get() {
        return new es4((hr4) ((up4) this.b).b, (yta) ((le9) this.c).mo24get(), (k23) ((up4) this.d).b, (wta) ((le9) this.e).mo24get());
    }

    public final void i(w38 w38Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                l38 l38Var = (l38) obj;
                IconCompat a = l38Var.a();
                boolean z = l38Var.d;
                Bundle bundle2 = l38Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = xdf.a(a, null);
                }
                Notification.Action.Builder a2 = h48.a(icon, l38Var.h, l38Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    i48.a(a2, z);
                }
                if (i2 >= 31) {
                    j48.a(a2, false);
                }
                g48.a(a2, bundle3);
                jr9[] jr9VarArr = l38Var.c;
                if (jr9VarArr != null) {
                    for (RemoteInput remoteInput : jr9.a(jr9VarArr)) {
                        g48.b(a2, remoteInput);
                    }
                }
                arrayList.add(g48.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = w38Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            w38Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final void j(nmd nmdVar) {
        if (((nmd) this.c) != nmdVar) {
            return;
        }
        lmd lmdVar = (lmd) this.d;
        if (lmdVar != null) {
            cn.r(lmdVar);
            this.d = null;
        }
        lmd lmdVar2 = (lmd) this.e;
        if (lmdVar2 != null) {
            cn.r(lmdVar2);
            this.e = null;
        }
        synchronized (smd.y) {
            smd smdVar = smd.A;
            if (smdVar != null) {
                smdVar.q();
                smd.A = null;
            }
        }
        this.c = null;
        nmdVar.c.run(-1L);
        o();
    }

    public final boolean k() {
        return ((ArrayList) this.d).isEmpty();
    }

    @Override
    public final void l() {
        yx1 yx1Var = (yx1) this.b;
        yx1Var.showDialog(new z19((e) yx1Var, 3, true));
    }

    public final void o() {
        boolean z;
        if (((nmd) this.c) == null) {
            nmd nmdVar = (nmd) ((ArrayDeque) this.b).pollFirst();
            this.c = nmdVar;
            if (nmdVar != null) {
                int i = 0;
                lmd lmdVar = new lmd(this, nmdVar, (byte) 0);
                this.d = lmdVar;
                cn.h3(lmdVar, 10000L);
                bf9 bf9Var = nmdVar.b;
                String str = bf9Var.b;
                String str2 = bf9Var.f;
                mmd mmdVar = new mmd(this, nmdVar);
                dt3 k = smd.k(str);
                byte[] f2 = smd.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = end.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        tk4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (smd.y) {
                            smd smdVar = smd.A;
                            if (smdVar != null) {
                                smdVar.q();
                                smd.A = null;
                            }
                            try {
                                smd smdVar2 = new smd(k, str2, f2);
                                smd.A = smdVar2;
                                smdVar2.x = mmdVar;
                                vt vtVar = vt.f;
                                if (vtVar != null) {
                                    vtVar.d.add(smdVar2);
                                }
                                smdVar2.j.execute(new pmd(smdVar2, (byte) 1));
                                cn.g3(new pmd(smdVar2, (byte) 2));
                                i = smd.A.i.getLocalPort();
                            } catch (Exception e) {
                                tk4.g(e, true);
                                smd smdVar3 = smd.A;
                                if (smdVar3 != null) {
                                    smdVar3.q();
                                    smd.A = null;
                                }
                            }
                        }
                    }
                }
                nmdVar.d = i;
                if (i == 0) {
                    j(nmdVar);
                }
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        fa7 fa7Var = (fa7) obj;
        rw5 rw5Var = (rw5) this.d;
        ib7 ib7Var = (ib7) this.c;
        cd7 cd7Var = (cd7) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = cd7Var.c;
        bb7 bb7Var = cd7Var.b;
        ha7 ha7Var = (ha7) this.b;
        copyOnWriteArraySet.remove(ha7Var);
        boolean z = false;
        try {
            if (!ib7Var.i()) {
                vc7 vc7Var = (vc7) ha7Var.e;
                vc7Var.getClass();
                IBinder asBinder = vc7Var.a.asBinder();
                fa7Var.getClass();
                if (bb7Var.c0(ha7Var)) {
                    j3e.g("MediaSessionStub", "Controller " + ha7Var + " has sent connection request multiple times");
                }
                bb7Var.e(asBinder, ha7Var, fa7Var.a, fa7Var.b);
                s11 V = bb7Var.V(ha7Var);
                if (V == null) {
                    j3e.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    ib7Var.t();
                    px8 px8Var = ib7Var.t;
                    lx8 lx8Var = ib7Var.s;
                    ib7Var.t();
                    ax8 ax8Var = fa7Var.b;
                    lx8 a0 = cd7Var.a0(cd7Var.b0(lx8Var));
                    if (bb7Var.c0(ha7Var)) {
                        wcc wccVar = a0.j;
                        cnc cncVar = a0.F;
                        bb7Var.I0();
                        tx2 tx2Var = (tx2) ((ru) bb7Var.c).get(ha7Var);
                        if (tx2Var != null) {
                            tx2Var.h = wccVar;
                            tx2Var.i = cncVar;
                        }
                    }
                    MediaSession.Token token = ((qa7) ib7Var.h.p.b).c.b;
                    ib7Var.t();
                    b16 b16Var = fa7Var.c;
                    if (b16Var == null) {
                        ib7Var.t();
                        b16Var = ib7Var.y;
                    }
                    b16 b16Var2 = fa7Var.d;
                    if (b16Var2 == null) {
                        ib7Var.t();
                        b16Var2 = ib7Var.z;
                    }
                    ib7Var.t();
                    b16 b16Var3 = b16Var;
                    zq9 zq9Var = ib7Var.r;
                    b16 b16Var4 = b16Var2;
                    esa esaVar = fa7Var.a;
                    ax8 q = px8Var.q();
                    Bundle bundle = new Bundle(ib7Var.j.a.d);
                    Bundle bundle2 = fa7Var.e;
                    if (bundle2 == null) {
                        ib7Var.t();
                        bundle2 = ib7Var.A;
                    }
                    wx2 wx2Var = new wx2(cd7Var, b16Var3, b16Var4, zq9Var, esaVar, ax8Var, q, bundle, bundle2, a0, token);
                    if (!ib7Var.i()) {
                        try {
                            ((qw5) rw5Var).a(V.d(), wx2Var.a(ha7Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!ib7Var.x || !ib7.j(ha7Var)) {
                                ib7Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        gnf.a(rw5Var);
                        return;
                    }
                }
            }
            gnf.a(rw5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                gnf.a(rw5Var);
            }
            throw th;
        }
    }

    @Override
    public final void y(android.view.View r14, defpackage.pm9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.omd.y(android.view.View, pm9, boolean, boolean):void");
    }

    @Override
    public final boolean z() {
        byte b = this.a;
        return true;
    }

    private final void m() {
    }

    private final void n() {
    }

    public omd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public omd(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public omd(s23 s23Var, qd3 qd3Var, nl1 nl1Var) {
        this.a = (byte) 15;
        this.b = s23Var;
        this.c = nl1Var;
        this.d = hke.a(Integer.MAX_VALUE, null, 6);
        this.e = new fxd((byte) 7);
        h86 h86Var = (h86) s23Var.c().get(nu7.b);
        if (h86Var != null) {
            h86Var.invokeOnCompletion(new xw7(qd3Var, this, (byte) 1));
        }
    }

    public omd(cm3 cm3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = cm3Var;
    }

    public omd(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new uv7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new vv7(currentTimeMillis, currentTimeMillis);
                return;
            case 10:
            default:
                this.b = new ArrayDeque();
                return;
            case 11:
                this.b = new ArrayList();
                this.c = new ArrayList();
                return;
        }
    }

    public omd(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = sye.a;
        if (context == null) {
            this.e = h20.f;
        }
    }

    public omd(mc3 mc3Var, sc3 sc3Var, cf8 cf8Var) {
        this.a = (byte) 12;
        this.b = mc3Var;
        this.c = sc3Var;
        this.d = cf8Var;
    }

    public omd(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new f5b(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        pe8 pe8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            pe8 pe8Var2 = (pe8) arrayList.get(i2);
            int i3 = pe8Var2.e;
            if (i3 > i) {
                pe8Var = pe8Var2;
                i = i3;
            }
        }
        this.e = pe8Var;
    }

    public omd(byte b, boolean z) {
        this.a = b;
    }

    public omd(zq9 zq9Var, fy7 fy7Var, ct4 ct4Var, fy7 fy7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (zq9Var != null) {
            obj = b16.q(zq9Var);
        } else {
            bw4 bw4Var = b16.b;
            obj = zq9.e;
        }
        this.b = obj;
        this.c = fy7Var;
        this.d = ct4Var;
        this.e = fy7Var2;
    }

    private final void d(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
