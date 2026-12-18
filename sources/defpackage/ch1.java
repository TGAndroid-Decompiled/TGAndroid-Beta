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
public final class ch1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public wg1 H;
    public yg1 I;
    public bh1 J;
    public ah1 K;
    public c3b a;
    public bn9 b;
    public vg1 c;
    public boolean d;
    public int e;
    public String f;
    public m21 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public ch1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int g0(ch1 ch1Var) {
        return ch1Var.currentAccount;
    }

    public static int i0(ch1 ch1Var) {
        return ch1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131743196, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(m0()));
        if (X1 == null) {
            X1 = l0();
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
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.b;
        vg1 vg1Var = new vg1(this);
        this.c = vg1Var;
        bn9Var2.setAdapter(vg1Var);
        m7c.J(this.b, j6c.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new e66(new j30(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, zdf.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new tg1(this));
        cm.g3(new rt0(this, (byte) 24), 40L);
        return this.fragmentView;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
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
        ah1 ah1Var = this.K;
        if (ah1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            ah1Var.setVisibility(i);
            bh1 bh1Var = this.J;
            if (bh1Var != null) {
                int i2 = bh1.f;
                bh1Var.a();
            }
        }
        m21 m21Var = this.h;
        if (m21Var != null) {
            cm.r(m21Var);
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
                        ah1 ah1Var2 = this.K;
                        if (ah1Var2 != null) {
                            ah1Var2.setText(on6.M0(2131743174, null));
                            ah1 ah1Var3 = this.K;
                            int i4 = j6c.j7;
                            ah1Var3.setTag(Integer.valueOf(i4));
                            m7c.X(this.K, i4, null);
                            bh1 bh1Var2 = this.J;
                            if (bh1Var2 != null) {
                                int i5 = bh1.f;
                                bh1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        ah1 ah1Var4 = this.K;
                        if (ah1Var4 != null) {
                            ah1Var4.setText(on6.M0(2131743178, null));
                            ah1 ah1Var5 = this.K;
                            int i6 = j6c.j7;
                            ah1Var5.setTag(Integer.valueOf(i6));
                            m7c.X(this.K, i6, null);
                            bh1 bh1Var3 = this.J;
                            if (bh1Var3 != null) {
                                int i7 = bh1.f;
                                bh1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                ah1 ah1Var6 = this.K;
                if (ah1Var6 != null) {
                    ah1Var6.setText(on6.M0(2131743178, null));
                    ah1 ah1Var7 = this.K;
                    int i8 = j6c.j7;
                    ah1Var7.setTag(Integer.valueOf(i8));
                    m7c.X(this.K, i8, null);
                    bh1 bh1Var4 = this.J;
                    if (bh1Var4 != null) {
                        int i9 = bh1.f;
                        bh1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                ah1 ah1Var8 = this.K;
                if (ah1Var8 != null) {
                    ah1Var8.setText(on6.M0(2131743177, null));
                    ah1 ah1Var9 = this.K;
                    int i10 = j6c.j7;
                    ah1Var9.setTag(Integer.valueOf(i10));
                    m7c.X(this.K, i10, null);
                    bh1 bh1Var5 = this.J;
                    if (bh1Var5 != null) {
                        int i11 = bh1.f;
                        bh1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = l0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                ah1 ah1Var10 = this.K;
                if (equals) {
                    if (ah1Var10 != null) {
                        ah1Var10.setText(on6.a0("UsernameAvailable", null, 2131743189, str));
                        ah1 ah1Var11 = this.K;
                        int i12 = j6c.q6;
                        ah1Var11.setTag(Integer.valueOf(i12));
                        m7c.X(this.K, i12, null);
                        bh1 bh1Var6 = this.J;
                        if (bh1Var6 != null) {
                            int i13 = bh1.f;
                            bh1Var6.a();
                        }
                    }
                    return true;
                }
                if (ah1Var10 != null) {
                    ah1Var10.setText(on6.M0(2131743188, null));
                    ah1 ah1Var12 = this.K;
                    int i14 = j6c.z6;
                    ah1Var12.setTag(Integer.valueOf(i14));
                    m7c.X(this.K, i14, null);
                    bh1 bh1Var7 = this.J;
                    if (bh1Var7 != null) {
                        int i15 = bh1.f;
                        bh1Var7.a();
                    }
                }
                this.f = str;
                m21 m21Var2 = new m21(this, str, (byte) 19);
                this.h = m21Var2;
                cm.g3(m21Var2, 300L);
                return true;
            }
        } else {
            ah1 ah1Var13 = this.K;
            if (ah1Var13 != null) {
                ah1Var13.setText(on6.M0(2131743176, null));
                ah1 ah1Var14 = this.K;
                int i16 = j6c.j7;
                ah1Var14.setTag(Integer.valueOf(i16));
                m7c.X(this.K, i16, null);
                bh1 bh1Var8 = this.J;
                if (bh1Var8 != null) {
                    int i17 = bh1.f;
                    bh1Var8.a();
                }
            }
        }
        return false;
    }

    public final void k0(boolean z) {
        wg1 wg1Var = this.H;
        if (wg1Var != null) {
            if (!wg1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                cm.H3(this.H.a);
            }
        }
    }

    public final TLRPC.User l0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return ep7.s1(i2).X1(Long.valueOf(j));
        }
        return ztc.h(i2).f();
    }

    public final long m0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return ztc.h(this.currentAccount).e();
    }

    public final void n0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new ep0(this, str, checkusername, (byte) 11), 2);
    }

    public final void o0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ep7.e1().getBoolean("view_animations", true)) {
            k0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            k0(false);
        }
    }

    public final void p0(ee eeVar, TLRPC.User user) {
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ep7.s1(this.currentAccount).k4(arrayList, false);
        sr7.a0(this.currentAccount).q1(arrayList, null, false, true);
        ztc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void q0(ee eeVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        ek.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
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
            String p = muc.p(l0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            ee eeVar = new ee(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            v18 f = v18.f(this.currentAccount);
            int i = ep7.z5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new ep0(this, eeVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            eeVar.setOnCancelListener(new dv0(this, sendRequest, (byte) 1));
            eeVar.show();
        }
    }

    public final void s0() {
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
            reorderusernames3.bot = ep7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new hi2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(m0()));
        X1.usernames = arrayList4;
        ep7.s1(this.currentAccount).j4(X1, false, true);
    }

    public final void t0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof qq5) && i == 0) {
                cm.E3(((qq5) childAt).getTextView());
            } else if (childAt instanceof bh1) {
                cm.E3(childAt);
            } else if (childAt instanceof wg1) {
                wg1 wg1Var = (wg1) childAt;
                cm.E3(wg1Var.a);
                cm.E3(wg1Var.b);
            }
        }
        uy0.APP_ERROR.a();
    }

    public final void u0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch1.u0(int, boolean, boolean):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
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
