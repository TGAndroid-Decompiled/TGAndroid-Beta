package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class cxb extends f {
    public final byte s3 = 1;
    public final Object t3;

    public cxb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override
    public final void J1(mwb mwbVar) {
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
                    if ((mwbVar.G == null || mwbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (mwbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, kh6.M0(2131750816, "ExportTheme")};
                            iArr = new int[]{0, 2131232375};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = mwbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = kh6.M0(2131745123, "ShareFile");
                            String M03 = kh6.M0(2131750816, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = mwbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = kh6.M0(2131751293, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = mwbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = kh6.M0(2131743731, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = kh6.M0(2131751556, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232373, 2131232375, 2131232126, 2131232213, 2131232118};
                        }
                        ii iiVar = new ii(f0Var, mwbVar, (byte) 14);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = iiVar;
                        themeActivity.showDialog(deVar);
                        if (z2) {
                            deVar.m(deVar.L0.size() - 1, nwb.x0(null, nwb.q7, false), nwb.x0(null, nwb.p7, false));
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
                ((vy0) ((oo6) obj).a).w0.run();
                return;
        }
    }

    public cxb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, oo6 oo6Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = oo6Var;
    }
}
