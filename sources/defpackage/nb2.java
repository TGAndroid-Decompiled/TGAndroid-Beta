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
public final class nb2 extends e implements uv7 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public fc6 K;
    public tfe L;
    public jge M;
    public yka N;
    public mb2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public ig1 S;
    public final ArrayList T;
    public LinearLayout U;
    public zl5 V;
    public xfe W;
    public jge X;
    public kb2 Y;
    public boolean Z;
    public hb2 a;
    public boolean a0;
    public l7 b;
    public tub b0;
    public EditTextBoldCursor c;
    public vub c0;
    public jge d;
    public long d0;
    public zl5 e;
    public boolean e0;
    public zl5 f;
    public boolean f0;
    public boolean g0;
    public ib2 h;
    public boolean h0;
    public yka i0;
    public final ArrayList j0;
    public ph6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public az1 n0;
    public boolean o0;
    public xzb p0;
    public boolean q0;
    public pta r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public b06 t0;
    public boolean u0;
    public final cb2 v0;
    public va9 w;
    public Boolean w0;
    public va9 x;
    public boolean x0;
    public LinearLayout y;

    public nb2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new cb2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static wie h0(nb2 nb2Var) {
        return nb2Var.resourceProvider;
    }

    public static boolean m0(tub tubVar) {
        ArrayList<g1d> arrayList;
        if (tubVar != null && (arrayList = tubVar.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                g1d g1dVar = arrayList.get(i);
                i++;
                g1d g1dVar2 = g1dVar;
                if (g1dVar2 != null && !g1dVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.q6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gb2(this, context, (byte) 0));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        }
        this.n = new t1(context, (byte) 12);
        this.a = new hb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, nqh.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(ki6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(ki6.M0(2131743379, null));
        } else {
            boolean z4 = this.e0;
            mta mtaVar = this.simpleActionBar;
            if (z4) {
                mtaVar.setTitle(ki6.M0(2131752222, null));
            } else {
                mtaVar.setTitle(ki6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, nqh.o(-1, -2));
        zl5 zl5Var = new zl5(context, 23);
        this.f = zl5Var;
        zl5Var.setHeight(46);
        boolean z5 = this.e0;
        zl5 zl5Var2 = this.f;
        if (z5) {
            zl5Var2.setText(ki6.M0(2131752200, null));
        } else {
            zl5Var2.setText(ki6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        va9 va9Var = new va9(context, false);
        this.x = va9Var;
        if (this.e0) {
            va9Var.b(ki6.M0(2131752258, null), ki6.M0(2131752257, null), false, this.Z);
        } else {
            va9Var.b(ki6.M0(2131748280, null), ki6.M0(2131748279, null), false, this.Z);
        }
        this.s.addView(this.x, nqh.o(-1, -2));
        this.x.setOnClickListener(new fb2(this, (byte) 1));
        va9 va9Var2 = new va9(context, false);
        this.w = va9Var2;
        if (this.e0) {
            va9Var2.b(ki6.M0(2131752247, null), ki6.M0(2131752244, null), false, !this.Z);
        } else {
            va9Var2.b(ki6.M0(2131748277, null), ki6.M0(2131748276, null), false, !this.Z);
        }
        this.s.addView(this.w, nqh.o(-1, -2));
        this.w.setOnClickListener(new fb2(this, (byte) 2));
        yka ykaVar = new yka(context, (g59) null);
        this.N = ykaVar;
        this.n.addView(ykaVar, nqh.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, nqh.o(-1, -2));
        zl5 zl5Var3 = new zl5(context, 23);
        this.e = zl5Var3;
        this.H.addView(zl5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, nqh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = aje.B6;
        cke.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = aje.A6;
        cke.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, nqh.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        cke.D(this.b, i4, null);
        cke.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ki6.M0(2131752190, null));
        cke.v(this.b, i5, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, nqh.o(-1, 36));
        this.b.addTextChangedListener(new u(this, (byte) 14));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, nqh.o(-1, -2));
        fc6 fc6Var = new fc6(context, this, null, true, pe2.T(this.b0));
        this.K = fc6Var;
        fc6Var.setDelegate(new v37(this, context, false, (byte) 16));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        ib2 ib2Var = new ib2(this, context, this.resourceProvider);
        this.h = ib2Var;
        ib2Var.setBottomPadding(6);
        this.n.addView(this.h, nqh.o(-2, -2));
        jge jgeVar = new jge(12, this.resourceProvider, context);
        this.d = jgeVar;
        jgeVar.setImportantForAccessibility(1);
        this.n.addView(this.d, nqh.o(-1, -2));
        ph6 ph6Var = new ph6(context);
        this.k0 = ph6Var;
        this.n.addView(ph6Var, nqh.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, nqh.o(-1, -2));
        yka ykaVar2 = new yka(context, (g59) null);
        this.i0 = ykaVar2;
        this.n.addView(ykaVar2, nqh.o(-1, -2));
        t1 t1Var = this.n;
        mb2 mb2Var = new mb2(this, context);
        this.O = mb2Var;
        t1Var.addView(mb2Var, nqh.o(-1, -2));
        mb2 mb2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        mb2Var2.setVisibility(i);
        tfe tfeVar = new tfe(context);
        this.L = tfeVar;
        tfeVar.o(2131232219, ki6.M0(2131748334, null), false);
        this.L.setOnClickListener(new fb2(this, (byte) 3));
        this.n.addView(this.L, nqh.o(-1, -2));
        jge jgeVar2 = new jge(12, this.resourceProvider, context);
        this.M = jgeVar2;
        this.n.addView(jgeVar2, nqh.o(-1, -2));
        kb2 kb2Var = new kb2(this, context, this.b0, context, (byte) 0);
        this.Y = kb2Var;
        vub vubVar = this.c0;
        if (vubVar != null && vubVar.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        kb2Var.c(z);
        kb2 kb2Var2 = this.Y;
        vub vubVar2 = this.c0;
        jge jgeVar3 = kb2Var2.e;
        boolean V = pe2.V(kb2Var2.n);
        boolean t0 = pe2.t0(kb2Var2.n);
        if (vubVar2 != null && vubVar2.guard_bot_id != 0) {
            String str = "@" + fj3.q(gj7.w1(b6f.w0).b2(Long.valueOf(vubVar2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749044;
            } else {
                i3 = 2131749047;
            }
            jgeVar3.setText(nm.R2(ki6.a0(null, null, i3, str), aje.Rl, null, new va5(vubVar2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749048;
            }
            jgeVar3.setText(ki6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        zl5 zl5Var4 = new zl5(context, 23);
        this.V = zl5Var4;
        zl5Var4.setHeight(46);
        this.V.setText(ki6.M0(2131745425, null));
        this.U.addView(this.V, nqh.o(-1, -2));
        xfe xfeVar = new xfe(context);
        this.W = xfeVar;
        xfeVar.f(ki6.M0(2131745623, null), this.f0, false);
        this.W.setOnClickListener(new fb2(this, (byte) 4));
        this.U.addView(this.W, nqh.o(-1, -2));
        this.X = new jge(12, this.resourceProvider, context);
        if (this.e0 && !pe2.n0(this.b0)) {
            this.X.setText(ki6.M0(2131745622, null));
        } else {
            this.X.setText(ki6.M0(2131745621, null));
        }
        this.U.addView(this.X, nqh.o(-1, -2));
        String K = pe2.K(this.b0, true);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.d0) {
                this.c0 = vubVar;
                this.p0 = vubVar.exported_invite;
                q0();
            }
        } else if (i == yv7.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = aje.c6;
        arrayList.add(new eke((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke((View) null, 4, new Class[]{rhe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = aje.X5;
        arrayList.add(new eke(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.W, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.W, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.k0, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        pta ptaVar = this.r;
        if (ptaVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    g1d g1dVar = (g1d) arrayList.get(i);
                    if (g1dVar == null || !g1dVar.active || TextUtils.isEmpty(g1dVar.username)) {
                    }
                }
            }
            ptaVar.a(z, true);
        }
        z = true;
        ptaVar.a(z, true);
    }

    public final void k0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        az1 az1Var = this.n0;
        if (az1Var != null) {
            nm.r(az1Var);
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
                        ib2 ib2Var = this.h;
                        if (z) {
                            ib2Var.setText(ki6.M0(2131748544, null));
                        } else {
                            ib2Var.setText(ki6.M0(2131748543, null));
                        }
                        this.h.setTextColorByKey(aje.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(ki6.M0(2131748548, null));
                        this.h.setTextColorByKey(aje.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(ki6.M0(2131748548, null));
                this.h.setTextColorByKey(aje.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ib2 ib2Var2 = this.h;
            if (length > 32) {
                ib2Var2.setText(ki6.M0(2131748547, null));
                this.h.setTextColorByKey(aje.j7);
                return;
            }
            ib2Var2.setText(ki6.M0(2131748561, null));
            this.h.setTextColorByKey(aje.z6);
            this.m0 = str;
            az1 az1Var2 = new az1(this, str, (byte) 27);
            this.n0 = az1Var2;
            nm.i3(az1Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        ib2 ib2Var3 = this.h;
        if (z2) {
            ib2Var3.setText(ki6.M0(2131748546, null));
        } else {
            ib2Var3.setText(ki6.M0(2131748545, null));
        }
        this.h.setTextColorByKey(aje.j7);
    }

    public final void l0(boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new ka1(this, z, (byte) 3)), this.classGuid);
    }

    public final void n0() {
        boolean z;
        ArrayList<g1d> arrayList;
        nm.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = pe2.K(this.b0, true);
            if (!this.Z) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        nm.E3(this.h);
                        p0(false);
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
                if (!pe2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new rl7(this) {
                        public final nb2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            nb2 nb2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        nb2Var.d0 = j;
                                        nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j));
                                        nb2Var.n0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        nb2Var.d0 = j;
                                        nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j));
                                        nb2Var.n0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        nb2Var.d0 = j;
                                        nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j));
                                        gj7 messagesController = nb2Var.getMessagesController();
                                        long j2 = -nb2Var.d0;
                                        tub tubVar = nb2Var.b0;
                                        boolean z2 = nb2Var.f0;
                                        tubVar.noforwards = z2;
                                        messagesController.y5(j2, 0, z2, null);
                                        nb2Var.n0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                gj7 messagesController = getMessagesController();
                long j = this.d0;
                cb2 cb2Var = new cb2(this, (byte) 1);
                cb2 cb2Var2 = new cb2(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new fe7(messagesController, j, str, cb2Var, this, (esd) tLMethod, cb2Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.x0) {
                    z = false;
                } else {
                    this.x0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        g1d g1dVar = this.b0.usernames.get(i);
                        if (g1dVar != null && g1dVar.active && !g1dVar.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = gj7.k1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod2, new bb2(this, (byte) 2));
                    } else {
                        this.x0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                tub tubVar = this.b0;
                if (tubVar.noforwards != this.f0) {
                    if (!pe2.T(tubVar)) {
                        p0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new rl7(this) {
                            public final nb2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                nb2 nb2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            nb2Var.d0 = j2;
                                            nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j2));
                                            nb2Var.n0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            nb2Var.d0 = j2;
                                            nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j2));
                                            nb2Var.n0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            nb2Var.d0 = j2;
                                            nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j2));
                                            gj7 messagesController2 = nb2Var.getMessagesController();
                                            long j22 = -nb2Var.d0;
                                            tub tubVar2 = nb2Var.b0;
                                            boolean z22 = nb2Var.f0;
                                            tubVar2.noforwards = z22;
                                            messagesController2.y5(j22, 0, z22, null);
                                            nb2Var.n0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    gj7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    tub tubVar2 = this.b0;
                    boolean z3 = this.f0;
                    tubVar2.noforwards = z3;
                    messagesController2.y5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !pe2.T(this.b0)) {
                        kb2 kb2Var = this.Y;
                        if (kb2Var.f || kb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new rl7(this) {
                                public final nb2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    nb2 nb2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                nb2Var.d0 = j22;
                                                nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j22));
                                                nb2Var.n0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                nb2Var.d0 = j22;
                                                nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j22));
                                                nb2Var.n0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                nb2Var.d0 = j22;
                                                nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(j22));
                                                gj7 messagesController22 = nb2Var.getMessagesController();
                                                long j222 = -nb2Var.d0;
                                                tub tubVar22 = nb2Var.b0;
                                                boolean z22 = nb2Var.f0;
                                                tubVar22.noforwards = z22;
                                                messagesController22.y5(j222, 0, z22, null);
                                                nb2Var.n0();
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
                        gj7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        tub tubVar3 = this.b0;
                        boolean z4 = this.Y.f;
                        tubVar3.join_to_send = z4;
                        messagesController3.getClass();
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = messagesController3.j1(j3);
                        tLMethod3.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod3, new me5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        gj7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        tub tubVar4 = this.b0;
                        boolean z5 = this.Y.h;
                        tubVar4.join_request = z5;
                        messagesController4.x5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void o0() {
        if (getParentActivity() == null) {
            return;
        }
        gb6 gb6Var = new gb6(2, this.currentAccount, null, getParentActivity(), this);
        gb6Var.p2 = this.e0;
        gb6Var.B2 = new cb2(this, (byte) 0);
        showDialog(gb6Var);
    }

    @Override
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (this.r0 && (l7Var = this.b) != null) {
            l7Var.requestFocus();
            nm.J3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.V);
        getNotificationCenter().n(this, yv7.A1);
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        vub vubVar = this.c0;
        if (vubVar != null) {
            xzb xzbVar = vubVar.exported_invite;
            this.p0 = xzbVar;
            fc6 fc6Var = this.K;
            if (xzbVar == null) {
                str = null;
            } else {
                str = xzbVar.link;
            }
            fc6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ph6 ph6Var = this.k0;
            if (ph6Var != null && ph6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof lb) {
                        lb lbVar = (lb) childAt;
                        lbVar.d.o(lbVar.f);
                        lbVar.a.invalidate();
                    }
                }
            }
            b06 b06Var = this.t0;
            if (b06Var != null) {
                b06Var.updateColors();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        if (!z) {
            nm.r(this.v0);
        }
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.b(z);
        }
    }

    public final void q0() {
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
            this.d.setText(ki6.M0(2131752476, null));
            jge jgeVar = this.d;
            int i10 = aje.j7;
            jgeVar.setTag(Integer.valueOf(i10));
            cke.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            ph6 ph6Var = this.k0;
            if (z) {
                ph6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ph6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            jge jgeVar2 = this.d;
            int i11 = aje.v6;
            jgeVar2.setTag(Integer.valueOf(i11));
            cke.X(this.d.getTextView(), i11, null);
            yka ykaVar = this.N;
            if (this.r0) {
                ykaVar.setVisibility(8);
            } else {
                ykaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            jge jgeVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                jgeVar3.setText(ki6.M0(i6, null));
                zl5 zl5Var = this.e;
                if (this.Z) {
                    M02 = ki6.M0(2131752334, null);
                } else {
                    M02 = ki6.M0(2131752316, null);
                }
                zl5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748278;
                } else {
                    i = 2131748275;
                }
                jgeVar3.setText(ki6.M0(i, null));
                zl5 zl5Var2 = this.e;
                if (this.Z) {
                    M0 = ki6.M0(2131752334, null);
                } else {
                    M0 = ki6.M0(2131752316, null);
                }
                zl5Var2.setText(M0);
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
                M = nm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            fc6 fc6Var = this.K;
            xzb xzbVar = this.p0;
            if (xzbVar != null) {
                str = xzbVar.link;
            } else {
                str = null;
            }
            fc6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            ib2 ib2Var = this.h;
            if (!this.Z && ib2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ib2Var.setVisibility(i4);
            vub P0 = getMessagesController().P0(this.d0);
            tub O0 = getMessagesController().O0(Long.valueOf(this.d0));
            jge jgeVar4 = this.M;
            if (P0 != null && P0.paid_media_allowed && pe2.V(O0)) {
                i5 = 2131748332;
            } else {
                i5 = 2131748333;
            }
            jgeVar4.setText(ki6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        kb2 kb2Var = this.Y;
        if (kb2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            kb2Var.setVisibility(i9);
            kb2 kb2Var2 = this.Y;
            vub vubVar = this.c0;
            kb2Var2.c((vubVar == null || vubVar.linked_chat_id == 0 || this.e0) ? false : false);
        }
        mb2 mb2Var = this.O;
        if (mb2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            mb2Var.setVisibility(i8);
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
        j0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
