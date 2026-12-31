package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class gg3 extends sz0 {
    public int A2;
    public kgf R1;
    public final iqb S1;
    public final iqb T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final fg3 c2;
    public final fg3 d2;
    public final fg3 e2;
    public final fg3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public whd l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    public gg3(org.telegram.ui.ActionBar.e r20, defpackage.iqb r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg3.<init>(org.telegram.ui.ActionBar.e, iqb, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, this.q1.getClassGuid(), true, new zf3(this, (byte) 0), this.K0);
        this.R1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return rf6.M0(2131751446, null);
            }
            if (this.x2) {
                return rf6.M0(2131751428, null);
            }
            return rf6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (this.t2) {
                if (this.w2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    fg3 fg3Var = this.d2;
                    if (i3 >= fg3Var.g) {
                        break;
                    }
                    if (fg3Var.d[i3] && ((zArr = fg3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) fg3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return rf6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void V0(ArrayList arrayList, fg3 fg3Var) {
        boolean z;
        boolean e = fg3Var.e();
        int i = fg3Var.g;
        byte b = fg3Var.a;
        if (e) {
            boolean d = fg3Var.d();
            String str = fg3Var.b;
            boolean z2 = false;
            if (!d) {
                aff A = aff.A(b, str);
                if (fg3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = fg3Var.i;
            if (i2 <= 0) {
                if (fg3Var.e != null) {
                    i2 = fg3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            aff affVar = new aff(36);
            affVar.d = b;
            affVar.m = str;
            affVar.p = valueOf;
            if (fg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            affVar.N(z);
            affVar.f = fg3Var.f;
            affVar.E = new sc1(this, fg3Var, (byte) 28);
            arrayList.add(affVar);
            if (!fg3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = fg3Var.e;
                    if (zArr == null || zArr[i3]) {
                        aff affVar2 = new aff(37);
                        affVar2.d = (b << 24) | i3;
                        affVar2.H = (TLObject) fg3Var.c.get(i3);
                        affVar2.N(fg3Var.d[i3]);
                        affVar2.i = 1;
                        arrayList.add(affVar2);
                    }
                }
            }
        }
    }

    public final void W0(TLObject tLObject, h4c h4cVar, int i, int[] iArr) {
        if (tLObject instanceof qnd) {
            this.m2[i] = ((qnd) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new rm1(h4cVar, (byte) 2)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            T0();
        }
    }

    public final void X0() {
        if (this.o2) {
            T0();
        } else if (!this.n2) {
            this.n2 = true;
            fg3 fg3Var = this.d2;
            int i = fg3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < fg3Var.g; i2++) {
                lee leeVar = new lee();
                leeVar.peer = gg7.o1(this.S1);
                leeVar.q = "";
                h4c r1 = gg7.r1((TLObject) fg3Var.c.get(i2));
                leeVar.from_id = r1;
                leeVar.flags |= 1;
                leeVar.filter = new ric((byte) 2);
                leeVar.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(leeVar, new xi(this, r1, i2, iArr, (byte) 3));
            }
        }
    }

    @Override
    public final void Y() {
        Rect rect = pm.Q;
        rb9 rb9Var = this.m1;
        rect.set(0, 0, rb9Var.getMeasuredWidth(), rb9Var.getMeasuredHeight() - pm.M(34.0f));
        rb9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        fg3 fg3Var = this.f2;
        if (z3 && fg3Var.e()) {
            if (fg3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && fg3Var.e() && fg3Var.i == 0) {
            fg3Var.f();
        } else if (!this.a2 && fg3Var.e()) {
            boolean z5 = this.y2;
            if (fg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                fg3Var.f();
            }
        }
        if (!this.a2 && fg3Var.e()) {
            if (fg3Var.i > 0) {
                z4 = true;
            }
            this.y2 = z4;
        }
    }

    public final void Z0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        fg3 fg3Var;
        boolean[] zArr;
        whd whdVar;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (whdVar = this.l2) != null && !whdVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            wue wueVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            bg3 bg3Var = new bg3(this, (byte) 6);
            ag3 ag3Var = new ag3(this, (byte) 0);
            Pattern pattern = sk.a;
            LinearLayout j2 = dd8.j(context, 1);
            bf[] bfVarArr = new bf[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            String M0 = rf6.M0(2131751878, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.G(arrayList.size(), "CommunityBanWarningMessage", nth.r(i3, j)));
            alertDialog$Builder.j(rf6.M0(2131753683, null), new l0(ag3Var, (byte) 15));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                bf bfVar2 = bfVar;
                long longValue = l2.longValue();
                iqb O0 = gg7.w1(i3).O0(l2);
                lqb P0 = gg7.w1(i3).P0(longValue);
                if (O0 == null) {
                    bfVar = bfVar2;
                } else {
                    b10 b10Var = new b10(wueVar, context, z4);
                    ((TextView) b10Var.c).setText(nth.l(O0));
                    TextView textView = (TextView) b10Var.d;
                    if (P0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = rf6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((wf0) b10Var.b).g(O0, new nd0(O0));
                    b10Var.setBackground(ave.L0(z3));
                    b10Var.setOnClickListener(new wh(bfVarArr, bg3Var, longValue, (byte) 0));
                    j2.addView(b10Var, g2i.o(-1, -2));
                    bfVar = bfVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            bf bfVar3 = bfVar;
            bfVarArr[z5 ? 1 : 0] = bfVar3;
            bfVar3.show();
            TextView textView2 = (TextView) bfVar3.d(-1);
            if (textView2 != null) {
                bwe.X(textView2, ave.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        fg3 fg3Var2 = this.c2;
        int i5 = fg3Var2.i;
        if (i5 > 0) {
            str = rf6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        fg3 fg3Var3 = this.f2;
        if (fg3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = fg3Var3.i;
            if (z6) {
                str = str.concat(rf6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(rf6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fg3Var3.i > 0) {
            i = 2131624065;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748061;
        e eVar = this.q1;
        if (isEmpty) {
            j41 b0 = j41.b0(eVar);
            if (z2) {
                i7 = 2131745912;
            }
            os2.v(null, i7, b0, i, 36);
        } else {
            j41 b02 = j41.b0(eVar);
            if (z2) {
                i7 = 2131745912;
            }
            b02.I(i, rf6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            gg7 w1 = gg7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            dr0 dr0Var = new dr0((byte) 0);
            ?? tLMethod = new TLMethod();
            tLMethod.community = w1.j1(j3);
            tLMethod.participant = w1.n1(j);
            tLMethod.unban = false;
            w1.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new f00(w1, j3, dr0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final gg3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                gg3 gg3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b2) {
                    case 0:
                        long j4 = gg3Var.W1;
                        bnc bncVar = z77Var.k.peer_id;
                        if ((bncVar == null || bncVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        bnc bncVar2 = z77Var.k.peer_id;
                        if (bncVar2 == null) {
                            return false;
                        }
                        long j5 = bncVar2.chat_id;
                        long j6 = gg3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        bnc bncVar3 = z77Var.k.peer_id;
                        if (bncVar3 == null || bncVar3.chat_id == (-gg3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final gg3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                gg3 gg3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b2) {
                    case 0:
                        long j4 = gg3Var.W1;
                        bnc bncVar = z77Var.k.peer_id;
                        if ((bncVar == null || bncVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        bnc bncVar2 = z77Var.k.peer_id;
                        if (bncVar2 == null) {
                            return false;
                        }
                        long j5 = bncVar2.chat_id;
                        long j6 = gg3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        bnc bncVar3 = z77Var.k.peer_id;
                        if (bncVar3 == null || bncVar3.chat_id == (-gg3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1((byte) 0)));
        iqb iqbVar = this.S1;
        fg3 fg3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                fg3Var4.b(new qu2(this, arrayList3, arrayList4, (byte) 6));
            }
            fg3Var = fg3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                fg3Var = fg3Var4;
                gg7.w1(this.a).X(arrayList3, null, null, -iqbVar.id, this.X1, false, this.Y1);
            } else {
                fg3Var = fg3Var4;
            }
            if (!arrayList4.isEmpty()) {
                gg7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        fg3Var3.c(new bg3(this, (byte) 3));
        for (int i8 = 0; i8 < fg3Var2.g; i8++) {
            if (fg3Var2.d[i8] && ((zArr = fg3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) fg3Var2.c.get(i8);
                if (z7) {
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        int intValue = ((Integer) obj).intValue();
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = gg7.o1(iqbVar);
                        tLMethod2.id = intValue;
                        tLMethod2.reaction_peer = gg7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                        public final gg3 b;

                        {
                            this.b = this;
                        }

                        public final Predicate and(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final Predicate negate() {
                            byte b2 = b;
                            return Predicate$CC.$default$negate(this);
                        }

                        public final Predicate or(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override
                        public final boolean test(Object obj2) {
                            byte b2 = b;
                            gg3 gg3Var = this.b;
                            z77 z77Var = (z77) obj2;
                            switch (b2) {
                                case 0:
                                    long j4 = gg3Var.W1;
                                    bnc bncVar = z77Var.k.peer_id;
                                    if ((bncVar == null || bncVar.chat_id == (-j4)) && j4 != 0) {
                                        return false;
                                    }
                                    return true;
                                case 1:
                                    bnc bncVar2 = z77Var.k.peer_id;
                                    if (bncVar2 == null) {
                                        return false;
                                    }
                                    long j5 = bncVar2.chat_id;
                                    long j6 = gg3Var.W1;
                                    if (j5 != (-j6) || j6 == 0) {
                                        return false;
                                    }
                                    return true;
                                default:
                                    bnc bncVar3 = z77Var.k.peer_id;
                                    if (bncVar3 == null || bncVar3.chat_id == (-gg3Var.W1)) {
                                        return false;
                                    }
                                    return true;
                            }
                        }
                    }).filter(new rm1(tLObject, (byte) 1)).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1((byte) 0)));
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.id = new ArrayList<>();
                    tLMethod3.channel = gg7.k1(iqbVar);
                    if (tLObject instanceof s8d) {
                        tLMethod3.participant = gg7.q1((s8d) tLObject);
                    } else if (tLObject instanceof iqb) {
                        tLMethod3.participant = gg7.o1((iqb) tLObject);
                    }
                    tLMethod3.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod3, null);
                }
            }
        }
        if (this.t2) {
            fg3Var.b(new bg3(this, (byte) 0));
            return;
        }
        fg3Var.c(new bg3(this, (byte) 1));
        this.e2.c(new bg3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = gg7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        if (!this.a2 && this.f2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = ave.u0(ave.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            o0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        c41.e();
    }

    @Override
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof sl2);
    }
}
