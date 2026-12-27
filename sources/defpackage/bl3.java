package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bl3 implements nda, w68, uga, jw4, u9, vv5, dle, va4, kn2, nme, df1, id1, rwa, q7, aq8 {
    public final byte a;
    public Object b;

    public bl3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new te8(10);
                return;
            case 21:
                this.b = new Bundle();
                return;
            default:
                this.b = new ConcurrentHashMap(16);
                return;
        }
    }

    public static void S(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override
    public final FrameLayout A() {
        return ((qub) this.b).s1;
    }

    @Override
    public final krd B() {
        return ((qub) this.b).m1;
    }

    @Override
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override
    public final void C0(xv7 xv7Var) {
        rh8 rh8Var = (rh8) this.b;
        if (!TextUtils.isEmpty(xv7Var.b)) {
            rh8Var.c0[0].setText(xv7Var.b);
        }
        if (!TextUtils.isEmpty(xv7Var.d)) {
            rh8Var.c0[1].setText(xv7Var.d);
        }
        if (!TextUtils.isEmpty(xv7Var.c)) {
            rh8Var.c0[2].setText(xv7Var.c);
        }
        int i = xv7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    rh8Var.x = "female";
                    rh8Var.c0[4].setText(qo6.M0(2131747134, null));
                }
            } else {
                rh8Var.x = "male";
                rh8Var.c0[4].setText(qo6.M0(2131747073, null));
            }
        }
        if (!TextUtils.isEmpty(xv7Var.m)) {
            String str = xv7Var.m;
            rh8Var.s = str;
            String str2 = (String) rh8Var.c1.get(str);
            if (str2 != null) {
                rh8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(xv7Var.l)) {
            String str3 = xv7Var.l;
            rh8Var.w = str3;
            String str4 = (String) rh8Var.c1.get(str3);
            if (str4 != null) {
                rh8Var.c0[6].setText(str4);
            }
        }
        int i2 = xv7Var.k;
        if (i2 > 0 && xv7Var.j > 0 && xv7Var.i > 0) {
            rh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(xv7Var.j), Integer.valueOf(xv7Var.i)));
        }
    }

    public final void D(c97 c97Var, h87 h87Var, ArrayList arrayList) {
        pb5 pb5Var = (pb5) this.b;
        if (c97Var == pb5Var.y && h87Var != null) {
            k97 k97Var = pb5Var.x.a;
            String d = h87Var.d();
            l97 l97Var = new l97(k97Var, d, pb5Var.b(k97Var, d), false);
            l97Var.i(h87Var);
            if (pb5Var.d != l97Var) {
                pb5Var.h(pb5Var, l97Var, pb5Var.y, 3, pb5Var.x, arrayList);
                pb5Var.x = null;
                pb5Var.y = null;
            }
        } else if (c97Var == pb5Var.e) {
            if (h87Var != null) {
                pb5Var.n(pb5Var.d, h87Var);
            }
            pb5Var.d.n(arrayList);
        }
    }

    @Override
    public final jf1 E() {
        qub qubVar = (qub) this.b;
        qubVar.V1 = true;
        return qubVar.Y();
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final boolean G(float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        View view = null;
        nw6Var.S = null;
        int childCount = nw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = nw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !nw6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean I(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        an.r(nw6Var.L);
        nw6.k(nw6Var);
        nw6Var.m(true, false, f);
        nw6Var.invalidate();
        nw6Var.U.a(true, true);
        return true;
    }

    @Override
    public final boolean J(int i) {
        if (i == ((dfa) this.b).h0) {
            return true;
        }
        return false;
    }

    @Override
    public final void J0(long j) {
        td4 td4Var;
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            rle rleVar = bvbVar.e;
            if (rleVar != null && ((td4Var = rleVar.d) == null || !td4Var.c0())) {
                return;
            }
            bvbVar.m(j);
        }
    }

    @Override
    public final void K(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, false, f);
        nw6Var.invalidate();
    }

    @Override
    public final void K0(db4 db4Var) {
        ((qub) this.b).v0(db4Var);
    }

    @Override
    public final void L(ArrayList arrayList) {
        boolean z;
        dfa dfaVar = (dfa) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            dfaVar.N.add(((mda) arrayList.get(i)).a);
        }
        ip3 ip3Var = dfaVar.Y;
        if (ip3Var != null) {
            if (dfaVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            ip3Var.d(z, false);
        }
        dfaVar.f();
    }

    @Override
    public final jf1 N() {
        od8 od8Var = ((qub) this.b).v0;
        for (int i = 0; i < od8Var.getChildCount(); i++) {
            if (od8Var.getChildAt(i) instanceof jf1) {
                return (jf1) od8Var.getChildAt(i);
            }
        }
        return null;
    }

    public final boolean P(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.P(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final long R() {
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            return bvbVar.getCurrentPosition();
        }
        return 0L;
    }

    public final defpackage.mt7 T(defpackage.pg3 r17, defpackage.wx5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.T(pg3, wx5, int):mt7");
    }

    public final void U(String str, Bitmap bitmap) {
        pu puVar = MediaMetadataCompat.d;
        if (puVar.containsKey(str) && ((Integer) puVar.get(str)).intValue() != 2) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    public final void V(long j) {
        pu puVar = MediaMetadataCompat.d;
        if (puVar.containsKey("android.media.metadata.DURATION") && ((Integer) puVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            po6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    @Override
    public final void V0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        pq4 pq4Var = (pq4) this.b;
        Handler handler = pq4Var.E0;
        u04 u04Var = pq4Var.F0;
        handler.removeCallbacks(u04Var);
        TextView textView = pq4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(u04Var, 2000L);
    }

    @Override
    public final FrameLayout W() {
        return (qub) this.b;
    }

    public final void X(String str, String str2) {
        pu puVar = MediaMetadataCompat.d;
        if (puVar.containsKey(str) && ((Integer) puVar.get(str)).intValue() != 1) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final String Y() {
        return null;
    }

    public final void Z() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 2);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override
    public final void a() {
        jq8 jq8Var = (jq8) this.b;
        jq8Var.a.k0();
        jq8Var.b.k0();
    }

    @Override
    public final long a0() {
        urb urbVar = ((qub) this.b).R1;
        if (urbVar == null) {
            return 0L;
        }
        return urbVar.a0 * ((float) urbVar.h0);
    }

    public final void b0() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 3);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override
    public final void c(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, true, f);
        an.i3(nw6Var.L, 450L);
        View view2 = nw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        nw6Var.S = null;
        nw6Var.invalidate();
        nw6Var.U.a(false, true);
    }

    public final void c0() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 1);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    public final void d0(long j, int i, long j2) {
        oz6 oz6Var = (oz6) this.b;
        oz6Var.q0.getClass();
        if (i != 128) {
            if (i != 160) {
                if (i != 174) {
                    if (i != 187) {
                        if (i != 19899) {
                            if (i != 20533) {
                                if (i != 408125543) {
                                    if (i != 475249515) {
                                        if (i != 524531317) {
                                            if (i != 182) {
                                                if (i == 183 && !oz6Var.C) {
                                                    oz6Var.g(i);
                                                    oz6Var.I = -1;
                                                    oz6Var.J = -1L;
                                                    oz6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            oz6Var.A = obj;
                                            return;
                                        } else if (oz6Var.P != -1 && !oz6Var.S) {
                                            oz6Var.Q = true;
                                            return;
                                        } else {
                                            oz6Var.m();
                                            return;
                                        }
                                    } else if (!oz6Var.C) {
                                        oz6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = oz6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw we8.a("Multiple Segment elements not supported", null);
                                }
                                oz6Var.u = j;
                                oz6Var.t = j2;
                                return;
                            }
                            oz6Var.h(i);
                            oz6Var.B.j = true;
                            return;
                        }
                        oz6Var.D = -1;
                        oz6Var.E = -1L;
                        return;
                    } else if (!oz6Var.C) {
                        oz6Var.g(i);
                        oz6Var.H = -9223372036854775807L;
                        return;
                    } else {
                        return;
                    }
                }
                ?? obj2 = new Object();
                obj2.o = -1;
                obj2.p = -1;
                obj2.q = -1;
                obj2.r = -1;
                obj2.s = -1;
                obj2.t = 0;
                obj2.u = -1;
                obj2.v = 0.0f;
                obj2.w = 0.0f;
                obj2.x = 0.0f;
                obj2.y = null;
                obj2.z = -1;
                obj2.A = -1;
                obj2.B = -1;
                obj2.C = -1;
                obj2.D = 1000;
                obj2.E = 200;
                obj2.F = -1.0f;
                obj2.G = -1.0f;
                obj2.H = -1.0f;
                obj2.I = -1.0f;
                obj2.J = -1.0f;
                obj2.K = -1.0f;
                obj2.L = -1.0f;
                obj2.M = -1.0f;
                obj2.N = -1.0f;
                obj2.O = -1.0f;
                obj2.Q = 1;
                obj2.R = -1;
                obj2.S = -1;
                obj2.T = 8000;
                obj2.U = 0L;
                obj2.V = 0L;
                obj2.X = false;
                obj2.b0 = true;
                obj2.c0 = "eng";
                oz6Var.B = obj2;
                obj2.a = oz6Var.y;
                return;
            }
            oz6Var.f0 = false;
            oz6Var.g0 = 0L;
            return;
        }
        oz6Var.k(i).h = null;
        oz6Var.k(i).i = null;
    }

    @Override
    public final void e() {
        ((bt8) this.b).o0(null, true);
    }

    public final void e0(int i, String str) {
        oz6 oz6Var = (oz6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            oz6Var.h(i);
                            oz6Var.B.c0 = str;
                            return;
                        }
                        oz6Var.h(i);
                        oz6Var.B.b = str;
                        return;
                    }
                    oz6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw we8.a("DocType " + str + " not supported", null);
                } else {
                    oz6Var.y = str.equals("webm");
                    return;
                }
            }
            oz6Var.h(i);
            oz6Var.B.c = str;
            return;
        }
        oz6Var.k(i).h = str;
    }

    @Override
    public final void f() {
        int i;
        int i2;
        bq8 bq8Var = (bq8) this.b;
        c8 c8Var = bq8Var.U;
        if (bq8Var.c0) {
            i = 2131744902;
        } else {
            i = 2131744901;
        }
        c8Var.setText(qo6.M0(i, null));
        c8 c8Var2 = bq8Var.U;
        if (bq8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        c8Var2.setIcon(i2);
    }

    public final void f0(ru5 ru5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((z5f) this.b).c) {
            }
            throw new ea8(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ru5Var);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 4:
                zt4 zt4Var = (zt4) this.b;
                float f = zt4Var.b;
                return String.valueOf(Math.round((zt4Var.a.getProgress() * (zt4Var.c - f)) + f));
            default:
                return " ";
        }
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final void h(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, true, f);
        an.i3(nw6Var.L, 450L);
        nw6Var.S = null;
        nw6Var.invalidate();
        nw6Var.U.a(false, true);
    }

    @Override
    public final int h0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void i(String str) {
        ((jq8) this.b).u0(str);
    }

    @Override
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        bz4 bz4Var = (bz4) this.b;
        xy4 xy4Var = (xy4) bz4Var.F.pollFirst();
        if (xy4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xy4Var.a;
        int i = xy4Var.b;
        yx4 q = bz4Var.c.q(str);
        if (q == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        q.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void k(int i) {
        boolean z;
        dfa dfaVar = (dfa) this.b;
        dfaVar.H0--;
        dfaVar.i0 = i;
        if (dfaVar.j0 != i) {
            dfaVar.s.clear();
        }
        if (dfaVar.k0 != i) {
            dfaVar.M.clear();
        }
        dfaVar.R = true;
        ip3 ip3Var = dfaVar.Y;
        if (ip3Var != null) {
            if (dfaVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            ip3Var.d(z, true);
        }
        dfaVar.f();
        ip3 ip3Var2 = dfaVar.Y;
        if (ip3Var2 != null) {
            ip3Var2.c();
        }
    }

    public final void l(int r23, int r24, defpackage.pg3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.l(int, int, pg3):void");
    }

    @Override
    public final void l0() {
        u07 u07Var = (u07) this.b;
        if (u07Var.y1 != null) {
            u07Var.Y0(0, 1);
        }
    }

    public final String m(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            o96 o96Var = (o96) this.b;
            u96 u96Var = new u96(stringWriter, o96Var.a, o96Var.b, o96Var.c, o96Var.d);
            u96Var.h(obj);
            u96Var.j();
            u96Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final void n(int i, long j) {
        oz6 oz6Var = (oz6) this.b;
        boolean z = false;
        if (i != 136) {
            if (i != 137) {
                if (i != 145) {
                    if (i != 146) {
                        if (i != 240) {
                            if (i != 241) {
                                if (i != 20529) {
                                    if (i != 20530) {
                                        if (i != 29636) {
                                            if (i != 29637) {
                                                switch (i) {
                                                    case 131:
                                                        int i2 = (int) j;
                                                        if (i2 != 1) {
                                                            if (i2 != 2) {
                                                                if (i2 != 17) {
                                                                    if (i2 != 33) {
                                                                        oz6Var.h(i);
                                                                        oz6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    oz6Var.h(i);
                                                                    oz6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                oz6Var.h(i);
                                                                oz6Var.B.f = 3;
                                                                return;
                                                            }
                                                            oz6Var.h(i);
                                                            oz6Var.B.f = 1;
                                                            return;
                                                        }
                                                        oz6Var.h(i);
                                                        oz6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        kz6 k = oz6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        oz6Var.X = oz6Var.p(j);
                                                        return;
                                                    case 159:
                                                        oz6Var.h(i);
                                                        oz6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        oz6Var.h(i);
                                                        oz6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!oz6Var.C) {
                                                            oz6Var.g(i);
                                                            oz6Var.H = oz6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        oz6Var.h(i);
                                                        oz6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        oz6Var.h(i);
                                                        oz6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        oz6Var.T = oz6Var.p(j);
                                                        return;
                                                    case 238:
                                                        oz6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!oz6Var.C) {
                                                            oz6Var.g(i);
                                                            oz6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        oz6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        oz6Var.h(i);
                                                        oz6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw we8.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw we8.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw we8.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw we8.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw we8.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        oz6Var.E = j + oz6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        oz6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        oz6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                oz6Var.B.z = 1;
                                                                return;
                                                            }
                                                            oz6Var.B.z = 2;
                                                            return;
                                                        }
                                                        oz6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        oz6Var.h(i);
                                                        oz6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        oz6Var.h(i);
                                                        oz6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        oz6Var.h(i);
                                                        oz6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        oz6Var.h(i);
                                                        nz6 nz6Var = oz6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        nz6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        oz6Var.h(i);
                                                        oz6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        oz6Var.h(i);
                                                        oz6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        oz6Var.h(i);
                                                        oz6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        oz6Var.h(i);
                                                        oz6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        oz6Var.h(i);
                                                        oz6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        oz6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        oz6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        oz6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                oz6Var.B.u = 2;
                                                                return;
                                                            }
                                                            oz6Var.B.u = 1;
                                                            return;
                                                        }
                                                        oz6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        oz6Var.h(i);
                                                        oz6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        oz6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                oz6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        oz6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                oz6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                oz6Var.h(i);
                                                                int j2 = lq2.j((int) j);
                                                                if (j2 != -1) {
                                                                    oz6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                oz6Var.h(i);
                                                                int i6 = lq2.i((int) j);
                                                                if (i6 != -1) {
                                                                    oz6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                oz6Var.h(i);
                                                                oz6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                oz6Var.h(i);
                                                                oz6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            oz6Var.h(i);
                                            oz6Var.B.e = j;
                                            return;
                                        }
                                        oz6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw we8.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw we8.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!oz6Var.C) {
                                oz6Var.g(i);
                                if (oz6Var.J == -1) {
                                    oz6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!oz6Var.C) {
                            oz6Var.g(i);
                            if (oz6Var.K == -1) {
                                oz6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    oz6Var.k(i).c = j;
                    return;
                }
                oz6Var.k(i).b = j;
                return;
            }
            oz6Var.k(i).e = j;
            return;
        }
        oz6Var.h(i);
        nz6 nz6Var2 = oz6Var.B;
        if (j == 1) {
            z = true;
        }
        nz6Var2.b0 = z;
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        switch (this.a) {
            case 4:
                zt4 zt4Var = (zt4) this.b;
                float f2 = zt4Var.b;
                float z2 = kl4.z(zt4Var.c, f2, f, f2);
                zt4Var.d = z2;
                if (z) {
                    rp rpVar = zt4Var.e;
                    rpVar.getClass();
                    rpVar.c(null, z2);
                }
                zt4Var.invalidate();
                return;
            default:
                ol6 ol6Var = (ol6) this.b;
                ql6 ql6Var = ol6Var.H;
                int round = Math.round(f * 100.0f);
                if (round != il6.c()) {
                    il6.g = x0h.b(round, 0, 100);
                    il6.k();
                    il6.d(false);
                    ql6Var.l0();
                    ArrayList arrayList = ql6Var.s;
                    if (arrayList.isEmpty()) {
                        ql6Var.k0();
                    } else if (arrayList.size() >= 2) {
                        if (il6.c() <= 0) {
                            a0 = qo6.M0(2131748510, null);
                        } else if (il6.c() >= 100) {
                            a0 = qo6.M0(2131748509, null);
                        } else {
                            a0 = qo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(il6.c())));
                        }
                        arrayList.set(1, new kl6(2, 0, 0, 0, a0));
                        ql6Var.d.g(1);
                    }
                    if (round <= 0 || round >= 100) {
                        try {
                            ol6Var.performHapticFeedback(3, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        u07 u07Var = (u07) this.b;
        Surface surface = u07Var.y1;
        if (surface != null) {
            u07Var.f1.C(surface);
            u07Var.B1 = true;
        }
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final void r(boolean z) {
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            bvbVar.x(-8713, z);
        }
    }

    @Override
    public final Cursor s(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final boolean s0() {
        ((fn8) this.b).C0();
        return true;
    }

    @Override
    public final void t0(pme pmeVar) {
        u07 u07Var = (u07) this.b;
        u07Var.Q0 = u07Var.e(pmeVar, pmeVar.a, false, 7001);
    }

    @Override
    public final void u0() {
        xd4 xd4Var = ((u07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override
    public final db4 v() {
        return ((bt8) this.b).w0;
    }

    @Override
    public final long v0() {
        urb urbVar = ((qub) this.b).R1;
        if (urbVar == null) {
            return 0L;
        }
        return urbVar.Z * ((float) urbVar.h0);
    }

    @Override
    public final void x() {
        byte b = this.a;
    }

    public final void y(mu6 mu6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        wu6 wu6Var = (wu6) this.b;
        boolean z5 = true;
        wu6Var.R = true;
        xu6 xu6Var = wu6Var.m0;
        xu6Var.N = false;
        xu6Var.R1(0, false);
        if (an.P1()) {
            if (xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (xu6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            uu6 uu6Var = wu6Var.a;
            if (uu6Var != null && "888".equals(uu6Var.getText().toString())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (xu6Var.w) {
                xu6Var.r.clear();
                if (!z) {
                    xu6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    xu6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    xu6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    xu6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!xu6Var.r.isEmpty()) {
                    SharedPreferences g1 = kq7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !xu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !xu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            xu6Var.getParentActivity().requestPermissions((String[]) xu6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                    alertDialog$Builder.j(qo6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    df dfVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        dfVar.X = qo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        dfVar.X = qo6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        dfVar.X = qo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = ord.F5;
                    alertDialog$Builder.l(i2, 46, ord.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    xu6Var.h = xu6Var.showDialog(dfVar);
                    wu6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        vu6 vu6Var = new vu6((byte) 0, this, mu6Var);
        int i4 = mu6.J;
        mu6Var.h.b.a(z5, z5);
        an.i3(vu6Var, 400L);
    }

    @Override
    public final void y0(jf1 jf1Var) {
        ((qub) this.b).U(jf1Var);
    }

    private final void M() {
    }

    private final void O() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void b(rme rmeVar) {
    }

    @Override
    public final void t(String str) {
    }

    @Override
    public final void g(float f, float f2) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    public bl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bl3(byte b, boolean z) {
        this.a = b;
    }

    public bl3(TextView textView) {
        this.a = (byte) 2;
        this.b = new w54(textView);
    }

    public bl3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bl3(Context context, m45 m45Var) {
        this.a = (byte) 7;
        this.b = new l45(context, m45Var);
    }

    public bl3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 21;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        ta7.B(bundle);
    }
}
