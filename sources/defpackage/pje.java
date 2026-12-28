package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
public final class pje extends f {
    public final byte u3 = 1;
    public final Object v3;

    public pje(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override
    public final void L1(zie zieVar) {
        boolean z;
        String M0;
        String str;
        String str2;
        CharSequence[] charSequenceArr;
        boolean z2;
        int[] iArr;
        switch (this.u3) {
            case 0:
                c0 c0Var = ((c0) this.v3).e.a;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((zieVar.J == null || zieVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (zieVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, ki6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, 2131232380};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = zieVar.J;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = ki6.M0(2131745015, "ShareFile");
                            String M03 = ki6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = zieVar.J;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = ki6.M0(2131751258, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = zieVar.J;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = ki6.M0(2131743594, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = ki6.M0(2131751521, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232378, 2131232380, 2131232131, 2131232218, 2131232123};
                        }
                        zi ziVar = new zi(c0Var, zieVar, (byte) 15);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.T = charSequenceArr;
                        zeVar.U = iArr;
                        zeVar.Q = ziVar;
                        themeActivity.showDialog(zeVar);
                        if (z2) {
                            zeVar.m(zeVar.O0.size() - 1, aje.v0(null, aje.k7, false), aje.v0(null, aje.j7, false));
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
                ((c0) obj).e.O0(false);
                return;
            default:
                ((dz0) ((i75) obj).b).z0.run();
                return;
        }
    }

    public pje(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, i75 i75Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = i75Var;
    }
}
