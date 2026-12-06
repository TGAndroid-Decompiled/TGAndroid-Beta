package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class th5 extends be9 {
    public final Context c;
    public final wh5 d;

    public th5(wh5 wh5Var, Context context) {
        this.d = wh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
        wh5 wh5Var = this.d;
        if ((i < wh5Var.F || i >= wh5Var.G) && i != wh5Var.K) {
            if (i != wh5Var.E && i != wh5Var.I) {
                if (i != wh5Var.y && i != wh5Var.L) {
                    if (i == wh5Var.J) {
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        wh5 wh5Var = this.d;
        boolean z2 = wh5Var.O;
        int i5 = ef9Var.f;
        View view = ef9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        sh5 sh5Var = (sh5) view;
                        if (wh5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = wh5Var.r;
                        sh5Var.b = z3;
                        fw3 fw3Var = sh5Var.a;
                        rh5 rh5Var = sh5Var.f;
                        fw3Var.removeTextChangedListener(rh5Var);
                        if (tL_messages_stickerSet == null) {
                            fw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            fw3Var.setText(str);
                            fw3Var.setSelection(str.length());
                        }
                        fw3Var.addTextChangedListener(rh5Var);
                        return;
                    }
                    return;
                } else if (i == wh5Var.I) {
                    ((vj5) view).setText(fg6.M0(2131754427, null));
                    return;
                } else {
                    vj5 vj5Var = (vj5) view;
                    if (z2) {
                        i4 = 2131752088;
                    } else {
                        i4 = 2131752073;
                    }
                    vj5Var.setText(fg6.M0(i4, null));
                    return;
                }
            } else if (i == wh5Var.y) {
                if (z2) {
                    i3 = 2131752087;
                } else {
                    i3 = 2131752072;
                }
                String M0 = fg6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new jj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((atb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        ((atb) view).setText(M0);
                        return;
                    }
                }
                ((atb) view).setText(M0);
                return;
            } else if (i == wh5Var.L) {
                ((atb) view).setText(fg6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        gbb gbbVar = (gbb) view;
        if (i != wh5Var.K) {
            i2 = ((e) wh5Var).currentAccount;
            ArrayList t0 = yw6.d0(i2).t0(wh5Var.e0());
            int i6 = i - wh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            gbbVar.d(tL_messages_stickerSet3, z, false);
            gbbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = wh5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (wh5Var.d0(wh5Var.w) != null) {
                j = wh5Var.d0(wh5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            gbbVar.b(z3, false);
            return;
        }
        gbbVar.b(false, false);
        gbbVar.d(wh5Var.r, false, false);
        gbbVar.setDeleteAction(new bf5(this, (byte) 6));
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View gbbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    gbbVar = new vj5(context);
                    qwb.h(svb.d6, null, gbbVar);
                } else {
                    wh5 wh5Var = this.d;
                    sh5 sh5Var = new sh5(wh5Var, context);
                    wh5Var.P = sh5Var;
                    gbbVar = sh5Var;
                }
            } else {
                gbbVar = new atb(context);
            }
        } else {
            gbbVar = new gbb(context, 3);
            qwb.h(svb.d6, null, gbbVar);
        }
        gbbVar.setLayoutParams(new qe9(-1, -2));
        return new ef9(gbbVar);
    }
}
