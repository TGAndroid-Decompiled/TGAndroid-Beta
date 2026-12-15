package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uj5 extends cg9 {
    public final Context c;
    public final wj5 d;

    public uj5(wj5 wj5Var, Context context) {
        this.d = wj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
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
        wj5 wj5Var = this.d;
        if ((i < wj5Var.F || i >= wj5Var.G) && i != wj5Var.K) {
            if (i != wj5Var.E && i != wj5Var.I) {
                if (i != wj5Var.y && i != wj5Var.L) {
                    if (i == wj5Var.J) {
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        wj5 wj5Var = this.d;
        boolean z2 = wj5Var.O;
        int i5 = eh9Var.f;
        View view = eh9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        tj5 tj5Var = (tj5) view;
                        if (wj5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = wj5Var.r;
                        tj5Var.b = z3;
                        xw3 xw3Var = tj5Var.a;
                        sj5 sj5Var = tj5Var.f;
                        xw3Var.removeTextChangedListener(sj5Var);
                        if (tL_messages_stickerSet == null) {
                            xw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            xw3Var.setText(str);
                            xw3Var.setSelection(str.length());
                        }
                        xw3Var.addTextChangedListener(sj5Var);
                        return;
                    }
                    return;
                } else if (i == wj5Var.I) {
                    ((vl5) view).setText(hi6.M0(2131754427, null));
                    return;
                } else {
                    vl5 vl5Var = (vl5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    vl5Var.setText(hi6.M0(i4, null));
                    return;
                }
            } else if (i == wj5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = hi6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((mvb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        ((mvb) view).setText(M0);
                        return;
                    }
                }
                ((mvb) view).setText(M0);
                return;
            } else if (i == wj5Var.L) {
                ((mvb) view).setText(hi6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        ndb ndbVar = (ndb) view;
        if (i != wj5Var.K) {
            i2 = ((e) wj5Var).currentAccount;
            ArrayList t0 = py6.d0(i2).t0(wj5Var.f0());
            int i6 = i - wj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ndbVar.d(tL_messages_stickerSet3, z, false);
            ndbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = wj5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (wj5Var.e0(wj5Var.w) != null) {
                j = wj5Var.e0(wj5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            ndbVar.b(z3, false);
            return;
        }
        ndbVar.b(false, false);
        ndbVar.d(wj5Var.r, false, false);
        ndbVar.setDeleteAction(new qg5(this, (byte) 9));
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ndbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    ndbVar = new vl5(context);
                    ezb.h(cyb.X5, null, ndbVar);
                } else {
                    wj5 wj5Var = this.d;
                    tj5 tj5Var = new tj5(wj5Var, context);
                    wj5Var.P = tj5Var;
                    ndbVar = tj5Var;
                }
            } else {
                ndbVar = new mvb(context);
            }
        } else {
            ndbVar = new ndb(context, 3);
            ezb.h(cyb.X5, null, ndbVar);
        }
        ndbVar.setLayoutParams(new qg9(-1, -2));
        return new eh9(ndbVar);
    }
}
