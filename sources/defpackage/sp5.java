package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sp5 extends tn9 {
    public final Context c;
    public final up5 d;

    public sp5(up5 up5Var, Context context) {
        this.d = up5Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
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
        up5 up5Var = this.d;
        if ((i < up5Var.I || i >= up5Var.J) && i != up5Var.N) {
            if (i != up5Var.H && i != up5Var.L) {
                if (i != up5Var.y && i != up5Var.O) {
                    if (i == up5Var.M) {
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        up5 up5Var = this.d;
        boolean z2 = up5Var.R;
        int i5 = vo9Var.f;
        View view = vo9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        rp5 rp5Var = (rp5) view;
                        if (up5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = up5Var.r;
                        rp5Var.b = z3;
                        r04 r04Var = rp5Var.a;
                        qp5 qp5Var = rp5Var.f;
                        r04Var.removeTextChangedListener(qp5Var);
                        if (tL_messages_stickerSet == null) {
                            r04Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            r04Var.setText(str);
                            r04Var.setSelection(str.length());
                        }
                        r04Var.addTextChangedListener(qp5Var);
                        return;
                    }
                    return;
                } else if (i == up5Var.L) {
                    ((tr5) view).setText(uo6.M0(2131754427, null));
                    return;
                } else {
                    tr5 tr5Var = (tr5) view;
                    if (z2) {
                        i4 = 2131752053;
                    } else {
                        i4 = 2131752038;
                    }
                    tr5Var.setText(uo6.M0(i4, null));
                    return;
                }
            } else if (i == up5Var.y) {
                if (z2) {
                    i3 = 2131752052;
                } else {
                    i3 = 2131752037;
                }
                String M0 = uo6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new qk(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((m4c) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        ((m4c) view).setText(M0);
                        return;
                    }
                }
                ((m4c) view).setText(M0);
                return;
            } else if (i == up5Var.O) {
                ((m4c) view).setText(uo6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        hmb hmbVar = (hmb) view;
        if (i != up5Var.N) {
            i2 = ((e) up5Var).currentAccount;
            ArrayList u0 = i57.e0(i2).u0(up5Var.l0());
            int i6 = i - up5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            if (i6 != u0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            hmbVar.d(tL_messages_stickerSet3, z, false);
            hmbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = up5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (up5Var.k0(up5Var.w) != null) {
                j = up5Var.k0(up5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            hmbVar.b(z3, false);
            return;
        }
        hmbVar.b(false, false);
        hmbVar.d(up5Var.r, false, false);
        hmbVar.setDeleteAction(new w75(this, (byte) 12));
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View hmbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    hmbVar = new tr5(context);
                    f8c.h(d7c.X5, null, hmbVar);
                } else {
                    up5 up5Var = this.d;
                    rp5 rp5Var = new rp5(up5Var, context);
                    up5Var.S = rp5Var;
                    hmbVar = rp5Var;
                }
            } else {
                hmbVar = new m4c(context);
            }
        } else {
            hmbVar = new hmb(context, 3);
            f8c.h(d7c.X5, null, hmbVar);
        }
        hmbVar.setLayoutParams(new ho9(-1, -2));
        return new vo9(hmbVar);
    }
}
