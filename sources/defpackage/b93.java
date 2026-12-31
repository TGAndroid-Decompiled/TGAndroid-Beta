package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class b93 implements cz9, ib9, ow7, u2a, xp4, u9, cn5, zd5, gb6, m12, nnf, gd1, jj2 {
    public Object a;

    public b93(byte b) {
        switch (b) {
            case 6:
                this.a = new bm6();
                return;
            default:
                this.a = new k3b(mff.b);
                return;
        }
    }

    @Override
    public final md1 A() {
        d26 d26Var = ((oh8) this.a).D0;
        for (int i = 0; i < d26Var.getChildCount(); i++) {
            if (d26Var.getChildAt(i) instanceof md1) {
                return (md1) d26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void A0() {
        pm.x1(((hr5) this.a).a.getFragmentView().findFocus());
    }

    public final boolean B(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b93.B(android.view.MotionEvent):boolean");
    }

    public final void C(GroupCallMessage groupCallMessage) {
        rd5 rd5Var = (rd5) this.a;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if ((R instanceof ProfileActivity) && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            rd5Var.dismiss();
            return;
        }
        int A0 = rd5Var.A0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z = true;
        if (groupCallMessage.fromId == zhf.h(rd5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (A0 > 0 && A0 != Integer.MAX_VALUE) {
            z = false;
        }
        R.presentFragment(profileActivity, false, z);
        rd5Var.dismiss();
    }

    @Override
    public final void C1(int i, int i2) {
        ((vb9) this.a).n(i, i2, null);
    }

    public final void D() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 2);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void E() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 3);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void F() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 1);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final boolean F0(float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        View view = null;
        jn6Var.S = null;
        int childCount = jn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = jn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !jn6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final long G() {
        return ((oh8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean G1() {
        return false;
    }

    public final void H(long j, int i, long j2) {
        cq6 cq6Var = (cq6) this.a;
        cq6Var.q0.getClass();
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
                                                if (i == 183 && !cq6Var.C) {
                                                    cq6Var.g(i);
                                                    cq6Var.I = -1;
                                                    cq6Var.J = -1L;
                                                    cq6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            cq6Var.A = obj;
                                            return;
                                        } else if (cq6Var.P != -1 && !cq6Var.S) {
                                            cq6Var.Q = true;
                                            return;
                                        } else {
                                            cq6Var.m();
                                            return;
                                        }
                                    } else if (!cq6Var.C) {
                                        cq6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = cq6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw k48.a("Multiple Segment elements not supported", null);
                                }
                                cq6Var.u = j;
                                cq6Var.t = j2;
                                return;
                            }
                            cq6Var.h(i);
                            cq6Var.B.j = true;
                            return;
                        }
                        cq6Var.D = -1;
                        cq6Var.E = -1L;
                        return;
                    } else if (!cq6Var.C) {
                        cq6Var.g(i);
                        cq6Var.H = -9223372036854775807L;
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
                cq6Var.B = obj2;
                obj2.a = cq6Var.y;
                return;
            }
            cq6Var.f0 = false;
            cq6Var.g0 = 0L;
            return;
        }
        cq6Var.k(i).h = null;
        cq6Var.k(i).i = null;
    }

    public final void I(int i, String str) {
        cq6 cq6Var = (cq6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            cq6Var.h(i);
                            cq6Var.B.c0 = str;
                            return;
                        }
                        cq6Var.h(i);
                        cq6Var.B.b = str;
                        return;
                    }
                    cq6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw k48.a("DocType " + str + " not supported", null);
                } else {
                    cq6Var.y = str.equals("webm");
                    return;
                }
            }
            cq6Var.h(i);
            cq6Var.B.c = str;
            return;
        }
        cq6Var.k(i).h = str;
    }

    @Override
    public final void J0(int i, int i2) {
        ((vb9) this.a).q(i, i2);
    }

    public final void K(defpackage.i3b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b93.K(i3b):void");
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        pm.r(jn6Var.L);
        jn6.k(jn6Var);
        jn6Var.m(true, false, f);
        jn6Var.invalidate();
        jn6Var.U.a(true, true);
        return true;
    }

    @Override
    public final boolean O1(int i, View view) {
        return false;
    }

    @Override
    public final void S0(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, false, f);
        jn6Var.invalidate();
    }

    @Override
    public final FrameLayout T() {
        return (oh8) this.a;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final long W() {
        return ((oh8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(float f) {
        uh3 uh3Var = (uh3) this.a;
        th3[] th3VarArr = uh3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || th3VarArr[1].getVisibility() == 0) {
            if (uh3Var.r) {
                th3 th3Var = th3VarArr[0];
                th3Var.setTranslationX((-f) * th3Var.getMeasuredWidth());
                th3VarArr[1].setTranslationX(th3VarArr[0].getMeasuredWidth() - (f * th3VarArr[0].getMeasuredWidth()));
            } else {
                th3 th3Var2 = th3VarArr[0];
                th3Var2.setTranslationX(th3Var2.getMeasuredWidth() * f);
                th3VarArr[1].setTranslationX((f * th3VarArr[0].getMeasuredWidth()) - th3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                th3 th3Var3 = th3VarArr[0];
                th3VarArr[0] = th3VarArr[1];
                th3VarArr[1] = th3Var3;
                th3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b(int i, boolean z) {
        boolean z2;
        uh3 uh3Var = (uh3) this.a;
        th3[] th3VarArr = uh3Var.f;
        if (th3VarArr[0].f == i) {
            return;
        }
        if (i == uh3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        uh3Var.x = z2;
        th3 th3Var = th3VarArr[1];
        th3Var.f = i;
        th3Var.setVisibility(0);
        uh3Var.y0(true);
        uh3Var.r = z;
    }

    @Override
    public final Cursor b0(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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

    public final void c(StringBuilder sb, Iterator it) {
        xt2 xt2Var = (xt2) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xt2.e(entry.getKey()));
            sb.append("=");
            sb.append(xt2.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) xt2Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xt2.e(entry2.getKey()));
                sb.append("=");
                sb.append(xt2.e(entry2.getValue()));
            }
        }
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                b3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    public final void d(int r23, int r24, defpackage.ec3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b93.d(int, int, ec3):void");
    }

    @Override
    public final boolean d1() {
        return true;
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        hj4 hj4Var = (hj4) this.a;
        if (view instanceof qia) {
            hj4Var.f(((qia) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof tia) {
            hj4Var.f(((tia) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mia) {
            hj4Var.f(((mia) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof dx2) {
            hj4Var.f(((dx2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof hh3) {
                if (!hj4Var.s0.R()) {
                    hh3 hh3Var = (hh3) view;
                    if (hh3Var.X(f)) {
                        hj4Var.m0.C(hh3Var);
                        return true;
                    }
                }
                hj4Var.f(((hh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void g() {
        ((hj4) this.a).m0.finish();
    }

    @Override
    public final void g0(int i, int i2) {
        ((vb9) this.a).p(i, i2);
    }

    @Override
    public final CharSequence getContentDescription() {
        qn4 qn4Var = (qn4) this.a;
        float f = qn4Var.b;
        return String.valueOf(Math.round((qn4Var.a.getProgress() * (qn4Var.c - f)) + f));
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final void h(float f) {
        ((hj4) this.a).m0.v(f);
    }

    @Override
    public final int h0() {
        return 0;
    }

    public final SparseIntArray i(long j) {
        return (SparseIntArray) ((bm6) this.a).f(j);
    }

    public final i3b j() {
        Object objectVolatile = jy.a.getObjectVolatile((k3b) this.a, k3b.e);
        if (objectVolatile == opg.a) {
            objectVolatile = null;
        }
        return (i3b) objectVolatile;
    }

    @Override
    public final long j0() {
        return ((oh8) this.a).getCaptionsTrimStart();
    }

    public final StringBuilder k() {
        x1 x1Var = (x1) this.a;
        if (x1Var instanceof e48) {
            StringBuilder sb = ((e48) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public final void l(int i, long j) {
        cq6 cq6Var = (cq6) this.a;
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
                                                                        cq6Var.h(i);
                                                                        cq6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    cq6Var.h(i);
                                                                    cq6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                cq6Var.h(i);
                                                                cq6Var.B.f = 3;
                                                                return;
                                                            }
                                                            cq6Var.h(i);
                                                            cq6Var.B.f = 1;
                                                            return;
                                                        }
                                                        cq6Var.h(i);
                                                        cq6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        yp6 k = cq6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        cq6Var.X = cq6Var.p(j);
                                                        return;
                                                    case 159:
                                                        cq6Var.h(i);
                                                        cq6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        cq6Var.h(i);
                                                        cq6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!cq6Var.C) {
                                                            cq6Var.g(i);
                                                            cq6Var.H = cq6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        cq6Var.h(i);
                                                        cq6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        cq6Var.h(i);
                                                        cq6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        cq6Var.T = cq6Var.p(j);
                                                        return;
                                                    case 238:
                                                        cq6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!cq6Var.C) {
                                                            cq6Var.g(i);
                                                            cq6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        cq6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        cq6Var.h(i);
                                                        cq6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw k48.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw k48.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw k48.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw k48.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw k48.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        cq6Var.E = j + cq6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        cq6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        cq6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                cq6Var.B.z = 1;
                                                                return;
                                                            }
                                                            cq6Var.B.z = 2;
                                                            return;
                                                        }
                                                        cq6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        cq6Var.h(i);
                                                        cq6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        cq6Var.h(i);
                                                        cq6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        cq6Var.h(i);
                                                        cq6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        cq6Var.h(i);
                                                        bq6 bq6Var = cq6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        bq6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        cq6Var.h(i);
                                                        cq6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        cq6Var.h(i);
                                                        cq6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        cq6Var.h(i);
                                                        cq6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        cq6Var.h(i);
                                                        cq6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        cq6Var.h(i);
                                                        cq6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        cq6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        cq6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        cq6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                cq6Var.B.u = 2;
                                                                return;
                                                            }
                                                            cq6Var.B.u = 1;
                                                            return;
                                                        }
                                                        cq6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        cq6Var.h(i);
                                                        cq6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        cq6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                cq6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        cq6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                cq6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                cq6Var.h(i);
                                                                int j2 = jm2.j((int) j);
                                                                if (j2 != -1) {
                                                                    cq6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                cq6Var.h(i);
                                                                int i6 = jm2.i((int) j);
                                                                if (i6 != -1) {
                                                                    cq6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                cq6Var.h(i);
                                                                cq6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                cq6Var.h(i);
                                                                cq6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            cq6Var.h(i);
                                            cq6Var.B.e = j;
                                            return;
                                        }
                                        cq6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw k48.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw k48.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!cq6Var.C) {
                                cq6Var.g(i);
                                if (cq6Var.J == -1) {
                                    cq6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!cq6Var.C) {
                            cq6Var.g(i);
                            if (cq6Var.K == -1) {
                                cq6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    cq6Var.k(i).c = j;
                    return;
                }
                cq6Var.k(i).b = j;
                return;
            }
            cq6Var.k(i).e = j;
            return;
        }
        cq6Var.h(i);
        bq6 bq6Var2 = cq6Var.B;
        if (j == 1) {
            z = true;
        }
        bq6Var2.b0 = z;
    }

    @Override
    public final void l0(md1 md1Var) {
        ((oh8) this.a).U(md1Var);
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        hr5 hr5Var = (hr5) this.a;
        e eVar = hr5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (s12Var = hr5Var.c) != null) {
            if (i != 8 && i != 7) {
                s12Var.X(i);
                if (i == 0) {
                    hr5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = hr5Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof ds6) {
                    ds6 ds6Var = (ds6) obj;
                    String str2 = ds6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ds6Var.I;
                    }
                    obj2.e = ds6Var.c;
                    obj2.f = ds6Var.g;
                    obj2.k = ds6Var.s;
                    obj2.p = ds6Var.d();
                    obj2.o = ds6Var.b;
                    obj2.z = ds6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = ds6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ds6Var.n;
                    obj2.j = ds6Var.r;
                    obj2.h = ds6Var.x;
                    dbd dbdVar = ds6Var.S;
                    obj2.v = dbdVar;
                    z5 = dbdVar instanceof fbd;
                } else if (obj instanceof hs6) {
                    hs6 hs6Var = (hs6) obj;
                    String str3 = hs6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = hs6Var;
                    }
                    obj2.e = hs6Var.c;
                    obj2.f = hs6Var.g;
                    obj2.k = hs6Var.s;
                    CharSequence charSequence2 = hs6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = hs6Var.n;
                    obj2.j = hs6Var.r;
                    obj2.h = hs6Var.x;
                    pmb pmbVar = hs6Var.N;
                    if (pmbVar != null && hs6Var.H) {
                        obj2.m = pmbVar;
                        obj2.n = hs6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            hr5Var.e(arrayList, z5);
            if (i != 8) {
                hr5Var.c.V(true);
            }
        }
    }

    @Override
    public final void m(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, true, f);
        pm.i3(jn6Var.L, 450L);
        View view2 = jn6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        jn6Var.S = null;
        jn6Var.invalidate();
        jn6Var.U.a(false, true);
    }

    @Override
    public final void n(boolean z, float f) {
        qn4 qn4Var = (qn4) this.a;
        float f2 = qn4Var.b;
        float A = of4.A(qn4Var.c, f2, f, f2);
        qn4Var.d = A;
        if (z) {
            gp gpVar = qn4Var.e;
            gpVar.getClass();
            gpVar.c(null, A);
        }
        qn4Var.invalidate();
    }

    @Override
    public final void n0() {
        ((hr5) this.a).q();
    }

    @Override
    public final void o(boolean z) {
        oh8 oh8Var = (oh8) this.a;
        PhotoViewer photoViewer = oh8Var.Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            if (z) {
                if (bofVar.c0()) {
                    oh8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                }
            } else if (oh8Var.X1) {
                oh8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.T0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, true, f);
        pm.i3(jn6Var.L, 450L);
        jn6Var.S = null;
        jn6Var.invalidate();
        jn6Var.U.a(false, true);
    }

    public final void r(il6 il6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        sl6 sl6Var = (sl6) this.a;
        boolean z5 = true;
        sl6Var.R = true;
        tl6 tl6Var = sl6Var.n0;
        tl6Var.N = false;
        tl6Var.R1(0, false);
        if (pm.P1()) {
            if (tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (tl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            ql6 ql6Var = sl6Var.a;
            if (ql6Var != null && "888".equals(ql6Var.getText().toString())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (tl6Var.w) {
                tl6Var.r.clear();
                if (!z) {
                    tl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    tl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    tl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    tl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!tl6Var.r.isEmpty()) {
                    SharedPreferences g1 = gg7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            tl6Var.getParentActivity().requestPermissions((String[]) tl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    bf bfVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        bfVar.X = rf6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        bfVar.X = rf6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        bfVar.X = rf6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = ave.F5;
                    alertDialog$Builder.l(i2, 46, ave.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    tl6Var.h = tl6Var.showDialog(bfVar);
                    sl6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        rl6 rl6Var = new rl6((byte) 0, this, il6Var);
        int i4 = il6.J;
        il6Var.h.b.a(z5, z5);
        pm.i3(rl6Var, 400L);
    }

    @Override
    public final FrameLayout s() {
        return ((oh8) this.a).Y1.i0;
    }

    @Override
    public final void s0(long j) {
        e84 e84Var;
        PhotoViewer photoViewer = ((oh8) this.a).Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar != null && (e84Var = bofVar.d) != null && e84Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    public final void t(oz6 oz6Var, ty6 ty6Var, ArrayList arrayList) {
        t45 t45Var = (t45) this.a;
        if (oz6Var == t45Var.y && ty6Var != null) {
            wz6 wz6Var = t45Var.x.a;
            String d = ty6Var.d();
            xz6 xz6Var = new xz6(wz6Var, d, t45Var.b(wz6Var, d), false);
            xz6Var.i(ty6Var);
            if (t45Var.d != xz6Var) {
                t45Var.h(t45Var, xz6Var, t45Var.y, 3, t45Var.x, arrayList);
                t45Var.x = null;
                t45Var.y = null;
            }
        } else if (oz6Var == t45Var.e) {
            if (ty6Var != null) {
                t45Var.n(t45Var.d, ty6Var);
            }
            t45Var.d.n(arrayList);
        }
    }

    @Override
    public final wue u() {
        return ((oh8) this.a).v1;
    }

    @Override
    public final void v(Object obj) {
        t9 t9Var = (t9) obj;
        os4 os4Var = (os4) this.a;
        ks4 ks4Var = (ks4) os4Var.F.pollFirst();
        if (ks4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ks4Var.a;
        int i = ks4Var.b;
        mr4 s = os4Var.c.s(str);
        if (s == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        s.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void v0(p54 p54Var) {
        ((oh8) this.a).m0(p54Var);
    }

    @Override
    public final md1 w() {
        return ((oh8) this.a).W();
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void x0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        jk4 jk4Var = (jk4) this.a;
        Handler handler = jk4Var.E0;
        bt3 bt3Var = jk4Var.F0;
        handler.removeCallbacks(bt3Var);
        TextView textView = jk4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(bt3Var, 2000L);
    }

    @Override
    public final void z(int i, int i2) {
        ((vb9) this.a).j(i, i2);
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void y() {
    }

    public b93(Object obj) {
        this.a = obj;
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    public b93(Context context, wx4 wx4Var) {
        this.a = new vx4(context, wx4Var);
    }

    @Override
    public final void J(float f, float f2) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
