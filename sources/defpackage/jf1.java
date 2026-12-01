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
public final class jf1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public df1 E;
    public ff1 F;
    public if1 G;
    public hf1 H;
    public oqa a;
    public ub9 b;
    public cf1 c;
    public boolean d;
    public int e;
    public String f;
    public l31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public jf1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int Z(jf1 jf1Var) {
        return jf1Var.currentAccount;
    }

    public static int b0(jf1 jf1Var) {
        return jf1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final boolean c0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        hf1 hf1Var = this.H;
        if (hf1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            hf1Var.setVisibility(i);
            if1 if1Var = this.G;
            if (if1Var != null) {
                int i2 = if1.f;
                if1Var.a();
            }
        }
        l31 l31Var = this.h;
        if (l31Var != null) {
            gl.r(l31Var);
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
                        hf1 hf1Var2 = this.H;
                        if (hf1Var2 != null) {
                            hf1Var2.setText(ue6.M0(2131743297, null));
                            hf1 hf1Var3 = this.H;
                            int i4 = etb.p7;
                            hf1Var3.setTag(Integer.valueOf(i4));
                            cub.X(this.H, i4, null);
                            if1 if1Var2 = this.G;
                            if (if1Var2 != null) {
                                int i5 = if1.f;
                                if1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        hf1 hf1Var4 = this.H;
                        if (hf1Var4 != null) {
                            hf1Var4.setText(ue6.M0(2131743301, null));
                            hf1 hf1Var5 = this.H;
                            int i6 = etb.p7;
                            hf1Var5.setTag(Integer.valueOf(i6));
                            cub.X(this.H, i6, null);
                            if1 if1Var3 = this.G;
                            if (if1Var3 != null) {
                                int i7 = if1.f;
                                if1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                hf1 hf1Var6 = this.H;
                if (hf1Var6 != null) {
                    hf1Var6.setText(ue6.M0(2131743301, null));
                    hf1 hf1Var7 = this.H;
                    int i8 = etb.p7;
                    hf1Var7.setTag(Integer.valueOf(i8));
                    cub.X(this.H, i8, null);
                    if1 if1Var4 = this.G;
                    if (if1Var4 != null) {
                        int i9 = if1.f;
                        if1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                hf1 hf1Var8 = this.H;
                if (hf1Var8 != null) {
                    hf1Var8.setText(ue6.M0(2131743300, null));
                    hf1 hf1Var9 = this.H;
                    int i10 = etb.p7;
                    hf1Var9.setTag(Integer.valueOf(i10));
                    cub.X(this.H, i10, null);
                    if1 if1Var5 = this.G;
                    if (if1Var5 != null) {
                        int i11 = if1.f;
                        if1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = e0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                hf1 hf1Var10 = this.H;
                if (equals) {
                    if (hf1Var10 != null) {
                        hf1Var10.setText(ue6.a0("UsernameAvailable", null, 2131743312, str));
                        hf1 hf1Var11 = this.H;
                        int i12 = etb.w6;
                        hf1Var11.setTag(Integer.valueOf(i12));
                        cub.X(this.H, i12, null);
                        if1 if1Var6 = this.G;
                        if (if1Var6 != null) {
                            int i13 = if1.f;
                            if1Var6.a();
                        }
                    }
                    return true;
                }
                if (hf1Var10 != null) {
                    hf1Var10.setText(ue6.M0(2131743311, null));
                    hf1 hf1Var12 = this.H;
                    int i14 = etb.F6;
                    hf1Var12.setTag(Integer.valueOf(i14));
                    cub.X(this.H, i14, null);
                    if1 if1Var7 = this.G;
                    if (if1Var7 != null) {
                        int i15 = if1.f;
                        if1Var7.a();
                    }
                }
                this.f = str;
                l31 l31Var2 = new l31(this, str, (byte) 17);
                this.h = l31Var2;
                gl.e3(l31Var2, 300L);
                return true;
            }
        } else {
            hf1 hf1Var13 = this.H;
            if (hf1Var13 != null) {
                hf1Var13.setText(ue6.M0(2131743299, null));
                hf1 hf1Var14 = this.H;
                int i16 = etb.p7;
                hf1Var14.setTag(Integer.valueOf(i16));
                cub.X(this.H, i16, null);
                if1 if1Var8 = this.G;
                if (if1Var8 != null) {
                    int i17 = if1.f;
                    if1Var8.a();
                }
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131743319, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(f0()));
        if (X1 == null) {
            X1 = e0();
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
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setLayoutManager(new a86());
        ub9 ub9Var2 = this.b;
        cf1 cf1Var = new cf1(this);
        this.c = cf1Var;
        ub9Var2.setAdapter(cf1Var);
        cub.J(this.b, etb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new nx5(new c20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, vxe.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new af1(this));
        gl.e3(new gs0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        df1 df1Var = this.E;
        if (df1Var != null) {
            if (!df1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                gl.F3(this.E.a);
            }
        }
    }

    public final TLRPC.User e0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return fg7.s1(i2).X1(Long.valueOf(j));
        }
        return dgc.h(i2).f();
    }

    public final long f0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return dgc.h(this.currentAccount).e();
    }

    public final void g0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new qn0(this, str, checkusername, (byte) 11), 2);
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(hd hdVar, TLRPC.User user) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        fg7.s1(this.currentAccount).j4(arrayList, false);
        vi7.a0(this.currentAccount).n1(arrayList, null, false, true);
        dgc.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(hd hdVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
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
            String p = rgc.p(e0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            hd hdVar = new hd(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            or7 f = or7.f(this.currentAccount);
            int i = fg7.s5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new qn0(this, hdVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            hdVar.setOnCancelListener(new st0(this, sendRequest, (byte) 1));
            hdVar.show();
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
            reorderusernames3.bot = fg7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new ag2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(f0()));
        X1.usernames = arrayList4;
        fg7.s1(this.currentAccount).i4(X1, false, true);
    }

    public final void m0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof li5) && i == 0) {
                gl.C3(((li5) childAt).getTextView());
            } else if (childAt instanceof if1) {
                gl.C3(childAt);
            } else if (childAt instanceof df1) {
                df1 df1Var = (df1) childAt;
                gl.C3(df1Var.a);
                gl.C3(df1Var.b);
            }
        }
        jx0.APP_ERROR.a();
    }

    public final void n0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf1.n0(int, boolean, boolean):void");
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
        if (!fg7.e1().getBoolean("view_animations", true)) {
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
