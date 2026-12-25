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
public final class fld implements md9, c25, al9, cs9 {
    public static volatile fld f;
    public static final nd8 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public fld(sf6 sf6Var) {
        this.a = (byte) 7;
        LinearLayout linearLayout = new LinearLayout(sf6Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        if (sf6Var.I) {
            TextView textView = new TextView(sf6Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = cn.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(sf6Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, eff.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        bo boVar = new bo(sf6Var.getContext());
        this.b = boVar;
        linearLayout.addView(boVar, eff.o(-1, -2));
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

    public final void a(x28 x28Var) {
        ((ArrayList) this.b).add(x28Var);
    }

    public final void b(at7 at7Var) {
        if (at7Var instanceof gv7) {
            this.b = (gv7) at7Var;
        } else if (at7Var instanceof ev7) {
            this.c = (ev7) at7Var;
        } else if (at7Var instanceof hv7) {
            this.e = (hv7) at7Var;
        } else if (at7Var instanceof kz6) {
            ((HashSet) this.d).add((kz6) at7Var);
        } else {
            to6.k("Unsupported metadata");
        }
    }

    public final void c(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, cn.M(14.66f));
        RectF rectF = cn.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, cn.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (uo6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - cn.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            bm3 bm3Var = (bm3) arrayList.get(i2);
            M = k09.C(4.0f, bm3Var.g, M);
            if (M < 0) {
                break;
            }
            if (uo6.a0) {
                canvas.translate(-bm3Var.g, 0.0f);
                bm3Var.a(canvas);
                canvas.translate(-cn.M(4.0f), 0.0f);
            } else {
                bm3Var.a(canvas);
                canvas.translate(cn.M(4.0f) + bm3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            bm3 bm3Var2 = (bm3) this.e;
            if (bm3Var2 == null || bm3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                t3c t3cVar = new t3c(bxb.i(size, "+"), 10.0f, cn.o());
                t3cVar.q((am3) this.b);
                obj.c = t3cVar;
                int M2 = cn.M(9.32f);
                t3c t3cVar2 = obj.c;
                obj.g = M2 + ((int) t3cVar2.c);
                t3cVar2.h();
                int i3 = d7c.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = d7c.v0(null, i3, false);
                this.e = obj;
                bm3Var2 = obj;
            }
            if (uo6.a0) {
                canvas.translate(-bm3Var2.g, 0.0f);
                ((bm3) this.e).a(canvas);
                canvas.translate(-cn.M(4.0f), 0.0f);
            } else {
                bm3Var2.a(canvas);
                canvas.translate(cn.M(4.0f) + ((bm3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                fld fldVar = new fld((byte) 11);
                fldVar.b = new ArrayList((ArrayList) this.b);
                fldVar.c = new ArrayList((ArrayList) this.c);
                fldVar.d = (String) this.d;
                fldVar.e = (String) this.e;
                return fldVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void e() {
        cn.h3(new wr9((wx1) this.b, (Activity) this.c, (z6c) this.d, (qh7) this.e, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        cn.h3(new fp1((wx1) this.b, (qh7) this.e, (byte) 8), 200L);
    }

    @Override
    public final void g(Throwable th) {
        ((nc7) this.e).c.remove((s97) this.b);
        zlf.a((nw5) this.d);
    }

    @Override
    public final Object mo24get() {
        return new cs4((fr4) ((sp4) this.b).b, (ysa) ((md9) this.c).mo24get(), (i23) ((sp4) this.d).b, (wsa) ((md9) this.e).mo24get());
    }

    public final void i(i38 i38Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                x28 x28Var = (x28) obj;
                IconCompat a = x28Var.a();
                boolean z = x28Var.d;
                Bundle bundle2 = x28Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = rcf.a(a, null);
                }
                Notification.Action.Builder a2 = t38.a(icon, x28Var.h, x28Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    u38.a(a2, z);
                }
                if (i2 >= 31) {
                    v38.a(a2, false);
                }
                s38.a(a2, bundle3);
                jq9[] jq9VarArr = x28Var.c;
                if (jq9VarArr != null) {
                    for (RemoteInput remoteInput : jq9.a(jq9VarArr)) {
                        s38.b(a2, remoteInput);
                    }
                }
                arrayList.add(s38.c(a2));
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
        Bundle bundle4 = i38Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            i38Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final void j(eld eldVar) {
        if (((eld) this.c) != eldVar) {
            return;
        }
        cld cldVar = (cld) this.d;
        if (cldVar != null) {
            cn.r(cldVar);
            this.d = null;
        }
        cld cldVar2 = (cld) this.e;
        if (cldVar2 != null) {
            cn.r(cldVar2);
            this.e = null;
        }
        synchronized (kld.y) {
            kld kldVar = kld.A;
            if (kldVar != null) {
                kldVar.q();
                kld.A = null;
            }
        }
        this.c = null;
        eldVar.c.run(-1L);
        o();
    }

    public final boolean k() {
        return ((ArrayList) this.d).isEmpty();
    }

    @Override
    public final void l() {
        wx1 wx1Var = (wx1) this.b;
        wx1Var.showDialog(new a19((e) wx1Var, 3, true));
    }

    public final void o() {
        boolean z;
        if (((eld) this.c) == null) {
            eld eldVar = (eld) ((ArrayDeque) this.b).pollFirst();
            this.c = eldVar;
            if (eldVar != null) {
                int i = 0;
                cld cldVar = new cld(this, eldVar, (byte) 0);
                this.d = cldVar;
                cn.h3(cldVar, 10000L);
                ce9 ce9Var = eldVar.b;
                String str = ce9Var.b;
                String str2 = ce9Var.f;
                dld dldVar = new dld(this, eldVar);
                bt3 k = kld.k(str);
                byte[] f2 = kld.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = wld.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        rk4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (kld.y) {
                            kld kldVar = kld.A;
                            if (kldVar != null) {
                                kldVar.q();
                                kld.A = null;
                            }
                            try {
                                kld kldVar2 = new kld(k, str2, f2);
                                kld.A = kldVar2;
                                kldVar2.x = dldVar;
                                vt vtVar = vt.f;
                                if (vtVar != null) {
                                    vtVar.d.add(kldVar2);
                                }
                                kldVar2.j.execute(new gld(kldVar2, (byte) 1));
                                cn.g3(new gld(kldVar2, (byte) 2));
                                i = kld.A.i.getLocalPort();
                            } catch (Exception e) {
                                rk4.g(e, true);
                                kld kldVar3 = kld.A;
                                if (kldVar3 != null) {
                                    kldVar3.q();
                                    kld.A = null;
                                }
                            }
                        }
                    }
                }
                eldVar.d = i;
                if (i == 0) {
                    j(eldVar);
                }
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        q97 q97Var = (q97) obj;
        nw5 nw5Var = (nw5) this.d;
        ta7 ta7Var = (ta7) this.c;
        nc7 nc7Var = (nc7) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = nc7Var.c;
        ma7 ma7Var = nc7Var.b;
        s97 s97Var = (s97) this.b;
        copyOnWriteArraySet.remove(s97Var);
        boolean z = false;
        try {
            if (!ta7Var.i()) {
                gc7 gc7Var = (gc7) s97Var.e;
                gc7Var.getClass();
                IBinder asBinder = gc7Var.a.asBinder();
                q97Var.getClass();
                if (ma7Var.c0(s97Var)) {
                    b2e.g("MediaSessionStub", "Controller " + s97Var + " has sent connection request multiple times");
                }
                ma7Var.e(asBinder, s97Var, q97Var.a, q97Var.b);
                r11 V = ma7Var.V(s97Var);
                if (V == null) {
                    b2e.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    ta7Var.t();
                    pw8 pw8Var = ta7Var.t;
                    lw8 lw8Var = ta7Var.s;
                    ta7Var.t();
                    aw8 aw8Var = q97Var.b;
                    lw8 a0 = nc7Var.a0(nc7Var.b0(lw8Var));
                    if (ma7Var.c0(s97Var)) {
                        lbc lbcVar = a0.j;
                        tlc tlcVar = a0.F;
                        ma7Var.J0();
                        rx2 rx2Var = (rx2) ((ru) ma7Var.c).get(s97Var);
                        if (rx2Var != null) {
                            rx2Var.h = lbcVar;
                            rx2Var.i = tlcVar;
                        }
                    }
                    MediaSession.Token token = ((ba7) ta7Var.h.p.b).c.b;
                    ta7Var.t();
                    x06 x06Var = q97Var.c;
                    if (x06Var == null) {
                        ta7Var.t();
                        x06Var = ta7Var.y;
                    }
                    x06 x06Var2 = q97Var.d;
                    if (x06Var2 == null) {
                        ta7Var.t();
                        x06Var2 = ta7Var.z;
                    }
                    ta7Var.t();
                    x06 x06Var3 = x06Var;
                    zp9 zp9Var = ta7Var.r;
                    x06 x06Var4 = x06Var2;
                    era eraVar = q97Var.a;
                    aw8 q = pw8Var.q();
                    Bundle bundle = new Bundle(ta7Var.j.a.d);
                    Bundle bundle2 = q97Var.e;
                    if (bundle2 == null) {
                        ta7Var.t();
                        bundle2 = ta7Var.A;
                    }
                    ux2 ux2Var = new ux2(nc7Var, x06Var3, x06Var4, zp9Var, eraVar, aw8Var, q, bundle, bundle2, a0, token);
                    if (!ta7Var.i()) {
                        try {
                            ((mw5) nw5Var).a(V.d(), ux2Var.a(s97Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!ta7Var.x || !ta7.j(s97Var)) {
                                ta7Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        zlf.a(nw5Var);
                        return;
                    }
                }
            }
            zlf.a(nw5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                zlf.a(nw5Var);
            }
            throw th;
        }
    }

    @Override
    public final void y(android.view.View r14, defpackage.pl9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fld.y(android.view.View, pl9, boolean, boolean):void");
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

    public fld(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public fld(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public fld(q23 q23Var, od3 od3Var, ll1 ll1Var) {
        this.a = (byte) 15;
        this.b = q23Var;
        this.c = ll1Var;
        this.d = dje.a(Integer.MAX_VALUE, null, 6);
        this.e = new wvd((byte) 7);
        e86 e86Var = (e86) q23Var.c().get(zt7.b);
        if (e86Var != null) {
            e86Var.invokeOnCompletion(new jw7(od3Var, this, (byte) 1));
        }
    }

    public fld(am3 am3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = am3Var;
    }

    public fld(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new gv7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new hv7(currentTimeMillis, currentTimeMillis);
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

    public fld(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = jxe.a;
        if (context == null) {
            this.e = h20.f;
        }
    }

    public fld(kc3 kc3Var, qc3 qc3Var, ce8 ce8Var) {
        this.a = (byte) 12;
        this.b = kc3Var;
        this.c = qc3Var;
        this.d = ce8Var;
    }

    public fld(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new f4b(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        pd8 pd8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            pd8 pd8Var2 = (pd8) arrayList.get(i2);
            int i3 = pd8Var2.e;
            if (i3 > i) {
                pd8Var = pd8Var2;
                i = i3;
            }
        }
        this.e = pd8Var;
    }

    public fld(byte b, boolean z) {
        this.a = b;
    }

    public fld(zp9 zp9Var, rx7 rx7Var, at4 at4Var, rx7 rx7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (zp9Var != null) {
            obj = x06.q(zp9Var);
        } else {
            zv4 zv4Var = x06.b;
            obj = zp9.e;
        }
        this.b = obj;
        this.c = rx7Var;
        this.d = at4Var;
        this.e = rx7Var2;
    }

    private final void d(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
