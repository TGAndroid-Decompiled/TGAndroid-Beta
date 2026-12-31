package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class i72 extends g12 implements tue, bqa, ss7 {
    public static final t43 H1 = jb2.V;
    public boolean A0;
    public bf A1;
    public int B0;
    public int B1;
    public int C0;
    public final sm8 C1;
    public int D0;
    public Drawable D1;
    public int E0;
    public Drawable E1;
    public int F0;
    public int F1;
    public int G0;
    public int G1;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public final boolean M;
    public int M0;
    public final st N;
    public int N0;
    public final pve O;
    public int O0;
    public final y62 P;
    public int P0;
    public final u22 Q;
    public int Q0;
    public final a72 R;
    public int R0;
    public final xj5 S;
    public int S0;
    public w34 T;
    public int T0;
    public boolean U;
    public int U0;
    public boolean V;
    public int V0;
    public boolean W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final boolean a0;
    public int a1;
    public final int b0;
    public final lkf b1;
    public final CharSequence[] c0;
    public final lkf c1;
    public final boolean[] d0;
    public final lkf[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final yq i0;
    public final int[] i1;
    public boolean j0;
    public final o1 j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public int l1;
    public int m0;
    public boolean m1;
    public int n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public int q1;
    public boolean r0;
    public int r1;
    public boolean s0;
    public int s1;
    public final boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public boolean v0;
    public in8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public h72 y0;
    public final Paint y1;
    public int z0;
    public l51 z1;

    public i72(s12 s12Var, Context context, boolean z, wue wueVar, Boolean bool) {
        super(s12Var, wueVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        lkf lkfVar = new lkf(this);
        this.b1 = lkfVar;
        lkf lkfVar2 = new lkf(this);
        this.c1 = lkfVar2;
        this.d1 = new lkf[]{lkfVar, lkfVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 20);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new sm8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = zhf.h(l5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        B0();
        paint.setColor(ave.u0(ave.Ql, this.c));
        this.d.B2.r.add(this);
        st stVar = new st((byte) 1, context, this);
        this.N = stVar;
        pve pveVar = new pve(context, null, (byte) 3);
        this.O = pveVar;
        setBlur3Capture(pveVar);
        this.r = true;
        this.n = true;
        y62 y62Var = new y62(this);
        this.P = y62Var;
        pveVar.setItemAnimator(y62Var);
        arrayList.clear();
        y62Var.m = false;
        y62Var.C = false;
        y62Var.o(t43.h);
        y62Var.n(350L);
        pveVar.setClipToPadding(false);
        pveVar.setVerticalScrollBarEnabled(false);
        pveVar.setSections(true);
        u22 u22Var = new u22(this, pm.M(65.0f) + this.d.W.c, pveVar, (byte) 3);
        this.Q = u22Var;
        pveVar.setLayoutManager(u22Var);
        u22Var.O = true;
        new cy5(new o30(this, (byte) 3)).h(pveVar);
        addView(pveVar, g2i.e(-1, -1, 51));
        pveVar.setPreserveFocusAfterLayout(true);
        pveVar.setAdapter(stVar);
        pveVar.setOnItemClickListener(new q62(this, wueVar, s12Var, context));
        pveVar.setOnScrollListener(new x(this, (byte) 23));
        xj5 xj5Var = new xj5(context, 4);
        this.S = xj5Var;
        xj5Var.setAlpha(0.0f);
        xj5Var.setVisibility(4);
        addView(xj5Var, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = gg7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new yq(this.d.Q2, (byte) 21);
        ws7.f(this.d.Q2).b(this, ws7.y0);
        if (p) {
            ws7.e().b(this, ws7.r4);
            ?? bibVar = new bib(context, this.d.Q2, null, wueVar);
            this.R = bibVar;
            bibVar.H = true;
            bibVar.I = true;
            bibVar.setHorizontalPadding(pm.M(24.0f));
            addView((View) bibVar, g2i.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.M) {
            return getMessagesController().r4.P3.f();
        }
        return getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        s12 s12Var = this.d;
        if (s12Var != null) {
            return s12Var.Q2;
        }
        return zhf.w0;
    }

    private gg7 getMessagesController() {
        return gg7.w1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = pm.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static l51 u0(e eVar, int i, yjf yjfVar, ro1 ro1Var) {
        if (eVar == null) {
            return null;
        }
        l51 l51Var = new l51(eVar.getContext(), eVar, eVar.getResourceProvider(), ro1Var);
        l51Var.g3 = new f17(eVar, yjfVar, l51Var, false, (byte) 26);
        l51Var.h3 = new w62(yjfVar, l51Var);
        l51Var.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        l51Var.X0(1, true);
        l51Var.Z(i);
        l51Var.y4 = new o62(yjfVar, (byte) 0);
        l51Var.b1 = new x62(yjfVar, l51Var, eVar);
        l51Var.c1 = new o11(yjfVar, l51Var, (byte) 29);
        l51Var.u0();
        l51Var.u(true, false);
        l51Var.show();
        return l51Var;
    }

    public final void A0() {
        wue wueVar = this.c;
        try {
            int u0 = ave.u0(ave.H6, wueVar);
            int u02 = ave.u0(ave.e7, wueVar);
            if (u0 != this.F1 || u02 != this.G1) {
                this.F1 = u0;
                this.G1 = u02;
                Drawable drawable = this.D1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.E1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
                }
                pve pveVar = this.O;
                if (pveVar != null) {
                    for (int i = 0; i < pveVar.getChildCount(); i++) {
                        View childAt = pveVar.getChildAt(i);
                        if (childAt instanceof rre) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        boolean z;
        int i;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.U0 = -1;
        this.Q0 = -1;
        this.W0 = -1;
        this.X0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.S0 = -1;
        this.V0 = -1;
        lkf lkfVar = this.b1;
        lkfVar.b = -1;
        lkf lkfVar2 = this.c1;
        lkfVar2.b = -1;
        this.a1 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.J0 = -1;
        this.I0 = -1;
        this.M0 = -1;
        this.C0 = -1;
        this.A0 = true;
        int i2 = 3;
        this.f1 = 3;
        this.B0 = 2;
        boolean z2 = this.M;
        if (!z2) {
            this.f1 = 4;
            this.C0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.G0 = i2;
        int i4 = i2 + 2;
        this.f1 = i4;
        this.H0 = i3;
        int i5 = this.e0;
        if (i5 != 0) {
            this.I0 = i4;
            i4 += i5;
            this.f1 = i4;
        }
        if (i5 != this.c0.length) {
            int i6 = i4 + 1;
            this.f1 = i6;
            this.J0 = i4;
            i4 = i6;
        }
        this.K0 = i4;
        int i7 = i4 + 2;
        this.f1 = i7;
        this.L0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.f1 = i;
            this.O0 = i7;
            if (this.v0) {
                int i8 = i4 + 4;
                this.f1 = i8;
                this.N0 = i;
                i = i8;
            }
        } else {
            iqb iqbVar = ((wu1) this.d.n1).e;
            if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.f1;
                this.f1 = i9 + 1;
                this.Q0 = i9;
            } else {
                this.p0 = true;
            }
            int i10 = this.f1;
            int i11 = i10 + 1;
            this.f1 = i11;
            this.U0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.f1 = i12;
                this.R0 = i11;
                i11 = i12;
            } else {
                this.l0 = false;
            }
            this.S0 = i11;
            this.T0 = i11 + 1;
            int i13 = i11 + 3;
            this.f1 = i13;
            this.V0 = i11 + 2;
            if (z) {
                lkfVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                lkfVar2.b = i11 + 4;
                if (lkfVar2.a) {
                    int i14 = i11 + 6;
                    this.f1 = i14;
                    this.a1 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.f1 = i15;
            this.W0 = i13;
            if (this.m0 != 0 || this.n0 != 0) {
                this.X0 = i15;
                int i16 = i13 + 3;
                this.Y0 = i13 + 2;
                int i17 = i13 + 4;
                this.f1 = i17;
                this.Z0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.f1 = i;
            this.M0 = i15;
            if (this.r0) {
                this.D0 = i;
                int i18 = i15 + 3;
                this.E0 = i15 + 2;
                int i19 = i15 + 4;
                this.f1 = i19;
                this.F0 = i18;
                i = i19;
            }
        }
        this.f1 = i + 1;
        this.P0 = i;
    }

    @Override
    public final void D(float f) {
        this.d.D(true);
    }

    @Override
    public final void H(boolean z) {
        a72 a72Var;
        if (!z && (a72Var = this.R) != null && !this.p1) {
            a72Var.f();
        }
    }

    @Override
    public final void I(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.M;
            int i3 = 0;
            int i4 = 1;
            s12 s12Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.f0)};
                int i5 = s12Var.Q2;
                ArrayList<fec> Z = cw6.e0(i5).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Z != null) {
                    int size = Z.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        fec fecVar = Z.get(i6);
                        if (fecVar.offset + fecVar.length > charSequence.length()) {
                            fecVar.length = charSequence.length() - fecVar.offset;
                        }
                    }
                }
                kgc kgcVar = new kgc();
                q1d q1dVar = new q1d();
                kgcVar.todo = q1dVar;
                boolean z3 = this.v0;
                if (z3 && this.u0) {
                    z = true;
                } else {
                    z = false;
                }
                q1dVar.others_can_append = z;
                q1dVar.others_can_complete = z3;
                q1dVar.title = new TLRPC.TL_textWithEntities();
                kgcVar.todo.title.text = charSequence.toString();
                kgcVar.todo.title.entities = Z;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                        ArrayList<fec> Z2 = cw6.e0(i5).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Z2 != null) {
                            int size2 = Z2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                fec fecVar2 = Z2.get(i8);
                                if (fecVar2.offset + fecVar2.length > charSequence2.length()) {
                                    fecVar2.length = charSequence2.length() - fecVar2.offset;
                                }
                            }
                        }
                        ?? tLObject = new TLObject();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tLObject.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        tLObject.title.entities = Z2;
                        tLObject.id = kgcVar.todo.list.size() + 1;
                        kgcVar.todo.list.add(tLObject);
                    }
                }
                sk.X(i5, s12Var.j0(), s12Var.e0() + 1, new se7(this, (wu1) s12Var.n1, kgcVar, (byte) 15));
                return;
            }
            boolean z4 = this.r0;
            pve pveVar = this.O;
            boolean[] zArr = this.d0;
            if (z4 && !this.m1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                        rc9 N = pveVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof in8) {
                                in8 in8Var = (in8) view;
                                if (in8Var.getTop() > pm.M(40.0f)) {
                                    a72 a72Var = this.R;
                                    if (a72Var != null) {
                                        a72Var.f();
                                    }
                                    String M0 = rf6.M0(2131746686, null);
                                    xj5 xj5Var = this.S;
                                    xj5Var.setText(M0);
                                    xj5Var.c(in8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            int i11 = 0;
            while (true) {
                int length = charSequenceArr.length;
                sm8 sm8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && sm8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        pveVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.f0)};
                    int i12 = s12Var.Q2;
                    ArrayList<fec> Z3 = cw6.e0(i12).Z(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Z3 != null) {
                        int size3 = Z3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            fec fecVar3 = Z3.get(i13);
                            if (fecVar3.offset + fecVar3.length > charSequence3.length()) {
                                fecVar3.length = charSequence3.length() - fecVar3.offset;
                            }
                        }
                    }
                    ?? mfcVar = new mfc();
                    soc socVar = new soc();
                    mfcVar.poll = socVar;
                    socVar.multiple_choice = this.q0;
                    socVar.quiz = this.r0;
                    socVar.public_voters = !this.p0;
                    socVar.open_answers = this.l0;
                    socVar.revoting_disabled = !this.j0;
                    socVar.shuffle_answers = this.k0;
                    socVar.subscribers_only = this.b1.a;
                    if (this.c1.a) {
                        ArrayList arrayList = this.e1;
                        if (!arrayList.isEmpty()) {
                            soc socVar2 = mfcVar.poll;
                            socVar2.flags |= 4096;
                            socVar2.countries_iso2.addAll(arrayList);
                        }
                    }
                    soc socVar3 = mfcVar.poll;
                    socVar3.creator = true;
                    int i14 = this.m0;
                    if (i14 != 0) {
                        socVar3.hide_results_until_close = this.o0;
                        socVar3.close_period = i14;
                        socVar3.flags |= 16;
                    } else {
                        int i15 = this.n0;
                        if (i15 != 0) {
                            socVar3.hide_results_until_close = this.o0;
                            socVar3.close_date = i15;
                            socVar3.flags |= 32;
                        }
                    }
                    socVar3.question = new TLRPC.TL_textWithEntities();
                    mfcVar.poll.question.text = charSequence3.toString();
                    mfcVar.poll.question.entities = Z3;
                    ArrayList arrayList2 = new ArrayList(this.b0);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            sm8Var.h(mfcVar.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<fec> Z4 = cw6.e0(i12).Z(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Z4 != null) {
                                int size4 = Z4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    fec fecVar4 = Z4.get(i17);
                                    int i18 = i3;
                                    if (fecVar4.offset + fecVar4.length > charSequence4.length()) {
                                        fecVar4.length = charSequence4.length() - fecVar4.offset;
                                    }
                                    i17++;
                                    i3 = i18;
                                }
                            }
                            i2 = i3;
                            toc tocVar = new toc();
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                            tocVar.text = tL_textWithEntities2;
                            tL_textWithEntities2.text = charSequence4.toString();
                            tocVar.text.entities = Z4;
                            byte[] bArr = new byte[1];
                            tocVar.option = bArr;
                            bArr[i2] = (byte) (mfcVar.poll.answers.size() + 48);
                            if ((this.q0 || this.r0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(mfcVar.poll.answers.size()));
                            }
                            mfcVar.poll.answers.add(tocVar);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    mfcVar.results = new apc();
                    CharSequence m0 = m0(this.h0);
                    if (m0 != null) {
                        mfcVar.results.solution = m0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = m0;
                        ArrayList<fec> Z5 = cw6.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            mfcVar.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(mfcVar.results.solution)) {
                            mfcVar.results.flags |= 16;
                        }
                    }
                    sk.X(i12, s12Var.j0(), s12Var.e0() + 1, new qv0(this, (wu1) s12Var.n1, (Object) mfcVar, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void K() {
        st stVar = this.N;
        if (stVar != null) {
            stVar.f();
        }
        if (this.a0) {
            n0(false);
            a72 a72Var = this.R;
            if (a72Var != null) {
                a72Var.f();
            }
            in8 in8Var = this.v1;
            if (in8Var != null) {
                in8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                pm.x1(this.v1.getEditField());
            }
        }
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.w1;
        s12 s12Var = this.d;
        if (z2) {
            M = pm.M(52.0f);
            s12Var.M = false;
        } else {
            if (s12Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - pm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !s12Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            s12Var.M = z;
        }
        int i4 = M + s12Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        pve pveVar = this.O;
        if (i5 != i4 || pveVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            pveVar.y1(0, 0, 0, this.f);
            pveVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.a0) {
            int M2 = pm.M(50.0f);
            s12 s12Var = this.d;
            if (i > M2 && this.t1 && !pm.E && !s12Var.m()) {
                if (z) {
                    this.s1 = i;
                    gg7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    gg7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                if (z) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                if (this.w1) {
                    i2 += pm.M(120.0f);
                }
                int i3 = i2 + s12Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = s12Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    f0();
                    s12Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        if (z4) {
                            M = -pm.M(120.0f);
                        } else {
                            M = pm.M(120.0f);
                        }
                        d0(M);
                    }
                    this.x1 = this.w1;
                }
            }
            if (this.n1 != i || this.o1 != z) {
                this.n1 = i;
                this.o1 = z;
                boolean z5 = this.t1;
                in8 in8Var = this.v1;
                if (in8Var != null) {
                    if (in8Var.getEditField().isFocused() && ((s12Var.J || this.U) && i > 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.t1 = z2;
                } else {
                    this.t1 = false;
                    z2 = false;
                }
                if (z2 && this.p1) {
                    x0(0);
                }
                if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                    this.q1 = 0;
                    f0();
                    s12Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    pm.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(g12 g12Var) {
        s12 s12Var = this.d;
        try {
            s12Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(rf6.M0(2131743465, null));
        } else if (this.t0) {
            setHeaderTitle(rf6.M0(2131747865, null));
        } else {
            setHeaderTitle(rf6.M0(2131747866, null));
        }
        s12Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
    }

    public final void c0() {
        a72 a72Var = this.R;
        if (a72Var != null) {
            a72Var.setDelegate(null);
            a72Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        st stVar = this.N;
        if (i2 == length) {
            stVar.s(this.J0);
        }
        stVar.i(this.J0);
        B0();
        this.z0 = (this.I0 + this.e0) - 1;
        stVar.g(this.K0);
        stVar.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gn1(this, f, (byte) 3));
        ofFloat.addListener(new s62(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tcd tcdVar;
        if (i == ws7.y0) {
            bm6 bm6Var = (bm6) objArr[0];
            for (Map.Entry entry : ((HashMap) this.i0.c).entrySet()) {
                if (entry.getValue() != null && (tcdVar = (tcd) bm6Var.f(((tcd) entry.getValue()).id)) != null) {
                    entry.setValue(tcdVar);
                }
            }
            sm8 sm8Var = this.C1;
            int size = sm8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                jm8 jm8Var = (jm8) sm8Var.a.get(i3);
                if (jm8Var instanceof om8) {
                    j0((om8) jm8Var, true);
                }
            }
        } else if (i == ws7.r4) {
            w34 w34Var = this.T;
            if (w34Var != null) {
                w34Var.T.n1();
            }
            in8 in8Var = this.v1;
            if (in8Var != null) {
                int currentTextColor = in8Var.getEditField().getCurrentTextColor();
                this.v1.getEditField().setTextColor(-1);
                this.v1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0() {
        boolean z;
        if (!this.r0 && !this.p0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.l0 = false;
        }
        int i = this.R0;
        if (i < 0) {
            return;
        }
        rc9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        gn8 gn8Var = (gn8) N.a;
        if (!z) {
            gn8Var.setChecked(false);
        }
        gn8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    public final boolean g0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(m0(this.f0)) && TextUtils.isEmpty(m0(this.g0)) && TextUtils.isEmpty(m0(this.h0)) && this.C1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.e0 && (z = TextUtils.isEmpty(m0(this.c0[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            if (z2) {
                i = 2131752510;
            } else {
                i = 2131752516;
            }
            String M0 = rf6.M0(i, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (z2) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            bfVar.X = rf6.M0(i2, null);
            alertDialog$Builder.j(rf6.M0(2131747112, null), new te(this) {
                public final i72 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i4) {
                    byte b = r2;
                    i72 i72Var = this.b;
                    switch (b) {
                        case 0:
                            i72Var.d.dismiss();
                            return;
                        default:
                            i72Var.d.C0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131752532, null), new te(this) {
                public final i72 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i4) {
                    byte b = r2;
                    i72 i72Var = this.b;
                    switch (b) {
                        case 0:
                            i72Var.d.dismiss();
                            return;
                        default:
                            i72Var.d.C0();
                            return;
                    }
                }
            });
            bfVar.setOnCancelListener(new kt0(this, (byte) 5));
            bfVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return pm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        rc9 W;
        int i;
        pve pveVar = this.O;
        if (pveVar.getChildCount() <= 1 || (childAt = pveVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = pveVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = pveVar.W(I);
        }
        bb9 bb9Var = (bb9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - pm.M(20.0f);
        if (y > 0 && bb9Var != null && bb9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || bb9Var == null || bb9Var.b() != 1) {
            y = i;
        }
        return pm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(17.0f) + getListTopPadding();
    }

    @Override
    public n12 getHeaderSpec() {
        n12 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.g1;
    }

    @Override
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override
    public int getOwnEmojiSearchPadding() {
        if (this.T != null && this.w1) {
            return pm.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -pm.M(3.0f);
    }

    @Override
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        int i = ave.u5;
        pve pveVar = this.O;
        arrayList.add(new dwe(pveVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pveVar, 16, new Class[]{b72.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        int i2 = ave.j7;
        arrayList.add(new dwe(pveVar, 262144, new Class[]{xi5.class}, new String[]{"textView2"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.g6;
        arrayList.add(new dwe(pveVar, 8388608, new Class[]{in8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(pveVar, 8388608, new Class[]{in8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(pveVar, 262144, new Class[]{in8.class}, new String[]{"textView2"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pveVar, 0, new Class[]{in8.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        int i4 = ave.e7;
        arrayList.add(new dwe(pveVar, 0, new Class[]{in8.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i4));
        arrayList.add(new dwe(pveVar, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        int i5 = ave.H6;
        arrayList.add(new dwe(pveVar, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i5));
        arrayList.add(new dwe(pveVar, 32, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i5));
        arrayList.add(new dwe(pveVar, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i4));
        return arrayList;
    }

    public final void h0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3 = this.r0;
        CharSequence[] charSequenceArr = this.c0;
        boolean z4 = false;
        if (z3) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.d0;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().r4.Z2.f();
            i3 = getMessagesController().r4.a3.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(m0(this.g0)) || this.g0.length() <= this.h1) && ((TextUtils.isEmpty(m0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(m0(this.f0)) && this.f0.length() <= i2)) {
            z = true;
        } else {
            z = false;
        }
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(m0(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z5 = true;
                    break;
                }
                i6++;
                z5 = true;
            }
            i5++;
        }
        if (i6 < 1 || (this.r0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && this.C1.a.size() <= 0) {
            this.w0 = true;
            z2 = true;
        } else {
            this.w0 = false;
            z2 = false;
        }
        s12 s12Var = this.d;
        if (z2 && !s12Var.J && !this.p1) {
            z4 = true;
        }
        s12Var.M = z4;
        this.m1 = z;
        s12Var.D(true);
    }

    public final void i0(rre rreVar, boolean z) {
        if (this.n0 != 0) {
            rreVar.q(rf6.M0(2131746661, null), rf6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            rreVar.q(rf6.M0(2131746663, null), rf6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            rreVar.q(rf6.M0(2131746661, null), null, z, false);
        }
    }

    public final void j0(om8 om8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = om8Var.b;
        yq yqVar = this.i0;
        boolean containsKey = ((HashMap) yqVar.d).containsKey(str);
        tcd tcdVar = (tcd) ((HashMap) yqVar.c).get(om8Var.b);
        zn0 zn0Var = om8Var.s;
        ImageReceiver imageReceiver = om8Var.a;
        if (!containsKey && !(tcdVar instanceof jdd)) {
            z2 = false;
        } else {
            z2 = true;
        }
        om8Var.r.a(z2, z);
        om8Var.n = tcdVar;
        if (tcdVar != null && (photo = tcdVar.photo) != null) {
            TLRPC.PhotoSize y = le4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(tq5.f(le4.y(tcdVar.photo.sizes, pm.M(36.0f), false, y, true), tcdVar.photo), "48_48", tq5.f(y, tcdVar.photo), "48_48_b", null, 0L, null, tcdVar, 1);
            zn0Var.a(true, z);
            return;
        }
        zn0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= pm.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-pm.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.in8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i72.l0(android.view.View, in8, boolean):void");
    }

    @Override
    public final boolean m() {
        if (this.p1) {
            n0(true);
            return true;
        }
        return false;
    }

    @Override
    public final void n() {
        if (!this.V && !this.p1 && !this.u1 && !this.w1) {
            o0();
        }
    }

    public final void n0(boolean z) {
        if (this.a0) {
            if (this.p1) {
                w34 w34Var = this.T;
                w34Var.T.I0();
                w34Var.M.scrollTo(0, 0);
                w34Var.C(1);
                w34Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                x0(0);
            }
            if (z) {
                w34 w34Var2 = this.T;
                if (w34Var2 != null && w34Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new p62(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new s62(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    public final void o0() {
        w34 w34Var;
        jz1 emojiButton;
        if (!this.p1 && (w34Var = this.T) != null && w34Var.getVisibility() != 8) {
            in8 in8Var = this.v1;
            if (in8Var != null && (emojiButton = in8Var.getEmojiButton()) != null) {
                emojiButton.j(hz1.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override
    public final boolean p() {
        return this.m1;
    }

    public final void p0(in8 in8Var, boolean z) {
        rc9 W;
        if (this.a0 && z) {
            if (this.v1 == in8Var && this.p1 && this.w1) {
                k0();
                this.p1 = false;
            }
            in8 in8Var2 = this.v1;
            this.v1 = in8Var;
            in8Var.setEmojiButtonVisibility(true);
            jz1 emojiButton = in8Var.getEmojiButton();
            hz1 hz1Var = hz1.e;
            emojiButton.j(hz1Var, false);
            pve pveVar = this.O;
            View I = pveVar.I(in8Var);
            if (I == null) {
                W = null;
            } else {
                W = pveVar.W(I);
            }
            a72 a72Var = this.R;
            if (a72Var != null) {
                a72Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof in8) && a72Var.getDelegate() != view) {
                        a72Var.setDelegate((in8) view);
                    }
                }
            }
            if (in8Var2 != null && in8Var2 != in8Var) {
                if (this.p1) {
                    k0();
                    n0(false);
                    t0();
                }
                in8Var2.setEmojiButtonVisibility(false);
                in8Var2.getEmojiButton().j(hz1Var, false);
            }
        }
    }

    @Override
    public final boolean q() {
        w34 w34Var = this.T;
        if (w34Var != null && w34Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(in8 in8Var) {
        this.v1 = in8Var;
        if (this.p1) {
            k0();
            t0();
            return;
        }
        x0(1);
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(int i) {
        int i2;
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.z1 = u0(eVar, i2, new m62(this, i, (byte) 0), new ro1(this, (byte) 29));
    }

    @Override
    public final void requestLayout() {
        if (this.x0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.p1) {
            n0(true);
            return true;
        } else if (!g0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void s0(int i) {
        s12 s12Var;
        e eVar;
        sm8 sm8Var = this.C1;
        if (sm8Var.b(i) != null) {
            jm8 b = sm8Var.b(i);
            if (b != null && (s12Var = this.d) != null && (eVar = s12Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof nm8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((nm8) b).b);
                    PhotoViewer.q0().U1(parentActivity, null, null);
                    PhotoViewer.q0().p1(arrayList, 0, 14, false, new t62(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof tm8) {
                    tm8 tm8Var = (tm8) b;
                    zw2.e().m(parentActivity);
                    zw2.e().l(new pe(this, i, (byte) 5));
                    zw2 e = zw2.e();
                    TLRPC.Document document = tm8Var.b;
                    if (z77.T2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, tm8Var.c, this.c, 200);
                    return;
                } else if (b instanceof mm8) {
                    mm8 mm8Var = (mm8) b;
                    String str = mm8Var.d;
                    z0(i, new bp1(str, pm.j0(mm8Var.e, true, true) + " " + mm8Var.f, (byte) 1), pm.M(240.0f), pm.M(60.0f));
                    return;
                } else if (b instanceof rm8) {
                    rm8 rm8Var = (rm8) b;
                    TLRPC.Document I0 = rm8Var.b.I0();
                    String C1 = z77.C1(I0);
                    z0(i, new q(C1, z77.A1(I0) + " - " + rf6.R((int) z77.K0(I0)), rm8Var, (byte) 1), pm.M(240.0f), pm.M(60.0f));
                    return;
                } else if (b instanceof qm8) {
                    z0(i, new u12((qm8) b, (byte) 1), pm.M(300.0f), (pm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof om8) {
                    om8 om8Var = (om8) b;
                    sk.d0(getContext(), this.c, om8Var.b, om8Var.n, new m62(this, i, (byte) 1), new n62(this, i, (byte) 0));
                    return;
                } else {
                    r0(i);
                    return;
                }
            }
            return;
        }
        r0(i);
    }

    public void setDelegate(h72 h72Var) {
        this.y0 = h72Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        in8 in8Var = this.v1;
        s12 s12Var = this.d;
        if (in8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = in8Var.getEditField();
            editField.requestFocus();
            s12Var.v(editField);
        }
        if (pm.D) {
            i = 0;
        } else {
            i = 2;
        }
        x0(i);
        if (!pm.D && !this.t1 && !pm.E && !s12Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            pm.r(o1Var);
            pm.i3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(ave.u0(ave.Ql, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v0(int i, jm8 jm8Var) {
        int i2;
        sm8 sm8Var = this.C1;
        if (jm8Var != null) {
            sm8Var.a.put(i, jm8Var);
        } else {
            sm8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.C0;
        } else if (i == -3) {
            i2 = this.E0;
        } else {
            int i3 = this.I0;
            if (i3 >= 0 && i >= 0 && i < this.e0) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            rc9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof in8) {
                    ((in8) view).e.a(jm8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (jm8Var instanceof om8) {
            om8 om8Var = (om8) jm8Var;
            String str = om8Var.b;
            ye2 ye2Var = new ye2(this, jm8Var, (byte) 11);
            yq yqVar = this.i0;
            HashMap hashMap = (HashMap) yqVar.d;
            HashMap hashMap2 = (HashMap) yqVar.c;
            if (hashMap2.containsKey(str)) {
                ye2Var.a((tcd) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(ye2Var);
                if (!containsKey) {
                    pce pceVar = new pce();
                    pceVar.message = str;
                    ConnectionsManager.getInstance(yqVar.b).sendRequestTyped(pceVar, new mc((byte) 0), new cd7(yqVar, str, (byte) 24));
                }
            }
            j0(om8Var, false);
        }
        h0();
    }

    @Override
    public final void w() {
        this.W = true;
        s12 s12Var = this.d;
        s12Var.B2.r.remove(this);
        ws7.f(s12Var.Q2).n(this, ws7.y0);
        if (this.a0) {
            ws7.e().n(this, ws7.r4);
            w34 w34Var = this.T;
            if (w34Var != null) {
                s12Var.B2.removeView(w34Var);
            }
        }
    }

    public final void w0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i72.w0(int, android.view.View):void");
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        in8 in8Var;
        if (this.a0) {
            jz1 jz1Var = null;
            s12 s12Var = this.d;
            if (i == 1) {
                w34 w34Var = this.T;
                if (w34Var != null && w34Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                w34 w34Var2 = this.T;
                if (w34Var2 != null && w34Var2.g1 != zhf.w0) {
                    s12Var.B2.removeView(w34Var2);
                    this.T = null;
                    w34Var2 = null;
                }
                if (w34Var2 == null) {
                    w34 w34Var3 = new w34(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = w34Var3;
                    w34Var3.c = 3;
                    w34Var3.A0 = false;
                    w34Var3.z2 = false;
                    w34Var3.setShouldDrawBackground(false);
                    w34 w34Var4 = this.T;
                    w34Var4.Y0 = false;
                    w34Var4.setVisibility(8);
                    if (s12Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new r62(this));
                    s12Var.B2.addView(this.T);
                    this.T.setBottomInset(s12Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                w34 w34Var5 = this.T;
                if (this.r1 <= 0) {
                    if (s12Var.m()) {
                        this.r1 = pm.M(150.0f);
                    } else {
                        this.r1 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (s12Var.m()) {
                        this.s1 = pm.M(150.0f);
                    } else {
                        this.s1 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    }
                }
                if (s12Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var5.getLayoutParams();
                layoutParams.height = s12Var.W.e + i2;
                w34Var5.setLayoutParams(layoutParams);
                if (!pm.E && !s12Var.m() && (in8Var = this.v1) != null) {
                    s12Var.j(in8Var.getEditField());
                }
                this.q1 = i2;
                f0();
                s12Var.B2.requestLayout();
                in8 in8Var2 = this.v1;
                if (in8Var2 != null) {
                    jz1Var = in8Var2.getEmojiButton();
                }
                if (jz1Var != null) {
                    jz1Var.j(hz1.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new p62(this, (byte) 1));
                    ofFloat.addListener(new s62(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            in8 in8Var3 = this.v1;
            if (in8Var3 != null) {
                jz1Var = in8Var3.getEmojiButton();
            }
            if (jz1Var != null) {
                jz1Var.j(hz1.e, true);
            }
            w34 w34Var6 = this.T;
            if (w34Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (pm.D || pm.E) {
                    w34Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            f0();
            s12Var.B2.requestLayout();
        }
    }

    public final void y0(int i) {
        rc9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof in8) {
                in8 in8Var = (in8) view;
                if (in8Var.getTop() > pm.M(40.0f)) {
                    a72 a72Var = this.R;
                    if (a72Var != null) {
                        a72Var.f();
                    }
                    String M0 = rf6.M0(2131746713, null);
                    xj5 xj5Var = this.S;
                    xj5Var.setText(M0);
                    xj5Var.c(in8Var.getCheckBox());
                    ImageView imageView = xj5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + pm.M(48.0f));
                    xj5Var.setTranslationY(xj5Var.getTranslationY() + pm.M(10.0f));
                }
            }
        }
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void z0(int i, zjf zjfVar, int i2, int i3) {
        wx5 I = wx5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232346, rf6.M0(2131745800, null), new n62(this, i, (byte) 1), false);
        I.b(2131232123, rf6.M0(2131751521, null), new n62(this, i, (byte) 2), true);
        ny9 ny9Var = new ny9(getContext(), this.c);
        I.p = new wm1(ny9Var, (byte) 1);
        I.j0 = pm.M(185.0f);
        I.b0();
        ny9Var.e(I);
        cn0 c = ny9Var.n.c(null, null, false);
        c.q(u3h.k(ny9Var.b));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(16.0f));
        ny9Var.J = c;
        ny9Var.I = (Drawable) zjfVar.a(ny9Var.s);
        Point point = pm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - pm.M(8.0f), i5 - pm.M(8.0f), pm.M(8.0f) + i6, pm.M(8.0f) + i7);
        ny9Var.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) ny9Var.y.getLayoutParams()).gravity = 1;
        ny9Var.P = true;
        ny9Var.show();
    }
}
