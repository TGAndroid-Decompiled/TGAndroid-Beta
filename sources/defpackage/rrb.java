package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class rrb extends f {
    public final byte r3 = 1;
    public final Object s3;

    public rrb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override
    public final void E1(arb arbVar) {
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
                    if ((arbVar.G == null || arbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (arbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, nd6.M0(2131750791, "ExportTheme")};
                            iArr = new int[]{0, 2131232371};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = arbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = nd6.M0(2131745155, "ShareFile");
                            String M03 = nd6.M0(2131750791, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = arbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = nd6.M0(2131751268, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = arbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = nd6.M0(2131743766, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = nd6.M0(2131751531, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232369, 2131232371, 2131232122, 2131232209, 2131232114};
                        }
                        oi oiVar = new oi(f0Var, arbVar, (byte) 14);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.Q = charSequenceArr;
                        ieVar.R = iArr;
                        ieVar.N = oiVar;
                        themeActivity.showDialog(ieVar);
                        if (z2) {
                            ieVar.l(ieVar.O0.size() - 1, brb.w0(null, brb.q7, false), brb.w0(null, brb.p7, false));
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
    public final void F1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.F0(false);
                return;
            default:
                ((my0) ((jcd) obj).b).y0.run();
                return;
        }
    }

    public rrb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, jcd jcdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = jcdVar;
    }
}
