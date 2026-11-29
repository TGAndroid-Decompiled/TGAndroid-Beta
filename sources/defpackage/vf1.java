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
public final class vf1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public pf1 E;
    public rf1 F;
    public uf1 G;
    public tf1 H;
    public hoa a;
    public u99 b;
    public of1 c;
    public boolean d;
    public int e;
    public String f;
    public z31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public vf1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int Z(vf1 vf1Var) {
        return vf1Var.currentAccount;
    }

    public static int b0(vf1 vf1Var) {
        return vf1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final boolean c0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        tf1 tf1Var = this.H;
        if (tf1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            tf1Var.setVisibility(i);
            uf1 uf1Var = this.G;
            if (uf1Var != null) {
                int i2 = uf1.f;
                uf1Var.a();
            }
        }
        z31 z31Var = this.h;
        if (z31Var != null) {
            hm.r(z31Var);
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
                        tf1 tf1Var2 = this.H;
                        if (tf1Var2 != null) {
                            tf1Var2.setText(nd6.M0(2131743275, null));
                            tf1 tf1Var3 = this.H;
                            int i4 = brb.p7;
                            tf1Var3.setTag(Integer.valueOf(i4));
                            asb.X(this.H, i4, null);
                            uf1 uf1Var2 = this.G;
                            if (uf1Var2 != null) {
                                int i5 = uf1.f;
                                uf1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        tf1 tf1Var4 = this.H;
                        if (tf1Var4 != null) {
                            tf1Var4.setText(nd6.M0(2131743279, null));
                            tf1 tf1Var5 = this.H;
                            int i6 = brb.p7;
                            tf1Var5.setTag(Integer.valueOf(i6));
                            asb.X(this.H, i6, null);
                            uf1 uf1Var3 = this.G;
                            if (uf1Var3 != null) {
                                int i7 = uf1.f;
                                uf1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                tf1 tf1Var6 = this.H;
                if (tf1Var6 != null) {
                    tf1Var6.setText(nd6.M0(2131743279, null));
                    tf1 tf1Var7 = this.H;
                    int i8 = brb.p7;
                    tf1Var7.setTag(Integer.valueOf(i8));
                    asb.X(this.H, i8, null);
                    uf1 uf1Var4 = this.G;
                    if (uf1Var4 != null) {
                        int i9 = uf1.f;
                        uf1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                tf1 tf1Var8 = this.H;
                if (tf1Var8 != null) {
                    tf1Var8.setText(nd6.M0(2131743278, null));
                    tf1 tf1Var9 = this.H;
                    int i10 = brb.p7;
                    tf1Var9.setTag(Integer.valueOf(i10));
                    asb.X(this.H, i10, null);
                    uf1 uf1Var5 = this.G;
                    if (uf1Var5 != null) {
                        int i11 = uf1.f;
                        uf1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = e0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                tf1 tf1Var10 = this.H;
                if (equals) {
                    if (tf1Var10 != null) {
                        tf1Var10.setText(nd6.a0("UsernameAvailable", null, 2131743290, str));
                        tf1 tf1Var11 = this.H;
                        int i12 = brb.w6;
                        tf1Var11.setTag(Integer.valueOf(i12));
                        asb.X(this.H, i12, null);
                        uf1 uf1Var6 = this.G;
                        if (uf1Var6 != null) {
                            int i13 = uf1.f;
                            uf1Var6.a();
                        }
                    }
                    return true;
                }
                if (tf1Var10 != null) {
                    tf1Var10.setText(nd6.M0(2131743289, null));
                    tf1 tf1Var12 = this.H;
                    int i14 = brb.F6;
                    tf1Var12.setTag(Integer.valueOf(i14));
                    asb.X(this.H, i14, null);
                    uf1 uf1Var7 = this.G;
                    if (uf1Var7 != null) {
                        int i15 = uf1.f;
                        uf1Var7.a();
                    }
                }
                this.f = str;
                z31 z31Var2 = new z31(this, str, (byte) 18);
                this.h = z31Var2;
                hm.d3(z31Var2, 300L);
                return true;
            }
        } else {
            tf1 tf1Var13 = this.H;
            if (tf1Var13 != null) {
                tf1Var13.setText(nd6.M0(2131743277, null));
                tf1 tf1Var14 = this.H;
                int i16 = brb.p7;
                tf1Var14.setTag(Integer.valueOf(i16));
                asb.X(this.H, i16, null);
                uf1 uf1Var8 = this.G;
                if (uf1Var8 != null) {
                    int i17 = uf1.f;
                    uf1Var8.a();
                }
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131743297, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.u(nd6.M0(2131745642, null));
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(f0()));
        if (Y1 == null) {
            Y1 = e0();
        }
        if (Y1 != null) {
            this.r = null;
            if (Y1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= Y1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = Y1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = Y1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < Y1.usernames.size(); i2++) {
                if (Y1.usernames.get(i2).active) {
                    arrayList.add(Y1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < Y1.usernames.size(); i3++) {
                if (!Y1.usernames.get(i3).active) {
                    arrayList.add(Y1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setLayoutManager(new v66());
        u99 u99Var2 = this.b;
        of1 of1Var = new of1(this);
        this.c = of1Var;
        u99Var2.setAdapter(of1Var);
        asb.J(this.b, brb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new hw5(new r20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, dve.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new mf1(this));
        hm.d3(new vs0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        pf1 pf1Var = this.E;
        if (pf1Var != null) {
            if (!pf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                hm.E3(this.E.a);
            }
        }
    }

    public final TLRPC.User e0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return ye7.t1(i2).Y1(Long.valueOf(j));
        }
        return aec.h(i2).f();
    }

    public final long f0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return aec.h(this.currentAccount).e();
    }

    public final void g0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new fo0(this, str, checkusername, (byte) 11), 2);
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(ie ieVar, TLRPC.User user) {
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ye7.t1(this.currentAccount).k4(arrayList, false);
        nh7.a0(this.currentAccount).n1(arrayList, null, false, true);
        aec.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ie ieVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        jk.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        m0();
    }

    public final void k0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !c0(this.r)) {
            m0();
            return;
        }
        TLRPC.User e0 = e0();
        if (getParentActivity() != null && e0 != null) {
            String p = nec.p(e0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            ie ieVar = new ie(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            op7 f = op7.f(this.currentAccount);
            int i = ye7.t5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new fo0(this, ieVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            ieVar.setOnCancelListener(new gu0(this, sendRequest, (byte) 1));
            ieVar.show();
        }
    }

    public final void l0() {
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
            reorderusernames3.bot = ye7.t1(this.currentAccount).p1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new dg2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(f0()));
        Y1.usernames = arrayList4;
        ye7.t1(this.currentAccount).j4(Y1, false, true);
    }

    public final void m0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof fh5) && i == 0) {
                hm.B3(((fh5) childAt).getTextView());
            } else if (childAt instanceof uf1) {
                hm.B3(childAt);
            } else if (childAt instanceof pf1) {
                pf1 pf1Var = (pf1) childAt;
                hm.B3(pf1Var.a);
                hm.B3(pf1Var.b);
            }
        }
        xx0.APP_ERROR.a();
    }

    public final void n0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf1.n0(int, boolean, boolean):void");
    }

    public final void o0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == tL_username) {
                    n0(i + 4, z, z2);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ye7.f1().getBoolean("view_animations", true)) {
            d0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            d0(false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
