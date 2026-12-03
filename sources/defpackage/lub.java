package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class lub extends f {
    public final byte r3 = 1;
    public final Object s3;

    public lub(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override
    public final void J1(vtb vtbVar) {
        boolean z;
        String M0;
        String str;
        String str2;
        CharSequence[] charSequenceArr;
        boolean z2;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((vtbVar.G == null || vtbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (vtbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, qf6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, 2131232373};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = vtbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = qf6.M0(2131745172, "ShareFile");
                            String M03 = qf6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = vtbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = qf6.M0(2131751292, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = vtbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = qf6.M0(2131743782, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = qf6.M0(2131751555, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232371, 2131232373, 2131232124, 2131232211, 2131232116};
                        }
                        wh whVar = new wh(f0Var, vtbVar, (byte) 14);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.Q = charSequenceArr;
                        qdVar.R = iArr;
                        qdVar.N = whVar;
                        themeActivity.showDialog(qdVar);
                        if (z2) {
                            qdVar.l(qdVar.O0.size() - 1, wtb.w0(null, wtb.q7, false), wtb.w0(null, wtb.p7, false));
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
    public final void K1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.F0(false);
                return;
            default:
                ((ly0) ((rfd) obj).a).w0.run();
                return;
        }
    }

    public lub(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, rfd rfdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = rfdVar;
    }
}
