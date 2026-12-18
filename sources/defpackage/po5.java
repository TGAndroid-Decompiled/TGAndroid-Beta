package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class po5 extends an9 {
    public final Context c;
    public final ro5 d;

    public po5(ro5 ro5Var, Context context) {
        this.d = ro5Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        ro5 ro5Var = this.d;
        if ((i < ro5Var.I || i >= ro5Var.J) && i != ro5Var.N) {
            if (i != ro5Var.H && i != ro5Var.L) {
                if (i != ro5Var.y && i != ro5Var.O) {
                    if (i == ro5Var.M) {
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
    public final void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        ro5 ro5Var = this.d;
        boolean z2 = ro5Var.R;
        int i5 = co9Var.f;
        View view = co9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        oo5 oo5Var = (oo5) view;
                        if (ro5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ro5Var.r;
                        oo5Var.b = z3;
                        lz3 lz3Var = oo5Var.a;
                        no5 no5Var = oo5Var.f;
                        lz3Var.removeTextChangedListener(no5Var);
                        if (tL_messages_stickerSet == null) {
                            lz3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            lz3Var.setText(str);
                            lz3Var.setSelection(str.length());
                        }
                        lz3Var.addTextChangedListener(no5Var);
                        return;
                    }
                    return;
                } else if (i == ro5Var.L) {
                    ((qq5) view).setText(on6.M0(2131754427, null));
                    return;
                } else {
                    qq5 qq5Var = (qq5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    qq5Var.setText(on6.M0(i4, null));
                    return;
                }
            } else if (i == ro5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = on6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new qj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((r3c) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        ((r3c) view).setText(M0);
                        return;
                    }
                }
                ((r3c) view).setText(M0);
                return;
            } else if (i == ro5Var.O) {
                ((r3c) view).setText(on6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        ilb ilbVar = (ilb) view;
        if (i != ro5Var.N) {
            i2 = ((e) ro5Var).currentAccount;
            ArrayList t0 = l47.d0(i2).t0(ro5Var.l0());
            int i6 = i - ro5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ilbVar.d(tL_messages_stickerSet3, z, false);
            ilbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = ro5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (ro5Var.k0(ro5Var.w) != null) {
                j = ro5Var.k0(ro5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            ilbVar.b(z3, false);
            return;
        }
        ilbVar.b(false, false);
        ilbVar.d(ro5Var.r, false, false);
        ilbVar.setDeleteAction(new ck5(this, (byte) 10));
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View ilbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    ilbVar = new qq5(context);
                    m7c.h(j6c.X5, null, ilbVar);
                } else {
                    ro5 ro5Var = this.d;
                    oo5 oo5Var = new oo5(ro5Var, context);
                    ro5Var.S = oo5Var;
                    ilbVar = oo5Var;
                }
            } else {
                ilbVar = new r3c(context);
            }
        } else {
            ilbVar = new ilb(context, 3);
            m7c.h(j6c.X5, null, ilbVar);
        }
        ilbVar.setLayoutParams(new on9(-1, -2));
        return new co9(ilbVar);
    }
}
