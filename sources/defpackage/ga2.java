package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class ga2 extends e implements ss7 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public w86 K;
    public rre L;
    public hse M;
    public iga N;
    public fa2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public uf1 S;
    public final ArrayList T;
    public LinearLayout U;
    public xi5 V;
    public vre W;
    public hse X;
    public ea2 Y;
    public boolean Z;
    public ba2 a;
    public boolean a0;
    public n7 b;
    public iqb b0;
    public EditTextBoldCursor c;
    public lqb c0;
    public hse d;
    public long d0;
    public xi5 e;
    public boolean e0;
    public xi5 f;
    public boolean f0;
    public boolean g0;
    public ca2 h;
    public boolean h0;
    public iga i0;
    public final ArrayList j0;
    public fe6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public ay1 n0;
    public boolean o0;
    public kxb p0;
    public boolean q0;
    public soa r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public qw5 t0;
    public boolean u0;
    public final w92 v0;
    public g79 w;
    public Boolean w0;
    public g79 x;
    public boolean x0;
    public LinearLayout y;

    public ga2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new w92(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static wue e0(ga2 ga2Var) {
        return ga2Var.resourceProvider;
    }

    public static boolean l0(iqb iqbVar) {
        ArrayList<sad> arrayList;
        if (iqbVar != null && (arrayList = iqbVar.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                sad sadVar = arrayList.get(i);
                i++;
                sad sadVar2 = sadVar;
                if (sadVar2 != null && !sadVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.q6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new aa2(this, context, (byte) 0));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        }
        this.n = new t1(context, (byte) 12);
        this.a = new ba2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, g2i.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(rf6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(rf6.M0(2131743343, null));
        } else {
            boolean z4 = this.e0;
            poa poaVar = this.simpleActionBar;
            if (z4) {
                poaVar.setTitle(rf6.M0(2131752222, null));
            } else {
                poaVar.setTitle(rf6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, g2i.o(-1, -2));
        xi5 xi5Var = new xi5(context, 23);
        this.f = xi5Var;
        xi5Var.setHeight(46);
        boolean z5 = this.e0;
        xi5 xi5Var2 = this.f;
        if (z5) {
            xi5Var2.setText(rf6.M0(2131752200, null));
        } else {
            xi5Var2.setText(rf6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        g79 g79Var = new g79(context, false);
        this.x = g79Var;
        if (this.e0) {
            g79Var.b(rf6.M0(2131752258, null), rf6.M0(2131752257, null), false, this.Z);
        } else {
            g79Var.b(rf6.M0(2131748247, null), rf6.M0(2131748246, null), false, this.Z);
        }
        this.s.addView(this.x, g2i.o(-1, -2));
        this.x.setOnClickListener(new z92(this, (byte) 1));
        g79 g79Var2 = new g79(context, false);
        this.w = g79Var2;
        if (this.e0) {
            g79Var2.b(rf6.M0(2131752247, null), rf6.M0(2131752244, null), false, !this.Z);
        } else {
            g79Var2.b(rf6.M0(2131748244, null), rf6.M0(2131748243, null), false, !this.Z);
        }
        this.s.addView(this.w, g2i.o(-1, -2));
        this.w.setOnClickListener(new z92(this, (byte) 2));
        iga igaVar = new iga(context, (dd8) null);
        this.N = igaVar;
        this.n.addView(igaVar, g2i.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, g2i.o(-1, -2));
        xi5 xi5Var3 = new xi5(context, 23);
        this.e = xi5Var3;
        this.H.addView(xi5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, g2i.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = ave.B6;
        bwe.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = ave.A6;
        bwe.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, g2i.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        bwe.D(this.b, i4, null);
        bwe.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(rf6.M0(2131752190, null));
        bwe.v(this.b, i5, null);
        this.b.setCursorSize(pm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, g2i.o(-1, 36));
        this.b.addTextChangedListener(new u(this, (byte) 15));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, g2i.o(-1, -2));
        w86 w86Var = new w86(context, this, null, true, gd2.T(this.b0));
        this.K = w86Var;
        w86Var.setDelegate(new e17(this, context, false, (byte) 17));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        ca2 ca2Var = new ca2(this, context, this.resourceProvider);
        this.h = ca2Var;
        ca2Var.setBottomPadding(6);
        this.n.addView(this.h, g2i.o(-2, -2));
        hse hseVar = new hse(12, this.resourceProvider, context);
        this.d = hseVar;
        hseVar.setImportantForAccessibility(1);
        this.n.addView(this.d, g2i.o(-1, -2));
        fe6 fe6Var = new fe6(context);
        this.k0 = fe6Var;
        this.n.addView(fe6Var, g2i.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, g2i.o(-1, -2));
        iga igaVar2 = new iga(context, (dd8) null);
        this.i0 = igaVar2;
        this.n.addView(igaVar2, g2i.o(-1, -2));
        t1 t1Var = this.n;
        fa2 fa2Var = new fa2(this, context);
        this.O = fa2Var;
        t1Var.addView(fa2Var, g2i.o(-1, -2));
        fa2 fa2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        fa2Var2.setVisibility(i);
        rre rreVar = new rre(context);
        this.L = rreVar;
        rreVar.o(2131232219, rf6.M0(2131748301, null), false);
        this.L.setOnClickListener(new z92(this, (byte) 3));
        this.n.addView(this.L, g2i.o(-1, -2));
        hse hseVar2 = new hse(12, this.resourceProvider, context);
        this.M = hseVar2;
        this.n.addView(hseVar2, g2i.o(-1, -2));
        ea2 ea2Var = new ea2(this, context, this.b0, context, (byte) 0);
        this.Y = ea2Var;
        lqb lqbVar = this.c0;
        if (lqbVar != null && lqbVar.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        ea2Var.c(z);
        ea2 ea2Var2 = this.Y;
        lqb lqbVar2 = this.c0;
        hse hseVar3 = ea2Var2.e;
        boolean V = gd2.V(ea2Var2.n);
        boolean t0 = gd2.t0(ea2Var2.n);
        if (lqbVar2 != null && lqbVar2.guard_bot_id != 0) {
            String str = "@" + nth.q(gg7.w1(zhf.w0).b2(Long.valueOf(lqbVar2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749044;
            } else {
                i3 = 2131749047;
            }
            hseVar3.setText(pm.R2(rf6.a0(null, null, i3, str), ave.Rl, null, new b85(lqbVar2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749048;
            }
            hseVar3.setText(rf6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        xi5 xi5Var4 = new xi5(context, 23);
        this.V = xi5Var4;
        xi5Var4.setHeight(46);
        this.V.setText(rf6.M0(2131745392, null));
        this.U.addView(this.V, g2i.o(-1, -2));
        vre vreVar = new vre(context);
        this.W = vreVar;
        vreVar.f(rf6.M0(2131745590, null), this.f0, false);
        this.W.setOnClickListener(new z92(this, (byte) 4));
        this.U.addView(this.W, g2i.o(-1, -2));
        this.X = new hse(12, this.resourceProvider, context);
        if (this.e0 && !gd2.n0(this.b0)) {
            this.X.setText(rf6.M0(2131745589, null));
        } else {
            this.X.setText(rf6.M0(2131745588, null));
        }
        this.U.addView(this.X, g2i.o(-1, -2));
        String K = gd2.K(true, this.b0);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.d0) {
                this.c0 = lqbVar;
                this.p0 = lqbVar.exported_invite;
                p0();
            }
        } else if (i == ws7.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                fo5 fo5Var = this.parentLayout;
                if (fo5Var != null && fo5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ave.c6;
        arrayList.add(new dwe((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe((View) null, 4, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = ave.X5;
        arrayList.add(new dwe(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.W, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.W, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.k0, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    public final void i0() {
        boolean z;
        soa soaVar = this.r;
        if (soaVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    sad sadVar = (sad) arrayList.get(i);
                    if (sadVar == null || !sadVar.active || TextUtils.isEmpty(sadVar.username)) {
                    }
                }
            }
            soaVar.a(z, true);
        }
        z = true;
        soaVar.a(z, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        ay1 ay1Var = this.n0;
        if (ay1Var != null) {
            pm.r(ay1Var);
            this.n0 = null;
            this.m0 = null;
            if (this.l0 != 0) {
                getConnectionsManager().cancelRequest(this.l0, true);
            }
        }
        this.o0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        boolean z = this.e0;
                        ca2 ca2Var = this.h;
                        if (z) {
                            ca2Var.setText(rf6.M0(2131748541, null));
                        } else {
                            ca2Var.setText(rf6.M0(2131748540, null));
                        }
                        this.h.setTextColorByKey(ave.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(rf6.M0(2131748545, null));
                        this.h.setTextColorByKey(ave.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(rf6.M0(2131748545, null));
                this.h.setTextColorByKey(ave.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ca2 ca2Var2 = this.h;
            if (length > 32) {
                ca2Var2.setText(rf6.M0(2131748544, null));
                this.h.setTextColorByKey(ave.j7);
                return;
            }
            ca2Var2.setText(rf6.M0(2131748558, null));
            this.h.setTextColorByKey(ave.z6);
            this.m0 = str;
            ay1 ay1Var2 = new ay1(this, str, (byte) 27);
            this.n0 = ay1Var2;
            pm.i3(ay1Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        ca2 ca2Var3 = this.h;
        if (z2) {
            ca2Var3.setText(rf6.M0(2131748543, null));
        } else {
            ca2Var3.setText(rf6.M0(2131748542, null));
        }
        this.h.setTextColorByKey(ave.j7);
    }

    public final void k0(boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new x91(this, z, (byte) 3)), this.classGuid);
    }

    public final void m0() {
        boolean z;
        ArrayList<sad> arrayList;
        pm.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = gd2.K(true, this.b0);
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(this.h);
                        o0(false);
                        return;
                    }
                }
            }
            String str = "";
            if (K == null) {
                K = "";
            }
            if (!this.Z) {
                str = this.b.getText().toString();
            }
            if (!K.equals(str)) {
                if (!gd2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new qi7(this) {
                        public final ga2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            ga2 ga2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        ga2Var.d0 = j;
                                        ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j));
                                        ga2Var.m0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        ga2Var.d0 = j;
                                        ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j));
                                        ga2Var.m0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        ga2Var.d0 = j;
                                        ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j));
                                        gg7 messagesController = ga2Var.getMessagesController();
                                        long j2 = -ga2Var.d0;
                                        iqb iqbVar = ga2Var.b0;
                                        boolean z2 = ga2Var.f0;
                                        iqbVar.noforwards = z2;
                                        messagesController.w5(j2, 0, z2, null);
                                        ga2Var.m0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                gg7 messagesController = getMessagesController();
                long j = this.d0;
                w92 w92Var = new w92(this, (byte) 1);
                w92 w92Var2 = new w92(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new na7(messagesController, j, str, w92Var, this, (b4e) tLMethod, w92Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.x0) {
                    z = false;
                } else {
                    this.x0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        sad sadVar = this.b0.usernames.get(i);
                        if (sadVar != null && sadVar.active && !sadVar.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = gg7.k1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod2, new v92(this, (byte) 2));
                    } else {
                        this.x0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                iqb iqbVar = this.b0;
                if (iqbVar.noforwards != this.f0) {
                    if (!gd2.T(iqbVar)) {
                        o0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new qi7(this) {
                            public final ga2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                ga2 ga2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            ga2Var.d0 = j2;
                                            ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ga2Var.m0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            ga2Var.d0 = j2;
                                            ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ga2Var.m0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            ga2Var.d0 = j2;
                                            ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j2));
                                            gg7 messagesController2 = ga2Var.getMessagesController();
                                            long j22 = -ga2Var.d0;
                                            iqb iqbVar2 = ga2Var.b0;
                                            boolean z22 = ga2Var.f0;
                                            iqbVar2.noforwards = z22;
                                            messagesController2.w5(j22, 0, z22, null);
                                            ga2Var.m0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    gg7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    iqb iqbVar2 = this.b0;
                    boolean z3 = this.f0;
                    iqbVar2.noforwards = z3;
                    messagesController2.w5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !gd2.T(this.b0)) {
                        ea2 ea2Var = this.Y;
                        if (ea2Var.f || ea2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new qi7(this) {
                                public final ga2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    ga2 ga2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                ga2Var.d0 = j22;
                                                ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ga2Var.m0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                ga2Var.d0 = j22;
                                                ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ga2Var.m0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                ga2Var.d0 = j22;
                                                ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(j22));
                                                gg7 messagesController22 = ga2Var.getMessagesController();
                                                long j222 = -ga2Var.d0;
                                                iqb iqbVar22 = ga2Var.b0;
                                                boolean z22 = ga2Var.f0;
                                                iqbVar22.noforwards = z22;
                                                messagesController22.w5(j222, 0, z22, null);
                                                ga2Var.m0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.b0.join_to_send != this.Y.f) {
                        gg7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        iqb iqbVar3 = this.b0;
                        boolean z4 = this.Y.f;
                        iqbVar3.join_to_send = z4;
                        messagesController3.getClass();
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = messagesController3.j1(j3);
                        tLMethod3.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod3, new ub5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        gg7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        iqb iqbVar4 = this.b0;
                        boolean z5 = this.Y.h;
                        iqbVar4.join_request = z5;
                        messagesController4.v5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void n0() {
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(2, this.currentAccount, null, getParentActivity(), this);
        z76Var.p2 = this.e0;
        z76Var.B2 = new w92(this, (byte) 0);
        showDialog(z76Var);
    }

    public final void o0(boolean z) {
        if (!z) {
            pm.r(this.v0);
        }
        soa soaVar = this.r;
        if (soaVar != null) {
            soaVar.b(z);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (this.r0 && (n7Var = this.b) != null) {
            n7Var.requestFocus();
            pm.J3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.V);
        getNotificationCenter().n(this, ws7.A1);
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        lqb lqbVar = this.c0;
        if (lqbVar != null) {
            kxb kxbVar = lqbVar.exported_invite;
            this.p0 = kxbVar;
            w86 w86Var = this.K;
            if (kxbVar == null) {
                str = null;
            } else {
                str = kxbVar.link;
            }
            w86Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            fe6 fe6Var = this.k0;
            if (fe6Var != null && fe6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(ave.v0(null, ave.b6, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.o(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            qw5 qw5Var = this.t0;
            if (qw5Var != null) {
                qw5Var.updateColors();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void p0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
        String str;
        int i4;
        int i5;
        int i6;
        String M02;
        int i7;
        int i8;
        int i9;
        if (this.N == null) {
            return;
        }
        if (!this.Z && !this.g0 && getUserConfig().p()) {
            this.d.setText(rf6.M0(2131752476, null));
            hse hseVar = this.d;
            int i10 = ave.j7;
            hseVar.setTag(Integer.valueOf(i10));
            bwe.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            fe6 fe6Var = this.k0;
            if (z) {
                fe6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                fe6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            hse hseVar2 = this.d;
            int i11 = ave.v6;
            hseVar2.setTag(Integer.valueOf(i11));
            bwe.X(this.d.getTextView(), i11, null);
            iga igaVar = this.N;
            if (this.r0) {
                igaVar.setVisibility(8);
            } else {
                igaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            hse hseVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                hseVar3.setText(rf6.M0(i6, null));
                xi5 xi5Var = this.e;
                if (this.Z) {
                    M02 = rf6.M0(2131752334, null);
                } else {
                    M02 = rf6.M0(2131752316, null);
                }
                xi5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748245;
                } else {
                    i = 2131748242;
                }
                hseVar3.setText(rf6.M0(i, null));
                xi5 xi5Var2 = this.e;
                if (this.Z) {
                    M0 = rf6.M0(2131752334, null);
                } else {
                    M0 = rf6.M0(2131752316, null);
                }
                xi5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.I;
            if (this.Z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.J;
            if (this.Z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            LinearLayout linearLayout3 = this.H;
            if (this.Z) {
                M = 0;
            } else {
                M = pm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            w86 w86Var = this.K;
            kxb kxbVar = this.p0;
            if (kxbVar != null) {
                str = kxbVar.link;
            } else {
                str = null;
            }
            w86Var.setLink(str);
            this.K.c(this.p0, this.d0);
            ca2 ca2Var = this.h;
            if (!this.Z && ca2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ca2Var.setVisibility(i4);
            lqb P0 = getMessagesController().P0(this.d0);
            iqb O0 = getMessagesController().O0(Long.valueOf(this.d0));
            hse hseVar4 = this.M;
            if (P0 != null && P0.paid_media_allowed && gd2.V(O0)) {
                i5 = 2131748299;
            } else {
                i5 = 2131748300;
            }
            hseVar4.setText(rf6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        ea2 ea2Var = this.Y;
        if (ea2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            ea2Var.setVisibility(i9);
            ea2 ea2Var2 = this.Y;
            lqb lqbVar = this.c0;
            ea2Var2.c((lqbVar == null || lqbVar.linked_chat_id == 0 || this.e0) ? false : false);
        }
        fa2 fa2Var = this.O;
        if (fa2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            fa2Var.setVisibility(i8);
        }
        if (this.u0) {
            for (int i12 = 0; i12 < this.n.getChildCount(); i12++) {
                View childAt = this.n.getChildAt(i12);
                if (childAt == this.O) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                childAt.setVisibility(i7);
            }
        }
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
