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
public final class uh1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public oh1 H;
    public qh1 I;
    public th1 J;
    public sh1 K;
    public q4b a;
    public oo9 b;
    public zc c;
    public boolean d;
    public int e;
    public String f;
    public b31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public uh1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int h0(uh1 uh1Var) {
        return uh1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(n0()));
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
                    cgc cgcVar = b2.usernames.get(i);
                    if (cgcVar != null && cgcVar.editable) {
                        this.r = cgcVar.username;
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
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.b;
        zc zcVar = new zc(this, (byte) 2);
        this.c = zcVar;
        oo9Var2.setAdapter(zcVar);
        qsd.J(this.b, ord.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new e76(new i40(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, tzg.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new mh1(this));
        an.i3(new lu0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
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
        sh1 sh1Var = this.K;
        if (sh1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            sh1Var.setVisibility(i);
            th1 th1Var = this.J;
            if (th1Var != null) {
                int i2 = th1.f;
                th1Var.a();
            }
        }
        b31 b31Var = this.h;
        if (b31Var != null) {
            an.r(b31Var);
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
                        sh1 sh1Var2 = this.K;
                        if (sh1Var2 != null) {
                            sh1Var2.setText(qo6.M0(2131743101, null));
                            sh1 sh1Var3 = this.K;
                            int i4 = ord.j7;
                            sh1Var3.setTag(Integer.valueOf(i4));
                            qsd.X(this.K, i4, null);
                            th1 th1Var2 = this.J;
                            if (th1Var2 != null) {
                                int i5 = th1.f;
                                th1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        sh1 sh1Var4 = this.K;
                        if (sh1Var4 != null) {
                            sh1Var4.setText(qo6.M0(2131743105, null));
                            sh1 sh1Var5 = this.K;
                            int i6 = ord.j7;
                            sh1Var5.setTag(Integer.valueOf(i6));
                            qsd.X(this.K, i6, null);
                            th1 th1Var3 = this.J;
                            if (th1Var3 != null) {
                                int i7 = th1.f;
                                th1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                sh1 sh1Var6 = this.K;
                if (sh1Var6 != null) {
                    sh1Var6.setText(qo6.M0(2131743105, null));
                    sh1 sh1Var7 = this.K;
                    int i8 = ord.j7;
                    sh1Var7.setTag(Integer.valueOf(i8));
                    qsd.X(this.K, i8, null);
                    th1 th1Var4 = this.J;
                    if (th1Var4 != null) {
                        int i9 = th1.f;
                        th1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                sh1 sh1Var8 = this.K;
                if (sh1Var8 != null) {
                    sh1Var8.setText(qo6.M0(2131743104, null));
                    sh1 sh1Var9 = this.K;
                    int i10 = ord.j7;
                    sh1Var9.setTag(Integer.valueOf(i10));
                    qsd.X(this.K, i10, null);
                    th1 th1Var5 = this.J;
                    if (th1Var5 != null) {
                        int i11 = th1.f;
                        th1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                sh1 sh1Var10 = this.K;
                if (equals) {
                    if (sh1Var10 != null) {
                        sh1Var10.setText(qo6.a0("UsernameAvailable", null, 2131743116, str));
                        sh1 sh1Var11 = this.K;
                        int i12 = ord.q6;
                        sh1Var11.setTag(Integer.valueOf(i12));
                        qsd.X(this.K, i12, null);
                        th1 th1Var6 = this.J;
                        if (th1Var6 != null) {
                            int i13 = th1.f;
                            th1Var6.a();
                        }
                    }
                    return true;
                }
                if (sh1Var10 != null) {
                    sh1Var10.setText(qo6.M0(2131743115, null));
                    sh1 sh1Var12 = this.K;
                    int i14 = ord.z6;
                    sh1Var12.setTag(Integer.valueOf(i14));
                    qsd.X(this.K, i14, null);
                    th1 th1Var7 = this.J;
                    if (th1Var7 != null) {
                        int i15 = th1.f;
                        th1Var7.a();
                    }
                }
                this.f = str;
                b31 b31Var2 = new b31(this, str, (byte) 20);
                this.h = b31Var2;
                an.i3(b31Var2, 300L);
                return true;
            }
        } else {
            sh1 sh1Var13 = this.K;
            if (sh1Var13 != null) {
                sh1Var13.setText(qo6.M0(2131743103, null));
                sh1 sh1Var14 = this.K;
                int i16 = ord.j7;
                sh1Var14.setTag(Integer.valueOf(i16));
                qsd.X(this.K, i16, null);
                th1 th1Var8 = this.J;
                if (th1Var8 != null) {
                    int i17 = th1.f;
                    th1Var8.a();
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        oh1 oh1Var = this.H;
        if (oh1Var != null) {
            if (!oh1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                an.J3(this.H.a);
            }
        }
    }

    public final TLRPC.User m0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return kq7.w1(i2).b2(Long.valueOf(j));
        }
        return mfe.h(i2).f();
    }

    public final long n0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return mfe.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new aq0(this, str, (Object) tLMethod, (byte) 11), 2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!kq7.g1().getBoolean("view_animations", true)) {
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

    public final void q0(df dfVar, TLRPC.User user) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        kq7.w1(this.currentAccount).q4(arrayList, false);
        at7.b0(this.currentAccount).r1(arrayList, null, false, true);
        mfe.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(df dfVar, TLRPC.TL_error tL_error, ivc ivcVar) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        dl.c0(this.currentAccount, tL_error, this, ivcVar, new Object[0]);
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
        TLRPC.User m0 = m0();
        if (getParentActivity() != null && m0 != null) {
            String p = zfe.p(m0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            df dfVar = new df(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.username = this.r;
            e38 f = e38.f(this.currentAccount);
            int i = kq7.A5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new aq0(this, dfVar, (Object) tLMethod, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            dfVar.setOnCancelListener(new xv0(this, sendRequest, (byte) 1));
            dfVar.show();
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
            if (((cgc) arrayList.get(i)).active) {
                arrayList3.add(((cgc) arrayList.get(i)).username);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.w;
            if (i2 >= arrayList2.size()) {
                break;
            }
            if (((cgc) arrayList2.get(i2)).active) {
                arrayList3.add(((cgc) arrayList2.get(i2)).username);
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
            tLMethod3.bot = kq7.w1(this.currentAccount).s1(j);
            tLMethod3.order = arrayList3;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
        ArrayList<cgc> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        b2.usernames = arrayList4;
        kq7.w1(this.currentAccount).p4(b2, false, true);
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof or5) && i == 0) {
                an.G3(((or5) childAt).getTextView());
            } else if (childAt instanceof th1) {
                an.G3(childAt);
            } else if (childAt instanceof oh1) {
                oh1 oh1Var = (oh1) childAt;
                an.G3(oh1Var.a);
                an.G3(oh1Var.b);
            }
        }
        oz0.APP_ERROR.a();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.v0(int, boolean, boolean):void");
    }

    public final void w0(cgc cgcVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == cgcVar) {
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
