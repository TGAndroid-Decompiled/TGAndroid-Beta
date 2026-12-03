package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gh5 extends lc9 {
    public final Context c;
    public final ih5 d;

    public gh5(ih5 ih5Var, Context context) {
        this.d = ih5Var;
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
        ih5 ih5Var = this.d;
        if ((i < ih5Var.F || i >= ih5Var.G) && i != ih5Var.K) {
            if (i != ih5Var.E && i != ih5Var.I) {
                if (i != ih5Var.y && i != ih5Var.L) {
                    if (i == ih5Var.J) {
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
        ih5 ih5Var = this.d;
        boolean z2 = ih5Var.O;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        fh5 fh5Var = (fh5) view;
                        if (ih5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ih5Var.r;
                        fh5Var.b = z3;
                        aw3 aw3Var = fh5Var.a;
                        eh5 eh5Var = fh5Var.f;
                        aw3Var.removeTextChangedListener(eh5Var);
                        if (tL_messages_stickerSet == null) {
                            aw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            aw3Var.setText(str);
                            aw3Var.setSelection(str.length());
                        }
                        aw3Var.addTextChangedListener(eh5Var);
                        return;
                    }
                    return;
                } else if (i == ih5Var.I) {
                    ((hj5) view).setText(qf6.M0(2131754427, null));
                    return;
                } else {
                    hj5 hj5Var = (hj5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    hj5Var.setText(qf6.M0(i4, null));
                    return;
                }
            } else if (i == ih5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = qf6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new dj(this, (byte) 1), indexOf, indexOf + 9, 18);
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
            } else if (i == ih5Var.L) {
                ((grb) view).setText(qf6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        k9b k9bVar = (k9b) view;
        if (i != ih5Var.K) {
            i2 = ((e) ih5Var).currentAccount;
            ArrayList t0 = iw6.d0(i2).t0(ih5Var.e0());
            int i6 = i - ih5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            k9bVar.d(tL_messages_stickerSet3, z, false);
            k9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = ih5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (ih5Var.d0(ih5Var.w) != null) {
                j = ih5Var.d0(ih5Var.w).id;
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
        k9bVar.d(ih5Var.r, false, false);
        k9bVar.setDeleteAction(new oe5(this, (byte) 6));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View k9bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    k9bVar = new hj5(context);
                    uub.h(wtb.d6, null, k9bVar);
                } else {
                    ih5 ih5Var = this.d;
                    fh5 fh5Var = new fh5(ih5Var, context);
                    ih5Var.P = fh5Var;
                    k9bVar = fh5Var;
                }
            } else {
                k9bVar = new grb(context);
            }
        } else {
            k9bVar = new k9b(context, 3);
            uub.h(wtb.d6, null, k9bVar);
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(k9bVar);
    }
}
