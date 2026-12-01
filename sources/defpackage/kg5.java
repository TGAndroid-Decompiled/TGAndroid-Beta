package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kg5 extends tb9 {
    public final Context c;
    public final mg5 d;

    public kg5(mg5 mg5Var, Context context) {
        this.d = mg5Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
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
        mg5 mg5Var = this.d;
        if ((i < mg5Var.F || i >= mg5Var.G) && i != mg5Var.K) {
            if (i != mg5Var.E && i != mg5Var.I) {
                if (i != mg5Var.y && i != mg5Var.L) {
                    if (i == mg5Var.J) {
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
    public final void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        mg5 mg5Var = this.d;
        boolean z2 = mg5Var.O;
        int i5 = zc9Var.f;
        View view = zc9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        jg5 jg5Var = (jg5) view;
                        if (mg5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mg5Var.r;
                        jg5Var.b = z3;
                        fv3 fv3Var = jg5Var.a;
                        ig5 ig5Var = jg5Var.f;
                        fv3Var.removeTextChangedListener(ig5Var);
                        if (tL_messages_stickerSet == null) {
                            fv3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            fv3Var.setText(str);
                            fv3Var.setSelection(str.length());
                        }
                        fv3Var.addTextChangedListener(ig5Var);
                        return;
                    }
                    return;
                } else if (i == mg5Var.I) {
                    ((li5) view).setText(ue6.M0(2131754427, null));
                    return;
                } else {
                    li5 li5Var = (li5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    li5Var.setText(ue6.M0(i4, null));
                    return;
                }
            } else if (i == mg5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = ue6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new ui(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((nqb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        ((nqb) view).setText(M0);
                        return;
                    }
                }
                ((nqb) view).setText(M0);
                return;
            } else if (i == mg5Var.L) {
                ((nqb) view).setText(ue6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        r8b r8bVar = (r8b) view;
        if (i != mg5Var.K) {
            i2 = ((e) mg5Var).currentAccount;
            ArrayList t0 = nv6.d0(i2).t0(mg5Var.e0());
            int i6 = i - mg5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            r8bVar.d(tL_messages_stickerSet3, z, false);
            r8bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = mg5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (mg5Var.d0(mg5Var.w) != null) {
                j = mg5Var.d0(mg5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            r8bVar.b(z3, false);
            return;
        }
        r8bVar.b(false, false);
        r8bVar.d(mg5Var.r, false, false);
        r8bVar.setDeleteAction(new sd5(this, (byte) 6));
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View r8bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    r8bVar = new li5(context);
                    cub.h(etb.d6, null, r8bVar);
                } else {
                    mg5 mg5Var = this.d;
                    jg5 jg5Var = new jg5(mg5Var, context);
                    mg5Var.P = jg5Var;
                    r8bVar = jg5Var;
                }
            } else {
                r8bVar = new nqb(context);
            }
        } else {
            r8bVar = new r8b(context, 3);
            cub.h(etb.d6, null, r8bVar);
        }
        r8bVar.setLayoutParams(new lc9(-1, -2));
        return new zc9(r8bVar);
    }
}
