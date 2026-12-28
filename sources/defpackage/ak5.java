package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ak5 extends jf9 {
    public final Context c;
    public final ck5 d;

    public ak5(ck5 ck5Var, Context context) {
        this.d = ck5Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 0) {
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
        ck5 ck5Var = this.d;
        if ((i < ck5Var.I || i >= ck5Var.J) && i != ck5Var.N) {
            if (i != ck5Var.H && i != ck5Var.L) {
                if (i != ck5Var.y && i != ck5Var.O) {
                    if (i == ck5Var.M) {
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        long j;
        int i2;
        int i3;
        ck5 ck5Var = this.d;
        boolean z2 = ck5Var.R;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        boolean z3 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 4) {
                    if (i4 == 5) {
                        zj5 zj5Var = (zj5) view;
                        if (ck5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ck5Var.r;
                        zj5Var.b = z3;
                        nx3 nx3Var = zj5Var.a;
                        yj5 yj5Var = zj5Var.f;
                        nx3Var.removeTextChangedListener(yj5Var);
                        if (tL_messages_stickerSet == null) {
                            nx3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            nx3Var.setText(str);
                            nx3Var.setSelection(str.length());
                        }
                        nx3Var.addTextChangedListener(yj5Var);
                        return;
                    }
                    return;
                } else if (i == ck5Var.L) {
                    ((zl5) view).setText(ki6.M0(2131754427, null));
                    return;
                } else {
                    zl5 zl5Var = (zl5) view;
                    if (z2) {
                        i3 = 2131752053;
                    } else {
                        i3 = 2131752038;
                    }
                    zl5Var.setText(ki6.M0(i3, null));
                    return;
                }
            } else if (i == ck5Var.y) {
                if (z2) {
                    i2 = 2131752052;
                } else {
                    i2 = 2131752037;
                }
                String M0 = ki6.M0(i2, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new jj(this, (byte) 2), indexOf, indexOf + 9, 18);
                        ((jge) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        ((jge) view).setText(M0);
                        return;
                    }
                }
                ((jge) view).setText(M0);
                return;
            } else if (i == ck5Var.O) {
                ((jge) view).setText(ki6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        rbb rbbVar = (rbb) view;
        if (i == ck5Var.N) {
            rbbVar.b(false, false);
            rbbVar.d(ck5Var.r, false, false);
            rbbVar.setDeleteAction(new s35(this, (byte) 12));
            return;
        }
        ArrayList u0 = sy6.e0(ck5.j0(ck5Var)).u0(ck5Var.m0());
        int i5 = i - ck5Var.I;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
        if (i5 != u0.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        rbbVar.d(tL_messages_stickerSet3, z, false);
        rbbVar.setDeleteAction(null);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = ck5Var.r;
        if (tL_messages_stickerSet4 != null) {
            j = tL_messages_stickerSet4.set.id;
        } else if (ck5Var.l0(ck5Var.w) != null) {
            j = ck5Var.l0(ck5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet2.set.id != j) {
            z3 = false;
        }
        rbbVar.b(z3, false);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View rbbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    rbbVar = new zl5(context);
                    cke.h(aje.X5, null, rbbVar);
                } else {
                    ck5 ck5Var = this.d;
                    zj5 zj5Var = new zj5(ck5Var, context);
                    ck5Var.S = zj5Var;
                    rbbVar = zj5Var;
                }
            } else {
                rbbVar = new jge(context);
            }
        } else {
            rbbVar = new rbb(context, 3);
            cke.h(aje.X5, null, rbbVar);
        }
        rbbVar.setLayoutParams(new wf9(-1, -2));
        return new kg9(rbbVar);
    }
}
