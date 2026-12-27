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
public final class oa2 extends h42 implements hrd, a6b, a38 {
    public static final d93 H1 = ye2.V;
    public boolean A0;
    public df A1;
    public int B0;
    public int B1;
    public int C0;
    public final ey8 C1;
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
    public final ma2 N;
    public int N0;
    public final esd O;
    public int O0;
    public final da2 P;
    public int P0;
    public final v52 Q;
    public int Q0;
    public final fa2 R;
    public int R0;
    public final os5 S;
    public int S0;
    public j94 T;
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
    public final die b1;
    public final CharSequence[] c0;
    public final die c1;
    public final boolean[] d0;
    public final die[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final f5f i0;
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
    public vy8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public na2 y0;
    public final Paint y1;
    public int z0;
    public z61 z1;

    public oa2(t42 t42Var, Context context, boolean z, krd krdVar, Boolean bool) {
        super(t42Var, krdVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        die dieVar = new die(this);
        this.b1 = dieVar;
        die dieVar2 = new die(this);
        this.c1 = dieVar2;
        this.d1 = new die[]{dieVar, dieVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 19);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new ey8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = mfe.h(k5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        C0();
        paint.setColor(ord.u0(ord.Ql, this.c));
        this.d.B2.r.add(this);
        ma2 ma2Var = new ma2(this, context, (byte) 0);
        this.N = ma2Var;
        esd esdVar = new esd(context, null, (byte) 3);
        this.O = esdVar;
        setBlur3Capture(esdVar);
        this.r = true;
        this.n = true;
        da2 da2Var = new da2(this);
        this.P = da2Var;
        esdVar.setItemAnimator(da2Var);
        arrayList.clear();
        da2Var.m = false;
        da2Var.C = false;
        da2Var.o(d93.h);
        da2Var.n(350L);
        esdVar.setClipToPadding(false);
        esdVar.setVerticalScrollBarEnabled(false);
        esdVar.setSections(true);
        v52 v52Var = new v52(this, an.M(65.0f) + this.d.W.c, esdVar, (byte) 3);
        this.Q = v52Var;
        esdVar.setLayoutManager(v52Var);
        v52Var.O = true;
        new e76(new i40(this, (byte) 3)).h(esdVar);
        addView(esdVar, tzg.e(-1, -1, 51));
        esdVar.setPreserveFocusAfterLayout(true);
        esdVar.setAdapter(ma2Var);
        esdVar.setOnItemClickListener(new u92(this, krdVar, t42Var, context));
        esdVar.setOnScrollListener(new x(this, (byte) 23));
        os5 os5Var = new os5(context, 4);
        this.S = os5Var;
        os5Var.setAlpha(0.0f);
        os5Var.setVisibility(4);
        addView(os5Var, tzg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = kq7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new f5f(this.d.Q2);
        e38.f(this.d.Q2).b(this, e38.y0);
        if (p) {
            e38.e().b(this, e38.r4);
            ?? czbVar = new czb(context, this.d.Q2, null, krdVar);
            this.R = czbVar;
            czbVar.H = true;
            czbVar.I = true;
            czbVar.setHorizontalPadding(an.M(24.0f));
            addView((View) czbVar, tzg.e(-2, 160, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        if (this.M) {
            return getMessagesController().r4.O3.f();
        }
        return getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        t42 t42Var = this.d;
        if (t42Var != null) {
            return t42Var.Q2;
        }
        return mfe.w0;
    }

    private kq7 getMessagesController() {
        return kq7.w1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = an.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static z61 v0(e eVar, int i, qhe qheVar, tq1 tq1Var) {
        if (eVar == null) {
            return null;
        }
        z61 z61Var = new z61(eVar.getContext(), eVar, eVar.getResourceProvider(), tq1Var);
        z61Var.g3 = new aa2(z61Var, qheVar, eVar);
        z61Var.h3 = new ba2(qheVar, z61Var);
        z61Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        z61Var.X0(1, true);
        z61Var.Z(i);
        z61Var.y4 = new s92(qheVar, (byte) 0);
        z61Var.b1 = new ca2(z61Var, qheVar, eVar);
        z61Var.c1 = new a31(qheVar, z61Var, (byte) 29);
        z61Var.v0();
        z61Var.u(true, false);
        z61Var.show();
        return z61Var;
    }

    public final void A0(int i, rhe rheVar, int i2, int i3) {
        y66 I = y66.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232346, qo6.M0(2131745833, null), new r92(this, i, (byte) 1), false);
        I.b(2131232123, qo6.M0(2131751521, null), new r92(this, i, (byte) 2), true);
        ica icaVar = new ica(getContext(), this.c);
        I.p = new zo1(icaVar, (byte) 1);
        I.j0 = an.M(185.0f);
        I.b0();
        icaVar.e(I);
        eo0 c = icaVar.n.c(null, null, false);
        c.q(r1g.k(icaVar.b));
        c.r(an.M(8.0f));
        c.V.e = true;
        c.s(an.M(16.0f));
        icaVar.J = c;
        icaVar.I = (Drawable) rheVar.a(icaVar.s);
        Point point = an.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - an.M(8.0f), i5 - an.M(8.0f), an.M(8.0f) + i6, an.M(8.0f) + i7);
        icaVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) icaVar.y.getLayoutParams()).gravity = 1;
        icaVar.P = true;
        icaVar.show();
    }

    @Override
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        krd krdVar = this.c;
        try {
            int u0 = ord.u0(ord.H6, krdVar);
            int u02 = ord.u0(ord.e7, krdVar);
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
                esd esdVar = this.O;
                if (esdVar != null) {
                    for (int i = 0; i < esdVar.getChildCount(); i++) {
                        View childAt = esdVar.getChildAt(i);
                        if (childAt instanceof hod) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void C0() {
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
        die dieVar = this.b1;
        dieVar.b = -1;
        die dieVar2 = this.c1;
        dieVar2.b = -1;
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
            TLRPC.Chat chat = ((rx1) this.d.n1).e;
            if (yg2.T(chat) && !chat.megagroup) {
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
                dieVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                dieVar2.b = i11 + 4;
                if (dieVar2.a) {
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
        fa2 fa2Var;
        if (!z && (fa2Var = this.R) != null && !this.p1) {
            fa2Var.f();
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
            t42 t42Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {n0(this.f0)};
                int i5 = t42Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z = q57.e0(i5).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Z != null) {
                    int size = Z.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.MessageEntity messageEntity = Z.get(i6);
                        if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                            messageEntity.length = charSequence.length() - messageEntity.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                r9c r9cVar = new r9c();
                tL_messageMediaToDo.todo = r9cVar;
                boolean z3 = this.v0;
                if (z3 && this.u0) {
                    z = true;
                } else {
                    z = false;
                }
                r9cVar.others_can_append = z;
                r9cVar.others_can_complete = z3;
                r9cVar.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Z;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Z2 = q57.e0(i5).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Z2 != null) {
                            int size2 = Z2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.MessageEntity messageEntity2 = Z2.get(i8);
                                if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                    messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                                }
                            }
                        }
                        ?? tLObject = new TLObject();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tLObject.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        tLObject.title.entities = Z2;
                        tLObject.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(tLObject);
                    }
                }
                dl.X(i5, t42Var.k0(), t42Var.f0() + 1, new vo7(this, (rx1) t42Var.n1, tL_messageMediaToDo, (byte) 14));
                return;
            }
            boolean z4 = this.r0;
            esd esdVar = this.O;
            boolean[] zArr = this.d0;
            if (z4 && !this.m1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                        pp9 N = esdVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof vy8) {
                                vy8 vy8Var = (vy8) view;
                                if (vy8Var.getTop() > an.M(40.0f)) {
                                    fa2 fa2Var = this.R;
                                    if (fa2Var != null) {
                                        fa2Var.f();
                                    }
                                    String M0 = qo6.M0(2131746719, null);
                                    os5 os5Var = this.S;
                                    os5Var.setText(M0);
                                    os5Var.c(vy8Var.getCheckBox());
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
                ey8 ey8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && ey8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        esdVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {n0(this.f0)};
                    int i12 = t42Var.Q2;
                    ArrayList<TLRPC.MessageEntity> Z3 = q57.e0(i12).Z(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Z3 != null) {
                        int size3 = Z3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            TLRPC.MessageEntity messageEntity3 = Z3.get(i13);
                            if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                                messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                            }
                        }
                    }
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                    TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                    tL_messageMediaPoll.poll = tL_poll;
                    tL_poll.multiple_choice = this.q0;
                    tL_poll.quiz = this.r0;
                    tL_poll.public_voters = !this.p0;
                    tL_poll.open_answers = this.l0;
                    tL_poll.revoting_disabled = !this.j0;
                    tL_poll.shuffle_answers = this.k0;
                    tL_poll.subscribers_only = this.b1.a;
                    if (this.c1.a) {
                        ArrayList arrayList = this.e1;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.m0;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.o0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.n0;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.o0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Z3;
                    ArrayList arrayList2 = new ArrayList(this.b0);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                            ey8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Z4 = q57.e0(i12).Z(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Z4 != null) {
                                int size4 = Z4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    TLRPC.MessageEntity messageEntity4 = Z4.get(i17);
                                    int i18 = i3;
                                    if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                        messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                    }
                                    i17++;
                                    i3 = i18;
                                }
                            }
                            i2 = i3;
                            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                            tL_pollAnswer.text = tL_textWithEntities2;
                            tL_textWithEntities2.text = charSequence4.toString();
                            tL_pollAnswer.text.entities = Z4;
                            byte[] bArr = new byte[1];
                            tL_pollAnswer.option = bArr;
                            bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                            if ((this.q0 || this.r0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                            }
                            tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                    CharSequence n0 = n0(this.h0);
                    if (n0 != null) {
                        tL_messageMediaPoll.results.solution = n0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = n0;
                        ArrayList<TLRPC.MessageEntity> Z5 = q57.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    dl.X(i12, t42Var.k0(), t42Var.f0() + 1, new bx0(this, (rx1) t42Var.n1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void K() {
        ma2 ma2Var = this.N;
        if (ma2Var != null) {
            ma2Var.f();
        }
        if (this.a0) {
            o0(false);
            fa2 fa2Var = this.R;
            if (fa2Var != null) {
                fa2Var.f();
            }
            vy8 vy8Var = this.v1;
            if (vy8Var != null) {
                vy8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                an.x1(this.v1.getEditField());
            }
        }
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.w1;
        t42 t42Var = this.d;
        if (z2) {
            M = an.M(52.0f);
            t42Var.M = false;
        } else {
            if (t42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - an.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !t42Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            t42Var.M = z;
        }
        int i4 = M + t42Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        esd esdVar = this.O;
        if (i5 != i4 || esdVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            esdVar.y1(0, 0, 0, this.f);
            esdVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        g0();
        if (this.a0) {
            int M2 = an.M(50.0f);
            t42 t42Var = this.d;
            if (i > M2 && this.t1 && !an.E && !t42Var.m()) {
                if (z) {
                    this.s1 = i;
                    kq7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    kq7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                if (z) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                if (this.w1) {
                    i2 += an.M(120.0f);
                }
                int i3 = i2 + t42Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = t42Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    g0();
                    t42Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        if (z4) {
                            M = -an.M(120.0f);
                        } else {
                            M = an.M(120.0f);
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
                vy8 vy8Var = this.v1;
                if (vy8Var != null) {
                    if (vy8Var.getEditField().isFocused() && ((t42Var.J || this.U) && i > 0)) {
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
                    y0(0);
                }
                if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                    this.q1 = 0;
                    g0();
                    t42Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    an.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(h42 h42Var) {
        t42 t42Var = this.d;
        try {
            t42Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(qo6.M0(2131743501, null));
        } else if (this.t0) {
            setHeaderTitle(qo6.M0(2131747898, null));
        } else {
            setHeaderTitle(qo6.M0(2131747899, null));
        }
        t42Var.D(true);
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
        hashSet.add(Integer.valueOf(ord.Rl));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.Ei));
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.V6));
    }

    public final void c0() {
        fa2 fa2Var = this.R;
        if (fa2Var != null) {
            fa2Var.setDelegate(null);
            fa2Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        ma2 ma2Var = this.N;
        if (i2 == length) {
            ma2Var.s(this.J0);
        }
        ma2Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        ma2Var.g(this.K0);
        ma2Var.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new lp1(this, f, (byte) 3));
        ofFloat.addListener(new w92(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == e38.y0) {
            fv6 fv6Var = (fv6) objArr[0];
            for (Map.Entry entry : this.i0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) fv6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            ey8 ey8Var = this.C1;
            int size = ey8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                vx8 vx8Var = (vx8) ey8Var.a.get(i3);
                if (vx8Var instanceof ay8) {
                    k0((ay8) vx8Var, true);
                }
            }
        } else if (i == e38.r4) {
            j94 j94Var = this.T;
            if (j94Var != null) {
                j94Var.T.n1();
            }
            vy8 vy8Var = this.v1;
            if (vy8Var != null) {
                int currentTextColor = vy8Var.getEditField().getCurrentTextColor();
                this.v1.getEditField().setTextColor(-1);
                this.v1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void f0() {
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
        pp9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        ty8 ty8Var = (ty8) N.a;
        if (!z) {
            ty8Var.setChecked(false);
        }
        ty8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return an.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        pp9 W;
        int i;
        esd esdVar = this.O;
        if (esdVar.getChildCount() <= 1 || (childAt = esdVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = esdVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = esdVar.W(I);
        }
        yn9 yn9Var = (yn9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - an.M(20.0f);
        if (y > 0 && yn9Var != null && yn9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || yn9Var == null || yn9Var.b() != 1) {
            y = i;
        }
        return an.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override
    public int getFirstOffset() {
        return an.M(17.0f) + getListTopPadding();
    }

    @Override
    public o42 getHeaderSpec() {
        o42 headerSpec = super.getHeaderSpec();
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
            return an.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -an.M(3.0f);
    }

    @Override
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        int i = ord.u5;
        esd esdVar = this.O;
        arrayList.add(new ssd(esdVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(esdVar, 16, new Class[]{ga2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        int i2 = ord.j7;
        arrayList.add(new ssd(esdVar, 262144, new Class[]{or5.class}, new String[]{"textView2"}, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.g6;
        arrayList.add(new ssd(esdVar, 8388608, new Class[]{vy8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(esdVar, 8388608, new Class[]{vy8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(esdVar, 262144, new Class[]{vy8.class}, new String[]{"textView2"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(esdVar, 0, new Class[]{vy8.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        int i4 = ord.e7;
        arrayList.add(new ssd(esdVar, 0, new Class[]{vy8.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i4));
        arrayList.add(new ssd(esdVar, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        int i5 = ord.H6;
        arrayList.add(new ssd(esdVar, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i5));
        arrayList.add(new ssd(esdVar, 32, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i5));
        arrayList.add(new ssd(esdVar, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i4));
        return arrayList;
    }

    public final boolean h0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(n0(this.f0)) && TextUtils.isEmpty(n0(this.g0)) && TextUtils.isEmpty(n0(this.h0)) && this.C1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.e0 && (z = TextUtils.isEmpty(n0(this.c0[i3]))); i3++) {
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
            String M0 = qo6.M0(i, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (z2) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            dfVar.X = qo6.M0(i2, null);
            alertDialog$Builder.j(qo6.M0(2131747145, null), new ve(this) {
                public final oa2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i4) {
                    byte b = r2;
                    oa2 oa2Var = this.b;
                    switch (b) {
                        case 0:
                            oa2Var.d.dismiss();
                            return;
                        default:
                            oa2Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131752532, null), new ve(this) {
                public final oa2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i4) {
                    byte b = r2;
                    oa2 oa2Var = this.b;
                    switch (b) {
                        case 0:
                            oa2Var.d.dismiss();
                            return;
                        default:
                            oa2Var.d.D0();
                            return;
                    }
                }
            });
            dfVar.setOnCancelListener(new tu0(this, (byte) 5));
            dfVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    public final void i0() {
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
                if (!TextUtils.isEmpty(n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().r4.Y2.f();
            i3 = getMessagesController().r4.Z2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(n0(this.g0)) || this.g0.length() <= this.h1) && ((TextUtils.isEmpty(n0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(n0(this.f0)) && this.f0.length() <= i2)) {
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
            if (!TextUtils.isEmpty(n0(charSequenceArr[i5]))) {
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
        t42 t42Var = this.d;
        if (z2 && !t42Var.J && !this.p1) {
            z4 = true;
        }
        t42Var.M = z4;
        this.m1 = z;
        t42Var.D(true);
    }

    public final void j0(hod hodVar, boolean z) {
        if (this.n0 != 0) {
            hodVar.q(qo6.M0(2131746694, null), qo6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            hodVar.q(qo6.M0(2131746696, null), qo6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            hodVar.q(qo6.M0(2131746694, null), null, z, false);
        }
    }

    public final void k0(ay8 ay8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = ay8Var.b;
        f5f f5fVar = this.i0;
        boolean containsKey = f5fVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) f5fVar.b.get(ay8Var.b);
        bp0 bp0Var = ay8Var.s;
        ImageReceiver imageReceiver = ay8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ay8Var.r.a(z2, z);
        ay8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y = hk4.y(photo.sizes, 40, false, null, false);
            imageReceiver.Y(oz5.f(hk4.y(webPage.photo.sizes, an.M(36.0f), false, y, true), webPage.photo), "48_48", oz5.f(y, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            bp0Var.a(true, z);
            return;
        }
        bp0Var.a(false, z);
        imageReceiver.f();
    }

    public final void l0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= an.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-an.M(120.0f));
        }
    }

    @Override
    public final boolean m() {
        if (this.p1) {
            o0(true);
            return true;
        }
        return false;
    }

    public final void m0(android.view.View r11, defpackage.vy8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.m0(android.view.View, vy8, boolean):void");
    }

    @Override
    public final void n() {
        if (!this.V && !this.p1 && !this.u1 && !this.w1) {
            p0();
        }
    }

    public final void o0(boolean z) {
        if (this.a0) {
            if (this.p1) {
                j94 j94Var = this.T;
                j94Var.T.I0();
                j94Var.M.scrollTo(0, 0);
                j94Var.C(1);
                j94Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                j94 j94Var2 = this.T;
                if (j94Var2 != null && j94Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new t92(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new w92(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                p0();
            }
        }
    }

    @Override
    public final boolean p() {
        return this.m1;
    }

    public final void p0() {
        j94 j94Var;
        h22 emojiButton;
        if (!this.p1 && (j94Var = this.T) != null && j94Var.getVisibility() != 8) {
            vy8 vy8Var = this.v1;
            if (vy8Var != null && (emojiButton = vy8Var.getEmojiButton()) != null) {
                emojiButton.j(f22.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override
    public final boolean q() {
        j94 j94Var = this.T;
        if (j94Var != null && j94Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(vy8 vy8Var, boolean z) {
        pp9 W;
        if (this.a0 && z) {
            if (this.v1 == vy8Var && this.p1 && this.w1) {
                l0();
                this.p1 = false;
            }
            vy8 vy8Var2 = this.v1;
            this.v1 = vy8Var;
            vy8Var.setEmojiButtonVisibility(true);
            h22 emojiButton = vy8Var.getEmojiButton();
            f22 f22Var = f22.e;
            emojiButton.j(f22Var, false);
            esd esdVar = this.O;
            View I = esdVar.I(vy8Var);
            if (I == null) {
                W = null;
            } else {
                W = esdVar.W(I);
            }
            fa2 fa2Var = this.R;
            if (fa2Var != null) {
                fa2Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof vy8) && fa2Var.getDelegate() != view) {
                        fa2Var.setDelegate((vy8) view);
                    }
                }
            }
            if (vy8Var2 != null && vy8Var2 != vy8Var) {
                if (this.p1) {
                    l0();
                    o0(false);
                    u0();
                }
                vy8Var2.setEmojiButtonVisibility(false);
                vy8Var2.getEmojiButton().j(f22Var, false);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(vy8 vy8Var) {
        this.v1 = vy8Var;
        if (this.p1) {
            l0();
            u0();
            return;
        }
        y0(1);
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
            o0(true);
            return true;
        } else if (!h0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void s0(int i) {
        int i2;
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.z1 = v0(eVar, i2, new q92(this, i, (byte) 0), new tq1(this, (byte) 29));
    }

    public void setDelegate(na2 na2Var) {
        this.y0 = na2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        t42 t42Var;
        e eVar;
        ey8 ey8Var = this.C1;
        if (ey8Var.b(i) != null) {
            vx8 b = ey8Var.b(i);
            if (b != null && (t42Var = this.d) != null && (eVar = t42Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof zx8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((zx8) b).b);
                    PhotoViewer.s0().U1(parentActivity, null, null);
                    PhotoViewer.s0().p1(arrayList, 0, 14, false, new x92(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof fy8) {
                    fy8 fy8Var = (fy8) b;
                    h13.e().m(parentActivity);
                    h13.e().l(new re(this, i, (byte) 4));
                    h13 e = h13.e();
                    TLRPC.Document document = fy8Var.b;
                    if (vh7.R2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, fy8Var.c, this.c, 200);
                    return;
                } else if (b instanceof yx8) {
                    yx8 yx8Var = (yx8) b;
                    String str = yx8Var.d;
                    A0(i, new ar1(str, an.j0(yx8Var.e, true, true) + " " + yx8Var.f, (byte) 1), an.M(240.0f), an.M(60.0f));
                    return;
                } else if (b instanceof dy8) {
                    dy8 dy8Var = (dy8) b;
                    TLRPC.Document I0 = dy8Var.b.I0();
                    String B1 = vh7.B1(I0);
                    A0(i, new q(B1, vh7.z1(I0) + " - " + qo6.R((int) vh7.K0(I0)), dy8Var, (byte) 1), an.M(240.0f), an.M(60.0f));
                    return;
                } else if (b instanceof cy8) {
                    A0(i, new v42((cy8) b, (byte) 1), an.M(300.0f), (an.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof ay8) {
                    ay8 ay8Var = (ay8) b;
                    dl.d0(getContext(), this.c, ay8Var.b, ay8Var.n, new q92(this, i, (byte) 1), new r92(this, i, (byte) 0));
                    return;
                } else {
                    s0(i);
                    return;
                }
            }
            return;
        }
        s0(i);
    }

    public final void u0() {
        int i;
        vy8 vy8Var = this.v1;
        t42 t42Var = this.d;
        if (vy8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = vy8Var.getEditField();
            editField.requestFocus();
            t42Var.v(editField);
        }
        if (an.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!an.D && !this.t1 && !an.E && !t42Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            an.r(o1Var);
            an.i3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(ord.u0(ord.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.W = true;
        t42 t42Var = this.d;
        t42Var.B2.r.remove(this);
        e38.f(t42Var.Q2).n(this, e38.y0);
        if (this.a0) {
            e38.e().n(this, e38.r4);
            j94 j94Var = this.T;
            if (j94Var != null) {
                t42Var.B2.removeView(j94Var);
            }
        }
    }

    public final void w0(int i, vx8 vx8Var) {
        int i2;
        ey8 ey8Var = this.C1;
        if (vx8Var != null) {
            ey8Var.a.put(i, vx8Var);
        } else {
            ey8Var.a.remove(i);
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
            pp9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof vy8) {
                    ((vy8) view).e.a(vx8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (vx8Var instanceof ay8) {
            ay8 ay8Var = (ay8) vx8Var;
            String str = ay8Var.b;
            vi2 vi2Var = new vi2(this, vx8Var, (byte) 11);
            f5f f5fVar = this.i0;
            HashMap hashMap = f5fVar.c;
            HashMap hashMap2 = f5fVar.b;
            if (hashMap2.containsKey(str)) {
                vi2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(vi2Var);
                if (!containsKey) {
                    t8d t8dVar = new t8d();
                    t8dVar.message = str;
                    ConnectionsManager.getInstance(f5fVar.a).sendRequestTyped(t8dVar, new oc((byte) 0), new en7(f5fVar, str, (byte) 23));
                }
            }
            k0(ay8Var, false);
        }
        i0();
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        vy8 vy8Var;
        if (this.a0) {
            h22 h22Var = null;
            t42 t42Var = this.d;
            if (i == 1) {
                j94 j94Var = this.T;
                if (j94Var != null && j94Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                j94 j94Var2 = this.T;
                if (j94Var2 != null && j94Var2.g1 != mfe.w0) {
                    t42Var.B2.removeView(j94Var2);
                    this.T = null;
                    j94Var2 = null;
                }
                if (j94Var2 == null) {
                    j94 j94Var3 = new j94(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = j94Var3;
                    j94Var3.c = 3;
                    j94Var3.A0 = false;
                    j94Var3.z2 = false;
                    j94Var3.setShouldDrawBackground(false);
                    j94 j94Var4 = this.T;
                    j94Var4.Y0 = false;
                    j94Var4.setVisibility(8);
                    if (t42Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new v92(this));
                    t42Var.B2.addView(this.T);
                    this.T.setBottomInset(t42Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                j94 j94Var5 = this.T;
                if (this.r1 <= 0) {
                    if (t42Var.m()) {
                        this.r1 = an.M(150.0f);
                    } else {
                        this.r1 = kq7.f1().getInt("kbd_height", an.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (t42Var.m()) {
                        this.s1 = an.M(150.0f);
                    } else {
                        this.s1 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    }
                }
                if (t42Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j94Var5.getLayoutParams();
                layoutParams.height = t42Var.W.e + i2;
                j94Var5.setLayoutParams(layoutParams);
                if (!an.E && !t42Var.m() && (vy8Var = this.v1) != null) {
                    t42Var.j(vy8Var.getEditField());
                }
                this.q1 = i2;
                g0();
                t42Var.B2.requestLayout();
                vy8 vy8Var2 = this.v1;
                if (vy8Var2 != null) {
                    h22Var = vy8Var2.getEmojiButton();
                }
                if (h22Var != null) {
                    h22Var.j(f22.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new t92(this, (byte) 1));
                    ofFloat.addListener(new w92(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            vy8 vy8Var3 = this.v1;
            if (vy8Var3 != null) {
                h22Var = vy8Var3.getEmojiButton();
            }
            if (h22Var != null) {
                h22Var.j(f22.e, true);
            }
            j94 j94Var6 = this.T;
            if (j94Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (an.D || an.E) {
                    j94Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            g0();
            t42Var.B2.requestLayout();
        }
    }

    @Override
    public final boolean z() {
        if (!h0()) {
            return false;
        }
        return true;
    }

    public final void z0(int i) {
        pp9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof vy8) {
                vy8 vy8Var = (vy8) view;
                if (vy8Var.getTop() > an.M(40.0f)) {
                    fa2 fa2Var = this.R;
                    if (fa2Var != null) {
                        fa2Var.f();
                    }
                    String M0 = qo6.M0(2131746746, null);
                    os5 os5Var = this.S;
                    os5Var.setText(M0);
                    os5Var.c(vy8Var.getCheckBox());
                    ImageView imageView = os5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + an.M(48.0f));
                    os5Var.setTranslationY(os5Var.getTranslationY() + an.M(10.0f));
                }
            }
        }
    }
}
