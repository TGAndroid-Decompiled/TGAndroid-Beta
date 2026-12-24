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
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.telegram.tlgen.TLMethod_account_reorderUsernames;
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_bots_reorderUsernames;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fg1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public zf1 E;
    public bg1 F;
    public eg1 G;
    public dg1 H;
    public gxa a;
    public bi9 b;
    public yf1 c;
    public boolean d;
    public int e;
    public String f;
    public f41 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public fg1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int Z(fg1 fg1Var) {
        return fg1Var.currentAccount;
    }

    public static int b0(fg1 fg1Var) {
        return fg1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final boolean c0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        dg1 dg1Var = this.H;
        if (dg1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            dg1Var.setVisibility(i);
            eg1 eg1Var = this.G;
            if (eg1Var != null) {
                int i2 = eg1.f;
                eg1Var.a();
            }
        }
        f41 f41Var = this.h;
        if (f41Var != null) {
            bm.r(f41Var);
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
                        dg1 dg1Var2 = this.H;
                        if (dg1Var2 != null) {
                            dg1Var2.setText(wi6.M0(2131743129, null));
                            dg1 dg1Var3 = this.H;
                            int i4 = p0c.j7;
                            dg1Var3.setTag(Integer.valueOf(i4));
                            r1c.X(this.H, i4, null);
                            eg1 eg1Var2 = this.G;
                            if (eg1Var2 != null) {
                                int i5 = eg1.f;
                                eg1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        dg1 dg1Var4 = this.H;
                        if (dg1Var4 != null) {
                            dg1Var4.setText(wi6.M0(2131743133, null));
                            dg1 dg1Var5 = this.H;
                            int i6 = p0c.j7;
                            dg1Var5.setTag(Integer.valueOf(i6));
                            r1c.X(this.H, i6, null);
                            eg1 eg1Var3 = this.G;
                            if (eg1Var3 != null) {
                                int i7 = eg1.f;
                                eg1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                dg1 dg1Var6 = this.H;
                if (dg1Var6 != null) {
                    dg1Var6.setText(wi6.M0(2131743133, null));
                    dg1 dg1Var7 = this.H;
                    int i8 = p0c.j7;
                    dg1Var7.setTag(Integer.valueOf(i8));
                    r1c.X(this.H, i8, null);
                    eg1 eg1Var4 = this.G;
                    if (eg1Var4 != null) {
                        int i9 = eg1.f;
                        eg1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                dg1 dg1Var8 = this.H;
                if (dg1Var8 != null) {
                    dg1Var8.setText(wi6.M0(2131743132, null));
                    dg1 dg1Var9 = this.H;
                    int i10 = p0c.j7;
                    dg1Var9.setTag(Integer.valueOf(i10));
                    r1c.X(this.H, i10, null);
                    eg1 eg1Var5 = this.G;
                    if (eg1Var5 != null) {
                        int i11 = eg1.f;
                        eg1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = e0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                dg1 dg1Var10 = this.H;
                if (equals) {
                    if (dg1Var10 != null) {
                        dg1Var10.setText(wi6.a0("UsernameAvailable", null, 2131743144, str));
                        dg1 dg1Var11 = this.H;
                        int i12 = p0c.q6;
                        dg1Var11.setTag(Integer.valueOf(i12));
                        r1c.X(this.H, i12, null);
                        eg1 eg1Var6 = this.G;
                        if (eg1Var6 != null) {
                            int i13 = eg1.f;
                            eg1Var6.a();
                        }
                    }
                    return true;
                }
                if (dg1Var10 != null) {
                    dg1Var10.setText(wi6.M0(2131743143, null));
                    dg1 dg1Var12 = this.H;
                    int i14 = p0c.z6;
                    dg1Var12.setTag(Integer.valueOf(i14));
                    r1c.X(this.H, i14, null);
                    eg1 eg1Var7 = this.G;
                    if (eg1Var7 != null) {
                        int i15 = eg1.f;
                        eg1Var7.a();
                    }
                }
                this.f = str;
                f41 f41Var2 = new f41(this, str, (byte) 18);
                this.h = f41Var2;
                bm.h3(f41Var2, 300L);
                return true;
            }
        } else {
            dg1 dg1Var13 = this.H;
            if (dg1Var13 != null) {
                dg1Var13.setText(wi6.M0(2131743131, null));
                dg1 dg1Var14 = this.H;
                int i16 = p0c.j7;
                dg1Var14.setTag(Integer.valueOf(i16));
                r1c.X(this.H, i16, null);
                eg1 eg1Var8 = this.G;
                if (eg1Var8 != null) {
                    int i17 = eg1.f;
                    eg1Var8.a();
                }
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131743151, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(f0()));
        if (Z1 == null) {
            Z1 = e0();
        }
        if (Z1 != null) {
            this.r = null;
            if (Z1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= Z1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = Z1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = Z1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < Z1.usernames.size(); i2++) {
                if (Z1.usernames.get(i2).active) {
                    arrayList.add(Z1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < Z1.usernames.size(); i3++) {
                if (!Z1.usernames.get(i3).active) {
                    arrayList.add(Z1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.b;
        yf1 yf1Var = new yf1(this);
        this.c = yf1Var;
        bi9Var2.setAdapter(yf1Var);
        r1c.J(this.b, p0c.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new m16(new z20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, n6f.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new wf1(this));
        bm.h3(new ys0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        zf1 zf1Var = this.E;
        if (zf1Var != null) {
            if (!zf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                bm.I3(this.E.a);
            }
        }
    }

    public final TLRPC.User e0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return pk7.u1(i2).Z1(Long.valueOf(j));
        }
        return znc.h(i2).f();
    }

    public final long f0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return znc.h(this.currentAccount).e();
    }

    public final void g0(String str) {
        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
        tLMethod_account_checkUsername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_checkUsername, new mo0(this, str, tLMethod_account_checkUsername, (byte) 11), 2);
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(de deVar, TLRPC.User user) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        pk7.u1(this.currentAccount).m4(arrayList, false);
        en7.a0(this.currentAccount).q1(arrayList, null, false, true);
        znc.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(de deVar, TLRPC.TL_error tL_error, TLMethod_account_updateUsername tLMethod_account_updateUsername) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, tLMethod_account_updateUsername, new Object[0]);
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
            String p = moc.p(e0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            de deVar = new de(3, null, getParentActivity());
            TLMethod_account_updateUsername tLMethod_account_updateUsername = new TLMethod_account_updateUsername();
            tLMethod_account_updateUsername.username = this.r;
            xw7 f = xw7.f(this.currentAccount);
            int i = pk7.w5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateUsername, new mo0(this, deVar, tLMethod_account_updateUsername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            deVar.setOnCancelListener(new lu0(this, sendRequest, (byte) 1));
            deVar.show();
        }
    }

    public final void l0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TLMethod_bots_reorderUsernames tLMethod_bots_reorderUsernames;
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
            TLMethod_account_reorderUsernames tLMethod_account_reorderUsernames = new TLMethod_account_reorderUsernames();
            tLMethod_account_reorderUsernames.order = arrayList3;
            tLMethod_bots_reorderUsernames = tLMethod_account_reorderUsernames;
        } else {
            TLMethod_bots_reorderUsernames tLMethod_bots_reorderUsernames2 = new TLMethod_bots_reorderUsernames();
            tLMethod_bots_reorderUsernames2.bot = pk7.u1(this.currentAccount).q1(j);
            tLMethod_bots_reorderUsernames2.order = arrayList3;
            tLMethod_bots_reorderUsernames = tLMethod_bots_reorderUsernames2;
        }
        getConnectionsManager().sendRequest(tLMethod_bots_reorderUsernames, new eh2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(f0()));
        Z1.usernames = arrayList4;
        pk7.u1(this.currentAccount).l4(Z1, false, true);
    }

    public final void m0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof jm5) && i == 0) {
                bm.F3(((jm5) childAt).getTextView());
            } else if (childAt instanceof eg1) {
                bm.F3(childAt);
            } else if (childAt instanceof zf1) {
                zf1 zf1Var = (zf1) childAt;
                bm.F3(zf1Var.a);
                bm.F3(zf1Var.b);
            }
        }
        cy0.APP_ERROR.a();
    }

    public final void n0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg1.n0(int, boolean, boolean):void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pk7.e1().getBoolean("view_animations", true)) {
            d0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            d0(false);
        }
    }

    public final void p0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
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
    public final boolean useSimpleActionBar() {
        return true;
    }
}
