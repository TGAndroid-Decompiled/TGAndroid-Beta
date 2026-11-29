package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ef5 extends t99 {
    public final Context c;
    public final gf5 d;

    public ef5(gf5 gf5Var, Context context) {
        this.d = gf5Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
        gf5 gf5Var = this.d;
        if ((i < gf5Var.F || i >= gf5Var.G) && i != gf5Var.K) {
            if (i != gf5Var.E && i != gf5Var.I) {
                if (i != gf5Var.y && i != gf5Var.L) {
                    if (i == gf5Var.J) {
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        gf5 gf5Var = this.d;
        boolean z2 = gf5Var.O;
        int i5 = xa9Var.f;
        View view = xa9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        df5 df5Var = (df5) view;
                        if (gf5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = gf5Var.r;
                        df5Var.b = z3;
                        gv3 gv3Var = df5Var.a;
                        cf5 cf5Var = df5Var.f;
                        gv3Var.removeTextChangedListener(cf5Var);
                        if (tL_messages_stickerSet == null) {
                            gv3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            gv3Var.setText(str);
                            gv3Var.setSelection(str.length());
                        }
                        gv3Var.addTextChangedListener(cf5Var);
                        return;
                    }
                    return;
                } else if (i == gf5Var.I) {
                    ((fh5) view).setText(nd6.M0(2131754427, null));
                    return;
                } else {
                    fh5 fh5Var = (fh5) view;
                    if (z2) {
                        i4 = 2131752063;
                    } else {
                        i4 = 2131752048;
                    }
                    fh5Var.setText(nd6.M0(i4, null));
                    return;
                }
            } else if (i == gf5Var.y) {
                if (z2) {
                    i3 = 2131752062;
                } else {
                    i3 = 2131752047;
                }
                String M0 = nd6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new vj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((job) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        ((job) view).setText(M0);
                        return;
                    }
                }
                ((job) view).setText(M0);
                return;
            } else if (i == gf5Var.L) {
                ((job) view).setText(nd6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        m6b m6bVar = (m6b) view;
        if (i != gf5Var.K) {
            i2 = ((e) gf5Var).currentAccount;
            ArrayList t0 = iu6.d0(i2).t0(gf5Var.e0());
            int i6 = i - gf5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            m6bVar.d(tL_messages_stickerSet3, z, false);
            m6bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = gf5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (gf5Var.d0(gf5Var.w) != null) {
                j = gf5Var.d0(gf5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            m6bVar.b(z3, false);
            return;
        }
        m6bVar.b(false, false);
        m6bVar.d(gf5Var.r, false, false);
        m6bVar.setDeleteAction(new fc5(this, (byte) 7));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View m6bVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    m6bVar = new fh5(context);
                    asb.h(brb.d6, null, m6bVar);
                } else {
                    gf5 gf5Var = this.d;
                    df5 df5Var = new df5(gf5Var, context);
                    gf5Var.P = df5Var;
                    m6bVar = df5Var;
                }
            } else {
                m6bVar = new job(context);
            }
        } else {
            m6bVar = new m6b(context, 3);
            asb.h(brb.d6, null, m6bVar);
        }
        m6bVar.setLayoutParams(new ja9(-1, -2));
        return new xa9(m6bVar);
    }
}
