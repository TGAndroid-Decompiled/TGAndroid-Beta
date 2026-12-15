package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vj5 extends dg9 {
    public final Context c;
    public final xj5 d;

    public vj5(xj5 xj5Var, Context context) {
        this.d = xj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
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
        xj5 xj5Var = this.d;
        if ((i < xj5Var.F || i >= xj5Var.G) && i != xj5Var.K) {
            if (i != xj5Var.E && i != xj5Var.I) {
                if (i != xj5Var.y && i != xj5Var.L) {
                    if (i == xj5Var.J) {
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        xj5 xj5Var = this.d;
        boolean z2 = xj5Var.O;
        int i5 = fh9Var.f;
        View view = fh9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        uj5 uj5Var = (uj5) view;
                        if (xj5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = xj5Var.r;
                        uj5Var.b = z3;
                        yw3 yw3Var = uj5Var.a;
                        tj5 tj5Var = uj5Var.f;
                        yw3Var.removeTextChangedListener(tj5Var);
                        if (tL_messages_stickerSet == null) {
                            yw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            yw3Var.setText(str);
                            yw3Var.setSelection(str.length());
                        }
                        yw3Var.addTextChangedListener(tj5Var);
                        return;
                    }
                    return;
                } else if (i == xj5Var.I) {
                    ((wl5) view).setText(ii6.M0(2131754427, null));
                    return;
                } else {
                    wl5 wl5Var = (wl5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    wl5Var.setText(ii6.M0(i4, null));
                    return;
                }
            } else if (i == xj5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = ii6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((ovb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        ((ovb) view).setText(M0);
                        return;
                    }
                }
                ((ovb) view).setText(M0);
                return;
            } else if (i == xj5Var.L) {
                ((ovb) view).setText(ii6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        odb odbVar = (odb) view;
        if (i != xj5Var.K) {
            i2 = ((e) xj5Var).currentAccount;
            ArrayList t0 = qy6.d0(i2).t0(xj5Var.f0());
            int i6 = i - xj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            odbVar.d(tL_messages_stickerSet3, z, false);
            odbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = xj5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (xj5Var.e0(xj5Var.w) != null) {
                j = xj5Var.e0(xj5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            odbVar.b(z3, false);
            return;
        }
        odbVar.b(false, false);
        odbVar.d(xj5Var.r, false, false);
        odbVar.setDeleteAction(new rg5(this, (byte) 9));
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View odbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    odbVar = new wl5(context);
                    gzb.h(eyb.X5, null, odbVar);
                } else {
                    xj5 xj5Var = this.d;
                    uj5 uj5Var = new uj5(xj5Var, context);
                    xj5Var.P = uj5Var;
                    odbVar = uj5Var;
                }
            } else {
                odbVar = new ovb(context);
            }
        } else {
            odbVar = new odb(context, 3);
            gzb.h(eyb.X5, null, odbVar);
        }
        odbVar.setLayoutParams(new rg9(-1, -2));
        return new fh9(odbVar);
    }
}
