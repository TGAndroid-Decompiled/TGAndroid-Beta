package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mg1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public gg1 H;
    public ig1 I;
    public lg1 J;
    public kg1 K;
    public pta a;
    public kf9 b;
    public vc c;
    public boolean d;
    public int e;
    public String f;
    public z11 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public mg1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int h0(mg1 mg1Var) {
        return mg1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        if (b2 == null) {
            b2 = m0();
        }
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    g1d g1dVar = b2.usernames.get(i);
                    if (g1dVar != null && g1dVar.editable) {
                        this.r = g1dVar.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = b2.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < b2.usernames.size(); i2++) {
                if (b2.usernames.get(i2).active) {
                    arrayList.add(b2.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < b2.usernames.size(); i3++) {
                if (!b2.usernames.get(i3).active) {
                    arrayList.add(b2.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.b;
        vc vcVar = new vc(this, (byte) 2);
        this.c = vcVar;
        kf9Var2.setAdapter(vcVar);
        cke.J(this.b, aje.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new m16(new t30(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, nqh.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new q8((byte) 21));
        this.b.setOnItemClickListener(new eg1(this));
        nm.i3(new nt0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        kg1 kg1Var = this.K;
        if (kg1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            kg1Var.setVisibility(i);
            lg1 lg1Var = this.J;
            if (lg1Var != null) {
                int i2 = lg1.f;
                lg1Var.a();
            }
        }
        z11 z11Var = this.h;
        if (z11Var != null) {
            nm.r(z11Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char charAt = str.charAt(i3);
                    if (i3 == 0 && charAt >= '0' && charAt <= '9') {
                        kg1 kg1Var2 = this.K;
                        if (kg1Var2 != null) {
                            kg1Var2.setText(ki6.M0(2131743101, null));
                            kg1 kg1Var3 = this.K;
                            int i4 = aje.j7;
                            kg1Var3.setTag(Integer.valueOf(i4));
                            cke.X(this.K, i4, null);
                            lg1 lg1Var2 = this.J;
                            if (lg1Var2 != null) {
                                int i5 = lg1.f;
                                lg1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        kg1 kg1Var4 = this.K;
                        if (kg1Var4 != null) {
                            kg1Var4.setText(ki6.M0(2131743105, null));
                            kg1 kg1Var5 = this.K;
                            int i6 = aje.j7;
                            kg1Var5.setTag(Integer.valueOf(i6));
                            cke.X(this.K, i6, null);
                            lg1 lg1Var3 = this.J;
                            if (lg1Var3 != null) {
                                int i7 = lg1.f;
                                lg1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                kg1 kg1Var6 = this.K;
                if (kg1Var6 != null) {
                    kg1Var6.setText(ki6.M0(2131743105, null));
                    kg1 kg1Var7 = this.K;
                    int i8 = aje.j7;
                    kg1Var7.setTag(Integer.valueOf(i8));
                    cke.X(this.K, i8, null);
                    lg1 lg1Var4 = this.J;
                    if (lg1Var4 != null) {
                        int i9 = lg1.f;
                        lg1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                kg1 kg1Var8 = this.K;
                if (kg1Var8 != null) {
                    kg1Var8.setText(ki6.M0(2131743104, null));
                    kg1 kg1Var9 = this.K;
                    int i10 = aje.j7;
                    kg1Var9.setTag(Integer.valueOf(i10));
                    cke.X(this.K, i10, null);
                    lg1 lg1Var5 = this.J;
                    if (lg1Var5 != null) {
                        int i11 = lg1.f;
                        lg1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                kg1 kg1Var10 = this.K;
                if (equals) {
                    if (kg1Var10 != null) {
                        kg1Var10.setText(ki6.a0("UsernameAvailable", null, 2131743116, str));
                        kg1 kg1Var11 = this.K;
                        int i12 = aje.q6;
                        kg1Var11.setTag(Integer.valueOf(i12));
                        cke.X(this.K, i12, null);
                        lg1 lg1Var6 = this.J;
                        if (lg1Var6 != null) {
                            int i13 = lg1.f;
                            lg1Var6.a();
                        }
                    }
                    return true;
                }
                if (kg1Var10 != null) {
                    kg1Var10.setText(ki6.M0(2131743115, null));
                    kg1 kg1Var12 = this.K;
                    int i14 = aje.z6;
                    kg1Var12.setTag(Integer.valueOf(i14));
                    cke.X(this.K, i14, null);
                    lg1 lg1Var7 = this.J;
                    if (lg1Var7 != null) {
                        int i15 = lg1.f;
                        lg1Var7.a();
                    }
                }
                this.f = str;
                z11 z11Var2 = new z11(this, str, (byte) 20);
                this.h = z11Var2;
                nm.i3(z11Var2, 300L);
                return true;
            }
        } else {
            kg1 kg1Var13 = this.K;
            if (kg1Var13 != null) {
                kg1Var13.setText(ki6.M0(2131743103, null));
                kg1 kg1Var14 = this.K;
                int i16 = aje.j7;
                kg1Var14.setTag(Integer.valueOf(i16));
                cke.X(this.K, i16, null);
                lg1 lg1Var8 = this.J;
                if (lg1Var8 != null) {
                    int i17 = lg1.f;
                    lg1Var8.a();
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        gg1 gg1Var = this.H;
        if (gg1Var != null) {
            if (!gg1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                nm.J3(this.H.a);
            }
        }
    }

    public final qzc m0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return gj7.w1(i2).b2(Long.valueOf(j));
        }
        return b6f.h(i2).f();
    }

    public final long n0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return b6f.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, str, (Object) tLMethod, (byte) 10), 2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!gj7.g1().getBoolean("view_animations", true)) {
            l0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            l0(false);
        }
    }

    public final void p0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void q0(ze zeVar, qzc qzcVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(qzcVar);
        gj7.w1(this.currentAccount).q4(arrayList, false);
        xl7.b0(this.currentAccount).r1(arrayList, null, false, true);
        b6f.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(ze zeVar, TLRPC.TL_error tL_error, nnd nndVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, nndVar, new Object[0]);
        u0();
    }

    public final void s0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !k0(this.r)) {
            u0();
            return;
        }
        qzc m0 = m0();
        if (getParentActivity() != null && m0 != null) {
            String p = n6f.p(m0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            ze zeVar = new ze(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.username = this.r;
            yv7 f = yv7.f(this.currentAccount);
            int i = gj7.A5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, zeVar, (Object) tLMethod, (byte) 11), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            zeVar.setOnCancelListener(new xu0(this, sendRequest, (byte) 1));
            zeVar.show();
        }
    }

    public final void t0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TLMethod<?> tLMethod;
        if (!this.d) {
            return;
        }
        this.d = false;
        ArrayList<String> arrayList3 = new ArrayList<>();
        int i = 0;
        while (true) {
            arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            if (((g1d) arrayList.get(i)).active) {
                arrayList3.add(((g1d) arrayList.get(i)).username);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.w;
            if (i2 >= arrayList2.size()) {
                break;
            }
            if (((g1d) arrayList2.get(i2)).active) {
                arrayList3.add(((g1d) arrayList2.get(i2)).username);
            }
            i2++;
        }
        long j = this.y;
        if (j == 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.order = new ArrayList<>();
            tLMethod2.order = arrayList3;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.order = new ArrayList<>();
            tLMethod3.bot = gj7.w1(this.currentAccount).s1(j);
            tLMethod3.order = arrayList3;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 0));
        ArrayList<g1d> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        b2.usernames = arrayList4;
        gj7.w1(this.currentAccount).p4(b2, false, true);
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof zl5) && i == 0) {
                nm.G3(((zl5) childAt).getTextView());
            } else if (childAt instanceof lg1) {
                nm.G3(childAt);
            } else if (childAt instanceof gg1) {
                gg1 gg1Var = (gg1) childAt;
                nm.G3(gg1Var.a);
                nm.G3(gg1Var.b);
            }
        }
        oy0.APP_ERROR.a();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg1.v0(int, boolean, boolean):void");
    }

    public final void w0(g1d g1dVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == g1dVar) {
                    v0(i + 4, z, z2);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }
}
