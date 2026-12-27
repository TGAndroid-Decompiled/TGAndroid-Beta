package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qla implements eo9 {
    public final ewb a;
    public final ema b;

    public qla(ema emaVar, ewb ewbVar) {
        this.b = emaVar;
        this.a = ewbVar;
    }

    @Override
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final kq7 w1;
        final TLRPC.User b2;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputStickerSet c;
        ema emaVar = this.b;
        ua3 ua3Var = emaVar.s;
        int i2 = emaVar.w;
        if (view instanceof tk9) {
            final tk9 tk9Var = (tk9) view;
            ewb ewbVar = this.a;
            if (ewbVar.w != null && (storyView = ((xla) emaVar.x.c.get(i)).b) != null && (b2 = (w1 = kq7.w1(i2)).b2(Long.valueOf(storyView.user_id))) != null) {
                if (w1.C0.indexOfKey(b2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!b2.contact && b03.r(i2).j0.get(Long.valueOf(b2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = emaVar.b(storyView);
                boolean M = w1.S1().M(storyView);
                boolean D = zfe.D(b2);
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
                    y66 I = y66.I(ewbVar.w, ua3Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(ord.u0(ord.b5, ua3Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232403, qo6.a0(null, null, 2131744112, str), new Runnable(this) {
                        public final qla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            tk9 tk9Var2 = tk9Var;
                            String str3 = str2;
                            TLRPC.User user = b2;
                            kq7 kq7Var = w1;
                            qla qlaVar = this.b;
                            switch (b3) {
                                case 0:
                                    kq7Var.S1().m0(user.id, true, true);
                                    ema emaVar2 = qlaVar.b;
                                    new x51(emaVar2, emaVar2.s).Q(2131624066, 36, qo6.a0(null, null, 2131744113, str3)).j();
                                    if (emaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                                default:
                                    kq7Var.S1().m0(user.id, false, true);
                                    ema emaVar3 = qlaVar.b;
                                    new x51(emaVar3, emaVar3.s).Q(2131623990, 36, qo6.a0(null, null, 2131743911, str3)).j();
                                    if (emaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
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
                    I.l(2131232238, qo6.a0(null, null, 2131743912, str2), new Runnable(this) {
                        public final qla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            tk9 tk9Var2 = tk9Var;
                            String str3 = str2;
                            TLRPC.User user = b2;
                            kq7 kq7Var = w1;
                            qla qlaVar = this.b;
                            switch (b3) {
                                case 0:
                                    kq7Var.S1().m0(user.id, true, true);
                                    ema emaVar2 = qlaVar.b;
                                    new x51(emaVar2, emaVar2.s).Q(2131624066, 36, qo6.a0(null, null, 2131744113, str3)).j();
                                    if (emaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                                default:
                                    kq7Var.S1().m0(user.id, false, true);
                                    ema emaVar3 = qlaVar.b;
                                    new x51(emaVar3, emaVar3.s).Q(2131623990, 36, qo6.a0(null, null, 2131743911, str3)).j();
                                    if (emaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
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
                        public final qla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            tk9 tk9Var2 = tk9Var;
                            TLRPC.User user = b2;
                            kq7 kq7Var = w1;
                            qla qlaVar = this.b;
                            switch (b3) {
                                case 0:
                                    kq7Var.u(user.id);
                                    ema emaVar2 = qlaVar.b;
                                    new x51(emaVar2, emaVar2.s).e(true).j();
                                    if (emaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                                default:
                                    kq7Var.S1().m0(user.id, false, true);
                                    kq7Var.A5(null, user.id);
                                    ema emaVar3 = qlaVar.b;
                                    new x51(emaVar3, emaVar3.s).e(false).j();
                                    if (emaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, qo6.M0(2131753646, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, qo6.M0(2131743360, null), new Runnable(this) {
                        public final qla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            tk9 tk9Var2 = tk9Var;
                            TLRPC.User user = b2;
                            kq7 kq7Var = w1;
                            qla qlaVar = this.b;
                            switch (b3) {
                                case 0:
                                    kq7Var.u(user.id);
                                    ema emaVar2 = qlaVar.b;
                                    new x51(emaVar2, emaVar2.s).e(true).j();
                                    if (emaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                                default:
                                    kq7Var.S1().m0(user.id, false, true);
                                    kq7Var.A5(null, user.id);
                                    ema emaVar3 = qlaVar.b;
                                    new x51(emaVar3, emaVar3.s).e(false).j();
                                    if (emaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    tk9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new qs7(this, b2, str2, tk9Var, storyView, (byte) 22), qo6.M0(2131744137, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = pn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        rg7 rg7Var = new rg7(emaVar.w, 3, ua3Var, emaVar.getContext(), arrayList);
                        rg7Var.setOnClickListener(new l75(this, arrayList, I, (byte) 21));
                        I.q(rg7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        emaVar.performHapticFeedback(0, 1);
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
