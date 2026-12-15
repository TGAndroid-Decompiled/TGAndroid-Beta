package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class by8 implements xmc {
    public final byte a;
    public final ProfileActivity b;

    public by8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.s7;
                if (view instanceof gvb) {
                    gvb gvbVar = (gvb) view;
                    gvbVar.a.setLoading(profileActivity.o5);
                    gvbVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.H2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.s7;
                if (view2 instanceof vl5) {
                    ((vl5) view2).setTextColor(cyb.u0(cyb.F6, profileActivity.A0));
                } else if (view2 instanceof gvb) {
                    ((gvb) view2).updateColors();
                } else if (view2 instanceof wub) {
                    ((wub) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof cx7) {
                    ((cx7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof q39) {
                    q39 q39Var = (q39) view2;
                    ol2 ol2Var = q39Var.r;
                    int M = bm.M(8.0f);
                    int i = cyb.i6;
                    k09 k09Var = q39Var.a;
                    int p1 = cyb.p1(0.1f, cyb.u0(i, k09Var));
                    int p12 = cyb.p1(0.22f, cyb.u0(i, k09Var));
                    ol2Var.setBackground(cyb.g0(M, M, M, M, p1, p12, p12));
                    ol2Var.setTextColor(cyb.u0(i, k09Var));
                } else if (view2 instanceof z19) {
                    ((z19) view2).updateColors();
                }
                y09 y09Var = profileActivity.d;
                profileActivity.a.getClass();
                y09Var.d(RecyclerView.T(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new l14(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
