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
public final class ai1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public uh1 H;
    public wh1 I;
    public zh1 J;
    public yh1 K;
    public y4b a;
    public uo9 b;
    public th1 c;
    public boolean d;
    public int e;
    public String f;
    public h31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public ai1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int g0(ai1 ai1Var) {
        return ai1Var.currentAccount;
    }

    public static int i0(ai1 ai1Var) {
        return ai1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131743120, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(m0()));
        if (a2 == null) {
            a2 = l0();
        }
        if (a2 != null) {
            this.r = null;
            if (a2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= a2.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = a2.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = a2.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < a2.usernames.size(); i2++) {
                if (a2.usernames.get(i2).active) {
                    arrayList.add(a2.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < a2.usernames.size(); i3++) {
                if (!a2.usernames.get(i3).active) {
                    arrayList.add(a2.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setLayoutManager(new di6());
        uo9 uo9Var2 = this.b;
        th1 th1Var = new th1(this);
        this.c = th1Var;
        uo9Var2.setAdapter(th1Var);
        n9c.J(this.b, l8c.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new m76(new k40(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, mgf.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new rh1(this));
        cn.h3(new qu0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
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

    public final boolean j0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        yh1 yh1Var = this.K;
        if (yh1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            yh1Var.setVisibility(i);
            zh1 zh1Var = this.J;
            if (zh1Var != null) {
                int i2 = zh1.f;
                zh1Var.a();
            }
        }
        h31 h31Var = this.h;
        if (h31Var != null) {
            cn.r(h31Var);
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
                        yh1 yh1Var2 = this.K;
                        if (yh1Var2 != null) {
                            yh1Var2.setText(xo6.M0(2131743098, null));
                            yh1 yh1Var3 = this.K;
                            int i4 = l8c.j7;
                            yh1Var3.setTag(Integer.valueOf(i4));
                            n9c.X(this.K, i4, null);
                            zh1 zh1Var2 = this.J;
                            if (zh1Var2 != null) {
                                int i5 = zh1.f;
                                zh1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        yh1 yh1Var4 = this.K;
                        if (yh1Var4 != null) {
                            yh1Var4.setText(xo6.M0(2131743102, null));
                            yh1 yh1Var5 = this.K;
                            int i6 = l8c.j7;
                            yh1Var5.setTag(Integer.valueOf(i6));
                            n9c.X(this.K, i6, null);
                            zh1 zh1Var3 = this.J;
                            if (zh1Var3 != null) {
                                int i7 = zh1.f;
                                zh1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                yh1 yh1Var6 = this.K;
                if (yh1Var6 != null) {
                    yh1Var6.setText(xo6.M0(2131743102, null));
                    yh1 yh1Var7 = this.K;
                    int i8 = l8c.j7;
                    yh1Var7.setTag(Integer.valueOf(i8));
                    n9c.X(this.K, i8, null);
                    zh1 zh1Var4 = this.J;
                    if (zh1Var4 != null) {
                        int i9 = zh1.f;
                        zh1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                yh1 yh1Var8 = this.K;
                if (yh1Var8 != null) {
                    yh1Var8.setText(xo6.M0(2131743101, null));
                    yh1 yh1Var9 = this.K;
                    int i10 = l8c.j7;
                    yh1Var9.setTag(Integer.valueOf(i10));
                    n9c.X(this.K, i10, null);
                    zh1 zh1Var5 = this.J;
                    if (zh1Var5 != null) {
                        int i11 = zh1.f;
                        zh1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = l0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                yh1 yh1Var10 = this.K;
                if (equals) {
                    if (yh1Var10 != null) {
                        yh1Var10.setText(xo6.a0("UsernameAvailable", null, 2131743113, str));
                        yh1 yh1Var11 = this.K;
                        int i12 = l8c.q6;
                        yh1Var11.setTag(Integer.valueOf(i12));
                        n9c.X(this.K, i12, null);
                        zh1 zh1Var6 = this.J;
                        if (zh1Var6 != null) {
                            int i13 = zh1.f;
                            zh1Var6.a();
                        }
                    }
                    return true;
                }
                if (yh1Var10 != null) {
                    yh1Var10.setText(xo6.M0(2131743112, null));
                    yh1 yh1Var12 = this.K;
                    int i14 = l8c.z6;
                    yh1Var12.setTag(Integer.valueOf(i14));
                    n9c.X(this.K, i14, null);
                    zh1 zh1Var7 = this.J;
                    if (zh1Var7 != null) {
                        int i15 = zh1.f;
                        zh1Var7.a();
                    }
                }
                this.f = str;
                h31 h31Var2 = new h31(this, str, (byte) 20);
                this.h = h31Var2;
                cn.h3(h31Var2, 300L);
                return true;
            }
        } else {
            yh1 yh1Var13 = this.K;
            if (yh1Var13 != null) {
                yh1Var13.setText(xo6.M0(2131743100, null));
                yh1 yh1Var14 = this.K;
                int i16 = l8c.j7;
                yh1Var14.setTag(Integer.valueOf(i16));
                n9c.X(this.K, i16, null);
                zh1 zh1Var8 = this.J;
                if (zh1Var8 != null) {
                    int i17 = zh1.f;
                    zh1Var8.a();
                }
            }
        }
        return false;
    }

    public final void k0(boolean z) {
        uh1 uh1Var = this.H;
        if (uh1Var != null) {
            if (!uh1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                cn.I3(this.H.a);
            }
        }
    }

    public final TLRPC.User l0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return pq7.v1(i2).a2(Long.valueOf(j));
        }
        return hwc.h(i2).f();
    }

    public final long m0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return hwc.h(this.currentAccount).e();
    }

    public final void n0(String str) {
        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
        tLMethod_account_checkUsername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_checkUsername, new eq0(this, str, tLMethod_account_checkUsername, (byte) 11), 2);
    }

    public final void o0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pq7.f1().getBoolean("view_animations", true)) {
            k0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            k0(false);
        }
    }

    public final void p0(ef efVar, TLRPC.User user) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        pq7.v1(this.currentAccount).o4(arrayList, false);
        et7.a0(this.currentAccount).q1(arrayList, null, false, true);
        hwc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void q0(ef efVar, TLRPC.TL_error tL_error, TLMethod_account_updateUsername tLMethod_account_updateUsername) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_updateUsername, new Object[0]);
        t0();
    }

    public final void r0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !j0(this.r)) {
            t0();
            return;
        }
        TLRPC.User l0 = l0();
        if (getParentActivity() != null && l0 != null) {
            String p = uwc.p(l0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            ef efVar = new ef(3, null, getParentActivity());
            TLMethod_account_updateUsername tLMethod_account_updateUsername = new TLMethod_account_updateUsername();
            tLMethod_account_updateUsername.username = this.r;
            j38 f = j38.f(this.currentAccount);
            int i = pq7.A5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateUsername, new eq0(this, efVar, tLMethod_account_updateUsername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            efVar.setOnCancelListener(new cw0(this, sendRequest, (byte) 1));
            efVar.show();
        }
    }

    public final void s0() {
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
            tLMethod_bots_reorderUsernames2.bot = pq7.v1(this.currentAccount).r1(j);
            tLMethod_bots_reorderUsernames2.order = arrayList3;
            tLMethod_bots_reorderUsernames = tLMethod_bots_reorderUsernames2;
        }
        getConnectionsManager().sendRequest(tLMethod_bots_reorderUsernames, new lj2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(m0()));
        a2.usernames = arrayList4;
        pq7.v1(this.currentAccount).n4(a2, false, true);
    }

    public final void t0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof xr5) && i == 0) {
                cn.F3(((xr5) childAt).getTextView());
            } else if (childAt instanceof zh1) {
                cn.F3(childAt);
            } else if (childAt instanceof uh1) {
                uh1 uh1Var = (uh1) childAt;
                cn.F3(uh1Var.a);
                cn.F3(uh1Var.b);
            }
        }
        tz0.APP_ERROR.a();
    }

    public final void u0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai1.u0(int, boolean, boolean):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == tL_username) {
                    u0(i + 4, z, z2);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }
}
