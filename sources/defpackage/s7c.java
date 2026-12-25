package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class s7c extends f {
    public final byte u3 = 1;
    public final Object v3;

    public s7c(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = f0Var;
    }

    @Override
    public final void L1(c7c c7cVar) {
        boolean z;
        String M0;
        String str;
        String str2;
        CharSequence[] charSequenceArr;
        boolean z2;
        int[] iArr;
        switch (this.u3) {
            case 0:
                f0 f0Var = ((f0) this.v3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((c7cVar.J == null || c7cVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (c7cVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, uo6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, 2131232380};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = c7cVar.J;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = uo6.M0(2131745015, "ShareFile");
                            String M03 = uo6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = c7cVar.J;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = uo6.M0(2131751258, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = c7cVar.J;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = uo6.M0(2131743594, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = uo6.M0(2131751521, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232378, 2131232380, 2131232131, 2131232218, 2131232123};
                        }
                        jj jjVar = new jj(f0Var, c7cVar, (byte) 15);
                        ef efVar = alertDialog$Builder.a;
                        efVar.T = charSequenceArr;
                        efVar.U = iArr;
                        efVar.Q = jjVar;
                        themeActivity.showDialog(efVar);
                        if (z2) {
                            efVar.m(efVar.O0.size() - 1, d7c.v0(null, d7c.k7, false), d7c.v0(null, d7c.j7, false));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void M1() {
        byte b = this.u3;
        Object obj = this.v3;
        switch (b) {
            case 0:
                ((f0) obj).e.O0(false);
                return;
            default:
                ((h01) ((wvd) obj).b).z0.run();
                return;
        }
    }

    public s7c(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, wvd wvdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = wvdVar;
    }
}
