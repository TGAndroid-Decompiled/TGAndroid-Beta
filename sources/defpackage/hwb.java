package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class hwb extends f {
    public final byte s3 = 1;
    public final Object t3;

    public hwb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override
    public final void J1(rvb rvbVar) {
        boolean z;
        String M0;
        String str;
        String str2;
        CharSequence[] charSequenceArr;
        boolean z2;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((rvbVar.G == null || rvbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (rvbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, fg6.M0(2131750816, "ExportTheme")};
                            iArr = new int[]{0, 2131232373};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = rvbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = fg6.M0(2131745132, "ShareFile");
                            String M03 = fg6.M0(2131750816, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = rvbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = fg6.M0(2131751293, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = rvbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = fg6.M0(2131743740, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = fg6.M0(2131751556, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232371, 2131232373, 2131232124, 2131232211, 2131232116};
                        }
                        ci ciVar = new ci(f0Var, rvbVar, (byte) 14);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.Q = charSequenceArr;
                        wdVar.R = iArr;
                        wdVar.N = ciVar;
                        themeActivity.showDialog(wdVar);
                        if (z2) {
                            wdVar.o(wdVar.L0.size() - 1, svb.x0(null, svb.q7, false), svb.x0(null, svb.p7, false));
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
        byte b = this.s3;
        Object obj = this.t3;
        switch (b) {
            case 0:
                ((f0) obj).e.F0(false);
                return;
            default:
                ((qy0) ((in6) obj).a).w0.run();
                return;
        }
    }

    public hwb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, in6 in6Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = in6Var;
    }
}
