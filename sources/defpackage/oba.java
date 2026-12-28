package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oba implements af9 {
    public final qkb a;
    public final cca b;

    public oba(cca ccaVar, qkb qkbVar) {
        this.b = ccaVar;
        this.a = qkbVar;
    }

    @Override
    public final boolean f(int i, View view) {
        final zrc zrcVar;
        final gj7 w1;
        final qzc b2;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        x7c c;
        cca ccaVar = this.b;
        x73 x73Var = ccaVar.s;
        int i2 = ccaVar.w;
        if (view instanceof sb9) {
            final sb9 sb9Var = (sb9) view;
            qkb qkbVar = this.a;
            if (qkbVar.w != null && (zrcVar = ((vba) ccaVar.x.c.get(i)).b) != null && (b2 = (w1 = gj7.w1(i2)).b2(Long.valueOf(zrcVar.user_id))) != null) {
                if (w1.C0.indexOfKey(b2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!b2.contact && hx2.r(i2).j0.get(Long.valueOf(b2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = ccaVar.b(zrcVar);
                boolean M = w1.S1().M(zrcVar);
                boolean D = n6f.D(b2);
                if (TextUtils.isEmpty(b2.first_name)) {
                    if (TextUtils.isEmpty(b2.last_name)) {
                        str = "";
                    } else {
                        str = b2.last_name;
                    }
                } else {
                    str = b2.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    g16 I = g16.I(qkbVar.w, x73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(aje.u0(aje.b5, x73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232403, ki6.a0(null, null, 2131744112, str), new Runnable(this) {
                        public final oba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            zrc zrcVar2 = zrcVar;
                            sb9 sb9Var2 = sb9Var;
                            String str3 = str2;
                            qzc qzcVar = b2;
                            gj7 gj7Var = w1;
                            oba obaVar = this.b;
                            switch (b3) {
                                case 0:
                                    gj7Var.S1().m0(qzcVar.id, true, true);
                                    cca ccaVar2 = obaVar.b;
                                    new u41(ccaVar2, ccaVar2.s).Q(2131624066, 36, ki6.a0(null, null, 2131744113, str3)).j();
                                    if (ccaVar2.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                                default:
                                    gj7Var.S1().m0(qzcVar.id, false, true);
                                    cca ccaVar3 = obaVar.b;
                                    new u41(ccaVar3, ccaVar3.s).Q(2131623990, 36, ki6.a0(null, null, 2131743911, str3)).j();
                                    if (ccaVar3.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z3);
                    I.H();
                    I.u();
                    if (M && !z && !D) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    I.l(2131232238, ki6.a0(null, null, 2131743912, str2), new Runnable(this) {
                        public final oba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            zrc zrcVar2 = zrcVar;
                            sb9 sb9Var2 = sb9Var;
                            String str3 = str2;
                            qzc qzcVar = b2;
                            gj7 gj7Var = w1;
                            oba obaVar = this.b;
                            switch (b3) {
                                case 0:
                                    gj7Var.S1().m0(qzcVar.id, true, true);
                                    cca ccaVar2 = obaVar.b;
                                    new u41(ccaVar2, ccaVar2.s).Q(2131624066, 36, ki6.a0(null, null, 2131744113, str3)).j();
                                    if (ccaVar2.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                                default:
                                    gj7Var.S1().m0(qzcVar.id, false, true);
                                    cca ccaVar3 = obaVar.b;
                                    new u41(ccaVar3, ccaVar3.s).Q(2131623990, 36, ki6.a0(null, null, 2131743911, str3)).j();
                                    if (ccaVar3.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z4);
                    I.H();
                    I.u();
                    if (!z2 && !z && !D) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    I.m(2131232430, new Runnable(this) {
                        public final oba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            zrc zrcVar2 = zrcVar;
                            sb9 sb9Var2 = sb9Var;
                            qzc qzcVar = b2;
                            gj7 gj7Var = w1;
                            oba obaVar = this.b;
                            switch (b3) {
                                case 0:
                                    gj7Var.u(qzcVar.id);
                                    cca ccaVar2 = obaVar.b;
                                    new u41(ccaVar2, ccaVar2.s).e(true).j();
                                    if (ccaVar2.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                                default:
                                    gj7Var.S1().m0(qzcVar.id, false, true);
                                    gj7Var.A5(null, qzcVar.id);
                                    cca ccaVar3 = obaVar.b;
                                    new u41(ccaVar3, ccaVar3.s).e(false).j();
                                    if (ccaVar3.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, ki6.M0(2131753646, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, ki6.M0(2131743360, null), new Runnable(this) {
                        public final oba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            zrc zrcVar2 = zrcVar;
                            sb9 sb9Var2 = sb9Var;
                            qzc qzcVar = b2;
                            gj7 gj7Var = w1;
                            oba obaVar = this.b;
                            switch (b3) {
                                case 0:
                                    gj7Var.u(qzcVar.id);
                                    cca ccaVar2 = obaVar.b;
                                    new u41(ccaVar2, ccaVar2.s).e(true).j();
                                    if (ccaVar2.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                                default:
                                    gj7Var.S1().m0(qzcVar.id, false, true);
                                    gj7Var.A5(null, qzcVar.id);
                                    cca ccaVar3 = obaVar.b;
                                    new u41(ccaVar3, ccaVar3.s).e(false).j();
                                    if (ccaVar3.b(zrcVar2)) {
                                        f = 1.0f;
                                    }
                                    sb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new ml7(this, b2, str2, sb9Var, zrcVar, (byte) 22), ki6.M0(2131744137, null), z7, true);
                    TLRPC.Reaction reaction = zrcVar.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = cn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        t97 t97Var = new t97(ccaVar.w, 3, x73Var, ccaVar.getContext(), arrayList);
                        t97Var.setOnClickListener(new k35(this, arrayList, I, (byte) 21));
                        I.q(t97Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        ccaVar.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
