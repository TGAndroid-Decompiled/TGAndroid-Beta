package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class rq7 extends e implements gn6, ss7, nag {
    public static final tc4 K0 = new tc4(null, 0, null);
    public a79 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public wj5 F0;
    public final HashMap G0;
    public xk3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public en0 J0;
    public int K;
    public yi8 L;
    public k61 M;
    public Boolean N;
    public hq7 O;
    public woa P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public rp7 V;
    public voa W;
    public boolean X;
    public final oq7 Y;
    public final HashMap Z;
    public g45 a;
    public final HashMap a0;
    public final nq7[] b;
    public final jq7[] b0;
    public final ArrayList c;
    public final mo6[] c0;
    public final HashSet d;
    public final rp7 d0;
    public final HashSet e;
    public final cd4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public boolean t0;
    public final xr7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public tr1 x;
    public final HashSet x0;
    public fq7 y;
    public final joa[] y0;
    public a79 z0;

    public rq7() {
        super(null);
        float f;
        this.b = new nq7[]{new nq7(), new nq7(), new nq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = oia.S0;
        this.U = "";
        boolean z = gg7.g1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new oq7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new jq7[3];
        this.c0 = new mo6[3];
        this.d0 = new rp7(this, (byte) 12);
        this.e0 = new cd4(new lq3((byte) 27), new wb3(sc4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new xr7(this.currentAccount, new sp7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new joa[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, z77 z77Var) {
        return i + "_" + z77.E0(z77Var.k) + "_" + z77Var.j1();
    }

    public static String M1(fac facVar) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(z77.E0(facVar));
        sb.append(":");
        if (facVar.grouped_id != 0) {
            valueOf = "g" + facVar.grouped_id;
        } else {
            valueOf = Integer.valueOf(facVar.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(nq7 nq7Var, int i) {
        ArrayList arrayList = nq7Var.a;
        HashSet hashSet = nq7Var.b;
        z77 z77Var = (z77) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) nq7Var.c.remove(z77Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                z77 z77Var2 = (z77) obj;
                if (z77Var2 != null && z77Var2.k != null) {
                    hashSet.remove(z77.E0(z77Var2.k) + ":" + z77Var2.k.id);
                }
            }
        } else {
            hashSet.remove(z77.E0(z77Var.k) + ":" + z77Var.k.id);
        }
        String M1 = M1(z77Var.k);
        nq7Var.d.remove(M1);
        nq7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof wxb) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof z77) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xb4) {
            xb4 xb4Var = (xb4) view;
            if (f < 0.0f) {
                f = xb4Var.getProgress();
            }
            height = pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), xb4Var.k0, xb4Var.l0);
        } else if (view instanceof gb4) {
            gb4 gb4Var = (gb4) view;
            if (f < 0.0f) {
                f = gb4Var.getProgress();
            }
            int i = gb4Var.V.p;
            int i2 = gb4Var.W.p;
            return (1.0f - gb4Var.j0) * pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(zxb zxbVar, zxb zxbVar2) {
        int i;
        int i2;
        if (zxbVar2 != null && (i = zxbVar.date) <= (i2 = zxbVar2.date)) {
            if (i != i2 || zxbVar.id <= zxbVar2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static wue f0(rq7 rq7Var) {
        return rq7Var.resourceProvider;
    }

    public static void f2(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof z77) && (i2 = i2 + 1) > 300) {
                N1(nq7Var, i);
                i--;
            }
            i++;
        }
    }

    public static wue i0(rq7 rq7Var) {
        return rq7Var.resourceProvider;
    }

    public static void o0(kc4 kc4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = kc4Var.i;
        String l = xr7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = xr7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList q = ecf.q(l2);
        int size = q.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = q.get(i3);
            i3++;
            String i4 = xr7.i(((xbf) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            lowerCase = "en";
        } else {
            lowerCase = language.toLowerCase();
        }
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String I0 = paf.I0(str3);
            if (I0 == null) {
                I0 = str3;
            }
            arrayList.add(new ic4(I0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                kc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747797, null).concat(" ￼"));
        fn2 fn2Var = new fn2(2131232464, 2);
        fn2Var.c(pm.M(12.0f));
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ic4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        float f;
        pt6 pt6Var;
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        ViewPropertyAnimator animate = viewGroup.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t43.h);
        if (z) {
            pt6Var = null;
        } else {
            pt6Var = new pt6(viewGroup, (byte) 23);
        }
        interpolator.withEndAction(pt6Var).start();
    }

    public static void v0(nq7 nq7Var, List list, tc4 tc4Var) {
        HashMap hashMap = nq7Var.d;
        if (tc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fac facVar = (fac) it.next();
                if (facVar != null && facVar.peer_id != null && !hashMap.containsKey(M1(facVar))) {
                    hashMap.put(M1(facVar), tc4Var);
                }
            }
        }
    }

    public final void A0(int i, z77 z77Var) {
        String j;
        String str;
        boolean z;
        int i2;
        fac facVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xr7 xr7Var = this.u0;
        if (i == 0 && z77Var != null && xr7Var.k(z77Var.k) == 2 && (j = xr7Var.j(z77Var.k)) != null && !"?".equals(j)) {
            ecf ecfVar = getMessagesController().o4;
            String l = xr7.l(this.currentAccount);
            ecfVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (z77Var == null) {
                str = null;
            } else {
                str = z77.E0(z77Var.k) + "_" + z77Var.j1();
            }
            dd8.r(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (z77Var != null && z77Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (z77Var != null) {
                str2 = z77Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (z77Var == null) {
                i2 = 0;
            } else {
                i2 = z77Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (z77Var != null && z77Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (facVar = z77Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(facVar.translatedToLanguage)) {
                long E0 = z77.E0(z77Var.k);
                ?? obj = new Object();
                obj.a = facVar.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = facVar.translatedText;
                synchronized (ecfVar.w) {
                    ecfVar.w.put(E0 + "_" + facVar.id, obj);
                }
                Log.d("NEWSTR", "premium=" + ecfVar.getUserConfig().p() + " chatTr=" + ecfVar.v() + " avail=" + ecfVar.z(E0) + " hasSetting=" + ecfVar.a.indexOfKey(E0) + " hidden=" + ecfVar.D(E0) + " restricted=" + ecfVar.A(j) + " chatTo=" + ecfVar.o(E0));
                gg7 messagesController = ecfVar.getMessagesController();
                if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && ecfVar.v() && !ecfVar.D(E0) && !ecfVar.A(j)) {
                    boolean F = ecfVar.F(E0);
                    ecfVar.x.add(Long.valueOf(E0));
                    if (ecfVar.a.indexOfKey(E0) >= 0) {
                        if (!F && ecfVar.F(E0)) {
                            ws7.f(ecfVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    synchronized (ecfVar) {
                        ecfVar.b.add(Long.valueOf(E0));
                        ecfVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(ecfVar.o(E0))) {
                            ecfVar.d.put(Long.valueOf(E0), l);
                        }
                        ecfVar.a.put(E0, Boolean.TRUE);
                    }
                    ecfVar.P();
                    ArrayList arrayList = (ArrayList) ecfVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            z77 z77Var2 = (z77) obj2;
                            if (z77Var2 != null && ecfVar.b(z77Var2.k) && z77Var2.w6(false)) {
                                ws7.f(ecfVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    ws7.f(ecfVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void A1(int i) {
        if (!this.h) {
            if (i != 0) {
                if (i == 1) {
                    nq7[] nq7VarArr = this.b;
                    nq7 nq7Var = nq7VarArr[1];
                    if (!nq7Var.E) {
                        nq7Var.G = true;
                        return;
                    }
                    nq7Var.G = false;
                    if (X0(nq7Var) && !nq7Var.t && !nq7Var.F) {
                        nq7 nq7Var2 = nq7VarArr[1];
                        nq7Var2.F = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = 30;
                        tLMethod.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new pa7(this, nq7Var2, (byte) 3)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0() {
        nq7[] nq7VarArr;
        int i = this.w;
        int i2 = oia.S0;
        if (i != i2) {
            this.w = i2;
            for (nq7 nq7Var : this.b) {
                mq7 mq7Var = nq7Var.h;
                if (mq7Var != null) {
                    mq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < nq7Var.h.getChildCount(); i3++) {
                        View childAt = nq7Var.h.getChildAt(i3);
                        if (childAt instanceof xb4) {
                            xb4 xb4Var = (xb4) childAt;
                            if (xb4Var.J0 != oia.S0) {
                                z77 z77Var = xb4Var.U;
                                if (z77Var != null) {
                                    xb4Var.x(z77Var, xb4Var.V);
                                } else {
                                    xb4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        nq7 nq7Var = this.b[0];
        while (true) {
            mq7 mq7Var = nq7Var.h;
            if (mq7Var != null && i < mq7Var.getChildCount()) {
                View childAt = nq7Var.h.getChildAt(i);
                if (childAt instanceof xb4) {
                    xb4 xb4Var = (xb4) childAt;
                    if (xb4Var.getMessage() != null) {
                        nq7Var.g.add(M1(xb4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0(int i) {
        nq7 nq7Var = this.b[i];
        nq7Var.a.clear();
        nq7Var.b.clear();
        nq7Var.c.clear();
        nq7Var.d.clear();
        nq7Var.e.clear();
        nq7Var.g.clear();
        nq7Var.q = null;
        nq7Var.s = Utilities.b.nextInt(3);
        nq7Var.I = null;
        nq7Var.v = false;
        nq7Var.L.clear();
        joa n0 = n0(i);
        if (n0 != null) {
            ((ArrayList) n0.i).clear();
        }
    }

    public final void C1() {
        if (!this.h) {
            D1();
            oq7 oq7Var = this.Y;
            if (!oq7Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    oq7 oq7Var2 = (oq7) it.next();
                    if (oq7Var2.b()) {
                        z = true;
                    } else if (oq7Var2.b == oq7Var.b) {
                        it.remove();
                    }
                }
                for (oq7 oq7Var3 : this.a0.values()) {
                    z |= oq7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    nq7[] nq7VarArr = this.b;
                    for (nq7 nq7Var : nq7VarArr) {
                        mq7 mq7Var = nq7Var.h;
                        if (qp8.B(mq7Var)) {
                            int i = mq7.G3;
                            mq7Var.U1();
                        }
                    }
                    for (int i2 = 0; i2 < nq7VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0() {
        xk3 xk3Var = this.H;
        if (xk3Var != null && this.Q) {
            xk3Var.post(new pt6(xk3Var, (byte) 25));
            this.H.r.getText().clear();
            pm.x1(this.H.r);
            this.H.r.clearFocus();
            this.H.setCloseButtonVisible(false);
            Y1(false);
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            nq7[] nq7VarArr = this.b;
            if (i < nq7VarArr.length) {
                mq7 mq7Var = nq7VarArr[i].h;
                if (mq7Var != null) {
                    for (int i2 = 0; i2 < mq7Var.getChildCount(); i2++) {
                        View childAt = mq7Var.getChildAt(i2);
                        if (childAt instanceof xb4) {
                            ((xb4) childAt).B();
                        } else if (childAt instanceof gb4) {
                            ((gb4) childAt).p();
                        }
                    }
                    t0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void E0(String str) {
        if (pm.g(str)) {
            j41.b0(this).i(rf6.M0(2131743607, null)).j();
        }
    }

    public final void E1(int i) {
        boolean z;
        if (i != 0 && i != 1) {
            return;
        }
        nq7 nq7Var = this.b[i];
        if (nq7Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            nq7Var.A = z;
            nq7Var.C = true;
            nq7Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        nq7Var.f.clear();
        j2(i, true);
        S1(i);
    }

    @Override
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    public final FrameLayout F0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(pm.M(24.0f), pm.M(24.0f), pm.M(24.0f), pm.M(24.0f));
        frameLayout.addView(linearLayout, g2i.e(-1, -2, 17));
        wf0 wf0Var = new wf0(context);
        linearLayout.addView(wf0Var, g2i.r(130, 130, 1));
        cw6.e0(this.currentAccount).g2(wf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747845;
        } else if (i == 2) {
            i2 = 2131747846;
        } else {
            i2 = 2131747847;
        }
        textView.setText(rf6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747848;
        } else if (i == 2) {
            i3 = 2131747849;
        } else {
            i3 = 2131747850;
        }
        l.setText(rf6.M0(i3, null));
        l.setTextSize(14.0f);
        bwe.X(l, ave.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void F1(sq7 sq7Var) {
        joa joaVar;
        if (!TextUtils.isEmpty(sq7Var.f) && getParentActivity() != null) {
            joa[] joaVarArr = this.y0;
            int length = joaVarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    joaVar = joaVarArr[i];
                    if (joaVar != null && (((ArrayList) joaVar.i).contains(sq7Var) || joaVar.c.contains(sq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    joaVar = null;
                    break;
                }
            }
            if (joaVar != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = sq7Var.b.random_id;
                tLMethod.media = false;
                ConnectionsManager.getInstance(joaVar.a).sendRequest(tLMethod, null);
            }
            j4h.t(getParentActivity(), Uri.parse(sq7Var.f), true, false, false, null, null, false, getMessagesController().r4.S2.f, false, false);
        }
    }

    public final void G1() {
        nq7 nq7Var = this.b[0];
        if (nq7Var.E && !nq7Var.y && X0(nq7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    nq7Var.H = true;
                    j2(0, true);
                    return;
                }
                C0(0);
                nq7Var.u = false;
                nq7Var.w = false;
                nq7Var.H = false;
                nq7Var.A = true;
                nq7Var.B = nq7Var.t;
                this.b0[0] = null;
                mq7 mq7Var = nq7Var.h;
                if (mq7Var != null) {
                    mq7Var.I0();
                    nq7Var.h.j3.O(false);
                    nq7Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                y0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final ah2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131745329, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(rf6.M0(2131745336, null));
        textView2.setTextSize(14.0f);
        bwe.X(textView2, ave.s6, getResourceProvider());
        textView2.setGravity(17);
        ah2 ah2Var = new ah2(context, textView, textView2, imageView);
        ah2Var.setOrientation(1);
        ah2Var.setGravity(17);
        ah2Var.setPadding(pm.M(24.0f), pm.M(12.0f), pm.M(24.0f), pm.M(12.0f));
        ah2Var.addView((View) imageView, g2i.t(130, 130, 1, 0, 0, 0, 16));
        ah2Var.addView(textView, g2i.o(-1, -2));
        ah2Var.addView(textView2, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ah2Var;
    }

    public final void H1(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.H1(int):void");
    }

    public final mq7 I0(Context context, int i) {
        nq7 nq7Var = this.b[i];
        mq7 mq7Var = new mq7(this, context, i, new e(this, i, nq7Var, context, (byte) 7), new ug(this, i, nq7Var, (byte) 10), new qi(this, i, (byte) 17));
        mq7Var.setClipToPadding(false);
        mq7Var.setPadding(0, R0(), 0, S0(i));
        mq7Var.l(new iq7(this, i, mq7Var, nq7Var));
        this.glassEngine.b(mq7Var);
        return mq7Var;
    }

    public final void J0(Context context, int i) {
        nq7 nq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        pq7 pq7Var = new pq7(context);
        en0 en0Var = this.J0;
        if (en0Var == null) {
            g45 g45Var = new g45();
            this.a = g45Var;
            g45Var.a(getThemedColor(ave.X5));
            en0 en0Var2 = new en0(g45Var, g45Var, g45Var);
            this.J0 = en0Var2;
            en0Var = en0Var2;
        }
        cn0 c = en0Var.c(pq7Var, new vm0(ave.X5, this.resourceProvider), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        pq7Var.setBackground(c);
        pq7Var.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
        u8i.b(pq7Var, 0.02f, 1.2f);
        int i2 = ave.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = pm.M(19.0f);
        int themedColor2 = getThemedColor(ave.xi);
        int q1 = ave.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(ave.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, g2i.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(rf6.M0(2131747832, null));
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 5, 0, 0, 0));
        pq7Var.addView(linearLayout, g2i.e(-2, -1, 17));
        pq7Var.setOnClickListener(new v0(this, i, (byte) 14));
        pq7Var.setVisibility(4);
        pq7Var.setAlpha(0.0f);
        frameLayout.addView(pq7Var, g2i.e(-2, -1, 17));
        nq7Var.k = frameLayout;
        nq7Var.l = pq7Var;
        nq7Var.m = linearLayout;
        nq7Var.n = imageView;
        nq7Var.o = textView;
        nq7Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.J1(int):void");
    }

    @Override
    public final void K() {
        B0();
        tr1 tr1Var = this.x;
        if (tr1Var != null) {
            A1(tr1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        int i;
        HashSet g = ir7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ir7.o(this.currentAccount, g);
            ir7.k(this.currentAccount, null);
        }
        u0();
        boolean[] zArr = new boolean[1];
        String H0 = paf.H0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        j41.b0(this).K(2131624122, paf.z0(pm.X2(rf6.a0(null, null, i, H0))), rf6.M0(2131745018, null), new rp7(this, (byte) 13)).j();
    }

    public final void K1(wu1 wu1Var, int i, z77 z77Var) {
        vc4 M0 = M0(i, z77Var, "open_post", null);
        tc4 tc4Var = M0.f;
        if (tc4Var != null) {
            wu1Var.Rb = new yz0(tc4Var, new int[]{M0.d}, z77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        wu1Var.Sb = M0;
    }

    public final String L0(int i, z77 z77Var) {
        String j;
        if (i == 0 && z77Var != null && xr7.f(this.currentAccount)) {
            fac facVar = z77Var.k;
            xr7 xr7Var = this.u0;
            if (xr7Var.k(facVar) != 0 && (j = xr7Var.j(z77Var.k)) != null && !"?".equals(j) && paf.H0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new kx5(this, runnable, (byte) 14));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final vc4 M0(int i, z77 z77Var, String str, String str2) {
        long j;
        int j1;
        String str3;
        iqb O0 = getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k)));
        long E0 = z77.E0(z77Var.k);
        if (O0 != null && !O0.min) {
            j = O0.access_hash;
        } else {
            j = 0;
        }
        nq7[] nq7VarArr = this.b;
        Integer num = (Integer) nq7VarArr[i].e.get(M1(z77Var.k));
        if (num != null) {
            j1 = num.intValue();
        } else {
            j1 = z77Var.j1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new vc4(E0, j, j1, str, str2, str3, (tc4) nq7VarArr[i].d.get(M1(z77Var.k)), sc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pm.M(220.0f));
        linearLayout.setMinimumHeight(pm.M(64.0f));
        int themedColor = getThemedColor(ave.z8);
        int themedColor2 = getThemedColor(ave.y8);
        int themedColor3 = getThemedColor(ave.C5);
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            if (z) {
                i2 = 2131232337;
            } else {
                i2 = 2131232336;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, g2i.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747837;
            } else {
                i3 = 2131747830;
            }
            textView.setText(rf6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, g2i.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pm.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new qw2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, g2i.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (gg7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        gg7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.D0 = z;
        nq7[] nq7VarArr = this.b;
        g2(nq7VarArr[0]);
        g2(nq7VarArr[1]);
    }

    public final void O1(vc4 vc4Var) {
        this.e0.b();
        String i = sc4.i(this.currentAccount);
        if (i != null) {
            sc4.e.postRunnable(new oc4(i, vc4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.P0():int");
    }

    public final void P1(int i) {
        joa n0 = n0(i);
        if (n0 != null && !this.h) {
            int i2 = this.classGuid;
            qp7 qp7Var = new qp7(this, i, (byte) 1);
            if (!n0.f && !n0.g && n0.c.isEmpty()) {
                n0.f = true;
                ?? tLMethod = new TLMethod();
                tLMethod.for_you = n0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod, new mc((byte) 0), new cd7(n0, qp7Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, z77 z77Var, ArrayList arrayList) {
        String sb;
        iqb O0 = getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k)));
        if (TextUtils.isEmpty(gd2.K(false, O0))) {
            sb = null;
        } else {
            String K = gd2.K(false, getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k))));
            String k = c50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = qp8.p(k, K, "/");
                p.append(z77Var.j1());
                sb = p.toString();
            } else {
                StringBuilder l = c50.l(k, "c/");
                l.append(-z77.E0(z77Var.k));
                l.append("/");
                l.append(z77Var.j1());
                sb = l.toString();
            }
        }
        bia biaVar = new bia(getParentActivity(), arrayList, null, gd2.V(O0), sb, false, this.resourceProvider);
        biaVar.m2 = new yq(this, i, z77Var, (byte) 11);
        showDialog(biaVar);
    }

    public final void Q1(int i) {
        fac facVar;
        if (i != 0 && i != 1) {
            return;
        }
        nq7 nq7Var = this.b[i];
        wi7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = nq7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof z77) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                z77 z77Var = (z77) obj;
                ArrayList arrayList3 = (ArrayList) nq7Var.c.get(z77Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        z77 z77Var2 = (z77) obj2;
                        if (z77Var2 != null && (facVar = z77Var2.k) != null) {
                            arrayList.add(facVar);
                        }
                    }
                } else {
                    fac facVar2 = z77Var.k;
                    if (facVar2 != null) {
                        arrayList.add(facVar2);
                    }
                }
            }
        }
        zxb zxbVar = nq7Var.I;
        zxb zxbVar2 = nq7Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new ua7(messagesStorage, i, new ArrayList(arrayList), zxbVar, zxbVar2, (byte) 23));
    }

    public final int R0() {
        int i;
        poa poaVar = this.simpleActionBar;
        if (poaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (poaVar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        mq7 mq7Var = this.b[0].h;
        String str = null;
        if (mq7Var != null && mq7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < mq7Var.getChildCount()) {
                View childAt = mq7Var.getChildAt(i);
                if (childAt instanceof xb4) {
                    xb4 xb4Var = (xb4) childAt;
                    if (xb4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > mq7Var.getPaddingTop()) {
                        str2 = M1(xb4Var.getMessage().k);
                        i3 = childAt.getTop() - mq7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        gg7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int i2;
        int i3 = this.K;
        if (P0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = pm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void S1(int i) {
        nq7 nq7Var;
        mq7 mq7Var;
        if (i >= 0) {
            nq7[] nq7VarArr = this.b;
            if (i < nq7VarArr.length && (mq7Var = (nq7Var = nq7VarArr[i]).h) != null) {
                if (mq7Var.i3.K0() < 2) {
                    nq7Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                vz6 vz6Var = nq7Var.i;
                if (vz6Var == null) {
                    mq7 mq7Var2 = nq7Var.h;
                    vz6Var = new vz6(mq7Var2, mq7Var2.i3);
                    nq7Var.i = vz6Var;
                    vz6Var.h = new op7(this);
                    vz6Var.i = new hy3(this, (byte) 2);
                }
                vz6Var.e(1);
                nq7Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float T0(int i) {
        float U1 = U1(i);
        int R0 = R0() - pm.M(9.0f);
        return Math.max(R0(), ((pm.M(48.0f) + R0) - pm.M(4.0f)) - U1);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            nq7[] nq7VarArr = this.b;
            nq7 nq7Var = nq7VarArr[2];
            rp7 rp7Var = this.V;
            if (rp7Var != null) {
                pm.r(rp7Var);
            }
            this.V = null;
            nq7Var.a.clear();
            nq7Var.b.clear();
            nq7Var.c.clear();
            nq7Var.d.clear();
            y0(2);
            nq7Var.e.clear();
            nq7Var.q = null;
            nq7Var.u = false;
            nq7Var.w = false;
            nq7Var.v = false;
            nq7Var.x = false;
            g2(nq7Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                mq7 mq7Var = nq7VarArr[2].h;
                q0(this.x, !z);
                q0(mq7Var, z);
                if (z) {
                    mq7Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new tp7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            rp7 rp7Var2 = new rp7(this, (byte) 1);
            this.V = rp7Var2;
            pm.i3(rp7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - pm.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        mq7 mq7Var;
        View m;
        int M = pm.M(48.0f);
        if (i < 0 || i >= 2 || (mq7Var = this.b[i].h) == null || mq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (mq7Var.i3.K0() > 0 || (m = mq7Var.i3.m(0)) == null || (mq7Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, mq7Var.getPaddingTop() - m.getY()));
    }

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, z77 z77Var, boolean z) {
        if (z) {
            O1(M0(i, z77Var, "feed.likePost", null));
            os2.v(null, 2131747836, j41.b0(this), 2131624127, 36);
            return;
        }
        zf7 zf7Var = new zf7(new WeakReference(this), new int[]{2}, (byte) 25);
        this.e0.b();
        int i2 = this.currentAccount;
        vc4 M0 = M0(i, z77Var, "feed.dislikePost", null);
        String i3 = sc4.i(i2);
        if (i3 != null) {
            sc4.e.postRunnable(new ov2(M0, zf7Var, i3, (byte) 24));
        }
        ir7.m(this.currentAccount, -z77.E0(z77Var.k), new i75(this, zf7Var, (byte) 14), true);
        nq7 nq7Var = this.b[i];
        if (nq7Var.a.remove(z77Var)) {
            nq7Var.c.remove(z77Var);
            g2(nq7Var);
        }
        os2.v(null, 2131747829, j41.b0(this), 2131624126, 36);
    }

    @Override
    public final void W() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void W1(boolean z, boolean z2) {
        nq7[] nq7VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            gg7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                nq7VarArr = this.b;
                if (i >= nq7VarArr.length) {
                    break;
                }
                jq7[] jq7VarArr = this.b0;
                if (!z2) {
                    jq7VarArr[i] = z0(i);
                } else {
                    jq7 jq7Var = jq7VarArr[i];
                    if (jq7Var != null) {
                        jq7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (oq7 oq7Var : this.Z.values()) {
                oq7Var.a(f);
            }
            this.Y.a(f);
            if (!gg7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(nq7VarArr[i2]);
                }
            }
        }
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof hn6) {
                    ((hn6) eVar).I.a(z, true);
                }
            }
        }
    }

    @Override
    public final View Y() {
        return this.fragmentView;
    }

    public final hn0 Y0(boolean z) {
        float f;
        float f2;
        hn0 hn0Var = new hn0(this.resourceProvider);
        hn0Var.e = new xi7((byte) 5);
        hn0Var.f(285212672, 117440511);
        hn0Var.e(536870912, 301989887);
        hn0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = pm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = pm.O(f2);
        hn0Var.n = O;
        hn0Var.r = O2;
        float O3 = pm.O(0.4f);
        float O4 = pm.O(0.4f);
        hn0Var.f = O3;
        hn0Var.h = O4;
        return hn0Var;
    }

    public final void Y1(boolean z) {
        float f;
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new tp7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(t43.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gb4 gb4Var) {
        int i;
        boolean z;
        final sq7 ad = gb4Var.getAd();
        if (ad != null) {
            cwc cwcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final wx5 L = wx5.L(this, gb4Var);
                wx5 M = L.M();
                c8 c8Var = null;
                M.b(2131232072, rf6.M0(2131753710, null), new po1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = j4h.x(parse, null, null, j4h.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final rq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            sq7 sq7Var = ad;
                            wx5 wx5Var = L;
                            rq7 rq7Var = this.b;
                            switch (b) {
                                case 0:
                                    wx5Var.v();
                                    rq7Var.F1(sq7Var);
                                    return;
                                default:
                                    rq7Var.s1(wx5Var, sq7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        on textView = c8Var2.getTextView();
                        textView.setMaxWidth(pm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232103, str3, new aq7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new aq7(this, ad, (byte) 1), false);
                }
                L.b(2131232103, rf6.M0(2131744666, null), new y20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, rf6.M0(2131751690, null), new aq7(this, ad, (byte) 2), false);
                L.b(2131232200, rf6.M0(2131754939, null), new rp7(this, (byte) 5), false);
                if (cwcVar.can_report) {
                    L.b(2131232083, rf6.M0(2131745759, null), new Runnable(this) {
                        public final rq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            sq7 sq7Var = ad;
                            wx5 wx5Var = L;
                            rq7 rq7Var = this.b;
                            switch (b) {
                                case 0:
                                    wx5Var.v();
                                    rq7Var.F1(sq7Var);
                                    return;
                                default:
                                    rq7Var.s1(wx5Var, sq7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i2);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (c8Var != null) {
                        if (c8Var == c8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c8Var.n(12, true, z);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = pm.M(48.0f);
                if (cwcVar.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = pm.M(16.0f) + pm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M4 = pm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = gb4Var.getWidth();
                float f = width;
                float z2 = zo6.z((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - pm.M(16.0f), gb4Var.getHeight(), (width - pm.M(16.0f)) / f, 0.3f);
                float M5 = pm.M(22.0f) / z2;
                V0();
                L.Z(new kq7(M5, z2, getThemedColor(ave.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = z2;
                L.a0 = true;
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - z2) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        wb wbVar = this.I0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.I0.setVisibility(8);
            this.I0.setBackground(null);
            X1(true);
        }
    }

    public final void a2() {
        poa poaVar;
        View backButton;
        int i;
        mq7 mq7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (poaVar = this.simpleActionBar) != null && (backButton = poaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            wj5 wj5Var = this.F0;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = new wj5(getParentActivity(), 1);
            wj5Var2.r(true);
            wj5Var2.d = 3500L;
            wj5Var2.a0 = true;
            wj5Var2.e = true;
            wj5Var2.s(12.0f);
            wj5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            wj5Var2.x(14.0f);
            wj5Var2.j1 = pm.O(16.0f);
            wj5Var2.H = pm.O(7.0f);
            wj5Var2.I = pm.O(6.0f);
            wj5Var2.k1 = pm.O(2.5f);
            wj5Var2.l1 = pm.O(4.0f);
            this.F0 = wj5Var2;
            wj5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, pm.M(8.0f), 0);
            tr1 tr1Var = this.x;
            if (tr1Var != null) {
                i = tr1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            nq7 nq7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (mq7Var = nq7Var.h) != null) {
                wj5Var2.Y0 = mq7Var;
                wj5Var2.invalidate();
            } else {
                wj5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747814, null));
            spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) rf6.M0(2131747813, null));
            wj5Var2.v(spannableStringBuilder);
            wj5Var2.u0 = new zf7(this, wj5Var2, (byte) 23);
            ((FrameLayout) this.fragmentView).addView(wj5Var2, g2i.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            wj5Var2.q(0.0f, scaleX - wj5Var2.getPaddingLeft());
            wj5Var2.setTranslationY((height - pm.O(1.67f)) + pm.M(4.0f));
            wj5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            nq7 nq7Var = this.b[i];
            if ((i == 2 || nq7Var.E) && nq7Var.a.isEmpty()) {
                if (i == 2 || !nq7Var.y) {
                    if (nq7Var.t || !nq7Var.u) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (!gg7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && ir7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (gg7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || ir7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    @Override
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            nq7[] nq7VarArr = this.b;
            int length = nq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    mq7 mq7Var = nq7VarArr[i].h;
                    if (qp8.B(mq7Var) && mq7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        tr1 tr1Var = this.x;
                        if (tr1Var != null && !tr1Var.q()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + iArr[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (oq7 oq7Var : this.Z.values()) {
                if (oq7Var.b()) {
                    return true;
                }
            }
            for (oq7 oq7Var2 : this.a0.values()) {
                if (oq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof z77) {
                long E0 = z77.E0(((z77) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && ir7.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 12));
        voa E = this.simpleActionBar.E();
        this.W = E;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = E.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(rf6.M0(2131747824, null));
        FrameLayout ju5Var = new ju5((byte) 8, context, this);
        op7 op7Var = new op7(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, op7Var);
        int i2 = ave.X5;
        bwe.h(i2, getResourceProvider(), ju5Var);
        this.fragmentView = ju5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        tr1 tr1Var = new tr1((byte) 5, context, this);
        this.x = tr1Var;
        tr1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new to0((byte) 4, context, this));
        ju5Var.addView(this.x, g2i.e(-1, -1, 119));
        nq7[] nq7VarArr = this.b;
        nq7VarArr[2].h = I0(context, 2);
        nq7VarArr[2].h.setAlpha(0.0f);
        nq7VarArr[2].h.setVisibility(8);
        ju5Var.addView(nq7VarArr[2].h, g2i.c(-1.0f, -1));
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        tr1 tr1Var2 = this.x;
        poa poaVar = this.simpleActionBar;
        wue wueVar = this.resourceProvider;
        baseSimpleGlass.n = ju5Var;
        baseSimpleGlass.o = tr1Var2;
        baseSimpleGlass.a.c(tr1Var2);
        baseSimpleGlass.l(ju5Var, poaVar, wueVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new wh0(this, ju5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        hq7 hq7Var = new hq7(this, context);
        this.O = hq7Var;
        hq7Var.setImportantForAccessibility(2);
        ju5Var.addView(this.O, ju5Var.indexOfChild(this.simpleActionBar), g2i.e(-1, 0, 48));
        xk3 xk3Var = new xk3(context, this.resourceProvider, (byte) 1);
        xk3Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        xk3Var.setPivotX(0.0f);
        xk3Var.setPivotY(0.0f);
        String M0 = rf6.M0(2131745365, null);
        n7 n7Var = xk3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(rf6.M0(2131745365, null));
        cn0 c = getBaseSimpleGlass().c.c(xk3Var, null, false);
        c.q(Y0(false));
        xk3Var.setupBlurredBackground(c);
        xk3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new au0(this, (byte) 15));
        xk3Var.setCloseButtonOnClickListener(new rp7(this, (byte) 0));
        xk3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new ez4(this, (byte) 14));
        this.H = xk3Var;
        ju5Var.addView(xk3Var, ju5Var.indexOfChild(this.O), g2i.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? qi4Var = new qi4(context, this.resourceProvider);
        cn0 c2 = getBaseSimpleGlass().c.c(qi4Var, null, false);
        c2.q(Y0(true));
        c2.s(pm.M(18.0f));
        c2.r(pm.M(6.666f));
        qi4Var.setBlurredBackground(c2);
        qi4Var.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
        qi4Var.setDelegate(new fx6(this, (byte) 4));
        qi4Var.a(0, 0, rf6.M0(2131747839, null));
        qi4Var.a(1, 1, rf6.M0(2131754355, null));
        qi4Var.J.setItemAnimator(null);
        qi4Var.M.f();
        qi4Var.j(1.0f, 0);
        this.y = qi4Var;
        this.simpleActionBar.addView((View) qi4Var, g2i.e(-2, -2, 1));
        en0 en0Var = this.J0;
        if (en0Var == null) {
            g45 g45Var = new g45();
            this.a = g45Var;
            g45Var.a(getThemedColor(i2));
            en0 en0Var2 = new en0(g45Var, g45Var, g45Var);
            this.J0 = en0Var2;
            en0Var = en0Var2;
        }
        yi8 yi8Var = new yi8(context);
        this.L = yi8Var;
        cn0 c3 = en0Var.c(yi8Var, new vm0(i2, this.resourceProvider), false);
        c3.r(pm.M(8.0f));
        c3.s(pm.M(22.0f));
        this.L.setBackground(c3);
        u8i.b(this.L, 0.02f, 1.2f);
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.M = k61Var;
        k61Var.setUseWrapContent(true);
        this.M.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(rf6.M0(2131747825, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, g2i.e(-2, -1, 17));
        this.L.setOnClickListener(new pp7(this, (byte) 0));
        ju5Var.addView(this.L, g2i.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new pz(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.k0;
        if (currentPosition != i3) {
            this.l0 = true;
            this.x.setPosition(i3);
            this.l0 = false;
        }
        return ju5Var;
    }

    public final void d2(int i) {
        mq7 mq7Var;
        if (!this.h && !this.Q && i == 1) {
            tr1 tr1Var = this.x;
            if (tr1Var == null || tr1Var.getCurrentPosition() == i) {
                nq7 nq7Var = this.b[i];
                HashSet hashSet = nq7Var.f;
                if (!hashSet.isEmpty() && (mq7Var = nq7Var.h) != null && mq7Var.getChildCount() != 0) {
                    mq7 mq7Var2 = nq7Var.h;
                    int round = Math.round(T0(i));
                    int height = mq7Var2.getHeight() - mq7Var2.getPaddingBottom();
                    View m = mq7Var2.i3.m(0);
                    if (m == null || m.getTop() < round - pm.M(1.0f)) {
                        int i2 = -1;
                        if (mq7Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < mq7Var2.getChildCount(); i3++) {
                                View childAt = mq7Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - pm.M(1.0f) && childAt.getBottom() <= pm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    aff G = mq7Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof z77) {
                                            String M1 = M1(((z77) obj).k);
                                            if (hashSet.contains(M1)) {
                                                hashSet2.add(M1);
                                            }
                                        }
                                    }
                                }
                                hashSet.retainAll(hashSet2);
                                return;
                            }
                            return;
                        }
                    }
                    hashSet.clear();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e1(int i, z77 z77Var) {
        float f;
        oq7 oq7Var = (oq7) this.Z.get(I1(i, z77Var));
        if (oq7Var != null) {
            f = oq7Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        nq7 nq7Var;
        mq7 mq7Var;
        xr7 xr7Var;
        if (i == 0 && xr7.f(this.currentAccount) && (mq7Var = (nq7Var = this.b[i]).h) != null && mq7Var.j3 != null) {
            int K02 = mq7Var.i3.K0();
            int M0 = nq7Var.h.i3.M0();
            if (K02 >= 0) {
                int size = nq7Var.h.j3.H.size();
                while (true) {
                    xr7Var = this.u0;
                    if (K02 > M0 || K02 >= size) {
                        break;
                    }
                    aff G = nq7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
                            fac facVar = ((z77) obj).k;
                            int i2 = xr7Var.a;
                            if (xr7.d(facVar) && xr7.f(i2) && !xr7Var.l) {
                                vr7.b(i2).c(new rr7(xr7Var, facVar, (byte) 1));
                            }
                        }
                    }
                    K02++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    aff G2 = nq7Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof z77) {
                            fac facVar2 = ((z77) obj2).k;
                            int i5 = xr7Var.a;
                            if (xr7.d(facVar2) && xr7.f(i5) && !xr7Var.l) {
                                String g = xr7.g(facVar2);
                                if (!xr7Var.c.containsKey(g) && !xr7Var.d.containsKey(g)) {
                                    vr7.b(i5).c(new rr7(xr7Var, facVar2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        mq7 mq7Var;
        nq7 nq7Var;
        if (rf6.a0 == z) {
            boolean z2 = this.R;
            nq7[] nq7VarArr = this.b;
            if (z2) {
                nq7Var = nq7VarArr[2];
            } else {
                tr1 tr1Var = this.x;
                if (tr1Var != null) {
                    nq7Var = nq7VarArr[tr1Var.getCurrentPosition()];
                } else {
                    mq7Var = null;
                    if (!qp8.B(mq7Var) && mq7Var.r3) {
                        return true;
                    }
                }
            }
            mq7Var = nq7Var.h;
            return !qp8.B(mq7Var) ? false : false;
        }
        return false;
    }

    public final void g1(mq7 mq7Var) {
        this.s0 = null;
        if (this.b[1].h != mq7Var) {
            return;
        }
        mq7Var.j3.O(false);
        mq7Var.B0(0);
        mq7Var.setTranslationY(pm.M(12.0f));
        mq7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(nq7 nq7Var) {
        mq7 mq7Var = nq7Var.h;
        if (mq7Var != null) {
            mq7Var.j3.O(true);
        }
        if (nq7Var.h != null && xr7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                nq7[] nq7VarArr = this.b;
                if (i < nq7VarArr.length) {
                    if (nq7VarArr[i] == nq7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                nq7Var.h.post(new qp7(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.nq7 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.h1(int, nq7, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.nq7 r30, defpackage.aff r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.i1(int, nq7, aff, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        a79 a79Var;
        woa woaVar = this.P;
        if (woaVar != null) {
            if (this.X) {
                i = 2131747843;
            } else {
                i = 2131747840;
            }
            woaVar.setContentDescription(rf6.M0(i, null));
            d79 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                a79 a79Var2 = new a79(2131624108, pm.M(24.0f), pm.M(24.0f));
                a79Var2.N(iconView);
                a79Var2.F(true);
                a79Var2.h = true;
                a79Var2.G(0);
                this.z0 = a79Var2;
                a79 a79Var3 = new a79(2131624105, pm.M(24.0f), pm.M(24.0f));
                a79Var3.N(iconView);
                a79Var3.F(true);
                a79Var3.h = true;
                a79Var3.G(0);
                this.A0 = a79Var3;
            }
            if (this.X) {
                a79Var = this.A0;
            } else {
                a79Var = this.z0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(a79Var);
                a79Var.start();
                return;
            }
            a79Var.stop();
            a79Var.J(a79Var.e[0] - 1, false, false);
            iconView.setImageDrawable(a79Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final Boolean j1(final int i, aff affVar, View view) {
        boolean z;
        final z77 z77Var;
        wx5 wx5Var;
        final int i2;
        int width;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        boolean z2;
        rq7 rq7Var = this;
        if (view instanceof gb4) {
            rq7Var.Z1((gb4) view);
            return Boolean.TRUE;
        }
        Object obj = affVar.H;
        if ((obj instanceof z77) && (view instanceof xb4)) {
            xb4 xb4Var = (xb4) view;
            final z77 z77Var2 = (z77) obj;
            ArrayList arrayList = (ArrayList) affVar.I;
            oq7 oq7Var = (oq7) rq7Var.Z.get(I1(i, z77Var2));
            if (oq7Var == null) {
                oq7Var = rq7Var.Y;
            }
            if (!oq7Var.b() && rq7Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(z77Var2));
                }
                final ArrayList arrayList2 = arrayList;
                int i4 = 2131751280;
                if (!rq7Var.e1(i, z77Var2)) {
                    if (rq7Var.getParentActivity() != null) {
                        Point point = pm.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -z77.E0(z77Var2.k));
                            bundle2.putInt("message_id", z77Var2.j1());
                            if (rq7Var.getMessagesController().C(bundle2, rq7Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, rq7Var.resourceProvider, rq7Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(rq7Var.N0(12, new Runnable(rq7Var) {
                                        public final rq7 b;

                                        {
                                            this.b = rq7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            z77 z77Var3 = z77Var2;
                                            int i5 = i;
                                            rq7 rq7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    rq7Var2.finishPreviewFragment();
                                                    rq7Var2.V1(i5, z77Var3, true);
                                                    return;
                                                default:
                                                    rq7Var2.finishPreviewFragment();
                                                    rq7Var2.V1(i5, z77Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(rq7Var) {
                                        public final rq7 b;

                                        {
                                            this.b = rq7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            z77 z77Var3 = z77Var2;
                                            int i5 = i;
                                            rq7 rq7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    rq7Var2.finishPreviewFragment();
                                                    rq7Var2.V1(i5, z77Var3, true);
                                                    return;
                                                default:
                                                    rq7Var2.finishPreviewFragment();
                                                    rq7Var2.V1(i5, z77Var3, false);
                                                    return;
                                            }
                                        }
                                    }), g2i.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(rq7Var.getParentActivity(), rq7Var.resourceProvider), g2i.o(-1, 8));
                                }
                                final String L0 = rq7Var.L0(i, z77Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String H0 = paf.H0(L0, zArr, null);
                                    if (!zArr[0]) {
                                        i4 = 2131751279;
                                    }
                                    i3 = 2131744982;
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, rf6.a0(null, null, i4, H0), new Runnable(rq7Var) {
                                        public final rq7 b;

                                        {
                                            this.b = rq7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str = L0;
                                            rq7 rq7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    rq7Var2.K0(str);
                                                    return;
                                                default:
                                                    rq7Var2.K0(str);
                                                    return;
                                            }
                                        }
                                    }).setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i3 = 2131744982;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, rf6.M0(i3, null), new Runnable(this) {
                                    public final rq7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, z77Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, z77Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                V0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.I0 == null) {
                                        wb wbVar = new wb((byte) 24, getParentActivity(), this);
                                        this.I0 = wbVar;
                                        wbVar.setForeground(new ColorDrawable(en2.p(getThemedColor(ave.X5), 100)));
                                        this.I0.setImportantForAccessibility(2);
                                        this.I0.setOnClickListener(new pp7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.I0, g2i.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(ave.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.I0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.I0.setAlpha(0.0f);
                                    this.I0.setVisibility(0);
                                    this.I0.bringToFront();
                                    X1(false);
                                }
                                A0(i, z77Var2);
                                wu1 wu1Var = new wu1(bundle);
                                if (presentFragmentAsPreviewWithMenu(wu1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    wu1Var.sa = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final wx5 K = wx5.K(rq7Var, xb4Var);
                    if (z) {
                        Runnable runnable = new Runnable(rq7Var) {
                            public final rq7 b;

                            {
                                this.b = rq7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                z77 z77Var3 = z77Var2;
                                int i5 = i;
                                wx5 wx5Var2 = K;
                                rq7 rq7Var2 = this.b;
                                rq7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        wx5Var2.v();
                                        rq7Var2.V1(i5, z77Var3, true);
                                        return;
                                    default:
                                        wx5Var2.B = true;
                                        wx5Var2.v();
                                        rq7Var2.V1(i5, z77Var3, false);
                                        return;
                                }
                            }
                        };
                        rq7Var = this;
                        Runnable runnable2 = new Runnable(rq7Var) {
                            public final rq7 b;

                            {
                                this.b = rq7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                z77 z77Var3 = z77Var2;
                                int i5 = i;
                                wx5 wx5Var2 = K;
                                rq7 rq7Var2 = this.b;
                                rq7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        wx5Var2.v();
                                        rq7Var2.V1(i5, z77Var3, true);
                                        return;
                                    default:
                                        wx5Var2.B = true;
                                        wx5Var2.v();
                                        rq7Var2.V1(i5, z77Var3, false);
                                        return;
                                }
                            }
                        };
                        wx5Var = K;
                        i2 = i;
                        z77Var = z77Var2;
                        wx5Var.q(rq7Var.N0(22, runnable, runnable2));
                        wx5Var.k();
                    } else {
                        z77Var = z77Var2;
                        wx5Var = K;
                        i2 = i;
                    }
                    final String L02 = rq7Var.L0(i2, z77Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String H02 = paf.H0(L02, zArr2, null);
                        if (!zArr2[0]) {
                            i4 = 2131751279;
                        }
                        wx5Var.b(2131232083, rf6.a0(null, null, i4, H02), new Runnable(rq7Var) {
                            public final rq7 b;

                            {
                                this.b = rq7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str = L02;
                                rq7 rq7Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        rq7Var2.K0(str);
                                        return;
                                    default:
                                        rq7Var2.K0(str);
                                        return;
                                }
                            }
                        }, false);
                        wx5Var.H();
                    }
                    wx5Var.b(2131232378, rf6.M0(2131744982, null), new Runnable(rq7Var) {
                        public final rq7 b;

                        {
                            this.b = rq7Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, z77Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, z77Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    rq7Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = rq7Var.R0() + iArr[1];
                    int M = pm.M(72.0f) + ((rq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - rq7Var.fragmentView.getHeight()) + rq7Var.K;
                    float M2 = (width - pm.M(16.0f)) / xb4Var.getWidth();
                    float M3 = pm.M(22.0f) / M2;
                    wx5Var.Z(new kq7(M3, M2, rq7Var.getThemedColor(ave.X5)));
                    wx5Var.C = pm.M(22.0f);
                    wx5Var.y = true;
                    wx5Var.z = true;
                    wx5Var.D = 0.5f;
                    wx5Var.l = (int) M3;
                    wx5Var.k = 0;
                    wx5Var.u = true;
                    wx5Var.v = true;
                    wx5Var.S = true;
                    wx5Var.b0 = M2;
                    wx5Var.c0 = true;
                    wx5Var.a0 = true;
                    wx5Var.W = R0;
                    wx5Var.X = M;
                    wx5Var.o0 = true;
                    wx5Var.g0 = true;
                    wx5Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.j2(int, boolean):void");
    }

    public final void k1() {
        int P0 = P0();
        if (P0 == 2) {
            if (this.n0 == 0) {
                if (this.s0 == null) {
                    this.s0 = c2();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = ir7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((mf7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                ir7.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                ir7.l(this.currentAccount, new sp7(this, (byte) 1));
            }
        } else if (P0 == 3) {
            s0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                j6e j6eVar = new j6e();
                j6eVar.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(j6eVar, new pa7(this, j6eVar, (byte) 4)), this.classGuid);
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(T0(i) - pm.M(4.0f));
    }

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.nq7 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.l1(org.telegram.tgnet.TLObject, nq7):void");
    }

    public final void l2(int i) {
        nq7 nq7Var;
        int j1;
        String str;
        nq7 nq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        mq7 mq7Var = nq7Var2.h;
        int i2 = 0;
        while (mq7Var != null && i2 < mq7Var.getChildCount()) {
            View childAt = mq7Var.getChildAt(i2);
            if (childAt instanceof xb4) {
                xb4 xb4Var = (xb4) childAt;
                if (xb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    z77 message = xb4Var.getMessage();
                    float y = childAt.getY() + mq7Var.getTranslationY();
                    tc4 tc4Var = (tc4) nq7Var2.d.get(M1(message.k));
                    long E0 = z77.E0(message.k);
                    Integer num = (Integer) nq7Var2.e.get(M1(message.k));
                    if (num != null) {
                        j1 = num.intValue();
                    } else {
                        j1 = message.j1();
                    }
                    int i3 = j1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = mq7Var.getPaddingTop();
                    nq7Var = nq7Var2;
                    float height2 = mq7Var.getHeight() - Math.max(mq7Var.getPaddingBottom(), this.S);
                    if (tc4Var == null) {
                        tc4Var = K0;
                    }
                    z77 message2 = xb4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        oq7 oq7Var = (oq7) this.a0.get(I1(i, message2));
                        if (xb4Var.b0 && xb4Var.G0 > xb4Var.H0 && (oq7Var == null || oq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    uc4 a = twh.a(E0, i3, j, y, height, paddingTop, height2, new tc4(tc4Var.a, tc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    nq7Var2 = nq7Var;
                }
            }
            nq7Var = nq7Var2;
            i2++;
            nq7Var2 = nq7Var;
        }
        ((ad4) this.c0[i].c).d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof ajd;
        nq7[] nq7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(nq7VarArr[0]);
            return;
        }
        ajd ajdVar = (ajd) tLObject;
        int i = this.currentAccount;
        ir7 e = ir7.e(i);
        e.i = true;
        e.h = ajdVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(ajdVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(ajdVar.selected);
                hashSet2.clear();
                hashSet2.addAll(ajdVar.selected);
            }
        }
        h2(false);
        g2(nq7VarArr[0]);
    }

    public final void m2() {
        tr1 tr1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (tr1Var = this.x) != null && this.simpleActionBar != null) {
            int currentPosition = tr1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = pm.V1(U1(currentPosition), U1(i), abs);
            float R0 = (R0() - pm.M(9.0f)) - V1;
            float U0 = U0();
            this.H.setTranslationY(pm.V1(R0, U0, this.I));
            this.x.setTranslationY((U0 - R0) * this.I);
            float V12 = pm.V1(1.0f - (V1 / pm.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(V12);
            xk3 xk3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            xk3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            xk3 xk3Var2 = this.H;
            if (this.I > 0.0f) {
                f = pm.M(1.0f);
            } else {
                f = 0.0f;
            }
            xk3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            fq7 fq7Var = this.y;
            if (fq7Var != null) {
                fq7Var.setAlpha(f3);
            }
            voa voaVar = this.W;
            if (voaVar != null) {
                voaVar.setAlpha(f3);
                voa voaVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                voaVar2.setVisibility(i3);
                poa poaVar = this.simpleActionBar;
                if (poaVar != null) {
                    poaVar.setMenuPillAlpha(f3);
                }
            }
            View backButton = this.simpleActionBar.getBackButton();
            if (backButton != null) {
                backButton.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                backButton.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            k2(0);
            k2(1);
        }
    }

    public final joa n0(int i) {
        boolean z;
        if (i >= 0) {
            joa[] joaVarArr = this.y0;
            if (i < joaVarArr.length) {
                if (joaVarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    joaVarArr[i] = new joa(i2, z);
                }
                return joaVarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.nq7 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.n1(org.telegram.tgnet.TLObject, nq7, int, boolean, java.lang.String, boolean):void");
    }

    public final void o1(nq7 nq7Var, int i, ri7 ri7Var) {
        boolean z;
        if (!this.h) {
            nq7Var.D = false;
            nq7Var.E = true;
            if (ri7Var != null) {
                ArrayList arrayList = ri7Var.c;
                ArrayList arrayList2 = ri7Var.b;
                ArrayList arrayList3 = ri7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().o4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().h4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = ri7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !nq7Var.u) {
                    nq7Var.A = true;
                }
                if (nq7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        p0(nq7Var, (fac) obj, -1);
                    }
                    nq7Var.I = ri7Var.d;
                    nq7Var.J = ri7Var.e;
                    nq7Var.u = true;
                    mq7 mq7Var = nq7Var.h;
                    if (mq7Var != null) {
                        mq7Var.j3.O(false);
                        if (i == 0) {
                            mq7 mq7Var2 = this.b[0].h;
                            String string = gg7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (mq7Var2 != null) {
                                kgf kgfVar = mq7Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= kgfVar.H.size()) {
                                            break;
                                        }
                                        aff G = kgfVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof z77) && string.equals(M1(((z77) obj2).k))) {
                                                mq7Var2.i3.g1(i3, gg7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        nq7Var.h.post(new qp7(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!nq7Var.u) {
                y1(i, false);
            } else if (nq7Var.G) {
                A1(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                D0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).w()) {
            return;
        }
        a1();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ws7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ws7.R);
        getNotificationCenter().b(this, ws7.S);
        getNotificationCenter().b(this, ws7.W3);
        this.t0 = getMessagesController().J3();
        getNotificationCenter().b(this, ws7.r);
        w1();
        this.k0 = ir7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new ewd((byte) 23), new kx0(i2, (byte) 3));
        this.i0 = gg7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            mo6[] mo6VarArr = this.c0;
            if (i >= mo6VarArr.length) {
                break;
            }
            int i3 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            mo6VarArr[i] = new mo6(i3, str);
            i++;
        }
        pm.i3(this.d0, 100L);
        String i4 = sc4.i(this.currentAccount);
        if (i4 != null) {
            sc4.e.postRunnable(new av2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        mo6[] mo6VarArr;
        nq7[] nq7VarArr;
        HashMap hashMap = this.G0;
        for (qq7 qq7Var : hashMap.values()) {
            getFileLoader().f(qq7Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        pm.r(this.d0);
        cd4 cd4Var = this.e0;
        cd4Var.e &= cd4Var.d;
        cd4Var.b();
        for (mo6 mo6Var : this.c0) {
            ((ad4) mo6Var.c).b(false);
            mo6Var.q();
        }
        ata ataVar = this.Y.c;
        if (ataVar != null) {
            ataVar.d();
        }
        for (oq7 oq7Var : this.Z.values()) {
            ata ataVar2 = oq7Var.c;
            if (ataVar2 != null) {
                ataVar2.d();
            }
        }
        for (oq7 oq7Var2 : this.a0.values()) {
            ata ataVar3 = oq7Var2.c;
            if (ataVar3 != null) {
                ataVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        rp7 rp7Var = this.V;
        if (rp7Var != null) {
            pm.r(rp7Var);
        }
        getNotificationCenter().n(this, ws7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.R);
        getNotificationCenter().n(this, ws7.S);
        getNotificationCenter().n(this, ws7.W3);
        getNotificationCenter().n(this, ws7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (nq7 nq7Var : this.b) {
            bq7 bq7Var = nq7Var.K;
            if (bq7Var != null) {
                pm.r(bq7Var);
                nq7Var.K.run();
            }
            nq7Var.h = null;
            nq7Var.i = null;
            nq7Var.j = null;
            nq7Var.k = null;
            nq7Var.l = null;
            nq7Var.m = null;
            nq7Var.n = null;
            nq7Var.o = null;
            nq7Var.p = null;
            nq7Var.q = null;
            nq7Var.r = null;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override
    public final void onResume() {
        tr1 tr1Var;
        super.onResume();
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || !((ActionBarLayout) fo5Var).w()) {
            a1();
        }
        B0();
        if (this.g0 && (tr1Var = this.x) != null) {
            A1(tr1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            g45 g45Var = this.a;
            if (g45Var != null) {
                g45Var.a(getThemedColor(ave.X5));
            }
            xk3 xk3Var = this.H;
            if (xk3Var != null) {
                xk3Var.updateColors();
            }
            getThemedColor(ave.h6);
            for (int i = 0; i < 2; i++) {
                nq7 nq7Var = this.b[i];
                int i2 = ave.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = nq7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = nq7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = nq7Var.m;
                if (linearLayout != null) {
                    int M = pm.M(19.0f);
                    int themedColor2 = getThemedColor(ave.xi);
                    int q1 = ave.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(ave.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.I0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.I0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    public final boolean p0(nq7 nq7Var, fac facVar, int i) {
        int i2 = 0;
        if (facVar != null && !(facVar instanceof uhc) && facVar.peer_id != null) {
            String str = z77.E0(facVar) + ":" + facVar.id;
            HashSet hashSet = nq7Var.b;
            ArrayList arrayList = nq7Var.a;
            if (hashSet.add(str)) {
                z77 z77Var = new z77(this.currentAccount, facVar, false, false);
                if (nq7Var == this.b[2]) {
                    z77Var.a6(this.U, true);
                }
                HashMap hashMap = nq7Var.e;
                String M1 = M1(facVar);
                int i3 = facVar.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (facVar.grouped_id != 0) {
                    long E0 = z77.E0(z77Var.k);
                    long j = z77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = nq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof z77) {
                            z77 z77Var2 = (z77) obj;
                            fac facVar2 = z77Var2.k;
                            if (facVar2.grouped_id == j && z77.E0(facVar2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(z77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = zo6.t(z77Var2);
                                }
                                arrayList2.add(z77Var);
                                Collections.sort(arrayList2, new eh7((byte) 5));
                                if (TextUtils.isEmpty(z77Var2.k.message) && !TextUtils.isEmpty(z77Var.k.message)) {
                                    identityHashMap.remove(z77Var2);
                                    arrayList.set(i2, z77Var);
                                } else {
                                    z77Var = z77Var2;
                                }
                                identityHashMap.put(z77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(z77Var);
                    return true;
                }
                arrayList.add(i, z77Var);
                return true;
            }
        }
        return false;
    }

    public final yb4 p1(Context context, boolean z) {
        return new yb4(this.resourceProvider, context, !z);
    }

    @Override
    public final void q(qbg qbgVar) {
        int i = qbgVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void q1(TLObject tLObject, j6e j6eVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (loa.d(flb.boolTrue, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(j6eVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = j6eVar.category_ids;
            ajd f = ir7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ir7.e(i).r(i);
            }
            this.s = true;
            nq7[] nq7VarArr = this.b;
            for (int size = nq7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (nq7VarArr[0].a.get(size) instanceof wxb) {
                    nq7VarArr[0].a.remove(size);
                }
            }
            g2(nq7VarArr[0]);
            c41 Q = j41.b0(this).Q(2131623990, 36, rf6.M0(2131747833, null));
            h31 h31Var = Q.e;
            Q.l = true;
            h31Var.pillStyle = true;
            h31Var.f();
            if (h31Var instanceof j31) {
                int themedColor = getThemedColor(ave.qj);
                ((j31) h31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            loa.v(null, 2131747834, j41.b0(this), null);
        }
        h2(true);
    }

    public final void r0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        if (!gg7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            gg7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ir7 e = ir7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        ir7.l(this.currentAccount, new sp7(this, (byte) 1));
    }

    public final void r1() {
        lh5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            ir7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        if (!gg7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            gg7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ir7 e = ir7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            ir7.k(this.currentAccount, new sp7(this, (byte) 0));
        } else {
            pm.i3(new rp7(this, (byte) 4), 420L);
        }
        u0();
    }

    public final void s1(wx5 wx5Var, sq7 sq7Var) {
        wx5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            cwc cwcVar = sq7Var.b;
            j41 b0 = j41.b0(this);
            wue wueVar = this.resourceProvider;
            rp7 rp7Var = new rp7(this, (byte) 6);
            aq7 aq7Var = new aq7(this, sq7Var, (byte) 3);
            int i2 = bg9.u1;
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = cwcVar.random_id;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j65(parentActivity, wueVar, 0L, bArr, aq7Var, b0, rp7Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        jq7 jq7Var = this.b0[i];
        mq7 mq7Var = this.b[i].h;
        if (jq7Var != null && mq7Var != null && (m = mq7Var.i3.m(jq7Var.e)) != null) {
            boolean z = jq7Var.h;
            oq7 oq7Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = jq7Var.i - (jq7Var.j * Z03);
                float f2 = jq7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (oq7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = jq7Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - jq7Var.l) * f4);
                float f5 = jq7Var.o;
                float max2 = (Math.max(0.0f, jq7Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!jq7Var.d) {
                    jq7Var.b = Math.round(Z02) - ((jq7Var.f + jq7Var.g) - (Z0(m, oq7Var.b) / 2.0f));
                    jq7Var.d = true;
                }
                Z0 = ((jq7Var.f + jq7Var.g) - (Z0(m, -1.0f) / 2.0f)) + jq7Var.b;
            }
            jq7Var.a = Z0;
            jq7Var.c = true;
            mq7Var.i3.g1(jq7Var.e, Math.round(Z0) - mq7Var.getPaddingTop());
        }
    }

    public final void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = ir7.g(this.currentAccount);
        if (g == null) {
            g = ir7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(xr7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0() {
        nq7[] nq7VarArr;
        for (nq7 nq7Var : this.b) {
            if (nq7Var.h != null) {
                for (int i = 0; i < nq7Var.h.getChildCount(); i++) {
                    View childAt = nq7Var.h.getChildAt(i);
                    if (childAt instanceof xb4) {
                        ((xb4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void u1(String str) {
        if (str.equals(xr7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            b5i.b(this, mc4.S, xr7.l(this.currentAccount), new HashSet(hashSet), null, new sp7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            tr1 tr1Var = this.x;
            if (tr1Var != null) {
                i = tr1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            nq7[] nq7VarArr = this.b;
            if (nq7VarArr[i].h != null) {
                if (i == 1 && nq7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void v1() {
        this.glassEngine.g();
    }

    public final void w0(vc4 vc4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(vc4Var, z, z2);
        sc4.c(this.currentAccount, vc4Var, str);
    }

    public final void w1() {
        if (!this.h && !gg7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            gg7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.Y0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.g3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void x0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().s1(arrayList, arrayList2, true, true);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod<>(), new up7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void y0(int i) {
        this.H0[i] = -1;
        nq7 nq7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            qq7 qq7Var = (qq7) ((Map.Entry) it.next()).getValue();
            if (qq7Var.c == i) {
                ArrayList arrayList = nq7Var.a;
                z77 z77Var = qq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == z77Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(qq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod<?> tLMethod;
        zxb zxbVar;
        gq7 gq7Var;
        nq7 nq7Var = this.b[i];
        if (!this.h) {
            if (nq7Var.t) {
                nq7Var.x |= z;
            } else if (z || !nq7Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !nq7Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                nq7Var.y = z;
                nq7Var.z = z;
                if (z) {
                    nq7Var.f.clear();
                    nq7Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (gq7Var = nq7Var.j) != null) {
                    gq7Var.setRefreshing(true);
                }
                nq7Var.t = true;
                nq7Var.B = false;
                nq7Var.w = false;
                g2(nq7Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && nq7Var.A) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0 && i != 2) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.limit = 30;
                    if (z) {
                        zxbVar = null;
                    } else {
                        zxbVar = nq7Var.I;
                    }
                    tLMethod2.offset_position = zxbVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.limit = 30;
                    if (i == 2) {
                        tLMethod3.query = str;
                    }
                    tLMethod3.refresh = z2;
                    nq7Var.A = false;
                    tLMethod = tLMethod3;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new of1(this, nq7Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final jq7 z0(int i) {
        int U;
        mq7 mq7Var = this.b[i].h;
        if (mq7Var != null && mq7Var.getChildCount() != 0 && mq7Var.canScrollVertically(-1)) {
            float height = (mq7Var.getHeight() - mq7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < mq7Var.getChildCount(); i2++) {
                View childAt = mq7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = U;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void z1(nq7 nq7Var) {
        mq7 mq7Var;
        int i;
        int i2;
        if (!this.h && (mq7Var = nq7Var.h) != null) {
            int K02 = mq7Var.i3.K0();
            int M0 = nq7Var.h.i3.M0();
            if (K02 >= 0) {
                fac facVar = null;
                while (K02 <= M0) {
                    aff G = nq7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
                            fac facVar2 = ((z77) obj).k;
                            if (facVar == null || (i = facVar2.date) > (i2 = facVar.date) || (i == i2 && facVar2.id > facVar.id)) {
                                facVar = facVar2;
                            }
                        }
                    }
                    K02++;
                }
                if (facVar != null) {
                    ?? tLObject = new TLObject();
                    tLObject.date = facVar.date;
                    tLObject.peer = facVar.peer_id;
                    tLObject.id = facVar.id;
                    if (d1(tLObject, nq7Var.J)) {
                        nq7Var.J = tLObject;
                        wi7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new xc7(messagesStorage, nq7Var.I, nq7Var.J, (byte) 10));
                        j2(1, true);
                        bq7 bq7Var = nq7Var.K;
                        if (bq7Var != null) {
                            pm.r(bq7Var);
                        }
                        bq7 bq7Var2 = new bq7(this, nq7Var, (byte) 1);
                        nq7Var.K = bq7Var2;
                        pm.i3(bq7Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void y() {
    }
}
