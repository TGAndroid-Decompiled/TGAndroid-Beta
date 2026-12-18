package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class kn1 implements yvc {
    public final byte a;
    public final zw1 b;

    public kn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.dc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    zw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                zw1Var.wa((String) obj, false);
                return;
            case 2:
            case 10:
                zw1Var.lc((ij7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zw1Var.V1 = tL_premium_boostsStatus;
                    zw1Var.getMessagesController().G0().b(zw1Var.o6, tL_premium_boostsStatus, new kn1(zw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                zw1Var.W1 = (cj1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof bf2) {
                    bf2 bf2Var = (bf2) view;
                    bf2Var.e7 = zw1Var.V7();
                    bf2Var.f7 = zw1Var.i8();
                    boolean h8 = zw1Var.h8();
                    if (bf2Var.g7 != h8) {
                        bf2Var.g7 = h8;
                        zw1Var.D0.getClass();
                        int U = RecyclerView.U(view);
                        bf2Var.L6 = true;
                        bf2Var.forceLayout();
                        if (U >= 0) {
                            zw1Var.G0.g(U);
                        }
                    }
                    bf2Var.h7 = zw1Var.r7();
                    int s7 = zw1Var.s7();
                    if (bf2Var.i7 != s7) {
                        bf2Var.i7 = s7;
                        bf2Var.l4();
                        bf2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof hn1) {
                    hn1 hn1Var = (hn1) view;
                    hn1Var.H = zw1Var.V7();
                    hn1Var.L = zw1Var.i8();
                    int s72 = zw1Var.s7();
                    if (hn1Var.M != s72) {
                        hn1Var.M = s72;
                        hn1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof mi2) {
                    ((mi2) view).getTextView().setTranslationX(zw1Var.s7() / 2.0f);
                    return;
                } else if (view instanceof nq0) {
                    view.invalidate();
                    return;
                } else if (view instanceof ds0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                ekc ekcVar = zw1Var.j2;
                if (ekcVar != null) {
                    ekcVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
                    d51.b0(zw1Var).o(c51.h, zw1Var.Ka).j();
                    return;
                }
                return;
            case 8:
                ou2 ou2Var = zw1Var.i0;
                ou2Var.c.add(((t7) obj).getIconView());
                return;
            case 9:
                ij7 ij7Var = (ij7) obj;
                zw1 zw1Var2 = this.b;
                zw1Var2.B5 = ij7Var;
                zw1Var2.K5.k.suggested_post = ij7Var.c();
                zw1Var2.hc(true, null, zw1Var2.K5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = zw1.Td;
                zw1Var.Xa(intValue);
                return;
        }
    }
}
