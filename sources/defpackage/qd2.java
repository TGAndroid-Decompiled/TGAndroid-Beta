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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class qd2 extends e implements a38 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public ji6 K;
    public hod L;
    public xod M;
    public iva N;
    public pd2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public qh1 S;
    public final ArrayList T;
    public LinearLayout U;
    public or5 V;
    public lod W;
    public xod X;
    public nd2 Y;
    public boolean Z;
    public jd2 a;
    public boolean a0;
    public n7 b;
    public TLRPC.Chat b0;
    public EditTextBoldCursor c;
    public TLRPC.ChatFull c0;
    public xod d;
    public long d0;
    public or5 e;
    public boolean e0;
    public or5 f;
    public boolean f0;
    public boolean g0;
    public ld2 h;
    public boolean h0;
    public iva i0;
    public final ArrayList j0;
    public vn6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public v02 n0;
    public boolean o0;
    public TLRPC.TL_chatInviteExported p0;
    public boolean q0;
    public q4b r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public s56 t0;
    public boolean u0;
    public final ed2 v0;
    public wj9 w;
    public Boolean w0;
    public wj9 x;
    public boolean x0;
    public LinearLayout y;

    public qd2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new ed2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static krd h0(qd2 qd2Var) {
        return qd2Var.resourceProvider;
    }

    public static boolean m0(TLRPC.Chat chat) {
        ArrayList<cgc> arrayList;
        if (chat != null && (arrayList = chat.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                cgc cgcVar = arrayList.get(i);
                i++;
                cgc cgcVar2 = cgcVar;
                if (cgcVar2 != null && !cgcVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.q6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new id2(this, context));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        }
        this.n = new t1(context, (byte) 9);
        this.a = new jd2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, tzg.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(qo6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(qo6.M0(2131743379, null));
        } else {
            boolean z4 = this.e0;
            n4b n4bVar = this.simpleActionBar;
            if (z4) {
                n4bVar.setTitle(qo6.M0(2131752222, null));
            } else {
                n4bVar.setTitle(qo6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, tzg.o(-1, -2));
        or5 or5Var = new or5(context, 23);
        this.f = or5Var;
        or5Var.setHeight(46);
        boolean z5 = this.e0;
        or5 or5Var2 = this.f;
        if (z5) {
            or5Var2.setText(qo6.M0(2131752200, null));
        } else {
            or5Var2.setText(qo6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        wj9 wj9Var = new wj9(context, false);
        this.x = wj9Var;
        if (this.e0) {
            wj9Var.b(qo6.M0(2131752258, null), qo6.M0(2131752257, null), false, this.Z);
        } else {
            wj9Var.b(qo6.M0(2131748280, null), qo6.M0(2131748279, null), false, this.Z);
        }
        this.s.addView(this.x, tzg.o(-1, -2));
        this.x.setOnClickListener(new hd2(this, (byte) 1));
        wj9 wj9Var2 = new wj9(context, false);
        this.w = wj9Var2;
        if (this.e0) {
            wj9Var2.b(qo6.M0(2131752247, null), qo6.M0(2131752244, null), false, !this.Z);
        } else {
            wj9Var2.b(qo6.M0(2131748277, null), qo6.M0(2131748276, null), false, !this.Z);
        }
        this.s.addView(this.w, tzg.o(-1, -2));
        this.w.setOnClickListener(new hd2(this, (byte) 2));
        iva ivaVar = new iva(context, (de9) null);
        this.N = ivaVar;
        this.n.addView(ivaVar, tzg.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, tzg.o(-1, -2));
        or5 or5Var3 = new or5(context, 23);
        this.e = or5Var3;
        this.H.addView(or5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, tzg.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = ord.B6;
        qsd.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = ord.A6;
        qsd.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, tzg.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        qsd.D(this.b, i4, null);
        qsd.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(qo6.M0(2131752190, null));
        qsd.v(this.b, i5, null);
        this.b.setCursorSize(an.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, tzg.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, tzg.o(-1, -2));
        ji6 ji6Var = new ji6(context, this, null, true, yg2.T(this.b0));
        this.K = ji6Var;
        ji6Var.setDelegate(new kd2(this, context));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        ld2 ld2Var = new ld2(this, context, this.resourceProvider);
        this.h = ld2Var;
        ld2Var.setBottomPadding(6);
        this.n.addView(this.h, tzg.o(-2, -2));
        xod xodVar = new xod(12, this.resourceProvider, context);
        this.d = xodVar;
        xodVar.setImportantForAccessibility(1);
        this.n.addView(this.d, tzg.o(-1, -2));
        vn6 vn6Var = new vn6(context);
        this.k0 = vn6Var;
        this.n.addView(vn6Var, tzg.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, tzg.o(-1, -2));
        iva ivaVar2 = new iva(context, (de9) null);
        this.i0 = ivaVar2;
        this.n.addView(ivaVar2, tzg.o(-1, -2));
        t1 t1Var = this.n;
        pd2 pd2Var = new pd2(this, context);
        this.O = pd2Var;
        t1Var.addView(pd2Var, tzg.o(-1, -2));
        pd2 pd2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        pd2Var2.setVisibility(i);
        hod hodVar = new hod(context);
        this.L = hodVar;
        hodVar.o(2131232219, qo6.M0(2131748334, null), false);
        this.L.setOnClickListener(new hd2(this, (byte) 3));
        this.n.addView(this.L, tzg.o(-1, -2));
        xod xodVar2 = new xod(12, this.resourceProvider, context);
        this.M = xodVar2;
        this.n.addView(xodVar2, tzg.o(-1, -2));
        nd2 nd2Var = new nd2(this, context, this.b0, context);
        this.Y = nd2Var;
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        nd2Var.c(z);
        nd2 nd2Var2 = this.Y;
        TLRPC.ChatFull chatFull2 = this.c0;
        xod xodVar3 = nd2Var2.e;
        boolean V = yg2.V(nd2Var2.n);
        boolean t0 = yg2.t0(nd2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + dm3.q(kq7.w1(mfe.w0).b2(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749044;
            } else {
                i3 = 2131749047;
            }
            xodVar3.setText(an.R2(qo6.a0(null, null, i3, str), ord.Rl, null, new xe5(chatFull2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749048;
            }
            xodVar3.setText(qo6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        or5 or5Var4 = new or5(context, 23);
        this.V = or5Var4;
        or5Var4.setHeight(46);
        this.V.setText(qo6.M0(2131745425, null));
        this.U.addView(this.V, tzg.o(-1, -2));
        lod lodVar = new lod(context);
        this.W = lodVar;
        lodVar.f(qo6.M0(2131745623, null), this.f0, false);
        this.W.setOnClickListener(new hd2(this, (byte) 4));
        this.U.addView(this.W, tzg.o(-1, -2));
        this.X = new xod(12, this.resourceProvider, context);
        if (this.e0 && !yg2.n0(this.b0)) {
            this.X.setText(qo6.M0(2131745622, null));
        } else {
            this.X.setText(qo6.M0(2131745621, null));
        }
        this.U.addView(this.X, tzg.o(-1, -2));
        String K = yg2.K(this.b0, true);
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
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.d0) {
                this.c0 = chatFull;
                this.p0 = chatFull.exported_invite;
                q0();
            }
        } else if (i == e38.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                yw5 yw5Var = this.parentLayout;
                if (yw5Var != null && yw5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ord.c6;
        arrayList.add(new ssd((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd((View) null, 4, new Class[]{fqd.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = ord.X5;
        arrayList.add(new ssd(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.W, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.W, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.k0, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        q4b q4bVar = this.r;
        if (q4bVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    cgc cgcVar = (cgc) arrayList.get(i);
                    if (cgcVar == null || !cgcVar.active || TextUtils.isEmpty(cgcVar.username)) {
                    }
                }
            }
            q4bVar.a(z, true);
        }
        z = true;
        q4bVar.a(z, true);
    }

    public final void k0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        v02 v02Var = this.n0;
        if (v02Var != null) {
            an.r(v02Var);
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
                        ld2 ld2Var = this.h;
                        if (z) {
                            ld2Var.setText(qo6.M0(2131748544, null));
                        } else {
                            ld2Var.setText(qo6.M0(2131748543, null));
                        }
                        this.h.setTextColorByKey(ord.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(qo6.M0(2131748548, null));
                        this.h.setTextColorByKey(ord.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(qo6.M0(2131748548, null));
                this.h.setTextColorByKey(ord.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ld2 ld2Var2 = this.h;
            if (length > 32) {
                ld2Var2.setText(qo6.M0(2131748547, null));
                this.h.setTextColorByKey(ord.j7);
                return;
            }
            ld2Var2.setText(qo6.M0(2131748561, null));
            this.h.setTextColorByKey(ord.z6);
            this.m0 = str;
            v02 v02Var2 = new v02(this, str, (byte) 27);
            this.n0 = v02Var2;
            an.i3(v02Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        ld2 ld2Var3 = this.h;
        if (z2) {
            ld2Var3.setText(qo6.M0(2131748546, null));
        } else {
            ld2Var3.setText(qo6.M0(2131748545, null));
        }
        this.h.setTextColorByKey(ord.j7);
    }

    public final void l0(boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new pb1((byte) 3, this, z)), this.classGuid);
    }

    public final void n0() {
        boolean z;
        ArrayList<cgc> arrayList;
        an.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = yg2.K(this.b0, true);
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(this.h);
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
                if (!yg2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new us7(this) {
                        public final qd2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            qd2 qd2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        qd2Var.d0 = j;
                                        qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j));
                                        qd2Var.n0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        qd2Var.d0 = j;
                                        qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j));
                                        qd2Var.n0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        qd2Var.d0 = j;
                                        qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j));
                                        kq7 messagesController = qd2Var.getMessagesController();
                                        long j2 = -qd2Var.d0;
                                        TLRPC.Chat chat = qd2Var.b0;
                                        boolean z2 = qd2Var.f0;
                                        chat.noforwards = z2;
                                        messagesController.y5(j2, 0, z2, null);
                                        qd2Var.n0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                kq7 messagesController = getMessagesController();
                long j = this.d0;
                ed2 ed2Var = new ed2(this, (byte) 1);
                ed2 ed2Var2 = new ed2(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new fn7(messagesController, j, str, ed2Var, this, (b0d) tLMethod, ed2Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.x0) {
                    z = false;
                } else {
                    this.x0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        cgc cgcVar = this.b0.usernames.get(i);
                        if (cgcVar != null && cgcVar.active && !cgcVar.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = kq7.k1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod2, new dd2(this, (byte) 2));
                    } else {
                        this.x0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                TLRPC.Chat chat = this.b0;
                if (chat.noforwards != this.f0) {
                    if (!yg2.T(chat)) {
                        p0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new us7(this) {
                            public final qd2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                qd2 qd2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            qd2Var.d0 = j2;
                                            qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            qd2Var.n0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            qd2Var.d0 = j2;
                                            qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            qd2Var.n0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            qd2Var.d0 = j2;
                                            qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            kq7 messagesController2 = qd2Var.getMessagesController();
                                            long j22 = -qd2Var.d0;
                                            TLRPC.Chat chat2 = qd2Var.b0;
                                            boolean z22 = qd2Var.f0;
                                            chat2.noforwards = z22;
                                            messagesController2.y5(j22, 0, z22, null);
                                            qd2Var.n0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    kq7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    TLRPC.Chat chat2 = this.b0;
                    boolean z3 = this.f0;
                    chat2.noforwards = z3;
                    messagesController2.y5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !yg2.T(this.b0)) {
                        nd2 nd2Var = this.Y;
                        if (nd2Var.f || nd2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new us7(this) {
                                public final qd2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    qd2 qd2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                qd2Var.d0 = j22;
                                                qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                qd2Var.n0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                qd2Var.d0 = j22;
                                                qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                qd2Var.n0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                qd2Var.d0 = j22;
                                                qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                kq7 messagesController22 = qd2Var.getMessagesController();
                                                long j222 = -qd2Var.d0;
                                                TLRPC.Chat chat22 = qd2Var.b0;
                                                boolean z22 = qd2Var.f0;
                                                chat22.noforwards = z22;
                                                messagesController22.y5(j222, 0, z22, null);
                                                qd2Var.n0();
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
                        kq7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        TLRPC.Chat chat3 = this.b0;
                        boolean z4 = this.Y.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = messagesController3.j1(j3);
                        tLMethod3.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod3, new qi5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        kq7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        TLRPC.Chat chat4 = this.b0;
                        boolean z5 = this.Y.h;
                        chat4.join_request = z5;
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
        kh6 kh6Var = new kh6(2, this.currentAccount, null, getParentActivity(), this);
        kh6Var.p2 = this.e0;
        kh6Var.B2 = new ed2(this, (byte) 0);
        showDialog(kh6Var);
    }

    @Override
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (this.r0 && (n7Var = this.b) != null) {
            n7Var.requestFocus();
            an.J3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.V);
        getNotificationCenter().n(this, e38.A1);
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.p0 = tL_chatInviteExported;
            ji6 ji6Var = this.K;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            ji6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            vn6 vn6Var = this.k0;
            if (vn6Var != null && vn6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(ord.v0(null, ord.b6, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            s56 s56Var = this.t0;
            if (s56Var != null) {
                s56Var.updateColors();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        if (!z) {
            an.r(this.v0);
        }
        q4b q4bVar = this.r;
        if (q4bVar != null) {
            q4bVar.b(z);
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
            this.d.setText(qo6.M0(2131752476, null));
            xod xodVar = this.d;
            int i10 = ord.j7;
            xodVar.setTag(Integer.valueOf(i10));
            qsd.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            vn6 vn6Var = this.k0;
            if (z) {
                vn6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                vn6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            xod xodVar2 = this.d;
            int i11 = ord.v6;
            xodVar2.setTag(Integer.valueOf(i11));
            qsd.X(this.d.getTextView(), i11, null);
            iva ivaVar = this.N;
            if (this.r0) {
                ivaVar.setVisibility(8);
            } else {
                ivaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            xod xodVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                xodVar3.setText(qo6.M0(i6, null));
                or5 or5Var = this.e;
                if (this.Z) {
                    M02 = qo6.M0(2131752334, null);
                } else {
                    M02 = qo6.M0(2131752316, null);
                }
                or5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748278;
                } else {
                    i = 2131748275;
                }
                xodVar3.setText(qo6.M0(i, null));
                or5 or5Var2 = this.e;
                if (this.Z) {
                    M0 = qo6.M0(2131752334, null);
                } else {
                    M0 = qo6.M0(2131752316, null);
                }
                or5Var2.setText(M0);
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
                M = an.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            ji6 ji6Var = this.K;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.p0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            ji6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            ld2 ld2Var = this.h;
            if (!this.Z && ld2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ld2Var.setVisibility(i4);
            TLRPC.ChatFull P0 = getMessagesController().P0(this.d0);
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.d0));
            xod xodVar4 = this.M;
            if (P0 != null && P0.paid_media_allowed && yg2.V(O0)) {
                i5 = 2131748332;
            } else {
                i5 = 2131748333;
            }
            xodVar4.setText(qo6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        nd2 nd2Var = this.Y;
        if (nd2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            nd2Var.setVisibility(i9);
            nd2 nd2Var2 = this.Y;
            TLRPC.ChatFull chatFull = this.c0;
            nd2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.e0) ? false : false);
        }
        pd2 pd2Var = this.O;
        if (pd2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pd2Var.setVisibility(i8);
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
