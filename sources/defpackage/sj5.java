package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sj5 extends zf9 {
    public final Context c;
    public final uj5 d;

    public sj5(uj5 uj5Var, Context context) {
        this.d = uj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.H;
    }

    @Override
    public final int d(int i) {
        uj5 uj5Var = this.d;
        if ((i < uj5Var.F || i >= uj5Var.G) && i != uj5Var.K) {
            if (i != uj5Var.E && i != uj5Var.I) {
                if (i != uj5Var.y && i != uj5Var.L) {
                    if (i == uj5Var.J) {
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        uj5 uj5Var = this.d;
        boolean z2 = uj5Var.O;
        int i5 = bh9Var.f;
        View view = bh9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        rj5 rj5Var = (rj5) view;
                        if (uj5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = uj5Var.r;
                        rj5Var.b = z3;
                        vw3 vw3Var = rj5Var.a;
                        qj5 qj5Var = rj5Var.f;
                        vw3Var.removeTextChangedListener(qj5Var);
                        if (tL_messages_stickerSet == null) {
                            vw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            vw3Var.setText(str);
                            vw3Var.setSelection(str.length());
                        }
                        vw3Var.addTextChangedListener(qj5Var);
                        return;
                    }
                    return;
                } else if (i == uj5Var.I) {
                    ((tl5) view).setText(fi6.M0(2131754427, null));
                    return;
                } else {
                    tl5 tl5Var = (tl5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    tl5Var.setText(fi6.M0(i4, null));
                    return;
                }
            } else if (i == uj5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = fi6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((fvb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        ((fvb) view).setText(M0);
                        return;
                    }
                }
                ((fvb) view).setText(M0);
                return;
            } else if (i == uj5Var.L) {
                ((fvb) view).setText(fi6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        kdb kdbVar = (kdb) view;
        if (i != uj5Var.K) {
            i2 = ((e) uj5Var).currentAccount;
            ArrayList t0 = my6.d0(i2).t0(uj5Var.f0());
            int i6 = i - uj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            kdbVar.d(tL_messages_stickerSet3, z, false);
            kdbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = uj5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (uj5Var.e0(uj5Var.w) != null) {
                j = uj5Var.e0(uj5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            kdbVar.b(z3, false);
            return;
        }
        kdbVar.b(false, false);
        kdbVar.d(uj5Var.r, false, false);
        kdbVar.setDeleteAction(new og5(this, (byte) 9));
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View kdbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    kdbVar = new tl5(context);
                    xyb.h(vxb.X5, null, kdbVar);
                } else {
                    uj5 uj5Var = this.d;
                    rj5 rj5Var = new rj5(uj5Var, context);
                    uj5Var.P = rj5Var;
                    kdbVar = rj5Var;
                }
            } else {
                kdbVar = new fvb(context);
            }
        } else {
            kdbVar = new kdb(context, 3);
            xyb.h(vxb.X5, null, kdbVar);
        }
        kdbVar.setLayoutParams(new ng9(-1, -2));
        return new bh9(kdbVar);
    }
}
