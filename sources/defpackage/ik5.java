package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ik5 extends ai9 {
    public final Context c;
    public final kk5 d;

    public ik5(kk5 kk5Var, Context context) {
        this.d = kk5Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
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
        kk5 kk5Var = this.d;
        if ((i < kk5Var.F || i >= kk5Var.G) && i != kk5Var.K) {
            if (i != kk5Var.E && i != kk5Var.I) {
                if (i != kk5Var.y && i != kk5Var.L) {
                    if (i == kk5Var.J) {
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        kk5 kk5Var = this.d;
        boolean z2 = kk5Var.O;
        int i5 = cj9Var.f;
        View view = cj9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        hk5 hk5Var = (hk5) view;
                        if (kk5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = kk5Var.r;
                        hk5Var.b = z3;
                        zw3 zw3Var = hk5Var.a;
                        gk5 gk5Var = hk5Var.f;
                        zw3Var.removeTextChangedListener(gk5Var);
                        if (tL_messages_stickerSet == null) {
                            zw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            zw3Var.setText(str);
                            zw3Var.setSelection(str.length());
                        }
                        zw3Var.addTextChangedListener(gk5Var);
                        return;
                    }
                    return;
                } else if (i == kk5Var.I) {
                    ((jm5) view).setText(wi6.M0(2131754427, null));
                    return;
                } else {
                    jm5 jm5Var = (jm5) view;
                    if (z2) {
                        i4 = 2131752086;
                    } else {
                        i4 = 2131752071;
                    }
                    jm5Var.setText(wi6.M0(i4, null));
                    return;
                }
            } else if (i == kk5Var.y) {
                if (z2) {
                    i3 = 2131752085;
                } else {
                    i3 = 2131752070;
                }
                String M0 = wi6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((wxb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        ((wxb) view).setText(M0);
                        return;
                    }
                }
                ((wxb) view).setText(M0);
                return;
            } else if (i == kk5Var.L) {
                ((wxb) view).setText(wi6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        lfb lfbVar = (lfb) view;
        if (i != kk5Var.K) {
            i2 = ((e) kk5Var).currentAccount;
            ArrayList u0 = uz6.e0(i2).u0(kk5Var.e0());
            int i6 = i - kk5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            if (i6 != u0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            lfbVar.d(tL_messages_stickerSet3, z, false);
            lfbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = kk5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (kk5Var.d0(kk5Var.w) != null) {
                j = kk5Var.d0(kk5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            lfbVar.b(z3, false);
            return;
        }
        lfbVar.b(false, false);
        lfbVar.d(kk5Var.r, false, false);
        lfbVar.setDeleteAction(new uf5(this, (byte) 10));
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View lfbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    lfbVar = new jm5(context);
                    r1c.h(p0c.X5, null, lfbVar);
                } else {
                    kk5 kk5Var = this.d;
                    hk5 hk5Var = new hk5(kk5Var, context);
                    kk5Var.P = hk5Var;
                    lfbVar = hk5Var;
                }
            } else {
                lfbVar = new wxb(context);
            }
        } else {
            lfbVar = new lfb(context, 3);
            r1c.h(p0c.X5, null, lfbVar);
        }
        lfbVar.setLayoutParams(new oi9(-1, -2));
        return new cj9(lfbVar);
    }
}
