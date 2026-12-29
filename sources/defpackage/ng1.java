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
public final class ng1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public hg1 H;
    public jg1 I;
    public mg1 J;
    public lg1 K;
    public jva a;
    public ch9 b;
    public vc c;
    public boolean d;
    public int e;
    public String f;
    public a21 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public ng1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int h0(ng1 ng1Var) {
        return ng1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131743089, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(n0()));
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
                    a4d a4dVar = b2.usernames.get(i);
                    if (a4dVar != null && a4dVar.editable) {
                        this.r = a4dVar.username;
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
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.b;
        vc vcVar = new vc(this, (byte) 2);
        this.c = vcVar;
        ch9Var2.setAdapter(vcVar);
        ane.J(this.b, yle.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new n16(new t30(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, euh.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new q8((byte) 21));
        this.b.setOnItemClickListener(new fg1(this));
        nm.i3(new nt0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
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
        lg1 lg1Var = this.K;
        if (lg1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            lg1Var.setVisibility(i);
            mg1 mg1Var = this.J;
            if (mg1Var != null) {
                int i2 = mg1.f;
                mg1Var.a();
            }
        }
        a21 a21Var = this.h;
        if (a21Var != null) {
            nm.r(a21Var);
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
                        lg1 lg1Var2 = this.K;
                        if (lg1Var2 != null) {
                            lg1Var2.setText(fj6.M0(2131743067, null));
                            lg1 lg1Var3 = this.K;
                            int i4 = yle.j7;
                            lg1Var3.setTag(Integer.valueOf(i4));
                            ane.X(this.K, i4, null);
                            mg1 mg1Var2 = this.J;
                            if (mg1Var2 != null) {
                                int i5 = mg1.f;
                                mg1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        lg1 lg1Var4 = this.K;
                        if (lg1Var4 != null) {
                            lg1Var4.setText(fj6.M0(2131743071, null));
                            lg1 lg1Var5 = this.K;
                            int i6 = yle.j7;
                            lg1Var5.setTag(Integer.valueOf(i6));
                            ane.X(this.K, i6, null);
                            mg1 mg1Var3 = this.J;
                            if (mg1Var3 != null) {
                                int i7 = mg1.f;
                                mg1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                lg1 lg1Var6 = this.K;
                if (lg1Var6 != null) {
                    lg1Var6.setText(fj6.M0(2131743071, null));
                    lg1 lg1Var7 = this.K;
                    int i8 = yle.j7;
                    lg1Var7.setTag(Integer.valueOf(i8));
                    ane.X(this.K, i8, null);
                    mg1 mg1Var4 = this.J;
                    if (mg1Var4 != null) {
                        int i9 = mg1.f;
                        mg1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                lg1 lg1Var8 = this.K;
                if (lg1Var8 != null) {
                    lg1Var8.setText(fj6.M0(2131743070, null));
                    lg1 lg1Var9 = this.K;
                    int i10 = yle.j7;
                    lg1Var9.setTag(Integer.valueOf(i10));
                    ane.X(this.K, i10, null);
                    mg1 mg1Var5 = this.J;
                    if (mg1Var5 != null) {
                        int i11 = mg1.f;
                        mg1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                lg1 lg1Var10 = this.K;
                if (equals) {
                    if (lg1Var10 != null) {
                        lg1Var10.setText(fj6.a0("UsernameAvailable", null, 2131743082, str));
                        lg1 lg1Var11 = this.K;
                        int i12 = yle.q6;
                        lg1Var11.setTag(Integer.valueOf(i12));
                        ane.X(this.K, i12, null);
                        mg1 mg1Var6 = this.J;
                        if (mg1Var6 != null) {
                            int i13 = mg1.f;
                            mg1Var6.a();
                        }
                    }
                    return true;
                }
                if (lg1Var10 != null) {
                    lg1Var10.setText(fj6.M0(2131743081, null));
                    lg1 lg1Var12 = this.K;
                    int i14 = yle.z6;
                    lg1Var12.setTag(Integer.valueOf(i14));
                    ane.X(this.K, i14, null);
                    mg1 mg1Var7 = this.J;
                    if (mg1Var7 != null) {
                        int i15 = mg1.f;
                        mg1Var7.a();
                    }
                }
                this.f = str;
                a21 a21Var2 = new a21(this, str, (byte) 20);
                this.h = a21Var2;
                nm.i3(a21Var2, 300L);
                return true;
            }
        } else {
            lg1 lg1Var13 = this.K;
            if (lg1Var13 != null) {
                lg1Var13.setText(fj6.M0(2131743069, null));
                lg1 lg1Var14 = this.K;
                int i16 = yle.j7;
                lg1Var14.setTag(Integer.valueOf(i16));
                ane.X(this.K, i16, null);
                mg1 mg1Var8 = this.J;
                if (mg1Var8 != null) {
                    int i17 = mg1.f;
                    mg1Var8.a();
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        hg1 hg1Var = this.H;
        if (hg1Var != null) {
            if (!hg1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                nm.J3(this.H.a);
            }
        }
    }

    public final k2d m0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return mk7.w1(i2).b2(Long.valueOf(j));
        }
        return t9f.h(i2).f();
    }

    public final long n0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return t9f.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, str, (Object) tLMethod, (byte) 10), 2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!mk7.g1().getBoolean("view_animations", true)) {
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

    public final void q0(ze zeVar, k2d k2dVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(k2dVar);
        mk7.w1(this.currentAccount).o4(arrayList, false);
        cn7.c0(this.currentAccount).s1(arrayList, null, false, true);
        t9f.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(ze zeVar, TLRPC.TL_error tL_error, iqd iqdVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, iqdVar, new Object[0]);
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
        k2d m0 = m0();
        if (getParentActivity() != null && m0 != null) {
            String p = faf.p(m0);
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
            ex7 f = ex7.f(this.currentAccount);
            int i = mk7.A5;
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
            if (((a4d) arrayList.get(i)).active) {
                arrayList3.add(((a4d) arrayList.get(i)).username);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.w;
            if (i2 >= arrayList2.size()) {
                break;
            }
            if (((a4d) arrayList2.get(i2)).active) {
                arrayList3.add(((a4d) arrayList2.get(i2)).username);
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
            tLMethod3.bot = mk7.w1(this.currentAccount).s1(j);
            tLMethod3.order = arrayList3;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 0));
        ArrayList<a4d> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        b2.usernames = arrayList4;
        mk7.w1(this.currentAccount).n4(b2, false, true);
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof bm5) && i == 0) {
                nm.G3(((bm5) childAt).getTextView());
            } else if (childAt instanceof mg1) {
                nm.G3(childAt);
            } else if (childAt instanceof hg1) {
                hg1 hg1Var = (hg1) childAt;
                nm.G3(hg1Var.a);
                nm.G3(hg1Var.b);
            }
        }
        oy0.APP_ERROR.a();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng1.v0(int, boolean, boolean):void");
    }

    public final void w0(a4d a4dVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == a4dVar) {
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
