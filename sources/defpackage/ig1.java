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
public final class ig1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public cg1 E;
    public eg1 F;
    public hg1 G;
    public gg1 H;
    public eva a;
    public dg9 b;
    public bg1 c;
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

    public ig1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int a0(ig1 ig1Var) {
        return ig1Var.currentAccount;
    }

    public static int c0(ig1 ig1Var) {
        return ig1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131743232, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(g0()));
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
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.b;
        bg1 bg1Var = new bg1(this);
        this.c = bg1Var;
        dg9Var2.setAdapter(bg1Var);
        ezb.J(this.b, cyb.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new y06(new z20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, h3f.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new zf1(this));
        bm.g3(new ct0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final boolean d0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        gg1 gg1Var = this.H;
        if (gg1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            gg1Var.setVisibility(i);
            hg1 hg1Var = this.G;
            if (hg1Var != null) {
                int i2 = hg1.f;
                hg1Var.a();
            }
        }
        i41 i41Var = this.h;
        if (i41Var != null) {
            bm.r(i41Var);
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
                        gg1 gg1Var2 = this.H;
                        if (gg1Var2 != null) {
                            gg1Var2.setText(hi6.M0(2131743210, null));
                            gg1 gg1Var3 = this.H;
                            int i4 = cyb.j7;
                            gg1Var3.setTag(Integer.valueOf(i4));
                            ezb.X(this.H, i4, null);
                            hg1 hg1Var2 = this.G;
                            if (hg1Var2 != null) {
                                int i5 = hg1.f;
                                hg1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        gg1 gg1Var4 = this.H;
                        if (gg1Var4 != null) {
                            gg1Var4.setText(hi6.M0(2131743214, null));
                            gg1 gg1Var5 = this.H;
                            int i6 = cyb.j7;
                            gg1Var5.setTag(Integer.valueOf(i6));
                            ezb.X(this.H, i6, null);
                            hg1 hg1Var3 = this.G;
                            if (hg1Var3 != null) {
                                int i7 = hg1.f;
                                hg1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                gg1 gg1Var6 = this.H;
                if (gg1Var6 != null) {
                    gg1Var6.setText(hi6.M0(2131743214, null));
                    gg1 gg1Var7 = this.H;
                    int i8 = cyb.j7;
                    gg1Var7.setTag(Integer.valueOf(i8));
                    ezb.X(this.H, i8, null);
                    hg1 hg1Var4 = this.G;
                    if (hg1Var4 != null) {
                        int i9 = hg1.f;
                        hg1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                gg1 gg1Var8 = this.H;
                if (gg1Var8 != null) {
                    gg1Var8.setText(hi6.M0(2131743213, null));
                    gg1 gg1Var9 = this.H;
                    int i10 = cyb.j7;
                    gg1Var9.setTag(Integer.valueOf(i10));
                    ezb.X(this.H, i10, null);
                    hg1 hg1Var5 = this.G;
                    if (hg1Var5 != null) {
                        int i11 = hg1.f;
                        hg1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = f0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                gg1 gg1Var10 = this.H;
                if (equals) {
                    if (gg1Var10 != null) {
                        gg1Var10.setText(hi6.a0("UsernameAvailable", null, 2131743225, str));
                        gg1 gg1Var11 = this.H;
                        int i12 = cyb.q6;
                        gg1Var11.setTag(Integer.valueOf(i12));
                        ezb.X(this.H, i12, null);
                        hg1 hg1Var6 = this.G;
                        if (hg1Var6 != null) {
                            int i13 = hg1.f;
                            hg1Var6.a();
                        }
                    }
                    return true;
                }
                if (gg1Var10 != null) {
                    gg1Var10.setText(hi6.M0(2131743224, null));
                    gg1 gg1Var12 = this.H;
                    int i14 = cyb.z6;
                    gg1Var12.setTag(Integer.valueOf(i14));
                    ezb.X(this.H, i14, null);
                    hg1 hg1Var7 = this.G;
                    if (hg1Var7 != null) {
                        int i15 = hg1.f;
                        hg1Var7.a();
                    }
                }
                this.f = str;
                i41 i41Var2 = new i41(this, str, (byte) 18);
                this.h = i41Var2;
                bm.g3(i41Var2, 300L);
                return true;
            }
        } else {
            gg1 gg1Var13 = this.H;
            if (gg1Var13 != null) {
                gg1Var13.setText(hi6.M0(2131743212, null));
                gg1 gg1Var14 = this.H;
                int i16 = cyb.j7;
                gg1Var14.setTag(Integer.valueOf(i16));
                ezb.X(this.H, i16, null);
                hg1 hg1Var8 = this.G;
                if (hg1Var8 != null) {
                    int i17 = hg1.f;
                    hg1Var8.a();
                }
            }
        }
        return false;
    }

    public final void e0(boolean z) {
        cg1 cg1Var = this.E;
        if (cg1Var != null) {
            if (!cg1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                bm.H3(this.E.a);
            }
        }
    }

    public final TLRPC.User f0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return lj7.s1(i2).X1(Long.valueOf(j));
        }
        return dlc.h(i2).f();
    }

    public final long g0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return dlc.h(this.currentAccount).e();
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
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

    public final void j0(de deVar, TLRPC.User user) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        lj7.s1(this.currentAccount).k4(arrayList, false);
        zl7.a0(this.currentAccount).q1(arrayList, null, false, true);
        dlc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void k0(de deVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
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
            String p = rlc.p(f0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            de deVar = new de(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            rv7 f = rv7.f(this.currentAccount);
            int i = lj7.w5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new oo0(this, deVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            deVar.setOnCancelListener(new pu0(this, sendRequest, (byte) 1));
            deVar.show();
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
            reorderusernames3.bot = lj7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new eh2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(g0()));
        X1.usernames = arrayList4;
        lj7.s1(this.currentAccount).j4(X1, false, true);
    }

    public final void n0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof vl5) && i == 0) {
                bm.E3(((vl5) childAt).getTextView());
            } else if (childAt instanceof hg1) {
                bm.E3(childAt);
            } else if (childAt instanceof cg1) {
                cg1 cg1Var = (cg1) childAt;
                bm.E3(cg1Var.a);
                bm.E3(cg1Var.b);
            }
        }
        gy0.APP_ERROR.a();
    }

    public final void o0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig1.o0(int, boolean, boolean):void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!lj7.e1().getBoolean("view_animations", true)) {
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
