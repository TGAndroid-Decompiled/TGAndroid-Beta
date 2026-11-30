package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nf5 extends qa9 {
    public final Context c;
    public final pf5 d;

    public nf5(pf5 pf5Var, Context context) {
        this.d = pf5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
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
        pf5 pf5Var = this.d;
        if ((i < pf5Var.F || i >= pf5Var.G) && i != pf5Var.K) {
            if (i != pf5Var.E && i != pf5Var.I) {
                if (i != pf5Var.y && i != pf5Var.L) {
                    if (i == pf5Var.J) {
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
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        pf5 pf5Var = this.d;
        boolean z2 = pf5Var.O;
        int i5 = ub9Var.f;
        View view = ub9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        mf5 mf5Var = (mf5) view;
                        if (pf5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pf5Var.r;
                        mf5Var.b = z3;
                        lu3 lu3Var = mf5Var.a;
                        lf5 lf5Var = mf5Var.f;
                        lu3Var.removeTextChangedListener(lf5Var);
                        if (tL_messages_stickerSet == null) {
                            lu3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            lu3Var.setText(str);
                            lu3Var.setSelection(str.length());
                        }
                        lu3Var.addTextChangedListener(lf5Var);
                        return;
                    }
                    return;
                } else if (i == pf5Var.I) {
                    ((oh5) view).setText(xd6.M0(2131754427, null));
                    return;
                } else {
                    oh5 oh5Var = (oh5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    oh5Var.setText(xd6.M0(i4, null));
                    return;
                }
            } else if (i == pf5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = xd6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new vi(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((fpb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        ((fpb) view).setText(M0);
                        return;
                    }
                }
                ((fpb) view).setText(M0);
                return;
            } else if (i == pf5Var.L) {
                ((fpb) view).setText(xd6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        l7b l7bVar = (l7b) view;
        if (i != pf5Var.K) {
            i2 = ((e) pf5Var).currentAccount;
            ArrayList t0 = qu6.d0(i2).t0(pf5Var.d0());
            int i6 = i - pf5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            l7bVar.d(tL_messages_stickerSet3, z, false);
            l7bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = pf5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (pf5Var.c0(pf5Var.w) != null) {
                j = pf5Var.c0(pf5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            l7bVar.b(z3, false);
            return;
        }
        l7bVar.b(false, false);
        l7bVar.d(pf5Var.r, false, false);
        l7bVar.setDeleteAction(new uc5(this, (byte) 6));
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View l7bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    l7bVar = new oh5(context);
                    vsb.h(xrb.d6, null, l7bVar);
                } else {
                    pf5 pf5Var = this.d;
                    mf5 mf5Var = new mf5(pf5Var, context);
                    pf5Var.P = mf5Var;
                    l7bVar = mf5Var;
                }
            } else {
                l7bVar = new fpb(context);
            }
        } else {
            l7bVar = new l7b(context, 3);
            vsb.h(xrb.d6, null, l7bVar);
        }
        l7bVar.setLayoutParams(new gb9(-1, -2));
        return new ub9(l7bVar);
    }
}
