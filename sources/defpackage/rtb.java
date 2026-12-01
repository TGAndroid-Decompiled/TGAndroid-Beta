package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class rtb extends f {
    public final byte r3 = 1;
    public final Object s3;

    public rtb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override
    public final void I1(btb btbVar) {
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
                    if ((btbVar.G == null || btbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (btbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, ve6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, 2131232373};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = btbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = ve6.M0(2131745179, "ShareFile");
                            String M03 = ve6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = btbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = ve6.M0(2131751292, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = btbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = ve6.M0(2131743790, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = ve6.M0(2131751555, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232371, 2131232373, 2131232124, 2131232211, 2131232116};
                        }
                        nh nhVar = new nh(f0Var, btbVar, (byte) 14);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.Q = charSequenceArr;
                        hdVar.R = iArr;
                        hdVar.N = nhVar;
                        themeActivity.showDialog(hdVar);
                        if (z2) {
                            hdVar.l(hdVar.O0.size() - 1, ctb.w0(null, ctb.q7, false), ctb.w0(null, ctb.p7, false));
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
    public final void J1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.E0(false);
                return;
            default:
                ((yx0) ((red) obj).a).w0.run();
                return;
        }
    }

    public rtb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, red redVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = redVar;
    }
}
