package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class np5 extends no9 {
    public final Context c;
    public final pp5 d;

    public np5(pp5 pp5Var, Context context) {
        this.d = pp5Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        pp5 pp5Var = this.d;
        if ((i < pp5Var.I || i >= pp5Var.J) && i != pp5Var.N) {
            if (i != pp5Var.H && i != pp5Var.L) {
                if (i != pp5Var.y && i != pp5Var.O) {
                    if (i == pp5Var.M) {
                        return 5;
                    }
                    return 0;
                }
                return 1;
            }
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        long j;
        int i2;
        int i3;
        pp5 pp5Var = this.d;
        boolean z2 = pp5Var.R;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        boolean z3 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 4) {
                    if (i4 == 5) {
                        mp5 mp5Var = (mp5) view;
                        if (pp5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pp5Var.r;
                        mp5Var.b = z3;
                        o04 o04Var = mp5Var.a;
                        lp5 lp5Var = mp5Var.f;
                        o04Var.removeTextChangedListener(lp5Var);
                        if (tL_messages_stickerSet == null) {
                            o04Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            o04Var.setText(str);
                            o04Var.setSelection(str.length());
                        }
                        o04Var.addTextChangedListener(lp5Var);
                        return;
                    }
                    return;
                } else if (i == pp5Var.L) {
                    ((or5) view).setText(qo6.M0(2131754427, null));
                    return;
                } else {
                    or5 or5Var = (or5) view;
                    if (z2) {
                        i3 = 2131752053;
                    } else {
                        i3 = 2131752038;
                    }
                    or5Var.setText(qo6.M0(i3, null));
                    return;
                }
            } else if (i == pp5Var.y) {
                if (z2) {
                    i2 = 2131752052;
                } else {
                    i2 = 2131752037;
                }
                String M0 = qo6.M0(i2, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pk(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((xod) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        ((xod) view).setText(M0);
                        return;
                    }
                }
                ((xod) view).setText(M0);
                return;
            } else if (i == pp5Var.O) {
                ((xod) view).setText(qo6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        zmb zmbVar = (zmb) view;
        if (i == pp5Var.N) {
            zmbVar.b(false, false);
            zmbVar.d(pp5Var.r, false, false);
            zmbVar.setDeleteAction(new t75(this, (byte) 12));
            return;
        }
        ArrayList u0 = q57.e0(pp5.j0(pp5Var)).u0(pp5Var.m0());
        int i5 = i - pp5Var.I;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        if (i5 != u0.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        zmbVar.d(tL_messages_stickerSet3, z, false);
        zmbVar.setDeleteAction(null);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = pp5Var.r;
        if (tL_messages_stickerSet4 != null) {
            j = tL_messages_stickerSet4.set.id;
        } else if (pp5Var.l0(pp5Var.w) != null) {
            j = pp5Var.l0(pp5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet2.set.id != j) {
            z3 = false;
        }
        zmbVar.b(z3, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View zmbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    zmbVar = new or5(context);
                    qsd.h(ord.X5, null, zmbVar);
                } else {
                    pp5 pp5Var = this.d;
                    mp5 mp5Var = new mp5(pp5Var, context);
                    pp5Var.S = mp5Var;
                    zmbVar = mp5Var;
                }
            } else {
                zmbVar = new xod(context);
            }
        } else {
            zmbVar = new zmb(context, 3);
            qsd.h(ord.X5, null, zmbVar);
        }
        zmbVar.setLayoutParams(new bp9(-1, -2));
        return new pp9(zmbVar);
    }
}
