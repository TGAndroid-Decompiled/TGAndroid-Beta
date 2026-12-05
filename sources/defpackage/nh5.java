package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nh5 extends sd9 {
    public final Context c;
    public final qh5 d;

    public nh5(qh5 qh5Var, Context context) {
        this.d = qh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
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
        qh5 qh5Var = this.d;
        if ((i < qh5Var.F || i >= qh5Var.G) && i != qh5Var.K) {
            if (i != qh5Var.E && i != qh5Var.I) {
                if (i != qh5Var.y && i != qh5Var.L) {
                    if (i == qh5Var.J) {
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        qh5 qh5Var = this.d;
        boolean z2 = qh5Var.O;
        int i5 = ue9Var.f;
        View view = ue9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        mh5 mh5Var = (mh5) view;
                        if (qh5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qh5Var.r;
                        mh5Var.b = z3;
                        bw3 bw3Var = mh5Var.a;
                        lh5 lh5Var = mh5Var.f;
                        bw3Var.removeTextChangedListener(lh5Var);
                        if (tL_messages_stickerSet == null) {
                            bw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            bw3Var.setText(str);
                            bw3Var.setSelection(str.length());
                        }
                        bw3Var.addTextChangedListener(lh5Var);
                        return;
                    }
                    return;
                } else if (i == qh5Var.I) {
                    ((pj5) view).setText(ag6.M0(2131754427, null));
                    return;
                } else {
                    pj5 pj5Var = (pj5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    pj5Var.setText(ag6.M0(i4, null));
                    return;
                }
            } else if (i == qh5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = ag6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new dj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((tsb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        ((tsb) view).setText(M0);
                        return;
                    }
                }
                ((tsb) view).setText(M0);
                return;
            } else if (i == qh5Var.L) {
                ((tsb) view).setText(ag6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        xab xabVar = (xab) view;
        if (i != qh5Var.K) {
            i2 = ((e) qh5Var).currentAccount;
            ArrayList t0 = sw6.d0(i2).t0(qh5Var.e0());
            int i6 = i - qh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            xabVar.d(tL_messages_stickerSet3, z, false);
            xabVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = qh5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (qh5Var.d0(qh5Var.w) != null) {
                j = qh5Var.d0(qh5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            xabVar.b(z3, false);
            return;
        }
        xabVar.b(false, false);
        xabVar.d(qh5Var.r, false, false);
        xabVar.setDeleteAction(new ve5(this, (byte) 6));
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View xabVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    xabVar = new pj5(context);
                    jwb.h(lvb.d6, null, xabVar);
                } else {
                    qh5 qh5Var = this.d;
                    mh5 mh5Var = new mh5(qh5Var, context);
                    qh5Var.P = mh5Var;
                    xabVar = mh5Var;
                }
            } else {
                xabVar = new tsb(context);
            }
        } else {
            xabVar = new xab(context, 3);
            jwb.h(lvb.d6, null, xabVar);
        }
        xabVar.setLayoutParams(new ge9(-1, -2));
        return new ue9(xabVar);
    }
}
