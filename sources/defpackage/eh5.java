package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eh5 extends kc9 {
    public final Context c;
    public final gh5 d;

    public eh5(gh5 gh5Var, Context context) {
        this.d = gh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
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
        gh5 gh5Var = this.d;
        if ((i < gh5Var.F || i >= gh5Var.G) && i != gh5Var.K) {
            if (i != gh5Var.E && i != gh5Var.I) {
                if (i != gh5Var.y && i != gh5Var.L) {
                    if (i == gh5Var.J) {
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
    public final void t(od9 od9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        gh5 gh5Var = this.d;
        boolean z2 = gh5Var.O;
        int i5 = od9Var.f;
        View view = od9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        dh5 dh5Var = (dh5) view;
                        if (gh5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = gh5Var.r;
                        dh5Var.b = z3;
                        zv3 zv3Var = dh5Var.a;
                        ch5 ch5Var = dh5Var.f;
                        zv3Var.removeTextChangedListener(ch5Var);
                        if (tL_messages_stickerSet == null) {
                            zv3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            zv3Var.setText(str);
                            zv3Var.setSelection(str.length());
                        }
                        zv3Var.addTextChangedListener(ch5Var);
                        return;
                    }
                    return;
                } else if (i == gh5Var.I) {
                    ((fj5) view).setText(of6.M0(2131754427, null));
                    return;
                } else {
                    fj5 fj5Var = (fj5) view;
                    if (z2) {
                        i4 = 2131752087;
                    } else {
                        i4 = 2131752072;
                    }
                    fj5Var.setText(of6.M0(i4, null));
                    return;
                }
            } else if (i == gh5Var.y) {
                if (z2) {
                    i3 = 2131752086;
                } else {
                    i3 = 2131752071;
                }
                String M0 = of6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new cj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((frb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        ((frb) view).setText(M0);
                        return;
                    }
                }
                ((frb) view).setText(M0);
                return;
            } else if (i == gh5Var.L) {
                ((frb) view).setText(of6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        j9b j9bVar = (j9b) view;
        if (i != gh5Var.K) {
            i2 = ((e) gh5Var).currentAccount;
            ArrayList t0 = gw6.d0(i2).t0(gh5Var.e0());
            int i6 = i - gh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            j9bVar.d(tL_messages_stickerSet3, z, false);
            j9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = gh5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (gh5Var.d0(gh5Var.w) != null) {
                j = gh5Var.d0(gh5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            j9bVar.b(z3, false);
            return;
        }
        j9bVar.b(false, false);
        j9bVar.d(gh5Var.r, false, false);
        j9bVar.setDeleteAction(new me5(this, (byte) 6));
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View j9bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    j9bVar = new fj5(context);
                    uub.h(wtb.d6, null, j9bVar);
                } else {
                    gh5 gh5Var = this.d;
                    dh5 dh5Var = new dh5(gh5Var, context);
                    gh5Var.P = dh5Var;
                    j9bVar = dh5Var;
                }
            } else {
                j9bVar = new frb(context);
            }
        } else {
            j9bVar = new j9b(context, 3);
            uub.h(wtb.d6, null, j9bVar);
        }
        j9bVar.setLayoutParams(new ad9(-1, -2));
        return new od9(j9bVar);
    }
}
