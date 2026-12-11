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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eg1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public yf1 E;
    public ag1 F;
    public dg1 G;
    public cg1 H;
    public tta a;
    public ye9 b;
    public xf1 c;
    public boolean d;
    public int e;
    public String f;
    public i41 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public eg1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int a0(eg1 eg1Var) {
        return eg1Var.currentAccount;
    }

    public static int c0(eg1 eg1Var) {
        return eg1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131743248, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 20));
        this.a = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(g0()));
        if (X1 == null) {
            X1 = f0();
        }
        if (X1 != null) {
            this.r = null;
            if (X1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= X1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = X1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = X1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < X1.usernames.size(); i2++) {
                if (X1.usernames.get(i2).active) {
                    arrayList.add(X1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < X1.usernames.size(); i3++) {
                if (!X1.usernames.get(i3).active) {
                    arrayList.add(X1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.b;
        xf1 xf1Var = new xf1(this);
        this.c = xf1Var;
        ye9Var2.setAdapter(xf1Var);
        hxb.J(this.b, jwb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new a06(new z20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, b1f.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new r8((byte) 21));
        this.b.setOnItemClickListener(new vf1(this));
        am.g3(new ct0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final boolean d0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        cg1 cg1Var = this.H;
        if (cg1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            cg1Var.setVisibility(i);
            dg1 dg1Var = this.G;
            if (dg1Var != null) {
                int i2 = dg1.f;
                dg1Var.a();
            }
        }
        i41 i41Var = this.h;
        if (i41Var != null) {
            am.r(i41Var);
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
                        cg1 cg1Var2 = this.H;
                        if (cg1Var2 != null) {
                            cg1Var2.setText(jh6.M0(2131743226, null));
                            cg1 cg1Var3 = this.H;
                            int i4 = jwb.p7;
                            cg1Var3.setTag(Integer.valueOf(i4));
                            hxb.X(this.H, i4, null);
                            dg1 dg1Var2 = this.G;
                            if (dg1Var2 != null) {
                                int i5 = dg1.f;
                                dg1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        cg1 cg1Var4 = this.H;
                        if (cg1Var4 != null) {
                            cg1Var4.setText(jh6.M0(2131743230, null));
                            cg1 cg1Var5 = this.H;
                            int i6 = jwb.p7;
                            cg1Var5.setTag(Integer.valueOf(i6));
                            hxb.X(this.H, i6, null);
                            dg1 dg1Var3 = this.G;
                            if (dg1Var3 != null) {
                                int i7 = dg1.f;
                                dg1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                cg1 cg1Var6 = this.H;
                if (cg1Var6 != null) {
                    cg1Var6.setText(jh6.M0(2131743230, null));
                    cg1 cg1Var7 = this.H;
                    int i8 = jwb.p7;
                    cg1Var7.setTag(Integer.valueOf(i8));
                    hxb.X(this.H, i8, null);
                    dg1 dg1Var4 = this.G;
                    if (dg1Var4 != null) {
                        int i9 = dg1.f;
                        dg1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                cg1 cg1Var8 = this.H;
                if (cg1Var8 != null) {
                    cg1Var8.setText(jh6.M0(2131743229, null));
                    cg1 cg1Var9 = this.H;
                    int i10 = jwb.p7;
                    cg1Var9.setTag(Integer.valueOf(i10));
                    hxb.X(this.H, i10, null);
                    dg1 dg1Var5 = this.G;
                    if (dg1Var5 != null) {
                        int i11 = dg1.f;
                        dg1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = f0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                cg1 cg1Var10 = this.H;
                if (equals) {
                    if (cg1Var10 != null) {
                        cg1Var10.setText(jh6.a0("UsernameAvailable", null, 2131743241, str));
                        cg1 cg1Var11 = this.H;
                        int i12 = jwb.w6;
                        cg1Var11.setTag(Integer.valueOf(i12));
                        hxb.X(this.H, i12, null);
                        dg1 dg1Var6 = this.G;
                        if (dg1Var6 != null) {
                            int i13 = dg1.f;
                            dg1Var6.a();
                        }
                    }
                    return true;
                }
                if (cg1Var10 != null) {
                    cg1Var10.setText(jh6.M0(2131743240, null));
                    cg1 cg1Var12 = this.H;
                    int i14 = jwb.F6;
                    cg1Var12.setTag(Integer.valueOf(i14));
                    hxb.X(this.H, i14, null);
                    dg1 dg1Var7 = this.G;
                    if (dg1Var7 != null) {
                        int i15 = dg1.f;
                        dg1Var7.a();
                    }
                }
                this.f = str;
                i41 i41Var2 = new i41(this, str, (byte) 18);
                this.h = i41Var2;
                am.g3(i41Var2, 300L);
                return true;
            }
        } else {
            cg1 cg1Var13 = this.H;
            if (cg1Var13 != null) {
                cg1Var13.setText(jh6.M0(2131743228, null));
                cg1 cg1Var14 = this.H;
                int i16 = jwb.p7;
                cg1Var14.setTag(Integer.valueOf(i16));
                hxb.X(this.H, i16, null);
                dg1 dg1Var8 = this.G;
                if (dg1Var8 != null) {
                    int i17 = dg1.f;
                    dg1Var8.a();
                }
            }
        }
        return false;
    }

    public final void e0(boolean z) {
        yf1 yf1Var = this.E;
        if (yf1Var != null) {
            if (!yf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                am.H3(this.E.a);
            }
        }
    }

    public final TLRPC.User f0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return li7.s1(i2).X1(Long.valueOf(j));
        }
        return djc.h(i2).f();
    }

    public final long g0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return djc.h(this.currentAccount).e();
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new oo0(this, str, checkusername, (byte) 11), 2);
    }

    public final void i0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ce ceVar, TLRPC.User user) {
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        li7.s1(this.currentAccount).k4(arrayList, false);
        zk7.a0(this.currentAccount).o1(arrayList, null, false, true);
        djc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void k0(ce ceVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        ck.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        n0();
    }

    public final void l0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !d0(this.r)) {
            n0();
            return;
        }
        TLRPC.User f0 = f0();
        if (getParentActivity() != null && f0 != null) {
            String p = rjc.p(f0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            ce ceVar = new ce(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            ru7 f = ru7.f(this.currentAccount);
            int i = li7.w5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new oo0(this, ceVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            ceVar.setOnCancelListener(new pu0(this, sendRequest, (byte) 1));
            ceVar.show();
        }
    }

    public final void m0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TL_bots.reorderUsernames reorderusernames;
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
            if (((TLRPC.TL_username) arrayList.get(i)).active) {
                arrayList3.add(((TLRPC.TL_username) arrayList.get(i)).username);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.w;
            if (i2 >= arrayList2.size()) {
                break;
            }
            if (((TLRPC.TL_username) arrayList2.get(i2)).active) {
                arrayList3.add(((TLRPC.TL_username) arrayList2.get(i2)).username);
            }
            i2++;
        }
        long j = this.y;
        if (j == 0) {
            TL_account.reorderUsernames reorderusernames2 = new TL_account.reorderUsernames();
            reorderusernames2.order = arrayList3;
            reorderusernames = reorderusernames2;
        } else {
            TL_bots.reorderUsernames reorderusernames3 = new TL_bots.reorderUsernames();
            reorderusernames3.bot = li7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new vg2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(g0()));
        X1.usernames = arrayList4;
        li7.s1(this.currentAccount).j4(X1, false, true);
    }

    public final void n0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof yk5) && i == 0) {
                am.E3(((yk5) childAt).getTextView());
            } else if (childAt instanceof dg1) {
                am.E3(childAt);
            } else if (childAt instanceof yf1) {
                yf1 yf1Var = (yf1) childAt;
                am.E3(yf1Var.a);
                am.E3(yf1Var.b);
            }
        }
        gy0.APP_ERROR.a();
    }

    public final void o0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg1.o0(int, boolean, boolean):void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!li7.e1().getBoolean("view_animations", true)) {
            e0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            e0(false);
        }
    }

    public final void p0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == tL_username) {
                    o0(i + 4, z, z2);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
