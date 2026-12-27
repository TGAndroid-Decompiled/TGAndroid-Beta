package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class dsd extends f {
    public final byte u3 = 1;
    public final Object v3;

    public dsd(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = f0Var;
    }

    @Override
    public final void L1(nrd nrdVar) {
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
                    if ((nrdVar.J == null || nrdVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (nrdVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, qo6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, 2131232380};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = nrdVar.J;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = qo6.M0(2131745015, "ShareFile");
                            String M03 = qo6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = nrdVar.J;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = qo6.M0(2131751258, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = nrdVar.J;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = qo6.M0(2131743594, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = qo6.M0(2131751521, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232378, 2131232380, 2131232131, 2131232218, 2131232123};
                        }
                        ij ijVar = new ij(f0Var, nrdVar, (byte) 15);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.T = charSequenceArr;
                        dfVar.U = iArr;
                        dfVar.Q = ijVar;
                        themeActivity.showDialog(dfVar);
                        if (z2) {
                            dfVar.m(dfVar.O0.size() - 1, ord.v0(null, ord.k7, false), ord.v0(null, ord.j7, false));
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
                ((d01) ((mgf) obj).b).z0.run();
                return;
        }
    }

    public dsd(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, mgf mgfVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = mgfVar;
    }
}
