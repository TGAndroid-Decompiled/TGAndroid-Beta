package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class je5 extends k99 {
    public final Context c;
    public final le5 d;

    public je5(le5 le5Var, Context context) {
        this.d = le5Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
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
        le5 le5Var = this.d;
        if ((i < le5Var.F || i >= le5Var.G) && i != le5Var.K) {
            if (i != le5Var.E && i != le5Var.I) {
                if (i != le5Var.y && i != le5Var.L) {
                    if (i == le5Var.J) {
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
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        le5 le5Var = this.d;
        boolean z2 = le5Var.O;
        int i5 = na9Var.f;
        View view = na9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        ie5 ie5Var = (ie5) view;
                        if (le5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = le5Var.r;
                        ie5Var.b = z3;
                        hu3 hu3Var = ie5Var.a;
                        he5 he5Var = ie5Var.f;
                        hu3Var.removeTextChangedListener(he5Var);
                        if (tL_messages_stickerSet == null) {
                            hu3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            hu3Var.setText(str);
                            hu3Var.setSelection(str.length());
                        }
                        hu3Var.addTextChangedListener(he5Var);
                        return;
                    }
                    return;
                } else if (i == le5Var.I) {
                    ((kg5) view).setText(sc6.M0(2131754427, null));
                    return;
                } else {
                    kg5 kg5Var = (kg5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    kg5Var.setText(sc6.M0(i4, null));
                    return;
                }
            } else if (i == le5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = sc6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new ui(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((xnb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        ((xnb) view).setText(M0);
                        return;
                    }
                }
                ((xnb) view).setText(M0);
                return;
            } else if (i == le5Var.L) {
                ((xnb) view).setText(sc6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        f6b f6bVar = (f6b) view;
        if (i != le5Var.K) {
            i2 = ((e) le5Var).currentAccount;
            ArrayList t0 = ot6.d0(i2).t0(le5Var.c0());
            int i6 = i - le5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            f6bVar.d(tL_messages_stickerSet3, z, false);
            f6bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = le5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (le5Var.b0(le5Var.w) != null) {
                j = le5Var.b0(le5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            f6bVar.b(z3, false);
            return;
        }
        f6bVar.b(false, false);
        f6bVar.d(le5Var.r, false, false);
        f6bVar.setDeleteAction(new qb5(this, (byte) 6));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View f6bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    f6bVar = new kg5(context);
                    nrb.h(pqb.d6, null, f6bVar);
                } else {
                    le5 le5Var = this.d;
                    ie5 ie5Var = new ie5(le5Var, context);
                    le5Var.P = ie5Var;
                    f6bVar = ie5Var;
                }
            } else {
                f6bVar = new xnb(context);
            }
        } else {
            f6bVar = new f6b(context, 3);
            nrb.h(pqb.d6, null, f6bVar);
        }
        f6bVar.setLayoutParams(new z99(-1, -2));
        return new na9(f6bVar);
    }
}
