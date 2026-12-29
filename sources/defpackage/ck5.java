package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ck5 extends bh9 {
    public final Context c;
    public final ek5 d;

    public ck5(ek5 ek5Var, Context context) {
        this.d = ek5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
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
        ek5 ek5Var = this.d;
        if ((i < ek5Var.I || i >= ek5Var.J) && i != ek5Var.N) {
            if (i != ek5Var.H && i != ek5Var.L) {
                if (i != ek5Var.y && i != ek5Var.O) {
                    if (i == ek5Var.M) {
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        long j;
        int i2;
        int i3;
        ek5 ek5Var = this.d;
        boolean z2 = ek5Var.R;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        boolean z3 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 4) {
                    if (i4 == 5) {
                        bk5 bk5Var = (bk5) view;
                        if (ek5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ek5Var.r;
                        bk5Var.b = z3;
                        ox3 ox3Var = bk5Var.a;
                        ak5 ak5Var = bk5Var.f;
                        ox3Var.removeTextChangedListener(ak5Var);
                        if (tL_messages_stickerSet == null) {
                            ox3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            ox3Var.setText(str);
                            ox3Var.setSelection(str.length());
                        }
                        ox3Var.addTextChangedListener(ak5Var);
                        return;
                    }
                    return;
                } else if (i == ek5Var.L) {
                    ((bm5) view).setText(fj6.M0(2131754427, null));
                    return;
                } else {
                    bm5 bm5Var = (bm5) view;
                    if (z2) {
                        i3 = 2131752053;
                    } else {
                        i3 = 2131752038;
                    }
                    bm5Var.setText(fj6.M0(i3, null));
                    return;
                }
            } else if (i == ek5Var.y) {
                if (z2) {
                    i2 = 2131752052;
                } else {
                    i2 = 2131752037;
                }
                String M0 = fj6.M0(i2, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new jj(this, (byte) 2), indexOf, indexOf + 9, 18);
                        ((fje) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        ((fje) view).setText(M0);
                        return;
                    }
                }
                ((fje) view).setText(M0);
                return;
            } else if (i == ek5Var.O) {
                ((fje) view).setText(fj6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        kdb kdbVar = (kdb) view;
        if (i == ek5Var.N) {
            kdbVar.b(false, false);
            kdbVar.d(ek5Var.r, false, false);
            kdbVar.setDeleteAction(new t35(this, (byte) 12));
            return;
        }
        ArrayList u0 = zz6.e0(ek5.j0(ek5Var)).u0(ek5Var.m0());
        int i5 = i - ek5Var.I;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        if (i5 != u0.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        kdbVar.d(tL_messages_stickerSet3, z, false);
        kdbVar.setDeleteAction(null);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = ek5Var.r;
        if (tL_messages_stickerSet4 != null) {
            j = tL_messages_stickerSet4.set.id;
        } else if (ek5Var.l0(ek5Var.w) != null) {
            j = ek5Var.l0(ek5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet2.set.id != j) {
            z3 = false;
        }
        kdbVar.b(z3, false);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kdbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    kdbVar = new bm5(context);
                    ane.h(yle.X5, null, kdbVar);
                } else {
                    ek5 ek5Var = this.d;
                    bk5 bk5Var = new bk5(ek5Var, context);
                    ek5Var.S = bk5Var;
                    kdbVar = bk5Var;
                }
            } else {
                kdbVar = new fje(context);
            }
        } else {
            kdbVar = new kdb(context, 3);
            ane.h(yle.X5, null, kdbVar);
        }
        kdbVar.setLayoutParams(new oh9(-1, -2));
        return new ci9(kdbVar);
    }
}
