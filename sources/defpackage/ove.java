package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
public final class ove extends f {
    public final byte u3 = 1;
    public final Object v3;

    public ove(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override
    public final void L1(zue zueVar) {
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
                    if ((zueVar.J == null || zueVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (zueVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, rf6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, 2131232380};
                            z2 = false;
                        } else {
                            c1d c1dVar = zueVar.J;
                            if (c1dVar != null && c1dVar.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = rf6.M0(2131744982, "ShareFile");
                            String M03 = rf6.M0(2131750781, "ExportTheme");
                            c1d c1dVar2 = zueVar.J;
                            if (c1dVar2 != null && (c1dVar2.isDefault || !c1dVar2.creator)) {
                                M0 = null;
                            } else {
                                M0 = rf6.M0(2131751258, "Edit");
                            }
                            c1d c1dVar3 = zueVar.J;
                            if (c1dVar3 != null && c1dVar3.creator) {
                                str = rf6.M0(2131743558, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = rf6.M0(2131751521, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232378, 2131232380, 2131232131, 2131232218, 2131232123};
                        }
                        cj cjVar = new cj(c0Var, zueVar, (byte) 15);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.T = charSequenceArr;
                        bfVar.U = iArr;
                        bfVar.Q = cjVar;
                        themeActivity.showDialog(bfVar);
                        if (z2) {
                            bfVar.m(bfVar.O0.size() - 1, ave.v0(null, ave.k7, false), ave.v0(null, ave.j7, false));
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
                ((sy0) ((jt2) obj).b).z0.run();
                return;
        }
    }

    public ove(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, jt2 jt2Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = jt2Var;
    }
}
