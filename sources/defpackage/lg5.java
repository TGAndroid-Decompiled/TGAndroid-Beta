package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lg5 extends sb9 {
    public final Context c;
    public final ng5 d;

    public lg5(ng5 ng5Var, Context context) {
        this.d = ng5Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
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
        ng5 ng5Var = this.d;
        if ((i < ng5Var.F || i >= ng5Var.G) && i != ng5Var.K) {
            if (i != ng5Var.E && i != ng5Var.I) {
                if (i != ng5Var.y && i != ng5Var.L) {
                    if (i == ng5Var.J) {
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
    public final void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        ng5 ng5Var = this.d;
        boolean z2 = ng5Var.O;
        int i5 = yc9Var.f;
        View view = yc9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        kg5 kg5Var = (kg5) view;
                        if (ng5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ng5Var.r;
                        kg5Var.b = z3;
                        gv3 gv3Var = kg5Var.a;
                        jg5 jg5Var = kg5Var.f;
                        gv3Var.removeTextChangedListener(jg5Var);
                        if (tL_messages_stickerSet == null) {
                            gv3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            gv3Var.setText(str);
                            gv3Var.setSelection(str.length());
                        }
                        gv3Var.addTextChangedListener(jg5Var);
                        return;
                    }
                    return;
                } else if (i == ng5Var.I) {
                    ((mi5) view).setText(ve6.M0(2131754427, null));
                    return;
                } else {
                    mi5 mi5Var = (mi5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    mi5Var.setText(ve6.M0(i4, null));
                    return;
                }
            } else if (i == ng5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = ve6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new ui(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((lqb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        ((lqb) view).setText(M0);
                        return;
                    }
                }
                ((lqb) view).setText(M0);
                return;
            } else if (i == ng5Var.L) {
                ((lqb) view).setText(ve6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        q8b q8bVar = (q8b) view;
        if (i != ng5Var.K) {
            i2 = ((e) ng5Var).currentAccount;
            ArrayList t0 = ov6.d0(i2).t0(ng5Var.d0());
            int i6 = i - ng5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            q8bVar.d(tL_messages_stickerSet3, z, false);
            q8bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = ng5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (ng5Var.c0(ng5Var.w) != null) {
                j = ng5Var.c0(ng5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            q8bVar.b(z3, false);
            return;
        }
        q8bVar.b(false, false);
        q8bVar.d(ng5Var.r, false, false);
        q8bVar.setDeleteAction(new td5(this, (byte) 6));
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View q8bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    q8bVar = new mi5(context);
                    aub.h(ctb.d6, null, q8bVar);
                } else {
                    ng5 ng5Var = this.d;
                    kg5 kg5Var = new kg5(ng5Var, context);
                    ng5Var.P = kg5Var;
                    q8bVar = kg5Var;
                }
            } else {
                q8bVar = new lqb(context);
            }
        } else {
            q8bVar = new q8b(context, 3);
            aub.h(ctb.d6, null, q8bVar);
        }
        q8bVar.setLayoutParams(new kc9(-1, -2));
        return new yc9(q8bVar);
    }
}
