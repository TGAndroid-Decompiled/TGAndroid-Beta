package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class e1c extends f {
    public final byte r3 = 1;
    public final Object s3;

    public e1c(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override
    public final void K1(o0c o0cVar) {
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
                    if ((o0cVar.G == null || o0cVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (o0cVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, wi6.M0(2131750814, "ExportTheme")};
                            iArr = new int[]{0, 2131232379};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = o0cVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = wi6.M0(2131745043, "ShareFile");
                            String M03 = wi6.M0(2131750814, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = o0cVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = wi6.M0(2131751291, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = o0cVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = wi6.M0(2131743622, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = wi6.M0(2131751554, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232377, 2131232379, 2131232130, 2131232217, 2131232122};
                        }
                        ii iiVar = new ii(f0Var, o0cVar, (byte) 15);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = iiVar;
                        themeActivity.showDialog(deVar);
                        if (z2) {
                            deVar.m(deVar.L0.size() - 1, p0c.v0(null, p0c.k7, false), p0c.v0(null, p0c.j7, false));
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
    public final void L1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.H0(false);
                return;
            default:
                ((ry0) ((mnd) obj).b).w0.run();
                return;
        }
    }

    public e1c(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, mnd mndVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = mndVar;
    }
}
