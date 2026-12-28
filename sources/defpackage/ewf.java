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
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class ewf implements yx4, uc9, rj9 {
    public static volatile ewf f;
    public static final o68 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public ewf(l96 l96Var) {
        this.a = (byte) 8;
        LinearLayout linearLayout = new LinearLayout(l96Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        if (l96Var.I) {
            TextView textView = new TextView(l96Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = nm.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(l96Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, nqh.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        mn mnVar = new mn(l96Var.getContext());
        this.b = mnVar;
        linearLayout.addView(mnVar, nqh.o(-1, -2));
        textView2.setGravity(8388611);
        mnVar.setGravity(8388613);
        mnVar.setTypeface(nm.o());
        mnVar.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 13.0f);
    }

    public static ewf o(f7d f7dVar) {
        ArrayList arrayList;
        ewf ewfVar;
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(1);
        calendar.add(5, -1);
        int i5 = calendar.get(5);
        int i6 = calendar.get(2) + 1;
        calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        int i7 = calendar2.get(5);
        int i8 = calendar2.get(2) + 1;
        calendar2.get(1);
        ewf ewfVar2 = new ewf(i2 + "_" + i3 + "_" + i4);
        ArrayList<sxb> arrayList2 = f7dVar.contacts;
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            sxb sxbVar = arrayList2.get(i9);
            i9++;
            sxb sxbVar2 = sxbVar;
            gqb gqbVar = sxbVar2.birthday;
            int i10 = gqbVar.day;
            qzc qzcVar = null;
            if (i10 == i2 && gqbVar.month == i3) {
                arrayList = (ArrayList) ewfVar2.d;
            } else if (i10 == i5 && gqbVar.month == i6) {
                arrayList = (ArrayList) ewfVar2.c;
            } else if (i10 == i7 && gqbVar.month == i8) {
                arrayList = (ArrayList) ewfVar2.e;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                int i11 = 0;
                while (true) {
                    if (i11 < f7dVar.users.size()) {
                        ewfVar = ewfVar2;
                        i = i7;
                        if (f7dVar.users.get(i11).id == sxbVar2.contact_id) {
                            qzcVar = f7dVar.users.get(i11);
                            break;
                        }
                        i11++;
                        i7 = i;
                        ewfVar2 = ewfVar;
                    } else {
                        ewfVar = ewfVar2;
                        i = i7;
                        break;
                    }
                }
                if (qzcVar != null && !n6f.D(qzcVar)) {
                    arrayList.add(qzcVar);
                }
            } else {
                ewfVar = ewfVar2;
                i = i7;
            }
            i7 = i;
            ewfVar2 = ewfVar;
        }
        return ewfVar2;
    }

    public final void A(int i, a1a a1aVar) {
        boolean z;
        SparseArray sparseArray = (SparseArray) this.c;
        String str = t7f.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.p("Exactly one SampleExporter can be added for each track type.", !z);
        sparseArray.put(i, a1aVar);
    }

    @Override
    public final void B(android.view.View r14, defpackage.id9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.B(android.view.View, id9, boolean, boolean):void");
    }

    public final java.lang.Object C(defpackage.vy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.C(vy2):java.lang.Object");
    }

    public final synchronized void D(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch != null && ((ArrayList) this.c) != null) {
            if (((Exception) this.e) == null) {
                this.e = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final Bundle E(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final synchronized void F(awa awaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) != null && (arrayList = (ArrayList) this.c) != null) {
            if (((Socket) this.d) == null) {
                this.d = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    awa awaVar2 = (awa) obj;
                    if (awaVar2 != awaVar) {
                        awaVar2.a(new InterruptedException());
                        awaVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.b).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final void a(aw7 aw7Var) {
        ((ArrayList) this.b).add(aw7Var);
    }

    public final void b(zt4 zt4Var) {
        if (!((ArrayList) this.b).contains(zt4Var)) {
            synchronized (((ArrayList) this.b)) {
                ((ArrayList) this.b).add(zt4Var);
            }
            zt4Var.w = true;
            return;
        }
        fn4.f(zt4Var, "Fragment already added: ");
    }

    @Override
    public final void c() {
        nm.i3(new mj9((yv1) this.b, (Activity) this.c, (wie) this.d, (xa7) this.e, (byte) 2), 200L);
    }

    public final Object clone() {
        switch (this.a) {
            case 12:
                ewf ewfVar = new ewf((byte) 12);
                ewfVar.b = new ArrayList((ArrayList) this.b);
                ewfVar.c = new ArrayList((ArrayList) this.c);
                ewfVar.d = (String) this.d;
                ewfVar.e = (String) this.e;
                return ewfVar;
            default:
                return super.clone();
        }
    }

    public final void d(hm7 hm7Var) {
        if (hm7Var instanceof no7) {
            this.b = (no7) hm7Var;
        } else if (hm7Var instanceof lo7) {
            this.c = (lo7) hm7Var;
        } else if (hm7Var instanceof oo7) {
            this.e = (oo7) hm7Var;
        } else if (hm7Var instanceof ts6) {
            ((HashSet) this.d).add((ts6) hm7Var);
        } else {
            ji6.l("Unsupported metadata");
        }
    }

    public final boolean e(long j) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((qzc) obj).id == j) {
                return true;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((qzc) obj2).id == j) {
                return true;
            }
        }
        ArrayList arrayList3 = (ArrayList) this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (((qzc) obj3).id == j) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.Object f(defpackage.vy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.f(vy2):java.lang.Object");
    }

    public final void g(long j, long[] jArr) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((xf) this.d).b;
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-j3));
                if (O0 != null && !O0.min) {
                    j2 = O0.access_hash;
                } else {
                    j2 = 0;
                }
                xe4 xe4Var = new xe4(j3, j2, i, "list_view", null, "chat_list", null, ue4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                xe4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = ue4.i(i2);
                if (i3 != null) {
                    ue4.e.postRunnable(new oe4(i3, xe4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void h(Throwable th) {
        ((x57) this.e).c.remove((c37) this.b);
        ixh.a((tq5) this.d);
    }

    public final void i(lw7 lw7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                aw7 aw7Var = (aw7) obj;
                IconCompat a = aw7Var.a();
                boolean z = aw7Var.d;
                Bundle bundle2 = aw7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = wnh.a(a, null);
                }
                Notification.Action.Builder a2 = ww7.a(icon, aw7Var.h, aw7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    xw7.a(a2, z);
                }
                if (i2 >= 31) {
                    yw7.a(a2, false);
                }
                vw7.a(a2, bundle3);
                yh9[] yh9VarArr = aw7Var.c;
                if (yh9VarArr != null) {
                    for (RemoteInput remoteInput : yh9.a(yh9VarArr)) {
                        vw7.b(a2, remoteInput);
                    }
                }
                arrayList.add(vw7.c(a2));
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
        Bundle bundle4 = lw7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            lw7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override
    public final void j() {
        nm.i3(new qn1((yv1) this.b, (xa7) this.e, (byte) 8), 200L);
    }

    @Override
    public final void k() {
        yv1 yv1Var = (yv1) this.b;
        yv1Var.showDialog(new lt8((e) yv1Var, 3, true));
    }

    public final void l(dwf dwfVar) {
        if (((dwf) this.c) != dwfVar) {
            return;
        }
        bwf bwfVar = (bwf) this.d;
        if (bwfVar != null) {
            nm.r(bwfVar);
            this.d = null;
        }
        bwf bwfVar2 = (bwf) this.e;
        if (bwfVar2 != null) {
            nm.r(bwfVar2);
            this.e = null;
        }
        synchronized (iwf.y) {
            iwf iwfVar = iwf.A;
            if (iwfVar != null) {
                iwfVar.q();
                iwf.A = null;
            }
        }
        this.c = null;
        dwfVar.c.run(-1L);
        z();
    }

    public final zt4 m(String str) {
        ov4 ov4Var = (ov4) ((HashMap) this.c).get(str);
        if (ov4Var != null) {
            return ov4Var.c;
        }
        return null;
    }

    public final zt4 n(String str) {
        for (ov4 ov4Var : ((HashMap) this.c).values()) {
            if (ov4Var != null) {
                zt4 zt4Var = ov4Var.c;
                if (!str.equals(zt4Var.e)) {
                    zt4Var = zt4Var.P.c.n(str);
                }
                if (zt4Var != null) {
                    return zt4Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        a37 a37Var = (a37) obj;
        tq5 tq5Var = (tq5) this.d;
        d47 d47Var = (d47) this.c;
        x57 x57Var = (x57) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = x57Var.c;
        bl2 bl2Var = x57Var.b;
        c37 c37Var = (c37) this.b;
        copyOnWriteArraySet.remove(c37Var);
        boolean z = false;
        try {
            if (!d47Var.i()) {
                q57 q57Var = (q57) c37Var.e;
                q57Var.getClass();
                IBinder asBinder = q57Var.a.asBinder();
                a37Var.getClass();
                if (bl2Var.B(c37Var)) {
                    cdg.g("MediaSessionStub", "Controller " + c37Var + " has sent connection request multiple times");
                }
                bl2Var.f(asBinder, c37Var, a37Var.a, a37Var.b);
                l01 x = bl2Var.x(c37Var);
                if (x == null) {
                    cdg.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    d47Var.t();
                    ap8 ap8Var = d47Var.t;
                    wo8 wo8Var = d47Var.s;
                    d47Var.t();
                    lo8 lo8Var = a37Var.b;
                    wo8 a0 = x57Var.a0(x57Var.b0(wo8Var));
                    if (bl2Var.B(c37Var)) {
                        cne cneVar = a0.j;
                        ixe ixeVar = a0.F;
                        bl2Var.K();
                        tu2 tu2Var = (tu2) ((bu) bl2Var.c).get(c37Var);
                        if (tu2Var != null) {
                            tu2Var.h = cneVar;
                            tu2Var.i = ixeVar;
                        }
                    }
                    MediaSession.Token token = ((l37) d47Var.h.p.b).c.b;
                    d47Var.t();
                    dv5 dv5Var = a37Var.c;
                    if (dv5Var == null) {
                        d47Var.t();
                        dv5Var = d47Var.y;
                    }
                    dv5 dv5Var2 = a37Var.d;
                    if (dv5Var2 == null) {
                        d47Var.t();
                        dv5Var2 = d47Var.z;
                    }
                    d47Var.t();
                    dv5 dv5Var3 = dv5Var;
                    oh9 oh9Var = d47Var.r;
                    dv5 dv5Var4 = dv5Var2;
                    oha ohaVar = a37Var.a;
                    lo8 q = ap8Var.q();
                    Bundle bundle = new Bundle(d47Var.j.a.d);
                    Bundle bundle2 = a37Var.e;
                    if (bundle2 == null) {
                        d47Var.t();
                        bundle2 = d47Var.A;
                    }
                    wu2 wu2Var = new wu2(x57Var, dv5Var3, dv5Var4, oh9Var, ohaVar, lo8Var, q, bundle, bundle2, a0, token);
                    if (!d47Var.i()) {
                        try {
                            ((sq5) tq5Var).a(x.l(), wu2Var.a(c37Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!d47Var.x || !d47.j(c37Var)) {
                                d47Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        ixh.a(tq5Var);
                        return;
                    }
                }
            }
            ixh.a(tq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                ixh.a(tq5Var);
            }
            throw th;
        }
    }

    public final tnb p(g9 g9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tnb tnbVar = (tnb) arrayList.get(i);
            if (tnbVar != null && tnbVar.b == g9Var) {
                return tnbVar;
            }
        }
        tnb tnbVar2 = new tnb((Context) this.c, g9Var);
        arrayList.add(tnbVar2);
        return tnbVar2;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (ov4 ov4Var : ((HashMap) this.c).values()) {
            if (ov4Var != null) {
                arrayList.add(ov4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (ov4 ov4Var : ((HashMap) this.c).values()) {
            if (ov4Var != null) {
                arrayList.add(ov4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List s() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final boolean t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.t():boolean");
    }

    public final void u(ov4 ov4Var) {
        zt4 zt4Var = ov4Var.c;
        String str = zt4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(zt4Var.e, ov4Var);
        if (bv4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + zt4Var);
        }
    }

    public final void v(ov4 ov4Var) {
        HashMap hashMap = (HashMap) this.c;
        zt4 zt4Var = ov4Var.c;
        if (zt4Var.W) {
            ((ev4) this.e).f(zt4Var);
        }
        if (hashMap.get(zt4Var.e) == ov4Var && ((ov4) hashMap.put(zt4Var.e, null)) != null && bv4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + zt4Var);
        }
    }

    public final void w() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.e).values()) {
            g(uptimeMillis, jArr);
        }
        this.e = new LinkedHashMap();
    }

    public final boolean x(g9 g9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(p(g9Var), new r87((Context) this.c, (ynb) menuItem));
    }

    public final boolean y(g9 g9Var, j87 j87Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        tnb p = p(g9Var);
        wta wtaVar = (wta) this.e;
        Menu menu = (Menu) wtaVar.get(j87Var);
        if (menu == null) {
            menu = new h97((Context) this.c, j87Var);
            wtaVar.put(j87Var, menu);
        }
        return callback.onCreateActionMode(p, menu);
    }

    public final void z() {
        boolean z;
        if (((dwf) this.c) == null) {
            dwf dwfVar = (dwf) ((ArrayDeque) this.b).pollFirst();
            this.c = dwfVar;
            if (dwfVar != null) {
                int i = 0;
                bwf bwfVar = new bwf(this, dwfVar, (byte) 0);
                this.d = bwfVar;
                nm.i3(bwfVar, 10000L);
                y59 y59Var = dwfVar.b;
                String str = y59Var.b;
                String str2 = y59Var.f;
                cwf cwfVar = new cwf(this, dwfVar);
                vp3 k = iwf.k(str);
                byte[] f2 = iwf.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = vwf.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        tg4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (iwf.y) {
                            iwf iwfVar = iwf.A;
                            if (iwfVar != null) {
                                iwfVar.q();
                                iwf.A = null;
                            }
                            try {
                                iwf iwfVar2 = new iwf(k, str2, f2);
                                iwf.A = iwfVar2;
                                iwfVar2.x = cwfVar;
                                ft ftVar = ft.f;
                                if (ftVar != null) {
                                    ftVar.d.add(iwfVar2);
                                }
                                iwfVar2.j.execute(new fwf(iwfVar2, (byte) 1));
                                nm.h3(new fwf(iwfVar2, (byte) 2));
                                i = iwf.A.i.getLocalPort();
                            } catch (Exception e) {
                                tg4.g(e, true);
                                iwf iwfVar3 = iwf.A;
                                if (iwfVar3 != null) {
                                    iwfVar3.q();
                                    iwf.A = null;
                                }
                            }
                        }
                    }
                }
                dwfVar.d = i;
                if (i == 0) {
                    l(dwfVar);
                }
            }
        }
    }

    @Override
    public final void b0() {
    }

    public ewf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ewf(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public ewf(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                return;
            case 10:
                this.b = new no7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new oo7(currentTimeMillis, currentTimeMillis);
                return;
            case 12:
                this.b = new ArrayList();
                this.c = new ArrayList();
                return;
            default:
                this.b = new ArrayDeque();
                return;
        }
    }

    public ewf(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = g8h.a;
        if (context == null) {
            this.e = q10.f;
        }
    }

    public ewf(h93 h93Var, n93 n93Var, d78 d78Var) {
        this.a = (byte) 13;
        this.b = h93Var;
        this.c = n93Var;
        this.d = d78Var;
    }

    public ewf(Context context, ActionMode.Callback callback) {
        this.a = (byte) 18;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new wta(0);
    }

    public ewf(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new wta(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        q68 q68Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            q68 q68Var2 = (q68) arrayList.get(i2);
            int i3 = q68Var2.e;
            if (i3 > i) {
                q68Var = q68Var2;
                i = i3;
            }
        }
        this.e = q68Var;
    }

    public ewf(String str) {
        this.a = (byte) 3;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = str;
    }

    public ewf(dz0 dz0Var) {
        this.a = (byte) 20;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.b = new WeakReference(dz0Var);
    }

    public ewf(byte b, boolean z) {
        this.a = b;
    }

    public ewf(oh9 oh9Var, xq7 xq7Var, jf4 jf4Var, xq7 xq7Var2) {
        Object obj;
        this.a = (byte) 11;
        if (oh9Var != null) {
            obj = dv5.q(oh9Var);
        } else {
            xr4 xr4Var = dv5.b;
            obj = oh9.e;
        }
        this.b = obj;
        this.c = xq7Var;
        this.d = jf4Var;
        this.e = xq7Var2;
    }

    public ewf(as3 as3Var, HashSet hashSet, xf xfVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = as3Var;
        this.c = hashSet;
        this.d = xfVar;
    }

    public ewf(JSONObject jSONObject) {
        this.a = (byte) 7;
        this.b = jSONObject.getString("clientId");
        this.c = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.d = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public ewf(oa3 oa3Var, List list) {
        this.a = (byte) 4;
        this.e = oa3Var;
        this.b = new oq7();
        this.c = mch.a();
        this.d = mn2.k(list);
    }

    public ewf(gt2 gt2Var) {
        this.a = (byte) 19;
        this.b = new ArrayList();
        for (int i = 0; i < gt2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new fye());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
