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
public final class ob2 extends e implements ax7 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public jc6 K;
    public pie L;
    public fje M;
    public tma N;
    public nb2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public jg1 S;
    public final ArrayList T;
    public LinearLayout U;
    public bm5 V;
    public tie W;
    public fje X;
    public lb2 Y;
    public boolean Z;
    public ib2 a;
    public boolean a0;
    public l7 b;
    public bxb b0;
    public EditTextBoldCursor c;
    public dxb c0;
    public fje d;
    public long d0;
    public bm5 e;
    public boolean e0;
    public bm5 f;
    public boolean f0;
    public boolean g0;
    public jb2 h;
    public boolean h0;
    public tma i0;
    public final ArrayList j0;
    public th6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public bz1 n0;
    public boolean o0;
    public o2c p0;
    public boolean q0;
    public jva r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public c06 t0;
    public boolean u0;
    public final db2 v0;
    public oc9 w;
    public Boolean w0;
    public oc9 x;
    public boolean x0;
    public LinearLayout y;

    public ob2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new db2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static ule h0(ob2 ob2Var) {
        return ob2Var.resourceProvider;
    }

    public static boolean m0(bxb bxbVar) {
        ArrayList<a4d> arrayList;
        if (bxbVar != null && (arrayList = bxbVar.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                a4d a4dVar = arrayList.get(i);
                i++;
                a4d a4dVar2 = a4dVar;
                if (a4dVar2 != null && !a4dVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.q6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new hb2(this, context, (byte) 0));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        }
        this.n = new t1(context, (byte) 12);
        this.a = new ib2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, euh.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(fj6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(fj6.M0(2131743345, null));
        } else {
            boolean z4 = this.e0;
            gva gvaVar = this.simpleActionBar;
            if (z4) {
                gvaVar.setTitle(fj6.M0(2131752222, null));
            } else {
                gvaVar.setTitle(fj6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context, 23);
        this.f = bm5Var;
        bm5Var.setHeight(46);
        boolean z5 = this.e0;
        bm5 bm5Var2 = this.f;
        if (z5) {
            bm5Var2.setText(fj6.M0(2131752200, null));
        } else {
            bm5Var2.setText(fj6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        oc9 oc9Var = new oc9(context, false);
        this.x = oc9Var;
        if (this.e0) {
            oc9Var.b(fj6.M0(2131752258, null), fj6.M0(2131752257, null), false, this.Z);
        } else {
            oc9Var.b(fj6.M0(2131748247, null), fj6.M0(2131748246, null), false, this.Z);
        }
        this.s.addView(this.x, euh.o(-1, -2));
        this.x.setOnClickListener(new gb2(this, (byte) 1));
        oc9 oc9Var2 = new oc9(context, false);
        this.w = oc9Var2;
        if (this.e0) {
            oc9Var2.b(fj6.M0(2131752247, null), fj6.M0(2131752244, null), false, !this.Z);
        } else {
            oc9Var2.b(fj6.M0(2131748244, null), fj6.M0(2131748243, null), false, !this.Z);
        }
        this.s.addView(this.w, euh.o(-1, -2));
        this.w.setOnClickListener(new gb2(this, (byte) 2));
        tma tmaVar = new tma(context, (y69) null);
        this.N = tmaVar;
        this.n.addView(tmaVar, euh.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, euh.o(-1, -2));
        bm5 bm5Var3 = new bm5(context, 23);
        this.e = bm5Var3;
        this.H.addView(bm5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, euh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = yle.B6;
        ane.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = yle.A6;
        ane.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, euh.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        ane.D(this.b, i4, null);
        ane.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fj6.M0(2131752190, null));
        ane.v(this.b, i5, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, euh.o(-1, 36));
        this.b.addTextChangedListener(new u(this, (byte) 14));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, euh.o(-1, -2));
        jc6 jc6Var = new jc6(context, this, null, true, qe2.T(this.b0));
        this.K = jc6Var;
        jc6Var.setDelegate(new c57(this, context, false, (byte) 16));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        jb2 jb2Var = new jb2(this, context, this.resourceProvider);
        this.h = jb2Var;
        jb2Var.setBottomPadding(6);
        this.n.addView(this.h, euh.o(-2, -2));
        fje fjeVar = new fje(12, this.resourceProvider, context);
        this.d = fjeVar;
        fjeVar.setImportantForAccessibility(1);
        this.n.addView(this.d, euh.o(-1, -2));
        th6 th6Var = new th6(context);
        this.k0 = th6Var;
        this.n.addView(th6Var, euh.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, euh.o(-1, -2));
        tma tmaVar2 = new tma(context, (y69) null);
        this.i0 = tmaVar2;
        this.n.addView(tmaVar2, euh.o(-1, -2));
        t1 t1Var = this.n;
        nb2 nb2Var = new nb2(this, context);
        this.O = nb2Var;
        t1Var.addView(nb2Var, euh.o(-1, -2));
        nb2 nb2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        nb2Var2.setVisibility(i);
        pie pieVar = new pie(context);
        this.L = pieVar;
        pieVar.o(2131232219, fj6.M0(2131748301, null), false);
        this.L.setOnClickListener(new gb2(this, (byte) 3));
        this.n.addView(this.L, euh.o(-1, -2));
        fje fjeVar2 = new fje(12, this.resourceProvider, context);
        this.M = fjeVar2;
        this.n.addView(fjeVar2, euh.o(-1, -2));
        lb2 lb2Var = new lb2(this, context, this.b0, context, (byte) 0);
        this.Y = lb2Var;
        dxb dxbVar = this.c0;
        if (dxbVar != null && dxbVar.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        lb2Var.c(z);
        lb2 lb2Var2 = this.Y;
        dxb dxbVar2 = this.c0;
        fje fjeVar3 = lb2Var2.e;
        boolean V = qe2.V(lb2Var2.n);
        boolean t0 = qe2.t0(lb2Var2.n);
        if (dxbVar2 != null && dxbVar2.guard_bot_id != 0) {
            String str = "@" + gj3.q(mk7.w1(t9f.w0).b2(Long.valueOf(dxbVar2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749044;
            } else {
                i3 = 2131749047;
            }
            fjeVar3.setText(nm.R2(fj6.a0(null, null, i3, str), yle.Rl, null, new va5(dxbVar2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749048;
            }
            fjeVar3.setText(fj6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        bm5 bm5Var4 = new bm5(context, 23);
        this.V = bm5Var4;
        bm5Var4.setHeight(46);
        this.V.setText(fj6.M0(2131745392, null));
        this.U.addView(this.V, euh.o(-1, -2));
        tie tieVar = new tie(context);
        this.W = tieVar;
        tieVar.f(fj6.M0(2131745590, null), this.f0, false);
        this.W.setOnClickListener(new gb2(this, (byte) 4));
        this.U.addView(this.W, euh.o(-1, -2));
        this.X = new fje(12, this.resourceProvider, context);
        if (this.e0 && !qe2.n0(this.b0)) {
            this.X.setText(fj6.M0(2131745589, null));
        } else {
            this.X.setText(fj6.M0(2131745588, null));
        }
        this.U.addView(this.X, euh.o(-1, -2));
        String K = qe2.K(this.b0, true);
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
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.d0) {
                this.c0 = dxbVar;
                this.p0 = dxbVar.exported_invite;
                q0();
            }
        } else if (i == ex7.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var != null && lr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = yle.c6;
        arrayList.add(new cne((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 4, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = yle.X5;
        arrayList.add(new cne(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.W, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.W, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.k0, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        jva jvaVar = this.r;
        if (jvaVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    a4d a4dVar = (a4d) arrayList.get(i);
                    if (a4dVar == null || !a4dVar.active || TextUtils.isEmpty(a4dVar.username)) {
                    }
                }
            }
            jvaVar.a(z, true);
        }
        z = true;
        jvaVar.a(z, true);
    }

    public final void k0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        bz1 bz1Var = this.n0;
        if (bz1Var != null) {
            nm.r(bz1Var);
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
                        jb2 jb2Var = this.h;
                        if (z) {
                            jb2Var.setText(fj6.M0(2131748541, null));
                        } else {
                            jb2Var.setText(fj6.M0(2131748540, null));
                        }
                        this.h.setTextColorByKey(yle.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(fj6.M0(2131748545, null));
                        this.h.setTextColorByKey(yle.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(fj6.M0(2131748545, null));
                this.h.setTextColorByKey(yle.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            jb2 jb2Var2 = this.h;
            if (length > 32) {
                jb2Var2.setText(fj6.M0(2131748544, null));
                this.h.setTextColorByKey(yle.j7);
                return;
            }
            jb2Var2.setText(fj6.M0(2131748558, null));
            this.h.setTextColorByKey(yle.z6);
            this.m0 = str;
            bz1 bz1Var2 = new bz1(this, str, (byte) 27);
            this.n0 = bz1Var2;
            nm.i3(bz1Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        jb2 jb2Var3 = this.h;
        if (z2) {
            jb2Var3.setText(fj6.M0(2131748543, null));
        } else {
            jb2Var3.setText(fj6.M0(2131748542, null));
        }
        this.h.setTextColorByKey(yle.j7);
    }

    public final void l0(boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new la1(this, z, (byte) 3)), this.classGuid);
    }

    public final void n0() {
        boolean z;
        ArrayList<a4d> arrayList;
        nm.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = qe2.K(this.b0, true);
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
                if (!qe2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) {
                        public final ob2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            ob2 ob2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        ob2Var.n0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        ob2Var.n0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        mk7 messagesController = ob2Var.getMessagesController();
                                        long j2 = -ob2Var.d0;
                                        bxb bxbVar = ob2Var.b0;
                                        boolean z2 = ob2Var.f0;
                                        bxbVar.noforwards = z2;
                                        messagesController.w5(j2, 0, z2, null);
                                        ob2Var.n0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                mk7 messagesController = getMessagesController();
                long j = this.d0;
                db2 db2Var = new db2(this, (byte) 1);
                db2 db2Var2 = new db2(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new mf7(messagesController, j, str, db2Var, this, (zud) tLMethod, db2Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.x0) {
                    z = false;
                } else {
                    this.x0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        a4d a4dVar = this.b0.usernames.get(i);
                        if (a4dVar != null && a4dVar.active && !a4dVar.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = mk7.k1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod2, new cb2(this, (byte) 2));
                    } else {
                        this.x0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                bxb bxbVar = this.b0;
                if (bxbVar.noforwards != this.f0) {
                    if (!qe2.T(bxbVar)) {
                        p0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) {
                            public final ob2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                ob2 ob2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ob2Var.n0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ob2Var.n0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            mk7 messagesController2 = ob2Var.getMessagesController();
                                            long j22 = -ob2Var.d0;
                                            bxb bxbVar2 = ob2Var.b0;
                                            boolean z22 = ob2Var.f0;
                                            bxbVar2.noforwards = z22;
                                            messagesController2.w5(j22, 0, z22, null);
                                            ob2Var.n0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    mk7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    bxb bxbVar2 = this.b0;
                    boolean z3 = this.f0;
                    bxbVar2.noforwards = z3;
                    messagesController2.w5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !qe2.T(this.b0)) {
                        lb2 lb2Var = this.Y;
                        if (lb2Var.f || lb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) {
                                public final ob2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    ob2 ob2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ob2Var.n0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ob2Var.n0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                mk7 messagesController22 = ob2Var.getMessagesController();
                                                long j222 = -ob2Var.d0;
                                                bxb bxbVar22 = ob2Var.b0;
                                                boolean z22 = ob2Var.f0;
                                                bxbVar22.noforwards = z22;
                                                messagesController22.w5(j222, 0, z22, null);
                                                ob2Var.n0();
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
                        mk7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        bxb bxbVar3 = this.b0;
                        boolean z4 = this.Y.f;
                        bxbVar3.join_to_send = z4;
                        messagesController3.getClass();
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = messagesController3.j1(j3);
                        tLMethod3.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod3, new oe5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        mk7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        bxb bxbVar4 = this.b0;
                        boolean z5 = this.Y.h;
                        bxbVar4.join_request = z5;
                        messagesController4.v5(j4, 0L, z5, this.a0, false, null, null);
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
        kb6 kb6Var = new kb6(2, this.currentAccount, null, getParentActivity(), this);
        kb6Var.p2 = this.e0;
        kb6Var.B2 = new db2(this, (byte) 0);
        showDialog(kb6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, ex7.A1);
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        dxb dxbVar = this.c0;
        if (dxbVar != null) {
            o2c o2cVar = dxbVar.exported_invite;
            this.p0 = o2cVar;
            jc6 jc6Var = this.K;
            if (o2cVar == null) {
                str = null;
            } else {
                str = o2cVar.link;
            }
            jc6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            th6 th6Var = this.k0;
            if (th6Var != null && th6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
            c06 c06Var = this.t0;
            if (c06Var != null) {
                c06Var.updateColors();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        if (!z) {
            nm.r(this.v0);
        }
        jva jvaVar = this.r;
        if (jvaVar != null) {
            jvaVar.b(z);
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
            this.d.setText(fj6.M0(2131752476, null));
            fje fjeVar = this.d;
            int i10 = yle.j7;
            fjeVar.setTag(Integer.valueOf(i10));
            ane.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            th6 th6Var = this.k0;
            if (z) {
                th6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                th6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            fje fjeVar2 = this.d;
            int i11 = yle.v6;
            fjeVar2.setTag(Integer.valueOf(i11));
            ane.X(this.d.getTextView(), i11, null);
            tma tmaVar = this.N;
            if (this.r0) {
                tmaVar.setVisibility(8);
            } else {
                tmaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            fje fjeVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                fjeVar3.setText(fj6.M0(i6, null));
                bm5 bm5Var = this.e;
                if (this.Z) {
                    M02 = fj6.M0(2131752334, null);
                } else {
                    M02 = fj6.M0(2131752316, null);
                }
                bm5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748245;
                } else {
                    i = 2131748242;
                }
                fjeVar3.setText(fj6.M0(i, null));
                bm5 bm5Var2 = this.e;
                if (this.Z) {
                    M0 = fj6.M0(2131752334, null);
                } else {
                    M0 = fj6.M0(2131752316, null);
                }
                bm5Var2.setText(M0);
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
            jc6 jc6Var = this.K;
            o2c o2cVar = this.p0;
            if (o2cVar != null) {
                str = o2cVar.link;
            } else {
                str = null;
            }
            jc6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            jb2 jb2Var = this.h;
            if (!this.Z && jb2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            jb2Var.setVisibility(i4);
            dxb P0 = getMessagesController().P0(this.d0);
            bxb O0 = getMessagesController().O0(Long.valueOf(this.d0));
            fje fjeVar4 = this.M;
            if (P0 != null && P0.paid_media_allowed && qe2.V(O0)) {
                i5 = 2131748299;
            } else {
                i5 = 2131748300;
            }
            fjeVar4.setText(fj6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        lb2 lb2Var = this.Y;
        if (lb2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            lb2Var.setVisibility(i9);
            lb2 lb2Var2 = this.Y;
            dxb dxbVar = this.c0;
            lb2Var2.c((dxbVar == null || dxbVar.linked_chat_id == 0 || this.e0) ? false : false);
        }
        nb2 nb2Var = this.O;
        if (nb2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            nb2Var.setVisibility(i8);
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
