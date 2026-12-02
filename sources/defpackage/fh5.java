package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fh5 extends lc9 {
    public final Context c;
    public final hh5 d;

    public fh5(hh5 hh5Var, Context context) {
        this.d = hh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
        hh5 hh5Var = this.d;
        if ((i < hh5Var.F || i >= hh5Var.G) && i != hh5Var.K) {
            if (i != hh5Var.E && i != hh5Var.I) {
                if (i != hh5Var.y && i != hh5Var.L) {
                    if (i == hh5Var.J) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        hh5 hh5Var = this.d;
        boolean z2 = hh5Var.O;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        eh5 eh5Var = (eh5) view;
                        if (hh5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = hh5Var.r;
                        eh5Var.b = z3;
                        zv3 zv3Var = eh5Var.a;
                        dh5 dh5Var = eh5Var.f;
                        zv3Var.removeTextChangedListener(dh5Var);
                        if (tL_messages_stickerSet == null) {
                            zv3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            zv3Var.setText(str);
                            zv3Var.setSelection(str.length());
                        }
                        zv3Var.addTextChangedListener(dh5Var);
                        return;
                    }
                    return;
                } else if (i == hh5Var.I) {
                    ((gj5) view).setText(pf6.M0(2131754427, null));
                    return;
                } else {
                    gj5 gj5Var = (gj5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    gj5Var.setText(pf6.M0(i4, null));
                    return;
                }
            } else if (i == hh5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = pf6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new cj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((grb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        ((grb) view).setText(M0);
                        return;
                    }
                }
                ((grb) view).setText(M0);
                return;
            } else if (i == hh5Var.L) {
                ((grb) view).setText(pf6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        k9b k9bVar = (k9b) view;
        if (i != hh5Var.K) {
            i2 = ((e) hh5Var).currentAccount;
            ArrayList t0 = hw6.d0(i2).t0(hh5Var.e0());
            int i6 = i - hh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            k9bVar.d(tL_messages_stickerSet3, z, false);
            k9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = hh5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (hh5Var.d0(hh5Var.w) != null) {
                j = hh5Var.d0(hh5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            k9bVar.b(z3, false);
            return;
        }
        k9bVar.b(false, false);
        k9bVar.d(hh5Var.r, false, false);
        k9bVar.setDeleteAction(new ne5(this, (byte) 6));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View k9bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    k9bVar = new gj5(context);
                    vub.h(xtb.d6, null, k9bVar);
                } else {
                    hh5 hh5Var = this.d;
                    eh5 eh5Var = new eh5(hh5Var, context);
                    hh5Var.P = eh5Var;
                    k9bVar = eh5Var;
                }
            } else {
                k9bVar = new grb(context);
            }
        } else {
            k9bVar = new k9b(context, 3);
            vub.h(xtb.d6, null, k9bVar);
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(k9bVar);
    }
}
